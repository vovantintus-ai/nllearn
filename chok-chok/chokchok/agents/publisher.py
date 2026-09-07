"""Channel publisher: posts a creative to the public Telegram channel.

Hard rule: the channel is public, so every post passes the ClaimFilter first.
A creative carrying a forbidden medical claim is dropped and logged, never
published — same guardrail the content agent uses before a script is approved.
"""

from __future__ import annotations

from ..guardrails import ClaimFilter


class ChannelPublisher:
    name = "publisher"

    def __init__(self, channel, audit, claims: ClaimFilter | None = None):
        self.channel = channel
        self.audit = audit
        self.claims = claims or ClaimFilter()

    def publish(self, text: str, photo_url: str = "", video_url: str = "") -> bool:
        check = self.claims.check(text)
        if not check.ok:
            self.audit.record(self.name, "publish_blocked", violations=check.violations)
            return False
        self.channel.post(text, photo_url=photo_url, video_url=video_url)
        self.audit.record(
            self.name, "published", length=len(text), media=bool(photo_url or video_url)
        )
        return True
