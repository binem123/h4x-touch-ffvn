#!/usr/bin/env python3
import os
import shutil
import subprocess
import zipfile
from pathlib import Path

ROOT = Path.cwd()
XAPK = ROOT / "nebula" / "source" / "nebula_touch_1.3.3.xapk"
WORK = ROOT / "nebula-step14"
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

res = dec / "res"
dollar = [f for f in res.rglob("*") if f.is_file() and "$" in f.name]
note("dollar res files: %d" % len(dollar))
renames = []
for src in dollar:
    old_name = src.name
    new_name = old_name.replace("$", "")
    dst = src.with_name(new_name)
    if dst.exists():
        # both exist; make unique suffix
        stem = Path(new_name).stem
        suf = Path(new_name).suffix
        i = 1
        while dst.exists():
            dst = src.with_name("%s_%d%s" % (stem, i, suf))
            i += 1
        new_name = dst.name
    src.rename(dst)
    renames.append((old_name, new_name))
    renames.append((src.stem, dst.stem))
note("sample renames: %s" % renames[:10])
# replace references in all text res files
changed = 0
for f in res.rglob("*"):
    if not f.is_file() or f.suffix not in (".xml", ".txt"):
        continue
    try:
        t = f.read_text(encoding="utf-8", errors="replace")
    except Exception:
        continue
    if "$" not in t:
        continue
    nt = t
    for old, new in renames:
        if "$" in old:
            nt = nt.replace(old, new)
    if nt != t:
        f.write_text(nt, encoding="utf-8")
        changed += 1
note("changed res text files: %d" % changed)

out_apk = WORK / "built.apk"
p = subprocess.run(["apktool", "b", "--use-aapt2", str(dec), "-o", str(out_apk)],
                   stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True, errors="replace")
note("build rc=%s exists=%s" % (p.returncode, out_apk.exists()))
note("output tail:\n" + "\n".join((p.stdout or "").splitlines()[-25:]))
if out_apk.exists():
    with zipfile.ZipFile(out_apk) as z:
        names = z.namelist()
        note("apk entries: %d, resources.arsc=%s, classes.dex=%s, manifest=%s" % (
            len(names), "resources.arsc" in names, "classes.dex" in names, "AndroidManifest.xml" in names))

(REPORT / "step14_report.txt").write_text("\n".join(log) + "\n", encoding="utf-8")
if WORK.exists():
    shutil.rmtree(WORK, ignore_errors=True)
