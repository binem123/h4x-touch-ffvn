package defpackage;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class xm0 {
    public static final Object a = new Object();
    public static final Handler b = new Handler(Looper.getMainLooper());
    public static final ArrayList c = new ArrayList();
    public static ya0 d = new ya0(1, 0, (String) null, (String) null, (String) null);
    public static boolean e = false;

    static {
        cn0.j = new w5(6);
    }

    public static void a(c3 c3Var) {
        ya0 ya0Var;
        synchronized (a) {
            try {
                ArrayList arrayList = c;
                if (!arrayList.contains(c3Var)) {
                    arrayList.add(c3Var);
                }
                ya0Var = d;
            } catch (Throwable th) {
                throw th;
            }
        }
        b.post(new d3(24, c3Var, ya0Var));
    }

    public static void b(ya0 ya0Var) {
        ArrayList arrayList;
        synchronized (a) {
            d = ya0Var;
            arrayList = new ArrayList(c);
        }
        b.post(new d3(23, arrayList, ya0Var));
    }

    public static ya0 c() {
        ya0 ya0Var;
        synchronized (a) {
            ya0Var = d;
        }
        return ya0Var;
    }

    public static void d(Context context) {
        synchronized (a) {
            try {
                if (e) {
                    return;
                }
                e = true;
                b(new ya0(2, cn0.m, (String) c().c, (String) c().d, (String) null));
                cn0.a(context.getApplicationContext(), false, new ed0(15));
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
