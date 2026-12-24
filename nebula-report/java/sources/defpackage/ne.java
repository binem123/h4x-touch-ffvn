package defpackage;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class ne implements qy0 {
    public static final ne a = new ne();
    public static final t30 b = t30.a("requestTimeMs");
    public static final t30 c = t30.a("requestUptimeMs");
    public static final t30 d = t30.a("clientInfo");
    public static final t30 e = t30.a("logSource");
    public static final t30 f = t30.a("logSourceName");
    public static final t30 g = t30.a("logEvent");
    public static final t30 h = t30.a("qosTier");

    @Override // defpackage.t10
    public final void a(Object obj, Object obj2) {
        dq0 dq0Var = (dq0) obj;
        ry0 ry0Var = (ry0) obj2;
        ry0Var.d(b, ((jf) dq0Var).a);
        jf jfVar = (jf) dq0Var;
        ry0Var.d(c, jfVar.b);
        ry0Var.a(d, jfVar.c);
        ry0Var.a(e, jfVar.d);
        ry0Var.a(f, jfVar.e);
        ry0Var.a(g, jfVar.f);
        ry0Var.a(h, h31.a);
    }
}
