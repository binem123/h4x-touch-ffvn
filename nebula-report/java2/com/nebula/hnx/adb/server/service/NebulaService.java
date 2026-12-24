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

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class NebulaService {
    public static final String EXTRA_BINDER = "com.nebula.hnx.extra.BINDER";
    private static INebulaBinder binder;

    public static void main(String[] strArr) throws Exception {
        int i = NebulaIntNative.a;
        String property = System.getenv("CLASSPATH");
        if (property == null || property.isEmpty()) {
            property = System.getProperty("java.class.path");
        }
        if (property == null || property.isEmpty()) {
            property = null;
        } else {
            int iIndexOf = property.indexOf(58);
            if (iIndexOf >= 0) {
                property = property.substring(0, iIndexOf);
            }
        }
        if (!NebulaIntNative.a(property)) {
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

    public static void sendBinderToUserApp(INebulaBinder iNebulaBinder, String str, int i, boolean z) {
        String str2;
        int i2;
        try {
            aj1 aj1Var = th0.l;
            int i3 = Build.VERSION.SDK_INT;
            ApplicationInfo applicationInfo = i3 >= 33 ? aj1Var.a().getApplicationInfo(str, 0L, i) : aj1Var.a().getApplicationInfo(str, 0, i);
            if (applicationInfo == null || !NebulaIntNative.a(applicationInfo.sourceDir)) {
                Locale locale = Locale.ENGLISH;
                return;
            }
            try {
                aj1 aj1Var2 = th0.n;
                try {
                    if (i3 >= 31) {
                        str2 = str;
                        i2 = i;
                        aj1Var2.a().addPowerSaveTempWhitelistApp(str2, 30000L, i2, 316, "shell");
                    } else {
                        str2 = str;
                        i2 = i;
                        aj1Var2.a().addPowerSaveTempWhitelistApp(str2, 30000L, i2, "shell");
                    }
                    Locale locale2 = Locale.ENGLISH;
                } catch (Throwable unused) {
                    Locale locale3 = Locale.ENGLISH;
                }
            } catch (Throwable unused2) {
                str2 = str;
                i2 = i;
            }
            String str3 = str2 + ".nebula";
            IContentProvider iContentProvider = null;
            try {
                aj1 aj1Var3 = th0.j;
                ContentProviderHolder contentProviderExternal = aj1Var3.a().getContentProviderExternal(str3, i2, (IBinder) null, str3);
                IContentProvider iContentProvider2 = contentProviderExternal != null ? contentProviderExternal.provider : null;
                if (iContentProvider2 != null) {
                    try {
                        if (iContentProvider2.asBinder().pingBinder()) {
                            Bundle bundle = new Bundle();
                            bundle.putParcelable("com.nebula.hnx.extra.BINDER", new BinderContainer(iNebulaBinder));
                            IContentProviderUtils.callCompat(iContentProvider2, null, str3, NebulaProvider.METHOD_SEND_BINDER, null, bundle);
                        } else if (z) {
                            try {
                                aj1Var3.a().forceStopPackage(str2, i2);
                            } catch (Exception unused3) {
                            }
                            Locale locale4 = Locale.ENGLISH;
                            Thread.sleep(1000L);
                            sendBinderToUserApp(iNebulaBinder, str2, i2, false);
                        }
                    } catch (Throwable unused4) {
                        iContentProvider = iContentProvider2;
                        try {
                            Locale locale5 = Locale.ENGLISH;
                        } finally {
                            if (iContentProvider != null) {
                                try {
                                    s42.C(str3);
                                } catch (Throwable unused5) {
                                    Locale locale6 = Locale.ENGLISH;
                                }
                            }
                        }
                    }
                } else if (iContentProvider2 == null) {
                }
            } catch (Throwable unused6) {
            }
        } catch (Throwable unused7) {
        }
    }

    public static void sendBinderToManger(INebulaBinder iNebulaBinder, int i) {
        sendBinderToUserApp(iNebulaBinder, "com.nebula.hnx", i);
    }

    public static void sendBinderToUserApp(INebulaBinder iNebulaBinder, String str, int i) {
        sendBinderToUserApp(iNebulaBinder, str, i, true);
    }
}
