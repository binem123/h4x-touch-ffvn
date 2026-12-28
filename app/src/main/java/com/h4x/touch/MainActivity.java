package com.h4x.touch;

import android.Manifest;
import android.app.Activity;
import android.app.NotificationManager;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.PowerManager;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

public class MainActivity extends Activity {
    private LinearLayout statusChips;
    private TextView compStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ScrollView scroll = Ui.scrollScreen(this);
        LinearLayout content = Ui.content(this, scroll);

        content.addView(Ui.title(this, "H4X Touch FF VN"));
        TextView sub = Ui.subtitle(this, "Trợ lý chơi game Free Fire VN — tăng nhạy màn");
        sub.setPadding(0, Ui.dp(this, 4), 0, Ui.dp(this, 14));
        content.addView(sub);

        LinearLayout statusCard = Ui.card(this, content);
        statusCard.addView(Ui.text(this, "Thiết lập nhanh", 16, Ui.TEXT, true));
        statusChips = new LinearLayout(this);
        statusChips.setOrientation(LinearLayout.VERTICAL);
        statusChips.setPadding(0, Ui.dp(this, 8), 0, 0);
        statusCard.addView(statusChips);
        TextView statusHint = Ui.hint(this, "Chạm vào từng ô để mở trang cấp quyền tương ứng.");
        statusHint.setPadding(0, Ui.dp(this, 8), 0, 0);
        statusCard.addView(statusHint);

        LinearLayout quickCard = Ui.card(this, content);
        quickCard.addView(Ui.text(this, "Thao tác nhanh", 16, Ui.TEXT, true));
        Ui.addButton(this, quickCard, "Boost nhạy FF VN", true, v -> doBoost());
        Ui.addButton(this, quickCard, "Bật HUD FF VN", false, v -> startHud());
        Ui.addButton(this, quickCard, "Kiểm tra cảm ứng", false,
                v -> startActivity(new Intent(this, TouchTestActivity.class)));
        Ui.addButton(this, quickCard, "AutoClick Macro (spam keo)", false,
                v -> startActivity(new Intent(this, AutoClickActivity.class)));
        Ui.addButton(this, quickCard, "Mở Free Fire VN", false, v -> Ui.openFreeFireVN(this));
        Ui.addButton(this, quickCard, "Mở cài đặt màn hình", false,
                v -> Ui.openIntent(this, Settings.ACTION_DISPLAY_SETTINGS));

        LinearLayout compCard = Ui.card(this, content);
        compCard.addView(Ui.text(this, "Chế độ thi đấu", 16, Ui.TEXT, true));
        TextView compDesc = Ui.hint(this,
                "Một chạm: boost nhạy +4, bật DND (nếu có quyền), giữ màn hình sáng 30 phút và bật HUD. Tắt sẽ khôi phục lại như cũ.");
        compDesc.setPadding(0, Ui.dp(this, 4), 0, Ui.dp(this, 6));
        compCard.addView(compDesc);
        compStatus = Ui.text(this, "", 13, Ui.CYAN, true);
        compStatus.setPadding(0, 0, 0, Ui.dp(this, 6));
        compCard.addView(compStatus);
        Ui.addButton(this, compCard, "Bật / Tắt chế độ thi đấu", true, v -> toggleCompetitive());
        Ui.addButton(this, compCard, "Thêm ô H4X Boost vào thanh thông báo", false, v -> requestAddTile());
        TextView compHint = Ui.hint(this,
                "Mẹo: kéo thanh thông báo xuống → Sửa → kéo ô H4X Boost ra để bật/tắt nhanh không cần mở app.");
        compHint.setPadding(0, Ui.dp(this, 4), 0, 0);
        compCard.addView(compHint);

        addToolCard(content, "Tăng nhạy màn", "Độ nhạy con trỏ, preset FF VN, vùng cảm ứng", PointerSpeedActivity.class);
        addToolCard(content, "AutoClick Macro", "Spam keo FF VN — giữ/đè bấm liên tục, vẫn kéo tâm", AutoClickActivity.class);
        addToolCard(content, "Kiểm tra cảm ứng", "Đo đa điểm, tốc độ sự kiện, độ trễ", TouchTestActivity.class);
        addToolCard(content, "Hồ sơ Free Fire VN", "Preset FF VN, áp dụng nhanh", ProfilesActivity.class);
        addToolCard(content, "Thông tin thiết bị", "Màn hình, RAM, pin, mạng, con trỏ", DeviceInfoActivity.class);
        addToolCard(content, "Công cụ", "Cài đặt nhanh, DND, tối ưu pin, lệnh ADB", ToolsActivity.class);
        addToolCard(content, "Giới thiệu", "H4X Touch FF VN v1.0.0", AboutActivity.class);

        TextView footer = Ui.hint(this, "Không quảng cáo · Không theo dõi · Không root · FF VN: com.garena.ffvn");
        footer.setGravity(android.view.Gravity.CENTER);
        footer.setPadding(0, Ui.dp(this, 12), 0, 0);
        content.addView(footer);

        setContentView(scroll);

        if (Build.VERSION.SDK_INT >= 33
                && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1001);
        }
    }

    private void addToolCard(LinearLayout parent, String title, String sub, final Class<?> target) {
        LinearLayout card = Ui.card(this, parent);
        card.addView(Ui.text(this, title, 17, Ui.TEXT, true));
        TextView desc = Ui.subtitle(this, sub);
        desc.setPadding(0, Ui.dp(this, 3), 0, Ui.dp(this, 9));
        card.addView(desc);
        Ui.addButton(this, card, "Mở", false, v -> startActivity(new Intent(this, target)));
    }

    @Override
    protected void onResume() {
        super.onResume();
        refreshStatuses();
    }

    private void refreshStatuses() {
        statusChips.removeAllViews();
        if (compStatus != null) {
            if (CompetitiveMode.isActive(this)) {
                compStatus.setText("● Đang bật — con trỏ +4, HUD, DND, màn hình sáng 30 phút");
                compStatus.setTextColor(Ui.GREEN);
            } else {
                compStatus.setText("○ Đang tắt");
                compStatus.setTextColor(Ui.DIM);
            }
        }

        boolean overlay = Settings.canDrawOverlays(this);
        boolean write = Settings.System.canWrite(this);
        boolean notif = Build.VERSION.SDK_INT < 33
                || checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                == PackageManager.PERMISSION_GRANTED;
        NotificationManager nm = (NotificationManager) getSystemService(NOTIFICATION_SERVICE);
        boolean dnd = nm != null && nm.isNotificationPolicyAccessGranted();
        PowerManager pm = (PowerManager) getSystemService(POWER_SERVICE);
        boolean battery = pm != null && pm.isIgnoringBatteryOptimizations(getPackageName());

        LinearLayout row1 = Ui.row(this);
        row1.addView(chip("Overlay", overlay, v ->
                Ui.openPackageIntent(this, Settings.ACTION_MANAGE_OVERLAY_PERMISSION, getPackageName())));
        row1.addView(chip("Ghi cài đặt", write, v ->
                Ui.openPackageIntent(this, Settings.ACTION_MANAGE_WRITE_SETTINGS, getPackageName())));
        row1.addView(chip("Thông báo", notif, v -> openNotificationSettings()));
        statusChips.addView(row1);

        LinearLayout row2 = Ui.row(this);
        row2.addView(chip("DND", dnd, v ->
                Ui.openIntent(this, Settings.ACTION_NOTIFICATION_POLICY_ACCESS_SETTINGS)));
        row2.addView(chip("Tối ưu pin", battery, v -> requestBatteryIgnore()));
        statusChips.addView(row2);
    }

    private TextView chip(String label, boolean on, View.OnClickListener click) {
        TextView tv = Ui.statusChip(this, label, on);
        tv.setOnClickListener(click);
        return tv;
    }

    private void openNotificationSettings() {
        if (Build.VERSION.SDK_INT >= 33
                && checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS)
                != PackageManager.PERMISSION_GRANTED) {
            requestPermissions(new String[]{Manifest.permission.POST_NOTIFICATIONS}, 1001);
            return;
        }
        try {
            Intent i = new Intent(Settings.ACTION_APP_NOTIFICATION_SETTINGS);
            i.putExtra(Settings.EXTRA_APP_PACKAGE, getPackageName());
            startActivity(i);
        } catch (Exception e) {
            Ui.openPackageIntent(this, Settings.ACTION_APPLICATION_DETAILS_SETTINGS, getPackageName());
        }
    }

    private void doBoost() {
        if (!Settings.System.canWrite(this)) {
            Ui.toast(this, "Cấp quyền Ghi cài đặt để áp tốc độ con trỏ");
            Ui.openPackageIntent(this, Settings.ACTION_MANAGE_WRITE_SETTINGS, getPackageName());
            return;
        }
        boolean ok = Ui.setPointerSpeed(this, 4);
        if (!ok) {
            Ui.toast(this, "Không ghi được tốc độ con trỏ");
            return;
        }
        if (!Settings.canDrawOverlays(this)) {
            Ui.toast(this, "Đã đặt con trỏ +4. Cấp quyền Overlay để bật HUD");
            Ui.openPackageIntent(this, Settings.ACTION_MANAGE_OVERLAY_PERMISSION, getPackageName());
            return;
        }
        startHud();
        Ui.toast(this, "Đã boost nhạy FF VN: con trỏ +4, HUD bật");
        requestBatteryIgnore();
    }

    private void toggleCompetitive() {
        if (CompetitiveMode.isActive(this)) {
            CompetitiveMode.disable(this);
            Ui.toast(this, "Đã tắt chế độ thi đấu — khôi phục cài đặt gốc");
            refreshStatuses();
            return;
        }
        if (!Settings.System.canWrite(this)) {
            Ui.toast(this, "Cấp quyền Ghi cài đặt để bật chế độ thi đấu");
            Ui.openPackageIntent(this, Settings.ACTION_MANAGE_WRITE_SETTINGS, getPackageName());
            return;
        }
        if (!Settings.canDrawOverlays(this)) {
            Ui.toast(this, "Cấp quyền Overlay để bật HUD trong chế độ thi đấu");
            Ui.openPackageIntent(this, Settings.ACTION_MANAGE_OVERLAY_PERMISSION, getPackageName());
            return;
        }
        boolean ok = CompetitiveMode.enable(this);
        if (ok) {
            Ui.toast(this, "Đã bật chế độ thi đấu: con trỏ +4, HUD, DND, màn hình sáng");
            refreshStatuses();
        } else {
            Ui.toast(this, "Không bật được chế độ thi đấu");
        }
    }

    private void requestAddTile() {
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                android.service.quicksettings.TileService.requestAddTileService(
                        new android.content.ComponentName(this, BoostTileService.class),
                        "H4X Boost", R.drawable.ic_stat_hud, getMainExecutor(),
                        new java.util.function.IntConsumer() {
                            @Override public void accept(int result) {
                                Ui.toast(MainActivity.this, result != 0
                                        ? "Đã thêm ô H4X Boost vào thanh thông báo"
                                        : "Hãy kéo thanh thông báo xuống → Sửa → kéo ô H4X Boost ra");
                            }
                        });
                return;
            } catch (Exception ignored) {}
        }
        Ui.toast(this, "Kéo thanh thông báo xuống → nút Sửa (bút chì) → kéo ô H4X Boost ra");
    }

    private void startHud() {
        if (!Settings.canDrawOverlays(this)) {
            Ui.toast(this, "Cần quyền hiển thị trên ứng dụng khác cho HUD");
            Ui.openPackageIntent(this, Settings.ACTION_MANAGE_OVERLAY_PERMISSION, getPackageName());
            return;
        }
        Intent i = new Intent(this, HudService.class);
        if (Build.VERSION.SDK_INT >= 26) startForegroundService(i);
        else startService(i);
    }

    private void requestBatteryIgnore() {
        PowerManager pm = (PowerManager) getSystemService(POWER_SERVICE);
        if (pm != null && pm.isIgnoringBatteryOptimizations(getPackageName())) {
            Ui.toast(this, "Đã tối ưu pin");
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
