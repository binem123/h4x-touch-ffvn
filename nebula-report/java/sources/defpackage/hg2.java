package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class hg2 extends BroadcastReceiver {
    public ci a;
    public boolean b = false;
    public final s82 c;

    public hg2(th2 th2Var) {
        this.c = th2Var;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (intent == null) {
            int i = z72.a;
            return;
        }
        z72.g("ProxyBillingReceiver", "Received intent action: " + intent.getAction());
        if (Objects.equals(intent.getAction(), "com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION")) {
            if (!intent.hasExtra("RESPONSE_CODE")) {
                s82 s82Var = this.c;
                if (s82Var != null) {
                    ((th2) s82Var).e(null, intent.getLongExtra("billingClientTransactionId", 0L));
                    return;
                }
                return;
            }
            bi biVarA = ci.a();
            biVarA.a = intent.getIntExtra("RESPONSE_CODE", 0);
            String stringExtra = intent.getStringExtra("DEBUG_MESSAGE");
            if (stringExtra == null) {
                stringExtra = "";
            }
            biVarA.c = stringExtra;
            ci ciVarA = biVarA.a();
            this.a = ciVarA;
            s82 s82Var2 = this.c;
            if (s82Var2 != null) {
                ((th2) s82Var2).e(ciVarA, intent.getLongExtra("billingClientTransactionId", 0L));
                return;
            }
            return;
        }
        if (!Objects.equals(intent.getAction(), "com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION")) {
            intent.getAction();
            return;
        }
        this.b = true;
        s82 s82Var3 = this.c;
        if (s82Var3 != null) {
            long longExtra = intent.getLongExtra("billingClientTransactionId", 0L);
            th2 th2Var = (th2) s82Var3;
            try {
                d12 d12VarU = v32.u();
                d12VarU.b();
                v32.q((v32) d12VarU.b, 4);
                hz1 hz1Var = hz1.g;
                d12VarU.b();
                v32.r((v32) d12VarU.b, hz1Var);
                v32 v32Var = (v32) d12VarU.a();
                sh2 sh2Var = th2Var.b;
                xa2 xa2VarW = tb2.w();
                if (longExtra != 0) {
                    ah2 ah2Var = (ah2) sh2Var.o();
                    ah2Var.b();
                    sh2.x((sh2) ah2Var.b, longExtra);
                    sh2Var = (sh2) ah2Var.a();
                }
                xa2VarW.b();
                tb2.u((tb2) xa2VarW.b, sh2Var);
                xa2VarW.b();
                tb2.q((tb2) xa2VarW.b, v32Var);
                th2Var.a.c((tb2) xa2VarW.a());
            } catch (Throwable unused) {
                int i2 = z72.a;
            }
        }
    }
}
