#!/usr/bin/env python3
"""Scan full decompiled Java for premium / license / credit / ads gating."""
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
OUT = REPORT / "java2"
if OUT.exists():
    shutil.rmtree(OUT)
OUT.mkdir(parents=True)
if WORK.exists():
    shutil.rmtree(WORK)
WORK.mkdir(parents=True)

LOG = []


def log(*a):
    s = " ".join(str(x) for x in a)
    print(s)
    LOG.append(s)


def run(cmd, timeout=3000):
    log("$", " ".join(cmd))
    p = subprocess.run(cmd, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True,
                       errors="replace", timeout=timeout)
    out = p.stdout or ""
    return p.returncode, out


def find_jadx():
    exe = shutil.which("jadx")
    if exe:
        return exe
    for cand in WORK.rglob("bin/jadx"):
        if cand.is_file():
            os.chmod(cand, 0o755)
            return str(cand)
    for cand in WORK.rglob("jadx"):
        if cand.is_file() and os.access(cand, os.X_OK):
            return str(cand)
    return None


def get_jadx():
    j = find_jadx()
    if j:
        return j
    url = ""
    try:
        import json as _json
        import urllib.request
        req = urllib.request.Request("https://api.github.com/repos/skylot/jadx/releases/latest",
                                     headers={"User-Agent": "nebula-ci"})
        data = _json.loads(urllib.request.urlopen(req, timeout=60).read().decode("utf-8"))
        for a in data.get("assets", []):
            n = a.get("name", "")
            if n.startswith("jadx-") and n.endswith(".zip"):
                url = a.get("browser_download_url", "")
                break
    except Exception as e:
        log("jadx api error:", e)
    urls = [u for u in [url,
                        "https://github.com/skylot/jadx/releases/download/v1.5.0/jadx-1.5.0.zip",
                        "https://github.com/skylot/jadx/releases/download/v1.5.1/jadx-1.5.1.zip"] if u]
    for u in urls:
        try:
            log("downloading jadx:", u)
            zpath = WORK / "jadx.zip"
            zdir = WORK / "jadx"
            if zdir.exists():
                shutil.rmtree(zdir)
            zdir.mkdir(parents=True, exist_ok=True)
            urllib.request.urlretrieve(u, str(zpath))
            with zipfile.ZipFile(zpath) as jz:
                jz.extractall(zdir)
            for p in zdir.rglob("*"):
                if p.is_file() and (p.name == "jadx" or p.name.startswith("jadx.") or p.suffix == ".sh"):
                    try:
                        os.chmod(p, 0o755)
                    except Exception:
                        pass
            j = find_jadx()
            if j:
                return j
        except Exception as e:
            log("jadx download error:", e)
    return None


SKIP_PREFIXES = ("ads_mobile_sdk/", "androidx/", "android/support/", "com/google/", "com/android/",
                 "com/facebook/", "com/pairip/", "org/", "io/", "kotlin/", "kotlinx/", "okhttp3/",
                 "moe/", "rikka/", "org/chromium/", "internal/")


def is_interesting(rel):
    return not rel.startswith(SKIP_PREFIXES)


def main():
    xdir = WORK / "xapk"
    xdir.mkdir()
    with zipfile.ZipFile(XAPK) as z:
        z.extractall(xdir)
    base = xdir / "com.nebula.hnx.apk"
    jadx = get_jadx()
    if not jadx:
        log("no jadx")
        return 1
    outdir = WORK / "java"
    rc, out = run([jadx, "-d", str(outdir), "--no-res", "--show-bad-code", str(base)])
    log("jadx rc", rc)
    src = outdir / "sources"
    files = list(src.rglob("*.java"))
    log("java files", len(files))
    rels = {}
    for f in files:
        rel = str(f.relative_to(src))
        try:
            rels[rel] = f.read_text(encoding="utf-8", errors="replace")
        except Exception:
            pass

    pats = {
        "LICENSE_STATE": re.compile(r"cn0\.(?:m|n|e\(|f\()|ya0|sessionMode|verifyTicket|ticketChallenge"),
        "BENEFIT_UI": re.compile(r"R\.string\.(?:benefit_|promote_|ads_free|get_premium|billing_vip|recharge|watch_credit|your_credit|maximum_credit|credit_needed|credit_cost|nebula_|price_per)"),
        "ADS": re.compile(r"(?:InterstitialAd|RewardedAd|AppOpenAd|BannerAd|loadAd|showAd|loadRewarded|loadInterstitial|MobileAds|AdRequest|RewardedAdEventCallback|AdView)"),
        "PR_LIMIT": re.compile(r"\.f\(\)|\.d\(\)|pr\.c\(|cn0\.m\b|nebula_unlimited|unlimited"),
    }
    report = []
    matched_files = set()

    def scan(name, pattern, only_interesting=True, max_per_file=40, ctx=2, max_files=120):
        report.append("\n\n########## %s ##########\n" % name)
        hits_total = 0
        out_files = 0
        for rel in sorted(rels):
            if only_interesting and not is_interesting(rel):
                continue
            lines = rels[rel].splitlines()
            hits = []
            for i, l in enumerate(lines):
                if pattern.search(l):
                    hits.append(i)
            if not hits:
                continue
            hits_total += len(hits)
            out_files += 1
            if out_files > max_files:
                continue
            matched_files.add(rel)
            report.append("\n== %s (%d hits)\n" % (rel, len(hits)))
            shown = 0
            last = -10
            for i in hits:
                if shown >= max_per_file:
                    break
                if i - last <= ctx:
                    # avoid duplicate context
                    pass
                lo = max(0, i - ctx)
                hi = min(len(lines), i + ctx + 1)
                report.append("  --- around line %d ---\n" % (i + 1))
                for j in range(lo, hi):
                    report.append("  %5d: %s\n" % (j + 1, lines[j][:240]))
                last = i
                shown += 1
        log(name, "files", out_files, "hits", hits_total)

    scan("LICENSE_STATE", pats["LICENSE_STATE"], max_per_file=30)
    scan("BENEFIT_UI", pats["BENEFIT_UI"], max_per_file=30)
    scan("ADS", pats["ADS"], max_per_file=25)

    # dump interesting files
    dump_list = set(matched_files)
    for rel in rels:
        if rel.startswith("com/nebula/hnx/"):
            dump_list.add(rel)
        base_name = rel.rsplit("/", 1)[-1]
        if base_name in ("ya0.java", "c9.java", "ya.java", "ic1.java", "sj1.java", "jm1.java", "hm1.java",
                         "im1.java", "cb0.java", "ai.java", "ai0.java", "w5.java", "p7.java", "q71.java",
                         "si.java", "ol1.java", "db0.java", "mg0.java", "p50.java", "q50.java", "z64.java",
                         "dp.java", "dp1.java", "zz.java", "g4.java", "l01.java"):
            dump_list.add(rel)
    # also list defpackage files & sizes
    defpkg = sorted((rel, len(txt)) for rel, txt in rels.items() if rel.startswith("defpackage/"))
    report.append("\n\n########## defpackage files (%d) ##########\n" % len(defpkg))
    for rel, size in defpkg:
        report.append("%s %d\n" % (rel, size))

    dumped = 0
    for rel in sorted(dump_list):
        txt = rels.get(rel)
        if txt is None or len(txt) > 450_000:
            continue
        dst = OUT / rel
        dst.parent.mkdir(parents=True, exist_ok=True)
        dst.write_text(txt, encoding="utf-8")
        dumped += 1
    log("dumped", dumped, "files")
    (REPORT / "premium.txt").write_text("".join(report), encoding="utf-8")
    return 0


if __name__ == "__main__":
    try:
        code = main()
    except Exception:
        import traceback
        log(traceback.format_exc())
        code = 1
    if not (REPORT / "premium.txt").exists():
        (REPORT / "premium.txt").write_text("\n".join(LOG) + "\n", encoding="utf-8")
    sys.exit(code)
