#!/usr/bin/env python3
import re
import shutil
import subprocess
import zipfile
from pathlib import Path

ROOT = Path.cwd()
XAPK = ROOT / "nebula" / "source" / "nebula_touch_1.3.3.xapk"
WORK = ROOT / "nebula-step8"
REPORT = ROOT / "nebula-report"
OUT = REPORT / "inspect8"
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
# gather all split apks' resources too? just base
base = WORK / "x" / "com.nebula.hnx.apk"
dec = WORK / "dec"
p = subprocess.run(["apktool", "d", "-f", "-o", str(dec), str(base)],
                   stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True, errors="replace", timeout=1800)
note("apktool rc=%s" % p.returncode)

pat = re.compile(r"module|modul|full.?screen|fullscreen|toàn màn hình|toan man hinh|layar penuh|\bfull\b", re.I)
xml_hits = []
for f in (dec / "res").rglob("*.xml"):
    try:
        t = f.read_text(encoding="utf-8", errors="replace")
    except Exception:
        continue
    for line in t.splitlines():
        if pat.search(line):
            xml_hits.append("%s: %s" % (f.relative_to(dec / "res"), line.strip()[:300]))
note("=== XML hits (%d) ===\n%s" % (len(xml_hits), "\n".join(xml_hits[:500])))

layouts = sorted((dec / "res" / "layout").glob("*.xml")) if (dec / "res" / "layout").exists() else []
note("=== layouts (%d) ===\n%s" % (len(layouts), "\n".join(x.name for x in layouts)))
# dump text attributes for app layouts
texts = []
for f in layouts:
    t = f.read_text(encoding="utf-8", errors="replace")
    for m in re.finditer(r'android:(?:text|hint|contentDescription)="([^"]+)"', t):
        v = m.group(1)
        if not v.startswith("@") or "module" in v.lower() or "full" in v.lower():
            texts.append("%s: %s" % (f.name, v))
note("=== layout texts (%d) ===\n%s" % (len(texts), "\n".join(texts[:600])))

# search all smali const-string values broadly (app only)
sm_hits = []
spat = re.compile(r"module|modul|full.?screen|fullscreen|toàn|toan man|penuh|\bfull\b", re.I)
for f in (dec / "smali").rglob("*.smali"):
    if "ads_mobile_sdk" in str(f) or "/google/" in str(f) or "/pairip/" in str(f):
        continue
    try:
        t = f.read_text(encoding="utf-8", errors="replace")
    except Exception:
        continue
    for line in t.splitlines():
        if "const-string" in line and spat.search(line):
            sm_hits.append("%s: %s" % (f.relative_to(dec / "smali"), line.strip()[:300]))
note("=== smali const-string hits (%d) ===\n%s" % (len(sm_hits), "\n".join(sm_hits[:500])))

(REPORT / "step8_report.txt").write_text("\n".join(log) + "\n", encoding="utf-8")
if WORK.exists():
    shutil.rmtree(WORK, ignore_errors=True)
