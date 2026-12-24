package defpackage;

import ads_mobile_sdk.ck3;
import ads_mobile_sdk.pv1;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.content.res.AssetFileDescriptor;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.os.Build;
import android.os.ParcelFileDescriptor;
import android.util.SparseArray;
import android.util.TypedValue;
import android.widget.EdgeEffect;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class eu {
    public static final l01 a = new l01(q7.class, new k(19));
    public static final j01 b = new j01("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", new k(20));
    public static final wk0 c = new wk0(k7.class, new k(21));
    public static final uk0 d = new uk0("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", new k(22));
    public static final float[] e = {1.6f, 2.4f, 3.7f, 5.0f};
    public static final float[] f = {5.0f, 2.0f, 1.0f, 1.0f};
    public static final float[] g = {50.0f, 2.0f, 1.0f, 1.0f};
    public static final a61 h = new a61();
    public static final jw1 i = new jw1(8);
    public static final jw1 j = new jw1(29);
    public static final Object k = new Object();
    public static int l = 0;
    public static boolean m = false;
    public static int n = 2;

    public static c7 A(c7 c7Var) throws GeneralSecurityException {
        c7 c7Var2 = c7.m;
        if (c7Var == c7.k0) {
            return c7.l;
        }
        if (c7Var == c7.n0 || c7Var == c7.l0) {
            return c7Var2;
        }
        if (c7Var == c7.m0) {
            return c7.n;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(c7Var)));
    }

    public static final xo1 B(m90 m90Var) {
        z51 z51Var = z51.d;
        xo1 xo1Var = new xo1();
        xo1Var.a = m90Var;
        xo1Var.b = z51Var;
        return xo1Var;
    }

    public static String C(Context context, zr zrVar, String str) {
        int i2;
        StringBuilder sb = new StringBuilder();
        if (zrVar != zr.CRONET_SOURCE_PLATFORM || on2.i0(context).getBoolean("android.net.http.UseLegacyDefaultUserAgent", false)) {
            sb.append(context.getPackageName());
            sb.append('/');
            synchronized (k) {
                i2 = l;
                if (i2 == 0) {
                    try {
                        i2 = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).versionCode;
                        l = i2;
                    } catch (PackageManager.NameNotFoundException unused) {
                        throw new IllegalStateException("Cannot determine package version");
                    }
                }
            }
            sb.append(i2);
        } else {
            sb.append("AndroidHttpClient");
        }
        sb.append(" (Linux; U; Android ");
        sb.append(Build.VERSION.RELEASE);
        sb.append("; ");
        sb.append(Locale.getDefault().toString());
        String str2 = Build.MODEL;
        if (str2.length() > 0) {
            sb.append("; ");
            sb.append(str2);
        }
        String str3 = Build.ID;
        if (str3.length() > 0) {
            sb.append("; Build/");
            sb.append(str3);
        }
        sb.append("; Cronet/");
        sb.append(str);
        sb.append(')');
        return sb.toString();
    }

    public static String D(String str, Object... objArr) {
        int length;
        int iIndexOf;
        StringBuilder sb = new StringBuilder(str.length() + (objArr.length * 16));
        int i2 = 0;
        int i3 = 0;
        while (true) {
            length = objArr.length;
            if (i2 >= length || (iIndexOf = str.indexOf("%s", i3)) == -1) {
                break;
            }
            sb.append((CharSequence) str, i3, iIndexOf);
            sb.append(E(objArr[i2]));
            i3 = iIndexOf + 2;
            i2++;
        }
        sb.append((CharSequence) str, i3, str.length());
        if (i2 < length) {
            String str2 = " [";
            while (i2 < objArr.length) {
                sb.append(str2);
                sb.append(E(objArr[i2]));
                i2++;
                str2 = ", ";
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static String E(Object obj) {
        if (obj == null) {
            return "null";
        }
        try {
            return obj.toString();
        } catch (Exception e2) {
            String name = obj.getClass().getName();
            String hexString = Integer.toHexString(System.identityHashCode(obj));
            StringBuilder sb = new StringBuilder(name.length() + 1 + String.valueOf(hexString).length());
            sb.append(name);
            sb.append("@");
            sb.append(hexString);
            String string = sb.toString();
            Logger.getLogger("com.google.common.base.Strings").logp(Level.WARNING, "com.google.common.base.Strings", "lenientToString", "Exception during lenientFormat for ".concat(string), (Throwable) e2);
            String name2 = e2.getClass().getName();
            StringBuilder sb2 = new StringBuilder(string.length() + 8 + name2.length() + 1);
            yw1.q(sb2, "<", string, " threw ", name2);
            sb2.append(">");
            return sb2.toString();
        }
    }

    public static void F(String str, long j2) {
        if (j2 >= 0) {
            return;
        }
        cw1.h(str);
    }

    public static boolean G(double d2, int i2, int i3) {
        return d2 >= ((double) i2) && d2 < ((double) i3);
    }

    public static /* synthetic */ int a(int i2) {
        if (i2 != 0) {
            return i2 - 1;
        }
        throw null;
    }

    public static ck3 b(wj0 wj0Var) {
        try {
            String strA = pv1.a(wj0Var, "name");
            rj0 rj0VarU = wj0Var.u("info");
            return new ck3(rj0VarU != null ? rj0VarU.i() : null, strA);
        } catch (Exception e2) {
            ArrayList arrayList = yw1.g(e2).s;
            String message = e2.getMessage();
            if (message == null) {
                message = e2.getClass().getName();
            }
            arrayList.add(message);
            return null;
        }
    }

    public static LinkedHashMap c(int i2) {
        int i3;
        if (i2 < 3) {
            i3 = i2 + 1;
        } else {
            i3 = i2 < 1073741824 ? (int) ((i2 / 0.75f) + 1.0f) : Integer.MAX_VALUE;
        }
        return new LinkedHashMap(i3);
    }

    public static List d(int i2) {
        return i2 == 0 ? Collections.EMPTY_LIST : new ArrayList(i2);
    }

    public static void e(AssetFileDescriptor assetFileDescriptor) {
        if (assetFileDescriptor.getStartOffset() < 0) {
            cw1.h("AssetFileDescriptor offset should be >= 0");
            return;
        }
        if (assetFileDescriptor.getLength() != -1 && assetFileDescriptor.getLength() < 0) {
            cw1.h("AssetFileDescriptor should have valid length");
            return;
        }
        if (assetFileDescriptor.getDeclaredLength() != -1 && assetFileDescriptor.getDeclaredLength() < 0) {
            cw1.h("AssetFileDescriptor should have valid declared length");
        } else {
            if (assetFileDescriptor.getLength() == -1 && assetFileDescriptor.getStartOffset() != 0) {
                throw new UnsupportedOperationException("AssetFileDescriptor offset should be 0 for unknown length");
            }
            if (assetFileDescriptor.getLength() == -1) {
                throw new UnsupportedOperationException("AssetFileDescriptor should have known length");
            }
        }
    }

    public static float f(int i2, float f2) {
        float fMin = Math.min(e[i2 < 0 ? 0 : Math.min(i2, 3)], 5.0f);
        return f2 > fMin ? fMin : Math.max(f2, 0.5f);
    }

    public static ColorStateList i(Context context, int i2) {
        ColorStateList colorStateListA;
        ColorStateList colorStateList;
        d71 d71Var;
        Resources resources = context.getResources();
        Resources.Theme theme = context.getTheme();
        e71 e71Var = new e71(resources, theme);
        synchronized (g71.c) {
            try {
                SparseArray sparseArray = (SparseArray) g71.b.get(e71Var);
                colorStateListA = null;
                if (sparseArray == null || sparseArray.size() <= 0 || (d71Var = (d71) sparseArray.get(i2)) == null) {
                    colorStateList = null;
                } else {
                    if (d71Var.b.equals(resources.getConfiguration())) {
                        if (theme != null || d71Var.c != 0) {
                            if (theme == null || d71Var.c != theme.hashCode()) {
                            }
                        }
                        colorStateList = d71Var.a;
                    }
                    sparseArray.remove(i2);
                    colorStateList = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (colorStateList != null) {
            return colorStateList;
        }
        ThreadLocal threadLocal = g71.a;
        TypedValue typedValue = (TypedValue) threadLocal.get();
        if (typedValue == null) {
            typedValue = new TypedValue();
            threadLocal.set(typedValue);
        }
        resources.getValue(i2, typedValue, true);
        int i3 = typedValue.type;
        if (i3 < 28 || i3 > 31) {
            try {
                colorStateListA = tn.a(resources, resources.getXml(i2), theme);
            } catch (Exception unused) {
            }
        }
        if (colorStateListA == null) {
            return resources.getColorStateList(i2, theme);
        }
        synchronized (g71.c) {
            try {
                WeakHashMap weakHashMap = g71.b;
                SparseArray sparseArray2 = (SparseArray) weakHashMap.get(e71Var);
                if (sparseArray2 == null) {
                    sparseArray2 = new SparseArray();
                    weakHashMap.put(e71Var, sparseArray2);
                }
                sparseArray2.append(i2, new d71(colorStateListA, e71Var.a.getConfiguration(), theme));
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return colorStateListA;
    }

    public static float j(EdgeEffect edgeEffect) {
        if (Build.VERSION.SDK_INT >= 31) {
            return i00.b(edgeEffect);
        }
        return 0.0f;
    }

    public static final String k(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static re0 l(q7 q7Var) throws GeneralSecurityException {
        vd0 vd0Var;
        qe0 qe0VarZ = re0.z();
        int i2 = q7Var.d;
        qe0VarZ.e();
        ((re0) qe0VarZ.b).B(i2);
        c7 c7Var = q7Var.f;
        if (c7Var.equals(c7.g)) {
            vd0Var = vd0.c;
        } else if (c7Var == c7.h) {
            vd0Var = vd0.g;
        } else if (c7Var == c7.i) {
            vd0Var = vd0.e;
        } else if (c7Var == c7.j) {
            vd0Var = vd0.d;
        } else {
            if (c7Var != c7.k) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(c7Var)));
            }
            vd0Var = vd0.f;
        }
        qe0VarZ.e();
        ((re0) qe0VarZ.b).A(vd0Var);
        return (re0) qe0VarZ.b();
    }

    public static String n(Context context) {
        StringBuilder sbP = yw1.p("LD_LIBRARY_PATH=", context.getApplicationInfo().nativeLibraryDir, " ");
        sbP.append(new File(context.getApplicationInfo().nativeLibraryDir, "libstarter.so").getAbsolutePath());
        sbP.append(" --apk=");
        sbP.append(context.getApplicationInfo().sourceDir);
        return sbP.toString();
    }

    public static ArrayList p(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("games", 0);
        String string = sharedPreferences.getString("game_list_ordered", null);
        if (string != null) {
            return string.isEmpty() ? new ArrayList() : new ArrayList(Arrays.asList(string.split(",")));
        }
        Set<String> stringSet = sharedPreferences.getStringSet("game_list", null);
        ArrayList arrayList = stringSet != null ? new ArrayList(stringSet) : new ArrayList();
        context.getSharedPreferences("games", 0).edit().putString("game_list_ordered", String.join(",", arrayList)).apply();
        return arrayList;
    }

    public static float q(EdgeEffect edgeEffect, float f2, float f3) {
        if (Build.VERSION.SDK_INT >= 31) {
            return i00.c(edgeEffect, f2, f3);
        }
        edgeEffect.onPull(f2, f3);
        return f2;
    }

    public static k7 r(bv bvVar) throws GeneralSecurityException {
        if (!((String) bvVar.a).equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            cw1.h("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseKey");
            return null;
        }
        try {
            j7 j7VarA = j7.A((sj) bvVar.b, g30.a());
            if (j7VarA.y() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            if (j7VarA.w().z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner AES CTR keys are accepted");
            }
            if (j7VarA.x().z() != 0) {
                throw new GeneralSecurityException("Only version 0 keys inner HMAC keys are accepted");
            }
            p7 p7VarB = q7.b();
            p7VarB.j(j7VarA.w().x().size());
            p7VarB.k(j7VarA.x().x().size());
            p7VarB.l(j7VarA.w().y().x());
            p7VarB.o(j7VarA.x().y().y());
            p7VarB.e = y(j7VarA.x().y().x());
            p7VarB.f = A((c7) bvVar.d);
            q7 q7VarC = p7VarB.c();
            ol1 ol1Var = new ol1(1, false);
            ol1Var.c = null;
            ol1Var.d = null;
            ol1Var.e = null;
            ol1Var.b = q7VarC;
            int i2 = 19;
            ol1Var.c = new rc0(i2, tj.a(j7VarA.w().x().f()));
            ol1Var.d = new rc0(i2, tj.a(j7VarA.x().x().f()));
            ol1Var.e = (Integer) bvVar.e;
            return ol1Var.e();
        } catch (xh0 unused) {
            cw1.v("Parsing AesCtrHmacAeadKey failed");
            return null;
        }
    }

    public static q7 s(id idVar) throws GeneralSecurityException {
        String str = (String) idVar.c;
        if (!str.equals("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey")) {
            cw1.h(yw1.m("Wrong type URL in call to AesCtrHmacAeadProtoSerialization.parseParameters: ", str));
            return null;
        }
        try {
            m7 m7VarZ = m7.z((sj) idVar.b, g30.a());
            if (m7VarZ.x().z() != 0) {
                cw1.v("Only version 0 keys are accepted");
                return null;
            }
            p7 p7VarB = q7.b();
            p7VarB.j(m7VarZ.w().x());
            p7VarB.k(m7VarZ.x().x());
            p7VarB.l(m7VarZ.w().y().x());
            p7VarB.o(m7VarZ.x().y().y());
            p7VarB.e = y(m7VarZ.x().y().x());
            p7VarB.f = A((c7) idVar.d);
            return p7VarB.c();
        } catch (xh0 e2) {
            throw new GeneralSecurityException("Parsing AesCtrHmacAeadParameters failed: ", e2);
        }
    }

    public static String t(AssetFileDescriptor assetFileDescriptor, boolean z) throws IOException {
        try {
            e(assetFileDescriptor);
            int length = (int) assetFileDescriptor.getLength();
            if (assetFileDescriptor.getLength() > 20971520) {
                if (!z) {
                    throw new wm0("AssetFileDescriptor.getLength() should be <= 20971520");
                }
                length = 20971520;
            }
            byte[] bArr = new byte[length];
            ParcelFileDescriptor parcelFileDescriptor = assetFileDescriptor.getParcelFileDescriptor();
            try {
                FileInputStream fileInputStream = new FileInputStream(parcelFileDescriptor.getFileDescriptor());
                int i2 = 0;
                while (i2 < length) {
                    int i3 = fileInputStream.read(bArr, i2, length - i2);
                    if (i3 < 0) {
                        break;
                    }
                    i2 += i3;
                }
                if (i2 != length) {
                    throw new IOException("Couldn't read " + length + " bytes from the AssetFileDescriptor");
                }
                parcelFileDescriptor.close();
                assetFileDescriptor.close();
                if (z) {
                    length--;
                    while (length >= 0) {
                        if ((bArr[length] & (-64)) == -128) {
                            length--;
                        }
                    }
                    length = -1;
                }
                return new String(bArr, 0, length, StandardCharsets.UTF_8);
            } catch (Throwable th) {
                if (parcelFileDescriptor != null) {
                    try {
                        parcelFileDescriptor.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        } catch (Throwable th3) {
            assetFileDescriptor.close();
            throw th3;
        }
        assetFileDescriptor.close();
        throw th3;
    }

    public static Intent u(Context context, BroadcastReceiver broadcastReceiver, IntentFilter intentFilter, String str, int i2) {
        int i3 = i2 & 2;
        if (i3 == 0 && (i2 & 4) == 0) {
            cw1.h("One of either RECEIVER_EXPORTED or RECEIVER_NOT_EXPORTED is required");
            return null;
        }
        if (i3 != 0 && (i2 & 4) != 0) {
            cw1.h("Cannot specify both RECEIVER_EXPORTED and RECEIVER_NOT_EXPORTED");
            return null;
        }
        if (Build.VERSION.SDK_INT >= 33) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, null, i2);
        }
        if ((i2 & 4) == 0 || str != null) {
            return context.registerReceiver(broadcastReceiver, intentFilter, str, null, 0);
        }
        String str2 = context.getApplicationContext().getPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
        if (s62.h(context, str2) != 0) {
            str2 = context.getOpPackageName() + ".DYNAMIC_RECEIVER_NOT_EXPORTED_PERMISSION";
            if (s62.h(context, str2) != 0) {
                throw new RuntimeException(yw1.n("Permission ", str2, " is required by your application to receive broadcasts, please add it to your manifest"));
            }
        }
        return context.registerReceiver(broadcastReceiver, intentFilter, str2, null);
    }

    public static bv v(k7 k7Var) throws GeneralSecurityException {
        i7 i7VarZ = j7.z();
        t7 t7VarA = u7.A();
        x7 x7VarY = y7.y();
        int i2 = k7Var.s.c;
        x7VarY.e();
        ((y7) x7VarY.b).z(i2);
        y7 y7Var = (y7) x7VarY.b();
        t7VarA.e();
        ((u7) t7VarA.b).C(y7Var);
        byte[] bArrB = ((tj) k7Var.t.b).b();
        rj rjVarD = sj.d(bArrB, 0, bArrB.length);
        t7VarA.e();
        ((u7) t7VarA.b).B(rjVarD);
        u7 u7Var = (u7) t7VarA.b();
        i7VarZ.e();
        ((j7) i7VarZ.b).C(u7Var);
        ie0 ie0VarA = je0.A();
        q7 q7Var = k7Var.s;
        re0 re0VarL = l(q7Var);
        ie0VarA.e();
        ((je0) ie0VarA.b).E(re0VarL);
        byte[] bArrB2 = ((tj) k7Var.u.b).b();
        rj rjVarD2 = sj.d(bArrB2, 0, bArrB2.length);
        ie0VarA.e();
        ((je0) ie0VarA.b).D(rjVarD2);
        je0 je0Var = (je0) ie0VarA.b();
        i7VarZ.e();
        ((j7) i7VarZ.b).D(je0Var);
        return bv.b("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", ((j7) i7VarZ.b()).f(), c7.f0, z(q7Var.e), k7Var.w);
    }

    public static id w(q7 q7Var) throws GeneralSecurityException {
        c7 c7VarZ = z(q7Var.e);
        l7 l7VarY = m7.y();
        v7 v7VarZ = w7.z();
        x7 x7VarY = y7.y();
        int i2 = q7Var.c;
        x7VarY.e();
        ((y7) x7VarY.b).z(i2);
        y7 y7Var = (y7) x7VarY.b();
        v7VarZ.e();
        ((w7) v7VarZ.b).B(y7Var);
        int i3 = q7Var.a;
        v7VarZ.e();
        ((w7) v7VarZ.b).A(i3);
        w7 w7Var = (w7) v7VarZ.b();
        l7VarY.e();
        ((m7) l7VarY.b).A(w7Var);
        le0 le0VarA = me0.A();
        re0 re0VarL = l(q7Var);
        le0VarA.e();
        ((me0) le0VarA.b).D(re0VarL);
        int i4 = q7Var.b;
        le0VarA.e();
        ((me0) le0VarA.b).C(i4);
        me0 me0Var = (me0) le0VarA.b();
        l7VarY.e();
        ((m7) l7VarY.b).B(me0Var);
        return id.q("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey", c7VarZ, ((m7) l7VarY.b()).f());
    }

    public static final String x(dq dqVar) {
        Object j71Var;
        if (dqVar instanceof jx) {
            return ((jx) dqVar).toString();
        }
        try {
            j71Var = dqVar + '@' + k(dqVar);
        } catch (Throwable th) {
            j71Var = new j71(th);
        }
        if (k71.a(j71Var) != null) {
            j71Var = dqVar.getClass().getName() + '@' + k(dqVar);
        }
        return (String) j71Var;
    }

    public static c7 y(vd0 vd0Var) throws GeneralSecurityException {
        int iOrdinal = vd0Var.ordinal();
        if (iOrdinal == 1) {
            return c7.g;
        }
        if (iOrdinal == 2) {
            return c7.j;
        }
        if (iOrdinal == 3) {
            return c7.i;
        }
        if (iOrdinal == 4) {
            return c7.k;
        }
        if (iOrdinal == 5) {
            return c7.h;
        }
        throw new GeneralSecurityException(yw1.k(vd0Var.b(), "Unable to parse HashType: "));
    }

    public static c7 z(c7 c7Var) throws GeneralSecurityException {
        if (c7Var.equals(c7.l)) {
            return c7.k0;
        }
        if (c7Var == c7.m) {
            return c7.n0;
        }
        if (c7Var == c7.n) {
            return c7.m0;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(c7Var)));
    }

    public abstract Method g(Class cls, Field field);

    public abstract Constructor h(Class cls);

    public abstract String[] m(Class cls);

    public abstract boolean o(Class cls);
}
