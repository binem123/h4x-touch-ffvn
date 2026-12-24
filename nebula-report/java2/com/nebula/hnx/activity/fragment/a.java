package com.nebula.hnx.activity.fragment;

import android.animation.ValueAnimator;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.nebula.hnx.activity.fragment.a;
import com.nebula.hnx.adb.server.service.NebulaUserService;
import defpackage.ai;
import defpackage.c3;
import defpackage.c90;
import defpackage.cw1;
import defpackage.d3;
import defpackage.e3;
import defpackage.f3;
import defpackage.id;
import defpackage.iw;
import defpackage.jw;
import defpackage.mn0;
import defpackage.nc0;
import defpackage.ra;
import defpackage.si;
import defpackage.wu;
import defpackage.xm0;
import defpackage.yd1;
import defpackage.zg;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.chromium.net.R;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public class a extends zg {
    public TextView V;
    public TextView W;
    public TextView X;
    public LinearLayout Y;
    public LinearLayout Z;
    public LinearLayout a0;
    public ImageView b0;
    public ShimmerFrameLayout c0;
    public LinearLayout d0;
    public TextView e0;
    public TextView f0;
    public TextView g0;
    public TextView h0;
    public TextView i0;
    public e3 j0;
    public c3 k0;
    public f3 l0;
    public id m0;
    public d3 n0;
    public final HashMap U = new HashMap();
    public boolean o0 = false;

    @Override // defpackage.n70
    public final void E(View view, Bundle bundle) {
        this.Y = (LinearLayout) view.findViewById(R.id.linear_free);
        this.Z = (LinearLayout) view.findViewById(R.id.linear_expired_time);
        this.b0 = (ImageView) view.findViewById(R.id.ic_verified);
        this.c0 = (ShimmerFrameLayout) view.findViewById(R.id.shimmer_account);
        this.a0 = (LinearLayout) view.findViewById(R.id.content_account);
        this.V = (TextView) view.findViewById(R.id.txt_id);
        this.W = (TextView) view.findViewById(R.id.txt_info_label);
        this.X = (TextView) view.findViewById(R.id.txt_info_expired);
        this.e0 = (TextView) view.findViewById(R.id.txt_retry);
        this.f0 = (TextView) view.findViewById(R.id.txt_error_detail);
        this.d0 = (LinearLayout) view.findViewById(R.id.content_error);
        Button button = (Button) view.findViewById(R.id.btn_premium_elite);
        Button button2 = (Button) view.findViewById(R.id.btn_premium_plus);
        Button button3 = (Button) view.findViewById(R.id.btn_premium_starter);
        final int i = 0;
        ((ImageView) view.findViewById(R.id.btn_copy_id)).setOnClickListener(new View.OnClickListener(this) { // from class: b3
            public final /* synthetic */ a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i2 = i;
                a aVar = this.b;
                switch (i2) {
                    case 0:
                        ((ClipboardManager) aVar.J().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Nebula ID", aVar.V.getText().toString()));
                        Toast.makeText(aVar.J(), R.string.copy, 0).show();
                        return;
                    case 1:
                        aVar.O(R.string.nebula_starter, "nebula_starter");
                        return;
                    case 2:
                        aVar.O(R.string.nebula_plus, "nebula_plus");
                        return;
                    case 3:
                        aVar.O(R.string.nebula_elite, "nebula_elite");
                        return;
                    default:
                        aVar.N();
                        xm0.d(aVar.J());
                        return;
                }
            }
        });
        this.g0 = (TextView) view.findViewById(R.id.txt_price_starter);
        this.h0 = (TextView) view.findViewById(R.id.txt_price_plus);
        this.i0 = (TextView) view.findViewById(R.id.txt_price_elite);
        final int i2 = 1;
        button3.setOnClickListener(new View.OnClickListener(this) { // from class: b3
            public final /* synthetic */ a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i22 = i2;
                a aVar = this.b;
                switch (i22) {
                    case 0:
                        ((ClipboardManager) aVar.J().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Nebula ID", aVar.V.getText().toString()));
                        Toast.makeText(aVar.J(), R.string.copy, 0).show();
                        return;
                    case 1:
                        aVar.O(R.string.nebula_starter, "nebula_starter");
                        return;
                    case 2:
                        aVar.O(R.string.nebula_plus, "nebula_plus");
                        return;
                    case 3:
                        aVar.O(R.string.nebula_elite, "nebula_elite");
                        return;
                    default:
                        aVar.N();
                        xm0.d(aVar.J());
                        return;
                }
            }
        });
        final int i3 = 2;
        button2.setOnClickListener(new View.OnClickListener(this) { // from class: b3
            public final /* synthetic */ a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i22 = i3;
                a aVar = this.b;
                switch (i22) {
                    case 0:
                        ((ClipboardManager) aVar.J().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Nebula ID", aVar.V.getText().toString()));
                        Toast.makeText(aVar.J(), R.string.copy, 0).show();
                        return;
                    case 1:
                        aVar.O(R.string.nebula_starter, "nebula_starter");
                        return;
                    case 2:
                        aVar.O(R.string.nebula_plus, "nebula_plus");
                        return;
                    case 3:
                        aVar.O(R.string.nebula_elite, "nebula_elite");
                        return;
                    default:
                        aVar.N();
                        xm0.d(aVar.J());
                        return;
                }
            }
        });
        final int i4 = 3;
        button.setOnClickListener(new View.OnClickListener(this) { // from class: b3
            public final /* synthetic */ a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i22 = i4;
                a aVar = this.b;
                switch (i22) {
                    case 0:
                        ((ClipboardManager) aVar.J().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Nebula ID", aVar.V.getText().toString()));
                        Toast.makeText(aVar.J(), R.string.copy, 0).show();
                        return;
                    case 1:
                        aVar.O(R.string.nebula_starter, "nebula_starter");
                        return;
                    case 2:
                        aVar.O(R.string.nebula_plus, "nebula_plus");
                        return;
                    case 3:
                        aVar.O(R.string.nebula_elite, "nebula_elite");
                        return;
                    default:
                        aVar.N();
                        xm0.d(aVar.J());
                        return;
                }
            }
        });
        final int i5 = 4;
        this.e0.setOnClickListener(new View.OnClickListener(this) { // from class: b3
            public final /* synthetic */ a b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i22 = i5;
                a aVar = this.b;
                switch (i22) {
                    case 0:
                        ((ClipboardManager) aVar.J().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Nebula ID", aVar.V.getText().toString()));
                        Toast.makeText(aVar.J(), R.string.copy, 0).show();
                        return;
                    case 1:
                        aVar.O(R.string.nebula_starter, "nebula_starter");
                        return;
                    case 2:
                        aVar.O(R.string.nebula_plus, "nebula_plus");
                        return;
                    case 3:
                        aVar.O(R.string.nebula_elite, "nebula_elite");
                        return;
                    default:
                        aVar.N();
                        xm0.d(aVar.J());
                        return;
                }
            }
        });
        N();
        P();
        c90 c90Var = this.N;
        if (c90Var != null) {
            c90Var.f();
            c90Var.c.a(new wu() { // from class: com.nebula.hnx.activity.fragment.AccountFragment$3
                @Override // defpackage.wu
                public final void c(mn0 mn0Var) {
                    ShimmerFrameLayout shimmerFrameLayout = a.this.c0;
                    if (shimmerFrameLayout != null) {
                        shimmerFrameLayout.c();
                    }
                    a.this.U.clear();
                    NebulaUserService.removeConnectionBinderListener(a.this.j0);
                    c3 c3Var = a.this.k0;
                    synchronized (xm0.a) {
                        xm0.c.remove(c3Var);
                    }
                    ai d = ai.d(a.this.J());
                    f3 f3Var = a.this.l0;
                    synchronized (d.h) {
                        d.h.remove(f3Var);
                    }
                    a aVar = a.this;
                    id idVar = aVar.m0;
                    if (idVar != null) {
                        si siVar = (si) idVar.d;
                        if (siVar != null) {
                            siVar.dismiss();
                        }
                        aVar = a.this;
                        aVar.m0 = null;
                    }
                    aVar.a0 = null;
                    aVar.c0 = null;
                    aVar.d0 = null;
                }

                @Override // defpackage.wu
                public final void f(mn0 mn0Var) {
                    NebulaUserService.addConnectionBinderListener(a.this.j0);
                    xm0.a(a.this.k0);
                    ai d = ai.d(a.this.J());
                    f3 f3Var = a.this.l0;
                    synchronized (d.h) {
                        try {
                            if (!d.h.contains(f3Var)) {
                                d.h.add(f3Var);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    d.b();
                    a.this.Q();
                }
            });
        } else {
            cw1.t("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
        }
    }

    public final void N() {
        if (n() && this.E != null) {
            this.a0.setVisibility(8);
            this.d0.setVisibility(8);
            this.c0.setVisibility(0);
            yd1 yd1Var = this.c0.b;
            ValueAnimator valueAnimator = yd1Var.e;
            if (valueAnimator != null && !valueAnimator.isStarted() && yd1Var.getCallback() != null) {
                yd1Var.e.start();
            }
        }
    }

    public final void O(int i, String str) {
        si siVar;
        if (n()) {
            id idVar = this.m0;
            if (idVar != null && (siVar = (si) idVar.d) != null) {
                siVar.dismiss();
            }
            ra I = I();
            final id idVar2 = new id(I, str, i);
            this.m0 = idVar2;
            si siVar2 = (si) idVar2.d;
            if (siVar2 != null && siVar2.isShowing()) {
                return;
            }
            si siVar3 = new si(I);
            idVar2.d = siVar3;
            siVar3.setContentView(R.layout.dialog_payment_method);
            int i2 = 3;
            ((si) idVar2.d).setOnDismissListener(new iw(i2, idVar2));
            TextView textView = (TextView) ((si) idVar2.d).findViewById(R.id.paymentMethodPlan);
            if (textView != null) {
                textView.setText(i);
            }
            View findViewById = ((si) idVar2.d).findViewById(R.id.paymentGooglePlay);
            final int i3 = 0;
            final int i4 = 1;
            if (findViewById != null) {
                findViewById.setClipToOutline(true);
                findViewById.setOnClickListener(new View.OnClickListener() { // from class: yw
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r6v4, types: [uh, java.lang.Object] */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        boolean z;
                        String str2;
                        int i5 = i3;
                        id idVar3 = idVar2;
                        boolean z2 = false;
                        switch (i5) {
                            case 0:
                                si siVar4 = (si) idVar3.d;
                                if (siVar4 != null) {
                                    siVar4.dismiss();
                                }
                                ra raVar = (ra) idVar3.b;
                                ai d = ai.d(raVar);
                                i21 i21Var = (i21) d.e.get((String) idVar3.c);
                                h21 a = ai.a(i21Var);
                                rh rhVar = d.b;
                                if (rhVar.D() && a != null) {
                                    String deviceSignature = NebulaUserService.getDeviceSignature();
                                    if (deviceSignature != null && !deviceSignature.isEmpty()) {
                                        if (deviceSignature.length() > 64) {
                                            d.g(3);
                                            return;
                                        }
                                        bc bcVar = new bc(9, z2);
                                        bcVar.b = i21Var;
                                        if (i21Var.a() != null) {
                                            i21Var.a().getClass();
                                            String str3 = i21Var.a().a;
                                            if (str3 != null) {
                                                bcVar.c = str3;
                                            }
                                        }
                                        String str4 = a.b;
                                        if (!TextUtils.isEmpty(str4)) {
                                            bcVar.c = str4;
                                            if (((i21) bcVar.b) != null) {
                                                ArrayList arrayList = new ArrayList(List.of(new th(bcVar)));
                                                boolean isEmpty = arrayList.isEmpty();
                                                if (!isEmpty) {
                                                    int size = arrayList.size();
                                                    int i6 = 0;
                                                    while (i6 < size) {
                                                        Object obj = arrayList.get(i6);
                                                        i6++;
                                                        if (((th) obj) == null) {
                                                            cw1.h("ProductDetailsParams cannot be null.");
                                                            return;
                                                        }
                                                    }
                                                    ?? obj2 = new Object();
                                                    if (!isEmpty && !((th) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    obj2.a = z;
                                                    obj2.b = deviceSignature;
                                                    if (!TextUtils.isEmpty(null) || !TextUtils.isEmpty(null)) {
                                                        z2 = true;
                                                    }
                                                    boolean isEmpty2 = TextUtils.isEmpty(null);
                                                    if (z2 && !isEmpty2) {
                                                        cw1.h("Please provide old purchase information(token/id) or original external transaction id, not both.");
                                                        return;
                                                    }
                                                    obj2.c = new ed0(6);
                                                    obj2.e = new ArrayList();
                                                    int i7 = c82.b;
                                                    obj2.d = c82.l(arrayList.toArray());
                                                    if (rhVar.G(raVar, obj2).a != 0) {
                                                        d.g(10);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                cw1.h("Details of the products must be provided.");
                                                return;
                                            }
                                            cw1.o("ProductDetails is required for constructing ProductDetailsParams.");
                                            return;
                                        }
                                        cw1.h("offerToken can not be empty");
                                        return;
                                    }
                                    d.g(2);
                                    return;
                                }
                                d.g(1);
                                d.b();
                                return;
                            default:
                                si siVar5 = (si) idVar3.d;
                                if (siVar5 != null) {
                                    siVar5.dismiss();
                                }
                                ra raVar2 = (ra) idVar3.b;
                                String language = raVar2.getResources().getConfiguration().getLocales().get(0).getLanguage();
                                if (!language.equals("in") && !language.equals("id") && !language.equals("ms")) {
                                    str2 = "https://sociabuzz.com/henpeex/shop";
                                } else {
                                    str2 = "https://henpeex.com/buy.php";
                                }
                                on2.K(raVar2, str2);
                                return;
                        }
                    }
                });
            }
            View findViewById2 = ((si) idVar2.d).findViewById(R.id.paymentWeb);
            if (findViewById2 != null) {
                findViewById2.setClipToOutline(true);
                findViewById2.setOnClickListener(new View.OnClickListener() { // from class: yw
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r6v4, types: [uh, java.lang.Object] */
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        boolean z;
                        String str2;
                        int i5 = i4;
                        id idVar3 = idVar2;
                        boolean z2 = false;
                        switch (i5) {
                            case 0:
                                si siVar4 = (si) idVar3.d;
                                if (siVar4 != null) {
                                    siVar4.dismiss();
                                }
                                ra raVar = (ra) idVar3.b;
                                ai d = ai.d(raVar);
                                i21 i21Var = (i21) d.e.get((String) idVar3.c);
                                h21 a = ai.a(i21Var);
                                rh rhVar = d.b;
                                if (rhVar.D() && a != null) {
                                    String deviceSignature = NebulaUserService.getDeviceSignature();
                                    if (deviceSignature != null && !deviceSignature.isEmpty()) {
                                        if (deviceSignature.length() > 64) {
                                            d.g(3);
                                            return;
                                        }
                                        bc bcVar = new bc(9, z2);
                                        bcVar.b = i21Var;
                                        if (i21Var.a() != null) {
                                            i21Var.a().getClass();
                                            String str3 = i21Var.a().a;
                                            if (str3 != null) {
                                                bcVar.c = str3;
                                            }
                                        }
                                        String str4 = a.b;
                                        if (!TextUtils.isEmpty(str4)) {
                                            bcVar.c = str4;
                                            if (((i21) bcVar.b) != null) {
                                                ArrayList arrayList = new ArrayList(List.of(new th(bcVar)));
                                                boolean isEmpty = arrayList.isEmpty();
                                                if (!isEmpty) {
                                                    int size = arrayList.size();
                                                    int i6 = 0;
                                                    while (i6 < size) {
                                                        Object obj = arrayList.get(i6);
                                                        i6++;
                                                        if (((th) obj) == null) {
                                                            cw1.h("ProductDetailsParams cannot be null.");
                                                            return;
                                                        }
                                                    }
                                                    ?? obj2 = new Object();
                                                    if (!isEmpty && !((th) arrayList.get(0)).a.b.optString("packageName").isEmpty()) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    obj2.a = z;
                                                    obj2.b = deviceSignature;
                                                    if (!TextUtils.isEmpty(null) || !TextUtils.isEmpty(null)) {
                                                        z2 = true;
                                                    }
                                                    boolean isEmpty2 = TextUtils.isEmpty(null);
                                                    if (z2 && !isEmpty2) {
                                                        cw1.h("Please provide old purchase information(token/id) or original external transaction id, not both.");
                                                        return;
                                                    }
                                                    obj2.c = new ed0(6);
                                                    obj2.e = new ArrayList();
                                                    int i7 = c82.b;
                                                    obj2.d = c82.l(arrayList.toArray());
                                                    if (rhVar.G(raVar, obj2).a != 0) {
                                                        d.g(10);
                                                        return;
                                                    }
                                                    return;
                                                }
                                                cw1.h("Details of the products must be provided.");
                                                return;
                                            }
                                            cw1.o("ProductDetails is required for constructing ProductDetailsParams.");
                                            return;
                                        }
                                        cw1.h("offerToken can not be empty");
                                        return;
                                    }
                                    d.g(2);
                                    return;
                                }
                                d.g(1);
                                d.b();
                                return;
                            default:
                                si siVar5 = (si) idVar3.d;
                                if (siVar5 != null) {
                                    siVar5.dismiss();
                                }
                                ra raVar2 = (ra) idVar3.b;
                                String language = raVar2.getResources().getConfiguration().getLocales().get(0).getLanguage();
                                if (!language.equals("in") && !language.equals("id") && !language.equals("ms")) {
                                    str2 = "https://sociabuzz.com/henpeex/shop";
                                } else {
                                    str2 = "https://henpeex.com/buy.php";
                                }
                                on2.K(raVar2, str2);
                                return;
                        }
                    }
                });
            }
            Window window = ((si) idVar2.d).getWindow();
            if (window != null) {
                window.setBackgroundDrawable(new ColorDrawable(0));
                window.getAttributes().windowAnimations = R.style.BottomDialogAnimation;
                ((si) idVar2.d).setOnShowListener(new jw(idVar2, window, i2));
                nc0.b(window, 0.5f);
            }
            ((si) idVar2.d).show();
        }
    }

    public final void P() {
        if (n() && this.V != null && NebulaUserService.isConnected()) {
            this.V.setText("user-" + NebulaUserService.getDeviceSignature());
        }
    }

    public final void Q() {
        if (n() && this.g0 != null) {
            ai d = ai.d(J());
            TextView textView = this.g0;
            String e = d.e("nebula_starter");
            if (e != null) {
                textView.setText(k().getString(R.string.price_per_month, e));
            }
            TextView textView2 = this.h0;
            String e2 = d.e("nebula_plus");
            if (e2 != null) {
                textView2.setText(k().getString(R.string.price_per_3_months, e2));
            }
            TextView textView3 = this.i0;
            String e3 = d.e("nebula_elite");
            if (e3 != null) {
                textView3.setText(k().getString(R.string.price_per_year, e3));
            }
        }
    }

    @Override // defpackage.n70
    public final void t(Bundle bundle) {
        super.t(bundle);
        this.j0 = new e3(this);
        this.k0 = new c3(this, 0);
        this.l0 = new f3(this);
    }

    @Override // defpackage.n70
    public final View u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(R.layout.fragment_account, viewGroup, false);
    }
}
