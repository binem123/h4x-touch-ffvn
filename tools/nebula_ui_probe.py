#!/usr/bin/env python3
"""Walk through Nebula Touch onboarding/EULA, then open Settings -> AutoClick Macro."""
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
        mm = re.match(r"\[(\d+),(\d+)\]\[(\d+),(\d+)\]", n.attrib.get("bounds", ""))
        bounds = tuple(map(int, mm.groups())) if mm else None
        clickable = n.attrib.get("clickable") == "true"
        cls = n.attrib.get("class", "")
        out.append({"label": label, "bounds": bounds, "clickable": clickable, "cls": cls})
    return out


def texts(root):
    return [x["label"] for x in nodes(root)]


def find(root, names, clickable_only=False):
    ns = nodes(root)
    if clickable_only:
        ns = [x for x in ns if x["clickable"]]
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
    adb("shell", "input", "tap", x, y)
    return True


def shot(name):
    data = adb("exec-out", "screencap", "-p", binary=True)
    with open(name, "wb") as f:
        f.write(data)
    log("saved %s %d" % (name, len(data)))


def main():
    labels = ["agree", "accept", "i agree", "agree & continue", "continue",
              "allow", "get started", "skip", "got it", "ok", "done", "next"]
    root = None
    for step in range(24):
        root = dump_ui()
        ns = nodes(root)
        ts = [x["label"] for x in ns]
        clicks = [x["label"] for x in ns if x["clickable"]]
        log("STEP %d clickable=%s texts=%s" % (step, clicks[:30], ts[:30]))
        if find(root, ["AutoClick Macro"]):
            log("found AutoClick Macro in UI")
            shot("nebula_settings.png")
            break
        hit = find(root, labels, clickable_only=True)
        if hit:
            log("tap clickable %s" % (hit,))
            tap(hit)
            time.sleep(2.5)
            continue
        adb("shell", "input", "swipe", 540, 1850, 540, 650, 300)
        time.sleep(1.0)

    root = dump_ui()
    log("AFTER LOOP texts=%s" % texts(root)[:60])
    shot("nebula_last.png")

    if not find(root, ["AutoClick Macro"]):
        hit = find(root, ["settings", "cài đặt", "setting", "menu", "more"])
        if hit:
            log("open settings via %s" % (hit,))
            tap(hit)
            time.sleep(3.0)
            root = dump_ui()
            log("SETTINGS texts=%s" % texts(root)[:60])
            log("SETTINGS clickable=%s" % [x["label"] for x in nodes(root) if x["clickable"]][:30])
            shot("nebula_settings.png")
        else:
            log("settings entry not found")

    if root is not None:
        hit = find(root, ["autoclick macro", "auto click macro", "autoclick"])
        if hit:
            log("tap %s" % (hit,))
            tap(hit)
            time.sleep(3.0)
            root = dump_ui()
            log("AUTOCLICK texts=%s" % texts(root)[:60])
            shot("nebula_autoclick.png")
        else:
            log("AutoClick Macro row not found")
    return 0


if __name__ == "__main__":
    sys.exit(main())
