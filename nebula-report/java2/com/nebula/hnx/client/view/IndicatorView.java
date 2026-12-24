package com.nebula.hnx.client.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import defpackage.e4;
import defpackage.e6;
import defpackage.s42;
import defpackage.uw;
import defpackage.vg0;
import defpackage.yv;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public class IndicatorView extends View {
    public static final String[] j = {"M3.767,51.001c-0.142,0.375 -0.245,0.648 -0.245,0.648c-1.199,3.174 -2.11,5.351 -2.11,5.351h8.64c0,0 1.462,-2.381 2.681,-5.794c0.226,-0.633 0.442,-1.27 0.647,-1.91c0.005,-0.015 -8.992,-0.015 -8.998,0c-0.197,0.571 -0.402,1.14 -0.616,1.705z", "M13.804,47.925c-0.003,0.01 -0.006,0.021 -0.009,0.031c-0.058,0.194 -9.029,0.194 -8.967,0c0.003,-0.01 0.007,-0.021 0.01,-0.031c0.717,-2.245 1.308,-4.529 1.772,-6.837h8.609c0.055,0.032 0.118,0.05 0.185,0.05c0,0 0.008,0 0.022,0c-0.418,2.288 -0.958,4.554 -1.621,6.787z", "M15.65,39.831h-8.8c0.42,-2.328 0.713,-4.677 0.878,-7.036h8.588c-0.126,2.345 -0.291,4.715 -0.667,7.036z", "M7.79,24.587c0.127,2.314 0.132,4.636 0.015,6.952h8.656c0.08,-2.318 0.039,-4.64 -0.124,-6.952z", "M6.83,16.462c0.419,2.299 0.714,4.621 0.884,6.952h8.529c-0.206,-2.334 -0.535,-4.655 -0.988,-6.952z", "M4.739,8.17c0.733,2.254 1.338,4.548 1.815,6.868h8.405c-0.512,-2.323 -1.151,-4.617 -1.917,-6.868z", "M12.63,6.998c-0.355,-0.981 -0.735,-1.953 -1.14,-2.915c-1.032,-2.457 -1.715,-4.082 -1.715,-4.082h-8.362c0,0 0.7,1.289 1.522,3.308c0,0 0.11,0.269 0.26,0.64c0.41,1.007 0.793,2.024 1.149,3.05z"};
    public final Path[] a;
    public final int[] b;
    public final Paint c;
    public final Paint d;
    public float e;
    public ValueAnimator f;
    public vg0 g;
    public boolean h;
    public float i;

    public IndicatorView(Context context) {
        super(context);
        this.a = new Path[7];
        this.b = new int[7];
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = 0.0f;
        this.h = false;
        this.i = 0.0f;
        c();
    }

    public final void a(float f, long j2, e4 e4Var) {
        int i = 1;
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.e, f);
        this.f = ofFloat;
        ofFloat.setDuration(j2);
        this.f.setInterpolator(new DecelerateInterpolator(1.5f));
        this.f.addUpdateListener(new yv(5, this));
        if (e4Var != null) {
            this.f.addListener(new uw(e4Var, i));
        }
        this.f.start();
    }

    public final void b(float f) {
        this.e = f;
        int[] iArr = this.b;
        float length = iArr.length * f;
        for (int i = 0; i < iArr.length; i++) {
            float f2 = length - i;
            if (f2 <= 0.0f) {
                iArr[i] = 0;
            } else if (f2 >= 1.0f) {
                iArr[i] = 255;
            } else {
                iArr[i] = (int) (f2 * 255.0f);
            }
        }
        postInvalidateOnAnimation();
        vg0 vg0Var = this.g;
        if (vg0Var != null) {
            ((e6) vg0Var).d(f);
        }
    }

    public final void c() {
        for (int i = 0; i < 7; i++) {
            this.a[i] = s42.n(j[i]);
        }
        Paint.Style style = Paint.Style.FILL;
        this.d.setStyle(style);
        this.c.setStyle(style);
        setFillColor(Color.parseColor("#21F1A8"));
        setTrackColor(Color.parseColor("#2E3434"));
    }

    public final void d(float f) {
        float min;
        this.h = false;
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f = null;
        }
        if (f < 0.0f) {
            min = 0.0f;
        } else {
            min = Math.min(f, 1.0f);
        }
        this.i = min;
        this.h = true;
        b(0.0f);
        a(1.0f, 600L, new e4(18, this));
    }

    public final void e(int i, int i2) {
        LinearGradient linearGradient;
        Paint paint = this.d;
        paint.setColor(i);
        if (i == i2) {
            linearGradient = null;
        } else {
            linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, 60.0f, i, i2, Shader.TileMode.CLAMP);
        }
        paint.setShader(linearGradient);
        invalidate();
    }

    public final void f(float f, boolean z) {
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = Math.min(f, 1.0f);
        }
        if (this.h && z) {
            this.i = f2;
            return;
        }
        this.h = false;
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f = null;
        }
        if (z && isAttachedToWindow()) {
            a(f2, 450L, null);
        } else {
            b(f2);
        }
    }

    public float getProgress() {
        return this.e;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        this.h = false;
        ValueAnimator valueAnimator = this.f;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.f = null;
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.save();
        canvas.scale(getWidth() / 18.0f, getHeight() / 60.0f);
        Paint paint = this.d;
        int alpha = Color.alpha(paint.getColor());
        int i = 0;
        while (true) {
            Path[] pathArr = this.a;
            if (i < pathArr.length) {
                canvas.drawPath(pathArr[i], this.c);
                int i2 = this.b[i];
                if (i2 > 0) {
                    paint.setAlpha((i2 * alpha) / 255);
                    canvas.drawPath(pathArr[i], paint);
                }
                i++;
            } else {
                paint.setAlpha(alpha);
                canvas.restore();
                return;
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int i3 = (int) (size * 3.3333333f);
        if (View.MeasureSpec.getMode(i2) == 1073741824) {
            i3 = View.MeasureSpec.getSize(i2);
        }
        setMeasuredDimension(size, i3);
    }

    public void setFillColor(int i) {
        e(i, i);
    }

    public void setOnProgressChangeListener(vg0 vg0Var) {
        this.g = vg0Var;
        if (vg0Var != null) {
            ((e6) vg0Var).d(this.e);
        }
    }

    public void setTrackColor(int i) {
        this.c.setColor(i);
        invalidate();
    }

    public IndicatorView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Path[7];
        this.b = new int[7];
        this.c = new Paint(1);
        this.d = new Paint(1);
        this.e = 0.0f;
        this.h = false;
        this.i = 0.0f;
        c();
    }
}
