package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class fw1 extends BroadcastReceiver {
    public boolean a;
    public final boolean b;
    public final /* synthetic */ cw c;

    public fw1(cw cwVar, boolean z) {
        this.c = cwVar;
        this.b = z;
    }

    public final synchronized void a(Context context, IntentFilter intentFilter) {
        try {
            if (this.a) {
                return;
            }
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(this, intentFilter, this.b ? 2 : 4);
            } else {
                context.registerReceiver(this, intentFilter);
            }
            this.a = true;
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void b(Bundle bundle, ci ciVar, int i, hz1 hz1Var, long j, boolean z) {
        try {
            byte[] byteArray = bundle.getByteArray("FAILURE_LOGGING_PAYLOAD");
            s82 s82Var = (s82) this.c.d;
            if (byteArray != null) {
                r32 r32VarP = r32.p(bundle.getByteArray("FAILURE_LOGGING_PAYLOAD"));
                s92 s92Var = new s92();
                s92Var.c = Long.valueOf(j);
                s92Var.d = Boolean.valueOf(z);
                ((th2) s82Var).g(r32VarP, new sa2(s92Var));
                return;
            }
            r32 r32VarB = s82.b(23, i, ciVar, null, hz1Var);
            s92 s92Var2 = new s92();
            s92Var2.c = Long.valueOf(j);
            s92Var2.d = Boolean.valueOf(z);
            ((th2) s82Var).g(r32VarB, new sa2(s92Var2));
        } catch (Throwable unused) {
            int i2 = z72.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:88:0x01e7  */
    /* JADX WARN: Code duplicated, block: B:89:0x020b  */
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        hz1 hz1Var;
        ci ciVarA;
        int iIntValue;
        hz1 hz1Var2 = hz1.d;
        hz1 hz1Var3 = hz1.c;
        hz1 hz1Var4 = hz1.e;
        cw cwVar = this.c;
        String action = intent.getAction();
        action.getClass();
        int i = 1;
        switch (action) {
            case "com.android.vending.billing.PURCHASES_UPDATED":
                hz1Var = hz1Var3;
                break;
            case "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED":
                hz1Var = hz1Var2;
                break;
            case "com.android.vending.billing.ALTERNATIVE_BILLING":
                hz1Var = hz1Var4;
                break;
            default:
                hz1Var = hz1.b;
                break;
        }
        if (hz1Var.equals(hz1Var2) || hz1Var.equals(hz1Var4)) {
            i = 2;
        } else if (hz1Var.equals(hz1Var3)) {
            i = 26;
        }
        Bundle extras = intent.getExtras();
        ArrayList arrayList = null;
        if (extras == null) {
            int i2 = z72.a;
            s82 s82Var = (s82) cwVar.d;
            ci ciVar = e62.h;
            r32 r32VarB = s82.b(11, i, ciVar, null, hz1Var);
            th2 th2Var = (th2) s82Var;
            th2Var.getClass();
            try {
                th2Var.h(r32VarB, th2Var.b);
            } catch (Throwable unused) {
                int i3 = z72.a;
            }
            vh vhVar = (vh) cwVar.c;
            if (vhVar != null) {
                vhVar.a(ciVar, null);
                return;
            }
            return;
        }
        if (i82.m(i, 2)) {
            int i4 = z72.a;
            bi biVarA = ci.a();
            biVarA.a = z72.i(intent.getExtras(), "BillingBroadcastManager");
            Bundle extras2 = intent.getExtras();
            if (extras2 != null) {
                Object obj = extras2.get("SUB_RESPONSE_CODE");
                if (obj == null) {
                    z72.g("BillingBroadcastManager", "getOnPurchasesUpdatedSubResponseCodeFromBundle() got null response code, assuming OK");
                } else if (obj instanceof Integer) {
                    iIntValue = ((Integer) obj).intValue();
                } else {
                    "Unexpected type for bundle sub response code: ".concat(obj.getClass().getName());
                }
                iIntValue = 0;
            } else {
                iIntValue = 0;
            }
            biVarA.b = iIntValue;
            biVarA.c = z72.e(intent.getExtras(), "BillingBroadcastManager");
            ciVarA = biVarA.a();
        } else {
            ciVarA = z72.a(intent, "BillingBroadcastManager");
        }
        long j = extras.getLong("billingClientTransactionId", 0L);
        boolean z = extras.getBoolean("wasServiceAutoReconnected", false);
        if (!hz1Var.equals(hz1Var3) && !hz1Var.equals(hz1Var2)) {
            if (hz1Var.equals(hz1Var4)) {
                if (ciVarA.a != 0) {
                    ci ciVar2 = ciVarA;
                    b(extras, ciVar2, i, hz1Var, j, z);
                    vh vhVar2 = (vh) cwVar.c;
                    int i5 = c82.b;
                    vhVar2.a(ciVar2, z12.e);
                    return;
                }
                s82 s82Var2 = (s82) cwVar.d;
                ci ciVar3 = e62.h;
                r32 r32VarB2 = s82.b(141, i, ciVar3, null, hz1Var);
                s92 s92Var = new s92();
                s92Var.c = Long.valueOf(j);
                s92Var.d = Boolean.valueOf(z);
                ((th2) s82Var2).g(r32VarB2, new sa2(s92Var));
                vh vhVar3 = (vh) cwVar.c;
                int i6 = c82.b;
                vhVar3.a(ciVar3, z12.e);
                return;
            }
            return;
        }
        ci ciVar4 = ciVarA;
        hz1 hz1Var5 = hz1Var;
        ((b22) cwVar.g).getClass();
        ((b22) cwVar.g).getClass();
        qc2 qc2Var = (qc2) cwVar.h;
        ArrayList<String> stringArrayList = extras.getStringArrayList("INAPP_PURCHASE_DATA_LIST");
        ArrayList<String> stringArrayList2 = extras.getStringArrayList("INAPP_DATA_SIGNATURE_LIST");
        ArrayList arrayList2 = new ArrayList();
        if (stringArrayList == null || stringArrayList2 == null) {
            g31 g31VarB = z72.b(extras.getString("INAPP_PURCHASE_DATA"), extras.getString("INAPP_DATA_SIGNATURE"), qc2Var);
            if (g31VarB == null) {
                z72.g("BillingHelper", "Couldn't find single purchase data as well.");
            } else {
                arrayList2.add(g31VarB);
            }
            if (ciVar4.a == 0) {
                s82 s82Var3 = (s82) cwVar.d;
                z62 z62VarC = s82.c(i, hz1Var5);
                s92 s92Var2 = new s92();
                s92Var2.c = Long.valueOf(j);
                s92Var2.d = Boolean.valueOf(z);
                ((th2) s82Var3).i(z62VarC, new sa2(s92Var2));
            } else {
                b(extras, ciVar4, i, hz1Var5, j, z);
            }
            ((vh) cwVar.c).a(ciVar4, arrayList);
        }
        z72.g("BillingHelper", "Found purchase list of " + stringArrayList.size() + " items");
        for (int i7 = 0; i7 < stringArrayList.size() && i7 < stringArrayList2.size(); i7++) {
            g31 g31VarB2 = z72.b(stringArrayList.get(i7), stringArrayList2.get(i7), qc2Var);
            if (g31VarB2 != null) {
                arrayList2.add(g31VarB2);
            }
        }
        arrayList = arrayList2;
        if (ciVar4.a == 0) {
            s82 s82Var4 = (s82) cwVar.d;
            z62 z62VarC2 = s82.c(i, hz1Var5);
            s92 s92Var3 = new s92();
            s92Var3.c = Long.valueOf(j);
            s92Var3.d = Boolean.valueOf(z);
            ((th2) s82Var4).i(z62VarC2, new sa2(s92Var3));
        } else {
            b(extras, ciVar4, i, hz1Var5, j, z);
        }
        ((vh) cwVar.c).a(ciVar4, arrayList);
    }
}
