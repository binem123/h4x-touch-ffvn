package com.h4x.touch;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.provider.Settings;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class ProfilesActivity extends Activity {
    private SharedPreferences prefs;
    private LinearLayout list;
    private TextView current;

    private final String[][] profiles = {
            {"FF VN Chuẩn", "0", "Cân bằng, ít thay đổi"},
            {"FF VN Nhanh", "+2", "Phản hồi nhanh hơn"},
            {"FF VN Siêu Nhạy", "+4", "Tối ưu kéo tâm"},
            {"FF VN Aim Lock", "+6", "Kéo tâm mạnh"},
            {"FF VN Thi Đấu", "+3", "Ổn định khi thi đấu"},
            {"Mặc định", "0", "Trở về gốc"}
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        prefs = getSharedPreferences("h4x_touch", MODE_PRIVATE);
        ScrollView scroll = Ui.scrollScreen(this);
        LinearLayout content = Ui.content(this, scroll);

        Button back = Ui.button(this, "‹ Quay lại", false, v -> finish());
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        blp.setMargins(0, 0, 0, Ui.dp(this, 10));
        content.addView(back, blp);

        content.addView(Ui.title(this, "Hồ sơ Free Fire VN"));
        TextView sub = Ui.subtitle(this, "Preset FF VN — áp dụng nhanh tốc độ con trỏ");
        sub.setPadding(0, Ui.dp(this, 4), 0, Ui.dp(this, 12));
        content.addView(sub);

        LinearLayout curCard = Ui.card(this, content);
        curCard.addView(Ui.text(this, "Đang chọn", 15, Ui.TEXT, true));
        current = Ui.text(this, "", 14, Ui.CYAN, true);
        current.setPadding(0, Ui.dp(this, 6), 0, 0);
        curCard.addView(current);

        list = new LinearLayout(this);
        list.setOrientation(LinearLayout.VERTICAL);
        content.addView(list, new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        Ui.addButton(this, content, "Mở Free Fire VN", true, v -> Ui.openFreeFireVN(this));
        TextView note = Ui.hint(this,
                "Hồ sơ chỉ đổi tốc độ con trỏ (cần quyền Ghi cài đặt). Không sửa dữ liệu game.");
        note.setPadding(0, Ui.dp(this, 8), 0, 0);
        content.addView(note);

        setContentView(scroll);
        buildProfiles();
    }

    @Override
    protected void onResume() {
        super.onResume();
        buildProfiles();
    }

    private void buildProfiles() {
        list.removeAllViews();
        String selected = prefs.getString("selected_profile", "FF VN Chuẩn");
        current.setText(selected + "  ·  Con trỏ hiện tại: " + Ui.getPointerSpeed(this));

        for (final String[] p : profiles) {
            LinearLayout card = Ui.card(this, list);
            LinearLayout row = Ui.row(this);
            TextView name = Ui.text(this, p[0], 16, Ui.TEXT, true);
            row.addView(name, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            TextView spd = Ui.text(this, p[1], 16, Ui.CYAN, true);
            row.addView(spd, new LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
            card.addView(row);
            TextView desc = Ui.hint(this, p[2]);
            desc.setPadding(0, Ui.dp(this, 4), 0, Ui.dp(this, 6));
            card.addView(desc);
            final int speed = Integer.parseInt(p[1]);
            final String nameValue = p[0];
            boolean isSelected = selected.equals(nameValue);
            Ui.addButton(this, card, isSelected ? "Đang dùng ✓" : "Áp dụng", isSelected,
                    v -> applyProfile(nameValue, speed));
        }
    }

    private void applyProfile(String name, int speed) {
        if (!Settings.System.canWrite(this)) {
            prefs.edit().putString("selected_profile", name).apply();
            Ui.toast(this, "Cần quyền Ghi cài đặt để áp dụng hồ sơ");
            Ui.openPackageIntent(this, Settings.ACTION_MANAGE_WRITE_SETTINGS, getPackageName());
            return;
        }
        boolean ok = Ui.setPointerSpeed(this, speed);
        if (ok) {
            prefs.edit().putString("selected_profile", name).apply();
            Ui.toast(this, "Đã áp dụng " + name + " (con trỏ " + (speed > 0 ? "+" : "") + speed + ")");
        } else {
            Ui.toast(this, "Không ghi được tốc độ con trỏ");
        }
        buildProfiles();
    }
}
