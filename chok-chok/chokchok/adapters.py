"""Adapters to the store's external services: Shopify, Mollie, Telegram.

Each real adapter speaks the service's HTTP API via the standard library
(no extra dependencies). Each has a Mock twin so the whole system runs in
dry-run mode with zero keys and zero cost.
"""

from __future__ import annotations

import json
import urllib.parse
import urllib.request
from dataclasses import dataclass


def _get_json(url: str, headers: dict[str, str]) -> dict:
    request = urllib.request.Request(url, headers=headers)
    with urllib.request.urlopen(request, timeout=30) as response:
        return json.load(response)


@dataclass
class Order:
    order_id: str
    total_eur: float
    items: list[str]
    status: str


# --- Shopify -----------------------------------------------------------------

class ShopifyAdapter:
    """Read orders from the Shopify Admin REST API."""

    API_VERSION = "2025-07"

    def __init__(self, store: str, token: str):
        self.store = store
        self.token = token

    def recent_orders(self) -> list[Order]:
        url = (
            f"https://{self.store}/admin/api/{self.API_VERSION}/orders.json"
            "?status=any&limit=50"
        )
        data = _get_json(url, {"X-Shopify-Access-Token": self.token})
        return [
            Order(
                order_id=str(order["id"]),
                total_eur=float(order.get("total_price", 0)),
                items=[line.get("title", "?") for line in order.get("line_items", [])],
                status=order.get("financial_status", "unknown"),
            )
            for order in data.get("orders", [])
        ]


class MockShopify:
    def recent_orders(self) -> list[Order]:
        return [
            Order("1001", 47.90, ["COSRX Snail Mucin Essence", "Beauty of Joseon SPF"], "paid"),
            Order("1002", 32.50, ["Anua Heartleaf Toner"], "paid"),
            Order("1003", 61.00, ["Chok-Chok routine set: dry skin"], "pending"),
        ]


# --- Mollie ------------------------------------------------------------------

@dataclass
class Payment:
    payment_id: str
    amount_eur: float
    status: str


class MollieAdapter:
    """Read payments from the Mollie API."""

    def __init__(self, api_key: str):
        self.api_key = api_key

    def recent_payments(self) -> list[Payment]:
        data = _get_json(
            "https://api.mollie.com/v2/payments?limit=50",
            {"Authorization": f"Bearer {self.api_key}"},
        )
        return [
            Payment(
                payment_id=p["id"],
                amount_eur=float(p["amount"]["value"]),
                status=p["status"],
            )
            for p in data.get("_embedded", {}).get("payments", [])
        ]


class MockMollie:
    def recent_payments(self) -> list[Payment]:
        return [
            Payment("tr_a1", 47.90, "paid"),
            Payment("tr_a2", 32.50, "paid"),
            Payment("tr_a3", 61.00, "open"),
        ]


# --- Telegram ----------------------------------------------------------------

class TelegramAdapter:
    """Send messages to the owner's private Telegram chat via the Bot API."""

    def __init__(self, bot_token: str, chat_id: str):
        self.bot_token = bot_token
        self.chat_id = chat_id

    def send(self, text: str) -> None:
        # chat_id may hold several owners, comma-separated: notify each one.
        recipients = [c.strip() for c in str(self.chat_id or "").split(",") if c.strip()]
        for recipient in recipients:
            payload = urllib.parse.urlencode({"chat_id": recipient, "text": text}).encode()
            request = urllib.request.Request(
                f"https://api.telegram.org/bot{self.bot_token}/sendMessage", data=payload
            )
            with urllib.request.urlopen(request, timeout=30):
                pass


class MockTelegram:
    def __init__(self):
        self.sent: list[str] = []

    def send(self, text: str) -> None:
        self.sent.append(text)
        print("--- Telegram (dry-run) ---")
        print(text)


class TelegramChannel:
    """Publish content to a public Telegram channel (bot must be an admin).

    Text-only posts use sendMessage; when a media URL is given, sendPhoto /
    sendVideo carry the creative with the caption.
    """

    def __init__(self, bot_token: str, channel_id: str):
        self.bot_token = bot_token
        self.channel_id = channel_id

    def _api(self, method: str, params: dict) -> None:
        # channel_id may be a public channel OR a comma-separated list of owner
        # chats (fallback when no channel exists): deliver to each target.
        targets = [c.strip() for c in str(self.channel_id or "").split(",") if c.strip()]
        for target in targets:
            data = urllib.parse.urlencode({"chat_id": target, **params}).encode()
            request = urllib.request.Request(
                f"https://api.telegram.org/bot{self.bot_token}/{method}", data=data
            )
            with urllib.request.urlopen(request, timeout=30):
                pass

    def post(self, text: str, photo_url: str = "", video_url: str = "") -> None:
        if video_url:
            self._api("sendVideo", {"video": video_url, "caption": text})
        elif photo_url:
            self._api("sendPhoto", {"photo": photo_url, "caption": text})
        else:
            self._api("sendMessage", {"text": text})


class MockTelegramChannel:
    def __init__(self):
        self.posted: list[dict] = []

    def post(self, text: str, photo_url: str = "", video_url: str = "") -> None:
        self.posted.append({"text": text, "photo": photo_url, "video": video_url})
        print("--- Telegram channel (dry-run) ---")
        print((video_url and f"[video {video_url}] ") or (photo_url and f"[photo {photo_url}] ") or "")
        print(text)
