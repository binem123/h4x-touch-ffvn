package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.os.Handler;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ScrollView;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.appcompat.widget.SwitchCompat;
import com.nebula.hnx.activity.service.MainForegroundService;
import com.nebula.hnx.adb.server.service.NebulaUserService;
import java.util.ArrayList;
import java.util.Locale;
import java.util.function.IntConsumer;
import org.chromium.net.R;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class ic1 {
    public static final int I = Math.round(20.0f);
    public static final int J = Math.round(200.0f);
    public final TextView A;
    public final SeekBar B;
    public final SeekBar C;
    public final SeekBar D;
    public final RadioButton E;
    public final LinearLayout F;
    public final Handler G = new Handler(Looper.getMainLooper());
    public boolean H = false;
    public final Context a;
    public final WindowManager b;
    public final View c;
    public final zb1 d;
    public final ac1 e;
    public int f;
    public final SwitchCompat g;
    public final LinearLayout h;
    public final LinearLayout i;
    public final TextView j;
    public final TextView k;
    public final TextView l;
    public final TextView m;
    public final ScrollView n;
    public final TextView o;
    public final yb1 p;
    public final xb1 q;
    public final View r;
    public final View s;
    public final View t;
    public float u;
    public float v;
    public float w;
    public float x;
    public final TextView y;
    public final TextView z;

    public ic1(final MainForegroundService mainForegroundService, final String str, final zb1 zb1Var, final ac1 ac1Var, final hc1 hc1Var) {
        this.a = mainForegroundService;
        WindowManager windowManager = (WindowManager) mainForegroundService.getSystemService("window");
        this.b = windowManager;
        this.d = zb1Var;
        this.e = ac1Var;
        this.f = ac1Var.b;
        this.u = ac1Var.g;
        this.v = ac1Var.h;
        this.w = ac1Var.i;
        this.x = ac1Var.j;
        View inflate = LayoutInflater.from(new ContextThemeWrapper(mainForegroundService, R.style.Theme_NebulaX)).inflate(R.layout.overlay_settings_sensitivity, (ViewGroup) null);
        this.c = inflate;
        this.o = (TextView) inflate.findViewById(R.id.label_edit_selected);
        SwitchCompat switchCompat = (SwitchCompat) inflate.findViewById(R.id.switch_sensitivity_global);
        this.g = switchCompat;
        this.h = (LinearLayout) inflate.findViewById(R.id.tabBar);
        TextView textView = (TextView) inflate.findViewById(R.id.tab_left);
        this.j = textView;
        TextView textView2 = (TextView) inflate.findViewById(R.id.tab_all);
        this.k = textView2;
        TextView textView3 = (TextView) inflate.findViewById(R.id.tab_right);
        this.l = textView3;
        TextView textView4 = (TextView) inflate.findViewById(R.id.tab_custom);
        this.m = textView4;
        this.p = new yb1(inflate.findViewById(R.id.phone_preview_container));
        View findViewById = inflate.findViewById(R.id.btn_edit_custom_area);
        this.r = findViewById;
        this.s = inflate.findViewById(R.id.panel_settings);
        this.t = inflate.findViewById(R.id.bg_dismiss);
        this.q = new xb1(inflate.findViewById(R.id.layout_custom_area_editor), new t5(16, this));
        this.n = (ScrollView) inflate.findViewById(R.id.scroll_sliders);
        LinearLayout linearLayout = (LinearLayout) inflate.findViewById(R.id.layout_preview_zone);
        this.i = linearLayout;
        this.y = (TextView) inflate.findViewById(R.id.count_stretch_multiplier_x);
        SeekBar seekBar = (SeekBar) inflate.findViewById(R.id.seek_stretch_multiplier_x);
        this.B = seekBar;
        this.z = (TextView) inflate.findViewById(R.id.count_stretch_multiplier_y);
        SeekBar seekBar2 = (SeekBar) inflate.findViewById(R.id.seek_stretch_multiplier_y);
        this.C = seekBar2;
        this.A = (TextView) inflate.findViewById(R.id.count_touch_acceleration);
        SeekBar seekBar3 = (SeekBar) inflate.findViewById(R.id.seek_touch_acceleration);
        this.D = seekBar3;
        LinearLayout linearLayout2 = (LinearLayout) inflate.findViewById(R.id.btn_min_stretch_x);
        LinearLayout linearLayout3 = (LinearLayout) inflate.findViewById(R.id.btn_plus_stretch_x);
        LinearLayout linearLayout4 = (LinearLayout) inflate.findViewById(R.id.btn_min_stretch_y);
        LinearLayout linearLayout5 = (LinearLayout) inflate.findViewById(R.id.btn_plus_stretch_y);
        LinearLayout linearLayout6 = (LinearLayout) inflate.findViewById(R.id.btn_min_touch_acceleration);
        LinearLayout linearLayout7 = (LinearLayout) inflate.findViewById(R.id.btn_plus_touch_acceleration);
        RadioButton radioButton = (RadioButton) inflate.findViewById(R.id.radio_acceleration);
        this.E = radioButton;
        this.F = (LinearLayout) inflate.findViewById(R.id.layout_seek_acceleration);
        int i = cn0.m;
        int round = Math.round((Math.min(eu.e[i < 0 ? 0 : Math.min(i, 3)], 5.0f) - 0.5f) / 0.01f);
        seekBar.setMax(round);
        seekBar2.setMax(round);
        seekBar3.setMax(J - I);
        switchCompat.setChecked(ac1Var.a);
        k(this.f);
        f();
        a(switchCompat.isChecked() || zb1Var == null);
        final int i2 = 2;
        switchCompat.setOnCheckedChangeListener(new sb0(2, this));
        final int i3 = 6;
        textView.setOnClickListener(new View.OnClickListener(this) { // from class: bc1
            public final /* synthetic */ ic1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i4 = i3;
                ic1 ic1Var = this.b;
                switch (i4) {
                    case 0:
                        ic1Var.f = 1;
                        ic1Var.k(1);
                        ic1Var.f();
                        return;
                    case 1:
                        ic1Var.f = 2;
                        ic1Var.k(2);
                        ic1Var.f();
                        return;
                    case 2:
                        ic1Var.f = 3;
                        ic1Var.k(3);
                        ic1Var.f();
                        return;
                    case 3:
                        ic1Var.c();
                        return;
                    case 4:
                        if (ic1Var.f == 3) {
                            ic1Var.c();
                            return;
                        }
                        return;
                    case 5:
                        if (cn0.m == 0) {
                            ic1Var.H = false;
                            ic1Var.E.setChecked(false);
                            ic1Var.e();
                            return;
                        } else {
                            boolean z = !ic1Var.H;
                            ic1Var.H = z;
                            ic1Var.E.setChecked(z);
                            ic1Var.e();
                            return;
                        }
                    default:
                        ic1Var.f = 0;
                        ic1Var.k(0);
                        ic1Var.f();
                        return;
                }
            }
        });
        final int i4 = 0;
        textView2.setOnClickListener(new View.OnClickListener(this) { // from class: bc1
            public final /* synthetic */ ic1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i4;
                ic1 ic1Var = this.b;
                switch (i42) {
                    case 0:
                        ic1Var.f = 1;
                        ic1Var.k(1);
                        ic1Var.f();
                        return;
                    case 1:
                        ic1Var.f = 2;
                        ic1Var.k(2);
                        ic1Var.f();
                        return;
                    case 2:
                        ic1Var.f = 3;
                        ic1Var.k(3);
                        ic1Var.f();
                        return;
                    case 3:
                        ic1Var.c();
                        return;
                    case 4:
                        if (ic1Var.f == 3) {
                            ic1Var.c();
                            return;
                        }
                        return;
                    case 5:
                        if (cn0.m == 0) {
                            ic1Var.H = false;
                            ic1Var.E.setChecked(false);
                            ic1Var.e();
                            return;
                        } else {
                            boolean z = !ic1Var.H;
                            ic1Var.H = z;
                            ic1Var.E.setChecked(z);
                            ic1Var.e();
                            return;
                        }
                    default:
                        ic1Var.f = 0;
                        ic1Var.k(0);
                        ic1Var.f();
                        return;
                }
            }
        });
        final int i5 = 1;
        textView3.setOnClickListener(new View.OnClickListener(this) { // from class: bc1
            public final /* synthetic */ ic1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i5;
                ic1 ic1Var = this.b;
                switch (i42) {
                    case 0:
                        ic1Var.f = 1;
                        ic1Var.k(1);
                        ic1Var.f();
                        return;
                    case 1:
                        ic1Var.f = 2;
                        ic1Var.k(2);
                        ic1Var.f();
                        return;
                    case 2:
                        ic1Var.f = 3;
                        ic1Var.k(3);
                        ic1Var.f();
                        return;
                    case 3:
                        ic1Var.c();
                        return;
                    case 4:
                        if (ic1Var.f == 3) {
                            ic1Var.c();
                            return;
                        }
                        return;
                    case 5:
                        if (cn0.m == 0) {
                            ic1Var.H = false;
                            ic1Var.E.setChecked(false);
                            ic1Var.e();
                            return;
                        } else {
                            boolean z = !ic1Var.H;
                            ic1Var.H = z;
                            ic1Var.E.setChecked(z);
                            ic1Var.e();
                            return;
                        }
                    default:
                        ic1Var.f = 0;
                        ic1Var.k(0);
                        ic1Var.f();
                        return;
                }
            }
        });
        textView4.setOnClickListener(new View.OnClickListener(this) { // from class: bc1
            public final /* synthetic */ ic1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i2;
                ic1 ic1Var = this.b;
                switch (i42) {
                    case 0:
                        ic1Var.f = 1;
                        ic1Var.k(1);
                        ic1Var.f();
                        return;
                    case 1:
                        ic1Var.f = 2;
                        ic1Var.k(2);
                        ic1Var.f();
                        return;
                    case 2:
                        ic1Var.f = 3;
                        ic1Var.k(3);
                        ic1Var.f();
                        return;
                    case 3:
                        ic1Var.c();
                        return;
                    case 4:
                        if (ic1Var.f == 3) {
                            ic1Var.c();
                            return;
                        }
                        return;
                    case 5:
                        if (cn0.m == 0) {
                            ic1Var.H = false;
                            ic1Var.E.setChecked(false);
                            ic1Var.e();
                            return;
                        } else {
                            boolean z = !ic1Var.H;
                            ic1Var.H = z;
                            ic1Var.E.setChecked(z);
                            ic1Var.e();
                            return;
                        }
                    default:
                        ic1Var.f = 0;
                        ic1Var.k(0);
                        ic1Var.f();
                        return;
                }
            }
        });
        final int i6 = 3;
        findViewById.setOnClickListener(new View.OnClickListener(this) { // from class: bc1
            public final /* synthetic */ ic1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i6;
                ic1 ic1Var = this.b;
                switch (i42) {
                    case 0:
                        ic1Var.f = 1;
                        ic1Var.k(1);
                        ic1Var.f();
                        return;
                    case 1:
                        ic1Var.f = 2;
                        ic1Var.k(2);
                        ic1Var.f();
                        return;
                    case 2:
                        ic1Var.f = 3;
                        ic1Var.k(3);
                        ic1Var.f();
                        return;
                    case 3:
                        ic1Var.c();
                        return;
                    case 4:
                        if (ic1Var.f == 3) {
                            ic1Var.c();
                            return;
                        }
                        return;
                    case 5:
                        if (cn0.m == 0) {
                            ic1Var.H = false;
                            ic1Var.E.setChecked(false);
                            ic1Var.e();
                            return;
                        } else {
                            boolean z = !ic1Var.H;
                            ic1Var.H = z;
                            ic1Var.E.setChecked(z);
                            ic1Var.e();
                            return;
                        }
                    default:
                        ic1Var.f = 0;
                        ic1Var.k(0);
                        ic1Var.f();
                        return;
                }
            }
        });
        final int i7 = 4;
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: bc1
            public final /* synthetic */ ic1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i7;
                ic1 ic1Var = this.b;
                switch (i42) {
                    case 0:
                        ic1Var.f = 1;
                        ic1Var.k(1);
                        ic1Var.f();
                        return;
                    case 1:
                        ic1Var.f = 2;
                        ic1Var.k(2);
                        ic1Var.f();
                        return;
                    case 2:
                        ic1Var.f = 3;
                        ic1Var.k(3);
                        ic1Var.f();
                        return;
                    case 3:
                        ic1Var.c();
                        return;
                    case 4:
                        if (ic1Var.f == 3) {
                            ic1Var.c();
                            return;
                        }
                        return;
                    case 5:
                        if (cn0.m == 0) {
                            ic1Var.H = false;
                            ic1Var.E.setChecked(false);
                            ic1Var.e();
                            return;
                        } else {
                            boolean z = !ic1Var.H;
                            ic1Var.H = z;
                            ic1Var.E.setChecked(z);
                            ic1Var.e();
                            return;
                        }
                    default:
                        ic1Var.f = 0;
                        ic1Var.k(0);
                        ic1Var.f();
                        return;
                }
            }
        });
        final int i8 = 5;
        radioButton.setOnClickListener(new View.OnClickListener(this) { // from class: bc1
            public final /* synthetic */ ic1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i42 = i8;
                ic1 ic1Var = this.b;
                switch (i42) {
                    case 0:
                        ic1Var.f = 1;
                        ic1Var.k(1);
                        ic1Var.f();
                        return;
                    case 1:
                        ic1Var.f = 2;
                        ic1Var.k(2);
                        ic1Var.f();
                        return;
                    case 2:
                        ic1Var.f = 3;
                        ic1Var.k(3);
                        ic1Var.f();
                        return;
                    case 3:
                        ic1Var.c();
                        return;
                    case 4:
                        if (ic1Var.f == 3) {
                            ic1Var.c();
                            return;
                        }
                        return;
                    case 5:
                        if (cn0.m == 0) {
                            ic1Var.H = false;
                            ic1Var.E.setChecked(false);
                            ic1Var.e();
                            return;
                        } else {
                            boolean z = !ic1Var.H;
                            ic1Var.H = z;
                            ic1Var.E.setChecked(z);
                            ic1Var.e();
                            return;
                        }
                    default:
                        ic1Var.f = 0;
                        ic1Var.k(0);
                        ic1Var.f();
                        return;
                }
            }
        });
        final int i9 = 0;
        seekBar3.setOnSeekBarChangeListener(new gc1(this, 0));
        final int i10 = 1;
        seekBar.setOnSeekBarChangeListener(new gc1(this, 1));
        seekBar2.setOnSeekBarChangeListener(new gc1(this, 2));
        h(linearLayout2, new IntConsumer(this) { // from class: cc1
            public final /* synthetic */ ic1 b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntConsumer
            public final void accept(int i11) {
                int i12 = i9;
                ic1 ic1Var = this.b;
                switch (i12) {
                    case 0:
                        ic1.i(ic1Var.B, i11);
                        return;
                    case 1:
                        ic1.i(ic1Var.B, i11);
                        return;
                    case 2:
                        ic1.i(ic1Var.C, i11);
                        return;
                    case 3:
                        ic1.i(ic1Var.C, i11);
                        return;
                    case 4:
                        ic1.i(ic1Var.D, i11);
                        return;
                    default:
                        ic1.i(ic1Var.D, i11);
                        return;
                }
            }
        }, -1);
        h(linearLayout3, new IntConsumer(this) { // from class: cc1
            public final /* synthetic */ ic1 b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntConsumer
            public final void accept(int i11) {
                int i12 = i10;
                ic1 ic1Var = this.b;
                switch (i12) {
                    case 0:
                        ic1.i(ic1Var.B, i11);
                        return;
                    case 1:
                        ic1.i(ic1Var.B, i11);
                        return;
                    case 2:
                        ic1.i(ic1Var.C, i11);
                        return;
                    case 3:
                        ic1.i(ic1Var.C, i11);
                        return;
                    case 4:
                        ic1.i(ic1Var.D, i11);
                        return;
                    default:
                        ic1.i(ic1Var.D, i11);
                        return;
                }
            }
        }, 1);
        h(linearLayout4, new IntConsumer(this) { // from class: cc1
            public final /* synthetic */ ic1 b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntConsumer
            public final void accept(int i11) {
                int i12 = i2;
                ic1 ic1Var = this.b;
                switch (i12) {
                    case 0:
                        ic1.i(ic1Var.B, i11);
                        return;
                    case 1:
                        ic1.i(ic1Var.B, i11);
                        return;
                    case 2:
                        ic1.i(ic1Var.C, i11);
                        return;
                    case 3:
                        ic1.i(ic1Var.C, i11);
                        return;
                    case 4:
                        ic1.i(ic1Var.D, i11);
                        return;
                    default:
                        ic1.i(ic1Var.D, i11);
                        return;
                }
            }
        }, -1);
        final int i11 = 3;
        h(linearLayout5, new IntConsumer(this) { // from class: cc1
            public final /* synthetic */ ic1 b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntConsumer
            public final void accept(int i112) {
                int i12 = i11;
                ic1 ic1Var = this.b;
                switch (i12) {
                    case 0:
                        ic1.i(ic1Var.B, i112);
                        return;
                    case 1:
                        ic1.i(ic1Var.B, i112);
                        return;
                    case 2:
                        ic1.i(ic1Var.C, i112);
                        return;
                    case 3:
                        ic1.i(ic1Var.C, i112);
                        return;
                    case 4:
                        ic1.i(ic1Var.D, i112);
                        return;
                    default:
                        ic1.i(ic1Var.D, i112);
                        return;
                }
            }
        }, 1);
        h(linearLayout6, new IntConsumer(this) { // from class: cc1
            public final /* synthetic */ ic1 b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntConsumer
            public final void accept(int i112) {
                int i12 = i7;
                ic1 ic1Var = this.b;
                switch (i12) {
                    case 0:
                        ic1.i(ic1Var.B, i112);
                        return;
                    case 1:
                        ic1.i(ic1Var.B, i112);
                        return;
                    case 2:
                        ic1.i(ic1Var.C, i112);
                        return;
                    case 3:
                        ic1.i(ic1Var.C, i112);
                        return;
                    case 4:
                        ic1.i(ic1Var.D, i112);
                        return;
                    default:
                        ic1.i(ic1Var.D, i112);
                        return;
                }
            }
        }, -1);
        h(linearLayout7, new IntConsumer(this) { // from class: cc1
            public final /* synthetic */ ic1 b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntConsumer
            public final void accept(int i112) {
                int i12 = i8;
                ic1 ic1Var = this.b;
                switch (i12) {
                    case 0:
                        ic1.i(ic1Var.B, i112);
                        return;
                    case 1:
                        ic1.i(ic1Var.B, i112);
                        return;
                    case 2:
                        ic1.i(ic1Var.C, i112);
                        return;
                    case 3:
                        ic1.i(ic1Var.C, i112);
                        return;
                    case 4:
                        ic1.i(ic1Var.D, i112);
                        return;
                    default:
                        ic1.i(ic1Var.D, i112);
                        return;
                }
            }
        }, 1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 8, -3);
        layoutParams.layoutInDisplayCutoutMode = 1;
        windowManager.addView(inflate, layoutParams);
        inflate.findViewById(R.id.btn_save).setOnClickListener(new View.OnClickListener() { // from class: fc1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ic1 ic1Var = ic1.this;
                SwitchCompat switchCompat2 = ic1Var.g;
                boolean isChecked = switchCompat2.isChecked();
                ac1 ac1Var2 = ac1Var;
                ac1Var2.a = isChecked;
                ac1Var2.b = ic1Var.f;
                ac1Var2.g = ic1Var.u;
                ac1Var2.h = ic1Var.v;
                ac1Var2.i = ic1Var.w;
                ac1Var2.j = ic1Var.x;
                float d = ic1.d(ic1Var.B.getProgress());
                float d2 = ic1.d(ic1Var.C.getProgress());
                float progress = (ic1Var.D.getProgress() + ic1.I) / 10.0f;
                boolean z = ic1Var.H;
                boolean isChecked2 = switchCompat2.isChecked();
                zb1 zb1Var2 = zb1Var;
                String str2 = str;
                if (!isChecked2 && ic1Var.d != null) {
                    if (zb1Var2 != null) {
                        zb1Var2.e = d;
                        zb1Var2.f = d2;
                        zb1Var2.g = progress;
                        zb1Var2.i = z;
                        Context context = ic1Var.a;
                        ArrayList I2 = t12.I(context, str2);
                        int i12 = 0;
                        while (true) {
                            if (i12 < I2.size()) {
                                if (((zb1) I2.get(i12)).a == zb1Var2.a) {
                                    I2.set(i12, zb1Var2);
                                    break;
                                }
                                i12++;
                            } else {
                                I2.add(zb1Var2);
                                break;
                            }
                        }
                        t12.K(context, str2, I2);
                    }
                } else {
                    ac1Var2.c = d;
                    ac1Var2.d = d2;
                    ac1Var2.e = progress;
                    ac1Var2.f = z;
                }
                s42.E(mainForegroundService, str2, ac1Var2);
                NebulaUserService.setGlobalSensitivity(ac1Var2.a, ac1Var2.b, ac1Var2.c, ac1Var2.d, ac1Var2.e, ac1Var2.f, ac1Var2.g, ac1Var2.h, ac1Var2.i, ac1Var2.j);
                ic1Var.b();
                hc1Var.d(zb1Var2, ac1Var2);
            }
        });
        inflate.findViewById(R.id.btn_cancel).setOnClickListener(new xw(i8, this, hc1Var));
    }

    public static float d(int i) {
        return (i * 0.01f) + 0.5f;
    }

    public static void g(TextView textView, boolean z) {
        int i;
        int parseColor;
        if (z) {
            i = R.drawable.bg_tab_selected;
        } else {
            i = R.drawable.bg_tab;
        }
        textView.setBackgroundResource(i);
        if (z) {
            parseColor = -1;
        } else {
            parseColor = Color.parseColor("#888888");
        }
        textView.setTextColor(parseColor);
    }

    public static void i(SeekBar seekBar, int i) {
        seekBar.setProgress(Math.max(0, Math.min(seekBar.getMax(), seekBar.getProgress() + i)));
    }

    public final void a(boolean z) {
        float f;
        float f2;
        float f3;
        boolean z2;
        boolean z3;
        if (z) {
            ac1 ac1Var = this.e;
            f = ac1Var.c;
            f2 = ac1Var.d;
            f3 = ac1Var.e;
            z2 = ac1Var.f;
        } else {
            zb1 zb1Var = this.d;
            if (zb1Var != null) {
                f = zb1Var.e;
                f2 = zb1Var.f;
                f3 = zb1Var.g;
                z2 = zb1Var.i;
            } else {
                return;
            }
        }
        if (z2 && cn0.m != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.H = z3;
        this.E.setChecked(z3);
        e();
        int i = I;
        int max = Math.max(i, Math.min(J, Math.round(f3 * 10.0f)));
        this.D.setProgress(max - i);
        TextView textView = this.A;
        Locale locale = Locale.US;
        textView.setText(String.format(locale, "%.1f", Float.valueOf(max / 10.0f)));
        int max2 = Math.max(0, Math.min(this.B.getMax(), Math.round((f - 0.5f) / 0.01f)));
        this.B.setProgress(max2);
        this.y.setText(String.format(locale, "%.2f", Float.valueOf(d(max2))));
        int max3 = Math.max(0, Math.min(this.C.getMax(), Math.round((f2 - 0.5f) / 0.01f)));
        this.C.setProgress(max3);
        this.z.setText(String.format(locale, "%.2f", Float.valueOf(d(max3))));
    }

    public final void b() {
        this.G.removeCallbacksAndMessages(null);
        try {
            this.b.removeView(this.c);
        } catch (Exception unused) {
        }
    }

    public final void c() {
        this.s.setVisibility(8);
        this.t.setVisibility(8);
        float f = this.u;
        float f2 = this.v;
        float f3 = this.w;
        float f4 = this.x;
        xb1 xb1Var = this.q;
        View view = xb1Var.a;
        xb1Var.f = f;
        xb1Var.g = f2;
        xb1Var.h = f3;
        xb1Var.i = f4;
        View view2 = xb1Var.d;
        if (view2 != null) {
            view2.setAlpha(1.0f);
        }
        View view3 = xb1Var.e;
        if (view3 != null) {
            view3.setAlpha(1.0f);
        }
        view.setVisibility(0);
        view.post(new vb1(0, xb1Var));
    }

    public final void e() {
        int i;
        int i2 = 8;
        if (this.H) {
            i = 0;
        } else {
            i = 8;
        }
        this.F.setVisibility(i);
        if (this.H) {
            i2 = 0;
        }
        this.A.setVisibility(i2);
    }

    public final void f() {
        int i;
        int i2;
        int i3;
        boolean z;
        boolean isChecked = this.g.isChecked();
        int i4 = 8;
        if (isChecked) {
            i = 0;
        } else {
            i = 8;
        }
        this.h.setVisibility(i);
        if (isChecked) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        this.i.setVisibility(i2);
        if (isChecked && this.f == 3) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        this.r.setVisibility(i3);
        zb1 zb1Var = this.d;
        if (!isChecked && zb1Var == null) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            i4 = 0;
        }
        this.n.setVisibility(i4);
        Context context = this.a;
        TextView textView = this.o;
        if (zb1Var != null) {
            textView.setText(context.getString(R.string.konfigurasi_sensi) + zb1Var.a);
            return;
        }
        textView.setText(context.getString(R.string.sensitivity_global));
    }

    public final void h(LinearLayout linearLayout, final IntConsumer intConsumer, final int i) {
        if (linearLayout == null) {
            return;
        }
        final int[] iArr = {0};
        final Runnable[] runnableArr = {new Runnable() { // from class: dc1
            @Override // java.lang.Runnable
            public final void run() {
                int[] iArr2 = iArr;
                int i2 = 1;
                int i3 = iArr2[0] + 1;
                iArr2[0] = i3;
                if (i3 > 10) {
                    i2 = 5;
                }
                intConsumer.accept(i * i2);
                ic1.this.G.postDelayed(runnableArr[0], 80L);
            }
        }};
        linearLayout.setOnTouchListener(new View.OnTouchListener() { // from class: ec1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                Handler handler = ic1.this.G;
                int actionMasked = motionEvent.getActionMasked();
                Runnable[] runnableArr2 = runnableArr;
                if (actionMasked != 0) {
                    if (actionMasked != 1 && actionMasked != 3) {
                        return false;
                    }
                    handler.removeCallbacks(runnableArr2[0]);
                    return true;
                }
                iArr[0] = 0;
                intConsumer.accept(i);
                handler.postDelayed(runnableArr2[0], 400L);
                return true;
            }
        });
    }

    public final void j(int i) {
        yb1 yb1Var = this.p;
        if (i == 0) {
            yb1Var.a(0.0f, 0.0f, 0.5f, 1.0f);
            return;
        }
        if (i == 2) {
            yb1Var.a(0.5f, 0.0f, 1.0f, 1.0f);
        } else if (i == 3) {
            yb1Var.a(this.u, this.v, this.w, this.x);
        } else {
            yb1Var.a(0.0f, 0.0f, 1.0f, 1.0f);
        }
    }

    public final void k(int i) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4 = false;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        g(this.j, z);
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        g(this.k, z2);
        if (i == 2) {
            z3 = true;
        } else {
            z3 = false;
        }
        g(this.l, z3);
        if (i == 3) {
            z4 = true;
        }
        g(this.m, z4);
        j(i);
    }
}
