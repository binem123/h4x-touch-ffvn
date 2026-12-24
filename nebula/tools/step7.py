#!/usr/bin/env python3
import re
import shutil
import subprocess
import zipfile
from pathlib import Path

ROOT = Path.cwd()
XAPK = ROOT / "nebula" / "source" / "nebula_touch_1.3.3.xapk"
WORK = ROOT / "nebula-step7"
REPORT = ROOT / "nebula-report"
OUT = REPORT / "inspect7"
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
if not (dec / "res").exists():
    note("no res dir")
else:
    # dump all strings resources
    all_strings = []
    hits = []
    pat = re.compile(r"module|modul|full.?screen|fullscreen|full_screen|toàn màn hình|toan man hinh|layar penuh|full", re.I)
    for f in sorted((dec / "res").glob("values*/strings.xml")):
        txt = f.read_text(encoding="utf-8", errors="replace")
        all_strings.append("==== %s (default=%s) ====" % (f.parent.name, True))
        for line in txt.splitlines():
            all_strings.append(line)
            if pat.search(line):
                hits.append(f.parent.name + ": " + line.strip())
    (OUT / "all_strings.txt").write_text("\n".join(all_strings), encoding="utf-8")
    note("=== string hits (%d) ===\n%s" % (len(hits), "\n".join(hits[:400])))
    # layouts/ids with module/full
    lhits = []
    for f in (dec / "res").rglob("*.xml"):
        try:
            t = f.read_text(encoding="utf-8", errors="replace")
        except Exception:
            continue
        if re.search(r"module|full_?screen|fullscreen", f.name, re.I):
            lhits.append(str(f.relative_to(dec / "res")) + " [filename]")
        for m in re.finditer(r'android:id="@\+id/([^"]*(?:module|full|screen)[^"]*)"', t, re.I):
            lhits.append("%s: id=%s" % (f.relative_to(dec / "res"), m.group(1)))
        for m in re.finditer(r'<string name="([^"]+)">([^<]*)</string>', t):
            if pat.search(m.group(2)):
                lhits.append("%s: string %s = %s" % (f.relative_to(dec / "res"), m.group(1), m.group(2)))
    note("=== layout/id hits (%d) ===\n%s" % (len(lhits), "\n".join(lhits[:400])))
    # copy candidate layouts
    for f in (dec / "res").rglob("*.xml"):
        if re.search(r"module|full|screen", f.name, re.I) and "layout" in str(f):
            dst = OUT / ("layout_" + f.name)
            shutil.copyfile(f, dst)

if (dec / "smali").exists():
    shits = []
    pat2 = re.compile(r"module|full.?screen", re.I)
    for f in (dec / "smali").rglob("*.smali"):
        try:
            t = f.read_text(encoding="utf-8", errors="replace")
        except Exception:
            continue
        if pat2.search(t):
            for line in t.splitlines():
                if pat2.search(line) and ("const-string" in line or "->" in line and "method" not in line.lower()):
                    shits.append("%s: %s" % (f.relative_to(dec / "smali"), line.strip()))
                    if len(shits) > 300:
                        break
        if len(shits) > 300:
            break
    note("=== smali hits (%d) ===\n%s" % (len(shits), "\n".join(shits[:300])))

(REPORT / "step7_report.txt").write_text("\n".join(log) + "\n", encoding="utf-8")
if WORK.exists():
    shutil.rmtree(WORK, ignore_errors=True)
