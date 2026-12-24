package com.nebula.hnx.client.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RecordingCanvas;
import android.graphics.RectF;
import android.graphics.RenderEffect;
import android.graphics.RenderNode;
import android.graphics.RuntimeShader;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import defpackage.e4;
import defpackage.jc0;
import defpackage.ko0;
import defpackage.l2;
import defpackage.on2;
import defpackage.t31;
import defpackage.un;
import defpackage.yv;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class LiquidGlassLayout extends LinearLayout {
    public static final /* synthetic */ int L = 0;
    public float A;
    public float B;
    public float C;
    public float D;
    public boolean E;
    public long F;
    public float G;
    public float H;
    public float I;
    public float J;
    public final e4 K;
    public final jc0 a;
    public final Path b;
    public final RectF c;
    public final RectF d;
    public final Paint e;
    public final Paint f;
    public final Paint g;
    public final float h;
    public final float i;
    public final float j;
    public final float k;
    public final float l;
    public final int m;
    public final int n;
    public final int o;
    public final Drawable p;
    public final RenderNode q;
    public final RuntimeShader r;
    public ko0 s;
    public ValueAnimator t;
    public int[] u;
    public int v;
    public int w;
    public float x;
    public float y;
    public boolean z;

    public LiquidGlassLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        this.b = new Path();
        this.c = new RectF();
        this.d = new RectF();
        Paint paint = new Paint(1);
        this.e = paint;
        Paint paint2 = new Paint(1);
        this.f = paint2;
        Paint paint3 = new Paint();
        this.g = paint3;
        this.u = new int[0];
        this.v = -1;
        this.w = -1;
        this.K = new e4(22, this);
        setWillNotDraw(false);
        jc0 jc0Var = new jc0(this, context, attributeSet);
        this.a = jc0Var;
        float f = getResources().getDisplayMetrics().density;
        this.h = f;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t31.a, 0, 0);
        this.i = typedArrayObtainStyledAttributes.getDimension(8, f * 3.0f);
        this.j = typedArrayObtainStyledAttributes.getDimension(9, Float.MAX_VALUE);
        this.k = typedArrayObtainStyledAttributes.getFloat(11, 1.15f);
        this.l = typedArrayObtainStyledAttributes.getFloat(18, 0.7f);
        this.m = typedArrayObtainStyledAttributes.getColor(2, -1);
        int color = typedArrayObtainStyledAttributes.getColor(15, -14552664);
        this.n = color;
        paint.setColor(typedArrayObtainStyledAttributes.getColor(7, 704643071));
        this.p = typedArrayObtainStyledAttributes.getDrawable(10);
        typedArrayObtainStyledAttributes.recycle();
        this.o = ViewConfiguration.get(context).getScaledTouchSlop();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(jc0Var.m);
        paint3.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        if (Build.VERSION.SDK_INT >= 33) {
            int iC = on2.C(context);
            if ((iC == 0 ? on2.l(context) : iC) == 1) {
                this.q = new RenderNode("LiquidGlassLens");
                this.r = l2.f();
            }
        }
    }

    public static void f(View view, int i) {
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(i);
            return;
        }
        if (view instanceof ImageView) {
            ((ImageView) view).setImageTintList(ColorStateList.valueOf(i));
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                f(viewGroup.getChildAt(i2), i);
            }
        }
    }

    public final void a(float f) {
        ValueAnimator valueAnimator = this.t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.x, f);
        this.t = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setDuration(260L);
        this.t.setInterpolator(f > this.x ? new OvershootInterpolator(2.0f) : new DecelerateInterpolator());
        this.t.addUpdateListener(new yv(6, this));
        this.t.start();
    }

    public final float b(boolean z) {
        float f = this.D / 2.0f;
        float left = getChildAt(0).getLeft();
        float f2 = this.i;
        float f3 = left + f2 + f;
        float right = (getChildAt(getChildCount() - 1).getRight() - f2) - f;
        float f4 = this.B + this.C;
        if (f4 < f3) {
            return z ? f3 - ((f3 - f4) * 0.3f) : f3;
        }
        if (f4 > right) {
            return z ? ((f4 - right) * 0.3f) + right : right;
        }
        return f4;
    }

    public final void c(Canvas canvas) {
        Drawable drawable = this.p;
        if (drawable == null) {
            return;
        }
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0) {
                drawable.setBounds(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                drawable.draw(canvas);
            }
        }
    }

    public final int d(float f) {
        float f2 = Float.MAX_VALUE;
        int i = 0;
        for (int i2 = 0; i2 < getChildCount(); i2++) {
            View childAt = getChildAt(i2);
            if (f >= childAt.getLeft() && f <= childAt.getRight()) {
                return i2;
            }
            float fMin = Math.min(Math.abs(f - childAt.getLeft()), Math.abs(f - childAt.getRight()));
            if (fMin < f2) {
                i = i2;
                f2 = fMin;
            }
        }
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float right;
        float width;
        float f;
        c(canvas);
        int i = this.v;
        if (i < 0 || i >= getChildCount()) {
            super.dispatchDraw(canvas);
            return;
        }
        View childAt = getChildAt(this.v);
        boolean z = this.z;
        float f2 = 2.0f;
        float f3 = this.i;
        if (z) {
            right = b(true);
            width = this.D;
        } else {
            right = (childAt.getRight() + childAt.getLeft()) / 2.0f;
            width = childAt.getWidth() - (f3 * 2.0f);
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        if (this.E) {
            float fMin = Math.min((jCurrentAnimationTimeMillis - this.F) / 1000.0f, 0.032f);
            int iMax = Math.max(1, (int) Math.ceil(fMin / 0.004f));
            float f4 = fMin / iMax;
            float fSqrt = this.l * 2.0f * ((float) Math.sqrt(380.0d));
            int i2 = 0;
            while (i2 < iMax) {
                float f5 = this.H;
                float f6 = f2;
                float f7 = this.G;
                float f8 = ((((f7 - right) * (-380.0f)) - (fSqrt * f5)) * f4) + f5;
                this.H = f8;
                this.G = (f8 * f4) + f7;
                float f9 = this.J;
                float f10 = this.I;
                float f11 = ((((f10 - width) * (-380.0f)) - (fSqrt * f9)) * f4) + f9;
                this.J = f11;
                this.I = (f11 * f4) + f10;
                i2++;
                f2 = f6;
            }
            f = f2;
            if (Math.abs(this.G - right) >= 0.3f || Math.abs(this.H) >= 3.0f || Math.abs(this.I - width) >= 0.3f || Math.abs(this.J) >= 3.0f) {
                postInvalidateOnAnimation();
            } else {
                this.G = right;
                this.I = width;
                this.H = 0.0f;
                this.J = 0.0f;
            }
        } else {
            this.G = right;
            this.I = width;
            this.H = 0.0f;
            this.J = 0.0f;
            this.E = true;
            f = 2.0f;
        }
        this.F = jCurrentAnimationTimeMillis;
        float f12 = this.G - (this.I / f);
        float top = childAt.getTop() + f3;
        float f13 = (this.I / f) + this.G;
        float bottom = childAt.getBottom() - f3;
        RectF rectF = this.c;
        rectF.set(f12, top, f13, bottom);
        float fAbs = Math.abs(this.H) / this.h;
        this.y = Math.max(this.x, Math.min(fAbs / 900.0f, 1.0f) * 0.6f);
        int childCount = getChildCount();
        if (this.u.length != childCount) {
            this.u = new int[childCount];
        }
        RenderNode renderNode = this.q;
        float fMin2 = renderNode != null ? Math.min(1.0f, this.y) : 0.0f;
        for (int i3 = 0; i3 < childCount; i3++) {
            View childAt2 = getChildAt(i3);
            float fMin3 = Math.min(rectF.right, childAt2.getRight()) - Math.max(rectF.left, childAt2.getLeft());
            float fMin4 = Math.min(rectF.width(), childAt2.getWidth());
            float fMax = fMin4 > 0.0f ? Math.max(0.0f, Math.min(1.0f, fMin3 / fMin4)) : 0.0f;
            int i4 = this.n;
            int i5 = this.m;
            int iB = un.b(un.b(i5, fMax, i4), fMin2, i5);
            int[] iArr = this.u;
            if (iB != iArr[i3]) {
                iArr[i3] = iB;
                f(childAt2, iB);
            }
        }
        float fMin5 = Math.min(fAbs / 3500.0f, 0.22f);
        float fWidth = ((((this.y * 0.1f) + 1.0f) + fMin5) * rectF.width()) / f;
        float fHeight = ((((this.y * 0.16f) + 1.0f) - (fMin5 * 0.5f)) * rectF.height()) / f;
        float fCenterX = rectF.centerX();
        float fCenterY = rectF.centerY();
        RectF rectF2 = this.d;
        rectF2.set(fCenterX - fWidth, fCenterY - fHeight, fCenterX + fWidth, fCenterY + fHeight);
        float fMin6 = Math.min(this.j, Math.min(fWidth, fHeight));
        int iSave = canvas.save();
        jc0 jc0Var = this.a;
        canvas.clipPath(jc0Var.b);
        Paint paint = this.e;
        canvas.drawRoundRect(rectF2, fMin6, fMin6, paint);
        canvas.restoreToCount(iSave);
        super.dispatchDraw(canvas);
        if (Build.VERSION.SDK_INT >= 33 && this.y > 0.001f && canvas.isHardwareAccelerated() && renderNode != null && this.r != null) {
            int i6 = jc0Var.v;
            RenderNode renderNode2 = jc0Var.s;
            RecordingCanvas recordingCanvasBeginRecording = renderNode.beginRecording();
            float f14 = i6;
            try {
                recordingCanvasBeginRecording.translate(f14, f14);
                if (renderNode2 != null && renderNode2.hasDisplayList()) {
                    recordingCanvasBeginRecording.drawRenderNode(renderNode2);
                }
                recordingCanvasBeginRecording.drawPaint(jc0Var.d);
                c(recordingCanvasBeginRecording);
                recordingCanvasBeginRecording.drawRoundRect(rectF2, fMin6, fMin6, paint);
                recordingCanvasBeginRecording.saveLayer(null, this.g);
                super.dispatchDraw(recordingCanvasBeginRecording);
                recordingCanvasBeginRecording.restore();
                renderNode.endRecording();
                this.r.setFloatUniform("center", rectF2.centerX() + f14, rectF2.centerY() + f14);
                this.r.setFloatUniform("halfSize", rectF2.width() / f, rectF2.height() / f);
                this.r.setFloatUniform("radius", fMin6);
                this.r.setFloatUniform("refractionHeight", fMin6);
                this.r.setFloatUniform("refractionAmount", jc0Var.l);
                this.r.setFloatUniform("zoom", (Math.min(1.0f, this.y) * (this.k - 1.0f)) + 1.0f);
                renderNode.setRenderEffect(RenderEffect.createRuntimeShaderEffect(this.r, "content"));
                renderNode.setAlpha(Math.min(1.0f, this.y));
                Path path = this.b;
                path.reset();
                path.addRoundRect(rectF2, fMin6, fMin6, Path.Direction.CW);
                int iSave2 = canvas.save();
                canvas.clipPath(path);
                canvas.drawRenderNode(renderNode);
                canvas.restoreToCount(iSave2);
            } catch (Throwable th) {
                renderNode.endRecording();
                throw th;
            }
        }
        int iMin = (int) (Math.min(1.0f, this.y) * 255.0f);
        if (iMin > 0) {
            Paint paint2 = this.f;
            paint2.setAlpha(iMin);
            canvas.drawRoundRect(rectF2, fMin6, fMin6, paint2);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i = this.v;
        if (i < 0 || i >= getChildCount() || !this.E || !isEnabled()) {
            return super.dispatchTouchEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        e4 e4Var = this.K;
        if (actionMasked == 0) {
            float x = motionEvent.getX();
            this.B = x;
            this.A = x;
            this.z = false;
            postDelayed(e4Var, 200L);
            return true;
        }
        if (actionMasked == 1) {
            removeCallbacks(e4Var);
            if (this.z) {
                int iD = d(b(false));
                this.z = false;
                a(0.0f);
                if (iD != this.v) {
                    this.v = iD;
                    ko0 ko0Var = this.s;
                    if (ko0Var != null) {
                        ko0Var.a(iD);
                    }
                    invalidate();
                }
                invalidate();
                return true;
            }
            int iD2 = d(motionEvent.getX());
            if (iD2 != this.v) {
                this.v = iD2;
                ko0 ko0Var2 = this.s;
                if (ko0Var2 != null) {
                    ko0Var2.a(iD2);
                }
                invalidate();
                return true;
            }
        } else if (actionMasked == 2) {
            float x2 = motionEvent.getX();
            this.B = x2;
            if (this.z) {
                int iD3 = d(b(false));
                if (iD3 != this.w) {
                    this.w = iD3;
                    performHapticFeedback(4);
                }
                invalidate();
                return true;
            }
            if (Math.abs(x2 - this.A) > this.o) {
                removeCallbacks(e4Var);
                e();
                return true;
            }
        } else if (actionMasked == 3) {
            removeCallbacks(e4Var);
            if (this.z) {
                d(b(false));
                this.z = false;
                a(0.0f);
                invalidate();
                return true;
            }
        }
        return true;
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        jc0 jc0Var = this.a;
        jc0Var.a(canvas);
        super.draw(canvas);
        jc0Var.b(canvas);
    }

    public final void e() {
        this.z = true;
        this.D = this.I;
        float f = this.A;
        RectF rectF = this.c;
        this.C = (f < rectF.left || f > rectF.right) ? 0.0f : this.G - f;
        this.w = d(b(false));
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        performHapticFeedback(6);
        a(1.0f);
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        jc0 jc0Var = this.a;
        jc0Var.a.getViewTreeObserver().addOnPreDrawListener(jc0Var.x);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        jc0 jc0Var = this.a;
        jc0Var.a.getViewTreeObserver().removeOnPreDrawListener(jc0Var.x);
        RenderNode renderNode = jc0Var.s;
        if (renderNode != null) {
            renderNode.discardDisplayList();
        }
        removeCallbacks(this.K);
        this.z = false;
        ValueAnimator valueAnimator = this.t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        RenderNode renderNode2 = this.q;
        if (renderNode2 != null) {
            renderNode2.discardDisplayList();
        }
        this.E = false;
        super.onDetachedFromWindow();
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (!z || this.z) {
            return;
        }
        this.E = false;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        jc0 jc0Var = this.a;
        jc0Var.c(i, i2);
        this.f.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i2, -1929379841, 452984831, Shader.TileMode.CLAMP));
        RenderNode renderNode = this.q;
        if (renderNode != null) {
            int i5 = jc0Var.v;
            int i6 = -i5;
            renderNode.setPosition(i6, i6, i + i5, i2 + i5);
        }
    }

    public void setBackdrop(View view) {
        jc0 jc0Var = this.a;
        jc0Var.r = view;
        jc0Var.a.invalidate();
    }

    public void setOnTabSelectedListener(ko0 ko0Var) {
        this.s = ko0Var;
    }

    public void setSelectedIndex(int i) {
        if (i == this.v || this.z) {
            return;
        }
        this.v = i;
        invalidate();
    }

    public LiquidGlassLayout(Context context) {
        this(context, null);
    }
}
