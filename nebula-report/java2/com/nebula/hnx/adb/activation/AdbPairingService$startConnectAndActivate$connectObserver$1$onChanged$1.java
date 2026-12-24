package com.nebula.hnx.adb.activation;

import com.nebula.hnx.adb.activation.AdbPairingService;
import defpackage.ca0;
import defpackage.cw1;
import defpackage.dq;
import defpackage.du;
import defpackage.eu;
import defpackage.ih0;
import defpackage.ji1;
import defpackage.mo1;
import defpackage.o90;
import defpackage.wl;
import defpackage.zq;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
@du(c = "com.nebula.hnx.adb.activation.AdbPairingService$startConnectAndActivate$connectObserver$1$onChanged$1", f = "AdbPairingService.kt", l = {}, m = "invokeSuspend")
/* loaded from: classes.dex */
public final class AdbPairingService$startConnectAndActivate$connectObserver$1$onChanged$1 extends ji1 implements ca0 {
    final /* synthetic */ AdbKey $key;
    final /* synthetic */ int $port;
    int label;
    final /* synthetic */ AdbPairingService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdbPairingService$startConnectAndActivate$connectObserver$1$onChanged$1(int i, AdbKey adbKey, AdbPairingService adbPairingService, dq dqVar) {
        super(2, dqVar);
        this.$port = i;
        this.$key = adbKey;
        this.this$0 = adbPairingService;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final mo1 invokeSuspend$lambda$0(StringBuilder sb, byte[] bArr) {
        sb.append(new String(bArr, wl.a));
        return mo1.a;
    }

    @Override // defpackage.tg
    public final dq create(Object obj, dq dqVar) {
        return new AdbPairingService$startConnectAndActivate$connectObserver$1$onChanged$1(this.$port, this.$key, this.this$0, dqVar);
    }

    @Override // defpackage.ca0
    public final Object invoke(zq zqVar, dq dqVar) {
        return ((AdbPairingService$startConnectAndActivate$connectObserver$1$onChanged$1) create(zqVar, dqVar)).invokeSuspend(mo1.a);
    }

    @Override // defpackage.tg
    public final Object invokeSuspend(Object obj) {
        if (this.label == 0) {
            ih0.E(obj);
            final StringBuilder sb = new StringBuilder();
            try {
                AdbClient adbClient = new AdbClient("127.0.0.1", this.$port, this.$key);
                adbClient.connect();
                adbClient.shellCommand(eu.n(this.this$0), new o90() { // from class: com.nebula.hnx.adb.activation.a
                    @Override // defpackage.o90
                    public final Object invoke(Object obj2) {
                        mo1 invokeSuspend$lambda$0;
                        invokeSuspend$lambda$0 = AdbPairingService$startConnectAndActivate$connectObserver$1$onChanged$1.invokeSuspend$lambda$0(sb, (byte[]) obj2);
                        return invokeSuspend$lambda$0;
                    }
                });
                adbClient.close();
                AdbPairingService.Companion.ActivationCallback activationCallback = AdbPairingService.Companion.getActivationCallback();
                if (activationCallback != null) {
                    activationCallback.onActivationSuccess(sb.toString());
                }
            } catch (Throwable th) {
                AdbPairingService.Companion.ActivationCallback activationCallback2 = AdbPairingService.Companion.getActivationCallback();
                if (activationCallback2 != null) {
                    activationCallback2.onActivationFailed(th);
                }
            }
            return mo1.a;
        }
        cw1.t("call to 'resume' before 'invoke' with coroutine");
        return null;
    }
}
