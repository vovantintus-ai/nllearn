import tempfile
import unittest
from pathlib import Path

from chokchok.adapters import MockMollie, MockShopify, MockTelegram
from chokchok.agents.digest import DigestAgent
from chokchok.agents.support import SupportAgent, ESCALATION_NOTE
from chokchok.brain import FakeBrain
from chokchok.guardrails import AuditLog


class DigestDryRunTest(unittest.TestCase):
    def test_digest_reaches_telegram_with_real_numbers(self):
        with tempfile.TemporaryDirectory() as tmp:
            audit = AuditLog(Path(tmp))
            telegram = MockTelegram()
            agent = DigestAgent(FakeBrain(audit), MockShopify(), MockMollie(), telegram, audit)
            text = agent.run()
            self.assertEqual(len(telegram.sent), 1)
            # Facts are computed in code, not by the model: 2 paid orders, 80.40 EUR.
            self.assertIn("80.4", text)
            self.assertTrue((Path(tmp) / "audit.jsonl").exists())


class SupportDryRunTest(unittest.TestCase):
    def test_normal_question_gets_draft(self):
        with tempfile.TemporaryDirectory() as tmp:
            audit = AuditLog(Path(tmp))
            agent = SupportAgent(FakeBrain(audit), audit)
            reply = agent.draft_reply("Podoydet li snail mucin dlya zhirnoy kozhi?")
            self.assertIn("dry-run:support", reply)

    def test_skin_reaction_always_escalates(self):
        with tempfile.TemporaryDirectory() as tmp:
            audit = AuditLog(Path(tmp))
            agent = SupportAgent(FakeBrain(audit), audit)
            reply = agent.draft_reply("У меня аллергия и сыпь после вашего тонера!")
            self.assertEqual(reply, ESCALATION_NOTE)


if __name__ == "__main__":
    unittest.main()
