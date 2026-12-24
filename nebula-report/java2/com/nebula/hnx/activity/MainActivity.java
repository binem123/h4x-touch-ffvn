package com.nebula.hnx.activity;

import android.os.Bundle;
import com.nebula.hnx.adb.server.service.NebulaUserService;
import defpackage.pa;
import defpackage.pq0;
import defpackage.qa;
import defpackage.ra;
import defpackage.rc0;
import defpackage.wf1;
import defpackage.xa;
import defpackage.xm0;
import org.chromium.net.R;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public class MainActivity extends ra {
    public rc0 B;
    public pq0 C;

    public MainActivity() {
        ((xa) this.d.c).e("androidx:appcompat", new pa(this));
        e(new qa(this));
    }

    @Override // defpackage.ra, defpackage.ro, defpackage.qo, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_main);
        this.B = new rc0(11, this);
        pq0 pq0Var = new pq0(this);
        this.C = pq0Var;
        NebulaUserService.addConnectionBinderListener(pq0Var);
        if (NebulaUserService.isConnected()) {
            xm0.d(this);
        }
        if (bundle == null) {
            rc0 rc0Var = this.B;
            ((MainActivity) rc0Var.b).setRequestedOrientation(1);
            rc0Var.o(new wf1(), false, false);
        }
    }

    @Override // defpackage.ra, android.app.Activity
    public final void onDestroy() throws Exception {
        NebulaUserService.removeConnectionBinderListener(this.C);
        super.onDestroy();
    }
}
