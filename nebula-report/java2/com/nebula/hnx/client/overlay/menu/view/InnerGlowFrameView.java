package com.nebula.hnx.client.overlay.menu.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import defpackage.ah0;
import defpackage.s42;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class InnerGlowFrameView extends View {
    public int a;
    public float b;
    public final Path c;
    public final Path d;
    public final ArrayList e;
    public final Paint f;

    public InnerGlowFrameView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 2224552;
        this.b = 0.0f;
        this.c = s42.n("M162.97,12.26l4.38,5h205.63l4.38,-5 M2.19,34.3v-13.88l14.69,-18.2h92.5 M2.19,114.91v17.01l14.06,15.7h93.13 M538,114.91v17.01l-14.06,15.7h-93.13 M538,34.3v-13.88l-14.69,-18.2h-92.5 M200.88,147.43h29.38l9.69,-13.13h60.31l10.94,13.13h28.13");
        this.d = new Path();
        this.e = new ArrayList();
        Paint paint = new Paint(1);
        this.f = paint;
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        paint.setStrokeJoin(Paint.Join.ROUND);
        paint.setAlpha(153);
    }

    public final void a(float f) {
        char c;
        ArrayList arrayList = this.e;
        arrayList.clear();
        int i = this.a;
        int i2 = (-16777216) | i;
        PathMeasure pathMeasure = new PathMeasure(this.d, false);
        char c2 = 2;
        float[] fArr = new float[2];
        float[] fArr2 = new float[2];
        while (true) {
            float length = pathMeasure.getLength();
            if (length <= 0.0f) {
                c = c2;
            } else {
                Path path = new Path();
                pathMeasure.getSegment(0.0f, length, path, true);
                pathMeasure.getPosTan(0.0f, fArr, null);
                pathMeasure.getPosTan(length, fArr2, null);
                float fHypot = (float) Math.hypot(fArr2[0] - fArr[0], fArr2[1] - fArr[1]);
                if (fHypot > 0.0f) {
                    length = fHypot;
                }
                float fMin = Math.min(f / length, 0.45f);
                c = c2;
                float[] fArr3 = new float[4];
                fArr3[0] = 0.0f;
                fArr3[1] = fMin;
                fArr3[c] = 1.0f - fMin;
                fArr3[3] = 1.0f;
                arrayList.add(new ah0(path, new LinearGradient(fArr[0], fArr[1], fArr2[0], fArr2[1], new int[]{i, i2, i2, i}, fArr3, Shader.TileMode.CLAMP)));
            }
            if (!pathMeasure.nextContour()) {
                return;
            } else {
                c2 = c;
            }
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        ArrayList arrayList = this.e;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ah0 ah0Var = (ah0) obj;
            LinearGradient linearGradient = ah0Var.b;
            Paint paint = this.f;
            paint.setShader(linearGradient);
            canvas.drawPath(ah0Var.a, paint);
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        if (i == 0 || i2 == 0) {
            return;
        }
        Matrix matrix = new Matrix();
        float f = i / 540.0f;
        matrix.setScale(f, i2 / 150.0f);
        this.c.transform(matrix, this.d);
        this.f.setStrokeWidth(1.0f * f);
        float f2 = f * 30.0f;
        this.b = f2;
        a(f2);
    }

    public void setGlowColor(int i) {
        int i2 = i & 16777215;
        if (i2 == this.a) {
            return;
        }
        this.a = i2;
        float f = this.b;
        if (f > 0.0f) {
            a(f);
            invalidate();
        }
    }
}
