#!/usr/bin/env python3
import re
import shutil
import subprocess
import zipfile
from pathlib import Path

ROOT = Path.cwd()
XAPK = ROOT / "nebula" / "source" / "nebula_touch_1.3.3.xapk"
WORK = ROOT / "nebula-step9"
REPORT = ROOT / "nebula-report"
OUT = REPORT / "inspect9"
if WORK.exists():
    shutil.rmtree(WORK)
WORK.mkdir()
OUT.mkdir(parents=True, exist_ok=True)
log = []


def note(s):
    print(s)
    log.append(str(s))


with zipfile.ZipFile(XAPK) as z:
    z.extractall(WORK / "x")
base = WORK / "x" / "com.nebula.hnx.apk"
dec = WORK / "dec"
p = subprocess.run(["apktool", "d", "-f", "-o", str(dec), str(base)],
                   stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True, errors="replace", timeout=1800)
note("apktool rc=%s" % p.returncode)
# map strings
strings = {}
sp = dec / "res" / "values" / "strings.xml"
if sp.exists():
    t = sp.read_text(encoding="utf-8", errors="replace")
    for m in re.finditer(r'<string name="([^"]+)">(.*?)</string>', t, re.S):
        strings[m.group(1)] = m.group(2)

layouts = [
    "fragment_game.xml", "fragment_setting.xml", "fragment_game_space.xml", "fragment_account.xml",
    "fragment_activation.xml", "fragment_main.xml", "fragment_mapping_manager.xml",
    "overlay_floating_menu.xml", "overlay_settings_general.xml", "overlay_settings_sensitivity.xml",
    "overlay_settings_target.xml", "overlay_settings_trigger.xml", "overlay_settings_crosshair.xml",
    "overlay_settings_monitoring.xml", "overlay_mapping_editor.xml", "overlay_resolution_scale.xml",
    "overlay_resolution_confirm.xml", "dialog_open_game.xml", "dialog_display_quality.xml",
    "dialog_additional_settings.xml", "dialog_recharge_credit.xml", "item_display_quality_option.xml",
    "item_game_space.xml", "item_game.xml",
]
for name in layouts:
    f = dec / "res" / "layout" / name
    if not f.exists():
        note("missing layout " + name)
        continue
    shutil.copyfile(f, OUT / name)
    t = f.read_text(encoding="utf-8", errors="replace")
    items = []
    for m in re.finditer(r'<([A-Za-z0-9_.]+)([^>]*)>', t):
        tag, attrs = m.group(1), m.group(2)
        idm = re.search(r'android:id="@\+id/([^"]+)"', attrs)
        txtm = re.search(r'android:text="([^"]+)"', attrs)
        hintm = re.search(r'android:hint="([^"]+)"', attrs)
        def res(v):
            if v and v.startswith("@string/"):
                k = v.split("/", 1)[1]
                return "%s (%s)" % (k, strings.get(k, "?"))
            return v
        if idm or txtm or hintm:
            items.append("%s id=%s text=%s hint=%s" % (
                tag, idm.group(1) if idm else "-", res(txtm.group(1)) if txtm else "-",
                res(hintm.group(1)) if hintm else "-"))
    note("=== %s ===\n%s" % (name, "\n".join(items)))

splits = dec / "res" / "xml" / "splits0.xml"
if splits.exists():
    shutil.copyfile(splits, OUT / "splits0.xml")
    note("=== splits0.xml ===\n" + splits.read_text(encoding="utf-8", errors="replace")[:3000])

# list all string constants starting with "/" in app smali
eps = []
for f in (dec / "smali").rglob("*.smali"):
    if any(x in str(f) for x in ("ads_mobile_sdk", "/google/", "/pairip/", "org/chromium")):
        continue
    try:
        t = f.read_text(encoding="utf-8", errors="replace")
    except Exception:
        continue
    for m in re.finditer(r'const-string [^,]+, "(/[^"]+)"', t):
        eps.append("%s: %s" % (f.relative_to(dec / "smali"), m.group(1)))
note("=== endpoint-like strings ===\n" + "\n".join(sorted(set(eps))[:200]))

(REPORT / "step9_report.txt").write_text("\n".join(log) + "\n", encoding="utf-8")
if WORK.exists():
    shutil.rmtree(WORK, ignore_errors=True)
