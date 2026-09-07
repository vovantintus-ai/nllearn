import tempfile
import unittest
from pathlib import Path

from chokchok.guardrails import BudgetExceededError, ClaimFilter, SpendTracker


class ClaimFilterTest(unittest.TestCase):
    def setUp(self):
        self.claims = ClaimFilter()

    def test_blocks_medical_claims(self):
        for text in [
            "Deze serum geneest acne binnen een week!",
            "This cream cures eczema.",
            "Эта сыворотка лечит акне навсегда.",
        ]:
            self.assertFalse(self.claims.check(text).ok, text)

    def test_allows_compliant_marketing(self):
        for text in [
            "Vermindert het uiterlijk van roodheid.",
            "Helps reduce the appearance of pores.",
            "Уменьшает видимость покраснений и увлажняет кожу.",
        ]:
            self.assertTrue(self.claims.check(text).ok, text)

    def test_escalates_skin_reactions_and_disputes(self):
        self.assertTrue(self.claims.needs_human("Ik heb uitslag gekregen van de toner!"))
        self.assertTrue(self.claims.needs_human("У меня аллергия после крема, что делать?"))
        self.assertTrue(self.claims.needs_human("I will open a chargeback."))
        self.assertFalse(self.claims.needs_human("Waar is mijn bestelling #1002?"))


class SpendTrackerTest(unittest.TestCase):
    def test_hard_stop_when_budget_spent(self):
        with tempfile.TemporaryDirectory() as tmp:
            tracker = SpendTracker(Path(tmp), daily_budget_eur=0.01)
            tracker.check()  # fresh day: fine
            # One big call: 1M input + 1M output at (5, 25) EUR/M = 30 EUR.
            cost = tracker.record(1_000_000, 1_000_000, (5.0, 25.0))
            self.assertAlmostEqual(cost, 30.0)
            with self.assertRaises(BudgetExceededError):
                tracker.check()


if __name__ == "__main__":
    unittest.main()
