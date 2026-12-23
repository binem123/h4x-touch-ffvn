package com.h4x.touch;

import android.app.Activity;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.provider.Settings;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

public final class Ui {
    public static final int BG = 0xFF06080C;
    public static final int CARD = 0xFF111827;
    public static final int CARD2 = 0xFF0F172A;
    public static final int CYAN = 0xFF00E5FF;
    public static final int ORANGE = 0xFFFF6B00;
    public static final int TEXT = 0xFFF8FAFC;
    public static final int DIM = 0xFF94A3B8;
    public static final int STROKE = 0xFF1F2937;
    public static final int GREEN = 0xFF22C55E;
    public static final int RED = 0xFFEF4444;

    private Ui() {}

    public static int dp(Context c, float v) {
        return Math.round(v * c.getResources().getDisplayMetrics().density);
    }

    public static GradientDrawable rounded(Context c, int fill, float radiusDp, int stroke) {
        GradientDrawable g = new GradientDrawable();
        g.setColor(fill);
        g.setCornerRadius(dp(c, radiusDp));
        if (stroke != 0) g.setStroke(dp(c, 1.2f), stroke);
        return g;
    }

    public static ScrollView scrollScreen(Context c) {
        ScrollView sv = new ScrollView(c);
        sv.setFillViewport(true);
        sv.setBackgroundColor(BG);
        return sv;
    }

    public static LinearLayout content(Context c, ScrollView sv) {
        LinearLayout ll = new LinearLayout(c);
        ll.setOrientation(LinearLayout.VERTICAL);
        ll.setPadding(dp(c, 18), dp(c, 20), dp(c, 18), dp(c, 32));
        sv.addView(ll, new ScrollView.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return ll;
    }

    public static TextView text(Context c, String s, float sp, int color, boolean bold) {
        TextView tv = new TextView(c);
        tv.setText(s);
        tv.setTextSize(sp);
        tv.setTextColor(color);
        tv.setLineSpacing(dp(c, 2), 1f);
        if (bold) tv.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        return tv;
    }

    public static TextView title(Context c, String s) {
        TextView tv = text(c, s, 25, TEXT, true);
        tv.setLetterSpacing(0.02f);
        return tv;
    }

    public static TextView subtitle(Context c, String s) {
        return text(c, s, 13, DIM, false);
    }

    public static TextView hint(Context c, String s) {
        return text(c, s, 12, DIM, false);
    }

    public static LinearLayout card(Context c, LinearLayout parent) {
        LinearLayout card = new LinearLayout(c);
        card.setOrientation(LinearLayout.VERTICAL);
        card.setPadding(dp(c, 16), dp(c, 15), dp(c, 16), dp(c, 15));
        card.setBackground(rounded(c, CARD, 18, STROKE));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, 0, 0, dp(c, 13));
        parent.addView(card, lp);
        return card;
    }

    public static LinearLayout row(Context c) {
        LinearLayout row = new LinearLayout(c);
        row.setOrientation(LinearLayout.HORIZONTAL);
        return row;
    }

    public static TextView statusChip(Context c, String label, boolean on) {
        TextView tv = new TextView(c);
        tv.setText((on ? "● " : "○ ") + label + (on ? " OK" : ""));
        tv.setTextSize(12);
        tv.setTextColor(on ? GREEN : RED);
        tv.setGravity(Gravity.CENTER_VERTICAL);
        tv.setPadding(dp(c, 10), dp(c, 7), dp(c, 10), dp(c, 7));
        tv.setBackground(rounded(c, CARD2, 12, STROKE));
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f);
        lp.setMargins(dp(c, 3), dp(c, 3), dp(c, 3), dp(c, 3));
        tv.setLayoutParams(lp);
        return tv;
    }

    public static Button button(Context c, String label, boolean primary, View.OnClickListener click) {
        Button b = new Button(c);
        b.setText(label);
        b.setAllCaps(false);
        b.setTextSize(15);
        b.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        b.setTextColor(primary ? BG : CYAN);
        b.setBackground(rounded(c, primary ? CYAN : CARD2, 14, primary ? 0 : CYAN));
        b.setGravity(Gravity.CENTER);
        b.setPadding(dp(c, 14), dp(c, 10), dp(c, 14), dp(c, 10));
        b.setMinHeight(dp(c, 50));
        b.setOnClickListener(click);
        return b;
    }

    public static Button addButton(Context c, LinearLayout parent, String label, boolean primary,
                                   View.OnClickListener click) {
        Button b = button(c, label, primary, click);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMargins(0, dp(c, 5), 0, dp(c, 2));
        parent.addView(b, lp);
        return b;
    }

    public static void toast(Context c, String s) {
        Toast.makeText(c, s, Toast.LENGTH_SHORT).show();
    }

    public static void copy(Context c, String label, String value) {
        ClipboardManager cm = (ClipboardManager) c.getSystemService(Context.CLIPBOARD_SERVICE);
        if (cm != null) {
            cm.setPrimaryClip(ClipData.newPlainText(label, value));
            toast(c, "Đã sao chép " + label);
        }
    }

    public static void openIntent(Activity a, String action) {
        try {
            a.startActivity(new Intent(action));
        } catch (Exception e) {
            toast(a, "Không mở được cài đặt này");
        }
    }

    public static void openPackageIntent(Activity a, String action, String pkg) {
        try {
            Intent i = new Intent(action, Uri.parse("package:" + pkg));
            a.startActivity(i);
        } catch (Exception e) {
            toast(a, "Không mở được cài đặt này");
        }
    }

    public static int getPointerSpeed(Context c) {
        try {
            return Settings.System.getInt(c.getContentResolver(), Settings.System.POINTER_SPEED, 0);
        } catch (Exception e) {
            return 0;
        }
    }

    public static boolean setPointerSpeed(Context c, int value) {
        try {
            int v = Math.max(-7, Math.min(7, value));
            return Settings.System.putInt(c.getContentResolver(), Settings.System.POINTER_SPEED, v);
        } catch (Exception e) {
            return false;
        }
    }

    public static boolean openFreeFireVN(Activity a) {
        String[] packages = {"com.garena.ffvn", "com.dts.freefirevn"};
        for (String pkg : packages) {
            Intent i = a.getPackageManager().getLaunchIntentForPackage(pkg);
            if (i != null) {
                try {
                    a.startActivity(i);
                    return true;
                } catch (Exception ignored) {}
            }
        }
        toast(a, "Chưa cài Free Fire VN");
        return false;
    }

    public static String buildTopBarCorrection() {
        return "";
    }
}
