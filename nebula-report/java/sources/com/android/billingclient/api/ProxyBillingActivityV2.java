package com.android.billingclient.api;

import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Build;
import android.os.Bundle;
import android.os.ResultReceiver;
import com.android.billingclient.api.ProxyBillingActivityV2;
import defpackage.nh0;
import defpackage.o4;
import defpackage.q4;
import defpackage.ro;
import defpackage.v71;
import defpackage.w4;
import defpackage.z72;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class ProxyBillingActivityV2 extends ro {
    public w4 A;
    public ResultReceiver B;
    public ResultReceiver C;
    public ResultReceiver D;
    public ResultReceiver E;
    public ResultReceiver F;
    public ResultReceiver G;
    public w4 v;
    public w4 w;
    public w4 x;
    public w4 y;
    public w4 z;

    public static v71 j() {
        int i = Build.VERSION.SDK_INT;
        if (i >= 36) {
            ActivityOptions activityOptionsMakeBasic = ActivityOptions.makeBasic();
            v71 v71Var = new v71(8, activityOptionsMakeBasic);
            if (i >= 34) {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityStartMode(3);
                return v71Var;
            }
            if (i >= 33) {
                activityOptionsMakeBasic.setPendingIntentBackgroundActivityLaunchAllowed(true);
            }
            return v71Var;
        }
        if (i < 34) {
            return null;
        }
        ActivityOptions activityOptionsMakeBasic2 = ActivityOptions.makeBasic();
        v71 v71Var2 = new v71(8, activityOptionsMakeBasic2);
        if (i >= 34) {
            activityOptionsMakeBasic2.setPendingIntentBackgroundActivityStartMode(1);
            return v71Var2;
        }
        if (i >= 33) {
            activityOptionsMakeBasic2.setPendingIntentBackgroundActivityLaunchAllowed(true);
        }
        return v71Var2;
    }

    @Override // defpackage.ro, defpackage.qo, android.app.Activity
    public final void onCreate(Bundle bundle) throws Exception {
        super.onCreate(bundle);
        final int i = 5;
        final int i2 = 0;
        this.v = (w4) i(new o4(this) { // from class: qa2
            public final /* synthetic */ ProxyBillingActivityV2 b;

            {
                this.b = this;
            }

            @Override // defpackage.o4
            public final void e(Object obj) {
                Bundle extras;
                int i3 = i2;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.b;
                n4 n4Var = (n4) obj;
                switch (i3) {
                    case 0:
                        Intent intent = n4Var.b;
                        int i4 = z72.a(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.B;
                        if (resultReceiver != null) {
                            resultReceiver.send(i4, intent != null ? intent.getExtras() : null);
                        }
                        int i5 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = n4Var.b;
                        int i6 = z72.a(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.C;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i6, intent2 != null ? intent2.getExtras() : null);
                        }
                        int i7 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    case 2:
                        Intent intent3 = n4Var.b;
                        int i8 = n4Var.a;
                        extras = intent3 != null ? intent3.getExtras() : null;
                        if (i8 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            int i9 = z72.a;
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i8);
                        }
                        int i10 = z72.a(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.D;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i10, extras);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 3:
                        Intent intent4 = n4Var.b;
                        int i11 = n4Var.a;
                        extras = intent4 != null ? intent4.getExtras() : null;
                        if (i11 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            int i12 = z72.a;
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i11);
                        }
                        int i13 = z72.a(intent4, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver4 = proxyBillingActivityV2.E;
                        if (resultReceiver4 != null) {
                            resultReceiver4.send(i13, extras);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 4:
                        Intent intent5 = n4Var.b;
                        int i14 = z72.a(intent5, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver5 = proxyBillingActivityV2.F;
                        if (resultReceiver5 != null) {
                            resultReceiver5.send(i14, intent5 != null ? intent5.getExtras() : null);
                        }
                        int i15 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent6 = n4Var.b;
                        int i16 = z72.a(intent6, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver6 = proxyBillingActivityV2.G;
                        if (resultReceiver6 != null) {
                            resultReceiver6.send(i16, intent6 != null ? intent6.getExtras() : null);
                        }
                        int i17 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        }, new q4(5));
        final int i3 = 1;
        this.w = (w4) i(new o4(this) { // from class: qa2
            public final /* synthetic */ ProxyBillingActivityV2 b;

            {
                this.b = this;
            }

            @Override // defpackage.o4
            public final void e(Object obj) {
                Bundle extras;
                int i4 = i3;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.b;
                n4 n4Var = (n4) obj;
                switch (i4) {
                    case 0:
                        Intent intent = n4Var.b;
                        int i5 = z72.a(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.B;
                        if (resultReceiver != null) {
                            resultReceiver.send(i5, intent != null ? intent.getExtras() : null);
                        }
                        int i6 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = n4Var.b;
                        int i7 = z72.a(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.C;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i7, intent2 != null ? intent2.getExtras() : null);
                        }
                        int i8 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    case 2:
                        Intent intent3 = n4Var.b;
                        int i9 = n4Var.a;
                        extras = intent3 != null ? intent3.getExtras() : null;
                        if (i9 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            int i10 = z72.a;
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i9);
                        }
                        int i11 = z72.a(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.D;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i11, extras);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 3:
                        Intent intent4 = n4Var.b;
                        int i12 = n4Var.a;
                        extras = intent4 != null ? intent4.getExtras() : null;
                        if (i12 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            int i13 = z72.a;
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i12);
                        }
                        int i14 = z72.a(intent4, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver4 = proxyBillingActivityV2.E;
                        if (resultReceiver4 != null) {
                            resultReceiver4.send(i14, extras);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 4:
                        Intent intent5 = n4Var.b;
                        int i15 = z72.a(intent5, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver5 = proxyBillingActivityV2.F;
                        if (resultReceiver5 != null) {
                            resultReceiver5.send(i15, intent5 != null ? intent5.getExtras() : null);
                        }
                        int i16 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent6 = n4Var.b;
                        int i17 = z72.a(intent6, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver6 = proxyBillingActivityV2.G;
                        if (resultReceiver6 != null) {
                            resultReceiver6.send(i17, intent6 != null ? intent6.getExtras() : null);
                        }
                        int i18 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        }, new q4(5));
        final int i4 = 2;
        this.x = (w4) i(new o4(this) { // from class: qa2
            public final /* synthetic */ ProxyBillingActivityV2 b;

            {
                this.b = this;
            }

            @Override // defpackage.o4
            public final void e(Object obj) {
                Bundle extras;
                int i5 = i4;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.b;
                n4 n4Var = (n4) obj;
                switch (i5) {
                    case 0:
                        Intent intent = n4Var.b;
                        int i6 = z72.a(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.B;
                        if (resultReceiver != null) {
                            resultReceiver.send(i6, intent != null ? intent.getExtras() : null);
                        }
                        int i7 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = n4Var.b;
                        int i8 = z72.a(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.C;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i8, intent2 != null ? intent2.getExtras() : null);
                        }
                        int i9 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    case 2:
                        Intent intent3 = n4Var.b;
                        int i10 = n4Var.a;
                        extras = intent3 != null ? intent3.getExtras() : null;
                        if (i10 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            int i11 = z72.a;
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i10);
                        }
                        int i12 = z72.a(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.D;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i12, extras);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 3:
                        Intent intent4 = n4Var.b;
                        int i13 = n4Var.a;
                        extras = intent4 != null ? intent4.getExtras() : null;
                        if (i13 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            int i14 = z72.a;
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i13);
                        }
                        int i15 = z72.a(intent4, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver4 = proxyBillingActivityV2.E;
                        if (resultReceiver4 != null) {
                            resultReceiver4.send(i15, extras);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 4:
                        Intent intent5 = n4Var.b;
                        int i16 = z72.a(intent5, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver5 = proxyBillingActivityV2.F;
                        if (resultReceiver5 != null) {
                            resultReceiver5.send(i16, intent5 != null ? intent5.getExtras() : null);
                        }
                        int i17 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent6 = n4Var.b;
                        int i18 = z72.a(intent6, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver6 = proxyBillingActivityV2.G;
                        if (resultReceiver6 != null) {
                            resultReceiver6.send(i18, intent6 != null ? intent6.getExtras() : null);
                        }
                        int i19 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        }, new q4(5));
        final int i5 = 3;
        this.y = (w4) i(new o4(this) { // from class: qa2
            public final /* synthetic */ ProxyBillingActivityV2 b;

            {
                this.b = this;
            }

            @Override // defpackage.o4
            public final void e(Object obj) {
                Bundle extras;
                int i6 = i5;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.b;
                n4 n4Var = (n4) obj;
                switch (i6) {
                    case 0:
                        Intent intent = n4Var.b;
                        int i7 = z72.a(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.B;
                        if (resultReceiver != null) {
                            resultReceiver.send(i7, intent != null ? intent.getExtras() : null);
                        }
                        int i8 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = n4Var.b;
                        int i9 = z72.a(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.C;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i9, intent2 != null ? intent2.getExtras() : null);
                        }
                        int i10 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    case 2:
                        Intent intent3 = n4Var.b;
                        int i11 = n4Var.a;
                        extras = intent3 != null ? intent3.getExtras() : null;
                        if (i11 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            int i12 = z72.a;
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i11);
                        }
                        int i13 = z72.a(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.D;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i13, extras);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 3:
                        Intent intent4 = n4Var.b;
                        int i14 = n4Var.a;
                        extras = intent4 != null ? intent4.getExtras() : null;
                        if (i14 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            int i15 = z72.a;
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i14);
                        }
                        int i16 = z72.a(intent4, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver4 = proxyBillingActivityV2.E;
                        if (resultReceiver4 != null) {
                            resultReceiver4.send(i16, extras);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 4:
                        Intent intent5 = n4Var.b;
                        int i17 = z72.a(intent5, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver5 = proxyBillingActivityV2.F;
                        if (resultReceiver5 != null) {
                            resultReceiver5.send(i17, intent5 != null ? intent5.getExtras() : null);
                        }
                        int i18 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent6 = n4Var.b;
                        int i19 = z72.a(intent6, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver6 = proxyBillingActivityV2.G;
                        if (resultReceiver6 != null) {
                            resultReceiver6.send(i19, intent6 != null ? intent6.getExtras() : null);
                        }
                        int i110 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        }, new q4(5));
        final int i6 = 4;
        this.z = (w4) i(new o4(this) { // from class: qa2
            public final /* synthetic */ ProxyBillingActivityV2 b;

            {
                this.b = this;
            }

            @Override // defpackage.o4
            public final void e(Object obj) {
                Bundle extras;
                int i7 = i6;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.b;
                n4 n4Var = (n4) obj;
                switch (i7) {
                    case 0:
                        Intent intent = n4Var.b;
                        int i8 = z72.a(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.B;
                        if (resultReceiver != null) {
                            resultReceiver.send(i8, intent != null ? intent.getExtras() : null);
                        }
                        int i9 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = n4Var.b;
                        int i10 = z72.a(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.C;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i10, intent2 != null ? intent2.getExtras() : null);
                        }
                        int i11 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    case 2:
                        Intent intent3 = n4Var.b;
                        int i12 = n4Var.a;
                        extras = intent3 != null ? intent3.getExtras() : null;
                        if (i12 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            int i13 = z72.a;
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i12);
                        }
                        int i14 = z72.a(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.D;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i14, extras);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 3:
                        Intent intent4 = n4Var.b;
                        int i15 = n4Var.a;
                        extras = intent4 != null ? intent4.getExtras() : null;
                        if (i15 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            int i16 = z72.a;
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i15);
                        }
                        int i17 = z72.a(intent4, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver4 = proxyBillingActivityV2.E;
                        if (resultReceiver4 != null) {
                            resultReceiver4.send(i17, extras);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 4:
                        Intent intent5 = n4Var.b;
                        int i18 = z72.a(intent5, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver5 = proxyBillingActivityV2.F;
                        if (resultReceiver5 != null) {
                            resultReceiver5.send(i18, intent5 != null ? intent5.getExtras() : null);
                        }
                        int i19 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent6 = n4Var.b;
                        int i110 = z72.a(intent6, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver6 = proxyBillingActivityV2.G;
                        if (resultReceiver6 != null) {
                            resultReceiver6.send(i110, intent6 != null ? intent6.getExtras() : null);
                        }
                        int i111 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        }, new q4(5));
        this.A = (w4) i(new o4(this) { // from class: qa2
            public final /* synthetic */ ProxyBillingActivityV2 b;

            {
                this.b = this;
            }

            @Override // defpackage.o4
            public final void e(Object obj) {
                Bundle extras;
                int i7 = i;
                ProxyBillingActivityV2 proxyBillingActivityV2 = this.b;
                n4 n4Var = (n4) obj;
                switch (i7) {
                    case 0:
                        Intent intent = n4Var.b;
                        int i8 = z72.a(intent, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver = proxyBillingActivityV2.B;
                        if (resultReceiver != null) {
                            resultReceiver.send(i8, intent != null ? intent.getExtras() : null);
                        }
                        int i9 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    case 1:
                        Intent intent2 = n4Var.b;
                        int i10 = z72.a(intent2, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver2 = proxyBillingActivityV2.C;
                        if (resultReceiver2 != null) {
                            resultReceiver2.send(i10, intent2 != null ? intent2.getExtras() : null);
                        }
                        int i11 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    case 2:
                        Intent intent3 = n4Var.b;
                        int i12 = n4Var.a;
                        extras = intent3 != null ? intent3.getExtras() : null;
                        if (i12 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            int i13 = z72.a;
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "External offer flow finished with error resultCode: " + i12);
                        }
                        int i14 = z72.a(intent3, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver3 = proxyBillingActivityV2.D;
                        if (resultReceiver3 != null) {
                            resultReceiver3.send(i14, extras);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 3:
                        Intent intent4 = n4Var.b;
                        int i15 = n4Var.a;
                        extras = intent4 != null ? intent4.getExtras() : null;
                        if (i15 != -1) {
                            if (extras == null) {
                                extras = new Bundle();
                            }
                            int i16 = z72.a;
                            extras.putInt("INTERNAL_LOG_ERROR_REASON", 134);
                            extras.putString("INTERNAL_LOG_ERROR_ADDITIONAL_DETAILS", "Launch external link flow finished with error resultCode: " + i15);
                        }
                        int i17 = z72.a(intent4, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver4 = proxyBillingActivityV2.E;
                        if (resultReceiver4 != null) {
                            resultReceiver4.send(i17, extras);
                        }
                        proxyBillingActivityV2.finish();
                        break;
                    case 4:
                        Intent intent5 = n4Var.b;
                        int i18 = z72.a(intent5, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver5 = proxyBillingActivityV2.F;
                        if (resultReceiver5 != null) {
                            resultReceiver5.send(i18, intent5 != null ? intent5.getExtras() : null);
                        }
                        int i19 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                    default:
                        Intent intent6 = n4Var.b;
                        int i110 = z72.a(intent6, "ProxyBillingActivityV2").a;
                        ResultReceiver resultReceiver6 = proxyBillingActivityV2.G;
                        if (resultReceiver6 != null) {
                            resultReceiver6.send(i110, intent6 != null ? intent6.getExtras() : null);
                        }
                        int i111 = n4Var.a;
                        proxyBillingActivityV2.finish();
                        break;
                }
            }
        }, new q4(5));
        if (bundle != null) {
            if (bundle.containsKey("alternative_billing_only_dialog_result_receiver")) {
                this.B = (ResultReceiver) bundle.getParcelable("alternative_billing_only_dialog_result_receiver");
            }
            if (bundle.containsKey("external_payment_dialog_result_receiver")) {
                this.C = (ResultReceiver) bundle.getParcelable("external_payment_dialog_result_receiver");
            }
            if (bundle.containsKey("external_offer_flow_result_receiver")) {
                this.D = (ResultReceiver) bundle.getParcelable("external_offer_flow_result_receiver");
            }
            if (bundle.containsKey("launch_external_link_result_receiver")) {
                this.E = (ResultReceiver) bundle.getParcelable("launch_external_link_result_receiver");
            }
            if (bundle.containsKey("billing_program_information_dialog_result_receiver")) {
                this.F = (ResultReceiver) bundle.getParcelable("billing_program_information_dialog_result_receiver");
            }
            if (bundle.containsKey("subscription_management_action_result_receiver")) {
                this.G = (ResultReceiver) bundle.getParcelable("subscription_management_action_result_receiver");
                return;
            }
            return;
        }
        z72.g("ProxyBillingActivityV2", "Launching Play Store billing dialog");
        if (getIntent().hasExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT")) {
            PendingIntent pendingIntent = (PendingIntent) getIntent().getParcelableExtra("ALTERNATIVE_BILLING_ONLY_DIALOG_INTENT");
            this.B = (ResultReceiver) getIntent().getParcelableExtra("alternative_billing_only_dialog_result_receiver");
            w4 w4Var = this.v;
            pendingIntent.getClass();
            IntentSender intentSender = pendingIntent.getIntentSender();
            intentSender.getClass();
            w4Var.a(new nh0(intentSender, null, 0, 0), j());
            return;
        }
        if (getIntent().hasExtra("external_payment_dialog_pending_intent")) {
            PendingIntent pendingIntent2 = (PendingIntent) getIntent().getParcelableExtra("external_payment_dialog_pending_intent");
            this.C = (ResultReceiver) getIntent().getParcelableExtra("external_payment_dialog_result_receiver");
            w4 w4Var2 = this.w;
            pendingIntent2.getClass();
            IntentSender intentSender2 = pendingIntent2.getIntentSender();
            intentSender2.getClass();
            w4Var2.a(new nh0(intentSender2, null, 0, 0), j());
            return;
        }
        if (getIntent().hasExtra("external_offer_flow_pending_intent")) {
            PendingIntent pendingIntent3 = (PendingIntent) getIntent().getParcelableExtra("external_offer_flow_pending_intent");
            this.D = (ResultReceiver) getIntent().getParcelableExtra("external_offer_flow_result_receiver");
            w4 w4Var3 = this.x;
            pendingIntent3.getClass();
            IntentSender intentSender3 = pendingIntent3.getIntentSender();
            intentSender3.getClass();
            w4Var3.a(new nh0(intentSender3, null, 0, 0), j());
            return;
        }
        if (getIntent().hasExtra("launch_external_link_flow_pending_intent")) {
            PendingIntent pendingIntent4 = (PendingIntent) getIntent().getParcelableExtra("launch_external_link_flow_pending_intent");
            this.E = (ResultReceiver) getIntent().getParcelableExtra("launch_external_link_result_receiver");
            w4 w4Var4 = this.y;
            pendingIntent4.getClass();
            IntentSender intentSender4 = pendingIntent4.getIntentSender();
            intentSender4.getClass();
            w4Var4.a(new nh0(intentSender4, null, 0, 0), j());
            return;
        }
        if (getIntent().hasExtra("billing_program_information_dialog_pending_intent")) {
            PendingIntent pendingIntent5 = (PendingIntent) getIntent().getParcelableExtra("billing_program_information_dialog_pending_intent");
            this.F = (ResultReceiver) getIntent().getParcelableExtra("billing_program_information_dialog_result_receiver");
            w4 w4Var5 = this.z;
            pendingIntent5.getClass();
            IntentSender intentSender5 = pendingIntent5.getIntentSender();
            intentSender5.getClass();
            w4Var5.a(new nh0(intentSender5, null, 0, 0), j());
            return;
        }
        if (getIntent().hasExtra("SUBSCRIPTION_MANAGEMENT_INTENT")) {
            PendingIntent pendingIntent6 = (PendingIntent) getIntent().getParcelableExtra("SUBSCRIPTION_MANAGEMENT_INTENT");
            this.G = (ResultReceiver) getIntent().getParcelableExtra("subscription_management_action_result_receiver");
            w4 w4Var6 = this.A;
            pendingIntent6.getClass();
            IntentSender intentSender6 = pendingIntent6.getIntentSender();
            intentSender6.getClass();
            w4Var6.a(new nh0(intentSender6, null, 0, 0), j());
        }
    }

    @Override // defpackage.ro, defpackage.qo, android.app.Activity
    public final void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        ResultReceiver resultReceiver = this.B;
        if (resultReceiver != null) {
            bundle.putParcelable("alternative_billing_only_dialog_result_receiver", resultReceiver);
        }
        ResultReceiver resultReceiver2 = this.C;
        if (resultReceiver2 != null) {
            bundle.putParcelable("external_payment_dialog_result_receiver", resultReceiver2);
        }
        ResultReceiver resultReceiver3 = this.D;
        if (resultReceiver3 != null) {
            bundle.putParcelable("external_offer_flow_result_receiver", resultReceiver3);
        }
        ResultReceiver resultReceiver4 = this.E;
        if (resultReceiver4 != null) {
            bundle.putParcelable("launch_external_link_result_receiver", resultReceiver4);
        }
        ResultReceiver resultReceiver5 = this.F;
        if (resultReceiver5 != null) {
            bundle.putParcelable("billing_program_information_dialog_result_receiver", resultReceiver5);
        }
        ResultReceiver resultReceiver6 = this.G;
        if (resultReceiver6 != null) {
            bundle.putParcelable("subscription_management_action_result_receiver", resultReceiver6);
        }
    }
}
