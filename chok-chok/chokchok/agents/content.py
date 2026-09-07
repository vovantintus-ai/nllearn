"""Content agent: daily short-video scripts for TikTok/Reels (ladder step 0).

Money starts with attention: this agent produces ready-to-shoot scripts and
captions for the store's channels. Every script passes the ClaimFilter -
a script with a forbidden medical claim is dropped and logged, never
published. Posting is manual in phase 1 (TikTok's posting API requires an
approved app); automation of publishing is a later phase.
"""

from __future__ import annotations

from ..guardrails import ClaimFilter

CONTENT_SYSTEM = """\
You write short-video scripts (TikTok/Instagram Reels) for Chok-Chok, a
Dutch online store for Korean skincare, aimed at a Netherlands audience.

For each requested script produce, in Russian (the owner translates/records):
1. Хук (первые 2 секунды, одна фраза);
2. Сценарий на 20-30 секунд (3-5 коротких реплик);
3. Подпись + 5 хэштегов (микс NL/EN, например #koreanskincare #kbeautynl).

Hard rules:
- Cosmetics are not medicine: never claim a product cures/treats/heals
  anything ("уменьшает видимость покраснений" - ok, "лечит акне" - never);
- No fabricated numbers, studies or before/after promises;
- Formats that work: разбор состава, "рутина до 50 евро", ошибки в уходе,
  сравнение люкс vs K-beauty.
Separate scripts with a line containing only "---".
"""


class ContentAgent:
    name = "content"

    def __init__(self, brain, audit):
        self.brain = brain
        self.audit = audit
        self.claims = ClaimFilter()

    def generate(self, count: int = 2, topic_hint: str = "") -> list[str]:
        prompt = f"Напиши {count} сценария(ев)."
        if topic_hint:
            prompt += f" Тема/повод: {topic_hint}"
        raw = self.brain.ask(
            self.name, CONTENT_SYSTEM, prompt, max_tokens=min(4000, 500 + 700 * max(1, count))
        )
        scripts = [part.strip() for part in raw.split("---") if part.strip()]

        approved: list[str] = []
        for script in scripts:
            check = self.claims.check(script)
            if check.ok:
                approved.append(script)
            else:
                # Never let a forbidden claim reach a public channel.
                self.audit.record(self.name, "script_blocked", violations=check.violations)
        self.audit.record(
            self.name, "scripts_generated", requested=count, approved=len(approved)
        )
        return approved
