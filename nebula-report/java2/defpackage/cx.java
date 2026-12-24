package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.os.CountDownTimer;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.view.Window;
import android.widget.TextView;
import android.widget.Toast;
import com.google.android.material.button.MaterialButton;
import org.chromium.net.R;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class cx {
    public final Activity a;
    public final pr b;
    public final bx c;
    public si e;
    public p7 f;
    public MaterialButton h;
    public CharSequence i;
    public CountDownTimer j;
    public int k;
    public or l;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public long r;
    public int s;
    public final Handler d = new Handler(Looper.getMainLooper());
    public final q71 g = new Object();
    public int m = 5;
    public final g4 t = new g4(7, this);

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, q71] */
    public cx(ra raVar, pr prVar, bx bxVar) {
        this.a = raVar;
        this.b = prVar;
        this.c = bxVar;
    }

    public final void a() {
        if (this.h == null) {
            return;
        }
        long max = Math.max(0L, this.b.h - SystemClock.elapsedRealtime());
        if (max <= 0) {
            CountDownTimer countDownTimer = this.j;
            if (countDownTimer != null) {
                countDownTimer.cancel();
                this.j = null;
            }
            this.h.setEnabled(true);
            this.h.setText(this.i);
            return;
        }
        this.h.setEnabled(false);
        CountDownTimer countDownTimer2 = this.j;
        if (countDownTimer2 != null) {
            countDownTimer2.cancel();
            this.j = null;
        }
        this.j = new ax(this, max).start();
    }

    public final void b(boolean z) {
        if (this.m != 5 && !this.p) {
            this.o = z;
            this.m = 4;
            p7 p7Var = this.f;
            if (p7Var != null) {
                Activity activity = this.a;
                if (z) {
                    p7Var.n(0L);
                    p7 p7Var2 = this.f;
                    String string = activity.getString(R.string.claim_ad_unavailable_title);
                    String string2 = activity.getString(R.string.ad_unavailable_reward, pr.b(this.l.d));
                    if (p7Var2.h()) {
                        if (string != null) {
                            ((TextView) p7Var2.e).setText(string);
                        }
                        if (string2 != null) {
                            ((TextView) p7Var2.f).setText(string2);
                        }
                    }
                } else {
                    String string3 = activity.getString(R.string.verifying_ad);
                    if (p7Var.h()) {
                        ((TextView) p7Var.d).setText("…");
                        ((TextView) p7Var.e).setText(string3);
                    }
                }
            }
            h();
        }
    }

    public final void c() {
        CountDownTimer countDownTimer = this.j;
        if (countDownTimer != null) {
            countDownTimer.cancel();
            this.j = null;
        }
        si siVar = this.e;
        if (siVar != null && siVar.isShowing()) {
            this.e.dismiss();
        }
        this.e = null;
    }

    public final long d() {
        if (this.l == null) {
            return 0L;
        }
        return SystemClock.elapsedRealtime() - this.l.f;
    }

    public final void e() {
        Dialog dialog;
        this.m = 5;
        this.p = false;
        this.d.removeCallbacksAndMessages(null);
        p7 p7Var = this.f;
        if (p7Var != null && (dialog = (Dialog) p7Var.c) != null) {
            p7Var.c = null;
            if (dialog.isShowing()) {
                Activity activity = (Activity) p7Var.a;
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    try {
                        dialog.dismiss();
                    } catch (IllegalArgumentException unused) {
                    }
                }
            }
        }
        this.f = null;
    }

    public final boolean f() {
        Activity activity = this.a;
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            return false;
        }
        return true;
    }

    public final boolean g() {
        si siVar = this.e;
        if (siVar == null || !siVar.isShowing()) {
            p7 p7Var = this.f;
            if (p7Var != null && p7Var.h()) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final void h() {
        int i = this.k;
        this.p = true;
        String str = this.l.a;
        boolean z = this.o;
        zw zwVar = new zw(this, i);
        pr prVar = this.b;
        prVar.b.execute(new hr(prVar, str, z, zwVar, 0));
    }

    public final void i() {
        if (!g() && !f()) {
            q71 q71Var = this.g;
            Activity activity = this.a;
            q71Var.c(activity);
            si siVar = new si(activity);
            this.e = siVar;
            siVar.setContentView(R.layout.dialog_recharge_credit);
            this.e.setCancelable(true);
            MaterialButton materialButton = (MaterialButton) this.e.findViewById(R.id.btn_watch_ads);
            this.h = materialButton;
            this.i = materialButton.getText();
            this.h.setOnClickListener(new d4(5, this));
            a();
            Window window = this.e.getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.getAttributes().windowAnimations = R.style.BottomDialogAnimation;
                si siVar2 = this.e;
                siVar2.setOnShowListener(new jw(window, siVar2));
                nc0.b(window, 0.5f);
            }
            this.e.show();
        }
    }

    public final void j(int i) {
        if (i != 1) {
            if (i != 6) {
                if (i != 3) {
                    if (i != 4) {
                        k(R.string.server_unavailable);
                        return;
                    } else {
                        k(R.string.claim_cooldown);
                        return;
                    }
                }
                k(R.string.maximum_credit);
                return;
            }
            k(R.string.claim_denied);
            return;
        }
        k(R.string.claim_session_expired);
    }

    public final void k(int i) {
        if (!f()) {
            Toast.makeText(this.a, i, 0).show();
        }
    }
}
