package com.nebula.hnx.adb.activation;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.nebula.hnx.adb.activation.AdbPairingService;
import com.nebula.hnx.adb.activation.core.NebulaPreferences;
import defpackage.bw1;
import defpackage.ca0;
import defpackage.cw1;
import defpackage.dq;
import defpackage.du;
import defpackage.em0;
import defpackage.eu;
import defpackage.gu;
import defpackage.ih0;
import defpackage.j71;
import defpackage.ji1;
import defpackage.k71;
import defpackage.m90;
import defpackage.mo1;
import defpackage.mx;
import defpackage.ou;
import defpackage.qc0;
import defpackage.s5;
import defpackage.t5;
import defpackage.vy0;
import defpackage.zq;
import defpackage.zu;
import java.net.ConnectException;
import org.chromium.net.R;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class AdbPairingService extends Service {
    public static final Companion Companion = new Companion(null);
    private static volatile Companion.ActivationCallback activationCallback = null;
    public static final String notificationChannel = "adb_pairing";
    private static final int notificationId = 1;
    private static final String portKey = "paring_code";
    private static final String remoteInputResultKey = "paring_code";
    private static final String replyAction = "reply";
    private static final int replyRequestId = 1;
    private static final int retryRequestId = 3;
    private static final String startAction = "start";
    private static final String stopAction = "stop";
    private static final int stopRequestId = 2;
    private static final String tag = "AdbPairingService";
    private AdbMdns adbMdns;
    private AdbMdns connectMdns;
    private final vy0 observer;
    private final em0 replyNotificationAction$delegate;
    private final em0 retryNotificationAction$delegate;
    private final em0 searchingNotification$delegate;
    private boolean started;
    private final em0 stopNotificationAction$delegate;
    private final em0 workingNotification$delegate;

    /* JADX INFO: renamed from: com.nebula.hnx.adb.activation.AdbPairingService$onInput$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    @du(c = "com.nebula.hnx.adb.activation.AdbPairingService$onInput$1", f = "AdbPairingService.kt", l = {}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends ji1 implements ca0 {
        final /* synthetic */ String $code;
        final /* synthetic */ int $port;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, String str, dq dqVar) {
            super(2, dqVar);
            this.$port = i;
            this.$code = str;
        }

        @Override // defpackage.tg
        public final dq create(Object obj, dq dqVar) {
            return AdbPairingService.this.new AnonymousClass1(this.$port, this.$code, dqVar);
        }

        @Override // defpackage.ca0
        public final Object invoke(zq zqVar, dq dqVar) {
            return ((AnonymousClass1) create(zqVar, dqVar)).invokeSuspend(mo1.a);
        }

        @Override // defpackage.tg
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object j71Var;
            mo1 mo1Var = mo1.a;
            if (this.label != 0) {
                cw1.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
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
                AdbPairingService adbPairingService = AdbPairingService.this;
                Throwable thA = k71.a(j71Var);
                if (thA != null) {
                    adbPairingService.handleResult(false, thA);
                }
                AdbPairingService adbPairingService2 = AdbPairingService.this;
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
                AdbPairingService.this.handleResult(false, th2);
                return mo1Var;
            }
        }
    }

    public AdbPairingService() {
        final int i = 0;
        this.observer = new t5(i, this);
        this.stopNotificationAction$delegate = eu.B(new m90(this) { // from class: u5
            public final /* synthetic */ AdbPairingService b;

            {
                this.b = this;
            }

            @Override // defpackage.m90
            public final Object invoke() {
                int i2 = i;
                AdbPairingService adbPairingService = this.b;
                switch (i2) {
                    case 0:
                        return AdbPairingService.stopNotificationAction_delegate$lambda$5(adbPairingService);
                    case 1:
                        return AdbPairingService.retryNotificationAction_delegate$lambda$6(adbPairingService);
                    case 2:
                        return AdbPairingService.replyNotificationAction_delegate$lambda$8(adbPairingService);
                    case 3:
                        return AdbPairingService.searchingNotification_delegate$lambda$9(adbPairingService);
                    default:
                        return AdbPairingService.workingNotification_delegate$lambda$10(adbPairingService);
                }
            }
        });
        final int i2 = 1;
        this.retryNotificationAction$delegate = eu.B(new m90(this) { // from class: u5
            public final /* synthetic */ AdbPairingService b;

            {
                this.b = this;
            }

            @Override // defpackage.m90
            public final Object invoke() {
                int i3 = i2;
                AdbPairingService adbPairingService = this.b;
                switch (i3) {
                    case 0:
                        return AdbPairingService.stopNotificationAction_delegate$lambda$5(adbPairingService);
                    case 1:
                        return AdbPairingService.retryNotificationAction_delegate$lambda$6(adbPairingService);
                    case 2:
                        return AdbPairingService.replyNotificationAction_delegate$lambda$8(adbPairingService);
                    case 3:
                        return AdbPairingService.searchingNotification_delegate$lambda$9(adbPairingService);
                    default:
                        return AdbPairingService.workingNotification_delegate$lambda$10(adbPairingService);
                }
            }
        });
        final int i3 = 2;
        this.replyNotificationAction$delegate = eu.B(new m90(this) { // from class: u5
            public final /* synthetic */ AdbPairingService b;

            {
                this.b = this;
            }

            @Override // defpackage.m90
            public final Object invoke() {
                int i4 = i3;
                AdbPairingService adbPairingService = this.b;
                switch (i4) {
                    case 0:
                        return AdbPairingService.stopNotificationAction_delegate$lambda$5(adbPairingService);
                    case 1:
                        return AdbPairingService.retryNotificationAction_delegate$lambda$6(adbPairingService);
                    case 2:
                        return AdbPairingService.replyNotificationAction_delegate$lambda$8(adbPairingService);
                    case 3:
                        return AdbPairingService.searchingNotification_delegate$lambda$9(adbPairingService);
                    default:
                        return AdbPairingService.workingNotification_delegate$lambda$10(adbPairingService);
                }
            }
        });
        final int i4 = 3;
        this.searchingNotification$delegate = eu.B(new m90(this) { // from class: u5
            public final /* synthetic */ AdbPairingService b;

            {
                this.b = this;
            }

            @Override // defpackage.m90
            public final Object invoke() {
                int i5 = i4;
                AdbPairingService adbPairingService = this.b;
                switch (i5) {
                    case 0:
                        return AdbPairingService.stopNotificationAction_delegate$lambda$5(adbPairingService);
                    case 1:
                        return AdbPairingService.retryNotificationAction_delegate$lambda$6(adbPairingService);
                    case 2:
                        return AdbPairingService.replyNotificationAction_delegate$lambda$8(adbPairingService);
                    case 3:
                        return AdbPairingService.searchingNotification_delegate$lambda$9(adbPairingService);
                    default:
                        return AdbPairingService.workingNotification_delegate$lambda$10(adbPairingService);
                }
            }
        });
        final int i5 = 4;
        this.workingNotification$delegate = eu.B(new m90(this) { // from class: u5
            public final /* synthetic */ AdbPairingService b;

            {
                this.b = this;
            }

            @Override // defpackage.m90
            public final Object invoke() {
                int i6 = i5;
                AdbPairingService adbPairingService = this.b;
                switch (i6) {
                    case 0:
                        return AdbPairingService.stopNotificationAction_delegate$lambda$5(adbPairingService);
                    case 1:
                        return AdbPairingService.retryNotificationAction_delegate$lambda$6(adbPairingService);
                    case 2:
                        return AdbPairingService.replyNotificationAction_delegate$lambda$8(adbPairingService);
                    case 3:
                        return AdbPairingService.searchingNotification_delegate$lambda$9(adbPairingService);
                    default:
                        return AdbPairingService.workingNotification_delegate$lambda$10(adbPairingService);
                }
            }
        });
    }

    private final Notification createInputNotification(int i) {
        Notification notificationBuild = new Notification.Builder(this, notificationChannel).setColor(getColor(R.color.black_88)).setContentTitle(getString(R.string.notification_adb_pairing_service_found_title)).setSmallIcon(R.drawable.ic_nebula).addAction(replyNotificationAction(i)).build();
        notificationBuild.getClass();
        return notificationBuild;
    }

    private final Notification.Action getReplyNotificationAction() {
        return (Notification.Action) this.replyNotificationAction$delegate.getValue();
    }

    private final Notification.Action getRetryNotificationAction() {
        return (Notification.Action) this.retryNotificationAction$delegate.getValue();
    }

    private final Notification getSearchingNotification() {
        return (Notification) this.searchingNotification$delegate.getValue();
    }

    private final Notification.Action getStopNotificationAction() {
        return (Notification.Action) this.stopNotificationAction$delegate.getValue();
    }

    private final Notification getWorkingNotification() {
        return (Notification) this.workingNotification$delegate.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void handleResult(boolean z, Throwable th) {
        String stackTraceString;
        String string;
        String string2;
        stopForeground(1);
        if (z) {
            string = getString(R.string.notification_adb_pairing_succeed_title);
            string.getClass();
            string2 = getString(R.string.notification_adb_pairing_succeed_text);
            stopSearch();
        } else {
            String string3 = getString(R.string.notification_adb_pairing_failed_title);
            string3.getClass();
            if (th instanceof ConnectException) {
                stackTraceString = getString(R.string.cannot_connect_port);
            } else if (th instanceof AdbInvalidPairingCodeException) {
                stackTraceString = getString(R.string.paring_code_is_wrong);
            } else if (th instanceof AdbKeyException) {
                stackTraceString = getString(R.string.adb_error_key_store);
            } else {
                stackTraceString = th != null ? Log.getStackTraceString(th) : null;
            }
            Companion.ActivationCallback activationCallback2 = activationCallback;
            if (activationCallback2 != null) {
                activationCallback2.onActivationFailed(th);
            }
            string = string3;
            string2 = stackTraceString;
        }
        ((NotificationManager) getSystemService(NotificationManager.class)).notify(1, new Notification.Builder(this, notificationChannel).setColor(getColor(R.color.black_88)).setSmallIcon(R.drawable.ic_nebula).setContentTitle(string).setContentText(string2).build());
        if (z) {
            return;
        }
        stopSelf();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void observer$lambda$0(AdbPairingService adbPairingService, int i) {
        if (i <= 0) {
            return;
        }
        ((NotificationManager) adbPairingService.getSystemService(NotificationManager.class)).notify(1, adbPairingService.createInputNotification(i));
    }

    private final Notification onInput(String str, int i) {
        zu zuVar = mx.a;
        bw1.o(qc0.a, ou.c, new AnonymousClass1(i, str, null), 2);
        return getWorkingNotification();
    }

    private final Notification onStart() {
        try {
            startForeground(1, getSearchingNotification(), -1);
            startSearch();
            return getSearchingNotification();
        } catch (Throwable unused) {
            stopSelf();
            return getSearchingNotification();
        }
    }

    private final Notification.Action replyNotificationAction(int i) {
        Notification.Action replyNotificationAction = getReplyNotificationAction();
        PendingIntent.getForegroundService(this, 1, Companion.replyIntent(this, i), Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        return replyNotificationAction;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Notification.Action replyNotificationAction_delegate$lambda$8(AdbPairingService adbPairingService) {
        RemoteInput.Builder builder = new RemoteInput.Builder("paring_code");
        builder.setLabel(adbPairingService.getString(R.string.dialog_adb_pairing_paring_code));
        RemoteInput remoteInputBuild = builder.build();
        remoteInputBuild.getClass();
        return new Notification.Action.Builder((Icon) null, adbPairingService.getString(R.string.notification_adb_pairing_input_paring_code), PendingIntent.getForegroundService(adbPairingService, 1, Companion.replyIntent(adbPairingService, -1), Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728)).addRemoteInput(remoteInputBuild).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Notification.Action retryNotificationAction_delegate$lambda$6(AdbPairingService adbPairingService) {
        return new Notification.Action.Builder((Icon) null, adbPairingService.getString(R.string.notification_adb_pairing_retry), PendingIntent.getService(adbPairingService, 3, Companion.startIntent(adbPairingService), Build.VERSION.SDK_INT >= 31 ? 67108864 : 0)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Notification searchingNotification_delegate$lambda$9(AdbPairingService adbPairingService) {
        return new Notification.Builder(adbPairingService, notificationChannel).setColor(adbPairingService.getColor(R.color.black_88)).setSmallIcon(R.drawable.ic_nebula).setContentTitle(adbPairingService.getString(R.string.notification_adb_pairing_searching_for_service_title)).addAction(adbPairingService.getStopNotificationAction()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void startConnectAndActivate(final AdbKey adbKey) {
        AdbMdns adbMdns = new AdbMdns(this, AdbMdns.TLS_CONNECT, new vy0() { // from class: com.nebula.hnx.adb.activation.AdbPairingService$startConnectAndActivate$connectObserver$1
            public void onChanged(int i) {
                if (i <= 0) {
                    return;
                }
                AdbMdns adbMdns2 = this.this$0.connectMdns;
                if (adbMdns2 != null) {
                    adbMdns2.stop();
                }
                this.this$0.connectMdns = null;
                zu zuVar = mx.a;
                bw1.o(qc0.a, ou.c, new AdbPairingService$startConnectAndActivate$connectObserver$1$onChanged$1(i, adbKey, this.this$0, null), 2);
            }

            @Override // defpackage.vy0
            public /* bridge */ /* synthetic */ void onChanged(Object obj) {
                onChanged(((Number) obj).intValue());
            }
        });
        adbMdns.start();
        this.connectMdns = adbMdns;
    }

    private final void startSearch() {
        if (this.started) {
            return;
        }
        this.started = true;
        AdbMdns adbMdns = new AdbMdns(this, AdbMdns.TLS_PAIRING, this.observer);
        adbMdns.start();
        this.adbMdns = adbMdns;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Notification.Action stopNotificationAction_delegate$lambda$5(AdbPairingService adbPairingService) {
        return new Notification.Action.Builder((Icon) null, adbPairingService.getString(R.string.notification_adb_pairing_stop_searching), PendingIntent.getService(adbPairingService, 2, Companion.stopIntent(adbPairingService), Build.VERSION.SDK_INT >= 31 ? 67108864 : 0)).build();
    }

    private final void stopSearch() {
        if (this.started) {
            this.started = false;
            AdbMdns adbMdns = this.adbMdns;
            if (adbMdns != null) {
                adbMdns.stop();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Notification workingNotification_delegate$lambda$10(AdbPairingService adbPairingService) {
        return new Notification.Builder(adbPairingService, notificationChannel).setColor(adbPairingService.getColor(R.color.black_88)).setContentTitle(adbPairingService.getString(R.string.notification_adb_pairing_working_title)).setSmallIcon(R.drawable.ic_nebula).build();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        NotificationManager notificationManager = (NotificationManager) getSystemService(NotificationManager.class);
        NotificationChannel notificationChannel2 = new NotificationChannel(notificationChannel, getString(R.string.notification_channel_adb_pairing), 4);
        notificationChannel2.setSound(null, null);
        notificationChannel2.setShowBadge(false);
        notificationChannel2.setAllowBubbles(false);
        notificationManager.createNotificationChannel(notificationChannel2);
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        stopSearch();
        AdbMdns adbMdns = this.connectMdns;
        if (adbMdns != null) {
            adbMdns.stop();
        }
        this.connectMdns = null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        CharSequence charSequence;
        Notification notificationOnInput = null;
        String action = intent != null ? intent.getAction() : null;
        if (action == null) {
            return 2;
        }
        int iHashCode = action.hashCode();
        if (iHashCode != 3540994) {
            if (iHashCode != 108401386) {
                if (iHashCode != 109757538 || !action.equals(startAction)) {
                    return 2;
                }
                onStart();
            } else {
                if (!action.equals(replyAction)) {
                    return 2;
                }
                Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
                if (resultsFromIntent == null || (charSequence = resultsFromIntent.getCharSequence("paring_code")) == null) {
                    charSequence = "";
                }
                int intExtra = intent.getIntExtra("paring_code", -1);
                notificationOnInput = intExtra != -1 ? onInput(charSequence.toString(), intExtra) : onStart();
            }
        } else {
            if (!action.equals(stopAction)) {
                return 2;
            }
            stopForeground(1);
            stopSelf();
        }
        if (notificationOnInput == null) {
            return 3;
        }
        try {
            startForeground(1, notificationOnInput, -1);
            return 3;
        } catch (Throwable th) {
            if (Build.VERSION.SDK_INT < 31 || !s5.y(th)) {
                return 3;
            }
            ((NotificationManager) getSystemService(NotificationManager.class)).notify(1, notificationOnInput);
            return 3;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    public static final class Companion {

        /* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
        public interface ActivationCallback {
            void onActivationFailed(Throwable th);

            void onActivationSuccess(String str);
        }

        public /* synthetic */ Companion(gu guVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Intent replyIntent(Context context, int i) {
            Intent intentPutExtra = new Intent(context, (Class<?>) AdbPairingService.class).setAction(AdbPairingService.replyAction).putExtra("paring_code", i);
            intentPutExtra.getClass();
            return intentPutExtra;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final Intent stopIntent(Context context) {
            Intent action = new Intent(context, (Class<?>) AdbPairingService.class).setAction(AdbPairingService.stopAction);
            action.getClass();
            return action;
        }

        public final ActivationCallback getActivationCallback() {
            return AdbPairingService.activationCallback;
        }

        public final void setActivationCallback(ActivationCallback activationCallback) {
            AdbPairingService.activationCallback = activationCallback;
        }

        public final Intent startIntent(Context context) {
            context.getClass();
            Intent action = new Intent(context, (Class<?>) AdbPairingService.class).setAction(AdbPairingService.startAction);
            action.getClass();
            return action;
        }

        private Companion() {
        }
    }
}
