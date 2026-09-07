import tempfile
import unittest
from pathlib import Path

from chokchok.adapters import MockTelegramChannel
from chokchok.agents.publisher import ChannelPublisher
from chokchok.guardrails import AuditLog


class ChannelPublisherTest(unittest.TestCase):
    def _pub(self):
        channel = MockTelegramChannel()
        audit = AuditLog(Path(tempfile.mkdtemp()))
        return ChannelPublisher(channel, audit), channel

    def test_clean_creative_is_posted(self):
        pub, channel = self._pub()
        ok = pub.publish("De virale Koreaanse SPF ☀️ #kbeautynl", photo_url="https://x/p.jpg")
        self.assertTrue(ok)
        self.assertEqual(len(channel.posted), 1)
        self.assertEqual(channel.posted[0]["photo"], "https://x/p.jpg")

    def test_forbidden_claim_never_reaches_channel(self):
        pub, channel = self._pub()
        ok = pub.publish("Dit masker geneest acne binnen een week")
        self.assertFalse(ok)
        self.assertEqual(channel.posted, [])


if __name__ == "__main__":
    unittest.main()
