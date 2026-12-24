package com.nebula.hnx;

import android.app.Application;
import com.nebula.hnx.adb.activation.core.NebulaPreferences;
import defpackage.ai;
import defpackage.cn0;
import defpackage.ee0;
import defpackage.q71;
import defpackage.xh;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public class NebulaApplication extends Application {
    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        try {
            ee0.a(ee0.a(null, "getRuntime", new Object[0]), "setHiddenApiExemptions", new String[]{""});
        } catch (ReflectiveOperationException unused) {
        }
        NebulaPreferences.initialize(this);
        ai d = ai.d(this);
        d.b();
        cn0.p = new xh(d, 2);
        q71.a(this);
    }
}
