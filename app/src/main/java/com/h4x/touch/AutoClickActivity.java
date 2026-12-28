package com.h4x.touch;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.provider.Settings;
import android.text.InputType;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.Locale;

public class AutoClickActivity extends Activity {
    private SharedPreferences prefs;
    private TextView serviceStatus;
    private TextView posStatus;
    private TextView bubbleStatus;
    private Button bubbleBtn;
    private Button macroRunBtn;
    private Button macroBubbleBtn;
    private Button macroGapBtn;
    private TextView macroStatus;
    private EditText durationEdit;
    private EditText intervalEdit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        prefs = getSharedPreferences(AutoClickService.PREFS, MODE_PRIVATE);
        AutoClickService.migrateDefaults(prefs);

        ScrollView scroll = Ui.scrollScreen(this);
        LinearLayout content = Ui.content(this, scroll);

        Button back = Ui.button(this, "‹ Quay lại", false, v -> finish());
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        blp.setMargins(0, 0, 0, Ui.dp(this, 10));
        content.addView(back, blp);

        content.addView(Ui.title(this, "AutoClick & Macro"));
        TextView sub = Ui.subtitle(this, "AutoClick lặp 1 điểm + Macro ghi nhiều bước kiểu Nebula / Panda");
        sub.setPadding(0, Ui.dp(this, 4), 0, Ui.dp(this, 12));
        content.addView(sub);

        // --- service / accessibility ---
        LinearLayout svcCard = Ui.card(this, content);
        svcCard.addView(Ui.text(this, "Dịch vụ AutoClick (Trợ năng)", 16, Ui.TEXT, true));
        serviceStatus = Ui.text(this, "", 13, Ui.CYAN, true);
        serviceStatus.setPadding(0, Ui.dp(this, 6), 0, Ui.dp(this, 6));
        svcCard.addView(serviceStatus);
        Ui.addButton(this, svcCard, "Mở Trợ năng để bật H4X AutoClick", true, v -> {
            try {
                startActivity(new Intent(Settings.ACTION_ACCESSIBILITY_SETTINGS));
            } catch (Exception e) {
                Ui.toast(this, "Không mở được cài đặt Trợ năng");
            }
        });
        TextView svcHint = Ui.hint(this,
                "Mở danh sách dịch vụ đã tải xuống → H4X AutoClick Macro → Bật.");
        svcHint.setPadding(0, Ui.dp(this, 6), 0, 0);
        svcCard.addView(svcHint);

        // --- target position ---
        LinearLayout posCard = Ui.card(this, content);
        posCard.addView(Ui.text(this, "Vị trí bấm", 16, Ui.TEXT, true));
        posStatus = Ui.text(this, "", 13, Ui.CYAN, true);
        posStatus.setPadding(0, Ui.dp(this, 6), 0, Ui.dp(this, 6));
        posCard.addView(posStatus);
        Ui.addButton(this, posCard, "Đặt vị trí trên game", true, v -> {
            AutoClickService s = AutoClickService.get();
            if (s == null) {
                Ui.toast(this, "Bật dịch vụ Trợ năng trước");
                return;
            }
            s.setPickerVisible(true);
            Ui.openFreeFireVN(this);
        });
        Ui.addButton(this, posCard, "Tắt tâm ngắm", false, v -> {
            AutoClickService s = AutoClickService.get();
            if (s != null) {
                s.setPickerVisible(false);
                Ui.toast(this, "Đã tắt tâm ngắm");
            }
            refresh();
        });
        Ui.addButton(this, posCard, "Xóa vị trí", false, v -> {
            prefs.edit().remove(AutoClickService.KEY_X).remove(AutoClickService.KEY_Y).apply();
            Ui.toast(this, "Đã xóa vị trí bấm");
            refresh();
        });
        Ui.addButton(this, posCard, "Bấm thử tại vị trí", false, v -> {
            AutoClickService s = AutoClickService.get();
            if (s == null) {
                Ui.toast(this, "Bật dịch vụ Trợ năng trước");
                return;
            }
            boolean ok = s.testTap();
            Ui.toast(this, ok ? "Đã gửi 1 cú bấm thử — xem thông báo kết quả" : "Không gửi được — thử tắt/bật lại Trợ năng");
        });
        TextView posHint = Ui.hint(this,
                "Mở Free Fire VN ở màn hình chơi (ngang), kéo vòng ngắm vào nút Keo / Gloo Wall rồi thả tay.");
        posHint.setPadding(0, Ui.dp(this, 6), 0, 0);
        posCard.addView(posHint);

        // --- speed ---
        LinearLayout speedCard = Ui.card(this, content);
        speedCard.addView(Ui.text(this, "Tốc độ (cực nhanh)", 16, Ui.TEXT, true));

        TextView dLabel = Ui.text(this, "Thời gian chạm (ms) — 0.001 đến 100", 13, Ui.TEXT, true);
        dLabel.setPadding(0, Ui.dp(this, 8), 0, Ui.dp(this, 4));
        speedCard.addView(dLabel);
        durationEdit = speedInput(fmt(prefs.getFloat(AutoClickService.KEY_DURATION, 20f)));
        speedCard.addView(durationEdit);

        TextView iLabel = Ui.text(this, "Nhịp bấm (ms) — 0.001 đến 100", 13, Ui.TEXT, true);
        iLabel.setPadding(0, Ui.dp(this, 10), 0, Ui.dp(this, 4));
        speedCard.addView(iLabel);
        intervalEdit = speedInput(fmt(prefs.getFloat(AutoClickService.KEY_INTERVAL, 15f)));
        speedCard.addView(intervalEdit);

        Ui.addButton(this, speedCard, "Lưu tốc độ", true, v -> saveSpeed());
        TextView speedHint = Ui.hint(this,
                "Mặc định: chạm 20 ms, nhịp 15 ms (bấm nối tiếp liền tay). Trong game mỗi cú chạm luôn được giữ tối thiểu 15 ms để game kịp nhận; nhịp nhỏ hơn thời gian chạm sẽ bấm ngay khi vừa nhả.");
        speedHint.setPadding(0, Ui.dp(this, 6), 0, 0);
        speedCard.addView(speedHint);

        // --- macro nhiều bước ---
        LinearLayout macroCard = Ui.card(this, content);
        macroCard.addView(Ui.text(this, "Macro nhiều bước (như Nebula / Panda)", 16, Ui.TEXT, true));
        macroStatus = Ui.text(this, "", 13, Ui.CYAN, true);
        macroStatus.setPadding(0, Ui.dp(this, 6), 0, Ui.dp(this, 6));
        macroCard.addView(macroStatus);
        Ui.addButton(this, macroCard, "Ghi macro trong game", true, v -> {
            AutoClickService s = AutoClickService.get();
            if (s == null) {
                Ui.toast(this, "Bật dịch vụ Trợ năng trước");
                return;
            }
            s.showRecordBar();
            Ui.openFreeFireVN(this);
            refresh();
        });
        macroRunBtn = Ui.addButton(this, macroCard, "▶ Chạy macro", false, v -> {
            AutoClickService s = AutoClickService.get();
            if (s == null) {
                Ui.toast(this, "Bật dịch vụ Trợ năng trước");
                return;
            }
            s.toggleMacro();
            refresh();
        });
        macroBubbleBtn = Ui.addButton(this, macroCard, "Hiện nút MACRO nổi", false, v -> {
            AutoClickService s = AutoClickService.get();
            if (s == null) {
                Ui.toast(this, "Bật dịch vụ Trợ năng trước");
                return;
            }
            s.setMacroBubbleVisible(!s.isMacroBubbleVisible());
            refresh();
        });
        Ui.addButton(this, macroCard, "Xóa macro", false, v -> {
            AutoClickService s = AutoClickService.get();
            if (s != null) s.stopMacroPlayback();
            prefs.edit().remove(AutoClickService.KEY_MACRO).apply();
            Ui.toast(this, "Đã xóa macro");
            refresh();
        });
        macroGapBtn = Ui.addButton(this, macroCard, "Nghỉ giữa mỗi vòng: 10 ms", false, v -> {
            final int[] gaps = {0, 10, 25, 50, 100, 250, 500, 1000, 2000};
            int cur = prefs.getInt(AutoClickService.KEY_MACRO_LOOP_GAP, 10);
            int next = gaps[0];
            for (int g : gaps) {
                if (g > cur) {
                    next = g;
                    break;
                }
            }
            prefs.edit().putInt(AutoClickService.KEY_MACRO_LOOP_GAP, next).apply();
            refresh();
        });
        TextView macroHint = Ui.hint(this,
                "Khác AutoClick (chỉ lặp 1 điểm): macro ghi lại đúng thứ tự chạm/kéo nhiều điểm + nhịp thời gian trong game rồi tự bấm lại y hệt theo vòng lặp. Vào game → mở H4X → Ghi macro → bấm ● Ghi rồi thao tác nhanh như bình thường: mỗi cú chạm được bắn ngay vào game sau khi nhấc tay (~0,05 giây, game vẫn bắn/đặt keo bình thường), kéo thì game nhận ngay khi nhấc tay → bấm ■ Lưu → chạm nút MACRO nổi để chạy/dừng.");
        macroHint.setPadding(0, Ui.dp(this, 6), 0, 0);
        macroCard.addView(macroHint);

        // --- floating trigger ---
        LinearLayout bubbleCard = Ui.card(this, content);
        bubbleCard.addView(Ui.text(this, "Nút AUTO nổi trên game", 16, Ui.TEXT, true));
        bubbleStatus = Ui.text(this, "", 13, Ui.CYAN, true);
        bubbleStatus.setPadding(0, Ui.dp(this, 6), 0, Ui.dp(this, 6));
        bubbleCard.addView(bubbleStatus);
        bubbleBtn = Ui.addButton(this, bubbleCard, "Hiện nút AUTO trên game", true, v -> {
            AutoClickService s = AutoClickService.get();
            if (s == null) {
                Ui.toast(this, "Bật dịch vụ Trợ năng trước");
                return;
            }
            boolean show = !s.isBubbleVisible();
            s.setBubbleVisible(show);
            refresh();
        });
        Ui.addButton(this, bubbleCard, "Mở Free Fire VN", false, v -> Ui.openFreeFireVN(this));
        TextView bubbleHint = Ui.hint(this,
                "Chạm nút AUTO 1 lần để bắt đầu spam, chạm lần nữa để dừng (không cần giữ tay — nút chuyển màu cam khi đang bấm). Kéo nút để dời chỗ; ngón khác vẫn kéo tâm. Tâm ngắm tự tắt khi bắt đầu spam.");
        bubbleHint.setPadding(0, Ui.dp(this, 6), 0, 0);
        bubbleCard.addView(bubbleHint);

        TextView note = Ui.hint(this,
                "Macro dùng Trợ năng (không root), không sửa dữ liệu game. Có thể ảnh hưởng điều khoản game — nên thử trong phòng huấn luyện.");
        note.setPadding(0, Ui.dp(this, 2), 0, 0);
        content.addView(note);

        setContentView(scroll);
        refresh();
    }

    private EditText speedInput(String value) {
        EditText et = new EditText(this);
        et.setText(value);
        et.setTextSize(15);
        et.setTextColor(Ui.TEXT);
        et.setHintTextColor(Ui.DIM);
        et.setBackground(Ui.rounded(this, Ui.CARD2, 12, Ui.STROKE));
        et.setPadding(Ui.dp(this, 12), Ui.dp(this, 10), Ui.dp(this, 12), Ui.dp(this, 10));
        et.setSingleLine(true);
        et.setInputType(InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        return et;
    }

    private static String fmt(double v) {
        String s = String.format(Locale.US, "%.3f", v);
        int end = s.length();
        while (end > 0 && s.charAt(end - 1) == '0') end--;
        if (end > 0 && s.charAt(end - 1) == '.') end--;
        return s.substring(0, end);
    }

    private static Double parseMs(String raw) {
        if (raw == null) return null;
        String s = raw.trim().replace(',', '.');
        if (s.isEmpty()) return null;
        try {
            double v = Double.parseDouble(s);
            if (Double.isNaN(v) || Double.isInfinite(v)) return null;
            return Math.max(AutoClickService.MIN_MS, Math.min(AutoClickService.MAX_MS, v));
        } catch (Exception e) {
            return null;
        }
    }

    private void saveSpeed() {
        Double dur = parseMs(durationEdit.getText().toString());
        if (dur == null) {
            Ui.toast(this, "Thời gian chạm không hợp lệ (0.001–100 ms)");
            return;
        }
        Double inter = parseMs(intervalEdit.getText().toString());
        if (inter == null) {
            Ui.toast(this, "Nhịp bấm không hợp lệ (0.001–100 ms)");
            return;
        }
        prefs.edit()
                .putFloat(AutoClickService.KEY_DURATION, dur.floatValue())
                .putFloat(AutoClickService.KEY_INTERVAL, inter.floatValue())
                .apply();
        durationEdit.setText(fmt(dur));
        intervalEdit.setText(fmt(inter));
        AutoClickService s = AutoClickService.get();
        if (s != null) s.refreshConfig();
        Ui.toast(this, "Đã lưu: chạm " + fmt(dur) + " ms · nhịp " + fmt(inter) + " ms");
    }

    private boolean isServiceEnabled() {
        if (AutoClickService.get() != null) return true;
        try {
            String enabled = Settings.Secure.getString(
                    getContentResolver(), Settings.Secure.ENABLED_ACCESSIBILITY_SERVICES);
            if (enabled == null) return false;
            String full = getPackageName() + "/" + AutoClickService.class.getName();
            String rel = getPackageName() + "/." + AutoClickService.class.getSimpleName();
            return enabled.contains(full) || enabled.contains(rel)
                    || enabled.contains(AutoClickService.class.getName());
        } catch (Exception e) {
            return false;
        }
    }

    private void refresh() {
        if (serviceStatus != null) {
            AutoClickService s = AutoClickService.get();
            if (s != null) {
                serviceStatus.setText("● Đã kết nối");
                serviceStatus.setTextColor(Ui.GREEN);
            } else if (isServiceEnabled()) {
                serviceStatus.setText("● Đã bật — đang chờ kết nối");
                serviceStatus.setTextColor(Ui.CYAN);
            } else {
                serviceStatus.setText("○ Chưa bật");
                serviceStatus.setTextColor(Ui.RED);
            }
        }
        if (posStatus != null) {
            int x = prefs.getInt(AutoClickService.KEY_X, -1);
            int y = prefs.getInt(AutoClickService.KEY_Y, -1);
            posStatus.setText(x >= 0 && y >= 0
                    ? "● Đã đặt: X=" + x + "  Y=" + y
                    : "○ Chưa chọn vị trí");
            posStatus.setTextColor(x >= 0 && y >= 0 ? Ui.GREEN : Ui.RED);
        }
        AutoClickService s = AutoClickService.get();
        if (bubbleStatus != null) {
            if (s == null) {
                bubbleStatus.setText("○ Chưa bật dịch vụ Trợ năng");
                bubbleStatus.setTextColor(Ui.RED);
            } else if (s.isBubbleVisible()) {
                bubbleStatus.setText("● Đang hiện nút AUTO trên game");
                bubbleStatus.setTextColor(Ui.GREEN);
            } else {
                bubbleStatus.setText("○ Đang ẩn");
                bubbleStatus.setTextColor(Ui.DIM);
            }
        }
        if (bubbleBtn != null) {
            bubbleBtn.setText(s != null && s.isBubbleVisible()
                    ? "Ẩn nút AUTO" : "Hiện nút AUTO trên game");
        }
        if (macroStatus != null) {
            int mc = AutoClickService.macroCount(prefs);
            long md = AutoClickService.macroDurationMs(prefs);
            boolean playing = s != null && s.isMacroPlaying();
            if (mc <= 0) {
                macroStatus.setText("○ Chưa có macro — bấm Ghi macro trong game");
                macroStatus.setTextColor(Ui.RED);
            } else {
                macroStatus.setText((playing ? "● Đang chạy · " : "● ") + mc + " thao tác · "
                        + String.format(Locale.US, "%.2f", md / 1000.0) + " giây");
                macroStatus.setTextColor(playing ? Ui.ORANGE : Ui.GREEN);
            }
        }
        if (macroRunBtn != null) {
            boolean playing = s != null && s.isMacroPlaying();
            macroRunBtn.setText(playing ? "■ Dừng macro" : "▶ Chạy macro");
        }
        if (macroBubbleBtn != null) {
            boolean vis = s != null && s.isMacroBubbleVisible();
            macroBubbleBtn.setText(vis ? "Ẩn nút MACRO nổi" : "Hiện nút MACRO nổi");
        }
        if (macroGapBtn != null) {
            int gap = prefs.getInt(AutoClickService.KEY_MACRO_LOOP_GAP, 10);
            macroGapBtn.setText("Nghỉ giữa mỗi vòng: " + gap + " ms");
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        AutoClickService s = AutoClickService.get();
        if (s != null) s.refreshConfig();
        refresh();
    }
}
