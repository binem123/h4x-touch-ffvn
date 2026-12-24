package com.nebula.hnx.activity.fragment;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.os.Bundle;
import android.transition.Fade;
import android.transition.Transition;
import android.transition.TransitionInflater;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.nebula.hnx.activity.fragment.d;
import com.nebula.hnx.adb.server.service.NebulaUserService;
import com.nebula.hnx.client.widget.GlassFrameLayout;
import com.nebula.hnx.client.widget.LiquidGlassLayout;
import defpackage.ar1;
import defpackage.c90;
import defpackage.cw1;
import defpackage.d3;
import defpackage.mn0;
import defpackage.pw;
import defpackage.t5;
import defpackage.tq1;
import defpackage.uo;
import defpackage.vq0;
import defpackage.wq0;
import defpackage.wu;
import defpackage.zg;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.chromium.net.R;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public class d extends zg {
    public static final int[] e0 = {R.string.header_game, R.string.header_account, R.string.header_setting};
    public ViewPager2 U;
    public TextView V;
    public TextView W;
    public LiquidGlassLayout X;
    public LinearLayout Y;
    public LinearLayout Z;
    public LinearLayout a0;
    public vq0 b0;
    public int c0 = 0;
    public int d0 = -1;

    @Override // defpackage.n70
    public final void A() {
        this.C = true;
    }

    @Override // defpackage.n70
    public final void B(Bundle bundle) {
        bundle.putInt("TAB", this.c0);
    }

    @Override // defpackage.n70
    public final void E(View view, Bundle bundle) {
        final int i = 1;
        g().q = true;
        view.getViewTreeObserver().addOnPreDrawListener(new wq0(this, view));
        View findViewById = view.findViewById(R.id.bottomTab);
        final int i2 = 3;
        pw pwVar = new pw(findViewById, findViewById.getLayoutParams().height, 3);
        WeakHashMap weakHashMap = ar1.a;
        tq1.b(view, pwVar);
        ViewPager2 viewPager2 = (ViewPager2) view.findViewById(R.id.viewPager);
        this.U = viewPager2;
        final int i3 = 0;
        viewPager2.setSaveEnabled(false);
        LiquidGlassLayout liquidGlassLayout = (LiquidGlassLayout) view.findViewById(R.id.tabContainer);
        this.X = liquidGlassLayout;
        liquidGlassLayout.setBackdrop(this.U);
        this.X.setOnTabSelectedListener(new t5(13, this));
        ((GlassFrameLayout) view.findViewById(R.id.headerBar)).setBackdrop(this.U);
        ((GlassFrameLayout) view.findViewById(R.id.userIdGlass)).setBackdrop(this.U);
        this.Y = (LinearLayout) view.findViewById(R.id.tab_game);
        this.Z = (LinearLayout) view.findViewById(R.id.tab_account);
        this.a0 = (LinearLayout) view.findViewById(R.id.tab_setting);
        this.V = (TextView) view.findViewById(R.id.txt_user_id);
        this.W = (TextView) view.findViewById(R.id.txt_header_title);
        this.V.setOnClickListener(new View.OnClickListener(this) { // from class: uq0
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i4 = i3;
                d dVar = this.b;
                switch (i4) {
                    case 0:
                        if (NebulaUserService.isConnected()) {
                            ((ClipboardManager) dVar.J().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(dVar.J().getString(R.string.nebula_id), dVar.V.getText().toString()));
                            Toast.makeText(dVar.J(), R.string.copy, 0).show();
                            return;
                        } else {
                            dVar.M().q();
                            return;
                        }
                    case 1:
                        if (dVar.d0 != 0) {
                            dVar.U.c(0, true);
                            return;
                        }
                        return;
                    case 2:
                        if (dVar.d0 != 1) {
                            dVar.U.c(1, true);
                            return;
                        }
                        return;
                    default:
                        if (dVar.d0 != 2) {
                            dVar.U.c(2, true);
                            return;
                        }
                        return;
                }
            }
        });
        if (bundle != null) {
            this.c0 = bundle.getInt("TAB", this.c0);
        }
        ((RecyclerView) this.U.getChildAt(0)).setItemAnimator(null);
        this.U.setAdapter(new androidx.viewpager2.adapter.a(I()));
        this.U.setOffscreenPageLimit(4);
        this.U.c(this.c0, false);
        int i4 = this.c0;
        this.d0 = i4;
        this.X.setSelectedIndex(i4);
        N(this.c0, false);
        ViewPager2 viewPager22 = this.U;
        final int i5 = 2;
        ((ArrayList) viewPager22.c.b).add(new uo(2, this));
        this.Y.setOnClickListener(new View.OnClickListener(this) { // from class: uq0
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i42 = i;
                d dVar = this.b;
                switch (i42) {
                    case 0:
                        if (NebulaUserService.isConnected()) {
                            ((ClipboardManager) dVar.J().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(dVar.J().getString(R.string.nebula_id), dVar.V.getText().toString()));
                            Toast.makeText(dVar.J(), R.string.copy, 0).show();
                            return;
                        } else {
                            dVar.M().q();
                            return;
                        }
                    case 1:
                        if (dVar.d0 != 0) {
                            dVar.U.c(0, true);
                            return;
                        }
                        return;
                    case 2:
                        if (dVar.d0 != 1) {
                            dVar.U.c(1, true);
                            return;
                        }
                        return;
                    default:
                        if (dVar.d0 != 2) {
                            dVar.U.c(2, true);
                            return;
                        }
                        return;
                }
            }
        });
        this.Z.setOnClickListener(new View.OnClickListener(this) { // from class: uq0
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i42 = i5;
                d dVar = this.b;
                switch (i42) {
                    case 0:
                        if (NebulaUserService.isConnected()) {
                            ((ClipboardManager) dVar.J().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(dVar.J().getString(R.string.nebula_id), dVar.V.getText().toString()));
                            Toast.makeText(dVar.J(), R.string.copy, 0).show();
                            return;
                        } else {
                            dVar.M().q();
                            return;
                        }
                    case 1:
                        if (dVar.d0 != 0) {
                            dVar.U.c(0, true);
                            return;
                        }
                        return;
                    case 2:
                        if (dVar.d0 != 1) {
                            dVar.U.c(1, true);
                            return;
                        }
                        return;
                    default:
                        if (dVar.d0 != 2) {
                            dVar.U.c(2, true);
                            return;
                        }
                        return;
                }
            }
        });
        this.a0.setOnClickListener(new View.OnClickListener(this) { // from class: uq0
            public final /* synthetic */ d b;

            {
                this.b = this;
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                int i42 = i2;
                d dVar = this.b;
                switch (i42) {
                    case 0:
                        if (NebulaUserService.isConnected()) {
                            ((ClipboardManager) dVar.J().getSystemService("clipboard")).setPrimaryClip(ClipData.newPlainText(dVar.J().getString(R.string.nebula_id), dVar.V.getText().toString()));
                            Toast.makeText(dVar.J(), R.string.copy, 0).show();
                            return;
                        } else {
                            dVar.M().q();
                            return;
                        }
                    case 1:
                        if (dVar.d0 != 0) {
                            dVar.U.c(0, true);
                            return;
                        }
                        return;
                    case 2:
                        if (dVar.d0 != 1) {
                            dVar.U.c(1, true);
                            return;
                        }
                        return;
                    default:
                        if (dVar.d0 != 2) {
                            dVar.U.c(2, true);
                            return;
                        }
                        return;
                }
            }
        });
        c90 c90Var = this.N;
        if (c90Var != null) {
            c90Var.f();
            c90Var.c.a(new wu() { // from class: com.nebula.hnx.activity.fragment.MainFragment$4
                @Override // defpackage.wu
                public final void c(mn0 mn0Var) {
                    NebulaUserService.removeConnectionBinderListener(d.this.b0);
                }

                @Override // defpackage.wu
                public final void f(mn0 mn0Var) {
                    NebulaUserService.addConnectionBinderListener(d.this.b0);
                }
            });
        } else {
            cw1.t("Can't access the Fragment View's LifecycleOwner when getView() is null i.e., before onCreateView() or after onDestroyView()");
        }
    }

    public final void N(int i, boolean z) {
        if (i >= 0 && i < 3) {
            String l = l(e0[i]);
            if (!l.contentEquals(this.W.getText())) {
                this.W.animate().cancel();
                TextView textView = this.W;
                if (!z) {
                    textView.setText(l);
                    this.W.setAlpha(1.0f);
                } else {
                    textView.animate().alpha(0.0f).setDuration(120L).withEndAction(new d3(26, this, l)).start();
                }
            }
        }
    }

    @Override // defpackage.n70
    public final void t(Bundle bundle) {
        super.t(bundle);
        I();
        Transition inflateTransition = TransitionInflater.from(J()).inflateTransition(android.R.transition.move);
        inflateTransition.setDuration(500L);
        inflateTransition.setInterpolator(new AccelerateDecelerateInterpolator());
        g().m = inflateTransition;
        g().i = new Fade().setDuration(400L).setStartDelay(200L);
        this.b0 = new vq0(this);
    }

    @Override // defpackage.n70
    public final View u(LayoutInflater layoutInflater, ViewGroup viewGroup) {
        return layoutInflater.inflate(R.layout.fragment_main, viewGroup, false);
    }

    @Override // defpackage.n70
    public final void v() {
        this.C = true;
        NebulaUserService.removeConnectionBinderListener(this.b0);
    }
}
