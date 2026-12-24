#!/usr/bin/env python3
import os
import shutil
import subprocess
import zipfile
from pathlib import Path

ROOT = Path.cwd()
XAPK = ROOT / "nebula" / "source" / "nebula_touch_1.3.3.xapk"
WORK = ROOT / "nebula-step15"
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

# --- rename $ resources ---
res = dec / "res"
renames = []
for src in [f for f in res.rglob("*") if f.is_file() and "$" in f.name]:
    old_name = src.name
    new_name = old_name.replace("$", "")
    dst = src.with_name(new_name)
    if dst.exists():
        stem = Path(new_name).stem
        suf = Path(new_name).suffix
        i = 1
        while dst.exists():
            dst = src.with_name("%s_%d%s" % (stem, i, suf))
            i += 1
        new_name = dst.name
    old_stem = src.stem
    new_stem = dst.stem
    src.rename(dst)
    renames.append((old_name, new_name))
    renames.append((old_stem, new_stem))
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
# log animator file
anim = res / "animator" / "design_appbar_state_list_animator.xml"
if anim.exists():
    note("animator: " + anim.read_text(encoding="utf-8", errors="replace")[:600])

# --- add missing attrs ---
attrs = res / "values" / "attrs.xml"
if attrs.exists():
    t = attrs.read_text(encoding="utf-8", errors="replace")
    add = ""
    for name in ("state_liftable", "state_lifted"):
        if ('name="%s"' % name) not in t:
            add += '    <attr name="%s" format="boolean" />\n' % name
    if add:
        t = t.replace("</resources>", add + "</resources>")
        attrs.write_text(t, encoding="utf-8")
        note("added attrs: " + add.strip())
else:
    note("attrs.xml not found")

out_apk = WORK / "built.apk"
p = subprocess.run(["apktool", "b", "--use-aapt2", str(dec), "-o", str(out_apk)],
                   stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True, errors="replace")
note("build rc=%s exists=%s" % (p.returncode, out_apk.exists()))
note("output tail:\n" + "\n".join((p.stdout or "").splitlines()[-25:]))
if out_apk.exists():
    with zipfile.ZipFile(out_apk) as z:
        names = z.namelist()
        note("entries=%d arsc=%s dex=%s manifest=%s" % (
            len(names), "resources.arsc" in names, "classes.dex" in names, "AndroidManifest.xml" in names))

(REPORT / "step15_report.txt").write_text("\n".join(log) + "\n", encoding="utf-8")
if WORK.exists():
    shutil.rmtree(WORK, ignore_errors=True)
