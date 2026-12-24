#!/usr/bin/env python3
"""Test AutoClick Macro trên emulator: đặt vị trí, hiện nút AUTO, giữ để spam, nhả để tắt."""
import re
import subprocess
import sys
import time
import xml.etree.ElementTree as ET

PKG = "com.h4x.touch"
SERVICE = "com.h4x.touch/com.h4x.touch.AutoClickService"


def adb(*args, check=False, timeout=60):
    p = subprocess.run(["adb"] + [str(a) for a in args], stdout=subprocess.PIPE,
                       stderr=subprocess.STDOUT, text=True, errors="replace", timeout=timeout)
    if check and p.returncode != 0:
        print("ADB FAIL:", args, p.stdout)
    return p.returncode, p.stdout or ""


def dump_ui():
    adb("shell", "uiautomator", "dump", "/sdcard/ui.xml")
    rc, xml = adb("shell", "cat", "/sdcard/ui.xml")
    if rc != 0 or not xml.strip():
        return None
    try:
        return ET.fromstring(xml)
    except Exception as e:
        print("xml parse error:", e)
        return None


def find_text(root, label):
    if root is None:
        return None
    for node in root.iter("node"):
        t = node.attrib.get("text", "")
        if t == label:
            m = re.match(r"\[(\d+),(\d+)\]\[(\d+),(\d+)\]", node.attrib.get("bounds", ""))
            if m:
                x1, y1, x2, y2 = map(int, m.groups())
                return (x1 + x2) // 2, (y1 + y2) // 2
    return None


def tap_label(label, scrolls=5):
    for i in range(scrolls + 1):
        root = dump_ui()
        pos = find_text(root, label)
        if pos:
            adb("shell", "input", "tap", pos[0], pos[1])
            print("tapped %s at %s" % (label, pos))
            return True
        if i < scrolls:
            adb("shell", "input", "swipe", 540, 1850, 540, 850, 250)
            time.sleep(0.4)
    print("not found:", label)
    return False


def main():
    adb("logcat", "-c")
    adb("shell", "am", "force-stop", PKG)
    adb("shell", "settings", "put", "secure", "enabled_accessibility_services", SERVICE)
    adb("shell", "settings", "put", "secure", "accessibility_enabled", "1")
    time.sleep(2)
    rc, dump = adb("shell", "dumpsys", "accessibility")
    print("accessibility has service:", "AutoClickService" in dump)
    adb("shell", "am", "start", "-n", PKG + "/.AutoClickActivity")
    time.sleep(2)

    if not tap_label("Đặt vị trí trên game"):
        print("FAIL: cannot tap set position")
        return 1
    time.sleep(1.5)
    # kéo vòng ngắm từ giữa màn hình (540,1200) về (340,800)
    adb("shell", "input", "swipe", 540, 1200, 340, 800, 600)
    time.sleep(1.0)
    _, log = adb("logcat", "-d", "-t", "200")
    print("after drag logcat has saved-toast:", "Đã lưu vị trí bấm" in log)

    if not tap_label("Tắt tâm ngắm", scrolls=2):
        print("WARN: cannot tap turn off picker (continue)")
    time.sleep(0.5)
    if not tap_label("Hiện nút AUTO trên game", scrolls=6):
        print("FAIL: cannot tap show AUTO")
        return 1
    time.sleep(1.5)

    adb("logcat", "-c")
    # giữ nút AUTO ở mặc định (x≈42..193, y≈367..454) khoảng 900ms
    adb("shell", "input", "swipe", 120, 410, 120, 410, 900)
    time.sleep(1.2)
    _, logs = adb("logcat", "-d", "-s", "H4XAutoClick:D")
    print("---- H4XAutoClick logs after hold ----")
    print(logs.strip())
    starts = re.findall(r"start target=(-?\d+),(-?\d+) duration=([0-9.]+) interval=([0-9.]+) toggle=(\w+)", logs)
    stops = re.findall(r"stop done=(\d+) cancel=(\d+)", logs)
    ok = False
    if starts and stops:
        done, cancel = int(stops[-1][0]), int(stops[-1][1])
        print("starts=%s stops=%s" % (starts, stops))
        ok = done + cancel > 0 and done > 0
    # test không chạm thì tắt hẳn: đợi thêm, không được có thêm start/stop
    adb("logcat", "-c")
    time.sleep(1.0)
    _, logs2 = adb("logcat", "-d", "-s", "H4XAutoClick:D")
    print("---- logs while idle ----")
    print(logs2.strip() or "(none)")
    if logs2.strip():
        print("FAIL: still tapping while not touched")
        ok = False
    if not ok:
        print("FAIL: hold-to-spam did not produce completed taps")
        return 1
    print("PASS: hold = auto click, release = off")
    return 0


if __name__ == "__main__":
    sys.exit(main())
