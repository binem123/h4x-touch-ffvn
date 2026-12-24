package com.nebula.hnx.client.widget;

import android.animation.TimeInterpolator;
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

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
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
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, t31.a, 0, 0);
        this.i = obtainStyledAttributes.getDimension(8, f * 3.0f);
        this.j = obtainStyledAttributes.getDimension(9, Float.MAX_VALUE);
        this.k = obtainStyledAttributes.getFloat(11, 1.15f);
        this.l = obtainStyledAttributes.getFloat(18, 0.7f);
        this.m = obtainStyledAttributes.getColor(2, -1);
        int color = obtainStyledAttributes.getColor(15, -14552664);
        this.n = color;
        paint.setColor(obtainStyledAttributes.getColor(7, 704643071));
        this.p = obtainStyledAttributes.getDrawable(10);
        obtainStyledAttributes.recycle();
        this.o = ViewConfiguration.get(context).getScaledTouchSlop();
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(jc0Var.m);
        paint3.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        if (Build.VERSION.SDK_INT >= 33) {
            int C = on2.C(context);
            if ((C == 0 ? on2.l(context) : C) == 1) {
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
        TimeInterpolator decelerateInterpolator;
        ValueAnimator valueAnimator = this.t;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.x, f);
        this.t = ofFloat;
        ofFloat.setDuration(260L);
        ValueAnimator valueAnimator2 = this.t;
        if (f > this.x) {
            decelerateInterpolator = new OvershootInterpolator(2.0f);
        } else {
            decelerateInterpolator = new DecelerateInterpolator();
        }
        valueAnimator2.setInterpolator(decelerateInterpolator);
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
            if (z) {
                return f3 - ((f3 - f4) * 0.3f);
            }
            return f3;
        }
        if (f4 > right) {
            if (z) {
                return ((f4 - right) * 0.3f) + right;
            }
            return right;
        }
        return f4;
    }

    public final void c(Canvas canvas) {
        Drawable drawable = this.p;
        if (drawable != null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    drawable.setBounds(childAt.getLeft(), childAt.getTop(), childAt.getRight(), childAt.getBottom());
                    drawable.draw(canvas);
                }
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
            float min = Math.min(Math.abs(f - childAt.getLeft()), Math.abs(f - childAt.getRight()));
            if (min < f2) {
                i = i2;
                f2 = min;
            }
        }
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float right;
        float width;
        float f;
        float f2;
        RenderEffect createRuntimeShaderEffect;
        float f3;
        c(canvas);
        int i = this.v;
        if (i >= 0 && i < getChildCount()) {
            View childAt = getChildAt(this.v);
            boolean z = this.z;
            float f4 = 2.0f;
            float f5 = this.i;
            if (z) {
                right = b(true);
                width = this.D;
            } else {
                right = (childAt.getRight() + childAt.getLeft()) / 2.0f;
                width = childAt.getWidth() - (f5 * 2.0f);
            }
            long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
            if (!this.E) {
                this.G = right;
                this.I = width;
                this.H = 0.0f;
                this.J = 0.0f;
                this.E = true;
                f = 2.0f;
            } else {
                float min = Math.min(((float) (currentAnimationTimeMillis - this.F)) / 1000.0f, 0.032f);
                int max = Math.max(1, (int) Math.ceil(min / 0.004f));
                float f6 = min / max;
                float sqrt = this.l * 2.0f * ((float) Math.sqrt(380.0d));
                int i2 = 0;
                while (i2 < max) {
                    float f7 = this.H;
                    float f8 = f4;
                    float f9 = this.G;
                    float f10 = ((((f9 - right) * (-380.0f)) - (sqrt * f7)) * f6) + f7;
                    this.H = f10;
                    this.G = (f10 * f6) + f9;
                    float f11 = this.J;
                    float f12 = this.I;
                    float f13 = ((((f12 - width) * (-380.0f)) - (sqrt * f11)) * f6) + f11;
                    this.J = f13;
                    this.I = (f13 * f6) + f12;
                    i2++;
                    f4 = f8;
                }
                f = f4;
                if (Math.abs(this.G - right) < 0.3f && Math.abs(this.H) < 3.0f && Math.abs(this.I - width) < 0.3f && Math.abs(this.J) < 3.0f) {
                    this.G = right;
                    this.I = width;
                    this.H = 0.0f;
                    this.J = 0.0f;
                } else {
                    postInvalidateOnAnimation();
                }
            }
            this.F = currentAnimationTimeMillis;
            RectF rectF = this.c;
            rectF.set(this.G - (this.I / f), childAt.getTop() + f5, (this.I / f) + this.G, childAt.getBottom() - f5);
            float abs = Math.abs(this.H) / this.h;
            this.y = Math.max(this.x, Math.min(abs / 900.0f, 1.0f) * 0.6f);
            int childCount = getChildCount();
            if (this.u.length != childCount) {
                this.u = new int[childCount];
            }
            RenderNode renderNode = this.q;
            if (renderNode != null) {
                f2 = Math.min(1.0f, this.y);
            } else {
                f2 = 0.0f;
            }
            for (int i3 = 0; i3 < childCount; i3++) {
                View childAt2 = getChildAt(i3);
                float min2 = Math.min(rectF.right, childAt2.getRight()) - Math.max(rectF.left, childAt2.getLeft());
                float min3 = Math.min(rectF.width(), childAt2.getWidth());
                if (min3 > 0.0f) {
                    f3 = Math.max(0.0f, Math.min(1.0f, min2 / min3));
                } else {
                    f3 = 0.0f;
                }
                int i4 = this.n;
                int i5 = this.m;
                int b = un.b(un.b(i5, f3, i4), f2, i5);
                int[] iArr = this.u;
                if (b != iArr[i3]) {
                    iArr[i3] = b;
                    f(childAt2, b);
                }
            }
            float min4 = Math.min(abs / 3500.0f, 0.22f);
            float width2 = ((((this.y * 0.1f) + 1.0f) + min4) * rectF.width()) / f;
            float height = ((((this.y * 0.16f) + 1.0f) - (min4 * 0.5f)) * rectF.height()) / f;
            float centerX = rectF.centerX();
            float centerY = rectF.centerY();
            RectF rectF2 = this.d;
            rectF2.set(centerX - width2, centerY - height, centerX + width2, centerY + height);
            float min5 = Math.min(this.j, Math.min(width2, height));
            int save = canvas.save();
            jc0 jc0Var = this.a;
            canvas.clipPath(jc0Var.b);
            Paint paint = this.e;
            canvas.drawRoundRect(rectF2, min5, min5, paint);
            canvas.restoreToCount(save);
            super.dispatchDraw(canvas);
            if (Build.VERSION.SDK_INT >= 33 && this.y > 0.001f && canvas.isHardwareAccelerated() && renderNode != null && this.r != null) {
                int i6 = jc0Var.v;
                RenderNode renderNode2 = jc0Var.s;
                RecordingCanvas beginRecording = renderNode.beginRecording();
                float f14 = i6;
                try {
                    beginRecording.translate(f14, f14);
                    if (renderNode2 != null && renderNode2.hasDisplayList()) {
                        beginRecording.drawRenderNode(renderNode2);
                    }
                    beginRecording.drawPaint(jc0Var.d);
                    c(beginRecording);
                    beginRecording.drawRoundRect(rectF2, min5, min5, paint);
                    beginRecording.saveLayer(null, this.g);
                    super.dispatchDraw(beginRecording);
                    beginRecording.restore();
                    renderNode.endRecording();
                    this.r.setFloatUniform("center", rectF2.centerX() + f14, rectF2.centerY() + f14);
                    this.r.setFloatUniform("halfSize", rectF2.width() / f, rectF2.height() / f);
                    this.r.setFloatUniform("radius", min5);
                    this.r.setFloatUniform("refractionHeight", min5);
                    this.r.setFloatUniform("refractionAmount", jc0Var.l);
                    this.r.setFloatUniform("zoom", (Math.min(1.0f, this.y) * (this.k - 1.0f)) + 1.0f);
                    createRuntimeShaderEffect = RenderEffect.createRuntimeShaderEffect(this.r, "content");
                    renderNode.setRenderEffect(createRuntimeShaderEffect);
                    renderNode.setAlpha(Math.min(1.0f, this.y));
                    Path path = this.b;
                    path.reset();
                    path.addRoundRect(rectF2, min5, min5, Path.Direction.CW);
                    int save2 = canvas.save();
                    canvas.clipPath(path);
                    canvas.drawRenderNode(renderNode);
                    canvas.restoreToCount(save2);
                } catch (Throwable th) {
                    renderNode.endRecording();
                    throw th;
                }
            }
            int min6 = (int) (Math.min(1.0f, this.y) * 255.0f);
            if (min6 > 0) {
                Paint paint2 = this.f;
                paint2.setAlpha(min6);
                canvas.drawRoundRect(rectF2, min5, min5, paint2);
                return;
            }
            return;
        }
        super.dispatchDraw(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        int i = this.v;
        if (i >= 0 && i < getChildCount() && this.E && isEnabled()) {
            int actionMasked = motionEvent.getActionMasked();
            e4 e4Var = this.K;
            if (actionMasked != 0) {
                if (actionMasked != 1) {
                    if (actionMasked != 2) {
                        if (actionMasked == 3) {
                            removeCallbacks(e4Var);
                            if (this.z) {
                                d(b(false));
                                this.z = false;
                                a(0.0f);
                                invalidate();
                                return true;
                            }
                        }
                    } else {
                        float x = motionEvent.getX();
                        this.B = x;
                        if (this.z) {
                            int d = d(b(false));
                            if (d != this.w) {
                                this.w = d;
                                performHapticFeedback(4);
                            }
                            invalidate();
                            return true;
                        }
                        if (Math.abs(x - this.A) > this.o) {
                            removeCallbacks(e4Var);
                            e();
                            return true;
                        }
                    }
                } else {
                    removeCallbacks(e4Var);
                    if (this.z) {
                        int d2 = d(b(false));
                        this.z = false;
                        a(0.0f);
                        if (d2 != this.v) {
                            this.v = d2;
                            ko0 ko0Var = this.s;
                            if (ko0Var != null) {
                                ko0Var.a(d2);
                            }
                            invalidate();
                        }
                        invalidate();
                        return true;
                    }
                    int d3 = d(motionEvent.getX());
                    if (d3 != this.v) {
                        this.v = d3;
                        ko0 ko0Var2 = this.s;
                        if (ko0Var2 != null) {
                            ko0Var2.a(d3);
                        }
                        invalidate();
                        return true;
                    }
                }
                return true;
            }
            float x2 = motionEvent.getX();
            this.B = x2;
            this.A = x2;
            this.z = false;
            postDelayed(e4Var, 200L);
            return true;
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        jc0 jc0Var = this.a;
        jc0Var.a(canvas);
        super.draw(canvas);
        jc0Var.b(canvas);
    }

    public final void e() {
        float f;
        this.z = true;
        this.D = this.I;
        float f2 = this.A;
        RectF rectF = this.c;
        if (f2 >= rectF.left && f2 <= rectF.right) {
            f = this.G - f2;
        } else {
            f = 0.0f;
        }
        this.C = f;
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
        if (z && !this.z) {
            this.E = false;
        }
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
        if (i != this.v && !this.z) {
            this.v = i;
            invalidate();
        }
    }

    public LiquidGlassLayout(Context context) {
        this(context, null);
    }
}
