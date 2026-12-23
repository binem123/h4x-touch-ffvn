#!/usr/bin/env python3
"""Trích nhân vật & animation Free Fire VN từ asset pack (chỉ đọc, không sửa).

Dùng: python3 tools/ffvn_characters.py <xapk> <report_dir>

- Mở XAPK, chọn APK asset pack lớn nhất (assets/bin/Data chứa hàng nghìn bundle hash).
- Với các bundle lớn nhất: đọc bằng UnityPy, liệt kê object (tên + loại).
- Tìm các tên liên quan nhân vật/animation, xuất texture PNG (nếu có) và danh sách AnimationClip.
"""
import re
import shutil
import sys
import zipfile
from collections import Counter
from pathlib import Path

KEYWORDS = re.compile(
    r"character|avatar|male|female|\bbody\b|\bhead\b|\bhair\b|\bskin\b|\bface\b|\beye\b|"
    r"\bhand\b|\bleg\b|\bfoot\b|\barm\b|\bidle\b|\brun\b|\bwalk\b|\bjump\b|\bcrouch\b|"
    r"\bprone\b|\bcrawl\b|\breload\b|\bswitch\b|\baim\b|\bfire\b|\bshoot\b|\bhurt\b|"
    r"\bdeath\b|\bdie\b|animation|skeleton|mesh|texture",
    re.I,
)

MAX_BUNDLES = 120
MAX_TEXTURES = 24
MAX_TEX_SIDE = 512
TOP_KEYWORD_LINES = 400


def main():
    if len(sys.argv) != 3:
        raise SystemExit(__doc__)
    xapk = Path(sys.argv[1])
    out = Path(sys.argv[2]).resolve()
    out.mkdir(parents=True, exist_ok=True)
    work = out / "_work"
    work.mkdir(exist_ok=True)

    log = []
    with zipfile.ZipFile(xapk) as z:
        apks = [n for n in z.namelist() if n.lower().endswith(".apk")]
        pack = max(apks, key=lambda n: z.getinfo(n).file_size)
        log.append(f"asset pack: {pack} ({z.getinfo(pack).file_size / 1048576:.1f} MB), {len(apks)} APK trong XAPK")
        z.extract(pack, work)

    pack_path = work / pack
    bundle_entries = []
    with zipfile.ZipFile(pack_path) as az:
        for info in az.infolist():
            name = info.filename
            if not name.startswith("assets/bin/Data/") or info.file_size <= 0:
                continue
            if "." in Path(name).name:
                continue
            bundle_entries.append((name, info.file_size))
    bundle_entries.sort(key=lambda x: -x[1])
    log.append(f"bundle trong asset pack: {len(bundle_entries)}; xét {min(MAX_BUNDLES, len(bundle_entries))} bundle lớn nhất")
    selected = bundle_entries[:MAX_BUNDLES]

    try:
        import UnityPy  # noqa: PLC0415
        from PIL import Image  # noqa: F401, PLC0415
    except Exception as e:  # noqa: BLE001
        shutil.rmtree(work, ignore_errors=True)
        (out / "characters-report.md").write_text(
            "# Trích nhân vật Free Fire VN\n\nKhông import được UnityPy/PIL: " + str(e) + "\n",
            encoding="utf-8",
        )
        print("Thiếu UnityPy/PIL:", e)
        return

    type_counter = Counter()
    name_hits = []
    anim_names = []
    tex_saved = 0
    tex_dir = out / "textures"
    tex_dir.mkdir(exist_ok=True)
    errors = 0
    blob = work / "bundle.bin"
    seen_names = set()

    for idx, (name, size) in enumerate(selected):
        try:
            with zipfile.ZipFile(pack_path) as az:
                blob.write_bytes(az.read(name))
            env = UnityPy.load(str(blob))
            for obj in env.objects:
                t = obj.type.name
                type_counter[t] += 1
                obj_name = None
                try:
                    obj_name = obj.peek_name()
                except Exception:  # noqa: BLE001
                    obj_name = None
                if not obj_name:
                    continue
                if t == "AnimationClip":
                    anim_names.append(obj_name)
                if KEYWORDS.search(obj_name) and obj_name not in seen_names:
                    seen_names.add(obj_name)
                    if len(name_hits) < TOP_KEYWORD_LINES:
                        name_hits.append(f"{obj_name}  [{t}]  ({Path(name).name[:16]}…)")
                if t in ("Texture2D", "Sprite") and tex_saved < MAX_TEXTURES and KEYWORDS.search(obj_name):
                    try:
                        data = obj.read()
                        img = data.image
                        if img is None:
                            continue
                        img = img.convert("RGBA")
                        if max(img.size) > MAX_TEX_SIDE:
                            img.thumbnail((MAX_TEX_SIDE, MAX_TEX_SIDE))
                        safe = re.sub(r"[^A-Za-z0-9_.-]+", "_", obj_name)[:60]
                        img.save(tex_dir / f"{safe}.png")
                        tex_saved += 1
                    except Exception:  # noqa: BLE001
                        pass
        except Exception:  # noqa: BLE001
            errors += 1

    report = [
        "# Trích nhân vật & animation Free Fire VN",
        "",
        *[f"- {x}" for x in log],
        f"- object theo loại: " + ", ".join(f"{k}={v}" for k, v in type_counter.most_common(15)),
        f"- bundle lỗi khi đọc: {errors}",
        f"- texture đã xuất: {tex_saved} (thư mục textures/)",
        f"- AnimationClip: {len(set(anim_names))} tên khác nhau",
        "",
        "## Tên object khớp từ khóa (nhân vật / animation / trang bị)",
        "",
        *[f"- {x}" for x in name_hits],
        "",
        "## AnimationClip (mẫu)",
        "",
        *[f"- {n}" for n in sorted(set(anim_names))[:200]],
        "",
        "## Ghi chú",
        "",
        "- Chỉ đọc tĩnh từ asset pack; không sửa game. Ảnh texture có thể là atlas/mảnh rời, chưa chắc là render hoàn chỉnh của nhân vật.",
        "- Dùng cho AimLab: nhân vật gốc chỉ để tham chiếu; khi dựng sẽ tẩy trắng (silhouette trắng), animation giữ nguyên.",
    ]
    (out / "characters-report.md").write_text("\n".join(report), encoding="utf-8")
    shutil.rmtree(work, ignore_errors=True)
    print("\n".join(report[:14]))
    print("Report:", out / "characters-report.md")


if __name__ == "__main__":
    main()
