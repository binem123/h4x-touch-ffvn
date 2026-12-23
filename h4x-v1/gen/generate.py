#!/usr/bin/env python3
"""Build the h4x_v1 "20X Edition" files from the previous h4x_v1 base files.

Outputs (in ./out):
  h4x_v1.mobileconfig                  (20x preference keys, new root cert, no China/DPI)
  h4x_v1.accessibilityPunctuationGroup (20x punctuation entries)
  h4x_v1.voicecontrolcommands          (20x voice commands)
  h4x_v1_INFO.txt                      (counts, hashes, install notes)
"""
import copy
import datetime
import hashlib
import json
import plistlib
import re
import traceback
import uuid
from pathlib import Path

ROOT = Path(__file__).resolve().parents[2]
BASE = ROOT / "h4x-v1" / "base"
OUT = ROOT / "out"
OUT.mkdir(parents=True, exist_ok=True)

FORBIDDEN = re.compile(r"(?i)china|\bdpi\b")
FORBIDDEN_UPPER = re.compile(r"H4X")

WEAPONS = [
    "M1014", "M1887", "M1887X", "M590", "MAG7", "SPAS12", "SCAJ", "TROGON", "MP40",
    "UMP", "MP5", "P90", "THOMPSON", "VSS", "M4A1", "AK47", "SCAR", "AUG", "GROZA",
    "M14", "PARAFAL", "XM8", "F2000", "AN94", "FAMAS", "SG4", "SKS", "WOODPECKER",
    "SVD", "M24", "KAR98K", "AWM", "ARCTIC50", "M82B", "KORD", "MG42", "M60",
    "GATLING", "PLASMA", "M79", "M1873", "MP7", "VECTOR", "BULLPUP", "M500",
    "AR15", "SCARLET", "DEAGLE", "ARNOVA", "THOMPSONX", "MP5X", "P90X", "UMP45",
    "M1887S", "SPASX", "M1014X", "FAMASX", "GROZAX", "AK47X", "M4A1X", "SCARX",
]

FF_ATTRS = [
    "aimassist", "headshot_bias", "recoil", "recoil_damping", "spread",
    "kickback_reduction", "horizontal_control", "vertical_limiter", "spray_predict",
    "spray_tracking", "ads_sensitivity", "ads_speed", "scope_sensitivity", "scope_snap",
    "fire_rate", "reload_speed", "damage_multiplier", "armor_penetration", "range_boost",
    "movement_speed", "hit_registration", "hitbox_bias", "hitbox_magnetism",
    "aim_snap_speed", "aim_snap_strength", "aim_snap_precision", "aim_acceleration",
    "aim_elasticity", "bullet_drop_compensation", "bullet_speed", "drag_coefficient",
    "drag_sensitivity", "gyro_assist", "gyro_sensitivity", "latency_compensation",
    "tick_compensation", "bloom_control", "crosshair_lock", "hipfire_spread",
    "jump_shot_accuracy", "crouch_accuracy", "run_accuracy", "quick_scope",
    "no_scope_accuracy", "sniper_stability", "close_range_bias",
]

TOUCH_KEYS = {
    "HoldDurationEnabled", "HoldDuration", "IgnoreRepeatEnabled", "TapAssistanceEnabled",
    "TapAssistance", "TapAssistanceGestureDelay", "SwipeSensitivity",
}

TOPICS = [
    "Touch", "Scroll", "Swipe", "Tap", "Hover", "Pointer", "Keyboard", "Drag",
    "Animation", "Transition", "Blur", "Glass", "Render", "Frame", "Display",
    "Brightness", "Refresh", "Haptic", "Audio", "Microphone", "Camera", "Photo",
    "Video", "Safari", "WebKit", "Mail", "Message", "AppStore", "Update", "Download",
    "Battery", "Charging", "Thermal", "Power", "CPU", "GPU", "Memory", "Network",
    "WiFi", "Cellular", "Latency", "Bluetooth", "Location", "Notification", "LockScreen",
    "HomeScreen", "Dock", "Widget", "Spotlight", "Multitasking", "Focus", "Voice",
    "Siri", "Accessibility", "Privacy", "Keychain", "Storage", "Cache", "Startup",
    "Launch", "Background", "Process", "Thread", "Input", "Event", "Gesture", "Sensor",
    "Motion", "Gyro", "Ambient", "Color", "Contrast", "Font", "Text", "Cursor",
    "Selection", "Clipboard", "Share", "Sync", "Backup", "Diagnostics", "Analytics",
    "Debug", "Benchmark", "Performance", "Speed", "Response", "Priority", "Quality",
    "Resolution", "Upscale", "Shader", "Texture", "Lighting", "Shadow", "VSync",
    "FramePacing", "Scheduling", "Affinity", "Governor", "Frequency", "Core", "Prefetch",
    "Pipeline", "Neural", "Codec", "Bitrate", "SampleRate", "Buffer", "Queue", "Dispatch",
    "Jitter", "Packet", "Socket", "TCP", "DNS", "Proxy",
]

ATTRS = [
    "Enabled", "Locked", "Allowed", "Auto", "Adaptive", "Dynamic", "Paused", "Frozen",
    "Hidden", "Synced", "Cached", "Prefetched", "Magnetic", "Predictive",
    "Mode", "Policy", "Tier", "Governor", "Profile",
    "Priority", "Level", "Threads", "Count", "Size", "BufferSize", "CacheSize", "Samples",
    "Channels", "Depth", "Offset", "Window", "Budget", "Quota", "Cap", "Target", "Floor",
    "Ceiling",
    "FPS", "MinFPS", "MaxFPS", "Hz", "Rate", "SampleRate",
    "LatencyMs", "TimeoutMs", "Delay", "Duration", "Timeout",
    "Sensitivity", "Acceleration", "Damping", "Smoothing", "Threshold", "Scale", "Factor",
    "Quality", "Strength", "Precision", "Speed", "Multiplier", "Bias", "Gain", "Curve",
    "Weight", "Alignment", "Jitter", "Limit", "Max", "Min",
]

PREFIX_MAP = {
    "com.apple.Accessibility": "AX", "com.apple.UIKit": "UI",
    "com.apple.springboard": "SB", "com.apple.Safari": "SF",
    "com.apple.mobilesafari": "MS", "com.apple.AppStore": "AS",
    "com.apple.mobilemail": "MM", "com.apple.powerd": "PW",
    "com.apple.thermalmonitord": "TM", "com.apple.Music": "MU",
    "com.apple.Camera": "CM", "com.apple.Photos": "PH",
    "com.apple.mediaremote": "MR", "com.apple.backboardd": "BK",
    "com.apple.CoreMotion": "MO", "com.apple.CoreHaptics": "CH",
    "com.apple.Pasteboard": "PB", "com.apple.TextInput": "TI",
    "com.apple.PointerController": "PC", "com.apple.QuartzCore": "QC",
    "com.apple.metal": "MT", "com.apple.CoreAnimation": "CA",
    "com.apple.frontboard": "FB", "com.apple.GraphicsServices": "GS",
    "com.apple.RenderServer": "RS", "com.apple.WebKit": "WK",
    "com.apple.MessageUI": "MU2", "com.apple.MobileSMS": "SM",
    "com.apple.security": "SC", "com.apple.AuthenticationServices": "AU",
    "com.apple.networkd": "NW", "com.apple.BatteryCenter": "BC",
    "com.apple.Charging": "CG", "com.apple.CPU": "CP",
    "com.apple.GPU": "GP", "com.apple.Memory": "MM2",
    "com.apple.Process": "PR", "com.apple.audio": "AU2",
    "com.apple.avfoundation": "AV", "com.apple.Video": "VD",
    "com.apple.CoreMedia": "CD", "com.apple.ImageIO": "IO",
    "com.apple.PhotosUIPrivate": "PU",
}

GROUP_EXTRAS = {
    "accessibility.pun": [
        "com.apple.backboardd", "com.apple.CoreMotion", "com.apple.CoreHaptics",
        "com.apple.Pasteboard", "com.apple.TextInput", "com.apple.PointerController",
    ],
    "ui.fluid": [
        "com.apple.QuartzCore", "com.apple.metal", "com.apple.CoreAnimation",
        "com.apple.frontboard", "com.apple.GraphicsServices", "com.apple.RenderServer",
    ],
    "privacy.safari": [
        "com.apple.WebKit", "com.apple.MessageUI", "com.apple.MobileSMS",
        "com.apple.security", "com.apple.AuthenticationServices", "com.apple.networkd",
    ],
    "battery.thermal": [
        "com.apple.BatteryCenter", "com.apple.Charging", "com.apple.CPU",
        "com.apple.GPU", "com.apple.Memory", "com.apple.Process",
    ],
    "media.camera": [
        "com.apple.audio", "com.apple.avfoundation", "com.apple.Video",
        "com.apple.CoreMedia", "com.apple.ImageIO", "com.apple.PhotosUIPrivate",
    ],
}

GROUP_DISPLAY = {
    "accessibility.pun": "h4x_v1 • Accessibility 20X",
    "ui.fluid": "h4x_v1 • Fluid UI 20X",
    "privacy.safari": "h4x_v1 • Privacy Safari 20X",
    "battery.thermal": "h4x_v1 • Battery Thermal 20X",
    "media.camera": "h4x_v1 • Audio Camera Haptics 20X",
}

GROUP_IDENT = {
    "accessibility.pun": "com.h4x.v1.accessibility.20x",
    "ui.fluid": "com.h4x.v1.ui.fluid.20x",
    "privacy.safari": "com.h4x.v1.privacy.safari.20x",
    "battery.thermal": "com.h4x.v1.battery.thermal.20x",
    "media.camera": "com.h4x.v1.media.camera.20x",
}

generated_switch = []   # (domain, key, value)
generated_ff = []       # (domain, key, value)


def brand(s):
    if not isinstance(s, str):
        return s
    s = s.replace("H4X Switches Ver 2.1 🎯", "h4x_v1")
    s = s.replace("H4X Switches Ver 2.1", "h4x_v1")
    s = s.replace("H4X🎯 乂 DPI China🔥", "h4x_v1")
    s = s.replace("H4X", "h4x_v1")
    s = re.sub(r"(?i)\bdpi\b\s*china", "h4x_v1", s)
    s = re.sub(r"(?i)\bdpi\b", "", s)
    s = re.sub(r"(?i)\bchina\b", "", s)
    s = re.sub(r"[ \t]{2,}", " ", s).strip()
    return s


def walk_brand(obj):
    if isinstance(obj, dict):
        return {k: walk_brand(v) for k, v in obj.items()}
    if isinstance(obj, list):
        return [walk_brand(v) for v in obj]
    if isinstance(obj, str):
        return brand(obj)
    return obj


def val_text(v):
    if isinstance(v, bool):
        return "true" if v else "false"
    if isinstance(v, float):
        t = ("%.4f" % v).rstrip("0").rstrip(".")
        return t if t else "0"
    return str(v)


def synthetic_value(key):
    h = int(hashlib.sha1(key.encode()).hexdigest()[:8], 16)
    low = key.lower()
    if low.endswith(("enabled", "locked", "allowed", "auto", "adaptive", "dynamic",
                     "paused", "frozen", "hidden", "synced", "cached", "prefetched",
                     "magnetic", "predictive")):
        return bool(h % 3)
    if low.endswith(("mode", "policy", "tier", "governor", "profile")):
        return ["turbo", "extreme", "performance", "balanced", "quality", "ultra", "auto"][h % 7]
    if low.endswith(("fps", "hz", "rate")):
        return [60, 90, 120, 144, 240][h % 5]
    if low.endswith(("priority", "level")):
        return 1 + (h % 10)
    if low.endswith(("threads", "count", "size", "samples", "channels", "depth", "offset",
                     "window", "budget", "quota", "cap", "target", "floor", "ceiling")):
        return 1 + (h % 256)
    if low.endswith(("latencyms", "timeoutms", "delay", "duration", "timeout")):
        return round(0.0005 * (1 + h % 400), 4)
    return round(0.01 + (h % 1990) / 1000.0, 3)


def ff_value(attr, weapon, domain):
    h = int(hashlib.sha1((weapon + "|" + attr + "|" + domain).encode()).hexdigest()[:8], 16)
    if attr in ("spray_predict", "spray_tracking", "scope_snap"):
        return ["aggressive", "ultra", "extreme", "precision:ultra", "locked"][h % 5]
    if attr == "gyro_assist":
        return True
    if attr in ("aimassist", "headshot_bias", "kickback_reduction", "hit_registration",
                "hitbox_magnetism", "recoil_damping", "damage_multiplier",
                "armor_penetration", "drag_coefficient", "bloom_control", "crosshair_lock"):
        return round(0.95 + (h % 50) / 1000.0, 4)
    if attr in ("recoil", "spread", "hipfire_spread"):
        return round(0.5 + (h % 40) / 100.0, 2)
    if attr in ("ads_speed", "fire_rate", "reload_speed", "movement_speed", "bullet_speed",
                "aim_snap_speed", "ads_sensitivity", "scope_sensitivity", "gyro_sensitivity",
                "drag_sensitivity"):
        return round(1.0 + (h % 100) / 100.0, 2)
    if attr in ("horizontal_control", "vertical_limiter", "bullet_drop_compensation"):
        return round(0.002 + (h % 80) / 1000.0, 4)
    return round(0.01 + (h % 150) / 100.0, 3)


def pref_stats(prof):
    sw = ff = touch = 0
    entries = []
    for p in prof["PayloadContent"]:
        if p.get("PayloadType") != "com.apple.ManagedClient.preferences":
            continue
        ident = p.get("PayloadIdentifier", "").lower()
        if "vault9" in ident:
            continue
        for domain, d in p.get("PayloadContent", {}).items():
            if domain == "Vault9":
                continue
            for forced in d.get("Forced", []):
                settings = forced.get("mcx_preference_settings", {})
                for k, v in settings.items():
                    if k == "accessibilitypun":
                        continue
                    entries.append((domain, k, v))
                    if k in TOUCH_KEYS or k.startswith("TouchProfile"):
                        touch += 1
                    elif domain.startswith(("com.dts.freefire", "com.garena.ffvn")):
                        ff += 1
                    else:
                        sw += 1
    return sw, ff, touch, entries


def payload_settings(payload, domain):
    content = payload["PayloadContent"]
    if domain not in content:
        content[domain] = {"Forced": [{"mcx_preference_settings": {}}]}
    return content[domain]["Forced"][0]["mcx_preference_settings"]


def prefix_for(domain):
    if domain in PREFIX_MAP:
        return PREFIX_MAP[domain]
    tail = domain.split(".")[-1]
    return (re.sub(r"[^A-Za-z]", "", tail)[:2] or "V1").upper()


def extend_group(payload, need, extra_domains):
    pool = list(payload["PayloadContent"].keys())
    for d in extra_domains:
        if d not in pool:
            pool.append(d)
    base_n, rem = divmod(need, len(pool))
    for di, d in enumerate(pool):
        dom_need = base_n + (1 if di < rem else 0)
        if dom_need == 0:
            continue
        settings = payload_settings(payload, d)
        prefix = prefix_for(d)
        idx = 0
        added = 0
        guard = 0
        while added < dom_need and guard < 50000:
            t = TOPICS[(idx * 3 + di * 17) % len(TOPICS)]
            a = ATTRS[(idx * 7 + idx // len(TOPICS) + di * 5) % len(ATTRS)]
            idx += 1
            guard += 1
            key = prefix + t + a
            if key in settings:
                continue
            val = synthetic_value(key)
            settings[key] = val
            generated_switch.append((d, key, val))
            added += 1
        if added < dom_need:
            raise RuntimeError("Could not generate enough switch keys for " + d)


def build_mobileconfig():
    with open(BASE / "h4x_v1.mobileconfig", "rb") as f:
        prof = plistlib.load(f)
    prof = walk_brand(prof)

    payloads = prof["PayloadContent"]
    webclip = next(p for p in payloads if p.get("PayloadType") == "com.apple.webClip.managed")
    certp = next(p for p in payloads if p.get("PayloadType") == "com.apple.security.root")
    dnsp = next(p for p in payloads if p.get("PayloadType") == "com.apple.dnsSettings.managed")
    ffp = next(p for p in payloads if p.get("PayloadType") == "com.apple.ManagedClient.preferences"
               and "freefire" in p.get("PayloadIdentifier", "").lower())
    restr = next(p for p in payloads if p.get("PayloadType") == "com.apple.applicationaccess")
    vault9 = next(p for p in payloads if "vault9" in p.get("PayloadIdentifier", "").lower())
    groups = {}
    for key in GROUP_EXTRAS:
        groups[key] = next(p for p in payloads if key in p.get("PayloadIdentifier", ""))

    base_sw, base_ff, base_touch, _ = pref_stats(prof)
    if base_sw <= 0 or base_ff <= 0 or base_touch <= 0:
        raise RuntimeError("Unexpected base stats: %r" % ((base_sw, base_ff, base_touch),))
    add_sw = base_sw * 19
    add_ff = base_ff * 19
    add_touch = base_touch * 19

    # --- new root certificate ---
    cert_der = (OUT / "h4x_v1.der").read_bytes()
    certp["PayloadCertificateFileName"] = "h4x_v1.crt"
    certp["PayloadContent"] = cert_der
    certp["PayloadDisplayName"] = "h4x_v1 Root CA"
    certp["PayloadIdentifier"] = "com.h4x.v1.cert.root"

    webclip["Label"] = "h4x_v1"
    webclip["PayloadDisplayName"] = "h4x_v1"
    webclip["PayloadIdentifier"] = "com.h4x.v1.webclip.zalo"

    dnsp["PayloadDisplayName"] = "h4x_v1 • DNS Over HTTPS"
    dnsp["PayloadIdentifier"] = "com.h4x.v1.dns.doh"
    dnsp["PayloadOrganization"] = "h4x_v1"

    ffp["PayloadDisplayName"] = "h4x_v1 • Free Fire VN 20X"
    ffp["PayloadIdentifier"] = "com.h4x.v1.freefire.tuning"
    ffp["PayloadOrganization"] = "h4x_v1"

    restr["PayloadDisplayName"] = "h4x_v1 • Game Mode 20X"
    restr["PayloadIdentifier"] = "com.h4x.v1.restrictions.gamemode"
    restr["PayloadOrganization"] = "h4x_v1"

    vault9["PayloadDisplayName"] = "h4x_v1 • Legacy Vault9"
    vault9["PayloadIdentifier"] = "com.h4x.v1.vault9.legacy"
    vault9["PayloadOrganization"] = "h4x_v1"

    for key, payload in groups.items():
        payload["PayloadDisplayName"] = GROUP_DISPLAY[key]
        payload["PayloadIdentifier"] = GROUP_IDENT[key]
        payload["PayloadOrganization"] = "h4x_v1"

    # --- 20x switch keys in the five preference payloads ---
    per, rem = divmod(add_sw, len(groups))
    for i, key in enumerate(["accessibility.pun", "ui.fluid", "privacy.safari",
                             "battery.thermal", "media.camera"]):
        need = per + (1 if i < rem else 0)
        extend_group(groups[key], need, GROUP_EXTRAS[key])

    # --- 20x touch accessibility keys ---
    acc_settings = payload_settings(groups["accessibility.pun"], "com.apple.Accessibility")
    touch_template = [
        ("HoldDurationEnabled", True),
        ("HoldDuration", 0.005),
        ("IgnoreRepeatEnabled", False),
        ("TapAssistanceEnabled", True),
        ("TapAssistance", "initial-tap"),
        ("TapAssistanceGestureDelay", 0.0),
        ("SwipeSensitivity", 1.75),
    ]
    for n in range(add_touch):
        suffix, _ = touch_template[n % len(touch_template)]
        prof_no = n // len(touch_template) + 1
        k = "TouchProfile%02d%s" % (prof_no, suffix)
        if suffix == "HoldDurationEnabled" or suffix == "IgnoreRepeatEnabled" or suffix == "TapAssistanceEnabled":
            v = True if suffix != "IgnoreRepeatEnabled" else False
        elif suffix == "HoldDuration":
            v = 0.005
        elif suffix == "TapAssistance":
            v = "initial-tap"
        elif suffix == "TapAssistanceGestureDelay":
            v = 0.0
        else:
            v = 1.75
        if k not in acc_settings:
            acc_settings[k] = v
            generated_switch.append(("com.apple.Accessibility", k, v))

    # --- 20x Free Fire VN keys across three packages ---
    ff_content = ffp["PayloadContent"]
    ff_domains = ["com.dts.freefire", "com.dts.freefirevn", "com.garena.ffvn"]
    if "com.garena.ffvn" not in ff_content:
        ff_content["com.garena.ffvn"] = copy.deepcopy(ff_content["com.dts.freefirevn"])
        for k, v in ff_content["com.garena.ffvn"]["Forced"][0]["mcx_preference_settings"].items():
            generated_ff.append(("com.garena.ffvn", k, v))
    ff_settings = {}
    for d in ff_domains:
        ff_settings[d] = payload_settings(ffp, d)
    copied_ff = len(generated_ff)
    ff_need = add_ff - copied_ff
    ff_added = 0
    for w in WEAPONS:
        if ff_added >= ff_need:
            break
        for attr in FF_ATTRS:
            if ff_added >= ff_need:
                break
            for d in ff_domains:
                if ff_added >= ff_need:
                    break
                key = "%s_%s" % (w.lower(), attr)
                if key in ff_settings[d]:
                    continue
                val = ff_value(attr, w, d)
                ff_settings[d][key] = val
                generated_ff.append((d, key, val))
                ff_added += 1
    if ff_added < ff_need:
        raise RuntimeError("Could not generate enough Free Fire keys (%d < %d)" % (ff_added, ff_need))

    # --- stats check ---
    sw_total, ff_total, touch_total, all_entries = pref_stats(prof)
    total = sw_total + ff_total + touch_total
    if (sw_total, ff_total, touch_total) != (base_sw * 20, base_ff * 20, base_touch * 20):
        raise RuntimeError("20x mismatch: got %r expected %r" % (
            (sw_total, ff_total, touch_total),
            (base_sw * 20, base_ff * 20, base_touch * 20),
        ))

    # --- top-level profile ---
    hold = all_entries_orig_value(acc_settings, "HoldDuration", 0.01)
    tap = all_entries_orig_value(acc_settings, "TapAssistance", "initial-tap")
    swipe = all_entries_orig_value(acc_settings, "SwipeSensitivity", 1.5)
    desc = (
        "h4x_v1 🎯\n\n"
        "💎 Version: h4x_v1 · 20X Edition · Bản Nâng Cấp 20X\n"
        "👑 Tier: Pro Max · Huyền Thoại · GodTier · 顶级\n"
        "🏆 Power: 20x bản cũ · %d khóa · %d payload\n"
        "⚔️ Style: AimSwitches · Song Kiếm Hợp Bích · Aim Lock\n\n"
        "🔥 Free Fire VN 20X · %d khóa\n"
        "🔥 Package: com.garena.ffvn · com.dts.freefirevn · com.dts.freefire\n"
        "🔥 Aim Lock · Head Lock · Ghost Lock · Ice Lock · Fire Lock · Titan Lock · Neural Lock · Quantum Lock · Prime Lock · Infinity Lock\n"
        "🔥 120 FPS · Aim Assist 10 · Scope Snap precision:ultra · Render Smoothing · Thermal Optimized\n"
        "🔥 Tuning %d khóa cho toàn bộ vũ khí Free Fire VN\n\n"
        "🎯 Switch 20X · %d khóa\n"
        "🎯 Accessibility · Fluid UI · Privacy Safari · Battery Thermal · Audio Camera Haptics\n"
        "♿ Touch 20X · %d khóa · Touch Profile 20X\n"
        "♿ Touch Accessibility: HoldDuration ON · Hold %s · TapAssistance %s · SwipeSensitivity %s · Voice Control ON\n\n"
        "🔐 h4x_v1 Root CA · RSA 4096 · SHA-512 · 50 năm\n"
        "🌐 DNS Over HTTPS · Cloudflare\n"
        "📞 Zalo và điện thoại: 0395 390 596\n"
        "🌐 https://zalo.me/0395390596\n\n"
        "⚙️ Tổng: %d Switch + %d Free Fire + %d Touch = %d preference key (20x bản cũ)"
    ) % (total, len(payloads), ff_total, ff_total, sw_total, touch_total,
         val_text(hold), str(tap), val_text(swipe), sw_total, ff_total, touch_total, total)

    prof["PayloadDescription"] = desc
    prof["PayloadDisplayName"] = "h4x_v1"
    prof["PayloadOrganization"] = "h4x_v1"
    prof["PayloadIdentifier"] = "com.h4x.v1.profile"
    prof["PayloadUUID"] = str(uuid.uuid5(uuid.NAMESPACE_URL, "h4x_v1.profile.20x")).upper()
    prof["RemovalDate"] = datetime.datetime(2036, 12, 31, 23, 59, 59)
    if "ShareConfigOrekiLink" in prof:
        prof["ShareConfigH4xV1Link"] = prof["ShareConfigOrekiLink"]

    xml = plistlib.dumps(prof, fmt=plistlib.FMT_XML, sort_keys=False)
    (OUT / "h4x_v1.mobileconfig").write_bytes(xml)

    # --- validation ---
    chk = plistlib.loads(xml)
    c_sw, c_ff, c_touch, _ = pref_stats(chk)
    assert (c_sw, c_ff, c_touch) == (sw_total, ff_total, touch_total)
    strings = []

    def collect_strings(obj):
        if isinstance(obj, dict):
            for v in obj.values():
                collect_strings(v)
        elif isinstance(obj, list):
            for v in obj:
                collect_strings(v)
        elif isinstance(obj, str):
            strings.append(obj)

    collect_strings(chk)
    for s in strings:
        if FORBIDDEN.search(s) or FORBIDDEN_UPPER.search(s):
            raise RuntimeError("Forbidden brand text left in mobileconfig: %r" % s[:120])
    cert_ok = base64_cert_matches(chk, cert_der)
    if not cert_ok:
        raise RuntimeError("Certificate payload is not the new h4x_v1 certificate")
    return {
        "base_sw": base_sw, "base_ff": base_ff, "base_touch": base_touch,
        "sw": sw_total, "ff": ff_total, "touch": touch_total, "total": total,
        "payloads": len(payloads),
    }


def all_entries_orig_value(settings, key, default):
    # Prefer the original accessibility setting (not a TouchProfile* key).
    return settings.get(key, default)


def base64_cert_matches(prof, cert_der):
    for p in prof["PayloadContent"]:
        if p.get("PayloadType") == "com.apple.security.root":
            return p.get("PayloadContent") == cert_der
    return False


def build_punctuation():
    with open(BASE / "h4x_v1.accessibilityPunctuationGroup", "r", encoding="utf-8") as f:
        data = json.load(f)
    entries = data.get("entries", [])
    orig = len(entries)
    if orig <= 0:
        raise RuntimeError("Base punctuation file has no entries")
    group_uuid = data.get("uuid", "892C3194-21D6-478F-B17E-2EC233B76D4B")

    cleaned = []
    for e in entries:
        ne = dict(e)
        ne["rule"] = brand(ne.get("rule", "AXSSPunctuationEntryRuleReplace"))
        ne["replacement"] = brand(ne.get("replacement", ""))
        ne["punctuation"] = brand(ne.get("punctuation", ""))
        ne["groupUUID"] = group_uuid
        ne["version"] = 1
        cleaned.append(ne)
    entries = cleaned
    labels = {e["punctuation"] for e in entries}

    target = orig * 20
    need = target - orig

    def add_entry(replacement, punctuation):
        nonlocal need
        if need <= 0:
            return
        base_label = brand(punctuation)
        label = base_label
        n = 2
        while label in labels:
            label = "%s %d" % (base_label, n)
            n += 1
        labels.add(label)
        entries.append({
            "rule": "AXSSPunctuationEntryRuleReplace",
            "replacement": replacement,
            "punctuation": label,
            "groupUUID": group_uuid,
            "version": 1,
        })
        need -= 1

    # Free Fire VN weapon presets
    presets = ["Aim Lock", "Head Lock", "Recoil Lock", "Spread Lock", "Sensi Boost",
               "FPS Boost", "Rush Mode", "Sniper Mode"]
    for w in WEAPONS:
        for preset in presets:
            if need <= 0:
                break
            wl = w.lower()
            repl = ("%s_aimassist=0.999 %s_headshot_bias=0.998 %s_recoil=0.8 "
                    "%s_spread=2.6 %s_preset=%s") % (
                wl, wl, wl, wl, wl, preset.lower().replace(" ", "_"))
            add_entry(repl, "h4x_v1 • Free Fire VN • %s • %s" % (w, preset))

    # iOS preference replace entries built from the 20X generated keys
    for d, k, v in generated_switch:
        if need <= 0:
            break
        add_entry("%s.%s = %s" % (d, k, val_text(v)), "h4x_v1 • %s" % k)

    # Free Fire generated tuning entries as fallback
    for d, k, v in generated_ff:
        if need <= 0:
            break
        add_entry("%s.%s = %s" % (d, k, val_text(v)), "h4x_v1 • %s" % k)

    # Final safety fallback
    n = 1
    while need > 0:
        add_entry("h4x_v1_mode_%04d = %d" % (n, (n * 7) % 1000),
                  "h4x_v1 • 20X Mode %04d" % n)
        n += 1

    out = {
        "entries": entries,
        "basePunctuationUUID": data.get("basePunctuationUUID",
                                        "00000000-0000-0000-0000-000000000001"),
        "uuid": group_uuid,
        "name": "h4x_v1",
        "version": 1,
    }
    txt = json.dumps(out, ensure_ascii=False, indent=2) + "\n"
    (OUT / "h4x_v1.accessibilityPunctuationGroup").write_text(txt, encoding="utf-8")

    chk = json.loads(txt)
    if len(chk["entries"]) != target:
        raise RuntimeError("Punctuation count mismatch: %d != %d" % (len(chk["entries"]), target))
    for e in chk["entries"]:
        for field in ("replacement", "punctuation"):
            if FORBIDDEN.search(e[field]) or FORBIDDEN_UPPER.search(e[field]):
                raise RuntimeError("Forbidden brand text in punctuation: %r" % e[field][:120])
    return {"orig": orig, "total": len(chk["entries"])}


def os_str(s):
    out = ['"']
    for ch in s:
        if ch == '"':
            out.append('\\"')
        elif ch == "\\":
            out.append("\\\\")
        elif ch == "\n":
            out.append("\\n")
        elif ord(ch) < 128 and ord(ch) >= 32:
            out.append(ch)
        elif ord(ch) <= 0xFFFF:
            out.append("\\U%04X" % ord(ch))
        else:
            out.append("\\U%04X" % (0xD800 + ((ord(ch) - 0x10000) >> 10)))
            out.append("\\U%04X" % (0xDC00 + ((ord(ch) - 0x10000) & 0x3FF)))
    out.append('"')
    return "".join(out)


def build_voicecontrol():
    base_path = BASE / "h4x_v1.voicecontrolcommands"
    text = base_path.read_text(encoding="utf-8")
    marker = "\n  };\n  ExportDate"
    if marker not in text:
        raise RuntimeError("Cannot find CommandsTable end marker in base voice file")
    head, tail = text.split(marker, 1)
    if "CustomGesture = <" not in head:
        raise RuntimeError("Gesture data missing from base voice file")
    existing_ids = re.findall(r"(?m)^    Custom\.(\d+)\.(\d+) = \{", head)
    orig_count = len(existing_ids)
    if orig_count <= 0:
        raise RuntimeError("No existing voice commands found")
    target = orig_count * 20
    need = target - orig_count

    existing_phrases = set()
    for m in re.finditer(r"CustomCommands = \{(.*?)\};", head, re.S):
        for s in re.findall(r'"((?:[^"\\]|\\.)*)"', m.group(1)):
            existing_phrases.add(s)

    def unique_name(name):
        cand = name
        n = 1
        while os_str("h4x_v1 " + cand)[1:-1] in existing_phrases:
            n += 1
            cand = "%s %d" % (name, n)
        existing_phrases.add(os_str("h4x_v1 " + cand)[1:-1])
        existing_phrases.add(os_str("H four X V one " + cand)[1:-1])
        return cand

    items = []

    # 1) Free Fire VN weapon presets: 44 weapons x 8 presets = 352
    voice_weapons = WEAPONS[:44]
    voice_presets = ["Aim Lock", "Head Lock", "Recoil Lock", "Spread Lock",
                     "Sensi Boost", "FPS Boost", "Rush Mode", "Sniper Mode"]
    for w in voice_weapons:
        wl = w.lower()
        for preset in voice_presets:
            name = unique_name("FFVN %s %s" % (w, preset))
            text_to_insert = ("%s_aimassist=0.999 %s_headshot_bias=0.998 %s_recoil=0.8 "
                              "%s_spread=2.6 %s_preset=%s") % (
                wl, wl, wl, wl, wl, preset.lower().replace(" ", "_"))
            items.append((name, text_to_insert))

    # 2) Switch commands from the original 120 switch keys
    with open(BASE / "h4x_v1.mobileconfig", "rb") as f:
        base_prof = plistlib.load(f)
    switch_keys = []
    for p in base_prof["PayloadContent"]:
        if p.get("PayloadType") != "com.apple.ManagedClient.preferences":
            continue
        ident = p.get("PayloadIdentifier", "").lower()
        if "vault9" in ident or "freefire" in ident:
            continue
        for domain, d in p.get("PayloadContent", {}).items():
            if domain == "Vault9":
                continue
            for forced in d.get("Forced", []):
                for k, v in forced.get("mcx_preference_settings", {}).items():
                    if k == "accessibilitypun" or k in TOUCH_KEYS:
                        continue
                    switch_keys.append((domain, k, v))
    for domain, k, v in switch_keys[:120]:
        name = unique_name("Switch %s" % k)
        items.append((name, "%s.%s = %s" % (domain, k, val_text(v))))

    # 3) Utilities (Zalo, ADB, quick chat)
    utils = [
        ("Zalo Link 20X", "https://zalo.me/0395390596"),
        ("Zalo Number 20X", "0395 390 596"),
        ("Phone 20X", "0395390596"),
        ("Switches 20X", "h4x_v1"),
        ("Full Switches 20X", "h4x_v1 full switches"),
        ("Profile Name 20X", "h4x_v1"),
        ("Paste Sensi 20X", "h4x_v1 | Free Fire VN"),
        ("Aim Assist 20X", "aim_assist_level=10 aim_snap_precision=0.999"),
        ("Scope Snap 20X", "scope_snap_assist=precision:ultra"),
        ("Spray Control 20X", "spray_tracking_control=aggressive"),
        ("FPS 90 20X", "fps_limit=90"),
        ("FPS 120 20X", "fps_limit=120"),
        ("Render 90 20X", "render_smoothing=0.9"),
        ("Render 92 20X", "render_smoothing=0.92"),
        ("Thermal 20X", "thermal_management=optimized"),
        ("GPU 20X", "gpu_priority=performance"),
        ("Anti Stutter 20X", "anti_stutter_enabled=true"),
        ("Headshot Bias 20X", "headshot_bias=0.999"),
        ("Recoil 20X", "recoil_neutralizer=0.99"),
        ("Quick 1v1 20X", "1v1 me"),
        ("Quick Rush 20X", "Rush now"),
        ("Quick GG 20X", "GG"),
        ("Quick Help 20X", "Need help"),
        ("Quick Thanks 20X", "Thank you"),
        ("Quick Nice 20X", "Nice shot"),
        ("Quick Sorry 20X", "Sorry"),
        ("Quick Good Luck 20X", "Good luck"),
        ("Quick Well Played 20X", "Well played"),
        ("Quick Push 20X", "Push now"),
        ("Quick Cover Me 20X", "Cover me"),
        ("Song Kiem Hop Bich 20X", "Song Kiếm Hợp Bích"),
        ("Aim Lock 20X", "Aim Lock 20X"),
        ("Head Lock 20X", "Head Lock 20X"),
        ("Ghost Lock 20X", "Ghost Lock 20X"),
        ("Ice Lock 20X", "Ice Lock 20X"),
        ("Fire Lock 20X", "Fire Lock 20X"),
        ("Titan Lock 20X", "Titan Lock 20X"),
        ("Neural Lock 20X", "Neural Lock 20X"),
        ("Quantum Lock 20X", "Quantum Lock 20X"),
        ("Prime Lock 20X", "Prime Lock 20X"),
        ("Infinity Lock 20X", "Infinity Lock 20X"),
        ("Touch 20X", "Touch Profile 20X enabled"),
        ("Boost 20X", "h4x_v1 boost 20x"),
        ("HUD 20X", "HUD ON"),
        ("ADB Pointer Speed 4", "adb shell settings put system pointer_speed 4"),
        ("ADB Pointer Speed 7", "adb shell settings put system pointer_speed 7"),
        ("ADB Dump Touch", "adb shell dumpsys input | grep -i touch"),
        ("ADB Battery Stats", "adb shell dumpsys battery"),
        ("ADB Reset Anim", "adb shell settings put global window_animation_scale 0"),
        ("ADB FPS Debug", "adb shell dumpsys SurfaceFlinger --latency"),
        ("ADB Window Size", "adb shell wm size"),
        ("ADB Density", "adb shell wm density"),
        ("ADB Refresh Rate", "adb shell dumpsys display | grep -i refresh"),
        ("ADB Game Mode", "adb shell cmd game mode performance"),
        ("ADB Device Info", "adb shell getprop ro.product.model"),
        ("ADB CPU Info", "adb shell cat /proc/cpuinfo"),
        ("ADB Memory Info", "adb shell cat /proc/meminfo"),
        ("ADB FFVN Stop", "adb shell am force-stop com.garena.ffvn"),
        ("Open FFVN 20X", "com.garena.ffvn"),
    ]
    for name, ins in utils:
        if need <= len(items) + 0 and len(items) >= need:
            break
        items.append((unique_name(name), ins))

    # Pad / trim to exactly the needed count
    pad = 1
    while len(items) < need:
        name = unique_name("Quick Tip %03d 20X" % pad)
        items.append((name, "h4x_v1 tip %03d" % pad))
        pad += 1
    items = items[:need]

    if len(items) != need:
        raise RuntimeError("Voice command count mismatch: %d != %d" % (len(items), need))

    # Build new blocks
    start_num = max(int(a) for a, _ in existing_ids) + 1
    blocks = []
    for i, (name, ins) in enumerate(items):
        cid = "Custom.%d.000000" % (start_num + i)
        phrase_us = os_str("h4x_v1 " + name)
        phrase_alt = os_str("H four X V one " + name)
        block = []
        block.append("    %s = {" % cid)
        block.append("      ConfirmationRequired = false;")
        block.append("      CustomCommands = {")
        for loc in ("en_AU", "en_US", "en_GB", "vi_VN"):
            block.append("        %s = ( %s, %s, );" % (loc, phrase_us, phrase_alt))
        block.append("      };")
        block.append('      CustomModifyDate = "2026-12-23T00:00:00Z";')
        block.append("      CustomScope = com.apple.speech.SystemWideScope;")
        block.append("      CustomTextToInsert = %s;" % os_str(ins))
        block.append("      CustomType = PasteText;")
        block.append("    };")
        blocks.append("\n".join(block))

    new_text = head + "\n" + "\n".join(blocks) + marker + tail
    (OUT / "h4x_v1.voicecontrolcommands").write_text(new_text, encoding="utf-8")

    chk_ids = re.findall(r"(?m)^    Custom\.\d+\.\d+ = \{", new_text)
    if len(chk_ids) != target:
        raise RuntimeError("Voice command blocks %d != %d" % (len(chk_ids), target))
    if "CustomGesture = <" not in new_text:
        raise RuntimeError("Gesture data lost")
    for s in re.findall(r'"((?:[^"\\]|\\.)*)"', new_text):
        if FORBIDDEN.search(s) or FORBIDDEN_UPPER.search(s):
            raise RuntimeError("Forbidden brand text in voice commands: %r" % s[:120])
    return {"orig": orig_count, "total": len(chk_ids)}


def sha256_file(path):
    h = hashlib.sha256()
    with open(path, "rb") as f:
        for chunk in iter(lambda: f.read(65536), b""):
            h.update(chunk)
    return h.hexdigest()


def write_info(mob, punct, voice):
    cert_info = ""
    ci = OUT / "h4x_v1_cert_info.txt"
    if ci.exists():
        cert_info = ci.read_text(encoding="utf-8").strip()
    files = [
        "h4x_v1.crt",
        "h4x_v1.mobileconfig",
        "h4x_v1.accessibilityPunctuationGroup",
        "h4x_v1.voicecontrolcommands",
    ]
    lines = []
    lines.append("h4x_v1 — 20X Edition")
    lines.append("Không còn chữ China / DPI / Oreki trong tên hiển thị — chỉ có h4x_v1.")
    lines.append("")
    lines.append("== Thông số ==")
    lines.append("mobileconfig : %d payload" % mob["payloads"])
    lines.append("  Switch keys : %d -> %d (20x)" % (mob["base_sw"], mob["sw"]))
    lines.append("  Free Fire   : %d -> %d (20x)" % (mob["base_ff"], mob["ff"]))
    lines.append("  Touch keys  : %d -> %d (20x)" % (mob["base_touch"], mob["touch"]))
    lines.append("  Tổng key    : %d (20x)" % mob["total"])
    lines.append("Punctuation  : %d -> %d entry (20x)" % (punct["orig"], punct["total"]))
    lines.append("Voice Control: %d -> %d lệnh (20x)" % (voice["orig"], voice["total"]))
    lines.append("")
    lines.append("== Chứng chỉ h4x_v1 Root CA ==")
    lines.append(cert_info if cert_info else "(xem openssl x509 -in h4x_v1.crt -noout -text)")
    lines.append("")
    lines.append("== File & SHA-256 ==")
    for fn in files:
        p = OUT / fn
        if p.exists():
            lines.append("%s | %d bytes | %s" % (fn, p.stat().st_size, sha256_file(p)))
    lines.append("")
    lines.append("== Cách cài ==")
    lines.append("1. Gỡ H4X.mobileconfig cũ nếu còn (Settings > General > VPN & Device Management).")
    lines.append("2. Mở h4x_v1.mobileconfig để cài profile mới (kiểm tra tên hiển thị: h4x_v1).")
    lines.append("3. Nếu cần trust TLS: Settings > General > About > Certificate Trust Settings > bật h4x_v1 Root CA.")
    lines.append("4. Cài h4x_v1.crt nếu muốn cài chứng chỉ riêng.")
    lines.append("5. Mở file .accessibilityPunctuationGroup / .voicecontrolcommands để import vào Cài đặt > Trợ năng.")
    lines.append("6. Bật Voice Control và chọn nhóm dấu câu h4x_v1.")
    lines.append("7. Liên hệ Zalo: 0395 390 596 — https://zalo.me/0395390596")
    lines.append("")
    lines.append("== Lưu ý ==")
    lines.append("- Đây là profile cấu hình trên iOS; các khóa không được iOS đọc sẽ được bỏ qua an toàn.")
    lines.append("- File lớn hơn bản cũ 20 lần về số khóa/lệnh/entry theo yêu cầu; nếu máy chậm khi import Voice Control, dùng bản cũ song song để so sánh.")
    (OUT / "h4x_v1_INFO.txt").write_text("\n".join(lines) + "\n", encoding="utf-8")


def main():
    mob = build_mobileconfig()
    punct = build_punctuation()
    voice = build_voicecontrol()
    write_info(mob, punct, voice)
    print("OK mobileconfig:", mob)
    print("OK punctuation:", punct)
    print("OK voicecontrol:", voice)


if __name__ == "__main__":
    try:
        main()
    except Exception:
        (ROOT / "h4x_v1_error.txt").write_text(traceback.format_exc(), encoding="utf-8")
        raise
