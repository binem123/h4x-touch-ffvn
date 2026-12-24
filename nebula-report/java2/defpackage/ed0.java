package defpackage;

import ads_mobile_sdk.yw1;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.Signature;
import android.content.pm.SigningInfo;
import android.graphics.Path;
import android.webkit.WebView;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.Provider;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class ed0 implements oq, vs1, b20, jr1, zm0, o11, k21, c31, dc2, ki2, s02 {
    public static ed0 b;
    public static final /* synthetic */ ed0 c = new ed0(1);
    public static final String[] d = new String[0];
    public static final ed0 e = new ed0(3);
    public static final ed0 f = new ed0(4);
    public static ed0 g;
    public final /* synthetic */ int a;

    public ed0(d31 d31Var, int i) {
        this.a = 26;
    }

    public static Path i(float f2, float f3, float f4, float f5) {
        Path path = new Path();
        path.moveTo(f2, f3);
        path.lineTo(f4, f5);
        return path;
    }

    public static final boolean l(PackageInfo packageInfo) {
        ApplicationInfo applicationInfo;
        am2 am2Var;
        int i;
        if (packageInfo != null) {
            boolean z = (("com.android.vending".equals(packageInfo.packageName) || "com.google.android.gms".equals(packageInfo.packageName)) && ((applicationInfo = packageInfo.applicationInfo) == null || (applicationInfo.flags & 129) == 0)) ? false : true;
            try {
                am2 am2Var2 = z ? st2.c : st2.b;
                SigningInfo signingInfo = packageInfo.signingInfo;
                if (signingInfo == null || signingInfo.hasMultipleSigners() || signingInfo.getSigningCertificateHistory() == null) {
                    il2 il2Var = tl2.b;
                    am2Var = am2.e;
                } else {
                    il2 il2Var2 = tl2.b;
                    Object[] objArrCopyOf = new Object[4];
                    Signature[] signingCertificateHistory = signingInfo.getSigningCertificateHistory();
                    int length = signingCertificateHistory.length;
                    int i2 = 0;
                    int i3 = 0;
                    while (i2 < length) {
                        byte[] byteArray = signingCertificateHistory[i2].toByteArray();
                        byteArray.getClass();
                        int length2 = objArrCopyOf.length;
                        int i4 = i3 + 1;
                        if (i4 < 0) {
                            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
                        }
                        if (i4 <= length2) {
                            i = length2;
                        } else {
                            i = (length2 >> 1) + length2 + 1;
                            if (i < i4) {
                                int iHighestOneBit = Integer.highestOneBit(i3);
                                i = iHighestOneBit + iHighestOneBit;
                            }
                            if (i < 0) {
                                i = Integer.MAX_VALUE;
                            }
                        }
                        if (i > length2) {
                            objArrCopyOf = Arrays.copyOf(objArrCopyOf, i);
                        }
                        objArrCopyOf[i3] = byteArray;
                        i2++;
                        i3 = i4;
                    }
                    am2Var = i3 == 0 ? am2.e : new am2(i3, objArrCopyOf);
                }
                if (am2Var.isEmpty()) {
                    throw new IllegalArgumentException("Unable to obtain package certificate history.");
                }
                tl2 tl2VarF = am2Var.f();
                int size = tl2VarF.size();
                int i5 = 0;
                while (i5 < size) {
                    byte[] bArr = (byte[]) tl2VarF.get(i5);
                    il2 il2VarI = am2Var2.listIterator(0);
                    do {
                        int i6 = i5 + 1;
                        if (!il2VarI.hasNext()) {
                            i5 = i6;
                        }
                    } while (!Arrays.equals(bArr, (byte[]) il2VarI.next()));
                    return true;
                }
            } catch (IllegalArgumentException unused) {
                if ((z ? m(packageInfo, st2.a) : m(packageInfo, st2.a[0])) == null) {
                    return false;
                }
            }
        }
        return false;
    }

    public static ct2 m(PackageInfo packageInfo, ct2... ct2VarArr) {
        Signature[] signatureArr = packageInfo.signatures;
        if (signatureArr == null || signatureArr.length != 1) {
            return null;
        }
        ht2 ht2Var = new ht2(packageInfo.signatures[0].toByteArray());
        for (int i = 0; i < ct2VarArr.length; i++) {
            if (ct2VarArr[i].equals(ht2Var)) {
                return ct2VarArr[i];
            }
        }
        return null;
    }

    @Override // defpackage.dc2
    public Object a(int i) {
        yw1 yw1VarA = yw1.a(i);
        return yw1VarA == null ? yw1.F2 : yw1VarA;
    }

    @Override // defpackage.jr1
    public hr1 b(Class cls) {
        return new e80(true);
    }

    @Override // defpackage.vs1
    public String[] c() {
        return d;
    }

    @Override // defpackage.vs1
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.vs1
    public void d(ys1 ys1Var, t5 t5Var) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.zm0
    public void e(Exception exc) {
        synchronized (xm0.a) {
            xm0.e = false;
        }
        xm0.b(new ya0(4, cn0.m, (String) xm0.c().c, cn0.e(), exc.getMessage() != null ? exc.getMessage() : exc.getClass().getSimpleName()));
    }

    @Override // defpackage.b20
    public Object f(String str, Provider provider) {
        switch (this.a) {
            case 10:
                return provider == null ? KeyFactory.getInstance(str) : KeyFactory.getInstance(str, provider);
            default:
                return provider == null ? MessageDigest.getInstance(str) : MessageDigest.getInstance(str, provider);
        }
    }

    @Override // defpackage.zm0
    public void g(int i, String str) {
        synchronized (xm0.a) {
            xm0.e = false;
        }
        xm0.b(new ya0(3, i, str, cn0.e(), (String) null));
    }

    @Override // defpackage.c31
    public Object get() {
        z51 z51Var = new z51(24);
        HashMap map = new HashMap();
        Set set = Collections.EMPTY_SET;
        if (set == null) {
            cw1.o("Null flags");
            return null;
        }
        map.put(w11.a, new of(30000L, 86400000L, set));
        if (set == null) {
            cw1.o("Null flags");
            return null;
        }
        map.put(w11.c, new of(1000L, 86400000L, set));
        if (set == null) {
            cw1.o("Null flags");
            return null;
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(ta1.b)));
        if (setUnmodifiableSet == null) {
            cw1.o("Null flags");
            return null;
        }
        map.put(w11.b, new of(86400000L, 86400000L, setUnmodifiableSet));
        if (map.keySet().size() >= w11.values().length) {
            new HashMap();
            return new nf(z51Var, map);
        }
        cw1.t("Not all priorities have been configured");
        return null;
    }

    @Override // defpackage.vs1
    public ProfileStoreBoundaryInterface getProfileStore() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.vs1
    public StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.vs1
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.k21
    public void j(int i, Object obj) {
        if (i == 6 || i == 7 || i == 8) {
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006f  */
    /* JADX WARN: Code duplicated, block: B:37:0x0098  */
    /* JADX WARN: Code duplicated, block: B:39:0x009b  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:? A[LOOP:0: B:25:0x0069->B:45:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x0089 -> B:25:0x0069). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x008c -> B:25:0x0069). Please report as a decompilation issue!!! */
    public Object k(List list, cf1 cf1Var, eq eqVar) throws Throwable {
        zt ztVar;
        List list2;
        Iterator it;
        k51 k51Var;
        Throwable th;
        o90 o90Var;
        if (eqVar instanceof zt) {
            ztVar = (zt) eqVar;
            int i = ztVar.x;
            if ((i & Integer.MIN_VALUE) != 0) {
                ztVar.x = i - Integer.MIN_VALUE;
            } else {
                ztVar = new zt(this, eqVar);
            }
        } else {
            ztVar = new zt(this, eqVar);
        }
        Object obj = ztVar.v;
        int i2 = ztVar.x;
        dq dqVar = null;
        Object obj2 = ar.a;
        if (i2 == 0) {
            ih0.E(obj);
            ArrayList arrayList = new ArrayList();
            bu buVar = new bu(list, arrayList, dqVar, 0);
            ztVar.t = arrayList;
            ztVar.x = 1;
            if (cf1Var.a(buVar, ztVar) != obj2) {
                list2 = arrayList;
            }
            return obj2;
        }
        if (i2 == 1) {
            list2 = (List) ztVar.t;
            ih0.E(obj);
        } else {
            if (i2 != 2) {
                cw1.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            it = ztVar.u;
            k51Var = (k51) ztVar.t;
            try {
                ih0.E(obj);
            } catch (Throwable th2) {
                Object obj3 = k51Var.a;
                if (obj3 == null) {
                    k51Var.a = th2;
                } else {
                    s42.e((Throwable) obj3, th2);
                }
            }
        }
        while (it.hasNext()) {
            o90Var = (o90) it.next();
            ztVar.t = k51Var;
            ztVar.u = it;
            ztVar.x = 2;
            if (o90Var.invoke(ztVar) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) k51Var.a;
        if (th == null) {
            return mo1.a;
        }
        throw th;
        k51 k51Var2 = new k51();
        it = list2.iterator();
        k51Var = k51Var2;
        while (it.hasNext()) {
            o90Var = (o90) it.next();
            ztVar.t = k51Var;
            ztVar.u = it;
            ztVar.x = 2;
            if (o90Var.invoke(ztVar) == obj2) {
                return obj2;
            }
        }
        th = (Throwable) k51Var.a;
        if (th == null) {
            return mo1.a;
        }
        throw th;
    }

    public String toString() {
        switch (this.a) {
            case 7:
                StringBuilder sb = new StringBuilder("CharMatcher.is('");
                char[] cArr = new char[6];
                cArr[0] = '\\';
                cArr[1] = 'u';
                cArr[2] = 0;
                cArr[3] = 0;
                cArr[4] = 0;
                cArr[5] = 0;
                int i = 10;
                int i2 = 0;
                while (i2 < 4) {
                    cArr[5 - i2] = "0123456789ABCDEF".charAt(i & 15);
                    i2++;
                    i = 0;
                }
                sb.append(String.copyValueOf(cArr));
                sb.append("')");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public /* synthetic */ ed0(int i) {
        this.a = i;
    }

    public ed0(p11 p11Var, z51 z51Var) {
        this.a = 18;
    }

    @Override // defpackage.s02
    public byte[] a(byte[] bArr, int i, int i2) {
        byte[] bArr2 = new byte[i2];
        System.arraycopy(bArr, i, bArr2, 0, i2);
        return bArr2;
    }

    public ed0(k kVar) {
        this.a = 20;
    }
}
