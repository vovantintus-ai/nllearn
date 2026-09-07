"""Chok-Chok: agent system running an automated K-beauty dropshipping store."""

import sys as _sys

# Cyrillic output must survive Windows' legacy cp1252 console. Force UTF-8 on
# the standard streams so digests, scripts and Telegram dry-run prints don't
# raise UnicodeEncodeError when the bot runs on the owner's PC.
for _stream in (_sys.stdout, _sys.stderr):
    _reconfigure = getattr(_stream, "reconfigure", None)
    if _reconfigure is not None:
        try:
            _reconfigure(encoding="utf-8")
        except (ValueError, OSError):
            pass

__version__ = "0.1.0"
