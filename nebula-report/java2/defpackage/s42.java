package defpackage;

import ads_mobile_sdk.ci;
import ads_mobile_sdk.d41;
import ads_mobile_sdk.g82;
import ads_mobile_sdk.gu;
import ads_mobile_sdk.is;
import ads_mobile_sdk.iz0;
import ads_mobile_sdk.k2;
import ads_mobile_sdk.m24;
import ads_mobile_sdk.o00;
import ads_mobile_sdk.o24;
import ads_mobile_sdk.p00;
import ads_mobile_sdk.p24;
import ads_mobile_sdk.pv1;
import ads_mobile_sdk.sa;
import ads_mobile_sdk.tr3;
import ads_mobile_sdk.z14;
import ads_mobile_sdk.z24;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.IBinder;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.lang.reflect.Method;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public abstract class s42 {
    public static final c7 a = new c7("RESUME_TOKEN", 27);
    public static final l01 b = new l01(qm0.class, new ql0(6));
    public static final j01 c = new j01("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", new ql0(7));
    public static final wk0 d = new wk0(pm0.class, new ql0(8));
    public static final uk0 e = new uk0("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey", new ql0(9));
    public static final c7 f = new c7("NO_THREAD_ELEMENTS", 27);
    public static final vn g = new vn(5);
    public static final vn h = new vn(6);
    public static final vn i = new vn(7);
    public static final jw1 j = new jw1(17);
    public static final cd2 k = new cd2(7);
    public static volatile long l = 3000;
    public static volatile long m = 30000;
    public static volatile int n = 3;
    public static volatile boolean o = true;
    public static volatile boolean p = true;

    public static qm0 A(wl0 wl0Var, c7 c7Var) {
        c7 c7Var2;
        c7 c7Var3 = c7.d0;
        c7 c7Var4 = c7.b0;
        c7 c7Var5 = c7.a0;
        c7 c7Var6 = c7.Z;
        c7 c7Var7 = c7.X;
        c7 c7Var8 = c7.Y;
        c7 c7Var9 = c7.W;
        try {
            zk0 A = al0.A();
            String y = wl0Var.x().y();
            A.e();
            ((al0) A.b).D(y);
            sj z = wl0Var.x().z();
            A.e();
            ((al0) A.b).E(z);
            xz0 xz0Var = xz0.e;
            A.e();
            ((al0) A.b).C(xz0Var);
            i01 z2 = z(((al0) A.b()).e(), r6.a);
            if (z2 instanceof r8) {
                c7Var2 = c7Var9;
            } else if (z2 instanceof hl) {
                c7Var2 = c7Var8;
            } else if (z2 instanceof vv1) {
                c7Var2 = c7Var7;
            } else if (z2 instanceof q7) {
                c7Var2 = c7Var6;
            } else if (z2 instanceof g8) {
                c7Var2 = c7Var5;
            } else if (z2 instanceof b9) {
                c7Var2 = c7Var4;
            } else {
                throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(String.valueOf(z2)));
            }
            if (c7Var != c7.k0) {
                if (c7Var != c7.m0) {
                    throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(c7Var)));
                }
            } else {
                c7Var3 = c7.c0;
            }
            String y2 = wl0Var.y();
            u6 u6Var = (u6) z2;
            if (y2 != null) {
                if (u6Var != null) {
                    if (!u6Var.a()) {
                        if ((c7Var2 == c7Var9 && (u6Var instanceof r8)) || ((c7Var2 == c7Var8 && (u6Var instanceof hl)) || ((c7Var2 == c7Var7 && (u6Var instanceof vv1)) || ((c7Var2 == c7Var6 && (u6Var instanceof q7)) || ((c7Var2 == c7Var5 && (u6Var instanceof g8)) || (c7Var2 == c7Var4 && (u6Var instanceof b9))))))) {
                            return new qm0(c7Var3, y2, c7Var2, u6Var);
                        }
                        throw new GeneralSecurityException(yw1.o("Cannot use parsing strategy ", c7Var2.b, " when new keys are picked according to ", String.valueOf(u6Var), "."));
                    }
                    cw1.v("dekParametersForNewKeys must not have ID Requirements");
                    return null;
                }
                cw1.v("dekParametersForNewKeys must be set");
                return null;
            }
            cw1.v("kekUri must be set");
            return null;
        } catch (GeneralSecurityException e2) {
            throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(String.valueOf(wl0Var.x())), e2);
        }
    }

    public static void B(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() != null && colorStateList != null && colorStateList.isStateful()) {
            int[] drawableState = textInputLayout.getDrawableState();
            int[] drawableState2 = checkableImageButton.getDrawableState();
            int length = drawableState.length;
            int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
            System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
            int colorForState = colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor());
            Drawable mutate = drawable.mutate();
            mutate.setTintList(ColorStateList.valueOf(colorForState));
            checkableImageButton.setImageDrawable(mutate);
        }
    }

    public static void C(String str) {
        th0.j.a().removeContentProviderExternal(str, (IBinder) null);
    }

    public static final void D(pq pqVar, Object obj) {
        if (obj != f) {
            if (obj instanceof ok1) {
                ok1 ok1Var = (ok1) obj;
                z24[] z24VarArr = ok1Var.c;
                int length = z24VarArr.length - 1;
                if (length < 0) {
                    return;
                }
                while (true) {
                    int i2 = length - 1;
                    z24 z24Var = z24VarArr[length];
                    z24Var.getClass();
                    z24Var.restoreThreadContext(pqVar, ok1Var.b[length]);
                    if (i2 >= 0) {
                        length = i2;
                    } else {
                        return;
                    }
                }
            } else {
                Object fold = pqVar.fold(null, h);
                fold.getClass();
                ((z24) fold).restoreThreadContext(pqVar, obj);
            }
        }
    }

    public static void E(Context context, String str, ac1 ac1Var) {
        h(ac1Var, cn0.m);
        ac1Var.b();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("en", ac1Var.a);
            jSONObject.put("area", ac1Var.b);
            jSONObject.put("smx", ac1Var.c);
            jSONObject.put("smy", ac1Var.d);
            jSONObject.put("acc", ac1Var.e);
            jSONObject.put("accEn", ac1Var.f);
            jSONObject.put("cl", ac1Var.g);
            jSONObject.put("ct", ac1Var.h);
            jSONObject.put("cr", ac1Var.i);
            jSONObject.put("cb", ac1Var.j);
        } catch (JSONException unused) {
        }
        context.getSharedPreferences("nebula_global_sensitivity_" + str, 0).edit().putString("data", jSONObject.toString()).apply();
    }

    public static wl0 F(qm0 qm0Var) {
        u6 u6Var = qm0Var.d;
        v21 v21Var = (v21) r6.a.d(v21.class);
        if (v21Var != null) {
            id d2 = v21Var.d(u6Var);
            zk0 A = al0.A();
            String str = (String) d2.c;
            A.e();
            ((al0) A.b).D(str);
            sj sjVar = (sj) d2.b;
            A.e();
            ((al0) A.b).E(sjVar);
            xz0 B = ku2.B((c7) d2.d);
            A.e();
            ((al0) A.b).C(B);
            try {
                al0 B2 = al0.B(((al0) A.b()).e(), g30.a());
                vl0 z = wl0.z();
                String str2 = qm0Var.b;
                z.e();
                ((wl0) z.b).C(str2);
                z.e();
                ((wl0) z.b).B(B2);
                return (wl0) z.b();
            } catch (xh0 e2) {
                throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e2);
            }
        }
        cw1.v("Provided configuration cannot be used to serialize in ProtoParametersFormat.");
        return null;
    }

    public static void G(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean z;
        boolean hasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z2 = false;
        int i2 = 1;
        if (onLongClickListener != null) {
            z = true;
        } else {
            z = false;
        }
        if (hasOnClickListeners || z) {
            z2 = true;
        }
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(hasOnClickListeners);
        checkableImageButton.setPressable(hasOnClickListeners);
        checkableImageButton.setLongClickable(z);
        if (!z2) {
            i2 = 2;
        }
        checkableImageButton.setImportantForAccessibility(i2);
    }

    public static int H(int i2) {
        String str;
        int y = i82.y(i2);
        if (y != 0) {
            int i3 = 1;
            if (y != 1) {
                i3 = 2;
                if (y != 2) {
                    i3 = 3;
                    if (y != 3) {
                        i3 = 4;
                        if (y != 4) {
                            if (y == 5) {
                                return 5;
                            }
                            switch (i2) {
                                case 1:
                                    str = "ENQUEUED";
                                    break;
                                case 2:
                                    str = "RUNNING";
                                    break;
                                case 3:
                                    str = "SUCCEEDED";
                                    break;
                                case 4:
                                    str = "FAILED";
                                    break;
                                case 5:
                                    str = "BLOCKED";
                                    break;
                                case 6:
                                    str = "CANCELLED";
                                    break;
                                default:
                                    str = "null";
                                    break;
                            }
                            cw1.i("Could not convert ", str, " to int");
                            return 0;
                        }
                    }
                }
            }
            return i3;
        }
        return 0;
    }

    public static void I(CheckableImageButton checkableImageButton, CharSequence charSequence) {
        if (!checkableImageButton.isFocusable()) {
            charSequence = null;
        }
        checkableImageButton.setTooltipText(charSequence);
    }

    public static final Object J(pq pqVar, Object obj) {
        if (obj == null) {
            obj = pqVar.fold(0, g);
            obj.getClass();
        }
        if (obj == 0) {
            return f;
        }
        if (obj instanceof Integer) {
            return pqVar.fold(new ok1(((Number) obj).intValue(), pqVar), i);
        }
        pqVar.getClass();
        sa saVar = ((z24) obj).a;
        o24 b2 = p24.b();
        m24 m24Var = new m24(p24.a(b2, (z14) saVar.a), b2.c);
        b2.c = saVar;
        return m24Var;
    }

    public static boolean K(byte b2) {
        if (b2 > -65) {
            return true;
        }
        return false;
    }

    public static k2 a(int i2) {
        k2 k2Var = (k2) k2.c.get(Integer.valueOf(i2));
        if (k2Var != null) {
            return k2Var;
        }
        throw new Exception("Invalid for value enum " + s42.class.getName() + ": " + i2);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:9:0x0086. Please report as an issue. */
    public static p00 b(wj0 wj0Var, iz0 iz0Var) {
        int i2;
        long j2;
        long j3;
        wj0 wj0Var2;
        wj0 wj0Var3;
        wj0 wj0Var4;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        wj0 wj0Var5;
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        long j4;
        wj0 wj0Var6;
        String str7;
        gu guVar;
        String str8;
        String str9;
        o00 o00Var;
        int i4;
        wj0 wj0Var7;
        wj0 wj0Var8;
        wj0 wj0Var9;
        ArrayList arrayList = new ArrayList();
        int i5 = qy.d;
        int i6 = 1;
        sy syVar = sy.SECONDS;
        long j5 = 0;
        long h2 = qy.h(0L, b5.T(1, syVar));
        wj0 wj0Var10 = new wj0();
        wj0 wj0Var11 = new wj0();
        wj0 wj0Var12 = new wj0();
        wj0 wj0Var13 = new wj0();
        if (wj0Var != null) {
            Iterator it = ((ho0) wj0Var.a.entrySet()).iterator();
            wj0 wj0Var14 = wj0Var13;
            String str10 = "";
            String str11 = str10;
            String str12 = str11;
            String str13 = str12;
            str5 = str13;
            String str14 = str5;
            String str15 = str14;
            int i7 = 0;
            gu guVar2 = null;
            boolean z4 = false;
            boolean z5 = false;
            wj0 wj0Var15 = null;
            boolean z6 = false;
            wj0 wj0Var16 = wj0Var11;
            wj0 wj0Var17 = wj0Var12;
            wj0 wj0Var18 = wj0Var10;
            long j6 = 0;
            while (((go0) it).hasNext()) {
                io0 b2 = ((go0) it).b();
                String str16 = (String) b2.getKey();
                rj0 rj0Var = (rj0) b2.getValue();
                if (str16 != null) {
                    switch (str16.hashCode()) {
                        case -2068795272:
                            i4 = i6;
                            if (str16.equals("is_persistent_ad_enabled")) {
                                z5 = rj0Var.c();
                                break;
                            }
                            break;
                        case -1934789405:
                            i4 = i6;
                            if (str16.equals("adRequestUrl")) {
                                str12 = rj0Var.n();
                                str12.getClass();
                                break;
                            }
                            break;
                        case -1664768712:
                            i4 = i6;
                            if (str16.equals("inspector_ad_transaction_extras")) {
                                wj0 a2 = pv1.a(rj0Var);
                                if (a2 == null) {
                                    try {
                                        wj0Var7 = (wj0) new md0().c(rj0Var.n(), new zn1(wj0.class));
                                    } catch (Exception e2) {
                                        ArrayList arrayList2 = yw1.g(e2).s;
                                        String message = e2.getMessage();
                                        if (message == null) {
                                            message = e2.getClass().getName();
                                        }
                                        arrayList2.add(message);
                                        wj0Var7 = null;
                                    }
                                    if (wj0Var7 != null) {
                                        wj0Var17 = wj0Var7;
                                        break;
                                    }
                                } else {
                                    wj0Var17 = a2;
                                    break;
                                }
                            }
                            break;
                        case -1620470467:
                            i4 = i6;
                            if (str16.equals("backend_query_id")) {
                                str15 = rj0Var.n();
                                str15.getClass();
                                break;
                            }
                            break;
                        case -1550155393:
                            i4 = i6;
                            if (str16.equals("nofill_urls")) {
                                pv1 pv1Var = pv1.a;
                                ArrayList arrayList3 = rj0Var.g().a;
                                int size = arrayList3.size();
                                int i8 = 0;
                                int i9 = 0;
                                while (i9 < size) {
                                    Object obj = arrayList3.get(i9);
                                    i9++;
                                    int i10 = i8 + 1;
                                    if (i8 >= 0) {
                                        rj0 rj0Var2 = (rj0) obj;
                                        rj0Var2.getClass();
                                        String n2 = rj0Var2.n();
                                        n2.getClass();
                                        Uri parse = Uri.parse(n2);
                                        if (parse != null) {
                                            arrayList.add(parse);
                                        }
                                        i8 = i10;
                                    } else {
                                        ln.k0();
                                        throw null;
                                    }
                                }
                                break;
                            }
                            break;
                        case -1076723292:
                            i4 = i6;
                            if (str16.equals("adapter_response_replacement_key")) {
                                str5 = rj0Var.n();
                                str5.getClass();
                                break;
                            }
                            break;
                        case -996058782:
                            i4 = i6;
                            if (str16.equals("adResponseHeaders")) {
                                wj0 a3 = pv1.a(rj0Var);
                                if (a3 == null) {
                                    try {
                                        wj0Var8 = (wj0) new md0().c(rj0Var.n(), new zn1(wj0.class));
                                    } catch (Exception e3) {
                                        ArrayList arrayList4 = yw1.g(e3).s;
                                        String message2 = e3.getMessage();
                                        if (message2 == null) {
                                            message2 = e3.getClass().getName();
                                        }
                                        arrayList4.add(message2);
                                        wj0Var8 = null;
                                    }
                                    if (wj0Var8 != null) {
                                        wj0Var14 = wj0Var8;
                                        break;
                                    }
                                } else {
                                    wj0Var14 = a3;
                                    break;
                                }
                            }
                            break;
                        case -878581970:
                            i4 = i6;
                            if (str16.equals("gws_query_id")) {
                                str10 = rj0Var.n();
                                str10.getClass();
                                break;
                            }
                            break;
                        case -729197079:
                            i4 = i6;
                            if (str16.equals("is_idless")) {
                                z4 = rj0Var.c();
                                break;
                            }
                            break;
                        case -644504941:
                            i4 = i6;
                            if (!str16.equals("max_parallel_renderers")) {
                                break;
                            } else {
                                i6 = rj0Var.f();
                            }
                        case -430112607:
                            i4 = i6;
                            if (str16.equals("throttle_configuration")) {
                                wj0Var15 = pv1.a(rj0Var);
                                break;
                            }
                            break;
                        case -46576386:
                            i4 = i6;
                            if (str16.equals("latency")) {
                                j6 = rj0Var.l();
                                break;
                            }
                            break;
                        case 532938054:
                            i4 = i6;
                            if (str16.equals("adResponseBody")) {
                                str14 = rj0Var.n();
                                str14.getClass();
                                break;
                            }
                            break;
                        case 864007346:
                            i4 = i6;
                            if (!str16.equals("public_error")) {
                                break;
                            } else {
                                rj0Var.getClass();
                                if (!(rj0Var instanceof vj0)) {
                                    try {
                                        pv1 pv1Var2 = pv1.a;
                                        guVar2 = new gu(rj0Var.i().u("code").f(), pv1.a(rj0Var.i(), "description"));
                                        break;
                                    } catch (Exception e4) {
                                        ArrayList arrayList5 = yw1.g(e4).s;
                                        String message3 = e4.getMessage();
                                        if (message3 == null) {
                                            message3 = e4.getClass().getName();
                                        }
                                        arrayList5.add(message3);
                                    }
                                }
                                i6 = i4;
                                guVar2 = null;
                            }
                        case 868720662:
                            i4 = i6;
                            if (str16.equals("response_info_extras")) {
                                wj0Var16 = rj0Var.i();
                                break;
                            }
                            break;
                        case 961728366:
                            i4 = i6;
                            if (str16.equals("adRequestPostBody")) {
                                str13 = rj0Var.n();
                                str13.getClass();
                                break;
                            }
                            break;
                        case 1128093708:
                            i4 = i6;
                            if (str16.equals("analytics_query_ad_event_id")) {
                                str11 = rj0Var.n();
                                str11.getClass();
                                break;
                            }
                            break;
                        case 1282999366:
                            i4 = i6;
                            if (str16.equals("refresh_load_delay_time_interval")) {
                                int i11 = qy.d;
                                h2 = b5.T(rj0Var.f(), syVar);
                                break;
                            }
                            break;
                        case 1474602697:
                            i4 = i6;
                            if (str16.equals("is_cross_process_ad_enabled")) {
                                z6 = rj0Var.c();
                                break;
                            }
                            break;
                        case 1676268331:
                            i4 = i6;
                            if (str16.equals("response_code")) {
                                i7 = rj0Var.f();
                                break;
                            }
                            break;
                        case 1722800622:
                            i4 = i6;
                            if (str16.equals("bidding_data")) {
                                wj0 a4 = pv1.a(rj0Var);
                                if (a4 == null) {
                                    try {
                                        wj0Var9 = (wj0) new md0().c(rj0Var.n(), new zn1(wj0.class));
                                    } catch (Exception e5) {
                                        ArrayList arrayList6 = yw1.g(e5).s;
                                        String message4 = e5.getMessage();
                                        if (message4 == null) {
                                            message4 = e5.getClass().getName();
                                        }
                                        arrayList6.add(message4);
                                        wj0Var9 = null;
                                    }
                                    if (wj0Var9 != null) {
                                        wj0Var18 = wj0Var9;
                                        break;
                                    }
                                } else {
                                    wj0Var18 = a4;
                                    break;
                                }
                            }
                            break;
                        case 1816824233:
                            if (!str16.equals("refresh_interval")) {
                                i4 = i6;
                                break;
                            } else {
                                int i12 = qy.d;
                                j5 = b5.T(rj0Var.f(), syVar);
                            }
                        default:
                            i4 = i6;
                            break;
                    }
                } else {
                    i4 = i6;
                }
                i6 = i4;
            }
            i2 = i6;
            j3 = j5;
            wj0Var6 = wj0Var18;
            str2 = str12;
            str = str13;
            guVar = guVar2;
            z = z4;
            z3 = z5;
            wj0Var2 = wj0Var16;
            str4 = str11;
            str6 = str15;
            i3 = i7;
            z2 = z6;
            wj0Var3 = wj0Var17;
            j4 = j6;
            str7 = str10;
            wj0Var4 = wj0Var14;
            j2 = h2;
            str3 = str14;
            wj0Var5 = wj0Var15;
        } else {
            i2 = 1;
            j2 = h2;
            j3 = 0;
            wj0Var2 = wj0Var11;
            wj0Var3 = wj0Var12;
            wj0Var4 = wj0Var13;
            str = "";
            str2 = str;
            str3 = str2;
            str4 = str3;
            str5 = str4;
            str6 = str5;
            wj0Var5 = null;
            z = false;
            i3 = 0;
            z2 = false;
            z3 = false;
            j4 = 0;
            wj0Var6 = wj0Var10;
            str7 = str6;
            guVar = null;
        }
        if (iz0Var != null) {
            str8 = str;
            str9 = str2;
            String str17 = (String) iz0Var.a("gads:fullscreen_on_show_trigger", "create", is.a$25);
            o00.b.getClass();
            o00Var = (o00) o00.c.get(str17);
            if (o00Var == null) {
                o00Var = o00.d;
            }
        } else {
            str8 = str;
            str9 = str2;
            o00Var = o00.d;
        }
        return new p00(str5, str8, str9, str3, wj0Var4, wj0Var6, guVar, str7, wj0Var3, z, j4, i2, arrayList, j3, j2, i3, wj0Var2, str4, z3, wj0Var5, z2, o00Var, str6);
    }

    public static final Integer c(wj0 wj0Var, String str) {
        int i2 = g82.h;
        try {
            wj0 m5a = pv1.m5a(wj0Var, str);
            if (m5a != null) {
                return Integer.valueOf(Color.rgb(m5a.u("r").f(), m5a.u("g").f(), m5a.u("b").f()));
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static final void d(wj0 wj0Var, d41 d41Var, tr3 tr3Var) {
        wj0Var.q(String.valueOf(d41Var.getNumber()), Long.valueOf(qy.e(tr3Var.a)));
    }

    public static void e(Throwable th, Throwable th2) {
        th.getClass();
        th2.getClass();
        if (th != th2) {
            Integer num = mi0.a;
            if (num != null && num.intValue() < 19) {
                Method method = z01.a;
                if (method != null) {
                    method.invoke(th, th2);
                    return;
                }
                return;
            }
            th.addSuppressed(th2);
        }
    }

    public static void f(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList != null && colorStateList.isStateful()) {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
                drawable.setTintList(ColorStateList.valueOf(colorStateList.getColorForState(copyOf, colorStateList.getDefaultColor())));
            } else {
                drawable.setTintList(colorStateList);
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0052, code lost:
    
        if (r2 == null) goto L48;
     */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static zp g(byte[] bArr) {
        Throwable th;
        ObjectInputStream objectInputStream;
        IOException e2;
        zp zpVar = new zp();
        if (bArr != null) {
            ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
            ObjectInputStream objectInputStream2 = null;
            try {
                try {
                    objectInputStream = new ObjectInputStream(byteArrayInputStream);
                    try {
                        for (int readInt = objectInputStream.readInt(); readInt > 0; readInt--) {
                            zpVar.a.add(new yp(objectInputStream.readBoolean(), Uri.parse(objectInputStream.readUTF())));
                        }
                    } catch (IOException e3) {
                        e2 = e3;
                        e2.printStackTrace();
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (0 != 0) {
                        try {
                            objectInputStream2.close();
                        } catch (IOException e4) {
                            e4.printStackTrace();
                        }
                    }
                    try {
                        byteArrayInputStream.close();
                        throw th;
                    } catch (IOException e5) {
                        e5.printStackTrace();
                        throw th;
                    }
                }
            } catch (IOException e6) {
                objectInputStream = null;
                e2 = e6;
            } catch (Throwable th3) {
                th = th3;
                if (0 != 0) {
                }
                byteArrayInputStream.close();
                throw th;
            }
            try {
                objectInputStream.close();
            } catch (IOException e7) {
                e7.printStackTrace();
            }
            try {
                byteArrayInputStream.close();
            } catch (IOException e8) {
                e8.printStackTrace();
            }
        }
        return zpVar;
    }

    public static boolean h(ac1 ac1Var, int i2) {
        boolean z;
        ac1Var.b();
        float f2 = eu.f(i2, ac1Var.c);
        if (f2 != ac1Var.c) {
            ac1Var.c = f2;
            z = true;
        } else {
            z = false;
        }
        float f3 = eu.f(i2, ac1Var.d);
        if (f3 != ac1Var.d) {
            ac1Var.d = f3;
            z = true;
        }
        if (i2 == 0 && ac1Var.f) {
            ac1Var.f = false;
            z = true;
        }
        float max = Math.max(2.0f, Math.min(20.0f, ac1Var.e));
        if (max != ac1Var.e) {
            ac1Var.e = max;
            return true;
        }
        return z;
    }

    public static byte[] i(byte[]... bArr) {
        int i2 = 0;
        for (byte[] bArr2 : bArr) {
            if (i2 <= Integer.MAX_VALUE - bArr2.length) {
                i2 += bArr2.length;
            } else {
                cw1.v("exceeded size limit");
                return null;
            }
        }
        byte[] bArr3 = new byte[i2];
        int i3 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, i3, bArr4.length);
            i3 += bArr4.length;
        }
        return bArr3;
    }

    public static ImageView.ScaleType j(int i2) {
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 != 5) {
                            if (i2 != 6) {
                                return ImageView.ScaleType.CENTER;
                            }
                            return ImageView.ScaleType.CENTER_INSIDE;
                        }
                        return ImageView.ScaleType.CENTER_CROP;
                    }
                    return ImageView.ScaleType.FIT_END;
                }
                return ImageView.ScaleType.FIT_CENTER;
            }
            return ImageView.ScaleType.FIT_START;
        }
        return ImageView.ScaleType.FIT_XY;
    }

    public static void k(long[] jArr, long[] jArr2, int i2) {
        int i3 = -i2;
        for (int i4 = 0; i4 < 10; i4++) {
            int i5 = (int) jArr[i4];
            jArr[i4] = i5 ^ ((((int) jArr2[i4]) ^ i5) & i3);
        }
    }

    public static float[] l(float[] fArr, int i2) {
        if (i2 >= 0) {
            int length = fArr.length;
            if (length >= 0) {
                int min = Math.min(i2, length);
                float[] fArr2 = new float[i2];
                System.arraycopy(fArr, 0, fArr2, 0, min);
                return fArr2;
            }
            throw new ArrayIndexOutOfBoundsException();
        }
        cw1.a();
        return null;
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:31:0x007a. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0096 A[Catch: NumberFormatException -> 0x00aa, LOOP:3: B:25:0x0068->B:35:0x0096, LOOP_END, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:35:0x0096, B:39:0x009c, B:44:0x00b1, B:56:0x00b4), top: B:21:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:35:0x0096, B:39:0x009c, B:44:0x00b1, B:56:0x00b4), top: B:21:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:35:0x0096, B:39:0x009c, B:44:0x00b1, B:56:0x00b4), top: B:21:0x0054 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d6 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static r01[] m(String str) {
        int i2;
        String trim;
        float[] fArr;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i5 < str.length()) {
            while (i5 < str.length()) {
                char charAt = str.charAt(i5);
                if ((charAt - 'Z') * (charAt - 'A') > 0) {
                    if ((charAt - 'z') * (charAt - 'a') > 0) {
                        continue;
                        i5++;
                    }
                }
                if (charAt != 'e' && charAt != 'E') {
                    trim = str.substring(i4, i5).trim();
                    if (!trim.isEmpty()) {
                        if (trim.charAt(i3) != 'z' && trim.charAt(i3) != 'Z') {
                            try {
                                float[] fArr2 = new float[trim.length()];
                                int length = trim.length();
                                int i6 = i3;
                                int i7 = 1;
                                while (i7 < length) {
                                    int i8 = i3;
                                    int i9 = i8;
                                    int i10 = i9;
                                    int i11 = i10;
                                    for (int i12 = i7; i12 < trim.length(); i12++) {
                                        char charAt2 = trim.charAt(i12);
                                        if (charAt2 != ' ') {
                                            if (charAt2 != 'E' && charAt2 != 'e') {
                                                switch (charAt2) {
                                                    case ',':
                                                        break;
                                                    case '-':
                                                        if (i12 != i7 && i8 == 0) {
                                                            i8 = 0;
                                                            i10 = 1;
                                                            i11 = 1;
                                                            break;
                                                        }
                                                        i8 = 0;
                                                        break;
                                                    case '.':
                                                        if (i9 == 0) {
                                                            i8 = 0;
                                                            i9 = 1;
                                                            break;
                                                        }
                                                        i8 = 0;
                                                        i10 = 1;
                                                        i11 = 1;
                                                        break;
                                                    default:
                                                        i8 = 0;
                                                        break;
                                                }
                                            } else {
                                                i8 = 1;
                                            }
                                            if (i10 == 0) {
                                                if (i7 < i12) {
                                                    fArr2[i6] = Float.parseFloat(trim.substring(i7, i12));
                                                    i6++;
                                                }
                                                if (i11 == 0) {
                                                    i7 = i12;
                                                } else {
                                                    i7 = i12 + 1;
                                                }
                                                i3 = 0;
                                            }
                                        }
                                        i8 = 0;
                                        i10 = 1;
                                        if (i10 == 0) {
                                        }
                                    }
                                    if (i7 < i12) {
                                    }
                                    if (i11 == 0) {
                                    }
                                    i3 = 0;
                                }
                                fArr = l(fArr2, i6);
                                i3 = 0;
                            } catch (NumberFormatException e2) {
                                cw1.p(yw1.n("error in parsing \"", trim, "\""), e2);
                                return null;
                            }
                        } else {
                            fArr = new float[i3];
                        }
                        arrayList.add(new r01(trim.charAt(i3), fArr));
                    }
                    i4 = i5;
                    i5++;
                    i3 = 0;
                }
                i5++;
            }
            trim = str.substring(i4, i5).trim();
            if (!trim.isEmpty()) {
            }
            i4 = i5;
            i5++;
            i3 = 0;
        }
        if (i5 - i4 == 1 && i4 < str.length()) {
            i2 = 0;
            arrayList.add(new r01(str.charAt(i4), new float[0]));
        } else {
            i2 = 0;
        }
        return (r01[]) arrayList.toArray(new r01[i2]);
    }

    public static Path n(String str) {
        Path path = new Path();
        try {
            y(m(str), path);
            return path;
        } catch (RuntimeException e2) {
            cw1.p("Error in parsing ".concat(str), e2);
            return null;
        }
    }

    public static ColorStateList o(Context context, va1 va1Var, int i2) {
        int resourceId;
        ColorStateList i3;
        TypedArray typedArray = (TypedArray) va1Var.c;
        if (typedArray.hasValue(i2) && (resourceId = typedArray.getResourceId(i2, 0)) != 0 && (i3 = eu.i(context, resourceId)) != null) {
            return i3;
        }
        return va1Var.f(i2);
    }

    public static ColorStateList p(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        ColorStateList i3;
        if (typedArray.hasValue(i2) && (resourceId = typedArray.getResourceId(i2, 0)) != 0 && (i3 = eu.i(context, resourceId)) != null) {
            return i3;
        }
        return typedArray.getColorStateList(i2);
    }

    public static int q(Context context, TypedArray typedArray, int i2, int i3) {
        TypedValue typedValue = new TypedValue();
        if (typedArray.getValue(i2, typedValue) && typedValue.type == 2) {
            TypedArray obtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
            int dimensionPixelSize = obtainStyledAttributes.getDimensionPixelSize(0, i3);
            obtainStyledAttributes.recycle();
            return dimensionPixelSize;
        }
        return typedArray.getDimensionPixelSize(i2, i3);
    }

    public static Drawable r(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        Drawable m2;
        if (typedArray.hasValue(i2) && (resourceId = typedArray.getResourceId(i2, 0)) != 0 && (m2 = ku2.m(context, resourceId)) != null) {
            return m2;
        }
        return typedArray.getDrawable(i2);
    }

    public static int s(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        cw1.h(yw1.l("Could not convert ", i2, " to BackoffPolicy"));
        return 0;
    }

    public static int t(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        if (i2 == 2) {
            return 3;
        }
        if (i2 == 3) {
            return 4;
        }
        if (i2 == 4) {
            return 5;
        }
        if (i2 == 5) {
            return 6;
        }
        cw1.h(yw1.l("Could not convert ", i2, " to NetworkType"));
        return 0;
    }

    public static int u(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        cw1.h(yw1.l("Could not convert ", i2, " to OutOfQuotaPolicy"));
        return 0;
    }

    public static int v(int i2) {
        if (i2 == 0) {
            return 1;
        }
        if (i2 == 1) {
            return 2;
        }
        if (i2 == 2) {
            return 3;
        }
        if (i2 == 3) {
            return 4;
        }
        if (i2 == 4) {
            return 5;
        }
        if (i2 == 5) {
            return 6;
        }
        cw1.h(yw1.l("Could not convert ", i2, " to State"));
        return 0;
    }

    public static boolean w(Context context) {
        if (context.getResources().getConfiguration().fontScale >= 1.3f) {
            return true;
        }
        return false;
    }

    public static ac1 x(Context context, String str) {
        String string = context.getSharedPreferences("nebula_global_sensitivity_" + str, 0).getString("data", null);
        ac1 ac1Var = new ac1();
        if (string != null) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                ac1Var.a = jSONObject.optBoolean("en", false);
                ac1Var.b = jSONObject.optInt("area", 1);
                ac1Var.c = (float) jSONObject.optDouble("smx", 1.2d);
                ac1Var.d = (float) jSONObject.optDouble("smy", 1.2d);
                ac1Var.e = (float) jSONObject.optDouble("acc", 7.0d);
                ac1Var.f = jSONObject.optBoolean("accEn", false);
                ac1Var.g = (float) jSONObject.optDouble("cl", ac1Var.g);
                ac1Var.h = (float) jSONObject.optDouble("ct", ac1Var.h);
                ac1Var.i = (float) jSONObject.optDouble("cr", ac1Var.i);
                ac1Var.j = (float) jSONObject.optDouble("cb", ac1Var.j);
            } catch (JSONException unused) {
            }
            if (h(ac1Var, cn0.m)) {
                E(context, str, ac1Var);
            }
        }
        return ac1Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void y(r01[] r01VarArr, Path path) {
        int i2;
        float[] fArr;
        int i3;
        r01 r01Var;
        int i4;
        char c2;
        boolean z;
        boolean z2;
        float f2;
        float f3;
        r01 r01Var2;
        boolean z3;
        boolean z4;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        r01[] r01VarArr2 = r01VarArr;
        Path path2 = path;
        float[] fArr2 = new float[6];
        int length = r01VarArr2.length;
        int i5 = 0;
        int i6 = 0;
        char c3 = 'm';
        while (i6 < length) {
            r01 r01Var3 = r01VarArr2[i6];
            char c4 = r01Var3.a;
            float[] fArr3 = r01Var3.b;
            float f12 = fArr2[i5];
            float f13 = fArr2[1];
            float f14 = fArr2[2];
            float f15 = fArr2[3];
            float f16 = fArr2[4];
            int i7 = i5;
            float f17 = fArr2[5];
            switch (c4) {
                case 'A':
                case ci.H0 /* 97 */:
                    i2 = 7;
                    break;
                case 'C':
                case ci.R0 /* 99 */:
                    i2 = 6;
                    break;
                case 'H':
                case 'V':
                case ci.V0 /* 104 */:
                case 'v':
                    i2 = 1;
                    break;
                case 'Q':
                case 'S':
                case 'q':
                case 's':
                    i2 = 4;
                    break;
                case 'Z':
                case 'z':
                    path2.close();
                    path2.moveTo(f16, f17);
                    f12 = f16;
                    f14 = f12;
                    f13 = f17;
                    f15 = f13;
                    break;
            }
            i2 = 2;
            float f18 = f16;
            float f19 = f17;
            float f20 = f12;
            float f21 = f13;
            int i8 = i7;
            while (i8 < fArr3.length) {
                if (c4 != 'A') {
                    if (c4 != 'C') {
                        if (c4 != 'H') {
                            if (c4 != 'Q') {
                                if (c4 != 'V') {
                                    if (c4 != 'a') {
                                        if (c4 != 'c') {
                                            if (c4 != 'h') {
                                                if (c4 != 'q') {
                                                    if (c4 != 'v') {
                                                        if (c4 != 'L') {
                                                            if (c4 != 'M') {
                                                                if (c4 != 'S') {
                                                                    if (c4 != 'T') {
                                                                        if (c4 != 'l') {
                                                                            if (c4 != 'm') {
                                                                                if (c4 != 's') {
                                                                                    if (c4 != 't') {
                                                                                        fArr = fArr3;
                                                                                        i3 = i8;
                                                                                        r01Var = r01Var3;
                                                                                        f3 = f20;
                                                                                    } else {
                                                                                        if (c3 != 'q' && c3 != 't' && c3 != 'Q' && c3 != 'T') {
                                                                                            f11 = 0.0f;
                                                                                            f10 = 0.0f;
                                                                                        } else {
                                                                                            f10 = f20 - f14;
                                                                                            f11 = f21 - f15;
                                                                                        }
                                                                                        int i9 = i8 + 1;
                                                                                        path2.rQuadTo(f10, f11, fArr3[i8], fArr3[i9]);
                                                                                        float f22 = f10 + f20;
                                                                                        float f23 = f11 + f21;
                                                                                        float f24 = f20 + fArr3[i8];
                                                                                        f21 += fArr3[i9];
                                                                                        f15 = f23;
                                                                                        fArr = fArr3;
                                                                                        i3 = i8;
                                                                                        r01Var = r01Var3;
                                                                                        f3 = f24;
                                                                                        f14 = f22;
                                                                                    }
                                                                                    f2 = f21;
                                                                                } else {
                                                                                    if (c3 != 'c' && c3 != 's' && c3 != 'C' && c3 != 'S') {
                                                                                        f9 = 0.0f;
                                                                                        f8 = 0.0f;
                                                                                    } else {
                                                                                        f8 = f21 - f15;
                                                                                        f9 = f20 - f14;
                                                                                    }
                                                                                    int i10 = i8;
                                                                                    int i11 = i10 + 1;
                                                                                    int i12 = i10 + 2;
                                                                                    int i13 = i10 + 3;
                                                                                    fArr = fArr3;
                                                                                    i3 = i10;
                                                                                    path2.rCubicTo(f9, f8, fArr3[i10], fArr3[i11], fArr3[i12], fArr3[i13]);
                                                                                    f4 = fArr[i3] + f20;
                                                                                    f5 = fArr[i11] + f21;
                                                                                    f20 += fArr[i12];
                                                                                    f6 = fArr[i13];
                                                                                }
                                                                            } else {
                                                                                fArr = fArr3;
                                                                                i3 = i8;
                                                                                float f25 = fArr[i3];
                                                                                f20 += f25;
                                                                                float f26 = fArr[i3 + 1];
                                                                                f21 += f26;
                                                                                if (i3 > 0) {
                                                                                    path2.rLineTo(f25, f26);
                                                                                } else {
                                                                                    path2.rMoveTo(f25, f26);
                                                                                    r01Var = r01Var3;
                                                                                    f3 = f20;
                                                                                    f18 = f3;
                                                                                    f2 = f21;
                                                                                    f19 = f2;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            fArr = fArr3;
                                                                            i3 = i8;
                                                                            int i14 = i3 + 1;
                                                                            path2.rLineTo(fArr[i3], fArr[i14]);
                                                                            f20 += fArr[i3];
                                                                            f7 = fArr[i14];
                                                                        }
                                                                    } else {
                                                                        fArr = fArr3;
                                                                        i3 = i8;
                                                                        if (c3 == 'q' || c3 == 't' || c3 == 'Q' || c3 == 'T') {
                                                                            f20 = (f20 * 2.0f) - f14;
                                                                            f21 = (f21 * 2.0f) - f15;
                                                                        }
                                                                        int i15 = i3 + 1;
                                                                        path2.quadTo(f20, f21, fArr[i3], fArr[i15]);
                                                                        f3 = fArr[i3];
                                                                        f2 = fArr[i15];
                                                                        r01Var = r01Var3;
                                                                        f14 = f20;
                                                                        f15 = f21;
                                                                    }
                                                                    i4 = i6;
                                                                    c2 = c4;
                                                                } else {
                                                                    fArr = fArr3;
                                                                    i3 = i8;
                                                                    if (c3 == 'c' || c3 == 's' || c3 == 'C' || c3 == 'S') {
                                                                        f20 = (f20 * 2.0f) - f14;
                                                                        f21 = (f21 * 2.0f) - f15;
                                                                    }
                                                                    float f27 = f20;
                                                                    float f28 = f21;
                                                                    int i16 = i3 + 1;
                                                                    int i17 = i3 + 2;
                                                                    int i18 = i3 + 3;
                                                                    path2.cubicTo(f27, f28, fArr[i3], fArr[i16], fArr[i17], fArr[i18]);
                                                                    float f29 = fArr[i3];
                                                                    f14 = f29;
                                                                    f15 = fArr[i16];
                                                                    f3 = fArr[i17];
                                                                    f2 = fArr[i18];
                                                                }
                                                            } else {
                                                                fArr = fArr3;
                                                                i3 = i8;
                                                                f3 = fArr[i3];
                                                                f2 = fArr[i3 + 1];
                                                                if (i3 > 0) {
                                                                    path2.lineTo(f3, f2);
                                                                } else {
                                                                    path2.moveTo(f3, f2);
                                                                    f18 = f3;
                                                                    f19 = f2;
                                                                }
                                                            }
                                                        } else {
                                                            fArr = fArr3;
                                                            i3 = i8;
                                                            int i19 = i3 + 1;
                                                            path2.lineTo(fArr[i3], fArr[i19]);
                                                            f3 = fArr[i3];
                                                            f2 = fArr[i19];
                                                        }
                                                        i4 = i6;
                                                        r01Var = r01Var3;
                                                        c2 = c4;
                                                    } else {
                                                        fArr = fArr3;
                                                        i3 = i8;
                                                        path2.rLineTo(0.0f, fArr[i3]);
                                                        f7 = fArr[i3];
                                                    }
                                                    f21 += f7;
                                                } else {
                                                    fArr = fArr3;
                                                    i3 = i8;
                                                    int i20 = i3 + 1;
                                                    int i21 = i3 + 2;
                                                    int i22 = i3 + 3;
                                                    path2.rQuadTo(fArr[i3], fArr[i20], fArr[i21], fArr[i22]);
                                                    f4 = fArr[i3] + f20;
                                                    f5 = fArr[i20] + f21;
                                                    f20 += fArr[i21];
                                                    f6 = fArr[i22];
                                                }
                                                f21 += f6;
                                                f14 = f4;
                                                f15 = f5;
                                            } else {
                                                fArr = fArr3;
                                                i3 = i8;
                                                path2.rLineTo(fArr[i3], 0.0f);
                                                f20 += fArr[i3];
                                            }
                                        } else {
                                            fArr = fArr3;
                                            i3 = i8;
                                            int i23 = i3 + 2;
                                            int i24 = i3 + 3;
                                            int i25 = i3 + 4;
                                            int i26 = i3 + 5;
                                            path2.rCubicTo(fArr[i3], fArr[i3 + 1], fArr[i23], fArr[i24], fArr[i25], fArr[i26]);
                                            float f30 = fArr[i23] + f20;
                                            float f31 = fArr[i24] + f21;
                                            f20 += fArr[i25];
                                            f21 += fArr[i26];
                                            f14 = f30;
                                            f15 = f31;
                                        }
                                        r01Var = r01Var3;
                                        f3 = f20;
                                        f2 = f21;
                                        i4 = i6;
                                        c2 = c4;
                                    } else {
                                        fArr = fArr3;
                                        i3 = i8;
                                        int i27 = i3 + 5;
                                        float f32 = fArr[i27] + f20;
                                        int i28 = i3 + 6;
                                        float f33 = fArr[i28] + f21;
                                        float f34 = fArr[i3];
                                        float f35 = fArr[i3 + 1];
                                        float f36 = fArr[i3 + 2];
                                        if (fArr[i3 + 3] != 0.0f) {
                                            r01Var2 = r01Var3;
                                            z3 = 1;
                                        } else {
                                            r01Var2 = r01Var3;
                                            z3 = i7;
                                        }
                                        r01Var = r01Var2;
                                        float f37 = f20;
                                        c2 = c4;
                                        if (fArr[i3 + 4] != 0.0f) {
                                            z4 = 1;
                                        } else {
                                            z4 = i7;
                                        }
                                        float f38 = f21;
                                        i4 = i6;
                                        r01.a(path, f37, f38, f32, f33, f34, f35, f36, z3, z4);
                                        f3 = f37 + fArr[i27];
                                        f2 = f38 + fArr[i28];
                                        f14 = f3;
                                        f15 = f2;
                                    }
                                } else {
                                    fArr = fArr3;
                                    i3 = i8;
                                    i4 = i6;
                                    r01Var = r01Var3;
                                    f3 = f20;
                                    c2 = c4;
                                    path2.lineTo(f3, fArr[i3]);
                                    f2 = fArr[i3];
                                }
                            } else {
                                fArr = fArr3;
                                i3 = i8;
                                i4 = i6;
                                r01Var = r01Var3;
                                c2 = c4;
                                int i29 = i3 + 1;
                                int i30 = i3 + 2;
                                int i31 = i3 + 3;
                                path2.quadTo(fArr[i3], fArr[i29], fArr[i30], fArr[i31]);
                                float f39 = fArr[i3];
                                float f40 = fArr[i29];
                                float f41 = fArr[i30];
                                float f42 = fArr[i31];
                                f14 = f39;
                                f15 = f40;
                                f3 = f41;
                                f2 = f42;
                            }
                        } else {
                            fArr = fArr3;
                            i3 = i8;
                            r01Var = r01Var3;
                            c2 = c4;
                            f2 = f21;
                            i4 = i6;
                            path2.lineTo(fArr[i3], f2);
                            f3 = fArr[i3];
                        }
                    } else {
                        fArr = fArr3;
                        i3 = i8;
                        i4 = i6;
                        r01Var = r01Var3;
                        c2 = c4;
                        int i32 = i3 + 2;
                        int i33 = i3 + 3;
                        int i34 = i3 + 4;
                        int i35 = i3 + 5;
                        path2.cubicTo(fArr[i3], fArr[i3 + 1], fArr[i32], fArr[i33], fArr[i34], fArr[i35]);
                        float f43 = fArr[i34];
                        float f44 = fArr[i35];
                        f14 = fArr[i32];
                        f15 = fArr[i33];
                        f2 = f44;
                        f3 = f43;
                    }
                } else {
                    fArr = fArr3;
                    i3 = i8;
                    r01Var = r01Var3;
                    float f45 = f20;
                    float f46 = f21;
                    i4 = i6;
                    c2 = c4;
                    int i36 = i3 + 5;
                    float f47 = fArr[i36];
                    int i37 = i3 + 6;
                    float f48 = fArr[i37];
                    float f49 = fArr[i3];
                    float f50 = fArr[i3 + 1];
                    float f51 = fArr[i3 + 2];
                    if (fArr[i3 + 3] != 0.0f) {
                        z = 1;
                    } else {
                        z = i7;
                    }
                    if (fArr[i3 + 4] != 0.0f) {
                        z2 = 1;
                    } else {
                        z2 = i7;
                    }
                    r01.a(path, f45, f46, f47, f48, f49, f50, f51, z, z2);
                    f14 = fArr[i36];
                    f2 = fArr[i37];
                    f15 = f2;
                    f3 = f14;
                }
                i8 = i3 + i2;
                path2 = path;
                r01Var3 = r01Var;
                c4 = c2;
                i6 = i4;
                f20 = f3;
                f21 = f2;
                c3 = c4;
                fArr3 = fArr;
            }
            fArr2[i7] = f20;
            fArr2[1] = f21;
            fArr2[2] = f14;
            fArr2[3] = f15;
            fArr2[4] = f18;
            fArr2[5] = f19;
            c3 = r01Var3.a;
            i6++;
            r01VarArr2 = r01VarArr;
            path2 = path;
            i5 = i7;
        }
    }

    public static i01 z(byte[] bArr, ap apVar) {
        v21 v21Var = (v21) apVar.d(v21.class);
        if (v21Var != null) {
            try {
                al0 B = al0.B(bArr, g30.a());
                return v21Var.c(id.q(B.y(), ku2.l(B.x()), B.z()));
            } catch (IOException e2) {
                throw new GeneralSecurityException("Failed to parse proto", e2);
            }
        }
        cw1.v("Provided configuration cannot be used to parse ProtoParametersFormat.");
        return null;
    }
}
