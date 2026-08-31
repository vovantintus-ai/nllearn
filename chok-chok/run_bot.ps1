# Chok-Chok owner Telegram bot launcher (Windows autostart).
# Runs `python -m chokchok bot` from the repo folder, restarting on crash.
# The bot reads secrets from chok-chok\.env (TELEGRAM_BOT_TOKEN required).

$ErrorActionPreference = "Stop"
$here = Split-Path -Parent $MyInvocation.MyCommand.Definition
Set-Location $here

$python = "C:\Python314\python.exe"
$logDir = Join-Path $here "var"
if (-not (Test-Path $logDir)) { New-Item -ItemType Directory -Path $logDir | Out-Null }
$log = Join-Path $logDir "bot.log"

while ($true) {
    # Rotate the log if it passes ~5 MB so it never grows unbounded.
    if ((Test-Path $log) -and ((Get-Item $log).Length -gt 5MB)) {
        Move-Item -Path $log -Destination "$log.1" -Force
    }
    $ts = Get-Date -Format "yyyy-MM-dd HH:mm:ss"
    Add-Content -Path $log -Value "[$ts] starting chokchok bot" -Encoding utf8
    try {
        & $python -m chokchok bot *>> $log
    } catch {
        Add-Content -Path $log -Value "[$ts] crashed: $_" -Encoding utf8
    }
    $ts = Get-Date -Format "yyyy-MM-dd HH:mm:ss"
    Add-Content -Path $log -Value "[$ts] bot exited; restarting in 10s" -Encoding utf8
    Start-Sleep -Seconds 10
}
