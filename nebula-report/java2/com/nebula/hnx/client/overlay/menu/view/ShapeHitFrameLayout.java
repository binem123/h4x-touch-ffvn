package com.nebula.hnx.client.overlay.menu.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Region;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import defpackage.s42;
import defpackage.t31;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class ShapeHitFrameLayout extends FrameLayout {
    public final Path a;
    public final float b;
    public final float c;
    public final Path d;
    public final Matrix e;
    public final Region f;
    public final Region g;
    public boolean h;
    public View i;
    public boolean j;
    public final Matrix k;
    public final Matrix l;
    public final Matrix m;

    public ShapeHitFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.d = new Path();
        this.e = new Matrix();
        this.f = new Region();
        this.g = new Region();
        this.h = false;
        this.j = false;
        this.k = new Matrix();
        this.l = new Matrix();
        this.m = new Matrix();
        if (attributeSet == null) {
            return;
        }
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t31.b);
        try {
            String string = typedArrayObtainStyledAttributes.getString(0);
            float f = typedArrayObtainStyledAttributes.getFloat(2, 0.0f);
            float f2 = typedArrayObtainStyledAttributes.getFloat(1, 0.0f);
            if (TextUtils.isEmpty(string) || f <= 0.0f || f2 <= 0.0f) {
                this.a = null;
                this.h = false;
            } else {
                try {
                    this.a = s42.n(string);
                } catch (RuntimeException unused) {
                    this.a = null;
                }
                this.b = f;
                this.c = f2;
                c(getWidth(), getHeight());
            }
            typedArrayObtainStyledAttributes.recycle();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static void b(View view, Matrix matrix) {
        matrix.reset();
        while (true) {
            matrix.postConcat(view.getMatrix());
            matrix.postTranslate(view.getLeft(), view.getTop());
            Object parent = view.getParent();
            if (!(parent instanceof View)) {
                return;
            }
            view = (View) parent;
            matrix.postTranslate(-view.getScrollX(), -view.getScrollY());
        }
    }

    public final boolean a(View view, MotionEvent motionEvent) {
        Matrix matrix = this.k;
        b(this, matrix);
        Matrix matrix2 = this.l;
        b(view, matrix2);
        Matrix matrix3 = this.m;
        matrix2.invert(matrix3);
        matrix.postConcat(matrix3);
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        motionEventObtain.transform(matrix);
        boolean zDispatchTouchEvent = view.dispatchTouchEvent(motionEventObtain);
        motionEventObtain.recycle();
        return zDispatchTouchEvent;
    }

    public final void c(int i, int i2) {
        this.h = false;
        if (this.a == null || i <= 0 || i2 <= 0) {
            return;
        }
        float f = i / this.b;
        float f2 = i2 / this.c;
        Matrix matrix = this.e;
        matrix.setScale(f, f2);
        Path path = this.d;
        path.reset();
        this.a.transform(matrix, path);
        Region region = this.g;
        region.set(0, 0, i, i2);
        this.h = this.f.setPath(path, region);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        Region region = this.f;
        if (actionMasked == 0) {
            if (getId() != -1) {
                getResources().getResourceEntryName(getId());
            }
            motionEvent.getX();
            motionEvent.getY();
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            if (this.h) {
                region.contains((int) x, (int) y);
            }
        }
        int actionMasked2 = motionEvent.getActionMasked();
        if (this.j && actionMasked2 != 0) {
            View view = this.i;
            if (view != null) {
                a(view, motionEvent);
            }
            if (actionMasked2 != 1 && actionMasked2 != 3) {
                return true;
            }
            this.j = false;
            return true;
        }
        if (actionMasked2 == 0) {
            this.j = false;
        }
        if (!this.h) {
            return super.dispatchTouchEvent(motionEvent);
        }
        if (actionMasked2 == 0) {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (this.h && !region.contains((int) x2, (int) y2)) {
                View view2 = this.i;
                if (view2 == null || !view2.isShown() || !a(this.i, motionEvent)) {
                    return false;
                }
                this.j = true;
                return true;
            }
        }
        super.dispatchTouchEvent(motionEvent);
        return true;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        c(i, i2);
    }

    public void setPassThroughView(View view) {
        this.i = view;
    }

    public ShapeHitFrameLayout(Context context) {
        super(context);
        this.d = new Path();
        this.e = new Matrix();
        this.f = new Region();
        this.g = new Region();
        this.h = false;
        this.j = false;
        this.k = new Matrix();
        this.l = new Matrix();
        this.m = new Matrix();
    }
}
