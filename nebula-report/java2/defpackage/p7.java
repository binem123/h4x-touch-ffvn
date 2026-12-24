package defpackage;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Shader;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.text.Editable;
import android.widget.TextView;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.chromium.net.R;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class p7 {
    public Object a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;
    public Object f;

    public p7(String str, String str2, Set set) {
        Set setUnmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.b = setUnmodifiableSet;
        Map map = Collections.EMPTY_MAP;
        this.d = str;
        this.e = str2;
        this.f = ie1.b;
        HashSet hashSet = new HashSet(setUnmodifiableSet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            throw yw1.i(it);
        }
        this.c = Collections.unmodifiableSet(hashSet);
    }

    public static boolean b(int[] iArr, int i) {
        for (int i2 : iArr) {
            if (i2 == i) {
                return true;
            }
        }
        return false;
    }

    public static ColorStateList e(Context context, int i) {
        int iC = lk1.c(context, R.attr.colorControlHighlight);
        int iB = lk1.b(context, R.attr.colorButtonNormal);
        int[] iArr = lk1.b;
        int[] iArr2 = lk1.d;
        int iC2 = un.c(iC, i);
        return new ColorStateList(new int[][]{iArr, iArr2, lk1.c, lk1.f}, new int[]{iB, iC2, un.c(iC, i), i});
    }

    public static LayerDrawable f(c71 c71Var, Context context, int i) {
        BitmapDrawable bitmapDrawable;
        BitmapDrawable bitmapDrawable2;
        BitmapDrawable bitmapDrawable3;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(i);
        Drawable drawableD = c71Var.d(context, R.drawable.abc_star_black_48dp);
        Drawable drawableD2 = c71Var.d(context, R.drawable.abc_star_half_black_48dp);
        if ((drawableD instanceof BitmapDrawable) && drawableD.getIntrinsicWidth() == dimensionPixelSize && drawableD.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable = (BitmapDrawable) drawableD;
            bitmapDrawable2 = new BitmapDrawable(bitmapDrawable.getBitmap());
        } else {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawableD.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD.draw(canvas);
            bitmapDrawable = new BitmapDrawable(bitmapCreateBitmap);
            bitmapDrawable2 = new BitmapDrawable(bitmapCreateBitmap);
        }
        bitmapDrawable2.setTileModeX(Shader.TileMode.REPEAT);
        if ((drawableD2 instanceof BitmapDrawable) && drawableD2.getIntrinsicWidth() == dimensionPixelSize && drawableD2.getIntrinsicHeight() == dimensionPixelSize) {
            bitmapDrawable3 = (BitmapDrawable) drawableD2;
        } else {
            Bitmap bitmapCreateBitmap2 = Bitmap.createBitmap(dimensionPixelSize, dimensionPixelSize, Bitmap.Config.ARGB_8888);
            Canvas canvas2 = new Canvas(bitmapCreateBitmap2);
            drawableD2.setBounds(0, 0, dimensionPixelSize, dimensionPixelSize);
            drawableD2.draw(canvas2);
            bitmapDrawable3 = new BitmapDrawable(bitmapCreateBitmap2);
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{bitmapDrawable, bitmapDrawable3, bitmapDrawable2});
        layerDrawable.setId(0, android.R.id.background);
        layerDrawable.setId(1, android.R.id.secondaryProgress);
        layerDrawable.setId(2, android.R.id.progress);
        return layerDrawable;
    }

    public static Integer i(Editable editable) {
        if (editable == null) {
            return null;
        }
        String strTrim = editable.toString().trim();
        if (strTrim.isEmpty()) {
            return null;
        }
        try {
            return Integer.valueOf(Integer.parseInt(strTrim));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    public static void m(Drawable drawable, int i, PorterDuff.Mode mode) {
        Drawable drawableMutate = drawable.mutate();
        if (mode == null) {
            mode = ub.b;
        }
        drawableMutate.setColorFilter(ub.c(i, mode));
    }

    public void a(String str, String str2) {
        HashMap map = (HashMap) this.f;
        if (map != null) {
            map.put(str, str2);
        } else {
            cw1.t("Property \"autoMetadata\" has not been set");
        }
    }

    public q7 c() {
        if (((Integer) this.a) == null) {
            cw1.v("AES key size is not set");
            return null;
        }
        if (((Integer) this.b) == null) {
            cw1.v("HMAC key size is not set");
            return null;
        }
        if (((Integer) this.c) == null) {
            cw1.v("iv size is not set");
            return null;
        }
        Integer num = (Integer) this.d;
        if (num == null) {
            cw1.v("tag size is not set");
            return null;
        }
        if (((c7) this.e) == null) {
            cw1.v("hash type is not set");
            return null;
        }
        if (((c7) this.f) == null) {
            cw1.v("variant is not set");
            return null;
        }
        int iIntValue = num.intValue();
        c7 c7Var = (c7) this.e;
        if (c7Var == c7.g) {
            if (iIntValue > 20) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 20 bytes for SHA1", num));
            }
        } else if (c7Var == c7.h) {
            if (iIntValue > 28) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 28 bytes for SHA224", num));
            }
        } else if (c7Var == c7.i) {
            if (iIntValue > 32) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 32 bytes for SHA256", num));
            }
        } else if (c7Var == c7.j) {
            if (iIntValue > 48) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 48 bytes for SHA384", num));
            }
        } else {
            if (c7Var != c7.k) {
                cw1.v("unknown hash type; must be SHA1, SHA224, SHA256, SHA384 or SHA512");
                return null;
            }
            if (iIntValue > 64) {
                throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; can be at most 64 bytes for SHA512", num));
            }
        }
        return new q7(((Integer) this.a).intValue(), ((Integer) this.b).intValue(), ((Integer) this.c).intValue(), ((Integer) this.d).intValue(), (c7) this.f, (c7) this.e);
    }

    public ef d() {
        String strConcat = ((String) this.b) == null ? " transportName" : "";
        if (((s10) this.c) == null) {
            strConcat = strConcat.concat(" encodedPayload");
        }
        if (((Long) this.d) == null) {
            strConcat = strConcat.concat(" eventMillis");
        }
        if (((Long) this.e) == null) {
            strConcat = strConcat.concat(" uptimeMillis");
        }
        if (((HashMap) this.f) == null) {
            strConcat = strConcat.concat(" autoMetadata");
        }
        if (strConcat.isEmpty()) {
            return new ef((String) this.b, (Integer) this.a, (s10) this.c, ((Long) this.d).longValue(), ((Long) this.e).longValue(), (HashMap) this.f);
        }
        cw1.t("Missing required properties:".concat(strConcat));
        return null;
    }

    public ColorStateList g(Context context, int i) {
        if (i == R.drawable.abc_edit_text_material) {
            return eu.i(context, R.color.abc_tint_edittext);
        }
        if (i == 2131230833) {
            return eu.i(context, R.color.abc_tint_switch_track);
        }
        if (i != R.drawable.abc_switch_thumb_material) {
            if (i == R.drawable.abc_btn_default_mtrl_shape) {
                return e(context, lk1.c(context, R.attr.colorButtonNormal));
            }
            if (i == R.drawable.abc_btn_borderless_material) {
                return e(context, 0);
            }
            if (i == R.drawable.abc_btn_colored_material) {
                return e(context, lk1.c(context, R.attr.colorAccent));
            }
            if (i == 2131230828 || i == R.drawable.abc_spinner_textfield_background_material) {
                return eu.i(context, R.color.abc_tint_spinner);
            }
            if (b((int[]) this.b, i)) {
                return lk1.d(context, R.attr.colorControlNormal);
            }
            if (b((int[]) this.e, i)) {
                return eu.i(context, R.color.abc_tint_default);
            }
            if (b((int[]) this.f, i)) {
                return eu.i(context, R.color.abc_tint_btn_checkable);
            }
            if (i == R.drawable.abc_seekbar_thumb_material) {
                return eu.i(context, R.color.abc_tint_seek_thumb);
            }
            return null;
        }
        int[][] iArr = new int[3][];
        int[] iArr2 = new int[3];
        ColorStateList colorStateListD = lk1.d(context, R.attr.colorSwitchThumbNormal);
        if (colorStateListD == null || !colorStateListD.isStateful()) {
            iArr[0] = lk1.b;
            iArr2[0] = lk1.b(context, R.attr.colorSwitchThumbNormal);
            iArr[1] = lk1.e;
            iArr2[1] = lk1.c(context, R.attr.colorControlActivated);
            iArr[2] = lk1.f;
            iArr2[2] = lk1.c(context, R.attr.colorSwitchThumbNormal);
        } else {
            int[] iArr3 = lk1.b;
            iArr[0] = iArr3;
            iArr2[0] = colorStateListD.getColorForState(iArr3, 0);
            iArr[1] = lk1.e;
            iArr2[1] = lk1.c(context, R.attr.colorControlActivated);
            iArr[2] = lk1.f;
            iArr2[2] = colorStateListD.getDefaultColor();
        }
        return new ColorStateList(iArr, iArr2);
    }

    public boolean h() {
        Dialog dialog = (Dialog) this.c;
        return dialog != null && dialog.isShowing();
    }

    public void j(int i) {
        if (i != 16 && i != 24 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte, 24-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.a = Integer.valueOf(i);
    }

    public void k(int i) {
        if (i < 16) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size in bytes %d; HMAC key must be at least 16 bytes", Integer.valueOf(i)));
        }
        this.b = Integer.valueOf(i);
    }

    public void l(int i) {
        if (i < 12 || i > 16) {
            throw new GeneralSecurityException(String.format("Invalid IV size in bytes %d; IV size must be between 12 and 16 bytes", Integer.valueOf(i)));
        }
        this.c = Integer.valueOf(i);
    }

    public void n(long j) {
        if (h()) {
            ((TextView) this.d).setText(((Activity) this.a).getString(R.string.claim_seconds, Long.valueOf((Math.max(0L, j) + 999) / 1000)));
        }
    }

    public void o(int i) {
        if (i < 10) {
            throw new GeneralSecurityException(String.format("Invalid tag size in bytes %d; must be at least 10 bytes", Integer.valueOf(i)));
        }
        this.d = Integer.valueOf(i);
    }
}
