"""Customer-support agent: drafts replies within EU-law guardrails.

Every draft passes the ClaimFilter (no medical claims about cosmetics) and
an escalation check (skin reactions and disputes always go to a human).
Phase 1 produces drafts; wiring it to live chat channels is phase 2+.
"""

from __future__ import annotations

from ..guardrails import ClaimFilter

SUPPORT_SYSTEM = """\
You are the customer-support assistant of Chok-Chok, a Dutch online store
for Korean skincare. Answer in the customer's language (Dutch, English or
Russian).

Hard rules (EU law and store policy):
- Always begin by disclosing you are an AI assistant, in one short phrase.
- Cosmetics are not medicine: NEVER claim a product cures, treats or heals
  any condition. You may say "helps reduce the appearance of".
- Never diagnose skin conditions; for medical questions advise seeing a
  doctor or pharmacist.
- EU customers have a 14-day right of withdrawal - explain it plainly when
  asked about returns.
- If you are not sure, say a human colleague will follow up - do not guess
  about order specifics you were not given.
Keep replies short, warm and concrete.
"""

ESCALATION_NOTE = (
    "[ЭСКАЛАЦИЯ ЧЕЛОВЕКУ] Вопрос касается реакции кожи или спора — "
    "по правилам системы отвечает владелец, не бот."
)


class SupportAgent:
    name = "support"

    def __init__(self, brain, audit):
        self.brain = brain
        self.audit = audit
        self.claims = ClaimFilter()

    def draft_reply(self, customer_message: str) -> str:
        if self.claims.needs_human(customer_message):
            self.audit.record(self.name, "escalated", reason="skin_reaction_or_dispute")
            return ESCALATION_NOTE

        draft = self.brain.ask(self.name, SUPPORT_SYSTEM, customer_message, max_tokens=800)
        check = self.claims.check(draft)
        if not check.ok:
            # A forbidden claim slipped through: never send it, escalate.
            self.audit.record(self.name, "claim_blocked", violations=check.violations)
            return ESCALATION_NOTE
        self.audit.record(self.name, "reply_drafted", length=len(draft))
        return draft
