import tempfile
import unittest
from pathlib import Path

from chokchok.guardrails import AuditLog
from chokchok.ownerbot import OwnerBot, format_product, load_catalog, split_message


class _SilentBot(OwnerBot):
    """OwnerBot with the network replaced by a recorder."""

    def __init__(self, owner_chat_id, audit):
        super().__init__("test-token", owner_chat_id, audit)
        self.outbox = []

    def _call(self, method, **params):
        self.outbox.append((method, params))
        return {"ok": True, "result": []}


class CatalogTest(unittest.TestCase):
    def test_catalog_products_complete(self):
        products = load_catalog()["products"]
        self.assertGreaterEqual(len(products), 24)  # expanded by demand; grows over time
        for product in products:
            for field in ("brand", "name", "category", "price_eur", "why", "link", "bol"):
                self.assertTrue(product.get(field), f"{product['name']}: missing {field}")
        self.assertIn("€", format_product(products[0]))


class RunForeverStartupTest(unittest.TestCase):
    """Regression: run_forever must not reference a renamed attribute.

    Unit tests call handle() directly and never exercise run_forever, so an
    AttributeError there (e.g. self.owner_chat_id after the multi-owner rename)
    only shows up as a live crash-loop. This drives run_forever far enough to
    execute its startup line, then breaks the poll loop.
    """

    def test_startup_line_executes(self):
        import tempfile
        from pathlib import Path

        class _Bot(OwnerBot):
            def __init__(self):
                super().__init__("t", "111,222", AuditLog(Path(tempfile.mkdtemp())))
            def _call(self, method, **params):
                raise KeyboardInterrupt  # break the infinite loop after startup

        with self.assertRaises(KeyboardInterrupt):
            _Bot().run_forever()


class SplitMessageTest(unittest.TestCase):
    def test_short_text_is_one_chunk(self):
        self.assertEqual(split_message("привет"), ["привет"])

    def test_long_text_splits_under_limit(self):
        text = "\n".join(f"строка {i}" for i in range(2000))
        chunks = split_message(text, limit=4096)
        self.assertGreater(len(chunks), 1)
        self.assertTrue(all(len(c) <= 4096 for c in chunks))
        # No content lost.
        self.assertEqual("\n".join(chunks), text)

    def test_single_overlong_line_is_hard_split(self):
        chunks = split_message("x" * 10000, limit=4096)
        self.assertTrue(all(len(c) <= 4096 for c in chunks))
        self.assertEqual("".join(chunks), "x" * 10000)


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
        self.assertEqual(len(bot.outbox), 1 + len(load_catalog()["products"]))

    def test_two_owners_both_answered_stranger_ignored(self):
        bot = self._bot(owner="111,222")
        bot.handle("111", "/plan")
        bot.handle("222", "/plan")
        bot.handle("333", "/plan")  # stranger
        self.assertEqual(len(bot.outbox), 2)

    def test_unclaimed_bot_only_answers_start(self):
        bot = self._bot(owner="")
        bot.handle("222", "/catalog")
        self.assertEqual(bot.outbox, [])
        bot.handle("222", "/start")
        self.assertEqual(len(bot.outbox), 1)
        self.assertIn("222", bot.outbox[0][1]["text"])


if __name__ == "__main__":
    unittest.main()
