package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.SystemClock;
import android.widget.SeekBar;
import java.util.ArrayList;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class ir implements Runnable {
    public final /* synthetic */ int a;
    public final /* synthetic */ int b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ir(Object obj, Object obj2, int i, Object obj3, int i2) {
        this.a = i2;
        this.c = obj;
        this.d = obj2;
        this.b = i;
        this.e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = 1;
        switch (this.a) {
            case 0:
                pr prVar = (pr) this.c;
                String str = (String) this.d;
                int i2 = this.b;
                ya0 ya0Var = (ya0) this.e;
                Exception exc = null;
                while (i <= 3) {
                    prVar.getClass();
                    ArrayList arrayList = new ArrayList();
                    try {
                        int iJ = prVar.j(str, i2, arrayList);
                        if (iJ < 0) {
                            prVar.c.post(new gr(ya0Var));
                            return;
                        }
                        synchronized (prVar.l) {
                            prVar.l.clear();
                            prVar.l.addAll(arrayList);
                            break;
                        }
                        prVar.c.post(new f4(iJ, 3, ya0Var));
                        return;
                    } catch (Exception e) {
                        e.toString();
                        prVar.h(arrayList);
                        if (!pr.e(e) || i == 3) {
                            exc = e;
                        } else {
                            int i3 = i + 1;
                            prVar.c.post(new w5(ya0Var, i3));
                            SystemClock.sleep(((long) i) * 1000);
                            i = i3;
                            exc = e;
                        }
                    }
                }
                prVar.c.post(new gr(ya0Var, exc));
                return;
            case 1:
                sj1 sj1Var = (sj1) this.c;
                SeekBar seekBar = (SeekBar) this.d;
                int i4 = this.b;
                Runnable[] runnableArr = (Runnable[]) this.e;
                seekBar.setProgress(Math.max(0, Math.min(seekBar.getMax(), seekBar.getProgress() + i4)));
                sj1Var.a.postDelayed(runnableArr[0], 80L);
                return;
            default:
                final jp1 jp1Var = (jp1) this.c;
                final pf pfVar = (pf) this.d;
                final int i5 = this.b;
                Runnable runnable = (Runnable) this.e;
                x91 x91Var = (x91) jp1Var.d;
                try {
                    try {
                        x91 x91Var2 = (x91) jp1Var.c;
                        Objects.requireNonNull(x91Var2);
                        x91Var.f(new fp1(x91Var2, i));
                        NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) jp1Var.a).getSystemService("connectivity")).getActiveNetworkInfo();
                        if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                            x91Var.f(new mi1() { // from class: gp1
                                @Override // defpackage.mi1
                                public final Object b() {
                                    ((id) jp1Var.f).J(pfVar, i5 + 1, false);
                                    return null;
                                }
                            });
                        } else {
                            jp1Var.l(pfVar, i5);
                        }
                        break;
                    } catch (li1 unused) {
                        ((id) jp1Var.f).J(pfVar, i5 + 1, false);
                        break;
                    }
                    return;
                } finally {
                    runnable.run();
                }
        }
    }
}
