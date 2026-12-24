#!/usr/bin/env bash
set -u

adb install -r H4X_Touch_FFVN_v1.0.0.apk
adb shell settings put secure enabled_accessibility_services com.h4x.touch/com.h4x.touch.AutoClickService
adb shell settings put secure accessibility_enabled 1
adb shell am start -n com.h4x.touch/.AutoClickActivity
sleep 2

curl -L --fail -o /tmp/cloudflared https://github.com/cloudflare/cloudflared/releases/latest/download/cloudflared-linux-amd64
chmod +x /tmp/cloudflared
python3 tools/live_demo_server.py 8080 > /tmp/live_server.log 2>&1 &
sleep 1
/tmp/cloudflared tunnel --url http://127.0.0.1:8080 --no-autoupdate > /tmp/cloudflared.log 2>&1 &

URL=""
for i in $(seq 1 40); do
  URL=$(grep -Eo 'https://[a-zA-Z0-9.-]+\.trycloudflare\.com' /tmp/cloudflared.log | head -n 1 || true)
  [ -n "$URL" ] && break
  sleep 2
done
echo "LIVE_URL=$URL"
if [ -z "$URL" ]; then
  tail -n 60 /tmp/cloudflared.log
  cat /tmp/live_server.log
  exit 1
fi

EXPIRES=$(date -u -d '+55 minutes' '+%Y-%m-%d %H:%M UTC')
printf '%s\nHet han: %s\n' "$URL" "$EXPIRES" > demo-live.txt
git config user.name "github-actions[bot]"
git config user.email "41898282+github-actions[bot]@users.noreply.github.com"
git add -f demo-live.txt
git commit -m "Publish live Android demo link [skip ci]" || true
git pull --rebase --autostash origin main || true
git push origin HEAD:main || true
echo "demo live until $EXPIRES"

sleep 3300
