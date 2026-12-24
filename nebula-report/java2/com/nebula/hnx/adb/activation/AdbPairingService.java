package com.nebula.hnx.adb.activation;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.app.RemoteInput;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.util.Log;
import com.nebula.hnx.adb.activation.AdbPairingService;
import defpackage.bw1;
import defpackage.em0;
import defpackage.eu;
import defpackage.gu;
import defpackage.m90;
import defpackage.mx;
import defpackage.ou;
import defpackage.qc0;
import defpackage.s5;
import defpackage.t5;
import defpackage.vy0;
import defpackage.zu;
import java.net.ConnectException;
import org.chromium.net.R;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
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
    private final vy0 observer = new t5(0, this);
    private final em0 replyNotificationAction$delegate;
    private final em0 retryNotificationAction$delegate;
    private final em0 searchingNotification$delegate;
    private boolean started;
    private final em0 stopNotificationAction$delegate;
    private final em0 workingNotification$delegate;

    public AdbPairingService() {
        final int i = 0;
        this.stopNotificationAction$delegate = eu.B(new m90(this) { // from class: u5
            public final /* synthetic */ AdbPairingService b;

            {
                this.b = this;
            }

            @Override // defpackage.m90
            public final Object invoke() {
                Notification.Action stopNotificationAction_delegate$lambda$5;
                Notification.Action retryNotificationAction_delegate$lambda$6;
                Notification.Action replyNotificationAction_delegate$lambda$8;
                Notification searchingNotification_delegate$lambda$9;
                Notification workingNotification_delegate$lambda$10;
                int i2 = i;
                AdbPairingService adbPairingService = this.b;
                switch (i2) {
                    case 0:
                        stopNotificationAction_delegate$lambda$5 = AdbPairingService.stopNotificationAction_delegate$lambda$5(adbPairingService);
                        return stopNotificationAction_delegate$lambda$5;
                    case 1:
                        retryNotificationAction_delegate$lambda$6 = AdbPairingService.retryNotificationAction_delegate$lambda$6(adbPairingService);
                        return retryNotificationAction_delegate$lambda$6;
                    case 2:
                        replyNotificationAction_delegate$lambda$8 = AdbPairingService.replyNotificationAction_delegate$lambda$8(adbPairingService);
                        return replyNotificationAction_delegate$lambda$8;
                    case 3:
                        searchingNotification_delegate$lambda$9 = AdbPairingService.searchingNotification_delegate$lambda$9(adbPairingService);
                        return searchingNotification_delegate$lambda$9;
                    default:
                        workingNotification_delegate$lambda$10 = AdbPairingService.workingNotification_delegate$lambda$10(adbPairingService);
                        return workingNotification_delegate$lambda$10;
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
                Notification.Action stopNotificationAction_delegate$lambda$5;
                Notification.Action retryNotificationAction_delegate$lambda$6;
                Notification.Action replyNotificationAction_delegate$lambda$8;
                Notification searchingNotification_delegate$lambda$9;
                Notification workingNotification_delegate$lambda$10;
                int i22 = i2;
                AdbPairingService adbPairingService = this.b;
                switch (i22) {
                    case 0:
                        stopNotificationAction_delegate$lambda$5 = AdbPairingService.stopNotificationAction_delegate$lambda$5(adbPairingService);
                        return stopNotificationAction_delegate$lambda$5;
                    case 1:
                        retryNotificationAction_delegate$lambda$6 = AdbPairingService.retryNotificationAction_delegate$lambda$6(adbPairingService);
                        return retryNotificationAction_delegate$lambda$6;
                    case 2:
                        replyNotificationAction_delegate$lambda$8 = AdbPairingService.replyNotificationAction_delegate$lambda$8(adbPairingService);
                        return replyNotificationAction_delegate$lambda$8;
                    case 3:
                        searchingNotification_delegate$lambda$9 = AdbPairingService.searchingNotification_delegate$lambda$9(adbPairingService);
                        return searchingNotification_delegate$lambda$9;
                    default:
                        workingNotification_delegate$lambda$10 = AdbPairingService.workingNotification_delegate$lambda$10(adbPairingService);
                        return workingNotification_delegate$lambda$10;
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
                Notification.Action stopNotificationAction_delegate$lambda$5;
                Notification.Action retryNotificationAction_delegate$lambda$6;
                Notification.Action replyNotificationAction_delegate$lambda$8;
                Notification searchingNotification_delegate$lambda$9;
                Notification workingNotification_delegate$lambda$10;
                int i22 = i3;
                AdbPairingService adbPairingService = this.b;
                switch (i22) {
                    case 0:
                        stopNotificationAction_delegate$lambda$5 = AdbPairingService.stopNotificationAction_delegate$lambda$5(adbPairingService);
                        return stopNotificationAction_delegate$lambda$5;
                    case 1:
                        retryNotificationAction_delegate$lambda$6 = AdbPairingService.retryNotificationAction_delegate$lambda$6(adbPairingService);
                        return retryNotificationAction_delegate$lambda$6;
                    case 2:
                        replyNotificationAction_delegate$lambda$8 = AdbPairingService.replyNotificationAction_delegate$lambda$8(adbPairingService);
                        return replyNotificationAction_delegate$lambda$8;
                    case 3:
                        searchingNotification_delegate$lambda$9 = AdbPairingService.searchingNotification_delegate$lambda$9(adbPairingService);
                        return searchingNotification_delegate$lambda$9;
                    default:
                        workingNotification_delegate$lambda$10 = AdbPairingService.workingNotification_delegate$lambda$10(adbPairingService);
                        return workingNotification_delegate$lambda$10;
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
                Notification.Action stopNotificationAction_delegate$lambda$5;
                Notification.Action retryNotificationAction_delegate$lambda$6;
                Notification.Action replyNotificationAction_delegate$lambda$8;
                Notification searchingNotification_delegate$lambda$9;
                Notification workingNotification_delegate$lambda$10;
                int i22 = i4;
                AdbPairingService adbPairingService = this.b;
                switch (i22) {
                    case 0:
                        stopNotificationAction_delegate$lambda$5 = AdbPairingService.stopNotificationAction_delegate$lambda$5(adbPairingService);
                        return stopNotificationAction_delegate$lambda$5;
                    case 1:
                        retryNotificationAction_delegate$lambda$6 = AdbPairingService.retryNotificationAction_delegate$lambda$6(adbPairingService);
                        return retryNotificationAction_delegate$lambda$6;
                    case 2:
                        replyNotificationAction_delegate$lambda$8 = AdbPairingService.replyNotificationAction_delegate$lambda$8(adbPairingService);
                        return replyNotificationAction_delegate$lambda$8;
                    case 3:
                        searchingNotification_delegate$lambda$9 = AdbPairingService.searchingNotification_delegate$lambda$9(adbPairingService);
                        return searchingNotification_delegate$lambda$9;
                    default:
                        workingNotification_delegate$lambda$10 = AdbPairingService.workingNotification_delegate$lambda$10(adbPairingService);
                        return workingNotification_delegate$lambda$10;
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
                Notification.Action stopNotificationAction_delegate$lambda$5;
                Notification.Action retryNotificationAction_delegate$lambda$6;
                Notification.Action replyNotificationAction_delegate$lambda$8;
                Notification searchingNotification_delegate$lambda$9;
                Notification workingNotification_delegate$lambda$10;
                int i22 = i5;
                AdbPairingService adbPairingService = this.b;
                switch (i22) {
                    case 0:
                        stopNotificationAction_delegate$lambda$5 = AdbPairingService.stopNotificationAction_delegate$lambda$5(adbPairingService);
                        return stopNotificationAction_delegate$lambda$5;
                    case 1:
                        retryNotificationAction_delegate$lambda$6 = AdbPairingService.retryNotificationAction_delegate$lambda$6(adbPairingService);
                        return retryNotificationAction_delegate$lambda$6;
                    case 2:
                        replyNotificationAction_delegate$lambda$8 = AdbPairingService.replyNotificationAction_delegate$lambda$8(adbPairingService);
                        return replyNotificationAction_delegate$lambda$8;
                    case 3:
                        searchingNotification_delegate$lambda$9 = AdbPairingService.searchingNotification_delegate$lambda$9(adbPairingService);
                        return searchingNotification_delegate$lambda$9;
                    default:
                        workingNotification_delegate$lambda$10 = AdbPairingService.workingNotification_delegate$lambda$10(adbPairingService);
                        return workingNotification_delegate$lambda$10;
                }
            }
        });
    }

    private final Notification createInputNotification(int i) {
        Notification build = new Notification.Builder(this, notificationChannel).setColor(getColor(R.color.black_88)).setContentTitle(getString(R.string.notification_adb_pairing_service_found_title)).setSmallIcon(R.drawable.ic_nebula).addAction(replyNotificationAction(i)).build();
        build.getClass();
        return build;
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

    public final void handleResult(boolean z, Throwable th) {
        String str;
        String str2;
        String str3;
        stopForeground(1);
        if (z) {
            str2 = getString(R.string.notification_adb_pairing_succeed_title);
            str2.getClass();
            str3 = getString(R.string.notification_adb_pairing_succeed_text);
            stopSearch();
        } else {
            String string = getString(R.string.notification_adb_pairing_failed_title);
            string.getClass();
            if (th instanceof ConnectException) {
                str = getString(R.string.cannot_connect_port);
            } else if (th instanceof AdbInvalidPairingCodeException) {
                str = getString(R.string.paring_code_is_wrong);
            } else if (th instanceof AdbKeyException) {
                str = getString(R.string.adb_error_key_store);
            } else if (th != null) {
                str = Log.getStackTraceString(th);
            } else {
                str = null;
            }
            Companion.ActivationCallback activationCallback2 = activationCallback;
            if (activationCallback2 != null) {
                activationCallback2.onActivationFailed(th);
            }
            str2 = string;
            str3 = str;
        }
        ((NotificationManager) getSystemService(NotificationManager.class)).notify(1, new Notification.Builder(this, notificationChannel).setColor(getColor(R.color.black_88)).setSmallIcon(R.drawable.ic_nebula).setContentTitle(str2).setContentText(str3).build());
        if (!z) {
            stopSelf();
        }
    }

    public static final void observer$lambda$0(AdbPairingService adbPairingService, int i) {
        if (i <= 0) {
            return;
        }
        ((NotificationManager) adbPairingService.getSystemService(NotificationManager.class)).notify(1, adbPairingService.createInputNotification(i));
    }

    private final Notification onInput(String str, int i) {
        zu zuVar = mx.a;
        bw1.o(qc0.a, ou.c, new AdbPairingService$onInput$1(this, i, str, null), 2);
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
        int i2;
        Notification.Action replyNotificationAction = getReplyNotificationAction();
        Intent replyIntent = Companion.replyIntent(this, i);
        if (Build.VERSION.SDK_INT >= 31) {
            i2 = 167772160;
        } else {
            i2 = 134217728;
        }
        PendingIntent.getForegroundService(this, 1, replyIntent, i2);
        return replyNotificationAction;
    }

    public static final Notification.Action replyNotificationAction_delegate$lambda$8(AdbPairingService adbPairingService) {
        int i;
        RemoteInput.Builder builder = new RemoteInput.Builder("paring_code");
        builder.setLabel(adbPairingService.getString(R.string.dialog_adb_pairing_paring_code));
        RemoteInput build = builder.build();
        build.getClass();
        Intent replyIntent = Companion.replyIntent(adbPairingService, -1);
        if (Build.VERSION.SDK_INT >= 31) {
            i = 167772160;
        } else {
            i = 134217728;
        }
        return new Notification.Action.Builder((Icon) null, adbPairingService.getString(R.string.notification_adb_pairing_input_paring_code), PendingIntent.getForegroundService(adbPairingService, 1, replyIntent, i)).addRemoteInput(build).build();
    }

    public static final Notification.Action retryNotificationAction_delegate$lambda$6(AdbPairingService adbPairingService) {
        int i;
        Intent startIntent = Companion.startIntent(adbPairingService);
        if (Build.VERSION.SDK_INT >= 31) {
            i = 67108864;
        } else {
            i = 0;
        }
        return new Notification.Action.Builder((Icon) null, adbPairingService.getString(R.string.notification_adb_pairing_retry), PendingIntent.getService(adbPairingService, 3, startIntent, i)).build();
    }

    public static final Notification searchingNotification_delegate$lambda$9(AdbPairingService adbPairingService) {
        return new Notification.Builder(adbPairingService, notificationChannel).setColor(adbPairingService.getColor(R.color.black_88)).setSmallIcon(R.drawable.ic_nebula).setContentTitle(adbPairingService.getString(R.string.notification_adb_pairing_searching_for_service_title)).addAction(adbPairingService.getStopNotificationAction()).build();
    }

    public final void startConnectAndActivate(final AdbKey adbKey) {
        AdbMdns adbMdns = new AdbMdns(this, AdbMdns.TLS_CONNECT, new vy0() { // from class: com.nebula.hnx.adb.activation.AdbPairingService$startConnectAndActivate$connectObserver$1
            public void onChanged(int i) {
                AdbMdns adbMdns2;
                if (i > 0) {
                    adbMdns2 = AdbPairingService.this.connectMdns;
                    if (adbMdns2 != null) {
                        adbMdns2.stop();
                    }
                    AdbPairingService.this.connectMdns = null;
                    zu zuVar = mx.a;
                    bw1.o(qc0.a, ou.c, new AdbPairingService$startConnectAndActivate$connectObserver$1$onChanged$1(i, adbKey, AdbPairingService.this, null), 2);
                }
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

    public static final Notification.Action stopNotificationAction_delegate$lambda$5(AdbPairingService adbPairingService) {
        int i;
        Intent stopIntent = Companion.stopIntent(adbPairingService);
        if (Build.VERSION.SDK_INT >= 31) {
            i = 67108864;
        } else {
            i = 0;
        }
        return new Notification.Action.Builder((Icon) null, adbPairingService.getString(R.string.notification_adb_pairing_stop_searching), PendingIntent.getService(adbPairingService, 2, stopIntent, i)).build();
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
        String str;
        CharSequence charSequence;
        Notification notification = null;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (str != null) {
            int hashCode = str.hashCode();
            if (hashCode != 3540994) {
                if (hashCode != 108401386) {
                    if (hashCode == 109757538 && str.equals(startAction)) {
                        onStart();
                    } else {
                        return 2;
                    }
                } else if (str.equals(replyAction)) {
                    Bundle resultsFromIntent = RemoteInput.getResultsFromIntent(intent);
                    if (resultsFromIntent == null || (charSequence = resultsFromIntent.getCharSequence("paring_code")) == null) {
                        charSequence = "";
                    }
                    int intExtra = intent.getIntExtra("paring_code", -1);
                    notification = intExtra != -1 ? onInput(charSequence.toString(), intExtra) : onStart();
                } else {
                    return 2;
                }
            } else if (str.equals(stopAction)) {
                stopForeground(1);
                stopSelf();
            } else {
                return 2;
            }
            if (notification != null) {
                try {
                    startForeground(1, notification, -1);
                    return 3;
                } catch (Throwable th) {
                    if (Build.VERSION.SDK_INT >= 31 && s5.y(th)) {
                        ((NotificationManager) getSystemService(NotificationManager.class)).notify(1, notification);
                        return 3;
                    }
                    return 3;
                }
            }
            return 3;
        }
        return 2;
    }

    /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
    /* loaded from: classes.dex */
    public static final class Companion {

        /* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
        /* loaded from: classes.dex */
        public interface ActivationCallback {
            void onActivationFailed(Throwable th);

            void onActivationSuccess(String str);
        }

        public /* synthetic */ Companion(gu guVar) {
            this();
        }

        public final Intent replyIntent(Context context, int i) {
            Intent putExtra = new Intent(context, (Class<?>) AdbPairingService.class).setAction(AdbPairingService.replyAction).putExtra("paring_code", i);
            putExtra.getClass();
            return putExtra;
        }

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
