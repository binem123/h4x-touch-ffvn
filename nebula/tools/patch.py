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

sys.path.insert(0, str(Path(__file__).resolve().parent))
from vi_strings import VI_STRINGS, VI_ARRAYS_XML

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
MODULE_APK = ROOT / "nebula" / "source" / "h4x_touch_module.apk"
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


def normalize_dollar_resources(dec):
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
    log("normalized dollar resources: files=%d refs=%d" % (len(renames) // 2, changed))


def ensure_attrs(dec):
    attrs = dec / "res" / "values" / "attrs.xml"
    if not attrs.exists():
        return
    t = attrs.read_text(encoding="utf-8", errors="replace")
    add = ""
    for name in ("state_liftable", "state_lifted"):
        if ('name="%s"' % name) not in t:
            add += '    <attr name="%s" format="boolean" />\n' % name
    if add:
        t = t.replace("</resources>", add + "</resources>")
        attrs.write_text(t, encoding="utf-8")
        log("added missing attrs:", add.strip())


def patch_nebula_module(dec):
    man = dec / "AndroidManifest.xml"
    t = man.read_text(encoding="utf-8", errors="replace")
    if "com.h4x.touch.AutoClickService" not in t:
        snippet = (
            '        <activity android:exported="true" android:name="com.h4x.touch.AutoClickActivity" android:screenOrientation="portrait"/>\n'
            '        <service android:exported="true" android:label="H4X AutoClick Macro" android:name="com.h4x.touch.AutoClickService" android:permission="android.permission.BIND_ACCESSIBILITY_SERVICE">\n'
            '            <intent-filter>\n'
            '                <action android:name="android.accessibilityservice.AccessibilityService"/>\n'
            '            </intent-filter>\n'
            '            <meta-data android:name="android.accessibilityservice" android:resource="@xml/h4x_autoclick_config"/>\n'
            '        </service>\n'
        )
        idx = t.rfind("</application>")
        if idx < 0:
            raise RuntimeError("manifest </application> not found")
        t = t[:idx] + snippet + t[idx:]
        man.write_text(t, encoding="utf-8")
    xml_dir = dec / "res" / "xml"
    xml_dir.mkdir(parents=True, exist_ok=True)
    (xml_dir / "h4x_autoclick_config.xml").write_text(
        '<?xml version="1.0" encoding="utf-8"?>\n'
        '<accessibility-service xmlns:android="http://schemas.android.com/apk/res/android"\n'
        '    android:accessibilityEventTypes="typeWindowStateChanged"\n'
        '    android:accessibilityFeedbackType="feedbackGeneric"\n'
        '    android:accessibilityFlags="flagDefault"\n'
        '    android:canPerformGestures="true"\n'
        '    android:description="@string/h4x_autoclick_desc"\n'
        '    android:notificationTimeout="50" />\n',
        encoding="utf-8")
    sp = dec / "res" / "values" / "strings.xml"
    st = sp.read_text(encoding="utf-8", errors="replace")
    if 'name="h4x_autoclick_desc"' not in st:
        st = st.replace(
            "</resources>",
            '    <string name="h4x_autoclick_desc">Bấm liên tục tại vị trí đã chọn — spam keo Free Fire VN</string>\n</resources>')
        sp.write_text(st, encoding="utf-8")
    lp = dec / "res" / "layout" / "fragment_setting.xml"
    lt = lp.read_text(encoding="utf-8", errors="replace")
    if "btn_h4x_autoclick" not in lt:
        row = (
            '            <LinearLayout android:clickable="true" android:focusable="true" android:id="@+id/btn_h4x_autoclick" style="@style/HomeRow">\n'
            '                <ImageView android:src="@drawable/ic_tap" style="@style/HomeRowIcon" />\n'
            '                <TextView android:text="AutoClick Macro" style="@style/HomeRowTitle" />\n'
            '                <ImageView style="@style/HomeRowChevron" />\n'
            '            </LinearLayout>\n'
        )
        pos = lt.find('<LinearLayout android:id="@id/btn_manage_keymap"')
        if pos < 0:
            pos = lt.find('<LinearLayout android:id="@+id/btn_manage_keymap"')
        if pos < 0:
            raise RuntimeError("btn_manage_keymap row not found in fragment_setting.xml")
        lt = lt[:pos] + row + lt[pos:]
        lp.write_text(lt, encoding="utf-8")
    settings = dec / "smali" / "cd1.smali"
    if not settings.exists():
        raise RuntimeError("settings fragment smali not found: smali/cd1.smali")
    slines = settings.read_text(encoding="utf-8", errors="replace").splitlines()
    if not any("NebulaHook;->attachSettings" in l for l in slines):
        ms, me = find_method_block(slines, "E(Landroid/view/View;Landroid/os/Bundle;)V")
        insert_at = ms + 1
        for i in range(ms + 1, me):
            if slines[i].strip().startswith(".locals"):
                insert_at = i + 1
                break
        slines.insert(insert_at, "    invoke-static {p1}, Lcom/h4x/touch/NebulaHook;->attachSettings(Landroid/view/View;)V")
        settings.write_text("\n".join(slines) + "\n", encoding="utf-8")
    log("patched Nebula module hooks: manifest + strings + settings row + NebulaHook + SettingsFragment(cd1) hook")


def fix_manifest_fgs(dec):
    """apktool 2.7.0 doesn't know shortService/specialUse flags (API 34) and decodes them as '',
    which drops foregroundServiceType on rebuild -> MainForegroundService crashes on Android 14/15
    (MissingForegroundServiceTypeException) and the in-game overlay/menu never appears."""
    p = dec / "AndroidManifest.xml"
    t = p.read_text(encoding="utf-8", errors="replace")
    for name, fgs in (
        ("com.nebula.hnx.adb.activation.AdbPairingService", "shortService"),
        ("com.nebula.hnx.activity.service.MainForegroundService", "specialUse"),
    ):
        pat = re.compile(r'<service\b[^>]*?android:name="' + re.escape(name) + r'"[^>]*?>')

        def repl(m, fgs=fgs):
            tag = m.group(0)
            if 'android:foregroundServiceType=' in tag:
                return re.sub(r'android:foregroundServiceType="[^"]*"',
                              'android:foregroundServiceType="%s"' % fgs, tag, count=1)
            return tag.replace('android:name=', 'android:foregroundServiceType="%s" android:name=' % fgs, 1)

        t, n = pat.subn(repl, t)
        if n == 0:
            raise RuntimeError("service tag not found in manifest: " + name)
    if 'android:foregroundServiceType="shortService"' not in t or 'android:foregroundServiceType="specialUse"' not in t:
        raise RuntimeError("foregroundServiceType fix did not apply")
    p.write_text(t, encoding="utf-8")
    change("Manifest: sửa foregroundServiceType mà apktool 2.7.0 làm rỗng (AdbPairingService=shortService, MainForegroundService=specialUse) — trước đây MainForegroundService crash trên Android 14/15 nên mất menu nổi trong game")


def localize_vietnamese(dec):
    """Dịch toàn bộ chuỗi giao diện Nebula sang tiếng Việt (strings.xml + arrays + chữ cứng trong layout)."""
    sp = dec / "res" / "values" / "strings.xml"
    t = sp.read_text(encoding="utf-8", errors="replace")

    def esc(s):
        return (s.replace("&", "&amp;").replace("<", "&lt;")
                 .replace(">", "&gt;").replace('"', "&quot;"))

    changed = 0
    for name, val in VI_STRINGS.items():
        pat = re.compile(r'(<string name="' + re.escape(name) + r'">)(.*?)(</string>)', re.S)

        def repl(m, val=val):
            return m.group(1) + esc(val) + m.group(3)

        t, n = pat.subn(repl, t, count=1)
        if n:
            changed += 1
    sp.write_text(t, encoding="utf-8")
    log("localized strings: %d/%d" % (changed, len(VI_STRINGS)))

    ap = dec / "res" / "values" / "arrays.xml"
    ap.write_text(VI_ARRAYS_XML, encoding="utf-8")

    layout_repl = {
        "overlay_floating_menu.xml": [("Pembersih Ram", "Dọn RAM")],
        "overlay_settings_target.xml": [
            ("Tap tidak memiliki pengaturan", "Chạm không có cài đặt"),
            ("Repeat Tap", "Chạm lặp"),
            ("Double Tap", "Chạm đúp"),
            ("Release Tap", "Chạm nhả"),
            ('android:text="Tap"', 'android:text="Chạm"'),
            ("BATAL", "HỦY"),
            ("SIMPAN", "LƯU"),
        ],
        "overlay_settings_crosshair.xml": [("POSITION", "VỊ TRÍ"), ("STYLE", "KIỂU")],
        "overlay_mapping_editor.xml": [("Trigger 1", "Kích hoạt 1")],
        "card_wireless_debugging.xml": [("Instruksi", "Hướng dẫn"), ('android:text="Start"', 'android:text="Bắt đầu"')],
        "card_root.xml": [('android:text="Start"', 'android:text="Bắt đầu"')],
        "card_shizuku.xml": [('android:text="Start"', 'android:text="Bắt đầu"')],
        "item_add_game.xml": [("App Name", "Tên ứng dụng")],
        "item_target_list.xml": [("Name Target", "Tên mục tiêu"), ("Target subtitle", "Mô tả mục tiêu")],
        "dialog_update.xml": [("-Added Sensivity Optimize", "-Thêm tối ưu độ nhạy")],
        "floating_clear_ram.xml": [("Membersihkan", "Đang dọn…")],
    }
    ldir = dec / "res" / "layout"
    for fname, pairs in layout_repl.items():
        p = ldir / fname
        if not p.exists():
            continue
        lt = p.read_text(encoding="utf-8", errors="replace")
        orig = lt
        for a, b in pairs:
            lt = lt.replace(a, b)
        if fname == "floating_clear_ram.xml":
            lt = re.sub(r'android:text="Menyiapkan[^"]*"', 'android:text="Đang chuẩn bị…"', lt)
        if lt != orig:
            p.write_text(lt, encoding="utf-8")
    change("Việt hóa toàn bộ giao diện Nebula: %d chuỗi strings.xml, EULA/arrays, nhãn cứng trong layout (menu nổi, target, crosshair, thông báo…)" % changed)


def verify_manifest_fgs(apk):
    aapt2 = find_android_build_tool("aapt2") or find_tool("aapt2")
    if not aapt2:
        log("manifest foregroundServiceType verify skipped (no aapt2)")
        return
    p = subprocess.run([aapt2, "dump", "xmltree", str(apk), "--file", "AndroidManifest.xml"],
                       stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True, errors="replace", timeout=180)
    vals = []
    for line in (p.stdout or "").splitlines():
        if "foregroundServiceType" in line:
            m = re.search(r"\)=0x([0-9a-fA-F]+)", line)
            if m:
                vals.append(int(m.group(1), 16))
    log("built foregroundServiceType values:", [hex(v) for v in vals])
    if 0x800 not in vals or 0x40000000 not in vals:
        raise RuntimeError("foregroundServiceType lost after rebuild: %s" % [hex(v) for v in vals])


def patch_menu_layout(dec):
    lp = dec / "res" / "layout" / "overlay_floating_menu.xml"
    t = lp.read_text(encoding="utf-8", errors="replace")
    old_path = "M239.98,134.92l-11.33,13.17h-212.24l-15.02,-16.08v-111.08l15.02,-19h138.85l11.61,15h206.28l11.61,-15h138.85l15.02,19v111.08l-15.02,16.08h-212.24l-11.33,-13.17z"
    new_path = "M239.98,174.92l-11.33,13.17h-212.24l-15.02,-16.08v-151.08l15.02,-19h138.85l11.61,15h206.28l11.61,-15h138.85l15.02,19v151.08l-15.02,16.08h-212.24l-11.33,-13.17z"
    if t.count(old_path) != 1:
        raise RuntimeError("menu hitPathData anchor count != 1")
    t = t.replace(old_path, new_path)
    if t.count('app:hitViewportHeight="150.0"') != 1:
        raise RuntimeError("hitViewportHeight anchor count != 1")
    t = t.replace('app:hitViewportHeight="150.0"', 'app:hitViewportHeight="190.0"')
    if t.count('android:layout_height="@dimen/_130sdp"') != 1:
        raise RuntimeError("layout_menu_content height anchor count != 1")
    t = t.replace('android:layout_height="@dimen/_130sdp"', 'android:layout_height="@dimen/_165sdp"')
    if t.count('android:layout_height="@dimen/_120sdp"') != 2:
        raise RuntimeError("group height anchor count != 2")
    t = t.replace('android:layout_height="@dimen/_120sdp"', 'android:layout_height="@dimen/_160sdp"')

    def menu_row(btn_id, icon, label):
        return (
            '                    <LinearLayout android:layout_width="fill_parent" android:layout_height="wrap_content" android:layout_marginTop="@dimen/_5sdp">\n'
            '                        <LinearLayout android:gravity="center|top" android:orientation="vertical" android:layout_width="0.0dip" android:layout_height="wrap_content" android:layout_weight="1.0">\n'
            '                            <LinearLayout android:gravity="center" android:orientation="vertical" android:id="@+id/' + btn_id + '" android:background="@drawable/bg_floating_icon_inactive" android:layout_width="@dimen/_26sdp" android:layout_height="@dimen/_26sdp">\n'
            '                                <ImageView android:layout_gravity="center" android:layout_width="@dimen/_15sdp" android:layout_height="@dimen/_15sdp" android:src="@drawable/' + icon + '" />\n'
            '                            </LinearLayout>\n'
            '                            <TextView android:textSize="@dimen/_7sdp" android:textColor="@color/anti_flash_white" android:ellipsize="end" android:gravity="center" android:layout_gravity="center" android:layout_width="@dimen/_40sdp" android:layout_height="wrap_content" android:layout_marginTop="@dimen/_3sdp" android:text="' + label + '" android:maxLines="2" android:fontFamily="@font/sf_pro_light" />\n'
            '                        </LinearLayout>\n'
            '                    </LinearLayout>\n'
        )

    anchor_right = '<LinearLayout android:gravity="center" android:layout_gravity="end|center"'
    ridx = t.find(anchor_right)
    if ridx < 0:
        raise RuntimeError("right menu group anchor not found")
    lclose = t.rfind('</LinearLayout>', 0, ridx)
    if lclose < 0:
        raise RuntimeError("left menu group close not found")
    t = t[:lclose] + menu_row("button_h4x_autoclick", "ic_tap", "AutoClick") + t[lclose:]

    ridx = t.find(anchor_right)
    m = re.search(r'</LinearLayout>(\s*)</FrameLayout>', t[ridx:])
    if not m:
        raise RuntimeError("right menu group close not found")
    pos = ridx + m.start()
    t = t[:pos] + menu_row("button_h4x_maxfixlag", "ic_streamline", "Siêu Max") + t[pos:]
    lp.write_text(t, encoding="utf-8")
    change("Menu trong game: thêm 2 module vào menu nổi Nebula (AutoClick + Siêu Max), kéo cao panel 130→165sdp + hình nền/hit-path theo")

    bgp = dec / "res" / "drawable" / "bg_floating_content_top.xml"
    bt = bgp.read_text(encoding="utf-8", errors="replace")
    if bt.count('android:height="@dimen/_130sdp"') != 1 or bt.count('android:viewportHeight="150.0"') != 1:
        raise RuntimeError("bg_floating_content_top anchors not found")
    bt = bt.replace('android:height="@dimen/_130sdp"', 'android:height="@dimen/_165sdp"')
    bt = bt.replace('android:viewportHeight="150.0"', 'android:viewportHeight="190.0"')
    if bt.count(old_path) != 1:
        raise RuntimeError("bg_floating_content_top path anchor count != 1")
    bt = bt.replace(old_path, new_path)
    bgp.write_text(bt, encoding="utf-8")


def patch_menu_hook(dec):
    p = dec / "smali" / "f40.smali"
    if not p.exists():
        raise RuntimeError("menu controller smali not found: smali/f40.smali")
    t = p.read_text(encoding="utf-8", errors="replace")
    pat = re.compile(r'^([ \t]*)iput-object v8, v10, Lh50;->e:Landroid/view/View;[ \t]*$', re.M)
    if len(pat.findall(t)) != 1:
        raise RuntimeError("menu inflate anchor count != 1 in f40.smali")
    t = pat.sub(lambda m: m.group(0).rstrip() + "\n\n    invoke-static {v8}, Lcom/h4x/touch/NebulaHook;->attachMenu(Landroid/view/View;)V", t, count=1)
    p.write_text(t, encoding="utf-8")
    change("Menu trong game: gắn NebulaHook.attachMenu() ngay sau khi Nebula inflate menu nổi (gắn click cho AutoClick + Siêu Max)")


def patch_graphics_supermax(dec):
    v9 = dec / "smali" / "v9.smali"
    if not v9.exists():
        raise RuntimeError("v9.smali not found")
    vt = v9.read_text(encoding="utf-8", errors="replace")
    body = [
        ".locals 8",
        "const/4 v0, 0x0",
        "new-array v0, v0, [Ljava/lang/String;",
        "",
        'const-string v1, "forceTextureLodOffset1"',
        "filled-new-array {v1}, [Ljava/lang/String;",
        "move-result-object v1",
        "",
        'const-string v2, "forceTextureLodOffset2"',
        "filled-new-array {v2}, [Ljava/lang/String;",
        "move-result-object v2",
        "",
        'const-string v3, "forceTextureLodOffset3"',
        'const-string v4, "forceNearestMipFiltering"',
        "filled-new-array {v4, v3}, [Ljava/lang/String;",
        "move-result-object v3",
        "",
        'const-string v5, "forceTextureLodOffset4"',
        "filled-new-array {v4, v5}, [Ljava/lang/String;",
        "move-result-object v5",
        "",
        'const-string v6, "forceNearestFiltering"',
        'const-string v7, "forceTextureLodOffset4"',
        'const-string v4, "limitSampleCountTo2"',
        "filled-new-array {v6, v7, v4}, [Ljava/lang/String;",
        "move-result-object v7",
        "",
        "move-object v4, v5",
        "move-object v5, v7",
        "",
        "filled-new-array/range {v0 .. v5}, [[Ljava/lang/String;",
        "move-result-object v7",
        "sput-object v7, Lv9;->a:[[Ljava/lang/String;",
        "",
        'const-string v1, "forceNearestFiltering"',
        'const-string v2, "forceNearestMipFiltering"',
        "filled-new-array {v1, v2}, [Ljava/lang/String;",
        "move-result-object v1",
        "sput-object v1, Lv9;->b:[Ljava/lang/String;",
        "",
        "array-length v7, v7",
        "sput v7, Lv9;->c:I",
        "",
        'const-string v0, "[A-Za-z0-9_.]+"',
        "invoke-static {v0}, Ljava/util/regex/Pattern;->compile(Ljava/lang/String;)Ljava/util/regex/Pattern;",
        "move-result-object v0",
        "sput-object v0, Lv9;->d:Ljava/util/regex/Pattern;",
        "",
        "return-void",
    ]
    v9.write_text(replace_method_raw(vt, "<clinit>()V", body), encoding="utf-8")

    tb0 = dec / "smali" / "tb0.smali"
    if not tb0.exists():
        raise RuntimeError("tb0.smali not found")
    tt = tb0.read_text(encoding="utf-8", errors="replace")
    lines = tt.splitlines()
    ms, me = find_method_block(lines, "<clinit>()V")
    size_ok = False
    arr_end = None
    for i in range(ms, me):
        st = lines[i].strip()
        if st == "const/4 v0, 0x5":
            lines[i] = lines[i].replace("0x5", "0x6")
            size_ok = True
        if st == ".end array-data":
            arr_end = i
    if not size_ok or arr_end is None:
        raise RuntimeError("tb0 clinit anchors not found")
    lines.insert(arr_end, "    0x3da3d70a    # 0.08f")
    tb0.write_text("\n".join(lines) + "\n", encoding="utf-8")
    change("Game Space → Graphics: 6 tầng Thấp→Max dùng lại lọc texture của Nebula (LOD offset 1..4 + nearest mip), Max thêm nearest filtering + giới hạn MSAA; KHÔNG downscale màn hình nên không mờ cả màn hình")


def patch_game_space_sliders(dec):
    """Thêm 2 thanh kéo Khoá FPS / Khoá Hz vào Game Space → Đồ họa và nối vào NebulaHook."""
    lp = dec / "res" / "layout" / "fragment_game_space.xml"
    lt = lp.read_text(encoding="utf-8", errors="replace")
    lines = lt.splitlines()
    changed_panel = False
    insert_at = None
    for i, line in enumerate(lines):
        if '@id/spacePanel' in line and '@dimen/_140sdp' in line:
            lines[i] = line.replace('@dimen/_140sdp', '@dimen/_300sdp')
            changed_panel = True
        if '@id/btn_space_graphics_reset' in line and line.rstrip().endswith('/>'):
            insert_at = i + 1
    if not changed_panel:
        raise RuntimeError("spacePanel height anchor not found")
    if insert_at is None:
        raise RuntimeError("btn_space_graphics_reset anchor not found")

    def slider_rows(prefix, label):
        return [
            '                <LinearLayout android:gravity="center_vertical" android:orientation="horizontal" android:layout_width="fill_parent" android:layout_height="wrap_content" android:layout_marginTop="@dimen/_4sdp">',
            '                    <TextView android:textSize="@dimen/_9sdp" android:textColor="@color/anti_flash_white" android:layout_width="0.0dip" android:layout_height="wrap_content" android:text="' + label + '" android:includeFontPadding="false" android:layout_weight="1.0" android:fontFamily="@font/gfbold" />',
            '                    <TextView android:textSize="@dimen/_8sdp" android:textColor="@color/anti_flash_white" android:id="@+id/' + prefix + 'Value" android:layout_width="wrap_content" android:layout_height="wrap_content" android:text="Tắt" android:includeFontPadding="false" android:fontFamily="@font/gflight" />',
            '                </LinearLayout>',
            '                <SeekBar android:id="@+id/' + prefix + 'Seek" android:background="@null" android:paddingTop="@dimen/_2sdp" android:paddingBottom="@dimen/_2sdp" android:layout_width="fill_parent" android:layout_height="wrap_content" android:maxHeight="@dimen/_5sdp" android:progressDrawable="@drawable/space_seekbar_track" android:minHeight="@dimen/_10sdp" android:thumb="@drawable/space_seekbar_thumb" android:thumbOffset="0.0dip" android:paddingStart="@dimen/_1sdp" android:paddingEnd="@dimen/_1sdp" android:splitTrack="false" android:progressTint="#b3ffffff" android:progressBackgroundTint="#29ffffff" />',
        ]

    deep_row = [
        '                <LinearLayout android:gravity="center_vertical" android:orientation="horizontal" android:clickable="true" android:focusable="true" android:id="@+id/spaceDeepFixlagRow" android:layout_width="fill_parent" android:layout_height="wrap_content" android:layout_marginTop="@dimen/_6sdp">',
        '                    <TextView android:textSize="@dimen/_9sdp" android:textColor="@color/anti_flash_white" android:layout_width="0.0dip" android:layout_height="wrap_content" android:text="Deep FixLag (xoá shader data game)" android:includeFontPadding="false" android:layout_weight="1.0" android:fontFamily="@font/gfbold" />',
        '                    <TextView android:textSize="@dimen/_8sdp" android:textColor="@color/anti_flash_white" android:id="@+id/spaceDeepFixlagValue" android:layout_width="wrap_content" android:layout_height="wrap_content" android:text="Tắt" android:includeFontPadding="false" android:fontFamily="@font/gflight" />',
        '                </LinearLayout>',
    ]
    style_row = [
        '                <LinearLayout android:gravity="center_vertical" android:orientation="horizontal" android:layout_width="fill_parent" android:layout_height="wrap_content" android:layout_marginTop="@dimen/_4sdp">',
        '                    <TextView android:textSize="@dimen/_9sdp" android:textColor="@color/anti_flash_white" android:layout_width="0.0dip" android:layout_height="wrap_content" android:text="Kiểu đồ họa" android:includeFontPadding="false" android:layout_weight="1.0" android:fontFamily="@font/gfbold" />',
        '                    <TextView android:textSize="@dimen/_8sdp" android:textColor="@color/anti_flash_white" android:id="@+id/spaceGfxStyleValue" android:layout_width="wrap_content" android:layout_height="wrap_content" android:text="Tắt" android:includeFontPadding="false" android:fontFamily="@font/gflight" />',
        '                </LinearLayout>',
        '                <SeekBar android:id="@+id/spaceGfxStyleSeek" android:background="@null" android:paddingTop="@dimen/_2sdp" android:paddingBottom="@dimen/_2sdp" android:layout_width="fill_parent" android:layout_height="wrap_content" android:maxHeight="@dimen/_5sdp" android:progressDrawable="@drawable/space_seekbar_track" android:minHeight="@dimen/_10sdp" android:thumb="@drawable/space_seekbar_thumb" android:thumbOffset="0.0dip" android:paddingStart="@dimen/_1sdp" android:paddingEnd="@dimen/_1sdp" android:splitTrack="false" android:progressTint="#b3ffffff" android:progressBackgroundTint="#29ffffff" />',
    ]
    rows = slider_rows("spaceLockFps", "Khoá FPS") + slider_rows("spaceLockHz", "Khoá Hz") + deep_row + style_row
    lines[insert_at:insert_at] = rows

    # Bọc cột phải trong ScrollView để không bị cắt mất thanh kéo trên khi màn hình thấp
    wrap_open = False
    for i, line in enumerate(lines):
        if ('android:layout_marginStart="@dimen/_16sdp"' in line
                and 'android:gravity="center_vertical"' in line
                and 'android:orientation="vertical"' in line):
            lines[i:i + 1] = [
                '                <ScrollView android:layout_width="0.0dip" android:layout_height="fill_parent" android:layout_weight="1.0" android:layout_marginStart="@dimen/_16sdp" android:fillViewport="true" android:overScrollMode="never">',
                '                    <LinearLayout android:gravity="center_vertical" android:orientation="vertical" android:layout_width="fill_parent" android:layout_height="wrap_content">',
            ]
            wrap_open = True
            break
    if not wrap_open:
        raise RuntimeError("right column anchor not found for ScrollView wrap")
    glass_idx = None
    for i, line in enumerate(lines):
        if line.strip() == '</com.nebula.hnx.client.widget.GlassFrameLayout>':
            glass_idx = i
            break
    if glass_idx is None:
        raise RuntimeError("spacePanel close not found")
    closes = [i for i in range(glass_idx) if lines[i].strip() == '</LinearLayout>']
    if len(closes) < 2:
        raise RuntimeError("column close anchor not found")
    lines.insert(closes[-2] + 1, '                </ScrollView>')

    lp.write_text("\n".join(lines) + "\n", encoding="utf-8")

    qb0 = dec / "smali" / "qb0.smali"
    if not qb0.exists():
        raise RuntimeError("qb0.smali not found")
    qt = qb0.read_text(encoding="utf-8", errors="replace")
    qlines = qt.splitlines()
    ms, me = find_method_block(qlines, "E(Landroid/view/View;Landroid/os/Bundle;)V")
    if not any("NebulaHook;->attachGameSpace" in l for l in qlines[ms:me]):
        ins = ms + 1
        for i in range(ms + 1, me):
            if qlines[i].strip().startswith(".locals"):
                ins = i + 1
                break
        qlines.insert(ins, "    invoke-static/range {p1 .. p1}, Lcom/h4x/touch/NebulaHook;->attachGameSpace(Landroid/view/View;)V")
    qt = "\n".join(qlines) + "\n"
    a1 = "    iput-object v0, p0, Lqb0;->V:Ljava/lang/String;"
    a2 = "    iput-object p1, p0, Lqb0;->V:Ljava/lang/String;"
    if qt.count(a1) != 1 or qt.count(a2) != 1:
        raise RuntimeError("qb0 package anchors count mismatch: %d / %d" % (qt.count(a1), qt.count(a2)))
    qt = qt.replace(a1, a1 + "\n\n    invoke-static {v0}, Lcom/h4x/touch/NebulaHook;->setGamePackage(Ljava/lang/String;)V", 1)
    qt = qt.replace(a2, a2 + "\n\n    invoke-static/range {p1 .. p1}, Lcom/h4x/touch/NebulaHook;->setGamePackage(Ljava/lang/String;)V", 1)
    qb0.write_text(qt, encoding="utf-8")
    change("Game Space → Đồ họa: Khoá FPS + Khoá Hz, Deep FixLag (xoá shader data game, cảnh báo ban, backup/hoàn tác), thanh kéo Kiểu đồ họa 6 mức (Tắt, Pixel Minecraft, FixLag nhẹ/vừa/mạnh, Siêu Max), lưu riêng từng game")


def extract_module_dex():
    if not MODULE_APK.exists():
        raise RuntimeError("module APK not found: " + str(MODULE_APK))
    with zipfile.ZipFile(MODULE_APK) as z:
        if "classes.dex" not in z.namelist():
            raise RuntimeError("module APK has no classes.dex")
        return z.read("classes.dex")


def compare_resource_ids(orig_apk, built_apk):
    aapt2 = find_android_build_tool("aapt2") or find_tool("aapt2")
    if not aapt2:
        log("resource-id compare skipped (no aapt2)")
        return
    try:
        def dump2(apk):
            p = subprocess.run([aapt2, "dump", "resources", str(apk)],
                               stdout=subprocess.PIPE, stderr=subprocess.STDOUT,
                               text=True, errors="replace", timeout=300)
            return p.stdout or ""
        def parse(out):
            mapping = {}
            rx = re.compile(r"resource (0x[0-9a-fA-F]+) ([^\s]+)")
            for line in out.splitlines():
                m = rx.search(line)
                if m:
                    mapping[m.group(2).replace("$", "")] = m.group(1).lower()
            return mapping
        a = parse(dump2(orig_apk))
        b = parse(dump2(built_apk))
        common = [k for k in a if k in b]
        diff = [k for k in common if a[k] != b[k]]
        missing = [k for k in a if k not in b]
        log("resource ids: orig=%d built=%d common=%d moved=%d missing=%d" % (
            len(a), len(b), len(common), len(diff), len(missing)))
        if diff:
            log("resource id moved samples:", [(k, a[k], b[k]) for k in diff[:10]])
        if missing:
            log("resource id missing samples:", missing[:10])
    except Exception as e:
        log("resource-id compare error:", e)


def rebuild_base_apk_with_module(orig_apk, built_apk, new_dex, module_dex, out_apk):
    with zipfile.ZipFile(orig_apk) as oz, zipfile.ZipFile(built_apk) as bz, \
            zipfile.ZipFile(out_apk, "w") as zout:
        for item in oz.infolist():
            if item.is_dir():
                continue
            name = item.filename
            if name in ("classes.dex", "AndroidManifest.xml", "resources.arsc") or name.startswith("res/") \
                    or is_root_sig_entry(name):
                continue
            data = oz.read(name)
            ni = zipfile.ZipInfo(name, date_time=item.date_time)
            ni.compress_type = item.compress_type
            ni.external_attr = item.external_attr
            zout.writestr(ni, data)
        for item in bz.infolist():
            if item.is_dir():
                continue
            name = item.filename
            if name in ("AndroidManifest.xml", "resources.arsc") or name.startswith("res/"):
                data = bz.read(name)
                ni = zipfile.ZipInfo(name, date_time=item.date_time)
                ni.compress_type = item.compress_type
                ni.external_attr = item.external_attr
                zout.writestr(ni, data)
        ni = zipfile.ZipInfo("classes.dex", date_time=(2026, 1, 1, 0, 0, 0))
        ni.compress_type = zipfile.ZIP_DEFLATED
        zout.writestr(ni, new_dex)
        ni = zipfile.ZipInfo("classes2.dex", date_time=(2026, 1, 1, 0, 0, 0))
        ni.compress_type = zipfile.ZIP_DEFLATED
        zout.writestr(ni, module_dex)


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
    aapt2_path = find_android_build_tool("aapt2") or find_tool("aapt2")
    if aapt2_path:
        os.environ["PATH"] = str(Path(aapt2_path).parent) + os.pathsep + os.environ.get("PATH", "")
        log("aapt2:", aapt2_path)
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

    fix_manifest_fgs(dec)
    localize_vietnamese(dec)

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

    # --- 6) add AutoClick Macro module (H4X Touch classes2.dex + Nebula Settings entry) ---
    patch_nebula_module(dec)
    change("Module: thêm AutoClick Macro vào Nebula (Cài đặt → AutoClick Macro): đặt vị trí nút Keo, giữ nút AUTO để spam hoặc bật/tắt, 0.001–100ms, vẫn kéo tâm")

    # --- 6b) menu nổi trong game: thêm module AutoClick + Siêu Max, và mức 'Siêu Max' cho Graphics ---
    patch_menu_layout(dec)
    patch_menu_hook(dec)
    patch_graphics_supermax(dec)
    patch_game_space_sliders(dec)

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

    # --- normalize resources for aapt2 rebuild (Nebula has $-prefixed drawable files) ---
    normalize_dollar_resources(dec)
    ensure_attrs(dec)

    # --- build patched APK (classes.dex + rebuilt AndroidManifest/resources) ---
    new_dex = None
    built_apk = WORK / "built.apk"
    rc, out = run(["apktool", "b", "--use-aapt2", dec, "-o", built_apk])
    if (rc != 0 or not built_apk.exists()) and ("use-aapt2" in (out or "").lower()
                                                or "unrecognized" in (out or "").lower()
                                                or "unknown option" in (out or "").lower()):
        log("retrying apktool build without --use-aapt2")
        built_apk.unlink(missing_ok=True)
        rc, out = run(["apktool", "b", dec, "-o", built_apk])
    if built_apk.exists():
        try:
            with zipfile.ZipFile(built_apk) as bz:
                if "classes.dex" in bz.namelist():
                    new_dex = bz.read("classes.dex")
                    log("built apk entries:", len(bz.namelist()))
        except Exception as e:
            log("read built apk error:", e)
    if not new_dex:
        raise RuntimeError("could not build patched classes.dex/resources (apktool b --use-aapt2 rc=%s)" % rc)
    log("new classes.dex size:", len(new_dex))
    verify_manifest_fgs(built_apk)
    compare_resource_ids(base_apk, built_apk)

    # --- inject classes.dex/classes2.dex + rebuilt resources into base APK ---
    apks_dir = WORK / "apks"
    apks_dir.mkdir(parents=True)
    patched_base = apks_dir / "com.nebula.hnx.apk"
    module_dex = extract_module_dex()
    log("module classes.dex size:", len(module_dex))
    rebuild_base_apk_with_module(base_apk, built_apk, new_dex, module_dex, patched_base)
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

    # --- keystore (dùng khoá cố định nebula/h4x.p12 để cài đè giữ nguyên dữ liệu/pairing) ---
    ks_src = ROOT / "nebula" / "h4x.p12"
    ks = WORK / "h4x.p12"
    keytool = find_tool("keytool")
    if not keytool:
        raise RuntimeError("keytool not found")
    if not ks_src.exists():
        ks_src.parent.mkdir(parents=True, exist_ok=True)
        rc, out = run([keytool, "-genkeypair", "-keystore", ks_src, "-storetype", "PKCS12",
                       "-storepass", KEY_PASS, "-keypass", KEY_PASS, "-alias", KEY_ALIAS,
                       "-keyalg", "RSA", "-keysize", "2048", "-validity", "10000",
                       "-dname", "CN=h4x_v1, O=h4x_v1, C=VN"])
        if not ks_src.exists():
            raise RuntimeError("keytool failed")
        change("Khoá ký cố định: tạo nebula/h4x.p12 — các bản sau cùng chữ ký, cài đè giữ nguyên dữ liệu & pairing ADB")
    shutil.copyfile(ks_src, ks)
    if not ks.exists():
        raise RuntimeError("keystore copy failed")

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
