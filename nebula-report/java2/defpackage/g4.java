package defpackage;

import ads_mobile_sdk.fk3;
import ads_mobile_sdk.io0;
import ads_mobile_sdk.vq1;
import ads_mobile_sdk.xb3;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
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

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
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
        Object obj;
        t3 t3Var;
        cp0 cp0Var;
        mz1 mz1Var;
        int i = 2;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        switch (this.a) {
            case 0:
                b bVar = (b) this.b;
                bVar.b0.execute(new e4(objArr == true ? 1 : 0, this));
                bVar.a0.postDelayed(this, 2000L);
                return;
            case 1:
                bp0 bp0Var = (bp0) this.b;
                ly lyVar = bp0Var.c;
                we weVar = bp0Var.a;
                if (bp0Var.n) {
                    if (bp0Var.l) {
                        bp0Var.l = false;
                        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
                        weVar.e = jCurrentAnimationTimeMillis;
                        weVar.g = -1L;
                        weVar.f = jCurrentAnimationTimeMillis;
                        weVar.h = 0.5f;
                    }
                    if ((weVar.g > 0 && AnimationUtils.currentAnimationTimeMillis() > weVar.g + ((long) weVar.i)) || !bp0Var.e()) {
                        bp0Var.n = false;
                        return;
                    }
                    if (bp0Var.m) {
                        bp0Var.m = false;
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
                        lyVar.onTouchEvent(motionEventObtain);
                        motionEventObtain.recycle();
                    }
                    if (weVar.f == 0) {
                        throw new RuntimeException("Cannot compute scroll delta before calling start()");
                    }
                    long jCurrentAnimationTimeMillis2 = AnimationUtils.currentAnimationTimeMillis();
                    float fA = weVar.a(jCurrentAnimationTimeMillis2);
                    long j = jCurrentAnimationTimeMillis2 - weVar.f;
                    weVar.f = jCurrentAnimationTimeMillis2;
                    bp0Var.p.scrollListBy((int) (j * ((fA * 4.0f) + ((-4.0f) * fA * fA)) * weVar.d));
                    WeakHashMap weakHashMap = ar1.a;
                    lyVar.postOnAnimation(this);
                    return;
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
                String str = obj2 instanceof String ? (String) obj2 : null;
                if (TextUtils.isEmpty(str)) {
                    gq0 gq0VarE = gq0.e();
                    int i2 = ConstraintTrackingWorker.k;
                    gq0VarE.d(new Throwable[0]);
                    constraintTrackingWorker.i.i(new dp0());
                    return;
                }
                yu1 yu1Var = constraintTrackingWorker.b.d;
                Context context = constraintTrackingWorker.a;
                WorkerParameters workerParameters = constraintTrackingWorker.f;
                yu1Var.getClass();
                ListenableWorker listenableWorkerA = yu1.a(context, str, workerParameters);
                constraintTrackingWorker.j = listenableWorkerA;
                if (listenableWorkerA == null) {
                    gq0 gq0VarE2 = gq0.e();
                    int i3 = ConstraintTrackingWorker.k;
                    gq0VarE2.a(new Throwable[0]);
                    constraintTrackingWorker.i.i(new dp0());
                    return;
                }
                tu1 tu1VarJ = mu1.b(constraintTrackingWorker.a).c.f().j(constraintTrackingWorker.b.a.toString());
                if (tu1VarJ == null) {
                    constraintTrackingWorker.i.i(new dp0());
                    return;
                }
                Context context2 = constraintTrackingWorker.a;
                du1 du1Var = new du1(context2, mu1.b(context2).d, constraintTrackingWorker);
                du1Var.b(Collections.singletonList(tu1VarJ));
                if (!du1Var.a(constraintTrackingWorker.b.a.toString())) {
                    gq0 gq0VarE3 = gq0.e();
                    int i4 = ConstraintTrackingWorker.k;
                    gq0VarE3.a(new Throwable[0]);
                    constraintTrackingWorker.i.i(new ep0());
                    return;
                }
                gq0 gq0VarE4 = gq0.e();
                int i5 = ConstraintTrackingWorker.k;
                gq0VarE4.a(new Throwable[0]);
                try {
                    yc1 yc1VarD = constraintTrackingWorker.j.d();
                    yc1VarD.a(new d02((Object) constraintTrackingWorker, (Object) yc1VarD, i, (boolean) (objArr2 == true ? 1 : 0)), constraintTrackingWorker.b.c);
                    return;
                } catch (Throwable th) {
                    gq0 gq0VarE5 = gq0.e();
                    int i6 = ConstraintTrackingWorker.k;
                    gq0VarE5.a(th);
                    synchronized (constraintTrackingWorker.g) {
                        try {
                            if (constraintTrackingWorker.h) {
                                gq0.e().a(new Throwable[0]);
                                constraintTrackingWorker.i.i(new ep0());
                            } else {
                                constraintTrackingWorker.i.i(new dp0());
                            }
                            return;
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                }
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
                        int i7 = cxVar.m;
                        if ((i7 == 1 || i7 == 2) && (p7Var = cxVar.f) != null) {
                            or orVar = cxVar.l;
                            p7Var.n(orVar != null ? Math.max(0L, orVar.e - cxVar.d()) : 0L);
                        }
                        if (cxVar.m == 1) {
                            Object[] objArr3 = cxVar.d() >= cxVar.l.e;
                            if (cxVar.n) {
                                if (objArr3 != false) {
                                    cxVar.b(false);
                                }
                            } else if (objArr3 == true) {
                                cxVar.b(true);
                            } else if (cxVar.d() >= Math.min(10000L, cxVar.l.e)) {
                                q71 q71Var = cxVar.g;
                                xb3 xb3Var = q71.e;
                                if (xb3Var != null) {
                                    int i8 = cxVar.k;
                                    cxVar.m = 2;
                                    Activity activity = cxVar.a;
                                    or orVar2 = cxVar.l;
                                    String str2 = orVar2.b;
                                    String str3 = orVar2.a;
                                    c12 c12Var = new c12(i8, cxVar);
                                    if (xb3Var == null || str2.isEmpty() || str3.isEmpty()) {
                                        q71Var.c(activity);
                                        cxVar.m = 1;
                                    } else {
                                        q71.e = null;
                                        boolean[] zArr = {false};
                                        xb3Var.c.setValue(xb3Var, xb3.e[0], new p71(q71Var, c12Var, zArr, activity));
                                        vc1 vc1Var = new vc1(str2, str3);
                                        fk3 fk3Var = xb3Var.b.p;
                                        fk3Var.a.setValue(fk3Var, fk3.b[0], vc1Var);
                                        e6 e6Var = new e6(8, zArr, c12Var);
                                        activity.getClass();
                                        vq1 vq1Var = xb3Var.b;
                                        io0 io0VarJ = vq1Var.j();
                                        synchronized (io0VarJ) {
                                            io0VarJ.o = e6Var;
                                        }
                                        vq1Var.a(activity);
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
                int i9 = r30Var.A;
                if (i9 == 1) {
                    valueAnimator.cancel();
                } else if (i9 != 2) {
                    return;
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
                    int i10 = s40Var.b;
                    if (i10 != 0) {
                        boolean zB = t40Var.b();
                        String str4 = zB ? "x_land" : "x_port";
                        int i11 = t40Var.o.getInt(str4, zB ? -50 : 0) + i10;
                        t40Var.o.edit().putInt(str4, i11).apply();
                        t40Var.r.setText(String.valueOf(i11));
                    }
                    int i12 = s40Var.c;
                    if (i12 != 0) {
                        t40 t40Var2 = s40Var.d;
                        boolean zB2 = t40Var2.b();
                        String str5 = zB2 ? "y_land" : "y_port";
                        int i13 = t40Var2.p.getInt(str5, zB2 ? 0 : -50) + i12;
                        t40Var2.p.edit().putInt(str5, i13).apply();
                        t40Var2.s.setText(String.valueOf(i13));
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
                    break;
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
                if (actionMenuView == null || (t3Var = actionMenuView.t) == null) {
                    return;
                }
                t3Var.l();
                return;
            case 21:
                ((cr1) this.b).m(0);
                return;
            case 22:
                Worker worker = (Worker) this.b;
                try {
                    worker.f.i(worker.g());
                    return;
                } catch (Throwable th3) {
                    worker.f.j(th3);
                    return;
                }
            case 23:
                rh rhVar = (rh) this.b;
                ci ciVar = e62.k;
                rhVar.g(24, 3, ciVar);
                int i14 = ciVar.a;
                return;
            case 24:
                try {
                    ((se2) this.b).b.A.b();
                    return;
                } catch (Throwable unused) {
                    int i15 = z72.a;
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
                if (rw1Var == null || (cp0Var = rw1Var.h) == null) {
                    return;
                }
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
                            } catch (Throwable th4) {
                                try {
                                    mz1Var = new mz1(th4);
                                    break;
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
                            long jAbs = delay == Long.MIN_VALUE ? Long.MAX_VALUE : Math.abs(delay);
                            if (jAbs > 10) {
                                str6 = "Timed out (timeout delayed by " + jAbs + " ms after scheduled time)";
                            }
                        } catch (Throwable th5) {
                            if (h82.g.h(rw1Var, null, new mz1(new si2(str6)))) {
                                rw1.f(rw1Var, false);
                            }
                            throw th5;
                        }
                    }
                    if (h82.g.h(rw1Var, null, new mz1(new si2(str6 + ": " + String.valueOf(cp0Var))))) {
                        rw1.f(rw1Var, false);
                    }
                    cp0Var.cancel(true);
                    return;
                } catch (Throwable th6) {
                    cp0Var.cancel(true);
                    throw th6;
                }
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
