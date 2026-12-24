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
import java.io.IOException;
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

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class a92 {
    public static final gu1 d;
    public static final gu1 e;
    public static final gu1 f;
    public static final gu1 g;
    public static final gu1 h;
    public static final gu1 i;
    public static final gu1 j;
    public static final cd2 l;
    public static final ul a = new ul();
    public static final int[] b = {R.attr.theme, org.chromium.net.R.attr.theme};
    public static final int[] c = {org.chromium.net.R.attr.materialThemeOverlay};
    public static final jw1 k = new jw1(19);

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
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, c, i2, i3);
        int[] iArr2 = {typedArrayObtainStyledAttributes.getResourceId(0, 0)};
        typedArrayObtainStyledAttributes.recycle();
        int i4 = iArr2[0];
        boolean z = (context instanceof cq) && ((cq) context).a == i4;
        if (i4 == 0 || z) {
            return context;
        }
        cq cqVar = new cq(context, i4);
        int length = iArr.length;
        int[] iArr3 = new int[length];
        if (iArr.length > 0) {
            TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i2, i3);
            for (int i5 = 0; i5 < iArr.length; i5++) {
                iArr3[i5] = typedArrayObtainStyledAttributes2.getResourceId(i5, 0);
            }
            typedArrayObtainStyledAttributes2.recycle();
        }
        for (int i6 = 0; i6 < length; i6++) {
            int i7 = iArr3[i6];
            if (i7 != 0) {
                cqVar.getTheme().applyStyle(i7, true);
            }
        }
        TypedArray typedArrayObtainStyledAttributes3 = context.obtainStyledAttributes(attributeSet, b);
        int resourceId = typedArrayObtainStyledAttributes3.getResourceId(0, 0);
        int resourceId2 = typedArrayObtainStyledAttributes3.getResourceId(1, 0);
        typedArrayObtainStyledAttributes3.recycle();
        if (resourceId == 0) {
            resourceId = resourceId2;
        }
        if (resourceId != 0) {
            cqVar.getTheme().applyStyle(resourceId, true);
        }
        return cqVar;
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
        if (!j(context, "android.permission.ACCESS_NETWORK_STATE") || (activeNetworkInfo = ((ConnectivityManager) context.getSystemService(ConnectivityManager.class)).getActiveNetworkInfo()) == null) {
            return -1;
        }
        return activeNetworkInfo.getDetailedState().ordinal();
    }

    public static int b(Context context, int i2) {
        Resources resources = context.getApplicationContext().getResources();
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        return (i2 == resources.getConfiguration().orientation || i2 == 0) ? A(displayMetrics.heightPixels / displayMetrics.density) : A(displayMetrics.widthPixels / displayMetrics.density);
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
        return networkCapabilities.hasTransport(0) ? 0 : -1;
    }

    public static int d(String str) {
        if (str.equals("landscape")) {
            return 6;
        }
        return str.equals("portrait") ? 7 : -1;
    }

    public static e5 f(Context context, int i2, int i3) {
        int iA;
        int iMin = Math.min(90, z(((double) b(context, i3)) * 0.15d));
        if (i2 > 655) {
            iA = A((i2 / 728.0f) * 90.0f);
        } else if (i2 > 632) {
            iA = 81;
        } else if (i2 > 526) {
            iA = A((i2 / 468.0f) * 60.0f);
        } else {
            iA = i2 > 432 ? 68 : A((i2 / 320.0f) * 50.0f);
        }
        return new e5(i2, Math.max(Math.min(iA, iMin), 50), 52, null);
    }

    public static l2 g(wj0 wj0Var, int i2, mv mvVar) {
        l2 l2Var;
        int i3;
        k2 k2Var;
        k2 k2VarA;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        pd2 pd2Var;
        double d2;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ArrayList arrayList10;
        ArrayList arrayList11;
        ArrayList arrayList12;
        ArrayList arrayList13;
        ArrayList arrayList14;
        mj0 mj0VarE;
        ht0 ht0Var;
        boolean z;
        int i4;
        gl2 gl2Var = gl2.NONE;
        pv1 pv1Var = pv1.a;
        try {
            ArrayList arrayList15 = new ArrayList();
            ArrayList arrayList16 = new ArrayList();
            ArrayList arrayList17 = new ArrayList();
            ArrayList arrayList18 = new ArrayList();
            h2 h2Var = h2.d;
            ArrayList arrayList19 = new ArrayList();
            ArrayList arrayList20 = new ArrayList();
            ArrayList arrayList21 = new ArrayList();
            ArrayList arrayList22 = new ArrayList();
            ArrayList arrayList23 = new ArrayList();
            ArrayList arrayList24 = new ArrayList();
            ArrayList arrayList25 = new ArrayList();
            ArrayList arrayList26 = new ArrayList();
            ArrayList arrayList27 = new ArrayList();
            ArrayList arrayList28 = new ArrayList();
            ArrayList arrayList29 = new ArrayList();
            ArrayList arrayList30 = new ArrayList();
            final k51 k51Var = new k51();
            k51Var.a = new wj0();
            wj0 wj0Var2 = new wj0();
            wj0 wj0Var3 = new wj0();
            int i5 = qy.d;
            ArrayList arrayList31 = arrayList21;
            ArrayList arrayList32 = arrayList29;
            ArrayList arrayList33 = arrayList30;
            ArrayList arrayList34 = arrayList27;
            ArrayList arrayList35 = arrayList24;
            ArrayList arrayList36 = arrayList25;
            ArrayList arrayList37 = arrayList26;
            l2Var = null;
            try {
                mj2 mj2Var = new mj2(3, gl2Var, false, "", "");
                k2 k2Var2 = k2.d;
                wj0 wj0Var4 = new wj0();
                ArrayList arrayList38 = new ArrayList();
                Bundle bundleB = Bundle.EMPTY;
                ve3 ve3Var = new ve3();
                wj0 wj0Var5 = new wj0();
                wj0 wj0Var6 = new wj0();
                Iterator it = wj0Var.t().iterator();
                String str = "";
                String str2 = "";
                String str3 = str2;
                String str4 = str3;
                String str5 = str4;
                String str6 = str5;
                String str7 = str6;
                String str8 = str7;
                String str9 = str8;
                String str10 = str9;
                wj0 wj0VarI = wj0Var4;
                wj0 wj0VarI2 = wj0Var2;
                wj0 wj0VarI3 = wj0Var3;
                h2 h2VarC = h2Var;
                ve3 ve3VarA = ve3Var;
                wj0 wj0VarI4 = wj0Var5;
                wj0 wj0Var7 = wj0Var6;
                int iF = 2;
                long jT = 0;
                long jT2 = 0;
                long jT3 = 0;
                mj2 mj2Var2 = mj2Var;
                double d3 = 0.0d;
                kd kdVarC = null;
                String strN = null;
                of1 of1Var = null;
                String strN2 = null;
                mj0 mj0VarG = null;
                ob3 ob3VarB = null;
                ze2 ze2VarC = null;
                xw3 xw3VarE = null;
                ys2 ys2VarC = null;
                pd2 pd2Var2 = null;
                String strN3 = null;
                String strN4 = null;
                String strN5 = null;
                ht0 ht0Var2 = null;
                boolean zC = false;
                boolean zC2 = false;
                boolean zC3 = false;
                boolean zC4 = false;
                boolean zC5 = false;
                int iD = -1;
                boolean zC6 = false;
                boolean zC7 = false;
                boolean zC8 = false;
                boolean zC9 = false;
                boolean zC10 = false;
                boolean zC11 = false;
                boolean zC12 = false;
                boolean zC13 = false;
                boolean zC14 = false;
                boolean zC15 = false;
                boolean z2 = false;
                boolean zC16 = false;
                boolean zC17 = false;
                int iF2 = 0;
                boolean zC18 = false;
                int iB = 1;
                boolean zC19 = false;
                String string = str10;
                String str11 = string;
                String str12 = str11;
                String str13 = str12;
                String str14 = str13;
                String str15 = str14;
                String str16 = str15;
                String str17 = str16;
                String str18 = str17;
                boolean zC20 = false;
                while (((go0) it).hasNext()) {
                    Map.Entry entry = (Map.Entry) ((go0) it).next();
                    entry.getClass();
                    String str19 = (String) entry.getKey();
                    gl2Var = gl2Var;
                    rj0 rj0Var = (rj0) entry.getValue();
                    if (str19 != null) {
                        int iHashCode = str19.hashCode();
                        k2VarA = k2Var2;
                        sy syVar = sy.MILLISECONDS;
                        switch (iHashCode) {
                            case -2138196627:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                if (str19.equals("ad_source_instance_name")) {
                                    String strN6 = rj0Var.n();
                                    strN6.getClass();
                                    str15 = strN6;
                                }
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1980587809:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                if (str19.equals("debug_signals")) {
                                    wj0VarI2 = rj0Var.i();
                                }
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1965512151:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                if (str19.equals("omid_settings")) {
                                    wj0 wj0VarI5 = rj0Var.i();
                                    int iA = pv1.a(wj0VarI5, "media_type", -1);
                                    if (iA != 0) {
                                        z = true;
                                        i4 = iA != 1 ? 3 : 1;
                                    } else {
                                        z = true;
                                        i4 = 2;
                                    }
                                    str = str;
                                    arrayList31 = arrayList6;
                                    arrayList23 = arrayList5;
                                    arrayList22 = arrayList4;
                                    arrayList37 = arrayList3;
                                    arrayList32 = arrayList2;
                                    arrayList34 = arrayList;
                                    k2Var2 = k2VarA;
                                    arrayList15 = arrayList15;
                                    arrayList20 = arrayList20;
                                    arrayList19 = arrayList19;
                                    h2VarC = h2VarC;
                                    mj2Var2 = new mj2(i4, x52.a[i82.y(i4)] == z ? gl2Var : gl2.JAVASCRIPT, pv1.a(wj0VarI5, "javascript_session_service_enabled", z), pv1.a(wj0VarI5, "omid_partner_name", str), pv1.a(wj0VarI5, "omid_html", str));
                                } else {
                                    arrayList31 = arrayList6;
                                    arrayList23 = arrayList5;
                                    arrayList22 = arrayList4;
                                    arrayList37 = arrayList3;
                                    arrayList32 = arrayList2;
                                    arrayList34 = arrayList;
                                    k2Var2 = k2VarA;
                                    arrayList15 = arrayList15;
                                    arrayList20 = arrayList20;
                                    arrayList19 = arrayList19;
                                    h2VarC = h2VarC;
                                    str = str;
                                }
                                break;
                            case -1964744830:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                if (str19.equals("offline_ad_config")) {
                                    ze2VarC = iw1.c(rj0Var.i());
                                }
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1882692970:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                if (str19.equals("swipeable_interstitial_ad_config")) {
                                    xw3VarE = wg2.e(rj0Var.i());
                                }
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1843156475:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                if (str19.equals("is_consent")) {
                                    zC17 = rj0Var.c();
                                }
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1840512279:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                if (str19.equals("presentation_urls")) {
                                    pv1 pv1Var2 = pv1.a;
                                    int i6 = 0;
                                    for (Object obj : rj0Var.g()) {
                                        int i7 = i6 + 1;
                                        if (i6 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var2 = (rj0) obj;
                                        rj0Var2.getClass();
                                        String strN7 = rj0Var2.n();
                                        strN7.getClass();
                                        Uri uri = Uri.parse(strN7);
                                        if (uri != null) {
                                            arrayList7 = arrayList36;
                                            arrayList7.add(uri);
                                        } else {
                                            arrayList7 = arrayList36;
                                        }
                                        arrayList36 = arrayList7;
                                        i6 = i7;
                                    }
                                }
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1828733410:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList33 = arrayList33;
                                if (str19.equals("network_ping_config")) {
                                    rj0Var.getClass();
                                    if ((rj0Var instanceof wj0) && rj0Var.i().x()) {
                                        rj0 rj0VarU = rj0Var.i().u("ping_strategy");
                                        rj0VarU.getClass();
                                        if (rj0VarU instanceof wj0) {
                                            wj0 wj0VarI6 = rj0VarU.i();
                                            int iA2 = pv1.a(wj0VarI6, "max_attempts", 1);
                                            int iA3 = pv1.a(wj0VarI6, "initial_backoff_ms", 0);
                                            boolean zA = pv1.a(wj0VarI6, "buffer_after_max_attempts", false);
                                            try {
                                                d2 = wj0VarI6.u("backoff_multiplier").d();
                                            } catch (Exception unused) {
                                                d2 = 1.0d;
                                            }
                                            pd2Var = new pd2(new qd2(iA2, iA3, zA, d2));
                                            break;
                                        }
                                        pd2Var2 = pd2Var;
                                    }
                                    pd2Var = null;
                                    pd2Var2 = pd2Var;
                                } else {
                                    arrayList33 = arrayList33;
                                }
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1812055556:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList33 = arrayList33;
                                if (str19.equals("play_prewarm_options")) {
                                    ys2VarC = te2.c(rj0Var.i());
                                }
                                arrayList33 = arrayList33;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1785028569:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList33 = arrayList33;
                                if (str19.equals("parallel_key")) {
                                    strN2 = rj0Var.n();
                                }
                                arrayList33 = arrayList33;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1776946669:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList33 = arrayList33;
                                if (str19.equals("ad_source_name")) {
                                    String strN8 = rj0Var.n();
                                    strN8.getClass();
                                    str13 = strN8;
                                }
                                arrayList33 = arrayList33;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1732897806:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList33 = arrayList33;
                                if (str19.equals("post_click_lifecycle_interaction_macroed_params")) {
                                    strN4 = rj0Var.n();
                                }
                                arrayList33 = arrayList33;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1620552059:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList33 = arrayList33;
                                if (str19.equals("preload_sort_type")) {
                                    iF = fn2.f(rj0Var.f());
                                }
                                arrayList33 = arrayList33;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1620470467:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList33 = arrayList33;
                                if (str19.equals("backend_query_id")) {
                                    String strN9 = rj0Var.n();
                                    strN9.getClass();
                                    str6 = strN9;
                                }
                                arrayList33 = arrayList33;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1550155393:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList33 = arrayList33;
                                if (str19.equals("nofill_urls")) {
                                    pv1 pv1Var3 = pv1.a;
                                    int i8 = 0;
                                    for (Object obj2 : rj0Var.g()) {
                                        int i9 = i8 + 1;
                                        if (i8 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var3 = (rj0) obj2;
                                        rj0Var3.getClass();
                                        String strN10 = rj0Var3.n();
                                        strN10.getClass();
                                        Uri uri2 = Uri.parse(strN10);
                                        if (uri2 != null) {
                                            arrayList8 = arrayList35;
                                            arrayList8.add(uri2);
                                        } else {
                                            arrayList8 = arrayList35;
                                        }
                                        arrayList35 = arrayList8;
                                        i8 = i9;
                                    }
                                }
                                arrayList33 = arrayList33;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1538424578:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList33 = arrayList33;
                                if (str19.equals("enable_lock_screen_ad")) {
                                    zC4 = rj0Var.c();
                                }
                                arrayList33 = arrayList33;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1456307492:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList33 = arrayList33;
                                if (str19.equals("post_click_lifecycle_interaction_label")) {
                                    strN3 = rj0Var.n();
                                }
                                arrayList33 = arrayList33;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1440104884:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList33 = arrayList33;
                                if (str19.equals("is_custom_close_blocked")) {
                                    zC8 = rj0Var.c();
                                }
                                arrayList33 = arrayList33;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1439500848:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList33 = arrayList33;
                                if (str19.equals("orientation")) {
                                    List list = l2.L0;
                                    String strN11 = rj0Var.n();
                                    strN11.getClass();
                                    iD = d(strN11);
                                }
                                arrayList33 = arrayList33;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1428969291:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList33 = arrayList33;
                                if (str19.equals("enable_omid")) {
                                    zC9 = rj0Var.c();
                                }
                                arrayList33 = arrayList33;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1406227629:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList33 = arrayList33;
                                if (str19.equals("buffer_click_url_as_ready_to_ping")) {
                                    zC2 = rj0Var.c();
                                }
                                arrayList33 = arrayList33;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1403779768:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList33 = arrayList33;
                                if (str19.equals("showable_impression_type")) {
                                    LinkedHashMap linkedHashMap = k2.c;
                                    k2VarA = s42.a(rj0Var.f());
                                }
                                arrayList33 = arrayList33;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1397517157:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList33 = arrayList33;
                                if (str19.equals("persistent_cache_not_invoked")) {
                                    zC18 = rj0Var.c();
                                }
                                arrayList33 = arrayList33;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1360811658:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                if (str19.equals("ad_sizes")) {
                                    pv1 pv1Var4 = pv1.a;
                                    int i10 = 0;
                                    for (Object obj3 : rj0Var.g()) {
                                        int i11 = i10 + 1;
                                        if (i10 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var4 = (rj0) obj3;
                                        rj0Var4.getClass();
                                        s2 s2VarD = lo2.d(rj0Var4.i());
                                        if (s2VarD != null) {
                                            arrayList9 = arrayList33;
                                            arrayList9.add(s2VarD);
                                        } else {
                                            arrayList9 = arrayList33;
                                        }
                                        arrayList33 = arrayList9;
                                        i10 = i11;
                                    }
                                }
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1306015996:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                if (str19.equals("adapters")) {
                                    pv1 pv1Var5 = pv1.a;
                                    int i12 = 0;
                                    for (Object obj4 : rj0Var.g()) {
                                        int i13 = i12 + 1;
                                        if (i12 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var5 = (rj0) obj4;
                                        rj0Var5.getClass();
                                        String strN12 = rj0Var5.n();
                                        if (strN12 != null) {
                                            arrayList10 = arrayList32;
                                            arrayList10.add(strN12);
                                        } else {
                                            arrayList10 = arrayList32;
                                        }
                                        arrayList32 = arrayList10;
                                        i12 = i13;
                                    }
                                }
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1303332046:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                if (str19.equals("test_mode_enabled")) {
                                    zC14 = rj0Var.c();
                                }
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1289032093:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                if (str19.equals("extras")) {
                                    wj0VarI3 = rj0Var.i();
                                }
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1240082064:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                if (str19.equals("ad_event_value")) {
                                    kdVarC = th0.c(rj0Var.i());
                                }
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1234181075:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                if (str19.equals("allow_pub_rendered_attribution")) {
                                    zC = rj0Var.c();
                                }
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1168140544:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                if (str19.equals("presentation_error_urls")) {
                                    pv1 pv1Var6 = pv1.a;
                                    int i14 = 0;
                                    for (Object obj5 : rj0Var.g()) {
                                        int i15 = i14 + 1;
                                        if (i14 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var6 = (rj0) obj5;
                                        rj0Var6.getClass();
                                        String strN13 = rj0Var6.n();
                                        strN13.getClass();
                                        Uri uri3 = Uri.parse(strN13);
                                        if (uri3 != null) {
                                            arrayList11 = arrayList37;
                                            arrayList11.add(uri3);
                                        } else {
                                            arrayList11 = arrayList37;
                                        }
                                        i14 = i15;
                                        arrayList37 = arrayList11;
                                    }
                                }
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1152230954:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                if (str19.equals("ad_type")) {
                                    String strN14 = rj0Var.n();
                                    strN14.getClass();
                                    String upperCase = strN14.toUpperCase(Locale.ROOT);
                                    upperCase.getClass();
                                    iB = ti2.b(upperCase);
                                }
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1146534047:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                if (str19.equals("is_scroll_aware")) {
                                    zC10 = rj0Var.c();
                                }
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1115838944:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                if (str19.equals("fill_urls")) {
                                    pv1 pv1Var7 = pv1.a;
                                    int i16 = 0;
                                    for (Object obj6 : rj0Var.g()) {
                                        int i17 = i16 + 1;
                                        if (i16 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var7 = (rj0) obj6;
                                        rj0Var7.getClass();
                                        String strN15 = rj0Var7.n();
                                        strN15.getClass();
                                        Uri uri4 = Uri.parse(strN15);
                                        if (uri4 != null) {
                                            arrayList12 = arrayList22;
                                            arrayList12.add(uri4);
                                        } else {
                                            arrayList12 = arrayList22;
                                        }
                                        i16 = i17;
                                        arrayList22 = arrayList12;
                                    }
                                }
                                arrayList4 = arrayList22;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1081936678:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                if (str19.equals("allocation_id")) {
                                    String strN16 = rj0Var.n();
                                    strN16.getClass();
                                    str17 = strN16;
                                }
                                arrayList4 = arrayList22;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1079896384:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList6 = arrayList31;
                                if (str19.equals("ad_quality_urls")) {
                                    pv1 pv1Var8 = pv1.a;
                                    int i18 = 0;
                                    for (Object obj7 : rj0Var.g()) {
                                        int i19 = i18 + 1;
                                        if (i18 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var8 = (rj0) obj7;
                                        rj0Var8.getClass();
                                        String strN17 = rj0Var8.n();
                                        strN17.getClass();
                                        Uri uri5 = Uri.parse(strN17);
                                        if (uri5 != null) {
                                            arrayList13 = arrayList23;
                                            arrayList13.add(uri5);
                                        } else {
                                            arrayList13 = arrayList23;
                                        }
                                        i18 = i19;
                                        arrayList23 = arrayList13;
                                    }
                                    arrayList5 = arrayList23;
                                    arrayList4 = arrayList22;
                                } else {
                                    arrayList4 = arrayList22;
                                    arrayList5 = arrayList23;
                                }
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -1078050970:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("video_complete_urls")) {
                                    pv1 pv1Var9 = pv1.a;
                                    int i20 = 0;
                                    for (Object obj8 : rj0Var.g()) {
                                        int i21 = i20 + 1;
                                        if (i20 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var9 = (rj0) obj8;
                                        rj0Var9.getClass();
                                        String strN18 = rj0Var9.n();
                                        strN18.getClass();
                                        Uri uri6 = Uri.parse(strN18);
                                        if (uri6 != null) {
                                            arrayList14 = arrayList31;
                                            arrayList14.add(uri6);
                                        } else {
                                            arrayList14 = arrayList31;
                                        }
                                        i20 = i21;
                                        arrayList31 = arrayList14;
                                    }
                                    arrayList6 = arrayList31;
                                    arrayList4 = arrayList22;
                                    arrayList5 = arrayList23;
                                    arrayList3 = arrayList37;
                                    arrayList2 = arrayList32;
                                    arrayList31 = arrayList6;
                                    arrayList23 = arrayList5;
                                    arrayList22 = arrayList4;
                                    arrayList37 = arrayList3;
                                    arrayList32 = arrayList2;
                                    arrayList34 = arrayList;
                                    k2Var2 = k2VarA;
                                    arrayList15 = arrayList15;
                                    arrayList20 = arrayList20;
                                    arrayList19 = arrayList19;
                                    h2VarC = h2VarC;
                                    str = str;
                                } else {
                                    arrayList4 = arrayList22;
                                    arrayList5 = arrayList23;
                                    arrayList6 = arrayList31;
                                    arrayList3 = arrayList37;
                                    arrayList2 = arrayList32;
                                    arrayList31 = arrayList6;
                                    arrayList23 = arrayList5;
                                    arrayList22 = arrayList4;
                                    arrayList37 = arrayList3;
                                    arrayList32 = arrayList2;
                                    arrayList34 = arrayList;
                                    k2Var2 = k2VarA;
                                    arrayList15 = arrayList15;
                                    arrayList20 = arrayList20;
                                    arrayList19 = arrayList19;
                                    h2VarC = h2VarC;
                                    str = str;
                                }
                                break;
                            case -1051269058:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("active_view")) {
                                    string = rj0Var.toString();
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -982608540:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("valid_from_timestamp")) {
                                    String strN19 = rj0Var.n();
                                    strN19.getClass();
                                    str8 = strN19;
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -972056451:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("ad_source_instance_id")) {
                                    String strN20 = rj0Var.n();
                                    strN20.getClass();
                                    str16 = strN20;
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -776859333:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("click_urls")) {
                                    pv1 pv1Var10 = pv1.a;
                                    int i22 = 0;
                                    for (Object obj9 : rj0Var.g()) {
                                        int i23 = i22 + 1;
                                        if (i22 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var10 = (rj0) obj9;
                                        rj0Var10.getClass();
                                        String strN21 = rj0Var10.n();
                                        strN21.getClass();
                                        Uri uri7 = Uri.parse(strN21);
                                        if (uri7 != null) {
                                            arrayList16.add(uri7);
                                        }
                                        i22 = i23;
                                    }
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -544216775:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("safe_browsing")) {
                                    ve3VarA = cg0.a(rj0Var.i());
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -437057161:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("imp_urls")) {
                                    pv1 pv1Var11 = pv1.a;
                                    int i24 = 0;
                                    for (Object obj10 : rj0Var.g()) {
                                        int i25 = i24 + 1;
                                        if (i24 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var11 = (rj0) obj10;
                                        rj0Var11.getClass();
                                        String strN22 = rj0Var11.n();
                                        strN22.getClass();
                                        Uri uri8 = Uri.parse(strN22);
                                        if (uri8 != null) {
                                            arrayList17.add(uri8);
                                        }
                                        i24 = i25;
                                    }
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -404433734:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("rtb_native_required_assets")) {
                                    wj0VarI = rj0Var.i();
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -404326515:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("render_timeout_ms")) {
                                    int i26 = qy.d;
                                    jT2 = b5.T(rj0Var.f(), syVar);
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -388807511:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("content_url")) {
                                    strN = rj0Var.n();
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -213449460:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("force_disable_hardware_acceleration")) {
                                    zC5 = rj0Var.c();
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -213424028:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("watermark")) {
                                    String strN23 = rj0Var.n();
                                    strN23.getClass();
                                    str10 = strN23;
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case -180214626:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("native_required_asset_viewability")) {
                                    zC3 = rj0Var.c();
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 3107:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("ad")) {
                                    of1 of1VarC = ku2.c(rj0Var.i(), mvVar);
                                    wj0 wj0Var8 = of1VarC.d;
                                    of1Var = of1VarC;
                                    z2 = (wj0Var8 == null || (mj0VarE = pv1.e(wj0Var8, "slots")) == null || mj0VarE.size() <= 0) ? false : true;
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 3355:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("id")) {
                                    String strN24 = rj0Var.n();
                                    strN24.getClass();
                                    str3 = strN24;
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 3076010:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("data")) {
                                    k51Var.a = rj0Var.i();
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 37109963:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("request_id")) {
                                    String strN25 = rj0Var.n();
                                    strN25.getClass();
                                    str4 = strN25;
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 63195984:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("render_test_label")) {
                                    zC12 = rj0Var.c();
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 107433883:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("qdata")) {
                                    String strN26 = rj0Var.n();
                                    strN26.getClass();
                                    str5 = strN26;
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 230323073:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("ad_load_urls")) {
                                    pv1 pv1Var12 = pv1.a;
                                    int i27 = 0;
                                    for (Object obj11 : rj0Var.g()) {
                                        int i28 = i27 + 1;
                                        if (i27 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var12 = (rj0) obj11;
                                        rj0Var12.getClass();
                                        String strN27 = rj0Var12.n();
                                        strN27.getClass();
                                        Uri uri9 = Uri.parse(strN27);
                                        if (uri9 != null) {
                                            arrayList18.add(uri9);
                                        }
                                        i27 = i28;
                                    }
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 418392395:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("is_closable_area_disabled")) {
                                    zC6 = rj0Var.c();
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 542250332:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("consent_form_action_identifier")) {
                                    iF2 = rj0Var.f();
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 549176928:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("presentation_error_timeout_ms")) {
                                    int i29 = qy.d;
                                    jT = b5.T(rj0Var.f(), syVar);
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 597473788:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("debug_dialog_string")) {
                                    String strN28 = rj0Var.n();
                                    strN28.getClass();
                                    str2 = strN28;
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 639133141:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("response_info_extras_override")) {
                                    wj0 wj0VarA = pv1.a(rj0Var);
                                    if (wj0VarA == null) {
                                        wj0VarA = new wj0();
                                    }
                                    wj0Var7 = wj0VarA;
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 754887508:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("container_sizes")) {
                                    pv1 pv1Var13 = pv1.a;
                                    int i30 = 0;
                                    for (Object obj12 : rj0Var.g()) {
                                        int i31 = i30 + 1;
                                        if (i30 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var13 = (rj0) obj12;
                                        rj0Var13.getClass();
                                        s2 s2VarD2 = lo2.d(rj0Var13.i());
                                        if (s2VarD2 != null) {
                                            arrayList28.add(s2VarD2);
                                        }
                                        i30 = i31;
                                    }
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 791122864:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("impression_type")) {
                                    LinkedHashMap linkedHashMap2 = h2.c;
                                    h2VarC = t12.c(rj0Var.f());
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 805095541:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("analytics_event_name_to_parameters_map")) {
                                    pv1 pv1Var14 = pv1.a;
                                    bundleB = pv1.b(rj0Var.i());
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 1010584092:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("transaction_id")) {
                                    String strN29 = rj0Var.n();
                                    strN29.getClass();
                                    str7 = strN29;
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 1100650276:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("rewards")) {
                                    rj0Var.getClass();
                                    ob3VarB = iw1.b(rj0Var);
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 1141602460:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("adapter_response_info_key")) {
                                    String strN30 = rj0Var.n();
                                    strN30.getClass();
                                    str11 = strN30;
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 1186014765:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("cache_hit_urls")) {
                                    pv1 pv1Var15 = pv1.a;
                                    int i32 = 0;
                                    for (Object obj13 : rj0Var.g()) {
                                        int i33 = i32 + 1;
                                        if (i32 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var14 = (rj0) obj13;
                                        rj0Var14.getClass();
                                        String strN31 = rj0Var14.n();
                                        strN31.getClass();
                                        Uri uri10 = Uri.parse(strN31);
                                        if (uri10 != null) {
                                            arrayList38.add(uri10);
                                        }
                                        i32 = i33;
                                    }
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 1303622534:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("preload_sort_value")) {
                                    d3 = rj0Var.d();
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 1320579560:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("base_creative_conversion_url")) {
                                    strN5 = rj0Var.n();
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 1321720943:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("allow_pub_owned_ad_view")) {
                                    zC20 = rj0Var.c();
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 1364100807:
                                str = str;
                                h2VarC = h2VarC;
                                arrayList = arrayList34;
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                if (str19.equals("recursive_request_parameters")) {
                                    wj0VarI4 = rj0Var.i();
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 1417446074:
                                arrayList = arrayList34;
                                if (str19.equals("persistent_cache_failed_result")) {
                                    wj0 wj0VarA2 = pv1.a(rj0Var);
                                    if (wj0VarA2 == null) {
                                        ht0Var = null;
                                    } else {
                                        int i34 = qy.d;
                                        ht0Var = new ht0(b5.U(pv1.g(wj0VarA2, "latency_ms"), syVar), new mt0(pv1.a(wj0VarA2, "error_message", str), pv1.a(wj0VarA2, "error_code", 0), pv1.a(wj0VarA2, "error_domain", "undefined")));
                                    }
                                    ht0Var2 = ht0Var;
                                } else {
                                    arrayList15 = arrayList15;
                                    arrayList19 = arrayList19;
                                    arrayList20 = arrayList20;
                                }
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 1422388341:
                                arrayList = arrayList34;
                                if (str19.equals("is_collapsible")) {
                                    zC7 = rj0Var.c();
                                }
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 1437255331:
                                arrayList = arrayList34;
                                if (str19.equals("ad_source_id")) {
                                    String strN32 = rj0Var.n();
                                    strN32.getClass();
                                    str14 = strN32;
                                }
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 1556932485:
                                arrayList = arrayList34;
                                if (str19.equals("post_click_lifecycle_monitoring_duration_ms")) {
                                    int i35 = qy.d;
                                    jT3 = b5.T(rj0Var.f(), syVar);
                                }
                                arrayList15 = arrayList15;
                                arrayList19 = arrayList19;
                                arrayList20 = arrayList20;
                                arrayList4 = arrayList22;
                                arrayList5 = arrayList23;
                                arrayList6 = arrayList31;
                                arrayList3 = arrayList37;
                                arrayList2 = arrayList32;
                                arrayList31 = arrayList6;
                                arrayList23 = arrayList5;
                                arrayList22 = arrayList4;
                                arrayList37 = arrayList3;
                                arrayList32 = arrayList2;
                                arrayList34 = arrayList;
                                k2Var2 = k2VarA;
                                arrayList15 = arrayList15;
                                arrayList20 = arrayList20;
                                arrayList19 = arrayList19;
                                h2VarC = h2VarC;
                                str = str;
                                break;
                            case 1565514205:
                                if (str19.equals("adapter_only_third_party_impression")) {
                                    zC19 = rj0Var.c();
                                }
                                break;
                            case 1637553475:
                                if (str19.equals("bid_response")) {
                                    String strN33 = rj0Var.n();
                                    strN33.getClass();
                                    str18 = strN33;
                                }
                                break;
                            case 1638957285:
                                if (str19.equals("video_start_urls")) {
                                    pv1 pv1Var16 = pv1.a;
                                    int i36 = 0;
                                    for (Object obj14 : rj0Var.g()) {
                                        int i37 = i36 + 1;
                                        if (i36 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var15 = (rj0) obj14;
                                        rj0Var15.getClass();
                                        String strN34 = rj0Var15.n();
                                        strN34.getClass();
                                        Uri uri11 = Uri.parse(strN34);
                                        if (uri11 != null) {
                                            arrayList19.add(uri11);
                                        }
                                        i36 = i37;
                                    }
                                }
                                break;
                            case 1686319423:
                                if (str19.equals("ad_network_class_name")) {
                                    String strN35 = rj0Var.n();
                                    strN35.getClass();
                                    str12 = strN35;
                                }
                                break;
                            case 1688341040:
                                if (str19.equals("video_reward_urls")) {
                                    pv1 pv1Var17 = pv1.a;
                                    int i38 = 0;
                                    for (Object obj15 : rj0Var.g()) {
                                        int i39 = i38 + 1;
                                        if (i38 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var16 = (rj0) obj15;
                                        rj0Var16.getClass();
                                        String strN36 = rj0Var16.n();
                                        strN36.getClass();
                                        Uri uri12 = Uri.parse(strN36);
                                        if (uri12 != null) {
                                            arrayList20.add(uri12);
                                        }
                                        i38 = i39;
                                    }
                                }
                                break;
                            case 1799285870:
                                if (str19.equals("use_third_party_container_height")) {
                                    zC15 = rj0Var.c();
                                }
                                break;
                            case 1839650832:
                                if (str19.equals("renderers")) {
                                    pv1 pv1Var18 = pv1.a;
                                    int i40 = 0;
                                    for (Object obj16 : rj0Var.g()) {
                                        int i41 = i40 + 1;
                                        if (i40 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var17 = (rj0) obj16;
                                        rj0Var17.getClass();
                                        String strN37 = rj0Var17.n();
                                        if (strN37 != null) {
                                            arrayList15.add(strN37);
                                        }
                                        i40 = i41;
                                    }
                                }
                                break;
                            case 1875425491:
                                if (str19.equals("is_analytics_logging_enabled")) {
                                    zC13 = rj0Var.c();
                                }
                                break;
                            case 2004337096:
                                if (str19.equals("recursive_signal_collection")) {
                                    mj0VarG = rj0Var.g();
                                }
                                break;
                            case 2068142375:
                                if (str19.equals("rule_line_external_id")) {
                                    String strN38 = rj0Var.n();
                                    strN38.getClass();
                                    str9 = strN38;
                                }
                                break;
                            case 2072888499:
                                if (str19.equals("manual_tracking_urls")) {
                                    pv1 pv1Var19 = pv1.a;
                                    int i42 = 0;
                                    for (Object obj17 : rj0Var.g()) {
                                        int i43 = i42 + 1;
                                        if (i42 < 0) {
                                            ln.k0();
                                            throw null;
                                        }
                                        rj0 rj0Var18 = (rj0) obj17;
                                        rj0Var18.getClass();
                                        String strN39 = rj0Var18.n();
                                        strN39.getClass();
                                        Uri uri13 = Uri.parse(strN39);
                                        if (uri13 != null) {
                                            arrayList34.add(uri13);
                                        }
                                        i42 = i43;
                                    }
                                }
                                break;
                            case 2075506442:
                                if (str19.equals("render_serially")) {
                                    zC11 = rj0Var.c();
                                }
                                break;
                            case 2117205836:
                                if (str19.equals("flow_control")) {
                                    zC16 = rj0Var.c();
                                }
                                break;
                            default:
                                break;
                        }
                    } else {
                        k2VarA = k2Var2;
                    }
                    arrayList = arrayList34;
                    arrayList15 = arrayList15;
                    arrayList19 = arrayList19;
                    arrayList20 = arrayList20;
                    arrayList4 = arrayList22;
                    arrayList5 = arrayList23;
                    arrayList6 = arrayList31;
                    arrayList3 = arrayList37;
                    arrayList2 = arrayList32;
                    arrayList31 = arrayList6;
                    arrayList23 = arrayList5;
                    arrayList22 = arrayList4;
                    arrayList37 = arrayList3;
                    arrayList32 = arrayList2;
                    arrayList34 = arrayList;
                    k2Var2 = k2VarA;
                    arrayList15 = arrayList15;
                    arrayList20 = arrayList20;
                    arrayList19 = arrayList19;
                    h2VarC = h2VarC;
                    str = str;
                }
                k2 k2Var3 = k2Var2;
                h2 h2Var2 = h2VarC;
                ArrayList arrayList39 = arrayList34;
                ArrayList arrayList40 = arrayList15;
                ArrayList arrayList41 = arrayList19;
                ArrayList arrayList42 = arrayList20;
                ArrayList arrayList43 = arrayList22;
                ArrayList arrayList44 = arrayList23;
                ArrayList arrayList45 = arrayList31;
                ArrayList arrayList46 = arrayList37;
                ArrayList arrayList47 = arrayList32;
                if (h2Var2 != h2.f) {
                    i3 = iB;
                    if (i3 != 4 || !zC19) {
                        k2Var = k2Var3;
                    }
                    arrayList47.replaceAll(new UnaryOperator() { // from class: a12
                        @Override // java.util.function.Function
                        public final Object apply(Object obj18) {
                            String str20 = (String) obj18;
                            str20.getClass();
                            List list2 = l2.L0;
                            return a92.i((wj0) k51Var.a, str20);
                        }
                    });
                    wj0 wj0Var9 = (wj0) k51Var.a;
                    bundleB.getClass();
                    return new l2(string, arrayList47, wj0Var9, str11, arrayList18, str12, arrayList33, str13, str14, str15, str16, i3, kdVarC, str17, zC20, zC, bundleB, str18, zC2, arrayList38, zC3, arrayList16, i2, strN, arrayList28, str2, wj0VarI2, zC4, wj0VarI3, arrayList43, arrayList44, zC5, str3, h2Var2, arrayList17, of1Var, str4, iD, zC6, zC7, zC8, zC9, zC10, arrayList39, arrayList35, mj2Var2, strN2, arrayList36, jT, arrayList46, str5, wj0VarI4, mj0VarG, arrayList40, zC11, zC12, jT2, str6, arrayList42, str7, str8, arrayList45, arrayList41, ob3VarB, wj0VarI, str9, ve3VarA, zC13, k2Var, zC14, zC15, str10, ze2VarC, xw3VarE, ys2VarC, pd2Var2, d3, iF, z2, zC16, jT3, strN3, strN4, strN5, wj0Var7, zC17, iF2, ht0Var2, zC18);
                }
                i3 = iB;
                k2Var = k2.g;
                arrayList47.replaceAll(new UnaryOperator() { // from class: a12
                    @Override // java.util.function.Function
                    public final Object apply(Object obj18) {
                        String str20 = (String) obj18;
                        str20.getClass();
                        List list2 = l2.L0;
                        return a92.i((wj0) k51Var.a, str20);
                    }
                });
                wj0 wj0Var10 = (wj0) k51Var.a;
                bundleB.getClass();
                return new l2(string, arrayList47, wj0Var10, str11, arrayList18, str12, arrayList33, str13, str14, str15, str16, i3, kdVarC, str17, zC20, zC, bundleB, str18, zC2, arrayList38, zC3, arrayList16, i2, strN, arrayList28, str2, wj0VarI2, zC4, wj0VarI3, arrayList43, arrayList44, zC5, str3, h2Var2, arrayList17, of1Var, str4, iD, zC6, zC7, zC8, zC9, zC10, arrayList39, arrayList35, mj2Var2, strN2, arrayList36, jT, arrayList46, str5, wj0VarI4, mj0VarG, arrayList40, zC11, zC12, jT2, str6, arrayList42, str7, str8, arrayList45, arrayList41, ob3VarB, wj0VarI, str9, ve3VarA, zC13, k2Var, zC14, zC15, str10, ze2VarC, xw3VarE, ys2VarC, pd2Var2, d3, iF, z2, zC16, jT3, strN3, strN4, strN5, wj0Var7, zC17, iF2, ht0Var2, zC18);
            } catch (Exception e2) {
                e = e2;
                ArrayList arrayList48 = vv0.c(e, e).s;
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getName();
                }
                arrayList48.add(message);
                return l2Var;
            }
        } catch (Exception e3) {
            e = e3;
            l2Var = null;
        }
    }

    public static r62 h(jd3 jd3Var, s24 s24Var, v62 v62Var, FrameLayout frameLayout, Map map, ImageView.ScaleType scaleType) throws IOException {
        jd3Var.getClass();
        s24Var.getClass();
        v62Var.getClass();
        scaleType.getClass();
        w31 w31Var = w31.k0;
        p10 p10Var = p10.a;
        if (p24.b().a == null) {
            dz2 dz2VarA = jd3.a(jd3Var, w31Var, p10Var, s24Var);
            try {
                r62 r62Var = new r62(v62Var.a(frameLayout, scaleType, map), v62Var.c(frameLayout), v62Var.b(frameLayout), v62Var.a(frameLayout), v62Var.a());
                dz2VarA.close();
                return r62Var;
            } catch (Throwable th) {
                try {
                    dz2VarA.b(th);
                    if (th instanceof de2) {
                        throw th;
                    }
                    if (!(th instanceof tk1) && !(th instanceof CancellationException)) {
                        dz2VarA.a(th);
                    }
                    if (th instanceof tk1) {
                        throw new n41(th);
                    }
                    if (th instanceof CancellationException) {
                        throw new a21(th);
                    }
                    if (th instanceof a31) {
                        throw th;
                    }
                    throw new f21(th);
                } catch (Throwable th2) {
                    try {
                        throw th2;
                    } catch (Throwable th3) {
                        lo2.g(dz2VarA, th2);
                        throw th3;
                    }
                }
            }
        }
        z14 z14VarA = p24.a(w31Var, p10Var, true);
        try {
            r62 r62Var2 = new r62(v62Var.a(frameLayout, scaleType, map), v62Var.c(frameLayout), v62Var.b(frameLayout), v62Var.a(frameLayout), v62Var.a());
            z14VarA.close();
            return r62Var2;
        } catch (Throwable th4) {
            try {
                z14VarA.b(th4);
                if (th4 instanceof de2) {
                    throw th4;
                }
                if (!(th4 instanceof tk1) && !(th4 instanceof CancellationException)) {
                    z14VarA.a(th4);
                }
                if (th4 instanceof tk1) {
                    throw new n41(th4);
                }
                if (th4 instanceof CancellationException) {
                    throw new a21(th4);
                }
                if (th4 instanceof a31) {
                    throw th4;
                }
                throw new f21(th4);
            } catch (Throwable th5) {
                try {
                    throw th5;
                } catch (Throwable th6) {
                    lo2.g(z14VarA, th5);
                    throw th6;
                }
            }
        }
    }

    public static String i(wj0 wj0Var, String str) {
        wj0Var.getClass();
        return l2.L0.contains(str) ? pv1.a(wj0Var, "class_name", str) : str;
    }

    public static final boolean j(Context context, String str) {
        context.getClass();
        return context.checkSelfPermission(str) == 0;
    }

    public static e5 k(Context context, int i2, int i3) {
        return new e5(i2, Math.max(Math.min(Math.max(100, A((i2 / 320.0f) * 100.0f)), Math.min(150, z(((double) b(context, i3)) * 0.2d))), 50), 28, null);
    }

    public static final int l(Context context) {
        context.getClass();
        if (j(context, "android.permission.READ_PHONE_STATE") || (Build.VERSION.SDK_INT >= 33 && j(context, "android.permission.READ_BASIC_PHONE_STATE"))) {
            return ((TelephonyManager) context.getSystemService(TelephonyManager.class)).getDataNetworkType();
        }
        return 0;
    }

    public static void m(String str, boolean z) {
        if (z) {
            return;
        }
        cw1.h(str);
    }

    public static void n(Handler handler) {
        Looper looperMyLooper = Looper.myLooper();
        if (looperMyLooper != handler.getLooper()) {
            String name = looperMyLooper != null ? looperMyLooper.getThread().getName() : "null current looper";
            String name2 = handler.getLooper().getThread().getName();
            StringBuilder sb = new StringBuilder(String.valueOf(name).length() + String.valueOf(name2).length() + 35 + 1);
            yw1.q(sb, "Must be called on ", name2, " thread, but got ", name);
            sb.append(".");
            throw new IllegalStateException(sb.toString());
        }
    }

    public static void o(String str) {
        if (TextUtils.isEmpty(str)) {
            cw1.h("Given String is empty or null");
        }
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
        x xVarW = x.w(gtVar);
        zk zkVar = new zk();
        zkVar.a = xVarW;
        cj1 cj1Var2 = null;
        if (xVarW.size() != 3) {
            cw1.h("sequence wrong size for a certificate");
            return null;
        }
        f fVarX = xVarW.x(0);
        if (fVarX instanceof cj1) {
            cj1Var2 = (cj1) fVarX;
        } else if (fVarX != null) {
            x xVarW2 = x.w(fVarX);
            cj1 cj1Var3 = new cj1();
            cj1Var3.a = xVarW2;
            if (xVarW2.x(0) instanceof eg) {
                m mVar2 = (m) m.c.f((eg) xVarW2.x(0), true);
                cj1Var3.b = mVar2;
                mVar = mVar2;
                i3 = 0;
            } else {
                mVar = m.e;
                cj1Var3.b = mVar;
            }
            if (mVar.v(0)) {
                z2 = false;
                z = true;
            } else if (cj1Var3.b.v(1)) {
                z = false;
                z2 = true;
            } else {
                if (!cj1Var3.b.v(2)) {
                    cj1.l("version number not recognised");
                    throw null;
                }
                z = false;
                z2 = false;
            }
            cj1Var3.c = m.u(xVarW2.x(i3 + 1));
            cj1Var3.d = o9.l(xVarW2.x(i3 + 2));
            ev1 ev1VarL = ev1.l(xVarW2.x(i3 + 3));
            cj1Var3.e = ev1VarL;
            if (ev1VarL.d.length == 0) {
                cj1.l("certificate issuer is an empty distinguished name");
                throw null;
            }
            f fVarX2 = xVarW2.x(i3 + 4);
            if (fVarX2 instanceof rp1) {
                rp1Var = (rp1) fVarX2;
            } else {
                rp1Var = fVarX2 != null ? new rp1(x.w(fVarX2)) : null;
            }
            cj1Var3.f = rp1Var;
            cj1Var3.g = ev1.l(xVarW2.x(i3 + 5));
            int i4 = i3 + 6;
            cj1Var3.h = th1.l(xVarW2.x(i4));
            int size = (xVarW2.size() - i4) - 1;
            if (size != 0 && z) {
                cj1.l("version 1 certificate contains extra data");
                throw null;
            }
            while (size > 0) {
                eg egVar = (eg) xVarW2.x(i4 + size);
                int i5 = egVar.c;
                a aVar = b.b;
                if (i5 == 1) {
                    cj1Var3.i = (b) aVar.f(egVar, false);
                } else if (i5 == 2) {
                    cj1Var3.j = (b) aVar.f(egVar, false);
                } else {
                    if (i5 != 3) {
                        cj1.l("Unknown tag encountered in structure: " + egVar.c);
                        throw null;
                    }
                    if (z2) {
                        cj1.l("version 2 certificate cannot contain extensions");
                        throw null;
                    }
                    cj1Var3.k = j30.l((x) x.b.f(egVar, true));
                }
                size--;
            }
            cj1Var2 = cj1Var3;
        }
        zkVar.b = cj1Var2;
        o9.l(xVarW.x(1));
        b.v(xVarW.x(2));
        return zkVar;
    }

    public static float v(MainForegroundService mainForegroundService) {
        SharedPreferences sharedPreferences = mainForegroundService.getSharedPreferences("indicator_settings", 0);
        float f2 = sharedPreferences.getFloat("indicator_alpha", 0.9f);
        int i2 = cn0.m;
        float fMax = Math.max(f2, ((i2 < 0 ? 0 : Math.min(i2, 3)) == 0 ? 50 : 0) / 100.0f);
        if (fMax != f2) {
            sharedPreferences.edit().putFloat("indicator_alpha", fMax).apply();
        }
        return fMax;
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
            if (!(objectVolatile2 instanceof co) || ((co) objectVolatile2).d == null) {
                unsafe.putIntVolatile(kkVar2, kk.f, 536870911);
                unsafe.putObjectVolatile(kkVar2, j3, k4.a);
                kkVar = kkVar2;
            } else {
                kkVar2.n();
            }
            if (kkVar != null) {
                return kkVar;
            }
        }
        return new kk(2, dqVar);
    }

    public static String y(File file) throws IOException {
        Charset charset = wl.a;
        charset.getClass();
        InputStreamReader inputStreamReader = new InputStreamReader(new FileInputStream(file), charset);
        try {
            StringWriter stringWriter = new StringWriter();
            char[] cArr = new char[8192];
            for (int i2 = inputStreamReader.read(cArr); i2 >= 0; i2 = inputStreamReader.read(cArr)) {
                stringWriter.write(cArr, 0, i2);
            }
            String string = stringWriter.toString();
            string.getClass();
            inputStreamReader.close();
            return string;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                lo2.g(inputStreamReader, th);
                throw th2;
            }
        }
    }

    public static int z(double d2) {
        if (Double.isNaN(d2)) {
            cw1.h("Cannot round NaN value.");
            return 0;
        }
        if (d2 > 2.147483647E9d) {
            return Integer.MAX_VALUE;
        }
        if (d2 < -2.147483648E9d) {
            return Integer.MIN_VALUE;
        }
        return (int) Math.round(d2);
    }

    public abstract long e();
}
