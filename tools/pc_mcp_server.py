#!/usr/bin/env python3
"""Temporary MCP bridge for the user's PC: run adb / shell commands from FreeMilk.

Listens on 127.0.0.1:8765 and speaks MCP Streamable HTTP at /mcp.
"""
import base64
import http.server
import json
import os
import shlex
import shutil
import socketserver
import subprocess
import sys
import threading
import time

PORT = int(os.environ.get("PC_BRIDGE_PORT", "8765"))
HOST = "127.0.0.1"
SESSION_ID = "pc-bridge-" + str(int(time.time()))

ADB_CANDIDATES = [
    os.environ.get("ADB_PATH", ""),
    r"C:\platform-tools\adb.exe",
    os.path.expandvars(r"%LOCALAPPDATA%\Android\Sdk\platform-tools\adb.exe"),
    os.path.expandvars(r"%USERPROFILE%\platform-tools\adb.exe"),
    os.path.expandvars(r"%USERPROFILE%\Android\Sdk\platform-tools\adb.exe"),
]


def find_adb():
    w = shutil.which("adb")
    if w:
        return w
    for c in ADB_CANDIDATES:
        if c and os.path.isfile(c):
            return c
    return None


def adb_bin():
    return find_adb() or "adb"


def out_text(data):
    if isinstance(data, bytes):
        return data.decode("utf-8", "replace")
    return str(data)


def run_shell(cmd, timeout=60):
    env = os.environ.copy()
    adb = find_adb()
    if adb:
        env["PATH"] = os.path.dirname(adb) + os.pathsep + env.get("PATH", "")
    if os.name == "nt":
        args = ["powershell", "-NoProfile", "-ExecutionPolicy", "Bypass", "-Command", cmd]
    else:
        args = ["/bin/sh", "-c", cmd]
    p = subprocess.run(args, stdout=subprocess.PIPE, stderr=subprocess.STDOUT,
                       timeout=timeout, env=env)
    return out_text(p.stdout), p.returncode


TOOLS = [
    {
        "name": "run_command",
        "description": "Run a shell command on the user's PC (PowerShell on Windows) and return stdout+stderr.",
        "inputSchema": {
            "type": "object",
            "properties": {
                "command": {"type": "string", "description": "Command line to run."},
                "timeout": {"type": "integer", "description": "Timeout seconds (default 60, max 180)."},
            },
            "required": ["command"],
        },
    },
    {
        "name": "adb",
        "description": "Run adb with arguments on the PC (adb must be in PATH or C:\\platform-tools).",
        "inputSchema": {
            "type": "object",
            "properties": {
                "args": {
                    "oneOf": [
                        {"type": "array", "items": {"type": "string"}},
                        {"type": "string"},
                    ],
                    "description": "adb arguments, e.g. [\"devices\"] or \"logcat -d -t 200\"",
                },
                "timeout": {"type": "integer", "description": "Timeout seconds (default 60, max 180)."},
            },
            "required": ["args"],
        },
    },
    {
        "name": "take_screenshot",
        "description": "Capture the connected Android phone screen via adb exec-out screencap -p and return it as PNG.",
        "inputSchema": {
            "type": "object",
            "properties": {
                "timeout": {"type": "integer", "description": "Timeout seconds (default 30, max 120)."},
            },
        },
    },
]


def tool_text(text, is_error=False):
    return {"content": [{"type": "text", "text": text}], "isError": bool(is_error)}


def handle_rpc(obj):
    if not isinstance(obj, dict):
        return {"jsonrpc": "2.0", "id": None, "error": {"code": -32600, "message": "Invalid Request"}}
    method = obj.get("method")
    mid = obj.get("id")
    params = obj.get("params") or {}
    if method == "initialize":
        version = params.get("protocolVersion") or "2024-11-05"
        return {
            "jsonrpc": "2.0",
            "id": mid,
            "result": {
                "protocolVersion": version,
                "capabilities": {"tools": {"listChanged": False}},
                "serverInfo": {"name": "pc-bridge", "version": "1.0.0"},
            },
        }
    if method == "ping":
        return {"jsonrpc": "2.0", "id": mid, "result": {}}
    if method == "tools/list":
        return {"jsonrpc": "2.0", "id": mid, "result": {"tools": TOOLS}}
    if method == "resources/list":
        return {"jsonrpc": "2.0", "id": mid, "result": {"resources": []}}
    if method == "prompts/list":
        return {"jsonrpc": "2.0", "id": mid, "result": {"prompts": []}}
    if method in ("notifications/initialized", "notifications/cancelled"):
        return None
    if method == "tools/call":
        name = params.get("name")
        args = params.get("arguments") or {}
        print("[call] %s %s" % (name, json.dumps(args, ensure_ascii=False)[:500]), flush=True)
        try:
            if name == "run_command":
                cmd = str(args.get("command", ""))
                timeout = max(1, min(180, int(args.get("timeout") or 60)))
                out, rc = run_shell(cmd, timeout)
                res = tool_text(out + "\n[exit=%d]" % rc, rc != 0)
                return {"jsonrpc": "2.0", "id": mid, "result": res}
            if name == "adb":
                raw_args = args.get("args", [])
                if isinstance(raw_args, list):
                    parts = [str(x) for x in raw_args]
                else:
                    parts = shlex.split(str(raw_args))
                timeout = max(1, min(180, int(args.get("timeout") or 60)))
                p = subprocess.run([adb_bin()] + parts, stdout=subprocess.PIPE,
                                   stderr=subprocess.STDOUT, timeout=timeout)
                out = out_text(p.stdout)
                res = tool_text(out + "\n[exit=%d]" % p.returncode, p.returncode != 0)
                return {"jsonrpc": "2.0", "id": mid, "result": res}
            if name == "take_screenshot":
                timeout = max(1, min(120, int(args.get("timeout") or 30)))
                p = subprocess.run([adb_bin(), "exec-out", "screencap", "-p"],
                                   stdout=subprocess.PIPE, stderr=subprocess.PIPE, timeout=timeout)
                if p.returncode != 0 or not p.stdout.startswith(b"\x89PNG"):
                    err = out_text(p.stderr)[:1000]
                    return {"jsonrpc": "2.0", "id": mid, "result": tool_text(
                        "screencap failed rc=%d %s" % (p.returncode, err), True)}
                b64 = base64.b64encode(p.stdout).decode("ascii")
                return {"jsonrpc": "2.0", "id": mid, "result": {
                    "content": [
                        {"type": "text", "text": "screenshot %d bytes" % len(p.stdout)},
                        {"type": "image", "data": b64, "mimeType": "image/png"},
                    ],
                    "isError": False,
                }}
            return {"jsonrpc": "2.0", "id": mid, "result": tool_text("unknown tool: %s" % name, True)}
        except subprocess.TimeoutExpired:
            return {"jsonrpc": "2.0", "id": mid, "result": tool_text("timeout", True)}
        except Exception as e:
            return {"jsonrpc": "2.0", "id": mid, "result": tool_text("error: %r" % (e,), True)}
    if mid is None:
        return None
    return {"jsonrpc": "2.0", "id": mid,
            "error": {"code": -32601, "message": "Method not found: %s" % method}}


class Handler(http.server.BaseHTTPRequestHandler):
    protocol_version = "HTTP/1.1"

    def log_message(self, fmt, *args):
        print("[http] " + (fmt % args), flush=True)

    def _headers(self, code, ctype=None, length=0, extra=None):
        self.send_response(code)
        self.send_header("Access-Control-Allow-Origin", "*")
        self.send_header("Access-Control-Allow-Headers", "*")
        self.send_header("Access-Control-Allow-Methods", "GET, POST, OPTIONS")
        if ctype:
            self.send_header("Content-Type", ctype)
        self.send_header("Content-Length", str(length))
        if extra:
            for k, v in extra.items():
                self.send_header(k, v)
        self.end_headers()

    def _write(self, body):
        try:
            self.wfile.write(body)
        except Exception:
            pass

    def do_OPTIONS(self):
        self._headers(204, None, 0)

    def do_DELETE(self):
        self._headers(200, None, 0)

    def do_GET(self):
        path = self.path.split("?", 1)[0]
        if path == "/health":
            info = json.dumps({"ok": True, "adb": find_adb()}).encode("utf-8")
            self._headers(200, "application/json", len(info))
            self._write(info)
            return
        msg = ("pc-bridge MCP server. POST JSON-RPC to /mcp (adb=%s)\n" % find_adb()).encode("utf-8")
        self._headers(200, "text/plain; charset=utf-8", len(msg))
        self._write(msg)

    def do_POST(self):
        length = int(self.headers.get("Content-Length") or 0)
        raw = self.rfile.read(length) if length > 0 else b""
        try:
            payload = json.loads(raw.decode("utf-8")) if raw else None
        except Exception:
            err = json.dumps({"jsonrpc": "2.0", "id": None,
                              "error": {"code": -32700, "message": "Parse error"}}).encode("utf-8")
            self._headers(200, "application/json", len(err))
            self._write(err)
            return
        if isinstance(payload, list):
            replies = []
            for item in payload:
                r = handle_rpc(item)
                if r is not None:
                    replies.append(r)
            if not replies:
                self._headers(202, None, 0, {"Mcp-Session-Id": SESSION_ID})
                return
            body = json.dumps(replies, ensure_ascii=False).encode("utf-8")
        else:
            reply = handle_rpc(payload) if payload is not None else None
            if reply is None:
                self._headers(202, None, 0, {"Mcp-Session-Id": SESSION_ID})
                return
            body = json.dumps(reply, ensure_ascii=False).encode("utf-8")
        self._headers(200, "application/json", len(body), {"Mcp-Session-Id": SESSION_ID})
        self._write(body)


class Server(socketserver.ThreadingMixIn, http.server.HTTPServer):
    daemon_threads = True
    allow_reuse_address = True


def main():
    print("pc-bridge MCP server on http://%s:%d/mcp" % (HOST, PORT), flush=True)
    print("adb:", find_adb(), flush=True)
    Server((HOST, PORT), Handler).serve_forever()


if __name__ == "__main__":
    main()
