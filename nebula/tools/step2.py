#!/usr/bin/env python3
"""Deep analysis of Nebula Touch base.apk: app classes, premium/credit/ads logic, PairIP."""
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
FILES = REPORT / "files2"
if FILES.exists():
    shutil.rmtree(FILES)
FILES.mkdir(parents=True)
if WORK.exists():
    shutil.rmtree(WORK)
WORK.mkdir(parents=True)

LOG = []


def log(*a):
    s = " ".join(str(x) for x in a)
    print(s)
    LOG.append(s)


def run(cmd, timeout=1800):
    log("$", " ".join(cmd))
    p = subprocess.run(cmd, stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True,
                       errors="replace", timeout=timeout)
    return p.returncode, p.stdout or ""


def dump(dec, rels, prefix=""):
    for rel in rels:
        src = dec / rel
        if not src.exists() or not src.is_file():
            continue
        dst = FILES / rel
        if dst.exists():
            continue
        dst.parent.mkdir(parents=True, exist_ok=True)
        try:
            shutil.copyfile(src, dst)
        except Exception:
            pass


def main():
    xdir = WORK / "xapk"
    xdir.mkdir()
    with zipfile.ZipFile(XAPK) as z:
        z.extractall(xdir)
    base = xdir / "com.nebula.hnx.apk"
    dec = WORK / "base_dec"
    rc, out = run(["apktool", "d", "-f", "-o", str(dec), str(base)])
    if not dec.exists():
        log("decode failed")
        (REPORT / "deep.txt").write_text("\n".join(LOG) + out[-4000:], encoding="utf-8")
        return 1

    # 1) public.xml -> string ids
    pub = dec / "res" / "values" / "public.xml"
    str_ids = {}
    if pub.exists():
        txt = pub.read_text(encoding="utf-8", errors="replace")
        for m in re.finditer(r'<public type="string" name="([^"]+)" id="(0x[0-9a-fA-F]+)"', txt):
            str_ids[m.group(1)] = int(m.group(2), 16)
    log("string resource ids parsed:", len(str_ids))
    key_names = [n for n in str_ids if re.search(
        r"(credit|vip|premium|billing|ads|ad_|reward|recharge|benefit|unlock|sensitivity|target|competitive|promote|payment|drawer|mapping|profile|setting)",
        n, re.I)]
    log("interesting string names:", len(key_names))
    for n in sorted(key_names)[:400]:
        log("  %s = 0x%x" % (n, str_ids[n]))

    # 2) scan smali
    smali_files = []
    for sd in sorted(dec.glob("smali*")):
        for f in sd.rglob("*.smali"):
            smali_files.append(f)
    log("smali files:", len(smali_files))

    # app package listing
    pkgs = sorted({str(f.relative_to(dec)).split("/")[1] + "/" + str(f.relative_to(dec)).split("/")[2]
                   for f in smali_files if len(str(f.relative_to(dec)).split("/")) > 3})
    log("smali top-2 packages (count %d):" % len(pkgs))
    for p in pkgs[:200]:
        log("  ", p)

    app_files = [f for f in smali_files if "com/nebula/hnx" in str(f)]
    log("com/nebula/hnx smali files:", len(app_files))
    for f in sorted(app_files)[:500]:
        log("  APP:", f.relative_to(dec), f.stat().st_size)

    id_set = {str_ids[n]: n for n in key_names}
    hex_pat = re.compile(r"0x([0-9a-f]+)")
    res_hits = {}
    endpoint_hits = {}
    kw_hits = {}
    pairip_refs = {}
    prefs_refs = {}

    kw_string = re.compile(r'(?i)(".*(credit|premium|vip|billing|reward|recharge|benefit|unlock|remove.?ad|no.?ads|isPro|pro user|plan|tier|sku|sensix).*")')
    ep_string = re.compile(r'(?i)(sensix|/credit|/billing|/vip|/premium|/plan|/user|/device|/auth|/login|/ads|/reward|https?://[a-z0-9.\-]+)')
    pair_pat = re.compile(r"Lcom/pairip/")
    prefs_pat = re.compile(r"getSharedPreferences|SharedPreferencesImpl|Landroid/content/SharedPreferences;")

    for f in smali_files:
        try:
            txt = f.read_text(encoding="utf-8", errors="replace")
        except Exception:
            continue
        rel = str(f.relative_to(dec))
        lines = txt.splitlines()
        # resource id refs
        ids_found = []
        for idx, line in enumerate(lines, 1):
            for m in hex_pat.finditer(line):
                v = int(m.group(1), 16)
                if v in id_set:
                    ids_found.append((idx, id_set[v], line.strip()[:200]))
        if ids_found:
            res_hits[rel] = ids_found
        # endpoint strings
        eps = [(i, l.strip()[:220]) for i, l in enumerate(lines, 1)
               if "const-string" in l and ep_string.search(l)]
        if eps:
            endpoint_hits[rel] = eps
        # keyword strings
        kws = [(i, l.strip()[:220]) for i, l in enumerate(lines, 1)
               if "const-string" in l and kw_string.search(l)]
        if kws:
            kw_hits[rel] = kws
        if "com/pairip" in txt and "package com/pairip" not in rel and not rel.startswith("smali/com/pairip"):
            pairip_refs[rel] = [(i, l.strip()[:200]) for i, l in enumerate(lines, 1) if pair_pat.search(l)][:20]
        if prefs_pat.search(txt) and "com/nebula/hnx" in rel:
            prefs_refs[rel] = [l.strip()[:200] for l in lines if "const-string" in l and ("pref" in l.lower() or "setting" in l.lower() or "config" in l.lower())][:20]

    with open(REPORT / "deep.txt", "w", encoding="utf-8") as out:
        out.write("\n".join(LOG) + "\n\n")
        out.write("==== RESOURCE-ID REFERENCES (%d files) ====\n" % len(res_hits))
        for rel, hits in sorted(res_hits.items(), key=lambda kv: -len(kv[1])):
            out.write("\n-- %s (%d)\n" % (rel, len(hits)))
            for idx, name, line in hits[:60]:
                out.write("  %d: [%s] %s\n" % (idx, name, line))
        out.write("\n\n==== ENDPOINT STRINGS (%d files) ====\n" % len(endpoint_hits))
        for rel, hits in sorted(endpoint_hits.items()):
            out.write("\n-- %s\n" % rel)
            for idx, line in hits[:80]:
                out.write("  %d: %s\n" % (idx, line))
        out.write("\n\n==== KEYWORD STRINGS (%d files) ====\n" % len(kw_hits))
        for rel, hits in sorted(kw_hits.items(), key=lambda kv: -len(kv[1]))[:120]:
            out.write("\n-- %s (%d)\n" % (rel, len(hits)))
            for idx, line in hits[:60]:
                out.write("  %d: %s\n" % (idx, line))
        out.write("\n\n==== PAIRIP REFS (%d files) ====\n" % len(pairip_refs))
        for rel, hits in sorted(pairip_refs.items()):
            out.write("\n-- %s\n" % rel)
            for idx, line in hits[:20]:
                out.write("  %d: %s\n" % (idx, line))
        out.write("\n\n==== APP PREFS REFS (%d files) ====\n" % len(prefs_refs))
        for rel, hits in sorted(prefs_refs.items()):
            out.write("\n-- %s\n" % rel)
            for line in hits[:30]:
                out.write("  " + line + "\n")

    # dump candidate files
    cand = set()
    for rel, hits in sorted(res_hits.items(), key=lambda kv: -len(kv[1]))[:40]:
        cand.add(rel)
    for rel in endpoint_hits:
        cand.add(rel)
    for rel, hits in sorted(kw_hits.items(), key=lambda kv: -len(kv[1]))[:30]:
        cand.add(rel)
    for rel in pairip_refs:
        cand.add(rel)
    for f in app_files:
        rel = str(f.relative_to(dec))
        if any(k in rel.lower() for k in ("premium", "credit", "vip", "billing", "home", "setting", "main", "account", "profile")):
            cand.add(rel)
    # always dump pairip package
    for f in smali_files:
        rel = str(f.relative_to(dec))
        if rel.startswith("smali/com/pairip"):
            cand.add(rel)
    dump(dec, sorted(cand))
    log("dumped candidate files:", len(list(FILES.rglob("*.smali"))))
    return 0


if __name__ == "__main__":
    try:
        code = main()
    except Exception:
        import traceback
        log(traceback.format_exc())
        code = 1
    # append log on error only if deep.txt missing
    if not (REPORT / "deep.txt").exists():
        (REPORT / "deep.txt").write_text("\n".join(LOG) + "\n", encoding="utf-8")
    sys.exit(code)
