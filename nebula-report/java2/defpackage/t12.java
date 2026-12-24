package defpackage;

import ads_mobile_sdk.h2;
import ads_mobile_sdk.q;
import ads_mobile_sdk.sa;
import ads_mobile_sdk.sk;
import ads_mobile_sdk.ua1;
import ads_mobile_sdk.uk;
import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Color;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Base64;
import android.util.Pair;
import android.util.Size;
import android.util.SizeF;
import android.util.TypedValue;
import android.view.View;
import java.io.ByteArrayInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.Serializable;
import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.security.DigestException;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.Signature;
import java.security.SignatureException;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.security.spec.AlgorithmParameterSpec;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.MGF1ParameterSpec;
import java.security.spec.PSSParameterSpec;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.chromium.net.R;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public abstract class t12 {
    public static final float[][] a = {new float[]{0.401288f, 0.650173f, -0.051461f}, new float[]{-0.250268f, 1.204414f, 0.045854f}, new float[]{-0.002079f, 0.048952f, 0.953127f}};
    public static final float[][] b = {new float[]{1.8620678f, -1.0112547f, 0.14918678f}, new float[]{0.38752654f, 0.62144744f, -0.00897398f}, new float[]{-0.0158415f, -0.03412294f, 1.0499644f}};
    public static final float[] c = {95.047f, 100.0f, 108.883f};
    public static final float[][] d = {new float[]{0.41233894f, 0.35762063f, 0.18051042f}, new float[]{0.2126f, 0.7152f, 0.0722f}, new float[]{0.01932141f, 0.11916382f, 0.9503448f}};
    public static final l01 e = new l01(om0.class, new ql0(2));
    public static final j01 f = new j01("type.googleapis.com/google.crypto.tink.KmsAeadKey", new ql0(3));
    public static final wk0 g = new wk0(nm0.class, new ql0(4));
    public static final uk0 h = new uk0("type.googleapis.com/google.crypto.tink.KmsAeadKey", new ql0(5));
    public static final int[] i = {R.attr.colorPrimary};
    public static final int[] j = {R.attr.colorPrimaryVariant};
    public static final jw1 k = new jw1(16);
    public static final cd2 l = new cd2(6);

    public static IllegalArgumentException A(String str, Exception exc) {
        return (IllegalArgumentException) new IllegalArgumentException(str).initCause(exc);
    }

    public static IllegalStateException B(String str, IOException iOException) {
        return (IllegalStateException) new IllegalStateException(str).initCause(iOException);
    }

    public static int C(int i2) {
        if (i2 != 1) {
            if (i2 == 2) {
                return 1;
            }
            if (i2 == 4) {
                return 2;
            }
            if (i2 != 8) {
                if (i2 == 16) {
                    return 4;
                }
                if (i2 != 32) {
                    if (i2 != 64) {
                        if (i2 != 128) {
                            if (i2 == 256) {
                                return 8;
                            }
                            if (i2 == 512) {
                                return 9;
                            }
                            cw1.h(yw1.k(i2, "type needs to be >= FIRST and <= LAST, type="));
                            return 0;
                        }
                        return 7;
                    }
                    return 6;
                }
                return 5;
            }
            return 3;
        }
        return 0;
    }

    public static int D(float f2) {
        float f3;
        boolean z;
        float f4;
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f5 = (f2 + 16.0f) / 116.0f;
        if (f2 > 8.0f) {
            f3 = f5 * f5 * f5;
        } else {
            f3 = f2 / 903.2963f;
        }
        float f6 = f5 * f5 * f5;
        if (f6 > 0.008856452f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            f4 = f6;
        } else {
            f4 = ((f5 * 116.0f) - 16.0f) / 903.2963f;
        }
        if (!z) {
            f6 = ((f5 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = c;
        return un.a(f4 * fArr[0], f3 * fArr[1], f6 * fArr[2]);
    }

    public static IOException E(String str, Exception exc) {
        return (IOException) new IOException(str).initCause(exc);
    }

    public static boolean F(int i2) {
        double pow;
        double pow2;
        double pow3;
        if (i2 != 0) {
            ThreadLocal threadLocal = un.a;
            double[] dArr = (double[]) threadLocal.get();
            if (dArr == null) {
                dArr = new double[3];
                threadLocal.set(dArr);
            }
            int red = Color.red(i2);
            int green = Color.green(i2);
            int blue = Color.blue(i2);
            if (dArr.length == 3) {
                double d2 = red / 255.0d;
                if (d2 < 0.04045d) {
                    pow = d2 / 12.92d;
                } else {
                    pow = Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
                }
                double d3 = green / 255.0d;
                if (d3 < 0.04045d) {
                    pow2 = d3 / 12.92d;
                } else {
                    pow2 = Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
                }
                double d4 = blue / 255.0d;
                if (d4 < 0.04045d) {
                    pow3 = d4 / 12.92d;
                } else {
                    pow3 = Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
                }
                dArr[0] = ((0.1805d * pow3) + (0.3576d * pow2) + (0.4124d * pow)) * 100.0d;
                double d5 = ((0.0722d * pow3) + (0.7152d * pow2) + (0.2126d * pow)) * 100.0d;
                dArr[1] = d5;
                dArr[2] = ((pow3 * 0.9505d) + (pow2 * 0.1192d) + (pow * 0.0193d)) * 100.0d;
                if (d5 / 100.0d <= 0.5d) {
                    return false;
                }
                return true;
            }
            cw1.h("outXyz must have a length of 3.");
            return false;
        }
        return false;
    }

    public static int G(int i2, float f2, int i3) {
        return un.c(un.e(i3, Math.round(Color.alpha(i3) * f2)), i2);
    }

    public static float H(int i2) {
        float pow;
        float f2 = i2 / 255.0f;
        if (f2 <= 0.04045f) {
            pow = f2 / 12.92f;
        } else {
            pow = (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d);
        }
        return pow * 100.0f;
    }

    public static ArrayList I(Context context, String str) {
        ArrayList arrayList = new ArrayList();
        boolean z = false;
        String string = context.getSharedPreferences("nebula_sensitivity_config_" + str, 0).getString("list", null);
        if (string != null) {
            try {
                JSONArray jSONArray = new JSONArray(string);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    zb1 zb1Var = new zb1();
                    zb1Var.a = jSONObject.getInt("id");
                    zb1Var.b = jSONObject.getInt("bx");
                    zb1Var.c = jSONObject.getInt("by");
                    zb1Var.d = jSONObject.getInt("bs");
                    zb1Var.e = (float) jSONObject.optDouble("smx", 1.2d);
                    zb1Var.f = (float) jSONObject.optDouble("smy", 1.2d);
                    zb1Var.g = (float) jSONObject.optDouble("acc", 7.0d);
                    zb1Var.i = jSONObject.optBoolean("accEn", false);
                    zb1Var.h = jSONObject.optBoolean("hb", false);
                    arrayList.add(zb1Var);
                }
            } catch (Exception unused) {
            }
            int i3 = cn0.m;
            int size = arrayList.size();
            int i4 = 0;
            while (i4 < size) {
                Object obj = arrayList.get(i4);
                i4++;
                if (t((zb1) obj, i3)) {
                    z = true;
                }
            }
            if (z) {
                K(context, str, arrayList);
            }
        }
        return arrayList;
    }

    public static qp J(String str) {
        try {
            try {
                gl0 B = gl0.B(new uj0(new ByteArrayInputStream(str.getBytes(uj0.b))).c().e(), g30.a());
                qp.a(B);
                return qp.c(B);
            } catch (xh0 unused) {
                throw new GeneralSecurityException("invalid keyset");
            }
        } catch (IOException unused2) {
            cw1.v("Parse keyset failed");
            return null;
        }
    }

    public static void K(Context context, String str, ArrayList arrayList) {
        JSONArray jSONArray = new JSONArray();
        int i2 = cn0.m;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            t((zb1) obj, i2);
        }
        try {
            int size2 = arrayList.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList.get(i4);
                i4++;
                zb1 zb1Var = (zb1) obj2;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("id", zb1Var.a);
                jSONObject.put("bx", zb1Var.b);
                jSONObject.put("by", zb1Var.c);
                jSONObject.put("bs", zb1Var.d);
                jSONObject.put("smx", zb1Var.e);
                jSONObject.put("smy", zb1Var.f);
                jSONObject.put("acc", zb1Var.g);
                jSONObject.put("accEn", zb1Var.i);
                jSONObject.put("hb", zb1Var.h);
                jSONArray.put(jSONObject);
            }
        } catch (Exception unused) {
        }
        context.getSharedPreferences("nebula_sensitivity_config_" + str, 0).edit().putString("list", jSONArray.toString()).apply();
    }

    public static c7 L(c7 c7Var) {
        if (c7Var != c7.U) {
            if (c7Var == c7.V) {
                return c7.m0;
            }
            throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(c7Var)));
        }
        return c7.k0;
    }

    public static float M() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }

    public static String N(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length);
        for (byte b2 : bArr) {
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

    public static int a(int i2, int i3) {
        int n = n(i2);
        int n2 = n(i3);
        if (n != 1) {
            if (n == 2) {
                if (n2 == 1) {
                    return 1;
                }
                if (n2 != 2) {
                    cw1.h(e(n2, "Unknown digestAlgorithm2: "));
                    return 0;
                }
                return 0;
            }
            cw1.h(e(n, "Unknown digestAlgorithm1: "));
            return 0;
        }
        if (n2 != 1) {
            if (n2 == 2) {
                return -1;
            }
            cw1.h(e(n2, "Unknown digestAlgorithm2: "));
            return 0;
        }
        return 0;
    }

    public static final wj0 b(ua1 ua1Var) {
        wj0 wj0Var = new wj0();
        wj0 wj0Var2 = new wj0();
        wj0Var2.r("uri", ua1Var.a.toString());
        wj0Var2.r("verb", ua1Var.b);
        wj0Var.o("firstline", wj0Var2);
        Map map = ua1Var.c;
        if (!map.isEmpty()) {
            mj0 mj0Var = new mj0();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                wj0 wj0Var3 = new wj0();
                wj0Var3.r("name", str);
                wj0Var3.r("value", str2);
                mj0Var.o(wj0Var3);
            }
            wj0Var.o("headers", mj0Var);
        }
        byte[] bArr = ua1Var.d;
        if (bArr != null) {
            byte[] bytes = bArr.toString().getBytes(wl.a);
            bytes.getClass();
            wj0Var.r("body", Base64.encodeToString(bytes, 0));
        }
        return wj0Var;
    }

    public static h2 c(int i2) {
        h2 h2Var = (h2) h2.c.get(Integer.valueOf(i2));
        if (h2Var != null) {
            return h2Var;
        }
        throw new Exception("Invalid value for enum " + t12.class.getName() + ": " + i2);
    }

    public static String d(int i2) {
        if (i2 != 1) {
            if (i2 == 2) {
                return "SHA-512";
            }
            cw1.h(e(i2, "Unknown content digest algorthm: "));
            return null;
        }
        return "SHA-256";
    }

    public static String e(int i2, String str) {
        return yw1.k(i2, str);
    }

    public static ByteBuffer f(ByteBuffer byteBuffer) {
        if (byteBuffer.remaining() >= 4) {
            int i2 = byteBuffer.getInt();
            if (i2 >= 0) {
                if (i2 <= byteBuffer.remaining()) {
                    return g(byteBuffer, i2);
                }
                throw new IOException("Length-prefixed field longer than remaining buffer. Field length: " + i2 + ", remaining: " + byteBuffer.remaining());
            }
            cw1.h("Negative length");
            return null;
        }
        throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
    }

    public static ByteBuffer g(ByteBuffer byteBuffer, int i2) {
        if (i2 >= 0) {
            int limit = byteBuffer.limit();
            int position = byteBuffer.position();
            int i3 = i2 + position;
            if (i3 >= position && i3 <= limit) {
                byteBuffer.limit(i3);
                try {
                    ByteBuffer slice = byteBuffer.slice();
                    slice.order(byteBuffer.order());
                    byteBuffer.position(i3);
                    return slice;
                } finally {
                    byteBuffer.limit(limit);
                }
            }
            throw new BufferUnderflowException();
        }
        cw1.h(e(i2, "size: "));
        return null;
    }

    public static void h(int i2, String str) {
        q.b(i2 + ": " + str, null);
    }

    public static void i(int i2, byte[] bArr) {
        bArr[1] = (byte) (i2 & 255);
        bArr[2] = (byte) ((i2 >>> 8) & 255);
        bArr[3] = (byte) ((i2 >>> 16) & 255);
        bArr[4] = (byte) ((i2 >>> 24) & 255);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004c, code lost:
    
        if (a(r11, r7) <= 0) goto L129;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static X509Certificate[] j(ByteBuffer byteBuffer, HashMap hashMap, CertificateFactory certificateFactory) {
        String str;
        Pair create;
        ByteBuffer f2 = f(byteBuffer);
        ByteBuffer f3 = f(byteBuffer);
        byte[] o = o(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArr = null;
        int i2 = 0;
        int i3 = -1;
        byte[] bArr2 = null;
        while (f3.hasRemaining()) {
            i2++;
            try {
                ByteBuffer f4 = f(f3);
                if (f4.remaining() >= 8) {
                    int i4 = f4.getInt();
                    arrayList.add(Integer.valueOf(i4));
                    if (i4 != 513 && i4 != 514 && i4 != 769) {
                        switch (i4) {
                            case 257:
                            case 258:
                            case 259:
                            case 260:
                                break;
                            default:
                                continue;
                        }
                    }
                    bArr2 = o(f4);
                    i3 = i4;
                } else {
                    throw new SecurityException("Signature record too short");
                }
            } catch (IOException | BufferUnderflowException e2) {
                throw new SecurityException(e(i2, "Failed to parse signature record #"), e2);
            }
        }
        if (i3 == -1) {
            if (i2 == 0) {
                throw new SecurityException("No signatures found");
            }
            throw new SecurityException("No supported signatures found");
        }
        if (i3 != 513 && i3 != 514) {
            if (i3 != 769) {
                switch (i3) {
                    case 257:
                    case 258:
                    case 259:
                    case 260:
                        str = "RSA";
                        break;
                    default:
                        cw1.g(Long.toHexString(i3), "Unknown signature algorithm: 0x");
                        return null;
                }
            } else {
                str = "DSA";
            }
        } else {
            str = "EC";
        }
        if (i3 != 513) {
            if (i3 != 514) {
                if (i3 != 769) {
                    switch (i3) {
                        case 257:
                            create = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                            break;
                        case 258:
                            create = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                            break;
                        case 259:
                            create = Pair.create("SHA256withRSA", null);
                            break;
                        case 260:
                            create = Pair.create("SHA512withRSA", null);
                            break;
                        default:
                            cw1.g(Long.toHexString(i3), "Unknown signature algorithm: 0x");
                            return null;
                    }
                } else {
                    create = Pair.create("SHA256withDSA", null);
                }
            } else {
                create = Pair.create("SHA512withECDSA", null);
            }
        } else {
            create = Pair.create("SHA256withECDSA", null);
        }
        String str2 = (String) create.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) create.second;
        try {
            PublicKey generatePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(o));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(generatePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(f2);
            if (signature.verify(bArr2)) {
                f2.clear();
                ByteBuffer f5 = f(f2);
                ArrayList arrayList2 = new ArrayList();
                int i5 = 0;
                while (f5.hasRemaining()) {
                    i5++;
                    try {
                        ByteBuffer f6 = f(f5);
                        if (f6.remaining() >= 8) {
                            int i6 = f6.getInt();
                            arrayList2.add(Integer.valueOf(i6));
                            if (i6 == i3) {
                                bArr = o(f6);
                            }
                        } else {
                            throw new IOException("Record too short");
                        }
                    } catch (IOException | BufferUnderflowException e3) {
                        throw new IOException(e(i5, "Failed to parse digest record #"), e3);
                    }
                }
                if (arrayList.equals(arrayList2)) {
                    int n = n(i3);
                    byte[] bArr3 = (byte[]) hashMap.put(Integer.valueOf(n), bArr);
                    if (bArr3 != null && !MessageDigest.isEqual(bArr3, bArr)) {
                        throw new SecurityException(d(n).concat(" contents digest does not match the digest specified by a preceding signer"));
                    }
                    ByteBuffer f7 = f(f2);
                    ArrayList arrayList3 = new ArrayList();
                    int i7 = 0;
                    while (f7.hasRemaining()) {
                        i7++;
                        byte[] o2 = o(f7);
                        try {
                            arrayList3.add(new uk((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(o2)), o2));
                        } catch (CertificateException e4) {
                            throw new SecurityException(e(i7, "Failed to decode certificate #"), e4);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        if (Arrays.equals(o, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                            return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
                        }
                        throw new SecurityException("Public key mismatch between certificate and signature record");
                    }
                    throw new SecurityException("No certificates listed");
                }
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            throw new SecurityException(str2 + " signature did not verify");
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException e5) {
            throw new SecurityException(yw1.n("Failed to verify ", str2, " signature"), e5);
        }
    }

    public static byte[][] k(int[] iArr, gc2[] gc2VarArr) {
        long j2;
        byte[][] bArr;
        String str;
        int i2;
        int i3;
        gc2[] gc2VarArr2 = gc2VarArr;
        int length = gc2VarArr2.length;
        int i4 = 0;
        long j3 = 0;
        while (true) {
            j2 = 1048576;
            if (i4 >= length) {
                break;
            }
            j3 += (gc2VarArr2[i4].size() + 1048575) / 1048576;
            i4++;
        }
        if (j3 < 2097151) {
            int i5 = (int) j3;
            byte[][] bArr2 = new byte[iArr.length];
            int i6 = 0;
            while (true) {
                byte[][] bArr3 = null;
                if (i6 < iArr.length) {
                    int i7 = iArr[i6];
                    if (i7 != 1) {
                        if (i7 == 2) {
                            i3 = 64;
                        } else {
                            cw1.h(e(i7, "Unknown content digest algorthm: "));
                            return null;
                        }
                    } else {
                        i3 = 32;
                    }
                    byte[] bArr4 = new byte[(i3 * i5) + 5];
                    bArr4[0] = 90;
                    i(i5, bArr4);
                    bArr2[i6] = bArr4;
                    i6++;
                } else {
                    byte[] bArr5 = new byte[5];
                    bArr5[0] = -91;
                    int length2 = iArr.length;
                    MessageDigest[] messageDigestArr = new MessageDigest[length2];
                    int i8 = 0;
                    while (true) {
                        bArr = bArr3;
                        str = " digest not supported";
                        if (i8 >= iArr.length) {
                            break;
                        }
                        String d2 = d(iArr[i8]);
                        try {
                            messageDigestArr[i8] = MessageDigest.getInstance(d2);
                            i8++;
                            bArr3 = bArr;
                        } catch (NoSuchAlgorithmException e2) {
                            cw1.p(d2.concat(" digest not supported"), e2);
                            return bArr;
                        }
                    }
                    int length3 = gc2VarArr2.length;
                    int i9 = 0;
                    int i10 = 0;
                    int i11 = 0;
                    while (i9 < length3) {
                        gc2 gc2Var = gc2VarArr2[i9];
                        int i12 = i9;
                        long size = gc2Var.size();
                        long j4 = 0;
                        int i13 = i11;
                        while (size > 0) {
                            String str2 = str;
                            int i14 = i10;
                            int min = (int) Math.min(size, j2);
                            i(min, bArr5);
                            for (int i15 = 0; i15 < length2; i15++) {
                                messageDigestArr[i15].update(bArr5);
                            }
                            long j5 = j4;
                            try {
                                gc2Var.a(messageDigestArr, j5, min);
                                int i16 = 0;
                                while (i16 < iArr.length) {
                                    int i17 = iArr[i16];
                                    byte[] bArr6 = bArr2[i16];
                                    byte[] bArr7 = bArr5;
                                    if (i17 != 1) {
                                        if (i17 == 2) {
                                            i2 = 64;
                                        } else {
                                            cw1.h(e(i17, "Unknown content digest algorthm: "));
                                            return bArr;
                                        }
                                    } else {
                                        i2 = 32;
                                    }
                                    MessageDigest messageDigest = messageDigestArr[i16];
                                    int i18 = length3;
                                    int i19 = i13;
                                    long j6 = size;
                                    int digest = messageDigest.digest(bArr6, (i19 * i2) + 5, i2);
                                    if (digest == i2) {
                                        i16++;
                                        i13 = i19;
                                        bArr5 = bArr7;
                                        length3 = i18;
                                        size = j6;
                                    } else {
                                        throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + digest);
                                    }
                                }
                                long j7 = min;
                                i13++;
                                bArr5 = bArr5;
                                j4 = j5 + j7;
                                size -= j7;
                                str = str2;
                                i10 = i14;
                                length3 = length3;
                                j2 = 1048576;
                            } catch (IOException e3) {
                                throw new DigestException(yw1.j(i13, i14, "Failed to digest chunk #", " of section #"), e3);
                            }
                        }
                        i10++;
                        i9 = i12 + 1;
                        gc2VarArr2 = gc2VarArr;
                        i11 = i13;
                        length3 = length3;
                        j2 = 1048576;
                    }
                    String str3 = str;
                    byte[][] bArr8 = new byte[iArr.length];
                    for (int i20 = 0; i20 < iArr.length; i20++) {
                        int i21 = iArr[i20];
                        byte[] bArr9 = bArr2[i20];
                        String d3 = d(i21);
                        try {
                            bArr8[i20] = MessageDigest.getInstance(d3).digest(bArr9);
                        } catch (NoSuchAlgorithmException e4) {
                            cw1.p(d3.concat(str3), e4);
                            return bArr;
                        }
                    }
                    return bArr8;
                }
            }
        } else {
            throw new DigestException("Too many chunks: " + j3);
        }
    }

    public static X509Certificate[][] l(RandomAccessFile randomAccessFile) {
        Pair b2;
        if (randomAccessFile.length() < 22) {
            b2 = null;
        } else {
            b2 = bw1.b(randomAccessFile, 0);
            if (b2 == null) {
                b2 = bw1.b(randomAccessFile, 65535);
            }
        }
        if (b2 != null) {
            ByteBuffer byteBuffer = (ByteBuffer) b2.first;
            long longValue = ((Long) b2.second).longValue();
            long j2 = longValue - 20;
            if (j2 >= 0) {
                randomAccessFile.seek(j2);
                if (randomAccessFile.readInt() == 1347094023) {
                    throw new Exception("ZIP64 APK not supported");
                }
            }
            ByteOrder order = byteBuffer.order();
            ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
            if (order == byteOrder) {
                long j3 = byteBuffer.getInt(byteBuffer.position() + 16) & 4294967295L;
                if (j3 < longValue) {
                    if (byteBuffer.order() == byteOrder) {
                        if (j3 + (byteBuffer.getInt(byteBuffer.position() + 12) & 4294967295L) == longValue) {
                            if (j3 >= 32) {
                                ByteBuffer allocate = ByteBuffer.allocate(24);
                                allocate.order(byteOrder);
                                randomAccessFile.seek(j3 - allocate.capacity());
                                randomAccessFile.readFully(allocate.array(), allocate.arrayOffset(), allocate.capacity());
                                int i2 = 8;
                                if (allocate.getLong(8) == 2334950737559900225L && allocate.getLong(16) == 3617552046287187010L) {
                                    long j4 = allocate.getLong(0);
                                    if (j4 >= allocate.capacity() && j4 <= 2147483639) {
                                        int i3 = (int) (8 + j4);
                                        long j5 = j3 - i3;
                                        if (j5 >= 0) {
                                            ByteBuffer allocate2 = ByteBuffer.allocate(i3);
                                            allocate2.order(byteOrder);
                                            randomAccessFile.seek(j5);
                                            randomAccessFile.readFully(allocate2.array(), allocate2.arrayOffset(), allocate2.capacity());
                                            long j6 = allocate2.getLong(0);
                                            if (j6 == j4) {
                                                Pair create = Pair.create(allocate2, Long.valueOf(j5));
                                                ByteBuffer byteBuffer2 = (ByteBuffer) create.first;
                                                long longValue2 = ((Long) create.second).longValue();
                                                if (byteBuffer2.order() == byteOrder) {
                                                    int capacity = byteBuffer2.capacity() - 24;
                                                    if (capacity >= 8) {
                                                        int capacity2 = byteBuffer2.capacity();
                                                        if (capacity <= byteBuffer2.capacity()) {
                                                            int limit = byteBuffer2.limit();
                                                            int position = byteBuffer2.position();
                                                            try {
                                                                byteBuffer2.position(0);
                                                                byteBuffer2.limit(capacity);
                                                                byteBuffer2.position(8);
                                                                ByteBuffer slice = byteBuffer2.slice();
                                                                slice.order(byteBuffer2.order());
                                                                byteBuffer2.position(0);
                                                                byteBuffer2.limit(limit);
                                                                byteBuffer2.position(position);
                                                                int i4 = 0;
                                                                while (slice.hasRemaining()) {
                                                                    i4++;
                                                                    if (slice.remaining() >= i2) {
                                                                        long j7 = slice.getLong();
                                                                        if (j7 >= 4 && j7 <= 2147483647L) {
                                                                            int i5 = (int) j7;
                                                                            int position2 = slice.position() + i5;
                                                                            if (i5 <= slice.remaining()) {
                                                                                if (slice.getInt() == 1896449818) {
                                                                                    ByteBuffer g2 = g(slice, i5 - 4);
                                                                                    FileChannel channel = randomAccessFile.getChannel();
                                                                                    HashMap hashMap = new HashMap();
                                                                                    ArrayList arrayList = new ArrayList();
                                                                                    try {
                                                                                        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                                                                                        try {
                                                                                            ByteBuffer f2 = f(g2);
                                                                                            int i6 = 0;
                                                                                            while (f2.hasRemaining()) {
                                                                                                i6++;
                                                                                                try {
                                                                                                    arrayList.add(j(f(f2), hashMap, certificateFactory));
                                                                                                } catch (IOException | SecurityException | BufferUnderflowException e2) {
                                                                                                    throw new SecurityException(yw1.l("Failed to parse/verify signer #", i6, " block"), e2);
                                                                                                }
                                                                                            }
                                                                                            if (i6 >= 1) {
                                                                                                if (!hashMap.isEmpty()) {
                                                                                                    if (!hashMap.isEmpty()) {
                                                                                                        sk skVar = new sk(channel, 0L, longValue2);
                                                                                                        sk skVar2 = new sk(channel, j3, longValue - j3);
                                                                                                        ByteBuffer duplicate = byteBuffer.duplicate();
                                                                                                        ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                                                                                                        duplicate.order(byteOrder2);
                                                                                                        if (duplicate.order() == byteOrder2) {
                                                                                                            int position3 = duplicate.position() + 16;
                                                                                                            if (longValue2 >= 0 && longValue2 <= 4294967295L) {
                                                                                                                duplicate.putInt(duplicate.position() + position3, (int) longValue2);
                                                                                                                sa saVar = new sa(duplicate);
                                                                                                                int size = hashMap.size();
                                                                                                                int[] iArr = new int[size];
                                                                                                                Iterator it = hashMap.keySet().iterator();
                                                                                                                int i7 = 0;
                                                                                                                while (it.hasNext()) {
                                                                                                                    iArr[i7] = ((Integer) it.next()).intValue();
                                                                                                                    i7++;
                                                                                                                }
                                                                                                                try {
                                                                                                                    byte[][] k2 = k(iArr, new gc2[]{skVar, skVar2, saVar});
                                                                                                                    for (int i8 = 0; i8 < size; i8++) {
                                                                                                                        int i9 = iArr[i8];
                                                                                                                        if (!MessageDigest.isEqual((byte[]) hashMap.get(Integer.valueOf(i9)), k2[i8])) {
                                                                                                                            throw new SecurityException(d(i9).concat(" digest of contents did not verify"));
                                                                                                                        }
                                                                                                                    }
                                                                                                                    return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()]);
                                                                                                                } catch (DigestException e3) {
                                                                                                                    throw new SecurityException("Failed to compute digest(s) of contents", e3);
                                                                                                                }
                                                                                                            }
                                                                                                            throw new IllegalArgumentException("uint32 value of out range: " + longValue2);
                                                                                                        }
                                                                                                        cw1.h("ByteBuffer byte order must be little endian");
                                                                                                        return null;
                                                                                                    }
                                                                                                    throw new SecurityException("No digests provided");
                                                                                                }
                                                                                                throw new SecurityException("No content digests found");
                                                                                            }
                                                                                            throw new SecurityException("No signers found");
                                                                                        } catch (IOException e4) {
                                                                                            throw new SecurityException("Failed to read list of signers", e4);
                                                                                        }
                                                                                    } catch (CertificateException e5) {
                                                                                        cw1.p("Failed to obtain X.509 CertificateFactory", e5);
                                                                                        return null;
                                                                                    }
                                                                                }
                                                                                slice.position(position2);
                                                                                i2 = 8;
                                                                            } else {
                                                                                throw new Exception("APK Signing Block entry #" + i4 + " size out of range: " + i5 + ", available: " + slice.remaining());
                                                                            }
                                                                        } else {
                                                                            throw new Exception("APK Signing Block entry #" + i4 + " size out of range: " + j7);
                                                                        }
                                                                    } else {
                                                                        throw new Exception(e(i4, "Insufficient data to read size of APK Signing Block entry #"));
                                                                    }
                                                                }
                                                                throw new Exception("No APK Signature Scheme v2 block in APK Signing Block");
                                                            } catch (Throwable th) {
                                                                byteBuffer2.position(0);
                                                                byteBuffer2.limit(limit);
                                                                byteBuffer2.position(position);
                                                                throw th;
                                                            }
                                                        }
                                                        cw1.h(yw1.j(capacity, capacity2, "end > capacity: ", " > "));
                                                        return null;
                                                    }
                                                    cw1.h(yw1.l("end < start: ", capacity, " < 8"));
                                                    return null;
                                                }
                                                cw1.h("ByteBuffer byte order must be little endian");
                                                return null;
                                            }
                                            throw new Exception("APK Signing Block sizes in header and footer do not match: " + j6 + " vs " + j4);
                                        }
                                        throw new Exception("APK Signing Block offset out of range: " + j5);
                                    }
                                    throw new Exception("APK Signing Block size out of range: " + j4);
                                }
                                throw new Exception("No APK Signing Block before ZIP Central Directory");
                            }
                            throw new Exception("APK too small for APK Signing Block. ZIP Central Directory offset: " + j3);
                        }
                        throw new Exception("ZIP Central Directory is not immediately followed by End of Central Directory");
                    }
                    cw1.h("ByteBuffer byte order must be little endian");
                    return null;
                }
                throw new Exception("ZIP Central Directory offset out of range: " + j3 + ". ZIP End of Central Directory offset: " + longValue);
            }
            cw1.h("ByteBuffer byte order must be little endian");
            return null;
        }
        throw new Exception("Not an APK file: ZIP End of Central Directory record not found in file with " + randomAccessFile.length() + " bytes");
    }

    public static X509Certificate[][] m(String str) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            X509Certificate[][] l2 = l(randomAccessFile);
            randomAccessFile.close();
            return l2;
        } finally {
            try {
                randomAccessFile.close();
            } catch (IOException unused) {
            }
        }
    }

    public static int n(int i2) {
        if (i2 != 513) {
            if (i2 != 514) {
                if (i2 != 769) {
                    switch (i2) {
                        case 257:
                        case 259:
                            return 1;
                        case 258:
                        case 260:
                            return 2;
                        default:
                            cw1.g(Long.toHexString(i2), "Unknown signature algorithm: 0x");
                            return 0;
                    }
                }
                return 1;
            }
            return 2;
        }
        return 1;
    }

    public static byte[] o(ByteBuffer byteBuffer) {
        int i2 = byteBuffer.getInt();
        if (i2 >= 0) {
            if (i2 <= byteBuffer.remaining()) {
                byte[] bArr = new byte[i2];
                byteBuffer.get(bArr);
                return bArr;
            }
            throw new IOException("Underflow while reading length-prefixed value. Length: " + i2 + ", available: " + byteBuffer.remaining());
        }
        cw1.x("Negative length");
        return null;
    }

    public static final Bundle p(h01... h01VarArr) {
        Bundle bundle = new Bundle(h01VarArr.length);
        for (h01 h01Var : h01VarArr) {
            String str = (String) h01Var.a;
            Object obj = h01Var.b;
            if (obj == null) {
                bundle.putString(str, null);
            } else if (obj instanceof Boolean) {
                bundle.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Byte) {
                bundle.putByte(str, ((Number) obj).byteValue());
            } else if (obj instanceof Character) {
                bundle.putChar(str, ((Character) obj).charValue());
            } else if (obj instanceof Double) {
                bundle.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof Float) {
                bundle.putFloat(str, ((Number) obj).floatValue());
            } else if (obj instanceof Integer) {
                bundle.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                bundle.putLong(str, ((Number) obj).longValue());
            } else if (obj instanceof Short) {
                bundle.putShort(str, ((Number) obj).shortValue());
            } else if (obj instanceof Bundle) {
                bundle.putBundle(str, (Bundle) obj);
            } else if (obj instanceof CharSequence) {
                bundle.putCharSequence(str, (CharSequence) obj);
            } else if (obj instanceof Parcelable) {
                bundle.putParcelable(str, (Parcelable) obj);
            } else if (obj instanceof boolean[]) {
                bundle.putBooleanArray(str, (boolean[]) obj);
            } else if (obj instanceof byte[]) {
                bundle.putByteArray(str, (byte[]) obj);
            } else if (obj instanceof char[]) {
                bundle.putCharArray(str, (char[]) obj);
            } else if (obj instanceof double[]) {
                bundle.putDoubleArray(str, (double[]) obj);
            } else if (obj instanceof float[]) {
                bundle.putFloatArray(str, (float[]) obj);
            } else if (obj instanceof int[]) {
                bundle.putIntArray(str, (int[]) obj);
            } else if (obj instanceof long[]) {
                bundle.putLongArray(str, (long[]) obj);
            } else if (obj instanceof short[]) {
                bundle.putShortArray(str, (short[]) obj);
            } else if (obj instanceof Object[]) {
                Class<?> componentType = obj.getClass().getComponentType();
                componentType.getClass();
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    bundle.putParcelableArray(str, (Parcelable[]) obj);
                } else if (String.class.isAssignableFrom(componentType)) {
                    bundle.putStringArray(str, (String[]) obj);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    bundle.putCharSequenceArray(str, (CharSequence[]) obj);
                } else if (Serializable.class.isAssignableFrom(componentType)) {
                    bundle.putSerializable(str, (Serializable) obj);
                } else {
                    throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else if (obj instanceof SizeF) {
                bundle.putSizeF(str, (SizeF) obj);
            } else {
                throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + '\"');
            }
        }
        return bundle;
    }

    public static void q(Context context, AttributeSet attributeSet, int i2, int i3) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s31.v, i2, i3);
        boolean z = obtainStyledAttributes.getBoolean(1, false);
        obtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                s(context, j, "Theme.MaterialComponents");
            }
        }
        s(context, i, "Theme.AppCompat");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x001b, code lost:
    
        if (r0.getResourceId(0, -1) != (-1)) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void r(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3, int... iArr2) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s31.v, i2, i3);
        boolean z = false;
        if (!obtainStyledAttributes.getBoolean(2, false)) {
            obtainStyledAttributes.recycle();
            return;
        }
        if (iArr2.length != 0) {
            TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
            for (int i4 : iArr2) {
                if (obtainStyledAttributes2.getResourceId(i4, -1) == -1) {
                    obtainStyledAttributes2.recycle();
                    break;
                }
            }
            obtainStyledAttributes2.recycle();
            z = true;
            obtainStyledAttributes.recycle();
            if (z) {
                return;
            }
            cw1.h("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
        }
    }

    public static void s(Context context, int[] iArr, String str) {
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (!obtainStyledAttributes.hasValue(i2)) {
                obtainStyledAttributes.recycle();
                cw1.h(yw1.n("The style on this component requires your app theme to be ", str, " (or a descendant)."));
                return;
            }
        }
        obtainStyledAttributes.recycle();
    }

    public static boolean t(zb1 zb1Var, int i2) {
        boolean z = false;
        if (i2 == 0 && zb1Var.i) {
            zb1Var.i = false;
            z = true;
        }
        float max = Math.max(2.0f, Math.min(20.0f, zb1Var.g));
        if (max != zb1Var.g) {
            zb1Var.g = max;
            z = true;
        }
        float f2 = eu.f(i2, zb1Var.e);
        if (f2 != zb1Var.e) {
            zb1Var.e = f2;
            z = true;
        }
        float f3 = eu.f(i2, zb1Var.f);
        if (f3 != zb1Var.f) {
            zb1Var.f = f3;
            return true;
        }
        return z;
    }

    public static void u(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException unused) {
            }
        }
    }

    public static int v(int i2, int i3) {
        return un.e(i2, (Color.alpha(i2) * i3) / 255);
    }

    public static int w(Context context, int i2, int i3) {
        Integer num;
        int i4;
        TypedValue H = iw1.H(context.getTheme(), i2);
        if (H != null) {
            int i5 = H.resourceId;
            if (i5 != 0) {
                i4 = context.getColor(i5);
            } else {
                i4 = H.data;
            }
            num = Integer.valueOf(i4);
        } else {
            num = null;
        }
        if (num != null) {
            return num.intValue();
        }
        return i3;
    }

    public static int x(View view, int i2) {
        Context context = view.getContext();
        Context context2 = view.getContext();
        String canonicalName = view.getClass().getCanonicalName();
        TypedValue H = iw1.H(context2.getTheme(), i2);
        if (H != null) {
            int i3 = H.resourceId;
            if (i3 != 0) {
                return context.getColor(i3);
            }
            return H.data;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", canonicalName, context2.getResources().getResourceName(i2)));
    }

    public static int y(Cursor cursor, String str) {
        int columnIndex = cursor.getColumnIndex(str);
        if (columnIndex >= 0) {
            return columnIndex;
        }
        return cursor.getColumnIndexOrThrow("`" + str + "`");
    }

    public static ArrayList z(int i2) {
        ArrayList arrayList = new ArrayList();
        try {
            String[] packagesForUid = th0.l.a().getPackagesForUid(i2);
            if (packagesForUid != null) {
                for (String str : packagesForUid) {
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
            }
        } catch (Throwable unused) {
        }
        return arrayList;
    }
}
