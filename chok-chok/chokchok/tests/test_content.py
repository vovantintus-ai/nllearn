import tempfile
import unittest
from pathlib import Path

from chokchok.agents.content import ContentAgent
from chokchok.brain import FakeBrain
from chokchok.guardrails import AuditLog, ClaimFilter


class _BadBrain:
    """Brain that produces a forbidden medical claim."""

    def ask(self, agent, system, user, max_tokens=1024):
        return "Хук: Эта сыворотка лечит акне за неделю!\nПодпись: чудо-крем."


class ContentAgentTest(unittest.TestCase):
    def test_dry_run_produces_compliant_scripts(self):
        with tempfile.TemporaryDirectory() as tmp:
            audit = AuditLog(Path(tmp))
            scripts = ContentAgent(FakeBrain(audit), audit).generate(2)
            self.assertEqual(len(scripts), 2)
            claims = ClaimFilter()
            for script in scripts:
                self.assertTrue(claims.check(script).ok, script)

    def test_forbidden_claim_never_passes(self):
        with tempfile.TemporaryDirectory() as tmp:
            audit = AuditLog(Path(tmp))
            scripts = ContentAgent(_BadBrain(), audit).generate(1)
            self.assertEqual(scripts, [])


if __name__ == "__main__":
    unittest.main()
