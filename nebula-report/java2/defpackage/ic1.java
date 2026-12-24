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

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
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
        View viewInflate = LayoutInflater.from(new ContextThemeWrapper(mainForegroundService, R.style.Theme_NebulaX)).inflate(R.layout.overlay_settings_sensitivity, (ViewGroup) null);
        this.c = viewInflate;
        this.o = (TextView) viewInflate.findViewById(R.id.label_edit_selected);
        SwitchCompat switchCompat = (SwitchCompat) viewInflate.findViewById(R.id.switch_sensitivity_global);
        this.g = switchCompat;
        this.h = (LinearLayout) viewInflate.findViewById(R.id.tabBar);
        TextView textView = (TextView) viewInflate.findViewById(R.id.tab_left);
        this.j = textView;
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.tab_all);
        this.k = textView2;
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.tab_right);
        this.l = textView3;
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.tab_custom);
        this.m = textView4;
        this.p = new yb1(viewInflate.findViewById(R.id.phone_preview_container));
        View viewFindViewById = viewInflate.findViewById(R.id.btn_edit_custom_area);
        this.r = viewFindViewById;
        this.s = viewInflate.findViewById(R.id.panel_settings);
        this.t = viewInflate.findViewById(R.id.bg_dismiss);
        this.q = new xb1(viewInflate.findViewById(R.id.layout_custom_area_editor), new t5(16, this));
        this.n = (ScrollView) viewInflate.findViewById(R.id.scroll_sliders);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.layout_preview_zone);
        this.i = linearLayout;
        this.y = (TextView) viewInflate.findViewById(R.id.count_stretch_multiplier_x);
        SeekBar seekBar = (SeekBar) viewInflate.findViewById(R.id.seek_stretch_multiplier_x);
        this.B = seekBar;
        this.z = (TextView) viewInflate.findViewById(R.id.count_stretch_multiplier_y);
        SeekBar seekBar2 = (SeekBar) viewInflate.findViewById(R.id.seek_stretch_multiplier_y);
        this.C = seekBar2;
        this.A = (TextView) viewInflate.findViewById(R.id.count_touch_acceleration);
        SeekBar seekBar3 = (SeekBar) viewInflate.findViewById(R.id.seek_touch_acceleration);
        this.D = seekBar3;
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.btn_min_stretch_x);
        LinearLayout linearLayout3 = (LinearLayout) viewInflate.findViewById(R.id.btn_plus_stretch_x);
        LinearLayout linearLayout4 = (LinearLayout) viewInflate.findViewById(R.id.btn_min_stretch_y);
        LinearLayout linearLayout5 = (LinearLayout) viewInflate.findViewById(R.id.btn_plus_stretch_y);
        LinearLayout linearLayout6 = (LinearLayout) viewInflate.findViewById(R.id.btn_min_touch_acceleration);
        LinearLayout linearLayout7 = (LinearLayout) viewInflate.findViewById(R.id.btn_plus_touch_acceleration);
        RadioButton radioButton = (RadioButton) viewInflate.findViewById(R.id.radio_acceleration);
        this.E = radioButton;
        this.F = (LinearLayout) viewInflate.findViewById(R.id.layout_seek_acceleration);
        int i = cn0.m;
        int iRound = Math.round((Math.min(eu.e[i < 0 ? 0 : Math.min(i, 3)], 5.0f) - 0.5f) / 0.01f);
        seekBar.setMax(iRound);
        seekBar2.setMax(iRound);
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
                        break;
                    case 1:
                        ic1Var.f = 2;
                        ic1Var.k(2);
                        ic1Var.f();
                        break;
                    case 2:
                        ic1Var.f = 3;
                        ic1Var.k(3);
                        ic1Var.f();
                        break;
                    case 3:
                        ic1Var.c();
                        break;
                    case 4:
                        if (ic1Var.f == 3) {
                            ic1Var.c();
                        }
                        break;
                    case 5:
                        if (cn0.m != 0) {
                            boolean z = !ic1Var.H;
                            ic1Var.H = z;
                            ic1Var.E.setChecked(z);
                            ic1Var.e();
                        } else {
                            ic1Var.H = false;
                            ic1Var.E.setChecked(false);
                            ic1Var.e();
                        }
                        break;
                    default:
                        ic1Var.f = 0;
                        ic1Var.k(0);
                        ic1Var.f();
                        break;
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
                int i5 = i4;
                ic1 ic1Var = this.b;
                switch (i5) {
                    case 0:
                        ic1Var.f = 1;
                        ic1Var.k(1);
                        ic1Var.f();
                        break;
                    case 1:
                        ic1Var.f = 2;
                        ic1Var.k(2);
                        ic1Var.f();
                        break;
                    case 2:
                        ic1Var.f = 3;
                        ic1Var.k(3);
                        ic1Var.f();
                        break;
                    case 3:
                        ic1Var.c();
                        break;
                    case 4:
                        if (ic1Var.f == 3) {
                            ic1Var.c();
                        }
                        break;
                    case 5:
                        if (cn0.m != 0) {
                            boolean z = !ic1Var.H;
                            ic1Var.H = z;
                            ic1Var.E.setChecked(z);
                            ic1Var.e();
                        } else {
                            ic1Var.H = false;
                            ic1Var.E.setChecked(false);
                            ic1Var.e();
                        }
                        break;
                    default:
                        ic1Var.f = 0;
                        ic1Var.k(0);
                        ic1Var.f();
                        break;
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
                int i6 = i5;
                ic1 ic1Var = this.b;
                switch (i6) {
                    case 0:
                        ic1Var.f = 1;
                        ic1Var.k(1);
                        ic1Var.f();
                        break;
                    case 1:
                        ic1Var.f = 2;
                        ic1Var.k(2);
                        ic1Var.f();
                        break;
                    case 2:
                        ic1Var.f = 3;
                        ic1Var.k(3);
                        ic1Var.f();
                        break;
                    case 3:
                        ic1Var.c();
                        break;
                    case 4:
                        if (ic1Var.f == 3) {
                            ic1Var.c();
                        }
                        break;
                    case 5:
                        if (cn0.m != 0) {
                            boolean z = !ic1Var.H;
                            ic1Var.H = z;
                            ic1Var.E.setChecked(z);
                            ic1Var.e();
                        } else {
                            ic1Var.H = false;
                            ic1Var.E.setChecked(false);
                            ic1Var.e();
                        }
                        break;
                    default:
                        ic1Var.f = 0;
                        ic1Var.k(0);
                        ic1Var.f();
                        break;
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
                int i6 = i2;
                ic1 ic1Var = this.b;
                switch (i6) {
                    case 0:
                        ic1Var.f = 1;
                        ic1Var.k(1);
                        ic1Var.f();
                        break;
                    case 1:
                        ic1Var.f = 2;
                        ic1Var.k(2);
                        ic1Var.f();
                        break;
                    case 2:
                        ic1Var.f = 3;
                        ic1Var.k(3);
                        ic1Var.f();
                        break;
                    case 3:
                        ic1Var.c();
                        break;
                    case 4:
                        if (ic1Var.f == 3) {
                            ic1Var.c();
                        }
                        break;
                    case 5:
                        if (cn0.m != 0) {
                            boolean z = !ic1Var.H;
                            ic1Var.H = z;
                            ic1Var.E.setChecked(z);
                            ic1Var.e();
                        } else {
                            ic1Var.H = false;
                            ic1Var.E.setChecked(false);
                            ic1Var.e();
                        }
                        break;
                    default:
                        ic1Var.f = 0;
                        ic1Var.k(0);
                        ic1Var.f();
                        break;
                }
            }
        });
        final int i6 = 3;
        viewFindViewById.setOnClickListener(new View.OnClickListener(this) { // from class: bc1
            public final /* synthetic */ ic1 b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                int i7 = i6;
                ic1 ic1Var = this.b;
                switch (i7) {
                    case 0:
                        ic1Var.f = 1;
                        ic1Var.k(1);
                        ic1Var.f();
                        break;
                    case 1:
                        ic1Var.f = 2;
                        ic1Var.k(2);
                        ic1Var.f();
                        break;
                    case 2:
                        ic1Var.f = 3;
                        ic1Var.k(3);
                        ic1Var.f();
                        break;
                    case 3:
                        ic1Var.c();
                        break;
                    case 4:
                        if (ic1Var.f == 3) {
                            ic1Var.c();
                        }
                        break;
                    case 5:
                        if (cn0.m != 0) {
                            boolean z = !ic1Var.H;
                            ic1Var.H = z;
                            ic1Var.E.setChecked(z);
                            ic1Var.e();
                        } else {
                            ic1Var.H = false;
                            ic1Var.E.setChecked(false);
                            ic1Var.e();
                        }
                        break;
                    default:
                        ic1Var.f = 0;
                        ic1Var.k(0);
                        ic1Var.f();
                        break;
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
                int i8 = i7;
                ic1 ic1Var = this.b;
                switch (i8) {
                    case 0:
                        ic1Var.f = 1;
                        ic1Var.k(1);
                        ic1Var.f();
                        break;
                    case 1:
                        ic1Var.f = 2;
                        ic1Var.k(2);
                        ic1Var.f();
                        break;
                    case 2:
                        ic1Var.f = 3;
                        ic1Var.k(3);
                        ic1Var.f();
                        break;
                    case 3:
                        ic1Var.c();
                        break;
                    case 4:
                        if (ic1Var.f == 3) {
                            ic1Var.c();
                        }
                        break;
                    case 5:
                        if (cn0.m != 0) {
                            boolean z = !ic1Var.H;
                            ic1Var.H = z;
                            ic1Var.E.setChecked(z);
                            ic1Var.e();
                        } else {
                            ic1Var.H = false;
                            ic1Var.E.setChecked(false);
                            ic1Var.e();
                        }
                        break;
                    default:
                        ic1Var.f = 0;
                        ic1Var.k(0);
                        ic1Var.f();
                        break;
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
                int i9 = i8;
                ic1 ic1Var = this.b;
                switch (i9) {
                    case 0:
                        ic1Var.f = 1;
                        ic1Var.k(1);
                        ic1Var.f();
                        break;
                    case 1:
                        ic1Var.f = 2;
                        ic1Var.k(2);
                        ic1Var.f();
                        break;
                    case 2:
                        ic1Var.f = 3;
                        ic1Var.k(3);
                        ic1Var.f();
                        break;
                    case 3:
                        ic1Var.c();
                        break;
                    case 4:
                        if (ic1Var.f == 3) {
                            ic1Var.c();
                        }
                        break;
                    case 5:
                        if (cn0.m != 0) {
                            boolean z = !ic1Var.H;
                            ic1Var.H = z;
                            ic1Var.E.setChecked(z);
                            ic1Var.e();
                        } else {
                            ic1Var.H = false;
                            ic1Var.E.setChecked(false);
                            ic1Var.e();
                        }
                        break;
                    default:
                        ic1Var.f = 0;
                        ic1Var.k(0);
                        ic1Var.f();
                        break;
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
                        break;
                    case 1:
                        ic1.i(ic1Var.B, i11);
                        break;
                    case 2:
                        ic1.i(ic1Var.C, i11);
                        break;
                    case 3:
                        ic1.i(ic1Var.C, i11);
                        break;
                    case 4:
                        ic1.i(ic1Var.D, i11);
                        break;
                    default:
                        ic1.i(ic1Var.D, i11);
                        break;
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
                        break;
                    case 1:
                        ic1.i(ic1Var.B, i11);
                        break;
                    case 2:
                        ic1.i(ic1Var.C, i11);
                        break;
                    case 3:
                        ic1.i(ic1Var.C, i11);
                        break;
                    case 4:
                        ic1.i(ic1Var.D, i11);
                        break;
                    default:
                        ic1.i(ic1Var.D, i11);
                        break;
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
                        break;
                    case 1:
                        ic1.i(ic1Var.B, i11);
                        break;
                    case 2:
                        ic1.i(ic1Var.C, i11);
                        break;
                    case 3:
                        ic1.i(ic1Var.C, i11);
                        break;
                    case 4:
                        ic1.i(ic1Var.D, i11);
                        break;
                    default:
                        ic1.i(ic1Var.D, i11);
                        break;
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
            public final void accept(int i12) {
                int i13 = i11;
                ic1 ic1Var = this.b;
                switch (i13) {
                    case 0:
                        ic1.i(ic1Var.B, i12);
                        break;
                    case 1:
                        ic1.i(ic1Var.B, i12);
                        break;
                    case 2:
                        ic1.i(ic1Var.C, i12);
                        break;
                    case 3:
                        ic1.i(ic1Var.C, i12);
                        break;
                    case 4:
                        ic1.i(ic1Var.D, i12);
                        break;
                    default:
                        ic1.i(ic1Var.D, i12);
                        break;
                }
            }
        }, 1);
        h(linearLayout6, new IntConsumer(this) { // from class: cc1
            public final /* synthetic */ ic1 b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntConsumer
            public final void accept(int i12) {
                int i13 = i7;
                ic1 ic1Var = this.b;
                switch (i13) {
                    case 0:
                        ic1.i(ic1Var.B, i12);
                        break;
                    case 1:
                        ic1.i(ic1Var.B, i12);
                        break;
                    case 2:
                        ic1.i(ic1Var.C, i12);
                        break;
                    case 3:
                        ic1.i(ic1Var.C, i12);
                        break;
                    case 4:
                        ic1.i(ic1Var.D, i12);
                        break;
                    default:
                        ic1.i(ic1Var.D, i12);
                        break;
                }
            }
        }, -1);
        h(linearLayout7, new IntConsumer(this) { // from class: cc1
            public final /* synthetic */ ic1 b;

            {
                this.b = this;
            }

            @Override // java.util.function.IntConsumer
            public final void accept(int i12) {
                int i13 = i8;
                ic1 ic1Var = this.b;
                switch (i13) {
                    case 0:
                        ic1.i(ic1Var.B, i12);
                        break;
                    case 1:
                        ic1.i(ic1Var.B, i12);
                        break;
                    case 2:
                        ic1.i(ic1Var.C, i12);
                        break;
                    case 3:
                        ic1.i(ic1Var.C, i12);
                        break;
                    case 4:
                        ic1.i(ic1Var.D, i12);
                        break;
                    default:
                        ic1.i(ic1Var.D, i12);
                        break;
                }
            }
        }, 1);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 8, -3);
        layoutParams.layoutInDisplayCutoutMode = 1;
        windowManager.addView(viewInflate, layoutParams);
        viewInflate.findViewById(R.id.btn_save).setOnClickListener(new View.OnClickListener() { // from class: fc1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ic1 ic1Var = this.a;
                SwitchCompat switchCompat2 = ic1Var.g;
                boolean zIsChecked = switchCompat2.isChecked();
                ac1 ac1Var2 = ac1Var;
                ac1Var2.a = zIsChecked;
                ac1Var2.b = ic1Var.f;
                ac1Var2.g = ic1Var.u;
                ac1Var2.h = ic1Var.v;
                ac1Var2.i = ic1Var.w;
                ac1Var2.j = ic1Var.x;
                float fD = ic1.d(ic1Var.B.getProgress());
                float fD2 = ic1.d(ic1Var.C.getProgress());
                float progress = (ic1Var.D.getProgress() + ic1.I) / 10.0f;
                boolean z = ic1Var.H;
                boolean zIsChecked2 = switchCompat2.isChecked();
                zb1 zb1Var2 = zb1Var;
                String str2 = str;
                if (zIsChecked2 || ic1Var.d == null) {
                    ac1Var2.c = fD;
                    ac1Var2.d = fD2;
                    ac1Var2.e = progress;
                    ac1Var2.f = z;
                } else if (zb1Var2 != null) {
                    zb1Var2.e = fD;
                    zb1Var2.f = fD2;
                    zb1Var2.g = progress;
                    zb1Var2.i = z;
                    Context context = ic1Var.a;
                    ArrayList arrayListI = t12.I(context, str2);
                    int i12 = 0;
                    while (true) {
                        if (i12 >= arrayListI.size()) {
                            arrayListI.add(zb1Var2);
                            break;
                        } else {
                            if (((zb1) arrayListI.get(i12)).a == zb1Var2.a) {
                                arrayListI.set(i12, zb1Var2);
                                break;
                            }
                            i12++;
                        }
                    }
                    t12.K(context, str2, arrayListI);
                }
                s42.E(mainForegroundService, str2, ac1Var2);
                NebulaUserService.setGlobalSensitivity(ac1Var2.a, ac1Var2.b, ac1Var2.c, ac1Var2.d, ac1Var2.e, ac1Var2.f, ac1Var2.g, ac1Var2.h, ac1Var2.i, ac1Var2.j);
                ic1Var.b();
                hc1Var.d(zb1Var2, ac1Var2);
            }
        });
        viewInflate.findViewById(R.id.btn_cancel).setOnClickListener(new xw(i8, this, hc1Var));
    }

    public static float d(int i) {
        return (i * 0.01f) + 0.5f;
    }

    public static void g(TextView textView, boolean z) {
        textView.setBackgroundResource(z ? R.drawable.bg_tab_selected : R.drawable.bg_tab);
        textView.setTextColor(z ? -1 : Color.parseColor("#888888"));
    }

    public static void i(SeekBar seekBar, int i) {
        seekBar.setProgress(Math.max(0, Math.min(seekBar.getMax(), seekBar.getProgress() + i)));
    }

    public final void a(boolean z) {
        float f;
        float f2;
        float f3;
        boolean z2;
        if (z) {
            ac1 ac1Var = this.e;
            f = ac1Var.c;
            f2 = ac1Var.d;
            f3 = ac1Var.e;
            z2 = ac1Var.f;
        } else {
            zb1 zb1Var = this.d;
            if (zb1Var == null) {
                return;
            }
            f = zb1Var.e;
            f2 = zb1Var.f;
            f3 = zb1Var.g;
            z2 = zb1Var.i;
        }
        boolean z3 = z2 && cn0.m != 0;
        this.H = z3;
        this.E.setChecked(z3);
        e();
        int i = I;
        int iMax = Math.max(i, Math.min(J, Math.round(f3 * 10.0f)));
        this.D.setProgress(iMax - i);
        TextView textView = this.A;
        Locale locale = Locale.US;
        textView.setText(String.format(locale, "%.1f", Float.valueOf(iMax / 10.0f)));
        int iMax2 = Math.max(0, Math.min(this.B.getMax(), Math.round((f - 0.5f) / 0.01f)));
        this.B.setProgress(iMax2);
        this.y.setText(String.format(locale, "%.2f", Float.valueOf(d(iMax2))));
        int iMax3 = Math.max(0, Math.min(this.C.getMax(), Math.round((f2 - 0.5f) / 0.01f)));
        this.C.setProgress(iMax3);
        this.z.setText(String.format(locale, "%.2f", Float.valueOf(d(iMax3))));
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
        this.F.setVisibility(this.H ? 0 : 8);
        this.A.setVisibility(this.H ? 0 : 8);
    }

    public final void f() {
        boolean zIsChecked = this.g.isChecked();
        this.h.setVisibility(zIsChecked ? 0 : 8);
        this.i.setVisibility(zIsChecked ? 0 : 8);
        this.r.setVisibility((zIsChecked && this.f == 3) ? 0 : 8);
        zb1 zb1Var = this.d;
        this.n.setVisibility(zIsChecked || zb1Var != null ? 0 : 8);
        Context context = this.a;
        TextView textView = this.o;
        if (zb1Var == null) {
            textView.setText(context.getString(R.string.sensitivity_global));
            return;
        }
        textView.setText(context.getString(R.string.konfigurasi_sensi) + zb1Var.a);
    }

    public final void h(LinearLayout linearLayout, final IntConsumer intConsumer, final int i) {
        if (linearLayout == null) {
            return;
        }
        final int[] iArr = {0};
        final Runnable[] runnableArr = new Runnable[1];
        runnableArr[0] = new Runnable() { // from class: dc1
            @Override // java.lang.Runnable
            public final void run() {
                int[] iArr2 = iArr;
                int i2 = iArr2[0] + 1;
                iArr2[0] = i2;
                intConsumer.accept(i * (i2 > 10 ? 5 : 1));
                this.a.G.postDelayed(runnableArr[0], 80L);
            }
        };
        linearLayout.setOnTouchListener(new View.OnTouchListener() { // from class: ec1
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                Handler handler = this.a.G;
                int actionMasked = motionEvent.getActionMasked();
                Runnable[] runnableArr2 = runnableArr;
                if (actionMasked == 0) {
                    iArr[0] = 0;
                    intConsumer.accept(i);
                    handler.postDelayed(runnableArr2[0], 400L);
                    return true;
                }
                if (actionMasked != 1 && actionMasked != 3) {
                    return false;
                }
                handler.removeCallbacks(runnableArr2[0]);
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
        g(this.j, i == 0);
        g(this.k, i == 1);
        g(this.l, i == 2);
        g(this.m, i == 3);
        j(i);
    }
}
