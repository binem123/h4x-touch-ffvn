package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class sa2 {
    public final Integer a;
    public final Long b;
    public final Boolean c;
    public final Boolean d;
    public final int e;

    public sa2(s92 s92Var) {
        this.a = (Integer) s92Var.b;
        this.b = (Long) s92Var.c;
        this.c = (Boolean) s92Var.d;
        this.d = (Boolean) s92Var.e;
        this.e = s92Var.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sa2) {
            sa2 sa2Var = (sa2) obj;
            if (Objects.equals(this.a, sa2Var.a) && Objects.equals(this.b, sa2Var.b) && Objects.equals(this.c, sa2Var.c) && Objects.equals(this.d, sa2Var.d) && this.e == sa2Var.e) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.e;
        return Objects.hash(this.a, this.b, this.c, this.d, i == 0 ? null : Integer.valueOf(i - 1));
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("BillingLoggerParams{billingApiVersion=");
        sb.append(this.a);
        sb.append(", billingClientTransactionId=");
        sb.append(this.b);
        sb.append(", wasServiceAutoReconnected=");
        sb.append(this.c);
        sb.append(", isAutoServiceReconnectionEnabled=");
        sb.append(this.d);
        sb.append(", autoServiceReconnectionSource=");
        int i = this.e;
        if (i == 0) {
            str = null;
        } else if (i == 1) {
            str = "AUTO_SERVICE_RECONNECTION_SOURCE_UNKNOWN";
        } else if (i == 2) {
            str = "EXPLICIT_OPT_IN";
        } else if (i == 3) {
            str = "EXPLICIT_OPT_OUT";
        } else if (i == 4) {
            str = "SERVER_DEFAULT_ON";
        } else {
            if (i != 5) {
                throw null;
            }
            str = "SERVER_DEFAULT_OFF";
        }
        return i82.t(sb, str, "}");
    }
}
