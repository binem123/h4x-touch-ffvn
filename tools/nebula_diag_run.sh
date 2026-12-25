#!/usr/bin/env bash
set -u

adb shell getprop ro.product.cpu.abilist
adb shell settings put global hide_error_dialogs 1 || true
(adb install-multiple -r nx/com.nebula.hnx.apk nx/config.armeabi_v7a.apk nx/config.arm64_v8a.apk nx/config.en.apk nx/config.fr.apk nx/config.mdpi.apk || true) > nebula_install.txt 2>&1
cat nebula_install.txt
adb shell appops set com.nebula.hnx SYSTEM_ALERT_WINDOW allow || true
adb shell pm grant com.nebula.hnx android.permission.POST_NOTIFICATIONS || true
adb shell cmd deviceidle whitelist +com.nebula.hnx || true
adb shell appops set com.nebula.hnx REQUEST_IGNORE_BATTERY_OPTIMIZATIONS allow || true
adb shell am start -n com.nebula.hnx/com.nebula.hnx.activity.MainActivity || true
sleep 8

timeout 150 python3 tools/nebula_ui_probe.py || true

adb shell dumpsys activity activities | grep -E "com.nebula|mResumedActivity" > nebula_dumpsys.txt || true
PID=$(adb shell pidof com.nebula.hnx | tr -d '\r')
echo "PID=$PID"
adb logcat -d -t 4000 > nebula_full_logcat.txt || true
grep -E "FATAL EXCEPTION|AndroidRuntime|com.nebula|pairip|Resources|ClassNotFound|UnsatisfiedLink|ANR in" nebula_full_logcat.txt > nebula_logcat.txt || true
if [ -n "$PID" ]; then adb logcat -d --pid=$PID > nebula_app_logcat.txt || true; fi
tail -n 100 nebula_logcat.txt || true
