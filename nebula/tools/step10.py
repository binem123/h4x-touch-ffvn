#!/usr/bin/env python3
import re
import shutil
import subprocess
import zipfile
from pathlib import Path

ROOT = Path.cwd()
XAPK = ROOT / "nebula" / "source" / "nebula_touch_1.3.3.xapk"
WORK = ROOT / "nebula-step10"
REPORT = ROOT / "nebula-report"
OUT = REPORT / "inspect10"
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

ids = {}
pub = dec / "res" / "values" / "public.xml"
if pub.exists():
    t = pub.read_text(encoding="utf-8", errors="replace")
    for m in re.finditer(r'<public type="id" name="([^"]+)" id="(0x[0-9a-fA-F]+)"', t):
        ids[m.group(1)] = m.group(2)
wanted_names = [
    "button_mode_nebula", "button_mode_dynamic", "button_mode_durable", "button_mode_advanced",
    "button_resolution_scale", "button_monitoring_info", "button_crosshair_assistant",
    "button_sensitivity", "button_orientation_lock", "button_show_coord", "button_show_touches",
    "button_clear_ram", "button_edit_keymap", "button_setting_general", "layout_menu_content",
    "layout_menu_bottom", "btn_space_graphics_reset", "spaceSharpSwitch", "spaceTextureSeek",
    "btn_add_credit", "btn_watch_ads", "button_activate",
]
wanted = {}
for n in wanted_names:
    if n in ids:
        wanted[n] = ids[n]
        note("id %s = %s" % (n, ids[n]))
    else:
        note("id %s not found" % n)

hex_to_name = {v.lower(): k for k, v in wanted.items()}
cands = {}
for f in (dec / "smali").rglob("*.smali"):
    if any(x in str(f) for x in ("ads_mobile_sdk", "/google/", "/pairix/", "/androidx/")):
        continue
    if f.stat().st_size > 3_500_000:
        continue
    try:
        t = f.read_text(encoding="utf-8", errors="replace")
    except Exception:
        continue
    hits = [name for h, name in hex_to_name.items() if h in t.lower() or h[2:] in t.lower()]
    if hits:
        cands[f.relative_to(dec / "smali").as_posix()] = sorted(set(hits))
        dst = OUT / f.name
        if not dst.exists():
            shutil.copyfile(f, dst)

note("candidate classes: " + repr(cands))
for rel in sorted(cands):
    f = dec / "smali" / rel
    t = f.read_text(encoding="utf-8", errors="replace")
    deps = []
    for key in ("NebulaUserService", "NebulaNative", "NebulaBinder", "NebulaIntNative", "cn0;",
                "pr;", "sessionMode", "exec(", "Settings$", "device_config", "setprop", "getprop"):
        if key in t:
            deps.append(key)
    note("%s deps=%s" % (rel, deps))

# grep for ANGLE/graphics commands in app smali
for key in ("angle", "ANGLE", "debug.hwui", "setprop", "getprop", "device_config",
            "surfaceflinger", "game_space", "sessionMode", "exec("):
    files = []
    for f in (dec / "smali").rglob("*.smali"):
        if any(x in str(f) for x in ("ads_mobile_sdk", "/google/", "org/chromium", "androidx/")):
            continue
        if f.stat().st_size > 2_000_000:
            continue
        try:
            t = f.read_text(encoding="utf-8", errors="replace")
        except Exception:
            continue
        if key in t:
            files.append(f.relative_to(dec / "smali").as_posix())
    note("key %s in %s" % (key, files[:60]))

(REPORT / "step10_report.txt").write_text("\n".join(log) + "\n", encoding="utf-8")
if WORK.exists():
    shutil.rmtree(WORK, ignore_errors=True)
