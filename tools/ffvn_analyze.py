#!/usr/bin/env python3
"""Phân tích XAPK Free Fire VN để làm AimLab (không sửa, không chạy game).

Đọc XAPK (zip các APK split), liệt kê file, trích strings từ
global-metadata.dat / libil2cpp.so / asset text, tìm các từ khóa về aim,
sensitivity, movement, weapon switch, animation, nhân vật.

Dùng: python3 tools/ffvn_analyze.py <xapk> <report_dir>
"""
import json
import re
import sys
import zipfile
from pathlib import Path

KEYWORDS = {
    "aim": re.compile(
        r"aim(?:_|-|\b)|aiming|aimassist|aim_assist|aimprecision|aim_precision|precision",
        re.I,
    ),
    "sensitivity": re.compile(r"sensitiv", re.I),
    "headshot": re.compile(r"head[_ ]?shot", re.I),
    "movement": re.compile(
        r"movement|\bjump\b|\bcrouch\b|\bslide\b|\bsprint\b|\bstrafe\b|camera|free[ _]?look",
        re.I,
    ),
    "switch_reload": re.compile(
        r"weapon[_ ]?switch|quick[_ ]?switch|auto[_ ]?switch|reload|\bswap\b|fire[_ ]?button",
        re.I,
    ),
    "animation": re.compile(r"animat(?:ion|or|orcontroller)", re.I),
    "weapons": re.compile(
        r"\bweapon\b|\bgun\b|shotgun|\bsmg\b|sniper|rifle|pistol|deagle|m1887|mp40|woodpecker|\bawm\b",
        re.I,
    ),
    "characters": re.compile(r"\bcharacter\b|\bskill\b|\bhero\b|\bability\b", re.I),
}

TEXT_EXT = {
    ".json", ".xml", ".txt", ".cfg", ".ini", ".bytes", ".csv", ".yaml", ".yml",
    ".html", ".strings", ".plist",
}

CHUNK = 8 * 1024 * 1024
OVERLAP = 64 * 1024
PRINTABLE = re.compile(rb"[\x20-\x7e]{6,400}")
MAX_PER_KW = 80


def strings_in(data):
    for m in PRINTABLE.finditer(data):
        yield m.group(0).decode("ascii", "replace")


def scan_path(path, notes, limit_mb=160):
    """Quét strings trong file (đọc theo chunk) và ghi các dòng khớp từ khóa."""
    hits = {k: [] for k in KEYWORDS}
    size = path.stat().st_size
    max_bytes = min(size, limit_mb * 1024 * 1024)
    try:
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
                    for kw, rx in KEYWORDS.items():
                        if len(hits[kw]) < MAX_PER_KW and rx.search(s):
                            hits[kw].append(s)
                tail = block[-OVERLAP:]
    except Exception as e:  # noqa: BLE001
        notes.append(f"{path.name}: lỗi đọc {e}")
        return hits
    notes.append(
        f"{path.name}: {size / 1048576:.1f} MB, quét {max_bytes / 1048576:.1f} MB, "
        + ", ".join(f"{k}={len(v)}" for k, v in hits.items() if v)
    )
    return hits


def write_hits(out_dir, name, hits):
    lines = []
    for kw, values in hits.items():
        if not values:
            continue
        lines.append(f"## {kw} ({len(values)})")
        lines.extend(f"- {v}" for v in values)
        lines.append("")
    if lines:
        (out_dir / f"keywords-{name}.txt").write_text("\n".join(lines), encoding="utf-8")
    return sum(len(v) for v in hits.values())


def main():
    if len(sys.argv) != 3:
        raise SystemExit(__doc__)
    xapk = Path(sys.argv[1])
    out = Path(sys.argv[2])
    out.mkdir(parents=True, exist_ok=True)

    notes = []
    summary = []
    if not zipfile.is_zipfile(xapk):
        raise SystemExit(f"{xapk} không phải file zip/XAPK ({xapk.stat().st_size} bytes)")

    with zipfile.ZipFile(xapk) as z:
        names = z.namelist()
        (out / "xapk-files.txt").write_text("\n".join(names), encoding="utf-8")
        summary.append(f"XAPK có {len(names)} entry, {xapk.stat().st_size / 1048576:.1f} MB")
        for n in names:
            if n.lower().endswith("manifest.json"):
                raw = z.read(n)
                (out / "xapk-manifest.json").write_bytes(raw)
                try:
                    manifest = json.loads(raw.decode("utf-8"))
                    summary.append("XAPK manifest: " + json.dumps(manifest, ensure_ascii=False)[:4000])
                except Exception as e:  # noqa: BLE001
                    summary.append(f"manifest.json không parse được: {e}")
        z.extractall(out / "xapk")
    summary.append("")

    apk_files = sorted((out / "xapk").rglob("*.apk"))
    summary.append(f"Tìm thấy {len(apk_files)} APK: " + ", ".join(p.name for p in apk_files))
    with (out / "apk-files.txt").open("w", encoding="utf-8") as fh:
        for p in apk_files:
            fh.write(f"{p.relative_to(out)}  {p.stat().st_size / 1048576:.1f} MB\n")
    summary.append("")

    blob_names = ("global-metadata.dat", "libil2cpp.so", "globalgamemanagers",
                  "level0", "resources.assets", "sharedassets0.assets")
    text_files = []
    for apk in apk_files:
        try:
            with zipfile.ZipFile(apk) as az:
                entries = az.infolist()
                (out / f"apk-entries-{apk.stem}.txt").write_text(
                    "\n".join(f"{e.filename}  {e.file_size}" for e in entries),
                    encoding="utf-8",
                )
                for e in entries:
                    low = e.filename.lower()
                    if any(b in low for b in blob_names):
                        summary.append(f"{apk.name}: {e.filename} ({e.file_size / 1048576:.1f} MB)")
                        dest = out / "blobs" / e.filename.replace("/", "__")
                        dest.parent.mkdir(exist_ok=True)
                        with az.open(e) as src, dest.open("wb") as dst:
                            while True:
                                b = src.read(CHUNK)
                                if not b:
                                    break
                                dst.write(b)
                    elif Path(low).suffix in TEXT_EXT and e.file_size < 2 * 1024 * 1024:
                        dest = out / "text" / e.filename.replace("/", "__")
                        dest.parent.mkdir(exist_ok=True)
                        dest.write_bytes(az.read(e))
                        text_files.append(dest)
        except Exception as e:  # noqa: BLE001
            notes.append(f"{apk.name}: lỗi mở APK {e}")

    summary.append("")
    summary.append(f"Text asset đã trích: {len(text_files)}")

    all_hits = {}
    for p in sorted((out / "blobs").glob("*")) if (out / "blobs").exists() else []:
        hits = scan_path(p, notes)
        all_hits[p.name] = hits
        write_hits(out, p.name, hits)
    for p in text_files:
        try:
            data = p.read_bytes()
            hits = {k: [] for k in KEYWORDS}
            for s in strings_in(data):
                for kw, rx in KEYWORDS.items():
                    if len(hits[kw]) < MAX_PER_KW and rx.search(s):
                        hits[kw].append(s)
            if any(hits.values()):
                all_hits[p.name] = hits
                write_hits(out, p.name, hits)
        except Exception as e:  # noqa: BLE001
            notes.append(f"{p.name}: lỗi đọc {e}")

    (out / "ffvn-xapk-analysis.md").write_text(
        "# Phân tích XAPK Free Fire VN\n\n"
        + "\n".join(summary)
        + "\n\n## Ghi chú quét\n\n"
        + "\n".join(f"- {n}" for n in notes)
        + "\n\n## Giới hạn\n\n"
        + "- Chỉ phân tích tĩnh: tên class/field/asset/string; không chạy game, "
          "không suy ra thông số cơ học khi chưa kiểm chứng trong Training Ground.\n"
        + "- Không copy asset gốc: nhân vật sẽ tẩy trắng (silhouette trắng) khi dựng AimLab; "
          "animation giữ nguyên vì cần cho aim.\n",
        encoding="utf-8",
    )
    print("\n".join(summary))
    print("Xong:", out / "ffvn-xapk-analysis.md")


if __name__ == "__main__":
    main()
