"""The agents' brain: a thin wrapper over the Claude API.

Every call goes through the SpendTracker (hard daily budget) and is written
to the AuditLog. FakeBrain is the dry-run twin: deterministic output, zero
network, zero cost.
"""

from __future__ import annotations

from .config import Settings
from .guardrails import AuditLog, SpendTracker


class ClaudeBrain:
    def __init__(self, settings: Settings, spend: SpendTracker, audit: AuditLog):
        import anthropic  # deferred so dry-run works without the package

        self.client = anthropic.Anthropic()
        self.settings = settings
        self.spend = spend
        self.audit = audit

    def ask(self, agent: str, system: str, user: str) -> str:
        self.spend.check()  # raises BudgetExceededError when the day's cap is spent
        response = self.client.messages.create(
            model=self.settings.model,
            max_tokens=16000,
            system=[{"type": "text", "text": system, "cache_control": {"type": "ephemeral"}}],
            messages=[{"role": "user", "content": user}],
        )
        if response.stop_reason == "refusal":
            self.audit.record(agent, "llm_refusal", request_id=response._request_id)
            return ""
        cost = self.spend.record(
            response.usage.input_tokens,
            response.usage.output_tokens,
            self.settings.price_for_model(),
        )
        self.audit.record(
            agent,
            "llm_call",
            model=self.settings.model,
            cost_eur=round(cost, 5),
            input_tokens=response.usage.input_tokens,
            output_tokens=response.usage.output_tokens,
        )
        return next((b.text for b in response.content if b.type == "text"), "")


class FakeBrain:
    """Dry-run brain: echoes a deterministic summary of what it was asked."""

    def __init__(self, audit: AuditLog):
        self.audit = audit

    def ask(self, agent: str, system: str, user: str) -> str:
        self.audit.record(agent, "llm_call_dry_run")
        return f"[dry-run:{agent}] {user[:400]}"
