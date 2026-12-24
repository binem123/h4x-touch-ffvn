package defpackage;

import ads_mobile_sdk.fk3;
import ads_mobile_sdk.io0;
import ads_mobile_sdk.vq1;
import ads_mobile_sdk.xb3;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.animation.AnimationUtils;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.SearchView$SearchAutoComplete;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import androidx.viewpager2.adapter.a;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import com.nebula.hnx.activity.fragment.b;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class g4 implements Runnable {
    public final /* synthetic */ int a;
    public Object b;

    public /* synthetic */ g4(rh rhVar, s8 s8Var) {
        this.a = 23;
        this.b = rhVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        p7 p7Var;
        Object[] objArr;
        String str;
        String str2;
        int i;
        Object obj;
        t3 t3Var;
        cp0 cp0Var;
        long abs;
        mz1 mz1Var;
        long j = 0;
        int i2 = 2;
        String str3 = null;
        int i3 = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        switch (this.a) {
            case 0:
                b bVar = (b) this.b;
                bVar.b0.execute(new e4(objArr2 == true ? 1 : 0, this));
                bVar.a0.postDelayed(this, 2000L);
                return;
            case 1:
                bp0 bp0Var = (bp0) this.b;
                ly lyVar = bp0Var.c;
                we weVar = bp0Var.a;
                if (bp0Var.n) {
                    if (bp0Var.l) {
                        bp0Var.l = false;
                        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        weVar.e = currentAnimationTimeMillis;
                        weVar.g = -1L;
                        weVar.f = currentAnimationTimeMillis;
                        weVar.h = 0.5f;
                    }
                    if ((weVar.g > 0 && AnimationUtils.currentAnimationTimeMillis() > weVar.g + weVar.i) || !bp0Var.e()) {
                        bp0Var.n = false;
                        return;
                    }
                    if (bp0Var.m) {
                        bp0Var.m = false;
                        long uptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent obtain = MotionEvent.obtain(uptimeMillis, uptimeMillis, 3, 0.0f, 0.0f, 0);
                        lyVar.onTouchEvent(obtain);
                        obtain.recycle();
                    }
                    if (weVar.f != 0) {
                        long currentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                        float a = weVar.a(currentAnimationTimeMillis2);
                        long j2 = currentAnimationTimeMillis2 - weVar.f;
                        weVar.f = currentAnimationTimeMillis2;
                        bp0Var.p.scrollListBy((int) (((float) j2) * ((a * 4.0f) + ((-4.0f) * a * a)) * weVar.d));
                        WeakHashMap weakHashMap = ar1.a;
                        lyVar.postOnAnimation(this);
                        return;
                    }
                    throw new RuntimeException("Cannot compute scroll delta before calling start()");
                }
                return;
            case 2:
                ni niVar = (ni) this.b;
                niVar.c = false;
                BottomSheetBehavior bottomSheetBehavior = (BottomSheetBehavior) niVar.e;
                cr1 cr1Var = bottomSheetBehavior.Q;
                if (cr1Var != null && cr1Var.f()) {
                    niVar.b(niVar.b);
                    return;
                } else {
                    if (bottomSheetBehavior.P == 2) {
                        bottomSheetBehavior.L(niVar.b);
                        return;
                    }
                    return;
                }
            case 3:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.b;
                Object obj2 = constraintTrackingWorker.b.b.a.get("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                if (obj2 instanceof String) {
                    str3 = (String) obj2;
                }
                if (TextUtils.isEmpty(str3)) {
                    gq0 e = gq0.e();
                    int i4 = ConstraintTrackingWorker.k;
                    e.d(new Throwable[0]);
                    constraintTrackingWorker.i.i(new dp0());
                    return;
                }
                yu1 yu1Var = constraintTrackingWorker.b.d;
                Context context = constraintTrackingWorker.a;
                WorkerParameters workerParameters = constraintTrackingWorker.f;
                yu1Var.getClass();
                ListenableWorker a2 = yu1.a(context, str3, workerParameters);
                constraintTrackingWorker.j = a2;
                if (a2 == null) {
                    gq0 e2 = gq0.e();
                    int i5 = ConstraintTrackingWorker.k;
                    e2.a(new Throwable[0]);
                    constraintTrackingWorker.i.i(new dp0());
                    return;
                }
                tu1 j3 = mu1.b(constraintTrackingWorker.a).c.f().j(constraintTrackingWorker.b.a.toString());
                if (j3 == null) {
                    constraintTrackingWorker.i.i(new dp0());
                    return;
                }
                Context context2 = constraintTrackingWorker.a;
                du1 du1Var = new du1(context2, mu1.b(context2).d, constraintTrackingWorker);
                du1Var.b(Collections.singletonList(j3));
                if (du1Var.a(constraintTrackingWorker.b.a.toString())) {
                    gq0 e3 = gq0.e();
                    int i6 = ConstraintTrackingWorker.k;
                    e3.a(new Throwable[0]);
                    try {
                        yc1 d = constraintTrackingWorker.j.d();
                        d.a(new d02((Object) constraintTrackingWorker, (Object) d, i2, (boolean) (objArr3 == true ? 1 : 0)), constraintTrackingWorker.b.c);
                        return;
                    } catch (Throwable th) {
                        gq0 e4 = gq0.e();
                        int i7 = ConstraintTrackingWorker.k;
                        e4.a(th);
                        synchronized (constraintTrackingWorker.g) {
                            try {
                                if (constraintTrackingWorker.h) {
                                    gq0.e().a(new Throwable[0]);
                                    constraintTrackingWorker.i.i(new Object());
                                } else {
                                    constraintTrackingWorker.i.i(new dp0());
                                }
                                return;
                            } finally {
                            }
                        }
                    }
                }
                gq0 e5 = gq0.e();
                int i8 = ConstraintTrackingWorker.k;
                e5.a(new Throwable[0]);
                constraintTrackingWorker.i.i(new Object());
                return;
            case 4:
                fv fvVar = (fv) this.b;
                fvVar.b.endViewTransition(fvVar.c);
                fvVar.d.k();
                return;
            case 5:
                o80.a(4, (ArrayList) this.b);
                return;
            case 6:
                tw twVar = (tw) this.b;
                twVar.V.onDismiss(twVar.d0);
                return;
            case 7:
                cx cxVar = (cx) this.b;
                if (cxVar.m != 5 && cxVar.l != null) {
                    if (cxVar.f()) {
                        cxVar.k++;
                        cxVar.e();
                    } else {
                        int i9 = cxVar.m;
                        if ((i9 == 1 || i9 == 2) && (p7Var = cxVar.f) != null) {
                            or orVar = cxVar.l;
                            if (orVar != null) {
                                j = Math.max(0L, orVar.e - cxVar.d());
                            }
                            p7Var.n(j);
                        }
                        if (cxVar.m == 1) {
                            if (cxVar.d() >= cxVar.l.e) {
                                objArr = true;
                            } else {
                                objArr = false;
                            }
                            if (cxVar.n) {
                                if (objArr != false) {
                                    cxVar.b(false);
                                }
                            } else if (objArr != false) {
                                cxVar.b(true);
                            } else if (cxVar.d() >= Math.min(10000L, cxVar.l.e)) {
                                q71 q71Var = cxVar.g;
                                xb3 xb3Var = q71.e;
                                if (xb3Var != null) {
                                    int i10 = cxVar.k;
                                    cxVar.m = 2;
                                    Activity activity = cxVar.a;
                                    or orVar2 = cxVar.l;
                                    String str4 = orVar2.b;
                                    String str5 = orVar2.a;
                                    c12 c12Var = new c12(i10, cxVar);
                                    if (xb3Var != null && !str4.isEmpty() && !str5.isEmpty()) {
                                        q71.e = null;
                                        boolean[] zArr = {false};
                                        xb3Var.c.setValue(xb3Var, xb3.e[0], new p71(q71Var, c12Var, zArr, activity));
                                        vc1 vc1Var = new vc1(str4, str5);
                                        fk3 fk3Var = xb3Var.b.p;
                                        fk3Var.a.setValue(fk3Var, fk3.b[0], vc1Var);
                                        e6 e6Var = new e6(8, zArr, c12Var);
                                        activity.getClass();
                                        vq1 vq1Var = xb3Var.b;
                                        io0 j4 = vq1Var.j();
                                        synchronized (j4) {
                                            j4.o = e6Var;
                                        }
                                        vq1Var.a(activity);
                                    } else {
                                        q71Var.c(activity);
                                        cxVar.m = 1;
                                    }
                                }
                            }
                        }
                    }
                }
                cx cxVar2 = (cx) this.b;
                if (cxVar2.m != 5) {
                    cxVar2.d.postDelayed(this, 250L);
                    return;
                }
                return;
            case 8:
                ly lyVar2 = (ly) this.b;
                lyVar2.l = null;
                lyVar2.drawableStateChanged();
                return;
            case 9:
                r30 r30Var = (r30) this.b;
                ValueAnimator valueAnimator = r30Var.z;
                int i11 = r30Var.A;
                if (i11 != 1) {
                    if (i11 != 2) {
                        return;
                    }
                } else {
                    valueAnimator.cancel();
                }
                r30Var.A = 3;
                valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 0.0f);
                valueAnimator.setDuration(500L);
                valueAnimator.start();
                return;
            case 10:
                s40 s40Var = (s40) ((g4) this.b).b;
                t40 t40Var = s40Var.d;
                if (t40Var.y) {
                    int i12 = s40Var.b;
                    if (i12 != 0) {
                        boolean b = t40Var.b();
                        if (b) {
                            str2 = "x_land";
                        } else {
                            str2 = "x_port";
                        }
                        SharedPreferences sharedPreferences = t40Var.o;
                        if (b) {
                            i = -50;
                        } else {
                            i = 0;
                        }
                        int i13 = sharedPreferences.getInt(str2, i) + i12;
                        t40Var.o.edit().putInt(str2, i13).apply();
                        t40Var.r.setText(String.valueOf(i13));
                    }
                    int i14 = s40Var.c;
                    if (i14 != 0) {
                        t40 t40Var2 = s40Var.d;
                        boolean b2 = t40Var2.b();
                        if (b2) {
                            str = "y_land";
                        } else {
                            str = "y_port";
                        }
                        SharedPreferences sharedPreferences2 = t40Var2.p;
                        if (!b2) {
                            i3 = -50;
                        }
                        int i15 = sharedPreferences2.getInt(str, i3) + i14;
                        t40Var2.p.edit().putInt(str, i15).apply();
                        t40Var2.s.setText(String.valueOf(i15));
                    }
                    s40Var.d.A.postDelayed(this, 90L);
                    return;
                }
                return;
            case 11:
                t40 t40Var3 = ((s40) this.b).d;
                t40Var3.z = true;
                t40Var3.y = true;
                t40Var3.A.post(new g4(10, this));
                return;
            case 12:
                ((n70) this.b).e(false);
                return;
            case 13:
                ((jv) this.b).d();
                return;
            case 14:
                ((c80) this.b).y(true);
                return;
            case 15:
                a aVar = (a) this.b;
                aVar.i = false;
                aVar.p();
                return;
            case 16:
                synchronized (((androidx.lifecycle.b) this.b).a) {
                    obj = ((androidx.lifecycle.b) this.b).f;
                    ((androidx.lifecycle.b) this.b).f = androidx.lifecycle.b.k;
                }
                ((androidx.lifecycle.b) this.b).e(obj);
                return;
            case 17:
                SearchView$SearchAutoComplete searchView$SearchAutoComplete = (SearchView$SearchAutoComplete) this.b;
                if (searchView$SearchAutoComplete.f) {
                    ((InputMethodManager) searchView$SearchAutoComplete.getContext().getSystemService("input_method")).showSoftInput(searchView$SearchAutoComplete, 0);
                    searchView$SearchAutoComplete.f = false;
                    return;
                }
                return;
            case 18:
                ((StaggeredGridLayoutManager) this.b).D0();
                return;
            case 19:
                CheckableImageButton checkableImageButton = ((TextInputLayout) this.b).c.g;
                checkableImageButton.performClick();
                checkableImageButton.jumpDrawablesToCurrentState();
                return;
            case 20:
                ActionMenuView actionMenuView = ((Toolbar) this.b).a;
                if (actionMenuView != null && (t3Var = actionMenuView.t) != null) {
                    t3Var.l();
                    return;
                }
                return;
            case 21:
                ((cr1) this.b).m(0);
                return;
            case 22:
                Worker worker = (Worker) this.b;
                try {
                    worker.f.i(worker.g());
                    return;
                } catch (Throwable th2) {
                    worker.f.j(th2);
                    return;
                }
            case 23:
                rh rhVar = (rh) this.b;
                ci ciVar = e62.k;
                rhVar.g(24, 3, ciVar);
                int i16 = ciVar.a;
                return;
            case 24:
                try {
                    ((se2) this.b).b.A.b();
                    return;
                } catch (Throwable unused) {
                    int i17 = z72.a;
                    return;
                }
            case 25:
                rh2 rh2Var = (rh2) this.b;
                rh rhVar2 = rh2Var.f;
                rhVar2.f(0);
                ci ciVar2 = e62.k;
                rhVar2.i(24, ciVar2, rh2Var.d, rh2Var.e);
                rh2Var.c(ciVar2);
                return;
            case 26:
                rw1 rw1Var = (rw1) this.b;
                if (rw1Var != null && (cp0Var = rw1Var.h) != null) {
                    this.b = null;
                    if (cp0Var.isDone()) {
                        Object obj3 = rw1Var.a;
                        if (obj3 == null) {
                            if (cp0Var.isDone()) {
                                if (h82.g.h(rw1Var, null, rw1.d(cp0Var))) {
                                    rw1.f(rw1Var, false);
                                    return;
                                }
                                return;
                            }
                            lx1 lx1Var = new lx1(rw1Var, cp0Var);
                            if (h82.g.h(rw1Var, null, lx1Var)) {
                                try {
                                    cp0Var.a(lx1Var, u82.a);
                                    return;
                                } catch (Throwable th3) {
                                    try {
                                        mz1Var = new mz1(th3);
                                    } catch (Error | Exception unused2) {
                                        mz1Var = mz1.b;
                                    }
                                    h82.g.h(rw1Var, lx1Var, mz1Var);
                                    return;
                                }
                            }
                            obj3 = rw1Var.a;
                        }
                        if (obj3 instanceof ow1) {
                            cp0Var.cancel(((ow1) obj3).a);
                            return;
                        }
                        return;
                    }
                    try {
                        ScheduledFuture scheduledFuture = rw1Var.i;
                        rw1Var.i = null;
                        String str6 = "Timed out";
                        if (scheduledFuture != null) {
                            try {
                                long delay = scheduledFuture.getDelay(TimeUnit.MILLISECONDS);
                                if (delay == Long.MIN_VALUE) {
                                    abs = Long.MAX_VALUE;
                                } else {
                                    abs = Math.abs(delay);
                                }
                                if (abs > 10) {
                                    str6 = "Timed out (timeout delayed by " + abs + " ms after scheduled time)";
                                }
                            } catch (Throwable th4) {
                                if (h82.g.h(rw1Var, null, new mz1(new TimeoutException(str6)))) {
                                    rw1.f(rw1Var, false);
                                }
                                throw th4;
                            }
                        }
                        if (h82.g.h(rw1Var, null, new mz1(new TimeoutException(str6 + ": " + String.valueOf(cp0Var))))) {
                            rw1.f(rw1Var, false);
                        }
                        return;
                    } finally {
                        cp0Var.cancel(true);
                    }
                }
                return;
            case 27:
                ((yi2) this.b).e();
                return;
            case 28:
                ka kaVar = ((yi2) ((ws1) this.b).b).b;
                kaVar.disconnect(kaVar.getClass().getName().concat(" disconnecting because it was signed out."));
                return;
            default:
                ((jj2) this.b).p.a(new dp(4, null, null));
                return;
        }
    }

    public /* synthetic */ g4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    public /* synthetic */ g4() {
        this.a = 26;
    }
}
