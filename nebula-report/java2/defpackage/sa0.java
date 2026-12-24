package defpackage;

import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.os.VibrationEffect;
import android.os.Vibrator;
import android.view.MotionEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.nebula.hnx.activity.service.MainForegroundService;
import com.nebula.hnx.adb.server.service.NebulaUserService;
import com.nebula.hnx.client.widget.LiquidGlassLayout;
import org.chromium.net.R;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final /* synthetic */ class sa0 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ sa0(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [java.lang.Object, android.content.DialogInterface$OnShowListener] */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        RecyclerView recyclerView;
        h41 adapter;
        int E;
        int min;
        int i;
        final int i2 = 1;
        final int i3 = 0;
        switch (this.a) {
            case 0:
                final ab0 ab0Var = (ab0) this.b;
                i41 i41Var = ab0Var.a;
                za0 za0Var = (za0) this.c;
                final ApplicationInfo applicationInfo = (ApplicationInfo) this.d;
                if (za0Var.s == null || (recyclerView = za0Var.r) == null || (adapter = recyclerView.getAdapter()) == null || (E = za0Var.r.E(za0Var)) == -1 || za0Var.s != adapter) {
                    E = -1;
                }
                if (E != -1) {
                    int i4 = ab0Var.i;
                    if (E != i4) {
                        ab0Var.i = E;
                        if (i4 != -1) {
                            i41Var.c(i4);
                        }
                        i41Var.c(ab0Var.i);
                    }
                    if (NebulaUserService.isConnected() && !NebulaUserService.checkAdbPermissionLimited()) {
                        PackageManager packageManager = ab0Var.e;
                        ra raVar = ab0Var.c;
                        si siVar = ab0Var.j;
                        if (siVar == null || !siVar.isShowing()) {
                            si siVar2 = new si(raVar, R.style.FullWidthBottomSheet);
                            ab0Var.j = siVar2;
                            siVar2.requestWindowFeature(1);
                            ab0Var.j.setContentView(R.layout.dialog_open_game);
                            ImageView imageView = (ImageView) ab0Var.j.findViewById(R.id.bgIcon);
                            ImageView imageView2 = (ImageView) ab0Var.j.findViewById(R.id.appIcon);
                            TextView textView = (TextView) ab0Var.j.findViewById(R.id.appName);
                            TextView textView2 = (TextView) ab0Var.j.findViewById(R.id.appPackage);
                            ab0Var.m = ab0Var.j.findViewById(R.id.thumbSlide);
                            ab0Var.n = ab0Var.j.findViewById(R.id.strokeProgressSlide);
                            ab0Var.o = (FrameLayout) ab0Var.j.findViewById(R.id.swipeButtonContainer);
                            ab0Var.p = (LinearLayout) ab0Var.j.findViewById(R.id.btn_competitive);
                            ab0Var.q = (LinearLayout) ab0Var.j.findViewById(R.id.btn_balance);
                            ab0Var.s = (ImageView) ab0Var.j.findViewById(R.id.img_blue_magic);
                            ab0Var.t = (ImageView) ab0Var.j.findViewById(R.id.img_direct_open);
                            ab0Var.u = (TextView) ab0Var.j.findViewById(R.id.header_blue_magic);
                            ab0Var.v = (TextView) ab0Var.j.findViewById(R.id.header_direct_open);
                            ab0Var.w = (TextView) ab0Var.j.findViewById(R.id.appMode);
                            TextView textView3 = (TextView) ab0Var.j.findViewById(R.id.txt_cost_competitive);
                            TextView textView4 = (TextView) ab0Var.j.findViewById(R.id.txt_cost_balance);
                            if (textView3 != null) {
                                textView3.setText(raVar.getString(R.string.credit_cost_format, ab0Var.o(1)));
                            }
                            if (textView4 != null) {
                                textView4.setText(raVar.getString(R.string.credit_cost_format, ab0Var.o(2)));
                            }
                            LiquidGlassLayout liquidGlassLayout = (LiquidGlassLayout) ab0Var.j.findViewById(R.id.modeGlass);
                            ab0Var.r = liquidGlassLayout;
                            liquidGlassLayout.setOnTabSelectedListener(new ta0(ab0Var));
                            ab0Var.x = -1;
                            ab0Var.s(ab0Var.h.getInt("mode", 2));
                            ab0Var.p.setOnClickListener(new View.OnClickListener() { // from class: ua0
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i5 = i3;
                                    ab0 ab0Var2 = ab0Var;
                                    switch (i5) {
                                        case 0:
                                            ab0Var2.s(1);
                                            return;
                                        default:
                                            ab0Var2.s(2);
                                            return;
                                    }
                                }
                            });
                            ab0Var.q.setOnClickListener(new View.OnClickListener() { // from class: ua0
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view2) {
                                    int i5 = i2;
                                    ab0 ab0Var2 = ab0Var;
                                    switch (i5) {
                                        case 0:
                                            ab0Var2.s(1);
                                            return;
                                        default:
                                            ab0Var2.s(2);
                                            return;
                                    }
                                }
                            });
                            ab0Var.o.setEnabled(true);
                            ab0Var.j.setCancelable(true);
                            if (imageView != null) {
                                imageView.setImageDrawable(packageManager.getApplicationIcon(applicationInfo));
                            }
                            if (imageView2 != null) {
                                imageView2.setImageDrawable(packageManager.getApplicationIcon(applicationInfo));
                            }
                            if (textView != null) {
                                textView.setText(packageManager.getApplicationLabel(applicationInfo).toString());
                            }
                            if (textView2 != null) {
                                textView2.setText(applicationInfo.packageName);
                            }
                            ab0Var.n.post(new va0(ab0Var, i3));
                            ab0Var.o.setOnTouchListener(new View.OnTouchListener() { // from class: wa0
                                /* JADX WARN: Code restructure failed: missing block: B:7:0x0034, code lost:
                                
                                    if (r5 != 3) goto L12;
                                 */
                                @Override // android.view.View.OnTouchListener
                                /*
                                    Code decompiled incorrectly, please refer to instructions dump.
                                */
                                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                                    boolean z;
                                    long j;
                                    ab0 ab0Var2 = ab0.this;
                                    ApplicationInfo applicationInfo2 = applicationInfo;
                                    float paddingLeft = ab0Var2.o.getPaddingLeft();
                                    float width = (ab0Var2.o.getWidth() - ab0Var2.m.getWidth()) - ab0Var2.o.getPaddingRight();
                                    int action = motionEvent.getAction();
                                    if (action != 0) {
                                        if (action != 1) {
                                            if (action == 2) {
                                                if (ab0Var2.z) {
                                                    float max = Math.max(paddingLeft, Math.min(motionEvent.getX() - ab0Var2.y, width));
                                                    if ((max == width || max == paddingLeft) && !ab0Var2.A) {
                                                        Vibrator vibrator = (Vibrator) view2.getContext().getSystemService("vibrator");
                                                        if (vibrator != null) {
                                                            vibrator.vibrate(VibrationEffect.createOneShot(50L, -1));
                                                        }
                                                        ab0Var2.A = true;
                                                    } else if (max != paddingLeft && max != width) {
                                                        ab0Var2.A = false;
                                                    }
                                                    ab0Var2.j.setCancelable(false);
                                                    ab0Var2.m.setX(max);
                                                    ab0Var2.n.setClipBounds(new Rect(0, 0, (int) (ab0Var2.n.getWidth() * Math.max(0.0f, Math.min((max - paddingLeft) / (width - paddingLeft), 1.0f))), ab0Var2.n.getHeight()));
                                                    return true;
                                                }
                                            }
                                            return false;
                                        }
                                        ab0Var2.z = false;
                                        ab0Var2.j.setCancelable(true);
                                        ab0Var2.m.animate().scaleX(1.0f).scaleY(1.0f).setDuration(180L).setInterpolator(new DecelerateInterpolator()).start();
                                        float x = ab0Var2.m.getX();
                                        if (x >= width) {
                                            int i5 = ab0Var2.x;
                                            if (i5 == -1) {
                                                i5 = ab0Var2.h.getInt("mode", 2);
                                            }
                                            pr prVar = ab0Var2.f;
                                            if (i5 == 1) {
                                                z = true;
                                            } else {
                                                z = false;
                                            }
                                            if (!prVar.f()) {
                                                long j2 = prVar.e;
                                                if (z) {
                                                    j = prVar.k;
                                                } else {
                                                    j = prVar.j;
                                                }
                                                if (j2 < j) {
                                                    ab0Var2.q();
                                                    ra raVar2 = ab0Var2.c;
                                                    Toast.makeText(raVar2, raVar2.getString(R.string.credit_needed_format, ab0Var2.o(i5)), 0).show();
                                                    view2.post(new va0(ab0Var2, 1));
                                                    return true;
                                                }
                                            }
                                            ab0Var2.m.animate().x(width).setDuration(150L);
                                            ab0Var2.n(x, paddingLeft, width, 1.0f);
                                            ab0Var2.A = true;
                                            view2.post(new c9(ab0Var2, applicationInfo2, i5, 5));
                                            return true;
                                        }
                                        ab0Var2.m.animate().x(paddingLeft).setDuration(150L);
                                        ab0Var2.n(x, paddingLeft, width, 0.0f);
                                        return true;
                                    }
                                    ab0Var2.z = true;
                                    ab0Var2.m.animate().scaleX(1.08f).scaleY(1.12f).setDuration(220L).setInterpolator(new OvershootInterpolator(2.0f)).start();
                                    float x2 = motionEvent.getX();
                                    float max2 = Math.max(paddingLeft, Math.min(x2 - (ab0Var2.m.getWidth() / 2.0f), width));
                                    ab0Var2.m.setX(max2);
                                    ab0Var2.y = x2 - ab0Var2.m.getX();
                                    ab0Var2.j.setCancelable(false);
                                    ab0Var2.n.setClipBounds(new Rect(0, 0, (int) (ab0Var2.n.getWidth() * Math.max(0.0f, Math.min((max2 - paddingLeft) / (width - paddingLeft), 1.0f))), ab0Var2.n.getHeight()));
                                    return true;
                                }
                            });
                            ab0Var.j.getWindow().getAttributes().windowAnimations = R.style.BottomDialogAnimation;
                            ab0Var.j.getWindow().setNavigationBarColor(0);
                            ab0Var.j.getWindow().setStatusBarColor(0);
                            ab0Var.j.getWindow().setLayout(-1, -2);
                            ab0Var.j.setCanceledOnTouchOutside(true);
                            nc0.b(ab0Var.j.getWindow(), 0.6f);
                            ab0Var.j.setOnShowListener(new Object());
                            ab0Var.j.show();
                            return;
                        }
                        return;
                    }
                    fb0 fb0Var = ab0Var.g;
                    if (fb0Var != null) {
                        fb0Var.a.M().q();
                        return;
                    }
                    return;
                }
                return;
            case 1:
                bc bcVar = (bc) this.b;
                rc0 rc0Var = (rc0) this.c;
                SeekBar seekBar = (SeekBar) this.d;
                try {
                    ((WindowManager) bcVar.b).removeView((View) bcVar.c);
                } catch (Exception unused) {
                }
                float progress = seekBar.getProgress() / 100.0f;
                yq0 yq0Var = (yq0) rc0Var.b;
                MainForegroundService mainForegroundService = yq0Var.a;
                int i5 = cn0.m;
                if (i5 < 0) {
                    min = 0;
                } else {
                    min = Math.min(i5, 3);
                }
                if (min == 0) {
                    i = 50;
                } else {
                    i = 0;
                }
                mainForegroundService.getSharedPreferences("indicator_settings", 0).edit().putFloat("indicator_alpha", Math.max(progress, i / 100.0f)).apply();
                bc bcVar2 = yq0Var.g;
                if (bcVar2 != null) {
                    try {
                        ((WindowManager) bcVar2.b).removeView((View) bcVar2.c);
                    } catch (Exception unused2) {
                    }
                    yq0Var.g = null;
                    return;
                }
                return;
            case 2:
                xb1 xb1Var = (xb1) this.b;
                View view2 = (View) this.c;
                t5 t5Var = (t5) this.d;
                view2.setVisibility(8);
                float f = xb1Var.f;
                float f2 = xb1Var.g;
                float f3 = xb1Var.h;
                float f4 = xb1Var.i;
                ic1 ic1Var = (ic1) t5Var.b;
                ic1Var.u = f;
                ic1Var.v = f2;
                ic1Var.w = f3;
                ic1Var.x = f4;
                ic1Var.j(3);
                ic1Var.t.setVisibility(0);
                ic1Var.s.setVisibility(0);
                return;
            case 3:
                sj1 sj1Var = (sj1) this.b;
                jj1 jj1Var = (jj1) this.c;
                rj1 rj1Var = (rj1) this.d;
                SeekBar seekBar2 = sj1Var.m;
                int i6 = sj1Var.q;
                int i7 = sj1Var.p;
                jj1Var.d = i7;
                if (i7 == 0) {
                    jj1Var.e = (seekBar2.getProgress() + i6) / 1.0f;
                }
                if (sj1Var.p == 1) {
                    jj1Var.e = (seekBar2.getProgress() + i6) / 1.0f;
                    jj1Var.f = (sj1Var.o.getProgress() + sj1Var.r) / 1.0f;
                }
                if (sj1Var.p == 2) {
                    jj1Var.e = (seekBar2.getProgress() + i6) / 1.0f;
                }
                if (sj1Var.p == 3) {
                    jj1Var.e = (seekBar2.getProgress() + i6) / 1.0f;
                }
                sj1Var.a();
                rj1Var.k();
                return;
            default:
                jm1 jm1Var = (jm1) this.b;
                gm1 gm1Var = (gm1) this.c;
                id idVar = (id) this.d;
                gm1Var.f = jm1Var.h;
                gm1Var.e = jm1Var.i;
                try {
                    jm1Var.a.removeView(jm1Var.b);
                } catch (Exception unused3) {
                }
                ((yr0) idVar.d).C = null;
                return;
        }
    }
}
