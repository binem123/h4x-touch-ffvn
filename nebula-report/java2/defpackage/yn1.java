package defpackage;

import ads_mobile_sdk.is;
import ads_mobile_sdk.iz0;
import ads_mobile_sdk.uu0;
import android.content.Context;
import android.net.Uri;
import android.text.InputFilter;
import android.text.method.TransformationMethod;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.webkit.WebView;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public abstract class yn1 {
    public static final String[] a = {"/apex/com.android.angle", "/apex/com.google.android.angle", "/system/lib64/libGLESv2_angle.so", "/system/lib64/libEGL_angle.so", "/system/lib64/egl/libGLESv2_angle.so", "/system/lib/libGLESv2_angle.so", "/system_ext/lib64/libGLESv2_angle.so", "/product/lib64/libGLESv2_angle.so", "/vendor/lib64/egl/libGLESv2_angle.so", "/vendor/lib64/libGLESv2_angle.so"};
    public static final String[] b = {"com.android.angle", "com.google.android.angle"};
    public static final String[] c = {"settings put global %s %s", "settings --user 0 put global %s %s", "cmd settings put global %s %s", "cmd settings --user 0 put global %s %s", "content insert --uri content://settings/global --bind name:s:%s --bind value:s:%s"};
    public static volatile int d = -1;
    public static final Type[] e = new Type[0];
    public static final float[][] f = {new float[]{-60.0f, 0.0f, 95.0f, 0.0f, 112.0f, 50.0f, -60.0f, 50.0f}, new float[]{105.0f, 0.0f, 919.0f, 0.0f, 902.0f, 50.0f, 636.0f, 60.0f, 623.0f, 43.0f, 401.0f, 43.0f, 388.0f, 60.0f, 122.0f, 50.0f}, new float[]{929.0f, 0.0f, 1084.0f, 0.0f, 1084.0f, 50.0f, 912.0f, 50.0f}};
    public static final float[][] g = {new float[]{158.0f, 20.0f, 308.0f, 20.0f, 322.8f, 63.0f, 145.0f, 63.0f}, new float[]{308.0f, 14.0f, 320.0f, 0.0f, 376.0f, 0.0f, 387.0f, 11.0f, 637.0f, 11.0f, 648.0f, 0.0f, 704.0f, 0.0f, 716.0f, 14.0f, 699.7f, 63.0f, 324.3f, 63.0f}, new float[]{716.0f, 20.0f, 866.0f, 20.0f, 879.0f, 63.0f, 701.2f, 63.0f}};
    public static final float[][] h = {new float[]{232.0f, 14.0f, 244.0f, 0.0f, 330.0f, 0.0f, 341.0f, 11.0f, 683.0f, 11.0f, 694.0f, 0.0f, 780.0f, 0.0f, 792.0f, 14.0f, 792.0f, 200.0f, 780.0f, 212.0f, 244.0f, 212.0f, 232.0f, 200.0f}};
    public static final jw1 i = new jw1(13);
    public static final cd2 j = new cd2(3);

    public static Type A(Type type, Class cls, Class cls2) {
        if (type instanceof WildcardType) {
            type = ((WildcardType) type).getUpperBounds()[0];
        }
        if (cls2.isAssignableFrom(cls)) {
            return L(type, cls, x(type, cls, cls2), new HashMap());
        }
        throw new IllegalArgumentException(cls + " is not the same as or a subtype of " + cls2);
    }

    public static final void D(pq pqVar, Throwable th) {
        try {
            uq uqVar = (uq) pqVar.get(z51.b);
            if (uqVar != null) {
                uqVar.handleException(pqVar, th);
            } else {
                vv0.r(pqVar, th);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                s42.e(runtimeException, th);
                th = runtimeException;
            }
            vv0.r(pqVar, th);
        }
    }

    public static void E(Context context, String str, JSONObject jSONObject) {
        boolean z;
        boolean z2;
        boolean z3;
        String str2;
        ArrayList arrayList;
        String optString = jSONObject.optString("sig", null);
        try {
            String q = q(jSONObject);
            if (optString != null && q != null && optString.length() == q.length()) {
                int i2 = 0;
                for (int i3 = 0; i3 < optString.length(); i3++) {
                    i2 |= optString.charAt(i3) ^ q.charAt(i3);
                }
                if (i2 == 0) {
                    boolean z4 = true;
                    if (jSONObject.optInt("version", 1) < 3) {
                        z = true;
                    } else {
                        z = false;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    JSONArray optJSONArray = jSONObject.optJSONArray("triggers");
                    String str3 = "bs";
                    String str4 = "by";
                    String str5 = "bx";
                    String str6 = "id";
                    if (optJSONArray != null) {
                        int i4 = 0;
                        while (i4 < optJSONArray.length()) {
                            JSONObject jSONObject2 = optJSONArray.getJSONObject(i4);
                            gm1 gm1Var = new gm1();
                            gm1Var.a = jSONObject2.getInt("id");
                            gm1Var.b = jSONObject2.getInt("bx");
                            gm1Var.c = jSONObject2.getInt("by");
                            gm1Var.d = jSONObject2.getInt("bs");
                            gm1Var.f = jSONObject2.optBoolean("bt", z4);
                            JSONArray optJSONArray2 = jSONObject2.optJSONArray("targets");
                            if (optJSONArray2 != null) {
                                int i5 = 0;
                                while (i5 < optJSONArray2.length()) {
                                    JSONObject jSONObject3 = optJSONArray2.getJSONObject(i5);
                                    jj1 jj1Var = new jj1();
                                    jj1Var.a = jSONObject3.getInt("id");
                                    jj1Var.b = jSONObject3.getInt("tx");
                                    jj1Var.c = jSONObject3.getInt("ty");
                                    jj1Var.d = jSONObject3.optInt("md", 1);
                                    jj1Var.e = (float) jSONObject3.optDouble("cd", 70.0d);
                                    jj1Var.f = (float) jSONObject3.optDouble("ci", 70.0d);
                                    jj1Var.g = jSONObject3.optInt("rr", 5);
                                    jj1Var.h = jSONObject3.optInt("dj", 10);
                                    jj1Var.i = jSONObject3.optInt("ij", 10);
                                    gm1Var.g.add(jj1Var);
                                    i5++;
                                    i4 = i4;
                                    z = z;
                                    optJSONArray = optJSONArray;
                                    optJSONArray2 = optJSONArray2;
                                }
                            }
                            arrayList2.add(gm1Var);
                            i4++;
                            z = z;
                            optJSONArray = optJSONArray;
                            z4 = true;
                        }
                    }
                    boolean z5 = z;
                    ArrayList arrayList3 = new ArrayList();
                    JSONArray optJSONArray3 = jSONObject.optJSONArray("sensitivities");
                    if (optJSONArray3 != null) {
                        int i6 = 0;
                        while (i6 < optJSONArray3.length()) {
                            JSONObject jSONObject4 = optJSONArray3.getJSONObject(i6);
                            zb1 zb1Var = new zb1();
                            zb1Var.a = jSONObject4.getInt(str6);
                            zb1Var.b = jSONObject4.getInt(str5);
                            zb1Var.c = jSONObject4.getInt(str4);
                            zb1Var.d = jSONObject4.getInt(str3);
                            String str7 = str3;
                            String str8 = str4;
                            String str9 = str5;
                            String str10 = str6;
                            zb1Var.e = (float) jSONObject4.optDouble("smx", 1.2d);
                            zb1Var.f = (float) jSONObject4.optDouble("smy", 1.2d);
                            if (z5) {
                                zb1Var.g = 7.0f;
                                zb1Var.i = false;
                                str2 = str7;
                                arrayList = arrayList2;
                            } else {
                                str2 = str7;
                                arrayList = arrayList2;
                                zb1Var.g = (float) jSONObject4.optDouble("acc", 7.0d);
                                zb1Var.i = jSONObject4.optBoolean("accEn", false);
                            }
                            arrayList3.add(zb1Var);
                            i6++;
                            arrayList2 = arrayList;
                            str4 = str8;
                            str5 = str9;
                            str6 = str10;
                            str3 = str2;
                        }
                    }
                    ArrayList arrayList4 = arrayList2;
                    ac1 ac1Var = new ac1();
                    JSONObject optJSONObject = jSONObject.optJSONObject("global");
                    if (optJSONObject != null) {
                        ac1Var.a = optJSONObject.optBoolean("en", false);
                        z2 = true;
                        ac1Var.b = optJSONObject.optInt("area", 1);
                        ac1Var.c = (float) optJSONObject.optDouble("smx", 1.2d);
                        ac1Var.d = (float) optJSONObject.optDouble("smy", 1.2d);
                        if (z5) {
                            ac1Var.e = 7.0f;
                            ac1Var.f = false;
                        } else {
                            ac1Var.e = (float) optJSONObject.optDouble("acc", 7.0d);
                            ac1Var.f = optJSONObject.optBoolean("accEn", false);
                        }
                        ac1Var.g = (float) optJSONObject.optDouble("cl", ac1Var.g);
                        ac1Var.h = (float) optJSONObject.optDouble("ct", ac1Var.h);
                        ac1Var.i = (float) optJSONObject.optDouble("cr", ac1Var.i);
                        ac1Var.j = (float) optJSONObject.optDouble("cb", ac1Var.j);
                        ac1Var.b();
                    } else {
                        z2 = true;
                    }
                    int i7 = cn0.m;
                    if (i7 == 0) {
                        z3 = z2;
                    } else {
                        z3 = false;
                    }
                    int size = arrayList3.size();
                    int i8 = 0;
                    while (i8 < size) {
                        Object obj = arrayList3.get(i8);
                        i8++;
                        zb1 zb1Var2 = (zb1) obj;
                        zb1Var2.g = Math.max(2.0f, Math.min(20.0f, zb1Var2.g));
                        if (z3) {
                            zb1Var2.i = false;
                        }
                        zb1Var2.e = eu.f(i7, zb1Var2.e);
                        zb1Var2.f = eu.f(i7, zb1Var2.f);
                    }
                    ac1Var.e = Math.max(2.0f, Math.min(20.0f, ac1Var.e));
                    if (z3) {
                        ac1Var.f = false;
                    }
                    ac1Var.c = eu.f(i7, ac1Var.c);
                    ac1Var.d = eu.f(i7, ac1Var.d);
                    te2.M(context, str, arrayList4);
                    ih0.B(context, str, arrayList4);
                    t12.K(context, str, arrayList3);
                    s42.E(context, str, ac1Var);
                    return;
                }
            }
            throw new Exception("Invalid file");
        } catch (Exception e2) {
            throw new Exception("Failed to verify file: " + e2.getMessage());
        }
    }

    public static String G(String str) {
        String trim;
        if (str == null) {
            trim = "";
        } else {
            trim = str.trim();
        }
        String[] split = trim.split("\n");
        for (int length = split.length - 1; length >= 0; length--) {
            String trim2 = split[length].trim();
            if (!trim2.isEmpty()) {
                return trim2;
            }
        }
        return "";
    }

    public static boolean H(kz kzVar, String str, String str2) {
        String[] strArr = c;
        int i2 = d;
        if (i2 >= 0) {
            kzVar.l(String.format(strArr[i2], str, yw1.n("'", str2, "'")));
            if (str2.equals(K(kzVar, str))) {
                return true;
            }
        }
        for (int i3 = 0; i3 < 5; i3++) {
            if (i3 != i2) {
                kzVar.l(String.format(strArr[i3], str, yw1.n("'", str2, "'")));
                if (str2.equals(K(kzVar, str))) {
                    d = i3;
                    return true;
                }
            }
        }
        return false;
    }

    public static String K(kz kzVar, String str) {
        return G(kzVar.l("settings get global ".concat(str)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x013f, code lost:
    
        if (r1 == null) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0141, code lost:
    
        r13.put(r1, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0144, code lost:
    
        return r12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x013f A[EDGE_INSN: B:24:0x013f->B:25:0x013f BREAK  A[LOOP:0: B:2:0x0002->B:29:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:? A[LOOP:0: B:2:0x0002->B:29:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.reflect.Type, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v14 */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v17, types: [java.lang.reflect.Type[]] */
    /* JADX WARN: Type inference failed for: r12v18 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.reflect.WildcardType] */
    /* JADX WARN: Type inference failed for: r12v3, types: [pd0] */
    /* JADX WARN: Type inference failed for: r12v4, types: [pd0] */
    /* JADX WARN: Type inference failed for: r12v5, types: [java.lang.reflect.ParameterizedType] */
    /* JADX WARN: Type inference failed for: r12v6, types: [java.lang.reflect.GenericArrayType] */
    /* JADX WARN: Type inference failed for: r12v7 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.util.HashMap] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Type L(Type type, Class cls, Type type2, HashMap hashMap) {
        Type L;
        Type[] typeArr;
        Type[] typeArr2;
        Type od0Var;
        Class cls2;
        TypeVariable typeVariable = null;
        while (true) {
            int i2 = 0;
            if (type2 instanceof TypeVariable) {
                TypeVariable typeVariable2 = type2;
                Type type3 = (Type) hashMap.get(typeVariable2);
                Class cls3 = Void.TYPE;
                if (type3 != null) {
                    if (type3 == cls3) {
                        return type2;
                    }
                    return type3;
                }
                hashMap.put(typeVariable2, cls3);
                if (typeVariable == null) {
                    typeVariable = typeVariable2;
                }
                GenericDeclaration genericDeclaration = typeVariable2.getGenericDeclaration();
                if (genericDeclaration instanceof Class) {
                    cls2 = (Class) genericDeclaration;
                } else {
                    cls2 = null;
                }
                if (cls2 != null) {
                    Type x = x(type, cls, cls2);
                    if (x instanceof ParameterizedType) {
                        TypeVariable[] typeParameters = cls2.getTypeParameters();
                        int length = typeParameters.length;
                        while (i2 < length) {
                            if (typeVariable2.equals(typeParameters[i2])) {
                                type2 = ((ParameterizedType) x).getActualTypeArguments()[i2];
                                if (type2 != typeVariable2) {
                                    break;
                                }
                            } else {
                                i2++;
                            }
                        }
                        cw1.m();
                        return null;
                    }
                }
                type2 = typeVariable2;
                if (type2 != typeVariable2) {
                }
            } else {
                if (type2 instanceof Class) {
                    Class cls4 = type2;
                    if (cls4.isArray()) {
                        Class<?> componentType = cls4.getComponentType();
                        Type L2 = L(type, cls, componentType, hashMap);
                        if (Objects.equals(componentType, L2)) {
                            type2 = cls4;
                        } else {
                            od0Var = new nd0(L2);
                            type2 = od0Var;
                        }
                    }
                }
                if (type2 instanceof GenericArrayType) {
                    type2 = (GenericArrayType) type2;
                    Type genericComponentType = type2.getGenericComponentType();
                    Type L3 = L(type, cls, genericComponentType, hashMap);
                    if (!Objects.equals(genericComponentType, L3)) {
                        od0Var = new nd0(L3);
                        type2 = od0Var;
                    }
                } else if (type2 instanceof ParameterizedType) {
                    type2 = (ParameterizedType) type2;
                    Type ownerType = type2.getOwnerType();
                    Type L4 = L(type, cls, ownerType, hashMap);
                    boolean equals = Objects.equals(L4, ownerType);
                    Type[] actualTypeArguments = type2.getActualTypeArguments();
                    int length2 = actualTypeArguments.length;
                    Type[] typeArr3 = actualTypeArguments;
                    boolean z = false;
                    while (i2 < length2) {
                        Type L5 = L(type, cls, typeArr3[i2], hashMap);
                        if (!Objects.equals(L5, typeArr3[i2])) {
                            if (!z) {
                                typeArr3 = (Type[]) typeArr3.clone();
                                z = true;
                            }
                            typeArr3[i2] = L5;
                        }
                        i2++;
                    }
                    if (!equals || z) {
                        od0Var = new od0(L4, (Class) type2.getRawType(), typeArr3);
                        type2 = od0Var;
                    }
                } else if (type2 instanceof WildcardType) {
                    type2 = (WildcardType) type2;
                    Type[] lowerBounds = type2.getLowerBounds();
                    Type[] upperBounds = type2.getUpperBounds();
                    if (lowerBounds.length == 1) {
                        Type L6 = L(type, cls, lowerBounds[0], hashMap);
                        if (L6 != lowerBounds[0]) {
                            if (L6 instanceof WildcardType) {
                                typeArr2 = ((WildcardType) L6).getLowerBounds();
                            } else {
                                typeArr2 = new Type[]{L6};
                            }
                            type2 = new pd0(new Type[]{Object.class}, typeArr2);
                        }
                    } else if (upperBounds.length == 1 && (L = L(type, cls, upperBounds[0], hashMap)) != upperBounds[0]) {
                        if (L instanceof WildcardType) {
                            typeArr = ((WildcardType) L).getUpperBounds();
                        } else {
                            typeArr = new Type[]{L};
                        }
                        type2 = new pd0(typeArr, e);
                    }
                }
            }
        }
    }

    public static final Object M(pq pqVar, ca0 ca0Var) {
        s20 s20Var;
        pq u;
        long j2;
        fo foVar;
        Thread currentThread = Thread.currentThread();
        oq oqVar = ed0.c;
        tq tqVar = (tq) pqVar.get(oqVar);
        n10 n10Var = n10.a;
        if (tqVar == null) {
            s20Var = mk1.a();
            u = th0.u(n10Var, pqVar.plus(s20Var), true);
            zu zuVar = mx.a;
            if (u != zuVar && u.get(oqVar) == null) {
                u = u.plus(zuVar);
            }
        } else {
            s20Var = (s20) mk1.a.get();
            u = th0.u(n10Var, pqVar, true);
            zu zuVar2 = mx.a;
            if (u != zuVar2 && u.get(oqVar) == null) {
                u = u.plus(zuVar2);
            }
        }
        di diVar = new di(u, currentThread, s20Var);
        diVar.W(cr.a, diVar, ca0Var);
        s20 s20Var2 = diVar.e;
        if (s20Var2 != null) {
            int i2 = s20.f;
            s20Var2.r(false);
        }
        while (!Thread.interrupted()) {
            try {
                if (s20Var2 != null) {
                    j2 = s20Var2.s();
                } else {
                    j2 = Long.MAX_VALUE;
                }
                if (!diVar.F()) {
                    LockSupport.parkNanos(diVar, j2);
                } else {
                    if (s20Var2 != null) {
                        int i3 = s20.f;
                        s20Var2.p(false);
                    }
                    Object L = iw1.L(diVar.A());
                    if (L instanceof fo) {
                        foVar = (fo) L;
                    } else {
                        foVar = null;
                    }
                    if (foVar == null) {
                        return L;
                    }
                    throw foVar.a;
                }
            } catch (Throwable th) {
                if (s20Var2 != null) {
                    int i4 = s20.f;
                    s20Var2.p(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        diVar.o(interruptedException);
        throw interruptedException;
    }

    public static Object N(ca0 ca0Var) {
        return M(n10.a, ca0Var);
    }

    public static void Q(Object obj, String str) {
        String name;
        if (obj == null) {
            name = "null";
        } else {
            name = obj.getClass().getName();
        }
        ClassCastException classCastException = new ClassCastException(yw1.n(name, " cannot be cast to ", str));
        th0.L(yn1.class.getName(), classCastException);
        throw classCastException;
    }

    public static String R(Type type) {
        if (type instanceof Class) {
            return ((Class) type).getName();
        }
        return type.toString();
    }

    public static void T(int i2, String str, int i3) {
        cs2.a.y(i2, str);
    }

    public static int U(long j2) {
        if (j2 > 2147483647L) {
            return Integer.MAX_VALUE;
        }
        if (j2 < -2147483648L) {
            return Integer.MIN_VALUE;
        }
        return (int) j2;
    }

    public static int a(List list, int i2) {
        return (list.hashCode() + i2) * 31;
    }

    public static final URL b(URL url, uu0 uu0Var, iz0 iz0Var) {
        uu0Var.getClass();
        String str = uu0Var.c;
        String url2 = url.toString();
        url2.getClass();
        String str2 = "%5Bgw_fbsaeid%5D";
        if (iz0Var != null) {
            str2 = (String) iz0Var.a("gads_firebase_analytics_url_macro", "%5Bgw_fbsaeid%5D", is.a$25);
        }
        Uri.Builder buildUpon = Uri.parse(rh1.h0(url2, str2, str)).buildUpon();
        buildUpon.appendQueryParameter("gmp_app_id", uu0Var.a);
        buildUpon.appendQueryParameter("fbs_aiid", uu0Var.b);
        if (buildUpon.build().getQueryParameter("fbs_aeid") == null) {
            buildUpon.appendQueryParameter("fbs_aeid", str);
        }
        return new URL(buildUpon.build().toString());
    }

    public static void c(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        throw new IllegalStateException(cls.getCanonicalName() + " must be set");
    }

    public static void d(ThreadPoolExecutor threadPoolExecutor, int i2, iz0 iz0Var) {
        iz0Var.getClass();
        int i3 = qy.d;
        threadPoolExecutor.setKeepAliveTime(qy.e(((qy) iz0Var.a("gad:thread_keep_alive_time", new qy(b5.T(10, sy.SECONDS)), is.a$17)).a), TimeUnit.MILLISECONDS);
        if (i2 > threadPoolExecutor.getMaximumPoolSize()) {
            threadPoolExecutor.setMaximumPoolSize(i2);
            threadPoolExecutor.setCorePoolSize(i2);
        } else {
            threadPoolExecutor.setCorePoolSize(i2);
            threadPoolExecutor.setMaximumPoolSize(i2);
        }
    }

    public static void e(Object obj) {
        if (obj != null) {
            return;
        }
        cw1.o("Cannot return null from a non- @Provides method");
    }

    public static void f(int i2, Object obj) {
        int i3;
        if (obj != null) {
            if (obj instanceof y90) {
                if (obj instanceof la0) {
                    i3 = ((la0) obj).getArity();
                } else if (obj instanceof m90) {
                    i3 = 0;
                } else if (obj instanceof o90) {
                    i3 = 1;
                } else if (obj instanceof ca0) {
                    i3 = 2;
                } else if (obj instanceof da0) {
                    i3 = 3;
                } else {
                    i3 = -1;
                }
                if (i3 == i2) {
                    return;
                }
            }
            Q(obj, "kotlin.jvm.functions.Function" + i2);
            throw null;
        }
    }

    public static final void g(o90 o90Var, Object obj, pq pqVar) {
        go h2 = h(o90Var, obj, null);
        if (h2 != null) {
            D(pqVar, h2);
        }
    }

    /* JADX WARN: Type inference failed for: r4v1, types: [go, java.lang.RuntimeException] */
    public static final go h(o90 o90Var, Object obj, go goVar) {
        try {
            o90Var.invoke(obj);
            return goVar;
        } catch (Throwable th) {
            if (goVar != null && goVar.getCause() != th) {
                s42.e(goVar, th);
                return goVar;
            }
            return new RuntimeException("Exception in undelivered element handler for " + obj, th);
        }
    }

    public static Type i(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            if (cls.isArray()) {
                return new nd0(i(cls.getComponentType()));
            }
            return cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new od0(parameterizedType.getOwnerType(), (Class) parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new nd0(((GenericArrayType) type).getGenericComponentType());
        }
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            return new pd0(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
        }
        return type;
    }

    public static void m(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            cw1.h("Primitive type is not allowed");
        }
    }

    public static int n(b51 b51Var, s00 s00Var, View view, View view2, q41 q41Var, boolean z) {
        if (q41Var.v() != 0 && b51Var.b() != 0 && view != null && view2 != null) {
            if (!z) {
                return Math.abs(q41.H(view) - q41.H(view2)) + 1;
            }
            return Math.min(s00Var.l(), s00Var.b(view2) - s00Var.e(view));
        }
        return 0;
    }

    public static int o(b51 b51Var, s00 s00Var, View view, View view2, q41 q41Var, boolean z, boolean z2) {
        int max;
        if (q41Var.v() == 0 || b51Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int min = Math.min(q41.H(view), q41.H(view2));
        int max2 = Math.max(q41.H(view), q41.H(view2));
        if (z2) {
            max = Math.max(0, (b51Var.b() - max2) - 1);
        } else {
            max = Math.max(0, min);
        }
        if (!z) {
            return max;
        }
        return Math.round((max * (Math.abs(s00Var.b(view2) - s00Var.e(view)) / (Math.abs(q41.H(view) - q41.H(view2)) + 1))) + (s00Var.k() - s00Var.e(view)));
    }

    public static int p(b51 b51Var, s00 s00Var, View view, View view2, q41 q41Var, boolean z) {
        if (q41Var.v() != 0 && b51Var.b() != 0 && view != null && view2 != null) {
            if (!z) {
                return b51Var.b();
            }
            return (int) (((s00Var.b(view2) - s00Var.e(view)) / (Math.abs(q41.H(view) - q41.H(view2)) + 1)) * b51Var.b());
        }
        return 0;
    }

    public static String q(JSONObject jSONObject) {
        StringBuilder sb = new StringBuilder("v=");
        boolean z = true;
        int optInt = jSONObject.optInt("version", 1);
        if (optInt < 3) {
            z = false;
        }
        sb.append(optInt);
        sb.append(';');
        JSONArray optJSONArray = jSONObject.optJSONArray("triggers");
        char c2 = ':';
        String str = "id";
        if (optJSONArray != null) {
            int i2 = 0;
            while (i2 < optJSONArray.length()) {
                JSONObject jSONObject2 = optJSONArray.getJSONObject(i2);
                sb.append("t[");
                sb.append(jSONObject2.optInt(str));
                sb.append(c2);
                sb.append(jSONObject2.optInt("bx"));
                sb.append(',');
                sb.append(jSONObject2.optInt("by"));
                sb.append(',');
                sb.append(jSONObject2.optInt("bs"));
                sb.append(',');
                sb.append(jSONObject2.optBoolean("bt"));
                sb.append(']');
                JSONArray optJSONArray2 = jSONObject2.optJSONArray("targets");
                if (optJSONArray2 != null) {
                    int i3 = 0;
                    while (i3 < optJSONArray2.length()) {
                        JSONObject jSONObject3 = optJSONArray2.getJSONObject(i3);
                        sb.append("g[");
                        sb.append(jSONObject3.optInt(str));
                        sb.append(c2);
                        sb.append(jSONObject3.optInt("tx"));
                        sb.append(',');
                        sb.append(jSONObject3.optInt("ty"));
                        sb.append(',');
                        sb.append(jSONObject3.optInt("md"));
                        sb.append(',');
                        sb.append(jSONObject3.optDouble("cd"));
                        sb.append(',');
                        sb.append(jSONObject3.optDouble("ci"));
                        sb.append(',');
                        sb.append(jSONObject3.optInt("rr"));
                        sb.append(',');
                        sb.append(jSONObject3.optInt("dj"));
                        sb.append(',');
                        sb.append(jSONObject3.optInt("ij"));
                        sb.append(']');
                        i3++;
                        str = str;
                        c2 = ':';
                    }
                }
                i2++;
                str = str;
                c2 = ':';
            }
        }
        String str2 = str;
        JSONArray optJSONArray3 = jSONObject.optJSONArray("sensitivities");
        if (optJSONArray3 != null) {
            int i4 = 0;
            while (i4 < optJSONArray3.length()) {
                JSONObject jSONObject4 = optJSONArray3.getJSONObject(i4);
                sb.append("s[");
                String str3 = str2;
                sb.append(jSONObject4.optInt(str3));
                sb.append(':');
                sb.append(jSONObject4.optInt("bx"));
                sb.append(',');
                sb.append(jSONObject4.optInt("by"));
                sb.append(',');
                sb.append(jSONObject4.optInt("bs"));
                sb.append(',');
                JSONArray jSONArray = optJSONArray3;
                boolean z2 = z;
                sb.append(jSONObject4.optDouble("smx"));
                sb.append(',');
                sb.append(jSONObject4.optDouble("smy"));
                sb.append(',');
                sb.append(jSONObject4.optDouble("acc"));
                if (z2) {
                    sb.append(',');
                    sb.append(jSONObject4.optBoolean("accEn"));
                }
                sb.append(']');
                i4++;
                z = z2;
                optJSONArray3 = jSONArray;
                str2 = str3;
            }
        }
        boolean z3 = z;
        JSONObject optJSONObject = jSONObject.optJSONObject("global");
        if (optJSONObject != null) {
            sb.append("gl[");
            sb.append(optJSONObject.optBoolean("en"));
            sb.append(',');
            sb.append(optJSONObject.optInt("area"));
            sb.append(',');
            sb.append(optJSONObject.optDouble("smx"));
            sb.append(',');
            sb.append(optJSONObject.optDouble("smy"));
            sb.append(',');
            sb.append(optJSONObject.optDouble("acc"));
            if (z3) {
                sb.append(',');
                sb.append(optJSONObject.optBoolean("accEn"));
            }
            if (optJSONObject.has("cl")) {
                sb.append(',');
                sb.append(optJSONObject.optDouble("cl"));
                sb.append(',');
                sb.append(optJSONObject.optDouble("ct"));
                sb.append(',');
                sb.append(optJSONObject.optDouble("cr"));
                sb.append(',');
                sb.append(optJSONObject.optDouble("cb"));
            }
            sb.append(']');
        }
        String sb2 = sb.toString();
        Mac mac = Mac.getInstance("HmacSHA256");
        Charset charset = StandardCharsets.UTF_8;
        mac.init(new SecretKeySpec("uqeN'Z/vuKb*rT~E|y<yW<et#{Z{H&=e,NvWWBRf".getBytes(charset), "HmacSHA256"));
        return Base64.encodeToString(mac.doFinal(sb2.getBytes(charset)), 2);
    }

    public static void r(kz kzVar, String str) {
        kzVar.l("settings delete global ".concat(str));
        if (!K(kzVar, str).equals("null")) {
            kzVar.l("settings --user 0 delete global ".concat(str));
            if (K(kzVar, str).equals("null")) {
                return;
            }
            kzVar.l("content delete --uri content://settings/global --where \"name='" + str + "'\"");
        }
    }

    public static boolean s(Type type, Type type2) {
        if (type == type2) {
            return true;
        }
        if (type instanceof Class) {
            return type.equals(type2);
        }
        if (type instanceof ParameterizedType) {
            if (!(type2 instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) type;
            ParameterizedType parameterizedType2 = (ParameterizedType) type2;
            if (Objects.equals(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments())) {
                return true;
            }
            return false;
        }
        if (type instanceof GenericArrayType) {
            if (!(type2 instanceof GenericArrayType)) {
                return false;
            }
            return s(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            if (Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds())) {
                return true;
            }
            return false;
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        if (Objects.equals(typeVariable.getGenericDeclaration(), typeVariable2.getGenericDeclaration()) && typeVariable.getName().equals(typeVariable2.getName())) {
            return true;
        }
        return false;
    }

    public static String t(sj sjVar) {
        StringBuilder sb = new StringBuilder(sjVar.size());
        for (int i2 = 0; i2 < sjVar.size(); i2++) {
            byte b2 = sjVar.b(i2);
            if (b2 != 34) {
                if (b2 != 39) {
                    if (b2 != 92) {
                        switch (b2) {
                            case 7:
                                sb.append("\\a");
                                break;
                            case 8:
                                sb.append("\\b");
                                break;
                            case 9:
                                sb.append("\\t");
                                break;
                            case 10:
                                sb.append("\\n");
                                break;
                            case 11:
                                sb.append("\\v");
                                break;
                            case 12:
                                sb.append("\\f");
                                break;
                            case 13:
                                sb.append("\\r");
                                break;
                            default:
                                if (b2 >= 32 && b2 <= 126) {
                                    sb.append((char) b2);
                                    break;
                                } else {
                                    sb.append('\\');
                                    sb.append((char) (((b2 >>> 6) & 3) + 48));
                                    sb.append((char) (((b2 >>> 3) & 7) + 48));
                                    sb.append((char) ((b2 & 7) + 48));
                                    break;
                                }
                                break;
                        }
                    } else {
                        sb.append("\\\\");
                    }
                } else {
                    sb.append("\\'");
                }
            } else {
                sb.append("\\\"");
            }
        }
        return sb.toString();
    }

    public static JSONObject u(Context context, String str) {
        String str2;
        String str3;
        ArrayList I = te2.I(context, str);
        ih0.m(context, str, I);
        ArrayList I2 = t12.I(context, str);
        ac1 x = s42.x(context, str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("package", str);
        jSONObject.put("version", 3);
        JSONArray jSONArray = new JSONArray();
        int size = I.size();
        int i2 = 0;
        while (true) {
            str2 = "bs";
            str3 = "by";
            if (i2 >= size) {
                break;
            }
            Object obj = I.get(i2);
            i2++;
            gm1 gm1Var = (gm1) obj;
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("id", gm1Var.a);
            jSONObject2.put("bx", gm1Var.b);
            jSONObject2.put("by", gm1Var.c);
            jSONObject2.put("bs", gm1Var.d);
            jSONObject2.put("bt", gm1Var.f);
            JSONArray jSONArray2 = new JSONArray();
            ArrayList arrayList = gm1Var.g;
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                Object obj2 = arrayList.get(i3);
                i3++;
                jj1 jj1Var = (jj1) obj2;
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("id", jj1Var.a);
                jSONObject3.put("tx", jj1Var.b);
                jSONObject3.put("ty", jj1Var.c);
                jSONObject3.put("md", jj1Var.d);
                jSONObject3.put("cd", jj1Var.e);
                jSONObject3.put("ci", jj1Var.f);
                jSONObject3.put("rr", jj1Var.g);
                jSONObject3.put("dj", jj1Var.h);
                jSONObject3.put("ij", jj1Var.i);
                jSONArray2.put(jSONObject3);
                size = size;
                I = I;
            }
            jSONObject2.put("targets", jSONArray2);
            jSONArray.put(jSONObject2);
            I = I;
        }
        jSONObject.put("triggers", jSONArray);
        JSONArray jSONArray3 = new JSONArray();
        int size3 = I2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = I2.get(i4);
            i4++;
            zb1 zb1Var = (zb1) obj3;
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("id", zb1Var.a);
            jSONObject4.put("bx", zb1Var.b);
            jSONObject4.put(str3, zb1Var.c);
            jSONObject4.put(str2, zb1Var.d);
            jSONObject4.put("smx", zb1Var.e);
            jSONObject4.put("smy", zb1Var.f);
            jSONObject4.put("acc", zb1Var.g);
            jSONObject4.put("accEn", zb1Var.i);
            jSONArray3.put(jSONObject4);
            size3 = size3;
            str3 = str3;
            str2 = str2;
        }
        jSONObject.put("sensitivities", jSONArray3);
        JSONObject jSONObject5 = new JSONObject();
        jSONObject5.put("en", x.a);
        jSONObject5.put("area", x.b);
        jSONObject5.put("smx", x.c);
        jSONObject5.put("smy", x.d);
        jSONObject5.put("acc", x.e);
        jSONObject5.put("accEn", x.f);
        jSONObject5.put("cl", x.g);
        jSONObject5.put("ct", x.h);
        jSONObject5.put("cr", x.i);
        jSONObject5.put("cb", x.j);
        jSONObject.put("global", jSONObject5);
        try {
            jSONObject.put("sig", q(jSONObject));
            return jSONObject;
        } catch (Exception e2) {
            throw new JSONException("Failed to create file:" + e2.getMessage());
        }
    }

    public static InvocationHandler v() {
        return (InvocationHandler) Class.forName("org.chromium.support_lib_glue.SupportLibReflectionUtil", false, WebView.getWebViewClassLoader()).getDeclaredMethod("createWebViewProviderFactory", null).invoke(null, null);
    }

    public static Type x(Type type, Class cls, Class cls2) {
        if (cls2 == cls) {
            return type;
        }
        if (cls2.isInterface()) {
            Class<?>[] interfaces = cls.getInterfaces();
            int length = interfaces.length;
            for (int i2 = 0; i2 < length; i2++) {
                Class<?> cls3 = interfaces[i2];
                if (cls3 == cls2) {
                    return cls.getGenericInterfaces()[i2];
                }
                if (cls2.isAssignableFrom(cls3)) {
                    return x(cls.getGenericInterfaces()[i2], interfaces[i2], cls2);
                }
            }
        }
        if (!cls.isInterface()) {
            while (cls != Object.class) {
                Class<?> superclass = cls.getSuperclass();
                if (superclass == cls2) {
                    return cls.getGenericSuperclass();
                }
                if (cls2.isAssignableFrom(superclass)) {
                    return x(cls.getGenericSuperclass(), superclass, cls2);
                }
                cls = superclass;
            }
        }
        return cls2;
    }

    public static Class y(Type type) {
        String name;
        if (type instanceof Class) {
            return (Class) type;
        }
        if (type instanceof ParameterizedType) {
            return (Class) ((ParameterizedType) type).getRawType();
        }
        if (type instanceof GenericArrayType) {
            return Array.newInstance((Class<?>) y(((GenericArrayType) type).getGenericComponentType()), 0).getClass();
        }
        if (type instanceof TypeVariable) {
            return Object.class;
        }
        if (type instanceof WildcardType) {
            return y(((WildcardType) type).getUpperBounds()[0]);
        }
        if (type == null) {
            name = "null";
        } else {
            name = type.getClass().getName();
        }
        s8.j("Expected a Class, ParameterizedType, or GenericArrayType, but <", type, "> is of type ", name);
        return null;
    }

    public abstract int B();

    public abstract ViewPropertyAnimator C(View view, int i2);

    public abstract boolean F();

    public abstract void I(i1 i1Var, i1 i1Var2);

    public abstract void J(i1 i1Var, Thread thread);

    public abstract void O(boolean z);

    public abstract void P(boolean z);

    public abstract TransformationMethod S(TransformationMethod transformationMethod);

    public abstract boolean j(k1 k1Var, w0 w0Var, w0 w0Var2);

    public abstract boolean k(k1 k1Var, Object obj, Object obj2);

    public abstract boolean l(k1 k1Var, i1 i1Var, i1 i1Var2);

    public abstract InputFilter[] w(InputFilter[] inputFilterArr);

    public abstract int z(View view, ViewGroup.MarginLayoutParams marginLayoutParams);
}
