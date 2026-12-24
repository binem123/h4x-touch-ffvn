package defpackage;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public interface s82 {
    static {
        m62.a(3, new Object[]{"com.android.vending.billing.PURCHASES_UPDATED", hz1.c, "com.android.vending.billing.LOCAL_BROADCAST_PURCHASES_UPDATED", hz1.d, "com.android.vending.billing.ALTERNATIVE_BILLING", hz1.e});
    }

    static String a(Exception exc) {
        if (exc == null) {
            return null;
        }
        try {
            StringBuilder sb = new StringBuilder();
            sb.append(exc.getClass().getSimpleName());
            sb.append(":");
            String message = exc.getMessage();
            if (message == null) {
                message = "";
            }
            sb.append(message);
            String string = sb.toString();
            int i = z72.a;
            return string.length() <= 40 ? string : string.substring(0, 40);
        } catch (Throwable unused) {
            int i2 = z72.a;
            return null;
        }
    }

    static r32 b(int i, int i2, ci ciVar, String str, hz1 hz1Var) {
        try {
            ue2 ue2VarV = zg2.v();
            int i3 = ciVar.a;
            ue2VarV.b();
            zg2.p((zg2) ue2VarV.b, i3);
            String str2 = ciVar.c;
            ue2VarV.b();
            zg2.q((zg2) ue2VarV.b, str2);
            int i4 = ciVar.b;
            if (i4 != 0) {
                ue2VarV.b();
                zg2.s((zg2) ue2VarV.b, i4);
            }
            if (i != 0) {
                ue2VarV.b();
                zg2.r((zg2) ue2VarV.b, i);
            }
            if (str != null) {
                ue2VarV.b();
                zg2.t((zg2) ue2VarV.b, str);
            }
            q22 q22VarW = r32.w();
            q22VarW.c(ue2VarV);
            q22VarW.b();
            r32.q((r32) q22VarW.b, i2);
            if (!hz1Var.equals(hz1.b)) {
                q22VarW.b();
                r32.r((r32) q22VarW.b, hz1Var);
            }
            return (r32) q22VarW.a();
        } catch (Throwable unused) {
            int i5 = z72.a;
            return null;
        }
    }

    static z62 c(int i, hz1 hz1Var) {
        try {
            f62 f62VarU = z62.u();
            f62VarU.b();
            z62.p((z62) f62VarU.b, i);
            if (!hz1Var.equals(hz1.b)) {
                f62VarU.b();
                z62.q((z62) f62VarU.b, hz1Var);
            }
            return (z62) f62VarU.a();
        } catch (Exception unused) {
            int i2 = z72.a;
            return null;
        }
    }
}
