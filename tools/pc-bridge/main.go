package main

import (
	"archive/zip"
	"bufio"
	"bytes"
	"context"
	"encoding/base64"
	"encoding/json"
	"fmt"
	"io"
	"net"
	"net/http"
	"os"
	"os/exec"
	"path/filepath"
	"regexp"
	"runtime"
	"strings"
	"sync"
	"time"
)

const (
	cloudflaredDownload = "https://github.com/cloudflare/cloudflared/releases/latest/download/cloudflared-windows-amd64.exe"
	platformToolsZip    = "https://dl.google.com/android/repository/platform-tools-latest-windows.zip"
)

var (
	adbPath   string
	adbDir    string
	listenURL string
	token     = "h4x-pc-bridge"
)

type Logger struct {
	mu  sync.Mutex
	buf strings.Builder
	re  *regexp.Regexp
	ch  chan string
	one sync.Once
}

func (l *Logger) Write(p []byte) (int, error) {
	l.mu.Lock()
	l.buf.Write(p)
	s := l.buf.String()
	l.mu.Unlock()
	if l.re != nil {
		if m := l.re.FindString(s); m != "" {
			l.one.Do(func() { l.ch <- m })
		}
	}
	return len(p), nil
}

func main() {
	fmt.Println("=== FreeMilk PC Bridge ===")
	if runtime.GOOS == "windows" {
		adbPath = ensureADB()
		if adbPath != "" {
			adbDir = filepath.Dir(adbPath)
		}
		fmt.Println("adb:", adbPath)
	}

	ln, port, err := listenFree()
	if err != nil {
		fmt.Println("Khong mo duoc port:", err)
		waitExit()
		return
	}
	listenURL = fmt.Sprintf("http://127.0.0.1:%d", port)
	go http.Serve(ln, http.HandlerFunc(httpHandler))
	fmt.Println("MCP server:", listenURL+"/mcp")

	cloudExe := ensureCloudflared()
	if cloudExe == "" {
		fmt.Println("Khong co cloudflared.exe")
		waitExit()
		return
	}

	urlCh := make(chan string, 1)
	lg := &Logger{
		re: regexp.MustCompile(`https://[a-zA-Z0-9.-]+\.trycloudflare\.com`),
		ch: urlCh,
	}
	cmd := exec.Command(cloudExe, "tunnel", "--url", listenURL, "--no-autoupdate")
	cmd.Stdout = lg
	cmd.Stderr = lg
	if err := cmd.Start(); err != nil {
		fmt.Println("Khong chay duoc cloudflared:", err)
		waitExit()
		return
	}
	waitCh := make(chan error, 1)
	go func() { waitCh <- cmd.Wait() }()

	var baseURL string
	select {
	case baseURL = <-urlCh:
	case err := <-waitCh:
		fmt.Println("cloudflared thoat som:", err)
		waitExit()
		return
	case <-time.After(70 * time.Second):
		fmt.Println("Het thoi gian cho tunnel. Log cloudflared:")
		lg.mu.Lock()
		fmt.Println(lg.buf.String())
		lg.mu.Unlock()
		_ = cmd.Process.Kill()
		waitExit()
		return
	}

	full := strings.TrimRight(baseURL, "/") + "/mcp"
	fmt.Println()
	fmt.Println("==============================================")
	fmt.Println("URL MCP:", full)
	fmt.Println("(da copy vao clipboard - gui URL nay vao chat FreeMilk)")
	fmt.Println("==============================================")
	fmt.Println("Giu cua so nay mo. Cam dien thoai USB + bat Go loi USB.")
	fmt.Println("Nhan Enter de tat tunnel + server khi dung xong.")
	if runtime.GOOS == "windows" {
		_ = exec.Command("powershell", "-NoProfile", "-Command",
			"Set-Clipboard -Value '"+strings.ReplaceAll(full, "'", "''")+"'").Run()
	}
	waitExit()
	_ = cmd.Process.Kill()
}

func waitExit() {
	reader := bufio.NewReader(os.Stdin)
	_, _ = reader.ReadString('\n')
}

func listenFree() (net.Listener, int, error) {
	var lastErr error
	for p := 8765; p <= 8790; p++ {
		ln, err := net.Listen("tcp", fmt.Sprintf("127.0.0.1:%d", p))
		if err == nil {
			return ln, p, nil
		}
		lastErr = err
	}
	return nil, 0, lastErr
}

func ensureCloudflared() string {
	home, _ := os.UserHomeDir()
	dir := filepath.Join(home, "pc-bridge")
	_ = os.MkdirAll(dir, 0755)
	exe := filepath.Join(dir, "cloudflared.exe")
	if st, err := os.Stat(exe); err == nil && st.Size() > 1000000 {
		return exe
	}
	fmt.Println("Dang tai cloudflared...")
	if err := downloadFile(cloudflaredDownload, exe); err != nil {
		fmt.Println("Loi tai cloudflared:", err)
		return ""
	}
	return exe
}

func ensureADB() string {
	if p := findAdb(); p != "" {
		return p
	}
	home, _ := os.UserHomeDir()
	fmt.Println("Chua co adb - dang tai Android platform-tools...")
	tmp := filepath.Join(os.TempDir(), "platform-tools.zip")
	if err := downloadFile(platformToolsZip, tmp); err != nil {
		fmt.Println("Loi tai platform-tools:", err)
		return ""
	}
	if err := unzip(tmp, home); err != nil {
		fmt.Println("Loi giai nen platform-tools:", err)
		return ""
	}
	_ = os.Remove(tmp)
	return findAdb()
}

func findAdb() string {
	if p, err := exec.LookPath("adb"); err == nil {
		return p
	}
	home, _ := os.UserHomeDir()
	cands := []string{
		`C:\platform-tools\adb.exe`,
		filepath.Join(home, "platform-tools", "adb.exe"),
		filepath.Join(os.Getenv("LOCALAPPDATA"), "Android", "Sdk", "platform-tools", "adb.exe"),
		filepath.Join(home, "Android", "Sdk", "platform-tools", "adb.exe"),
	}
	for _, c := range cands {
		if c == "" {
			continue
		}
		if _, err := os.Stat(c); err == nil {
			return c
		}
	}
	return ""
}

func downloadFile(url, dest string) error {
	client := &http.Client{Timeout: 180 * time.Second}
	resp, err := client.Get(url)
	if err != nil {
		return err
	}
	defer resp.Body.Close()
	if resp.StatusCode < 200 || resp.StatusCode >= 300 {
		return fmt.Errorf("HTTP %s", resp.Status)
	}
	_ = os.MkdirAll(filepath.Dir(dest), 0755)
	tmp := dest + ".part"
	f, err := os.Create(tmp)
	if err != nil {
		return err
	}
	_, err = io.Copy(f, resp.Body)
	cerr := f.Close()
	if err != nil {
		return err
	}
	if cerr != nil {
		return cerr
	}
	return os.Rename(tmp, dest)
}

func unzip(src, dest string) error {
	r, err := zip.OpenReader(src)
	if err != nil {
		return err
	}
	defer r.Close()
	for _, f := range r.File {
		name := filepath.Clean(f.Name)
		if strings.HasPrefix(name, "..") || filepath.IsAbs(name) {
			continue
		}
		path := filepath.Join(dest, name)
		if f.FileInfo().IsDir() {
			_ = os.MkdirAll(path, 0755)
			continue
		}
		_ = os.MkdirAll(filepath.Dir(path), 0755)
		rc, err := f.Open()
		if err != nil {
			return err
		}
		out, err := os.OpenFile(path, os.O_CREATE|os.O_WRONLY|os.O_TRUNC, 0755)
		if err != nil {
			rc.Close()
			return err
		}
		_, err = io.Copy(out, rc)
		rc.Close()
		out.Close()
		if err != nil {
			return err
		}
	}
	return nil
}

func minInt(a, b int) int {
	if a < b {
		return a
	}
	return b
}

func envWithAdb() []string {
	env := os.Environ()
	if adbDir == "" {
		return env
	}
	for i, e := range env {
		if len(e) > 5 && strings.EqualFold(e[:5], "PATH=") {
			env[i] = e[:5] + adbDir + string(os.PathListSeparator) + e[5:]
			return env
		}
	}
	return append(env, "PATH="+adbDir+string(os.PathListSeparator)+os.Getenv("PATH"))
}

func runShell(cmdline string, timeout time.Duration) (string, int) {
	ctx, cancel := context.WithTimeout(context.Background(), timeout)
	defer cancel()
	var c *exec.Cmd
	if runtime.GOOS == "windows" {
		c = exec.CommandContext(ctx, "powershell", "-NoProfile", "-ExecutionPolicy", "Bypass", "-Command", cmdline)
	} else {
		c = exec.CommandContext(ctx, "/bin/sh", "-c", cmdline)
	}
	c.Env = envWithAdb()
	out, err := c.CombinedOutput()
	code := 0
	if err != nil {
		if ee, ok := err.(*exec.ExitError); ok {
			code = ee.ExitCode()
		} else if ctx.Err() == context.DeadlineExceeded {
			return string(out) + "\n[timeout]", 124
		} else {
			code = 1
			out = append(out, []byte("\n"+err.Error())...)
		}
	}
	return string(out), code
}

func runAdb(args []string, timeout time.Duration) (string, int, []byte) {
	ctx, cancel := context.WithTimeout(context.Background(), timeout)
	defer cancel()
	exe := adbPath
	if exe == "" {
		exe = "adb"
	}
	c := exec.CommandContext(ctx, exe, args...)
	var stdout, stderr bytes.Buffer
	c.Stdout = &stdout
	c.Stderr = &stderr
	err := c.Run()
	code := 0
	if err != nil {
		if ee, ok := err.(*exec.ExitError); ok {
			code = ee.ExitCode()
		} else if ctx.Err() == context.DeadlineExceeded {
			return string(stdout.Bytes()) + string(stderr.Bytes()) + "\n[timeout]", 124, nil
		} else {
			code = 1
			stderr.WriteString("\n" + err.Error())
		}
	}
	text := string(stdout.Bytes()) + string(stderr.Bytes())
	return text, code, stdout.Bytes()
}

func toolsList() []any {
	return []any{
		map[string]any{
			"name":        "run_command",
			"description": "Run a shell command on the user's PC (PowerShell on Windows) and return stdout+stderr.",
			"inputSchema": map[string]any{
				"type": "object",
				"properties": map[string]any{
					"command": map[string]any{"type": "string", "description": "Command line to run."},
					"timeout": map[string]any{"type": "integer", "description": "Timeout seconds (default 60, max 180)."},
				},
				"required": []any{"command"},
			},
		},
		map[string]any{
			"name":        "adb",
			"description": "Run adb with arguments on the PC.",
			"inputSchema": map[string]any{
				"type": "object",
				"properties": map[string]any{
					"args": map[string]any{
						"oneOf": []any{
							map[string]any{"type": "array", "items": map[string]any{"type": "string"}},
							map[string]any{"type": "string"},
						},
						"description": "adb arguments, e.g. [\"devices\"] or \"logcat -d -t 200\"",
					},
					"timeout": map[string]any{"type": "integer", "description": "Timeout seconds (default 60, max 180)."},
				},
				"required": []any{"args"},
			},
		},
		map[string]any{
			"name":        "take_screenshot",
			"description": "Capture the connected Android phone screen via adb and return it as PNG.",
			"inputSchema": map[string]any{
				"type": "object",
				"properties": map[string]any{
					"timeout": map[string]any{"type": "integer", "description": "Timeout seconds (default 30, max 120)."},
				},
			},
		},
	}
}

func toolText(text string, isErr bool) map[string]any {
	return map[string]any{
		"content": []any{map[string]any{"type": "text", "text": text}},
		"isError": isErr,
	}
}

func asString(v any) string {
	if s, ok := v.(string); ok {
		return s
	}
	return ""
}

func asInt(v any, def int) int {
	if f, ok := v.(float64); ok {
		return int(f)
	}
	return def
}

func handleRPC(m map[string]any) any {
	method := asString(m["method"])
	id, hasID := m["id"]
	params, _ := m["params"].(map[string]any)
	if params == nil {
		params = map[string]any{}
	}
	if strings.HasPrefix(method, "notifications/") {
		return nil
	}
	if method == "initialize" {
		ver := asString(params["protocolVersion"])
		if ver == "" {
			ver = "2024-11-05"
		}
		return map[string]any{
			"jsonrpc": "2.0", "id": id,
			"result": map[string]any{
				"protocolVersion": ver,
				"capabilities":    map[string]any{"tools": map[string]any{"listChanged": false}},
				"serverInfo":      map[string]any{"name": "pc-bridge", "version": "1.0.0"},
			},
		}
	}
	if method == "ping" {
		return map[string]any{"jsonrpc": "2.0", "id": id, "result": map[string]any{}}
	}
	if method == "tools/list" {
		return map[string]any{"jsonrpc": "2.0", "id": id, "result": map[string]any{"tools": toolsList()}}
	}
	if method == "resources/list" {
		return map[string]any{"jsonrpc": "2.0", "id": id, "result": map[string]any{"resources": []any{}}}
	}
	if method == "prompts/list" {
		return map[string]any{"jsonrpc": "2.0", "id": id, "result": map[string]any{"prompts": []any{}}}
	}
	if method == "tools/call" {
		name := asString(params["name"])
		args, _ := params["arguments"].(map[string]any)
		if args == nil {
			args = map[string]any{}
		}
		fmt.Printf("[call] %s\n", name)
		switch name {
		case "run_command":
			cmdline := asString(args["command"])
			tsec := asInt(args["timeout"], 60)
			if tsec < 1 {
				tsec = 1
			}
			if tsec > 180 {
				tsec = 180
			}
			out, rc := runShell(cmdline, time.Duration(tsec)*time.Second)
			return map[string]any{"jsonrpc": "2.0", "id": id,
				"result": toolText(fmt.Sprintf("%s\n[exit=%d]", out, rc), rc != 0)}
		case "adb":
			var parts []string
			switch v := args["args"].(type) {
			case []any:
				for _, x := range v {
					parts = append(parts, fmt.Sprint(x))
				}
			case string:
				parts = strings.Fields(v)
			}
			tsec := asInt(args["timeout"], 60)
			if tsec < 1 {
				tsec = 1
			}
			if tsec > 180 {
				tsec = 180
			}
			out, rc, _ := runAdb(parts, time.Duration(tsec)*time.Second)
			return map[string]any{"jsonrpc": "2.0", "id": id,
				"result": toolText(fmt.Sprintf("%s\n[exit=%d]", out, rc), rc != 0)}
		case "take_screenshot":
			tsec := asInt(args["timeout"], 30)
			if tsec < 1 {
				tsec = 1
			}
			if tsec > 120 {
				tsec = 120
			}
			out, rc, bin := runAdb([]string{"exec-out", "screencap", "-p"}, time.Duration(tsec)*time.Second)
			if rc != 0 || len(bin) < 8 || !bytes.HasPrefix(bin, []byte{0x89, 'P', 'N', 'G'}) {
				return map[string]any{"jsonrpc": "2.0", "id": id,
					"result": toolText("screencap failed: "+out, true)}
			}
			b64 := base64.StdEncoding.EncodeToString(bin)
			return map[string]any{"jsonrpc": "2.0", "id": id, "result": map[string]any{
				"content": []any{
					map[string]any{"type": "text", "text": fmt.Sprintf("screenshot %d bytes", len(bin))},
					map[string]any{"type": "image", "data": b64, "mimeType": "image/png"},
				},
				"isError": false,
			}}
		default:
			return map[string]any{"jsonrpc": "2.0", "id": id,
				"result": toolText("unknown tool: "+name, true)}
		}
	}
	if !hasID {
		return nil
	}
	return map[string]any{"jsonrpc": "2.0", "id": id,
		"error": map[string]any{"code": -32601, "message": "Method not found: " + method}}
}

func httpHandler(w http.ResponseWriter, r *http.Request) {
	w.Header().Set("Access-Control-Allow-Origin", "*")
	w.Header().Set("Access-Control-Allow-Headers", "*")
	w.Header().Set("Access-Control-Allow-Methods", "GET, POST, DELETE, OPTIONS")
	switch r.Method {
	case "OPTIONS":
		w.WriteHeader(204)
		return
	case "DELETE":
		w.WriteHeader(200)
		return
	case "GET":
		if r.URL.Path == "/health" {
			w.Header().Set("Content-Type", "application/json")
			fmt.Fprintf(w, `{"ok":true,"adb":"%s"}`, strings.ReplaceAll(adbPath, `\`, `\\`))
			return
		}
		fmt.Fprintf(w, "pc-bridge MCP server. POST JSON-RPC to /mcp (adb=%s)\n", adbPath)
		return
	case "POST":
	default:
		w.WriteHeader(405)
		return
	}
	body, _ := io.ReadAll(r.Body)
	trim := bytes.TrimSpace(body)
	if len(trim) == 0 {
		w.Header().Set("Mcp-Session-Id", token)
		w.WriteHeader(202)
		return
	}
	var payload any
	if err := json.Unmarshal(trim, &payload); err != nil {
		w.Header().Set("Content-Type", "application/json")
		_ = json.NewEncoder(w).Encode(map[string]any{"jsonrpc": "2.0", "id": nil,
			"error": map[string]any{"code": -32700, "message": "Parse error"}})
		return
	}
	var replies []any
	if arr, ok := payload.([]any); ok {
		for _, item := range arr {
			if m, ok := item.(map[string]any); ok {
				if rep := handleRPC(m); rep != nil {
					replies = append(replies, rep)
				}
			}
		}
	} else if m, ok := payload.(map[string]any); ok {
		if rep := handleRPC(m); rep != nil {
			replies = append(replies, rep)
		}
	}
	w.Header().Set("Mcp-Session-Id", token)
	if len(replies) == 0 {
		w.WriteHeader(202)
		return
	}
	w.Header().Set("Content-Type", "application/json")
	w.WriteHeader(200)
	if arr, ok := payload.([]any); ok {
		_ = json.NewEncoder(w).Encode(replies)
		_ = arr
		return
	}
	_ = json.NewEncoder(w).Encode(replies[0])
}
