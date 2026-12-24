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

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class ih0 implements zr1 {
    public static Context a;
    public static Boolean b;
    public static final c7 h;
    public static final c7 i;
    public static final c7 j;
    public static final c7 k;
    public static final c7 l;
    public static final l01 c = new l01(r8.class, new k(29));
    public static final j01 d = new j01("type.googleapis.com/google.crypto.tink.AesGcmKey", new s8(0));
    public static final wk0 e = new wk0(n8.class, new s8(1));
    public static final uk0 f = new uk0("type.googleapis.com/google.crypto.tink.AesGcmKey", new s8(2));
    public static final j00 g = new j00(12);
    public static final jw1 m = new jw1(10);
    public static final cd2 n = new cd2(1);

    static {
        int i2 = 27;
        h = new c7("STATE_REG", i2);
        i = new c7("STATE_COMPLETED", i2);
        j = new c7("STATE_CANCELLED", i2);
        k = new c7("NO_RESULT", i2);
        l = new c7("PARAM_CLAUSE_0", i2);
    }

    public static SharedPreferences A(Context context, String str) {
        return context.getSharedPreferences("nebula_target_ops_" + str, 0);
    }

    public static void B(Context context, String str, ArrayList arrayList) {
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
                    jj1Var.e = Math.max(jj1Var.e, eu.f[i2 < 0 ? 0 : Math.min(i2, 3)]);
                    jj1Var.f = Math.max(jj1Var.f, eu.g[i2 < 0 ? 0 : Math.min(i2, 3)]);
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

    public static bv C(n8 n8Var) throws GeneralSecurityException {
        L(n8Var.s);
        l8 l8VarY = m8.y();
        byte[] bArrB = ((tj) n8Var.t.b).b();
        rj rjVarD = sj.d(bArrB, 0, bArrB.length);
        l8VarY.e();
        ((m8) l8VarY.b).B(rjVarD);
        return bv.b("type.googleapis.com/google.crypto.tink.AesGcmKey", ((m8) l8VarY.b()).f(), c7.f0, G(n8Var.s.d), n8Var.v);
    }

    public static id D(r8 r8Var) throws GeneralSecurityException {
        L(r8Var);
        c7 c7VarG = G(r8Var.d);
        o8 o8VarY = p8.y();
        int i2 = r8Var.a;
        o8VarY.e();
        ((p8) o8VarY.b).A(i2);
        return id.q("type.googleapis.com/google.crypto.tink.AesGcmKey", c7VarG, ((p8) o8VarY.b()).f());
    }

    public static final void E(Object obj) throws Throwable {
        if (obj instanceof j71) {
            throw ((j71) obj).a;
        }
    }

    public static byte[] F(byte[] bArr) {
        int length = 0;
        while (length < bArr.length && bArr[length] == 0) {
            length++;
        }
        if (length == bArr.length) {
            length = bArr.length - 1;
        }
        int i2 = (bArr[length] & 128) == 128 ? 1 : 0;
        byte[] bArr2 = new byte[(bArr.length - length) + i2];
        System.arraycopy(bArr, length, bArr2, i2, bArr.length - length);
        return bArr2;
    }

    public static c7 G(c7 c7Var) throws GeneralSecurityException {
        if (c7Var.equals(c7.r)) {
            return c7.k0;
        }
        if (c7Var == c7.s) {
            return c7.n0;
        }
        if (c7Var == c7.t) {
            return c7.m0;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(c7Var)));
    }

    public static c7 H(c7 c7Var) throws GeneralSecurityException {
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
        return i2 + 2 <= bArr.length && s(bArr[i2]) && s(bArr[i2 + 1]);
    }

    public static boolean K(int i2, byte[] bArr) {
        int I = I(i2, bArr);
        int I2 = I(i2 + 2, bArr);
        return I >= 1 && I <= 12 && I2 >= 1 && I2 <= 31 && I(i2 + 4, bArr) <= 23;
    }

    public static void L(r8 r8Var) throws GeneralSecurityException {
        int i2 = r8Var.c;
        int i3 = r8Var.b;
        if (i2 != 16) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d. Currently Tink only supports serialization of AES GCM keys with tag size equal to 16 bytes.", Integer.valueOf(r8Var.c)));
        }
        if (i3 != 12) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d. Currently Tink only supports serialization of AES GCM keys with IV size equal to 12 bytes.", Integer.valueOf(i3)));
        }
    }

    public static void M(Context context, Bundle bundle) {
        if (bundle == null) {
            return;
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("hsdp_feature_cache", 0).edit();
        boolean z = false;
        for (String str : bundle.keySet()) {
            if (str != null && str.startsWith("flag_") && !"last_sync_timestamp".equals(str)) {
                Object obj = bundle.get(str);
                if (obj instanceof Boolean) {
                    editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Integer) {
                    editorEdit.putInt(str, ((Integer) obj).intValue());
                } else if (obj instanceof Long) {
                    editorEdit.putLong(str, ((Long) obj).longValue());
                } else if (obj instanceof Float) {
                    editorEdit.putFloat(str, ((Float) obj).floatValue());
                } else if (obj instanceof String[]) {
                    HashSet hashSet = new HashSet();
                    for (String str2 : (String[]) obj) {
                        if (str2 != null) {
                            hashSet.add(str2);
                        }
                    }
                    editorEdit.putStringSet(str, hashSet);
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
                    editorEdit.putStringSet(str, hashSet2);
                } else if (obj instanceof String) {
                    editorEdit.putString(str, (String) obj);
                }
                z = true;
            }
        }
        if (z) {
            editorEdit.putLong("last_sync_timestamp", System.currentTimeMillis());
            editorEdit.apply();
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
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    if (jCurrentTimeMillis >= j2 && jCurrentTimeMillis - j2 <= 14400000) {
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
        s2 s2Var;
        l2Var.getClass();
        iz0Var.getClass();
        return (((Boolean) iz0Var.a("gads:use_ad_config_ad_size_for_banner_mediation:enabled", Boolean.TRUE, is.a)).booleanValue() && (e5Var == null || !e5Var.d) && (s2Var = (s2) kn.r0(l2Var.g)) != null) ? new e5(s2Var.a, s2Var.b) : e5Var;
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
        tw0 tw0VarF = yw0Var.f();
        if (tw0VarF != null) {
            int i4 = p32.a[tw0VarF.ordinal()];
        }
        return new ed0(16);
    }

    public static Bundle g(ih ihVar, ut0 ut0Var) {
        ihVar.getClass();
        Bundle bundle = (Bundle) ihVar.g.get(ut0Var.getClass().getName());
        return bundle == null ? new Bundle() : bundle;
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
                String strN = wj0Var.u(str).n();
                strN.getClass();
                bundle.putString(str, strN);
            } catch (IllegalStateException unused) {
            }
        }
        bundle.remove("max_ad_content_rating");
        return bundle;
    }

    public static String i(wj0 wj0Var, t61 t61Var) {
        wj0Var.getClass();
        if (!wj0Var.a.containsKey("max_ad_content_rating")) {
            return t61Var.a.a;
        }
        pv1 pv1Var = pv1.a;
        String strN = wj0Var.u("max_ad_content_rating").n();
        strN.getClass();
        return strN;
    }

    public static boolean j(byte b2) {
        return b2 > -65;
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
            if (viewGroup.getChildCount() == 0 || (viewGroup.getChildAt(0) instanceof GlassFrameLayout)) {
                return;
            }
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
            while (context instanceof ContextWrapper) {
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

    /* JADX WARN: Code duplicated, block: B:101:0x01d5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:103:0x01fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:68:0x01bb  */
    /* JADX WARN: Code duplicated, block: B:70:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:72:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:76:0x0217 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Instruction removed from duplicated block: B:72:0x01d7, please report this as an issue */
    public static void m(Context context, String str, ArrayList arrayList) {
        String str2;
        HashMap map;
        String str3;
        HashMap map2;
        boolean z;
        int i2;
        int size;
        int i3;
        gm1 gm1Var;
        ArrayList arrayList2;
        int size2;
        int i4;
        jj1 jj1Var;
        jj1 jj1Var2;
        String str4 = "targetId";
        String str5 = "triggerId";
        HashMap map3 = new HashMap();
        String string = A(context, str).getString("list", null);
        if (string != null) {
            HashMap map4 = new HashMap();
            int i5 = cn0.m;
            try {
                JSONArray jSONArray = new JSONArray(string);
                str3 = "list";
                int i6 = 0;
                z = false;
                while (i6 < jSONArray.length()) {
                    try {
                        JSONObject jSONObject = jSONArray.getJSONObject(i6);
                        int i7 = i6;
                        int i8 = jSONObject.getInt("triggerId");
                        JSONArray jSONArray2 = jSONArray;
                        int i9 = jSONObject.getInt(str4);
                        str2 = str4;
                        try {
                            jj1 jj1Var3 = new jj1();
                            jj1Var3.a = i9;
                            HashMap map5 = map4;
                            HashMap map6 = map3;
                            try {
                                jj1Var3.e = (float) jSONObject.optDouble("cd", 70.0d);
                                jj1Var3.f = (float) jSONObject.optDouble("ci", 70.0d);
                                jj1Var3.g = jSONObject.optInt("rr", 5);
                                jj1Var3.h = jSONObject.optInt("dj", 10);
                                jj1Var3.i = jSONObject.optInt("ij", 10);
                                if (jSONObject.has("md")) {
                                    jj1Var3.d = jSONObject.optInt("md", 1);
                                } else if (jSONObject.has("dt")) {
                                    jj1Var3.d = jSONObject.optBoolean("dt", false) ? 2 : 1;
                                } else {
                                    jj1Var3.d = 1;
                                }
                                float fMax = Math.max(jj1Var3.e, eu.f[i5 < 0 ? 0 : Math.min(i5, 3)]);
                                if (fMax != jj1Var3.e) {
                                    jj1Var3.e = fMax;
                                    z = true;
                                }
                                float fMax2 = Math.max(jj1Var3.f, eu.g[i5 < 0 ? 0 : Math.min(i5, 3)]);
                                if (fMax2 != jj1Var3.f) {
                                    jj1Var3.f = fMax2;
                                    z = true;
                                }
                                String str6 = i8 + ":" + i9;
                                map = map6;
                                try {
                                    map.put(str6, jj1Var3);
                                    int[] iArr = {i8, i9};
                                    map2 = map5;
                                    try {
                                        map2.put(str6, iArr);
                                        map4 = map2;
                                        map3 = map;
                                        jSONArray = jSONArray2;
                                        i6 = i7 + 1;
                                        str4 = str2;
                                    } catch (Exception unused) {
                                    }
                                } catch (Exception unused2) {
                                    map2 = map5;
                                }
                            } catch (Exception unused3) {
                                map2 = map5;
                                map = map6;
                            }
                        } catch (Exception unused4) {
                            map = map3;
                            map2 = map4;
                        }
                    } catch (Exception unused5) {
                    }
                }
                str2 = str4;
                map = map3;
                map2 = map4;
            } catch (Exception unused6) {
                str2 = "targetId";
                map = map3;
                str3 = "list";
                map2 = map4;
                z = false;
            }
            if (z) {
                JSONArray jSONArray3 = new JSONArray();
                try {
                    Iterator it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        int[] iArr2 = (int[]) map2.get(entry.getKey());
                        if (iArr2 != null) {
                            jj1 jj1Var4 = (jj1) entry.getValue();
                            JSONObject jSONObject2 = new JSONObject();
                            i2 = 0;
                            try {
                                jSONObject2.put(str5, iArr2[0]);
                                String str7 = str2;
                                jSONObject2.put(str7, iArr2[1]);
                                jSONObject2.put("md", jj1Var4.d);
                                Iterator it2 = it;
                                String str8 = str5;
                                jSONObject2.put("cd", jj1Var4.e);
                                jSONObject2.put("ci", jj1Var4.f);
                                jSONObject2.put("rr", jj1Var4.g);
                                jSONObject2.put("dj", jj1Var4.h);
                                jSONObject2.put("ij", jj1Var4.i);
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
            }
            if (map.isEmpty()) {
                return;
            }
            size = arrayList.size();
            i3 = i2;
            while (i3 < size) {
                Object obj = arrayList.get(i3);
                i3++;
                gm1Var = (gm1) obj;
                arrayList2 = gm1Var.g;
                size2 = arrayList2.size();
                i4 = i2;
                while (i4 < size2) {
                    Object obj2 = arrayList2.get(i4);
                    i4++;
                    jj1Var = (jj1) obj2;
                    jj1Var2 = (jj1) map.get(gm1Var.a + ":" + jj1Var.a);
                    if (jj1Var2 == null) {
                        jj1Var.d = jj1Var2.d;
                        jj1Var.e = jj1Var2.e;
                        jj1Var.f = jj1Var2.f;
                        jj1Var.g = jj1Var2.g;
                        jj1Var.h = jj1Var2.h;
                        jj1Var.i = jj1Var2.i;
                    }
                }
            }
        }
        map = map3;
        i2 = 0;
        if (map.isEmpty()) {
            return;
        }
        size = arrayList.size();
        i3 = i2;
        while (i3 < size) {
            Object obj3 = arrayList.get(i3);
            i3++;
            gm1Var = (gm1) obj3;
            arrayList2 = gm1Var.g;
            size2 = arrayList2.size();
            i4 = i2;
            while (i4 < size2) {
                Object obj4 = arrayList2.get(i4);
                i4++;
                jj1Var = (jj1) obj4;
                jj1Var2 = (jj1) map.get(gm1Var.a + ":" + jj1Var.a);
                if (jj1Var2 == null) {
                    jj1Var.d = jj1Var2.d;
                    jj1Var.e = jj1Var2.e;
                    jj1Var.f = jj1Var2.f;
                    jj1Var.g = jj1Var2.g;
                    jj1Var.h = jj1Var2.h;
                    jj1Var.i = jj1Var2.i;
                }
            }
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
        Class<?> cls = obj == null ? null : obj.getClass();
        return cls == null ? "null" : cls.getName();
    }

    public static ECParameterSpec r(m00 m00Var) throws NoSuchAlgorithmException {
        int iOrdinal = m00Var.ordinal();
        if (iOrdinal == 0) {
            return p00.a;
        }
        if (iOrdinal == 1) {
            return p00.b;
        }
        if (iOrdinal == 2) {
            return p00.c;
        }
        throw new NoSuchAlgorithmException("curve not implemented:".concat(String.valueOf(m00Var)));
    }

    public static boolean s(byte b2) {
        return b2 >= 48 && b2 <= 57;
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
        return i8 <= 1 || b3 != 0 || (bArr[(i2 + 6) + i3] & 255) >= 128;
    }

    public static boolean v(int i2, byte[] bArr) {
        byte b2;
        if (i2 + 5 != bArr.length || ((b2 = bArr[i2]) != 43 && b2 != 45)) {
            return false;
        }
        int i3 = i2 + 1;
        return t(bArr, i3, 4) && I(i3, bArr) <= 14 && I(i2 + 3, bArr) <= 59;
    }

    public static pq w(nq nqVar, oq oqVar) {
        oqVar.getClass();
        return th0.g(nqVar.getKey(), oqVar) ? n10.a : nqVar;
    }

    public static n8 x(bv bvVar) throws GeneralSecurityException {
        if (!((String) bvVar.a).equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            cw1.h("Wrong type URL in call to AesGcmProtoSerialization.parseKey");
            return null;
        }
        try {
            m8 m8VarZ = m8.z((sj) bvVar.b, g30.a());
            if (m8VarZ.x() != 0) {
                throw new GeneralSecurityException("Only version 0 keys are accepted");
            }
            ol1 ol1VarB = r8.b();
            ol1VarB.B(m8VarZ.w().size());
            ol1VarB.z();
            ol1VarB.C();
            ol1VarB.e = H((c7) bvVar.d);
            r8 r8VarG = ol1VarB.g();
            id idVar = new id(4);
            idVar.c = null;
            idVar.d = null;
            idVar.b = r8VarG;
            idVar.c = new rc0(19, tj.a(m8VarZ.w().f()));
            idVar.d = (Integer) bvVar.e;
            return idVar.h();
        } catch (xh0 unused) {
            cw1.v("Parsing AesGcmKey failed");
            return null;
        }
    }

    public static r8 y(id idVar) throws GeneralSecurityException {
        String str = (String) idVar.c;
        if (!str.equals("type.googleapis.com/google.crypto.tink.AesGcmKey")) {
            cw1.h(yw1.m("Wrong type URL in call to AesGcmProtoSerialization.parseParameters: ", str));
            return null;
        }
        try {
            p8 p8VarZ = p8.z((sj) idVar.b, g30.a());
            if (p8VarZ.x() != 0) {
                cw1.v("Only version 0 parameters are accepted");
                return null;
            }
            ol1 ol1VarB = r8.b();
            ol1VarB.B(p8VarZ.w());
            ol1VarB.z();
            ol1VarB.C();
            ol1VarB.e = H((c7) idVar.d);
            return ol1VarB.g();
        } catch (xh0 e2) {
            throw new GeneralSecurityException("Parsing AesGcmParameters failed: ", e2);
        }
    }

    public static pq z(nq nqVar, pq pqVar) {
        pqVar.getClass();
        nq nqVar2 = nqVar;
        return pqVar == n10.a ? nqVar2 : (pq) pqVar.fold(nqVar2, new vn(1));
    }

    @Override // defpackage.zr1
    public void b() {
    }

    @Override // defpackage.zr1
    public void c() {
    }
}
