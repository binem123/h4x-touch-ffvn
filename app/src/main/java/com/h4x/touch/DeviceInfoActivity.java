package com.h4x.touch;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.BatteryManager;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

import java.util.LinkedHashSet;
import java.util.Set;

public class DeviceInfoActivity extends Activity {
    private TextView infoView;
    private String report = "";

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

        content.addView(Ui.title(this, "Thông tin thiết bị"));
        TextView sub = Ui.subtitle(this, "Thiết bị, màn hình, RAM, pin, con trỏ, mạng");
        sub.setPadding(0, Ui.dp(this, 4), 0, Ui.dp(this, 12));
        content.addView(sub);

        LinearLayout card = Ui.card(this, content);
        infoView = Ui.text(this, "", 13, Ui.TEXT, false);
        infoView.setTypeface(android.graphics.Typeface.MONOSPACE);
        infoView.setTextIsSelectable(true);
        infoView.setLineSpacing(Ui.dp(this, 3), 1f);
        card.addView(infoView);
        Ui.addButton(this, card, "Làm mới", true, v -> buildInfo());
        Ui.addButton(this, card, "Sao chép báo cáo", false,
                v -> Ui.copy(this, "báo cáo thiết bị", report));

        setContentView(scroll);
        buildInfo();
    }

    @Override
    protected void onResume() {
        super.onResume();
        buildInfo();
    }

    private void buildInfo() {
        StringBuilder s = new StringBuilder();
        s.append("Thiết bị: ").append(Build.MANUFACTURER).append(" ").append(Build.MODEL).append("\n");
        s.append("Android: ").append(Build.VERSION.RELEASE)
                .append(" (SDK ").append(Build.VERSION.SDK_INT).append(")\n");

        DisplayMetrics dm = getResources().getDisplayMetrics();
        s.append("Màn hình: ").append(dm.widthPixels).append("x").append(dm.heightPixels)
                .append(" @ ").append(dm.densityDpi).append(" dpi\n");
        try {
            Display display = getWindowManager().getDefaultDisplay();
            Display.Mode mode = display.getMode();
            s.append("Mode hiện tại: ").append(mode.getPhysicalWidth()).append("x")
                    .append(mode.getPhysicalHeight()).append(" @ ")
                    .append(String.format("%.1f", mode.getRefreshRate())).append(" Hz\n");
            Display.Mode[] modes = display.getSupportedModes();
            if (modes != null) {
                Set<String> rates = new LinkedHashSet<>();
                for (Display.Mode m : modes) {
                    rates.add(String.format("%.1f", m.getRefreshRate()));
                }
                s.append("Refresh hỗ trợ: ").append(String.join(", ", rates)).append(" Hz\n");
            }
        } catch (Exception e) {
            s.append("Mode màn hình: --\n");
        }

        try {
            ActivityManager am = (ActivityManager) getSystemService(Context.ACTIVITY_SERVICE);
            if (am != null) {
                ActivityManager.MemoryInfo mi = new ActivityManager.MemoryInfo();
                am.getMemoryInfo(mi);
                s.append("RAM trống: ").append(mi.availMem / 1048576L).append(" MB");
                if (Build.VERSION.SDK_INT >= 16 && mi.totalMem > 0) {
                    s.append(" / ").append(mi.totalMem / 1048576L).append(" MB");
                }
                s.append("\n");
            }
        } catch (Exception e) {
            s.append("RAM: --\n");
        }

        s.append("CPU: ").append(Runtime.getRuntime().availableProcessors()).append(" lõi\n");
        s.append("Con trỏ: ").append(Ui.getPointerSpeed(this)).append("\n");

        try {
            Intent battery = registerReceiver(null, new IntentFilter(Intent.ACTION_BATTERY_CHANGED));
            int tenths = battery == null ? Integer.MIN_VALUE
                    : battery.getIntExtra(BatteryManager.EXTRA_TEMPERATURE, Integer.MIN_VALUE);
            s.append("Nhiệt độ pin: ");
            if (tenths == Integer.MIN_VALUE) s.append("--");
            else s.append(String.format("%.1f°C", tenths / 10f));
            s.append("\n");
        } catch (Exception e) {
            s.append("Nhiệt độ pin: --\n");
        }

        s.append("Mạng: ").append(networkType()).append("\n");
        s.append("Gói app: ").append(getPackageName()).append("\n");
        s.append("Game: com.garena.ffvn (primary) · com.dts.freefirevn (legacy)");

        report = s.toString();
        infoView.setText(report);
    }

    private String networkType() {
        try {
            ConnectivityManager cm = (ConnectivityManager) getSystemService(CONNECTIVITY_SERVICE);
            if (cm == null) return "--";
            Network active = cm.getActiveNetwork();
            if (active == null) return "Không có mạng";
            NetworkCapabilities nc = cm.getNetworkCapabilities(active);
            if (nc == null) return "Không rõ";
            if (nc.hasTransport(NetworkCapabilities.TRANSPORT_WIFI)) return "Wi-Fi";
            if (nc.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)) return "Ethernet";
            if (nc.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR)) return "Di động";
            return "Khác";
        } catch (Exception e) {
            return "--";
        }
    }
}
