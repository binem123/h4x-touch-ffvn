package com.nebula.hnx.adb.activation;

import android.content.SharedPreferences;
import com.nebula.hnx.adb.activation.core.NebulaPreferences;
import defpackage.ca0;
import defpackage.cw1;
import defpackage.dq;
import defpackage.du;
import defpackage.ih0;
import defpackage.j71;
import defpackage.ji1;
import defpackage.k71;
import defpackage.mo1;
import defpackage.zq;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
@du(c = "com.nebula.hnx.adb.activation.AdbPairingService$onInput$1", f = "AdbPairingService.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class AdbPairingService$onInput$1 extends ji1 implements ca0 {
    final /* synthetic */ String $code;
    final /* synthetic */ int $port;
    int label;
    final /* synthetic */ AdbPairingService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdbPairingService$onInput$1(AdbPairingService adbPairingService, int i, String str, dq dqVar) {
        super(2, dqVar);
        this.this$0 = adbPairingService;
        this.$port = i;
        this.$code = str;
    }

    @Override // defpackage.tg
    public final dq create(Object obj, dq dqVar) {
        return new AdbPairingService$onInput$1(this.this$0, this.$port, this.$code, dqVar);
    }

    @Override // defpackage.ca0
    public final Object invoke(zq zqVar, dq dqVar) {
        return ((AdbPairingService$onInput$1) create(zqVar, dqVar)).invokeSuspend(mo1.a);
    }

    @Override // defpackage.tg
    public final Object invokeSuspend(Object obj) {
        Object j71Var;
        mo1 mo1Var = mo1.a;
        if (this.label == 0) {
            ih0.E(obj);
            try {
                SharedPreferences preferences = NebulaPreferences.getPreferences();
                preferences.getClass();
                AdbKey adbKey = new AdbKey(new PreferenceAdbKeyStore(preferences), AdbStarter.KEY_NAME);
                try {
                    j71Var = Boolean.valueOf(new AdbPairingClient("127.0.0.1", this.$port, this.$code, adbKey).start());
                } catch (Throwable th) {
                    j71Var = new j71(th);
                }
                AdbPairingService adbPairingService = this.this$0;
                Throwable a = k71.a(j71Var);
                if (a != null) {
                    adbPairingService.handleResult(false, a);
                }
                AdbPairingService adbPairingService2 = this.this$0;
                if (!(j71Var instanceof j71)) {
                    if (((Boolean) j71Var).booleanValue()) {
                        adbPairingService2.handleResult(true, null);
                        adbPairingService2.startConnectAndActivate(adbKey);
                    } else {
                        adbPairingService2.handleResult(false, null);
                    }
                }
                return mo1Var;
            } catch (Throwable th2) {
                th2.printStackTrace();
                this.this$0.handleResult(false, th2);
                return mo1Var;
            }
        }
        cw1.t("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
