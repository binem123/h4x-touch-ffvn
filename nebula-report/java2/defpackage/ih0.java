package defpackage;

import ads_mobile_sdk.is;
import ads_mobile_sdk.iz0;
import ads_mobile_sdk.l2;
import ads_mobile_sdk.pv1;
import ads_mobile_sdk.s2;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.nebula.hnx.client.widget.GlassFrameLayout;
import java.security.GeneralSecurityException;
import java.security.NoSuchAlgorithmException;
import java.security.spec.ECParameterSpec;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import org.chromium.net.R;
import org.json.JSONArray;
import org.json.JSONObject;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public abstract class ih0 implements zr1 {
    public static Context a;
    public static Boolean b;
    public static final l01 c = new l01(r8.class, new k(29));
    public static final j01 d = new j01("type.googleapis.com/google.crypto.tink.AesGcmKey", new s8(0));
    public static final wk0 e = new wk0(n8.class, new s8(1));
    public static final uk0 f = new uk0("type.googleapis.com/google.crypto.tink.AesGcmKey", new s8(2));
    public static final j00 g = new j00(12);
    public static final c7 h = new c7("STATE_REG", 27);
    public static final c7 i = new c7("STATE_COMPLETED", 27);
    public static final c7 j = new c7("STATE_CANCELLED", 27);
    public static final c7 k = new c7("NO_RESULT", 27);
    public static final c7 l = new c7("PARAM_CLAUSE_0", 27);
    public static final jw1 m = new jw1(10);
    public static final cd2 n = new cd2(1);

    public static SharedPreferences A(Context context, String str) {
        return context.getSharedPreferences("nebula_target_ops_" + str, 0);
    }

    public static void B(Context context, String str, ArrayList arrayList) {
        int min;
        int min2;
        JSONArray jSONArray = new JSONArray();
        int i2 = cn0.m;
        try {
            int size = arrayList.size();
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                gm1 gm1Var = (gm1) obj;
                ArrayList arrayList2 = gm1Var.g;
                int size2 = arrayList2.size();
                int i4 = 0;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    jj1 jj1Var = (jj1) obj2;
                    float f2 = jj1Var.e;
                    float[] fArr = eu.f;
                    if (i2 < 0) {
                        min = 0;
                    } else {
                        min = Math.min(i2, 3);
                    }
                    jj1Var.e = Math.max(f2, fArr[min]);
                    float f3 = jj1Var.f;
                    float[] fArr2 = eu.g;
                    if (i2 < 0) {
                        min2 = 0;
                    } else {
                        min2 = Math.min(i2, 3);
                    }
                    jj1Var.f = Math.max(f3, fArr2[min2]);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("triggerId", gm1Var.a);
                    jSONObject.put("targetId", jj1Var.a);
                    jSONObject.put("md", jj1Var.d);
                    jSONObject.put("cd", jj1Var.e);
                    jSONObject.put("ci", jj1Var.f);
                    jSONObject.put("rr", jj1Var.g);
                    jSONObject.put("dj", jj1Var.h);
                    jSONObject.put("ij", jj1Var.i);
                    jSONArray.put(jSONObject);
                }
            }
        } catch (Exception unused) {
        }
        A(context, str).edit().putString("list", jSONArray.toString()).apply();
    }

    public static bv C(n8 n8Var) {
        L(n8Var.s);
        l8 y = m8.y();
        byte[] b2 = ((tj) n8Var.t.b).b();
        rj d2 = sj.d(b2, 0, b2.length);
        y.e();
        ((m8) y.b).B(d2);
        return bv.b("type.googleapis.com/google.crypto.tink.AesGcmKey", ((m8) y.b()).f(), c7.f0, G(n8Var.s.d), n8Var.v);
    }

    public static id D(r8 r8Var) {
        L(r8Var);
        c7 G = G(r8Var.d);
        o8 y = p8.y();
        int i2 = r8Var.a;
        y.e();
        ((p8) y.b).A(i2);
        return id.q("type.googleapis.com/google.crypto.tink.AesGcmKey", G, ((p8) y.b()).f());
    }

    public static final void E(Object obj) {
        if (!(obj instanceof j71)) {
        } else {
            throw ((j71) obj).a;
        }
    }

    public static byte[] F(byte[] bArr) {
        int i2 = 0;
        int i3 = 0;
        while (i3 < bArr.length && bArr[i3] == 0) {
            i3++;
        }
        if (i3 == bArr.length) {
            i3 = bArr.length - 1;
        }
        if ((bArr[i3] & 128) == 128) {
            i2 = 1;
        }
        byte[] bArr2 = new byte[(bArr.length - i3) + i2];
        System.arraycopy(bArr, i3, bArr2, i2, bArr.length - i3);
        return bArr2;
    }

    public static c7 G(c7 c7Var) {
        if (c7Var.equals(c7.r)) {
            return c7.k0;
        }
        if (c7Var != c7.s) {
            if (c7Var == c7.t) {
                return c7.m0;
            }
            throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(c7Var)));
        }
        return c7.n0;
    }

    public static c7 H(c7 c7Var) {
        c7 c7Var2 = c7.s;
        if (c7Var == c7.k0) {
            return c7.r;
        }
        if (c7Var == c7.n0 || c7Var == c7.l0) {
            return c7Var2;
        }
        if (c7Var == c7.m0) {
            return c7.t;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(c7Var)));
    }

    public static int I(int i2, byte[] bArr) {
        return (bArr[i2 + 1] - 48) + ((bArr[i2] - 48) * 10);
    }

    public static boolean J(int i2, byte[] bArr) {
        if (i2 + 2 <= bArr.length && s(bArr[i2]) && s(bArr[i2 + 1])) {
            return true;
        }
        return false;
    }

    public static boolean K(int i2, byte[] bArr) {
        int I = I(i2, bArr);
        int I2 = I(i2 + 2, bArr);
        int I3 = I(i2 + 4, bArr);
        if (I >= 1 && I <= 12 && I2 >= 1 && I2 <= 31 && I3 <= 23) {
            return true;
        }
        return false;
    }

    public static void L(r8 r8Var) {
        int i2 = r8Var.c;
        int i3 = r8Var.b;
        if (i2 == 16) {
            if (i3 == 12) {
                return;
            } else {
                throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d. Currently Tink only supports serialization of AES GCM keys with IV size equal to 12 bytes.", Integer.valueOf(i3)));
            }
        }
        throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports serialization of AES GCM keys with tag size equal to 16 bytes.", Integer.valueOf(r8Var.c)));
    }

    public static void M(Context context, Bundle bundle) {
        if (bundle != null) {
            SharedPreferences.Editor edit = context.getSharedPreferences("hsdp_feature_cache", 0).edit();
            boolean z = false;
            for (String str : bundle.keySet()) {
                if (str != null && str.startsWith("flag_") && !"last_sync_timestamp".equals(str)) {
                    Object obj = bundle.get(str);
                    if (obj instanceof Boolean) {
                        edit.putBoolean(str, ((Boolean) obj).booleanValue());
                    } else if (obj instanceof Integer) {
                        edit.putInt(str, ((Integer) obj).intValue());
                    } else if (obj instanceof Long) {
                        edit.putLong(str, ((Long) obj).longValue());
                    } else if (obj instanceof Float) {
                        edit.putFloat(str, ((Float) obj).floatValue());
                    } else if (obj instanceof String[]) {
                        HashSet hashSet = new HashSet();
                        for (String str2 : (String[]) obj) {
                            if (str2 != null) {
                                hashSet.add(str2);
                            }
                        }
                        edit.putStringSet(str, hashSet);
                    } else if (obj instanceof ArrayList) {
                        ArrayList arrayList = (ArrayList) obj;
                        HashSet hashSet2 = new HashSet();
                        int size = arrayList.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            Object obj2 = arrayList.get(i2);
                            if (obj2 instanceof String) {
                                hashSet2.add((String) obj2);
                            }
                        }
                        edit.putStringSet(str, hashSet2);
                    } else if (obj instanceof String) {
                        edit.putString(str, (String) obj);
                    }
                    z = true;
                }
            }
            if (z) {
                edit.putLong("last_sync_timestamp", System.currentTimeMillis());
                edit.apply();
            }
        }
    }

    public static boolean N(Context context, String str) {
        long j2;
        SharedPreferences sharedPreferences = context.getSharedPreferences("hsdp_feature_cache", 0);
        try {
            j2 = sharedPreferences.getLong("last_sync_timestamp", 0L);
        } catch (ClassCastException unused) {
            j2 = 0;
        }
        if (j2 != 0) {
            try {
                if (!sharedPreferences.getBoolean(str, false)) {
                    long currentTimeMillis = System.currentTimeMillis();
                    if (currentTimeMillis >= j2 && currentTimeMillis - j2 <= 14400000) {
                        return false;
                    }
                }
            } catch (ClassCastException unused2) {
            }
        }
        return true;
    }

    public static int d(wj0 wj0Var, int i2) {
        return (wj0Var.a.hashCode() + i2) * 31;
    }

    public static e5 e(e5 e5Var, l2 l2Var, iz0 iz0Var) {
        l2Var.getClass();
        iz0Var.getClass();
        if (((Boolean) iz0Var.a("gads:use_ad_config_ad_size_for_banner_mediation:enabled", Boolean.TRUE, is.a)).booleanValue()) {
            if (e5Var != null && e5Var.d) {
                return e5Var;
            }
            s2 s2Var = (s2) kn.r0(l2Var.g);
            if (s2Var != null) {
                return new e5(s2Var.a, s2Var.b);
            }
        }
        return e5Var;
    }

    public static ed0 f(yw0 yw0Var) {
        yw0Var.getClass();
        int i2 = p32.c[yw0Var.b().ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5) {
            cw1.q();
            return null;
        }
        int i3 = p32.b[yw0Var.l().ordinal()];
        if (i3 != 1 && i3 != 2 && i3 != 3 && i3 != 4) {
            cw1.q();
            return null;
        }
        tw0 f2 = yw0Var.f();
        if (f2 != null) {
            int i4 = p32.a[f2.ordinal()];
        }
        return new ed0(16);
    }

    public static Bundle g(ih ihVar, ut0 ut0Var) {
        ihVar.getClass();
        Bundle bundle = (Bundle) ihVar.g.get(ut0Var.getClass().getName());
        if (bundle == null) {
            return new Bundle();
        }
        return bundle;
    }

    public static Bundle h(wj0 wj0Var) {
        wj0Var.getClass();
        Bundle bundle = new Bundle();
        Iterator it = ((ho0) wj0Var.a.keySet()).iterator();
        while (((go0) it).hasNext()) {
            String str = (String) ((go0) it).b().f;
            try {
                pv1 pv1Var = pv1.a;
                str.getClass();
                String n2 = wj0Var.u(str).n();
                n2.getClass();
                bundle.putString(str, n2);
            } catch (IllegalStateException unused) {
            }
        }
        bundle.remove("max_ad_content_rating");
        return bundle;
    }

    public static String i(wj0 wj0Var, t61 t61Var) {
        wj0Var.getClass();
        if (wj0Var.a.containsKey("max_ad_content_rating")) {
            pv1 pv1Var = pv1.a;
            String n2 = wj0Var.u("max_ad_content_rating").n();
            n2.getClass();
            return n2;
        }
        return t61Var.a.a;
    }

    public static boolean j(byte b2) {
        if (b2 > -65) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ boolean k(Unsafe unsafe, h82 h82Var, long j2, Object obj, Object obj2) {
        while (!unsafe.compareAndSwapObject(h82Var, j2, obj, obj2)) {
            if (unsafe.getObject(h82Var, j2) != obj && unsafe.getObject(h82Var, j2) != obj) {
                return false;
            }
        }
        return true;
    }

    public static void l(View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() != 0 && !(viewGroup.getChildAt(0) instanceof GlassFrameLayout)) {
                Context context = view.getContext();
                View childAt = viewGroup.getChildAt(0);
                ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                viewGroup.removeView(childAt);
                Activity activity = null;
                childAt.setBackground(null);
                GlassFrameLayout glassFrameLayout = (GlassFrameLayout) LayoutInflater.from(context).inflate(R.layout.view_glass_sheet, viewGroup, false);
                glassFrameLayout.addView(childAt, new FrameLayout.LayoutParams(-1, -2));
                viewGroup.addView(glassFrameLayout, layoutParams);
                view.setBackground(null);
                float dimension = context.getResources().getDimension(R.dimen.glass_sheet_radius);
                glassFrameLayout.setShape(new t5(10, new float[]{dimension, dimension, dimension, dimension, 0.0f, 0.0f, 0.0f, 0.0f}));
                glassFrameLayout.setOutlineProvider(null);
                viewGroup.setClipToPadding(false);
                viewGroup.addOnLayoutChangeListener(new nb0(2, viewGroup, glassFrameLayout));
                while (true) {
                    if (!(context instanceof ContextWrapper)) {
                        break;
                    }
                    if (context instanceof Activity) {
                        activity = (Activity) context;
                        break;
                    }
                    context = ((ContextWrapper) context).getBaseContext();
                }
                if (activity != null) {
                    glassFrameLayout.setBackdrop(activity.findViewById(android.R.id.content));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0217 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x01bb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void m(Context context, String str, ArrayList arrayList) {
        String str2;
        HashMap hashMap;
        String str3;
        HashMap hashMap2;
        boolean z;
        int i2;
        int i3;
        int min;
        int min2;
        String str4 = "targetId";
        String str5 = "triggerId";
        HashMap hashMap3 = new HashMap();
        String string = A(context, str).getString("list", null);
        if (string == null) {
            hashMap = hashMap3;
        } else {
            HashMap hashMap4 = new HashMap();
            int i4 = cn0.m;
            try {
                JSONArray jSONArray = new JSONArray(string);
                str3 = "list";
                int i5 = 0;
                z = false;
                while (i5 < jSONArray.length()) {
                    try {
                        JSONObject jSONObject = jSONArray.getJSONObject(i5);
                        int i6 = i5;
                        int i7 = jSONObject.getInt("triggerId");
                        JSONArray jSONArray2 = jSONArray;
                        int i8 = jSONObject.getInt(str4);
                        str2 = str4;
                        try {
                            jj1 jj1Var = new jj1();
                            jj1Var.a = i8;
                            HashMap hashMap5 = hashMap4;
                            HashMap hashMap6 = hashMap3;
                            try {
                                jj1Var.e = (float) jSONObject.optDouble("cd", 70.0d);
                                jj1Var.f = (float) jSONObject.optDouble("ci", 70.0d);
                                jj1Var.g = jSONObject.optInt("rr", 5);
                                jj1Var.h = jSONObject.optInt("dj", 10);
                                jj1Var.i = jSONObject.optInt("ij", 10);
                                if (jSONObject.has("md")) {
                                    jj1Var.d = jSONObject.optInt("md", 1);
                                } else if (jSONObject.has("dt")) {
                                    if (jSONObject.optBoolean("dt", false)) {
                                        i3 = 2;
                                    } else {
                                        i3 = 1;
                                    }
                                    jj1Var.d = i3;
                                } else {
                                    jj1Var.d = 1;
                                }
                                float f2 = jj1Var.e;
                                float[] fArr = eu.f;
                                if (i4 < 0) {
                                    min = 0;
                                } else {
                                    min = Math.min(i4, 3);
                                }
                                float max = Math.max(f2, fArr[min]);
                                if (max != jj1Var.e) {
                                    jj1Var.e = max;
                                    z = true;
                                }
                                float f3 = jj1Var.f;
                                float[] fArr2 = eu.g;
                                if (i4 < 0) {
                                    min2 = 0;
                                } else {
                                    min2 = Math.min(i4, 3);
                                }
                                float max2 = Math.max(f3, fArr2[min2]);
                                if (max2 != jj1Var.f) {
                                    jj1Var.f = max2;
                                    z = true;
                                }
                                String str6 = i7 + ":" + i8;
                                hashMap = hashMap6;
                                try {
                                    hashMap.put(str6, jj1Var);
                                    int[] iArr = {i7, i8};
                                    hashMap2 = hashMap5;
                                    try {
                                        hashMap2.put(str6, iArr);
                                        hashMap4 = hashMap2;
                                        hashMap3 = hashMap;
                                        jSONArray = jSONArray2;
                                        i5 = i6 + 1;
                                        str4 = str2;
                                    } catch (Exception unused) {
                                    }
                                } catch (Exception unused2) {
                                    hashMap2 = hashMap5;
                                }
                            } catch (Exception unused3) {
                                hashMap2 = hashMap5;
                                hashMap = hashMap6;
                            }
                        } catch (Exception unused4) {
                        }
                    } catch (Exception unused5) {
                    }
                }
                str2 = str4;
                hashMap = hashMap3;
                hashMap2 = hashMap4;
            } catch (Exception unused6) {
                str2 = "targetId";
                hashMap = hashMap3;
                str3 = "list";
                hashMap2 = hashMap4;
                z = false;
            }
            if (z) {
                JSONArray jSONArray3 = new JSONArray();
                try {
                    Iterator it = hashMap.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        int[] iArr2 = (int[]) hashMap2.get(entry.getKey());
                        if (iArr2 != null) {
                            jj1 jj1Var2 = (jj1) entry.getValue();
                            JSONObject jSONObject2 = new JSONObject();
                            i2 = 0;
                            try {
                                jSONObject2.put(str5, iArr2[0]);
                                String str7 = str2;
                                jSONObject2.put(str7, iArr2[1]);
                                jSONObject2.put("md", jj1Var2.d);
                                Iterator it2 = it;
                                String str8 = str5;
                                jSONObject2.put("cd", jj1Var2.e);
                                jSONObject2.put("ci", jj1Var2.f);
                                jSONObject2.put("rr", jj1Var2.g);
                                jSONObject2.put("dj", jj1Var2.h);
                                jSONObject2.put("ij", jj1Var2.i);
                                jSONArray3.put(jSONObject2);
                                str2 = str7;
                                str5 = str8;
                                it = it2;
                            } catch (Exception unused7) {
                            }
                        }
                    }
                } catch (Exception unused8) {
                }
                i2 = 0;
                A(context, str).edit().putString(str3, jSONArray3.toString()).apply();
                if (hashMap.isEmpty()) {
                    int size = arrayList.size();
                    int i9 = i2;
                    while (i9 < size) {
                        Object obj = arrayList.get(i9);
                        i9++;
                        gm1 gm1Var = (gm1) obj;
                        ArrayList arrayList2 = gm1Var.g;
                        int size2 = arrayList2.size();
                        int i10 = i2;
                        while (i10 < size2) {
                            Object obj2 = arrayList2.get(i10);
                            i10++;
                            jj1 jj1Var3 = (jj1) obj2;
                            jj1 jj1Var4 = (jj1) hashMap.get(gm1Var.a + ":" + jj1Var3.a);
                            if (jj1Var4 != null) {
                                jj1Var3.d = jj1Var4.d;
                                jj1Var3.e = jj1Var4.e;
                                jj1Var3.f = jj1Var4.f;
                                jj1Var3.g = jj1Var4.g;
                                jj1Var3.h = jj1Var4.h;
                                jj1Var3.i = jj1Var4.i;
                            }
                        }
                    }
                    return;
                }
                return;
            }
        }
        i2 = 0;
        if (hashMap.isEmpty()) {
        }
    }

    public static final void n(int i2) {
        if (i2 >= 1) {
            return;
        }
        cw1.n(yw1.k(i2, "Expected positive parallelism level, but got "));
    }

    public static final j71 o(Throwable th) {
        th.getClass();
        return new j71(th);
    }

    public static nq p(nq nqVar, oq oqVar) {
        oqVar.getClass();
        if (th0.g(nqVar.getKey(), oqVar)) {
            return nqVar;
        }
        return null;
    }

    public static String q(Object obj) {
        Class<?> cls;
        if (obj == null) {
            cls = null;
        } else {
            cls = obj.getClass();
        }
        if (cls == null) {
            return "null";
        }
        return cls.getName();
    }

    public static ECParameterSpec r(m00 m00Var) {
        int ordinal = m00Var.ordinal();
        if (ordinal != 0) {
            if (ordinal != 1) {
                if (ordinal == 2) {
                    return p00.c;
                }
                throw new NoSuchAlgorithmException("curve not implemented:".concat(String.valueOf(m00Var)));
            }
            return p00.b;
        }
        return p00.a;
    }

    public static boolean s(byte b2) {
        if (b2 >= 48 && b2 <= 57) {
            return true;
        }
        return false;
    }

    public static boolean t(byte[] bArr, int i2, int i3) {
        if (i2 + i3 <= bArr.length) {
            for (int i4 = 0; i4 < i3; i4++) {
                if (s(bArr[i2 + i4])) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean u(byte[] bArr) {
        int i2;
        int i3;
        int i4;
        int i5;
        if (bArr.length < 8 || bArr[0] != 48) {
            return false;
        }
        int i6 = bArr[1] & 255;
        if (i6 == 129) {
            i6 = bArr[2] & 255;
            if (i6 < 128) {
                return false;
            }
            i2 = 2;
        } else {
            if (i6 == 128 || i6 > 129) {
                return false;
            }
            i2 = 1;
        }
        if (i6 != (bArr.length - 1) - i2 || bArr[i2 + 1] != 2 || (i5 = (i4 = i2 + 3 + (i3 = bArr[i2 + 2] & 255)) + 1) >= bArr.length || i3 == 0) {
            return false;
        }
        int i7 = i2 + 3;
        byte b2 = bArr[i7];
        if ((b2 & 255) >= 128) {
            return false;
        }
        if ((i3 > 1 && b2 == 0 && (bArr[i2 + 4] & 255) < 128) || bArr[i7 + i3] != 2) {
            return false;
        }
        int i8 = bArr[i5] & 255;
        if (i4 + 2 + i8 != bArr.length || i8 == 0) {
            return false;
        }
        byte b3 = bArr[i2 + 5 + i3];
        if ((b3 & 255) >= 128) {
            return false;
        }
        if (i8 > 1 && b3 == 0 && (bArr[i2 + 6 + i3] & 255) < 128) {
            return false;
        }
        return true;
    }

    public static boolean v(int i2, byte[] bArr) {
        byte b2;
        if (i2 + 5 != bArr.length || ((b2 = bArr[i2]) != 43 && b2 != 45)) {
            return false;
        }
        int i3 = i2 + 1;
        if (!t(bArr, i3, 4) || I(i3, bArr) > 14 || I(i2 + 3, bArr) > 59) {
            return false;
        }
        return true;
    }

    public static pq w(nq nqVar, oq oqVar) {
        oqVar.getClass();
        if (th0.g(nqVar.getKey(), oqVar)) {
            return n10.a;
        }
        return nqVar;
    }

    public static n8 x(bv bvVar) {
        if (((String) bvVar.a).equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            try {
                m8 z = m8.z((sj) bvVar.b, g30.a());
                if (z.x() == 0) {
                    ol1 b2 = r8.b();
                    b2.B(z.w().size());
                    b2.z();
                    b2.C();
                    b2.e = H((c7) bvVar.d);
                    r8 g2 = b2.g();
                    id idVar = new id(4);
                    idVar.c = null;
                    idVar.d = null;
                    idVar.b = g2;
                    idVar.c = new rc0(19, tj.a(z.w().f()));
                    idVar.d = (Integer) bvVar.e;
                    return idVar.h();
                }
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            } catch (xh0 unused) {
                cw1.v("Parsing AesGcmKey failed");
                return null;
            }
        }
        cw1.h("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
        return null;
    }

    public static r8 y(id idVar) {
        String str = (String) idVar.c;
        if (str.equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            try {
                p8 z = p8.z((sj) idVar.b, g30.a());
                if (z.x() == 0) {
                    ol1 b2 = r8.b();
                    b2.B(z.w());
                    b2.z();
                    b2.C();
                    b2.e = H((c7) idVar.d);
                    return b2.g();
                }
                cw1.v("Only version 0 parameters are accepted");
                return null;
            } catch (xh0 e2) {
                throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e2);
            }
        }
        cw1.h(yw1.m("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ", str));
        return null;
    }

    public static pq z(nq nqVar, pq pqVar) {
        pqVar.getClass();
        nq nqVar2 = nqVar;
        if (pqVar == n10.a) {
            return nqVar2;
        }
        return (pq) pqVar.fold(nqVar2, new vn(1));
    }

    @Override // defpackage.zr1
    public void b() {
    }

    @Override // defpackage.zr1
    public void c() {
    }
}
