package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.os.Build;
import com.nebula.hnx.adb.server.service.NebulaUserService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final /* synthetic */ class ya implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ Context b;

    public /* synthetic */ ya(Context context, int i) {
        this.a = i;
        this.b = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.a;
        Context context = this.b;
        switch (i) {
            case 0:
                if (Build.VERSION.SDK_INT >= 33) {
                    ComponentName componentName = new ComponentName(context, "androidx.appcompat.app.AppLocalesMetadataHolderService");
                    if (context.getPackageManager().getComponentEnabledSetting(componentName) != 1) {
                        if (db.b().b()) {
                            String s = bw1.s(context);
                            Object systemService = context.getSystemService("locale");
                            if (systemService != null) {
                                ab.b(systemService, za.a(s));
                            }
                        }
                        context.getPackageManager().setComponentEnabledSetting(componentName, 1, 1);
                    }
                }
                db.f = true;
                return;
            case 1:
                db.n(context);
                return;
            case 2:
                String deviceSignature = NebulaUserService.getDeviceSignature();
                if (deviceSignature != null && cn0.a.matcher(deviceSignature).matches()) {
                    try {
                        cn0.k(context, deviceSignature);
                        return;
                    } catch (bn0 unused) {
                        cn0.f();
                        return;
                    } catch (Exception e) {
                        e.toString();
                        cn0.i(context, 30000L);
                        cn0.f();
                        return;
                    }
                }
                cn0.i(context, 30000L);
                return;
            case 3:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new ya(context, 4));
                return;
            default:
                ku2.C(context, new pd(1), ku2.d, false);
                return;
        }
    }
}
