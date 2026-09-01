#!/usr/bin/env bash
# One-time cloud deploy of the Dauwlab owner Telegram bot on a Linux VM.
# The bot uses only the Python standard library — no pip install needed.
#
# Prereqs on the VM: python3, git.  Run as a sudo-capable user.
#   1) sudo apt-get update && sudo apt-get install -y python3 git   # Debian/Ubuntu
#   2) create chok-chok/.env with the token (see step below)
#   3) bash deploy.sh
set -euo pipefail

REPO="https://github.com/vovantintus-ai/nllearn.git"
BRANCH="claude/identity-capabilities-26g10p"
DEST="/opt/chokchok/nllearn"

sudo mkdir -p /opt/chokchok
if [ ! -d "$DEST/.git" ]; then
  sudo git clone "$REPO" "$DEST"
fi
cd "$DEST"
sudo git fetch origin "$BRANCH"
sudo git checkout "$BRANCH"
sudo git pull --ff-only origin "$BRANCH"

ENV_FILE="$DEST/chok-chok/.env"
if [ ! -f "$ENV_FILE" ]; then
  echo ""
  echo "!! ОСТАНОВКА: сначала создай $ENV_FILE"
  echo "   Пример: cp $DEST/chok-chok/.env.example $ENV_FILE  затем впиши:"
  echo "     TELEGRAM_BOT_TOKEN=...   (из чата с BotFather)"
  echo "     TELEGRAM_OWNER_CHAT_ID=520307569,6879979960"
  echo "   .env в git НЕ коммитится (там секрет)."
  exit 1
fi

sudo cp "$DEST/chok-chok/deploy/chokchok-bot.service" /etc/systemd/system/chokchok-bot.service
sudo systemctl daemon-reload
sudo systemctl enable chokchok-bot
sudo systemctl restart chokchok-bot
sleep 3
sudo systemctl status chokchok-bot --no-pager -l | head -20
echo ""
echo "Готово. Логи: journalctl -u chokchok-bot -f"
