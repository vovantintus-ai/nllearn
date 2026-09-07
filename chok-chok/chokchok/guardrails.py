"""Hard safety rails every agent runs behind.

Three rails, per the business plan (Part IV, section 03):
- ClaimFilter: EU cosmetics law forbids medical claims about cosmetics
  (Regulation 1223/2009). Every outbound text passes through this filter.
- SpendTracker: a hard daily budget for Claude API spend. When the cap is
  hit, agents stop instead of spending more.
- AuditLog: append-only JSONL journal of every agent action, so any
  decision can be traced afterwards.
"""

from __future__ import annotations

import datetime as _dt
import json
import re
from dataclasses import dataclass
from pathlib import Path

# Medical-claim patterns in NL / EN / RU. Cosmetics may say "reduces the
# appearance of", never "cures/treats/heals a condition".
_FORBIDDEN_CLAIM_PATTERNS = [
    r"\bgenees\w*\b",          # nl: geneest, genezen
    r"\bmedicijn\w*\b",        # nl: medicine
    r"\bbehandelt\s+(acne|eczeem|psoriasis|rosacea)\b",
    r"\bcures?\b",
    r"\bheals?\s+(acne|eczema|psoriasis|rosacea)\b",
    r"\btreats?\s+(acne|eczema|psoriasis|rosacea)\b",
    r"\bлечит\b|\bвылечит\w*\b|\bизлечи\w*\b",
    r"\bдиагноз\w*\b",
    r"\bантибиотик\w*\b",
]

_ESCALATION_PATTERNS = [
    # Skin reactions and disputes always go to a human (plan: support agent).
    r"\ballergi\w*\b|\bаллерги\w*\b",
    r"\buitslag\b|\brash\b|\bсыпь\b|\bраздражени\w*\b|\bожог\w*\b",
    r"\bchargeback\b|\bgeschil\b|\bdispute\b|\bспор\b|\bсуд\w*\b",
]


@dataclass
class ClaimCheck:
    ok: bool
    violations: list[str]


class ClaimFilter:
    """Reject outbound text carrying forbidden medical claims."""

    def check(self, text: str) -> ClaimCheck:
        violations = [
            pattern
            for pattern in _FORBIDDEN_CLAIM_PATTERNS
            if re.search(pattern, text, flags=re.IGNORECASE)
        ]
        return ClaimCheck(ok=not violations, violations=violations)

    def needs_human(self, customer_text: str) -> bool:
        return any(
            re.search(pattern, customer_text, flags=re.IGNORECASE)
            for pattern in _ESCALATION_PATTERNS
        )


class BudgetExceededError(RuntimeError):
    """Raised when the daily API budget is spent; agents must stop."""


class SpendTracker:
    """Persistent per-day spend counter with a hard cap, stored on disk."""

    def __init__(self, state_dir: Path, daily_budget_eur: float):
        self.path = Path(state_dir) / "spend.json"
        self.daily_budget_eur = daily_budget_eur

    def _today(self) -> str:
        return _dt.date.today().isoformat()

    def _load(self) -> dict:
        try:
            data = json.loads(self.path.read_text(encoding="utf-8"))
        except (FileNotFoundError, ValueError):
            data = {}
        if data.get("day") != self._today():
            data = {"day": self._today(), "spent_eur": 0.0}
        return data

    def spent_today_eur(self) -> float:
        return float(self._load()["spent_eur"])

    def check(self) -> None:
        if self.spent_today_eur() >= self.daily_budget_eur:
            raise BudgetExceededError(
                f"Daily budget of {self.daily_budget_eur:.2f} EUR spent; stopping until tomorrow."
            )

    def record(self, input_tokens: int, output_tokens: int, prices_eur: tuple[float, float]) -> float:
        cost = (input_tokens * prices_eur[0] + output_tokens * prices_eur[1]) / 1_000_000
        data = self._load()
        data["spent_eur"] = float(data["spent_eur"]) + cost
        self.path.parent.mkdir(parents=True, exist_ok=True)
        self.path.write_text(json.dumps(data), encoding="utf-8")
        return cost


class AuditLog:
    """Append-only JSONL journal of agent actions."""

    def __init__(self, state_dir: Path):
        self.path = Path(state_dir) / "audit.jsonl"

    def record(self, agent: str, action: str, **details) -> None:
        entry = {
            "ts": _dt.datetime.now(_dt.timezone.utc).isoformat(),
            "agent": agent,
            "action": action,
            **details,
        }
        self.path.parent.mkdir(parents=True, exist_ok=True)
        with self.path.open("a", encoding="utf-8") as fh:
            fh.write(json.dumps(entry, ensure_ascii=False) + "\n")
