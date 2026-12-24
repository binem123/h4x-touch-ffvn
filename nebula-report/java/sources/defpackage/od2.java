package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class od2 {
    public final String a;
    public final String b;
    public final long c;

    public od2(lc2 lc2Var) {
        this.a = (String) lc2Var.b;
        this.b = (String) lc2Var.c;
        this.c = lc2Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof od2)) {
            return false;
        }
        od2 od2Var = (od2) obj;
        return this.c == od2Var.c && Objects.equals(this.a, od2Var.a) && Objects.equals(this.b, od2Var.b);
    }

    public final int hashCode() {
        return Objects.hash(this.a, this.b, Long.valueOf(this.c), null);
    }

    public final String toString() {
        return "BillingRequestContext{libraryVersion='" + this.a + "', libraryWrapperVersion='" + this.b + "', billingClientSessionId=" + this.c + ", accountName=null}";
    }
}
