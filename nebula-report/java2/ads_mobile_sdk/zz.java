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

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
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

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0044, code lost:
    
        if (r7 == r5) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004d A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0039  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    @Override // ads_mobile_sdk.sv, defpackage.nh2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(dq dqVar) {
        sz szVar;
        int i;
        defpackage.fi2 fi2Var;
        if (dqVar instanceof sz) {
            szVar = (sz) dqVar;
            int i2 = szVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                szVar.d = i2 - Integer.MIN_VALUE;
                Object obj = szVar.b;
                i = szVar.d;
                defpackage.ar arVar = defpackage.ar.a;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            ih0.E(obj);
                            return obj;
                        }
                        cw1.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = szVar.a;
                    ih0.E(obj);
                } else {
                    ih0.E(obj);
                    szVar.a = this;
                    szVar.d = 1;
                    obj = z(szVar);
                }
                fi2Var = (defpackage.fi2) obj;
                if (!(fi2Var instanceof m21)) {
                    return fi2Var;
                }
                szVar.a = null;
                szVar.d = 2;
                this.getClass();
                Object a = sv.a((sv) this, (defpackage.eq) szVar);
                if (a == arVar) {
                    return arVar;
                }
                return a;
            }
        }
        szVar = new sz(this, (defpackage.eq) dqVar);
        Object obj2 = szVar.b;
        i = szVar.d;
        defpackage.ar arVar2 = defpackage.ar.a;
        if (i == 0) {
        }
        fi2Var = (defpackage.fi2) obj2;
        if (!(fi2Var instanceof m21)) {
        }
    }

    @Override // defpackage.nd2
    public final Object d(long j, ji1 ji1Var) {
        Object x = x(ji1Var);
        if (x == defpackage.ar.a) {
            return x;
        }
        return defpackage.mo1.a;
    }

    @Override // defpackage.nh2
    public final d41 f() {
        return d41.t;
    }

    public final boolean l() {
        b22 b22Var = t41.f;
        Context context = this.l;
        if (!b22.g(context, "android.permission.ACCESS_COARSE_LOCATION") && !b22.g(context, "android.permission.ACCESS_FINE_LOCATION")) {
            return false;
        }
        return true;
    }

    @Override // defpackage.ya2
    public final void onActivityResumed(Activity activity) {
        if (this.f.w()) {
            boolean l = l();
            dq dqVar = null;
            if (!this.p && l) {
                this.p = true;
                bw1.o(this.d, null, new xz(this, dqVar, 0), 3);
            } else if (this.p && !l) {
                this.p = false;
                bw1.o(this.d, null, new xz(this, dqVar, 1), 3);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:66:0x00a5, code lost:
    
        if (r1 == r9) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0059, code lost:
    
        if (r1 == r9) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0063 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    @Override // defpackage.nh2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(dq dqVar) {
        tz tzVar;
        int i;
        defpackage.fi2 fi2Var;
        zz zzVar;
        defpackage.fi2 fi2Var2;
        boolean isFromMockProvider;
        zz zzVar2 = this;
        try {
            if (dqVar instanceof tz) {
                tzVar = (tz) dqVar;
                int i2 = tzVar.d;
                if ((i2 & Integer.MIN_VALUE) != 0) {
                    tzVar.d = i2 - Integer.MIN_VALUE;
                    Object obj = tzVar.b;
                    i = tzVar.d;
                    int i3 = 0;
                    String str = null;
                    defpackage.ar arVar = defpackage.ar.a;
                    if (i == 0) {
                        if (i != 1) {
                            if (i != 2) {
                                if (i == 3) {
                                    zzVar = tzVar.a;
                                    try {
                                        ih0.E(obj);
                                        fi2Var2 = (defpackage.fi2) obj;
                                        if (!(fi2Var2 instanceof u21)) {
                                            Location location = (Location) ((u21) fi2Var2).b;
                                            if (location == null) {
                                                return new q21("Location returned from the platform location client is null", 1);
                                            }
                                            zzVar.getClass();
                                            if (Build.VERSION.SDK_INT >= 31) {
                                                isFromMockProvider = location.isMock();
                                            } else {
                                                isFromMockProvider = location.isFromMockProvider();
                                            }
                                            if (isFromMockProvider) {
                                                return new q21("Location returned from the platform location client is mocked", 1);
                                            }
                                            return new u21(new qz(location));
                                        }
                                        if (fi2Var2 instanceof m21) {
                                            return fi2Var2;
                                        }
                                        cw1.q();
                                        return null;
                                    } catch (Exception e) {
                                        e = e;
                                        zzVar.n.a("CoarseLocationSignalSource.getCurrentLocation", e);
                                        return new n21(e, i3, str, 6);
                                    }
                                }
                                cw1.t("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            zzVar2 = tzVar.a;
                            ih0.E(obj);
                            zz zzVar3 = zzVar2;
                            xu2 xu2Var = (xu2) obj;
                            if (xu2Var == null) {
                                return new q21("Consent allowlist stopped permitting coarse location collection before the request", 1);
                            }
                            try {
                                tzVar.a = zzVar3;
                                tzVar.d = 3;
                                defpackage.kk kkVar = new defpackage.kk(1, defpackage.lo2.j(tzVar));
                                kkVar.s();
                                xu2Var.b.e(new hs2(uz.a, new vz(kkVar, i3)));
                                xu2Var.h();
                                obj = kkVar.q();
                                if (obj != arVar) {
                                    zzVar = zzVar3;
                                    fi2Var2 = (defpackage.fi2) obj;
                                    if (!(fi2Var2 instanceof u21)) {
                                    }
                                }
                                return arVar;
                            } catch (Exception e2) {
                                e = e2;
                                zzVar = zzVar3;
                                zzVar.n.a("CoarseLocationSignalSource.getCurrentLocation", e);
                                return new n21(e, i3, str, 6);
                            }
                        }
                        zzVar2 = tzVar.a;
                        ih0.E(obj);
                    } else {
                        ih0.E(obj);
                        tzVar.a = zzVar2;
                        tzVar.d = 1;
                        obj = zzVar2.z(tzVar);
                    }
                    fi2Var = (defpackage.fi2) obj;
                    if (!(fi2Var instanceof m21)) {
                        return fi2Var;
                    }
                    if (zzVar2.g.i()) {
                        return new q21("App is in background", 11);
                    }
                    b5.X(ci.W0);
                    defpackage.is isVar = new defpackage.is(Long.MAX_VALUE, 1, ci.W0, Long.MAX_VALUE, false, 0, new WorkSource(null), null);
                    x40 x40Var = zzVar2.o;
                    tzVar.a = zzVar2;
                    tzVar.d = 2;
                    x40Var.getClass();
                    obj = x40.a(x40Var, isVar, tzVar);
                }
            }
            if (i == 0) {
            }
            fi2Var = (defpackage.fi2) obj;
            if (!(fi2Var instanceof m21)) {
            }
        } catch (CancellationException e3) {
            throw e3;
        }
        tzVar = new tz(zzVar2, (defpackage.eq) dqVar);
        Object obj2 = tzVar.b;
        i = tzVar.d;
        int i32 = 0;
        String str2 = null;
        defpackage.ar arVar2 = defpackage.ar.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0042, code lost:
    
        if (r7 == r5) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0049 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    @Override // ads_mobile_sdk.sv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object y(defpackage.eq eqVar) {
        wz wzVar;
        Object obj;
        int i;
        if (eqVar instanceof wz) {
            wzVar = (wz) eqVar;
            int i2 = wzVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                wzVar.d = i2 - Integer.MIN_VALUE;
                obj = wzVar.b;
                i = wzVar.d;
                defpackage.ar arVar = defpackage.ar.a;
                if (i == 0) {
                    if (i != 1) {
                        if (i == 2) {
                            ih0.E(obj);
                            return obj;
                        }
                        cw1.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    this = wzVar.a;
                    ih0.E(obj);
                } else {
                    ih0.E(obj);
                    wzVar.a = this;
                    wzVar.d = 1;
                    obj = z(wzVar);
                }
                if (!(obj instanceof m21)) {
                    return null;
                }
                wzVar.a = null;
                wzVar.d = 2;
                this.getClass();
                Object b = sv.b(this, wzVar);
                if (b == arVar) {
                    return arVar;
                }
                return b;
            }
        }
        wzVar = new wz(this, eqVar);
        obj = wzVar.b;
        i = wzVar.d;
        defpackage.ar arVar2 = defpackage.ar.a;
        if (i == 0) {
        }
        if (!(obj instanceof m21)) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0084, code lost:
    
        if (defpackage.b22.g(r4.l, "android.permission.ACCESS_BACKGROUND_LOCATION") != false) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:12:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object z(defpackage.eq eqVar) {
        rz rzVar;
        Object obj;
        int i;
        if (eqVar instanceof rz) {
            rzVar = (rz) eqVar;
            int i2 = rzVar.d;
            if ((i2 & Integer.MIN_VALUE) != 0) {
                rzVar.d = i2 - Integer.MIN_VALUE;
                obj = rzVar.b;
                defpackage.ar arVar = defpackage.ar.a;
                i = rzVar.d;
                if (i == 0) {
                    if (i == 1) {
                        this = rzVar.a;
                        ih0.E(obj);
                    } else {
                        cw1.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                } else {
                    ih0.E(obj);
                    if (!this.f.w()) {
                        return new q21("Coarse location collection is disabled by flag", 1);
                    }
                    x40 x40Var = this.o;
                    rzVar.a = this;
                    rzVar.d = 1;
                    x40Var.getClass();
                    obj = x40.l(x40Var, rzVar);
                    if (obj == arVar) {
                        return arVar;
                    }
                }
                if (((Boolean) obj).booleanValue()) {
                    return new q21("Coarse location collection is not permitted by consent allowlist", 1);
                }
                this.m.a().getClass();
                if (this.g.i()) {
                    if (this.l()) {
                        b22 b22Var = t41.f;
                    }
                    return new q21("App is in background without ACCESS_BACKGROUND_LOCATION", 11);
                }
                boolean l = this.l();
                this.p = l;
                if (!l) {
                    return new q21("Location permission not granted", 1);
                }
                return new u21(defpackage.mo1.a);
            }
        }
        rzVar = new rz(this, eqVar);
        obj = rzVar.b;
        defpackage.ar arVar2 = defpackage.ar.a;
        i = rzVar.d;
        if (i == 0) {
        }
        if (((Boolean) obj).booleanValue()) {
        }
    }

    @Override // defpackage.nd2
    public final Object b(long j, ji1 ji1Var) {
        Object y;
        return (this.f.w() && l() && (y = y(ji1Var)) == defpackage.ar.a) ? y : defpackage.mo1.a;
    }
}
