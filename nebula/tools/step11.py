#!/usr/bin/env python3
import re
import shutil
import subprocess
import zipfile
from pathlib import Path

ROOT = Path.cwd()
XAPK = ROOT / "nebula" / "source" / "nebula_touch_1.3.3.xapk"
WORK = ROOT / "nebula-step11"
REPORT = ROOT / "nebula-report"
OUT = REPORT / "inspect11"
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
p = subprocess.run(["apktool", "d", "-r", "-f", "-o", str(dec), str(base)],
                   stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True, errors="replace", timeout=1800)
note("apktool rc=%s" % p.returncode)
for rel in ["gb0.smali", "yn1.smali", "cd1.smali", "f40.smali", "tb0.smali"]:
    f = dec / "smali" / rel
    if not f.exists():
        note("missing " + rel)
        continue
    dst = OUT / rel
    shutil.copyfile(f, dst)
    t = f.read_text(encoding="utf-8", errors="replace")
    note("=== %s size=%d ===" % (rel, f.stat().st_size))
    for line in t.splitlines():
        if re.search(r"const-string|invoke-.*(?:NebulaUserService|Runtime|ProcessBuilder|Settings\$|NebulaIntNative|NebulaNative|cn0|pr;)|\.method", line):
            if "const-string" in line:
                continue
            note(line.strip()[:240])
    if rel in ("gb0.smali", "yn1.smali"):
        keys = [l.strip() for l in t.splitlines() if "const-string" in l]
        note("strings(%d): %s" % (len(keys), "\n".join(keys[:200])))

(REPORT / "step11_report.txt").write_text("\n".join(log) + "\n", encoding="utf-8")
if WORK.exists():
    shutil.rmtree(WORK, ignore_errors=True)
