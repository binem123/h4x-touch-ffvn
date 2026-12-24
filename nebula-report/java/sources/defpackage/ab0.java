package defpackage;

import android.animation.ValueAnimator;
import android.app.Dialog;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.nebula.hnx.client.widget.LiquidGlassLayout;
import java.util.ArrayList;
import java.util.List;
import org.chromium.net.R;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class ab0 extends h41 {
    public final ra c;
    public final List d;
    public final PackageManager e;
    public final pr f;
    public final fb0 g;
    public final SharedPreferences h;
    public si j;
    public final ol1 k;
    public cx l;
    public View m;
    public View n;
    public FrameLayout o;
    public LinearLayout p;
    public LinearLayout q;
    public LiquidGlassLayout r;
    public ImageView s;
    public ImageView t;
    public TextView u;
    public TextView v;
    public TextView w;
    public int i = -1;
    public int x = -1;
    public float y = 0.0f;
    public boolean z = false;
    public boolean A = false;
    public boolean B = false;
    public int C = 0;
    public final Handler D = new Handler(Looper.getMainLooper());

    public ab0(ra raVar, ArrayList arrayList, pr prVar, fb0 fb0Var) {
        this.c = raVar;
        this.d = arrayList;
        this.e = raVar.getPackageManager();
        this.f = prVar;
        this.g = fb0Var;
        this.h = raVar.getSharedPreferences("mode_state", 0);
        this.k = new ol1(raVar);
        m();
    }

    @Override // defpackage.h41
    public final int c() {
        return this.d.size();
    }

    @Override // defpackage.h41
    public final long d(int i) {
        return ((ApplicationInfo) this.d.get(i)).packageName.hashCode();
    }

    @Override // defpackage.h41
    public final void g(e51 e51Var, int i) {
        za0 za0Var = (za0) e51Var;
        PackageManager packageManager = this.e;
        ApplicationInfo applicationInfo = (ApplicationInfo) this.d.get(i);
        ImageView imageView = za0Var.u;
        imageView.setImageDrawable(null);
        try {
            Drawable applicationIcon = packageManager.getApplicationIcon(applicationInfo.packageName);
            za0Var.v.setImageDrawable(applicationIcon);
            imageView.setImageDrawable(applicationIcon);
        } catch (PackageManager.NameNotFoundException e) {
            e.printStackTrace();
        }
        za0Var.w.setText(packageManager.getApplicationLabel(applicationInfo));
        za0Var.a.setOnClickListener(new sa0(0, this, za0Var, applicationInfo));
    }

    @Override // defpackage.h41
    public final e51 h(ViewGroup viewGroup) {
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_game, viewGroup, false);
        za0 za0Var = new za0(viewInflate);
        za0Var.u = (ImageView) viewInflate.findViewById(R.id.appIcon);
        za0Var.v = (ImageView) viewInflate.findViewById(R.id.appIconBg);
        za0Var.w = (TextView) viewInflate.findViewById(R.id.appName);
        return za0Var;
    }

    public final void n(float f, float f2, float f3, float f4) {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat((f - f2) / (f3 - f2), f4);
        valueAnimatorOfFloat.setDuration(150L);
        valueAnimatorOfFloat.addUpdateListener(new yv(4, this));
        valueAnimatorOfFloat.start();
    }

    public final String o(int i) {
        pr prVar = this.f;
        return pr.b((i == 1 ? prVar.k : prVar.j) / 10.0d);
    }

    public final void p() {
        this.k.l();
        cx cxVar = this.l;
        if (cxVar != null && cxVar.m != 2) {
            cxVar.k++;
            cxVar.c();
            cxVar.e();
            this.l = null;
        }
        si siVar = this.j;
        if (siVar != null && siVar.isShowing()) {
            try {
                this.j.dismiss();
            } catch (IllegalStateException unused) {
            }
        }
        this.j = null;
    }

    public final void q() {
        FrameLayout frameLayout;
        if (this.m == null || (frameLayout = this.o) == null) {
            return;
        }
        this.m.animate().x(frameLayout.getPaddingLeft()).setDuration(150L);
        this.n.setClipBounds(new Rect(0, 0, (int) (this.n.getWidth() * Math.max(0.0f, Math.min(0.0f, 1.0f))), this.n.getHeight()));
    }

    public final void r() {
        FrameLayout frameLayout = this.o;
        if (frameLayout != null) {
            frameLayout.setEnabled(true);
        }
        si siVar = this.j;
        if (siVar != null) {
            siVar.setCancelable(true);
        }
        q();
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void s(int i) {
        if (i != 1 && i != 2) {
            i = 2;
        }
        if (this.x == i) {
            return;
        }
        this.x = i;
        this.h.edit().putInt("mode", i).apply();
        boolean z = i == 1;
        this.p.setSelected(z);
        boolean z2 = !z;
        this.q.setSelected(z2);
        this.s.setSelected(z);
        this.t.setSelected(z2);
        this.u.setSelected(z);
        this.v.setSelected(z2);
        TextView textView = this.w;
        if (textView != null) {
            textView.setText(this.c.getString(z ? R.string.competitive : R.string.balance));
        }
        LiquidGlassLayout liquidGlassLayout = this.r;
        if (liquidGlassLayout != null) {
            liquidGlassLayout.setSelectedIndex(z2 ? 1 : 0);
        }
    }

    public final void t(boolean z) {
        ol1 ol1Var = this.k;
        if (!z) {
            ol1Var.l();
            return;
        }
        ra raVar = (ra) ol1Var.b;
        Dialog dialog = (Dialog) ol1Var.c;
        if ((dialog != null && dialog.isShowing()) || raVar.isFinishing() || raVar.isDestroyed()) {
            return;
        }
        Dialog dialog2 = new Dialog(raVar);
        ol1Var.c = dialog2;
        dialog2.setContentView(R.layout.dialog_loading);
        ((Dialog) ol1Var.c).setCancelable(false);
        Drawable drawable = ((ImageView) ((Dialog) ol1Var.c).findViewById(R.id.img_logo_fill)).getDrawable();
        ol1Var.d = drawable;
        drawable.setLevel(0);
        Window window = ((Dialog) ol1Var.c).getWindow();
        if (window != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.getAttributes().windowAnimations = R.style.CommonDialogAnimation;
            nc0.b(window, 0.5f);
        }
        ((Dialog) ol1Var.c).show();
        ol1Var.d(9000, 8000L, null);
    }

    public final void u() {
        cx cxVar = this.l;
        if (cxVar == null || !cxVar.g()) {
            pr prVar = this.f;
            if (prVar.d()) {
                return;
            }
            cx cxVar2 = new cx(this.c, prVar, new ta0(this));
            this.l = cxVar2;
            cxVar2.i();
        }
    }
}
