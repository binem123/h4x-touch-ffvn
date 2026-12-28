#!/usr/bin/env python3
"""Test Macro nhiều bước trên emulator: ghi 2 cú chạm, lưu, phát lặp, dừng."""
import os
import re
import sys
import time

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
import autoclick_ci_test as ac

PKG = ac.PKG


def logs():
    _, out = ac.adb("logcat", "-d", "-s", "H4XAutoClick:D")
    return out or ""


def tap_raw(dev, x, y, hold=0.06):
    ac.raw_down(dev, x, y)
    time.sleep(hold)
    ac.raw_up(dev)


def main():
    ac.adb("shell", "am", "start", "-n", PKG + "/.AutoClickActivity")
    time.sleep(2)
    if not ac.wait_connected():
        print("FAIL: accessibility service not connected")
        return 1
    ac.adb("logcat", "-c")
    if not ac.tap_label("Ghi macro trong game", scrolls=10):
        print("FAIL: cannot find record macro button")
        return 1
    time.sleep(1.0)
    l = logs()
    print("---- logs after record bar ----")
    print(l.strip() or "(none)")
    if "record bar shown" not in l:
        print("FAIL: record bar not shown")
        return 1
    m = re.findall(r"record main rect x=(-?\d+) y=(-?\d+) w=(\d+) h=(\d+)", l)
    if not m:
        print("FAIL: no record main button rect")
        return 1
    bx, by, bw, bh = map(int, m[-1])
    mx, my = bx + bw // 2, by + bh // 2
    print("record main button at", (mx, my))
    # Đưa app ra nền để cú bắn xuyên (pass-through) không bấm nhầm nút của app.
    ac.adb("shell", "input", "keyevent", "3")
    time.sleep(0.8)
    ac.adb("root")
    time.sleep(1.5)
    ac.adb("wait-for-device")
    dev = ac.find_touchscreen()
    if not dev:
        print("FAIL: no touchscreen device")
        return 1
    print("chosen touchscreen:", dev)

    # 1) Bấm ● Ghi
    ac.adb("logcat", "-c")
    tap_raw(dev, mx, my, 0.08)
    time.sleep(0.6)
    l = logs()
    print("---- logs after Ghi ----")
    print(l.strip() or "(none)")
    if "macro rec start" not in l:
        print("FAIL: recording did not start")
        return 1

    # 2) Ghi 2 cú chạm lên lớp ghi toàn màn hình
    sw, sh = ac.screen_size()
    p1 = (sw // 3, sh // 2)
    p2 = (sw * 2 // 3, sh // 2 + 200)
    print("recording taps at", p1, p2)
    tap_raw(dev, p1[0], p1[1], 0.06)
    time.sleep(0.45)
    tap_raw(dev, p2[0], p2[1], 0.06)
    time.sleep(0.4)
    l = logs()
    print("---- logs after 2 recorded taps ----")
    print(l.strip() or "(none)")
    passes = re.findall(r"macro pass strokes=(\d+)", l)
    if len(passes) < 2:
        print("FAIL: pass-through not dispatched for recorded taps (%d)" % len(passes))
        return 1

    # 3) Bấm ■ Lưu
    ac.adb("logcat", "-c")
    tap_raw(dev, mx, my, 0.08)
    time.sleep(1.0)
    l = logs()
    print("---- logs after Luu ----")
    print(l.strip() or "(none)")
    msave = re.findall(r"macro saved strokes=(\d+) dur=(\d+)", l)
    if not msave:
        print("FAIL: macro not saved")
        return 1
    strokes = int(msave[-1][0])
    if strokes != 2:
        print("FAIL: expected 2 strokes, got", strokes)
        return 1
    mb = re.findall(r"macro bubble rect x=(-?\d+) y=(-?\d+) w=(\d+) h=(\d+)", l)
    if not mb:
        print("FAIL: macro bubble not shown after save")
        return 1
    x, y, w, h = map(int, mb[-1])
    mbx, mby = x + w // 2, y + h // 2
    print("macro bubble at", (mbx, mby))

    # 4) Chạm nút MACRO để chạy
    ac.adb("logcat", "-c")
    tap_raw(dev, mbx, mby, 0.06)
    time.sleep(1.0)
    l = logs()
    print("---- logs after macro start ----")
    print(l.strip() or "(none)")
    if "macro start strokes=2" not in l:
        print("FAIL: macro did not start")
        return 1
    time.sleep(1.0)

    # 5) Chạm lại nút MACRO để dừng (có thể tới dưới dạng ACTION_CANCEL)
    ac.adb("logcat", "-c")
    tap_raw(dev, mbx, mby, 0.06)
    time.sleep(1.0)
    l = logs()
    print("---- logs after macro stop tap ----")
    print(l.strip() or "(none)")
    mstop = re.findall(r"macro stop iter=(\d+) done=(\d+) cancel=(\d+)", l)
    if not mstop:
        print("FAIL: macro did not stop")
        return 1
    print("macro stop:", mstop[-1])

    # 6) Sau khi dừng không được bấm nữa
    ac.adb("logcat", "-c")
    time.sleep(1.0)
    l = logs()
    print("---- logs idle after stop ----")
    print(l.strip() or "(none)")
    if "macro start" in l or "macro dispatch" in l:
        print("FAIL: macro still playing after stop")
        return 1
    print("PASS: record 2 taps -> save -> loop playback -> stop")
    return 0


if __name__ == "__main__":
    sys.exit(main())
