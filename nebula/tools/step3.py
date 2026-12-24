#!/usr/bin/env python3
"""Decompile Nebula Touch base.apk with jadx and report premium/credit/ads/license logic."""
import os
import re
import shutil
import subprocess
import sys
import zipfile
from pathlib import Path

ROOT = Path.cwd()
XAPK = ROOT / "nebula" / "source" / "nebula_touch_1.3.3.xapk"
WORK = ROOT / "nebula-work"
REPORT = ROOT / "nebula-report"
REPORT.mkdir(parents=True, exist_ok=True)
JAVA_OUT = REPORT / "java"
if JAVA_OUT.exists():
    shutil.rmtree(JAVA_OUT)
JAVA_OUT.mkdir(parents=True)
if WORK.exists():
    shutil.rmtree(WORK)
WORK.mkdir(parents=True)

LOG = []


def log(*a):
    s = " ".join(str(x) for x in a)
    print(s)
    LOG.append(s)


def run(cmd, timeout=2400, cwd=None):
    log("$", " ".join(cmd))
    try:
        p = subprocess.run(cmd, cwd=cwd, stdout=subprocess.PIPE, stderr=subprocess.STDOUT,
                           text=True, errors="replace", timeout=timeout)
        out = p.stdout or ""
        log(out[-3000:])
        return p.returncode, out
    except Exception as e:
        log("ERR", e)
        return 1, str(e)


def find_jadx():
    exe = shutil.which("jadx")
    if exe:
        return exe
    for cand in WORK.rglob("jadx"):
        if cand.is_file() and os.access(cand, os.X_OK):
            return str(cand)
    for cand in WORK.rglob("bin/jadx"):
        if cand.is_file():
            os.chmod(cand, 0o755)
            return str(cand)
    return None


def main():
    xdir = WORK / "xapk"
    xdir.mkdir()
    with zipfile.ZipFile(XAPK) as z:
        z.extractall(xdir)
    base = xdir / "com.nebula.hnx.apk"
    jadx = find_jadx()
    if not jadx:
        log("jadx not available, trying download...")
        try:
            import json as _json
            import urllib.request
            req = urllib.request.Request(
                "https://api.github.com/repos/skylot/jadx/releases/latest",
                headers={"User-Agent": "nebula-ci"})
            data = _json.loads(urllib.request.urlopen(req, timeout=60).read().decode("utf-8"))
            url = ""
            for a in data.get("assets", []):
                n = a.get("name", "")
                if n.startswith("jadx-") and n.endswith(".zip"):
                    url = a.get("browser_download_url", "")
                    break
            log("jadx url:", url)
            if url:
                zpath = WORK / "jadx.zip"
                urllib.request.urlretrieve(url, str(zpath))
                jdir = WORK / "jadx"
                jdir.mkdir(parents=True, exist_ok=True)
                with zipfile.ZipFile(zpath) as jz:
                    jz.extractall(jdir)
                for p in jdir.rglob("*"):
                    if p.is_file() and (p.name == "jadx" or p.name.startswith("jadx.") or p.suffix == ".sh"):
                        try:
                            os.chmod(p, 0o755)
                        except Exception:
                            pass
                jadx = find_jadx()
        except Exception as e:
            log("jadx download error:", e)
    if not jadx:
        log("No jadx; abort")
        (REPORT / "java_hits.txt").write_text("jadx missing\n" + "\n".join(LOG), encoding="utf-8")
        return 1
    outdir = WORK / "java"
    rc, out = run([jadx, "-d", str(outdir), "--no-res", "--show-bad-code", str(base)], timeout=3000)
    log("jadx rc:", rc)
    java_files = list(outdir.rglob("*.java"))
    log("java files:", len(java_files))
    if not java_files:
        (REPORT / "java_hits.txt").write_text("no java output\n" + "\n".join(LOG), encoding="utf-8")
        return 1

    pat = re.compile(r"(?i)(credit|credits|premium|vip\b|billing|purchase|unlimited|ads_free|benefit_|no_ads|removeads|license|sensix|/credit|unlock|entitlement|paywall|starter|elite|trial|plan\b|tier\b|adReward|watchAd|recharge|balance)")
    hits = []
    for f in java_files:
        rel = str(f.relative_to(outdir))
        try:
            txt = f.read_text(encoding="utf-8", errors="replace")
        except Exception:
            continue
        lines = txt.splitlines()
        h = [(i, l.strip()[:220]) for i, l in enumerate(lines, 1) if pat.search(l)]
        if h:
            hits.append((rel, len(h), h, len(txt)))
    hits.sort(key=lambda x: -x[1])
    log("java files with keyword hits:", len(hits))

    # report file listing of app package
    app_java = [str(f.relative_to(outdir)) for f in java_files if "com/nebula/hnx" in str(f)]
    with open(REPORT / "java_hits.txt", "w", encoding="utf-8") as out:
        out.write("JADX RC=%s java_files=%d\n" % (rc, len(java_files)))
        out.write("\n== com/nebula/hnx java files ==\n")
        for x in sorted(app_java):
            out.write(x + "\n")
        out.write("\n== top hit files ==\n")
        for rel, cnt, h, size in hits[:120]:
            out.write("\n==== %s (%d hits, %d bytes)\n" % (rel, cnt, size))
            for i, l in h[:50]:
                out.write("  %d: %s\n" % (i, l))

    # Determine app-owned / obfuscated root files (no package or package not library)
    lib_prefixes = ("androidx.", "android.", "com.google.", "com.android.", "okhttp3.", "okio.",
                    "kotlin.", "kotlinx.", "org.", "io.", "retrofit2.", "ads_mobile_sdk.",
                    "com.facebook.", "moe.", "rikka.", "com.pairip.", "internal.", "net.", "j$.")
    dumped = 0
    for rel, cnt, h, size in hits:
        top = rel.split("/")[0]
        is_app = pure_app_class(rel, lib_prefixes)
        if not is_app and cnt < 3:
            continue
        if size > 400_000:
            continue
        dst = JAVA_OUT / rel
        dst.parent.mkdir(parents=True, exist_ok=True)
        try:
            shutil.copyfile(outdir / rel, dst)
            dumped += 1
        except Exception:
            pass
        if dumped >= 140:
            break
    log("dumped java files:", dumped)
    return 0


def pure_app_class(rel, lib_prefixes):
    if rel.startswith("com/nebula/hnx/"):
        return True
    pkg = rel.rsplit("/", 1)[0].replace("/", ".")
    if pkg == "" or ("." not in pkg):
        return True
    for lp in lib_prefixes:
        if (pkg + ".").startswith(lp):
            return False
    # obfuscated packages like e.g. "a.b" keep; unknown libs may slip but hits limit
    return True


if __name__ == "__main__":
    try:
        code = main()
    except Exception:
        import traceback
        log(traceback.format_exc())
        code = 1
    if not (REPORT / "java_hits.txt").exists():
        (REPORT / "java_hits.txt").write_text("\n".join(LOG) + "\n", encoding="utf-8")
    sys.exit(code)
