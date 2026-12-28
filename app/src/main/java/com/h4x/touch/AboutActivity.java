package com.h4x.touch;

import android.app.Activity;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class AboutActivity extends Activity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScrollView scroll = Ui.scrollScreen(this);
        LinearLayout content = Ui.content(this, scroll);

        Button back = Ui.button(this, "‹ Quay lại", false, v -> finish());
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        blp.setMargins(0, 0, 0, Ui.dp(this, 10));
        content.addView(back, blp);

        content.addView(Ui.title(this, "H4X Touch FF VN"));
        TextView ver = Ui.subtitle(this, "v1.0.0 · Trợ lý chơi game Free Fire VN — tăng nhạy màn");
        ver.setPadding(0, Ui.dp(this, 4), 0, Ui.dp(this, 12));
        content.addView(ver);

        LinearLayout card = Ui.card(this, content);
        card.addView(Ui.text(this, "Mục đích", 16, Ui.TEXT, true));
        TextView p1 = Ui.text(this,
                "Preset độ nhạy, đo vùng cảm ứng, kiểm tra đa điểm, HUD FPS/nhiệt độ/RAM, "
                        + "AutoClick & Macro (spam keo, ghi macro nhiều bước kiểu Nebula/Panda), "
                        + "tốc độ con trỏ và phím tắt cài đặt cho Free Fire VN.",
                13, Ui.TEXT, false);
        p1.setPadding(0, Ui.dp(this, 7), 0, 0);
        card.addView(p1);

        LinearLayout card2 = Ui.card(this, content);
        card2.addView(Ui.text(this, "Free Fire VN", 16, Ui.TEXT, true));
        TextView p2 = Ui.text(this,
                "Package chính: com.garena.ffvn\n"
                        + "Fallback: com.dts.freefirevn\n"
                        + "Không sửa file game, không can thiệp bộ nhớ game, không root.",
                13, Ui.TEXT, false);
        p2.setPadding(0, Ui.dp(this, 7), 0, 0);
        card2.addView(p2);

        LinearLayout card3 = Ui.card(this, content);
        card3.addView(Ui.text(this, "Riêng tư", 16, Ui.TEXT, true));
        TextView p3 = Ui.text(this,
                "Không quảng cáo, không tài khoản, không theo dõi, không thu thập dữ liệu, "
                        + "không cần Internet. Một số tính năng cần quyền Trợ năng/ADB/Shizuku/OEM.",
                13, Ui.TEXT, false);
        p3.setPadding(0, Ui.dp(this, 7), 0, 0);
        card3.addView(p3);

        LinearLayout card4 = Ui.card(this, content);
        card4.addView(Ui.text(this, "Lưu ý", 16, Ui.TEXT, true));
        TextView p4 = Ui.text(this,
                "App là tiện ích gốc của H4X, không liên kết với Nebula Touch/Henpeex Project. "
                        + "FPS HUD là ước lượng nhịp vẽ của lớp phủ. Không tăng sampling phần cứng nếu không root/OEM.",
                12, Ui.DIM, false);
        p4.setPadding(0, Ui.dp(this, 7), 0, 0);
        card4.addView(p4);

        setContentView(scroll);
    }
}
