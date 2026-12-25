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

adb shell dumpsys activity activities | grep -E "com.nebula|AutoClickActivity|mResumedActivity" > nebula_dumpsys.txt || true
cat nebula_dumpsys.txt
if grep -q "AutoClickActivity" nebula_dumpsys.txt; then
  echo "SETTINGS_HOOK_OK"
else
  echo "SETTINGS_HOOK_MISSING"
fi

adb logcat -c
adb shell am start-foreground-service -n com.nebula.hnx/com.nebula.hnx.activity.service.MainForegroundService > nebula_fgs_log.txt 2>&1 || true
sleep 4
adb logcat -d -t 800 > nebula_fgs_full.txt || true
grep -E "MainForegroundService|MissingForegroundServiceType|AndroidRuntime|FATAL EXCEPTION|STOPPED" nebula_fgs_full.txt >> nebula_fgs_log.txt || true
cat nebula_fgs_log.txt

adb logcat -d -t 4000 > nebula_full_logcat.txt || true
grep -E "FATAL EXCEPTION|AndroidRuntime|com.nebula|pairip|Resources|ClassNotFound|UnsatisfiedLink|ANR in" nebula_full_logcat.txt > nebula_logcat.txt || true
tail -n 60 nebula_logcat.txt || true

fail=0
if ! grep -q "AutoClickActivity" nebula_dumpsys.txt; then
  echo "SETTINGS_HOOK_MISSING"
  fail=2
fi
if grep -qE "MissingForegroundServiceTypeException|FATAL EXCEPTION" nebula_fgs_log.txt; then
  echo "FGS_CRASH"
  fail=3
fi
exit $fail
