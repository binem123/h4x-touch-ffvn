package defpackage;

import ads_mobile_sdk.c11;
import ads_mobile_sdk.o22;
import ads_mobile_sdk.ze3;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.Editable;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.Toast;
import com.google.android.material.textfield.TextInputLayout;
import com.nebula.hnx.activity.service.MainForegroundService;
import java.util.concurrent.ExecutorService;
import org.chromium.net.R;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final /* synthetic */ class d4 implements View.OnClickListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ d4(p7 p7Var, g50 g50Var) {
        this.a = 15;
        this.b = p7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.a;
        int i2 = 8;
        boolean z = false;
        Object obj = this.b;
        switch (i) {
            case 0:
                TextInputLayout textInputLayout = (TextInputLayout) obj;
                if (textInputLayout.getVisibility() != 0) {
                    i2 = 0;
                }
                textInputLayout.setVisibility(i2);
                return;
            case 1:
                ((h6) obj).M().n();
                return;
            case 2:
                nm nmVar = (nm) obj;
                EditText editText = nmVar.i;
                if (editText != null) {
                    Editable text = editText.getText();
                    if (view.hasFocus()) {
                        nmVar.i.requestFocus();
                    }
                    if (text != null) {
                        text.clear();
                    }
                    nmVar.p();
                    return;
                }
                return;
            case 3:
                p7 p7Var = (p7) obj;
                Dialog dialog = (Dialog) p7Var.c;
                if (dialog != null) {
                    p7Var.c = null;
                    if (dialog.isShowing()) {
                        Activity activity = (Activity) p7Var.a;
                        if (!activity.isFinishing() && !activity.isDestroyed()) {
                            try {
                                dialog.dismiss();
                            } catch (IllegalArgumentException unused) {
                            }
                        }
                    }
                }
                zw zwVar = (zw) p7Var.b;
                cx cxVar = zwVar.a;
                int i3 = zwVar.b;
                int i4 = cxVar.k;
                if (i3 == i4) {
                    cxVar.k = i4 + 1;
                    cxVar.e();
                    return;
                }
                return;
            case 4:
                ((id) obj).u();
                System.exit(0);
                return;
            case 5:
                cx cxVar2 = (cx) obj;
                pr prVar = cxVar2.b;
                if (Math.max(0L, prVar.h - SystemClock.elapsedRealtime()) > 0) {
                    cxVar2.a();
                    return;
                }
                cxVar2.h.setEnabled(false);
                Activity activity2 = cxVar2.a;
                if (cxVar2.m == 5) {
                    if (prVar.d()) {
                        Toast.makeText(activity2, R.string.maximum_credit, 0).show();
                        cxVar2.c();
                        return;
                    }
                    int i5 = cxVar2.k + 1;
                    cxVar2.k = i5;
                    cxVar2.g.c(activity2);
                    zw zwVar2 = new zw(cxVar2, i5);
                    if (prVar.f()) {
                        prVar.c.post(new e4(i2, zwVar2));
                        return;
                    } else {
                        prVar.b.execute(new d3(i2, prVar, zwVar2));
                        return;
                    }
                }
                return;
            case 6:
                ww wwVar = (ww) obj;
                wwVar.getClass();
                ra raVar = wwVar.b;
                raVar.stopService(new Intent(raVar, (Class<?>) MainForegroundService.class));
                raVar.moveTaskToBack(true);
                new Handler(Looper.getMainLooper()).postDelayed(new w5(3), 300L);
                return;
            case 7:
                ((py) obj).t();
                return;
            case 8:
                q50 q50Var = (q50) obj;
                boolean z2 = !q50Var.d;
                if (q50Var.e) {
                    q50Var.b(z2);
                }
                p50 p50Var = q50Var.g;
                if (p50Var != null) {
                    p50Var.e(z2);
                    return;
                }
                return;
            case 9:
                qb0 qb0Var = ((pb0) obj).c;
                if (qb0Var.h0 != null) {
                    int right = ((view.getRight() + view.getLeft()) / 2) - (qb0Var.h0.getWidth() / 2);
                    if (Math.abs(right) < qb0Var.d0 / 4) {
                        if (!qb0Var.X && !qb0Var.Z) {
                            qb0Var.Z = true;
                            String str = qb0Var.V;
                            Context J = qb0Var.J();
                            d3 d3Var = new d3(16, qb0Var, str);
                            ExecutorService executorService = gb0.a;
                            gb0.a.execute(new hr(J.getApplicationContext(), str, gb0.d.remove(str), d3Var, 1));
                            return;
                        }
                        return;
                    }
                    qb0Var.h0.a0(right, 0, false);
                    return;
                }
                return;
            case 10:
                tb0 tb0Var = (tb0) obj;
                tb0Var.n = true;
                tb0Var.h.setProgress(0);
                tb0Var.i.setChecked(false);
                tb0Var.n = false;
                tb0Var.a(view);
                return;
            case 11:
                ((gs0) obj).M().n();
                return;
            case 12:
                q01 q01Var = (q01) obj;
                EditText editText2 = q01Var.f;
                if (editText2 != null) {
                    int selectionEnd = editText2.getSelectionEnd();
                    EditText editText3 = q01Var.f;
                    if (editText3 != null && (editText3.getTransformationMethod() instanceof PasswordTransformationMethod)) {
                        z = true;
                    }
                    EditText editText4 = q01Var.f;
                    if (z) {
                        editText4.setTransformationMethod(null);
                    } else {
                        editText4.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    }
                    if (selectionEnd >= 0) {
                        q01Var.f.setSelection(selectionEnd);
                    }
                    q01Var.p();
                    return;
                }
                return;
            case 13:
                ((Runnable) obj).run();
                return;
            case 14:
                uh uhVar = (uh) obj;
                if (!uhVar.a) {
                    uhVar.a = true;
                    ((ax) uhVar.e).cancel();
                    try {
                        ((WindowManager) uhVar.b).removeView((View) uhVar.c);
                        return;
                    } catch (Exception unused2) {
                        return;
                    }
                }
                return;
            case 15:
                p7 p7Var2 = (p7) obj;
                try {
                    ((WindowManager) p7Var2.a).removeView((View) p7Var2.b);
                    return;
                } catch (Exception unused3) {
                    return;
                }
            case 16:
                xb1 xb1Var = (xb1) obj;
                xb1Var.f = 0.5f;
                xb1Var.g = 0.0f;
                xb1Var.h = 1.0f;
                xb1Var.i = 1.0f;
                xb1Var.a();
                return;
            case 17:
                ((c11) obj).a$1(2);
                return;
            case 18:
                ((o22) obj).a(true);
                return;
            default:
                ((ze3) obj).g.set(true);
                return;
        }
    }

    public /* synthetic */ d4(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }
}
