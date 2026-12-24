package defpackage;

import ads_mobile_sdk.pk1;
import ads_mobile_sdk.wo;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Trace;
import android.text.TextUtils;
import android.util.Log;
import android.widget.Toast;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.StringReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TreeMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.chromium.net.R;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class on2 {
    public static Context b = null;
    public static Bundle c = null;
    public static boolean p = false;
    public static int q = 0;
    public static int r = -1;
    public static int s = -1;
    public static final Object a = new Object();
    public static final dq[] d = new dq[0];
    public static final l01 e = new l01(ez.class, new s8(29));
    public static final j01 f = new j01("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", new kz(0));
    public static final wk0 g = new wk0(mz.class, new kz(1));
    public static final uk0 h = new uk0("type.googleapis.com/google.crypto.tink.EcdsaPublicKey", new kz(2));
    public static final wk0 i = new wk0(iz.class, new kz(3));
    public static final uk0 j = new uk0("type.googleapis.com/google.crypto.tink.EcdsaPrivateKey", new kz(4));
    public static final byte[] k = {112, 114, 111, 0};
    public static final byte[] l = {112, 114, 109, 0};
    public static final jw1 m = new jw1(5);
    public static final jw1 n = new jw1(26);
    public static final Object o = new Object();

    public static Intent A(ra raVar, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String strB = B(raVar, componentName);
        if (strB == null) {
            return null;
        }
        ComponentName componentName2 = new ComponentName(componentName.getPackageName(), strB);
        return B(raVar, componentName2) == null ? Intent.makeMainActivity(componentName2) : new Intent().setComponent(componentName2);
    }

    public static String B(Context context, ComponentName componentName) throws PackageManager.NameNotFoundException {
        String string;
        ActivityInfo activityInfo = context.getPackageManager().getActivityInfo(componentName, 269222528);
        String str = activityInfo.parentActivityName;
        if (str != null) {
            return str;
        }
        Bundle bundle = activityInfo.metaData;
        if (bundle == null || (string = bundle.getString("android.support.PARENT_ACTIVITY")) == null) {
            return null;
        }
        if (string.charAt(0) != '.') {
            return string;
        }
        return context.getPackageName() + string;
    }

    public static int C(Context context) {
        int i2 = r;
        if (i2 != -1) {
            return i2;
        }
        int i3 = context.getApplicationContext().getSharedPreferences("nebula_display_quality", 0).getInt("quality", 0);
        r = i3;
        return i3;
    }

    public static gz D(ez ezVar) {
        vd0 vd0Var;
        l00 l00Var;
        qz qzVar;
        fz fzVarA = gz.A();
        c7 c7Var = ezVar.c;
        if (c7Var.equals(c7.A)) {
            vd0Var = vd0.e;
        } else if (c7Var == c7.B) {
            vd0Var = vd0.d;
        } else {
            if (c7Var != c7.C) {
                throw new GeneralSecurityException("Unable to serialize HashType ".concat(String.valueOf(c7Var)));
            }
            vd0Var = vd0.f;
        }
        fzVarA.e();
        ((gz) fzVarA.b).D(vd0Var);
        dz dzVar = ezVar.b;
        if (dzVar.equals(dz.c)) {
            l00Var = l00.c;
        } else if (dzVar == dz.d) {
            l00Var = l00.d;
        } else {
            if (dzVar != dz.e) {
                throw new GeneralSecurityException("Unable to serialize CurveType ".concat(String.valueOf(dzVar)));
            }
            l00Var = l00.e;
        }
        fzVarA.e();
        ((gz) fzVarA.b).B(l00Var);
        c7 c7Var2 = ezVar.a;
        if (c7Var2.equals(c7.D)) {
            qzVar = qz.c;
        } else {
            if (c7Var2 != c7.E) {
                throw new GeneralSecurityException("Unable to serialize SignatureEncoding ".concat(String.valueOf(c7Var2)));
            }
            qzVar = qz.d;
        }
        fzVarA.e();
        ((gz) fzVarA.b).C(qzVar);
        return (gz) fzVarA.b();
    }

    public static nz E(mz mzVar) {
        int iY = y(mzVar.s.b);
        ECPoint eCPoint = mzVar.t;
        lz lzVarB = nz.B();
        gz gzVarD = D(mzVar.s);
        lzVarB.e();
        ((nz) lzVarB.b).E(gzVarD);
        byte[] bArrX = vv0.x(eCPoint.getAffineX(), iY);
        rj rjVarD = sj.d(bArrX, 0, bArrX.length);
        lzVarB.e();
        ((nz) lzVarB.b).F(rjVarD);
        byte[] bArrX2 = vv0.x(eCPoint.getAffineY(), iY);
        rj rjVarD2 = sj.d(bArrX2, 0, bArrX2.length);
        lzVarB.e();
        ((nz) lzVarB.b).G(rjVarD2);
        return (nz) lzVarB.b();
    }

    public static int F(int i2) {
        if (i2 == 1) {
            return R.string.display_quality_high;
        }
        if (i2 != 2) {
            return i2 != 3 ? R.string.display_quality_auto : R.string.display_quality_low;
        }
        return R.string.display_quality_medium;
    }

    public static String G(String str, Object... objArr) {
        int iIndexOf;
        String string;
        int i2 = 0;
        for (int i3 = 0; i3 < objArr.length; i3++) {
            Object obj = objArr[i3];
            if (obj == null) {
                string = "null";
            } else {
                try {
                    string = obj.toString();
                } catch (Exception e2) {
                    String str2 = obj.getClass().getName() + '@' + Integer.toHexString(System.identityHashCode(obj));
                    Logger.getLogger("com.google.common.base.Strings").log(Level.WARNING, "Exception during lenientFormat for ".concat(str2), (Throwable) e2);
                    StringBuilder sbP = yw1.p("<", str2, " threw ");
                    sbP.append(e2.getClass().getName());
                    sbP.append(">");
                    string = sbP.toString();
                }
            }
            objArr[i3] = string;
        }
        StringBuilder sb = new StringBuilder((objArr.length * 16) + str.length());
        int i4 = 0;
        while (i2 < objArr.length && (iIndexOf = str.indexOf("%s", i4)) != -1) {
            sb.append((CharSequence) str, i4, iIndexOf);
            sb.append(objArr[i2]);
            i4 = iIndexOf + 2;
            i2++;
        }
        sb.append((CharSequence) str, i4, str.length());
        if (i2 < objArr.length) {
            sb.append(" [");
            sb.append(objArr[i2]);
            for (int i5 = i2 + 1; i5 < objArr.length; i5++) {
                sb.append(", ");
                sb.append(objArr[i5]);
            }
            sb.append(']');
        }
        return sb.toString();
    }

    public static List H(Object obj) {
        List listSingletonList = Collections.singletonList(obj);
        listSingletonList.getClass();
        return listSingletonList;
    }

    public static int I(Object obj, wa1 wa1Var, byte[] bArr, int i2, int i3, int i4, sd sdVar) throws xh0 {
        hv0 hv0Var = (hv0) wa1Var;
        int i5 = sdVar.d + 1;
        sdVar.d = i5;
        if (i5 >= 100) {
            throw new xh0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int iD = hv0Var.D(obj, bArr, i2, i3, i4, sdVar);
        sdVar.d--;
        sdVar.c = obj;
        return iD;
    }

    public static int J(Object obj, wa1 wa1Var, byte[] bArr, int i2, int i3, sd sdVar) throws xh0 {
        int iS = i2 + 1;
        int i4 = bArr[i2];
        if (i4 < 0) {
            iS = s(i4, iS, sdVar, bArr);
            i4 = sdVar.a;
        }
        int i5 = iS;
        if (i4 < 0 || i4 > i3 - i5) {
            throw xh0.e();
        }
        int i6 = sdVar.d + 1;
        sdVar.d = i6;
        if (i6 >= 100) {
            throw new xh0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i7 = i5 + i4;
        wa1Var.g(obj, bArr, i5, i7, sdVar);
        sdVar.d--;
        sdVar.c = obj;
        return i7;
    }

    public static void K(Context context, String str) {
        if (str == null || str.trim().isEmpty()) {
            return;
        }
        String strTrim = str.trim();
        if (!strTrim.matches("^[a-zA-Z][a-zA-Z0-9+.-]*:.*")) {
            strTrim = "https://".concat(strTrim);
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(strTrim));
        intent.addCategory("android.intent.category.BROWSABLE");
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        try {
            context.startActivity(intent);
        } catch (ActivityNotFoundException unused) {
            ClipboardManager clipboardManager = (ClipboardManager) context.getSystemService("clipboard");
            if (clipboardManager != null) {
                clipboardManager.setPrimaryClip(ClipData.newPlainText("Nebula", strTrim));
            }
            Toast.makeText(context.getApplicationContext(), R.string.open_url_crash, 1).show();
        } catch (RuntimeException unused2) {
        }
    }

    public static rj0 L(ck0 ck0Var) {
        int i2 = ck0Var.o;
        if (i2 == 2) {
            ck0Var.o = 1;
        }
        try {
            try {
                rj0 rj0VarL = lo2.l(ck0Var);
                ck0Var.B(i2);
                return rj0VarL;
            } catch (OutOfMemoryError | StackOverflowError e2) {
                throw new xj0("Failed parsing JSON source: " + ck0Var + " to Json", e2);
            }
        } catch (Throwable th) {
            ck0Var.B(i2);
            throw th;
        }
    }

    public static rj0 M(String str) {
        try {
            ck0 ck0Var = new ck0(new StringReader(str));
            rj0 rj0VarL = L(ck0Var);
            rj0VarL.getClass();
            if (!(rj0VarL instanceof vj0) && ck0Var.y() != 10) {
                throw new dk0("Did not consume the entire document.");
            }
            return rj0VarL;
        } catch (IOException e2) {
            throw new tj0(e2);
        } catch (NumberFormatException | zq0 e3) {
            throw new dk0(e3);
        }
    }

    public static int N(JSONObject jSONObject) throws Throwable {
        HttpURLConnection httpURLConnection = null;
        try {
            byte[] bytes = jSONObject.toString().getBytes(StandardCharsets.UTF_8);
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) new URL("https://sensix-api.com/touch/billing/verify").openConnection();
            try {
                httpURLConnection2.setRequestMethod("POST");
                httpURLConnection2.setConnectTimeout(15000);
                httpURLConnection2.setReadTimeout(15000);
                httpURLConnection2.setDoOutput(true);
                httpURLConnection2.setRequestProperty("Content-Type", "application/json; charset=utf-8");
                httpURLConnection2.setFixedLengthStreamingMode(bytes.length);
                OutputStream outputStream = httpURLConnection2.getOutputStream();
                try {
                    outputStream.write(bytes);
                    outputStream.close();
                    int responseCode = httpURLConnection2.getResponseCode();
                    if (responseCode < 200 || responseCode >= 300) {
                        try {
                            InputStream errorStream = httpURLConnection2.getErrorStream();
                            if (errorStream != null) {
                                try {
                                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                                    byte[] bArr = new byte[512];
                                    while (true) {
                                        int i2 = errorStream.read(bArr);
                                        if (i2 <= 0 || byteArrayOutputStream.size() >= 2048) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, i2);
                                    }
                                    byteArrayOutputStream.toString("UTF-8");
                                } catch (Throwable th) {
                                    try {
                                        errorStream.close();
                                    } catch (Throwable th2) {
                                        th.addSuppressed(th2);
                                    }
                                    throw th;
                                }
                            } else if (errorStream != null) {
                            }
                            errorStream.close();
                        } catch (Exception unused) {
                        }
                    }
                    httpURLConnection2.disconnect();
                    return responseCode;
                } catch (Throwable th3) {
                    if (outputStream != null) {
                        try {
                            outputStream.close();
                        } catch (Throwable th4) {
                            th3.addSuppressed(th4);
                        }
                    }
                    throw th3;
                }
            } catch (Throwable th5) {
                th = th5;
                httpURLConnection = httpURLConnection2;
                if (httpURLConnection != null) {
                    httpURLConnection.disconnect();
                }
                throw th;
            }
        } catch (Throwable th6) {
            th = th6;
        }
    }

    public static int[] O(ByteArrayInputStream byteArrayInputStream, int i2) {
        int[] iArr = new int[i2];
        int iU = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iU += (int) bw1.u(byteArrayInputStream, 2);
            iArr[i3] = iU;
        }
        return iArr;
    }

    public static fw[] P(FileInputStream fileInputStream, byte[] bArr, byte[] bArr2, fw[] fwVarArr) throws IOException {
        byte[] bArr3 = b5.i;
        if (!Arrays.equals(bArr, bArr3)) {
            if (!Arrays.equals(bArr, b5.j)) {
                cw1.t("Unsupported meta version");
                return null;
            }
            int iU = (int) bw1.u(fileInputStream, 2);
            byte[] bArrR = bw1.r(fileInputStream, (int) bw1.u(fileInputStream, 4), (int) bw1.u(fileInputStream, 4));
            if (fileInputStream.read() > 0) {
                cw1.t("Content found after the end of file");
                return null;
            }
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrR);
            try {
                fw[] fwVarArrR = R(byteArrayInputStream, bArr2, iU, fwVarArr);
                byteArrayInputStream.close();
                return fwVarArrR;
            } catch (Throwable th) {
                try {
                    byteArrayInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
        if (Arrays.equals(b5.d, bArr2)) {
            cw1.t("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            return null;
        }
        if (!Arrays.equals(bArr, bArr3)) {
            cw1.t("Unsupported meta version");
            return null;
        }
        int iU2 = (int) bw1.u(fileInputStream, 1);
        byte[] bArrR2 = bw1.r(fileInputStream, (int) bw1.u(fileInputStream, 4), (int) bw1.u(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            cw1.t("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream2 = new ByteArrayInputStream(bArrR2);
        try {
            fw[] fwVarArrQ = Q(byteArrayInputStream2, iU2, fwVarArr);
            byteArrayInputStream2.close();
            return fwVarArrQ;
        } catch (Throwable th3) {
            try {
                byteArrayInputStream2.close();
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
            }
            throw th3;
        }
    }

    public static fw[] Q(ByteArrayInputStream byteArrayInputStream, int i2, fw[] fwVarArr) {
        if (byteArrayInputStream.available() == 0) {
            return new fw[0];
        }
        if (i2 != fwVarArr.length) {
            cw1.t("Mismatched number of dex files found in metadata");
            return null;
        }
        String[] strArr = new String[i2];
        int[] iArr = new int[i2];
        for (int i3 = 0; i3 < i2; i3++) {
            int iU = (int) bw1.u(byteArrayInputStream, 2);
            iArr[i3] = (int) bw1.u(byteArrayInputStream, 2);
            strArr[i3] = new String(bw1.q(byteArrayInputStream, iU), StandardCharsets.UTF_8);
        }
        for (int i4 = 0; i4 < i2; i4++) {
            fw fwVar = fwVarArr[i4];
            if (!fwVar.b.equals(strArr[i4])) {
                cw1.t("Order of dexfiles in metadata did not match baseline");
                return null;
            }
            int i5 = iArr[i4];
            fwVar.e = i5;
            fwVar.h = O(byteArrayInputStream, i5);
        }
        return fwVarArr;
    }

    public static fw[] R(ByteArrayInputStream byteArrayInputStream, byte[] bArr, int i2, fw[] fwVarArr) throws IOException {
        fw fwVar;
        if (byteArrayInputStream.available() == 0) {
            return new fw[0];
        }
        if (i2 != fwVarArr.length) {
            cw1.t("Mismatched number of dex files found in metadata");
            return null;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            bw1.u(byteArrayInputStream, 2);
            String str = new String(bw1.q(byteArrayInputStream, (int) bw1.u(byteArrayInputStream, 2)), StandardCharsets.UTF_8);
            long jU = bw1.u(byteArrayInputStream, 4);
            int iU = (int) bw1.u(byteArrayInputStream, 2);
            if (fwVarArr.length <= 0) {
                fwVar = null;
                break;
            }
            int iIndexOf = str.indexOf("!");
            if (iIndexOf < 0) {
                iIndexOf = str.indexOf(":");
            }
            String strSubstring = iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
            int i4 = 0;
            while (true) {
                if (i4 >= fwVarArr.length) {
                    fwVar = null;
                    break;
                }
                if (fwVarArr[i4].b.equals(strSubstring)) {
                    fwVar = fwVarArr[i4];
                    break;
                }
                i4++;
            }
            if (fwVar == null) {
                cw1.t("Missing profile key: ".concat(str));
                return null;
            }
            fwVar.d = jU;
            int[] iArrO = O(byteArrayInputStream, iU);
            if (Arrays.equals(bArr, b5.h)) {
                fwVar.e = iU;
                fwVar.h = iArrO;
            }
        }
        return fwVarArr;
    }

    public static fw[] S(FileInputStream fileInputStream, byte[] bArr, String str) throws IOException {
        if (!Arrays.equals(bArr, b5.e)) {
            cw1.t("Unsupported version");
            return null;
        }
        int iU = (int) bw1.u(fileInputStream, 1);
        byte[] bArrR = bw1.r(fileInputStream, (int) bw1.u(fileInputStream, 4), (int) bw1.u(fileInputStream, 4));
        if (fileInputStream.read() > 0) {
            cw1.t("Content found after the end of file");
            return null;
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrR);
        try {
            fw[] fwVarArrT = T(byteArrayInputStream, str, iU);
            byteArrayInputStream.close();
            return fwVarArrT;
        } catch (Throwable th) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static fw[] T(ByteArrayInputStream byteArrayInputStream, String str, int i2) throws IOException {
        int i3 = 0;
        if (byteArrayInputStream.available() == 0) {
            return new fw[0];
        }
        fw[] fwVarArr = new fw[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            int iU = (int) bw1.u(byteArrayInputStream, 2);
            int iU2 = (int) bw1.u(byteArrayInputStream, 2);
            fwVarArr[i4] = new fw(str, new String(bw1.q(byteArrayInputStream, iU), StandardCharsets.UTF_8), bw1.u(byteArrayInputStream, 4), iU2, (int) bw1.u(byteArrayInputStream, 4), (int) bw1.u(byteArrayInputStream, 4), new int[iU2], new TreeMap());
        }
        int i5 = 0;
        while (i5 < i2) {
            fw fwVar = fwVarArr[i5];
            int iAvailable = byteArrayInputStream.available();
            int i6 = fwVar.f;
            int i7 = fwVar.g;
            TreeMap treeMap = fwVar.i;
            int i8 = iAvailable - i6;
            int iU3 = i3;
            while (byteArrayInputStream.available() > i8) {
                iU3 += (int) bw1.u(byteArrayInputStream, 2);
                treeMap.put(Integer.valueOf(iU3), 1);
                int iU4 = (int) bw1.u(byteArrayInputStream, 2);
                while (iU4 > 0) {
                    bw1.u(byteArrayInputStream, 2);
                    int iU5 = (int) bw1.u(byteArrayInputStream, 1);
                    if (iU5 != 6 && iU5 != 7) {
                        while (iU5 > 0) {
                            bw1.u(byteArrayInputStream, 1);
                            int i9 = i3;
                            int i10 = i5;
                            for (int iU6 = (int) bw1.u(byteArrayInputStream, 1); iU6 > 0; iU6--) {
                                bw1.u(byteArrayInputStream, 2);
                            }
                            iU5--;
                            i3 = i9;
                            i5 = i10;
                        }
                    }
                    iU4--;
                    i3 = i3;
                    i5 = i5;
                }
            }
            int i11 = i3;
            int i12 = i5;
            if (byteArrayInputStream.available() != i8) {
                cw1.t("Read too much data during profile line parse");
                return null;
            }
            fwVar.h = O(byteArrayInputStream, fwVar.e);
            BitSet bitSetValueOf = BitSet.valueOf(bw1.q(byteArrayInputStream, (((i7 * 2) + 7) & (-8)) / 8));
            for (int i13 = i11; i13 < i7; i13++) {
                int i14 = bitSetValueOf.get(i13) ? 2 : i11;
                if (bitSetValueOf.get(i13 + i7)) {
                    i14 |= 4;
                }
                if (i14 != 0) {
                    Integer numValueOf = (Integer) treeMap.get(Integer.valueOf(i13));
                    if (numValueOf == null) {
                        numValueOf = Integer.valueOf(i11);
                    }
                    treeMap.put(Integer.valueOf(i13), Integer.valueOf(i14 | numValueOf.intValue()));
                }
            }
            i5 = i12 + 1;
            i3 = i11;
        }
        return fwVarArr;
    }

    public static int U(Context context, int i2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(android.R.style.Animation.Activity, new int[]{i2});
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    public static dz V(l00 l00Var) throws GeneralSecurityException {
        int iOrdinal = l00Var.ordinal();
        if (iOrdinal == 1) {
            return dz.c;
        }
        if (iOrdinal == 2) {
            return dz.d;
        }
        if (iOrdinal == 3) {
            return dz.e;
        }
        throw new GeneralSecurityException(yw1.k(l00Var.a(), "Unable to parse EllipticCurveType: "));
    }

    public static c7 W(vd0 vd0Var) throws GeneralSecurityException {
        int iOrdinal = vd0Var.ordinal();
        if (iOrdinal == 2) {
            return c7.B;
        }
        if (iOrdinal == 3) {
            return c7.A;
        }
        if (iOrdinal == 4) {
            return c7.C;
        }
        throw new GeneralSecurityException(yw1.k(vd0Var.b(), "Unable to parse HashType: "));
    }

    public static c7 X(c7 c7Var) {
        if (c7Var.equals(c7.F)) {
            return c7.k0;
        }
        if (c7Var == c7.G) {
            return c7.n0;
        }
        if (c7Var == c7.I) {
            return c7.m0;
        }
        if (c7Var == c7.H) {
            return c7.l0;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(c7Var)));
    }

    public static c7 Y(qz qzVar) throws GeneralSecurityException {
        int iOrdinal = qzVar.ordinal();
        if (iOrdinal == 1) {
            return c7.D;
        }
        if (iOrdinal == 2) {
            return c7.E;
        }
        throw new GeneralSecurityException(yw1.k(qzVar.a(), "Unable to parse EcdsaSignatureEncoding: "));
    }

    public static c7 Z(c7 c7Var) throws GeneralSecurityException {
        if (c7Var == c7.k0) {
            return c7.F;
        }
        if (c7Var == c7.n0) {
            return c7.G;
        }
        if (c7Var == c7.l0) {
            return c7.H;
        }
        if (c7Var == c7.m0) {
            return c7.I;
        }
        throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(c7Var)));
    }

    public static int a(int i2, int i3, int i4) {
        return z.a(i2) + i3 + i4;
    }

    public static boolean a0(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr, fw[] fwVarArr) throws IOException {
        int i2;
        long j2;
        int length;
        byte[] bArr2 = b5.h;
        byte[] bArr3 = b5.g;
        byte[] bArr4 = b5.d;
        int i3 = 0;
        if (!Arrays.equals(bArr, bArr4)) {
            byte[] bArr5 = b5.e;
            if (Arrays.equals(bArr, bArr5)) {
                byte[] bArrM = m(fwVarArr, bArr5);
                bw1.y(byteArrayOutputStream, fwVarArr.length, 1);
                bw1.y(byteArrayOutputStream, bArrM.length, 4);
                byte[] bArrI = bw1.i(bArrM);
                bw1.y(byteArrayOutputStream, bArrI.length, 4);
                byteArrayOutputStream.write(bArrI);
                return true;
            }
            if (Arrays.equals(bArr, bArr3)) {
                bw1.y(byteArrayOutputStream, fwVarArr.length, 1);
                for (fw fwVar : fwVarArr) {
                    int size = fwVar.i.size() * 4;
                    String strX = x(bArr3, fwVar.a, fwVar.b);
                    Charset charset = StandardCharsets.UTF_8;
                    bw1.z(byteArrayOutputStream, strX.getBytes(charset).length);
                    bw1.z(byteArrayOutputStream, fwVar.h.length);
                    bw1.y(byteArrayOutputStream, size, 4);
                    bw1.y(byteArrayOutputStream, fwVar.c, 4);
                    byteArrayOutputStream.write(strX.getBytes(charset));
                    Iterator it = fwVar.i.keySet().iterator();
                    while (it.hasNext()) {
                        bw1.z(byteArrayOutputStream, ((Integer) it.next()).intValue());
                        bw1.z(byteArrayOutputStream, 0);
                    }
                    for (int i4 : fwVar.h) {
                        bw1.z(byteArrayOutputStream, i4);
                    }
                }
                return true;
            }
            byte[] bArr6 = b5.f;
            if (Arrays.equals(bArr, bArr6)) {
                byte[] bArrM2 = m(fwVarArr, bArr6);
                bw1.y(byteArrayOutputStream, fwVarArr.length, 1);
                bw1.y(byteArrayOutputStream, bArrM2.length, 4);
                byte[] bArrI2 = bw1.i(bArrM2);
                bw1.y(byteArrayOutputStream, bArrI2.length, 4);
                byteArrayOutputStream.write(bArrI2);
                return true;
            }
            if (!Arrays.equals(bArr, bArr2)) {
                return false;
            }
            bw1.z(byteArrayOutputStream, fwVarArr.length);
            for (fw fwVar2 : fwVarArr) {
                String str = fwVar2.a;
                TreeMap treeMap = fwVar2.i;
                String strX2 = x(bArr2, str, fwVar2.b);
                Charset charset2 = StandardCharsets.UTF_8;
                bw1.z(byteArrayOutputStream, strX2.getBytes(charset2).length);
                bw1.z(byteArrayOutputStream, treeMap.size());
                bw1.z(byteArrayOutputStream, fwVar2.h.length);
                bw1.y(byteArrayOutputStream, fwVar2.c, 4);
                byteArrayOutputStream.write(strX2.getBytes(charset2));
                Iterator it2 = treeMap.keySet().iterator();
                while (it2.hasNext()) {
                    bw1.z(byteArrayOutputStream, ((Integer) it2.next()).intValue());
                }
                for (int i5 : fwVar2.h) {
                    bw1.z(byteArrayOutputStream, i5);
                }
            }
            return true;
        }
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
        try {
            bw1.z(byteArrayOutputStream2, fwVarArr.length);
            int i6 = 2;
            int i7 = 2;
            for (fw fwVar3 : fwVarArr) {
                bw1.y(byteArrayOutputStream2, fwVar3.c, 4);
                bw1.y(byteArrayOutputStream2, fwVar3.d, 4);
                bw1.y(byteArrayOutputStream2, fwVar3.g, 4);
                String strX3 = x(bArr4, fwVar3.a, fwVar3.b);
                Charset charset3 = StandardCharsets.UTF_8;
                int length2 = strX3.getBytes(charset3).length;
                bw1.z(byteArrayOutputStream2, length2);
                i7 = i7 + 14 + length2;
                byteArrayOutputStream2.write(strX3.getBytes(charset3));
            }
            byte[] byteArray = byteArrayOutputStream2.toByteArray();
            if (i7 != byteArray.length) {
                throw new IllegalStateException("Expected size " + i7 + ", does not match actual size " + byteArray.length);
            }
            dv1 dv1Var = new dv1(1, false, byteArray);
            byteArrayOutputStream2.close();
            arrayList.add(dv1Var);
            ByteArrayOutputStream byteArrayOutputStream3 = new ByteArrayOutputStream();
            int i8 = 0;
            int i9 = 0;
            while (i8 < fwVarArr.length) {
                try {
                    fw fwVar4 = fwVarArr[i8];
                    bw1.z(byteArrayOutputStream3, i8);
                    bw1.z(byteArrayOutputStream3, fwVar4.e);
                    i9 = i9 + 4 + (fwVar4.e * i6);
                    int[] iArr = fwVar4.h;
                    int length3 = iArr.length;
                    int i10 = i3;
                    while (i3 < length3) {
                        int i11 = iArr[i3];
                        bw1.z(byteArrayOutputStream3, i11 - i10);
                        i3++;
                        i6 = i6;
                        i10 = i11;
                    }
                    i8++;
                    i3 = 0;
                } catch (Throwable th) {
                    try {
                        byteArrayOutputStream3.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            }
            int i12 = i6;
            byte[] byteArray2 = byteArrayOutputStream3.toByteArray();
            if (i9 != byteArray2.length) {
                throw new IllegalStateException("Expected size " + i9 + ", does not match actual size " + byteArray2.length);
            }
            dv1 dv1Var2 = new dv1(3, true, byteArray2);
            byteArrayOutputStream3.close();
            arrayList.add(dv1Var2);
            ByteArrayOutputStream byteArrayOutputStream4 = new ByteArrayOutputStream();
            int i13 = 0;
            for (int i14 = 0; i14 < fwVarArr.length; i14++) {
                try {
                    fw fwVar5 = fwVarArr[i14];
                    Iterator it3 = fwVar5.i.entrySet().iterator();
                    int iIntValue = 0;
                    while (it3.hasNext()) {
                        iIntValue |= ((Integer) ((Map.Entry) it3.next()).getValue()).intValue();
                    }
                    ByteArrayOutputStream byteArrayOutputStream5 = new ByteArrayOutputStream();
                    try {
                        d0(byteArrayOutputStream5, iIntValue, fwVar5);
                        byte[] byteArray3 = byteArrayOutputStream5.toByteArray();
                        byteArrayOutputStream5.close();
                        ByteArrayOutputStream byteArrayOutputStream6 = new ByteArrayOutputStream();
                        try {
                            e0(byteArrayOutputStream6, fwVar5);
                            byte[] byteArray4 = byteArrayOutputStream6.toByteArray();
                            byteArrayOutputStream6.close();
                            bw1.z(byteArrayOutputStream4, i14);
                            int length4 = byteArray3.length + 2 + byteArray4.length;
                            int i15 = i13 + 6;
                            bw1.y(byteArrayOutputStream4, length4, 4);
                            bw1.z(byteArrayOutputStream4, iIntValue);
                            byteArrayOutputStream4.write(byteArray3);
                            byteArrayOutputStream4.write(byteArray4);
                            i13 = i15 + length4;
                        } catch (Throwable th3) {
                            try {
                                byteArrayOutputStream6.close();
                                throw th3;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                                throw th3;
                            }
                        }
                    } catch (Throwable th5) {
                        try {
                            byteArrayOutputStream5.close();
                            throw th5;
                        } catch (Throwable th6) {
                            th5.addSuppressed(th6);
                            throw th5;
                        }
                    }
                } catch (Throwable th7) {
                    try {
                        byteArrayOutputStream4.close();
                        throw th7;
                    } catch (Throwable th8) {
                        th7.addSuppressed(th8);
                        throw th7;
                    }
                }
            }
            byte[] byteArray5 = byteArrayOutputStream4.toByteArray();
            if (i13 != byteArray5.length) {
                throw new IllegalStateException("Expected size " + i13 + ", does not match actual size " + byteArray5.length);
            }
            dv1 dv1Var3 = new dv1(4, true, byteArray5);
            byteArrayOutputStream4.close();
            arrayList.add(dv1Var3);
            long size2 = 12 + ((long) (arrayList.size() * 16));
            bw1.y(byteArrayOutputStream, arrayList.size(), 4);
            int i16 = 0;
            while (i16 < arrayList.size()) {
                dv1 dv1Var4 = (dv1) arrayList.get(i16);
                int i17 = dv1Var4.a;
                byte[] bArr7 = dv1Var4.b;
                if (i17 != 1) {
                    i2 = i12;
                    if (i17 == i2) {
                        j2 = 1;
                    } else if (i17 == 3) {
                        j2 = 2;
                    } else if (i17 == 4) {
                        j2 = 3;
                    } else {
                        if (i17 != 5) {
                            throw null;
                        }
                        j2 = 4;
                    }
                } else {
                    i2 = i12;
                    j2 = 0;
                }
                bw1.y(byteArrayOutputStream, j2, 4);
                bw1.y(byteArrayOutputStream, size2, 4);
                if (dv1Var4.c) {
                    long length5 = bArr7.length;
                    byte[] bArrI3 = bw1.i(bArr7);
                    arrayList2.add(bArrI3);
                    bw1.y(byteArrayOutputStream, bArrI3.length, 4);
                    bw1.y(byteArrayOutputStream, length5, 4);
                    length = bArrI3.length;
                } else {
                    arrayList2.add(bArr7);
                    bw1.y(byteArrayOutputStream, bArr7.length, 4);
                    bw1.y(byteArrayOutputStream, 0L, 4);
                    length = bArr7.length;
                }
                size2 += (long) length;
                i16++;
                i12 = i2;
            }
            for (int i18 = 0; i18 < arrayList2.size(); i18++) {
                byteArrayOutputStream.write((byte[]) arrayList2.get(i18));
            }
            return true;
        } catch (Throwable th9) {
            try {
                byteArrayOutputStream2.close();
                throw th9;
            } catch (Throwable th10) {
                th9.addSuppressed(th10);
                throw th9;
            }
        }
    }

    public static File b(File file, String str, String str2) {
        File file2 = null;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            file2 = new File(file, str);
            d(file2, false);
        }
        return new File(file2, str2);
    }

    public static void b0(ByteArrayOutputStream byteArrayOutputStream, fw fwVar) throws IOException {
        e0(byteArrayOutputStream, fwVar);
        int i2 = fwVar.g;
        int[] iArr = fwVar.h;
        int length = iArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            int i5 = iArr[i3];
            bw1.z(byteArrayOutputStream, i5 - i4);
            i3++;
            i4 = i5;
        }
        byte[] bArr = new byte[(((i2 * 2) + 7) & (-8)) / 8];
        for (Map.Entry entry : fwVar.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            if ((iIntValue2 & 2) != 0) {
                int i6 = iIntValue / 8;
                bArr[i6] = (byte) (bArr[i6] | (1 << (iIntValue % 8)));
            }
            if ((iIntValue2 & 4) != 0) {
                int i7 = iIntValue + i2;
                int i8 = i7 / 8;
                bArr[i8] = (byte) ((1 << (i7 % 8)) | bArr[i8]);
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void c(Uri uri) {
        try {
            String queryParameter = uri.getQueryParameter("method");
            if (TextUtils.isEmpty(queryParameter)) {
                uri.toString();
                return;
            }
            if (queryParameter.hashCode() == -1407254715 && queryParameter.equals("attest")) {
                HashMap map = new HashMap();
                for (String str : uri.getQueryParameterNames()) {
                    map.put(str, uri.getQueryParameter(str));
                }
                try {
                    ti2.e(pk1.b.a.getApplicationContext(), (String) map.get("mechanism"), new wo(map));
                } catch (Exception unused) {
                }
            }
        } catch (Exception unused2) {
            uri.toString();
        }
    }

    public static void c0(ByteArrayOutputStream byteArrayOutputStream, fw fwVar, String str) throws IOException {
        Charset charset = StandardCharsets.UTF_8;
        bw1.z(byteArrayOutputStream, str.getBytes(charset).length);
        bw1.z(byteArrayOutputStream, fwVar.e);
        bw1.y(byteArrayOutputStream, fwVar.f, 4);
        bw1.y(byteArrayOutputStream, fwVar.c, 4);
        bw1.y(byteArrayOutputStream, fwVar.g, 4);
        byteArrayOutputStream.write(str.getBytes(charset));
    }

    public static void d(File file, boolean z) {
        if (z && file.exists() && !file.isDirectory()) {
            file.delete();
        }
        if (file.exists()) {
            return;
        }
        file.mkdirs();
    }

    public static void d0(ByteArrayOutputStream byteArrayOutputStream, int i2, fw fwVar) throws IOException {
        int i3 = fwVar.g;
        byte[] bArr = new byte[(((Integer.bitCount(i2 & (-2)) * i3) + 7) & (-8)) / 8];
        for (Map.Entry entry : fwVar.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            int iIntValue2 = ((Integer) entry.getValue()).intValue();
            int i4 = 0;
            for (int i5 = 1; i5 <= 4; i5 <<= 1) {
                if (i5 != 1 && (i5 & i2) != 0) {
                    if ((i5 & iIntValue2) == i5) {
                        int i6 = (i4 * i3) + iIntValue;
                        int i7 = i6 / 8;
                        bArr[i7] = (byte) ((1 << (i6 % 8)) | bArr[i7]);
                    }
                    i4++;
                }
            }
        }
        byteArrayOutputStream.write(bArr);
    }

    public static void e0(ByteArrayOutputStream byteArrayOutputStream, fw fwVar) throws IOException {
        int i2 = 0;
        for (Map.Entry entry : fwVar.i.entrySet()) {
            int iIntValue = ((Integer) entry.getKey()).intValue();
            if ((((Integer) entry.getValue()).intValue() & 1) != 0) {
                bw1.z(byteArrayOutputStream, iIntValue - i2);
                bw1.z(byteArrayOutputStream, 0);
                i2 = iIntValue;
            }
        }
    }

    public static void f0(int i2, Object[] objArr) {
        for (int i3 = 0; i3 < i2; i3++) {
            if (objArr[i3] == null) {
                StringBuilder sb = new StringBuilder(String.valueOf(i3).length() + 9);
                sb.append("at index ");
                sb.append(i3);
                throw new NullPointerException(sb.toString());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0016  */
    public static void g0(String str, String str2, Object... objArr) {
        Throwable th;
        if (Log.isLoggable(str, 3)) {
            int length = objArr.length;
            if (length == 0) {
                th = null;
            } else {
                Object obj = objArr[length - 1];
                if (obj instanceof Throwable) {
                    th = (Throwable) obj;
                } else {
                    th = null;
                }
            }
            if ((th == null && objArr.length > 0) || objArr.length > 1) {
                String.format(Locale.US, str2, objArr);
            }
            "cn_".concat(String.valueOf(str));
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0016  */
    public static void h0(String str, String str2, Object... objArr) {
        Throwable th;
        if (Log.isLoggable(str, 2)) {
            int length = objArr.length;
            if (length == 0) {
                th = null;
            } else {
                Object obj = objArr[length - 1];
                if (obj instanceof Throwable) {
                    th = (Throwable) obj;
                } else {
                    th = null;
                }
            }
            if ((th == null && objArr.length > 0) || objArr.length > 1) {
                String.format(Locale.US, str2, objArr);
            }
            "cn_".concat(str);
        }
    }

    public static Bundle i0(Context context) {
        Bundle bundle;
        ServiceInfo serviceInfo;
        Bundle bundle2;
        Context applicationContext = context.getApplicationContext();
        synchronized (a) {
            if (applicationContext != b) {
                dq2.a("CronetManifest#getMetaData fetching info");
                try {
                    try {
                        serviceInfo = applicationContext.getPackageManager().getServiceInfo(new ComponentName(applicationContext, "android.net.http.MetaDataHolder"), 787072);
                    } catch (Throwable th) {
                        try {
                            Trace.endSection();
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                        }
                        throw th;
                    }
                } catch (PackageManager.NameNotFoundException | NullPointerException unused) {
                    serviceInfo = null;
                }
                if (serviceInfo == null || (bundle2 = serviceInfo.metaData) == null) {
                    bundle2 = new Bundle();
                }
                c = bundle2;
                b = applicationContext;
                Trace.endSection();
            }
            bundle = c;
        }
        return bundle;
    }

    public static boolean j(File file) {
        boolean z;
        if (file.exists()) {
            File[] fileArrListFiles = file.listFiles();
            if (fileArrListFiles != null) {
                int length = fileArrListFiles.length;
                z = true;
                for (int i2 = 0; i2 < length; i2++) {
                    File file2 = fileArrListFiles[i2];
                    z = file2 != null && j(file2) && z;
                }
            } else {
                z = true;
            }
            if (!file.delete() || !z) {
                return false;
            }
        }
        return true;
    }

    public static boolean k(File file, byte[] bArr) throws Throwable {
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file);
            try {
                if (Build.VERSION.SDK_INT >= 34) {
                    file.setReadOnly();
                }
                fileOutputStream2.write(bArr);
                fileOutputStream2.flush();
                t12.u(fileOutputStream2);
                return true;
            } catch (IOException unused) {
                fileOutputStream = fileOutputStream2;
                t12.u(fileOutputStream);
                return false;
            } catch (Throwable th) {
                th = th;
                fileOutputStream = fileOutputStream2;
                t12.u(fileOutputStream);
                throw th;
            }
        } catch (IOException unused2) {
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static int l(Context context) {
        int i2 = s;
        if (i2 != -1) {
            return i2;
        }
        ActivityManager activityManager = (ActivityManager) context.getApplicationContext().getSystemService("activity");
        if (activityManager == null) {
            s = 2;
            return 2;
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        if (!activityManager.isLowRamDevice()) {
            long j2 = memoryInfo.totalMem;
            if (j2 >= 4294967296L) {
                if (j2 < 6442450944L) {
                    s = 2;
                    return 2;
                }
                s = 1;
                return 1;
            }
        }
        s = 3;
        return 3;
    }

    public static byte[] m(fw[] fwVarArr, byte[] bArr) throws IOException {
        int i2 = 0;
        int length = 0;
        for (fw fwVar : fwVarArr) {
            length += ((((fwVar.g * 2) + 7) & (-8)) / 8) + (fwVar.e * 2) + x(bArr, fwVar.a, fwVar.b).getBytes(StandardCharsets.UTF_8).length + 16 + fwVar.f;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(length);
        if (Arrays.equals(bArr, b5.f)) {
            int length2 = fwVarArr.length;
            while (i2 < length2) {
                fw fwVar2 = fwVarArr[i2];
                c0(byteArrayOutputStream, fwVar2, x(bArr, fwVar2.a, fwVar2.b));
                b0(byteArrayOutputStream, fwVar2);
                i2++;
            }
        } else {
            for (fw fwVar3 : fwVarArr) {
                c0(byteArrayOutputStream, fwVar3, x(bArr, fwVar3.a, fwVar3.b));
            }
            int length3 = fwVarArr.length;
            while (i2 < length3) {
                b0(byteArrayOutputStream, fwVarArr[i2]);
                i2++;
            }
        }
        if (byteArrayOutputStream.size() == length) {
            return byteArrayOutputStream.toByteArray();
        }
        throw new IllegalStateException("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + length);
    }

    public static int n(byte[] bArr, int i2, sd sdVar) throws xh0 {
        int iT = t(bArr, i2, sdVar);
        int i3 = sdVar.a;
        if (i3 < 0) {
            throw xh0.c();
        }
        if (i3 > bArr.length - iT) {
            throw xh0.e();
        }
        if (i3 == 0) {
            sdVar.c = sj.b;
            return iT;
        }
        sdVar.c = sj.d(bArr, iT, i3);
        return iT + i3;
    }

    public static int o(int i2, byte[] bArr) {
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public static long p(int i2, byte[] bArr) {
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    public static int q(wa1 wa1Var, int i2, byte[] bArr, int i3, int i4, ph0 ph0Var, sd sdVar) throws xh0 {
        Object objJ = wa1Var.j();
        wa1 wa1Var2 = wa1Var;
        byte[] bArr2 = bArr;
        int i5 = i4;
        sd sdVar2 = sdVar;
        int iJ = J(objJ, wa1Var2, bArr2, i3, i5, sdVar2);
        wa1Var2.d(objJ);
        sdVar2.c = objJ;
        ph0Var.add(objJ);
        while (iJ < i5) {
            sd sdVar3 = sdVar2;
            int i6 = i5;
            int iT = t(bArr2, iJ, sdVar3);
            if (i2 != sdVar3.a) {
                break;
            }
            byte[] bArr3 = bArr2;
            wa1 wa1Var3 = wa1Var2;
            Object objJ2 = wa1Var3.j();
            iJ = J(objJ2, wa1Var3, bArr3, iT, i6, sdVar3);
            wa1Var2 = wa1Var3;
            bArr2 = bArr3;
            i5 = i6;
            sdVar2 = sdVar3;
            wa1Var2.d(objJ2);
            sdVar2.c = objJ2;
            ph0Var.add(objJ2);
        }
        return iJ;
    }

    public static int r(int i2, byte[] bArr, int i3, int i4, no1 no1Var, sd sdVar) throws xh0 {
        if ((i2 >>> 3) == 0) {
            throw new xh0("Protocol message contained an invalid tag (zero).");
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iV = v(bArr, i3, sdVar);
            no1Var.d(i2, Long.valueOf(sdVar.b));
            return iV;
        }
        if (i5 == 1) {
            no1Var.d(i2, Long.valueOf(p(i3, bArr)));
            return i3 + 8;
        }
        if (i5 == 2) {
            int iT = t(bArr, i3, sdVar);
            int i6 = sdVar.a;
            if (i6 < 0) {
                throw xh0.c();
            }
            if (i6 > bArr.length - iT) {
                throw xh0.e();
            }
            if (i6 == 0) {
                no1Var.d(i2, sj.b);
            } else {
                no1Var.d(i2, sj.d(bArr, iT, i6));
            }
            return iT + i6;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw new xh0("Protocol message contained an invalid tag (zero).");
            }
            no1Var.d(i2, Integer.valueOf(o(i3, bArr)));
            return i3 + 4;
        }
        no1 no1VarC = no1.c();
        int i7 = (i2 & (-8)) | 4;
        int i8 = sdVar.d + 1;
        sdVar.d = i8;
        if (i8 >= 100) {
            throw new xh0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        int i9 = 0;
        while (i3 < i4) {
            int iT2 = t(bArr, i3, sdVar);
            int i10 = sdVar.a;
            if (i10 == i7) {
                i9 = i10;
                i3 = iT2;
                break;
            }
            i3 = r(i10, bArr, iT2, i4, no1VarC, sdVar);
            i9 = i10;
        }
        sdVar.d--;
        if (i3 > i4 || i9 != i7) {
            throw xh0.d();
        }
        no1Var.d(i2, no1VarC);
        return i3;
    }

    public static int s(int i2, int i3, sd sdVar, byte[] bArr) {
        int i4 = i2 & 127;
        int i5 = i3 + 1;
        byte b2 = bArr[i3];
        if (b2 >= 0) {
            sdVar.a = i4 | (b2 << 7);
            return i5;
        }
        int i6 = i4 | ((b2 & 127) << 7);
        int i7 = i3 + 2;
        byte b3 = bArr[i5];
        if (b3 >= 0) {
            sdVar.a = i6 | (b3 << 14);
            return i7;
        }
        int i8 = i6 | ((b3 & 127) << 14);
        int i9 = i3 + 3;
        byte b4 = bArr[i7];
        if (b4 >= 0) {
            sdVar.a = i8 | (b4 << 21);
            return i9;
        }
        int i10 = i8 | ((b4 & 127) << 21);
        int i11 = i3 + 4;
        byte b5 = bArr[i9];
        if (b5 >= 0) {
            sdVar.a = i10 | (b5 << 28);
            return i11;
        }
        int i12 = i10 | ((b5 & 127) << 28);
        while (true) {
            int i13 = i11 + 1;
            if (bArr[i11] >= 0) {
                sdVar.a = i12;
                return i13;
            }
            i11 = i13;
        }
    }

    public static int t(byte[] bArr, int i2, sd sdVar) {
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            return s(b2, i3, sdVar, bArr);
        }
        sdVar.a = b2;
        return i3;
    }

    public static int u(int i2, byte[] bArr, int i3, int i4, ph0 ph0Var, sd sdVar) {
        jh0 jh0Var = (jh0) ph0Var;
        int iT = t(bArr, i3, sdVar);
        jh0Var.c(sdVar.a);
        while (iT < i4) {
            int iT2 = t(bArr, iT, sdVar);
            if (i2 != sdVar.a) {
                break;
            }
            iT = t(bArr, iT2, sdVar);
            jh0Var.c(sdVar.a);
        }
        return iT;
    }

    public static int v(byte[] bArr, int i2, sd sdVar) {
        int i3 = i2 + 1;
        long j2 = bArr[i2];
        if (j2 >= 0) {
            sdVar.b = j2;
            return i3;
        }
        int i4 = i2 + 2;
        byte b2 = bArr[i3];
        long j3 = (j2 & 127) | (((long) (b2 & 127)) << 7);
        int i5 = 7;
        while (b2 < 0) {
            int i6 = i4 + 1;
            byte b3 = bArr[i4];
            i5 += 7;
            j3 |= ((long) (b3 & 127)) << i5;
            b2 = b3;
            i4 = i6;
        }
        sdVar.b = j3;
        return i4;
    }

    public static void w(Context context) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        cn0.a(context, true, new jr(countDownLatch, 1));
        try {
            countDownLatch.await(15L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }

    public static String x(byte[] bArr, String str, String str2) {
        byte[] bArr2 = b5.g;
        byte[] bArr3 = b5.h;
        Object obj = (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!";
        if (str.length() <= 0) {
            if ("!".equals(obj)) {
                return str2.replace(":", "!");
            }
            if (":".equals(obj)) {
                return str2.replace("!", ":");
            }
        } else {
            if (str2.equals("classes.dex")) {
                return str;
            }
            if (str2.contains("!") || str2.contains(":")) {
                if ("!".equals(obj)) {
                    return str2.replace(":", "!");
                }
                if (":".equals(obj)) {
                    return str2.replace("!", ":");
                }
            } else if (!str2.endsWith(".apk")) {
                return i82.t(new StringBuilder(str), (Arrays.equals(bArr, bArr3) || Arrays.equals(bArr, bArr2)) ? ":" : "!", str2);
            }
        }
        return str2;
    }

    public static int y(dz dzVar) {
        if (dzVar.equals(dz.c)) {
            return 33;
        }
        if (dzVar == dz.d) {
            return 49;
        }
        if (dzVar == dz.e) {
            return 67;
        }
        throw new GeneralSecurityException("Unable to serialize CurveType ".concat(String.valueOf(dzVar)));
    }

    public static Intent z(ra raVar) {
        Intent parentActivityIntent = raVar.getParentActivityIntent();
        if (parentActivityIntent != null) {
            return parentActivityIntent;
        }
        try {
            String strB = B(raVar, raVar.getComponentName());
            if (strB == null) {
                return null;
            }
            ComponentName componentName = new ComponentName(raVar, strB);
            try {
                return B(raVar, componentName) == null ? Intent.makeMainActivity(componentName) : new Intent().setComponent(componentName);
            } catch (PackageManager.NameNotFoundException unused) {
                return null;
            }
        } catch (PackageManager.NameNotFoundException e2) {
            throw new IllegalArgumentException(e2);
        }
    }

    public abstract void e(ri2 ri2Var, Thread thread);

    public abstract void f(ri2 ri2Var, ri2 ri2Var2);

    public abstract boolean g(dw1 dw1Var, Object obj, Object obj2);

    public abstract boolean h(dw1 dw1Var, pg2 pg2Var, pg2 pg2Var2);

    public abstract boolean i(dw1 dw1Var, ri2 ri2Var, ri2 ri2Var2);
}
