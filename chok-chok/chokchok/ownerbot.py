"""Owner-only Telegram bot: the store's control panel in the owner's pocket.

Security model (single owner, hard rule):
- If TELEGRAM_OWNER_CHAT_ID is set, every update from any other chat is
  ignored silently (and logged). The bot answers exactly one person.
- If it is not set yet, the bot answers ONLY /start, replying with the
  sender's chat id and setup instructions - nothing else - so the owner can
  pin themselves and restart.

Runs on plain long polling via the Bot API (stdlib only, no webhooks, no
public server needed) - works from any cloud session or laptop.
"""

from __future__ import annotations

import json
import time
import urllib.parse
import urllib.request
from pathlib import Path

CATALOG_PATH = Path(__file__).parent / "catalog.json"
# Owner-editable state, committed to git so every cloud session sees it.
STATE_DIR = Path(__file__).parent.parent / "state"

HELP_TEXT = (
    "Chok-Chok — пульт владельца.\n"
    "/catalog — стартовый каталог: 12 товаров с ценами и ссылками\n"
    "/settings — текущие настройки системы\n"
    "/set <ключ> <значение> — изменить настройку. Ключи:\n"
    "   budget — дневной лимит API, € (пример: /set budget 5)\n"
    "   model — модель агентов (пример: /set model claude-haiku-4-5)\n"
    "   content_count — сценариев в день (пример: /set content_count 3)\n"
    "/plan — где лежит бизнес-план\n"
    "/help — это сообщение\n"
    "Любой другой текст — поручение системе: облачный агент прочитает его "
    "при ближайшем запуске (3 раза в день), выполнит и ответит здесь.\n"
    "Бот отвечает только владельцу."
)

SETTINGS_KEYS = {"budget", "model", "content_count", "digest_time"}


def validate_setting(key: str, value: str) -> str:
    """Return "" if value is acceptable for key, else a human error message.

    Settings now actually drive the agents (model/budget), so a bad value must
    be rejected at the door rather than breaking a live API call later.
    """
    from .config import MODEL_PRICES_EUR

    if key == "model":
        if value not in MODEL_PRICES_EUR:
            return "Неизвестная модель. Доступно: " + ", ".join(sorted(MODEL_PRICES_EUR))
    elif key == "budget":
        try:
            if float(value) <= 0:
                return "Бюджет должен быть больше 0."
        except ValueError:
            return "Бюджет — число в евро, например 3 или 5.5"
    elif key == "content_count":
        try:
            if not (1 <= int(value) <= 20):
                return "content_count — целое от 1 до 20."
        except ValueError:
            return "content_count — целое число, например 2."
    elif key == "digest_time":
        parts = value.split(":")
        ok = len(parts) == 2 and parts[0].isdigit() and parts[1].isdigit()
        if not ok or not (0 <= int(parts[0]) < 24 and 0 <= int(parts[1]) < 60):
            return "digest_time — время ЧЧ:ММ, например 08:00."
    return ""


class SettingsStore:
    """Owner-editable settings, stored as JSON in the repo's state/ dir."""

    def __init__(self, path: Path | None = None):
        self.path = Path(path) if path else STATE_DIR / "settings.json"

    def load(self) -> dict:
        try:
            return json.loads(self.path.read_text(encoding="utf-8"))
        except (FileNotFoundError, ValueError):
            return {}

    def set(self, key: str, value: str) -> None:
        data = self.load()
        data[key] = value
        self.path.parent.mkdir(parents=True, exist_ok=True)
        self.path.write_text(json.dumps(data, ensure_ascii=False, indent=2), encoding="utf-8")

    def format(self) -> str:
        data = self.load()
        if not data:
            return "Настройки не менялись — действуют значения по умолчанию (budget 3 €, model claude-opus-5, content_count 2)."
        return "Текущие настройки:\n" + "\n".join(f"{k} = {v}" for k, v in sorted(data.items()))

PLAN_TEXT = (
    "Бизнес-план (части I–V) — артефакт «Chok-Chok» в галерее claude.ai/code/artifacts.\n"
    "Код системы: github.com/vovantintus-ai/nllearn, ветка claude/identity-capabilities-26g10p, папка chok-chok/."
)


def load_catalog() -> dict:
    return json.loads(CATALOG_PATH.read_text(encoding="utf-8"))


TASKS_PATH = STATE_DIR / "tasks.jsonl"
OFFSET_PATH = STATE_DIR / "telegram_offset.json"


def read_offset() -> int:
    """Last acknowledged Telegram update id + 1, persisted across restarts so a
    crash mid-batch doesn't reprocess (and re-queue) the owner's messages."""
    try:
        return int(json.loads(OFFSET_PATH.read_text(encoding="utf-8"))["offset"])
    except (FileNotFoundError, ValueError, KeyError, TypeError):
        return 0


def write_offset(offset: int) -> None:
    OFFSET_PATH.parent.mkdir(parents=True, exist_ok=True)
    OFFSET_PATH.write_text(json.dumps({"offset": offset}), encoding="utf-8")


def append_task(text: str) -> None:
    """Queue a free-form owner instruction for the cloud agent's next run."""
    import datetime as _dt

    TASKS_PATH.parent.mkdir(parents=True, exist_ok=True)
    entry = {"ts": _dt.datetime.now(_dt.timezone.utc).isoformat(), "task": text, "status": "new"}
    with TASKS_PATH.open("a", encoding="utf-8") as fh:
        fh.write(json.dumps(entry, ensure_ascii=False) + "\n")


def read_new_tasks() -> list[dict]:
    try:
        lines = TASKS_PATH.read_text(encoding="utf-8").splitlines()
    except FileNotFoundError:
        return []
    return [json.loads(line) for line in lines if line and json.loads(line).get("status") == "new"]


def mark_tasks_done() -> int:
    tasks = []
    try:
        lines = TASKS_PATH.read_text(encoding="utf-8").splitlines()
    except FileNotFoundError:
        return 0
    count = 0
    for line in lines:
        if not line:
            continue
        entry = json.loads(line)
        if entry.get("status") == "new":
            entry["status"] = "done"
            count += 1
        tasks.append(entry)
    TASKS_PATH.write_text("\n".join(json.dumps(t, ensure_ascii=False) for t in tasks) + "\n", encoding="utf-8")
    return count


def fetch_owner_messages(token: str, owner_chat_id: str) -> list[str]:
    """One-shot poll for the cloud agent: pull the owner's messages queued in
    Telegram since the last acknowledged update (offset kept in state/)."""
    owners = parse_chat_ids(owner_chat_id)
    offset = read_offset()
    data = urllib.parse.urlencode({"offset": offset, "timeout": 0}).encode()
    request = urllib.request.Request(f"https://api.telegram.org/bot{token}/getUpdates", data=data)
    with urllib.request.urlopen(request, timeout=30) as response:
        updates = json.load(response)
    messages: list[str] = []
    for update in updates.get("result", []):
        offset = update["update_id"] + 1
        message = update.get("message") or {}
        chat_id = str(message.get("chat", {}).get("id", ""))
        text = message.get("text", "")
        if text and (not owners or chat_id in owners):
            messages.append(text)
    write_offset(offset)
    return messages


def format_product(product: dict) -> str:
    return (
        f"{product['brand']} — {product['name']}\n"
        f"Категория: {product['category']} · Розница NL: ~{product['price_eur']} €\n"
        f"Почему в каталоге: {product['why']}\n"
        f"Товар: {product['link']}\n"
        f"Цены в NL: {product['bol']}"
    )


TELEGRAM_MAX_CHARS = 4096


def split_message(text: str, limit: int = TELEGRAM_MAX_CHARS) -> list[str]:
    """Split text into Telegram-sized chunks, preferring line boundaries.

    Telegram rejects messages longer than 4096 chars; a long /help, plan or
    future reply must be sent in parts instead of failing silently.
    """
    if len(text) <= limit:
        return [text]
    chunks: list[str] = []
    current = ""
    for line in text.split("\n"):
        while len(line) > limit:  # a single line longer than the limit: hard-split
            if current:
                chunks.append(current)
                current = ""
            chunks.append(line[:limit])
            line = line[limit:]
        candidate = line if not current else current + "\n" + line
        if len(candidate) > limit:
            chunks.append(current)
            current = line
        else:
            current = candidate
    if current:
        chunks.append(current)
    return chunks


def parse_chat_ids(raw: str) -> set[str]:
    """Owners are one or more chat ids, comma-separated in TELEGRAM_OWNER_CHAT_ID."""
    return {c.strip() for c in str(raw or "").split(",") if c.strip()}


class OwnerBot:
    def __init__(self, bot_token: str, owner_chat_id: str, audit, settings_store: SettingsStore | None = None):
        self.token = bot_token
        self.owner_chat_ids = parse_chat_ids(owner_chat_id)
        self.audit = audit
        self.settings = settings_store or SettingsStore()

    # --- Bot API ------------------------------------------------------------

    def _call(self, method: str, **params) -> dict:
        data = urllib.parse.urlencode(params).encode()
        request = urllib.request.Request(
            f"https://api.telegram.org/bot{self.token}/{method}", data=data
        )
        with urllib.request.urlopen(request, timeout=60) as response:
            return json.load(response)

    def send(self, chat_id: str, text: str, preview: bool = False) -> None:
        for chunk in split_message(text):
            self._call(
                "sendMessage",
                chat_id=chat_id,
                text=chunk,
                disable_web_page_preview="false" if preview else "true",
            )

    # --- Command handling ---------------------------------------------------

    def handle(self, chat_id: str, text: str) -> None:
        if not self.owner_chat_ids:
            if text.startswith("/start"):
                self.send(
                    chat_id,
                    f"Ваш chat_id: {chat_id}\n"
                    "Чтобы стать владельцем, задайте переменную "
                    f"TELEGRAM_OWNER_CHAT_ID={chat_id} и перезапустите бота.",
                )
            return
        if chat_id not in self.owner_chat_ids:
            self.audit.record("ownerbot", "stranger_ignored", chat_id=chat_id)
            return

        if text.startswith("/catalog"):
            catalog = load_catalog()
            self.send(chat_id, f"Стартовый каталог Chok-Chok — {len(catalog['products'])} SKU:")
            for product in catalog["products"]:
                # Link previews give the owner the product photo without
                # hosting images ourselves.
                self.send(chat_id, format_product(product), preview=True)
            self.audit.record("ownerbot", "catalog_sent", items=len(catalog["products"]))
        elif text.startswith("/settings"):
            self.send(chat_id, self.settings.format())
        elif text.startswith("/set "):
            parts = text.split(maxsplit=2)
            if len(parts) == 3 and parts[1] in SETTINGS_KEYS:
                error = validate_setting(parts[1], parts[2])
                if error:
                    self.send(chat_id, error)
                else:
                    self.settings.set(parts[1], parts[2])
                    self.audit.record("ownerbot", "setting_changed", key=parts[1], value=parts[2])
                    self.send(chat_id, f"Готово: {parts[1]} = {parts[2]}\n\n{self.settings.format()}")
            else:
                self.send(chat_id, f"Не понял. Доступные ключи: {', '.join(sorted(SETTINGS_KEYS))}")
        elif text.startswith("/plan"):
            self.send(chat_id, PLAN_TEXT)
        elif text.startswith("/"):
            self.send(chat_id, HELP_TEXT)
        else:
            # Free-form instruction: queue it for the cloud agent's next run.
            append_task(text)
            self.audit.record("ownerbot", "task_queued", length=len(text))
            self.send(
                chat_id,
                "Принял как поручение. Облачный агент выполнит его при ближайшем "
                "запуске (3 раза в день) и отчитается здесь.",
            )

    # --- Long-polling loop --------------------------------------------------

    def run_forever(self) -> None:
        offset = read_offset()
        self.audit.record("ownerbot", "started", owner_set=bool(self.owner_chat_ids))
        while True:
            try:
                updates = self._call("getUpdates", offset=offset, timeout=50)
            except Exception as exc:  # network hiccup: back off and retry
                self.audit.record("ownerbot", "poll_error", detail=str(exc))
                time.sleep(5)
                continue
            for update in updates.get("result", []):
                offset = update["update_id"] + 1
                message = update.get("message") or {}
                chat_id = str(message.get("chat", {}).get("id", ""))
                text = message.get("text", "")
                if chat_id and text:
                    self.handle(chat_id, text)
                write_offset(offset)  # persist after each update so a crash never replays it
