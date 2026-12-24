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
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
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

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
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

    public static void E(Context context, String str, JSONObject jSONObject) throws JSONException, zr0 {
        boolean z;
        String strOptString = jSONObject.optString("sig", null);
        try {
            String strQ = q(jSONObject);
            if (strOptString != null && strQ != null && strOptString.length() == strQ.length()) {
                int iCharAt = 0;
                for (int i2 = 0; i2 < strOptString.length(); i2++) {
                    iCharAt |= strOptString.charAt(i2) ^ strQ.charAt(i2);
                }
                if (iCharAt == 0) {
                    boolean z2 = true;
                    boolean z3 = jSONObject.optInt("version", 1) < 3;
                    ArrayList arrayList = new ArrayList();
                    JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("triggers");
                    String str2 = "bs";
                    String str3 = "by";
                    String str4 = "bx";
                    String str5 = "id";
                    if (jSONArrayOptJSONArray != null) {
                        int i3 = 0;
                        while (i3 < jSONArrayOptJSONArray.length()) {
                            JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i3);
                            gm1 gm1Var = new gm1();
                            gm1Var.a = jSONObject2.getInt("id");
                            gm1Var.b = jSONObject2.getInt("bx");
                            gm1Var.c = jSONObject2.getInt("by");
                            gm1Var.d = jSONObject2.getInt("bs");
                            gm1Var.f = jSONObject2.optBoolean("bt", z2);
                            JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("targets");
                            if (jSONArrayOptJSONArray2 != null) {
                                int i4 = 0;
                                while (i4 < jSONArrayOptJSONArray2.length()) {
                                    JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i4);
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
                                    i4++;
                                    i3 = i3;
                                    z3 = z3;
                                    jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                                    jSONArrayOptJSONArray2 = jSONArrayOptJSONArray2;
                                }
                            }
                            arrayList.add(gm1Var);
                            i3++;
                            z3 = z3;
                            jSONArrayOptJSONArray = jSONArrayOptJSONArray;
                            z2 = true;
                        }
                    }
                    boolean z4 = z3;
                    ArrayList arrayList2 = new ArrayList();
                    JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("sensitivities");
                    if (jSONArrayOptJSONArray3 != null) {
                        int i5 = 0;
                        while (i5 < jSONArrayOptJSONArray3.length()) {
                            JSONObject jSONObject4 = jSONArrayOptJSONArray3.getJSONObject(i5);
                            zb1 zb1Var = new zb1();
                            zb1Var.a = jSONObject4.getInt(str5);
                            zb1Var.b = jSONObject4.getInt(str4);
                            zb1Var.c = jSONObject4.getInt(str3);
                            zb1Var.d = jSONObject4.getInt(str2);
                            String str6 = str2;
                            String str7 = str3;
                            String str8 = str4;
                            String str9 = str5;
                            zb1Var.e = (float) jSONObject4.optDouble("smx", 1.2d);
                            zb1Var.f = (float) jSONObject4.optDouble("smy", 1.2d);
                            if (z4) {
                                zb1Var.g = 7.0f;
                                zb1Var.i = false;
                            } else {
                                zb1Var.g = (float) jSONObject4.optDouble("acc", 7.0d);
                                zb1Var.i = jSONObject4.optBoolean("accEn", false);
                            }
                            arrayList2.add(zb1Var);
                            i5++;
                            arrayList = arrayList;
                            str3 = str7;
                            str4 = str8;
                            str5 = str9;
                            str2 = str6;
                        }
                    }
                    ArrayList arrayList3 = arrayList;
                    ac1 ac1Var = new ac1();
                    JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("global");
                    if (jSONObjectOptJSONObject != null) {
                        ac1Var.a = jSONObjectOptJSONObject.optBoolean("en", false);
                        z = true;
                        ac1Var.b = jSONObjectOptJSONObject.optInt("area", 1);
                        ac1Var.c = (float) jSONObjectOptJSONObject.optDouble("smx", 1.2d);
                        ac1Var.d = (float) jSONObjectOptJSONObject.optDouble("smy", 1.2d);
                        if (z4) {
                            ac1Var.e = 7.0f;
                            ac1Var.f = false;
                        } else {
                            ac1Var.e = (float) jSONObjectOptJSONObject.optDouble("acc", 7.0d);
                            ac1Var.f = jSONObjectOptJSONObject.optBoolean("accEn", false);
                        }
                        ac1Var.g = (float) jSONObjectOptJSONObject.optDouble("cl", ac1Var.g);
                        ac1Var.h = (float) jSONObjectOptJSONObject.optDouble("ct", ac1Var.h);
                        ac1Var.i = (float) jSONObjectOptJSONObject.optDouble("cr", ac1Var.i);
                        ac1Var.j = (float) jSONObjectOptJSONObject.optDouble("cb", ac1Var.j);
                        ac1Var.b();
                    } else {
                        z = true;
                    }
                    int i6 = cn0.m;
                    boolean z5 = i6 == 0 ? z : false;
                    int size = arrayList2.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj = arrayList2.get(i7);
                        i7++;
                        zb1 zb1Var2 = (zb1) obj;
                        zb1Var2.g = Math.max(2.0f, Math.min(20.0f, zb1Var2.g));
                        if (z5) {
                            zb1Var2.i = false;
                        }
                        zb1Var2.e = eu.f(i6, zb1Var2.e);
                        zb1Var2.f = eu.f(i6, zb1Var2.f);
                    }
                    ac1Var.e = Math.max(2.0f, Math.min(20.0f, ac1Var.e));
                    if (z5) {
                        ac1Var.f = false;
                    }
                    ac1Var.c = eu.f(i6, ac1Var.c);
                    ac1Var.d = eu.f(i6, ac1Var.d);
                    te2.M(context, str, arrayList3);
                    ih0.B(context, str, arrayList3);
                    t12.K(context, str, arrayList2);
                    s42.E(context, str, ac1Var);
                    return;
                }
            }
            throw new zr0("Invalid file");
        } catch (Exception e2) {
            throw new zr0("Failed to verify file: " + e2.getMessage());
        }
    }

    public static String G(String str) {
        String[] strArrSplit = (str == null ? "" : str.trim()).split("\n");
        for (int length = strArrSplit.length - 1; length >= 0; length--) {
            String strTrim = strArrSplit[length].trim();
            if (!strTrim.isEmpty()) {
                return strTrim;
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

    /* JADX WARN: Code duplicated, block: B:29:0x0054  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0083  */
    /* JADX WARN: Code duplicated, block: B:46:0x0095  */
    /* JADX WARN: Code duplicated, block: B:47:0x009b  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:54:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:68:0x0103  */
    /* JADX WARN: Code duplicated, block: B:69:0x010a  */
    /* JADX WARN: Code duplicated, block: B:71:0x011b  */
    /* JADX WARN: Code duplicated, block: B:77:0x012c  */
    /* JADX WARN: Code duplicated, block: B:78:0x0133  */
    /* JADX WARN: Code duplicated, block: B:93:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r12v0, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.lang.reflect.Type] */
    /* JADX WARN: Type inference failed for: r12v10, types: [java.lang.Object, java.lang.reflect.Type] */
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
    /* JADX WARN: Type inference failed for: r2v3 */
    public static Type L(Type type, Class cls, Type type2, HashMap map) {
        Type[] lowerBounds;
        Type[] upperBounds;
        Type typeL;
        Type[] upperBounds2;
        Type typeL2;
        Type[] lowerBounds2;
        boolean zEquals;
        int length;
        Type[] typeArr;
        boolean z;
        Type od0Var;
        Type typeL3;
        Type genericComponentType;
        Type typeL4;
        TypeVariable typeVariable;
        TypeVariable typeVariable2 = null;
        do {
            int i2 = 0;
            if (!(type2 instanceof TypeVariable)) {
                if (!(type2 instanceof Class)) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1) {
                                    break;
                                }
                                if (typeL instanceof WildcardType) {
                                    upperBounds2 = ((WildcardType) typeL).getUpperBounds();
                                } else {
                                    upperBounds2 = new Type[]{typeL};
                                }
                                type2 = new pd0(upperBounds2, e);
                                break;
                            }
                            typeL2 = L(type, cls, lowerBounds[0], map);
                            if (typeL2 != lowerBounds[0]) {
                                break;
                            }
                            if (typeL2 instanceof WildcardType) {
                                lowerBounds2 = ((WildcardType) typeL2).getLowerBounds();
                            } else {
                                lowerBounds2 = new Type[]{typeL2};
                            }
                            type2 = new pd0(new Type[]{Object.class}, lowerBounds2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType = type2.getOwnerType();
                        Type typeL5 = L(type, cls, ownerType, map);
                        zEquals = Objects.equals(typeL5, ownerType);
                        Type[] actualTypeArguments = type2.getActualTypeArguments();
                        length = actualTypeArguments.length;
                        typeArr = actualTypeArguments;
                        z = false;
                        while (i2 < length) {
                            typeL3 = L(type, cls, typeArr[i2], map);
                            if (Objects.equals(typeL3, typeArr[i2])) {
                                if (!z) {
                                    typeArr = (Type[]) typeArr.clone();
                                    z = true;
                                }
                                typeArr[i2] = typeL3;
                            }
                            i2++;
                        }
                        if (!zEquals) {
                        }
                        od0Var = new od0(typeL5, (Class) type2.getRawType(), typeArr);
                        type2 = od0Var;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeL4 = L(type, cls, genericComponentType, map);
                    if (Objects.equals(genericComponentType, typeL4)) {
                        od0Var = new nd0(typeL4);
                        type2 = od0Var;
                        break;
                    }
                    break;
                }
                Class cls2 = (Class) type2;
                if (!cls2.isArray()) {
                    if (type2 instanceof GenericArrayType) {
                        if (type2 instanceof ParameterizedType) {
                            if (type2 instanceof WildcardType) {
                                break;
                            }
                            type2 = (WildcardType) type2;
                            lowerBounds = type2.getLowerBounds();
                            upperBounds = type2.getUpperBounds();
                            if (lowerBounds.length == 1) {
                                if (upperBounds.length != 1 && (typeL = L(type, cls, upperBounds[0], map)) != upperBounds[0]) {
                                    if (typeL instanceof WildcardType) {
                                        upperBounds2 = ((WildcardType) typeL).getUpperBounds();
                                    } else {
                                        upperBounds2 = new Type[]{typeL};
                                    }
                                    type2 = new pd0(upperBounds2, e);
                                    break;
                                }
                                break;
                                break;
                            }
                            typeL2 = L(type, cls, lowerBounds[0], map);
                            if (typeL2 != lowerBounds[0]) {
                                break;
                            }
                            if (typeL2 instanceof WildcardType) {
                                lowerBounds2 = ((WildcardType) typeL2).getLowerBounds();
                            } else {
                                lowerBounds2 = new Type[]{typeL2};
                            }
                            type2 = new pd0(new Type[]{Object.class}, lowerBounds2);
                            break;
                        }
                        type2 = (ParameterizedType) type2;
                        Type ownerType2 = type2.getOwnerType();
                        Type typeL6 = L(type, cls, ownerType2, map);
                        zEquals = Objects.equals(typeL6, ownerType2);
                        Type[] actualTypeArguments2 = type2.getActualTypeArguments();
                        length = actualTypeArguments2.length;
                        typeArr = actualTypeArguments2;
                        z = false;
                        while (i2 < length) {
                            typeL3 = L(type, cls, typeArr[i2], map);
                            if (Objects.equals(typeL3, typeArr[i2])) {
                                if (!z) {
                                    typeArr = (Type[]) typeArr.clone();
                                    z = true;
                                }
                                typeArr[i2] = typeL3;
                            }
                            i2++;
                        }
                        if (!zEquals && !z) {
                            break;
                        }
                        od0Var = new od0(typeL6, (Class) type2.getRawType(), typeArr);
                        type2 = od0Var;
                        break;
                    }
                    type2 = (GenericArrayType) type2;
                    genericComponentType = type2.getGenericComponentType();
                    typeL4 = L(type, cls, genericComponentType, map);
                    if (Objects.equals(genericComponentType, typeL4)) {
                        break;
                    }
                    od0Var = new nd0(typeL4);
                    type2 = od0Var;
                    break;
                }
                Class<?> componentType = cls2.getComponentType();
                Type typeL7 = L(type, cls, componentType, map);
                if (!Objects.equals(componentType, typeL7)) {
                    od0Var = new nd0(typeL7);
                    type2 = od0Var;
                    break;
                }
                type2 = cls2;
                break;
            }
            typeVariable = (TypeVariable) type2;
            Type type3 = (Type) map.get(typeVariable);
            Class cls3 = Void.TYPE;
            if (type3 != null) {
                return type3 == cls3 ? type2 : type3;
            }
            map.put(typeVariable, cls3);
            if (typeVariable2 == null) {
                typeVariable2 = typeVariable;
            }
            GenericDeclaration genericDeclaration = typeVariable.getGenericDeclaration();
            Class cls4 = genericDeclaration instanceof Class ? (Class) genericDeclaration : null;
            if (cls4 == null) {
                type2 = typeVariable;
            } else {
                Type typeX = x(type, cls, cls4);
                if (typeX instanceof ParameterizedType) {
                    TypeVariable[] typeParameters = cls4.getTypeParameters();
                    int length2 = typeParameters.length;
                    while (true) {
                        if (i2 >= length2) {
                            cw1.m();
                            return null;
                        }
                        if (typeVariable.equals(typeParameters[i2])) {
                            type2 = ((ParameterizedType) typeX).getActualTypeArguments()[i2];
                            break;
                        }
                        i2++;
                    }
                } else {
                    type2 = typeVariable;
                }
            }
        } while (type2 != typeVariable);
        if (typeVariable2 != null) {
            map.put(typeVariable2, type2);
        }
        return type2;
    }

    public static final Object M(pq pqVar, ca0 ca0Var) {
        s20 s20VarA;
        pq pqVarU;
        Thread threadCurrentThread = Thread.currentThread();
        oq oqVar = ed0.c;
        tq tqVar = (tq) pqVar.get(oqVar);
        n10 n10Var = n10.a;
        if (tqVar == null) {
            s20VarA = mk1.a();
            pqVarU = th0.u(n10Var, pqVar.plus(s20VarA), true);
            zu zuVar = mx.a;
            if (pqVarU != zuVar && pqVarU.get(oqVar) == null) {
                pqVarU = pqVarU.plus(zuVar);
            }
        } else {
            s20VarA = (s20) mk1.a.get();
            pqVarU = th0.u(n10Var, pqVar, true);
            zu zuVar2 = mx.a;
            if (pqVarU != zuVar2 && pqVarU.get(oqVar) == null) {
                pqVarU = pqVarU.plus(zuVar2);
            }
        }
        di diVar = new di(pqVarU, threadCurrentThread, s20VarA);
        diVar.W(cr.a, diVar, ca0Var);
        s20 s20Var = diVar.e;
        if (s20Var != null) {
            int i2 = s20.f;
            s20Var.r(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jS = s20Var != null ? s20Var.s() : Long.MAX_VALUE;
                if (diVar.F()) {
                    if (s20Var != null) {
                        int i3 = s20.f;
                        s20Var.p(false);
                    }
                    Object objL = iw1.L(diVar.A());
                    fo foVar = objL instanceof fo ? (fo) objL : null;
                    if (foVar == null) {
                        return objL;
                    }
                    throw foVar.a;
                }
                LockSupport.parkNanos(diVar, jS);
            } catch (Throwable th) {
                if (s20Var != null) {
                    int i4 = s20.f;
                    s20Var.p(false);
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
        ClassCastException classCastException = new ClassCastException(yw1.n(obj == null ? "null" : obj.getClass().getName(), " cannot be cast to ", str));
        th0.L(yn1.class.getName(), classCastException);
        throw classCastException;
    }

    public static String R(Type type) {
        return type instanceof Class ? ((Class) type).getName() : type.toString();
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
        String string = url.toString();
        string.getClass();
        Uri.Builder builderBuildUpon = Uri.parse(rh1.h0(string, iz0Var != null ? (String) iz0Var.a("gads_firebase_analytics_url_macro", "%5Bgw_fbsaeid%5D", is.a$25) : "%5Bgw_fbsaeid%5D", str)).buildUpon();
        builderBuildUpon.appendQueryParameter("gmp_app_id", uu0Var.a);
        builderBuildUpon.appendQueryParameter("fbs_aiid", uu0Var.b);
        if (builderBuildUpon.build().getQueryParameter("fbs_aeid") == null) {
            builderBuildUpon.appendQueryParameter("fbs_aeid", str);
        }
        return new URL(builderBuildUpon.build().toString());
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
        int arity;
        if (obj != null) {
            if (obj instanceof y90) {
                if (obj instanceof la0) {
                    arity = ((la0) obj).getArity();
                } else if (obj instanceof m90) {
                    arity = 0;
                } else if (obj instanceof o90) {
                    arity = 1;
                } else if (obj instanceof ca0) {
                    arity = 2;
                } else {
                    arity = obj instanceof da0 ? 3 : -1;
                }
                if (arity == i2) {
                    return;
                }
            }
            Q(obj, "kotlin.jvm.functions.Function" + i2);
            throw null;
        }
    }

    public static final void g(o90 o90Var, Object obj, pq pqVar) {
        go goVarH = h(o90Var, obj, null);
        if (goVarH != null) {
            D(pqVar, goVarH);
        }
    }

    public static final go h(o90 o90Var, Object obj, go goVar) {
        try {
            o90Var.invoke(obj);
            return goVar;
        } catch (Throwable th) {
            if (goVar != null && goVar.getCause() != th) {
                s42.e(goVar, th);
                return goVar;
            }
            return new go("Exception in undelivered element handler for " + obj, th);
        }
    }

    public static Type i(Type type) {
        if (type instanceof Class) {
            Class cls = (Class) type;
            return cls.isArray() ? new nd0(i(cls.getComponentType())) : cls;
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            return new od0(parameterizedType.getOwnerType(), (Class) parameterizedType.getRawType(), parameterizedType.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            return new nd0(((GenericArrayType) type).getGenericComponentType());
        }
        if (!(type instanceof WildcardType)) {
            return type;
        }
        WildcardType wildcardType = (WildcardType) type;
        return new pd0(wildcardType.getUpperBounds(), wildcardType.getLowerBounds());
    }

    public static void m(Type type) {
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            cw1.h("Primitive type is not allowed");
        }
    }

    public static int n(b51 b51Var, s00 s00Var, View view, View view2, q41 q41Var, boolean z) {
        if (q41Var.v() == 0 || b51Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return Math.abs(q41.H(view) - q41.H(view2)) + 1;
        }
        return Math.min(s00Var.l(), s00Var.b(view2) - s00Var.e(view));
    }

    public static int o(b51 b51Var, s00 s00Var, View view, View view2, q41 q41Var, boolean z, boolean z2) {
        if (q41Var.v() == 0 || b51Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z2 ? Math.max(0, (b51Var.b() - Math.max(q41.H(view), q41.H(view2))) - 1) : Math.max(0, Math.min(q41.H(view), q41.H(view2)));
        if (z) {
            return Math.round((iMax * (Math.abs(s00Var.b(view2) - s00Var.e(view)) / (Math.abs(q41.H(view) - q41.H(view2)) + 1))) + (s00Var.k() - s00Var.e(view)));
        }
        return iMax;
    }

    public static int p(b51 b51Var, s00 s00Var, View view, View view2, q41 q41Var, boolean z) {
        if (q41Var.v() == 0 || b51Var.b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z) {
            return b51Var.b();
        }
        return (int) (((s00Var.b(view2) - s00Var.e(view)) / (Math.abs(q41.H(view) - q41.H(view2)) + 1)) * b51Var.b());
    }

    public static String q(JSONObject jSONObject) throws JSONException, NoSuchAlgorithmException, InvalidKeyException {
        StringBuilder sb = new StringBuilder("v=");
        int iOptInt = jSONObject.optInt("version", 1);
        boolean z = iOptInt >= 3;
        sb.append(iOptInt);
        sb.append(';');
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("triggers");
        char c2 = ':';
        String str = "id";
        if (jSONArrayOptJSONArray != null) {
            int i2 = 0;
            while (i2 < jSONArrayOptJSONArray.length()) {
                JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i2);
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
                JSONArray jSONArrayOptJSONArray2 = jSONObject2.optJSONArray("targets");
                if (jSONArrayOptJSONArray2 != null) {
                    int i3 = 0;
                    while (i3 < jSONArrayOptJSONArray2.length()) {
                        JSONObject jSONObject3 = jSONArrayOptJSONArray2.getJSONObject(i3);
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
        JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("sensitivities");
        if (jSONArrayOptJSONArray3 != null) {
            int i4 = 0;
            while (i4 < jSONArrayOptJSONArray3.length()) {
                JSONObject jSONObject4 = jSONArrayOptJSONArray3.getJSONObject(i4);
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
                JSONArray jSONArray = jSONArrayOptJSONArray3;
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
                jSONArrayOptJSONArray3 = jSONArray;
                str2 = str3;
            }
        }
        boolean z3 = z;
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("global");
        if (jSONObjectOptJSONObject != null) {
            sb.append("gl[");
            sb.append(jSONObjectOptJSONObject.optBoolean("en"));
            sb.append(',');
            sb.append(jSONObjectOptJSONObject.optInt("area"));
            sb.append(',');
            sb.append(jSONObjectOptJSONObject.optDouble("smx"));
            sb.append(',');
            sb.append(jSONObjectOptJSONObject.optDouble("smy"));
            sb.append(',');
            sb.append(jSONObjectOptJSONObject.optDouble("acc"));
            if (z3) {
                sb.append(',');
                sb.append(jSONObjectOptJSONObject.optBoolean("accEn"));
            }
            if (jSONObjectOptJSONObject.has("cl")) {
                sb.append(',');
                sb.append(jSONObjectOptJSONObject.optDouble("cl"));
                sb.append(',');
                sb.append(jSONObjectOptJSONObject.optDouble("ct"));
                sb.append(',');
                sb.append(jSONObjectOptJSONObject.optDouble("cr"));
                sb.append(',');
                sb.append(jSONObjectOptJSONObject.optDouble("cb"));
            }
            sb.append(']');
        }
        String string = sb.toString();
        Mac mac = Mac.getInstance("HmacSHA256");
        Charset charset = StandardCharsets.UTF_8;
        mac.init(new SecretKeySpec("uqeN'Z/vuKb*rT~E|y<yW<et#{Z{H&=e,NvWWBRf".getBytes(charset), "HmacSHA256"));
        return Base64.encodeToString(mac.doFinal(string.getBytes(charset)), 2);
    }

    public static void r(kz kzVar, String str) {
        kzVar.l("settings delete global ".concat(str));
        if (K(kzVar, str).equals("null")) {
            return;
        }
        kzVar.l("settings --user 0 delete global ".concat(str));
        if (K(kzVar, str).equals("null")) {
            return;
        }
        kzVar.l("content delete --uri content://settings/global --where \"name='" + str + "'\"");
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
            return Objects.equals(parameterizedType.getOwnerType(), parameterizedType2.getOwnerType()) && parameterizedType.getRawType().equals(parameterizedType2.getRawType()) && Arrays.equals(parameterizedType.getActualTypeArguments(), parameterizedType2.getActualTypeArguments());
        }
        if (type instanceof GenericArrayType) {
            if (type2 instanceof GenericArrayType) {
                return s(((GenericArrayType) type).getGenericComponentType(), ((GenericArrayType) type2).getGenericComponentType());
            }
            return false;
        }
        if (type instanceof WildcardType) {
            if (!(type2 instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) type;
            WildcardType wildcardType2 = (WildcardType) type2;
            return Arrays.equals(wildcardType.getUpperBounds(), wildcardType2.getUpperBounds()) && Arrays.equals(wildcardType.getLowerBounds(), wildcardType2.getLowerBounds());
        }
        if (!(type instanceof TypeVariable) || !(type2 instanceof TypeVariable)) {
            return false;
        }
        TypeVariable typeVariable = (TypeVariable) type;
        TypeVariable typeVariable2 = (TypeVariable) type2;
        return Objects.equals(typeVariable.getGenericDeclaration(), typeVariable2.getGenericDeclaration()) && typeVariable.getName().equals(typeVariable2.getName());
    }

    public static String t(sj sjVar) {
        StringBuilder sb = new StringBuilder(sjVar.size());
        for (int i2 = 0; i2 < sjVar.size(); i2++) {
            byte b2 = sjVar.b(i2);
            if (b2 == 34) {
                sb.append("\\\"");
            } else if (b2 == 39) {
                sb.append("\\'");
            } else if (b2 != 92) {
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
                        if (b2 < 32 || b2 > 126) {
                            sb.append('\\');
                            sb.append((char) (((b2 >>> 6) & 3) + 48));
                            sb.append((char) (((b2 >>> 3) & 7) + 48));
                            sb.append((char) ((b2 & 7) + 48));
                        } else {
                            sb.append((char) b2);
                        }
                        break;
                }
            } else {
                sb.append("\\\\");
            }
        }
        return sb.toString();
    }

    public static JSONObject u(Context context, String str) throws JSONException {
        String str2;
        String str3;
        ArrayList arrayListI = te2.I(context, str);
        ih0.m(context, str, arrayListI);
        ArrayList arrayListI2 = t12.I(context, str);
        ac1 ac1VarX = s42.x(context, str);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("package", str);
        jSONObject.put("version", 3);
        JSONArray jSONArray = new JSONArray();
        int size = arrayListI.size();
        int i2 = 0;
        while (true) {
            str2 = "bs";
            str3 = "by";
            if (i2 >= size) {
                break;
            }
            Object obj = arrayListI.get(i2);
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
                arrayListI = arrayListI;
            }
            jSONObject2.put("targets", jSONArray2);
            jSONArray.put(jSONObject2);
            arrayListI = arrayListI;
        }
        jSONObject.put("triggers", jSONArray);
        JSONArray jSONArray3 = new JSONArray();
        int size3 = arrayListI2.size();
        int i4 = 0;
        while (i4 < size3) {
            Object obj3 = arrayListI2.get(i4);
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
        jSONObject5.put("en", ac1VarX.a);
        jSONObject5.put("area", ac1VarX.b);
        jSONObject5.put("smx", ac1VarX.c);
        jSONObject5.put("smy", ac1VarX.d);
        jSONObject5.put("acc", ac1VarX.e);
        jSONObject5.put("accEn", ac1VarX.f);
        jSONObject5.put("cl", ac1VarX.g);
        jSONObject5.put("ct", ac1VarX.h);
        jSONObject5.put("cr", ac1VarX.i);
        jSONObject5.put("cb", ac1VarX.j);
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
        s8.j("Expected a Class, ParameterizedType, or GenericArrayType, but <", type, "> is of type ", type == null ? "null" : type.getClass().getName());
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
