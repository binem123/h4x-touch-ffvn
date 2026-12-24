#!/usr/bin/env python3
import glob
import os
import re
import shutil
import subprocess
import zipfile
from pathlib import Path

ROOT = Path.cwd()
XAPK = ROOT / "nebula" / "source" / "nebula_touch_1.3.3.xapk"
WORK = ROOT / "nebula-step13"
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


note("android.jar candidates: %s" % glob.glob("/usr/local/lib/android/sdk/platforms/*/android.jar"))
note("d8 candidates: %s" % glob.glob("/usr/local/lib/android/sdk/build-tools/*/d8"))
note("javac: %s" % shutil.which("javac"))

with zipfile.ZipFile(XAPK) as z:
    z.extractall(WORK / "x")
base = WORK / "x" / "com.nebula.hnx.apk"
dec = WORK / "dec"
p = subprocess.run(["apktool", "d", "-f", "-o", str(dec), str(base)],
                   stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True, errors="replace")
note("decode rc=%s" % p.returncode)

# find $ files and references
dollar_files = []
for f in dec.rglob("*"):
    if "$" in f.name:
        dollar_files.append(str(f.relative_to(dec)))
note("dollar files (%d): %s" % (len(dollar_files), dollar_files[:80]))

refs = []
for f in (dec / "res").rglob("*.xml"):
    t = f.read_text(encoding="utf-8", errors="replace")
    if "$" in t:
        for line in t.splitlines():
            if "$" in line:
                refs.append("%s: %s" % (f.relative_to(dec), line.strip()[:200]))
note("xml refs with $ (%d): %s" % (len(refs), refs[:80]))

# rename all dollar files to remove $
rename_map = {}
for rel in dollar_files:
    src = dec / rel
    if not src.exists():
        continue
    new_name = src.name.replace("$", "")
    dst = src.with_name(new_name)
    if not dst.exists():
        src.rename(dst)
    rename_map[src.name] = new_name
    # also patch public.xml name attributes and xml references
for f in dec.rglob("*"):
    if f.is_file() and f.suffix in (".xml", ".yml") and f.stat().st_size < 8_000_000:
        try:
            t = f.read_text(encoding="utf-8", errors="replace")
        except Exception:
            continue
        if "$" not in t:
            continue
        nt = t
        for old, new in rename_map.items():
            nt = nt.replace(old, new)
        if nt != t:
            f.write_text(nt, encoding="utf-8")

out_apk = WORK / "built.apk"
p = subprocess.run(["apktool", "b", "--use-aapt2", str(dec), "-o", str(out_apk)],
                   stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True, errors="replace")
note("build rc=%s exists=%s" % (p.returncode, out_apk.exists()))
note("output tail:\n" + "\n".join((p.stdout or "").splitlines()[-25:]))
if out_apk.exists():
    with zipfile.ZipFile(out_apk) as z:
        names = z.namelist()
        note("apk entries: %d, has resources.arsc=%s classes.dex=%s AndroidManifest=%s" % (
            len(names), "resources.arsc" in names, "classes.dex" in names, "AndroidManifest.xml" in names))
        note("res entries sample: %s" % [n for n in names if n.startswith("res/")][:10])

(REPORT / "step13_report.txt").write_text("\n".join(log) + "\n", encoding="utf-8")
if WORK.exists():
    shutil.rmtree(WORK, ignore_errors=True)
