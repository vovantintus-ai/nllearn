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

HELP_TEXT = (
    "Chok-Chok — пульт владельца.\n"
    "/catalog — стартовый каталог: 12 товаров с ценами и ссылками\n"
    "/plan — где лежит бизнес-план\n"
    "/help — это сообщение\n"
    "Бот отвечает только владельцу."
)

PLAN_TEXT = (
    "Бизнес-план (части I–V) — артефакт «Chok-Chok» в галерее claude.ai/code/artifacts.\n"
    "Код системы: github.com/vovantintus-ai/nllearn, ветка claude/identity-capabilities-26g10p, папка chok-chok/."
)


def load_catalog() -> dict:
    return json.loads(CATALOG_PATH.read_text())


def format_product(product: dict) -> str:
    return (
        f"{product['brand']} — {product['name']}\n"
        f"Категория: {product['category']} · Розница NL: ~{product['price_eur']} €\n"
        f"Почему в каталоге: {product['why']}\n"
        f"Товар: {product['link']}\n"
        f"Цены в NL: {product['bol']}"
    )


class OwnerBot:
    def __init__(self, bot_token: str, owner_chat_id: str, audit):
        self.token = bot_token
        self.owner_chat_id = str(owner_chat_id or "").strip()
        self.audit = audit

    # --- Bot API ------------------------------------------------------------

    def _call(self, method: str, **params) -> dict:
        data = urllib.parse.urlencode(params).encode()
        request = urllib.request.Request(
            f"https://api.telegram.org/bot{self.token}/{method}", data=data
        )
        with urllib.request.urlopen(request, timeout=60) as response:
            return json.load(response)

    def send(self, chat_id: str, text: str, preview: bool = False) -> None:
        self._call(
            "sendMessage",
            chat_id=chat_id,
            text=text,
            disable_web_page_preview="false" if preview else "true",
        )

    # --- Command handling ---------------------------------------------------

    def handle(self, chat_id: str, text: str) -> None:
        if not self.owner_chat_id:
            if text.startswith("/start"):
                self.send(
                    chat_id,
                    f"Ваш chat_id: {chat_id}\n"
                    "Чтобы стать единственным владельцем, задайте переменную "
                    f"TELEGRAM_OWNER_CHAT_ID={chat_id} и перезапустите бота.",
                )
            return
        if chat_id != self.owner_chat_id:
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
        elif text.startswith("/plan"):
            self.send(chat_id, PLAN_TEXT)
        else:
            self.send(chat_id, HELP_TEXT)

    # --- Long-polling loop --------------------------------------------------

    def run_forever(self) -> None:
        offset = 0
        self.audit.record("ownerbot", "started", owner_set=bool(self.owner_chat_id))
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
