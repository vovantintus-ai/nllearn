import tempfile
import unittest
from pathlib import Path

from chokchok.guardrails import AuditLog
from chokchok.ownerbot import OwnerBot, format_product, load_catalog


class _SilentBot(OwnerBot):
    """OwnerBot with the network replaced by a recorder."""

    def __init__(self, owner_chat_id, audit):
        super().__init__("test-token", owner_chat_id, audit)
        self.outbox = []

    def _call(self, method, **params):
        self.outbox.append((method, params))
        return {"ok": True, "result": []}


class CatalogTest(unittest.TestCase):
    def test_catalog_has_twelve_complete_products(self):
        products = load_catalog()["products"]
        self.assertEqual(len(products), 12)
        for product in products:
            for field in ("brand", "name", "category", "price_eur", "why", "link", "bol"):
                self.assertTrue(product.get(field), f"{product['name']}: missing {field}")
        self.assertIn("€", format_product(products[0]))


class OwnerOnlyTest(unittest.TestCase):
    def _bot(self, owner):
        tmp = tempfile.mkdtemp()
        return _SilentBot(owner, AuditLog(Path(tmp)))

    def test_stranger_is_ignored_silently(self):
        bot = self._bot(owner="111")
        bot.handle("999", "/catalog")
        self.assertEqual(bot.outbox, [])

    def test_owner_gets_catalog(self):
        bot = self._bot(owner="111")
        bot.handle("111", "/catalog")
        # Intro message + one card per product.
        self.assertEqual(len(bot.outbox), 13)

    def test_unclaimed_bot_only_answers_start(self):
        bot = self._bot(owner="")
        bot.handle("222", "/catalog")
        self.assertEqual(bot.outbox, [])
        bot.handle("222", "/start")
        self.assertEqual(len(bot.outbox), 1)
        self.assertIn("222", bot.outbox[0][1]["text"])


if __name__ == "__main__":
    unittest.main()
