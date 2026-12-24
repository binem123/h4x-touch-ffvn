package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import org.chromium.net.R;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class sj1 {
    public static final int s = Math.round(1000.0f);
    public static final int t = Math.round(1000.0f);
    public final Handler a = new Handler(Looper.getMainLooper());
    public final Context b;
    public final WindowManager c;
    public final View d;
    public final TextView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final View i;
    public final LinearLayout j;
    public final LinearLayout k;
    public final TextView l;
    public final SeekBar m;
    public final TextView n;
    public final SeekBar o;
    public int p;
    public final int q;
    public final int r;

    public sj1(Context context, jj1 jj1Var, rj1 rj1Var) {
        int min;
        int min2;
        this.b = context;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        this.c = windowManager;
        this.p = jj1Var.d;
        int i = cn0.m;
        float[] fArr = eu.f;
        if (i < 0) {
            min = 0;
        } else {
            min = Math.min(i, 3);
        }
        float f = fArr[min];
        float[] fArr2 = eu.g;
        if (i < 0) {
            min2 = 0;
        } else {
            min2 = Math.min(i, 3);
        }
        float f2 = fArr2[min2];
        int round = Math.round(f * 1.0f);
        this.q = round;
        int round2 = Math.round(f2 * 1.0f);
        this.r = round2;
        View inflate = LayoutInflater.from(context).inflate(R.layout.overlay_settings_target, (ViewGroup) null);
        this.d = inflate;
        TextView textView = (TextView) inflate.findViewById(R.id.tab_tap);
        this.e = textView;
        TextView textView2 = (TextView) inflate.findViewById(R.id.tab_repeat_tap);
        this.f = textView2;
        TextView textView3 = (TextView) inflate.findViewById(R.id.tab_double_tap);
        this.g = textView3;
        TextView textView4 = (TextView) inflate.findViewById(R.id.tab_release_to_tap);
        this.h = textView4;
        this.i = inflate.findViewById(R.id.label_no_config);
        this.j = (LinearLayout) inflate.findViewById(R.id.linearSeekDurationTap);
        this.k = (LinearLayout) inflate.findViewById(R.id.linearSeekIntervalTap);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.btn_min_duration);
        LinearLayout linearLayout2 = (LinearLayout) inflate.findViewById(R.id.btn_plus_duration);
        LinearLayout linearLayout3 = (LinearLayout) inflate.findViewById(R.id.btn_min_interval);
        LinearLayout linearLayout4 = (LinearLayout) inflate.findViewById(R.id.btn_plus_interval);
        TextView textView5 = (TextView) inflate.findViewById(R.id.count_duration);
        this.l = textView5;
        SeekBar seekBar = (SeekBar) inflate.findViewById(R.id.seek_duration);
        this.m = seekBar;
        TextView textView6 = (TextView) inflate.findViewById(R.id.count_interval);
        this.n = textView6;
        SeekBar seekBar2 = (SeekBar) inflate.findViewById(R.id.seek_interval);
        this.o = seekBar2;
        ((TextView) inflate.findViewById(R.id.label_edit_selected)).setText(context.getString(R.string.konfigurasi_target) + jj1Var.a);
        LinearLayout linearLayout5 = (LinearLayout) inflate.findViewById(R.id.btn_save);
        seekBar.setMax(s - round);
        float max = Math.max(f, Math.min(1000.0f, jj1Var.e));
        seekBar.setProgress(Math.round(max * 1.0f) - round);
        textView5.setText(String.format("%.0f ms", Float.valueOf(max)));
        seekBar2.setMax(t - round2);
        float max2 = Math.max(f2, Math.min(1000.0f, jj1Var.f));
        seekBar2.setProgress(Math.round(max2 * 1.0f) - round2);
        textView6.setText(String.format("%.0f ms", Float.valueOf(max2)));
        final int i2 = 0;
        seekBar.setOnSeekBarChangeListener(new qj1(this, 0));
        final int i3 = 1;
        seekBar2.setOnSeekBarChangeListener(new qj1(this, 1));
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: oj1
            public final /* synthetic */ sj1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i2;
                sj1 sj1Var = this.b;
                switch (i4) {
                    case 0:
                        sj1Var.b(0);
                        return;
                    case 1:
                        sj1Var.b(1);
                        return;
                    case 2:
                        sj1Var.b(2);
                        return;
                    default:
                        sj1Var.b(3);
                        return;
                }
            }
        });
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: oj1
            public final /* synthetic */ sj1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                sj1 sj1Var = this.b;
                switch (i4) {
                    case 0:
                        sj1Var.b(0);
                        return;
                    case 1:
                        sj1Var.b(1);
                        return;
                    case 2:
                        sj1Var.b(2);
                        return;
                    default:
                        sj1Var.b(3);
                        return;
                }
            }
        });
        final int i4 = 2;
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: oj1
            public final /* synthetic */ sj1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i4;
                sj1 sj1Var = this.b;
                switch (i42) {
                    case 0:
                        sj1Var.b(0);
                        return;
                    case 1:
                        sj1Var.b(1);
                        return;
                    case 2:
                        sj1Var.b(2);
                        return;
                    default:
                        sj1Var.b(3);
                        return;
                }
            }
        });
        final int i5 = 3;
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: oj1
            public final /* synthetic */ sj1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i5;
                sj1 sj1Var = this.b;
                switch (i42) {
                    case 0:
                        sj1Var.b(0);
                        return;
                    case 1:
                        sj1Var.b(1);
                        return;
                    case 2:
                        sj1Var.b(2);
                        return;
                    default:
                        sj1Var.b(3);
                        return;
                }
            }
        });
        b(this.p);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 8, -3);
        layoutParams.layoutInDisplayCutoutMode = 1;
        windowManager.addView(inflate, layoutParams);
        int round3 = Math.round(1.0f);
        int round4 = Math.round(1.0f);
        d(linearLayout, seekBar, -round3);
        d(linearLayout2, seekBar, round3);
        d(linearLayout3, seekBar2, -round4);
        d(linearLayout4, seekBar2, round4);
        linearLayout5.setOnClickListener(new sa0(3, this, jj1Var, rj1Var));
        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new xw(6, this, rj1Var));
    }

    public final void a() {
        this.a.removeCallbacksAndMessages(null);
        try {
            this.c.removeView(this.d);
        } catch (Exception unused) {
        }
    }

    public final void b(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        this.p = i;
        boolean z4 = true;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        c(this.e, z);
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        c(this.f, z2);
        if (i == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        c(this.g, z3);
        if (i != 3) {
            z4 = false;
        }
        c(this.h, z4);
        View view = this.i;
        LinearLayout linearLayout = this.k;
        LinearLayout linearLayout2 = this.j;
        if (i != 0) {
            if (i != 2) {
                if (i != 3) {
                    view.setVisibility(8);
                    linearLayout2.setVisibility(0);
                    linearLayout.setVisibility(0);
                    return;
                } else {
                    view.setVisibility(8);
                    linearLayout2.setVisibility(0);
                    linearLayout.setVisibility(8);
                    return;
                }
            }
            view.setVisibility(8);
            linearLayout2.setVisibility(0);
            linearLayout.setVisibility(8);
            return;
        }
        view.setVisibility(8);
        linearLayout2.setVisibility(0);
        linearLayout.setVisibility(8);
    }

    public final void c(TextView textView, boolean z) {
        int i;
        int i2;
        if (z) {
            i = R.drawable.bg_tab_selected;
        } else {
            i = R.drawable.bg_tab;
        }
        textView.setBackgroundResource(i);
        if (z) {
            i2 = R.color.anti_flash_white;
        } else {
            i2 = R.color.gray_dark;
        }
        textView.setTextColor(this.b.getColor(i2));
    }

    public final void d(LinearLayout linearLayout, final SeekBar seekBar, final int i) {
        final Runnable[] runnableArr = {new ir(this, seekBar, i, runnableArr, 1)};
        linearLayout.setOnTouchListener(new View.OnTouchListener() { // from class: pj1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                Handler handler = sj1.this.a;
                int action = motionEvent.getAction();
                Runnable[] runnableArr2 = runnableArr;
                if (action != 0) {
                    if (action != 1 && action != 3) {
                        return false;
                    }
                    handler.removeCallbacks(runnableArr2[0]);
                    return true;
                }
                SeekBar seekBar2 = seekBar;
                seekBar2.setProgress(Math.max(0, Math.min(seekBar2.getMax(), seekBar2.getProgress() + i)));
                handler.postDelayed(runnableArr2[0], 400L);
                return true;
            }
        });
    }
}
