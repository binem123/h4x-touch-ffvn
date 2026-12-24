package defpackage;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class y21 {
    public static final y21 c = new y21();
    public final ConcurrentHashMap b = new ConcurrentHashMap();
    public final v71 a = new v71(3);

    public final wa1 a(Class cls) {
        h30 h30Var;
        wa1 wa1VarZ;
        qh0.a(cls, "messageType");
        ConcurrentHashMap concurrentHashMap = this.b;
        wa1 wa1Var = (wa1) concurrentHashMap.get(cls);
        if (wa1Var != null) {
            return wa1Var;
        }
        Class cls2 = za1.a;
        if (!cc0.class.isAssignableFrom(cls)) {
            Class cls3 = q9.a;
            Class cls4 = za1.a;
            if (cls4 != null && !cls4.isAssignableFrom(cls)) {
                cw1.h("Message classes must extend GeneratedMessage or GeneratedMessageLite");
                return null;
            }
        }
        b41 b41VarA = ((ar0) this.a.b).a(cls);
        if ((b41VarA.d & 2) == 2) {
            Class cls5 = q9.a;
            if (cc0.class.isAssignableFrom(cls)) {
                wa1VarZ = new iv0(za1.c, i30.a, b41VarA.a);
            } else {
                oo1 oo1Var = za1.b;
                h30 h30Var2 = i30.b;
                if (h30Var2 == null) {
                    cw1.t("Protobuf runtime is not correctly loaded.");
                    return null;
                }
                wa1VarZ = new iv0(oo1Var, h30Var2, b41VarA.a);
            }
        } else {
            Class cls6 = q9.a;
            if (cc0.class.isAssignableFrom(cls)) {
                wa1VarZ = hv0.z(b41VarA, by0.b, qo0.b, za1.c, i82.y(b41VarA.a()) != 1 ? i30.a : null, jr0.b);
            } else {
                ay0 ay0Var = by0.a;
                po0 po0Var = qo0.a;
                oo1 oo1Var2 = za1.b;
                if (i82.y(b41VarA.a()) != 1) {
                    h30 h30Var3 = i30.b;
                    if (h30Var3 == null) {
                        cw1.t("Protobuf runtime is not correctly loaded.");
                        return null;
                    }
                    h30Var = h30Var3;
                } else {
                    h30Var = null;
                }
                wa1VarZ = hv0.z(b41VarA, ay0Var, po0Var, oo1Var2, h30Var, jr0.a);
            }
        }
        wa1 wa1Var2 = (wa1) concurrentHashMap.putIfAbsent(cls, wa1VarZ);
        return wa1Var2 != null ? wa1Var2 : wa1VarZ;
    }
}
