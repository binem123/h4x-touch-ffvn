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

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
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
        this.b = context;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        this.c = windowManager;
        this.p = jj1Var.d;
        int i = cn0.m;
        float f = eu.f[i < 0 ? 0 : Math.min(i, 3)];
        float f2 = eu.g[i < 0 ? 0 : Math.min(i, 3)];
        int iRound = Math.round(f * 1.0f);
        this.q = iRound;
        int iRound2 = Math.round(f2 * 1.0f);
        this.r = iRound2;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.overlay_settings_target, (ViewGroup) null);
        this.d = viewInflate;
        TextView textView = (TextView) viewInflate.findViewById(R.id.tab_tap);
        this.e = textView;
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tab_repeat_tap);
        this.f = textView2;
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.tab_double_tap);
        this.g = textView3;
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.tab_release_to_tap);
        this.h = textView4;
        this.i = viewInflate.findViewById(R.id.label_no_config);
        this.j = (LinearLayout) viewInflate.findViewById(R.id.linearSeekDurationTap);
        this.k = (LinearLayout) viewInflate.findViewById(R.id.linearSeekIntervalTap);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.btn_min_duration);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.btn_plus_duration);
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.btn_min_interval);
        LinearLayout linearLayout4 = (LinearLayout) viewInflate.findViewById(R.id.btn_plus_interval);
        TextView textView5 = (TextView) viewInflate.findViewById(R.id.count_duration);
        this.l = textView5;
        SeekBar seekBar = (SeekBar) viewInflate.findViewById(R.id.seek_duration);
        this.m = seekBar;
        TextView textView6 = (TextView) viewInflate.findViewById(R.id.count_interval);
        this.n = textView6;
        SeekBar seekBar2 = (SeekBar) viewInflate.findViewById(R.id.seek_interval);
        this.o = seekBar2;
        ((TextView) viewInflate.findViewById(R.id.label_edit_selected)).setText(context.getString(R.string.konfigurasi_target) + jj1Var.a);
        LinearLayout linearLayout5 = (LinearLayout) viewInflate.findViewById(R.id.btn_save);
        seekBar.setMax(s - iRound);
        float fMax = Math.max(f, Math.min(1000.0f, jj1Var.e));
        seekBar.setProgress(Math.round(fMax * 1.0f) - iRound);
        textView5.setText(String.format("%.0f ms", Float.valueOf(fMax)));
        seekBar2.setMax(t - iRound2);
        float fMax2 = Math.max(f2, Math.min(1000.0f, jj1Var.f));
        seekBar2.setProgress(Math.round(fMax2 * 1.0f) - iRound2);
        textView6.setText(String.format("%.0f ms", Float.valueOf(fMax2)));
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
                        break;
                    case 1:
                        sj1Var.b(1);
                        break;
                    case 2:
                        sj1Var.b(2);
                        break;
                    default:
                        sj1Var.b(3);
                        break;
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
                        break;
                    case 1:
                        sj1Var.b(1);
                        break;
                    case 2:
                        sj1Var.b(2);
                        break;
                    default:
                        sj1Var.b(3);
                        break;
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
                int i5 = i4;
                sj1 sj1Var = this.b;
                switch (i5) {
                    case 0:
                        sj1Var.b(0);
                        break;
                    case 1:
                        sj1Var.b(1);
                        break;
                    case 2:
                        sj1Var.b(2);
                        break;
                    default:
                        sj1Var.b(3);
                        break;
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
                int i6 = i5;
                sj1 sj1Var = this.b;
                switch (i6) {
                    case 0:
                        sj1Var.b(0);
                        break;
                    case 1:
                        sj1Var.b(1);
                        break;
                    case 2:
                        sj1Var.b(2);
                        break;
                    default:
                        sj1Var.b(3);
                        break;
                }
            }
        });
        b(this.p);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 8, -3);
        layoutParams.layoutInDisplayCutoutMode = 1;
        windowManager.addView(viewInflate, layoutParams);
        int iRound3 = Math.round(1.0f);
        int iRound4 = Math.round(1.0f);
        d(linearLayout, seekBar, -iRound3);
        d(linearLayout2, seekBar, iRound3);
        d(linearLayout3, seekBar2, -iRound4);
        d(linearLayout4, seekBar2, iRound4);
        linearLayout5.setOnClickListener(new sa0(3, this, jj1Var, rj1Var));
        viewInflate.findViewById(R.id.btn_cancel).setOnClickListener(new xw(6, this, rj1Var));
    }

    public final void a() {
        this.a.removeCallbacksAndMessages(null);
        try {
            this.c.removeView(this.d);
        } catch (Exception unused) {
        }
    }

    public final void b(int i) {
        this.p = i;
        c(this.e, i == 0);
        c(this.f, i == 1);
        c(this.g, i == 2);
        c(this.h, i == 3);
        View view = this.i;
        LinearLayout linearLayout = this.k;
        LinearLayout linearLayout2 = this.j;
        if (i == 0) {
            view.setVisibility(8);
            linearLayout2.setVisibility(0);
            linearLayout.setVisibility(8);
        } else if (i == 2) {
            view.setVisibility(8);
            linearLayout2.setVisibility(0);
            linearLayout.setVisibility(8);
        } else if (i != 3) {
            view.setVisibility(8);
            linearLayout2.setVisibility(0);
            linearLayout.setVisibility(0);
        } else {
            view.setVisibility(8);
            linearLayout2.setVisibility(0);
            linearLayout.setVisibility(8);
        }
    }

    public final void c(TextView textView, boolean z) {
        textView.setBackgroundResource(z ? R.drawable.bg_tab_selected : R.drawable.bg_tab);
        textView.setTextColor(this.b.getColor(z ? R.color.anti_flash_white : R.color.gray_dark));
    }

    public final void d(LinearLayout linearLayout, final SeekBar seekBar, final int i) {
        final Runnable[] runnableArr = new Runnable[1];
        runnableArr[0] = new ir(this, seekBar, i, runnableArr, 1);
        linearLayout.setOnTouchListener(new View.OnTouchListener() { // from class: pj1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                Handler handler = this.a.a;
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
