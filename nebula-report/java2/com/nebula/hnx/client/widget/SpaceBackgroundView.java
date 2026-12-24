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

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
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
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        if (z) {
            i2 = 64;
        } else {
            i2 = i;
        }
        if (!z) {
            i = 64;
        }
        for (int i7 = 0; i7 < i; i7++) {
            int i8 = 0;
            int i9 = 0;
            int i10 = 0;
            int i11 = 0;
            for (int i12 = -4; i12 <= 4; i12++) {
                int max = Math.max(0, Math.min(i2 - 1, i12));
                if (z) {
                    i6 = (i7 * 64) + max;
                } else {
                    i6 = (max * 64) + i7;
                }
                int i13 = iArr[i6];
                i8 += i13 >>> 24;
                i9 += (i13 >> 16) & 255;
                i10 += (i13 >> 8) & 255;
                i11 += i13 & 255;
            }
            for (int i14 = 0; i14 < i2; i14++) {
                if (z) {
                    i3 = (i7 * 64) + i14;
                } else {
                    i3 = (i14 * 64) + i7;
                }
                iArr2[i3] = ((i8 / 9) << 24) | ((i9 / 9) << 16) | ((i10 / 9) << 8) | (i11 / 9);
                int i15 = i2 - 1;
                int max2 = Math.max(0, Math.min(i15, i14 + 5));
                if (z) {
                    i4 = (i7 * 64) + max2;
                } else {
                    i4 = (max2 * 64) + i7;
                }
                int i16 = iArr[i4];
                int max3 = Math.max(0, Math.min(i15, i14 - 4));
                if (z) {
                    i5 = (i7 * 64) + max3;
                } else {
                    i5 = (max3 * 64) + i7;
                }
                int i17 = iArr[i5];
                i8 += (i16 >>> 24) - (i17 >>> 24);
                i9 += ((i16 >> 16) & 255) - ((i17 >> 16) & 255);
                i10 += ((i16 >> 8) & 255) - ((i17 >> 8) & 255);
                i11 += (i16 & 255) - (i17 & 255);
            }
        }
    }

    public final void b(Canvas canvas, Bitmap bitmap, int i, float f, float f2) {
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        BitmapShader bitmapShader = new BitmapShader(bitmap, tileMode, tileMode);
        Rect rect = this.c;
        float width = rect.width() / bitmap.getWidth();
        float height = rect.height() / bitmap.getHeight();
        Matrix matrix = this.e;
        matrix.setScale(width, height);
        bitmapShader.setLocalMatrix(matrix);
        Paint paint = this.a;
        paint.setShader(bitmapShader);
        paint.setAlpha(i);
        canvas.drawRect(-f, -f2, f * 2.0f, f2 * 2.0f, paint);
        paint.setShader(null);
    }

    public final Bitmap c(int i, int i2) {
        if (this.f != null && i != 0 && i2 != 0) {
            int max = Math.max(1, Math.round((i2 * 64) / i));
            Bitmap createBitmap = Bitmap.createBitmap(64, max, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(createBitmap);
            int round = Math.round(Math.max(64, max) * 1.2f);
            int i3 = (64 - round) / 2;
            int i4 = (max - round) / 2;
            Rect rect = new Rect(this.f.getBounds());
            this.f.setBounds(i3, i4, i3 + round, round + i4);
            this.f.draw(canvas);
            this.f.setBounds(rect);
            int i5 = max * 64;
            int[] iArr = new int[i5];
            createBitmap.getPixels(iArr, 0, 64, 0, 0, 64, max);
            int[] iArr2 = new int[i5];
            for (int i6 = 0; i6 < 3; i6++) {
                a(iArr, iArr2, max, true);
                a(iArr2, iArr, max, false);
            }
            createBitmap.setPixels(iArr, 0, 64, 0, 0, 64, max);
            return createBitmap;
        }
        return null;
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
        if (bitmap != null && this.j < 1.0f) {
            spaceBackgroundView = this;
            spaceBackgroundView.b(canvas, bitmap, 255, width, height);
        } else {
            spaceBackgroundView = this;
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
        Bitmap c = c(i, i2);
        if (c != null) {
            Bitmap bitmap = this.g;
            if (bitmap != null) {
                bitmap.recycle();
            }
            this.g = c;
            this.j = 1.0f;
        }
    }

    public void setIcon(Drawable drawable) {
        this.f = drawable;
        Bitmap c = c(getWidth(), getHeight());
        if (c == null) {
            return;
        }
        Bitmap bitmap = this.h;
        if (bitmap != null) {
            bitmap.recycle();
        }
        this.h = this.g;
        this.g = c;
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
