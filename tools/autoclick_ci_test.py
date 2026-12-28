#!/usr/bin/env python3
"""Test AutoClick Macro trên emulator: đặt vị trí, hiện nút AUTO, chạm để bật spam, chạm lại để tắt."""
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


def find_touchscreen():
    rc, out = adb("shell", "getevent", "-pl")
    if rc != 0 or not out.strip():
        print("getevent failed:", rc, out[:500])
        return None
    blocks = re.split(r"(?m)^add device \d+: ", out)
    candidates = []
    for b in blocks[1:]:
        lines = b.splitlines()
        if not lines:
            continue
        path = lines[0].strip()
        dev = {"path": path, "name": "", "max_x": 0, "max_y": 0,
               "slot": False, "tracking": False, "btn": False,
               "pressure": False, "pressure_max": 0, "direct": False}
        for ln in lines:
            if "name:" in ln:
                dev["name"] = ln.split("name:", 1)[1].strip().strip('"')
            if "INPUT_PROP_DIRECT" in ln:
                dev["direct"] = True
            if "ABS_MT_POSITION_X" in ln:
                m = re.search(r"max (\d+)", ln)
                if m:
                    dev["max_x"] = int(m.group(1))
            if "ABS_MT_POSITION_Y" in ln:
                m = re.search(r"max (\d+)", ln)
                if m:
                    dev["max_y"] = int(m.group(1))
            if "ABS_MT_SLOT" in ln:
                dev["slot"] = True
            if "ABS_MT_TRACKING_ID" in ln:
                dev["tracking"] = True
            if "BTN_TOUCH" in ln:
                dev["btn"] = True
            if "ABS_MT_PRESSURE" in ln:
                dev["pressure"] = True
                m = re.search(r"max (\d+)", ln)
                if m:
                    dev["pressure_max"] = int(m.group(1))
        if dev["max_x"] > 0 and dev["max_y"] > 0:
            candidates.append(dev)
    print("touch candidates:", [(c["path"], c["name"], c["max_x"], c["max_y"], c["direct"],
                                 c["slot"], c["tracking"], c["btn"])
                                for c in candidates])
    for c in candidates:
        if c["name"].lower().endswith("_1") and "touch" in c["name"].lower():
            return c
    for c in candidates:
        if c["direct"] and "touch" in c["name"].lower():
            return c
    for c in candidates:
        if "touch" in c["name"].lower():
            return c
    return candidates[0] if candidates else None


def screen_size():
    rc, out = adb("shell", "wm", "size")
    sizes = re.findall(r"(\d+)x(\d+)", out)
    if not sizes:
        return 1080, 2400
    w, h = sizes[-1]
    return int(w), int(h)


def send_raw(dev, events):
    script = "; ".join("sendevent %s %d %d %d" % (dev["path"], t, c, v)
                       for (t, c, v) in events)
    rc, out = adb("shell", script)
    if rc != 0 or out.strip():
        print("sendevent result:", rc, out.strip())


def raw_down(dev, x, y):
    sw, sh = screen_size()
    rx = int(round(x * dev["max_x"] / float(sw)))
    ry = int(round(y * dev["max_y"] / float(sh)))
    ev = []
    if dev["slot"]:
        ev.append((3, 47, 0))
    if dev["tracking"]:
        ev.append((3, 57, 1))
    ev.append((3, 53, rx))
    ev.append((3, 54, ry))
    if dev["pressure"] and dev["pressure_max"] > 0:
        ev.append((3, 58, dev["pressure_max"] // 2))
    if dev["btn"]:
        ev.append((1, 330, 1))
    ev.append((0, 0, 0))
    print("raw touch down screen=%s,%s raw=%s,%s dev=%s" % (x, y, rx, ry, dev["path"]))
    send_raw(dev, ev)


def raw_up(dev):
    ev = []
    if dev["tracking"]:
        ev.append((3, 57, -1))
    if dev["btn"]:
        ev.append((1, 330, 0))
    ev.append((0, 0, 0))
    print("raw touch up")
    send_raw(dev, ev)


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
    rects = re.findall(r"bubble rect x=(-?\d+) y=(-?\d+) w=(\d+) h=(\d+)", prelogs)
    if rects:
        bx, by, bw, bh = map(int, rects[-1])
        hold_x, hold_y = bx + bw // 2, by + bh // 2
        print("bubble rect:", (bx, by, bw, bh))
    else:
        hold_x, hold_y = 120, 445
    print("tapping AUTO at", (hold_x, hold_y))
    adb("root")
    time.sleep(1.5)
    adb("wait-for-device")
    _, uid = adb("shell", "id")
    print("adb id:", uid.strip())
    dev = find_touchscreen()
    if dev:
        print("chosen touchscreen:", dev)
        raw_down(dev, hold_x, hold_y)
        time.sleep(0.12)
        raw_up(dev)
        time.sleep(1.5)
    else:
        print("no raw touchscreen; falling back to input swipe")
        adb("shell", "input", "swipe", hold_x, hold_y, hold_x + 2, hold_y, 100)
        time.sleep(1.5)
    _, logs = adb("logcat", "-d", "-s", "H4XAutoClick:D")
    print("---- H4XAutoClick logs after tap ----")
    print(logs.strip())
    starts = re.findall(r"start target=(-?\d+),(-?\d+) duration=([0-9.]+) interval=([0-9.]+) toggle=(\w+)", logs)
    if not starts:
        print("FAIL: tap did not start auto click")
        return 1
    # Chạm lại nút AUTO để tắt hết.
    if dev:
        raw_down(dev, hold_x, hold_y)
        time.sleep(0.08)
        raw_up(dev)
    else:
        adb("shell", "input", "swipe", hold_x, hold_y, hold_x + 2, hold_y, 80)
    time.sleep(0.8)
    _, logs = adb("logcat", "-d", "-s", "H4XAutoClick:D")
    print("---- H4XAutoClick logs after stop tap ----")
    print(logs.strip())
    stops = re.findall(r"stop done=(\d+) cancel=(\d+)", logs)
    ok = False
    if stops:
        done, cancel = int(stops[-1][0]), int(stops[-1][1])
        print("stops=%s" % (stops,))
        ok = done + cancel > 0 and done >= 20
        if done < 20:
            print("FAIL: too few completed taps (%d)" % done)
    else:
        print("FAIL: second tap on AUTO did not stop auto click")
    adb("logcat", "-c")
    time.sleep(1.0)
    _, logs2 = adb("logcat", "-d", "-s", "H4XAutoClick:D")
    print("---- logs while idle ----")
    print(logs2.strip() or "(none)")
    if logs2.strip():
        print("FAIL: still tapping while not touched")
        ok = False
    if not ok:
        print("FAIL: tap-to-toggle did not produce completed taps")
        return 1
    print("PASS: tap = auto click on, tap again = off")
    return 0


if __name__ == "__main__":
    sys.exit(main())
