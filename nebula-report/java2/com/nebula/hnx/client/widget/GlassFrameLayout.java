package com.nebula.hnx.client.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RenderNode;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.fc0;
import defpackage.jc0;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class GlassFrameLayout extends FrameLayout {
    public final jc0 a;

    public GlassFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        setWillNotDraw(false);
        this.a = new jc0(this, context, attributeSet);
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        jc0 jc0Var = this.a;
        jc0Var.a(canvas);
        super.draw(canvas);
        jc0Var.b(canvas);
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
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.a.c(i, i2);
    }

    public void setBackdrop(View view) {
        jc0 jc0Var = this.a;
        jc0Var.r = view;
        jc0Var.a.invalidate();
    }

    public void setShape(fc0 fc0Var) {
        jc0 jc0Var = this.a;
        jc0Var.u = fc0Var;
        ViewGroup viewGroup = jc0Var.a;
        if (viewGroup.getWidth() > 0 && viewGroup.getHeight() > 0) {
            jc0Var.c(viewGroup.getWidth(), viewGroup.getHeight());
        }
        viewGroup.invalidate();
    }

    public GlassFrameLayout(Context context) {
        this(context, null);
    }
}
