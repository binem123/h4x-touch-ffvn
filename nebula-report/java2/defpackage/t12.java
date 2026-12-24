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

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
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
        if (i2 == 1) {
            return 0;
        }
        if (i2 == 2) {
            return 1;
        }
        if (i2 == 4) {
            return 2;
        }
        if (i2 == 8) {
            return 3;
        }
        if (i2 == 16) {
            return 4;
        }
        if (i2 == 32) {
            return 5;
        }
        if (i2 == 64) {
            return 6;
        }
        if (i2 == 128) {
            return 7;
        }
        if (i2 == 256) {
            return 8;
        }
        if (i2 == 512) {
            return 9;
        }
        cw1.h(yw1.k(i2, "type needs to be >= FIRST and <= LAST, type="));
        return 0;
    }

    public static int D(float f2) {
        if (f2 < 1.0f) {
            return -16777216;
        }
        if (f2 > 99.0f) {
            return -1;
        }
        float f3 = (f2 + 16.0f) / 116.0f;
        float f4 = f2 > 8.0f ? f3 * f3 * f3 : f2 / 903.2963f;
        float f5 = f3 * f3 * f3;
        boolean z = f5 > 0.008856452f;
        float f6 = z ? f5 : ((f3 * 116.0f) - 16.0f) / 903.2963f;
        if (!z) {
            f5 = ((f3 * 116.0f) - 16.0f) / 903.2963f;
        }
        float[] fArr = c;
        return un.a(f6 * fArr[0], f4 * fArr[1], f5 * fArr[2]);
    }

    public static IOException E(String str, Exception exc) {
        return (IOException) new IOException(str).initCause(exc);
    }

    public static boolean F(int i2) {
        if (i2 == 0) {
            return false;
        }
        ThreadLocal threadLocal = un.a;
        double[] dArr = (double[]) threadLocal.get();
        if (dArr == null) {
            dArr = new double[3];
            threadLocal.set(dArr);
        }
        int iRed = Color.red(i2);
        int iGreen = Color.green(i2);
        int iBlue = Color.blue(i2);
        if (dArr.length != 3) {
            cw1.h("outXyz must have a length of 3.");
            return false;
        }
        double d2 = ((double) iRed) / 255.0d;
        double dPow = d2 < 0.04045d ? d2 / 12.92d : Math.pow((d2 + 0.055d) / 1.055d, 2.4d);
        double d3 = ((double) iGreen) / 255.0d;
        double dPow2 = d3 < 0.04045d ? d3 / 12.92d : Math.pow((d3 + 0.055d) / 1.055d, 2.4d);
        double d4 = ((double) iBlue) / 255.0d;
        double dPow3 = d4 < 0.04045d ? d4 / 12.92d : Math.pow((d4 + 0.055d) / 1.055d, 2.4d);
        dArr[0] = ((0.1805d * dPow3) + (0.3576d * dPow2) + (0.4124d * dPow)) * 100.0d;
        double d5 = ((0.0722d * dPow3) + (0.7152d * dPow2) + (0.2126d * dPow)) * 100.0d;
        dArr[1] = d5;
        dArr[2] = ((dPow3 * 0.9505d) + (dPow2 * 0.1192d) + (dPow * 0.0193d)) * 100.0d;
        return d5 / 100.0d > 0.5d;
    }

    public static int G(int i2, float f2, int i3) {
        return un.c(un.e(i3, Math.round(Color.alpha(i3) * f2)), i2);
    }

    public static float H(int i2) {
        float f2 = i2 / 255.0f;
        return (f2 <= 0.04045f ? f2 / 12.92f : (float) Math.pow((f2 + 0.055f) / 1.055f, 2.4000000953674316d)) * 100.0f;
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

    public static qp J(String str) throws GeneralSecurityException {
        try {
            try {
                gl0 gl0VarB = gl0.B(new uj0(new ByteArrayInputStream(str.getBytes(uj0.b))).c().e(), g30.a());
                qp.a(gl0VarB);
                return qp.c(gl0VarB);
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

    public static c7 L(c7 c7Var) throws GeneralSecurityException {
        if (c7Var == c7.U) {
            return c7.k0;
        }
        if (c7Var == c7.V) {
            return c7.m0;
        }
        throw new GeneralSecurityException("Unable to serialize variant: ".concat(String.valueOf(c7Var)));
    }

    public static float M() {
        return ((float) Math.pow(0.5689655172413793d, 3.0d)) * 100.0f;
    }

    public static String N(byte[] bArr) {
        StringBuilder sb = new StringBuilder(bArr.length);
        for (byte b2 : bArr) {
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

    public static int a(int i2, int i3) {
        int iN = n(i2);
        int iN2 = n(i3);
        if (iN == 1) {
            if (iN2 == 1) {
                return 0;
            }
            if (iN2 == 2) {
                return -1;
            }
            cw1.h(e(iN2, "Unknown digestAlgorithm2: "));
            return 0;
        }
        if (iN != 2) {
            cw1.h(e(iN, "Unknown digestAlgorithm1: "));
            return 0;
        }
        if (iN2 == 1) {
            return 1;
        }
        if (iN2 == 2) {
            return 0;
        }
        cw1.h(e(iN2, "Unknown digestAlgorithm2: "));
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

    public static h2 c(int i2) throws Exception {
        h2 h2Var = (h2) h2.c.get(Integer.valueOf(i2));
        if (h2Var != null) {
            return h2Var;
        }
        throw new Exception("Invalid value for enum " + t12.class.getName() + ": " + i2);
    }

    public static String d(int i2) {
        if (i2 == 1) {
            return "SHA-256";
        }
        if (i2 == 2) {
            return "SHA-512";
        }
        cw1.h(e(i2, "Unknown content digest algorthm: "));
        return null;
    }

    public static String e(int i2, String str) {
        return yw1.k(i2, str);
    }

    public static ByteBuffer f(ByteBuffer byteBuffer) throws IOException {
        if (byteBuffer.remaining() < 4) {
            throw new IOException("Remaining buffer too short to contain length of length-prefixed field. Remaining: " + byteBuffer.remaining());
        }
        int i2 = byteBuffer.getInt();
        if (i2 < 0) {
            cw1.h("Negative length");
            return null;
        }
        if (i2 <= byteBuffer.remaining()) {
            return g(byteBuffer, i2);
        }
        throw new IOException("Length-prefixed field longer than remaining buffer. Field length: " + i2 + ", remaining: " + byteBuffer.remaining());
    }

    public static ByteBuffer g(ByteBuffer byteBuffer, int i2) {
        if (i2 < 0) {
            cw1.h(e(i2, "size: "));
            return null;
        }
        int iLimit = byteBuffer.limit();
        int iPosition = byteBuffer.position();
        int i3 = i2 + iPosition;
        if (i3 < iPosition || i3 > iLimit) {
            throw new BufferUnderflowException();
        }
        byteBuffer.limit(i3);
        try {
            ByteBuffer byteBufferSlice = byteBuffer.slice();
            byteBufferSlice.order(byteBuffer.order());
            byteBuffer.position(i3);
            return byteBufferSlice;
        } finally {
            byteBuffer.limit(iLimit);
        }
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

    public static X509Certificate[] j(ByteBuffer byteBuffer, HashMap map, CertificateFactory certificateFactory) throws IOException {
        String str;
        Pair pairCreate;
        ByteBuffer byteBufferF = f(byteBuffer);
        ByteBuffer byteBufferF2 = f(byteBuffer);
        byte[] bArrO = o(byteBuffer);
        ArrayList arrayList = new ArrayList();
        byte[] bArrO2 = null;
        int i2 = 0;
        int i3 = -1;
        byte[] bArrO3 = null;
        while (byteBufferF2.hasRemaining()) {
            i2++;
            try {
                ByteBuffer byteBufferF3 = f(byteBufferF2);
                if (byteBufferF3.remaining() < 8) {
                    throw new SecurityException("Signature record too short");
                }
                int i4 = byteBufferF3.getInt();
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
                if (i3 == -1 || a(i4, i3) > 0) {
                    bArrO3 = o(byteBufferF3);
                    i3 = i4;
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
        if (i3 == 513 || i3 == 514) {
            str = "EC";
        } else if (i3 != 769) {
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
        if (i3 == 513) {
            pairCreate = Pair.create("SHA256withECDSA", null);
        } else if (i3 == 514) {
            pairCreate = Pair.create("SHA512withECDSA", null);
        } else if (i3 != 769) {
            switch (i3) {
                case 257:
                    pairCreate = Pair.create("SHA256withRSA/PSS", new PSSParameterSpec("SHA-256", "MGF1", MGF1ParameterSpec.SHA256, 32, 1));
                    break;
                case 258:
                    pairCreate = Pair.create("SHA512withRSA/PSS", new PSSParameterSpec("SHA-512", "MGF1", MGF1ParameterSpec.SHA512, 64, 1));
                    break;
                case 259:
                    pairCreate = Pair.create("SHA256withRSA", null);
                    break;
                case 260:
                    pairCreate = Pair.create("SHA512withRSA", null);
                    break;
                default:
                    cw1.g(Long.toHexString(i3), "Unknown signature algorithm: 0x");
                    return null;
            }
        } else {
            pairCreate = Pair.create("SHA256withDSA", null);
        }
        String str2 = (String) pairCreate.first;
        AlgorithmParameterSpec algorithmParameterSpec = (AlgorithmParameterSpec) pairCreate.second;
        try {
            PublicKey publicKeyGeneratePublic = KeyFactory.getInstance(str).generatePublic(new X509EncodedKeySpec(bArrO));
            Signature signature = Signature.getInstance(str2);
            signature.initVerify(publicKeyGeneratePublic);
            if (algorithmParameterSpec != null) {
                signature.setParameter(algorithmParameterSpec);
            }
            signature.update(byteBufferF);
            if (!signature.verify(bArrO3)) {
                throw new SecurityException(str2 + " signature did not verify");
            }
            byteBufferF.clear();
            ByteBuffer byteBufferF4 = f(byteBufferF);
            ArrayList arrayList2 = new ArrayList();
            int i5 = 0;
            while (byteBufferF4.hasRemaining()) {
                i5++;
                try {
                    ByteBuffer byteBufferF5 = f(byteBufferF4);
                    if (byteBufferF5.remaining() < 8) {
                        throw new IOException("Record too short");
                    }
                    int i6 = byteBufferF5.getInt();
                    arrayList2.add(Integer.valueOf(i6));
                    if (i6 == i3) {
                        bArrO2 = o(byteBufferF5);
                    }
                } catch (IOException | BufferUnderflowException e3) {
                    throw new IOException(e(i5, "Failed to parse digest record #"), e3);
                }
            }
            if (!arrayList.equals(arrayList2)) {
                throw new SecurityException("Signature algorithms don't match between digests and signatures records");
            }
            int iN = n(i3);
            byte[] bArr = (byte[]) map.put(Integer.valueOf(iN), bArrO2);
            if (bArr != null && !MessageDigest.isEqual(bArr, bArrO2)) {
                throw new SecurityException(d(iN).concat(" contents digest does not match the digest specified by a preceding signer"));
            }
            ByteBuffer byteBufferF6 = f(byteBufferF);
            ArrayList arrayList3 = new ArrayList();
            int i7 = 0;
            while (byteBufferF6.hasRemaining()) {
                i7++;
                byte[] bArrO4 = o(byteBufferF6);
                try {
                    arrayList3.add(new uk((X509Certificate) certificateFactory.generateCertificate(new ByteArrayInputStream(bArrO4)), bArrO4));
                } catch (CertificateException e4) {
                    throw new SecurityException(e(i7, "Failed to decode certificate #"), e4);
                }
            }
            if (arrayList3.isEmpty()) {
                throw new SecurityException("No certificates listed");
            }
            if (Arrays.equals(bArrO, ((X509Certificate) arrayList3.get(0)).getPublicKey().getEncoded())) {
                return (X509Certificate[]) arrayList3.toArray(new X509Certificate[arrayList3.size()]);
            }
            throw new SecurityException("Public key mismatch between certificate and signature record");
        } catch (InvalidAlgorithmParameterException | InvalidKeyException | NoSuchAlgorithmException | SignatureException | InvalidKeySpecException e5) {
            throw new SecurityException(yw1.n("Failed to verify ", str2, " signature"), e5);
        }
    }

    public static byte[][] k(int[] iArr, gc2[] gc2VarArr) throws DigestException {
        long j2;
        byte[][] bArr;
        String str;
        int i2;
        int i3;
        gc2[] gc2VarArr2 = gc2VarArr;
        int length = gc2VarArr2.length;
        int i4 = 0;
        long size = 0;
        while (true) {
            j2 = 1048576;
            if (i4 >= length) {
                break;
            }
            size += (gc2VarArr2[i4].size() + 1048575) / 1048576;
            i4++;
        }
        if (size >= 2097151) {
            throw new DigestException("Too many chunks: " + size);
        }
        int i5 = (int) size;
        byte[][] bArr2 = new byte[iArr.length][];
        int i6 = 0;
        while (true) {
            byte[][] bArr3 = null;
            if (i6 >= iArr.length) {
                byte[] bArr4 = new byte[5];
                bArr4[0] = -91;
                int length2 = iArr.length;
                MessageDigest[] messageDigestArr = new MessageDigest[length2];
                int i7 = 0;
                while (true) {
                    bArr = bArr3;
                    str = " digest not supported";
                    if (i7 >= iArr.length) {
                        break;
                    }
                    String strD = d(iArr[i7]);
                    try {
                        messageDigestArr[i7] = MessageDigest.getInstance(strD);
                        i7++;
                        bArr3 = bArr;
                    } catch (NoSuchAlgorithmException e2) {
                        cw1.p(strD.concat(" digest not supported"), e2);
                        return bArr;
                    }
                }
                int length3 = gc2VarArr2.length;
                int i8 = 0;
                int i9 = 0;
                int i10 = 0;
                while (i8 < length3) {
                    gc2 gc2Var = gc2VarArr2[i8];
                    int i11 = i8;
                    long size2 = gc2Var.size();
                    long j3 = 0;
                    int i12 = i10;
                    while (size2 > 0) {
                        String str2 = str;
                        int i13 = i9;
                        int iMin = (int) Math.min(size2, j2);
                        i(iMin, bArr4);
                        for (int i14 = 0; i14 < length2; i14++) {
                            messageDigestArr[i14].update(bArr4);
                        }
                        long j4 = j3;
                        try {
                            gc2Var.a(messageDigestArr, j4, iMin);
                            int i15 = 0;
                            while (i15 < iArr.length) {
                                int i16 = iArr[i15];
                                byte[] bArr5 = bArr2[i15];
                                byte[] bArr6 = bArr4;
                                if (i16 == 1) {
                                    i2 = 32;
                                } else {
                                    if (i16 != 2) {
                                        cw1.h(e(i16, "Unknown content digest algorthm: "));
                                        return bArr;
                                    }
                                    i2 = 64;
                                }
                                MessageDigest messageDigest = messageDigestArr[i15];
                                int i17 = length3;
                                int i18 = i12;
                                long j5 = size2;
                                int iDigest = messageDigest.digest(bArr5, (i18 * i2) + 5, i2);
                                if (iDigest != i2) {
                                    throw new RuntimeException("Unexpected output size of " + messageDigest.getAlgorithm() + " digest: " + iDigest);
                                }
                                i15++;
                                i12 = i18;
                                bArr4 = bArr6;
                                length3 = i17;
                                size2 = j5;
                            }
                            long j6 = iMin;
                            i12++;
                            bArr4 = bArr4;
                            j3 = j4 + j6;
                            size2 -= j6;
                            str = str2;
                            i9 = i13;
                            length3 = length3;
                            j2 = 1048576;
                        } catch (IOException e3) {
                            throw new DigestException(yw1.j(i12, i13, "Failed to digest chunk #", " of section #"), e3);
                        }
                    }
                    i9++;
                    i8 = i11 + 1;
                    gc2VarArr2 = gc2VarArr;
                    i10 = i12;
                    length3 = length3;
                    j2 = 1048576;
                }
                String str3 = str;
                byte[][] bArr7 = new byte[iArr.length][];
                for (int i19 = 0; i19 < iArr.length; i19++) {
                    int i20 = iArr[i19];
                    byte[] bArr8 = bArr2[i19];
                    String strD2 = d(i20);
                    try {
                        bArr7[i19] = MessageDigest.getInstance(strD2).digest(bArr8);
                    } catch (NoSuchAlgorithmException e4) {
                        cw1.p(strD2.concat(str3), e4);
                        return bArr;
                    }
                }
                return bArr7;
            }
            int i21 = iArr[i6];
            if (i21 == 1) {
                i3 = 32;
            } else {
                if (i21 != 2) {
                    cw1.h(e(i21, "Unknown content digest algorthm: "));
                    return null;
                }
                i3 = 64;
            }
            byte[] bArr9 = new byte[(i3 * i5) + 5];
            bArr9[0] = 90;
            i(i5, bArr9);
            bArr2[i6] = bArr9;
            i6++;
        }
    }

    public static X509Certificate[][] l(RandomAccessFile randomAccessFile) throws je2, IOException {
        Pair pairB;
        if (randomAccessFile.length() < 22) {
            pairB = null;
        } else {
            pairB = bw1.b(randomAccessFile, 0);
            if (pairB == null) {
                pairB = bw1.b(randomAccessFile, 65535);
            }
        }
        if (pairB == null) {
            throw new je2("Not an APK file: ZIP End of Central Directory record not found in file with " + randomAccessFile.length() + " bytes");
        }
        ByteBuffer byteBuffer = (ByteBuffer) pairB.first;
        long jLongValue = ((Long) pairB.second).longValue();
        long j2 = jLongValue - 20;
        if (j2 >= 0) {
            randomAccessFile.seek(j2);
            if (randomAccessFile.readInt() == 1347094023) {
                throw new je2("ZIP64 APK not supported");
            }
        }
        ByteOrder byteOrderOrder = byteBuffer.order();
        ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
        if (byteOrderOrder != byteOrder) {
            cw1.h("ByteBuffer byte order must be little endian");
            return null;
        }
        long j3 = ((long) byteBuffer.getInt(byteBuffer.position() + 16)) & 4294967295L;
        if (j3 >= jLongValue) {
            throw new je2("ZIP Central Directory offset out of range: " + j3 + ". ZIP End of Central Directory offset: " + jLongValue);
        }
        if (byteBuffer.order() != byteOrder) {
            cw1.h("ByteBuffer byte order must be little endian");
            return null;
        }
        if (j3 + (((long) byteBuffer.getInt(byteBuffer.position() + 12)) & 4294967295L) != jLongValue) {
            throw new je2("ZIP Central Directory is not immediately followed by End of Central Directory");
        }
        if (j3 < 32) {
            throw new je2("APK too small for APK Signing Block. ZIP Central Directory offset: " + j3);
        }
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(24);
        byteBufferAllocate.order(byteOrder);
        randomAccessFile.seek(j3 - ((long) byteBufferAllocate.capacity()));
        randomAccessFile.readFully(byteBufferAllocate.array(), byteBufferAllocate.arrayOffset(), byteBufferAllocate.capacity());
        int i2 = 8;
        if (byteBufferAllocate.getLong(8) != 2334950737559900225L || byteBufferAllocate.getLong(16) != 3617552046287187010L) {
            throw new je2("No APK Signing Block before ZIP Central Directory");
        }
        long j4 = byteBufferAllocate.getLong(0);
        if (j4 < byteBufferAllocate.capacity() || j4 > 2147483639) {
            throw new je2("APK Signing Block size out of range: " + j4);
        }
        int i3 = (int) (8 + j4);
        long j5 = j3 - ((long) i3);
        if (j5 < 0) {
            throw new je2("APK Signing Block offset out of range: " + j5);
        }
        ByteBuffer byteBufferAllocate2 = ByteBuffer.allocate(i3);
        byteBufferAllocate2.order(byteOrder);
        randomAccessFile.seek(j5);
        randomAccessFile.readFully(byteBufferAllocate2.array(), byteBufferAllocate2.arrayOffset(), byteBufferAllocate2.capacity());
        long j6 = byteBufferAllocate2.getLong(0);
        if (j6 != j4) {
            throw new je2("APK Signing Block sizes in header and footer do not match: " + j6 + " vs " + j4);
        }
        Pair pairCreate = Pair.create(byteBufferAllocate2, Long.valueOf(j5));
        ByteBuffer byteBuffer2 = (ByteBuffer) pairCreate.first;
        long jLongValue2 = ((Long) pairCreate.second).longValue();
        if (byteBuffer2.order() != byteOrder) {
            cw1.h("ByteBuffer byte order must be little endian");
            return null;
        }
        int iCapacity = byteBuffer2.capacity() - 24;
        if (iCapacity < 8) {
            cw1.h(yw1.l("end < start: ", iCapacity, " < 8"));
            return null;
        }
        int iCapacity2 = byteBuffer2.capacity();
        if (iCapacity > byteBuffer2.capacity()) {
            cw1.h(yw1.j(iCapacity, iCapacity2, "end > capacity: ", " > "));
            return null;
        }
        int iLimit = byteBuffer2.limit();
        int iPosition = byteBuffer2.position();
        try {
            byteBuffer2.position(0);
            byteBuffer2.limit(iCapacity);
            byteBuffer2.position(8);
            ByteBuffer byteBufferSlice = byteBuffer2.slice();
            byteBufferSlice.order(byteBuffer2.order());
            byteBuffer2.position(0);
            byteBuffer2.limit(iLimit);
            byteBuffer2.position(iPosition);
            int i4 = 0;
            while (byteBufferSlice.hasRemaining()) {
                i4++;
                if (byteBufferSlice.remaining() < i2) {
                    throw new je2(e(i4, "Insufficient data to read size of APK Signing Block entry #"));
                }
                long j7 = byteBufferSlice.getLong();
                if (j7 < 4 || j7 > 2147483647L) {
                    throw new je2("APK Signing Block entry #" + i4 + " size out of range: " + j7);
                }
                int i5 = (int) j7;
                int iPosition2 = byteBufferSlice.position() + i5;
                if (i5 > byteBufferSlice.remaining()) {
                    throw new je2("APK Signing Block entry #" + i4 + " size out of range: " + i5 + ", available: " + byteBufferSlice.remaining());
                }
                if (byteBufferSlice.getInt() == 1896449818) {
                    ByteBuffer byteBufferG = g(byteBufferSlice, i5 - 4);
                    FileChannel channel = randomAccessFile.getChannel();
                    HashMap map = new HashMap();
                    ArrayList arrayList = new ArrayList();
                    try {
                        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
                        try {
                            ByteBuffer byteBufferF = f(byteBufferG);
                            int i6 = 0;
                            while (byteBufferF.hasRemaining()) {
                                i6++;
                                try {
                                    arrayList.add(j(f(byteBufferF), map, certificateFactory));
                                } catch (IOException | SecurityException | BufferUnderflowException e2) {
                                    throw new SecurityException(yw1.l("Failed to parse/verify signer #", i6, " block"), e2);
                                }
                            }
                            if (i6 < 1) {
                                throw new SecurityException("No signers found");
                            }
                            if (map.isEmpty()) {
                                throw new SecurityException("No content digests found");
                            }
                            if (map.isEmpty()) {
                                throw new SecurityException("No digests provided");
                            }
                            sk skVar = new sk(channel, 0L, jLongValue2);
                            sk skVar2 = new sk(channel, j3, jLongValue - j3);
                            ByteBuffer byteBufferDuplicate = byteBuffer.duplicate();
                            ByteOrder byteOrder2 = ByteOrder.LITTLE_ENDIAN;
                            byteBufferDuplicate.order(byteOrder2);
                            if (byteBufferDuplicate.order() != byteOrder2) {
                                cw1.h("ByteBuffer byte order must be little endian");
                                return null;
                            }
                            int iPosition3 = byteBufferDuplicate.position() + 16;
                            if (jLongValue2 < 0 || jLongValue2 > 4294967295L) {
                                throw new IllegalArgumentException("uint32 value of out range: " + jLongValue2);
                            }
                            byteBufferDuplicate.putInt(byteBufferDuplicate.position() + iPosition3, (int) jLongValue2);
                            sa saVar = new sa(byteBufferDuplicate);
                            int size = map.size();
                            int[] iArr = new int[size];
                            Iterator it = map.keySet().iterator();
                            int i7 = 0;
                            while (it.hasNext()) {
                                iArr[i7] = ((Integer) it.next()).intValue();
                                i7++;
                            }
                            try {
                                byte[][] bArrK = k(iArr, new gc2[]{skVar, skVar2, saVar});
                                for (int i8 = 0; i8 < size; i8++) {
                                    int i9 = iArr[i8];
                                    if (!MessageDigest.isEqual((byte[]) map.get(Integer.valueOf(i9)), bArrK[i8])) {
                                        throw new SecurityException(d(i9).concat(" digest of contents did not verify"));
                                    }
                                }
                                return (X509Certificate[][]) arrayList.toArray(new X509Certificate[arrayList.size()][]);
                            } catch (DigestException e3) {
                                throw new SecurityException("Failed to compute digest(s) of contents", e3);
                            }
                        } catch (IOException e4) {
                            throw new SecurityException("Failed to read list of signers", e4);
                        }
                    } catch (CertificateException e5) {
                        cw1.p("Failed to obtain X.509 CertificateFactory", e5);
                        return null;
                    }
                }
                byteBufferSlice.position(iPosition2);
                i2 = 8;
            }
            throw new je2("No APK Signature Scheme v2 block in APK Signing Block");
        } catch (Throwable th) {
            byteBuffer2.position(0);
            byteBuffer2.limit(iLimit);
            byteBuffer2.position(iPosition);
            throw th;
        }
    }

    public static X509Certificate[][] m(String str) {
        RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
        try {
            X509Certificate[][] x509CertificateArrL = l(randomAccessFile);
            randomAccessFile.close();
            return x509CertificateArrL;
        } finally {
            try {
                randomAccessFile.close();
            } catch (IOException unused) {
            }
        }
    }

    public static int n(int i2) {
        if (i2 == 513) {
            return 1;
        }
        if (i2 == 514) {
            return 2;
        }
        if (i2 == 769) {
            return 1;
        }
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

    public static byte[] o(ByteBuffer byteBuffer) throws IOException {
        int i2 = byteBuffer.getInt();
        if (i2 < 0) {
            cw1.x("Negative length");
            return null;
        }
        if (i2 <= byteBuffer.remaining()) {
            byte[] bArr = new byte[i2];
            byteBuffer.get(bArr);
            return bArr;
        }
        throw new IOException("Underflow while reading length-prefixed value. Length: " + i2 + ", available: " + byteBuffer.remaining());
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
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + str + '\"');
                    }
                    bundle.putSerializable(str, (Serializable) obj);
                }
            } else if (obj instanceof Serializable) {
                bundle.putSerializable(str, (Serializable) obj);
            } else if (obj instanceof IBinder) {
                bundle.putBinder(str, (IBinder) obj);
            } else if (obj instanceof Size) {
                bundle.putSize(str, (Size) obj);
            } else {
                if (!(obj instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + obj.getClass().getCanonicalName() + " for key \"" + str + '\"');
                }
                bundle.putSizeF(str, (SizeF) obj);
            }
        }
        return bundle;
    }

    public static void q(Context context, AttributeSet attributeSet, int i2, int i3) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s31.v, i2, i3);
        boolean z = typedArrayObtainStyledAttributes.getBoolean(1, false);
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            TypedValue typedValue = new TypedValue();
            if (!context.getTheme().resolveAttribute(R.attr.isMaterialTheme, typedValue, true) || (typedValue.type == 18 && typedValue.data == 0)) {
                s(context, j, "Theme.MaterialComponents");
            }
        }
        s(context, i, "Theme.AppCompat");
    }

    public static void r(Context context, AttributeSet attributeSet, int[] iArr, int i2, int i3, int... iArr2) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, s31.v, i2, i3);
        boolean z = false;
        if (!typedArrayObtainStyledAttributes.getBoolean(2, false)) {
            typedArrayObtainStyledAttributes.recycle();
            return;
        }
        if (iArr2.length != 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
            int length = iArr2.length;
            int i4 = 0;
            while (true) {
                if (i4 >= length) {
                    typedArrayObtainStyledAttributes2.recycle();
                    z = true;
                    break;
                } else {
                    if (typedArrayObtainStyledAttributes2.getResourceId(iArr2[i4], -1) == -1) {
                        typedArrayObtainStyledAttributes2.recycle();
                        break;
                    }
                    i4++;
                }
            }
        } else if (typedArrayObtainStyledAttributes.getResourceId(0, -1) != -1) {
            z = true;
            break;
        }
        typedArrayObtainStyledAttributes.recycle();
        if (z) {
            return;
        }
        cw1.h("This component requires that you specify a valid TextAppearance attribute. Update your app theme to inherit from Theme.MaterialComponents (or a descendant).");
    }

    public static void s(Context context, int[] iArr, String str) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(iArr);
        for (int i2 = 0; i2 < iArr.length; i2++) {
            if (!typedArrayObtainStyledAttributes.hasValue(i2)) {
                typedArrayObtainStyledAttributes.recycle();
                cw1.h(yw1.n("The style on this component requires your app theme to be ", str, " (or a descendant)."));
                return;
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public static boolean t(zb1 zb1Var, int i2) {
        boolean z = false;
        if (i2 == 0 && zb1Var.i) {
            zb1Var.i = false;
            z = true;
        }
        float fMax = Math.max(2.0f, Math.min(20.0f, zb1Var.g));
        if (fMax != zb1Var.g) {
            zb1Var.g = fMax;
            z = true;
        }
        float f2 = eu.f(i2, zb1Var.e);
        if (f2 != zb1Var.e) {
            zb1Var.e = f2;
            z = true;
        }
        float f3 = eu.f(i2, zb1Var.f);
        if (f3 == zb1Var.f) {
            return z;
        }
        zb1Var.f = f3;
        return true;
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
        Integer numValueOf;
        TypedValue typedValueH = iw1.H(context.getTheme(), i2);
        if (typedValueH != null) {
            int i4 = typedValueH.resourceId;
            numValueOf = Integer.valueOf(i4 != 0 ? context.getColor(i4) : typedValueH.data);
        } else {
            numValueOf = null;
        }
        return numValueOf != null ? numValueOf.intValue() : i3;
    }

    public static int x(View view, int i2) {
        Context context = view.getContext();
        Context context2 = view.getContext();
        String canonicalName = view.getClass().getCanonicalName();
        TypedValue typedValueH = iw1.H(context2.getTheme(), i2);
        if (typedValueH == null) {
            throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", canonicalName, context2.getResources().getResourceName(i2)));
        }
        int i3 = typedValueH.resourceId;
        return i3 != 0 ? context.getColor(i3) : typedValueH.data;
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
