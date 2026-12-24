package defpackage;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import java.util.ArrayList;
import java.util.WeakHashMap;
import org.chromium.net.R;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class si extends tb {
    public BottomSheetBehavior g;
    public FrameLayout h;
    public CoordinatorLayout i;
    public FrameLayout j;
    public boolean k;
    public boolean l;
    public boolean m;
    public ri n;
    public final boolean o;
    public id p;
    public final qi q;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public si(Context context, int i) {
        super(context, i);
        if (i == 0) {
            TypedValue typedValue = new TypedValue();
            if (context.getTheme().resolveAttribute(R.attr.bottomSheetDialogTheme, typedValue, true)) {
                i = typedValue.resourceId;
            } else {
                i = R.style.Theme_Design_Light_BottomSheetDialog;
            }
        }
        this.k = true;
        this.l = true;
        this.q = new qi(this);
        f().i(1);
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
        this.o = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public final void cancel() {
        if (this.g == null) {
            g();
        }
        super.cancel();
    }

    public final void g() {
        if (this.h == null) {
            FrameLayout frameLayout = (FrameLayout) View.inflate(getContext(), R.layout.design_bottom_sheet_dialog, null);
            this.h = frameLayout;
            this.i = (CoordinatorLayout) this.h.findViewById(R.id.coordinator);
            FrameLayout frameLayout2 = (FrameLayout) this.h.findViewById(R.id.design_bottom_sheet);
            this.j = frameLayout2;
            BottomSheetBehavior B = BottomSheetBehavior.B(frameLayout2);
            this.g = B;
            ArrayList arrayList = B.a0;
            qi qiVar = this.q;
            if (!arrayList.contains(qiVar)) {
                arrayList.add(qiVar);
            }
            this.g.I(this.k);
            this.p = new id(this.g, this.j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object, android.view.View$OnTouchListener] */
    public final FrameLayout h(View view, int i, ViewGroup.LayoutParams layoutParams) {
        g();
        CoordinatorLayout coordinatorLayout = (CoordinatorLayout) this.h.findViewById(R.id.coordinator);
        if (i != 0 && view == null) {
            view = getLayoutInflater().inflate(i, (ViewGroup) coordinatorLayout, false);
        }
        if (this.o) {
            FrameLayout frameLayout = this.h;
            v71 v71Var = new v71(11, this);
            WeakHashMap weakHashMap = ar1.a;
            tq1.b(frameLayout, v71Var);
        }
        this.j.removeAllViews();
        FrameLayout frameLayout2 = this.j;
        if (layoutParams == null) {
            frameLayout2.addView(view);
        } else {
            frameLayout2.addView(view, layoutParams);
        }
        coordinatorLayout.findViewById(R.id.touch_outside).setOnClickListener(new h3(2, this));
        ar1.h(this.j, new oi(this, 0));
        this.j.setOnTouchListener(new Object());
        return this.h;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0040  */
    @Override // android.app.Dialog, android.view.Window.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onAttachedToWindow() {
        boolean z;
        FrameLayout frameLayout;
        CoordinatorLayout coordinatorLayout;
        ri riVar;
        int i;
        super.onAttachedToWindow();
        Window window = getWindow();
        if (window != null) {
            if (this.o) {
                if (Build.VERSION.SDK_INT < 35) {
                    i = window.getNavigationBarColor();
                } else {
                    i = 0;
                }
                if (Color.alpha(i) < 255) {
                    z = true;
                    frameLayout = this.h;
                    if (frameLayout != null) {
                        frameLayout.setFitsSystemWindows(!z);
                    }
                    coordinatorLayout = this.i;
                    if (coordinatorLayout != null) {
                        coordinatorLayout.setFitsSystemWindows(!z);
                    }
                    bw1.v(window, !z);
                    riVar = this.n;
                    if (riVar != null) {
                        riVar.e(window);
                    }
                }
            }
            z = false;
            frameLayout = this.h;
            if (frameLayout != null) {
            }
            coordinatorLayout = this.i;
            if (coordinatorLayout != null) {
            }
            bw1.v(window, !z);
            riVar = this.n;
            if (riVar != null) {
            }
        }
        id idVar = this.p;
        if (idVar != null) {
            View view = (View) idVar.d;
            boolean z2 = this.k;
            ps0 ps0Var = (ps0) idVar.b;
            if (z2) {
                if (ps0Var != null) {
                    ps0Var.b((os0) idVar.c, view, false);
                }
            } else if (ps0Var != null) {
                ps0Var.c(view);
            }
        }
    }

    @Override // defpackage.tb, defpackage.to, android.app.Dialog
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            if (Build.VERSION.SDK_INT < 35) {
                window.setStatusBarColor(0);
            }
            window.addFlags(Integer.MIN_VALUE);
            window.setLayout(-1, -1);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onDetachedFromWindow() {
        ps0 ps0Var;
        ri riVar = this.n;
        if (riVar != null) {
            riVar.e(null);
        }
        id idVar = this.p;
        if (idVar != null && (ps0Var = (ps0) idVar.b) != null) {
            ps0Var.c((View) idVar.d);
        }
    }

    @Override // defpackage.to, android.app.Dialog
    public final void onStart() {
        super.onStart();
        BottomSheetBehavior bottomSheetBehavior = this.g;
        if (bottomSheetBehavior != null && bottomSheetBehavior.P == 5) {
            bottomSheetBehavior.K(4);
        }
    }

    @Override // android.app.Dialog
    public final void setCancelable(boolean z) {
        id idVar;
        super.setCancelable(z);
        if (this.k != z) {
            this.k = z;
            BottomSheetBehavior bottomSheetBehavior = this.g;
            if (bottomSheetBehavior != null) {
                bottomSheetBehavior.I(z);
            }
            if (getWindow() != null && (idVar = this.p) != null) {
                View view = (View) idVar.d;
                boolean z2 = this.k;
                ps0 ps0Var = (ps0) idVar.b;
                if (z2) {
                    if (ps0Var != null) {
                        ps0Var.b((os0) idVar.c, view, false);
                    }
                } else if (ps0Var != null) {
                    ps0Var.c(view);
                }
            }
        }
    }

    @Override // android.app.Dialog
    public final void setCanceledOnTouchOutside(boolean z) {
        super.setCanceledOnTouchOutside(z);
        if (z && !this.k) {
            this.k = true;
        }
        this.l = z;
        this.m = true;
    }

    @Override // defpackage.tb, defpackage.to, android.app.Dialog
    public final void setContentView(View view) {
        super.setContentView(h(view, 0, null));
    }

    @Override // defpackage.tb, defpackage.to, android.app.Dialog
    public final void setContentView(int i) {
        super.setContentView(h(null, i, null));
    }

    @Override // defpackage.tb, defpackage.to, android.app.Dialog
    public final void setContentView(View view, ViewGroup.LayoutParams layoutParams) {
        super.setContentView(h(view, 0, layoutParams));
    }

    public si(Context context) {
        this(context, 0);
        TypedArray obtainStyledAttributes = getContext().getTheme().obtainStyledAttributes(new int[]{R.attr.enableEdgeToEdge});
        this.o = obtainStyledAttributes.getBoolean(0, false);
        obtainStyledAttributes.recycle();
    }
}
