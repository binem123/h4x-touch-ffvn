package defpackage;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class dw {

    @tc1("battery")
    public final nh a;

    @tc1("browser")
    public final zi b;

    @tc1("android_mem_info")
    public fu0 c;

    @tc1("device_tier")
    public final ew d;

    @tc1("network")
    public final wx0 e;

    @tc1("play_store")
    public final b11 f;

    @tc1("cloc")
    public zm g;

    @tc1("build")
    public String h;

    @tc1("remaining_data_partition_space")
    public Long i;

    public dw(int i) {
        nh nhVar = new nh(0);
        zi ziVar = new zi(0);
        fu0 fu0Var = new fu0(0);
        ew ewVar = new ew(0);
        wx0 wx0Var = new wx0(0);
        b11 b11Var = new b11(0);
        this.a = nhVar;
        this.b = ziVar;
        this.c = fu0Var;
        this.d = ewVar;
        this.e = wx0Var;
        this.f = b11Var;
        this.g = null;
        this.h = null;
        this.i = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dw)) {
            return false;
        }
        dw dwVar = (dw) obj;
        return th0.g(this.a, dwVar.a) && th0.g(this.b, dwVar.b) && th0.g(this.c, dwVar.c) && th0.g(this.d, dwVar.d) && th0.g(this.e, dwVar.e) && th0.g(this.f, dwVar.f) && th0.g(this.g, dwVar.g) && th0.g(this.h, dwVar.h) && th0.g(this.i, dwVar.i);
    }

    public final int hashCode() {
        int iHashCode = (this.f.hashCode() + ((this.e.hashCode() + ((this.d.hashCode() + ((this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31;
        zm zmVar = this.g;
        int iHashCode2 = (iHashCode + (zmVar == null ? 0 : zmVar.hashCode())) * 31;
        String str = this.h;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.i;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "DeviceSignals(batterySignals=" + this.a + ", browserSignals=" + this.b + ", memorySignals=" + this.c + ", deviceTierSignals=" + this.d + ", networkSignals=" + this.e + ", playStoreSignals=" + this.f + ", coarseLocation=" + this.g + ", buildName=" + this.h + ", remainingDataPartitionSpaceKilobytes=" + this.i + ")";
    }

    public dw() {
        this(0);
    }
}
