package com.android.billingclient.api;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.IntentSender;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import defpackage.ah2;
import defpackage.bi;
import defpackage.ci;
import defpackage.eu;
import defpackage.hg2;
import defpackage.hz1;
import defpackage.i82;
import defpackage.iy1;
import defpackage.j12;
import defpackage.s82;
import defpackage.sh2;
import defpackage.th2;
import defpackage.z72;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class ProxyBillingActivity extends Activity {
    public hg2 a;
    public ResultReceiver b;
    public th2 c;
    public boolean d;
    public boolean e;
    public int f;
    public long g;
    public boolean h;

    public static int a(Intent intent, int i) {
        if (intent != null) {
            if (intent.getExtras() == null) {
                return 22;
            }
            return i == 5 ? 139 : 1;
        }
        if (i == -1) {
            return 113;
        }
        if (i == 0) {
            return 114;
        }
        if (i != 3) {
            return i != 4 ? 117 : 116;
        }
        return 115;
    }

    public final Intent b(long j, int i, boolean z) {
        hg2 hg2Var;
        hg2 hg2Var2;
        ci ciVar;
        Intent intentC = c();
        if (!z || (hg2Var2 = this.a) == null || (ciVar = hg2Var2.a) == null) {
            hz1 hz1Var = hz1.b;
            if (!z || (hg2Var = this.a) == null || hg2Var.b) {
                intentC.putExtra("RESPONSE_CODE", 6);
                intentC.putExtra("DEBUG_MESSAGE", "An internal error occurred.");
                bi biVarA = ci.a();
                biVarA.a = 6;
                biVarA.c = "An internal error occurred.";
                intentC.putExtra("FAILURE_LOGGING_PAYLOAD", s82.b(i, 2, biVarA.a(), null, hz1Var).b());
            } else {
                intentC.putExtra("RESPONSE_CODE", 3);
                intentC.putExtra("DEBUG_MESSAGE", "Play Store is blocked.");
                bi biVarA2 = ci.a();
                biVarA2.a = 3;
                biVarA2.c = "Play Store is blocked.";
                intentC.putExtra("FAILURE_LOGGING_PAYLOAD", s82.b(142, 2, biVarA2.a(), null, hz1Var).b());
            }
        } else {
            intentC.putExtra("RESPONSE_CODE", ciVar.a);
            intentC.putExtra("DEBUG_MESSAGE", ciVar.c);
        }
        intentC.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
        intentC.putExtra("billingClientTransactionId", j);
        intentC.putExtra("wasServiceAutoReconnected", this.h);
        return intentC;
    }

    public final Intent c() {
        Intent intent = new Intent("com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED");
        intent.setPackage(getApplicationContext().getPackageName());
        return intent;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x002b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:18:0x002d  */
    /* JADX WARN: Code duplicated, block: B:19:0x002f  */
    @Override // android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        Intent intentC;
        int i3;
        ResultReceiver resultReceiver;
        Bundle extras;
        super.onActivityResult(i, i2, intent);
        if (i == 100 || i == 110) {
            int i4 = z72.a(intent, "ProxyBillingActivity").a;
            if (intent != null) {
                intent.getExtras();
            }
            if (i82.m(a(intent, i2), 1)) {
                String string = intent.getExtras().getString("ALTERNATIVE_BILLING_USER_CHOICE_DATA");
                if (string != null) {
                    Intent intent2 = new Intent("com.android.vending.billing.ALTERNATIVE_BILLING");
                    intent2.setPackage(getApplicationContext().getPackageName());
                    intent2.putExtra("ALTERNATIVE_BILLING_USER_CHOICE_DATA", string);
                    intent2.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                    intentC = intent2;
                } else {
                    intentC = c();
                    intentC.putExtras(intent.getExtras());
                    intentC.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                }
                intentC.putExtra("billingClientTransactionId", this.g);
                intentC.putExtra("wasServiceAutoReconnected", this.h);
            } else {
                intentC = b(this.g, a(intent, i2), intent == null);
            }
            if (i == 110) {
                intentC.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            sendBroadcast(intentC);
        } else if (i == 101) {
            if (intent == null) {
                int i5 = z72.a;
            } else {
                int i6 = z72.a;
                Bundle extras2 = intent.getExtras();
                if (extras2 != null) {
                    i3 = extras2.getInt("IN_APP_MESSAGE_RESPONSE_CODE", 0);
                }
                resultReceiver = this.b;
                if (resultReceiver != null) {
                    if (intent == null) {
                        extras = null;
                    } else {
                        extras = intent.getExtras();
                    }
                    resultReceiver.send(i3, extras);
                }
            }
            i3 = 0;
            resultReceiver = this.b;
            if (resultReceiver != null) {
                if (intent == null) {
                    extras = null;
                } else {
                    extras = intent.getExtras();
                }
                resultReceiver.send(i3, extras);
            }
        } else {
            int i7 = z72.a;
        }
        this.d = false;
        hg2 hg2Var = this.a;
        if (hg2Var != null) {
            hg2Var.a = null;
        }
        finish();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean zContainsKey;
        int i;
        PendingIntent pendingIntent;
        ProxyBillingActivity proxyBillingActivity;
        Bundle bundle2;
        Bundle bundle3;
        super.onCreate(bundle);
        if (bundle == null) {
            zContainsKey = getIntent() == null ? false : getIntent().hasExtra("IN_APP_MESSAGE_INTENT");
        } else {
            zContainsKey = bundle.containsKey("in_app_message_result_receiver");
        }
        if (!zContainsKey) {
            try {
                i = getPackageManager().getPackageInfo(getPackageName(), 0).versionCode;
            } catch (PackageManager.NameNotFoundException unused) {
                int i2 = z72.a;
                i = -1;
            }
            if (this.c == null) {
                Context applicationContext = getApplicationContext();
                ah2 ah2VarK = sh2.K();
                String packageName = getPackageName();
                ah2VarK.b();
                sh2.B((sh2) ah2VarK.b, packageName);
                ah2VarK.b();
                sh2.p((sh2) ah2VarK.b);
                ah2VarK.b();
                sh2.A((sh2) ah2VarK.b, i);
                int i3 = Build.VERSION.SDK_INT;
                ah2VarK.b();
                sh2.w((sh2) ah2VarK.b, i3);
                ah2VarK.b();
                sh2.t((sh2) ah2VarK.b);
                this.c = new th2(applicationContext, (sh2) ah2VarK.a());
            }
            synchronized (this) {
                try {
                    this.a = new hg2(this.c);
                    IntentFilter intentFilter = new IntentFilter("com.android.vending.billing.IN_APP_BILLING_RESULT_UPDATE_ACTION");
                    intentFilter.addAction("com.android.vending.billing.PLAY_BILLING_ACTIVITY_CREATED_ACTION");
                    eu.u(this, this.a, intentFilter, "com.google.android.finsky.permission.PLAY_BILLING_LIBRARY_BROADCAST", 2);
                } catch (NoSuchMethodError | RuntimeException e) {
                    this.a = null;
                    boolean z = e instanceof NoSuchMethodError;
                    th2 th2Var = this.c;
                    if (z) {
                        iy1 iy1VarQ = j12.q();
                        iy1VarQ.b();
                        j12.p((j12) iy1VarQ.b, 2);
                        th2Var.f((j12) iy1VarQ.a());
                    } else {
                        iy1 iy1VarQ2 = j12.q();
                        iy1VarQ2.b();
                        j12.p((j12) iy1VarQ2.b, 1);
                        th2Var.f((j12) iy1VarQ2.a());
                    }
                    int i4 = z72.a;
                }
            }
        }
        if (bundle != null) {
            z72.g("ProxyBillingActivity", "Launching Play Store billing flow from savedInstanceState");
            this.d = bundle.getBoolean("send_cancelled_broadcast_if_finished", false);
            if (bundle.containsKey("in_app_message_result_receiver")) {
                this.b = (ResultReceiver) bundle.getParcelable("in_app_message_result_receiver");
            }
            this.e = bundle.getBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false);
            this.f = bundle.getInt("activity_code", 100);
            if (bundle.containsKey("billingClientTransactionId")) {
                this.g = bundle.getLong("billingClientTransactionId");
            }
            if (bundle.containsKey("wasServiceAutoReconnected")) {
                this.h = bundle.getBoolean("wasServiceAutoReconnected");
                return;
            }
            return;
        }
        z72.g("ProxyBillingActivity", "Launching Play Store billing flow");
        this.f = 100;
        if (getIntent().hasExtra("BUY_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("BUY_INTENT");
            if (getIntent().hasExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT") && getIntent().getBooleanExtra("IS_FLOW_FROM_FIRST_PARTY_CLIENT", false)) {
                this.e = true;
                this.f = ads_mobile_sdk.ci.k1;
            }
        } else if (getIntent().hasExtra("IN_APP_MESSAGE_INTENT")) {
            pendingIntent = (PendingIntent) getIntent().getParcelableExtra("IN_APP_MESSAGE_INTENT");
            this.b = (ResultReceiver) getIntent().getParcelableExtra("in_app_message_result_receiver");
            this.f = ads_mobile_sdk.ci.T0;
        } else {
            pendingIntent = null;
        }
        if (getIntent().hasExtra("billingClientTransactionId")) {
            this.g = getIntent().getLongExtra("billingClientTransactionId", 0L);
        }
        if (getIntent().hasExtra("wasServiceAutoReconnected")) {
            this.h = getIntent().getBooleanExtra("wasServiceAutoReconnected", false);
        }
        if (pendingIntent == null) {
            ResultReceiver resultReceiver = this.b;
            if (resultReceiver != null) {
                resultReceiver.send(0, null);
            } else {
                Intent intentB = b(this.g, 125, false);
                if (this.e) {
                    intentB.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                }
                sendBroadcast(intentB);
            }
            finish();
            return;
        }
        try {
            this.d = true;
            int i5 = Build.VERSION.SDK_INT;
            try {
                if (i5 < 36) {
                    if (i5 >= 34) {
                        bundle3 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle();
                    } else {
                        bundle2 = null;
                    }
                    proxyBillingActivity = this;
                    proxyBillingActivity.startIntentSenderForResult(pendingIntent.getIntentSender(), this.f, new Intent(), 0, 0, 0, bundle2);
                    return;
                }
                bundle3 = ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(3).toBundle();
                proxyBillingActivity.startIntentSenderForResult(pendingIntent.getIntentSender(), this.f, new Intent(), 0, 0, 0, bundle2);
                return;
            } catch (IntentSender.SendIntentException unused2) {
                int i6 = z72.a;
                ResultReceiver resultReceiver2 = proxyBillingActivity.b;
                if (resultReceiver2 != null) {
                    resultReceiver2.send(0, null);
                } else {
                    Intent intentB2 = proxyBillingActivity.b(proxyBillingActivity.g, 137, false);
                    if (proxyBillingActivity.e) {
                        intentB2.putExtra("IS_FIRST_PARTY_PURCHASE", true);
                    }
                    proxyBillingActivity.sendBroadcast(intentB2);
                }
                proxyBillingActivity.d = false;
                proxyBillingActivity.finish();
                return;
            }
            bundle2 = bundle3;
            proxyBillingActivity = this;
        } catch (IntentSender.SendIntentException unused3) {
            proxyBillingActivity = this;
        }
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        ci ciVar;
        super.onDestroy();
        hg2 hg2Var = this.a;
        if (hg2Var != null) {
            ciVar = hg2Var.a;
            try {
                unregisterReceiver(hg2Var);
            } catch (RuntimeException unused) {
                int i = z72.a;
            }
        } else {
            ciVar = null;
        }
        if (isFinishing() && this.d) {
            Intent intentC = c();
            if (ciVar != null) {
                intentC.putExtra("RESPONSE_CODE", ciVar.a);
                intentC.putExtra("DEBUG_MESSAGE", ciVar.c);
            } else {
                intentC.putExtra("RESPONSE_CODE", 1);
                intentC.putExtra("DEBUG_MESSAGE", "Billing dialog closed.");
            }
            if (this.e) {
                intentC.putExtra("IS_FIRST_PARTY_PURCHASE", true);
            }
            int i2 = this.f;
            if (i2 == 110 || i2 == 100) {
                intentC.putExtra("INTENT_SOURCE", "LAUNCH_BILLING_FLOW");
                intentC.putExtra("billingClientTransactionId", this.g);
            }
            sendBroadcast(intentC);
        }
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.b;
        if (resultReceiver != null) {
            bundle.putParcelable("in_app_message_result_receiver", resultReceiver);
        }
        bundle.putBoolean("send_cancelled_broadcast_if_finished", this.d);
        bundle.putBoolean("IS_FLOW_FROM_FIRST_PARTY_CLIENT", this.e);
        bundle.putInt("activity_code", this.f);
        bundle.putLong("billingClientTransactionId", this.g);
        bundle.putBoolean("wasServiceAutoReconnected", this.h);
    }
}
