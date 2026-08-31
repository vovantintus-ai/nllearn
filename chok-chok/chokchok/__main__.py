"""CLI entry point.

  python3 -m chokchok digest [--dry-run]
  python3 -m chokchok support --message "..." [--dry-run]
"""

from __future__ import annotations

import argparse
import sys

from .adapters import (
    MockMollie,
    MockShopify,
    MockTelegram,
    MollieAdapter,
    ShopifyAdapter,
    TelegramAdapter,
)
from .agents.digest import DigestAgent
from .agents.support import SupportAgent
from .brain import FakeBrain
from .config import Settings
from .guardrails import AuditLog, BudgetExceededError, SpendTracker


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


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(prog="chokchok")
    parser.add_argument("command", choices=["digest", "support"])
    parser.add_argument("--dry-run", action="store_true", help="mock services, no keys, no cost")
    parser.add_argument("--message", default="", help="customer message (support command)")
    args = parser.parse_args(argv)

    settings, audit, brain, shopify, mollie, telegram = build_context(args.dry_run)

    try:
        if args.command == "digest":
            DigestAgent(brain, shopify, mollie, telegram, audit).run()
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
