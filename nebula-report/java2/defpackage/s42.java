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

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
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

    public static qm0 A(wl0 wl0Var, c7 c7Var) throws GeneralSecurityException {
        c7 c7Var2;
        c7 c7Var3 = c7.d0;
        c7 c7Var4 = c7.b0;
        c7 c7Var5 = c7.a0;
        c7 c7Var6 = c7.Z;
        c7 c7Var7 = c7.X;
        c7 c7Var8 = c7.Y;
        c7 c7Var9 = c7.W;
        try {
            zk0 zk0VarA = al0.A();
            String strY = wl0Var.x().y();
            zk0VarA.e();
            ((al0) zk0VarA.b).D(strY);
            sj sjVarZ = wl0Var.x().z();
            zk0VarA.e();
            ((al0) zk0VarA.b).E(sjVarZ);
            xz0 xz0Var = xz0.e;
            zk0VarA.e();
            ((al0) zk0VarA.b).C(xz0Var);
            i01 i01VarZ = z(((al0) zk0VarA.b()).e(), r6.a);
            if (i01VarZ instanceof r8) {
                c7Var2 = c7Var9;
            } else if (i01VarZ instanceof hl) {
                c7Var2 = c7Var8;
            } else if (i01VarZ instanceof vv1) {
                c7Var2 = c7Var7;
            } else if (i01VarZ instanceof q7) {
                c7Var2 = c7Var6;
            } else if (i01VarZ instanceof g8) {
                c7Var2 = c7Var5;
            } else {
                if (!(i01VarZ instanceof b9)) {
                    throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(String.valueOf(i01VarZ)));
                }
                c7Var2 = c7Var4;
            }
            if (c7Var == c7.k0) {
                c7Var3 = c7.c0;
            } else if (c7Var != c7.m0) {
                throw new GeneralSecurityException("Unable to parse OutputPrefixType: ".concat(String.valueOf(c7Var)));
            }
            String strY2 = wl0Var.y();
            u6 u6Var = (u6) i01VarZ;
            if (strY2 == null) {
                cw1.v("kekUri must be set");
                return null;
            }
            if (u6Var == null) {
                cw1.v("dekParametersForNewKeys must be set");
                return null;
            }
            if (u6Var.a()) {
                cw1.v("dekParametersForNewKeys must not have ID Requirements");
                return null;
            }
            if ((c7Var2 == c7Var9 && (u6Var instanceof r8)) || ((c7Var2 == c7Var8 && (u6Var instanceof hl)) || ((c7Var2 == c7Var7 && (u6Var instanceof vv1)) || ((c7Var2 == c7Var6 && (u6Var instanceof q7)) || ((c7Var2 == c7Var5 && (u6Var instanceof g8)) || (c7Var2 == c7Var4 && (u6Var instanceof b9))))))) {
                return new qm0(c7Var3, strY2, c7Var2, u6Var);
            }
            throw new GeneralSecurityException(yw1.o("Cannot use parsing strategy ", c7Var2.b, " when new keys are picked according to ", String.valueOf(u6Var), "."));
        } catch (GeneralSecurityException e2) {
            throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(String.valueOf(wl0Var.x())), e2);
        }
    }

    public static void B(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() == null || colorStateList == null || !colorStateList.isStateful()) {
            return;
        }
        int[] drawableState = textInputLayout.getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
        int colorForState = colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor());
        Drawable drawableMutate = drawable.mutate();
        drawableMutate.setTintList(ColorStateList.valueOf(colorForState));
        checkableImageButton.setImageDrawable(drawableMutate);
    }

    public static void C(String str) {
        th0.j.a().removeContentProviderExternal(str, (IBinder) null);
    }

    public static final void D(pq pqVar, Object obj) {
        if (obj == f) {
            return;
        }
        if (!(obj instanceof ok1)) {
            Object objFold = pqVar.fold(null, h);
            objFold.getClass();
            ((z24) objFold).restoreThreadContext(pqVar, obj);
            return;
        }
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
            if (i2 < 0) {
                return;
            } else {
                length = i2;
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
        if (v21Var == null) {
            cw1.v("Provided configuration cannot be used to serialize in ProtoParametersFormat.");
            return null;
        }
        id idVarD = v21Var.d(u6Var);
        zk0 zk0VarA = al0.A();
        String str = (String) idVarD.c;
        zk0VarA.e();
        ((al0) zk0VarA.b).D(str);
        sj sjVar = (sj) idVarD.b;
        zk0VarA.e();
        ((al0) zk0VarA.b).E(sjVar);
        xz0 xz0VarB = ku2.B((c7) idVarD.d);
        zk0VarA.e();
        ((al0) zk0VarA.b).C(xz0VarB);
        try {
            al0 al0VarB = al0.B(((al0) zk0VarA.b()).e(), g30.a());
            vl0 vl0VarZ = wl0.z();
            String str2 = qm0Var.b;
            vl0VarZ.e();
            ((wl0) vl0VarZ.b).C(str2);
            vl0VarZ.e();
            ((wl0) vl0VarZ.b).B(al0VarB);
            return (wl0) vl0VarZ.b();
        } catch (xh0 e2) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e2);
        }
    }

    public static void G(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean zHasOnClickListeners = checkableImageButton.hasOnClickListeners();
        boolean z = onLongClickListener != null;
        boolean z2 = zHasOnClickListeners || z;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(zHasOnClickListeners);
        checkableImageButton.setPressable(zHasOnClickListeners);
        checkableImageButton.setLongClickable(z);
        checkableImageButton.setImportantForAccessibility(z2 ? 1 : 2);
    }

    public static int H(int i2) {
        String str;
        int iY = i82.y(i2);
        if (iY == 0) {
            return 0;
        }
        int i3 = 1;
        if (iY != 1) {
            i3 = 2;
            if (iY != 2) {
                i3 = 3;
                if (iY != 3) {
                    i3 = 4;
                    if (iY != 4) {
                        if (iY == 5) {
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
        o24 o24VarB = p24.b();
        m24 m24Var = new m24(p24.a(o24VarB, (z14) saVar.a), o24VarB.c);
        o24VarB.c = saVar;
        return m24Var;
    }

    public static boolean K(byte b2) {
        return b2 > -65;
    }

    public static k2 a(int i2) {
        k2 k2Var = (k2) k2.c.get(Integer.valueOf(i2));
        if (k2Var != null) {
            return k2Var;
        }
        throw new Exception("Invalid for value enum " + s42.class.getName() + ": " + i2);
    }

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
        String strN;
        String str5;
        wj0 wj0Var5;
        boolean z;
        int i3;
        boolean z2;
        boolean z3;
        long j4;
        wj0 wj0Var6;
        String str6;
        gu guVar;
        String str7;
        String str8;
        o00 o00Var;
        int i4;
        wj0 wj0Var7;
        wj0 wj0Var8;
        wj0 wj0Var9;
        ArrayList arrayList = new ArrayList();
        int i5 = qy.d;
        int iF = 1;
        sy syVar = sy.SECONDS;
        long jT = 0;
        long jH = qy.h(0L, b5.T(1, syVar));
        wj0 wj0Var10 = new wj0();
        wj0 wj0Var11 = new wj0();
        wj0 wj0Var12 = new wj0();
        wj0 wj0Var13 = new wj0();
        if (wj0Var != null) {
            Iterator it = ((ho0) wj0Var.a.entrySet()).iterator();
            wj0 wj0Var14 = wj0Var13;
            String strN2 = "";
            String strN3 = strN2;
            String strN4 = strN3;
            String strN5 = strN4;
            strN = strN5;
            String strN6 = strN;
            String strN7 = strN6;
            int iF2 = 0;
            gu guVar2 = null;
            boolean zC = false;
            boolean zC2 = false;
            wj0 wj0VarA = null;
            boolean zC3 = false;
            wj0 wj0VarI = wj0Var11;
            wj0 wj0Var15 = wj0Var12;
            wj0 wj0Var16 = wj0Var10;
            long jL = 0;
            while (((go0) it).hasNext()) {
                io0 io0VarB = ((go0) it).b();
                String str9 = (String) io0VarB.getKey();
                rj0 rj0Var = (rj0) io0VarB.getValue();
                if (str9 != null) {
                    switch (str9.hashCode()) {
                        case -2068795272:
                            i4 = iF;
                            if (str9.equals("is_persistent_ad_enabled")) {
                                zC2 = rj0Var.c();
                            }
                            break;
                        case -1934789405:
                            i4 = iF;
                            if (str9.equals("adRequestUrl")) {
                                strN4 = rj0Var.n();
                                strN4.getClass();
                            }
                            break;
                        case -1664768712:
                            i4 = iF;
                            if (str9.equals("inspector_ad_transaction_extras")) {
                                wj0 wj0VarA2 = pv1.a(rj0Var);
                                if (wj0VarA2 != null) {
                                    wj0Var15 = wj0VarA2;
                                } else {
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
                                        wj0Var15 = wj0Var7;
                                    }
                                }
                            }
                            break;
                        case -1620470467:
                            i4 = iF;
                            if (str9.equals("backend_query_id")) {
                                strN7 = rj0Var.n();
                                strN7.getClass();
                            }
                            break;
                        case -1550155393:
                            i4 = iF;
                            if (str9.equals("nofill_urls")) {
                                pv1 pv1Var = pv1.a;
                                ArrayList arrayList3 = rj0Var.g().a;
                                int size = arrayList3.size();
                                int i6 = 0;
                                int i7 = 0;
                                while (i7 < size) {
                                    Object obj = arrayList3.get(i7);
                                    i7++;
                                    int i8 = i6 + 1;
                                    if (i6 < 0) {
                                        ln.k0();
                                        throw null;
                                    }
                                    rj0 rj0Var2 = (rj0) obj;
                                    rj0Var2.getClass();
                                    String strN8 = rj0Var2.n();
                                    strN8.getClass();
                                    Uri uri = Uri.parse(strN8);
                                    if (uri != null) {
                                        arrayList.add(uri);
                                    }
                                    i6 = i8;
                                }
                            }
                            break;
                        case -1076723292:
                            i4 = iF;
                            if (str9.equals("adapter_response_replacement_key")) {
                                strN = rj0Var.n();
                                strN.getClass();
                            }
                            break;
                        case -996058782:
                            i4 = iF;
                            if (str9.equals("adResponseHeaders")) {
                                wj0 wj0VarA3 = pv1.a(rj0Var);
                                if (wj0VarA3 != null) {
                                    wj0Var14 = wj0VarA3;
                                } else {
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
                                    }
                                }
                            }
                            break;
                        case -878581970:
                            i4 = iF;
                            if (str9.equals("gws_query_id")) {
                                strN2 = rj0Var.n();
                                strN2.getClass();
                            }
                            break;
                        case -729197079:
                            i4 = iF;
                            if (str9.equals("is_idless")) {
                                zC = rj0Var.c();
                            }
                            break;
                        case -644504941:
                            i4 = iF;
                            if (str9.equals("max_parallel_renderers")) {
                                iF = rj0Var.f();
                            }
                            break;
                        case -430112607:
                            i4 = iF;
                            if (str9.equals("throttle_configuration")) {
                                wj0VarA = pv1.a(rj0Var);
                            }
                            break;
                        case -46576386:
                            i4 = iF;
                            if (str9.equals("latency")) {
                                jL = rj0Var.l();
                            }
                            break;
                        case 532938054:
                            i4 = iF;
                            if (str9.equals("adResponseBody")) {
                                strN6 = rj0Var.n();
                                strN6.getClass();
                            }
                            break;
                        case 864007346:
                            i4 = iF;
                            if (str9.equals("public_error")) {
                                rj0Var.getClass();
                                if (!(rj0Var instanceof vj0)) {
                                    try {
                                        pv1 pv1Var2 = pv1.a;
                                        guVar2 = new gu(rj0Var.i().u("code").f(), pv1.a(rj0Var.i(), "description"));
                                    } catch (Exception e4) {
                                        ArrayList arrayList5 = yw1.g(e4).s;
                                        String message3 = e4.getMessage();
                                        if (message3 == null) {
                                            message3 = e4.getClass().getName();
                                        }
                                        arrayList5.add(message3);
                                        iF = i4;
                                        guVar2 = null;
                                    }
                                    break;
                                }
                                iF = i4;
                                guVar2 = null;
                            }
                            break;
                        case 868720662:
                            i4 = iF;
                            if (str9.equals("response_info_extras")) {
                                wj0VarI = rj0Var.i();
                            }
                            break;
                        case 961728366:
                            i4 = iF;
                            if (str9.equals("adRequestPostBody")) {
                                strN5 = rj0Var.n();
                                strN5.getClass();
                            }
                            break;
                        case 1128093708:
                            i4 = iF;
                            if (str9.equals("analytics_query_ad_event_id")) {
                                strN3 = rj0Var.n();
                                strN3.getClass();
                            }
                            break;
                        case 1282999366:
                            i4 = iF;
                            if (str9.equals("refresh_load_delay_time_interval")) {
                                int i9 = qy.d;
                                jH = b5.T(rj0Var.f(), syVar);
                            }
                            break;
                        case 1474602697:
                            i4 = iF;
                            if (str9.equals("is_cross_process_ad_enabled")) {
                                zC3 = rj0Var.c();
                            }
                            break;
                        case 1676268331:
                            i4 = iF;
                            if (str9.equals("response_code")) {
                                iF2 = rj0Var.f();
                            }
                            break;
                        case 1722800622:
                            i4 = iF;
                            if (str9.equals("bidding_data")) {
                                wj0 wj0VarA4 = pv1.a(rj0Var);
                                if (wj0VarA4 != null) {
                                    wj0Var16 = wj0VarA4;
                                } else {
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
                                        wj0Var16 = wj0Var9;
                                    }
                                }
                            }
                            break;
                        case 1816824233:
                            if (!str9.equals("refresh_interval")) {
                                i4 = iF;
                            } else {
                                int i10 = qy.d;
                                jT = b5.T(rj0Var.f(), syVar);
                            }
                            break;
                        default:
                            i4 = iF;
                            break;
                    }
                } else {
                    i4 = iF;
                }
                iF = i4;
            }
            i2 = iF;
            j3 = jT;
            wj0Var6 = wj0Var16;
            str2 = strN4;
            str = strN5;
            guVar = guVar2;
            z = zC;
            z3 = zC2;
            wj0Var2 = wj0VarI;
            str4 = strN3;
            str5 = strN7;
            i3 = iF2;
            z2 = zC3;
            wj0Var3 = wj0Var15;
            j4 = jL;
            str6 = strN2;
            wj0Var4 = wj0Var14;
            j2 = jH;
            str3 = strN6;
            wj0Var5 = wj0VarA;
        } else {
            i2 = 1;
            j2 = jH;
            j3 = 0;
            wj0Var2 = wj0Var11;
            wj0Var3 = wj0Var12;
            wj0Var4 = wj0Var13;
            str = "";
            str2 = str;
            str3 = str2;
            str4 = str3;
            strN = str4;
            str5 = strN;
            wj0Var5 = null;
            z = false;
            i3 = 0;
            z2 = false;
            z3 = false;
            j4 = 0;
            wj0Var6 = wj0Var10;
            str6 = str5;
            guVar = null;
        }
        if (iz0Var != null) {
            str7 = str;
            str8 = str2;
            String str10 = (String) iz0Var.a("gads:fullscreen_on_show_trigger", "create", is.a$25);
            o00.b.getClass();
            o00Var = (o00) o00.c.get(str10);
            if (o00Var == null) {
                o00Var = o00.ON_CREATE;
            }
        } else {
            str7 = str;
            str8 = str2;
            o00Var = o00.ON_CREATE;
        }
        return new p00(strN, str7, str8, str3, wj0Var4, wj0Var6, guVar, str6, wj0Var3, z, j4, i2, arrayList, j3, j2, i3, wj0Var2, str4, z3, wj0Var5, z2, o00Var, str5);
    }

    public static final Integer c(wj0 wj0Var, String str) {
        int i2 = g82.h;
        try {
            wj0 wj0VarM5a = pv1.m5a(wj0Var, str);
            if (wj0VarM5a == null) {
                return null;
            }
            return Integer.valueOf(Color.rgb(wj0VarM5a.u("r").f(), wj0VarM5a.u("g").f(), wj0VarM5a.u("b").f()));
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
            if (num == null || num.intValue() >= 19) {
                th.addSuppressed(th2);
                return;
            }
            Method method = z01.a;
            if (method != null) {
                method.invoke(th, th2);
            }
        }
    }

    public static void f(TextInputLayout textInputLayout, CheckableImageButton checkableImageButton, ColorStateList colorStateList, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null) {
            drawable = drawable.mutate();
            if (colorStateList == null || !colorStateList.isStateful()) {
                drawable.setTintList(colorStateList);
            } else {
                int[] drawableState = textInputLayout.getDrawableState();
                int[] drawableState2 = checkableImageButton.getDrawableState();
                int length = drawableState.length;
                int[] iArrCopyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
                System.arraycopy(drawableState2, 0, iArrCopyOf, length, drawableState2.length);
                drawable.setTintList(ColorStateList.valueOf(colorStateList.getColorForState(iArrCopyOf, colorStateList.getDefaultColor())));
            }
            if (mode != null) {
                drawable.setTintMode(mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    /* JADX WARN: Code duplicated, block: B:50:0x0058 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static zp g(byte[] bArr) throws Throwable {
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
                        for (int i2 = objectInputStream.readInt(); i2 > 0; i2--) {
                            zpVar.a.add(new yp(objectInputStream.readBoolean(), Uri.parse(objectInputStream.readUTF())));
                        }
                    } catch (IOException e3) {
                        e2 = e3;
                        e2.printStackTrace();
                        if (objectInputStream != null) {
                        }
                        byteArrayInputStream.close();
                        return zpVar;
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
                    objectInputStream2.close();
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
        float fMax = Math.max(2.0f, Math.min(20.0f, ac1Var.e));
        if (fMax == ac1Var.e) {
            return z;
        }
        ac1Var.e = fMax;
        return true;
    }

    public static byte[] i(byte[]... bArr) {
        int length = 0;
        for (byte[] bArr2 : bArr) {
            if (length > Integer.MAX_VALUE - bArr2.length) {
                cw1.v("exceeded size limit");
                return null;
            }
            length += bArr2.length;
        }
        byte[] bArr3 = new byte[length];
        int length2 = 0;
        for (byte[] bArr4 : bArr) {
            System.arraycopy(bArr4, 0, bArr3, length2, bArr4.length);
            length2 += bArr4.length;
        }
        return bArr3;
    }

    public static ImageView.ScaleType j(int i2) {
        if (i2 == 0) {
            return ImageView.ScaleType.FIT_XY;
        }
        if (i2 == 1) {
            return ImageView.ScaleType.FIT_START;
        }
        if (i2 == 2) {
            return ImageView.ScaleType.FIT_CENTER;
        }
        if (i2 == 3) {
            return ImageView.ScaleType.FIT_END;
        }
        if (i2 != 5) {
            return i2 != 6 ? ImageView.ScaleType.CENTER : ImageView.ScaleType.CENTER_INSIDE;
        }
        return ImageView.ScaleType.CENTER_CROP;
    }

    public static void k(long[] jArr, long[] jArr2, int i2) {
        int i3 = -i2;
        for (int i4 = 0; i4 < 10; i4++) {
            int i5 = (int) jArr[i4];
            jArr[i4] = i5 ^ ((((int) jArr2[i4]) ^ i5) & i3);
        }
    }

    public static float[] l(float[] fArr, int i2) {
        if (i2 < 0) {
            cw1.a();
            return null;
        }
        int length = fArr.length;
        if (length < 0) {
            throw new ArrayIndexOutOfBoundsException();
        }
        int iMin = Math.min(i2, length);
        float[] fArr2 = new float[i2];
        System.arraycopy(fArr, 0, fArr2, 0, iMin);
        return fArr2;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x002c  */
    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    /* JADX WARN: Code duplicated, block: B:41:0x0091  */
    /* JADX WARN: Code duplicated, block: B:46:0x009c A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b1 A[Catch: NumberFormatException -> 0x00aa, TryCatch #0 {NumberFormatException -> 0x00aa, blocks: (B:22:0x0054, B:25:0x0068, B:27:0x006e, B:31:0x007a, B:44:0x0096, B:46:0x009c, B:52:0x00b1, B:53:0x00b4), top: B:68:0x0054 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d6 A[SYNTHETIC] */
    public static r01[] m(String str) {
        int i2;
        String strTrim;
        float[] fArrL;
        ArrayList arrayList = new ArrayList();
        int i3 = 0;
        int i4 = 0;
        int i5 = 1;
        while (i5 < str.length()) {
            while (i5 < str.length()) {
                char cCharAt = str.charAt(i5);
                if ((cCharAt - 'Z') * (cCharAt - 'A') > 0) {
                    if ((cCharAt - 'z') * (cCharAt - 'a') > 0) {
                        continue;
                    } else if (cCharAt != 'e' && cCharAt != 'E') {
                        strTrim = str.substring(i4, i5).trim();
                        if (strTrim.isEmpty()) {
                            if (strTrim.charAt(i3) != 'z' || strTrim.charAt(i3) == 'Z') {
                                fArrL = new float[i3];
                            } else {
                                try {
                                    float[] fArr = new float[strTrim.length()];
                                    int length = strTrim.length();
                                    int i6 = i3;
                                    int i7 = 1;
                                    while (i7 < length) {
                                        int i8 = i3;
                                        int i9 = i8;
                                        int i10 = i9;
                                        int i11 = i10;
                                        for (int i12 = i7; i12 < strTrim.length(); i12++) {
                                            char cCharAt2 = strTrim.charAt(i12);
                                            if (cCharAt2 == ' ') {
                                                i8 = 0;
                                                i10 = 1;
                                            } else if (cCharAt2 != 'E' && cCharAt2 != 'e') {
                                                switch (cCharAt2) {
                                                    case ',':
                                                        i8 = 0;
                                                        i10 = 1;
                                                        break;
                                                    case '-':
                                                        if (i12 == i7 || i8 != 0) {
                                                            i8 = 0;
                                                        } else {
                                                            i8 = 0;
                                                            i10 = 1;
                                                            i11 = 1;
                                                        }
                                                        break;
                                                    case '.':
                                                        if (i9 == 0) {
                                                            i8 = 0;
                                                            i9 = 1;
                                                        } else {
                                                            i8 = 0;
                                                            i10 = 1;
                                                            i11 = 1;
                                                        }
                                                        break;
                                                    default:
                                                        i8 = 0;
                                                        break;
                                                }
                                            } else {
                                                i8 = 1;
                                            }
                                            if (i10 != 0) {
                                                if (i7 < i12) {
                                                    fArr[i6] = Float.parseFloat(strTrim.substring(i7, i12));
                                                    i6++;
                                                }
                                                if (i11 != 0) {
                                                    i7 = i12;
                                                } else {
                                                    i7 = i12 + 1;
                                                }
                                                i3 = 0;
                                            }
                                        }
                                        if (i7 < i12) {
                                            fArr[i6] = Float.parseFloat(strTrim.substring(i7, i12));
                                            i6++;
                                        }
                                        if (i11 != 0) {
                                            i7 = i12;
                                        } else {
                                            i7 = i12 + 1;
                                        }
                                        i3 = 0;
                                    }
                                    fArrL = l(fArr, i6);
                                    i3 = 0;
                                } catch (NumberFormatException e2) {
                                    cw1.p(yw1.n("error in parsing \"", strTrim, "\""), e2);
                                    return null;
                                }
                            }
                            arrayList.add(new r01(strTrim.charAt(i3), fArrL));
                        }
                        i4 = i5;
                        i5++;
                        i3 = 0;
                    }
                } else if (cCharAt != 'e') {
                    continue;
                }
                i5++;
            }
            strTrim = str.substring(i4, i5).trim();
            if (strTrim.isEmpty()) {
                if (strTrim.charAt(i3) != 'z') {
                    fArrL = new float[i3];
                } else {
                    fArrL = new float[i3];
                }
                arrayList.add(new r01(strTrim.charAt(i3), fArrL));
            }
            i4 = i5;
            i5++;
            i3 = 0;
        }
        if (i5 - i4 != 1 || i4 >= str.length()) {
            i2 = 0;
        } else {
            i2 = 0;
            arrayList.add(new r01(str.charAt(i4), new float[0]));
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
        ColorStateList colorStateListI;
        TypedArray typedArray = (TypedArray) va1Var.c;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateListI = eu.i(context, resourceId)) == null) ? va1Var.f(i2) : colorStateListI;
    }

    public static ColorStateList p(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        ColorStateList colorStateListI;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (colorStateListI = eu.i(context, resourceId)) == null) ? typedArray.getColorStateList(i2) : colorStateListI;
    }

    public static int q(Context context, TypedArray typedArray, int i2, int i3) {
        TypedValue typedValue = new TypedValue();
        if (!typedArray.getValue(i2, typedValue) || typedValue.type != 2) {
            return typedArray.getDimensionPixelSize(i2, i3);
        }
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{typedValue.data});
        int dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, i3);
        typedArrayObtainStyledAttributes.recycle();
        return dimensionPixelSize;
    }

    public static Drawable r(Context context, TypedArray typedArray, int i2) {
        int resourceId;
        Drawable drawableM;
        return (!typedArray.hasValue(i2) || (resourceId = typedArray.getResourceId(i2, 0)) == 0 || (drawableM = ku2.m(context, resourceId)) == null) ? typedArray.getDrawable(i2) : drawableM;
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
        return context.getResources().getConfiguration().fontScale >= 1.3f;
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
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        r01[] r01VarArr2 = r01VarArr;
        float[] fArr = new float[6];
        int length = r01VarArr2.length;
        int i3 = 0;
        int i4 = 0;
        char c2 = 'm';
        while (i4 < length) {
            r01 r01Var = r01VarArr2[i4];
            char c3 = r01Var.a;
            float[] fArr2 = r01Var.b;
            float f12 = fArr[i3];
            float f13 = fArr[1];
            float f14 = fArr[2];
            float f15 = fArr[3];
            float f16 = fArr[4];
            int i5 = i3;
            float f17 = fArr[5];
            switch (c3) {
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
                    path.close();
                    path.moveTo(f16, f17);
                    f12 = f16;
                    f14 = f12;
                    f13 = f17;
                    f15 = f13;
                default:
                    i2 = 2;
                    break;
            }
            float f18 = f16;
            float f19 = f17;
            float f20 = f12;
            float f21 = f13;
            int i6 = i5;
            while (i6 < fArr2.length) {
                if (c3 == 'A') {
                    fArr2 = fArr2;
                    i6 = i6;
                    r01Var = r01Var;
                    float f22 = f21;
                    i4 = i4;
                    int i7 = i6 + 5;
                    int i8 = i6 + 6;
                    r01.a(path, f20, f22, fArr2[i7], fArr2[i8], fArr2[i6], fArr2[i6 + 1], fArr2[i6 + 2], fArr2[i6 + 3] != 0.0f ? 1 : i5, fArr2[i6 + 4] != 0.0f ? 1 : i5);
                    f14 = fArr2[i7];
                    f2 = fArr2[i8];
                    f15 = f2;
                    f3 = f14;
                } else if (c3 == 'C') {
                    fArr2 = fArr2;
                    i6 = i6;
                    i4 = i4;
                    r01Var = r01Var;
                    int i9 = i6 + 2;
                    int i10 = i6 + 3;
                    int i11 = i6 + 4;
                    int i12 = i6 + 5;
                    path.cubicTo(fArr2[i6], fArr2[i6 + 1], fArr2[i9], fArr2[i10], fArr2[i11], fArr2[i12]);
                    float f23 = fArr2[i11];
                    float f24 = fArr2[i12];
                    f14 = fArr2[i9];
                    f15 = fArr2[i10];
                    f2 = f24;
                    f3 = f23;
                } else if (c3 == 'H') {
                    fArr2 = fArr2;
                    i6 = i6;
                    r01Var = r01Var;
                    f2 = f21;
                    i4 = i4;
                    path.lineTo(fArr2[i6], f2);
                    f3 = fArr2[i6];
                } else if (c3 == 'Q') {
                    fArr2 = fArr2;
                    i6 = i6;
                    i4 = i4;
                    r01Var = r01Var;
                    int i13 = i6 + 1;
                    int i14 = i6 + 2;
                    int i15 = i6 + 3;
                    path.quadTo(fArr2[i6], fArr2[i13], fArr2[i14], fArr2[i15]);
                    float f25 = fArr2[i6];
                    float f26 = fArr2[i13];
                    float f27 = fArr2[i14];
                    float f28 = fArr2[i15];
                    f14 = f25;
                    f15 = f26;
                    f3 = f27;
                    f2 = f28;
                } else if (c3 == 'V') {
                    fArr2 = fArr2;
                    i6 = i6;
                    i4 = i4;
                    r01Var = r01Var;
                    f3 = f20;
                    path.lineTo(f3, fArr2[i6]);
                    f2 = fArr2[i6];
                } else if (c3 != 'a') {
                    if (c3 == 'c') {
                        fArr2 = fArr2;
                        i6 = i6;
                        int i16 = i6 + 2;
                        int i17 = i6 + 3;
                        int i18 = i6 + 4;
                        int i19 = i6 + 5;
                        path.rCubicTo(fArr2[i6], fArr2[i6 + 1], fArr2[i16], fArr2[i17], fArr2[i18], fArr2[i19]);
                        float f29 = fArr2[i16] + f20;
                        float f30 = fArr2[i17] + f21;
                        f20 += fArr2[i18];
                        f21 += fArr2[i19];
                        f14 = f29;
                        f15 = f30;
                    } else if (c3 != 'h') {
                        if (c3 != 'q') {
                            if (c3 != 'v') {
                                if (c3 == 'L') {
                                    fArr2 = fArr2;
                                    i6 = i6;
                                    int i20 = i6 + 1;
                                    path.lineTo(fArr2[i6], fArr2[i20]);
                                    f3 = fArr2[i6];
                                    f2 = fArr2[i20];
                                } else if (c3 == 'M') {
                                    fArr2 = fArr2;
                                    i6 = i6;
                                    f3 = fArr2[i6];
                                    f2 = fArr2[i6 + 1];
                                    if (i6 > 0) {
                                        path.lineTo(f3, f2);
                                    } else {
                                        path.moveTo(f3, f2);
                                        f18 = f3;
                                        f19 = f2;
                                    }
                                } else if (c3 == 'S') {
                                    fArr2 = fArr2;
                                    i6 = i6;
                                    if (c2 == 'c' || c2 == 's' || c2 == 'C' || c2 == 'S') {
                                        f20 = (f20 * 2.0f) - f14;
                                        f21 = (f21 * 2.0f) - f15;
                                    }
                                    float f31 = f20;
                                    float f32 = f21;
                                    int i21 = i6 + 1;
                                    int i22 = i6 + 2;
                                    int i23 = i6 + 3;
                                    path.cubicTo(f31, f32, fArr2[i6], fArr2[i21], fArr2[i22], fArr2[i23]);
                                    f14 = fArr2[i6];
                                    f15 = fArr2[i21];
                                    f3 = fArr2[i22];
                                    f2 = fArr2[i23];
                                } else if (c3 == 'T') {
                                    fArr2 = fArr2;
                                    i6 = i6;
                                    if (c2 == 'q' || c2 == 't' || c2 == 'Q' || c2 == 'T') {
                                        f20 = (f20 * 2.0f) - f14;
                                        f21 = (f21 * 2.0f) - f15;
                                    }
                                    int i24 = i6 + 1;
                                    path.quadTo(f20, f21, fArr2[i6], fArr2[i24]);
                                    f3 = fArr2[i6];
                                    f2 = fArr2[i24];
                                    r01Var = r01Var;
                                    f14 = f20;
                                    f15 = f21;
                                } else if (c3 == 'l') {
                                    fArr2 = fArr2;
                                    i6 = i6;
                                    int i25 = i6 + 1;
                                    path.rLineTo(fArr2[i6], fArr2[i25]);
                                    f20 += fArr2[i6];
                                    f7 = fArr2[i25];
                                } else if (c3 == 'm') {
                                    fArr2 = fArr2;
                                    i6 = i6;
                                    float f33 = fArr2[i6];
                                    f20 += f33;
                                    float f34 = fArr2[i6 + 1];
                                    f21 += f34;
                                    if (i6 > 0) {
                                        path.rLineTo(f33, f34);
                                    } else {
                                        path.rMoveTo(f33, f34);
                                        r01Var = r01Var;
                                        f3 = f20;
                                        f18 = f3;
                                        f2 = f21;
                                        f19 = f2;
                                    }
                                } else if (c3 != 's') {
                                    if (c3 != 't') {
                                        f3 = f20;
                                    } else {
                                        if (c2 == 'q' || c2 == 't' || c2 == 'Q' || c2 == 'T') {
                                            f10 = f20 - f14;
                                            f11 = f21 - f15;
                                        } else {
                                            f11 = 0.0f;
                                            f10 = 0.0f;
                                        }
                                        int i26 = i6 + 1;
                                        path.rQuadTo(f10, f11, fArr2[i6], fArr2[i26]);
                                        float f35 = f10 + f20;
                                        float f36 = f11 + f21;
                                        float f37 = f20 + fArr2[i6];
                                        f21 += fArr2[i26];
                                        f15 = f36;
                                        f3 = f37;
                                        f14 = f35;
                                    }
                                    f2 = f21;
                                } else {
                                    if (c2 == 'c' || c2 == 's' || c2 == 'C' || c2 == 'S') {
                                        f8 = f21 - f15;
                                        f9 = f20 - f14;
                                    } else {
                                        f9 = 0.0f;
                                        f8 = 0.0f;
                                    }
                                    int i27 = i6;
                                    int i28 = i27 + 1;
                                    int i29 = i27 + 2;
                                    int i30 = i27 + 3;
                                    fArr2 = fArr2;
                                    i6 = i27;
                                    path.rCubicTo(f9, f8, fArr2[i27], fArr2[i28], fArr2[i29], fArr2[i30]);
                                    f4 = fArr2[i6] + f20;
                                    f5 = fArr2[i28] + f21;
                                    f20 += fArr2[i29];
                                    f6 = fArr2[i30];
                                }
                                r01Var = r01Var;
                            } else {
                                fArr2 = fArr2;
                                i6 = i6;
                                path.rLineTo(0.0f, fArr2[i6]);
                                f7 = fArr2[i6];
                            }
                            f21 += f7;
                        } else {
                            fArr2 = fArr2;
                            i6 = i6;
                            int i31 = i6 + 1;
                            int i32 = i6 + 2;
                            int i33 = i6 + 3;
                            path.rQuadTo(fArr2[i6], fArr2[i31], fArr2[i32], fArr2[i33]);
                            f4 = fArr2[i6] + f20;
                            f5 = fArr2[i31] + f21;
                            f20 += fArr2[i32];
                            f6 = fArr2[i33];
                        }
                        f21 += f6;
                        f14 = f4;
                        f15 = f5;
                    } else {
                        fArr2 = fArr2;
                        i6 = i6;
                        path.rLineTo(fArr2[i6], 0.0f);
                        f20 += fArr2[i6];
                    }
                    r01Var = r01Var;
                    f3 = f20;
                    f2 = f21;
                } else {
                    fArr2 = fArr2;
                    i6 = i6;
                    int i34 = i6 + 5;
                    float f38 = fArr2[i34] + f20;
                    int i35 = i6 + 6;
                    float f39 = fArr2[i35] + f21;
                    r01Var = r01Var;
                    float f40 = f20;
                    float f41 = f21;
                    i4 = i4;
                    r01.a(path, f40, f41, f38, f39, fArr2[i6], fArr2[i6 + 1], fArr2[i6 + 2], fArr2[i6 + 3] != 0.0f ? 1 : i5, fArr2[i6 + 4] != 0.0f ? 1 : i5);
                    f3 = f40 + fArr2[i34];
                    f2 = f41 + fArr2[i35];
                    f14 = f3;
                    f15 = f2;
                }
                i6 += i2;
                path = path;
                r01Var = r01Var;
                c3 = c3;
                i4 = i4;
                f20 = f3;
                f21 = f2;
                c2 = c3;
                fArr2 = fArr2;
            }
            fArr[i5] = f20;
            fArr[1] = f21;
            fArr[2] = f14;
            fArr[3] = f15;
            fArr[4] = f18;
            fArr[5] = f19;
            c2 = r01Var.a;
            i4++;
            r01VarArr2 = r01VarArr;
            i3 = i5;
        }
    }

    public static i01 z(byte[] bArr, ap apVar) throws GeneralSecurityException {
        v21 v21Var = (v21) apVar.d(v21.class);
        if (v21Var == null) {
            cw1.v("Provided configuration cannot be used to parse ProtoParametersFormat.");
            return null;
        }
        try {
            al0 al0VarB = al0.B(bArr, g30.a());
            return v21Var.c(id.q(al0VarB.y(), ku2.l(al0VarB.x()), al0VarB.z()));
        } catch (IOException e2) {
            throw new GeneralSecurityException("Failed to parse proto", e2);
        }
    }
}
