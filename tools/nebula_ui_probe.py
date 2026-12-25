#!/usr/bin/env python3
"""Scroll Nebula EULA, accept, open Settings -> AutoClick Macro with strict timeouts."""
import re
import subprocess
import sys
import time
import xml.etree.ElementTree as ET

TRACE = open("nebula_probe_trace.txt", "w", encoding="utf-8")


def log(msg):
    print(msg, flush=True)
    TRACE.write(str(msg) + "\n")
    TRACE.flush()


def adb(*args, binary=False, timeout=12):
    try:
        p = subprocess.run(["adb"] + [str(a) for a in args], stdout=subprocess.PIPE,
                           stderr=subprocess.STDOUT, timeout=timeout)
        if binary:
            return p.stdout or b""
        return p.returncode, (p.stdout or b"").decode("utf-8", "replace")
    except subprocess.TimeoutExpired:
        log("adb timeout: %s" % (args,))
        return b"" if binary else (1, "")
    except Exception as e:
        log("adb error: %s %s" % (args, e))
        return b"" if binary else (1, "")


def dump_ui():
    adb("shell", "uiautomator", "dump", "/sdcard/ui.xml", timeout=15)
    _, xml = adb("exec-out", "cat", "/sdcard/ui.xml", timeout=8)
    if "<hierarchy" not in xml:
        return None
    try:
        return ET.fromstring(xml)
    except Exception:
        return None


def nodes(root):
    out = []
    if root is None:
        return out
    for n in root.iter("node"):
        text = (n.attrib.get("text") or "").strip()
        desc = (n.attrib.get("content-desc") or "").strip()
        label = text or desc
        if not label:
            continue
        mm = re.match(r"\[(\d+),(\d+)\]\[(\d+),(\d+)\]", n.attrib.get("bounds", ""))
        bounds = tuple(map(int, mm.groups())) if mm else None
        clickable = n.attrib.get("clickable") == "true"
        out.append({"label": label, "bounds": bounds, "clickable": clickable})
    return out


def find(root, names):
    ns = nodes(root)
    for name in names:
        low = name.lower()
        for item in ns:
            if item["label"].lower() == low:
                return item
        for item in ns:
            if low in item["label"].lower():
                return item
    return None


def tap(item):
    if not item or not item["bounds"]:
        return False
    b = item["bounds"]
    x = (b[0] + b[2]) // 2
    y = (b[1] + b[3]) // 2
    log("tap %s at %d,%d" % (item["label"], x, y))
    adb("shell", "input", "tap", x, y, timeout=8)
    return True


def shot(name):
    data = adb("exec-out", "screencap", "-p", binary=True, timeout=15)
    with open(name, "wb") as f:
        f.write(data)
    log("saved %s %d" % (name, len(data)))


def report(root, tag):
    ns = nodes(root)
    log("%s texts=%s" % (tag, [x["label"] for x in ns][:60]))
    log("%s clickable=%s" % (tag, [x["label"] for x in ns if x["clickable"]][:30]))


def main():
    time.sleep(1)
    root = dump_ui()
    report(root, "START")
    hit = find(root, ["Accept Terms and Conditions"])
    if not hit:
        log("Accept button not visible yet, scrolling EULA to bottom")
        for i in range(16):
            adb("shell", "input", "swipe", 540, 1850, 540, 500, 250, timeout=8)
            time.sleep(0.25)
        time.sleep(0.5)
        root = dump_ui()
        report(root, "BOTTOM")
        shot("nebula_eula_bottom.png")
        hit = find(root, ["Accept Terms and Conditions", "Accept"])
    if hit:
        tap(hit)
        time.sleep(4.0)
    root = dump_ui()
    report(root, "AFTER_ACCEPT")
    shot("nebula_main.png")

    hit = find(root, ["settings", "cài đặt", "setting"])
    if hit:
        tap(hit)
        time.sleep(3.0)
        root = dump_ui()
        report(root, "SETTINGS")
        shot("nebula_settings.png")
    else:
        log("Settings entry not found")

    hit = find(root, ["autoclick macro", "auto click macro", "autoclick"])
    if hit:
        tap(hit)
        time.sleep(3.0)
        root = dump_ui()
        report(root, "AUTOCLICK")
        shot("nebula_autoclick.png")
    else:
        log("AutoClick Macro row not found")
    return 0


if __name__ == "__main__":
    sys.exit(main())
