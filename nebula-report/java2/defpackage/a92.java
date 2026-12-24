package defpackage;

import ads_mobile_sdk.a21;
import ads_mobile_sdk.a31;
import ads_mobile_sdk.dz2;
import ads_mobile_sdk.f21;
import ads_mobile_sdk.gl2;
import ads_mobile_sdk.h2;
import ads_mobile_sdk.ht0;
import ads_mobile_sdk.jd3;
import ads_mobile_sdk.k2;
import ads_mobile_sdk.kd;
import ads_mobile_sdk.l2;
import ads_mobile_sdk.mj2;
import ads_mobile_sdk.n41;
import ads_mobile_sdk.ob3;
import ads_mobile_sdk.of1;
import ads_mobile_sdk.p24;
import ads_mobile_sdk.pd2;
import ads_mobile_sdk.pv1;
import ads_mobile_sdk.q;
import ads_mobile_sdk.qd2;
import ads_mobile_sdk.r62;
import ads_mobile_sdk.s2;
import ads_mobile_sdk.s24;
import ads_mobile_sdk.v62;
import ads_mobile_sdk.ve3;
import ads_mobile_sdk.w31;
import ads_mobile_sdk.xw3;
import ads_mobile_sdk.ys2;
import ads_mobile_sdk.z14;
import ads_mobile_sdk.ze2;
import android.R;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.telephony.TelephonyManager;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.nebula.hnx.activity.service.MainForegroundService;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.function.UnaryOperator;
import sun.misc.Unsafe;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public abstract class a92 {
    public static final gu1 d;
    public static final gu1 e;
    public static final gu1 f;
    public static final gu1 g;
    public static final gu1 h;
    public static final gu1 i;
    public static final gu1 j;
    public static final cd2 l;
    public static final ul a = new Object();
    public static final int[] b = {R.attr.theme, org.chromium.net.R.attr.theme};
    public static final int[] c = {org.chromium.net.R.attr.materialThemeOverlay};
    public static final jw1 k = new jw1(19);

    /* JADX WARN: Type inference failed for: r0v0, types: [ul, java.lang.Object] */
    static {
        int i2 = 1;
        int i3 = 2;
        d = new gu1(i2, i3, 0);
        int i4 = 3;
        int i5 = 4;
        e = new gu1(i4, i5, i2);
        int i6 = 5;
        f = new gu1(i5, i6, i3);
        int i7 = 6;
        int i8 = 7;
        g = new gu1(i7, i8, i4);
        int i9 = 8;
        h = new gu1(i8, i9, i5);
        int i10 = 9;
        i = new gu1(i9, i10, i6);
        j = new gu1(11, 12, i7);
        l = new cd2(i10);
    }

    public static int A(float f2) {
        if (!Float.isNaN(f2)) {
            return Math.round(f2);
        }
        cw1.h("Cannot round NaN value.");
        return 0;
    }

    public static long B(double d2) {
        if (!Double.isNaN(d2)) {
            return Math.round(d2);
        }
        cw1.h("Cannot round NaN value.");
        return 0L;
    }

    public static Context C(Context context, AttributeSet attributeSet, int i2, int i3) {
        return D(context, attributeSet, i2, i3, new int[0]);
    }

    public static Context D(Context context, AttributeSet attributeSet, int i2, int i3, int[] iArr) {
        boolean z;
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c, i2, i3);
        int[] iArr2 = {obtainStyledAttributes.getResourceId(0, 0)};
        obtainStyledAttributes.recycle();
        int i4 = iArr2[0];
        if ((context instanceof cq) && ((cq) context).a == i4) {
            z = true;
        } else {
            z = false;
        }
        if (i4 != 0 && !z) {
            cq cqVar = new cq(context, i4);
            int length = iArr.length;
            int[] iArr3 = new int[length];
            if (iArr.length > 0) {
                TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
                for (int i5 = 0; i5 < iArr.length; i5++) {
                    iArr3[i5] = obtainStyledAttributes2.getResourceId(i5, 0);
                }
                obtainStyledAttributes2.recycle();
            }
            for (int i6 = 0; i6 < length; i6++) {
                int i7 = iArr3[i6];
                if (i7 != 0) {
                    cqVar.getTheme().applyStyle(i7, true);
                }
            }
            TypedArray obtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, b);
            int resourceId = obtainStyledAttributes3.getResourceId(0, 0);
            int resourceId2 = obtainStyledAttributes3.getResourceId(1, 0);
            obtainStyledAttributes3.recycle();
            if (resourceId == 0) {
                resourceId = resourceId2;
            }
            if (resourceId != 0) {
                cqVar.getTheme().applyStyle(resourceId, true);
            }
            return cqVar;
        }
        return context;
    }

    public static String E(int i2) {
        switch (i2) {
            case 0:
                return "NOT_STARTED";
            case 1:
                return "STARTED";
            case 2:
                return "REDIRECT_RECEIVED";
            case 3:
                return "AWAITING_FOLLOW_REDIRECT";
            case 4:
                return "AWAITING_READ";
            case 5:
                return "READING";
            case 6:
                return "ERROR";
            case 7:
                return "COMPLETE";
            case 8:
                return "CANCELLED";
            default:
                cw1.h(yw1.k(i2, "Unknown state "));
                return null;
        }
    }

    public static final int a(Context context) {
        NetworkInfo activeNetworkInfo;
        context.getClass();
        if (j(context, "android.permission.ACCESS_NETWORK_STATE") && (activeNetworkInfo = ((ConnectivityManager) context.getSystemService(ConnectivityManager.class)).getActiveNetworkInfo()) != null) {
            return activeNetworkInfo.getDetailedState().ordinal();
        }
        return -1;
    }

    public static int b(Context context, int i2) {
        Resources resources = context.getApplicationContext().getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        if (i2 != resources.getConfiguration().orientation && i2 != 0) {
            return A(displayMetrics.widthPixels / displayMetrics.density);
        }
        return A(displayMetrics.heightPixels / displayMetrics.density);
    }

    public static final int c(Context context, NetworkCapabilities networkCapabilities) {
        context.getClass();
        if (!j(context, "android.permission.ACCESS_NETWORK_STATE") || networkCapabilities == null) {
            return -1;
        }
        if (networkCapabilities.hasTransport(3)) {
            return 9;
        }
        if (networkCapabilities.hasTransport(1)) {
            return 1;
        }
        if (!networkCapabilities.hasTransport(0)) {
            return -1;
        }
        return 0;
    }

    public static int d(String str) {
        if (str.equals("landscape")) {
            return 6;
        }
        if (str.equals("portrait")) {
            return 7;
        }
        return -1;
    }

    public static e5 f(Context context, int i2, int i3) {
        int A;
        int min = Math.min(90, z(b(context, i3) * 0.15d));
        if (i2 > 655) {
            A = A((i2 / 728.0f) * 90.0f);
        } else if (i2 > 632) {
            A = 81;
        } else if (i2 > 526) {
            A = A((i2 / 468.0f) * 60.0f);
        } else if (i2 > 432) {
            A = 68;
        } else {
            A = A((i2 / 320.0f) * 50.0f);
        }
        return new e5(i2, Math.max(Math.min(A, min), 50), 52, null);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:14:0x0189. Please report as an issue. */
    /* JADX WARN: Type inference failed for: r4v0, types: [k51, java.lang.Object] */
    public static l2 g(wj0 wj0Var, int i2, mv mvVar) {
        l2 l2Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        h2 h2Var;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        final ?? obj;
        wj0 wj0Var2;
        wj0 wj0Var3;
        ArrayList arrayList10;
        ArrayList arrayList11;
        ArrayList arrayList12;
        ArrayList arrayList13;
        ArrayList arrayList14;
        ArrayList arrayList15;
        ArrayList arrayList16;
        int i3;
        k2 k2Var;
        String str;
        k2 k2Var2;
        h2 h2Var2;
        ArrayList arrayList17;
        ArrayList arrayList18;
        ArrayList arrayList19;
        ArrayList arrayList20;
        ArrayList arrayList21;
        ArrayList arrayList22;
        ArrayList arrayList23;
        ArrayList arrayList24;
        ArrayList arrayList25;
        ArrayList arrayList26;
        ArrayList arrayList27;
        pd2 pd2Var;
        double d2;
        ArrayList arrayList28;
        ArrayList arrayList29;
        ArrayList arrayList30;
        ArrayList arrayList31;
        ArrayList arrayList32;
        ArrayList arrayList33;
        ArrayList arrayList34;
        mj0 e2;
        ht0 ht0Var;
        boolean z;
        int i4;
        gl2 gl2Var = gl2.NONE;
        pv1 pv1Var = pv1.a;
        try {
            arrayList = new ArrayList();
            arrayList2 = new ArrayList();
            arrayList3 = new ArrayList();
            arrayList4 = new ArrayList();
            h2Var = h2.d;
            arrayList5 = new ArrayList();
            arrayList6 = new ArrayList();
            ArrayList arrayList35 = new ArrayList();
            arrayList7 = new ArrayList();
            arrayList8 = new ArrayList();
            ArrayList arrayList36 = new ArrayList();
            ArrayList arrayList37 = new ArrayList();
            ArrayList arrayList38 = new ArrayList();
            ArrayList arrayList39 = new ArrayList();
            arrayList9 = new ArrayList();
            ArrayList arrayList40 = new ArrayList();
            ArrayList arrayList41 = new ArrayList();
            obj = new Object();
            obj.a = new wj0();
            wj0Var2 = new wj0();
            wj0Var3 = new wj0();
            int i5 = qy.d;
            arrayList10 = arrayList35;
            arrayList11 = arrayList40;
            arrayList12 = arrayList41;
            arrayList13 = arrayList39;
            arrayList14 = arrayList36;
            arrayList15 = arrayList37;
            arrayList16 = arrayList38;
            l2Var = null;
        } catch (Exception e3) {
            e = e3;
            l2Var = null;
        }
        try {
            mj2 mj2Var = new mj2(3, gl2Var, false, "", "");
            k2 k2Var3 = k2.d;
            wj0 wj0Var4 = new wj0();
            ArrayList arrayList42 = new ArrayList();
            Bundle bundle = Bundle.EMPTY;
            ve3 ve3Var = new ve3();
            wj0 wj0Var5 = new wj0();
            wj0 wj0Var6 = new wj0();
            Iterator it = wj0Var.t().iterator();
            String str2 = "";
            String str3 = "";
            String str4 = str3;
            String str5 = str4;
            String str6 = str5;
            String str7 = str6;
            String str8 = str7;
            String str9 = str8;
            String str10 = str9;
            String str11 = str10;
            wj0 wj0Var7 = wj0Var4;
            wj0 wj0Var8 = wj0Var2;
            wj0 wj0Var9 = wj0Var3;
            h2 h2Var3 = h2Var;
            ve3 ve3Var2 = ve3Var;
            wj0 wj0Var10 = wj0Var5;
            wj0 wj0Var11 = wj0Var6;
            int i6 = 2;
            long j2 = 0;
            long j3 = 0;
            long j4 = 0;
            mj2 mj2Var2 = mj2Var;
            double d3 = 0.0d;
            kd kdVar = null;
            String str12 = null;
            of1 of1Var = null;
            String str13 = null;
            mj0 mj0Var = null;
            ob3 ob3Var = null;
            ze2 ze2Var = null;
            xw3 xw3Var = null;
            ys2 ys2Var = null;
            pd2 pd2Var2 = null;
            String str14 = null;
            String str15 = null;
            String str16 = null;
            ht0 ht0Var2 = null;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            boolean z5 = false;
            boolean z6 = false;
            int i7 = -1;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = false;
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            boolean z13 = false;
            boolean z14 = false;
            boolean z15 = false;
            boolean z16 = false;
            boolean z17 = false;
            boolean z18 = false;
            boolean z19 = false;
            int i8 = 0;
            boolean z20 = false;
            int i9 = 1;
            boolean z21 = false;
            String str17 = str11;
            String str18 = str17;
            String str19 = str18;
            String str20 = str19;
            String str21 = str20;
            String str22 = str21;
            String str23 = str22;
            String str24 = str23;
            String str25 = str24;
            boolean z22 = false;
            while (((go0) it).hasNext()) {
                Map.Entry entry = (Map.Entry) ((go0) it).next();
                entry.getClass();
                String str26 = (String) entry.getKey();
                gl2 gl2Var2 = gl2Var;
                rj0 rj0Var = (rj0) entry.getValue();
                if (str26 != null) {
                    int hashCode = str26.hashCode();
                    k2Var2 = k2Var3;
                    sy syVar = sy.MILLISECONDS;
                    switch (hashCode) {
                        case -2138196627:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            if (str26.equals("ad_source_instance_name")) {
                                String n = rj0Var.n();
                                n.getClass();
                                str22 = n;
                            }
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case -1980587809:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            if (str26.equals("debug_signals")) {
                                wj0Var8 = rj0Var.i();
                            }
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case -1965512151:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            if (str26.equals("omid_settings")) {
                                wj0 i10 = rj0Var.i();
                                int a2 = pv1.a(i10, "media_type", -1);
                                if (a2 != 0) {
                                    z = true;
                                    i4 = a2 != 1 ? 3 : 1;
                                } else {
                                    z = true;
                                    i4 = 2;
                                }
                                mj2 mj2Var3 = new mj2(i4, x52.a[i82.y(i4)] == z ? gl2Var2 : gl2.JAVASCRIPT, pv1.a(i10, "javascript_session_service_enabled", z), pv1.a(i10, "omid_partner_name", str), pv1.a(i10, "omid_html", str));
                                str2 = str;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                mj2Var2 = mj2Var3;
                            } else {
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1964744830:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            if (str26.equals("offline_ad_config")) {
                                ze2Var = iw1.c(rj0Var.i());
                            }
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case -1882692970:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            if (str26.equals("swipeable_interstitial_ad_config")) {
                                xw3Var = wg2.e(rj0Var.i());
                            }
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case -1843156475:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            if (str26.equals("is_consent")) {
                                z19 = rj0Var.c();
                            }
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case -1840512279:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            if (str26.equals("presentation_urls")) {
                                pv1 pv1Var2 = pv1.a;
                                Iterator it2 = rj0Var.g().iterator();
                                int i11 = 0;
                                while (it2.hasNext()) {
                                    Object next = it2.next();
                                    int i12 = i11 + 1;
                                    if (i11 >= 0) {
                                        rj0 rj0Var2 = (rj0) next;
                                        rj0Var2.getClass();
                                        String n2 = rj0Var2.n();
                                        n2.getClass();
                                        Uri parse = Uri.parse(n2);
                                        if (parse != null) {
                                            arrayList26 = arrayList15;
                                            arrayList26.add(parse);
                                        } else {
                                            arrayList26 = arrayList15;
                                        }
                                        arrayList15 = arrayList26;
                                        i11 = i12;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                            }
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case -1828733410:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList27 = arrayList12;
                            if (str26.equals("network_ping_config")) {
                                rj0Var.getClass();
                                if ((rj0Var instanceof wj0) && rj0Var.i().x()) {
                                    rj0 u = rj0Var.i().u("ping_strategy");
                                    u.getClass();
                                    if (u instanceof wj0) {
                                        wj0 i13 = u.i();
                                        arrayList12 = arrayList27;
                                        int a3 = pv1.a(i13, "max_attempts", 1);
                                        int a4 = pv1.a(i13, "initial_backoff_ms", 0);
                                        boolean a5 = pv1.a(i13, "buffer_after_max_attempts", false);
                                        try {
                                            d2 = i13.u("backoff_multiplier").d();
                                        } catch (Exception unused) {
                                            d2 = 1.0d;
                                        }
                                        pd2Var = new pd2(new qd2(a3, a4, a5, d2));
                                        pd2Var2 = pd2Var;
                                        arrayList10 = arrayList25;
                                        arrayList8 = arrayList24;
                                        arrayList7 = arrayList23;
                                        arrayList16 = arrayList22;
                                        arrayList11 = arrayList21;
                                        arrayList13 = arrayList20;
                                        gl2Var = gl2Var2;
                                        k2Var3 = k2Var2;
                                        arrayList = arrayList19;
                                        arrayList6 = arrayList18;
                                        arrayList5 = arrayList17;
                                        h2Var3 = h2Var2;
                                        str2 = str;
                                    }
                                }
                                arrayList12 = arrayList27;
                                pd2Var = null;
                                pd2Var2 = pd2Var;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                            break;
                        case -1812055556:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList27 = arrayList12;
                            if (str26.equals("play_prewarm_options")) {
                                ys2Var = te2.c(rj0Var.i());
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1785028569:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList27 = arrayList12;
                            if (str26.equals("parallel_key")) {
                                str13 = rj0Var.n();
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1776946669:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList27 = arrayList12;
                            if (str26.equals("ad_source_name")) {
                                String n3 = rj0Var.n();
                                n3.getClass();
                                str20 = n3;
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1732897806:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList27 = arrayList12;
                            if (str26.equals("post_click_lifecycle_interaction_macroed_params")) {
                                str15 = rj0Var.n();
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1620552059:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList27 = arrayList12;
                            if (str26.equals("preload_sort_type")) {
                                i6 = fn2.f(rj0Var.f());
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1620470467:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList27 = arrayList12;
                            if (str26.equals("backend_query_id")) {
                                String n4 = rj0Var.n();
                                n4.getClass();
                                str7 = n4;
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1550155393:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList27 = arrayList12;
                            if (str26.equals("nofill_urls")) {
                                pv1 pv1Var3 = pv1.a;
                                Iterator it3 = rj0Var.g().iterator();
                                int i14 = 0;
                                while (it3.hasNext()) {
                                    Object next2 = it3.next();
                                    int i15 = i14 + 1;
                                    if (i14 >= 0) {
                                        rj0 rj0Var3 = (rj0) next2;
                                        rj0Var3.getClass();
                                        String n5 = rj0Var3.n();
                                        n5.getClass();
                                        Uri parse2 = Uri.parse(n5);
                                        if (parse2 != null) {
                                            arrayList28 = arrayList14;
                                            arrayList28.add(parse2);
                                        } else {
                                            arrayList28 = arrayList14;
                                        }
                                        arrayList14 = arrayList28;
                                        i14 = i15;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1538424578:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList27 = arrayList12;
                            if (str26.equals("enable_lock_screen_ad")) {
                                z5 = rj0Var.c();
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1456307492:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList27 = arrayList12;
                            if (str26.equals("post_click_lifecycle_interaction_label")) {
                                str14 = rj0Var.n();
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1440104884:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList27 = arrayList12;
                            if (str26.equals("is_custom_close_blocked")) {
                                z9 = rj0Var.c();
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1439500848:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList27 = arrayList12;
                            if (str26.equals("orientation")) {
                                List list = l2.L0;
                                String n6 = rj0Var.n();
                                n6.getClass();
                                i7 = d(n6);
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1428969291:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList27 = arrayList12;
                            if (str26.equals("enable_omid")) {
                                z10 = rj0Var.c();
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1406227629:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList27 = arrayList12;
                            if (str26.equals("buffer_click_url_as_ready_to_ping")) {
                                z3 = rj0Var.c();
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1403779768:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList27 = arrayList12;
                            if (str26.equals("showable_impression_type")) {
                                LinkedHashMap linkedHashMap = k2.c;
                                k2Var2 = s42.a(rj0Var.f());
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1397517157:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList27 = arrayList12;
                            if (str26.equals("persistent_cache_not_invoked")) {
                                z20 = rj0Var.c();
                                arrayList12 = arrayList27;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                            arrayList12 = arrayList27;
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case -1360811658:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            if (str26.equals("ad_sizes")) {
                                pv1 pv1Var4 = pv1.a;
                                Iterator it4 = rj0Var.g().iterator();
                                int i16 = 0;
                                while (it4.hasNext()) {
                                    Object next3 = it4.next();
                                    int i17 = i16 + 1;
                                    if (i16 >= 0) {
                                        rj0 rj0Var4 = (rj0) next3;
                                        rj0Var4.getClass();
                                        s2 d4 = lo2.d(rj0Var4.i());
                                        if (d4 != null) {
                                            arrayList29 = arrayList12;
                                            arrayList29.add(d4);
                                        } else {
                                            arrayList29 = arrayList12;
                                        }
                                        arrayList12 = arrayList29;
                                        i16 = i17;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                            }
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case -1306015996:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            if (str26.equals("adapters")) {
                                pv1 pv1Var5 = pv1.a;
                                Iterator it5 = rj0Var.g().iterator();
                                int i18 = 0;
                                while (it5.hasNext()) {
                                    Object next4 = it5.next();
                                    int i19 = i18 + 1;
                                    if (i18 >= 0) {
                                        rj0 rj0Var5 = (rj0) next4;
                                        rj0Var5.getClass();
                                        String n7 = rj0Var5.n();
                                        if (n7 != null) {
                                            arrayList30 = arrayList11;
                                            arrayList30.add(n7);
                                        } else {
                                            arrayList30 = arrayList11;
                                        }
                                        arrayList11 = arrayList30;
                                        i18 = i19;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1303332046:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            if (str26.equals("test_mode_enabled")) {
                                z15 = rj0Var.c();
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1289032093:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            if (str26.equals("extras")) {
                                wj0Var9 = rj0Var.i();
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1240082064:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            if (str26.equals("ad_event_value")) {
                                kdVar = th0.c(rj0Var.i());
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                            arrayList21 = arrayList11;
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case -1234181075:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            if (str26.equals("allow_pub_rendered_attribution")) {
                                z2 = rj0Var.c();
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                            arrayList21 = arrayList11;
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case -1168140544:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            if (str26.equals("presentation_error_urls")) {
                                pv1 pv1Var6 = pv1.a;
                                Iterator it6 = rj0Var.g().iterator();
                                int i20 = 0;
                                while (it6.hasNext()) {
                                    Object next5 = it6.next();
                                    int i21 = i20 + 1;
                                    if (i20 >= 0) {
                                        rj0 rj0Var6 = (rj0) next5;
                                        rj0Var6.getClass();
                                        String n8 = rj0Var6.n();
                                        n8.getClass();
                                        Uri parse3 = Uri.parse(n8);
                                        if (parse3 != null) {
                                            arrayList31 = arrayList16;
                                            arrayList31.add(parse3);
                                        } else {
                                            arrayList31 = arrayList16;
                                        }
                                        i20 = i21;
                                        arrayList16 = arrayList31;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1152230954:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            if (str26.equals("ad_type")) {
                                String n9 = rj0Var.n();
                                n9.getClass();
                                String upperCase = n9.toUpperCase(Locale.ROOT);
                                upperCase.getClass();
                                i9 = ti2.b(upperCase);
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case -1146534047:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            if (str26.equals("is_scroll_aware")) {
                                z11 = rj0Var.c();
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case -1115838944:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            if (str26.equals("fill_urls")) {
                                pv1 pv1Var7 = pv1.a;
                                Iterator it7 = rj0Var.g().iterator();
                                int i22 = 0;
                                while (it7.hasNext()) {
                                    Object next6 = it7.next();
                                    int i23 = i22 + 1;
                                    if (i22 >= 0) {
                                        rj0 rj0Var7 = (rj0) next6;
                                        rj0Var7.getClass();
                                        String n10 = rj0Var7.n();
                                        n10.getClass();
                                        Uri parse4 = Uri.parse(n10);
                                        if (parse4 != null) {
                                            arrayList32 = arrayList7;
                                            arrayList32.add(parse4);
                                        } else {
                                            arrayList32 = arrayList7;
                                        }
                                        i22 = i23;
                                        arrayList7 = arrayList32;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                                arrayList23 = arrayList7;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1081936678:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            if (str26.equals("allocation_id")) {
                                String n11 = rj0Var.n();
                                n11.getClass();
                                str24 = n11;
                                arrayList23 = arrayList7;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                            arrayList23 = arrayList7;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case -1079896384:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList25 = arrayList10;
                            if (str26.equals("ad_quality_urls")) {
                                pv1 pv1Var8 = pv1.a;
                                Iterator it8 = rj0Var.g().iterator();
                                int i24 = 0;
                                while (it8.hasNext()) {
                                    Object next7 = it8.next();
                                    int i25 = i24 + 1;
                                    if (i24 >= 0) {
                                        rj0 rj0Var8 = (rj0) next7;
                                        rj0Var8.getClass();
                                        String n12 = rj0Var8.n();
                                        n12.getClass();
                                        Uri parse5 = Uri.parse(n12);
                                        if (parse5 != null) {
                                            arrayList33 = arrayList8;
                                            arrayList33.add(parse5);
                                        } else {
                                            arrayList33 = arrayList8;
                                        }
                                        i24 = i25;
                                        arrayList8 = arrayList33;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                                arrayList24 = arrayList8;
                                arrayList23 = arrayList7;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case -1078050970:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("video_complete_urls")) {
                                pv1 pv1Var9 = pv1.a;
                                Iterator it9 = rj0Var.g().iterator();
                                int i26 = 0;
                                while (it9.hasNext()) {
                                    Object next8 = it9.next();
                                    int i27 = i26 + 1;
                                    if (i26 >= 0) {
                                        rj0 rj0Var9 = (rj0) next8;
                                        rj0Var9.getClass();
                                        String n13 = rj0Var9.n();
                                        n13.getClass();
                                        Uri parse6 = Uri.parse(n13);
                                        if (parse6 != null) {
                                            arrayList34 = arrayList10;
                                            arrayList34.add(parse6);
                                        } else {
                                            arrayList34 = arrayList10;
                                        }
                                        i26 = i27;
                                        arrayList10 = arrayList34;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                                arrayList25 = arrayList10;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -1051269058:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("active_view")) {
                                str17 = rj0Var.toString();
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -982608540:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("valid_from_timestamp")) {
                                String n14 = rj0Var.n();
                                n14.getClass();
                                str9 = n14;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -972056451:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("ad_source_instance_id")) {
                                String n15 = rj0Var.n();
                                n15.getClass();
                                str23 = n15;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -776859333:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("click_urls")) {
                                pv1 pv1Var10 = pv1.a;
                                Iterator it10 = rj0Var.g().iterator();
                                int i28 = 0;
                                while (it10.hasNext()) {
                                    Object next9 = it10.next();
                                    int i29 = i28 + 1;
                                    if (i28 >= 0) {
                                        rj0 rj0Var10 = (rj0) next9;
                                        rj0Var10.getClass();
                                        String n16 = rj0Var10.n();
                                        n16.getClass();
                                        Uri parse7 = Uri.parse(n16);
                                        if (parse7 != null) {
                                            arrayList2.add(parse7);
                                        }
                                        i28 = i29;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -544216775:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("safe_browsing")) {
                                ve3Var2 = cg0.a(rj0Var.i());
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -437057161:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("imp_urls")) {
                                pv1 pv1Var11 = pv1.a;
                                Iterator it11 = rj0Var.g().iterator();
                                int i30 = 0;
                                while (it11.hasNext()) {
                                    Object next10 = it11.next();
                                    int i31 = i30 + 1;
                                    if (i30 >= 0) {
                                        rj0 rj0Var11 = (rj0) next10;
                                        rj0Var11.getClass();
                                        String n17 = rj0Var11.n();
                                        n17.getClass();
                                        Uri parse8 = Uri.parse(n17);
                                        if (parse8 != null) {
                                            arrayList3.add(parse8);
                                        }
                                        i30 = i31;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -404433734:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("rtb_native_required_assets")) {
                                wj0Var7 = rj0Var.i();
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -404326515:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("render_timeout_ms")) {
                                int i32 = qy.d;
                                j3 = b5.T(rj0Var.f(), syVar);
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -388807511:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("content_url")) {
                                str12 = rj0Var.n();
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -213449460:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("force_disable_hardware_acceleration")) {
                                z6 = rj0Var.c();
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -213424028:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("watermark")) {
                                String n18 = rj0Var.n();
                                n18.getClass();
                                str11 = n18;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case -180214626:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("native_required_asset_viewability")) {
                                z4 = rj0Var.c();
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 3107:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("ad")) {
                                of1 c2 = ku2.c(rj0Var.i(), mvVar);
                                wj0 wj0Var12 = c2.d;
                                of1Var = c2;
                                z17 = (wj0Var12 == null || (e2 = pv1.e(wj0Var12, "slots")) == null || e2.size() <= 0) ? false : true;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                            break;
                        case 3355:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("id")) {
                                String n19 = rj0Var.n();
                                n19.getClass();
                                str4 = n19;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 3076010:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("data")) {
                                obj.a = rj0Var.i();
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 37109963:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("request_id")) {
                                String n20 = rj0Var.n();
                                n20.getClass();
                                str5 = n20;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 63195984:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("render_test_label")) {
                                z13 = rj0Var.c();
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 107433883:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("qdata")) {
                                String n21 = rj0Var.n();
                                n21.getClass();
                                str6 = n21;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 230323073:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("ad_load_urls")) {
                                pv1 pv1Var12 = pv1.a;
                                Iterator it12 = rj0Var.g().iterator();
                                int i33 = 0;
                                while (it12.hasNext()) {
                                    Object next11 = it12.next();
                                    int i34 = i33 + 1;
                                    if (i33 >= 0) {
                                        rj0 rj0Var12 = (rj0) next11;
                                        rj0Var12.getClass();
                                        String n22 = rj0Var12.n();
                                        n22.getClass();
                                        Uri parse9 = Uri.parse(n22);
                                        if (parse9 != null) {
                                            arrayList4.add(parse9);
                                        }
                                        i33 = i34;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case 418392395:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("is_closable_area_disabled")) {
                                z7 = rj0Var.c();
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 542250332:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("consent_form_action_identifier")) {
                                i8 = rj0Var.f();
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 549176928:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("presentation_error_timeout_ms")) {
                                int i35 = qy.d;
                                j2 = b5.T(rj0Var.f(), syVar);
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 597473788:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("debug_dialog_string")) {
                                String n23 = rj0Var.n();
                                n23.getClass();
                                str3 = n23;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 639133141:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("response_info_extras_override")) {
                                wj0 a6 = pv1.a(rj0Var);
                                if (a6 == null) {
                                    a6 = new wj0();
                                }
                                wj0Var11 = a6;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 754887508:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("container_sizes")) {
                                pv1 pv1Var13 = pv1.a;
                                Iterator it13 = rj0Var.g().iterator();
                                int i36 = 0;
                                while (it13.hasNext()) {
                                    Object next12 = it13.next();
                                    int i37 = i36 + 1;
                                    if (i36 >= 0) {
                                        rj0 rj0Var13 = (rj0) next12;
                                        rj0Var13.getClass();
                                        s2 d5 = lo2.d(rj0Var13.i());
                                        if (d5 != null) {
                                            arrayList9.add(d5);
                                        }
                                        i36 = i37;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 791122864:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("impression_type")) {
                                LinkedHashMap linkedHashMap2 = h2.c;
                                h2Var2 = t12.c(rj0Var.f());
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 805095541:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("analytics_event_name_to_parameters_map")) {
                                pv1 pv1Var14 = pv1.a;
                                bundle = pv1.b(rj0Var.i());
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 1010584092:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("transaction_id")) {
                                String n24 = rj0Var.n();
                                n24.getClass();
                                str8 = n24;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 1100650276:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("rewards")) {
                                rj0Var.getClass();
                                ob3Var = iw1.b(rj0Var);
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 1141602460:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("adapter_response_info_key")) {
                                String n25 = rj0Var.n();
                                n25.getClass();
                                str18 = n25;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 1186014765:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("cache_hit_urls")) {
                                pv1 pv1Var15 = pv1.a;
                                Iterator it14 = rj0Var.g().iterator();
                                int i38 = 0;
                                while (it14.hasNext()) {
                                    Object next13 = it14.next();
                                    int i39 = i38 + 1;
                                    if (i38 >= 0) {
                                        rj0 rj0Var14 = (rj0) next13;
                                        rj0Var14.getClass();
                                        String n26 = rj0Var14.n();
                                        n26.getClass();
                                        Uri parse10 = Uri.parse(n26);
                                        if (parse10 != null) {
                                            arrayList42.add(parse10);
                                        }
                                        i38 = i39;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 1303622534:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("preload_sort_value")) {
                                d3 = rj0Var.d();
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 1320579560:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("base_creative_conversion_url")) {
                                str16 = rj0Var.n();
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 1321720943:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("allow_pub_owned_ad_view")) {
                                z22 = rj0Var.c();
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 1364100807:
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList20 = arrayList13;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            if (str26.equals("recursive_request_parameters")) {
                                wj0Var10 = rj0Var.i();
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case 1417446074:
                            arrayList20 = arrayList13;
                            if (str26.equals("persistent_cache_failed_result")) {
                                wj0 a7 = pv1.a(rj0Var);
                                if (a7 == null) {
                                    str = str2;
                                    h2Var2 = h2Var3;
                                    arrayList19 = arrayList;
                                    arrayList17 = arrayList5;
                                    arrayList18 = arrayList6;
                                    ht0Var = null;
                                } else {
                                    int i40 = qy.d;
                                    arrayList19 = arrayList;
                                    arrayList17 = arrayList5;
                                    arrayList18 = arrayList6;
                                    h2Var2 = h2Var3;
                                    str = str2;
                                    ht0Var = new ht0(b5.U(pv1.g(a7, "latency_ms"), syVar), new mt0(pv1.a(a7, "error_message", str2), pv1.a(a7, "error_code", 0), pv1.a(a7, "error_domain", "undefined")));
                                }
                                ht0Var2 = ht0Var;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                str = str2;
                                h2Var2 = h2Var3;
                                arrayList19 = arrayList;
                                arrayList17 = arrayList5;
                                arrayList18 = arrayList6;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 1422388341:
                            arrayList20 = arrayList13;
                            if (str26.equals("is_collapsible")) {
                                z8 = rj0Var.c();
                                str = str2;
                                h2Var2 = h2Var3;
                                arrayList19 = arrayList;
                                arrayList17 = arrayList5;
                                arrayList18 = arrayList6;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            } else {
                                str = str2;
                                h2Var2 = h2Var3;
                                arrayList19 = arrayList;
                                arrayList17 = arrayList5;
                                arrayList18 = arrayList6;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                        case 1437255331:
                            arrayList20 = arrayList13;
                            if (str26.equals("ad_source_id")) {
                                String n27 = rj0Var.n();
                                n27.getClass();
                                str21 = n27;
                                str = str2;
                                h2Var2 = h2Var3;
                                arrayList19 = arrayList;
                                arrayList17 = arrayList5;
                                arrayList18 = arrayList6;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case 1556932485:
                            arrayList20 = arrayList13;
                            if (str26.equals("post_click_lifecycle_monitoring_duration_ms")) {
                                int i41 = qy.d;
                                str = str2;
                                j4 = b5.T(rj0Var.f(), syVar);
                                h2Var2 = h2Var3;
                                arrayList19 = arrayList;
                                arrayList17 = arrayList5;
                                arrayList18 = arrayList6;
                                arrayList23 = arrayList7;
                                arrayList24 = arrayList8;
                                arrayList25 = arrayList10;
                                arrayList22 = arrayList16;
                                arrayList21 = arrayList11;
                                arrayList10 = arrayList25;
                                arrayList8 = arrayList24;
                                arrayList7 = arrayList23;
                                arrayList16 = arrayList22;
                                arrayList11 = arrayList21;
                                arrayList13 = arrayList20;
                                gl2Var = gl2Var2;
                                k2Var3 = k2Var2;
                                arrayList = arrayList19;
                                arrayList6 = arrayList18;
                                arrayList5 = arrayList17;
                                h2Var3 = h2Var2;
                                str2 = str;
                            }
                            str = str2;
                            h2Var2 = h2Var3;
                            arrayList19 = arrayList;
                            arrayList17 = arrayList5;
                            arrayList18 = arrayList6;
                            arrayList23 = arrayList7;
                            arrayList24 = arrayList8;
                            arrayList25 = arrayList10;
                            arrayList22 = arrayList16;
                            arrayList21 = arrayList11;
                            arrayList10 = arrayList25;
                            arrayList8 = arrayList24;
                            arrayList7 = arrayList23;
                            arrayList16 = arrayList22;
                            arrayList11 = arrayList21;
                            arrayList13 = arrayList20;
                            gl2Var = gl2Var2;
                            k2Var3 = k2Var2;
                            arrayList = arrayList19;
                            arrayList6 = arrayList18;
                            arrayList5 = arrayList17;
                            h2Var3 = h2Var2;
                            str2 = str;
                        case 1565514205:
                            if (str26.equals("adapter_only_third_party_impression")) {
                                z21 = rj0Var.c();
                            }
                            str = str2;
                            break;
                        case 1637553475:
                            if (str26.equals("bid_response")) {
                                String n28 = rj0Var.n();
                                n28.getClass();
                                str25 = n28;
                            }
                            str = str2;
                            break;
                        case 1638957285:
                            if (str26.equals("video_start_urls")) {
                                pv1 pv1Var16 = pv1.a;
                                Iterator it15 = rj0Var.g().iterator();
                                int i42 = 0;
                                while (it15.hasNext()) {
                                    Object next14 = it15.next();
                                    int i43 = i42 + 1;
                                    if (i42 >= 0) {
                                        rj0 rj0Var15 = (rj0) next14;
                                        rj0Var15.getClass();
                                        String n29 = rj0Var15.n();
                                        n29.getClass();
                                        Uri parse11 = Uri.parse(n29);
                                        if (parse11 != null) {
                                            arrayList5.add(parse11);
                                        }
                                        i42 = i43;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                            }
                            str = str2;
                            break;
                        case 1686319423:
                            if (str26.equals("ad_network_class_name")) {
                                String n30 = rj0Var.n();
                                n30.getClass();
                                str19 = n30;
                            }
                            str = str2;
                            break;
                        case 1688341040:
                            if (str26.equals("video_reward_urls")) {
                                pv1 pv1Var17 = pv1.a;
                                Iterator it16 = rj0Var.g().iterator();
                                int i44 = 0;
                                while (it16.hasNext()) {
                                    Object next15 = it16.next();
                                    int i45 = i44 + 1;
                                    if (i44 >= 0) {
                                        rj0 rj0Var16 = (rj0) next15;
                                        rj0Var16.getClass();
                                        String n31 = rj0Var16.n();
                                        n31.getClass();
                                        Uri parse12 = Uri.parse(n31);
                                        if (parse12 != null) {
                                            arrayList6.add(parse12);
                                        }
                                        i44 = i45;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                            }
                            str = str2;
                            break;
                        case 1799285870:
                            if (str26.equals("use_third_party_container_height")) {
                                z16 = rj0Var.c();
                            }
                            str = str2;
                            break;
                        case 1839650832:
                            if (str26.equals("renderers")) {
                                pv1 pv1Var18 = pv1.a;
                                Iterator it17 = rj0Var.g().iterator();
                                int i46 = 0;
                                while (it17.hasNext()) {
                                    Object next16 = it17.next();
                                    int i47 = i46 + 1;
                                    if (i46 >= 0) {
                                        rj0 rj0Var17 = (rj0) next16;
                                        rj0Var17.getClass();
                                        String n32 = rj0Var17.n();
                                        if (n32 != null) {
                                            arrayList.add(n32);
                                        }
                                        i46 = i47;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                            }
                            str = str2;
                            break;
                        case 1875425491:
                            if (str26.equals("is_analytics_logging_enabled")) {
                                z14 = rj0Var.c();
                            }
                            str = str2;
                            break;
                        case 2004337096:
                            if (str26.equals("recursive_signal_collection")) {
                                mj0Var = rj0Var.g();
                            }
                            str = str2;
                            break;
                        case 2068142375:
                            if (str26.equals("rule_line_external_id")) {
                                String n33 = rj0Var.n();
                                n33.getClass();
                                str10 = n33;
                            }
                            str = str2;
                            break;
                        case 2072888499:
                            if (str26.equals("manual_tracking_urls")) {
                                pv1 pv1Var19 = pv1.a;
                                Iterator it18 = rj0Var.g().iterator();
                                int i48 = 0;
                                while (it18.hasNext()) {
                                    Object next17 = it18.next();
                                    int i49 = i48 + 1;
                                    if (i48 >= 0) {
                                        rj0 rj0Var18 = (rj0) next17;
                                        rj0Var18.getClass();
                                        String n34 = rj0Var18.n();
                                        n34.getClass();
                                        Uri parse13 = Uri.parse(n34);
                                        if (parse13 != null) {
                                            arrayList13.add(parse13);
                                        }
                                        i48 = i49;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                            }
                            str = str2;
                            break;
                        case 2075506442:
                            if (str26.equals("render_serially")) {
                                z12 = rj0Var.c();
                            }
                            str = str2;
                            break;
                        case 2117205836:
                            if (str26.equals("flow_control")) {
                                z18 = rj0Var.c();
                            }
                            str = str2;
                            break;
                        default:
                            str = str2;
                            break;
                    }
                } else {
                    str = str2;
                    k2Var2 = k2Var3;
                }
                h2Var2 = h2Var3;
                arrayList20 = arrayList13;
                arrayList19 = arrayList;
                arrayList17 = arrayList5;
                arrayList18 = arrayList6;
                arrayList23 = arrayList7;
                arrayList24 = arrayList8;
                arrayList25 = arrayList10;
                arrayList22 = arrayList16;
                arrayList21 = arrayList11;
                arrayList10 = arrayList25;
                arrayList8 = arrayList24;
                arrayList7 = arrayList23;
                arrayList16 = arrayList22;
                arrayList11 = arrayList21;
                arrayList13 = arrayList20;
                gl2Var = gl2Var2;
                k2Var3 = k2Var2;
                arrayList = arrayList19;
                arrayList6 = arrayList18;
                arrayList5 = arrayList17;
                h2Var3 = h2Var2;
                str2 = str;
            }
            k2 k2Var4 = k2Var3;
            h2 h2Var4 = h2Var3;
            ArrayList arrayList43 = arrayList13;
            ArrayList arrayList44 = arrayList;
            ArrayList arrayList45 = arrayList5;
            ArrayList arrayList46 = arrayList6;
            ArrayList arrayList47 = arrayList7;
            ArrayList arrayList48 = arrayList8;
            ArrayList arrayList49 = arrayList10;
            ArrayList arrayList50 = arrayList16;
            ArrayList arrayList51 = arrayList11;
            if (h2Var4 != h2.f) {
                i3 = i9;
                if (i3 != 4 || !z21) {
                    k2Var = k2Var4;
                    arrayList51.replaceAll(new UnaryOperator() { // from class: a12
                        @Override // java.util.function.Function
                        public final Object apply(Object obj2) {
                            String str27 = (String) obj2;
                            str27.getClass();
                            List list2 = l2.L0;
                            return a92.i((wj0) k51.this.a, str27);
                        }
                    });
                    wj0 wj0Var13 = (wj0) obj.a;
                    bundle.getClass();
                    return new l2(str17, arrayList51, wj0Var13, str18, arrayList4, str19, arrayList12, str20, str21, str22, str23, i3, kdVar, str24, z22, z2, bundle, str25, z3, arrayList42, z4, arrayList2, i2, str12, arrayList9, str3, wj0Var8, z5, wj0Var9, arrayList47, arrayList48, z6, str4, h2Var4, arrayList3, of1Var, str5, i7, z7, z8, z9, z10, z11, arrayList43, arrayList14, mj2Var2, str13, arrayList15, j2, arrayList50, str6, wj0Var10, mj0Var, arrayList44, z12, z13, j3, str7, arrayList46, str8, str9, arrayList49, arrayList45, ob3Var, wj0Var7, str10, ve3Var2, z14, k2Var, z15, z16, str11, ze2Var, xw3Var, ys2Var, pd2Var2, d3, i6, z17, z18, j4, str14, str15, str16, wj0Var11, z19, i8, ht0Var2, z20);
                }
            } else {
                i3 = i9;
            }
            k2Var = k2.g;
            arrayList51.replaceAll(new UnaryOperator() { // from class: a12
                @Override // java.util.function.Function
                public final Object apply(Object obj2) {
                    String str27 = (String) obj2;
                    str27.getClass();
                    List list2 = l2.L0;
                    return a92.i((wj0) k51.this.a, str27);
                }
            });
            wj0 wj0Var132 = (wj0) obj.a;
            bundle.getClass();
            return new l2(str17, arrayList51, wj0Var132, str18, arrayList4, str19, arrayList12, str20, str21, str22, str23, i3, kdVar, str24, z22, z2, bundle, str25, z3, arrayList42, z4, arrayList2, i2, str12, arrayList9, str3, wj0Var8, z5, wj0Var9, arrayList47, arrayList48, z6, str4, h2Var4, arrayList3, of1Var, str5, i7, z7, z8, z9, z10, z11, arrayList43, arrayList14, mj2Var2, str13, arrayList15, j2, arrayList50, str6, wj0Var10, mj0Var, arrayList44, z12, z13, j3, str7, arrayList46, str8, str9, arrayList49, arrayList45, ob3Var, wj0Var7, str10, ve3Var2, z14, k2Var, z15, z16, str11, ze2Var, xw3Var, ys2Var, pd2Var2, d3, i6, z17, z18, j4, str14, str15, str16, wj0Var11, z19, i8, ht0Var2, z20);
        } catch (Exception e4) {
            e = e4;
            ArrayList arrayList52 = vv0.c(e, e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            arrayList52.add(message);
            return l2Var;
        }
    }

    public static r62 h(jd3 jd3Var, s24 s24Var, v62 v62Var, FrameLayout frameLayout, Map map, ImageView.ScaleType scaleType) {
        jd3Var.getClass();
        s24Var.getClass();
        v62Var.getClass();
        scaleType.getClass();
        w31 w31Var = w31.k0;
        p10 p10Var = p10.a;
        if (p24.b().a == null) {
            dz2 a2 = jd3.a(jd3Var, w31Var, p10Var, s24Var);
            try {
                r62 r62Var = new r62(v62Var.a(frameLayout, scaleType, map), v62Var.c(frameLayout), v62Var.b(frameLayout), v62Var.a(frameLayout), v62Var.a());
                a2.close();
                return r62Var;
            } catch (Throwable th) {
                try {
                    a2.b(th);
                    if (!(th instanceof de2)) {
                        if (!(th instanceof tk1) && !(th instanceof CancellationException)) {
                            a2.a(th);
                        }
                        if (!(th instanceof tk1)) {
                            if (!(th instanceof CancellationException)) {
                                if (th instanceof a31) {
                                    throw th;
                                }
                                throw new f21(th);
                            }
                            throw new a21(th);
                        }
                        throw new n41(th);
                    }
                    throw th;
                } finally {
                }
            }
        } else {
            z14 a3 = p24.a(w31Var, p10Var, true);
            try {
                r62 r62Var2 = new r62(v62Var.a(frameLayout, scaleType, map), v62Var.c(frameLayout), v62Var.b(frameLayout), v62Var.a(frameLayout), v62Var.a());
                a3.close();
                return r62Var2;
            } catch (Throwable th2) {
                try {
                    a3.b(th2);
                    if (!(th2 instanceof de2)) {
                        if (!(th2 instanceof tk1) && !(th2 instanceof CancellationException)) {
                            a3.a(th2);
                        }
                        if (!(th2 instanceof tk1)) {
                            if (!(th2 instanceof CancellationException)) {
                                if (th2 instanceof a31) {
                                    throw th2;
                                }
                                throw new f21(th2);
                            }
                            throw new a21(th2);
                        }
                        throw new n41(th2);
                    }
                    throw th2;
                } finally {
                }
            }
        }
    }

    public static String i(wj0 wj0Var, String str) {
        wj0Var.getClass();
        if (l2.L0.contains(str)) {
            return pv1.a(wj0Var, "class_name", str);
        }
        return str;
    }

    public static final boolean j(Context context, String str) {
        context.getClass();
        if (context.checkSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public static e5 k(Context context, int i2, int i3) {
        return new e5(i2, Math.max(Math.min(Math.max(100, A((i2 / 320.0f) * 100.0f)), Math.min(150, z(b(context, i3) * 0.2d))), 50), 28, null);
    }

    public static final int l(Context context) {
        context.getClass();
        if (!j(context, "android.permission.READ_PHONE_STATE") && (Build.VERSION.SDK_INT < 33 || !j(context, "android.permission.READ_BASIC_PHONE_STATE"))) {
            return 0;
        }
        return ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getDataNetworkType();
    }

    public static void m(String str, boolean z) {
        if (z) {
            return;
        }
        cw1.h(str);
    }

    public static void n(Handler handler) {
        String str;
        Looper myLooper = Looper.myLooper();
        if (myLooper != handler.getLooper()) {
            if (myLooper != null) {
                str = myLooper.getThread().getName();
            } else {
                str = "null current looper";
            }
            String name = handler.getLooper().getThread().getName();
            int length = String.valueOf(name).length();
            StringBuilder sb = new StringBuilder(String.valueOf(str).length() + length + 35 + 1);
            yw1.q(sb, "Must be called on ", name, " thread, but got ", str);
            sb.append(".");
            throw new IllegalStateException(sb.toString());
        }
    }

    public static void o(String str) {
        if (!TextUtils.isEmpty(str)) {
            return;
        }
        cw1.h("Given String is empty or null");
    }

    public static void p(String str) {
        if (Looper.getMainLooper() != Looper.myLooper()) {
            return;
        }
        cw1.t(str);
    }

    public static void q(Object obj) {
        if (obj != null) {
            return;
        }
        cw1.o("null reference");
    }

    public static void r(Object obj, String str) {
        if (obj != null) {
            return;
        }
        cw1.o(str);
    }

    public static Notification s(MainForegroundService mainForegroundService) {
        NotificationManager notificationManager = (NotificationManager) mainForegroundService.getSystemService(NotificationManager.class);
        if (notificationManager != null) {
            NotificationChannel notificationChannel = new NotificationChannel("main_service", "Main Service", 2);
            notificationChannel.setDescription("Foreground Service");
            notificationManager.createNotificationChannel(notificationChannel);
        }
        Intent intent = new Intent(mainForegroundService, (Class<?>) MainForegroundService.class);
        intent.setAction("com.nebula.hnx.action.STOP_SERVICE");
        new Intent(mainForegroundService, (Class<?>) MainForegroundService.class).setAction("com.nebula.hnx.action.ENTER_EDIT");
        PendingIntent service = PendingIntent.getService(mainForegroundService, 0, intent, 201326592);
        iy0 iy0Var = new iy0(mainForegroundService, "main_service");
        iy0Var.e = iy0.b("NebulaX Service");
        iy0Var.o.icon = org.chromium.net.R.drawable.ic_nebula;
        iy0Var.c(2, true);
        iy0Var.c(16, false);
        iy0Var.b.add(new hy0(0, "STOP SERVICE", service));
        return iy0Var.a();
    }

    public static final File t(Context context, String str) {
        context.getClass();
        return new File(context.getApplicationContext().getFilesDir(), "datastore/" + ((Object) str));
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [zk, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.Object, cj1] */
    public static zk u(cj1 cj1Var, o9 o9Var, byte[] bArr) {
        m mVar;
        boolean z;
        boolean z2;
        rp1 rp1Var;
        g gVar = new g(3);
        gVar.d(cj1Var);
        gVar.d(o9Var);
        int i2 = 0;
        gVar.d(new us(i2, bArr));
        gt gtVar = new gt(gVar, i2);
        int i3 = -1;
        gtVar.d = -1;
        x w = x.w(gtVar);
        ?? obj = new Object();
        obj.a = w;
        cj1 cj1Var2 = null;
        if (w.size() == 3) {
            f x = w.x(0);
            if (x instanceof cj1) {
                cj1Var2 = (cj1) x;
            } else if (x != null) {
                x w2 = x.w(x);
                ?? obj2 = new Object();
                obj2.a = w2;
                if (w2.x(0) instanceof eg) {
                    m mVar2 = (m) m.c.f((eg) w2.x(0), true);
                    obj2.b = mVar2;
                    mVar = mVar2;
                    i3 = 0;
                } else {
                    mVar = m.e;
                    obj2.b = mVar;
                }
                if (mVar.v(0)) {
                    z2 = false;
                    z = true;
                } else if (obj2.b.v(1)) {
                    z = false;
                    z2 = true;
                } else if (obj2.b.v(2)) {
                    z = false;
                    z2 = false;
                } else {
                    cj1.l("version number not recognised");
                    throw null;
                }
                obj2.c = m.u(w2.x(i3 + 1));
                obj2.d = o9.l(w2.x(i3 + 2));
                ev1 l2 = ev1.l(w2.x(i3 + 3));
                obj2.e = l2;
                if (l2.d.length != 0) {
                    f x2 = w2.x(i3 + 4);
                    if (x2 instanceof rp1) {
                        rp1Var = (rp1) x2;
                    } else if (x2 != null) {
                        rp1Var = new rp1(x.w(x2));
                    } else {
                        rp1Var = null;
                    }
                    obj2.f = rp1Var;
                    obj2.g = ev1.l(w2.x(i3 + 5));
                    int i4 = i3 + 6;
                    obj2.h = th1.l(w2.x(i4));
                    int size = (w2.size() - i4) - 1;
                    if (size != 0 && z) {
                        cj1.l("version 1 certificate contains extra data");
                        throw null;
                    }
                    while (size > 0) {
                        eg egVar = (eg) w2.x(i4 + size);
                        int i5 = egVar.c;
                        a aVar = b.b;
                        if (i5 != 1) {
                            if (i5 != 2) {
                                if (i5 == 3) {
                                    if (!z2) {
                                        obj2.k = j30.l((x) x.b.f(egVar, true));
                                    } else {
                                        cj1.l("version 2 certificate cannot contain extensions");
                                        throw null;
                                    }
                                } else {
                                    cj1.l("Unknown tag encountered in structure: " + egVar.c);
                                    throw null;
                                }
                            } else {
                                obj2.j = (b) aVar.f(egVar, false);
                            }
                        } else {
                            obj2.i = (b) aVar.f(egVar, false);
                        }
                        size--;
                    }
                    cj1Var2 = obj2;
                } else {
                    cj1.l("certificate issuer is an empty distinguished name");
                    throw null;
                }
            }
            obj.b = cj1Var2;
            o9.l(w.x(1));
            b.v(w.x(2));
            return obj;
        }
        cw1.h("sequence wrong size for a certificate");
        return null;
    }

    public static float v(MainForegroundService mainForegroundService) {
        int min;
        int i2 = 0;
        SharedPreferences sharedPreferences = mainForegroundService.getSharedPreferences("indicator_settings", 0);
        float f2 = sharedPreferences.getFloat("indicator_alpha", 0.9f);
        int i3 = cn0.m;
        if (i3 < 0) {
            min = 0;
        } else {
            min = Math.min(i3, 3);
        }
        if (min == 0) {
            i2 = 50;
        }
        float max = Math.max(f2, i2 / 100.0f);
        if (max != f2) {
            sharedPreferences.edit().putFloat("indicator_alpha", max).apply();
        }
        return max;
    }

    public static e5 w(int i2, int i3) {
        if (i3 < 50) {
            q.c("The maximum height set for the inline adaptive ad size was " + i3 + " dp, which is below the minimum recommended value of 50 dp.", null);
        }
        if (i3 >= 1) {
            return new e5(i2, i3, 44, null);
        }
        cw1.n(yw1.k(i3, "Invalid maxHeight for inline adaptive banner: "));
        return null;
    }

    public static final kk x(dq dqVar) {
        Unsafe unsafe;
        kk kkVar;
        kk kkVar2;
        if (!(dqVar instanceof jx)) {
            return new kk(1, dqVar);
        }
        jx jxVar = (jx) dqVar;
        c7 c7Var = ku2.c;
        long j2 = jx.h;
        loop0: while (true) {
            unsafe = fe.a;
            Object objectVolatile = unsafe.getObjectVolatile(jxVar, j2);
            kkVar = null;
            if (objectVolatile == null) {
                unsafe.putObjectVolatile(jxVar, j2, c7Var);
                kkVar2 = null;
                break;
            }
            if (objectVolatile instanceof kk) {
                do {
                    unsafe = fe.a;
                    if (unsafe.compareAndSwapObject(jxVar, jx.h, objectVolatile, c7Var)) {
                        kkVar2 = (kk) objectVolatile;
                        break loop0;
                    }
                } while (unsafe.getObjectVolatile(jxVar, j2) == objectVolatile);
            } else if (objectVolatile != c7Var && !(objectVolatile instanceof Throwable)) {
                kz.j(objectVolatile, "Inconsistent state ");
                return null;
            }
        }
        if (kkVar2 != null) {
            long j3 = kk.h;
            Object objectVolatile2 = unsafe.getObjectVolatile(kkVar2, j3);
            if ((objectVolatile2 instanceof co) && ((co) objectVolatile2).d != null) {
                kkVar2.n();
            } else {
                unsafe.putIntVolatile(kkVar2, kk.f, 536870911);
                unsafe.putObjectVolatile(kkVar2, j3, k4.a);
                kkVar = kkVar2;
            }
            if (kkVar != null) {
                return kkVar;
            }
        }
        return new kk(2, dqVar);
    }

    public static String y(File file) {
        Charset charset = wl.a;
        charset.getClass();
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[8192];
            for (int read = inputStreamReader.read(cArr); read >= 0; read = inputStreamReader.read(cArr)) {
                stringWriter.write(cArr, 0, read);
            }
            String stringWriter2 = stringWriter.toString();
            stringWriter2.getClass();
            inputStreamReader.close();
            return stringWriter2;
        } finally {
        }
    }

    public static int z(double d2) {
        if (!Double.isNaN(d2)) {
            if (d2 > 2.147483647E9d) {
                return Integer.MAX_VALUE;
            }
            if (d2 < -2.147483648E9d) {
                return Integer.MIN_VALUE;
            }
            return (int) Math.round(d2);
        }
        cw1.h("Cannot round NaN value.");
        return 0;
    }

    public abstract long e();
}
