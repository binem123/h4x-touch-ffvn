#!/usr/bin/env python3
"""Phân tích XAPK Free Fire VN để làm AimLab (tĩnh, không sửa, không chạy game).

Dùng: python3 tools/ffvn_analyze.py <xapk> <report_dir>

Kết quả gọn: report_dir/ffvn-xapk-analysis.md (tóm tắt + trích từ khóa),
report_dir/apk-files.txt, report_dir/apk-entries.txt, report_dir/assets-tree.txt,
report_dir/keywords-<blob>.txt. Các file giải nén tạm bị xóa trước khi xong.
"""
import json
import re
import shutil
import sys
import zipfile
from collections import Counter
from pathlib import Path

KEYWORDS = {
    "aim": re.compile(
        r"aim(?:_|-|\b)|aiming|aimassist|aim_assist|aimprecision|aim_precision|precision", re.I
    ),
    "sensitivity": re.compile(r"sensitiv", re.I),
    "headshot": re.compile(r"head[_ ]?shot", re.I),
    "movement": re.compile(
        r"movement|\bjump\b|\bcrouch\b|\bslide\b|\bsprint\b|\bstrafe\b|camera|free[ _]?look", re.I
    ),
    "switch_reload": re.compile(
        r"weapon[_ ]?switch|quick[_ ]?switch|auto[_ ]?switch|reload|\bswap\b|fire[_ ]?button", re.I
    ),
    "animation": re.compile(r"animat(?:ion|or|orcontroller)", re.I),
    "weapons": re.compile(
        r"\bweapon\b|\bgun\b|shotgun|\bsmg\b|sniper|rifle|pistol|deagle|m1887|mp40|woodpecker|\bawm\b",
        re.I,
    ),
    "characters": re.compile(r"\bcharacter\b|\bskill\b|\bhero\b|\bability\b", re.I),
}

TEXT_EXT = {".json", ".xml", ".txt", ".cfg", ".ini", ".bytes", ".csv", ".yaml", ".yml", ".strings", ".plist"}
BLOB_NAMES = ("global-metadata.dat", "libil2cpp.so", "globalgamemanagers", "level0",
              "resources.assets", "sharedassets0.assets")

DEEP_KEYWORDS = {
    "recoil_spread": re.compile(
        r"recoil|spread|bloom|accuracy|accurate|dispersion|scatter|bullet[_ ]?spread", re.I
    ),
    "hitbox_damage": re.compile(
        r"hit[_ ]?box|hurt[_ ]?box|\bbone\b|collider|damage[_ ]?ratio|head[_ ]?damage|limb|armor|helmet",
        re.I,
    ),
    "move": re.compile(
        r"\bjump\b|\bcrouch\b|prone|crawl|\bslide\b|\bsprint\b|\bdash\b|move[_ ]?speed|velocity|accel|stamina",
        re.I,
    ),
    "fire_time": re.compile(
        r"fire[_ ]?interval|fire[_ ]?rate|burst|auto[_ ]?fire|shoot[_ ]?interval|fire[_ ]?time|"
        r"reload[_ ]?time|switch[_ ]?time|equip[_ ]?time", re.I
    ),
    "aim_lock": re.compile(
        r"aim[_ ]?assist|aux[_ ]?aim|lock[_ ]?time|snap|absorb|magnet", re.I
    ),
    "fpp_fov": re.compile(r"\bfpp\b|first[_ ]?person|\btpp\b|third[_ ]?person|\bfov\b", re.I),
    "weapon_cfg": re.compile(
        r"weapon[_ ]?(table|config|data)|gun[_ ]?config|attach|scope|sight", re.I
    ),
    "ballistics": re.compile(r"gravity|bullet[_ ]?speed|trajectory|ballistic|penetrat", re.I),
}

CHUNK = 8 * 1024 * 1024
OVERLAP = 64 * 1024
PRINTABLE = re.compile(rb"[\x20-\x7e]{6,300}")
MAX_PER_KW = 60
MAX_TEXT_SCAN = 2 * 1024 * 1024   # MB text asset đọc hết
MAX_TEXT_HITS = 40                # dòng mỗi keyword gộp từ text asset


def strings_in(data):
    for m in PRINTABLE.finditer(data):
        yield m.group(0).decode("ascii", "replace")


def scan_file(path, keywords=None, max_per_kw=MAX_PER_KW, limit_mb=150):
    keywords = keywords or KEYWORDS
    hits = {k: [] for k in keywords}
    size = path.stat().st_size
    max_bytes = min(size, limit_mb * 1024 * 1024)
    seen = {k: set() for k in keywords}
    with path.open("rb") as f:
        read = 0
        tail = b""
        while read < max_bytes:
            block = f.read(min(CHUNK, max_bytes - read))
            if not block:
                break
            read += len(block)
            buf = tail + block
            for s in strings_in(buf):
                for kw, rx in keywords.items():
                    if len(hits[kw]) >= max_per_kw or s in seen[kw]:
                        continue
                    if rx.search(s):
                        seen[kw].add(s)
                        hits[kw].append(s)
            tail = block[-OVERLAP:]
    return hits, size, max_bytes


def main():
    if len(sys.argv) != 3:
        raise SystemExit(__doc__)
    xapk = Path(sys.argv[1])
    out = Path(sys.argv[2]).resolve()
    if out.exists():
        shutil.rmtree(out)
    out.mkdir(parents=True)
    work = out / "_work"
    work.mkdir()

    if not zipfile.is_zipfile(xapk):
        raise SystemExit(f"{xapk} không phải zip/XAPK")

    summary = []
    manifest_text = ""
    with zipfile.ZipFile(xapk) as z:
        names = z.namelist()
        summary.append(f"XAPK: {len(names)} entry, {xapk.stat().st_size / 1048576:.1f} MB")
        for n in names:
            if n.lower().endswith("manifest.json"):
                raw = z.read(n)
                try:
                    manifest_text = json.dumps(json.loads(raw.decode("utf-8")), ensure_ascii=False, indent=1)
                except Exception:  # noqa: BLE001
                    manifest_text = raw.decode("utf-8", "replace")
        z.extractall(work / "xapk")
    if manifest_text:
        (out / "xapk-manifest.txt").write_text(manifest_text, encoding="utf-8")
        summary.append("manifest.json: xem xapk-manifest.txt")

    apk_files = sorted((work / "xapk").rglob("*.apk"))
    summary.append(f"APK: {len(apk_files)} file")
    with (out / "apk-files.txt").open("w", encoding="utf-8") as fh:
        for p in apk_files:
            fh.write(f"{p.relative_to(work / 'xapk')}  {p.stat().st_size / 1048576:.1f} MB\n")

    blob_paths = []
    text_paths = []
    asset_dirs = Counter()
    for apk in apk_files:
        with zipfile.ZipFile(apk) as az:
            entries = az.infolist()
            with (out / f"apk-entries-{apk.stem}.txt").open("w", encoding="utf-8") as fh:
                for e in entries:
                    fh.write(f"{e.filename}  {e.file_size}\n")
                    low = e.filename.lower()
                    if low.startswith("assets/"):
                        parts = e.filename.split("/")
                        if len(parts) >= 2:
                            asset_dirs["/".join(parts[:2])] += 1
                    if any(b in low for b in BLOB_NAMES) and e.file_size > 0:
                        dest = work / "blobs" / e.filename.replace("/", "__")
                        dest.parent.mkdir(exist_ok=True)
                        with az.open(e) as src, dest.open("wb") as dst:
                            while True:
                                b = src.read(CHUNK)
                                if not b:
                                    break
                                dst.write(b)
                        blob_paths.append(dest)
                    elif low.startswith("assets/") and Path(low).suffix in TEXT_EXT \
                            and 0 < e.file_size < 512 * 1024 and len(text_paths) < 400:
                        dest = work / "text" / e.filename.replace("/", "__")
                        dest.parent.mkdir(exist_ok=True)
                        dest.write_bytes(az.read(e))
                        text_paths.append(dest)

    (out / "assets-tree.txt").write_text(
        "\n".join(f"{k}  {v}" for k, v in asset_dirs.most_common()), encoding="utf-8"
    )
    summary.append(f"Blob: {len(blob_paths)} file; text asset trong assets/: {len(text_paths)} file")
    summary.append("")

    for p in blob_paths:
        try:
            hits, size, scanned = scan_file(p)
            n = sum(len(v) for v in hits.values())
            summary.append(f"- {p.name}: {size / 1048576:.1f} MB, quét {scanned / 1048576:.1f} MB, {n} dòng khớp")
            if n:
                lines = []
                for kw, vals in hits.items():
                    if vals:
                        lines.append(f"## {kw} ({len(vals)})")
                        lines.extend(f"- {v}" for v in vals)
                        lines.append("")
                (out / f"keywords-{p.name}.txt").write_text("\n".join(lines), encoding="utf-8")
            if ("global-metadata" in p.name or "globalgamemanagers" in p.name or "libil2cpp" in p.name):
                deep, _, _ = scan_file(p, DEEP_KEYWORDS, max_per_kw=120)
                dn = sum(len(v) for v in deep.values())
                summary.append(f"  deep {p.name}: {dn} dòng khớp")
                if dn:
                    lines = []
                    for kw, vals in deep.items():
                        if vals:
                            lines.append(f"## {kw} ({len(vals)})")
                            lines.extend(f"- {v}" for v in vals)
                            lines.append("")
                    (out / f"keywords-deep-{p.name}.txt").write_text("\n".join(lines), encoding="utf-8")
        except Exception as e:  # noqa: BLE001
            summary.append(f"- {p.name}: lỗi {e}")

    text_hits = {k: [] for k in KEYWORDS}
    text_sources = []
    for p in text_paths:
        try:
            data = p.read_bytes()
            if len(data) > MAX_TEXT_SCAN:
                data = data[:MAX_TEXT_SCAN]
            for s in strings_in(data):
                for kw, rx in KEYWORDS.items():
                    if len(text_hits[kw]) < MAX_TEXT_HITS and rx.search(s):
                        text_hits[kw].append(f"{p.name}: {s}")
                        text_sources.append(p.name)
        except Exception:  # noqa: BLE001
            pass
    if any(text_hits.values()):
        lines = []
        for kw, vals in text_hits.items():
            if vals:
                lines.append(f"## {kw} ({len(vals)})")
                lines.extend(f"- {v}" for v in vals)
                lines.append("")
        (out / "keywords-text-assets.txt").write_text("\n".join(lines), encoding="utf-8")
    summary.append(f"Text asset có từ khóa: {len(set(text_sources))} file")
    summary.append("")

    (out / "ffvn-xapk-analysis.md").write_text(
        "# Phân tích XAPK Free Fire VN\n\n"
        + "\n".join(summary)
        + "\n## Giới hạn\n\n"
        + "- Phân tích tĩnh: tên class/field/asset/string; chưa chạy game, chưa kết luận thông số cơ học.\n"
        + "- Không copy asset gốc: nhân vật tẩy trắng (silhouette trắng); animation giữ để aim.\n",
        encoding="utf-8",
    )

    shutil.rmtree(work, ignore_errors=True)
    print("\n".join(summary))
    print("Report:", out / "ffvn-xapk-analysis.md")


if __name__ == "__main__":
    main()
