#!/usr/bin/env python3
"""Inspect the Nebula Touch XAPK and write a text report under nebula-report/."""
import json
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
if WORK.exists():
    shutil.rmtree(WORK)
WORK.mkdir(parents=True)

LOG = []


def log(*args):
    line = " ".join(str(a) for a in args)
    print(line)
    LOG.append(line)


def run(cmd, cwd=None, timeout=900):
    log("$", " ".join(cmd))
    try:
        p = subprocess.run(cmd, cwd=cwd, stdout=subprocess.PIPE, stderr=subprocess.STDOUT,
                           timeout=timeout, text=True, errors="replace")
        out = p.stdout or ""
        log(out[-4000:])
        return p.returncode, out
    except Exception as e:
        log("ERR", e)
        return 1, str(e)


def zip_summary(zpath, label):
    log("=" * 70)
    log("ZIP SUMMARY:", label, "size=", zpath.stat().st_size)
    with zipfile.ZipFile(zpath) as z:
        infos = z.infolist()
        log("entries:", len(infos), "total uncompressed:", sum(i.file_size for i in infos))
        log("-- top 40 largest entries --")
        for i in sorted(infos, key=lambda x: -x.file_size)[:40]:
            log("%10d  %s" % (i.file_size, i.filename))
        log("-- extensions --")
        ext = {}
        for i in infos:
            e = os.path.splitext(i.filename)[1].lower() or "(none)"
            ext[e] = ext.get(e, 0) + 1
        for e, c in sorted(ext.items(), key=lambda x: -x[1])[:30]:
            log("%6d  %s" % (c, e))
        log("-- lib files --")
        for i in infos:
            if i.filename.startswith("lib/") and i.filename.endswith(".so"):
                log("%10d  %s" % (i.file_size, i.filename))
        log("-- assets (top level) --")
        tops = set()
        for i in infos:
            if i.filename.startswith("assets/"):
                parts = i.filename.split("/")
                tops.add("/".join(parts[:3]))
        for t in sorted(tops)[:120]:
            log("  ", t)
        log("-- dex --")
        for i in infos:
            if re.match(r"^(assets/)?[^/]+\.dex$", i.filename):
                log("%10d  %s" % (i.file_size, i.filename))


def grep_smali(base_dec):
    log("=" * 70)
    pat = re.compile(
        r"(?i)(credit|credits|billing|purchase|purchased|premium|paywall|subscription|"
        r"subs|admob|interstitial|rewarded|removeads|remove_ads|ispro|ispremium|isvip|"
        r"entitlement|freetrial|free_trial|unlock|vip\b|iap|inapp|productid|sku|coin|coins)"
    )
    hits = {}
    total_hits = 0
    for smali_dir in sorted(base_dec.glob("smali*")):
        for f in smali_dir.rglob("*.smali"):
            try:
                txt = f.read_text(encoding="utf-8", errors="replace")
            except Exception:
                continue
            matches = []
            for idx, line in enumerate(txt.splitlines(), 1):
                if pat.search(line):
                    matches.append((idx, line.strip()[:260]))
            if matches:
                rel = str(f.relative_to(base_dec))
                hits[rel] = matches
                total_hits += len(matches)
    log("grep smali: files with hits:", len(hits), "total hits:", total_hits)
    ranked = sorted(hits.items(), key=lambda kv: -len(kv[1]))
    log("-- top 80 files by hits --")
    for rel, matches in ranked[:80]:
        log("%4d  %s" % (len(matches), rel))
    (REPORT / "hits.txt").write_text("", encoding="utf-8")
    with open(REPORT / "hits.txt", "w", encoding="utf-8") as out:
        for rel, matches in ranked:
            out.write("==== %s (%d hits)\n" % (rel, len(matches)))
            for idx, line in matches[:80]:
                out.write("  %d: %s\n" % (idx, line))
    log("wrote nebula-report/hits.txt")

    # dump the top candidate files for manual reading
    dump = REPORT / "files"
    if dump.exists():
        shutil.rmtree(dump)
    dump.mkdir(parents=True)
    for rel, _ in ranked[:60]:
        src = base_dec / rel
        dst = dump / rel
        dst.parent.mkdir(parents=True, exist_ok=True)
        try:
            shutil.copyfile(src, dst)
        except Exception:
            pass


def grep_strings(base_dec):
    log("=" * 70)
    pat = re.compile(r"(?i)(credit|billing|purchase|premium|vip|subscription|ads?\b|adfree|remove ad|unlock|trial|paywall)")
    found = 0
    files = sorted(base_dec.glob("res/values*/strings.xml")) + sorted(base_dec.glob("res/values*/plurals.xml"))
    out_path = REPORT / "strings.txt"
    with open(out_path, "w", encoding="utf-8") as out:
        for f in files:
            try:
                for line in f.read_text(encoding="utf-8", errors="replace").splitlines():
                    if pat.search(line):
                        out.write("%s: %s\n" % (f.relative_to(base_dec), line.strip()[:300]))
                        found += 1
            except Exception:
                pass
    log("strings hits:", found, "-> nebula-report/strings.txt")


def main():
    if not XAPK.exists():
        log("XAPK not found at", XAPK)
        return 1
    zip_summary(XAPK, "xapk")
    xdir = WORK / "xapk"
    xdir.mkdir()
    with zipfile.ZipFile(XAPK) as z:
        z.extractall(xdir)
    log("=" * 70)
    log("extracted xapk:")
    apks = []
    for p in sorted(xdir.rglob("*")):
        if p.is_file():
            log("%10d  %s" % (p.stat().st_size, p.relative_to(xdir)))
            if p.suffix.lower() == ".apk":
                apks.append(p)
    for name in ("manifest.json", "info.json"):
        f = xdir / name
        if f.exists():
            log("--", name, "--")
            log(f.read_text(encoding="utf-8", errors="replace")[:3000])
    base = None
    for p in apks:
        if p.name == "base.apk" or "base" in p.name.lower():
            base = p
            break
    if base is None and apks:
        base = apks[0]
    if base is None:
        log("No APK found inside XAPK")
        return 1
    for p in apks:
        if p != base:
            zip_summary(p, p.name)
    zip_summary(base, base.name)

    # decode manifest info via aapt2 if present
    for tool in ("aapt2", "aapt"):
        rc, which = run(["bash", "-lc", "command -v %s || true" % tool])
        if which.strip():
            run([which.strip(), "dump", "badging", str(base)])

    dec = WORK / "base_dec"
    rc, out = run(["apktool", "d", "-f", "-o", str(dec), str(base)], timeout=1800)
    if not dec.exists():
        log("apktool decode failed rc=", rc)
    else:
        log("decoded tree top:")
        for p in sorted(dec.iterdir()):
            log("  ", p.name)
        yml = dec / "apktool.yml"
        if yml.exists():
            log("-- apktool.yml --")
            log(yml.read_text(encoding="utf-8", errors="replace")[:2000])
        man = dec / "AndroidManifest.xml"
        if man.exists():
            txt = man.read_text(encoding="utf-8", errors="replace")
            (REPORT / "AndroidManifest.xml").write_text(txt, encoding="utf-8")
            log("manifest saved, len=", len(txt))
            for line in txt.splitlines():
                if any(k in line for k in ("package=", "versionName", "versionCode", "application", "<activity", "<service", "<provider")):
                    log("MAN:", line.strip()[:240])
        # asset listing after decode
        assets = dec / "assets"
        if assets.exists():
            files = [str(p.relative_to(dec)) for p in assets.rglob("*") if p.is_file()]
            log("decoded assets count:", len(files))
            for f in files[:200]:
                log("  A:", f)
            for f in assets.rglob("*"):
                if f.is_file() and f.suffix.lower() in (".js", ".json", ".html", ".txt") and f.stat().st_size < 3_000_000:
                    try:
                        t = f.read_text(encoding="utf-8", errors="replace")
                        kws = re.findall(r"(?i)(credit[^\n\"']{0,60}|premium[^\n\"']{0,60}|billing[^\n\"']{0,60}|removeads|unlock[^\n\"']{0,60}|subscribe[^\n\"']{0,60})", t)
                        if kws:
                            with open(REPORT / "assets_hits.txt", "a", encoding="utf-8") as out:
                                out.write("== %s (%d)\n" % (f.relative_to(dec), len(kws)))
                                for k in kws[:60]:
                                    out.write("  " + k.strip()[:240] + "\n")
                    except Exception:
                        pass
        grep_strings(dec)
        grep_smali(dec)

    (REPORT / "inspect.txt").write_text("\n".join(LOG) + "\n", encoding="utf-8")
    return 0


if __name__ == "__main__":
    try:
        code = main()
    except Exception:
        import traceback
        log(traceback.format_exc())
        (REPORT / "inspect.txt").write_text("\n".join(LOG) + "\n", encoding="utf-8")
        code = 1
    sys.exit(code)
