#!/usr/bin/env python3
"""Live Android demo web server: streams emulator screencap and forwards taps/swipes."""
import http.server
import socketserver
import subprocess
import sys
import threading
import time
import urllib.parse

PORT = int(sys.argv[1]) if len(sys.argv) > 1 else 8080
ADB = ["adb"]

frame_lock = threading.Condition()
latest_frame = None
frame_seq = 0
adb_lock = threading.Lock()


def run_adb(args, timeout=20):
    with adb_lock:
        try:
            p = subprocess.run(ADB + args, stdout=subprocess.PIPE,
                               stderr=subprocess.STDOUT, timeout=timeout)
            return p.returncode, p.stdout or b""
        except Exception as e:
            return 1, str(e).encode()


def capture_loop():
    global latest_frame, frame_seq
    while True:
        rc, out = run_adb(["exec-out", "screencap", "-p"], timeout=15)
        if rc == 0 and out.startswith(b"\x89PNG"):
            with frame_lock:
                latest_frame = out
                frame_seq += 1
                frame_lock.notify_all()
        time.sleep(0.03)


PAGE = """<!doctype html>
<html lang="vi">
<head>
<meta charset="utf-8">
<meta name="viewport" content="width=device-width, initial-scale=1, maximum-scale=1, user-scalable=no">
<title>H4X Touch - Android ảo trực tiếp</title>
<style>
  html, body { margin: 0; padding: 0; background: #0b0f17; color: #dbe7f3;
    font-family: -apple-system, system-ui, sans-serif; height: 100%; }
  #bar { position: sticky; top: 0; z-index: 10; background: #111827;
    padding: 8px 10px; display: flex; flex-wrap: wrap; gap: 6px; align-items: center;
    border-bottom: 1px solid #1f2937; }
  button { background: #0891b2; color: #fff; border: 0; border-radius: 9px;
    padding: 8px 11px; font-size: 13px; font-weight: 600; }
  button.gray { background: #334155; }
  #state { font-size: 12px; color: #94a3b8; margin-left: auto; }
  #wrap { display: flex; justify-content: center; padding: 6px; }
  #scr { width: 100%; max-width: 430px; height: auto; display: block;
    border-radius: 10px; background: #000; touch-action: none; user-select: none; }
  #hint { text-align: center; font-size: 12px; color: #94a3b8; padding: 4px 12px 14px; }
</style>
</head>
<body>
<div id="bar">
  <button onclick="api('/api/autoclick')">AutoClick</button>
  <button onclick="api('/api/home')">Màn hình chính</button>
  <button class="gray" onclick="api('/api/enable')">Bật Trợ năng</button>
  <span id="state">đang kết nối...</span>
</div>
<div id="wrap"><img id="scr" alt="Android ảo"></div>
<div id="hint">Chạm để bấm, kéo để vuốt. Máy ảo x86_64 chạy H4X Touch (module AutoClick giống trong Nebula).</div>
<script>
let busy = false, fails = 0;
const scr = document.getElementById('scr');
const stateEl = document.getElementById('state');
function refresh() {
  if (busy) return;
  busy = true;
  const im = new Image();
  im.onload = () => {
    scr.src = im.src;
    fails = 0;
    stateEl.textContent = 'trực tiếp';
    busy = false;
    setTimeout(refresh, 70);
  };
  im.onerror = () => {
    fails++;
    stateEl.textContent = fails > 8 ? 'mất kết nối...' : 'đang tải...';
    busy = false;
    setTimeout(refresh, 350);
  };
  im.src = '/frame.png?t=' + Date.now();
}
refresh();
function api(path) {
  fetch(path).then(r => r.text()).then(t => { stateEl.textContent = t; })
    .catch(() => { stateEl.textContent = 'lỗi lệnh'; });
}
let down = null;
scr.addEventListener('pointerdown', (e) => {
  if (e.button !== 0 && e.pointerType === 'mouse') return;
  scr.setPointerCapture(e.pointerId);
  const r = scr.getBoundingClientRect();
  down = { x: e.clientX, y: e.clientY, t: Date.now(), r: r, id: e.pointerId };
  e.preventDefault();
});
scr.addEventListener('pointerup', (e) => {
  if (!down || e.pointerId !== down.id) return;
  const r = down.r;
  const nw = scr.naturalWidth || r.width;
  const nh = scr.naturalHeight || r.height;
  const x1 = Math.round((down.x - r.left) / r.width * nw);
  const y1 = Math.round((down.y - r.top) / r.height * nh);
  const x2 = Math.round((e.clientX - r.left) / r.width * nw);
  const y2 = Math.round((e.clientY - r.top) / r.height * nh);
  const dist = Math.hypot(x2 - x1, y2 - y1);
  const dur = Math.max(120, Math.min(900, Date.now() - down.t));
  const d = down;
  down = null;
  if (dist < 14) {
    fetch('/tap?x=' + x1 + '&y=' + y1).catch(() => {});
  } else {
    fetch('/swipe?x1=' + x1 + '&y1=' + y1 + '&x2=' + x2 + '&y2=' + y2 + '&ms=' + dur).catch(() => {});
  }
  e.preventDefault();
});
scr.addEventListener('pointercancel', () => { down = null; });
</script>
</body>
</html>
"""


class Handler(http.server.BaseHTTPRequestHandler):
    protocol_version = "HTTP/1.1"

    def log_message(self, fmt, *args):
        pass

    def _send(self, code, body, ctype="text/plain; charset=utf-8", headers=None):
        if isinstance(body, str):
            body = body.encode("utf-8")
        self.send_response(code)
        self.send_header("Content-Type", ctype)
        self.send_header("Content-Length", str(len(body)))
        self.send_header("Cache-Control", "no-store")
        if headers:
            for k, v in headers.items():
                self.send_header(k, v)
        self.end_headers()
        try:
            self.wfile.write(body)
        except Exception:
            pass

    def do_GET(self):
        parsed = urllib.parse.urlparse(self.path)
        path = parsed.path
        qs = urllib.parse.parse_qs(parsed.query)
        if path == "/" or path == "/index.html":
            self._send(200, PAGE, "text/html; charset=utf-8")
            return
        if path == "/frame.png":
            with frame_lock:
                if latest_frame is None:
                    frame_lock.wait(timeout=5)
                frame = latest_frame
            if frame is None:
                self._send(503, "no frame")
            else:
                self._send(200, frame, "image/png")
            return
        if path == "/tap":
            try:
                x = int(float(qs.get("x", ["0"])[0]))
                y = int(float(qs.get("y", ["0"])[0]))
            except Exception:
                self._send(400, "bad coords")
                return
            run_adb(["shell", "input", "tap", str(x), str(y)], timeout=10)
            self._send(200, "đã chạm (%d,%d)" % (x, y))
            return
        if path == "/swipe":
            try:
                x1 = int(float(qs.get("x1", ["0"])[0]))
                y1 = int(float(qs.get("y1", ["0"])[0]))
                x2 = int(float(qs.get("x2", ["0"])[0]))
                y2 = int(float(qs.get("y2", ["0"])[0]))
                ms = int(float(qs.get("ms", ["250"])[0]))
            except Exception:
                self._send(400, "bad coords")
                return
            ms = max(50, min(1500, ms))
            run_adb(["shell", "input", "swipe", str(x1), str(y1), str(x2), str(y2), str(ms)], timeout=15)
            self._send(200, "đã vuốt")
            return
        if path == "/api/autoclick":
            run_adb(["shell", "am", "start", "-n", "com.h4x.touch/.AutoClickActivity"])
            self._send(200, "đã mở AutoClick")
            return
        if path == "/api/home":
            run_adb(["shell", "am", "start", "-n", "com.h4x.touch/.MainActivity"])
            self._send(200, "đã mở H4X Touch")
            return
        if path == "/api/enable":
            run_adb(["shell", "settings", "put", "secure", "enabled_accessibility_services",
                     "com.h4x.touch/com.h4x.touch.AutoClickService"])
            run_adb(["shell", "settings", "put", "secure", "accessibility_enabled", "1"])
            self._send(200, "đã bật Trợ năng AutoClick")
            return
        self._send(404, "not found")


class Server(socketserver.ThreadingMixIn, http.server.HTTPServer):
    daemon_threads = True
    allow_reuse_address = True


def main():
    threading.Thread(target=capture_loop, daemon=True).start()
    srv = Server(("0.0.0.0", PORT), Handler)
    print("live demo server on :%d" % PORT, flush=True)
    srv.serve_forever()


if __name__ == "__main__":
    main()
