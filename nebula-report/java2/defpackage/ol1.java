package defpackage;

import android.R;
import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.SparseArray;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import androidx.fragment.app.a;
import androidx.viewpager2.widget.ViewPager2;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class ol1 implements lk, rj1, c31 {
    public static ol1 f;
    public final /* synthetic */ int a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public ol1(Typeface typeface, lv0 lv0Var) {
        int i;
        int i2;
        int i3;
        int i4;
        this.a = 12;
        this.e = typeface;
        this.b = lv0Var;
        this.d = new mv0(1024);
        int iA = lv0Var.a(6);
        if (iA != 0) {
            int i5 = iA + lv0Var.a;
            i = ((ByteBuffer) lv0Var.d).getInt(((ByteBuffer) lv0Var.d).getInt(i5) + i5);
        } else {
            i = 0;
        }
        this.c = new char[i * 2];
        int iA2 = lv0Var.a(6);
        if (iA2 != 0) {
            int i6 = iA2 + lv0Var.a;
            i2 = ((ByteBuffer) lv0Var.d).getInt(((ByteBuffer) lv0Var.d).getInt(i6) + i6);
        } else {
            i2 = 0;
        }
        for (int i7 = 0; i7 < i2; i7++) {
            co1 co1Var = new co1(this, i7);
            kv0 kv0VarB = co1Var.b();
            int iA3 = kv0VarB.a(4);
            Character.toChars(iA3 != 0 ? ((ByteBuffer) kv0VarB.d).getInt(iA3 + kv0VarB.a) : 0, (char[]) this.c, i7 * 2);
            kv0 kv0VarB2 = co1Var.b();
            int iA4 = kv0VarB2.a(16);
            if (iA4 != 0) {
                int i8 = iA4 + kv0VarB2.a;
                i3 = ((ByteBuffer) kv0VarB2.d).getInt(((ByteBuffer) kv0VarB2.d).getInt(i8) + i8);
            } else {
                i3 = 0;
            }
            if (!(i3 > 0)) {
                cw1.h("invalid metadata codepoint length");
                throw null;
            }
            mv0 mv0Var = (mv0) this.d;
            kv0 kv0VarB3 = co1Var.b();
            int iA5 = kv0VarB3.a(16);
            if (iA5 != 0) {
                int i9 = iA5 + kv0VarB3.a;
                i4 = ((ByteBuffer) kv0VarB3.d).getInt(((ByteBuffer) kv0VarB3.d).getInt(i9) + i9);
            } else {
                i4 = 0;
            }
            mv0Var.a(co1Var, 0, i4 - 1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static synchronized ol1 t(Context context, va1 va1Var) {
        ol1 ol1Var;
        ol1Var = f;
        if (ol1Var == null) {
            ol1Var = new ol1(0, (boolean) (0 == true ? 1 : 0));
            Context applicationContext = context.getApplicationContext();
            ol1Var.b = new lh(applicationContext, va1Var);
            ol1Var.c = new mh(applicationContext, va1Var);
            ol1Var.d = new zx0(applicationContext, va1Var);
            ol1Var.e = new eh1(applicationContext, va1Var);
            f = ol1Var;
        }
        return ol1Var;
    }

    public void A(int i) throws GeneralSecurityException {
        if (i != 12 && i != 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; acceptable values have 12 or 16 bytes", Integer.valueOf(i)));
        }
        this.c = Integer.valueOf(i);
    }

    public void B(int i) {
        switch (this.a) {
            case 2:
                if (i != 16 && i != 24 && i != 32) {
                    throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
                }
                this.b = Integer.valueOf(i);
                return;
            default:
                if (i != 16 && i != 24 && i != 32) {
                    throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
                }
                this.b = Integer.valueOf(i);
                return;
        }
    }

    public void C() {
        switch (this.a) {
            case 2:
                this.d = 16;
                break;
            default:
                this.d = 16;
                break;
        }
    }

    public void D() {
        int iC;
        sr1 sr1Var = (sr1) this.c;
        sr1 sr1Var2 = (sr1) this.b;
        ViewPager2 viewPager2 = (ViewPager2) this.e;
        int i = R.id.accessibilityActionPageLeft;
        ar1.f(viewPager2, R.id.accessibilityActionPageLeft);
        ar1.d(viewPager2, 0);
        ar1.f(viewPager2, R.id.accessibilityActionPageRight);
        ar1.d(viewPager2, 0);
        ar1.f(viewPager2, R.id.accessibilityActionPageUp);
        ar1.d(viewPager2, 0);
        ar1.f(viewPager2, R.id.accessibilityActionPageDown);
        ar1.d(viewPager2, 0);
        if (viewPager2.getAdapter() == null || (iC = viewPager2.getAdapter().c()) == 0 || !viewPager2.r) {
            return;
        }
        if (viewPager2.getOrientation() != 0) {
            if (viewPager2.d < iC - 1) {
                ar1.g(viewPager2, new m2(R.id.accessibilityActionPageDown), sr1Var2);
            }
            if (viewPager2.d > 0) {
                ar1.g(viewPager2, new m2(R.id.accessibilityActionPageUp), sr1Var);
                return;
            }
            return;
        }
        boolean z = viewPager2.g.C() == 1;
        int i2 = z ? 16908360 : 16908361;
        if (z) {
            i = 16908361;
        }
        if (viewPager2.d < iC - 1) {
            ar1.g(viewPager2, new m2(i2), sr1Var2);
        }
        if (viewPager2.d > 0) {
            ar1.g(viewPager2, new m2(i), sr1Var);
        }
    }

    public void a(n70 n70Var) {
        if (((ArrayList) this.b).contains(n70Var)) {
            kz.k(n70Var, "Fragment already added: ");
            return;
        }
        synchronized (((ArrayList) this.b)) {
            ((ArrayList) this.b).add(n70Var);
        }
        n70Var.k = true;
    }

    public void b(bx0 bx0Var) {
        if (((LinkedHashSet) this.e).add(bx0Var)) {
            ((cx0) this.c).a(this, bx0Var, -1);
        }
    }

    public void c(az0 az0Var, int i) {
        if (i != 1 && i != 0) {
            cw1.n(yw1.k(i, "Unsupported priority value: "));
        } else if (((LinkedHashSet) this.e).add(az0Var)) {
            ((cx0) this.c).a(this, az0Var, i);
        }
    }

    public void d(int i, long j, d3 d3Var) {
        if (((Drawable) this.d) == null) {
            return;
        }
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        Drawable drawable = (Drawable) this.d;
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(drawable.getLevel(), i);
        this.e = valueAnimatorOfInt;
        valueAnimatorOfInt.setDuration(j);
        ((ValueAnimator) this.e).setInterpolator(new DecelerateInterpolator(1.5f));
        ((ValueAnimator) this.e).addUpdateListener(new yv(1, drawable));
        if (d3Var != null) {
            ((ValueAnimator) this.e).addListener(new uw(d3Var, 0));
        }
        ((ValueAnimator) this.e).start();
    }

    public k7 e() throws GeneralSecurityException {
        rc0 rc0Var;
        tj tjVarB;
        q7 q7Var = (q7) this.b;
        if (q7Var == null) {
            cw1.v("Cannot build without parameters");
            return null;
        }
        rc0 rc0Var2 = (rc0) this.c;
        if (rc0Var2 == null || (rc0Var = (rc0) this.d) == null) {
            cw1.v("Cannot build without key material");
            return null;
        }
        if (q7Var.a != ((tj) rc0Var2.b).a.length) {
            cw1.v("AES key size mismatch");
            return null;
        }
        if (q7Var.b != ((tj) rc0Var.b).a.length) {
            cw1.v("HMAC key size mismatch");
            return null;
        }
        if (q7Var.a() && ((Integer) this.e) == null) {
            cw1.v("Cannot create key without ID requirement with parameters with ID requirement");
            return null;
        }
        if (!((q7) this.b).a() && ((Integer) this.e) != null) {
            cw1.v("Cannot create key with ID requirement with parameters without ID requirement");
            return null;
        }
        c7 c7Var = ((q7) this.b).e;
        if (c7Var == c7.n) {
            tjVarB = yz0.a;
        } else if (c7Var == c7.m) {
            tjVarB = yz0.a(((Integer) this.e).intValue());
        } else {
            if (c7Var != c7.l) {
                cw1.t("Unknown AesCtrHmacAeadParameters.Variant: ".concat(String.valueOf(c7Var)));
                return null;
            }
            tjVarB = yz0.b(((Integer) this.e).intValue());
        }
        return new k7((q7) this.b, (rc0) this.c, (rc0) this.d, tjVarB, (Integer) this.e);
    }

    public g8 f() throws GeneralSecurityException {
        Integer num = (Integer) this.b;
        if (num == null) {
            cw1.v("Key size is not set");
            return null;
        }
        if (((Integer) this.c) == null) {
            cw1.v("IV size is not set");
            return null;
        }
        if (((c7) this.e) == null) {
            cw1.v("Variant is not set");
            return null;
        }
        if (((Integer) this.d) != null) {
            return new g8(num.intValue(), ((Integer) this.c).intValue(), ((Integer) this.d).intValue(), (c7) this.e);
        }
        cw1.v("Tag size is not set");
        return null;
    }

    public r8 g() {
        Integer num = (Integer) this.b;
        if (num == null) {
            cw1.v("Key size is not set");
            return null;
        }
        if (((c7) this.e) == null) {
            cw1.v("Variant is not set");
            return null;
        }
        if (((Integer) this.c) == null) {
            cw1.v("IV size is not set");
            return null;
        }
        if (((Integer) this.d) != null) {
            return new r8(num.intValue(), ((Integer) this.c).intValue(), ((Integer) this.d).intValue(), (c7) this.e);
        }
        cw1.v("Tag size is not set");
        return null;
    }

    @Override // defpackage.c31
    public Object get() {
        return new ol1((Executor) ((c31) this.b).get(), (x91) ((c31) this.c).get(), (id) ((va1) this.d).get(), (x91) ((c31) this.e).get(), 20);
    }

    public ez h() {
        c7 c7Var = c7.C;
        c7 c7Var2 = (c7) this.b;
        if (c7Var2 == null) {
            cw1.v("signature encoding is not set");
            return null;
        }
        dz dzVar = (dz) this.c;
        if (dzVar == null) {
            cw1.v("EC curve type is not set");
            return null;
        }
        c7 c7Var3 = (c7) this.d;
        if (c7Var3 == null) {
            cw1.v("hash type is not set");
            return null;
        }
        c7 c7Var4 = (c7) this.e;
        if (c7Var4 == null) {
            cw1.v("variant is not set");
            return null;
        }
        if (dzVar == dz.c && c7Var3 != c7.A) {
            cw1.v("NIST_P256 requires SHA256");
            return null;
        }
        if (dzVar == dz.d && c7Var3 != c7.B && c7Var3 != c7Var) {
            cw1.v("NIST_P384 requires SHA384 or SHA512");
            return null;
        }
        if (dzVar != dz.e || c7Var3 == c7Var) {
            return new ez(c7Var2, dzVar, c7Var3, c7Var4);
        }
        cw1.v("NIST_P521 requires SHA512");
        return null;
    }

    public pe0 i() {
        Integer num = (Integer) this.b;
        if (num == null) {
            cw1.v("key size is not set");
            return null;
        }
        if (((Integer) this.c) == null) {
            cw1.v("tag size is not set");
            return null;
        }
        if (((oe0) this.d) == null) {
            cw1.v("hash type is not set");
            return null;
        }
        if (((c7) this.e) == null) {
            cw1.v("variant is not set");
            return null;
        }
        if (num.intValue() < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; must be at least 16 bytes", (Integer) this.b));
        }
        Integer num2 = (Integer) this.c;
        int iIntValue = num2.intValue();
        oe0 oe0Var = (oe0) this.d;
        if (iIntValue < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", num2));
        }
        if (oe0Var == oe0.b) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num2));
            }
        } else if (oe0Var == oe0.c) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num2));
            }
        } else if (oe0Var == oe0.d) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num2));
            }
        } else if (oe0Var == oe0.e) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num2));
            }
        } else {
            if (oe0Var != oe0.f) {
                cw1.v("unknown hash type; must be SHA256, SHA384 or SHA512");
                return null;
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num2));
            }
        }
        return new pe0(((Integer) this.b).intValue(), ((Integer) this.c).intValue(), (c7) this.e, (oe0) this.d);
    }

    public void j(Object obj, ArrayList arrayList, HashSet hashSet) {
        if (arrayList.contains(obj)) {
            return;
        }
        if (hashSet.contains(obj)) {
            throw new RuntimeException("This graph contains cyclic dependencies");
        }
        hashSet.add(obj);
        ArrayList arrayList2 = (ArrayList) ((re1) this.c).get(obj);
        if (arrayList2 != null) {
            int size = arrayList2.size();
            for (int i = 0; i < size; i++) {
                j(arrayList2.get(i), arrayList, hashSet);
            }
        }
        hashSet.remove(obj);
        arrayList.add(obj);
    }

    @Override // defpackage.rj1
    public void k() {
        ((jm1) this.e).d.e();
    }

    public void l() {
        ValueAnimator valueAnimator = (ValueAnimator) this.e;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.e = null;
        }
        Dialog dialog = (Dialog) this.c;
        if (dialog != null && dialog.isShowing()) {
            try {
                ((Dialog) this.c).dismiss();
            } catch (IllegalArgumentException unused) {
            }
        }
        this.c = null;
        this.d = null;
    }

    public void m(bx0 bx0Var, zw0 zw0Var) {
        cx0 cx0Var = (cx0) this.c;
        if (cx0Var.g != 0) {
            return;
        }
        cx0Var.f = cx0Var.c(-1);
        cx0Var.g = -1;
        cx0Var.h = bx0Var;
        if (zw0Var != null) {
            cx0Var.a.f(new ex0(zw0Var));
        }
    }

    public n70 n(String str) {
        a aVar = (a) ((HashMap) this.c).get(str);
        if (aVar != null) {
            return aVar.c;
        }
        return null;
    }

    public n70 o(String str) {
        for (a aVar : ((HashMap) this.c).values()) {
            if (aVar != null) {
                n70 n70VarO = aVar.c;
                if (!str.equals(n70VarO.e)) {
                    n70VarO = n70VarO.t.c.o(str);
                }
                if (n70VarO != null) {
                    return n70VarO;
                }
            }
        }
        return null;
    }

    @Override // defpackage.lk
    public void onCancel() {
        switch (this.a) {
            case 6:
                View view = (View) this.b;
                view.clearAnimation();
                ((ViewGroup) this.c).endViewTransition(view);
                ((hv) this.d).k();
                if (c80.F(2)) {
                    Objects.toString((tf1) this.e);
                }
                break;
            default:
                ArrayList arrayList = ((gm1) this.b).g;
                jj1 jj1Var = (jj1) this.c;
                arrayList.remove(jj1Var);
                jm1 jm1Var = (jm1) this.e;
                jm1Var.d.e();
                jm1Var.a();
                ((id) this.d).H(jj1Var);
                break;
        }
    }

    public yh1 p(x3 x3Var) {
        ArrayList arrayList = (ArrayList) this.d;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            yh1 yh1Var = (yh1) arrayList.get(i);
            if (yh1Var != null && yh1Var.b == x3Var) {
                return yh1Var;
            }
        }
        yh1 yh1Var2 = new yh1((Context) this.c, x3Var);
        arrayList.add(yh1Var2);
        return yh1Var2;
    }

    public ArrayList q() {
        ArrayList arrayList = new ArrayList();
        for (a aVar : ((HashMap) this.c).values()) {
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    public ArrayList r() {
        ArrayList arrayList = new ArrayList();
        for (a aVar : ((HashMap) this.c).values()) {
            if (aVar != null) {
                arrayList.add(aVar.c);
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public List s() {
        ArrayList arrayList;
        if (((ArrayList) this.b).isEmpty()) {
            return Collections.EMPTY_LIST;
        }
        synchronized (((ArrayList) this.b)) {
            arrayList = new ArrayList((ArrayList) this.b);
        }
        return arrayList;
    }

    public void u(a aVar) {
        n70 n70Var = aVar.c;
        String str = n70Var.e;
        HashMap map = (HashMap) this.c;
        if (map.get(str) != null) {
            return;
        }
        map.put(n70Var.e, aVar);
        if (c80.F(2)) {
            n70Var.toString();
        }
    }

    public void v(a aVar) {
        n70 n70Var = aVar.c;
        if (n70Var.A) {
            ((e80) this.e).d(n70Var);
        }
        if (((a) ((HashMap) this.c).put(n70Var.e, null)) != null && c80.F(2)) {
            n70Var.toString();
        }
    }

    public void w(ue1 ue1Var) throws Throwable {
        Object objMo1trySendJP2dKIU = ((ij) this.d).mo1trySendJP2dKIU(ue1Var);
        if (objMo1trySendJP2dKIU instanceof tl) {
            Throwable th = ((tl) objMo1trySendJP2dKIU).a;
            if (th != null) {
                throw th;
            }
            throw new wm("Channel was closed normally");
        }
        if (objMo1trySendJP2dKIU instanceof ul) {
            cw1.t("Check failed.");
        } else if (((AtomicInteger) this.e).getAndIncrement() == 0) {
            bw1.o((zq) this.b, null, new rl(this, (dq) null, 2), 3);
        }
    }

    public boolean x(x3 x3Var, MenuItem menuItem) {
        return ((ActionMode.Callback) this.b).onActionItemClicked(p(x3Var), new qu0((Context) this.c, (di1) menuItem));
    }

    public boolean y(x3 x3Var, ju0 ju0Var) {
        ActionMode.Callback callback = (ActionMode.Callback) this.b;
        yh1 yh1VarP = p(x3Var);
        re1 re1Var = (re1) this.e;
        Menu cv0Var = (Menu) re1Var.get(ju0Var);
        if (cv0Var == null) {
            cv0Var = new cv0((Context) this.c, ju0Var);
            re1Var.put(ju0Var, cv0Var);
        }
        return callback.onCreateActionMode(yh1VarP, cv0Var);
    }

    public void z() {
        this.c = 12;
    }

    public /* synthetic */ ol1(Object obj, Object obj2, Object obj3, Object obj4, int i) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
        this.d = obj3;
        this.e = obj4;
    }

    public ol1(zr zrVar) {
        this.a = 5;
        ur urVar = ur.a;
        this.b = new AtomicReference(urVar);
        this.c = new AtomicReference(urVar);
        this.d = new AtomicReference(vr.a);
        this.e = zrVar;
    }

    public ol1(ra raVar) {
        this.a = 7;
        this.b = raVar;
    }

    public ol1(zq zqVar, ve1 ve1Var, we1 we1Var) {
        this.a = 15;
        this.b = zqVar;
        this.c = we1Var;
        this.d = wg2.a(Integer.MAX_VALUE, null, null, 6);
        this.e = new AtomicInteger(0);
        aj0 aj0Var = (aj0) zqVar.d().get(z51.c);
        if (aj0Var == null) {
            return;
        }
        aj0Var.i(new qe1(ve1Var, this));
    }

    public ol1(int i) {
        this.a = i;
        switch (i) {
            case 10:
                this.b = new ArrayList();
                this.c = new HashMap();
                this.d = new HashMap();
                break;
            case 14:
                this.b = new HashMap();
                this.c = new HashMap();
                this.d = new HashMap();
                this.e = new HashMap();
                break;
            case 17:
                this.b = new zd(0);
                this.c = new SparseArray();
                this.d = new kq0();
                this.e = new zd(0);
                break;
            default:
                this.b = new c12(10);
                this.c = new re1(0);
                this.d = new ArrayList();
                this.e = new HashSet();
                break;
        }
    }

    public ol1(t5 t5Var) {
        this.a = 13;
        this.b = t5Var;
        this.c = new cx0();
        new LinkedHashSet();
        this.d = new LinkedHashSet();
        this.e = new LinkedHashSet();
    }

    public ol1(sc1 sc1Var) {
        this.a = 14;
        this.b = new HashMap(sc1Var.a);
        this.c = new HashMap(sc1Var.b);
        this.d = new HashMap(sc1Var.c);
        this.e = new HashMap(sc1Var.d);
    }

    public /* synthetic */ ol1(int i, boolean z) {
        this.a = i;
    }

    public ol1(jm1 jm1Var, gm1 gm1Var, jj1 jj1Var, id idVar) {
        this.a = 18;
        this.e = jm1Var;
        this.b = gm1Var;
        this.c = jj1Var;
        this.d = idVar;
    }

    public ol1(Context context, ActionMode.Callback callback) {
        this.a = 16;
        this.c = context;
        this.b = callback;
        this.d = new ArrayList();
        this.e = new re1(0);
    }

    public ol1(ViewPager2 viewPager2) {
        this.a = 19;
        this.e = viewPager2;
        this.b = new sr1(this, 0);
        this.c = new sr1(this, 1);
    }
}
