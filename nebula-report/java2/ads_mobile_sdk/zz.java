package ads_mobile_sdk;

import android.app.Activity;
import android.content.Context;
import android.location.Location;
import android.os.Build;
import android.os.WorkSource;
import defpackage.b22;
import defpackage.b5;
import defpackage.bw1;
import defpackage.cw1;
import defpackage.dq;
import defpackage.hs2;
import defpackage.ih0;
import defpackage.ji1;
import defpackage.nd2;
import defpackage.w02;
import defpackage.xu2;
import java.util.concurrent.CancellationException;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class zz extends sv implements defpackage.ya2, nd2 {
    public final Context l;
    public final o93 m;
    public final i24 n;
    public final x40 o;
    public volatile boolean p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zz(iz0 iz0Var, Context context, o93 o93Var, i24 i24Var, defpackage.zq zqVar, w02 w02Var, jd3 jd3Var, i0 i0Var, x40 x40Var) {
        super(w02Var, zqVar, jd3Var, iz0Var, i0Var);
        iz0Var.getClass();
        context.getClass();
        o93Var.getClass();
        i24Var.getClass();
        zqVar.getClass();
        w02Var.getClass();
        jd3Var.getClass();
        i0Var.getClass();
        x40Var.getClass();
        this.l = context;
        this.m = o93Var;
        this.n = i24Var;
        this.o = x40Var;
        this.p = l();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ads_mobile_sdk.sv, defpackage.nh2
    public final Object b(dq dqVar) throws Throwable {
        sz szVar;
        if (dqVar instanceof sz) {
            szVar = (sz) dqVar;
            int i = szVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                szVar.d = i - Integer.MIN_VALUE;
            } else {
                szVar = new sz(this, (defpackage.eq) dqVar);
            }
        } else {
            szVar = new sz(this, (defpackage.eq) dqVar);
        }
        Object objZ = szVar.b;
        int i2 = szVar.d;
        defpackage.ar arVar = defpackage.ar.a;
        if (i2 == 0) {
            ih0.E(objZ);
            szVar.a = this;
            szVar.d = 1;
            objZ = z(szVar);
            if (objZ != arVar) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ih0.E(objZ);
                return objZ;
            }
            cw1.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = szVar.a;
        ih0.E(objZ);
        defpackage.fi2 fi2Var = (defpackage.fi2) objZ;
        if (fi2Var instanceof m21) {
            return fi2Var;
        }
        szVar.a = null;
        szVar.d = 2;
        this.getClass();
        Object objA = sv.a((sv) this, (defpackage.eq) szVar);
        return objA == arVar ? arVar : objA;
    }

    @Override // defpackage.nd2
    public final Object d(long j, ji1 ji1Var) throws Throwable {
        Object objX = x(ji1Var);
        return objX == defpackage.ar.a ? objX : defpackage.mo1.a;
    }

    @Override // defpackage.nh2
    public final d41 f() {
        return d41.t;
    }

    public final boolean l() {
        b22 b22Var = t41.f;
        Context context = this.l;
        return b22.g(context, "android.permission.ACCESS_COARSE_LOCATION") || b22.g(context, "android.permission.ACCESS_FINE_LOCATION");
    }

    @Override // defpackage.ya2
    public final void onActivityResumed(Activity activity) {
        if (this.f.w()) {
            boolean zL = l();
            dq dqVar = null;
            if (!this.p && zL) {
                this.p = true;
                bw1.o(this.d, null, new xz(this, dqVar, 0), 3);
            } else {
                if (!this.p || zL) {
                    return;
                }
                this.p = false;
                bw1.o(this.d, null, new xz(this, dqVar, 1), 3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:43:0x00df  */
    /* JADX WARN: Code duplicated, block: B:47:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:53:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:54:0x0104  */
    /* JADX WARN: Code duplicated, block: B:56:0x010a  */
    /* JADX WARN: Code duplicated, block: B:58:0x0112  */
    /* JADX WARN: Code duplicated, block: B:60:0x011d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0121 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:63:0x0122  */
    /* JADX WARN: Code duplicated, block: B:73:0x00b4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    @Override // defpackage.nh2
    public final Object u(dq dqVar) throws Throwable {
        tz tzVar;
        zz zzVar;
        xu2 xu2Var;
        zz zzVar2;
        defpackage.fi2 fi2Var;
        Location location;
        boolean zIsFromMockProvider;
        zz zzVar3 = this;
        if (dqVar instanceof tz) {
            tzVar = (tz) dqVar;
            int i = tzVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                tzVar.d = i - Integer.MIN_VALUE;
            } else {
                tzVar = new tz(zzVar3, (defpackage.eq) dqVar);
            }
        } else {
            tzVar = new tz(zzVar3, (defpackage.eq) dqVar);
        }
        Object objZ = tzVar.b;
        int i2 = tzVar.d;
        int i3 = 0;
        String str = null;
        defpackage.ar arVar = defpackage.ar.a;
        try {
            if (i2 == 0) {
                ih0.E(objZ);
                tzVar.a = zzVar3;
                tzVar.d = 1;
                objZ = zzVar3.z(tzVar);
                if (objZ != arVar) {
                }
                return arVar;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        cw1.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    zzVar2 = tzVar.a;
                    try {
                        ih0.E(objZ);
                        fi2Var = (defpackage.fi2) objZ;
                        if (!(fi2Var instanceof u21)) {
                            if (fi2Var instanceof m21) {
                                return fi2Var;
                            }
                            cw1.q();
                            return null;
                        }
                        location = (Location) ((u21) fi2Var).b;
                        if (location == null) {
                            return new q21("Location returned from the platform location client is null", 1);
                        }
                        zzVar2.getClass();
                        if (Build.VERSION.SDK_INT >= 31) {
                            zIsFromMockProvider = location.isMock();
                        } else {
                            zIsFromMockProvider = location.isFromMockProvider();
                        }
                        return zIsFromMockProvider ? new q21("Location returned from the platform location client is mocked", 1) : new u21(new qz(location));
                    } catch (Exception e) {
                        e = e;
                        zzVar2.n.a("CoarseLocationSignalSource.getCurrentLocation", e);
                        return new n21(e, i3, str, 6);
                    }
                }
                zzVar3 = tzVar.a;
                ih0.E(objZ);
                zzVar = zzVar3;
                xu2Var = (xu2) objZ;
                if (xu2Var == null) {
                    return new q21("Consent allowlist stopped permitting coarse location collection before the request", 1);
                }
                try {
                    tzVar.a = zzVar;
                    tzVar.d = 3;
                    defpackage.kk kkVar = new defpackage.kk(1, defpackage.lo2.j(tzVar));
                    kkVar.s();
                    xu2Var.b.e(new hs2(uz.a, new vz(kkVar, i3)));
                    xu2Var.h();
                    objZ = kkVar.q();
                    if (objZ != arVar) {
                        zzVar2 = zzVar;
                        fi2Var = (defpackage.fi2) objZ;
                        if (!(fi2Var instanceof u21)) {
                            if (fi2Var instanceof m21) {
                                return fi2Var;
                            }
                            cw1.q();
                            return null;
                        }
                        location = (Location) ((u21) fi2Var).b;
                        if (location == null) {
                            return new q21("Location returned from the platform location client is null", 1);
                        }
                        zzVar2.getClass();
                        if (Build.VERSION.SDK_INT >= 31) {
                            zIsFromMockProvider = location.isMock();
                        } else {
                            zIsFromMockProvider = location.isFromMockProvider();
                        }
                        if (zIsFromMockProvider) {
                        }
                    }
                    return arVar;
                } catch (Exception e2) {
                    e = e2;
                    zzVar2 = zzVar;
                    zzVar2.n.a("CoarseLocationSignalSource.getCurrentLocation", e);
                    return new n21(e, i3, str, 6);
                }
            }
            zzVar3 = tzVar.a;
            ih0.E(objZ);
            defpackage.fi2 fi2Var2 = (defpackage.fi2) objZ;
            if (fi2Var2 instanceof m21) {
                return fi2Var2;
            }
            if (zzVar3.g.i()) {
                return new q21("App is in background", 11);
            }
            b5.X(ci.W0);
            defpackage.is isVar = new defpackage.is(Long.MAX_VALUE, 1, ci.W0, Long.MAX_VALUE, false, 0, new WorkSource(null), null);
            x40 x40Var = zzVar3.o;
            tzVar.a = zzVar3;
            tzVar.d = 2;
            x40Var.getClass();
            objZ = x40.a(x40Var, isVar, tzVar);
            if (objZ != arVar) {
                zzVar = zzVar3;
                xu2Var = (xu2) objZ;
                if (xu2Var == null) {
                    return new q21("Consent allowlist stopped permitting coarse location collection before the request", 1);
                }
                tzVar.a = zzVar;
                tzVar.d = 3;
                defpackage.kk kkVar2 = new defpackage.kk(1, defpackage.lo2.j(tzVar));
                kkVar2.s();
                xu2Var.b.e(new hs2(uz.a, new vz(kkVar2, i3)));
                xu2Var.h();
                objZ = kkVar2.q();
                if (objZ != arVar) {
                    zzVar2 = zzVar;
                    fi2Var = (defpackage.fi2) objZ;
                    if (!(fi2Var instanceof u21)) {
                        if (fi2Var instanceof m21) {
                            return fi2Var;
                        }
                        cw1.q();
                        return null;
                    }
                    location = (Location) ((u21) fi2Var).b;
                    if (location == null) {
                        return new q21("Location returned from the platform location client is null", 1);
                    }
                    zzVar2.getClass();
                    if (Build.VERSION.SDK_INT >= 31) {
                        zIsFromMockProvider = location.isMock();
                    } else {
                        zIsFromMockProvider = location.isFromMockProvider();
                    }
                    if (zIsFromMockProvider) {
                    }
                }
            }
            return arVar;
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // ads_mobile_sdk.sv
    public final Object y(defpackage.eq eqVar) throws Throwable {
        wz wzVar;
        if (eqVar instanceof wz) {
            wzVar = (wz) eqVar;
            int i = wzVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                wzVar.d = i - Integer.MIN_VALUE;
            } else {
                wzVar = new wz(this, eqVar);
            }
        } else {
            wzVar = new wz(this, eqVar);
        }
        Object objZ = wzVar.b;
        int i2 = wzVar.d;
        defpackage.ar arVar = defpackage.ar.a;
        if (i2 == 0) {
            ih0.E(objZ);
            wzVar.a = this;
            wzVar.d = 1;
            objZ = z(wzVar);
            if (objZ != arVar) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                ih0.E(objZ);
                return objZ;
            }
            cw1.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        this = wzVar.a;
        ih0.E(objZ);
        if (objZ instanceof m21) {
            return null;
        }
        wzVar.a = null;
        wzVar.d = 2;
        this.getClass();
        Object objB = sv.b(this, wzVar);
        return objB == arVar ? arVar : objB;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x0084, code lost:
    
        if (defpackage.b22.g(r4.l, "android.permission.ACCESS_BACKGROUND_LOCATION") != false) goto L38;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(defpackage.eq eqVar) throws Throwable {
        rz rzVar;
        if (eqVar instanceof rz) {
            rzVar = (rz) eqVar;
            int i = rzVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                rzVar.d = i - Integer.MIN_VALUE;
            } else {
                rzVar = new rz(this, eqVar);
            }
        } else {
            rzVar = new rz(this, eqVar);
        }
        Object objL = rzVar.b;
        defpackage.ar arVar = defpackage.ar.a;
        int i2 = rzVar.d;
        if (i2 == 0) {
            ih0.E(objL);
            if (!this.f.w()) {
                return new q21("Coarse location collection is disabled by flag", 1);
            }
            x40 x40Var = this.o;
            rzVar.a = this;
            rzVar.d = 1;
            x40Var.getClass();
            objL = x40.l(x40Var, rzVar);
            if (objL == arVar) {
                return arVar;
            }
        } else {
            if (i2 != 1) {
                cw1.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = rzVar.a;
            ih0.E(objL);
        }
        if (!((Boolean) objL).booleanValue()) {
            return new q21("Coarse location collection is not permitted by consent allowlist", 1);
        }
        this.m.a().getClass();
        if (this.g.i()) {
            if (this.l()) {
                b22 b22Var = t41.f;
            }
            return new q21("App is in background without ACCESS_BACKGROUND_LOCATION", 11);
        }
        boolean zL = this.l();
        this.p = zL;
        if (!zL) {
            return new q21("Location permission not granted", 1);
        }
        return new u21(defpackage.mo1.a);
    }

    @Override // defpackage.nd2
    public final Object b(long j, ji1 ji1Var) {
        Object objY;
        return (this.f.w() && l() && (objY = y(ji1Var)) == defpackage.ar.a) ? objY : defpackage.mo1.a;
    }
}
