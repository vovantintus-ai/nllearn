"""Configuration loaded from environment variables."""

from __future__ import annotations

import json
import os
from dataclasses import dataclass, field
from pathlib import Path

DEFAULT_MODEL = "claude-opus-5"

# Owner-editable settings written by the Telegram /set command. The owner
# controls the store from their phone, so a live /set overrides the .env
# baseline for the keys it covers (model, budget); secrets stay in .env only.
_OWNER_SETTINGS_PATH = Path(__file__).parent.parent / "state" / "settings.json"


def _owner_overrides() -> dict:
    try:
        return json.loads(_OWNER_SETTINGS_PATH.read_text(encoding="utf-8"))
    except (FileNotFoundError, ValueError):
        return {}


def _resolve_model() -> str:
    ov = _owner_overrides().get("model")
    return ov or os.environ.get("CHOKCHOK_MODEL") or DEFAULT_MODEL


def _resolve_budget() -> float:
    ov = _owner_overrides().get("budget")
    raw = ov if ov not in (None, "") else os.environ.get("CHOKCHOK_DAILY_BUDGET_EUR", "3.0")
    try:
        return float(raw)
    except (TypeError, ValueError):
        return 3.0

# EUR per 1M tokens (input, output). Used by SpendTracker to enforce the
# daily budget; treats USD list prices as EUR to stay conservative.
MODEL_PRICES_EUR = {
    "claude-opus-5": (5.0, 25.0),
    "claude-sonnet-5": (2.0, 10.0),
    "claude-haiku-4-5": (1.0, 5.0),
}


@dataclass
class Settings:
    model: str = field(default_factory=_resolve_model)
    daily_budget_eur: float = field(default_factory=_resolve_budget)
    shopify_store: str = field(default_factory=lambda: os.environ.get("SHOPIFY_STORE", ""))
    shopify_token: str = field(default_factory=lambda: os.environ.get("SHOPIFY_ADMIN_TOKEN", ""))
    mollie_api_key: str = field(default_factory=lambda: os.environ.get("MOLLIE_API_KEY", ""))
    telegram_bot_token: str = field(default_factory=lambda: os.environ.get("TELEGRAM_BOT_TOKEN", ""))
    telegram_owner_chat_id: str = field(
        default_factory=lambda: os.environ.get("TELEGRAM_OWNER_CHAT_ID", "")
    )
    # Public channel the content pipeline auto-posts to (bot must be admin).
    telegram_channel_id: str = field(
        default_factory=lambda: os.environ.get("TELEGRAM_CHANNEL_ID", "")
    )
    # Where the audit log and spend counters live.
    state_dir: Path = field(
        default_factory=lambda: Path(os.environ.get("CHOKCHOK_STATE_DIR", "var"))
    )

    def price_for_model(self) -> tuple[float, float]:
        return MODEL_PRICES_EUR.get(self.model, MODEL_PRICES_EUR[DEFAULT_MODEL])
