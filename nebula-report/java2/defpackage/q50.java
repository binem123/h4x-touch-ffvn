package defpackage;

import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.view.View;
import android.widget.LinearLayout;
import org.chromium.net.R;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class q50 {
    public final View a;
    public final View b;
    public ColorStateList c;
    public boolean d;
    public boolean e = true;
    public boolean f = false;
    public p50 g;

    public q50(LinearLayout linearLayout) {
        this.a = linearLayout;
        this.b = linearLayout;
        linearLayout.setOnClickListener(new d4(8, this));
        a();
    }

    public final void a() {
        int i;
        ColorStateList colorStateList;
        if (this.d) {
            i = R.drawable.bg_floating_icon_active;
        } else {
            i = R.drawable.bg_floating_icon_inactive;
        }
        View view = this.b;
        view.setBackgroundResource(i);
        if (view.getBackground() != null) {
            Drawable mutate = view.getBackground().mutate();
            if (this.d) {
                colorStateList = this.c;
            } else {
                colorStateList = null;
            }
            mutate.setTintList(colorStateList);
        }
        this.a.setSelected(this.d);
        this.f = true;
    }

    public final void b(boolean z) {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            this.a.post(new x40(this, z, 1));
        } else {
            if (this.d == z && this.f) {
                return;
            }
            this.d = z;
            a();
        }
    }
}
