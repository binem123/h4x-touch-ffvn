package defpackage;

import ads_mobile_sdk.ht0;
import ads_mobile_sdk.it0;
import ads_mobile_sdk.l2;
import ads_mobile_sdk.q21;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.BitmapFactory;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.util.DisplayMetrics;
import android.view.View;
import android.widget.FrameLayout;
import com.nebula.hnx.adb.activation.AdbKeyKt;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class b5 implements ut0 {
    public static final sz a = new sz(new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    public static final uz b = new uz(new id(15, new long[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}, new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0}), new long[]{1, 0, 0, 0, 0, 0, 0, 0, 0, 0});
    public static final byte[] c = {-19, -45, -11, 92, 26, 99, 18, 88, -42, -100, -9, -94, -34, -7, -34, 20, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 16};
    public static final byte[] d = {48, 49, 53, 0};
    public static final byte[] e = {48, 49, 48, 0};
    public static final byte[] f = {48, 48, 57, 0};
    public static final byte[] g = {48, 48, 53, 0};
    public static final byte[] h = {48, 48, 49, 0};
    public static final byte[] i = {48, 48, 49, 0};
    public static final byte[] j = {48, 48, 50, 0};
    public static final jw1 k = new jw1(6);
    public static final jw1 l = new jw1(27);
    public static final e32 m = new e32(10);

    public static void A(id idVar, uz uzVar) {
        long[] jArr = new long[10];
        id idVar2 = uzVar.a;
        th0.Q((long[]) idVar2.b, (long[]) idVar.b);
        long[] jArr2 = (long[]) idVar2.d;
        long[] jArr3 = (long[]) idVar.c;
        th0.Q(jArr2, jArr3);
        long[] jArr4 = uzVar.b;
        th0.Q(jArr4, (long[]) idVar.d);
        th0.T(jArr4, jArr4, jArr4);
        long[] jArr5 = (long[]) idVar2.c;
        th0.T(jArr5, (long[]) idVar.b, jArr3);
        th0.Q(jArr, jArr5);
        long[] jArr6 = (long[]) idVar2.b;
        th0.T(jArr5, jArr2, jArr6);
        th0.R(jArr2, jArr2, jArr6);
        th0.R(jArr6, jArr, jArr5);
        th0.R(jArr4, jArr4, jArr2);
    }

    public static final long B(long j2) {
        long j3 = (j2 << 1) + 1;
        int i2 = qy.d;
        int i3 = ry.a;
        return j3;
    }

    public static final long C(long j2) {
        return (-4611686018426L > j2 || j2 >= 4611686018427L) ? B(x(j2)) : D(j2 * 1000000);
    }

    public static final long D(long j2) {
        long j3 = j2 << 1;
        int i2 = qy.d;
        int i3 = ry.a;
        return j3;
    }

    public static int E(int i2, int i3) {
        int i4 = (~(i2 ^ i3)) & 255;
        int i5 = i4 & (i4 << 4);
        int i6 = i5 & (i5 << 2);
        return ((i6 & (i6 << 1)) >> 7) & 1;
    }

    public static byte[] F(byte[] bArr) {
        MessageDigest messageDigest = (MessageDigest) v71.j.x("SHA-512");
        messageDigest.update(bArr, 0, 32);
        byte[] bArrDigest = messageDigest.digest();
        bArrDigest[0] = (byte) (bArrDigest[0] & 248);
        byte b2 = (byte) (bArrDigest[31] & 127);
        bArrDigest[31] = b2;
        bArrDigest[31] = (byte) (b2 | 64);
        return bArrDigest;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final Class G(gm gmVar) {
        Class cls = gmVar.a;
        if (cls.isPrimitive()) {
            String name = cls.getName();
            switch (name.hashCode()) {
                case -1325958191:
                    if (name.equals("double")) {
                        return Double.class;
                    }
                    break;
                case 104431:
                    if (name.equals("int")) {
                        return Integer.class;
                    }
                    break;
                case 3039496:
                    if (name.equals("byte")) {
                        return Byte.class;
                    }
                    break;
                case 3052374:
                    if (name.equals("char")) {
                        return Character.class;
                    }
                    break;
                case 3327612:
                    if (name.equals("long")) {
                        return Long.class;
                    }
                    break;
                case 3625364:
                    if (name.equals("void")) {
                        return Void.class;
                    }
                    break;
                case 64711720:
                    if (name.equals("boolean")) {
                        return Boolean.class;
                    }
                    break;
                case 97526364:
                    if (name.equals("float")) {
                        return Float.class;
                    }
                    break;
                case 109413500:
                    if (name.equals("short")) {
                        return Short.class;
                    }
                    break;
            }
        }
        return cls;
    }

    public static final int H(ae aeVar, Object obj, int i2) {
        int i3 = aeVar.c;
        if (i3 == 0) {
            return -1;
        }
        try {
            int iF = ti2.f(i3, i2, aeVar.a);
            if (iF < 0 || th0.g(obj, aeVar.b[iF])) {
                return iF;
            }
            int i4 = iF + 1;
            while (i4 < i3 && aeVar.a[i4] == i2) {
                if (th0.g(obj, aeVar.b[i4])) {
                    return i4;
                }
                i4++;
            }
            for (int i5 = iF - 1; i5 >= 0 && aeVar.a[i5] == i2; i5--) {
                if (th0.g(obj, aeVar.b[i5])) {
                    return i5;
                }
            }
            return ~i4;
        } catch (IndexOutOfBoundsException unused) {
            throw new ConcurrentModificationException();
        }
    }

    public static boolean I(long[] jArr) {
        long[] jArr2 = new long[jArr.length + 1];
        System.arraycopy(jArr, 0, jArr2, 0, jArr.length);
        th0.J(jArr2);
        byte[] bArrL = th0.l(jArr2);
        for (int i2 = 0; i2 < 32; i2++) {
            if (bArrL[i2] != 0) {
                return true;
            }
        }
        return false;
    }

    public static boolean J(byte b2) {
        return b2 > -65;
    }

    public static long K(int i2, byte[] bArr) {
        return (((long) (bArr[i2 + 2] & 255)) << 16) | (((long) bArr[i2]) & 255) | (((long) (bArr[i2 + 1] & 255)) << 8);
    }

    public static long L(int i2, byte[] bArr) {
        return (((long) (bArr[i2 + 3] & 255)) << 24) | K(i2, bArr);
    }

    public static id O(byte[] bArr) {
        int i2;
        byte[] bArr2 = new byte[64];
        int i3 = 0;
        while (true) {
            if (i3 >= 32) {
                break;
            }
            int i4 = i3 * 2;
            bArr2[i4] = (byte) (bArr[i3] & 15);
            bArr2[i4 + 1] = (byte) (((bArr[i3] & 255) >> 4) & 15);
            i3++;
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < 63) {
            byte b2 = (byte) (bArr2[i5] + i6);
            bArr2[i5] = b2;
            int i7 = (b2 + 8) >> 4;
            bArr2[i5] = (byte) (b2 - (i7 << 4));
            i5++;
            i6 = i7;
        }
        bArr2[63] = (byte) (bArr2[63] + i6);
        uz uzVar = new uz(0);
        uz uzVar2 = new uz(1);
        for (i2 = 1; i2 < 64; i2 += 2) {
            sz szVar = new sz();
            P(szVar, i2 / 2, bArr2[i2]);
            uz.a(uzVar2, uzVar);
            o(uzVar, uzVar2, szVar);
        }
        id idVar = new id();
        id.w(idVar, uzVar);
        A(idVar, uzVar);
        id.w(idVar, uzVar);
        A(idVar, uzVar);
        id.w(idVar, uzVar);
        A(idVar, uzVar);
        id.w(idVar, uzVar);
        A(idVar, uzVar);
        for (int i8 = 0; i8 < 64; i8 += 2) {
            sz szVar2 = new sz();
            P(szVar2, i8 / 2, bArr2[i8]);
            uz.a(uzVar2, uzVar);
            o(uzVar, uzVar2, szVar2);
        }
        id idVar2 = new id(uzVar);
        long[] jArr = new long[10];
        th0.Q(jArr, (long[]) idVar2.b);
        long[] jArr2 = new long[10];
        th0.Q(jArr2, (long[]) idVar2.c);
        long[] jArr3 = new long[10];
        th0.Q(jArr3, (long[]) idVar2.d);
        long[] jArr4 = new long[10];
        th0.Q(jArr4, jArr3);
        long[] jArr5 = new long[10];
        th0.R(jArr5, jArr2, jArr);
        th0.w(jArr5, jArr5, jArr3);
        long[] jArr6 = new long[10];
        th0.w(jArr6, jArr, jArr2);
        th0.w(jArr6, jArr6, vz.a);
        th0.T(jArr6, jArr6, jArr4);
        th0.I(jArr6, jArr6);
        if (MessageDigest.isEqual(th0.l(jArr5), th0.l(jArr6))) {
            return idVar2;
        }
        cw1.t("arithmetic error in scalar multiplication");
        return null;
    }

    public static void P(sz szVar, int i2, byte b2) {
        int i3 = (b2 & 255) >> 7;
        int i4 = b2 - (((-i3) & b2) << 1);
        sz[][] szVarArr = vz.d;
        szVar.a(szVarArr[i2][0], E(i4, 1));
        szVar.a(szVarArr[i2][1], E(i4, 2));
        szVar.a(szVarArr[i2][2], E(i4, 3));
        szVar.a(szVarArr[i2][3], E(i4, 4));
        szVar.a(szVarArr[i2][4], E(i4, 5));
        szVar.a(szVarArr[i2][5], E(i4, 6));
        szVar.a(szVarArr[i2][6], E(i4, 7));
        szVar.a(szVarArr[i2][7], E(i4, 8));
        long[] jArr = szVar.b;
        long[] jArrCopyOf = Arrays.copyOf(jArr, 10);
        long[] jArr2 = szVar.a;
        long[] jArrCopyOf2 = Arrays.copyOf(jArr2, 10);
        long[] jArr3 = szVar.c;
        long[] jArrCopyOf3 = Arrays.copyOf(jArr3, 10);
        for (int i5 = 0; i5 < jArrCopyOf3.length; i5++) {
            jArrCopyOf3[i5] = -jArrCopyOf3[i5];
        }
        s42.k(jArr2, jArrCopyOf, i3);
        s42.k(jArr, jArrCopyOf2, i3);
        s42.k(jArr3, jArrCopyOf3, i3);
    }

    public static byte[] Q(byte[] bArr) {
        int i2;
        byte[] bArr2 = new byte[AdbKeyKt.ANDROID_PUBKEY_MODULUS_SIZE];
        for (int i3 = 0; i3 < 256; i3++) {
            bArr2[i3] = (byte) (1 & ((bArr[i3 >> 3] & 255) >> (i3 & 7)));
        }
        for (int i4 = 0; i4 < 256; i4++) {
            if (bArr2[i4] != 0) {
                for (int i5 = 1; i5 <= 6 && (i2 = i4 + i5) < 256; i5++) {
                    byte b2 = bArr2[i2];
                    if (b2 != 0) {
                        byte b3 = bArr2[i4];
                        if ((b2 << i5) + b3 > 15) {
                            if (b3 - (b2 << i5) < -15) {
                                break;
                            }
                            bArr2[i4] = (byte) (b3 - (b2 << i5));
                            while (i2 < 256) {
                                if (bArr2[i2] == 0) {
                                    bArr2[i2] = 1;
                                    break;
                                }
                                bArr2[i2] = 0;
                                i2++;
                            }
                        } else {
                            bArr2[i4] = (byte) (b3 + (b2 << i5));
                            bArr2[i2] = 0;
                        }
                    }
                }
            }
        }
        return bArr2;
    }

    public static u R(q qVar, String str) {
        if (str.length() != 0 && str.charAt(0) == '#') {
            try {
                int length = (str.length() - 1) / 2;
                byte[] bArr = new byte[length];
                for (int i2 = 0; i2 != length; i2++) {
                    int i3 = i2 * 2;
                    char cCharAt = str.charAt(i3 + 1);
                    bArr[i2] = (byte) (iw1.n(str.charAt(i3 + 2)) | (iw1.n(cCharAt) << 4));
                }
                return u.r(bArr);
            } catch (IOException unused) {
                throw new t("can't recode value for oid ".concat(qVar.x()), 0);
            }
        }
        if (str.length() != 0 && str.charAt(0) == '\\') {
            str = str.substring(1);
        }
        q qVar2 = vf.x;
        if (qVar.q(vf.v) || qVar.q(vf.w)) {
            return new at(str);
        }
        if (qVar.q(vf.t)) {
            return new j(str);
        }
        q qVar3 = vf.p;
        if (qVar.q(qVar3) || qVar.q(vf.r) || qVar.q(vf.s) || qVar.q(vf.u) || qVar.q(qVar2)) {
            if ((!qVar.q(qVar3) && !qVar.q(qVar2)) || str.length() == 2) {
                return new ft(str);
            }
            StringBuilder sb = new StringBuilder("country code attribute ");
            sb.append(qVar.x());
            sb.append(" must be exactly 2 characters per ISO 3166-1 / X.520, got ");
            sb.append(str.length());
            sb.append(": '");
            cw1.h(i82.t(sb, str, "'"));
            return null;
        }
        if (qVar.q(vf.q) && str.length() > 64) {
            throw new IllegalArgumentException("commonName length " + str.length() + " exceeds RFC 5280 ub-common-name (64): '" + str + "'");
        }
        int i4 = ih1.a;
        char[] charArray = str.toCharArray();
        int length2 = charArray.length;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            ih1.e(charArray, length2, byteArrayOutputStream);
            return new lt(byteArrayOutputStream.toByteArray());
        } catch (IOException e2) {
            throw t12.B("cannot encode string to byte array!", e2);
        }
    }

    public static void S(uz uzVar, uz uzVar2, sz szVar) {
        long[] jArr = new long[10];
        id idVar = uzVar.a;
        long[] jArr2 = (long[]) idVar.b;
        id idVar2 = uzVar2.a;
        th0.T(jArr2, (long[]) idVar2.c, (long[]) idVar2.b);
        long[] jArr3 = (long[]) idVar.c;
        th0.R(jArr3, (long[]) idVar2.c, (long[]) idVar2.b);
        th0.w(jArr3, jArr3, szVar.a);
        long[] jArr4 = (long[]) idVar.d;
        long[] jArr5 = (long[]) idVar.b;
        th0.w(jArr4, jArr5, szVar.b);
        long[] jArr6 = uzVar.b;
        th0.w(jArr6, uzVar2.b, szVar.c);
        szVar.b(jArr5, (long[]) idVar2.d);
        th0.T(jArr, jArr5, jArr5);
        th0.R(jArr5, jArr4, jArr3);
        th0.T(jArr3, jArr4, jArr3);
        th0.R(jArr4, jArr, jArr6);
        th0.T(jArr6, jArr, jArr6);
    }

    public static final long T(int i2, sy syVar) {
        if (syVar.compareTo(sy.SECONDS) > 0) {
            return U(i2, syVar);
        }
        return D(TimeUnit.NANOSECONDS.convert(i2, syVar.a));
    }

    public static final long U(long j2, sy syVar) {
        TimeUnit timeUnit = syVar.a;
        TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
        long jConvert = timeUnit.convert(4611686018426999999L, timeUnit2);
        return ((-jConvert) > j2 || j2 > jConvert) ? B(x(TimeUnit.MILLISECONDS.convert(j2, timeUnit))) : D(timeUnit2.convert(j2, timeUnit));
    }

    public static mh0 V(int i2, int i3) {
        if (i3 > Integer.MIN_VALUE) {
            return new mh0(i2, i3 - 1, 1);
        }
        mh0 mh0Var = mh0.d;
        return mh0.d;
    }

    public static Intent W(String str, String str2, Map map) {
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").authority("play.google.com").path("store/apps/details").appendQueryParameter("id", str).appendQueryParameter("referrer", str2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                if (!str3.equals("id") && !str3.equals("referrer")) {
                    builderAppendQueryParameter.appendQueryParameter(str3, (String) entry.getValue());
                }
            }
        }
        Intent intent = new Intent("android.intent.action.VIEW", builderAppendQueryParameter.build());
        intent.setPackage("com.android.vending");
        return intent;
    }

    public static void X(int i2) {
        boolean z = true;
        if (i2 != 100 && i2 != 102 && i2 != 104) {
            if (i2 == 105) {
                i2 = 105;
            } else {
                z = false;
            }
        }
        Object[] objArr = {Integer.valueOf(i2)};
        if (!z) {
            throw new IllegalArgumentException(String.format("priority %d must be a Priority.PRIORITY_* constant", objArr));
        }
    }

    public static Intent Y(String str, String str2, String str3, Map map) {
        String str4;
        Intent intent = new Intent("android.intent.action.VIEW", a0(str, str2, map));
        intent.setPackage("com.android.vending");
        intent.putExtra("overlay", true);
        intent.putExtra("callerId", str3);
        if (map != null && (str4 = (String) map.get("catalog_token")) != null) {
            intent.putExtra("catalog_token", str4);
        }
        intent.putExtra("hsdp_caller_source", "hpoa");
        return intent;
    }

    public static String Z(int i2) {
        if (i2 == 100) {
            return "HIGH_ACCURACY";
        }
        if (i2 == 102) {
            return "BALANCED_POWER_ACCURACY";
        }
        if (i2 == 104) {
            return "LOW_POWER";
        }
        if (i2 == 105) {
            return "PASSIVE";
        }
        cw1.a();
        return null;
    }

    public static Uri a0(String str, String str2, Map map) {
        Uri.Builder builderAppendQueryParameter = new Uri.Builder().scheme("https").authority("play.google.com").path("d").appendQueryParameter("id", str).appendQueryParameter("referrer", str2);
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str3 = (String) entry.getKey();
                if (!str3.equals("id") && !str3.equals("referrer")) {
                    builderAppendQueryParameter.appendQueryParameter(str3, (String) entry.getValue());
                }
            }
        }
        return builderAppendQueryParameter.build();
    }

    public static int e(int i2, int i3, sd sdVar, byte[] bArr) throws v12 {
        int iS = s(bArr, i2, sdVar);
        int i4 = sdVar.a;
        if (i4 < 0) {
            throw new v12("CodedInputStream encountered an embedded string or message which claimed to have negative size.");
        }
        if (i4 <= i3 - iS) {
            return iS;
        }
        throw new v12("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
    }

    public static int f(int i2, byte[] bArr) {
        return ((bArr[i2 + 3] & 255) << 24) | (bArr[i2] & 255) | ((bArr[i2 + 1] & 255) << 8) | ((bArr[i2 + 2] & 255) << 16);
    }

    public static int g(int i2, byte[] bArr, int i3, int i4, l12 l12Var, sd sdVar) throws v12 {
        Object t82Var;
        if ((i2 >>> 3) == 0) {
            throw new v12("Protocol message contained an invalid tag (zero).");
        }
        int i5 = i2 & 7;
        if (i5 == 0) {
            int iW = w(bArr, i3, sdVar);
            l12Var.c(i2, Long.valueOf(sdVar.b));
            return iW;
        }
        if (i5 == 1) {
            l12Var.c(i2, Long.valueOf(t(i3, bArr)));
            return i3 + 8;
        }
        int i6 = 0;
        if (i5 == 2) {
            int iE = e(i3, bArr.length, sdVar, bArr);
            int i7 = sdVar.a;
            if (i7 == 0) {
                l12Var.c(i2, b82.b);
            } else {
                t82 t82Var2 = b82.b;
                try {
                    if (i7 == 0) {
                        t82Var = b82.b;
                    } else {
                        b82.c(iE, iE + i7, bArr.length);
                        t82Var = new t82(b82.c.a(bArr, iE, i7));
                    }
                    l12Var.c(i2, t82Var);
                } catch (v12 e2) {
                    cw1.j("Expected no InvalidProtocolBufferException as data UTF8 validity is not checked.", e2);
                    return 0;
                }
            }
            return iE + i7;
        }
        if (i5 != 3) {
            if (i5 != 5) {
                throw new v12("Protocol message contained an invalid tag (zero).");
            }
            l12Var.c(i2, Integer.valueOf(f(i3, bArr)));
            return i3 + 4;
        }
        l12 l12Var2 = new l12(0, new int[8], new Object[8], true);
        int i8 = (i2 & (-8)) | 4;
        int i9 = sdVar.d + 1;
        sdVar.d = i9;
        if (i9 >= 100) {
            throw new g02(1);
        }
        while (i3 < i4) {
            int iS = s(bArr, i3, sdVar);
            int i10 = sdVar.a;
            if (i10 == i8) {
                i6 = i10;
                i3 = iS;
                break;
            }
            i3 = g(i10, bArr, iS, i4, l12Var2, sdVar);
            i6 = i10;
        }
        sdVar.d--;
        if (i3 > i4 || i6 != i8) {
            throw new v12("Failed to parse the message.");
        }
        l12Var.c(i2, l12Var2);
        return i3;
    }

    public static int h(Object obj, aa2 aa2Var, byte[] bArr, int i2, int i3, int i4, sd sdVar) throws g02 {
        x22 x22Var = (x22) aa2Var;
        int i5 = sdVar.d + 1;
        sdVar.d = i5;
        if (i5 >= 100) {
            throw new g02(1);
        }
        int iH = x22Var.h(obj, bArr, i2, i3, i4, sdVar);
        sdVar.d--;
        sdVar.c = obj;
        return iH;
    }

    public static int i(Object obj, aa2 aa2Var, byte[] bArr, int i2, int i3, sd sdVar) throws v12 {
        int iE = e(i2, i3, sdVar, bArr);
        int i4 = sdVar.a;
        int i5 = sdVar.d + 1;
        sdVar.d = i5;
        if (i5 >= 100) {
            throw new g02(1);
        }
        int i6 = i4 + iE;
        aa2Var.e(obj, bArr, iE, i6, sdVar);
        sdVar.d--;
        sdVar.c = obj;
        return i6;
    }

    public static final wj0 j(l2 l2Var) {
        wj0 wj0Var = new wj0();
        wj0Var.r("id", l2Var.G);
        wj0Var.r("adapter_response_info_key", l2Var.d);
        wj0Var.r("ad_network_class_name", l2Var.f);
        wj0Var.r("ad_source_name", l2Var.h);
        wj0Var.r("ad_source_id", l2Var.i);
        wj0Var.r("ad_source_instance_name", l2Var.j);
        wj0Var.r("ad_source_instance_id", l2Var.k);
        wj0Var.r("backend_query_id", l2Var.f0);
        wj0Var.o("data", l2Var.c.b());
        return wj0Var;
    }

    public static final q21 k(List list, l2 l2Var) {
        int i2 = l2Var.w;
        ArrayList arrayList = new ArrayList(mn.l0(list));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(Integer.valueOf(((it0) it.next()).a.w));
        }
        if (arrayList.equals(kn.B0(V(0, i2)))) {
            return null;
        }
        return new q21("Failed line items " + arrayList + " aren't the ones above winner " + i2, 1);
    }

    public static String l(View view) {
        if (!view.isAttachedToWindow()) {
            return "notAttached";
        }
        int visibility = view.getVisibility();
        if (visibility == 8) {
            return "viewGone";
        }
        if (visibility == 4) {
            return "viewInvisible";
        }
        if (visibility != 0) {
            return "viewNotVisible";
        }
        if (view.getAlpha() == 0.0f) {
            return "viewAlphaZero";
        }
        return null;
    }

    public static final void m(wj0 wj0Var, List list, List list2, ArrayList arrayList) {
        mj0 mj0Var = new mj0();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            it0 it0Var = (it0) it.next();
            wj0 wj0VarJ = j(it0Var.a);
            ht0 ht0Var = it0Var.b;
            mt0 mt0Var = ht0Var.b;
            wj0 wj0Var2 = new wj0();
            wj0Var2.q("latency_ms", Long.valueOf(qy.e(ht0Var.a)));
            wj0Var2.q("error_code", mt0Var.O());
            wj0Var2.r("error_message", mt0Var.Q());
            wj0Var2.r("error_domain", mt0Var.P());
            wj0VarJ.o("persistent_cache_failed_result", wj0Var2);
            mj0Var.o(wj0VarJ);
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            mj0Var.o((rj0) it2.next());
        }
        int size = arrayList.size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            wj0 wj0VarJ2 = j((l2) obj);
            wj0VarJ2.p("persistent_cache_not_invoked", Boolean.TRUE);
            mj0Var.o(wj0VarJ2);
        }
        wj0Var.o("ad_configs", mj0Var);
    }

    public static void n(Context context, FrameLayout frameLayout, String str) {
        DisplayMetrics displayMetrics;
        frameLayout.setClickable(false);
        frameLayout.setFocusable(false);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null) {
            context = applicationContext;
        }
        Resources resources = context.getResources();
        if (resources == null || (displayMetrics = resources.getDisplayMetrics()) == null) {
            return;
        }
        try {
            byte[] bArrDecode = Base64.decode(str, 0);
            bArrDecode.getClass();
            BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, BitmapFactory.decodeByteArray(bArrDecode, 0, bArrDecode.length));
            bitmapDrawable.setTargetDensity(displayMetrics.densityDpi);
            Shader.TileMode tileMode = Shader.TileMode.REPEAT;
            bitmapDrawable.setTileModeXY(tileMode, tileMode);
            frameLayout.setBackground(bitmapDrawable);
        } catch (IllegalArgumentException unused) {
        }
    }

    public static void o(uz uzVar, uz uzVar2, sz szVar) {
        long[] jArr = new long[10];
        id idVar = uzVar.a;
        long[] jArr2 = (long[]) idVar.b;
        id idVar2 = uzVar2.a;
        th0.T(jArr2, (long[]) idVar2.c, (long[]) idVar2.b);
        long[] jArr3 = (long[]) idVar.c;
        th0.R(jArr3, (long[]) idVar2.c, (long[]) idVar2.b);
        th0.w(jArr3, jArr3, szVar.b);
        long[] jArr4 = (long[]) idVar.d;
        long[] jArr5 = (long[]) idVar.b;
        th0.w(jArr4, jArr5, szVar.a);
        long[] jArr6 = uzVar.b;
        th0.w(jArr6, uzVar2.b, szVar.c);
        szVar.b(jArr5, (long[]) idVar2.d);
        th0.T(jArr, jArr5, jArr5);
        th0.R(jArr5, jArr4, jArr3);
        th0.T(jArr3, jArr4, jArr3);
        th0.T(jArr4, jArr, jArr6);
        th0.R(jArr6, jArr, jArr6);
    }

    public static void p(StringBuilder sb, Object obj, o90 o90Var) {
        if (o90Var != null) {
            sb.append((CharSequence) o90Var.invoke(obj));
            return;
        }
        if (obj == null ? true : obj instanceof CharSequence) {
            sb.append((CharSequence) obj);
        } else if (obj instanceof Character) {
            sb.append(((Character) obj).charValue());
        } else {
            sb.append((CharSequence) obj.toString());
        }
    }

    public static boolean q(ev1 ev1Var, ev1 ev1Var2) {
        v31[] v31VarArr = ev1Var.d;
        if (v31VarArr.length == ev1Var2.d.length) {
            v31[] v31VarArr2 = (v31[]) v31VarArr.clone();
            v31[] v31VarArr3 = (v31[]) ev1Var2.d.clone();
            ie ieVarL = v31VarArr2[0].l();
            ie ieVarL2 = v31VarArr3[0].l();
            boolean z = (ieVarL == null || ieVarL2 == null) ? false : !ieVarL.a.q(ieVarL2.a);
            for (int i2 = 0; i2 != v31VarArr2.length; i2++) {
                v31 v31Var = v31VarArr2[i2];
                if (z) {
                    for (int length = v31VarArr3.length - 1; length >= 0; length--) {
                        v31 v31Var2 = v31VarArr3[length];
                        if (v31Var2 != null && iw1.G(v31Var, v31Var2)) {
                            v31VarArr3[length] = null;
                        }
                    }
                } else {
                    for (int i3 = 0; i3 != v31VarArr3.length; i3++) {
                        v31 v31Var3 = v31VarArr3[i3];
                        if (v31Var3 != null && iw1.G(v31Var, v31Var3)) {
                            v31VarArr3[i3] = null;
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static int r(int i2, int i3, sd sdVar, byte[] bArr) {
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

    public static int s(byte[] bArr, int i2, sd sdVar) {
        int i3 = i2 + 1;
        byte b2 = bArr[i2];
        if (b2 < 0) {
            return r(b2, i3, sdVar, bArr);
        }
        sdVar.a = b2;
        return i3;
    }

    public static long t(int i2, byte[] bArr) {
        return ((((long) bArr[i2 + 7]) & 255) << 56) | (((long) bArr[i2]) & 255) | ((((long) bArr[i2 + 1]) & 255) << 8) | ((((long) bArr[i2 + 2]) & 255) << 16) | ((((long) bArr[i2 + 3]) & 255) << 24) | ((((long) bArr[i2 + 4]) & 255) << 32) | ((((long) bArr[i2 + 5]) & 255) << 40) | ((((long) bArr[i2 + 6]) & 255) << 48);
    }

    public static Bundle u(Bundle bundle, Bundle bundle2) {
        Bundle bundleDeepCopy = bundle != null ? bundle.deepCopy() : null;
        if (bundleDeepCopy == null) {
            bundleDeepCopy = new Bundle();
        }
        if (bundleDeepCopy.getBoolean("_newBundle")) {
            bundleDeepCopy = new Bundle(bundleDeepCopy);
        }
        bundleDeepCopy.putInt("gw", 1);
        bundleDeepCopy.putString("mad_hac", bundle2.getString("mad_hac"));
        if (!TextUtils.isEmpty(bundle2.getString("adJson"))) {
            bundleDeepCopy.putString("_ad", bundle2.getString("adJson"));
        }
        bundleDeepCopy.putBoolean("_noRefresh", true);
        return bundleDeepCopy;
    }

    public static int v(int i2, byte[] bArr, int i3, int i4, lw1 lw1Var, sd sdVar) {
        uf2 uf2Var = (uf2) lw1Var;
        int iS = s(bArr, i3, sdVar);
        uf2Var.e(sdVar.a);
        while (iS < i4) {
            int iR = iS + 1;
            byte b2 = bArr[iS];
            if (b2 >= 0) {
                sdVar.a = b2;
            } else {
                iR = r(b2, iR, sdVar, bArr);
            }
            if (i2 != sdVar.a) {
                break;
            }
            iS = iR + 1;
            byte b3 = bArr[iR];
            if (b3 >= 0) {
                sdVar.a = b3;
            } else {
                iS = r(b3, iS, sdVar, bArr);
            }
            uf2Var.e(sdVar.a);
        }
        return iS;
    }

    public static int w(byte[] bArr, int i2, sd sdVar) {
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

    public static long x(long j2) {
        if (j2 < -4611686018427387903L) {
            return -4611686018427387903L;
        }
        if (j2 > 4611686018427387903L) {
            return 4611686018427387903L;
        }
        return j2;
    }

    public static long y(long j2, jq0 jq0Var) {
        long j3 = jq0Var.b;
        long j4 = jq0Var.a;
        if (!jq0Var.isEmpty()) {
            if (j2 < Long.valueOf(j4).longValue()) {
                return Long.valueOf(j4).longValue();
            }
            return j2 > Long.valueOf(j3).longValue() ? Long.valueOf(j3).longValue() : j2;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: " + jq0Var + '.');
    }

    public static int z(Comparable comparable, Comparable comparable2) {
        if (comparable == comparable2) {
            return 0;
        }
        if (comparable == null) {
            return -1;
        }
        if (comparable2 == null) {
            return 1;
        }
        return comparable.compareTo(comparable2);
    }

    public abstract View M(int i2);

    public abstract boolean N();
}
