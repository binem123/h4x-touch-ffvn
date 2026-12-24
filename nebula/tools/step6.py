#!/usr/bin/env python3
import shutil
import subprocess
import zipfile
from pathlib import Path

ROOT = Path.cwd()
XAPK = ROOT / "nebula" / "source" / "nebula_touch_1.3.3.xapk"
WORK = ROOT / "nebula-step6"
REPORT = ROOT / "nebula-report"
OUT = REPORT / "inspect6"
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
if (dec / "smali").exists():
    names = [
        "c9.smali", "ya0.smali", "ir.smali", "ab0.smali", "ai.smali",
        "com/nebula/hnx/adb/server/provider/NebulaProvider.smali",
        "com/nebula/hnx/adb/activation/AdbStarter.smali",
        "com/nebula/hnx/activity/fragment/b.smali",
        "com/nebula/hnx/activity/fragment/a.smali",
        "com/nebula/hnx/activity/fragment/c.smali",
        "com/nebula/hnx/activity/fragment/d.smali",
        "com/nebula/hnx/activity/MainActivity.smali",
        "com/nebula/hnx/activity/service/MainForegroundService.smali",
        "com/nebula/hnx/adb/server/service/NebulaUserService.smali",
        "com/nebula/hnx/adb/activation/AdbPairingService.smali",
        "com/nebula/hnx/adb/activation/AdbPairingService$startConnectAndActivate$connectObserver$1$onChanged$1.smali",
    ]
    for n in names:
        src = dec / "smali" / n
        if src.exists():
            dst = OUT / Path(n).name
            if not dst.exists():
                shutil.copyfile(src, dst)
            note("dumped %s %d" % (n, src.stat().st_size))
        else:
            note("missing " + n)
    # find all callers mentioning pr;->j( and collect context
    callers = []
    for f in (dec / "smali").rglob("*.smali"):
        try:
            t = f.read_text(encoding="utf-8", errors="replace")
        except Exception:
            continue
        if "Lpr;->j(" in t:
            callers.append(f.relative_to(dec / "smali").as_posix())
    note("pr.j callers: %s" % callers)
    for n in callers:
        src = dec / "smali" / n
        dst = OUT / ("prj_" + Path(n).name)
        if not dst.exists():
            shutil.copyfile(src, dst)
    # search for account-related strings in all smali
    keys = ("login", "Login", "sign in", "Sign in", "account", "Account", "register", "Register")
    hits = []
    for f in (dec / "smali").rglob("*.smali"):
        try:
            t = f.read_text(encoding="utf-8", errors="replace")
        except Exception:
            continue
        if "/nebula/" not in str(f) and "/nebula/" not in t:
            pass
        for line in t.splitlines():
            if any(k in line for k in keys) and ("const-string" in line or "invoke" in line):
                hits.append(f.relative_to(dec / "smali").as_posix() + ": " + line.strip())
                if len(hits) > 300:
                    break
        if len(hits) > 300:
            break
    note("account strings/invokes:\n" + "\n".join(hits[:300]))

(REPORT / "step6_report.txt").write_text("\n".join(log) + "\n", encoding="utf-8")
if WORK.exists():
    shutil.rmtree(WORK, ignore_errors=True)
