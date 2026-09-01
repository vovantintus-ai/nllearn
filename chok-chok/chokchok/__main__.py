"""CLI entry point.

  python3 -m chokchok digest [--dry-run]
  python3 -m chokchok support --message "..." [--dry-run]
  python3 -m chokchok content [--count N] [--topic "..."] [--dry-run]
  python3 -m chokchok claims --message "text to check"   # exit 1 on violation
  python3 -m chokchok catalog                            # print starter catalog
  python3 -m chokchok bot                                # run owner-only Telegram bot
  python3 -m chokchok inbox                              # cloud agent: fetch owner's messages
  python3 -m chokchok send --message "..."               # cloud agent: message the owner
  python3 -m chokchok tasks-done                         # cloud agent: mark queued tasks done
"""

from __future__ import annotations

import argparse
import os
import sys
from pathlib import Path

from .adapters import (
    MockMollie,
    MockShopify,
    MockTelegram,
    MockTelegramChannel,
    MollieAdapter,
    ShopifyAdapter,
    TelegramAdapter,
    TelegramChannel,
)
from .agents.digest import DigestAgent
from .agents.support import SupportAgent
from .brain import FakeBrain
from .config import Settings
from .guardrails import AuditLog, BudgetExceededError, SpendTracker


def load_dotenv(path: Path | None = None) -> None:
    """Load KEY=VALUE lines from chok-chok/.env into os.environ (no dependency).

    Secrets live only in .env (git-ignored); existing environment variables win,
    so an explicitly exported value is never overwritten.
    """
    env_path = path or Path(__file__).resolve().parent.parent / ".env"
    try:
        lines = env_path.read_text(encoding="utf-8").splitlines()
    except FileNotFoundError:
        return
    for line in lines:
        line = line.strip()
        if not line or line.startswith("#") or "=" not in line:
            continue
        key, _, value = line.partition("=")
        key, value = key.strip(), value.strip().strip('"').strip("'")
        if key and key not in os.environ:
            os.environ[key] = value


def build_context(dry_run: bool):
    settings = Settings()
    audit = AuditLog(settings.state_dir)
    spend = SpendTracker(settings.state_dir, settings.daily_budget_eur)
    if dry_run:
        return settings, audit, FakeBrain(audit), MockShopify(), MockMollie(), MockTelegram()
    from .brain import ClaudeBrain

    return (
        settings,
        audit,
        ClaudeBrain(settings, spend, audit),
        ShopifyAdapter(settings.shopify_store, settings.shopify_token),
        MollieAdapter(settings.mollie_api_key),
        TelegramAdapter(settings.telegram_bot_token, settings.telegram_owner_chat_id),
    )


def _build_channel(dry_run: bool, parser):
    settings = Settings()
    if dry_run:
        return MockTelegramChannel()
    if not settings.telegram_bot_token:
        parser.error("channel publish requires TELEGRAM_BOT_TOKEN")
    # Prefer a public channel; if none is set, fall back to the owners' chats so
    # content still lands in Telegram with no extra setup.
    target = settings.telegram_channel_id or settings.telegram_owner_chat_id
    if not target:
        parser.error("publish requires TELEGRAM_CHANNEL_ID or TELEGRAM_OWNER_CHAT_ID")
    return TelegramChannel(settings.telegram_bot_token, target)


def main(argv: list[str] | None = None) -> int:
    load_dotenv()
    parser = argparse.ArgumentParser(prog="chokchok")
    parser.add_argument(
        "command",
        choices=["digest", "support", "content", "claims", "catalog", "bot", "inbox", "send", "tasks-done", "publish"],
    )
    parser.add_argument("--dry-run", action="store_true", help="mock services, no keys, no cost")
    parser.add_argument("--message", default="", help="customer message / text to check")
    parser.add_argument(
        "--count", type=int, default=None,
        help="scripts to generate (content); default = owner's content_count setting or 2",
    )
    parser.add_argument("--topic", default="", help="topic hint (content)")
    parser.add_argument("--photo", default="", help="image URL to attach (publish)")
    parser.add_argument("--video", default="", help="video URL to attach (publish)")
    parser.add_argument("--publish", action="store_true", help="auto-post generated content to the channel")
    args = parser.parse_args(argv)

    if args.command == "catalog":
        from .ownerbot import format_product, load_catalog

        for product in load_catalog()["products"]:
            print(format_product(product) + "\n")
        return 0

    if args.command == "bot":
        from .ownerbot import OwnerBot

        settings = Settings()
        if not settings.telegram_bot_token:
            parser.error("bot requires TELEGRAM_BOT_TOKEN")
        OwnerBot(
            settings.telegram_bot_token, settings.telegram_owner_chat_id, AuditLog(settings.state_dir)
        ).run_forever()
        return 0

    if args.command in ("inbox", "send", "tasks-done"):
        from .ownerbot import fetch_owner_messages, mark_tasks_done, read_new_tasks

        settings = Settings()
        if args.command == "tasks-done":
            print(f"marked done: {mark_tasks_done()}")
            return 0
        if not settings.telegram_bot_token:
            parser.error(f"{args.command} requires TELEGRAM_BOT_TOKEN")
        if args.command == "send":
            if not args.message:
                parser.error("send requires --message")
            TelegramAdapter(settings.telegram_bot_token, settings.telegram_owner_chat_id).send(
                args.message
            )
            return 0
        for text in fetch_owner_messages(
            settings.telegram_bot_token, settings.telegram_owner_chat_id
        ):
            print(f"TELEGRAM: {text}")
        for task in read_new_tasks():
            print(f"QUEUED: {task['task']}")
        return 0

    if args.command == "claims":
        # Offline guardrail check - lets any process (including a cloud
        # routine session writing its own copy) validate text before publish.
        from .guardrails import ClaimFilter

        check = ClaimFilter().check(args.message)
        print("OK" if check.ok else f"BLOCKED: {check.violations}")
        return 0 if check.ok else 1

    if args.command == "publish":
        from .agents.publisher import ChannelPublisher

        if not args.message:
            parser.error("publish requires --message")
        channel = _build_channel(args.dry_run, parser)
        settings = Settings()
        ok = ChannelPublisher(channel, AuditLog(settings.state_dir)).publish(
            args.message, args.photo, args.video
        )
        print("PUBLISHED" if ok else "BLOCKED (forbidden claim)")
        return 0 if ok else 1

    settings, audit, brain, shopify, mollie, telegram = build_context(args.dry_run)

    try:
        if args.command == "digest":
            DigestAgent(brain, shopify, mollie, telegram, audit).run()
        elif args.command == "content":
            from .agents.content import ContentAgent
            from .ownerbot import SettingsStore

            count = args.count
            if count is None:
                try:
                    count = int(SettingsStore().load().get("content_count", 2))
                except (TypeError, ValueError):
                    count = 2
            scripts = ContentAgent(brain, audit).generate(count, args.topic)
            publisher = None
            if args.publish:
                from .agents.publisher import ChannelPublisher

                publisher = ChannelPublisher(_build_channel(args.dry_run, parser), audit)
            for i, script in enumerate(scripts, 1):
                print(f"=== Сценарий {i} ===\n{script}\n")
                if publisher:
                    print("→ канал: опубликовано" if publisher.publish(script) else "→ канал: заблокировано ClaimFilter")
        else:
            if not args.message:
                parser.error("support requires --message")
            print(SupportAgent(brain, audit).draft_reply(args.message))
    except BudgetExceededError as exc:
        audit.record("system", "budget_stop", detail=str(exc))
        print(f"STOPPED: {exc}", file=sys.stderr)
        return 1
    return 0


if __name__ == "__main__":
    raise SystemExit(main())
