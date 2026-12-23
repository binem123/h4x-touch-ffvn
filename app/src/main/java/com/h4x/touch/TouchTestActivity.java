package com.h4x.touch;

import android.app.Activity;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class TouchTestActivity extends Activity {
    private TextView statsText;
    private TouchTestView testView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setBackgroundColor(Ui.BG);
        root.setPadding(Ui.dp(this, 16), Ui.dp(this, 14), Ui.dp(this, 16), Ui.dp(this, 14));

        LinearLayout top = Ui.row(this);
        Button back = Ui.button(this, "‹", false, v -> finish());
        top.addView(back, new LinearLayout.LayoutParams(
                Ui.dp(this, 52), Ui.dp(this, 46)));
        TextView title = Ui.text(this, "Kiểm tra cảm ứng", 20, Ui.TEXT, true);
        title.setPadding(Ui.dp(this, 10), 0, 0, 0);
        title.setGravity(android.view.Gravity.CENTER_VERTICAL);
        top.addView(title, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        root.addView(top, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        TextView hint = Ui.hint(this, "Chạm nhiều ngón để đo vùng cảm ứng và độ trễ.");
        hint.setPadding(0, Ui.dp(this, 6), 0, Ui.dp(this, 6));
        root.addView(hint);

        statsText = Ui.text(this, "", 12, Ui.CYAN, false);
        statsText.setTypeface(Typeface.MONOSPACE);
        statsText.setBackground(Ui.rounded(this, Ui.CARD, 14, Ui.STROKE));
        statsText.setPadding(Ui.dp(this, 12), Ui.dp(this, 10), Ui.dp(this, 12), Ui.dp(this, 10));
        LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        slp.setMargins(0, 0, 0, Ui.dp(this, 10));
        root.addView(statsText, slp);

        testView = new TouchTestView(this);
        testView.setListener(s -> updateStats(s));
        root.addView(testView, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        LinearLayout bottom = Ui.row(this);
        Button reset = Ui.button(this, "Đặt lại", false, v -> testView.reset());
        Button grid = Ui.button(this, "Bật/tắt lưới", false, v -> testView.toggleGrid());
        LinearLayout.LayoutParams p1 = new LinearLayout.LayoutParams(0, Ui.dp(this, 50), 1f);
        p1.setMargins(0, Ui.dp(this, 10), Ui.dp(this, 5), 0);
        LinearLayout.LayoutParams p2 = new LinearLayout.LayoutParams(0, Ui.dp(this, 50), 1f);
        p2.setMargins(Ui.dp(this, 5), Ui.dp(this, 10), 0, 0);
        bottom.addView(reset, p1);
        bottom.addView(grid, p2);
        root.addView(bottom, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        setContentView(root);
        updateStats(new TouchTestView.Stats());
    }

    private void updateStats(TouchTestView.Stats s) {
        String txt = "Con trỏ: " + s.pointers + "  |  Tối đa: " + s.maxPointers + "\n"
                + "Sự kiện/s: " + Math.round(s.eventsPerSecond)
                + "  |  Δt: " + String.format("%.1f", s.intervalMs) + " ms\n"
                + "Độ trễ: " + String.format("%.1f", s.dispatchDelayMs) + " ms"
                + "  |  Kéo: " + String.format("%.1f", s.distanceDp) + " dp\n"
                + "Điểm nhạy (theo sự kiện): " + s.score + "/100";
        statsText.setText(txt);
    }
}
