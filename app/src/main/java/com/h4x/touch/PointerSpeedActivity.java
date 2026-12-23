package com.h4x.touch;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;

public class PointerSpeedActivity extends Activity {
    private SeekBar seek;
    private TextView valueText;
    private TextView oemStatus;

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

        content.addView(Ui.title(this, "Tăng nhạy màn FF VN"));
        TextView sub = Ui.subtitle(this, "Tốc độ con trỏ + preset FF VN");
        sub.setPadding(0, Ui.dp(this, 4), 0, Ui.dp(this, 12));
        content.addView(sub);

        int current = Ui.getPointerSpeed(this);

        LinearLayout speedCard = Ui.card(this, content);
        speedCard.addView(Ui.text(this, "Tốc độ con trỏ", 16, Ui.TEXT, true));
        valueText = Ui.text(this, "", 22, Ui.CYAN, true);
        valueText.setPadding(0, Ui.dp(this, 8), 0, Ui.dp(this, 8));
        speedCard.addView(valueText);
        seek = new SeekBar(this);
        seek.setMax(14);
        seek.setProgress(current + 7);
        speedCard.addView(seek);
        updateValueText(current + 7);

        seek.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            @Override public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                updateValueText(progress);
            }
            @Override public void onStartTrackingTouch(SeekBar seekBar) {}
            @Override public void onStopTrackingTouch(SeekBar seekBar) {}
        });

        Ui.addButton(this, speedCard, "Áp dụng", true, v -> applySpeed(seek.getProgress() - 7));
        Ui.addButton(this, speedCard, "Đặt lại 0", false, v -> {
            seek.setProgress(7);
            applySpeed(0);
        });

        LinearLayout presetCard = Ui.card(this, content);
        presetCard.addView(Ui.text(this, "Preset FF VN", 16, Ui.TEXT, true));
        TextView ph = Ui.hint(this, "Chọn nhanh mức con trỏ; vẫn cần quyền Ghi cài đặt.");
        ph.setPadding(0, Ui.dp(this, 5), 0, Ui.dp(this, 6));
        presetCard.addView(ph);
        Ui.addButton(this, presetCard, "FF VN Chuẩn 0", false, v -> {
            seek.setProgress(7);
            applySpeed(0);
        });
        Ui.addButton(this, presetCard, "FF VN Nhanh +2", false, v -> {
            seek.setProgress(9);
            applySpeed(2);
        });
        Ui.addButton(this, presetCard, "FF VN Siêu nhạy +4", true, v -> {
            seek.setProgress(11);
            applySpeed(4);
        });
        Ui.addButton(this, presetCard, "FF VN Siêu nhạy Max +7", false, v -> {
            seek.setProgress(14);
            applySpeed(7);
        });

        LinearLayout areaCard = Ui.card(this, content);
        areaCard.addView(Ui.text(this, "Sensitivity Area", 16, Ui.TEXT, true));
        TextView areaHint = Ui.hint(this,
                "Đo vùng cảm ứng đa điểm, độ trễ và gợi ý tốc độ con trỏ.");
        areaHint.setPadding(0, Ui.dp(this, 5), 0, Ui.dp(this, 8));
        areaCard.addView(areaHint);
        Ui.addButton(this, areaCard, "Mở Sensitivity Area", false,
                v -> startActivity(new Intent(this, TouchTestActivity.class)));

        LinearLayout oemCard = Ui.card(this, content);
        oemCard.addView(Ui.text(this, "Touch sensitivity OEM (best effort)", 16, Ui.TEXT, true));
        oemStatus = Ui.text(this, "", 13, Ui.DIM, false);
        oemStatus.setPadding(0, Ui.dp(this, 6), 0, Ui.dp(this, 6));
        oemCard.addView(oemStatus);
        int oem = readOemTouch();
        if (oem >= 0) {
            oemStatus.setText("Key touch_sensitivity hiện tại: " + oem);
            final int currentOem = oem;
            Ui.addButton(this, oemCard, "Bật/OEM touch " + (currentOem == 0 ? "1" : "0"), false,
                    v -> writeOemTouch(currentOem == 0 ? 1 : 0));
        } else {
            oemStatus.setText("Không đọc thấy key touch_sensitivity trên máy này.");
            Ui.addButton(this, oemCard, "Mở cài đặt Màn hình", false,
                    v -> Ui.openIntent(this, Settings.ACTION_DISPLAY_SETTINGS));
        }

        LinearLayout adbCard = Ui.card(this, content);
        adbCard.addView(Ui.text(this, "Lệnh ADB", 16, Ui.TEXT, true));
        String adb = "adb shell settings put system pointer_speed 4\n"
                + "adb shell settings put system pointer_speed 0\n"
                + "adb shell pm grant com.h4x.touch android.permission.WRITE_SECURE_SETTINGS\n"
                + "adb shell cmd game mode performance com.garena.ffvn";
        TextView adbText = Ui.text(this, adb, 12, Ui.DIM, false);
        adbText.setTextIsSelectable(true);
        adbText.setPadding(0, Ui.dp(this, 7), 0, Ui.dp(this, 6));
        adbCard.addView(adbText);
        Ui.addButton(this, adbCard, "Sao chép lệnh ADB", false,
                v -> Ui.copy(this, "lệnh ADB", adb));

        Ui.addButton(this, content, "Mở Free Fire VN", false, v -> Ui.openFreeFireVN(this));

        setContentView(scroll);
    }

    @Override
    protected void onResume() {
        super.onResume();
        int current = Ui.getPointerSpeed(this);
        if (seek != null) {
            seek.setProgress(current + 7);
        }
    }

    private void updateValueText(int progress) {
        int value = progress - 7;
        String sign = value > 0 ? "+" : "";
        valueText.setText(sign + value + "  (" + (value + 7) + "/14)");
        valueText.setTextColor(value > 0 ? Ui.CYAN : Ui.TEXT);
    }

    private void applySpeed(int value) {
        if (!Settings.System.canWrite(this)) {
            Ui.toast(this, "Cần quyền Ghi cài đặt để đổi tốc độ con trỏ");
            Ui.openPackageIntent(this, Settings.ACTION_MANAGE_WRITE_SETTINGS, getPackageName());
            return;
        }
        boolean ok = Ui.setPointerSpeed(this, value);
        if (ok) {
            int read = Ui.getPointerSpeed(this);
            Ui.toast(this, "Đã áp dụng " + (value > 0 ? "+" : "") + value
                    + " (đọc lại: " + read + ")");
        } else {
            Ui.toast(this, "Không ghi được Settings.System.POINTER_SPEED");
        }
    }

    private int readOemTouch() {
        try {
            return Settings.System.getInt(getContentResolver(), "touch_sensitivity", -1);
        } catch (Exception e) {
            return -1;
        }
    }

    private void writeOemTouch(int value) {
        if (!Settings.System.canWrite(this)) {
            Ui.toast(this, "Cần quyền Ghi cài đặt");
            Ui.openPackageIntent(this, Settings.ACTION_MANAGE_WRITE_SETTINGS, getPackageName());
            return;
        }
        try {
            boolean ok = Settings.System.putInt(getContentResolver(), "touch_sensitivity", value);
            if (ok) {
                oemStatus.setText("Key touch_sensitivity: " + value);
                Ui.toast(this, "Đã đặt touch_sensitivity = " + value);
            } else {
                Ui.toast(this, "Không ghi được touch_sensitivity");
            }
        } catch (Exception e) {
            Ui.toast(this, "Máy này không cho ghi touch_sensitivity");
        }
    }
}
