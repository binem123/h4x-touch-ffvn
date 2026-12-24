#!/usr/bin/env python3
"""Patch Nebula Touch 1.3.3 (XAPK): remove ads, remove credits gating, unlock full (Elite) features, bypass PairIP.

Only smali code inside classes.dex is changed. Resources, manifest, native libs and split configs
stay byte-for-byte as shipped; config splits are re-signed with the same key as the patched base APK.
"""
import hashlib
import json
import os
import re
import shutil
import subprocess
import sys
import urllib.request
import zipfile
from pathlib import Path

ROOT = Path.cwd()
XAPK = ROOT / "nebula" / "source" / "nebula_touch_1.3.3.xapk"
ARM64_XAPK_URLS = [
    "https://d.apkpure.com/b/XAPK/com.nebula.hnx?versionCode=133&nc=arm64-v8a&sv=32",
    "https://d.apkpure.com/b/XAPK/com.nebula.hnx?versionCode=133&nc=arm64-v8a",
    "https://d.apkpure.com/b/XAPK/com.nebula.hnx?version=latest&nc=arm64-v8a",
]
WORK = ROOT / "nebula-work-patch"
OUTDIR = ROOT / "nebula-out"
REPORT = ROOT / "nebula-report"
REPORT.mkdir(parents=True, exist_ok=True)
OUTDIR.mkdir(parents=True, exist_ok=True)
if WORK.exists():
    shutil.rmtree(WORK)
WORK.mkdir(parents=True)

ELITE_EXPIRY_MS = 4102444800000  # 2100-01-01T00:00:00Z
KEY_ALIAS = "h4x"
KEY_PASS = "h4xnebula"

# apktool needs a bigger heap for this large dex
os.environ["JAVA_OPTS"] = "-Xmx4g"
os.environ["_JAVA_OPTIONS"] = "-Xmx4g"

LOG = []
CHANGES = []


def log(*a):
    s = " ".join(str(x) for x in a)
    print(s)
    LOG.append(s)


def change(msg):
    log("PATCH:", msg)
    CHANGES.append(msg)


def run(cmd, timeout=1800):
    log("$", " ".join(str(c) for c in cmd))
    p = subprocess.run([str(c) for c in cmd], stdout=subprocess.PIPE, stderr=subprocess.STDOUT,
                       text=True, errors="replace", timeout=timeout)
    out = p.stdout or ""
    if len(out) > 6000:
        log(out[:3000])
        log("... [truncated] ...")
        log(out[-2000:])
    elif out:
        log(out)
    return p.returncode, out


def find_tool(name, extra_globs=()):
    p = shutil.which(name)
    if p:
        return p
    for pat in extra_globs:
        for c in sorted(Path("/").glob(pat)) if False else []:
            pass
    import glob
    for pat in extra_globs:
        for c in glob.glob(pat, recursive=True):
            if os.path.isfile(c) and os.access(c, os.X_OK):
                return c
    return None


def find_android_build_tool(name):
    import glob
    cands = []
    for base in (os.environ.get("ANDROID_HOME"), os.environ.get("ANDROID_SDK_ROOT"),
                 "/usr/local/lib/android/sdk", "/opt/android-sdk", "/usr/lib/android-sdk",
                 "/usr/local/lib/android"):
        if base:
            cands += glob.glob(os.path.join(base, "**", "build-tools", "*", name), recursive=True)
            cands += glob.glob(os.path.join(base, "build-tools", "*", name))
    cands += glob.glob("/usr/local/lib/android/**/build-tools/*/" + name, recursive=True)
    for c in sorted(cands, reverse=True):
        if os.path.isfile(c) and os.access(c, os.X_OK):
            return c
    return None


# ---------------- smali helpers ----------------

def find_method_block(lines, name_desc):
    target = re.compile(r"^\.method\s+.*\s" + re.escape(name_desc) + r"\s*$")
    start = None
    for i, l in enumerate(lines):
        if target.match(l.strip()):
            start = i
            break
    if start is None:
        raise RuntimeError("method not found: " + name_desc)
    end = None
    for j in range(start + 1, len(lines)):
        if lines[j].strip() == ".end method":
            end = j
            break
    if end is None:
        raise RuntimeError("method end not found: " + name_desc)
    return start, end


def replace_method(text, name_desc, body_lines):
    lines = text.splitlines()
    start, end = find_method_block(lines, name_desc)
    header = lines[start]
    lines[start:end + 1] = [header] + ["    " + b if b and not b.startswith(".") and not b.startswith(":") else ("    " + b if b.endswith(":") else b) for b in body_lines] + [".end method"]
    return "\n".join(lines) + "\n"


def replace_method_raw(text, name_desc, body_lines):
    lines = text.splitlines()
    start, end = find_method_block(lines, name_desc)
    header = lines[start]
    block = [header] + ["    " + b for b in body_lines] + [".end method"]
    lines[start:end + 1] = block
    return "\n".join(lines) + "\n"


def stub_void(text, name_desc):
    return replace_method_raw(text, name_desc, [".locals 0", "return-void"])


def stub_int(text, name_desc, value):
    return replace_method_raw(text, name_desc, [".locals 1", "const/4 v0, 0x%x" % value, "return v0"])


def stub_long(text, name_desc, value):
    return replace_method_raw(text, name_desc, [".locals 2", "const-wide v0, 0x%xL" % value, "return-wide v0"])


def patch_cl_init(text):
    lines = text.splitlines()
    start, end = find_method_block(lines, "<clinit>()V")
    block = lines[start:end + 1]
    out = []
    done_m = False
    done_n = False
    for l in block:
        st = l.strip()
        if st == "sput v3, Lcn0;->m:I" and not done_m:
            out.append("    const/4 v3, 0x3")
            out.append(l)
            done_m = True
        elif st == "sput-wide v1, Lcn0;->n:J" and not done_n:
            out.append("    const-wide v1, 0x%xL" % ELITE_EXPIRY_MS)
            out.append(l)
            done_n = True
        else:
            out.append(l)
    if not done_m or not done_n:
        raise RuntimeError("cn0 clinit patch points not found (m=%s n=%s)" % (done_m, done_n))
    lines[start:end + 1] = out
    return "\n".join(lines) + "\n"


def edit_smali(dec, rel, func):
    p = dec / rel
    if not p.exists():
        raise RuntimeError("missing smali file: " + rel)
    before = p.read_text(encoding="utf-8")
    after = func(before)
    if after == before:
        raise RuntimeError("no change applied to " + rel)
    p.write_text(after, encoding="utf-8")


# ---------------- apk helpers ----------------

def is_root_sig_entry(name):
    if not name.startswith("META-INF/"):
        return False
    rest = name[len("META-INF/"):]
    if "/" in rest:
        return False
    up = rest.upper()
    return up in ("MANIFEST.MF",) or up.endswith((".SF", ".RSA", ".DSA", ".EC"))


def rewrite_zip_without_sigs(src, dst):
    with zipfile.ZipFile(src) as zin, zipfile.ZipFile(dst, "w") as zout:
        for item in zin.infolist():
            if item.is_dir():
                continue
            if is_root_sig_entry(item.filename):
                continue
            data = zin.read(item.filename)
            ni = zipfile.ZipInfo(item.filename, date_time=item.date_time)
            ni.compress_type = item.compress_type
            ni.external_attr = item.external_attr
            zout.writestr(ni, data)


def rebuild_base_apk(orig_apk, new_dex, out_apk):
    with zipfile.ZipFile(orig_apk) as zin, zipfile.ZipFile(out_apk, "w") as zout:
        for item in zin.infolist():
            if item.is_dir():
                continue
            name = item.filename
            if name == "classes.dex" or is_root_sig_entry(name):
                continue
            data = zin.read(name)
            ni = zipfile.ZipInfo(name, date_time=item.date_time)
            ni.compress_type = item.compress_type
            ni.external_attr = item.external_attr
            zout.writestr(ni, data)
        ni = zipfile.ZipInfo("classes.dex", date_time=(2026, 1, 1, 0, 0, 0))
        ni.compress_type = zipfile.ZIP_DEFLATED
        zout.writestr(ni, new_dex)


def sha256_file(p):
    h = hashlib.sha256()
    with open(p, "rb") as f:
        for chunk in iter(lambda: f.read(1 << 20), b""):
            h.update(chunk)
    return h.hexdigest()


def fetch_arm64_split():
    """Download the official 1.3.3 arm64-v8a XAPK from APKPure and return its config.arm64_v8a.apk."""
    dst = WORK / "arm64.xapk"
    ua = ("Mozilla/5.0 (Linux; Android 14; Pixel 8) AppleWebKit/537.36 "
          "(KHTML, like Gecko) Chrome/120.0.0.0 Mobile Safari/537.36")
    for url in ARM64_XAPK_URLS:
        for attempt in range(3):
            try:
                if dst.exists():
                    dst.unlink()
                log("downloading arm64 XAPK:", url, "attempt", attempt + 1)
                req = urllib.request.Request(url, headers={
                    "User-Agent": ua,
                    "Accept": "*/*",
                    "Accept-Encoding": "identity",
                    "Referer": "https://apkpure.com/",
                })
                with urllib.request.urlopen(req, timeout=180) as r, open(dst, "wb") as f:
                    log("arm64 http status:", getattr(r, "status", "?"), "final url:", r.geturl())
                    shutil.copyfileobj(r, f)
                log("arm64 XAPK size:", dst.stat().st_size)
                if dst.stat().st_size < 100000 or not zipfile.is_zipfile(dst):
                    log("arm64 download is not a valid zip")
                    continue
                with zipfile.ZipFile(dst) as z:
                    names = z.namelist()
                    log("arm64 XAPK entries:", names)
                    target = None
                    for n in names:
                        if "arm64" in n.lower() and n.endswith(".apk"):
                            target = n
                            break
                    if not target:
                        log("no arm64 split in downloaded XAPK")
                        break
                    data = z.read(target)
                out = WORK / "config.arm64_v8a.apk"
                out.write_bytes(data)
                with zipfile.ZipFile(out) as cz:
                    zn = cz.namelist()
                    libs = [x for x in zn if x.startswith("lib/") and x.endswith(".so")]
                    log("arm64 split file:", target, "size:", len(data), "libs:", libs)
                    if not libs:
                        log("arm64 split has no .so libs")
                        break
                return out
            except Exception as e:
                log("arm64 download error:", e)
                rc = shutil.which("curl")
                if rc:
                    rc2, out2 = run([rc, "-L", "--fail", "--retry", "3", "-A", ua,
                                     "-H", "Referer: https://apkpure.com/", "-o", dst, url])
                    if rc2 == 0 and dst.exists() and dst.stat().st_size >= 100000 and zipfile.is_zipfile(dst):
                        try:
                            with zipfile.ZipFile(dst) as z:
                                names = z.namelist()
                                log("arm64 XAPK entries (curl):", names)
                                target = next((n for n in names if "arm64" in n.lower() and n.endswith(".apk")), None)
                                if target:
                                    data = z.read(target)
                                    out = WORK / "config.arm64_v8a.apk"
                                    out.write_bytes(data)
                                    with zipfile.ZipFile(out) as cz:
                                        libs = [x for x in cz.namelist() if x.startswith("lib/") and x.endswith(".so")]
                                    log("arm64 split file (curl):", target, "size:", len(data), "libs:", libs)
                                    if libs:
                                        return out
                        except Exception as e2:
                            log("arm64 curl parse error:", e2)
    return None


def main():
    for stale in ("patch_ok.txt", "patch_changes.txt"):
        p = REPORT / stale
        if p.exists():
            p.unlink()
    if not XAPK.exists():
        raise RuntimeError("XAPK not found: " + str(XAPK))
    xdir = WORK / "xapk"
    xdir.mkdir(parents=True)
    with zipfile.ZipFile(XAPK) as z:
        z.extractall(xdir)
    base_apk = xdir / "com.nebula.hnx.apk"
    if not base_apk.exists():
        raise RuntimeError("base apk not found in XAPK")
    log("base apk:", base_apk, base_apk.stat().st_size)

    dec = WORK / "dec"
    rc, out = run(["apktool", "d", "-f", "-o", dec, base_apk])
    if rc != 0 or not (dec / "smali").exists():
        raise RuntimeError("apktool decode failed")

    # --- 1) PairIP license check off ---
    edit_smali(dec, "smali/com/pairip/licensecheck/LicenseClient.smali",
               lambda t: stub_void(t, "checkLicense(Landroid/content/Context;)V"))
    change("PairIP: LicenseClient.checkLicense() -> no-op (bỏ kiểm tra license Google Play)")

    # --- 2) Native binder: license state = ELITE, expiry 2100, no rejection ---
    nb = "smali/com/nebula/hnx/adb/server/binder/NebulaBinder.smali"

    def patch_binder(text):
        text = replace_method_raw(text, "licenseState()[J", [
            ".locals 5",
            "const/4 v4, 0x2",
            "new-array v0, v4, [J",
            "const/4 v4, 0x0",
            "const-wide/16 v2, 0x3",
            "aput-wide v2, v0, v4",
            "const/4 v4, 0x1",
            "const-wide v2, 0x%xL" % ELITE_EXPIRY_MS,
            "aput-wide v2, v0, v4",
            "return-object v0",
        ])
        text = stub_int(text, "submitLicense(Ljava/lang/String;Ljava/lang/String;)I", 0)
        text = stub_int(text, "restoreLicense(Ljava/lang/String;Ljava/lang/String;)I", 0)
        text = stub_long(text, "licenseEnt(Ljava/lang/String;)J", 0x7FFFFFFFFFFFFFFF)
        text = stub_int(text, "sessionMode(Ljava/lang/String;)I", 1)
        return text

    edit_smali(dec, nb, patch_binder)
    change("License: NebulaBinder.licenseState() -> [3 (Elite), 2100-01-01]; submitLicense/restoreLicense -> 0; licenseEnt -> Long.MAX_VALUE; sessionMode -> 1 (mode Competitive/Balanced chọn trong app vẫn giữ đúng)")

    # --- 2b) native APK signature check off (re-signed APK fails original signature check) ---
    def patch_int_native(text):
        text = stub_int(text, "a(Ljava/lang/String;)Z", 1)
        text = stub_void(text, "b(Lra;)V")
        return text

    edit_smali(dec, "smali/com/nebula/hnx/runtime/NebulaIntNative.smali", patch_int_native)
    change("Signature: NebulaIntNative.a() -> true, b() -> no-op (bỏ check chữ ký APK gốc; tiến trình ADB/NebulaService không còn halt(11) sau khi re-sign)")

    # --- 3) default license state in cn0 + fully local license/account (no server/login needed) ---
    def patch_cn0_clinit(text):
        return patch_cl_init(text)

    def patch_cn0_k(text):
        return replace_method_raw(text, "k(Landroid/content/Context;Ljava/lang/String;)V", [
            ".locals 2",
            "const/4 v0, 0x3",
            "sput v0, Lcn0;->m:I",
            "const-wide v0, 0x%xL" % ELITE_EXPIRY_MS,
            "sput-wide v0, Lcn0;->n:J",
            "invoke-static {}, Lcn0;->f()V",
            "return-void",
        ])

    def patch_cn0(text):
        return patch_cn0_k(patch_cn0_clinit(text))

    edit_smali(dec, "smali/cn0.smali", patch_cn0)
    change("License/Account: cn0 m=3 (Elite), n=2100-01-01; cn0.k() luôn Elite + phát thông báo UI, không gọi server/không cần đăng nhập hay lic_cache")

    # --- 4) remove credit spend/ticket when opening games + local credit server responses ---
    def patch_pr(text):
        text = replace_method_raw(text, "j(Ljava/lang/String;ILjava/util/ArrayList;)I", [
            ".locals 1",
            "const/4 v0, 0x0",
            "if-eqz p2, :h4x_ret",
            "const/4 v0, 0x1",
            ":h4x_ret",
            "return v0",
        ])
        local_json = ('{"result":"OK","balance":99999.9,"max":99999.9,"unlimited":true,'
                      '"cooldownMs":0,"nonce":"local","userId":"local","adReward":0.0,'
                      '"noAdReward":1.0,"adWaitMs":20000,"noAdWaitMs":20000,"granted":1.0}')
        text = replace_method_raw(text, "a(Ljava/lang/String;Lorg/json/JSONObject;)Lorg/json/JSONObject;", [
            ".locals 2",
            "new-instance v0, Lorg/json/JSONObject;",
            'const-string v1, "%s"' % local_json.replace('"', '\\"'),
            "invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V",
            "return-object v0",
        ])
        return text
    edit_smali(dec, "smali/pr.smali", patch_pr)
    change("Credits/Account: pr.j() trả mode trực tiếp (0 balanced, 1 competitive), không trừ credit/ticket; pr.a() trả JSON local (balance/unlimited + credit wait/claim) — không cần server hay đăng nhập")

    # --- 5) ads off: never init / load reward ad ---
    def patch_q71(text):
        text = stub_void(text, "a(Landroid/content/Context;)V")
        text = stub_void(text, "b()V")
        text = stub_void(text, "c(Landroid/content/Context;)V")
        return text
    edit_smali(dec, "smali/q71.smali", patch_q71)
    change("Ads: q71.a/b/c() -> no-op (không khởi tạo/không tải quảng cáo AdMob)")

    (REPORT / "patch_changes.txt").write_text("\n".join(CHANGES) + "\n", encoding="utf-8")

    # --- strip debug directives (.line / .local) so the rebuilt dex stays small ---
    removed = 0
    dbg_prefixes = (".line ", ".local ", ".end local", ".restart local", ".prologue")
    for sf in (dec / "smali").rglob("*.smali"):
        try:
            txt = sf.read_text(encoding="utf-8", errors="replace")
        except Exception:
            continue
        out_lines = []
        changed_any = False
        for line in txt.splitlines():
            st = line.strip()
            if st.startswith(dbg_prefixes):
                removed += 1
                changed_any = True
            else:
                out_lines.append(line)
        if changed_any:
            sf.write_text("\n".join(out_lines) + "\n", encoding="utf-8")
    log("stripped debug directives:", removed)
    change("Debug: bỏ .line/.local khỏi dex để giảm dung lượng (không đổi hành vi)")

    # --- build patched classes.dex from smali ---
    new_dex = None

    def try_bundled_smali():
        import glob
        jar = None
        cands = []
        for pat in ("/usr/share/java/*apktool*.jar", "/usr/share/apktool/*.jar", "/usr/lib/apktool/*.jar",
                    "/usr/share/java/apktool.jar"):
            cands += glob.glob(pat)
        for c in cands:
            if zipfile.is_zipfile(c):
                with zipfile.ZipFile(c) as z:
                    if "org/jf/smali/Main.class" in z.namelist():
                        jar = c
                        break
        if not jar:
            log("bundled smali Main not found in apktool jars:", cands)
            return None
        out_dex = WORK / "assembled.dex"
        rc, out = run(["java", "-cp", jar, "org.jf.smali.Main", "assemble", str(dec / "smali"), "-o", str(out_dex)])
        log("bundled smali rc:", rc, "jar:", jar)
        if rc == 0 and out_dex.exists():
            return out_dex.read_bytes()
        return None

    new_dex = try_bundled_smali()
    if not new_dex:
        log("bundled smali failed; trying apktool build")
        built = WORK / "built.apk"
        rc, out = run(["apktool", "b", dec, "-o", built])
        if built.exists():
            try:
                with zipfile.ZipFile(built) as bz:
                    if "classes.dex" in bz.namelist():
                        new_dex = bz.read("classes.dex")
            except Exception as e:
                log("read built apk error:", e)
        if not new_dex:
            for cand in list(WORK.rglob("classes.dex")) + list(dec.rglob("classes.dex")):
                log("candidate dex:", cand, cand.stat().st_size)
                new_dex = cand.read_bytes()
                break
    if not new_dex:
        raise RuntimeError("could not build patched classes.dex")
    log("new classes.dex size:", len(new_dex))

    # --- inject classes.dex into original base APK (resources untouched) ---
    apks_dir = WORK / "apks"
    apks_dir.mkdir(parents=True)
    patched_base = apks_dir / "com.nebula.hnx.apk"
    rebuild_base_apk(base_apk, new_dex, patched_base)
    split_names = []
    for p in sorted(xdir.glob("*.apk")):
        if p.name == "com.nebula.hnx.apk":
            continue
        split_names.append(p.name)
        rewrite_zip_without_sigs(p, apks_dir / p.name)
    # --- add official 64-bit (arm64-v8a) split from APKPure same version/signature ---
    arm64_split = fetch_arm64_split()
    if not arm64_split:
        raise RuntimeError("could not obtain arm64-v8a split (APKPure download failed)")
    if "config.arm64_v8a.apk" not in split_names:
        split_names.append("config.arm64_v8a.apk")
    rewrite_zip_without_sigs(arm64_split, apks_dir / "config.arm64_v8a.apk")
    change("64-bit: thêm split config.arm64_v8a.apk (APKPure 1.3.3 cùng signature gốc) — chạy được trên máy arm64-v8a lẫn armeabi-v7a")
    log("apks to sign:", ["com.nebula.hnx.apk"] + split_names)

    # --- keystore ---
    ks = WORK / "h4x.p12"
    keytool = find_tool("keytool")
    if not keytool:
        raise RuntimeError("keytool not found")
    rc, out = run([keytool, "-genkeypair", "-keystore", ks, "-storetype", "PKCS12",
                   "-storepass", KEY_PASS, "-keypass", KEY_PASS, "-alias", KEY_ALIAS,
                   "-keyalg", "RSA", "-keysize", "2048", "-validity", "10000",
                   "-dname", "CN=h4x_v1, O=h4x_v1, C=VN"])
    if not ks.exists():
        raise RuntimeError("keytool failed")

    apksigner = find_android_build_tool("apksigner") or find_tool("apksigner")
    zipalign = find_android_build_tool("zipalign") or find_tool("zipalign")
    log("apksigner:", apksigner, "| zipalign:", zipalign)
    if not apksigner:
        raise RuntimeError("apksigner not found")

    aligned_dir = WORK / "aligned"
    signed_dir = WORK / "signed"
    aligned_dir.mkdir()
    signed_dir.mkdir()
    for name in ["com.nebula.hnx.apk"] + split_names:
        src = apks_dir / name
        aligned = aligned_dir / name
        signed = signed_dir / name
        if zipalign:
            rc, out = run([zipalign, "-f", "-p", "4", src, aligned])
            if rc != 0 or not aligned.exists():
                raise RuntimeError("zipalign failed for " + name)
        else:
            shutil.copyfile(src, aligned)
        rc, out = run([apksigner, "sign", "--ks", ks, "--ks-key-alias", KEY_ALIAS,
                       "--ks-pass", "pass:" + KEY_PASS, "--key-pass", "pass:" + KEY_PASS,
                       "--v1-signing-enabled", "true", "--v2-signing-enabled", "true",
                       "--v3-signing-enabled", "true", "--min-sdk-version", "32",
                       "--out", signed, aligned])
        if rc != 0 or not signed.exists():
            raise RuntimeError("apksigner sign failed for " + name)
        rc, out = run([apksigner, "verify", "--verbose", "--print-certs", "--min-sdk-version", "32", signed])
        if rc != 0:
            raise RuntimeError("apksigner verify failed for " + name)

    # --- assemble patched XAPK ---
    out_xapk = OUTDIR / "Nebula_Touch_1.3.3_h4x_patched.xapk"
    if out_xapk.exists():
        out_xapk.unlink()
    with zipfile.ZipFile(out_xapk, "w", zipfile.ZIP_DEFLATED) as zout:
        p = xdir / "manifest.json"
        if p.exists():
            mj = json.loads(p.read_text(encoding="utf-8"))
            sc = mj.get("split_configs") or []
            if "config.arm64_v8a" not in sc:
                sc.append("config.arm64_v8a")
            mj["split_configs"] = sc
            sa = mj.get("split_apks") or []
            if not any(str(x.get("id", "")).startswith("config.arm64_v8a") for x in sa if isinstance(x, dict)):
                sa.append({"file": "config.arm64_v8a.apk", "id": "config.arm64_v8a"})
            mj["split_apks"] = sa
            mj["total_size"] = int(mj.get("total_size", 0)) + (WORK / "config.arm64_v8a.apk").stat().st_size
            zout.writestr("manifest.json", json.dumps(mj, ensure_ascii=False, separators=(",", ":")))
        icon = xdir / "icon.png"
        if icon.exists():
            zout.write(icon, "icon.png")
        for name in ["com.nebula.hnx.apk"] + split_names:
            zout.write(signed_dir / name, name)
    log("XAPK output:", out_xapk, out_xapk.stat().st_size, "sha256=" + sha256_file(out_xapk))

    # --- badging check on patched base ---
    aapt2 = find_android_build_tool("aapt2") or find_tool("aapt2")
    if aapt2:
        rc, out = run([aapt2, "dump", "badging", signed_dir / "com.nebula.hnx.apk"])
        log("badging rc:", rc)

    (REPORT / "patch_ok.txt").write_text(
        "OK\noutput=%s\nsize=%d\nsha256=%s\n\n%s\n" % (
            out_xapk.name, out_xapk.stat().st_size, sha256_file(out_xapk), "\n".join(CHANGES)),
        encoding="utf-8")
    (REPORT / "patch.log").write_text("\n".join(LOG) + "\n", encoding="utf-8")
    return 0


if __name__ == "__main__":
    code = 0
    try:
        code = main()
    except Exception:
        import traceback
        log(traceback.format_exc())
        code = 1
    (REPORT / "patch.log").write_text("\n".join(LOG) + "\n", encoding="utf-8")
    sys.exit(code)
