package defpackage;

import android.R;
import android.animation.Animator;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Rect;
import android.graphics.Shader;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import android.net.Uri;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.os.Looper;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.KeyListener;
import android.text.method.NumberKeyListener;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.ActionMode;
import android.view.Choreographer;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.AbsSeekBar;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.SeekBar;
import android.widget.TextView;
import androidx.viewpager2.adapter.a;
import androidx.work.impl.WorkDatabase_Impl;
import com.nebula.hnx.activity.service.MainForegroundService;
import java.io.IOException;
import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.InvalidAlgorithmParameterException;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Objects;
import java.util.WeakHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class bc implements yc, lk, e10 {
    public static final int[] d = {R.attr.indeterminateDrawable, R.attr.progressDrawable};
    public static final int[] e = {0, 1, 2, 3};
    public static final int[] f = {org.chromium.net.R.string.display_quality_auto_desc, org.chromium.net.R.string.display_quality_high_desc, org.chromium.net.R.string.display_quality_medium_desc, org.chromium.net.R.string.display_quality_low_desc};
    public final /* synthetic */ int a;
    public Object b;
    public Object c;

    public bc(MainForegroundService mainForegroundService, float f2, rc0 rc0Var) {
        this.a = 22;
        WindowManager windowManager = (WindowManager) mainForegroundService.getSystemService("window");
        this.b = windowManager;
        View viewInflate = LayoutInflater.from(mainForegroundService).inflate(org.chromium.net.R.layout.overlay_settings_general, (ViewGroup) null);
        this.c = viewInflate;
        View viewFindViewById = viewInflate.findViewById(org.chromium.net.R.id.preview_trigger_zone);
        View viewFindViewById2 = viewInflate.findViewById(org.chromium.net.R.id.preview_sensitivity_zone);
        SeekBar seekBar = (SeekBar) viewInflate.findViewById(org.chromium.net.R.id.seek_alpha_indicator);
        TextView textView = (TextView) viewInflate.findViewById(org.chromium.net.R.id.count_alpha_indicator);
        int iRound = Math.round(f2 * 100.0f);
        seekBar.setMax(100);
        seekBar.setProgress(iRound);
        float f3 = iRound;
        float f4 = f3 / 100.0f;
        viewFindViewById.setAlpha(f4);
        viewFindViewById2.setAlpha(f4);
        textView.setText(String.format(Locale.US, "%.1f", Float.valueOf(f3)));
        seekBar.setOnSeekBarChangeListener(new wb0(this, viewFindViewById, viewFindViewById2, textView, rc0Var));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-1, -1, 2038, 8, -3);
        layoutParams.layoutInDisplayCutoutMode = 1;
        windowManager.addView(viewInflate, layoutParams);
        viewInflate.findViewById(org.chromium.net.R.id.btn_save).setOnClickListener(new sa0(1, this, rc0Var, seekBar));
        viewInflate.findViewById(org.chromium.net.R.id.btn_cancel).setOnClickListener(new xw(2, this, rc0Var));
    }

    public static void c(Context context, String str, ps psVar) {
        psVar.setApplicationContext(context.getApplicationContext());
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        if (!TextUtils.isEmpty(str)) {
            intent.setPackage(str);
        }
        context.bindService(intent, psVar, 33);
    }

    public static bc v(mn0 mn0Var) {
        return new bc(mn0Var, ((lr1) mn0Var).c());
    }

    public static String x(Context context) {
        PackageManager packageManager = context.getPackageManager();
        ArrayList arrayList = new ArrayList();
        ResolveInfo resolveInfoResolveActivity = packageManager.resolveActivity(new Intent("android.intent.action.VIEW", Uri.parse("http://")), 0);
        if (resolveInfoResolveActivity != null) {
            String str = resolveInfoResolveActivity.activityInfo.packageName;
            ArrayList arrayList2 = new ArrayList(arrayList.size() + 1);
            arrayList2.add(str);
            arrayList = arrayList2;
        }
        Intent intent = new Intent("android.support.customtabs.action.CustomTabsService");
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            String str2 = (String) obj;
            intent.setPackage(str2);
            if (packageManager.resolveService(intent, 0) != null) {
                return str2;
            }
        }
        return null;
    }

    public static int y(int i, int i2) {
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < i; i5++) {
            i3++;
            if (i3 == i2) {
                i4++;
                i3 = 0;
            } else if (i3 > i2) {
                i4++;
                i3 = 1;
            }
        }
        return i3 + 1 > i2 ? i4 + 1 : i4;
    }

    public void A(AttributeSet attributeSet, int i) {
        boolean z = true;
        switch (this.a) {
            case 0:
                AbsSeekBar absSeekBar = (AbsSeekBar) this.b;
                va1 va1VarN = va1.n(absSeekBar.getContext(), attributeSet, d, i);
                Drawable drawableI = va1VarN.i(0);
                if (drawableI != null) {
                    if (drawableI instanceof AnimationDrawable) {
                        AnimationDrawable animationDrawable = (AnimationDrawable) drawableI;
                        int numberOfFrames = animationDrawable.getNumberOfFrames();
                        AnimationDrawable animationDrawable2 = new AnimationDrawable();
                        animationDrawable2.setOneShot(animationDrawable.isOneShot());
                        for (int i2 = 0; i2 < numberOfFrames; i2++) {
                            Drawable drawableI2 = I(animationDrawable.getFrame(i2), true);
                            drawableI2.setLevel(10000);
                            animationDrawable2.addFrame(drawableI2, animationDrawable.getDuration(i2));
                        }
                        animationDrawable2.setLevel(10000);
                        drawableI = animationDrawable2;
                    }
                    absSeekBar.setIndeterminateDrawable(drawableI);
                }
                Drawable drawableI3 = va1VarN.i(1);
                if (drawableI3 != null) {
                    absSeekBar.setProgressDrawable(I(drawableI3, false));
                }
                va1VarN.p();
                return;
            default:
                TypedArray typedArrayObtainStyledAttributes = ((EditText) this.b).getContext().obtainStyledAttributes(attributeSet, u31.i, i, 0);
                try {
                    if (typedArrayObtainStyledAttributes.hasValue(14)) {
                        z = typedArrayObtainStyledAttributes.getBoolean(14, true);
                        break;
                    }
                    typedArrayObtainStyledAttributes.recycle();
                    F(z);
                    return;
                } catch (Throwable th) {
                    typedArrayObtainStyledAttributes.recycle();
                    throw th;
                }
        }
    }

    public a10 B(InputConnection inputConnection, EditorInfo editorInfo) {
        InputConnection inputConnection2;
        v71 v71Var = (v71) this.c;
        if (inputConnection == null) {
            inputConnection2 = null;
        } else {
            bc bcVar = (bc) v71Var.b;
            if (!(inputConnection instanceof a10)) {
                inputConnection = new a10(editorInfo, inputConnection, (EditText) bcVar.b);
            }
            inputConnection2 = inputConnection;
        }
        return (a10) inputConnection2;
    }

    public void C(x3 x3Var) {
        ol1 ol1Var = (ol1) this.b;
        ((ActionMode.Callback) ol1Var.b).onDestroyActionMode(ol1Var.p(x3Var));
        rb rbVar = (rb) this.c;
        if (rbVar.v != null) {
            rbVar.l.getDecorView().removeCallbacks(rbVar.w);
        }
        if (rbVar.u != null) {
            xr1 xr1Var = rbVar.x;
            if (xr1Var != null) {
                xr1Var.b();
            }
            xr1 xr1VarA = ar1.a(rbVar.u);
            xr1VarA.a(0.0f);
            rbVar.x = xr1VarA;
            xr1VarA.d(new gb(2, this));
        }
        rbVar.t = null;
        ViewGroup viewGroup = rbVar.z;
        WeakHashMap weakHashMap = ar1.a;
        viewGroup.requestApplyInsets();
        rbVar.K();
    }

    public boolean D(x3 x3Var, Menu menu) {
        ViewGroup viewGroup = ((rb) this.c).z;
        WeakHashMap weakHashMap = ar1.a;
        viewGroup.requestApplyInsets();
        ol1 ol1Var = (ol1) this.b;
        ActionMode.Callback callback = (ActionMode.Callback) ol1Var.b;
        yh1 yh1VarP = ol1Var.p(x3Var);
        re1 re1Var = (re1) ol1Var.e;
        Menu cv0Var = (Menu) re1Var.get(menu);
        if (cv0Var == null) {
            cv0Var = new cv0((Context) ol1Var.c, (ju0) menu);
            re1Var.put(menu, cv0Var);
        }
        return callback.onPrepareActionMode(yh1VarP, cv0Var);
    }

    public void E(t60 t60Var) {
        w61 w61Var = (w61) this.c;
        rc0 rc0Var = (rc0) this.b;
        int i = t60Var.b;
        if (i != 0) {
            w61Var.execute(new bk(i, 0, rc0Var));
        } else {
            w61Var.execute(new d02(1, rc0Var, t60Var.a));
        }
    }

    public void F(boolean z) {
        j10 j10Var = (j10) ((bc) ((v71) this.c).b).c;
        if (j10Var.c != z) {
            if (j10Var.b != null) {
                v00 v00VarA = v00.a();
                i10 i10Var = j10Var.b;
                v00VarA.getClass();
                wg2.n(i10Var, "initCallback cannot be null");
                ReentrantReadWriteLock reentrantReadWriteLock = v00VarA.a;
                reentrantReadWriteLock.writeLock().lock();
                try {
                    v00VarA.b.remove(i10Var);
                    reentrantReadWriteLock.writeLock().unlock();
                } catch (Throwable th) {
                    reentrantReadWriteLock.writeLock().unlock();
                    throw th;
                }
            }
            j10Var.c = z;
            if (z) {
                j10.a(j10Var.a, v00.a().b());
            }
        }
    }

    public void G(int i) {
        if (i != 16 && i != 32) {
            throw new InvalidAlgorithmParameterException(String.format("Invalid key size %d; only 16-byte and 32-byte AES keys are supported", Integer.valueOf(i)));
        }
        this.b = Integer.valueOf(i);
    }

    public void H(int i, int i2, int i3, int i4) {
        ok okVar = (ok) this.c;
        okVar.d.set(i, i2, i3, i4);
        Rect rect = okVar.c;
        super/*android.view.View*/.setPadding(i + rect.left, i2 + rect.top, i3 + rect.right, i4 + rect.bottom);
    }

    public Drawable I(Drawable drawable, boolean z) {
        if (!(drawable instanceof LayerDrawable)) {
            if (!(drawable instanceof BitmapDrawable)) {
                return drawable;
            }
            BitmapDrawable bitmapDrawable = (BitmapDrawable) drawable;
            Bitmap bitmap = bitmapDrawable.getBitmap();
            if (((Bitmap) this.c) == null) {
                this.c = bitmap;
            }
            ShapeDrawable shapeDrawable = new ShapeDrawable(new RoundRectShape(new float[]{5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f, 5.0f}, null, null));
            shapeDrawable.getPaint().setShader(new BitmapShader(bitmap, Shader.TileMode.REPEAT, Shader.TileMode.CLAMP));
            shapeDrawable.getPaint().setColorFilter(bitmapDrawable.getPaint().getColorFilter());
            return z ? new ClipDrawable(shapeDrawable, 3, 1) : shapeDrawable;
        }
        LayerDrawable layerDrawable = (LayerDrawable) drawable;
        int numberOfLayers = layerDrawable.getNumberOfLayers();
        Drawable[] drawableArr = new Drawable[numberOfLayers];
        for (int i = 0; i < numberOfLayers; i++) {
            int id = layerDrawable.getId(i);
            drawableArr[i] = I(layerDrawable.getDrawable(i), id == 16908301 || id == 16908303);
        }
        LayerDrawable layerDrawable2 = new LayerDrawable(drawableArr);
        for (int i2 = 0; i2 < numberOfLayers; i2++) {
            layerDrawable2.setId(i2, layerDrawable.getId(i2));
            layerDrawable2.setLayerGravity(i2, layerDrawable.getLayerGravity(i2));
            layerDrawable2.setLayerWidth(i2, layerDrawable.getLayerWidth(i2));
            layerDrawable2.setLayerHeight(i2, layerDrawable.getLayerHeight(i2));
            layerDrawable2.setLayerInsetLeft(i2, layerDrawable.getLayerInsetLeft(i2));
            layerDrawable2.setLayerInsetRight(i2, layerDrawable.getLayerInsetRight(i2));
            layerDrawable2.setLayerInsetTop(i2, layerDrawable.getLayerInsetTop(i2));
            layerDrawable2.setLayerInsetBottom(i2, layerDrawable.getLayerInsetBottom(i2));
            layerDrawable2.setLayerInsetStart(i2, layerDrawable.getLayerInsetStart(i2));
            layerDrawable2.setLayerInsetEnd(i2, layerDrawable.getLayerInsetEnd(i2));
        }
        return layerDrawable2;
    }

    @Override // defpackage.e10
    public boolean a(CharSequence charSequence, int i, int i2, co1 co1Var) {
        if ((co1Var.c & 4) > 0) {
            return true;
        }
        if (((ro1) this.b) == null) {
            this.b = new ro1(charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence));
        }
        ((j00) this.c).getClass();
        ((ro1) this.b).setSpan(new do1(co1Var), i, i2, 33);
        return true;
    }

    public b9 d() {
        Integer num = (Integer) this.b;
        if (num == null) {
            cw1.v("Key size is not set");
            return null;
        }
        if (((c7) this.c) != null) {
            return new b9(num.intValue(), (c7) this.c);
        }
        cw1.v("Variant is not set");
        return null;
    }

    public iz e() throws GeneralSecurityException {
        ECPoint eCPoint;
        mz mzVar = (mz) this.b;
        if (mzVar == null) {
            cw1.v("Cannot build without a ecdsa public key");
            return null;
        }
        rc0 rc0Var = (rc0) this.c;
        if (rc0Var == null) {
            cw1.v("Cannot build without a private value");
            return null;
        }
        BigInteger bigInteger = (BigInteger) rc0Var.b;
        ECPoint eCPoint2 = mzVar.t;
        dz dzVar = mzVar.s.b;
        BigInteger order = dzVar.b.getOrder();
        if (bigInteger.signum() <= 0 || bigInteger.compareTo(order) >= 0) {
            cw1.v("Invalid private value");
            return null;
        }
        ECParameterSpec eCParameterSpec = dzVar.b;
        if (!p00.f(eCParameterSpec, p00.a) && !p00.f(eCParameterSpec, p00.b) && !p00.f(eCParameterSpec, p00.c)) {
            cw1.v("spec must be NIST P256, P384 or P521");
            return null;
        }
        if (bigInteger.signum() != 1) {
            cw1.v("k must be positive");
            return null;
        }
        if (bigInteger.compareTo(eCParameterSpec.getOrder()) >= 0) {
            cw1.v("k must be smaller than the order of the generator");
            return null;
        }
        EllipticCurve curve = eCParameterSpec.getCurve();
        ECPoint generator = eCParameterSpec.getGenerator();
        p00.b(generator, curve);
        BigInteger a = eCParameterSpec.getCurve().getA();
        BigInteger bigIntegerD = p00.d(curve);
        o00 o00VarG = p00.g(ECPoint.POINT_INFINITY, bigIntegerD);
        o00 o00VarG2 = p00.g(generator, bigIntegerD);
        for (int iBitLength = bigInteger.bitLength(); iBitLength >= 0; iBitLength--) {
            if (bigInteger.testBit(iBitLength)) {
                o00VarG = p00.a(o00VarG, o00VarG2, a, bigIntegerD);
                o00VarG2 = p00.c(o00VarG2, a, bigIntegerD);
            } else {
                o00VarG2 = p00.a(o00VarG, o00VarG2, a, bigIntegerD);
                o00VarG = p00.c(o00VarG, a, bigIntegerD);
            }
        }
        if (o00VarG.c.equals(BigInteger.ZERO)) {
            eCPoint = ECPoint.POINT_INFINITY;
        } else {
            BigInteger bigIntegerModInverse = o00VarG.c.modInverse(bigIntegerD);
            BigInteger bigIntegerMod = bigIntegerModInverse.multiply(bigIntegerModInverse).mod(bigIntegerD);
            eCPoint = new ECPoint(o00VarG.a.multiply(bigIntegerMod).mod(bigIntegerD), o00VarG.b.multiply(bigIntegerMod).mod(bigIntegerD).multiply(bigIntegerModInverse).mod(bigIntegerD));
        }
        p00.b(eCPoint, curve);
        if (eCPoint.equals(eCPoint2)) {
            return new iz((mz) this.b, (rc0) this.c);
        }
        cw1.v("Invalid private value");
        return null;
    }

    public byte[] f(int i, String str) throws IOException {
        byte[] bArr = (byte[]) this.c;
        if (i >= 0) {
            int i2 = 1;
            if (1 <= str.length() - i) {
                if ((i & 1) != 0) {
                    cw1.x("a hexadecimal encoding must have an even number of characters");
                    return null;
                }
                int i3 = i >>> 1;
                byte[] bArr2 = new byte[i3];
                for (int i4 = 0; i4 < i3; i4++) {
                    int i5 = i2 + 1;
                    byte b = bArr[str.charAt(i2)];
                    i2 += 2;
                    int i6 = bArr[str.charAt(i5)] | (b << 4);
                    if (i6 < 0) {
                        cw1.x("invalid characters encountered in Hex string");
                        return null;
                    }
                    bArr2[i4] = (byte) i6;
                }
                return bArr2;
            }
        }
        cw1.r("invalid offset and/or length specified");
        return null;
    }

    public void g(boolean z) {
        n70 n70Var = ((c80) this.c).v;
        if (n70Var != null) {
            n70Var.j().l.g(true);
        }
        for (t70 t70Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                t70Var.getClass();
            } else {
                bc bcVar = t70Var.a;
            }
        }
    }

    @Override // defpackage.e10
    public Object getResult() {
        return (ro1) this.b;
    }

    public void h(boolean z) {
        c80 c80Var = (c80) this.c;
        ra raVar = c80Var.t.o;
        n70 n70Var = c80Var.v;
        if (n70Var != null) {
            n70Var.j().l.h(true);
        }
        for (t70 t70Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                t70Var.getClass();
            } else {
                bc bcVar = t70Var.a;
            }
        }
    }

    public void i(boolean z) {
        n70 n70Var = ((c80) this.c).v;
        if (n70Var != null) {
            n70Var.j().l.i(true);
        }
        for (t70 t70Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                t70Var.getClass();
            } else {
                bc bcVar = t70Var.a;
            }
        }
    }

    public void j(boolean z) {
        n70 n70Var = ((c80) this.c).v;
        if (n70Var != null) {
            n70Var.j().l.j(true);
        }
        for (t70 t70Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                t70Var.getClass();
            } else {
                bc bcVar = t70Var.a;
            }
        }
    }

    public void k(boolean z) {
        n70 n70Var = ((c80) this.c).v;
        if (n70Var != null) {
            n70Var.j().l.k(true);
        }
        for (t70 t70Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                t70Var.getClass();
            } else {
                bc bcVar = t70Var.a;
            }
        }
    }

    public void l(boolean z) {
        n70 n70Var = ((c80) this.c).v;
        if (n70Var != null) {
            n70Var.j().l.l(true);
        }
        for (t70 t70Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                t70Var.getClass();
            } else {
                bc bcVar = t70Var.a;
            }
        }
    }

    public void m(boolean z) {
        c80 c80Var = (c80) this.c;
        ra raVar = c80Var.t.o;
        n70 n70Var = c80Var.v;
        if (n70Var != null) {
            n70Var.j().l.m(true);
        }
        for (t70 t70Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                t70Var.getClass();
            } else {
                bc bcVar = t70Var.a;
            }
        }
    }

    public void n(boolean z) {
        n70 n70Var = ((c80) this.c).v;
        if (n70Var != null) {
            n70Var.j().l.n(true);
        }
        for (t70 t70Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                t70Var.getClass();
            } else {
                bc bcVar = t70Var.a;
            }
        }
    }

    public void o(boolean z) {
        n70 n70Var = ((c80) this.c).v;
        if (n70Var != null) {
            n70Var.j().l.o(true);
        }
        for (t70 t70Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                t70Var.getClass();
            } else {
                bc bcVar = t70Var.a;
            }
        }
    }

    @Override // defpackage.lk
    public void onCancel() {
        ((Animator) this.b).end();
        if (c80.F(2)) {
            Objects.toString((tf1) this.c);
        }
    }

    public void p(boolean z) {
        n70 n70Var = ((c80) this.c).v;
        if (n70Var != null) {
            n70Var.j().l.p(true);
        }
        for (t70 t70Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                t70Var.getClass();
            } else {
                bc bcVar = t70Var.a;
            }
        }
    }

    public void q(boolean z) {
        n70 n70Var = ((c80) this.c).v;
        if (n70Var != null) {
            n70Var.j().l.q(true);
        }
        for (t70 t70Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                t70Var.getClass();
            } else {
                bc bcVar = t70Var.a;
            }
        }
    }

    public void r(boolean z) {
        n70 n70Var = ((c80) this.c).v;
        if (n70Var != null) {
            n70Var.j().l.r(true);
        }
        for (t70 t70Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                t70Var.getClass();
            } else {
                bc bcVar = t70Var.a;
            }
        }
    }

    public void s(n70 n70Var, View view, boolean z) {
        n70 n70Var2 = ((c80) this.c).v;
        if (n70Var2 != null) {
            n70Var2.j().l.s(n70Var, view, true);
        }
        for (t70 t70Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                t70Var.getClass();
            } else {
                bc bcVar = t70Var.a;
                c80 c80Var = (c80) this.c;
                if (n70Var == ((n70) bcVar.b)) {
                    bc bcVar2 = c80Var.l;
                    synchronized (((CopyOnWriteArrayList) bcVar2.b)) {
                        try {
                            int size = ((CopyOnWriteArrayList) bcVar2.b).size();
                            for (int i = 0; i < size; i++) {
                                if (((t70) ((CopyOnWriteArrayList) bcVar2.b).get(i)).a == bcVar) {
                                    ((CopyOnWriteArrayList) bcVar2.b).remove(i);
                                    break;
                                }
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                    a.n(view, (FrameLayout) bcVar.c);
                } else {
                    continue;
                }
            }
        }
    }

    public void t(boolean z) {
        n70 n70Var = ((c80) this.c).v;
        if (n70Var != null) {
            n70Var.j().l.t(true);
        }
        for (t70 t70Var : (CopyOnWriteArrayList) this.b) {
            if (z) {
                t70Var.getClass();
            } else {
                bc bcVar = t70Var.a;
            }
        }
    }

    public String toString() {
        int iLastIndexOf;
        switch (this.a) {
            case 28:
                StringBuilder sb = new StringBuilder(128);
                sb.append("LoaderManager{");
                sb.append(Integer.toHexString(System.identityHashCode(this)));
                sb.append(" in ");
                mn0 mn0Var = (mn0) this.b;
                String simpleName = mn0Var.getClass().getSimpleName();
                if (simpleName.length() <= 0 && (iLastIndexOf = (simpleName = mn0Var.getClass().getName()).lastIndexOf(46)) > 0) {
                    simpleName = simpleName.substring(iLastIndexOf + 1);
                }
                sb.append(simpleName);
                sb.append('{');
                sb.append(Integer.toHexString(System.identityHashCode(mn0Var)));
                sb.append("}}");
                return sb.toString();
            default:
                return super.toString();
        }
    }

    public ArrayList u(String str) {
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) this.b;
        t71 t71VarB = t71.b(1, "SELECT work_spec_id FROM dependency WHERE prerequisite_id=?");
        if (str == null) {
            t71VarB.e(1);
        } else {
            t71VarB.f(1, str);
        }
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor cursorQuery = workDatabase_Impl.query(t71VarB, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(cursorQuery.getCount());
            while (cursorQuery.moveToNext()) {
                arrayList.add(cursorQuery.getString(0));
            }
            cursorQuery.close();
            t71VarB.g();
            return arrayList;
        } catch (Throwable th) {
            cursorQuery.close();
            t71VarB.g();
            throw th;
        }
    }

    public KeyListener w(KeyListener keyListener) {
        if ((keyListener instanceof NumberKeyListener) || (keyListener instanceof d10)) {
            return keyListener;
        }
        if (keyListener == null) {
            return null;
        }
        return keyListener instanceof NumberKeyListener ? keyListener : new d10(keyListener);
    }

    public void z() {
        ((SparseIntArray) this.b).clear();
    }

    public /* synthetic */ bc(int i, Object obj, Object obj2) {
        this.a = i;
        this.c = obj;
        this.b = obj2;
    }

    public /* synthetic */ bc(int i, boolean z) {
        this.a = i;
    }

    public /* synthetic */ bc(KeyEvent.Callback callback, int i) {
        this.a = i;
        this.b = callback;
    }

    public /* synthetic */ bc(Object obj, Object obj2, int i, boolean z) {
        this.a = i;
        this.b = obj;
        this.c = obj2;
    }

    public bc(String str, ti2 ti2Var, ed0 ed0Var) {
        this.a = 5;
        this.c = str;
        this.b = ti2Var;
    }

    public bc(String str, t61 t61Var, Bundle bundle) {
        this.a = 27;
        this.b = str;
        this.c = bundle;
    }

    public bc(WorkDatabase_Impl workDatabase_Impl) {
        this.a = 14;
        this.b = workDatabase_Impl;
        this.c = new wv(workDatabase_Impl, 0);
    }

    public /* synthetic */ bc(int i, Object obj) {
        this.a = i;
        this.c = obj;
    }

    public bc(mn0 mn0Var, kr1 kr1Var) {
        this.a = 28;
        this.b = mn0Var;
        va1 va1Var = new va1(kr1Var, op0.d);
        String canonicalName = op0.class.getCanonicalName();
        if (canonicalName != null) {
            this.c = (op0) va1Var.e(op0.class, "androidx.lifecycle.ViewModelProvider.DefaultKey:".concat(canonicalName));
        } else {
            cw1.h("Local and anonymous classes can not be ViewModels");
            throw null;
        }
    }

    public bc(EditText editText, int i) {
        this.a = i;
        switch (i) {
            case 17:
                this.b = editText;
                j10 j10Var = new j10(editText);
                this.c = j10Var;
                editText.addTextChangedListener(j10Var);
                if (y00.b == null) {
                    synchronized (y00.a) {
                        try {
                            if (y00.b == null) {
                                y00 y00Var = new y00();
                                try {
                                    y00.c = Class.forName("android.text.DynamicLayout$ChangeWatcher", false, y00.class.getClassLoader());
                                    break;
                                } catch (Throwable unused) {
                                }
                                y00.b = y00Var;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                        break;
                    }
                }
                editText.setEditableFactory(y00.b);
                return;
            default:
                this.b = editText;
                this.c = new v71(editText);
                return;
        }
    }

    public bc(c80 c80Var) {
        this.a = 20;
        this.b = new CopyOnWriteArrayList();
        this.c = c80Var;
    }

    public bc(Animation animation) {
        this.a = 19;
        this.b = animation;
        this.c = null;
    }

    public bc(Animator animator) {
        this.a = 19;
        this.b = null;
        this.c = animator;
    }

    public bc(ArrayList arrayList, ArrayList arrayList2) {
        this.a = 23;
        int size = arrayList.size();
        this.b = new int[size];
        this.c = new float[size];
        for (int i = 0; i < size; i++) {
            ((int[]) this.b)[i] = ((Integer) arrayList.get(i)).intValue();
            ((float[]) this.c)[i] = ((Float) arrayList2.get(i)).floatValue();
        }
    }

    public bc(int i, int i2) {
        this.a = 23;
        this.b = new int[]{i, i2};
        this.c = new float[]{0.0f, 1.0f};
    }

    public bc(int i) {
        this.a = i;
        switch (i) {
            case 24:
                this.b = new SparseIntArray();
                this.c = new SparseIntArray();
                break;
            case 25:
                this.b = new byte[]{48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 97, 98, 99, 100, 101, 102};
                byte[] bArr = new byte[128];
                this.c = bArr;
                int i2 = 0;
                for (int i3 = 0; i3 < 128; i3++) {
                    bArr[i3] = -1;
                }
                while (true) {
                    byte[] bArr2 = (byte[]) this.b;
                    if (i2 >= bArr2.length) {
                        bArr[65] = bArr[97];
                        bArr[66] = bArr[98];
                        bArr[67] = bArr[99];
                        bArr[68] = bArr[100];
                        bArr[69] = bArr[101];
                        bArr[70] = bArr[102];
                    } else {
                        bArr[bArr2[i2]] = (byte) i2;
                        i2++;
                    }
                    break;
                }
                break;
            default:
                this.b = Choreographer.getInstance();
                this.c = Looper.myLooper();
                break;
        }
    }

    public bc(int i, int i2, int i3) {
        this.a = 23;
        this.b = new int[]{i, i2, i3};
        this.c = new float[]{0.0f, 0.5f, 1.0f};
    }

    public bc(a aVar, n70 n70Var, FrameLayout frameLayout) {
        this.a = 21;
        this.b = n70Var;
        this.c = frameLayout;
    }

    public bc(ad adVar) {
        this.a = 8;
        this.c = adVar;
        this.b = adVar;
    }

    @Override // defpackage.yc
    public void b(int i, float f2) {
    }
}
