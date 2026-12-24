package com.nebula.hnx.client.overlay.menu.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public class PanelOutlineClipLayout extends FrameLayout {
    public final Path a;
    public View b;

    public PanelOutlineClipLayout(Context context) {
        super(context);
        this.a = new Path();
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
    }

    public final float a(float f) {
        return ((this.b.getWidth() / 540.0f) * f) + (this.b.getLeft() - getLeft());
    }

    public final float b(float f) {
        return (this.b.getBottom() - getTop()) - ((this.b.getHeight() / 150.0f) * (150.0f - f));
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        View view = this.b;
        if (view != null && view.getWidth() > 0 && this.b.getHeight() > 0) {
            float max = Math.max(getWidth(), getHeight()) * 2.0f;
            float b = b(148.09f);
            float b2 = b(134.92f);
            Path path = this.a;
            path.rewind();
            float f = -max;
            path.moveTo(f, b);
            path.lineTo(a(228.65f), b);
            path.lineTo(a(239.98f), b2);
            path.lineTo(a(300.04f), b2);
            path.lineTo(a(311.37f), b);
            path.lineTo(getWidth() + max, b);
            path.lineTo(getWidth() + max, getHeight() + max);
            path.lineTo(f, getHeight() + max);
            path.close();
            int save = canvas.save();
            canvas.clipPath(path);
            super.dispatchDraw(canvas);
            canvas.restoreToCount(save);
            return;
        }
        super.dispatchDraw(canvas);
    }

    public float getPanelEdgeY() {
        View view = this.b;
        if (view != null && view.getWidth() > 0 && this.b.getHeight() > 0) {
            return b(148.09f);
        }
        return 0.0f;
    }

    public void setPanelView(View view) {
        this.b = view;
        invalidate();
    }

    public PanelOutlineClipLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Path();
        setClipChildren(false);
        setClipToPadding(false);
        setWillNotDraw(false);
    }
}
