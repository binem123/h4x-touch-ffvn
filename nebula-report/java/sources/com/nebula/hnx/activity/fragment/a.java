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

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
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
                        break;
                    case 1:
                        aVar.O(R.string.nebula_starter, "nebula_starter");
                        break;
                    case 2:
                        aVar.O(R.string.nebula_plus, "nebula_plus");
                        break;
                    case 3:
                        aVar.O(R.string.nebula_elite, "nebula_elite");
                        break;
                    default:
                        aVar.N();
                        xm0.d(aVar.J());
                        break;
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
                int i3 = i2;
                a aVar = this.b;
                switch (i3) {
                    case 0:
                        ((ClipboardManager) aVar.J().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Nebula ID", aVar.V.getText().toString()));
                        Toast.makeText(aVar.J(), R.string.copy, 0).show();
                        break;
                    case 1:
                        aVar.O(R.string.nebula_starter, "nebula_starter");
                        break;
                    case 2:
                        aVar.O(R.string.nebula_plus, "nebula_plus");
                        break;
                    case 3:
                        aVar.O(R.string.nebula_elite, "nebula_elite");
                        break;
                    default:
                        aVar.N();
                        xm0.d(aVar.J());
                        break;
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
                int i4 = i3;
                a aVar = this.b;
                switch (i4) {
                    case 0:
                        ((ClipboardManager) aVar.J().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Nebula ID", aVar.V.getText().toString()));
                        Toast.makeText(aVar.J(), R.string.copy, 0).show();
                        break;
                    case 1:
                        aVar.O(R.string.nebula_starter, "nebula_starter");
                        break;
                    case 2:
                        aVar.O(R.string.nebula_plus, "nebula_plus");
                        break;
                    case 3:
                        aVar.O(R.string.nebula_elite, "nebula_elite");
                        break;
                    default:
                        aVar.N();
                        xm0.d(aVar.J());
                        break;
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
                int i5 = i4;
                a aVar = this.b;
                switch (i5) {
                    case 0:
                        ((ClipboardManager) aVar.J().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Nebula ID", aVar.V.getText().toString()));
                        Toast.makeText(aVar.J(), R.string.copy, 0).show();
                        break;
                    case 1:
                        aVar.O(R.string.nebula_starter, "nebula_starter");
                        break;
                    case 2:
                        aVar.O(R.string.nebula_plus, "nebula_plus");
                        break;
                    case 3:
                        aVar.O(R.string.nebula_elite, "nebula_elite");
                        break;
                    default:
                        aVar.N();
                        xm0.d(aVar.J());
                        break;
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
                int i6 = i5;
                a aVar = this.b;
                switch (i6) {
                    case 0:
                        ((ClipboardManager) aVar.J().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText("Nebula ID", aVar.V.getText().toString()));
                        Toast.makeText(aVar.J(), R.string.copy, 0).show();
                        break;
                    case 1:
                        aVar.O(R.string.nebula_starter, "nebula_starter");
                        break;
                    case 2:
                        aVar.O(R.string.nebula_plus, "nebula_plus");
                        break;
                    case 3:
                        aVar.O(R.string.nebula_elite, "nebula_elite");
                        break;
                    default:
                        aVar.N();
                        xm0.d(aVar.J());
                        break;
                }
            }
        });
        N();
        P();
        c90 c90Var = this.N;
        if (c90Var == null) {
            cw1.t("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
        } else {
            c90Var.f();
            c90Var.c.a(new wu() { // from class: com.nebula.hnx.activity.fragment.AccountFragment$3
                @Override // defpackage.wu
                public final void c(mn0 mn0Var) {
                    ShimmerFrameLayout shimmerFrameLayout = this.a.c0;
                    if (shimmerFrameLayout != null) {
                        shimmerFrameLayout.c();
                    }
                    this.a.U.clear();
                    NebulaUserService.removeConnectionBinderListener(this.a.j0);
                    c3 c3Var = this.a.k0;
                    synchronized (xm0.a) {
                        xm0.c.remove(c3Var);
                    }
                    ai aiVarD = ai.d(this.a.J());
                    f3 f3Var = this.a.l0;
                    synchronized (aiVarD.h) {
                        aiVarD.h.remove(f3Var);
                    }
                    a aVar = this.a;
                    id idVar = aVar.m0;
                    if (idVar != null) {
                        si siVar = (si) idVar.d;
                        if (siVar != null) {
                            siVar.dismiss();
                        }
                        aVar = this.a;
                        aVar.m0 = null;
                    }
                    aVar.a0 = null;
                    aVar.c0 = null;
                    aVar.d0 = null;
                }

                @Override // defpackage.wu
                public final void f(mn0 mn0Var) {
                    NebulaUserService.addConnectionBinderListener(this.a.j0);
                    xm0.a(this.a.k0);
                    ai aiVarD = ai.d(this.a.J());
                    f3 f3Var = this.a.l0;
                    synchronized (aiVarD.h) {
                        try {
                            if (!aiVarD.h.contains(f3Var)) {
                                aiVarD.h.add(f3Var);
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    aiVarD.b();
                    this.a.Q();
                }
            });
        }
    }

    public final void N() {
        if (!n() || this.E == null) {
            return;
        }
        this.a0.setVisibility(8);
        this.d0.setVisibility(8);
        this.c0.setVisibility(0);
        yd1 yd1Var = this.c0.b;
        ValueAnimator valueAnimator = yd1Var.e;
        if (valueAnimator == null || valueAnimator.isStarted() || yd1Var.getCallback() == null) {
            return;
        }
        yd1Var.e.start();
    }

    public final void O(int i, String str) {
        si siVar;
        if (n()) {
            id idVar = this.m0;
            if (idVar != null && (siVar = (si) idVar.d) != null) {
                siVar.dismiss();
            }
            ra raVarI = I();
            final id idVar2 = new id(raVarI, str, i);
            this.m0 = idVar2;
            si siVar2 = (si) idVar2.d;
            if (siVar2 == null || !siVar2.isShowing()) {
                si siVar3 = new si(raVarI);
                idVar2.d = siVar3;
                siVar3.setContentView(R.layout.dialog_payment_method);
                int i2 = 3;
                ((si) idVar2.d).setOnDismissListener(new iw(i2, idVar2));
                TextView textView = (TextView) ((si) idVar2.d).findViewById(R.id.paymentMethodPlan);
                if (textView != null) {
                    textView.setText(i);
                }
                View viewFindViewById = ((si) idVar2.d).findViewById(R.id.paymentGooglePlay);
                final int i3 = 0;
                final int i4 = 1;
                if (viewFindViewById != null) {
                    viewFindViewById.setClipToOutline(true);
                    viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: yw
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i5 = i3;
                            id idVar3 = idVar2;
                            boolean z = false;
                            switch (i5) {
                                case 0:
                                    si siVar4 = (si) idVar3.d;
                                    if (siVar4 != null) {
                                        siVar4.dismiss();
                                    }
                                    ra raVar = (ra) idVar3.b;
                                    ai aiVarD = ai.d(raVar);
                                    i21 i21Var = (i21) aiVarD.e.get((String) idVar3.c);
                                    h21 h21VarA = ai.a(i21Var);
                                    rh rhVar = aiVarD.b;
                                    if (rhVar.D() && h21VarA != null) {
                                        String deviceSignature = NebulaUserService.getDeviceSignature();
                                        if (deviceSignature == null || deviceSignature.isEmpty()) {
                                            aiVarD.g(2);
                                        } else if (deviceSignature.length() <= 64) {
                                            bc bcVar = new bc(9, z);
                                            bcVar.b = i21Var;
                                            if (i21Var.a() != null) {
                                                i21Var.a().getClass();
                                                String str2 = i21Var.a().a;
                                                if (str2 != null) {
                                                    bcVar.c = str2;
                                                }
                                            }
                                            String str3 = h21VarA.b;
                                            if (!TextUtils.isEmpty(str3)) {
                                                bcVar.c = str3;
                                                if (((i21) bcVar.b) == null) {
                                                    cw1.o("ProductDetails is required for constructing ProductDetailsParams.");
                                                } else {
                                                    ArrayList arrayList = new ArrayList(List.of(new th(bcVar)));
                                                    boolean zIsEmpty = arrayList.isEmpty();
                                                    if (!zIsEmpty) {
                                                        int size = arrayList.size();
                                                        int i6 = 0;
                                                        while (i6 < size) {
                                                            Object obj = arrayList.get(i6);
                                                            i6++;
                                                            if (((th) obj) == null) {
                                                                cw1.h("ProductDetailsParams cannot be null.");
                                                                break;
                                                            }
                                                        }
                                                        uh uhVar = new uh();
                                                        uhVar.a = (zIsEmpty || ((th) arrayList.get(0)).a.b.optString("packageName").isEmpty()) ? false : true;
                                                        uhVar.b = deviceSignature;
                                                        z = (TextUtils.isEmpty(null) && TextUtils.isEmpty(null)) ? false : true;
                                                        boolean zIsEmpty2 = TextUtils.isEmpty(null);
                                                        if (z && !zIsEmpty2) {
                                                            cw1.h("Please provide old purchase information(token/id) or original external transaction id, not both.");
                                                        } else {
                                                            uhVar.c = new ed0(6);
                                                            uhVar.e = new ArrayList();
                                                            int i7 = c82.b;
                                                            uhVar.d = c82.l(arrayList.toArray());
                                                            if (rhVar.G(raVar, uhVar).a != 0) {
                                                                aiVarD.g(10);
                                                            }
                                                        }
                                                    } else {
                                                        cw1.h("Details of the products must be provided.");
                                                    }
                                                }
                                            } else {
                                                cw1.h("offerToken can not be empty");
                                            }
                                        } else {
                                            aiVarD.g(3);
                                        }
                                    } else {
                                        aiVarD.g(1);
                                        aiVarD.b();
                                    }
                                    break;
                                default:
                                    si siVar5 = (si) idVar3.d;
                                    if (siVar5 != null) {
                                        siVar5.dismiss();
                                    }
                                    ra raVar2 = (ra) idVar3.b;
                                    String language = raVar2.getResources().getConfiguration().getLocales().get(0).getLanguage();
                                    on2.K(raVar2, (language.equals("in") || language.equals("id") || language.equals("ms")) ? "https://henpeex.com/buy.php" : "https://sociabuzz.com/henpeex/shop");
                                    break;
                            }
                        }
                    });
                }
                View viewFindViewById2 = ((si) idVar2.d).findViewById(R.id.paymentWeb);
                if (viewFindViewById2 != null) {
                    viewFindViewById2.setClipToOutline(true);
                    viewFindViewById2.setOnClickListener(new View.OnClickListener() { // from class: yw
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            int i5 = i4;
                            id idVar3 = idVar2;
                            boolean z = false;
                            switch (i5) {
                                case 0:
                                    si siVar4 = (si) idVar3.d;
                                    if (siVar4 != null) {
                                        siVar4.dismiss();
                                    }
                                    ra raVar = (ra) idVar3.b;
                                    ai aiVarD = ai.d(raVar);
                                    i21 i21Var = (i21) aiVarD.e.get((String) idVar3.c);
                                    h21 h21VarA = ai.a(i21Var);
                                    rh rhVar = aiVarD.b;
                                    if (rhVar.D() && h21VarA != null) {
                                        String deviceSignature = NebulaUserService.getDeviceSignature();
                                        if (deviceSignature == null || deviceSignature.isEmpty()) {
                                            aiVarD.g(2);
                                        } else if (deviceSignature.length() <= 64) {
                                            bc bcVar = new bc(9, z);
                                            bcVar.b = i21Var;
                                            if (i21Var.a() != null) {
                                                i21Var.a().getClass();
                                                String str2 = i21Var.a().a;
                                                if (str2 != null) {
                                                    bcVar.c = str2;
                                                }
                                            }
                                            String str3 = h21VarA.b;
                                            if (!TextUtils.isEmpty(str3)) {
                                                bcVar.c = str3;
                                                if (((i21) bcVar.b) == null) {
                                                    cw1.o("ProductDetails is required for constructing ProductDetailsParams.");
                                                } else {
                                                    ArrayList arrayList = new ArrayList(List.of(new th(bcVar)));
                                                    boolean zIsEmpty = arrayList.isEmpty();
                                                    if (!zIsEmpty) {
                                                        int size = arrayList.size();
                                                        int i6 = 0;
                                                        while (i6 < size) {
                                                            Object obj = arrayList.get(i6);
                                                            i6++;
                                                            if (((th) obj) == null) {
                                                                cw1.h("ProductDetailsParams cannot be null.");
                                                                break;
                                                            }
                                                        }
                                                        uh uhVar = new uh();
                                                        uhVar.a = (zIsEmpty || ((th) arrayList.get(0)).a.b.optString("packageName").isEmpty()) ? false : true;
                                                        uhVar.b = deviceSignature;
                                                        z = (TextUtils.isEmpty(null) && TextUtils.isEmpty(null)) ? false : true;
                                                        boolean zIsEmpty2 = TextUtils.isEmpty(null);
                                                        if (z && !zIsEmpty2) {
                                                            cw1.h("Please provide old purchase information(token/id) or original external transaction id, not both.");
                                                        } else {
                                                            uhVar.c = new ed0(6);
                                                            uhVar.e = new ArrayList();
                                                            int i7 = c82.b;
                                                            uhVar.d = c82.l(arrayList.toArray());
                                                            if (rhVar.G(raVar, uhVar).a != 0) {
                                                                aiVarD.g(10);
                                                            }
                                                        }
                                                    } else {
                                                        cw1.h("Details of the products must be provided.");
                                                    }
                                                }
                                            } else {
                                                cw1.h("offerToken can not be empty");
                                            }
                                        } else {
                                            aiVarD.g(3);
                                        }
                                    } else {
                                        aiVarD.g(1);
                                        aiVarD.b();
                                    }
                                    break;
                                default:
                                    si siVar5 = (si) idVar3.d;
                                    if (siVar5 != null) {
                                        siVar5.dismiss();
                                    }
                                    ra raVar2 = (ra) idVar3.b;
                                    String language = raVar2.getResources().getConfiguration().getLocales().get(0).getLanguage();
                                    on2.K(raVar2, (language.equals("in") || language.equals("id") || language.equals("ms")) ? "https://henpeex.com/buy.php" : "https://sociabuzz.com/henpeex/shop");
                                    break;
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
    }

    public final void P() {
        if (n() && this.V != null && NebulaUserService.isConnected()) {
            this.V.setText("user-" + NebulaUserService.getDeviceSignature());
        }
    }

    public final void Q() {
        if (!n() || this.g0 == null) {
            return;
        }
        ai aiVarD = ai.d(J());
        TextView textView = this.g0;
        String strE = aiVarD.e("nebula_starter");
        if (strE != null) {
            textView.setText(k().getString(R.string.price_per_month, strE));
        }
        TextView textView2 = this.h0;
        String strE2 = aiVarD.e("nebula_plus");
        if (strE2 != null) {
            textView2.setText(k().getString(R.string.price_per_3_months, strE2));
        }
        TextView textView3 = this.i0;
        String strE3 = aiVarD.e("nebula_elite");
        if (strE3 != null) {
            textView3.setText(k().getString(R.string.price_per_year, strE3));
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
