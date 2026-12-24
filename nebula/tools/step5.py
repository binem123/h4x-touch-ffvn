#!/usr/bin/env python3
import os
import shutil
import subprocess
import zipfile
from pathlib import Path

ROOT = Path.cwd()
XAPK = ROOT / "nebula" / "source" / "nebula_touch_1.3.3.xapk"
WORK = ROOT / "nebula-step5"
REPORT = ROOT / "nebula-report"
OUT = REPORT / "inspect5"
if WORK.exists():
    shutil.rmtree(WORK)
WORK.mkdir()
OUT.mkdir(parents=True, exist_ok=True)


def run(cmd, timeout=1200):
    p = subprocess.run([str(c) for c in cmd], stdout=subprocess.PIPE, stderr=subprocess.STDOUT,
                       text=True, errors="replace", timeout=timeout)
    return p.returncode, p.stdout or ""


log = []


def note(s):
    print(s)
    log.append(str(s))


with zipfile.ZipFile(XAPK) as z:
    z.extractall(WORK / "x")
base = WORK / "x" / "com.nebula.hnx.apk"
note("base exists: %s" % base.exists())
for apk in sorted((WORK / "x").glob("*.apk")):
    with zipfile.ZipFile(apk) as z:
        for n in z.namelist():
            if n.startswith("lib/") and n.endswith(".so"):
                dst = WORK / "lib" / Path(n).name
                dst.parent.mkdir(parents=True, exist_ok=True)
                dst.write_bytes(z.read(n))
note("libs: %s" % sorted(p.name for p in (WORK / "lib").glob("*.so")))

for name in ("libstarter.so", "libint_core.so", "libadb.so"):
    p = WORK / "lib" / name
    if not p.exists():
        continue
    rc, out = run(["strings", "-a", "-n", "3", p])
    (OUT / (name + ".strings.txt")).write_text(out, encoding="utf-8")
    if name == "libstarter.so":
        note("=== libstarter strings ===\n" + out[:8000])
        rc2, hdr = run(["readelf", "-h", "-d", p])
        note("=== libstarter readelf ===\n" + hdr[:4000])
    else:
        keep = []
        for line in out.splitlines():
            l = line.lower()
            if any(k in l for k in ("sig", "cert", "apk", "sha", "nebula", "halt", "license",
                                    "verif", "frida", "root", "debug", "magisk", "xposed",
                                    "package", "pm ", "opensl", "android")):
                keep.append(line)
        note("=== %s filtered strings (%d) ===\n%s" % (name, len(keep), "\n".join(keep[:300])))

# decode smali only
dec = WORK / "dec"
rc, out = run(["apktool", "d", "-r", "-f", "-o", dec, base], timeout=1800)
note("apktool rc=%s exists=%s" % (rc, (dec / "smali").exists()))
if (dec / "smali").exists():
    wanted = [
        "com/nebula/hnx/runtime/NebulaIntNative.smali",
        "com/nebula/hnx/runtime/NebulaLicNative.smali",
        "com/nebula/hnx/adb/server/service/NebulaService.smali",
        "com/nebula/hnx/adb/server/binder/NebulaBinder.smali",
        "be1.smali", "de1.smali", "eu.smali", "cn0.smali",
        "com/nebula/hnx/runtime/NebulaNative.smali",
    ]
    for w in wanted:
        src = dec / "smali" / w
        if src.exists():
            dst = OUT / Path(w).name
            shutil.copyfile(src, dst)
            note("dumped smali: %s (%d bytes)" % (w, src.stat().st_size))
        else:
            note("missing smali: " + w)
    # find callers of NebulaIntNative
    hits = []
    for f in (dec / "smali").rglob("*.smali"):
        try:
            t = f.read_text(encoding="utf-8", errors="replace")
        except Exception:
            continue
        if "NebulaIntNative" in t:
            hits.append(f.relative_to(dec / "smali").as_posix())
    note("NebulaIntNative referenced by %d smali files: %s" % (len(hits), hits[:50]))
    # dump callers too if small count
    for h in hits[:30]:
        src = dec / "smali" / h
        if src.stat().st_size < 400000:
            dst = OUT / ("caller_" + Path(h).name)
            if not dst.exists():
                shutil.copyfile(src, dst)

(REPORT / "step5_report.txt").write_text("\n".join(log) + "\n", encoding="utf-8")
if WORK.exists():
    shutil.rmtree(WORK, ignore_errors=True)
