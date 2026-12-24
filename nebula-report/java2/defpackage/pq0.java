package defpackage;

import com.nebula.hnx.activity.MainActivity;
import com.nebula.hnx.adb.server.service.NebulaUserService;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class pq0 implements NebulaUserService.ConnectionServiceListener {
    public final /* synthetic */ MainActivity a;

    public pq0(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // com.nebula.hnx.adb.server.service.NebulaUserService.ConnectionServiceListener
    public final void onConnected() {
        xm0.d(this.a);
    }

    @Override // com.nebula.hnx.adb.server.service.NebulaUserService.ConnectionServiceListener
    public final void onDisconnected() {
        ya0 ya0VarC = xm0.c();
        xm0.b(new ya0(1, ya0VarC.b, (String) ya0VarC.c, (String) ya0VarC.d, (String) null));
    }
}
