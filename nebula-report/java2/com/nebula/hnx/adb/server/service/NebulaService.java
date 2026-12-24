package com.nebula.hnx.adb.server.service;

import android.app.ContentProviderHolder;
import android.content.IContentProvider;
import android.content.pm.ApplicationInfo;
import android.content.pm.UserInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Looper;
import com.nebula.hnx.INebulaBinder;
import com.nebula.hnx.adb.activation.core.IContentProviderUtils;
import com.nebula.hnx.adb.server.binder.BinderContainer;
import com.nebula.hnx.adb.server.binder.BinderSender;
import com.nebula.hnx.adb.server.binder.NebulaBinder;
import com.nebula.hnx.adb.server.provider.NebulaProvider;
import com.nebula.hnx.runtime.NebulaIntNative;
import defpackage.ae;
import defpackage.aj1;
import defpackage.s42;
import defpackage.th0;
import defpackage.vd;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public class NebulaService {
    public static final String EXTRA_BINDER = "com.nebula.hnx.extra.BINDER";
    private static INebulaBinder binder;

    public static void main(String[] strArr) throws Exception {
        int i = NebulaIntNative.a;
        String str = System.getenv("CLASSPATH");
        if (str == null || str.isEmpty()) {
            str = System.getProperty("java.class.path");
        }
        if (str != null && !str.isEmpty()) {
            int indexOf = str.indexOf(58);
            if (indexOf >= 0) {
                str = str.substring(0, indexOf);
            }
        } else {
            str = null;
        }
        if (!NebulaIntNative.a(str)) {
            Runtime.getRuntime().halt(11);
            return;
        }
        if (Looper.getMainLooper() == null) {
            Looper.prepareMainLooper();
        }
        NebulaBinder nebulaBinder = new NebulaBinder();
        binder = nebulaBinder;
        BinderSender.register(nebulaBinder);
        sendBinderToManager();
        Looper.loop();
    }

    public static void sendBinderToManager() {
        sendBinderToManger(binder);
    }

    private static void sendBinderToManger(INebulaBinder iNebulaBinder) {
        ae aeVar = new ae();
        try {
            Iterator it = th0.k.a().getUsers(true, true, true).iterator();
            while (it.hasNext()) {
                aeVar.add(Integer.valueOf(((UserInfo) it.next()).id));
            }
        } catch (Throwable unused) {
            aeVar.add(0);
        }
        vd vdVar = new vd(aeVar);
        while (vdVar.hasNext()) {
            sendBinderToManger(iNebulaBinder, ((Integer) vdVar.next()).intValue());
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:(2:8|9)|(4:(3:10|(3:12|13|14)(1:62)|15)|25|26|28)|16|17|18|(1:20)|22|(1:(1:32))(3:33|34|(1:(3:37|38|39))(1:42))) */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007b A[Catch: all -> 0x00c3, TRY_LEAVE, TryCatch #1 {all -> 0x00c3, blocks: (B:18:0x006d, B:20:0x007b), top: B:17:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0089 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void sendBinderToUserApp(INebulaBinder iNebulaBinder, String str, int i, boolean z) {
        ApplicationInfo applicationInfo;
        String str2;
        int i2;
        String str3;
        ContentProviderHolder contentProviderExternal;
        IContentProvider iContentProvider;
        aj1 aj1Var;
        try {
            aj1 aj1Var2 = th0.l;
            int i3 = Build.VERSION.SDK_INT;
            if (i3 >= 33) {
                applicationInfo = aj1Var2.a().getApplicationInfo(str, 0L, i);
            } else {
                applicationInfo = aj1Var2.a().getApplicationInfo(str, 0, i);
            }
            if (applicationInfo != null && NebulaIntNative.a(applicationInfo.sourceDir)) {
                try {
                    aj1Var = th0.n;
                } catch (Throwable unused) {
                    str2 = str;
                    i2 = i;
                }
                try {
                    try {
                        if (i3 >= 31) {
                            str2 = str;
                            i2 = i;
                            aj1Var.a().addPowerSaveTempWhitelistApp(str2, 30000L, i2, 316, "shell");
                        } else {
                            str2 = str;
                            i2 = i;
                            aj1Var.a().addPowerSaveTempWhitelistApp(str2, 30000L, i2, "shell");
                        }
                        Locale locale = Locale.ENGLISH;
                    } catch (Throwable unused2) {
                        Locale locale2 = Locale.ENGLISH;
                        str3 = str2 + ".nebula";
                        IContentProvider iContentProvider2 = null;
                        aj1 aj1Var3 = th0.j;
                        contentProviderExternal = aj1Var3.a().getContentProviderExternal(str3, i2, (IBinder) null, str3);
                        if (contentProviderExternal != null) {
                        }
                        iContentProvider = iContentProvider2;
                        if (iContentProvider != null) {
                        }
                        s42.C(str3);
                    }
                    s42.C(str3);
                } catch (Throwable unused3) {
                    Locale locale3 = Locale.ENGLISH;
                    return;
                }
                str3 = str2 + ".nebula";
                IContentProvider iContentProvider22 = null;
                aj1 aj1Var32 = th0.j;
                contentProviderExternal = aj1Var32.a().getContentProviderExternal(str3, i2, (IBinder) null, str3);
                if (contentProviderExternal != null) {
                    iContentProvider22 = contentProviderExternal.provider;
                }
                iContentProvider = iContentProvider22;
                if (iContentProvider != null) {
                    if (iContentProvider == null) {
                    }
                } else {
                    try {
                        if (!iContentProvider.asBinder().pingBinder()) {
                            if (z) {
                                try {
                                    aj1Var32.a().forceStopPackage(str2, i2);
                                } catch (Exception unused4) {
                                }
                                Locale locale4 = Locale.ENGLISH;
                                Thread.sleep(1000L);
                                sendBinderToUserApp(iNebulaBinder, str2, i2, false);
                            }
                        } else {
                            Bundle bundle = new Bundle();
                            bundle.putParcelable("com.nebula.hnx.extra.BINDER", new BinderContainer(iNebulaBinder));
                            IContentProviderUtils.callCompat(iContentProvider, null, str3, NebulaProvider.METHOD_SEND_BINDER, null, bundle);
                        }
                    } catch (Throwable unused5) {
                        iContentProvider22 = iContentProvider;
                        try {
                            Locale locale5 = Locale.ENGLISH;
                            if (iContentProvider22 == null) {
                                return;
                            }
                            s42.C(str3);
                        } finally {
                        }
                    }
                }
            } else {
                Locale locale6 = Locale.ENGLISH;
            }
        } catch (Throwable unused6) {
        }
    }

    public static void sendBinderToManger(INebulaBinder iNebulaBinder, int i) {
        sendBinderToUserApp(iNebulaBinder, "com.nebula.hnx", i);
    }

    public static void sendBinderToUserApp(INebulaBinder iNebulaBinder, String str, int i) {
        sendBinderToUserApp(iNebulaBinder, str, i, true);
    }
}
