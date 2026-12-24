package defpackage;

import ads_mobile_sdk.a;
import ads_mobile_sdk.b34;
import ads_mobile_sdk.cl;
import ads_mobile_sdk.is0;
import ads_mobile_sdk.jt0;
import ads_mobile_sdk.m02;
import ads_mobile_sdk.n74;
import ads_mobile_sdk.to;
import ads_mobile_sdk.vt0;
import ads_mobile_sdk.y14;
import android.content.Context;
import android.content.IntentFilter;
import com.nebula.hnx.adb.activation.AdbStarter;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v5 implements Callable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    public /* synthetic */ v5(int i, Object obj) {
        this.a = i;
        this.b = obj;
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x00b6: INVOKE (r3 I:ads_mobile_sdk.y14) VIRTUAL call: ads_mobile_sdk.y14.a():void A[Catch: all -> 0x00b4, MD:():void (m), TRY_ENTER] (LINE:183), block:B:58:0x00b6 */
    @Override // java.util.concurrent.Callable
    public final Object call() {
        y14 y14VarA;
        Object objApply;
        Object objA;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                return AdbStarter.lambda$startAdbTcp$1((Context) obj);
            case 1:
                return new ti0((JsReplyProxyBoundaryInterface) obj);
            case 2:
                cl clVar = (cl) obj;
                ry1 ry1Var = new ry1(0, clVar);
                synchronized (clVar) {
                    b34 b34Var = clVar.b;
                    is0 is0Var = is0.h;
                    f2 f2VarT = g2.t(s62.m(new e6(12, clVar.a, clVar.c)), ry1Var, clVar.d);
                    b34Var.a(is0Var, (h60) f2VarT);
                    clVar.f = f2VarT;
                    break;
                }
                return "";
            case 3:
                jt0 jt0Var = (jt0) obj;
                ((a) jt0Var.c.get()).a();
                m02 m02Var = (m02) jt0Var.b.get();
                synchronized (m02Var) {
                    try {
                        b34 b34Var2 = m02Var.e;
                        y14 y14Var = new y14(is0.I, b34Var2.b, b34Var2.a);
                        try {
                            y14Var.b();
                            m02Var.a();
                            m02Var.c();
                            m02Var.d();
                            m02Var.j = true;
                        } catch (cg2 e) {
                            y14Var.a(e);
                        } catch (Throwable th) {
                            y14Var.a(th);
                            throw th;
                        }
                        y14Var.a();
                    } catch (Throwable th2) {
                        y14VarA.a();
                        throw th2;
                    }
                    break;
                }
                return null;
            case 4:
                return (to) ((vg2) obj).get();
            case 5:
                n74 n74Var = (n74) obj;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.intent.action.USER_PRESENT");
                intentFilter.addAction("android.intent.action.SCREEN_OFF");
                n74Var.a.registerReceiver(n74Var, intentFilter);
                return null;
            default:
                vt0 vt0Var = (vt0) obj;
                synchronized (vt0Var) {
                    try {
                        FileInputStream fileInputStream = new FileInputStream(vt0Var.a);
                        try {
                            objA = vt0Var.c.a(fileInputStream);
                            fileInputStream.close();
                        } catch (Throwable th3) {
                            try {
                                fileInputStream.close();
                                break;
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    } catch (FileNotFoundException unused) {
                        objApply = vt0Var.c.a();
                        return objApply;
                    } catch (IOException e2) {
                        objApply = vt0Var.d.apply(new jd2(e2));
                        return objApply;
                    } catch (jd2 e3) {
                        objApply = vt0Var.d.apply(e3);
                        return objApply;
                    }
                }
                return objA;
        }
    }
}
