"""Morning digest agent: orders + payments -> owner's Telegram.

Deterministic pipeline (workflow tier, not an open-ended agent): the code
gathers the facts, the model only turns them into a readable note. Numbers
never come from the model - they are computed here and inserted verbatim.
"""

from __future__ import annotations

DIGEST_SYSTEM = """\
You are the morning-digest writer for Chok-Chok, a small Dutch K-beauty
webshop. You receive verified facts (orders, payments, totals) and write a
short, warm, plain-text morning note to the owner in Russian.

Rules:
- Use ONLY the numbers given in the facts; never invent or extrapolate.
- 6 lines maximum. No markdown, no headers - it goes to Telegram.
- If something needs the owner's attention (pending payments, mismatches),
  say it in one clear line starting with "Внимание:".
"""


class DigestAgent:
    name = "digest"

    def __init__(self, brain, shopify, mollie, telegram, audit):
        self.brain = brain
        self.shopify = shopify
        self.mollie = mollie
        self.telegram = telegram
        self.audit = audit

    def gather_facts(self) -> dict:
        orders = self.shopify.recent_orders()
        payments = self.mollie.recent_payments()
        paid = [o for o in orders if o.status == "paid"]
        pending = [o for o in orders if o.status != "paid"]
        facts = {
            "orders_total": len(orders),
            "orders_paid": len(paid),
            "orders_pending": len(pending),
            "revenue_paid_eur": round(sum(o.total_eur for o in paid), 2),
            "payments_open": len([p for p in payments if p.status != "paid"]),
            "top_items": [item for order in paid for item in order.items][:5],
        }
        self.audit.record(self.name, "facts_gathered", **facts)
        return facts

    def run(self) -> str:
        facts = self.gather_facts()
        prompt = (
            "Facts for today's digest (verified, use verbatim):\n"
            f"- заказов всего: {facts['orders_total']}\n"
            f"- оплачено: {facts['orders_paid']} на {facts['revenue_paid_eur']} EUR\n"
            f"- ожидают оплаты: {facts['orders_pending']}\n"
            f"- незакрытых платежей в Mollie: {facts['payments_open']}\n"
            f"- покупали: {', '.join(facts['top_items']) or 'ничего'}\n"
        )
        text = self.brain.ask(self.name, DIGEST_SYSTEM, prompt, max_tokens=600)
        if not text:
            text = "Chok-Chok: дайджест не сформирован (см. журнал), цифры: " + prompt
        self.telegram.send(text)
        self.audit.record(self.name, "digest_sent", length=len(text))
        return text
