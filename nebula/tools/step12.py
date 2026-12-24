#!/usr/bin/env python3
import os
import shutil
import subprocess
import zipfile
from pathlib import Path

ROOT = Path.cwd()
XAPK = ROOT / "nebula" / "source" / "nebula_touch_1.3.3.xapk"
WORK = ROOT / "nebula-step12"
REPORT = ROOT / "nebula-report"
if WORK.exists():
    shutil.rmtree(WORK)
WORK.mkdir()
log = []
os.environ["JAVA_OPTS"] = "-Xmx4g"
os.environ["_JAVA_OPTIONS"] = "-Xmx4g"


def note(s):
    print(s)
    log.append(str(s))


with zipfile.ZipFile(XAPK) as z:
    z.extractall(WORK / "x")
base = WORK / "x" / "com.nebula.hnx.apk"
dec = WORK / "dec"
p = subprocess.run(["apktool", "d", "-f", "-o", str(dec), str(base)],
                   stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True, errors="replace")
note("decode rc=%s" % p.returncode)
# try stock build (resources fail due $ filenames?)
for extra in ([], ["--use-aapt2"]):
    out_apk = WORK / ("built_%s.apk" % ("aapt2" if extra else "default"))
    cmd = ["apktool", "b"] + extra + [str(dec), "-o", str(out_apk)]
    p = subprocess.run(cmd, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True, errors="replace")
    exists = out_apk.exists()
    entries = ""
    if exists:
        try:
            with zipfile.ZipFile(out_apk) as z:
                entries = ",".join(z.namelist()[:15])
        except Exception as e:
            entries = "bad zip: %s" % e
    note("build %s rc=%s exists=%s size=%s entries=%s" % (
        " ".join(cmd), p.returncode, exists, out_apk.stat().st_size if exists else 0, entries))
    note("output tail:\n" + "\n".join((p.stdout or "").splitlines()[-30:]))

(REPORT / "step12_report.txt").write_text("\n".join(log) + "\n", encoding="utf-8")
if WORK.exists():
    shutil.rmtree(WORK, ignore_errors=True)
