package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.IntentFilter;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.location.LocationManager;
import android.os.CancellationSignal;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewParent;
import android.view.Window;
import android.view.WindowInsetsController;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.lifecycle.a;
import androidx.work.impl.WorkDatabase_Impl;
import com.nebula.hnx.adb.activation.AdbProtocol;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.chromium.net.R;
import org.chromium.net.UrlResponseInfo;
import org.chromium.net.X509Util;
import org.chromium.support_lib_boundary.WebViewStartUpResultBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class va1 implements c31, zs1, fr2 {
    public static va1 e;
    public static volatile va1 f;
    public final /* synthetic */ int a;
    public final Object b;
    public Object c;
    public Object d;

    public va1(int i) throws NoSuchAlgorithmException, CertificateException {
        this.a = i;
        switch (i) {
            case 16:
                this.b = new ReentrantReadWriteLock(false);
                this.c = new HashMap();
                this.d = new AtomicInteger();
                new ArrayList();
                break;
            default:
                this.b = CertificateFactory.getInstance("X.509");
                try {
                    KeyStore keyStore = KeyStore.getInstance("AndroidCAStore");
                    this.c = keyStore;
                    try {
                        keyStore.load(null);
                        break;
                    } catch (IOException unused) {
                    }
                    this.d = new File(System.getenv("ANDROID_ROOT") + "/etc/security/cacerts");
                    break;
                } catch (KeyStoreException unused2) {
                }
                j32 j32Var = new j32(2);
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.security.action.KEYCHAIN_CHANGED");
                intentFilter.addAction("android.security.action.KEY_ACCESS_CHANGED");
                intentFilter.addAction("android.security.action.TRUST_STORE_CHANGED");
                s62.t.registerReceiver(j32Var, intentFilter, null, null, 0);
                break;
        }
    }

    public static va1 n(Context context, AttributeSet attributeSet, int[] iArr, int i) {
        return new va1(context, context.obtainStyledAttributes(attributeSet, iArr, i, 0));
    }

    public static va1 x() {
        if (f == null) {
            synchronized (X509Util.sLock) {
                try {
                    if (f == null) {
                        f = new va1(15);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void a(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        workDatabase_Impl.assertNotSuspendingTransaction();
        wi1 wi1Var = (wi1) this.c;
        ii1 ii1VarA = wi1Var.a();
        if (str == null) {
            ((i90) ii1VarA).d(1);
        } else {
            ((i90) ii1VarA).e(1, str);
        }
        workDatabase_Impl.beginTransaction();
        try {
            j90 j90Var = (j90) ii1VarA;
            j90Var.f();
            workDatabase_Impl.setTransactionSuccessful();
            workDatabase_Impl.endTransaction();
            wi1Var.c(j90Var);
        } catch (Throwable th) {
            workDatabase_Impl.endTransaction();
            wi1Var.c(ii1VarA);
            throw th;
        }
    }

    @Override // defpackage.fr2
    /* JADX INFO: renamed from: b */
    public void mo25b() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 19:
                uq2 uq2Var = (uq2) obj;
                er2 er2Var = uq2Var.d;
                if (er2Var.f.compareAndSet(5, 4)) {
                    ByteBuffer byteBuffer = (ByteBuffer) this.d;
                    uq2Var.a.onReadCompleted(er2Var, (UrlResponseInfo) this.c, byteBuffer);
                }
                break;
            default:
                uq2 uq2Var2 = (uq2) obj;
                uq2Var2.a.onRedirectReceived(uq2Var2.d, (qr2) this.c, (String) this.d);
                break;
        }
    }

    public void c(Runnable runnable) {
        ((qc1) this.b).execute(runnable);
    }

    @Override // defpackage.zs1
    public List d() {
        return (ArrayList) this.b;
    }

    public hr1 e(Class cls, String str) {
        hr1 hr1VarB;
        jr1 jr1Var = (jr1) this.c;
        kr1 kr1Var = (kr1) this.b;
        kr1Var.getClass();
        LinkedHashMap linkedHashMap = kr1Var.a;
        hr1 hr1Var = (hr1) linkedHashMap.get(str);
        if (cls.isInstance(hr1Var)) {
            hr1Var.getClass();
            return hr1Var;
        }
        ew0 ew0Var = new ew0((c0) this.d);
        ((LinkedHashMap) ew0Var.b).put(ed0.f, str);
        try {
            hr1VarB = jr1Var.h(cls, ew0Var);
        } catch (AbstractMethodError unused) {
            hr1VarB = jr1Var.b(cls);
        }
        hr1VarB.getClass();
        hr1 hr1Var2 = (hr1) linkedHashMap.put(str, hr1VarB);
        if (hr1Var2 != null) {
            hr1Var2.b();
        }
        return hr1VarB;
    }

    public ColorStateList f(int i) {
        int resourceId;
        ColorStateList colorStateListI;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0 || (colorStateListI = eu.i((Context) this.b, resourceId)) == null) ? typedArray.getColorStateList(i) : colorStateListI;
    }

    public Drawable g(int i) {
        int resourceId;
        TypedArray typedArray = (TypedArray) this.c;
        return (!typedArray.hasValue(i) || (resourceId = typedArray.getResourceId(i, 0)) == 0) ? typedArray.getDrawable(i) : ku2.m((Context) this.b, resourceId);
    }

    @Override // defpackage.c31
    public Object get() {
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return new id((Context) ((c31) obj).get(), (x91) ((c31) this.c).get(), (nf) ((ed0) this.d).get(), 19, false);
            default:
                int i2 = 24;
                return new dm1(new z51(i2), new j00(i2), (av) ((bv) obj).get(), (jp1) ((gf) this.c).get(), (ol1) ((ol1) this.d).get());
        }
    }

    @Override // defpackage.zs1
    public Long getMaxTimePerTaskInUiThreadMillis() {
        return ((WebViewStartUpResultBoundaryInterface) this.d).getMaxTimePerTaskInUiThreadMillis();
    }

    @Override // defpackage.zs1
    public Long getTotalTimeInUiThreadMillis() {
        return ((WebViewStartUpResultBoundaryInterface) this.d).getTotalTimeInUiThreadMillis();
    }

    @Override // defpackage.zs1
    public List h() {
        return (List) this.c;
    }

    public Drawable i(int i) {
        int resourceId;
        Drawable drawableE;
        if (!((TypedArray) this.c).hasValue(i) || (resourceId = ((TypedArray) this.c).getResourceId(i, 0)) == 0) {
            return null;
        }
        ub ubVarA = ub.a();
        Context context = (Context) this.b;
        synchronized (ubVarA) {
            drawableE = ubVarA.a.e(context, resourceId, true);
        }
        return drawableE;
    }

    public Typeface j(int i, int i2, sc scVar) {
        int resourceId = ((TypedArray) this.c).getResourceId(i, 0);
        if (resourceId == 0) {
            return null;
        }
        TypedValue typedValue = (TypedValue) this.d;
        if (typedValue == null) {
            typedValue = new TypedValue();
            this.d = typedValue;
        }
        TypedValue typedValue2 = typedValue;
        Context context = (Context) this.b;
        ThreadLocal threadLocal = g71.a;
        if (context.isRestricted()) {
            return null;
        }
        return g71.a(context, resourceId, typedValue2, i2, scVar, true, false);
    }

    public vi1 k(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        t71 t71VarB = t71.b(1, "SELECT `SystemIdInfo`.`work_spec_id` AS `work_spec_id`, `SystemIdInfo`.`system_id` AS `system_id` FROM SystemIdInfo WHERE work_spec_id=?");
        if (str == null) {
            t71VarB.e(1);
        } else {
            t71VarB.f(1, str);
        }
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorQuery = workDatabase_Impl.query(t71VarB, (CancellationSignal) null);
        try {
            return cursorQuery.moveToFirst() ? new vi1(cursorQuery.getString(t12.y(cursorQuery, "work_spec_id")), cursorQuery.getInt(t12.y(cursorQuery, "system_id"))) : null;
        } finally {
            cursorQuery.close();
            t71VarB.g();
        }
    }

    public void l(vi1 vi1Var) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        workDatabase_Impl.assertNotSuspendingTransaction();
        workDatabase_Impl.beginTransaction();
        try {
            ((wv) this.c).e(vi1Var);
            workDatabase_Impl.setTransactionSuccessful();
        } finally {
            workDatabase_Impl.endTransaction();
        }
    }

    public boolean m() {
        WindowInsetsController windowInsetsController = (WindowInsetsController) this.b;
        Window window = (Window) this.d;
        if (window == null) {
            windowInsetsController.setSystemBarsAppearance(0, 0);
            if ((windowInsetsController.getSystemBarsAppearance() & 8) != 0) {
                return true;
            }
        } else if ((window.getDecorView().getSystemUiVisibility() & 8192) != 0) {
            return true;
        }
        return false;
    }

    public void o(fn0 fn0Var) {
        gv gvVar = (gv) this.d;
        if (gvVar != null) {
            gvVar.run();
        }
        gv gvVar2 = new gv((a) this.b, fn0Var);
        this.d = gvVar2;
        ((Handler) this.c).postAtFrontOfQueue(gvVar2);
    }

    public void p() {
        ((TypedArray) this.c).recycle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void q(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        workDatabase_Impl.assertNotSuspendingTransaction();
        wi1 wi1Var = (wi1) this.d;
        ii1 ii1VarA = wi1Var.a();
        if (str == null) {
            ((i90) ii1VarA).d(1);
        } else {
            ((i90) ii1VarA).e(1, str);
        }
        workDatabase_Impl.beginTransaction();
        try {
            j90 j90Var = (j90) ii1VarA;
            j90Var.f();
            workDatabase_Impl.setTransactionSuccessful();
            workDatabase_Impl.endTransaction();
            wi1Var.c(j90Var);
        } catch (Throwable th) {
            workDatabase_Impl.endTransaction();
            wi1Var.c(ii1VarA);
            throw th;
        }
    }

    public void r(View view) {
        this.d = view;
        FrameLayout frameLayout = (FrameLayout) this.b;
        yv1 yv1Var = (yv1) this.c;
        if (yv1Var == null) {
            yv1 yv1Var2 = new yv1(frameLayout.getContext(), frameLayout.getContext().getColor(R.color.anti_flash_white));
            this.c = yv1Var2;
            yv1Var = yv1Var2;
        }
        ViewParent parent = yv1Var.getParent();
        yv1 yv1Var3 = (yv1) this.c;
        if (parent == null) {
            frameLayout.addView(yv1Var3, new FrameLayout.LayoutParams(-1, -1));
        } else {
            yv1Var3.bringToFront();
        }
        view.post(new f71(7, this, view));
    }

    public void s(df dfVar) {
        f91 f91Var = new f91(17);
        dm1 dm1Var = (dm1) this.d;
        pf pfVar = (pf) this.b;
        v10 v10Var = (v10) this.c;
        av avVar = dm1Var.c;
        id idVarA = pf.a();
        idVarA.K(pfVar.a);
        idVarA.d = w11.a;
        idVarA.c = pfVar.b;
        pf pfVarJ = idVarA.j();
        p7 p7Var = new p7();
        p7Var.f = new HashMap();
        p7Var.d = Long.valueOf(dm1Var.a.i());
        p7Var.e = Long.valueOf(dm1Var.b.i());
        p7Var.b = "PLAY_BILLING_LIBRARY";
        p7Var.c = new s10(v10Var, dfVar.a.b());
        p7Var.a = null;
        avVar.b.execute(new c6(avVar, pfVarJ, f91Var, p7Var.d()));
    }

    public void t(boolean z) {
        Window window = (Window) this.d;
        if (window != null) {
            if (!z) {
                v(8192);
                return;
            } else {
                View decorView = window.getDecorView();
                decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | 8192);
                return;
            }
        }
        WindowInsetsController windowInsetsController = (WindowInsetsController) this.b;
        if (z) {
            windowInsetsController.setSystemBarsAppearance(8, 8);
        } else {
            windowInsetsController.setSystemBarsAppearance(0, 8);
        }
    }

    public void u() {
        Window window = (Window) this.d;
        if (window == null) {
            ((WindowInsetsController) this.b).setSystemBarsBehavior(2);
            return;
        }
        window.getDecorView().setTag(356039078, 2);
        v(2048);
        View decorView = window.getDecorView();
        decorView.setSystemUiVisibility(decorView.getSystemUiVisibility() | AdbProtocol.A_MAXDATA);
    }

    public void v(int i) {
        View decorView = ((Window) this.d).getDecorView();
        decorView.setSystemUiVisibility((~i) & decorView.getSystemUiVisibility());
    }

    public void w(FrameLayout.LayoutParams layoutParams, View view) {
        if (((yv1) this.c) == null) {
            return;
        }
        float width = (view.getWidth() / 2.0f) + layoutParams.leftMargin;
        float height = (view.getHeight() / 2.0f) + layoutParams.topMargin;
        yv1 yv1Var = (yv1) this.c;
        yv1Var.a = width;
        yv1Var.b = height;
        yv1Var.invalidate();
    }

    /* JADX WARN: Code duplicated, block: B:16:0x004d A[Catch: all -> 0x003d, TRY_LEAVE, TryCatch #1 {all -> 0x003d, blocks: (B:6:0x0029, B:8:0x0031, B:10:0x0039, B:13:0x003f, B:14:0x0047, B:16:0x004d), top: B:33:0x0029 }] */
    public void y(int i, String str) {
        AtomicInteger atomicInteger = (AtomicInteger) this.d;
        ReentrantReadWriteLock reentrantReadWriteLock = (ReentrantReadWriteLock) this.b;
        reentrantReadWriteLock.readLock().lock();
        try {
            HashMap map = (HashMap) this.c;
            qk2 qk2Var = (qk2) map.get(str);
            if (qk2Var != null) {
                if (!qk2Var.a(i)) {
                    atomicInteger.incrementAndGet();
                }
                reentrantReadWriteLock.readLock().unlock();
                return;
            }
            reentrantReadWriteLock.readLock().unlock();
            reentrantReadWriteLock.writeLock().lock();
            try {
                qk2 qk2Var2 = (qk2) map.get(str);
                if (qk2Var2 != null) {
                    if (!qk2Var2.a(i)) {
                        atomicInteger.incrementAndGet();
                    }
                } else if (map.size() >= 256) {
                    atomicInteger.incrementAndGet();
                } else {
                    qk2Var2 = new qk2();
                    map.put(str, qk2Var2);
                    if (!qk2Var2.a(i)) {
                        atomicInteger.incrementAndGet();
                    }
                }
            } finally {
                reentrantReadWriteLock.writeLock().unlock();
            }
        } catch (Throwable th) {
            reentrantReadWriteLock.readLock().unlock();
            throw th;
        }
    }

    public boolean z() {
        return (((Activity) this.b).getResources().getConfiguration().uiMode & 48) == 32;
    }

    public /* synthetic */ va1(int i, Object obj, Object obj2, Object obj3) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
    }

    public va1(Activity activity) {
        this.a = 18;
        this.d = null;
        this.b = activity;
        this.c = (WindowManager) activity.getSystemService("window");
    }

    public va1(String str, String str2, Object obj) {
        this.a = 21;
        Objects.requireNonNull(str, "sectionName cannot be null");
        this.b = str;
        Objects.requireNonNull(str2, "optionName cannot be null");
        this.c = str2;
        Objects.requireNonNull(obj, "value cannot be null");
        this.d = obj;
    }

    public va1(WorkDatabase_Impl workDatabase_Impl, int i) {
        this.a = i;
        int i2 = 2;
        int i3 = 0;
        switch (i) {
            case 13:
                this.b = workDatabase_Impl;
                new AtomicBoolean(false);
                this.c = new wi1(workDatabase_Impl, 1);
                this.d = new wi1(workDatabase_Impl, i2);
                break;
            default:
                this.b = workDatabase_Impl;
                this.c = new wv(workDatabase_Impl, i2);
                this.d = new wi1(workDatabase_Impl, i3);
                break;
        }
    }

    public va1(on0 on0Var) {
        this.a = 1;
        this.b = new a(on0Var);
        this.c = new Handler();
    }

    public va1(FrameLayout frameLayout) {
        this.a = 14;
        this.b = frameLayout;
    }

    public va1(pf pfVar, v10 v10Var, e32 e32Var, dm1 dm1Var) {
        this.a = 5;
        this.b = pfVar;
        this.c = v10Var;
        this.d = dm1Var;
    }

    public va1(ExecutorService executorService) {
        this.a = 12;
        this.c = new Handler(Looper.getMainLooper());
        this.d = new nu1(this);
        this.b = new qc1(executorService);
    }

    public va1(kr1 kr1Var, jr1 jr1Var, c0 c0Var) {
        this.a = 9;
        kr1Var.getClass();
        c0Var.getClass();
        this.b = kr1Var;
        this.c = jr1Var;
        this.d = c0Var;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public va1(kr1 kr1Var, jr1 jr1Var) {
        this(kr1Var, jr1Var, fr.c);
        this.a = 9;
        kr1Var.getClass();
    }

    public va1(Context context, TypedArray typedArray) {
        this.a = 3;
        this.b = context;
        this.c = typedArray;
    }

    public va1(Context context, LocationManager locationManager) {
        this.a = 8;
        this.d = new qm1();
        this.b = context;
        this.c = locationManager;
    }

    public va1(jm1 jm1Var, id idVar, gm1 gm1Var) {
        this.a = 7;
        this.d = jm1Var;
        this.b = idVar;
        this.c = gm1Var;
    }

    public va1(Window window, rc0 rc0Var) {
        this.a = 11;
        this.b = window.getInsetsController();
        this.c = rc0Var;
        this.d = window;
    }
}
