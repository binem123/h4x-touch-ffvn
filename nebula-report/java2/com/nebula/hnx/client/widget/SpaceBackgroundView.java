package com.nebula.hnx.client.widget;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import defpackage.yv;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class SpaceBackgroundView extends View {
    public static final /* synthetic */ int k = 0;
    public final Paint a;
    public final Paint b;
    public final Rect c;
    public final Paint d;
    public final Matrix e;
    public Drawable f;
    public Bitmap g;
    public Bitmap h;
    public ValueAnimator i;
    public float j;

    public SpaceBackgroundView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = new Paint(6);
        this.b = new Paint(4);
        this.c = new Rect();
        Paint paint = new Paint();
        this.d = paint;
        this.e = new Matrix();
        this.j = 1.0f;
        paint.setColor(-16777216);
    }

    public static void a(int[] iArr, int[] iArr2, int i, boolean z) {
        int i2 = z ? 64 : i;
        if (!z) {
            i = 64;
        }
        for (int i3 = 0; i3 < i; i3++) {
            int i4 = 0;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            for (int i8 = -4; i8 <= 4; i8++) {
                int iMax = Math.max(0, Math.min(i2 - 1, i8));
                int i9 = iArr[z ? (i3 * 64) + iMax : (iMax * 64) + i3];
                i4 += i9 >>> 24;
                i5 += (i9 >> 16) & 255;
                i6 += (i9 >> 8) & 255;
                i7 += i9 & 255;
            }
            for (int i10 = 0; i10 < i2; i10++) {
                iArr2[z ? (i3 * 64) + i10 : (i10 * 64) + i3] = ((i4 / 9) << 24) | ((i5 / 9) << 16) | ((i6 / 9) << 8) | (i7 / 9);
                int i11 = i2 - 1;
                int iMax2 = Math.max(0, Math.min(i11, i10 + 5));
                int i12 = iArr[z ? (i3 * 64) + iMax2 : (iMax2 * 64) + i3];
                int iMax3 = Math.max(0, Math.min(i11, i10 - 4));
                int i13 = iArr[z ? (i3 * 64) + iMax3 : (iMax3 * 64) + i3];
                i4 += (i12 >>> 24) - (i13 >>> 24);
                i5 += ((i12 >> 16) & 255) - ((i13 >> 16) & 255);
                i6 += ((i12 >> 8) & 255) - ((i13 >> 8) & 255);
                i7 += (i12 & 255) - (i13 & 255);
            }
        }
    }

    public final void b(Canvas canvas, Bitmap bitmap, int i, float f, float f2) {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Rect rect = this.c;
        float fWidth = rect.width() / bitmap.getWidth();
        float fHeight = rect.height() / bitmap.getHeight();
        Matrix matrix = this.e;
        matrix.setScale(fWidth, fHeight);
        bitmapShader.setLocalMatrix(matrix);
        Paint paint = this.a;
        paint.setShader(bitmapShader);
        paint.setAlpha(i);
        canvas.drawRect(-f, -f2, f * 2.0f, f2 * 2.0f, paint);
        paint.setShader(null);
    }

    public final Bitmap c(int i, int i2) {
        if (this.f == null || i == 0 || i2 == 0) {
            return null;
        }
        int iMax = Math.max(1, Math.round((i2 * 64) / i));
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(64, iMax, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        int iRound = Math.round(Math.max(64, iMax) * 1.2f);
        int i3 = (64 - iRound) / 2;
        int i4 = (iMax - iRound) / 2;
        Rect rect = new Rect(this.f.getBounds());
        this.f.setBounds(i3, i4, i3 + iRound, iRound + i4);
        this.f.draw(canvas);
        this.f.setBounds(rect);
        int i5 = iMax * 64;
        int[] iArr = new int[i5];
        bitmapCreateBitmap.getPixels(iArr, 0, 64, 0, 0, 64, iMax);
        int[] iArr2 = new int[i5];
        for (int i6 = 0; i6 < 3; i6++) {
            a(iArr, iArr2, iMax, true);
            a(iArr2, iArr, iMax, false);
        }
        bitmapCreateBitmap.setPixels(iArr, 0, 64, 0, 0, 64, iMax);
        return bitmapCreateBitmap;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        Bitmap bitmap = this.g;
        if (bitmap != null) {
            bitmap.recycle();
        }
        Bitmap bitmap2 = this.h;
        if (bitmap2 != null) {
            bitmap2.recycle();
        }
        this.g = null;
        this.h = null;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        SpaceBackgroundView spaceBackgroundView;
        float width = getWidth();
        float height = getHeight();
        float f = -width;
        float f2 = -height;
        float f3 = width * 2.0f;
        float f4 = height * 2.0f;
        canvas.drawRect(f, f2, f3, f4, this.d);
        Bitmap bitmap = this.h;
        if (bitmap == null || this.j >= 1.0f) {
            spaceBackgroundView = this;
        } else {
            spaceBackgroundView = this;
            spaceBackgroundView.b(canvas, bitmap, 255, width, height);
        }
        Bitmap bitmap2 = spaceBackgroundView.g;
        if (bitmap2 != null) {
            spaceBackgroundView.b(canvas, bitmap2, (int) (spaceBackgroundView.j * 255.0f), width, height);
        }
        canvas.drawRect(f, f2, f3, f4, spaceBackgroundView.b);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.c.set(0, 0, i, i2);
        this.b.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, i2, new int[]{-1728053248, 1493172224, -1509949440}, (float[]) null, Shader.TileMode.CLAMP));
        Bitmap bitmapC = c(i, i2);
        if (bitmapC != null) {
            Bitmap bitmap = this.g;
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.g = bitmapC;
            this.j = 1.0f;
        }
    }

    public void setIcon(Drawable drawable) {
        this.f = drawable;
        Bitmap bitmapC = c(getWidth(), getHeight());
        if (bitmapC == null) {
            return;
        }
        Bitmap bitmap = this.h;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.h = this.g;
        this.g = bitmapC;
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.j = 0.0f;
        ValueAnimator duration = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(400L);
        this.i = duration;
        duration.addUpdateListener(new yv(8, this));
        this.i.start();
    }

    public SpaceBackgroundView(Context context) {
        this(context, null);
    }
}
