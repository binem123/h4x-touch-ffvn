package com.h4x.touch;

import android.app.Activity;
import android.app.NotificationManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class ToolsActivity extends Activity {
    private TextView dndStatus;
    private TextView batteryStatus;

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

        content.addView(Ui.title(this, "Công cụ"));
        TextView sub = Ui.subtitle(this, "Cài đặt nhanh cho Free Fire VN — không root");
        sub.setPadding(0, Ui.dp(this, 4), 0, Ui.dp(this, 12));
        content.addView(sub);

        LinearLayout gameCard = Ui.card(this, content);
        gameCard.addView(Ui.text(this, "Free Fire VN", 16, Ui.TEXT, true));
        Ui.addButton(this, gameCard, "Mở Free Fire VN", true, v -> Ui.openFreeFireVN(this));
        TextView gameHint = Ui.hint(this, "Ưu tiên gói com.garena.ffvn, fallback com.dts.freefirevn.");
        gameHint.setPadding(0, Ui.dp(this, 6), 0, 0);
        gameCard.addView(gameHint);

        LinearLayout dndCard = Ui.card(this, content);
        dndCard.addView(Ui.text(this, "DND / Ưu tiên (Game Mode)", 16, Ui.TEXT, true));
        dndStatus = Ui.text(this, "", 13, Ui.DIM, false);
        dndStatus.setPadding(0, Ui.dp(this, 6), 0, Ui.dp(this, 6));
        dndCard.addView(dndStatus);
        Ui.addButton(this, dndCard, "Bật/tắt DND ưu tiên", false, v -> toggleDnd());
        Ui.addButton(this, dndCard, "Mở quyền truy cập DND", false,
                v -> Ui.openIntent(this, Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS));

        LinearLayout batteryCard = Ui.card(this, content);
        batteryCard.addView(Ui.text(this, "Tối ưu pin", 16, Ui.TEXT, true));
        batteryStatus = Ui.text(this, "", 13, Ui.DIM, false);
        batteryStatus.setPadding(0, Ui.dp(this, 6), 0, Ui.dp(this, 6));
        batteryCard.addView(batteryStatus);
        Ui.addButton(this, batteryCard, "Yêu cầu bỏ tối ưu pin", false, v -> requestBatteryIgnore());
        Ui.addButton(this, batteryCard, "Mở cài đặt tối ưu pin", false,
                v -> Ui.openIntent(this, Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS));

        LinearLayout settingsCard = Ui.card(this, content);
        settingsCard.addView(Ui.text(this, "Mở nhanh cài đặt", 16, Ui.TEXT, true));
        Ui.addButton(this, settingsCard, "Màn hình & độ sáng", false,
                v -> Ui.openIntent(this, Settings.ACTION_DISPLAY_SETTINGS));
        Ui.addButton(this, settingsCard, "Âm thanh", false,
                v -> Ui.openIntent(this, Settings.ACTION_SOUND_SETTINGS));
        Ui.addButton(this, settingsCard, "Trợ năng", false,
                v -> Ui.openIntent(this, Settings.ACTION_ACCESSIBILITY_SETTINGS));
        Ui.addButton(this, settingsCard, "Tùy chọn nhà phát triển", false,
                v -> Ui.openIntent(this, Settings.ACTION_APPLICATION_DEVELOPMENT_SETTINGS));
        Ui.addButton(this, settingsCard, "Quyền hiển thị trên ứng dụng khác", false,
                v -> Ui.openPackageIntent(this, Settings.ACTION_MANAGE_OVERLAY_PERMISSION, getPackageName()));
        Ui.addButton(this, settingsCard, "Quyền Ghi cài đặt", false,
                v -> Ui.openPackageIntent(this, Settings.ACTION_MANAGE_WRITE_SETTINGS, getPackageName()));
        Ui.addButton(this, settingsCard, "Thông tin ứng dụng", false,
                v -> Ui.openPackageIntent(this, Settings.ACTION_APPLICATION_DETAILS_SETTINGS, getPackageName()));

        LinearLayout adbCard = Ui.card(this, content);
        adbCard.addView(Ui.text(this, "Lệnh ADB cho Free Fire VN", 16, Ui.TEXT, true));
        final String adb = "adb shell settings put system pointer_speed 4\n"
                + "adb shell settings put system pointer_speed 0\n"
                + "adb shell settings put system peak_refresh_rate 120\n"
                + "adb shell settings put system min_refresh_rate 120\n"
                + "adb shell settings put global window_animation_scale 0.5\n"
                + "adb shell settings put global transition_animation_scale 0.5\n"
                + "adb shell settings put global animator_duration_scale 0.5\n"
                + "adb shell cmd game mode performance com.garena.ffvn\n"
                + "adb shell cmd game mode performance com.dts.freefirevn\n"
                + "adb shell pm grant com.h4x.touch android.permission.WRITE_SECURE_SETTINGS";
        TextView adbText = Ui.text(this, adb, 12, Ui.DIM, false);
        adbText.setTypeface(android.graphics.Typeface.MONOSPACE);
        adbText.setTextIsSelectable(true);
        adbText.setPadding(0, Ui.dp(this, 7), 0, Ui.dp(this, 6));
        adbCard.addView(adbText);
        Ui.addButton(this, adbCard, "Sao chép lệnh ADB", false,
                v -> Ui.copy(this, "lệnh ADB", adb));
        TextView adbHint = Ui.hint(this,
                "Các lệnh này cần ADB/Shizuku hoặc OEM hỗ trợ; app không tự chạy nếu thiếu quyền.");
        adbCard.addView(adbHint);

        setContentView(scroll);
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshStates();
    }

    private void refreshStates() {
        NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        boolean access = nm != null && nm.isNotificationPolicyAccessGranted();
        int filter = nm != null ? nm.getCurrentInterruptionFilter() : 0;
        dndStatus.setText((access ? "Đã có quyền DND" : "Chưa có quyền DND")
                + " · Chế độ: " + filterName(filter));
        PowerManager pm = (PowerManager) getSystemService(POWER_SERVICE);
        boolean ignore = pm != null && pm.isIgnoringBatteryOptimizations(getPackageName());
        batteryStatus.setText(ignore ? "Đang được bỏ tối ưu pin" : "Đang bị tối ưu pin");
    }

    private String filterName(int filter) {
        if (filter == NotificationManager.INTERRUPTION_FILTER_ALL) return "Tất cả";
        if (filter == NotificationManager.INTERRUPTION_FILTER_PRIORITY) return "Ưu tiên";
        if (filter == NotificationManager.INTERRUPTION_FILTER_NONE) return "Không làm phiền";
        if (filter == NotificationManager.INTERRUPTION_FILTER_ALARMS) return "Chỉ báo thức";
        return "Không rõ";
    }

    private void toggleDnd() {
        NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        if (nm == null) {
            Ui.toast(this, "Không có NotificationManager");
            return;
        }
        if (!nm.isNotificationPolicyAccessGranted()) {
            Ui.toast(this, "Cấp quyền truy cập DND trước");
            Ui.openIntent(this, Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS);
            return;
        }
        try {
            int now = nm.getCurrentInterruptionFilter();
            boolean enable = now != NotificationManager.INTERRUPTION_FILTER_PRIORITY;
            nm.setInterruptionFilter(enable
                    ? NotificationManager.INTERRUPTION_FILTER_PRIORITY
                    : NotificationManager.INTERRUPTION_FILTER_ALL);
            Ui.toast(this, enable ? "Đã bật DND ưu tiên (Game Mode)" : "Đã tắt DND");
        } catch (Exception e) {
            Ui.toast(this, "Không đổi được chế độ DND");
        }
        refreshStates();
    }

    private void requestBatteryIgnore() {
        PowerManager pm = (PowerManager) getSystemService(POWER_SERVICE);
        if (pm != null && pm.isIgnoringBatteryOptimizations(getPackageName())) {
            Ui.toast(this, "App đã được bỏ tối ưu pin");
            return;
        }
        try {
            Intent i = new Intent(Settings.ACTION_REQUEST_IGNORE_BATTERY_OPTIMIZATIONS,
                    Uri.parse("package:" + getPackageName()));
            startActivity(i);
        } catch (Exception e) {
            Ui.openIntent(this, Settings.ACTION_IGNORE_BATTERY_OPTIMIZATION_SETTINGS);
        }
    }
}
