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


def all_texts(root):
    if root is None:
        return []
    return [n.attrib.get("text", "") for n in root.iter("node") if n.attrib.get("text")]


def find_text(root, label, contains=False):
    if root is None:
        return None
    for node in root.iter("node"):
        t = node.attrib.get("text", "")
        ok = (label in t) if contains else (t == label)
        if ok:
            m = re.match(r"\[(\d+),(\d+)\]\[(\d+),(\d+)\]", node.attrib.get("bounds", ""))
            if m:
                x1, y1, x2, y2 = map(int, m.groups())
                return (x1 + x2) // 2, (y1 + y2) // 2
    return None


def tap_label(label, scrolls=8):
    for attempt in range(scrolls + 1):
        root = dump_ui()
        pos = find_text(root, label)
        if pos:
            if pos[1] > 2160 and attempt < scrolls:
                adb("shell", "input", "swipe", 540, 1700, 540, 1100, 250)
                time.sleep(0.4)
                continue
            adb("shell", "input", "tap", pos[0], pos[1])
            print("tapped %s at %s" % (label, pos))
            return True
        adb("shell", "input", "swipe", 540, 1850, 540, 850, 250)
        time.sleep(0.4)
    print("not found:", label)
    return False


def wait_connected():
    for i in range(4):
        adb("shell", "settings", "put", "secure", "enabled_accessibility_services", SERVICE)
        adb("shell", "settings", "put", "secure", "accessibility_enabled", "1")
        time.sleep(1.5)
        root = dump_ui()
        texts = all_texts(root)
        connected = any("Đã kết nối" in t for t in texts)
        print("connect try %d: connected=%s texts=%s" % (
            i + 1, connected,
            [t for t in texts if "Trợ năng" in t or "kết nối" in t or "Chưa bật" in t][:4]))
        if connected:
            return True
    return False


def main():
    adb("shell", "am", "start", "-n", PKG + "/.AutoClickActivity")
    time.sleep(2)
    if not wait_connected():
        print("FAIL: accessibility service not connected")
        return 1
    adb("logcat", "-c")

    if not tap_label("Hiện nút AUTO trên game", scrolls=8):
        print("FAIL: cannot find show AUTO button")
        return 1
    for _ in range(4):
        adb("shell", "input", "swipe", 540, 800, 540, 1900, 200)
    time.sleep(0.5)

    if not tap_label("Đặt vị trí trên game", scrolls=4):
        print("FAIL: cannot tap set position")
        return 1
    time.sleep(1.5)
    adb("shell", "input", "swipe", 540, 1160, 340, 750, 600)
    time.sleep(1.6)
    _, prelogs = adb("logcat", "-d", "-s", "H4XAutoClick:D")
    print("---- pre-hold logs ----")
    print(prelogs.strip() or "(none)")
    if "picker saved x=" not in prelogs:
        print("FAIL: target position not saved")
        return 1

    adb("logcat", "-c")
    # tìm đúng tâm nút AUTO từ dumpsys window (overlay nhỏ, không phải picker 168x168)
    _, wd = adb("shell", "dumpsys", "window", "windows")
    hold_x, hold_y = 120, 410
    blocks = wd.split("Window #")
    cands = []
    for b in blocks:
        if "com.h4x.touch" not in b:
            continue
        first = b.splitlines()[0] if b.splitlines() else ""
        m = re.search(r"mFrame=\[(\d+),(\d+)\]\[(\d+),(\d+)\]", b)
        if not m:
            continue
        x1, y1, x2, y2 = map(int, m.groups())
        w, h = x2 - x1, y2 - y1
        print("WINDOW:", first[:110], "frame=", (x1, y1, x2, y2), "size=", (w, h))
        if 0 < w < 400 and 0 < h < 400 and not (abs(w - h) < 8):
            cands.append(((x1 + x2) // 2, (y1 + y2) // 2))
    if cands:
        hold_x, hold_y = cands[-1]
    print("holding AUTO at", (hold_x, hold_y))
    adb("shell", "input", "swipe", hold_x, hold_y, hold_x + 3, hold_y, 900)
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
