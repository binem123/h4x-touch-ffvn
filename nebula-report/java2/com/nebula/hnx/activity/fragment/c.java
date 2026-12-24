package com.nebula.hnx.activity.fragment;

import android.animation.ValueAnimator;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import com.facebook.shimmer.ShimmerFrameLayout;
import com.nebula.hnx.activity.MainActivity;
import com.nebula.hnx.activity.fragment.c;
import com.nebula.hnx.adb.server.service.NebulaUserService;
import defpackage.ab0;
import defpackage.b40;
import defpackage.bb0;
import defpackage.c3;
import defpackage.c90;
import defpackage.cb0;
import defpackage.cw1;
import defpackage.cx;
import defpackage.d3;
import defpackage.eb0;
import defpackage.ep1;
import defpackage.eu;
import defpackage.fb0;
import defpackage.mn0;
import defpackage.pr;
import defpackage.wu;
import defpackage.xm0;
import defpackage.yd1;
import defpackage.zg;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;
import org.chromium.net.R;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public class c extends zg {
    public ab0 V;
    public LinearLayout W;
    public RecyclerView X;
    public TextView Y;
    public TextView Z;
    public LinearLayout a0;
    public LinearLayout b0;
    public LinearLayout c0;
    public ShimmerFrameLayout d0;
    public View e0;
    public pr g0;
    public cx h0;
    public eb0 n0;
    public final ArrayList U = new ArrayList();
    public boolean f0 = false;
    public final Handler i0 = new Handler(Looper.getMainLooper());
    public final bb0 j0 = new bb0(this, 0);
    public boolean k0 = false;
    public final cb0 l0 = new cb0(this);
    public final c3 m0 = new c3(this, 1);
    public final b40 o0 = new b40(2, this);

    @Override // defpackage.n70
    public final void A() {
        this.C = true;
        J().getSharedPreferences("games", 0).registerOnSharedPreferenceChangeListener(this.o0);
        N();
        if (this.f0) {
            O();
        }
    }

    @Override // defpackage.n70
    public final void E(View view, Bundle bundle) {
        View view2;
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.btn_add_game);
        this.W = (LinearLayout) view.findViewById(R.id.emptyGameState);
        this.X = (RecyclerView) view.findViewById(R.id.recyclerGame);
        this.g0 = pr.c(J());
        this.d0 = (ShimmerFrameLayout) view.findViewById(R.id.shimmer_credit);
        this.e0 = view.findViewById(R.id.content_credit);
        this.Y = (TextView) view.findViewById(R.id.txt_credit_available);
        this.Z = (TextView) view.findViewById(R.id.txt_credit_maximum);
        this.a0 = (LinearLayout) view.findViewById(R.id.btn_add_credit);
        this.b0 = (LinearLayout) view.findViewById(R.id.linear_credit_available);
        this.c0 = (LinearLayout) view.findViewById(R.id.linear_credit_infinite);
        this.Z.setText("/ ".concat(pr.b(this.g0.f / 10.0d)));
        final int i = 0;
        if (this.d0 != null && (view2 = this.e0) != null) {
            this.f0 = false;
            view2.setVisibility(4);
            this.d0.setVisibility(0);
            yd1 yd1Var = this.d0.b;
            ValueAnimator valueAnimator = yd1Var.e;
            if (valueAnimator != null && !valueAnimator.isStarted() && yd1Var.getCallback() != null) {
                yd1Var.e.start();
            }
        }
        this.k0 = false;
        this.i0.postDelayed(this.j0, 1500L);
        pr prVar = this.g0;
        cb0 cb0Var = this.l0;
        CopyOnWriteArrayList copyOnWriteArrayList = prVar.d;
        if (!copyOnWriteArrayList.contains(cb0Var)) {
            copyOnWriteArrayList.add(cb0Var);
        }
        xm0.a(this.m0);
        if (!this.g0.i) {
            pr prVar2 = this.g0;
            prVar2.b.execute(new d3(7, prVar2, null));
        }
        View view3 = (View) this.a0.getParent();
        view3.post(new d3(13, this, view3));
        this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: db0
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                int i2 = i;
                c cVar = this.b;
                switch (i2) {
                    case 0:
                        if (NebulaUserService.isConnected() && !NebulaUserService.checkAdbPermissionLimited()) {
                            if (cVar.g0.d()) {
                                Toast.makeText(cVar.J(), R.string.maximum_credit, 0).show();
                                return;
                            }
                            cx cxVar = cVar.h0;
                            if (cxVar == null || !cxVar.g()) {
                                cx cxVar2 = new cx(cVar.I(), cVar.g0, new t5(9, cVar));
                                cVar.h0 = cxVar2;
                                cxVar2.i();
                                return;
                            }
                            return;
                        }
                        cVar.M().q();
                        return;
                    default:
                        rc0 M = cVar.M();
                        ((MainActivity) M.b).setRequestedOrientation(1);
                        M.o(new h6(), true, true);
                        return;
                }
            }
        });
        this.V = new ab0(I(), this.U, this.g0, new fb0(this));
        final int i2 = 1;
        linearLayout.setOnClickListener(new View.OnClickListener(this) { // from class: db0
            public final /* synthetic */ c b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) {
                int i22 = i2;
                c cVar = this.b;
                switch (i22) {
                    case 0:
                        if (NebulaUserService.isConnected() && !NebulaUserService.checkAdbPermissionLimited()) {
                            if (cVar.g0.d()) {
                                Toast.makeText(cVar.J(), R.string.maximum_credit, 0).show();
                                return;
                            }
                            cx cxVar = cVar.h0;
                            if (cxVar == null || !cxVar.g()) {
                                cx cxVar2 = new cx(cVar.I(), cVar.g0, new t5(9, cVar));
                                cVar.h0 = cxVar2;
                                cxVar2.i();
                                return;
                            }
                            return;
                        }
                        cVar.M().q();
                        return;
                    default:
                        rc0 M = cVar.M();
                        ((MainActivity) M.b).setRequestedOrientation(1);
                        M.o(new h6(), true, true);
                        return;
                }
            }
        });
        this.X.setAdapter(this.V);
        N();
        ep1.a(J(), new fb0(this));
        c90 c90Var = this.N;
        if (c90Var != null) {
            c90Var.f();
            c90Var.c.a(new wu() { // from class: com.nebula.hnx.activity.fragment.GameFragment$4
                @Override // defpackage.wu
                public final void c(mn0 mn0Var) {
                    c cVar = c.this;
                    cVar.i0.removeCallbacks(cVar.j0);
                    ShimmerFrameLayout shimmerFrameLayout = cVar.d0;
                    if (shimmerFrameLayout != null) {
                        shimmerFrameLayout.c();
                    }
                    cVar.g0.d.remove(cVar.l0);
                    c3 c3Var = cVar.m0;
                    synchronized (xm0.a) {
                        xm0.c.remove(c3Var);
                    }
                    cx cxVar = cVar.h0;
                    if (cxVar != null) {
                        cxVar.k++;
                        cxVar.c();
                        cxVar.e();
                        cVar.h0 = null;
                    }
                    ab0 ab0Var = cVar.V;
                    if (ab0Var != null) {
                        ab0Var.p();
                    }
                    NebulaUserService.removeConnectionBinderListener(cVar.n0);
                }

                @Override // defpackage.wu
                public final void f(mn0 mn0Var) {
                    NebulaUserService.addConnectionBinderListener(c.this.n0);
                }
            });
        } else {
            cw1.t("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
        }
    }

    public final void N() {
        int i;
        PackageManager packageManager = I().getPackageManager();
        ArrayList p = eu.p(J());
        ArrayList arrayList = this.U;
        arrayList.clear();
        int size = p.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = p.get(i3);
            i3++;
            try {
                arrayList.add(packageManager.getApplicationInfo((String) obj, 0));
            } catch (Exception unused) {
            }
        }
        this.V.e();
        this.X.post(new bb0(this, 1));
        boolean isEmpty = arrayList.isEmpty();
        LinearLayout linearLayout = this.W;
        if (isEmpty) {
            i = 0;
        } else {
            i = 8;
        }
        linearLayout.setVisibility(i);
        RecyclerView recyclerView = this.X;
        if (isEmpty) {
            i2 = 8;
        }
        recyclerView.setVisibility(i2);
    }

    public final void O() {
        double d;
        if (n() && this.Y != null) {
            if (this.g0.f()) {
                this.a0.setVisibility(8);
                this.c0.setVisibility(0);
                this.b0.setVisibility(8);
            } else {
                if (this.g0.i) {
                    d = this.g0.e / 10.0d;
                } else {
                    d = 0.0d;
                }
                this.c0.setVisibility(8);
                this.b0.setVisibility(0);
                this.Y.setText(pr.b(d));
                this.Z.setText("/ ".concat(pr.b(this.g0.f / 10.0d)));
                this.Z.setVisibility(0);
                this.a0.setVisibility(0);
            }
            ShimmerFrameLayout shimmerFrameLayout = this.d0;
            if (shimmerFrameLayout != null && this.e0 != null) {
                this.f0 = true;
                shimmerFrameLayout.c();
                this.d0.setVisibility(8);
                this.e0.setVisibility(0);
            }
        }
    }

    @Override // defpackage.n70
    public final void t(Bundle bundle) {
        super.t(bundle);
        this.n0 = new eb0(this);
    }

    @Override // defpackage.n70
    public final View u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(R.layout.fragment_game, viewGroup, false);
    }

    @Override // defpackage.n70
    public final void z() {
        this.C = true;
        J().getSharedPreferences("games", 0).unregisterOnSharedPreferenceChangeListener(this.o0);
        cx cxVar = this.h0;
        if (cxVar != null && cxVar.m != 2) {
            cxVar.k++;
            cxVar.c();
            cxVar.e();
        }
        ab0 ab0Var = this.V;
        if (ab0Var != null) {
            ab0Var.p();
        }
    }
}
