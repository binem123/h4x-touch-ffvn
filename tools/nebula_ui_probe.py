#!/usr/bin/env python3
"""Walk through Nebula Touch onboarding/EULA, then open Settings -> AutoClick Macro."""
import subprocess
import sys
import time
import xml.etree.ElementTree as ET


def adb(*args, binary=False, timeout=30):
    p = subprocess.run(["adb"] + [str(a) for a in args], stdout=subprocess.PIPE,
                       stderr=subprocess.STDOUT, timeout=timeout)
    if binary:
        return p.stdout or b""
    return p.returncode, (p.stdout or b"").decode("utf-8", "replace")


def dump_ui():
    adb("shell", "uiautomator", "dump", "/sdcard/ui.xml")
    _, xml = adb("exec-out", "cat", "/sdcard/ui.xml")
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
        m = None
        import re
        mm = re.match(r"\[(\d+),(\d+)\]\[(\d+),(\d+)\]", n.attrib.get("bounds", ""))
        if mm:
            m = tuple(map(int, mm.groups()))
        out.append((label, m))
    return out


def texts(root):
    return [x[0] for x in nodes(root)]


def find(root, names):
    ns = nodes(root)
    for name in names:
        low = name.lower()
        for label, bounds in ns:
            if label.lower() == low:
                return label, bounds
        for label, bounds in ns:
            if low in label.lower():
                return label, bounds
    return None


def tap(bounds):
    if not bounds:
        return False
    x = (bounds[0] + bounds[2]) // 2
    y = (bounds[1] + bounds[3]) // 2
    adb("shell", "input", "tap", x, y)
    return True


def shot(name):
    data = adb("exec-out", "screencap", "-p", binary=True)
    with open(name, "wb") as f:
        f.write(data)
    print("saved", name, len(data), flush=True)


def log(msg):
    print(msg, flush=True)


def main():
    labels_tap = ["allow", "agree", "accept", "i agree", "agree & continue",
                  "continue", "get started", "next", "skip", "got it", "ok", "done", "start"]
    root = None
    for step in range(18):
        root = dump_ui()
        ts = texts(root)
        log("STEP %d texts: %s" % (step, ts[:60]))
        if find(root, ["AutoClick Macro"]):
            log("found AutoClick Macro in UI")
            shot("nebula_settings.png")
            break
        hit = find(root, labels_tap)
        if hit:
            log("tap %s" % (hit,))
            tap(hit[1])
            time.sleep(2.5)
            continue
        # scroll EULA / onboarding
        adb("shell", "input", "swipe", 540, 1850, 540, 650, 300)
        time.sleep(1.0)

    root = dump_ui()
    ts = texts(root)
    log("AFTER LOOP texts: %s" % ts[:80])
    shot("nebula_last.png")

    if not find(root, ["AutoClick Macro"]):
        hit = find(root, ["settings", "cài đặt", "setting", "menu", "more"])
        if hit:
            log("open settings via %s" % (hit,))
            tap(hit[1])
            time.sleep(3.0)
            root = dump_ui()
            log("SETTINGS texts: %s" % texts(root)[:80])
            shot("nebula_settings.png")
        else:
            log("settings entry not found")

    if root is not None:
        hit = find(root, ["autoclick macro", "auto click macro", "autoclick"])
        if hit:
            log("tap %s" % (hit,))
            tap(hit[1])
            time.sleep(3.0)
            root = dump_ui()
            log("AUTOCLICK texts: %s" % texts(root)[:80])
            shot("nebula_autoclick.png")
        else:
            log("AutoClick Macro row not found")
    return 0


if __name__ == "__main__":
    sys.exit(main())
