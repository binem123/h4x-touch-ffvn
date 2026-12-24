package ads_mobile_sdk;

import ads_mobile_sdk.cm0;
import ads_mobile_sdk.em0;
import ads_mobile_sdk.f34;
import ads_mobile_sdk.q;
import ads_mobile_sdk.qm0;
import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Toast;
import defpackage.b5;
import defpackage.bb2;
import defpackage.bw1;
import defpackage.cb2;
import defpackage.cw1;
import defpackage.de2;
import defpackage.dq;
import defpackage.hw;
import defpackage.i51;
import defpackage.ih0;
import defpackage.kn;
import defpackage.md0;
import defpackage.p10;
import defpackage.pq;
import defpackage.qy;
import defpackage.s32;
import defpackage.sy;
import defpackage.th0;
import defpackage.tk1;
import defpackage.wj0;
import defpackage.wl;
import java.io.Closeable;
import java.net.URL;
import java.util.ArrayList;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class qm0 {
    public static final Uri q = Uri.parse("https://support.google.com/dfp_premium/answer/7160685#push");
    public final pq a;
    public final defpackage.zq b;
    public final jd3 c;
    public final i24 d;
    public final i0 e;
    public final iz0 f;
    public final t41 g;
    public final lo h;
    public final s32 i;
    public final bi1 j;
    public final AtomicBoolean k;
    public String l;
    public String m;
    public wj0 n;
    public s24 o;
    public String p;

    public qm0(pq pqVar, defpackage.zq zqVar, jd3 jd3Var, i24 i24Var, i0 i0Var, iz0 iz0Var, t41 t41Var, lo loVar, s32 s32Var, bi1 bi1Var, String str) {
        pqVar.getClass();
        zqVar.getClass();
        jd3Var.getClass();
        i24Var.getClass();
        i0Var.getClass();
        iz0Var.getClass();
        t41Var.getClass();
        loVar.getClass();
        s32Var.getClass();
        bi1Var.getClass();
        str.getClass();
        this.a = pqVar;
        this.b = zqVar;
        this.c = jd3Var;
        this.d = i24Var;
        this.e = i0Var;
        this.f = iz0Var;
        this.g = t41Var;
        this.h = loVar;
        this.i = s32Var;
        this.j = bi1Var;
        this.k = new AtomicBoolean(false);
        this.o = defpackage.ti2.d();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01f8 A[Catch: all -> 0x00fc, TRY_ENTER, TRY_LEAVE, TryCatch #15 {all -> 0x00fc, blocks: (B:58:0x00f6, B:75:0x0158, B:78:0x0171, B:80:0x0175, B:100:0x01f8), top: B:227:0x00f6 }] */
    /* JADX WARN: Code duplicated, block: B:103:0x020b  */
    /* JADX WARN: Code duplicated, block: B:110:0x021a A[Catch: all -> 0x0226, TryCatch #3 {all -> 0x0226, blocks: (B:108:0x0213, B:110:0x021a, B:112:0x021e, B:114:0x0222, B:117:0x0229, B:119:0x022d, B:121:0x0231, B:123:0x0235, B:124:0x0236, B:125:0x023b, B:126:0x023c, B:127:0x0243, B:128:0x0244, B:129:0x024b, B:130:0x024c), top: B:210:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x021e A[Catch: all -> 0x0226, TryCatch #3 {all -> 0x0226, blocks: (B:108:0x0213, B:110:0x021a, B:112:0x021e, B:114:0x0222, B:117:0x0229, B:119:0x022d, B:121:0x0231, B:123:0x0235, B:124:0x0236, B:125:0x023b, B:126:0x023c, B:127:0x0243, B:128:0x0244, B:129:0x024b, B:130:0x024c), top: B:210:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x022d A[Catch: all -> 0x0226, TryCatch #3 {all -> 0x0226, blocks: (B:108:0x0213, B:110:0x021a, B:112:0x021e, B:114:0x0222, B:117:0x0229, B:119:0x022d, B:121:0x0231, B:123:0x0235, B:124:0x0236, B:125:0x023b, B:126:0x023c, B:127:0x0243, B:128:0x0244, B:129:0x024b, B:130:0x024c), top: B:210:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:121:0x0231 A[Catch: all -> 0x0226, TryCatch #3 {all -> 0x0226, blocks: (B:108:0x0213, B:110:0x021a, B:112:0x021e, B:114:0x0222, B:117:0x0229, B:119:0x022d, B:121:0x0231, B:123:0x0235, B:124:0x0236, B:125:0x023b, B:126:0x023c, B:127:0x0243, B:128:0x0244, B:129:0x024b, B:130:0x024c), top: B:210:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x0235 A[Catch: all -> 0x0226, TryCatch #3 {all -> 0x0226, blocks: (B:108:0x0213, B:110:0x021a, B:112:0x021e, B:114:0x0222, B:117:0x0229, B:119:0x022d, B:121:0x0231, B:123:0x0235, B:124:0x0236, B:125:0x023b, B:126:0x023c, B:127:0x0243, B:128:0x0244, B:129:0x024b, B:130:0x024c), top: B:210:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x0236 A[Catch: all -> 0x0226, TryCatch #3 {all -> 0x0226, blocks: (B:108:0x0213, B:110:0x021a, B:112:0x021e, B:114:0x0222, B:117:0x0229, B:119:0x022d, B:121:0x0231, B:123:0x0235, B:124:0x0236, B:125:0x023b, B:126:0x023c, B:127:0x0243, B:128:0x0244, B:129:0x024b, B:130:0x024c), top: B:210:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x023c A[Catch: all -> 0x0226, TryCatch #3 {all -> 0x0226, blocks: (B:108:0x0213, B:110:0x021a, B:112:0x021e, B:114:0x0222, B:117:0x0229, B:119:0x022d, B:121:0x0231, B:123:0x0235, B:124:0x0236, B:125:0x023b, B:126:0x023c, B:127:0x0243, B:128:0x0244, B:129:0x024b, B:130:0x024c), top: B:210:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0244 A[Catch: all -> 0x0226, TryCatch #3 {all -> 0x0226, blocks: (B:108:0x0213, B:110:0x021a, B:112:0x021e, B:114:0x0222, B:117:0x0229, B:119:0x022d, B:121:0x0231, B:123:0x0235, B:124:0x0236, B:125:0x023b, B:126:0x023c, B:127:0x0243, B:128:0x0244, B:129:0x024b, B:130:0x024c), top: B:210:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x024c A[Catch: all -> 0x0226, TRY_LEAVE, TryCatch #3 {all -> 0x0226, blocks: (B:108:0x0213, B:110:0x021a, B:112:0x021e, B:114:0x0222, B:117:0x0229, B:119:0x022d, B:121:0x0231, B:123:0x0235, B:124:0x0236, B:125:0x023b, B:126:0x023c, B:127:0x0243, B:128:0x0244, B:129:0x024b, B:130:0x024c), top: B:210:0x0213 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x02ab  */
    /* JADX WARN: Code duplicated, block: B:157:0x0304  */
    /* JADX WARN: Code duplicated, block: B:163:0x0329  */
    /* JADX WARN: Code duplicated, block: B:170:0x0334 A[Catch: all -> 0x0099, TRY_ENTER, TRY_LEAVE, TryCatch #14 {all -> 0x0099, blocks: (B:33:0x0092, B:145:0x0294, B:148:0x02ad, B:150:0x02b1, B:170:0x0334), top: B:226:0x0092 }] */
    /* JADX WARN: Code duplicated, block: B:173:0x0347  */
    /* JADX WARN: Code duplicated, block: B:180:0x0356 A[Catch: all -> 0x0362, TryCatch #1 {all -> 0x0362, blocks: (B:178:0x034f, B:180:0x0356, B:182:0x035a, B:184:0x035e, B:187:0x0365, B:189:0x0369, B:191:0x036d, B:193:0x0371, B:194:0x0372, B:195:0x0377, B:196:0x0378, B:197:0x037f, B:198:0x0380, B:199:0x0387, B:200:0x0388), top: B:207:0x034f }] */
    /* JADX WARN: Code duplicated, block: B:182:0x035a A[Catch: all -> 0x0362, TryCatch #1 {all -> 0x0362, blocks: (B:178:0x034f, B:180:0x0356, B:182:0x035a, B:184:0x035e, B:187:0x0365, B:189:0x0369, B:191:0x036d, B:193:0x0371, B:194:0x0372, B:195:0x0377, B:196:0x0378, B:197:0x037f, B:198:0x0380, B:199:0x0387, B:200:0x0388), top: B:207:0x034f }] */
    /* JADX WARN: Code duplicated, block: B:189:0x0369 A[Catch: all -> 0x0362, TryCatch #1 {all -> 0x0362, blocks: (B:178:0x034f, B:180:0x0356, B:182:0x035a, B:184:0x035e, B:187:0x0365, B:189:0x0369, B:191:0x036d, B:193:0x0371, B:194:0x0372, B:195:0x0377, B:196:0x0378, B:197:0x037f, B:198:0x0380, B:199:0x0387, B:200:0x0388), top: B:207:0x034f }] */
    /* JADX WARN: Code duplicated, block: B:191:0x036d A[Catch: all -> 0x0362, TryCatch #1 {all -> 0x0362, blocks: (B:178:0x034f, B:180:0x0356, B:182:0x035a, B:184:0x035e, B:187:0x0365, B:189:0x0369, B:191:0x036d, B:193:0x0371, B:194:0x0372, B:195:0x0377, B:196:0x0378, B:197:0x037f, B:198:0x0380, B:199:0x0387, B:200:0x0388), top: B:207:0x034f }] */
    /* JADX WARN: Code duplicated, block: B:193:0x0371 A[Catch: all -> 0x0362, TryCatch #1 {all -> 0x0362, blocks: (B:178:0x034f, B:180:0x0356, B:182:0x035a, B:184:0x035e, B:187:0x0365, B:189:0x0369, B:191:0x036d, B:193:0x0371, B:194:0x0372, B:195:0x0377, B:196:0x0378, B:197:0x037f, B:198:0x0380, B:199:0x0387, B:200:0x0388), top: B:207:0x034f }] */
    /* JADX WARN: Code duplicated, block: B:194:0x0372 A[Catch: all -> 0x0362, TryCatch #1 {all -> 0x0362, blocks: (B:178:0x034f, B:180:0x0356, B:182:0x035a, B:184:0x035e, B:187:0x0365, B:189:0x0369, B:191:0x036d, B:193:0x0371, B:194:0x0372, B:195:0x0377, B:196:0x0378, B:197:0x037f, B:198:0x0380, B:199:0x0387, B:200:0x0388), top: B:207:0x034f }] */
    /* JADX WARN: Code duplicated, block: B:196:0x0378 A[Catch: all -> 0x0362, TryCatch #1 {all -> 0x0362, blocks: (B:178:0x034f, B:180:0x0356, B:182:0x035a, B:184:0x035e, B:187:0x0365, B:189:0x0369, B:191:0x036d, B:193:0x0371, B:194:0x0372, B:195:0x0377, B:196:0x0378, B:197:0x037f, B:198:0x0380, B:199:0x0387, B:200:0x0388), top: B:207:0x034f }] */
    /* JADX WARN: Code duplicated, block: B:198:0x0380 A[Catch: all -> 0x0362, TryCatch #1 {all -> 0x0362, blocks: (B:178:0x034f, B:180:0x0356, B:182:0x035a, B:184:0x035e, B:187:0x0365, B:189:0x0369, B:191:0x036d, B:193:0x0371, B:194:0x0372, B:195:0x0377, B:196:0x0378, B:197:0x037f, B:198:0x0380, B:199:0x0387, B:200:0x0388), top: B:207:0x034f }] */
    /* JADX WARN: Code duplicated, block: B:200:0x0388 A[Catch: all -> 0x0362, TRY_LEAVE, TryCatch #1 {all -> 0x0362, blocks: (B:178:0x034f, B:180:0x0356, B:182:0x035a, B:184:0x035e, B:187:0x0365, B:189:0x0369, B:191:0x036d, B:193:0x0371, B:194:0x0372, B:195:0x0377, B:196:0x0378, B:197:0x037f, B:198:0x0380, B:199:0x0387, B:200:0x0388), top: B:207:0x034f }] */
    /* JADX WARN: Code duplicated, block: B:77:0x016f  */
    /* JADX WARN: Code duplicated, block: B:87:0x01c8  */
    /* JADX WARN: Code duplicated, block: B:8:0x001f  */
    /* JADX WARN: Code duplicated, block: B:93:0x01ec  */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x032a, code lost:
    
        if (r0 == r4) goto L172;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x01ed, code lost:
    
        if (r0 == r4) goto L172;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [ads_mobile_sdk.is, o90] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v20, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v21, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v36, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v37 */
    /* JADX WARN: Type inference failed for: r2v38, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v39, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v40, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v3, types: [ar, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4, types: [ads_mobile_sdk.z14] */
    /* JADX WARN: Type inference failed for: r4v5, types: [ads_mobile_sdk.z14] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r6v20, types: [ads_mobile_sdk.iz0, c0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v8, types: [ads_mobile_sdk.iz0, c0, java.lang.Object] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(qm0 qm0Var, defpackage.eq eqVar) throws Throwable {
        om0 om0Var;
        Activity activityG;
        boolean z;
        z14 z14Var;
        Closeable closeable;
        Activity activityG2;
        boolean z2;
        z14 z14Var2;
        Closeable closeable2;
        Closeable closeable3;
        Activity activity;
        qm0 qm0Var2;
        qm0 qm0Var3;
        s32 s32Var;
        Activity activity2;
        Closeable closeable4;
        z14 z14Var3;
        URL url;
        ?? r2;
        Object objA;
        Closeable closeable5;
        Activity activity3;
        qm0 qm0Var4;
        qm0 qm0Var5;
        s32 s32Var2;
        Activity activity4;
        Closeable closeable6;
        z14 z14Var4;
        URL url2;
        ?? r3;
        Object objA2;
        qm0 qm0Var6 = qm0Var;
        ?? r4 = is.a$25;
        defpackage.mo1 mo1Var = defpackage.mo1.a;
        qm0Var6.getClass();
        if (eqVar instanceof om0) {
            om0Var = (om0) eqVar;
            int i = om0Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                om0Var.i = i - Integer.MIN_VALUE;
            } else {
                om0Var = new om0(qm0Var6, eqVar);
            }
        } else {
            om0Var = new om0(qm0Var6, eqVar);
        }
        om0 om0Var2 = om0Var;
        Object obj = om0Var2.g;
        ?? r5 = defpackage.ar.a;
        try {
            try {
                switch (om0Var2.i) {
                    case 0:
                        ih0.E(obj);
                        jd3 jd3Var = qm0Var6.c;
                        w31 w31Var = w31.V0;
                        s24 s24Var = qm0Var6.o;
                        p10 p10Var = p10.a;
                        if (p24.b().a == null) {
                            dz2 dz2VarA = jd3.a(jd3Var, w31Var, p10Var, s24Var);
                            try {
                                activityG2 = qm0Var6.e.g();
                                if (activityG2 == null) {
                                    f34.a(6, "No Activity context available for starting debug signals.", null);
                                    qm0Var6.k.set(false);
                                    dz2VarA.close();
                                    return mo1Var;
                                }
                                z2 = qm0Var6.h.h.get();
                                bi1 bi1Var = qm0Var6.j;
                                String str = qm0Var6.l;
                                wj0 wj0Var = qm0Var6.n;
                                om0Var2.a = qm0Var6;
                                om0Var2.b = dz2VarA;
                                om0Var2.c = dz2VarA;
                                om0Var2.d = activityG2;
                                om0Var2.f = z2;
                                om0Var2.i = 1;
                                bi1Var.getClass();
                                Object objA3 = bi1.a(bi1Var, str, wj0Var, om0Var2);
                                if (objA3 != r5) {
                                    z14Var2 = dz2VarA;
                                    obj = objA3;
                                    closeable2 = z14Var2;
                                    qm0Var6.h.h.set(((Boolean) obj).booleanValue());
                                    if (!qm0Var6.h.h.get()) {
                                        om0Var2.a = z14Var2;
                                        om0Var2.b = closeable2;
                                        om0Var2.c = null;
                                        om0Var2.d = null;
                                        om0Var2.i = 5;
                                        if (qm0Var6.c(om0Var2) != r5) {
                                            closeable3 = closeable2;
                                            defpackage.lo2.g(closeable3, null);
                                            return mo1Var;
                                        }
                                    } else if (z2 && qm0Var6.n != null) {
                                        s32 s32Var3 = qm0Var6.i;
                                        ?? r6 = qm0Var6.f;
                                        r6.getClass();
                                        String str2 = (String) r6.a("gads:drx_debug:send_debug_data_url", "https://www.google.com/dfp/sendDebugData", r4);
                                        om0Var2.a = qm0Var6;
                                        om0Var2.b = z14Var2;
                                        om0Var2.c = closeable2;
                                        om0Var2.d = activityG2;
                                        om0Var2.e = s32Var3;
                                        om0Var2.i = 2;
                                        String str3 = qm0Var6.l;
                                        wj0 wj0Var2 = qm0Var6.n;
                                        bi1 bi1Var2 = qm0Var6.j;
                                        bi1Var2.getClass();
                                        Comparable comparableA = bi1.a(bi1Var2, str2, str3, wj0Var2, om0Var2);
                                        if (comparableA != r5) {
                                            qm0Var3 = qm0Var6;
                                            s32Var = s32Var3;
                                            obj = comparableA;
                                            activity2 = activityG2;
                                            closeable4 = closeable2;
                                            z14Var3 = z14Var2;
                                            url = new URL(((Uri) obj).toString());
                                            om0Var2.a = qm0Var3;
                                            om0Var2.b = z14Var3;
                                            om0Var2.c = closeable4;
                                            om0Var2.d = activity2;
                                            om0Var2.e = null;
                                            om0Var2.i = 3;
                                            if (s32.a(s32Var, url, null, om0Var2, 30) != r5) {
                                                z14Var2 = z14Var3;
                                                activity = activity2;
                                                r2 = closeable4;
                                                qm0Var2 = qm0Var3;
                                                r4 = r2;
                                                om0Var2.a = z14Var2;
                                                om0Var2.b = r4;
                                                om0Var2.c = null;
                                                om0Var2.d = null;
                                                om0Var2.i = 4;
                                                qm0Var2.getClass();
                                                objA = a(qm0Var2, "The device is successfully linked for troubleshooting.", activity, false, (defpackage.eq) om0Var2, 1);
                                                if (objA != r5) {
                                                    objA = mo1Var;
                                                }
                                            }
                                        }
                                        break;
                                    } else {
                                        activity = activityG2;
                                        r4 = closeable2;
                                        qm0Var2 = qm0Var6;
                                        try {
                                            om0Var2.a = z14Var2;
                                            om0Var2.b = r4;
                                            om0Var2.c = null;
                                            om0Var2.d = null;
                                            om0Var2.i = 4;
                                            qm0Var2.getClass();
                                            objA = a(qm0Var2, "The device is successfully linked for troubleshooting.", activity, false, (defpackage.eq) om0Var2, 1);
                                            if (objA != r5) {
                                                objA = mo1Var;
                                            }
                                            break;
                                        } catch (Throwable th) {
                                            th = th;
                                            r5 = z14Var2;
                                            try {
                                                r5.b(th);
                                                if (th instanceof de2) {
                                                    throw th;
                                                }
                                                if (!(th instanceof tk1)) {
                                                    r5.a(th);
                                                }
                                                if (th instanceof tk1) {
                                                    throw new n41(th);
                                                }
                                                if (th instanceof CancellationException) {
                                                    throw new a21(th);
                                                }
                                                if (th instanceof a31) {
                                                    throw th;
                                                }
                                                throw new f21(th);
                                            } catch (Throwable th2) {
                                                try {
                                                    throw th2;
                                                } catch (Throwable th3) {
                                                    defpackage.lo2.g(r4, th2);
                                                    throw th3;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                r4 = dz2VarA;
                                r5 = r4;
                                r5.b(th);
                                if (th instanceof de2) {
                                    throw th;
                                }
                                if (!(th instanceof tk1)) {
                                    r5.a(th);
                                }
                                if (th instanceof tk1) {
                                    throw new n41(th);
                                }
                                if (th instanceof CancellationException) {
                                    throw new a21(th);
                                }
                                if (th instanceof a31) {
                                    throw th;
                                }
                                throw new f21(th);
                            }
                        } else {
                            z14 z14VarA = p24.a(w31Var, p10Var, true);
                            try {
                                activityG = qm0Var6.e.g();
                                if (activityG == null) {
                                    f34.a(6, "No Activity context available for starting debug signals.", null);
                                    qm0Var6.k.set(false);
                                    z14VarA.close();
                                    return mo1Var;
                                }
                                z = qm0Var6.h.h.get();
                                bi1 bi1Var3 = qm0Var6.j;
                                String str4 = qm0Var6.l;
                                wj0 wj0Var3 = qm0Var6.n;
                                om0Var2.a = qm0Var6;
                                om0Var2.b = z14VarA;
                                om0Var2.c = z14VarA;
                                om0Var2.d = activityG;
                                om0Var2.f = z;
                                om0Var2.i = 6;
                                bi1Var3.getClass();
                                Object objA4 = bi1.a(bi1Var3, str4, wj0Var3, om0Var2);
                                if (objA4 != r5) {
                                    z14Var = z14VarA;
                                    obj = objA4;
                                    closeable = z14Var;
                                    qm0Var6.h.h.set(((Boolean) obj).booleanValue());
                                    if (!qm0Var6.h.h.get()) {
                                        om0Var2.a = z14Var;
                                        om0Var2.b = closeable;
                                        om0Var2.c = null;
                                        om0Var2.d = null;
                                        om0Var2.i = 10;
                                        if (qm0Var6.c(om0Var2) != r5) {
                                            closeable5 = closeable;
                                            defpackage.lo2.g(closeable5, null);
                                            return mo1Var;
                                        }
                                    } else if (z && qm0Var6.n != null) {
                                        s32 s32Var4 = qm0Var6.i;
                                        ?? r7 = qm0Var6.f;
                                        r7.getClass();
                                        String str5 = (String) r7.a("gads:drx_debug:send_debug_data_url", "https://www.google.com/dfp/sendDebugData", r4);
                                        om0Var2.a = qm0Var6;
                                        om0Var2.b = z14Var;
                                        om0Var2.c = closeable;
                                        om0Var2.d = activityG;
                                        om0Var2.e = s32Var4;
                                        om0Var2.i = 7;
                                        String str6 = qm0Var6.l;
                                        wj0 wj0Var4 = qm0Var6.n;
                                        bi1 bi1Var4 = qm0Var6.j;
                                        bi1Var4.getClass();
                                        Comparable comparableA2 = bi1.a(bi1Var4, str5, str6, wj0Var4, om0Var2);
                                        if (comparableA2 != r5) {
                                            qm0Var5 = qm0Var6;
                                            s32Var2 = s32Var4;
                                            obj = comparableA2;
                                            activity4 = activityG;
                                            closeable6 = closeable;
                                            z14Var4 = z14Var;
                                            url2 = new URL(((Uri) obj).toString());
                                            om0Var2.a = qm0Var5;
                                            om0Var2.b = z14Var4;
                                            om0Var2.c = closeable6;
                                            om0Var2.d = activity4;
                                            om0Var2.e = null;
                                            om0Var2.i = 8;
                                            if (s32.a(s32Var2, url2, null, om0Var2, 30) != r5) {
                                                z14Var = z14Var4;
                                                activity3 = activity4;
                                                r3 = closeable6;
                                                qm0Var4 = qm0Var5;
                                                r4 = r3;
                                                om0Var2.a = z14Var;
                                                om0Var2.b = r4;
                                                om0Var2.c = null;
                                                om0Var2.d = null;
                                                om0Var2.i = 9;
                                                qm0Var4.getClass();
                                                objA2 = a(qm0Var4, "The device is successfully linked for troubleshooting.", activity3, false, (defpackage.eq) om0Var2, 1);
                                                if (objA2 != r5) {
                                                    objA2 = mo1Var;
                                                }
                                            }
                                        }
                                        break;
                                    } else {
                                        activity3 = activityG;
                                        r4 = closeable;
                                        qm0Var4 = qm0Var6;
                                        try {
                                            om0Var2.a = z14Var;
                                            om0Var2.b = r4;
                                            om0Var2.c = null;
                                            om0Var2.d = null;
                                            om0Var2.i = 9;
                                            qm0Var4.getClass();
                                            objA2 = a(qm0Var4, "The device is successfully linked for troubleshooting.", activity3, false, (defpackage.eq) om0Var2, 1);
                                            if (objA2 != r5) {
                                                objA2 = mo1Var;
                                            }
                                            break;
                                        } catch (Throwable th5) {
                                            th = th5;
                                            r5 = z14Var;
                                            try {
                                                r5.b(th);
                                                if (th instanceof de2) {
                                                    throw th;
                                                }
                                                if (!(th instanceof tk1)) {
                                                    r5.a(th);
                                                }
                                                if (th instanceof tk1) {
                                                    throw new n41(th);
                                                }
                                                if (th instanceof CancellationException) {
                                                    throw new a21(th);
                                                }
                                                if (th instanceof a31) {
                                                    throw th;
                                                }
                                                throw new f21(th);
                                            } catch (Throwable th6) {
                                                try {
                                                    throw th6;
                                                } catch (Throwable th7) {
                                                    defpackage.lo2.g(r4, th6);
                                                    throw th7;
                                                }
                                            }
                                        }
                                    }
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                r4 = z14VarA;
                                r5 = r4;
                                r5.b(th);
                                if (th instanceof de2) {
                                    throw th;
                                }
                                if (!(th instanceof tk1)) {
                                    r5.a(th);
                                }
                                if (th instanceof tk1) {
                                    throw new n41(th);
                                }
                                if (th instanceof CancellationException) {
                                    throw new a21(th);
                                }
                                if (th instanceof a31) {
                                    throw th;
                                }
                                throw new f21(th);
                            }
                        }
                        return r5;
                    case 1:
                        boolean z3 = om0Var2.f;
                        activityG2 = om0Var2.d;
                        closeable2 = om0Var2.c;
                        z14Var2 = (z14) om0Var2.b;
                        qm0 qm0Var7 = (qm0) om0Var2.a;
                        try {
                            ih0.E(obj);
                            z2 = z3;
                            qm0Var6 = qm0Var7;
                            qm0Var6.h.h.set(((Boolean) obj).booleanValue());
                            if (!qm0Var6.h.h.get()) {
                                if (z2) {
                                }
                                activity = activityG2;
                                r4 = closeable2;
                                qm0Var2 = qm0Var6;
                                om0Var2.a = z14Var2;
                                om0Var2.b = r4;
                                om0Var2.c = null;
                                om0Var2.d = null;
                                om0Var2.i = 4;
                                qm0Var2.getClass();
                                objA = a(qm0Var2, "The device is successfully linked for troubleshooting.", activity, false, (defpackage.eq) om0Var2, 1);
                                if (objA != r5) {
                                    objA = mo1Var;
                                }
                                break;
                            } else {
                                om0Var2.a = z14Var2;
                                om0Var2.b = closeable2;
                                om0Var2.c = null;
                                om0Var2.d = null;
                                om0Var2.i = 5;
                                if (qm0Var6.c(om0Var2) != r5) {
                                    closeable3 = closeable2;
                                    defpackage.lo2.g(closeable3, null);
                                    return mo1Var;
                                }
                            }
                            return r5;
                        } catch (Throwable th9) {
                            th = th9;
                            r4 = closeable2;
                            r5 = z14Var2;
                            r5.b(th);
                            if (th instanceof de2) {
                                throw th;
                            }
                            if (!(th instanceof tk1)) {
                                r5.a(th);
                            }
                            if (th instanceof tk1) {
                                throw new n41(th);
                            }
                            if (th instanceof CancellationException) {
                                throw new a21(th);
                            }
                            if (th instanceof a31) {
                                throw th;
                            }
                            throw new f21(th);
                        }
                    case 2:
                        s32Var = om0Var2.e;
                        activity2 = om0Var2.d;
                        closeable4 = om0Var2.c;
                        z14Var3 = (z14) om0Var2.b;
                        qm0 qm0Var8 = (qm0) om0Var2.a;
                        try {
                            ih0.E(obj);
                            qm0Var3 = qm0Var8;
                            url = new URL(((Uri) obj).toString());
                            om0Var2.a = qm0Var3;
                            om0Var2.b = z14Var3;
                            om0Var2.c = closeable4;
                            om0Var2.d = activity2;
                            om0Var2.e = null;
                            om0Var2.i = 3;
                            if (s32.a(s32Var, url, null, om0Var2, 30) != r5) {
                                z14Var2 = z14Var3;
                                activity = activity2;
                                r2 = closeable4;
                                qm0Var2 = qm0Var3;
                                r4 = r2;
                                om0Var2.a = z14Var2;
                                om0Var2.b = r4;
                                om0Var2.c = null;
                                om0Var2.d = null;
                                om0Var2.i = 4;
                                qm0Var2.getClass();
                                objA = a(qm0Var2, "The device is successfully linked for troubleshooting.", activity, false, (defpackage.eq) om0Var2, 1);
                                if (objA != r5) {
                                    objA = mo1Var;
                                }
                                break;
                            }
                            return r5;
                        } catch (Throwable th10) {
                            th = th10;
                            r4 = closeable4;
                            r5 = z14Var3;
                            r5.b(th);
                            if (th instanceof de2) {
                                throw th;
                            }
                            if (!(th instanceof tk1) && !(th instanceof CancellationException)) {
                                r5.a(th);
                            }
                            if (th instanceof tk1) {
                                throw new n41(th);
                            }
                            if (th instanceof CancellationException) {
                                throw new a21(th);
                            }
                            if (th instanceof a31) {
                                throw th;
                            }
                            throw new f21(th);
                        }
                    case 3:
                        Activity activity5 = om0Var2.d;
                        r4 = om0Var2.c;
                        z14 z14Var5 = (z14) om0Var2.b;
                        qm0Var3 = (qm0) om0Var2.a;
                        try {
                            ih0.E(obj);
                            activity = activity5;
                            z14Var2 = z14Var5;
                            r2 = r4;
                            qm0Var2 = qm0Var3;
                            r4 = r2;
                            om0Var2.a = z14Var2;
                            om0Var2.b = r4;
                            om0Var2.c = null;
                            om0Var2.d = null;
                            om0Var2.i = 4;
                            qm0Var2.getClass();
                            objA = a(qm0Var2, "The device is successfully linked for troubleshooting.", activity, false, (defpackage.eq) om0Var2, 1);
                            if (objA != r5) {
                                objA = mo1Var;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            r5 = z14Var5;
                            r5.b(th);
                            if (th instanceof de2) {
                                throw th;
                            }
                            if (!(th instanceof tk1)) {
                                r5.a(th);
                            }
                            if (th instanceof tk1) {
                                throw new n41(th);
                            }
                            if (th instanceof CancellationException) {
                                throw new a21(th);
                            }
                            if (th instanceof a31) {
                                throw th;
                            }
                            throw new f21(th);
                        }
                        break;
                    case 4:
                        r4 = om0Var2.b;
                        ih0.E(obj);
                        defpackage.lo2.g(r4, null);
                        return mo1Var;
                    case 5:
                        closeable3 = om0Var2.b;
                        ih0.E(obj);
                        defpackage.lo2.g(closeable3, null);
                        return mo1Var;
                    case 6:
                        boolean z4 = om0Var2.f;
                        activityG = om0Var2.d;
                        closeable = om0Var2.c;
                        z14Var = (z14) om0Var2.b;
                        qm0 qm0Var9 = (qm0) om0Var2.a;
                        try {
                            ih0.E(obj);
                            z = z4;
                            qm0Var6 = qm0Var9;
                            qm0Var6.h.h.set(((Boolean) obj).booleanValue());
                            if (!qm0Var6.h.h.get()) {
                                if (z) {
                                }
                                activity3 = activityG;
                                r4 = closeable;
                                qm0Var4 = qm0Var6;
                                om0Var2.a = z14Var;
                                om0Var2.b = r4;
                                om0Var2.c = null;
                                om0Var2.d = null;
                                om0Var2.i = 9;
                                qm0Var4.getClass();
                                objA2 = a(qm0Var4, "The device is successfully linked for troubleshooting.", activity3, false, (defpackage.eq) om0Var2, 1);
                                if (objA2 != r5) {
                                    objA2 = mo1Var;
                                }
                                break;
                            } else {
                                om0Var2.a = z14Var;
                                om0Var2.b = closeable;
                                om0Var2.c = null;
                                om0Var2.d = null;
                                om0Var2.i = 10;
                                if (qm0Var6.c(om0Var2) != r5) {
                                    closeable5 = closeable;
                                    defpackage.lo2.g(closeable5, null);
                                    return mo1Var;
                                }
                            }
                            return r5;
                        } catch (Throwable th12) {
                            th = th12;
                            r4 = closeable;
                            r5 = z14Var;
                            r5.b(th);
                            if (th instanceof de2) {
                                throw th;
                            }
                            if (!(th instanceof tk1)) {
                                r5.a(th);
                            }
                            if (th instanceof tk1) {
                                throw new n41(th);
                            }
                            if (th instanceof CancellationException) {
                                throw new a21(th);
                            }
                            if (th instanceof a31) {
                                throw th;
                            }
                            throw new f21(th);
                        }
                    case 7:
                        s32Var2 = om0Var2.e;
                        activity4 = om0Var2.d;
                        closeable6 = om0Var2.c;
                        z14Var4 = (z14) om0Var2.b;
                        qm0 qm0Var10 = (qm0) om0Var2.a;
                        try {
                            ih0.E(obj);
                            qm0Var5 = qm0Var10;
                            url2 = new URL(((Uri) obj).toString());
                            om0Var2.a = qm0Var5;
                            om0Var2.b = z14Var4;
                            om0Var2.c = closeable6;
                            om0Var2.d = activity4;
                            om0Var2.e = null;
                            om0Var2.i = 8;
                            if (s32.a(s32Var2, url2, null, om0Var2, 30) != r5) {
                                z14Var = z14Var4;
                                activity3 = activity4;
                                r3 = closeable6;
                                qm0Var4 = qm0Var5;
                                r4 = r3;
                                om0Var2.a = z14Var;
                                om0Var2.b = r4;
                                om0Var2.c = null;
                                om0Var2.d = null;
                                om0Var2.i = 9;
                                qm0Var4.getClass();
                                objA2 = a(qm0Var4, "The device is successfully linked for troubleshooting.", activity3, false, (defpackage.eq) om0Var2, 1);
                                if (objA2 != r5) {
                                    objA2 = mo1Var;
                                }
                                break;
                            }
                            return r5;
                        } catch (Throwable th13) {
                            th = th13;
                            r4 = closeable6;
                            r5 = z14Var4;
                            r5.b(th);
                            if (th instanceof de2) {
                                throw th;
                            }
                            if (!(th instanceof tk1) && !(th instanceof CancellationException)) {
                                r5.a(th);
                            }
                            if (th instanceof tk1) {
                                throw new n41(th);
                            }
                            if (th instanceof CancellationException) {
                                throw new a21(th);
                            }
                            if (th instanceof a31) {
                                throw th;
                            }
                            throw new f21(th);
                        }
                    case 8:
                        Activity activity6 = om0Var2.d;
                        r4 = om0Var2.c;
                        z14 z14Var6 = (z14) om0Var2.b;
                        qm0Var5 = (qm0) om0Var2.a;
                        try {
                            ih0.E(obj);
                            activity3 = activity6;
                            z14Var = z14Var6;
                            r3 = r4;
                            qm0Var4 = qm0Var5;
                            r4 = r3;
                            om0Var2.a = z14Var;
                            om0Var2.b = r4;
                            om0Var2.c = null;
                            om0Var2.d = null;
                            om0Var2.i = 9;
                            qm0Var4.getClass();
                            objA2 = a(qm0Var4, "The device is successfully linked for troubleshooting.", activity3, false, (defpackage.eq) om0Var2, 1);
                            if (objA2 != r5) {
                                objA2 = mo1Var;
                            }
                        } catch (Throwable th14) {
                            th = th14;
                            r5 = z14Var6;
                            r5.b(th);
                            if (th instanceof de2) {
                                throw th;
                            }
                            if (!(th instanceof tk1)) {
                                r5.a(th);
                            }
                            if (th instanceof tk1) {
                                throw new n41(th);
                            }
                            if (th instanceof CancellationException) {
                                throw new a21(th);
                            }
                            if (th instanceof a31) {
                                throw th;
                            }
                            throw new f21(th);
                        }
                        break;
                    case 9:
                        r4 = om0Var2.b;
                        ih0.E(obj);
                        defpackage.lo2.g(r4, null);
                        return mo1Var;
                    case 10:
                        closeable5 = om0Var2.b;
                        ih0.E(obj);
                        defpackage.lo2.g(closeable5, null);
                        return mo1Var;
                    default:
                        cw1.t("call to 'resume' before 'invoke' with coroutine");
                        return null;
                }
            } catch (Throwable th15) {
                th = th15;
            }
        } catch (Throwable th16) {
            th = th16;
        }
    }

    /* JADX WARN: Code duplicated, block: B:104:0x018a A[Catch: all -> 0x01a7, TryCatch #5 {all -> 0x01a7, blocks: (B:102:0x0184, B:104:0x018a, B:112:0x01aa, B:114:0x01ae), top: B:157:0x0184 }] */
    /* JADX WARN: Code duplicated, block: B:106:0x01a2  */
    /* JADX WARN: Code duplicated, block: B:107:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:109:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:112:0x01aa A[Catch: all -> 0x01a7, TryCatch #5 {all -> 0x01a7, blocks: (B:102:0x0184, B:104:0x018a, B:112:0x01aa, B:114:0x01ae), top: B:157:0x0184 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x01ae A[Catch: all -> 0x01a7, TRY_LEAVE, TryCatch #5 {all -> 0x01a7, blocks: (B:102:0x0184, B:104:0x018a, B:112:0x01aa, B:114:0x01ae), top: B:157:0x0184 }] */
    /* JADX WARN: Code duplicated, block: B:124:0x01d7 A[Catch: all -> 0x01e3, TryCatch #3 {all -> 0x01e3, blocks: (B:122:0x01d0, B:124:0x01d7, B:126:0x01db, B:128:0x01df, B:131:0x01e6, B:133:0x01ea, B:135:0x01ee, B:137:0x01f2, B:138:0x01f3, B:139:0x01f8, B:140:0x01f9, B:141:0x0200, B:142:0x0201, B:143:0x0208, B:144:0x0209), top: B:154:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:126:0x01db A[Catch: all -> 0x01e3, TryCatch #3 {all -> 0x01e3, blocks: (B:122:0x01d0, B:124:0x01d7, B:126:0x01db, B:128:0x01df, B:131:0x01e6, B:133:0x01ea, B:135:0x01ee, B:137:0x01f2, B:138:0x01f3, B:139:0x01f8, B:140:0x01f9, B:141:0x0200, B:142:0x0201, B:143:0x0208, B:144:0x0209), top: B:154:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:133:0x01ea A[Catch: all -> 0x01e3, TryCatch #3 {all -> 0x01e3, blocks: (B:122:0x01d0, B:124:0x01d7, B:126:0x01db, B:128:0x01df, B:131:0x01e6, B:133:0x01ea, B:135:0x01ee, B:137:0x01f2, B:138:0x01f3, B:139:0x01f8, B:140:0x01f9, B:141:0x0200, B:142:0x0201, B:143:0x0208, B:144:0x0209), top: B:154:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:135:0x01ee A[Catch: all -> 0x01e3, TryCatch #3 {all -> 0x01e3, blocks: (B:122:0x01d0, B:124:0x01d7, B:126:0x01db, B:128:0x01df, B:131:0x01e6, B:133:0x01ea, B:135:0x01ee, B:137:0x01f2, B:138:0x01f3, B:139:0x01f8, B:140:0x01f9, B:141:0x0200, B:142:0x0201, B:143:0x0208, B:144:0x0209), top: B:154:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:137:0x01f2 A[Catch: all -> 0x01e3, TryCatch #3 {all -> 0x01e3, blocks: (B:122:0x01d0, B:124:0x01d7, B:126:0x01db, B:128:0x01df, B:131:0x01e6, B:133:0x01ea, B:135:0x01ee, B:137:0x01f2, B:138:0x01f3, B:139:0x01f8, B:140:0x01f9, B:141:0x0200, B:142:0x0201, B:143:0x0208, B:144:0x0209), top: B:154:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:138:0x01f3 A[Catch: all -> 0x01e3, TryCatch #3 {all -> 0x01e3, blocks: (B:122:0x01d0, B:124:0x01d7, B:126:0x01db, B:128:0x01df, B:131:0x01e6, B:133:0x01ea, B:135:0x01ee, B:137:0x01f2, B:138:0x01f3, B:139:0x01f8, B:140:0x01f9, B:141:0x0200, B:142:0x0201, B:143:0x0208, B:144:0x0209), top: B:154:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:140:0x01f9 A[Catch: all -> 0x01e3, TryCatch #3 {all -> 0x01e3, blocks: (B:122:0x01d0, B:124:0x01d7, B:126:0x01db, B:128:0x01df, B:131:0x01e6, B:133:0x01ea, B:135:0x01ee, B:137:0x01f2, B:138:0x01f3, B:139:0x01f8, B:140:0x01f9, B:141:0x0200, B:142:0x0201, B:143:0x0208, B:144:0x0209), top: B:154:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:142:0x0201 A[Catch: all -> 0x01e3, TryCatch #3 {all -> 0x01e3, blocks: (B:122:0x01d0, B:124:0x01d7, B:126:0x01db, B:128:0x01df, B:131:0x01e6, B:133:0x01ea, B:135:0x01ee, B:137:0x01f2, B:138:0x01f3, B:139:0x01f8, B:140:0x01f9, B:141:0x0200, B:142:0x0201, B:143:0x0208, B:144:0x0209), top: B:154:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:144:0x0209 A[Catch: all -> 0x01e3, TRY_LEAVE, TryCatch #3 {all -> 0x01e3, blocks: (B:122:0x01d0, B:124:0x01d7, B:126:0x01db, B:128:0x01df, B:131:0x01e6, B:133:0x01ea, B:135:0x01ee, B:137:0x01f2, B:138:0x01f3, B:139:0x01f8, B:140:0x01f9, B:141:0x0200, B:142:0x0201, B:143:0x0208, B:144:0x0209), top: B:154:0x01d0 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00cc A[Catch: all -> 0x00ea, TryCatch #7 {all -> 0x00ea, blocks: (B:45:0x00c6, B:47:0x00cc, B:55:0x00ed, B:57:0x00f1), top: B:159:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:50:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ed A[Catch: all -> 0x00ea, TryCatch #7 {all -> 0x00ea, blocks: (B:45:0x00c6, B:47:0x00cc, B:55:0x00ed, B:57:0x00f1), top: B:159:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f1 A[Catch: all -> 0x00ea, TRY_LEAVE, TryCatch #7 {all -> 0x00ea, blocks: (B:45:0x00c6, B:47:0x00cc, B:55:0x00ed, B:57:0x00f1), top: B:159:0x00c6 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x011c A[Catch: all -> 0x0128, TryCatch #6 {all -> 0x0128, blocks: (B:65:0x0115, B:67:0x011c, B:69:0x0120, B:71:0x0124, B:74:0x012b, B:76:0x012f, B:78:0x0133, B:80:0x0137, B:81:0x0138, B:82:0x013d, B:83:0x013e, B:84:0x0145, B:85:0x0146, B:86:0x014d, B:87:0x014e), top: B:158:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0120 A[Catch: all -> 0x0128, TryCatch #6 {all -> 0x0128, blocks: (B:65:0x0115, B:67:0x011c, B:69:0x0120, B:71:0x0124, B:74:0x012b, B:76:0x012f, B:78:0x0133, B:80:0x0137, B:81:0x0138, B:82:0x013d, B:83:0x013e, B:84:0x0145, B:85:0x0146, B:86:0x014d, B:87:0x014e), top: B:158:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:76:0x012f A[Catch: all -> 0x0128, TryCatch #6 {all -> 0x0128, blocks: (B:65:0x0115, B:67:0x011c, B:69:0x0120, B:71:0x0124, B:74:0x012b, B:76:0x012f, B:78:0x0133, B:80:0x0137, B:81:0x0138, B:82:0x013d, B:83:0x013e, B:84:0x0145, B:85:0x0146, B:86:0x014d, B:87:0x014e), top: B:158:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:78:0x0133 A[Catch: all -> 0x0128, TryCatch #6 {all -> 0x0128, blocks: (B:65:0x0115, B:67:0x011c, B:69:0x0120, B:71:0x0124, B:74:0x012b, B:76:0x012f, B:78:0x0133, B:80:0x0137, B:81:0x0138, B:82:0x013d, B:83:0x013e, B:84:0x0145, B:85:0x0146, B:86:0x014d, B:87:0x014e), top: B:158:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:80:0x0137 A[Catch: all -> 0x0128, TryCatch #6 {all -> 0x0128, blocks: (B:65:0x0115, B:67:0x011c, B:69:0x0120, B:71:0x0124, B:74:0x012b, B:76:0x012f, B:78:0x0133, B:80:0x0137, B:81:0x0138, B:82:0x013d, B:83:0x013e, B:84:0x0145, B:85:0x0146, B:86:0x014d, B:87:0x014e), top: B:158:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0138 A[Catch: all -> 0x0128, TryCatch #6 {all -> 0x0128, blocks: (B:65:0x0115, B:67:0x011c, B:69:0x0120, B:71:0x0124, B:74:0x012b, B:76:0x012f, B:78:0x0133, B:80:0x0137, B:81:0x0138, B:82:0x013d, B:83:0x013e, B:84:0x0145, B:85:0x0146, B:86:0x014d, B:87:0x014e), top: B:158:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:83:0x013e A[Catch: all -> 0x0128, TryCatch #6 {all -> 0x0128, blocks: (B:65:0x0115, B:67:0x011c, B:69:0x0120, B:71:0x0124, B:74:0x012b, B:76:0x012f, B:78:0x0133, B:80:0x0137, B:81:0x0138, B:82:0x013d, B:83:0x013e, B:84:0x0145, B:85:0x0146, B:86:0x014d, B:87:0x014e), top: B:158:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:85:0x0146 A[Catch: all -> 0x0128, TryCatch #6 {all -> 0x0128, blocks: (B:65:0x0115, B:67:0x011c, B:69:0x0120, B:71:0x0124, B:74:0x012b, B:76:0x012f, B:78:0x0133, B:80:0x0137, B:81:0x0138, B:82:0x013d, B:83:0x013e, B:84:0x0145, B:85:0x0146, B:86:0x014d, B:87:0x014e), top: B:158:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x014e A[Catch: all -> 0x0128, TRY_LEAVE, TryCatch #6 {all -> 0x0128, blocks: (B:65:0x0115, B:67:0x011c, B:69:0x0120, B:71:0x0124, B:74:0x012b, B:76:0x012f, B:78:0x0133, B:80:0x0137, B:81:0x0138, B:82:0x013d, B:83:0x013e, B:84:0x0145, B:85:0x0146, B:86:0x014d, B:87:0x014e), top: B:158:0x0115 }] */
    /* JADX WARN: Code duplicated, block: B:8:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01c2, code lost:
    
        if (r2.a(r4, r13, r6) == r1) goto L116;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0106, code lost:
    
        if (r2.a(r4, r13, r6) == r1) goto L116;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object b(qm0 qm0Var, defpackage.eq eqVar) throws Throwable {
        pm0 pm0Var;
        z14 z14Var;
        tk1 tk1Var;
        z14 z14Var2;
        z14 z14Var3;
        Activity activity;
        qm0 qm0Var2;
        z14 z14Var4;
        tk1 tk1Var2;
        z14 z14Var5;
        z14 z14Var6;
        Activity activity2;
        qm0 qm0Var3;
        defpackage.fi2 fi2Var;
        Object objA;
        defpackage.fi2 fi2Var2;
        Object objA2;
        defpackage.mo1 mo1Var = defpackage.mo1.a;
        qm0Var.getClass();
        if (eqVar instanceof pm0) {
            pm0Var = (pm0) eqVar;
            int i = pm0Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                pm0Var.g = i - Integer.MIN_VALUE;
            } else {
                pm0Var = new pm0(qm0Var, eqVar);
            }
        } else {
            pm0Var = new pm0(qm0Var, eqVar);
        }
        pm0 pm0Var2 = pm0Var;
        Object obj = pm0Var2.e;
        defpackage.ar arVar = defpackage.ar.a;
        switch (pm0Var2.g) {
            case 0:
                ih0.E(obj);
                jd3 jd3Var = qm0Var.c;
                w31 w31Var = w31.T0;
                s24 s24Var = qm0Var.o;
                p10 p10Var = p10.a;
                if (p24.b().a == null) {
                    dz2 dz2VarA = jd3.a(jd3Var, w31Var, p10Var, s24Var);
                    try {
                        Activity activityG = qm0Var.e.g();
                        if (activityG == null) {
                            f34.a(6, "No Activity context available for starting in app preview.", null);
                            qm0Var.k.set(false);
                            dz2VarA.close();
                            return mo1Var;
                        }
                        pm0Var2.a = qm0Var;
                        pm0Var2.b = dz2VarA;
                        pm0Var2.c = dz2VarA;
                        pm0Var2.d = activityG;
                        pm0Var2.g = 1;
                        Object objA3 = qm0Var.a(pm0Var2);
                        if (objA3 != arVar) {
                            z14Var6 = dz2VarA;
                            activity2 = activityG;
                            qm0Var3 = qm0Var;
                            z14Var5 = z14Var6;
                            obj = objA3;
                            try {
                                fi2Var = (defpackage.fi2) obj;
                                if (fi2Var instanceof m21) {
                                    if (fi2Var instanceof u21) {
                                        String str = (String) ((u21) fi2Var).b;
                                        pm0Var2.a = z14Var6;
                                        pm0Var2.b = z14Var5;
                                        pm0Var2.c = null;
                                        pm0Var2.d = null;
                                        pm0Var2.g = 3;
                                        break;
                                    }
                                    defpackage.lo2.g(z14Var5, null);
                                    return mo1Var;
                                }
                                pm0Var2.a = z14Var6;
                                pm0Var2.b = z14Var5;
                                pm0Var2.c = null;
                                pm0Var2.d = null;
                                pm0Var2.g = 2;
                                qm0Var3.getClass();
                                objA = a(qm0Var3, (String) null, activity2, false, (defpackage.eq) pm0Var2, 10);
                                if (objA == arVar) {
                                    objA = mo1Var;
                                }
                                if (objA == arVar) {
                                }
                                defpackage.lo2.g(z14Var5, null);
                                return mo1Var;
                            } catch (Throwable th) {
                                tk1Var2 = th;
                                z14Var4 = z14Var6;
                                try {
                                    z14Var4.b(tk1Var2);
                                    if (!(tk1Var2 instanceof de2)) {
                                        throw tk1Var2;
                                    }
                                    if (!(tk1Var2 instanceof tk1)) {
                                        z14Var4.a(tk1Var2);
                                    }
                                    if (!(tk1Var2 instanceof tk1)) {
                                        throw new n41(tk1Var2);
                                    }
                                    if (!(tk1Var2 instanceof CancellationException)) {
                                        throw new a21(tk1Var2);
                                    }
                                    if (tk1Var2 instanceof a31) {
                                        throw tk1Var2;
                                    }
                                    throw new f21(tk1Var2);
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        defpackage.lo2.g(z14Var5, th2);
                                        throw th3;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        z14Var4 = dz2VarA;
                        tk1Var2 = th4;
                        z14Var5 = z14Var4;
                        z14Var4.b(tk1Var2);
                        if (!(tk1Var2 instanceof de2)) {
                            throw tk1Var2;
                        }
                        if (!(tk1Var2 instanceof tk1) && !(tk1Var2 instanceof CancellationException)) {
                            z14Var4.a(tk1Var2);
                        }
                        if (!(tk1Var2 instanceof tk1)) {
                            throw new n41(tk1Var2);
                        }
                        if (!(tk1Var2 instanceof CancellationException)) {
                            throw new a21(tk1Var2);
                        }
                        if (tk1Var2 instanceof a31) {
                            throw tk1Var2;
                        }
                        throw new f21(tk1Var2);
                    }
                } else {
                    z14 z14VarA = p24.a(w31Var, p10Var, true);
                    try {
                        Activity activityG2 = qm0Var.e.g();
                        if (activityG2 == null) {
                            f34.a(6, "No Activity context available for starting in app preview.", null);
                            qm0Var.k.set(false);
                            z14VarA.close();
                            return mo1Var;
                        }
                        pm0Var2.a = qm0Var;
                        pm0Var2.b = z14VarA;
                        pm0Var2.c = z14VarA;
                        pm0Var2.d = activityG2;
                        pm0Var2.g = 4;
                        Object objA4 = qm0Var.a(pm0Var2);
                        if (objA4 != arVar) {
                            z14Var3 = z14VarA;
                            obj = objA4;
                            activity = activityG2;
                            qm0Var2 = qm0Var;
                            z14Var2 = z14Var3;
                            try {
                                fi2Var2 = (defpackage.fi2) obj;
                                if (fi2Var2 instanceof m21) {
                                    if (fi2Var2 instanceof u21) {
                                        String str2 = (String) ((u21) fi2Var2).b;
                                        pm0Var2.a = z14Var3;
                                        pm0Var2.b = z14Var2;
                                        pm0Var2.c = null;
                                        pm0Var2.d = null;
                                        pm0Var2.g = 6;
                                        break;
                                    }
                                    defpackage.lo2.g(z14Var2, null);
                                    return mo1Var;
                                }
                                pm0Var2.a = z14Var3;
                                pm0Var2.b = z14Var2;
                                pm0Var2.c = null;
                                pm0Var2.d = null;
                                pm0Var2.g = 5;
                                qm0Var2.getClass();
                                objA2 = a(qm0Var2, (String) null, activity, false, (defpackage.eq) pm0Var2, 10);
                                if (objA2 == arVar) {
                                    objA2 = mo1Var;
                                }
                                if (objA2 == arVar) {
                                }
                                defpackage.lo2.g(z14Var2, null);
                                return mo1Var;
                            } catch (Throwable th5) {
                                tk1Var = th5;
                                z14Var = z14Var3;
                                try {
                                    z14Var.b(tk1Var);
                                    if (!(tk1Var instanceof de2)) {
                                        throw tk1Var;
                                    }
                                    if (!(tk1Var instanceof tk1)) {
                                        z14Var.a(tk1Var);
                                    }
                                    if (!(tk1Var instanceof tk1)) {
                                        throw new n41(tk1Var);
                                    }
                                    if (!(tk1Var instanceof CancellationException)) {
                                        throw new a21(tk1Var);
                                    }
                                    if (tk1Var instanceof a31) {
                                        throw tk1Var;
                                    }
                                    throw new f21(tk1Var);
                                } catch (Throwable th6) {
                                    try {
                                        throw th6;
                                    } catch (Throwable th7) {
                                        defpackage.lo2.g(z14Var2, th6);
                                        throw th7;
                                    }
                                }
                            }
                        }
                    } catch (Throwable th8) {
                        z14Var = z14VarA;
                        tk1Var = th8;
                        z14Var2 = z14Var;
                        z14Var.b(tk1Var);
                        if (!(tk1Var instanceof de2)) {
                            throw tk1Var;
                        }
                        if (!(tk1Var instanceof tk1)) {
                            z14Var.a(tk1Var);
                        }
                        if (!(tk1Var instanceof tk1)) {
                            throw new n41(tk1Var);
                        }
                        if (!(tk1Var instanceof CancellationException)) {
                            throw new a21(tk1Var);
                        }
                        if (tk1Var instanceof a31) {
                            throw tk1Var;
                        }
                        throw new f21(tk1Var);
                    }
                }
                return arVar;
            case 1:
                Activity activity3 = pm0Var2.d;
                z14 z14Var7 = pm0Var2.c;
                z14 z14Var8 = pm0Var2.b;
                qm0 qm0Var4 = (qm0) pm0Var2.a;
                try {
                    ih0.E(obj);
                    activity2 = activity3;
                    z14Var5 = z14Var7;
                    qm0Var3 = qm0Var4;
                    z14Var6 = z14Var8;
                    fi2Var = (defpackage.fi2) obj;
                    if (fi2Var instanceof m21) {
                        if (fi2Var instanceof u21) {
                            String str3 = (String) ((u21) fi2Var).b;
                            pm0Var2.a = z14Var6;
                            pm0Var2.b = z14Var5;
                            pm0Var2.c = null;
                            pm0Var2.d = null;
                            pm0Var2.g = 3;
                            break;
                        }
                        defpackage.lo2.g(z14Var5, null);
                        return mo1Var;
                    }
                    pm0Var2.a = z14Var6;
                    pm0Var2.b = z14Var5;
                    pm0Var2.c = null;
                    pm0Var2.d = null;
                    pm0Var2.g = 2;
                    qm0Var3.getClass();
                    objA = a(qm0Var3, (String) null, activity2, false, (defpackage.eq) pm0Var2, 10);
                    if (objA == arVar) {
                        objA = mo1Var;
                    }
                    if (objA == arVar) {
                        return arVar;
                    }
                    defpackage.lo2.g(z14Var5, null);
                    return mo1Var;
                } catch (Throwable th9) {
                    tk1Var2 = th9;
                    z14Var5 = z14Var7;
                    z14Var4 = z14Var8;
                    z14Var4.b(tk1Var2);
                    if (!(tk1Var2 instanceof de2)) {
                        throw tk1Var2;
                    }
                    if (!(tk1Var2 instanceof tk1)) {
                        z14Var4.a(tk1Var2);
                    }
                    if (!(tk1Var2 instanceof tk1)) {
                        throw new n41(tk1Var2);
                    }
                    if (!(tk1Var2 instanceof CancellationException)) {
                        throw new a21(tk1Var2);
                    }
                    if (tk1Var2 instanceof a31) {
                        throw tk1Var2;
                    }
                    throw new f21(tk1Var2);
                }
            case 2:
            case 3:
                z14Var5 = pm0Var2.b;
                z14Var4 = (z14) pm0Var2.a;
                try {
                    ih0.E(obj);
                    defpackage.lo2.g(z14Var5, null);
                    return mo1Var;
                } catch (Throwable th10) {
                    tk1Var2 = th10;
                    z14Var4.b(tk1Var2);
                    if (!(tk1Var2 instanceof de2)) {
                        throw tk1Var2;
                    }
                    if (!(tk1Var2 instanceof tk1)) {
                        z14Var4.a(tk1Var2);
                    }
                    if (!(tk1Var2 instanceof tk1)) {
                        throw new n41(tk1Var2);
                    }
                    if (!(tk1Var2 instanceof CancellationException)) {
                        throw new a21(tk1Var2);
                    }
                    if (tk1Var2 instanceof a31) {
                        throw tk1Var2;
                    }
                    throw new f21(tk1Var2);
                }
            case 4:
                Activity activity4 = pm0Var2.d;
                z14 z14Var9 = pm0Var2.c;
                z14 z14Var10 = pm0Var2.b;
                qm0 qm0Var5 = (qm0) pm0Var2.a;
                try {
                    ih0.E(obj);
                    z14Var3 = z14Var10;
                    activity = activity4;
                    z14Var2 = z14Var9;
                    qm0Var2 = qm0Var5;
                    fi2Var2 = (defpackage.fi2) obj;
                    if (fi2Var2 instanceof m21) {
                        if (fi2Var2 instanceof u21) {
                            String str4 = (String) ((u21) fi2Var2).b;
                            pm0Var2.a = z14Var3;
                            pm0Var2.b = z14Var2;
                            pm0Var2.c = null;
                            pm0Var2.d = null;
                            pm0Var2.g = 6;
                            break;
                        }
                        defpackage.lo2.g(z14Var2, null);
                        return mo1Var;
                    }
                    pm0Var2.a = z14Var3;
                    pm0Var2.b = z14Var2;
                    pm0Var2.c = null;
                    pm0Var2.d = null;
                    pm0Var2.g = 5;
                    qm0Var2.getClass();
                    objA2 = a(qm0Var2, (String) null, activity, false, (defpackage.eq) pm0Var2, 10);
                    if (objA2 == arVar) {
                        objA2 = mo1Var;
                    }
                    if (objA2 == arVar) {
                        return arVar;
                    }
                    defpackage.lo2.g(z14Var2, null);
                    return mo1Var;
                } catch (Throwable th11) {
                    tk1Var = th11;
                    z14Var2 = z14Var9;
                    z14Var = z14Var10;
                    z14Var.b(tk1Var);
                    if (!(tk1Var instanceof de2)) {
                        throw tk1Var;
                    }
                    if (!(tk1Var instanceof tk1) && !(tk1Var instanceof CancellationException)) {
                        z14Var.a(tk1Var);
                    }
                    if (!(tk1Var instanceof tk1)) {
                        throw new n41(tk1Var);
                    }
                    if (!(tk1Var instanceof CancellationException)) {
                        throw new a21(tk1Var);
                    }
                    if (tk1Var instanceof a31) {
                        throw tk1Var;
                    }
                    throw new f21(tk1Var);
                }
            case 5:
            case 6:
                z14Var2 = pm0Var2.b;
                z14Var = (z14) pm0Var2.a;
                try {
                    ih0.E(obj);
                    defpackage.lo2.g(z14Var2, null);
                    return mo1Var;
                } catch (Throwable th12) {
                    tk1Var = th12;
                    z14Var.b(tk1Var);
                    if (!(tk1Var instanceof de2)) {
                        throw tk1Var;
                    }
                    if (!(tk1Var instanceof tk1)) {
                        z14Var.a(tk1Var);
                    }
                    if (!(tk1Var instanceof tk1)) {
                        throw new n41(tk1Var);
                    }
                    if (!(tk1Var instanceof CancellationException)) {
                        throw new a21(tk1Var);
                    }
                    if (tk1Var instanceof a31) {
                        throw tk1Var;
                    }
                    throw new f21(tk1Var);
                }
            default:
                cw1.t("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(defpackage.eq eqVar) throws Throwable {
        wl0 wl0Var;
        t41 t41Var;
        qm0 qm0Var;
        if (eqVar instanceof wl0) {
            wl0Var = (wl0) eqVar;
            int i = wl0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                wl0Var.f = i - Integer.MIN_VALUE;
            } else {
                wl0Var = new wl0(this, eqVar);
            }
        } else {
            wl0Var = new wl0(this, eqVar);
        }
        Object objA = wl0Var.d;
        int i2 = wl0Var.f;
        if (i2 == 0) {
            ih0.E(objA);
            iz0 iz0Var = this.f;
            iz0Var.getClass();
            String str = (String) iz0Var.a("gads:drx_debug:debug_device_linking_url", "https://www.google.com/dfp/linkDevice", is.a$25);
            wl0Var.a = this;
            t41Var = this.g;
            wl0Var.b = t41Var;
            wl0Var.c = this;
            wl0Var.f = 1;
            String str2 = this.l;
            bi1 bi1Var = this.j;
            bi1Var.getClass();
            objA = bi1.a(bi1Var, str, str2, null, wl0Var);
            Object obj = defpackage.ar.a;
            if (objA == obj) {
                return obj;
            }
            qm0Var = this;
        } else {
            if (i2 != 1) {
                cw1.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = wl0Var.c;
            t41Var = wl0Var.b;
            qm0Var = wl0Var.a;
            ih0.E(objA);
        }
        this.getClass();
        Intent intent = new Intent("android.intent.action.VIEW", (Uri) objA);
        Bundle bundle = new Bundle();
        bundle.putBinder("android.support.customtabs.extra.SESSION", null);
        String str3 = this.p;
        if (str3 == null) {
            th0.U("packageName");
            throw null;
        }
        bundle.putString("com.android.browser.application_id", str3);
        intent.putExtras(bundle);
        t41Var.a(intent);
        qm0Var.k.set(false);
        return defpackage.mo1.a;
    }

    /* JADX WARN: Code duplicated, block: B:114:0x0218 A[Catch: all -> 0x0224, TryCatch #1 {all -> 0x0224, blocks: (B:112:0x0211, B:114:0x0218, B:116:0x021c, B:118:0x0220, B:121:0x0227, B:123:0x022b, B:125:0x022f, B:127:0x0233, B:128:0x0234, B:129:0x0239, B:130:0x023a, B:131:0x0241, B:132:0x0242, B:133:0x0249, B:134:0x024a), top: B:141:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:123:0x022b A[Catch: all -> 0x0224, TryCatch #1 {all -> 0x0224, blocks: (B:112:0x0211, B:114:0x0218, B:116:0x021c, B:118:0x0220, B:121:0x0227, B:123:0x022b, B:125:0x022f, B:127:0x0233, B:128:0x0234, B:129:0x0239, B:130:0x023a, B:131:0x0241, B:132:0x0242, B:133:0x0249, B:134:0x024a), top: B:141:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:125:0x022f A[Catch: all -> 0x0224, TryCatch #1 {all -> 0x0224, blocks: (B:112:0x0211, B:114:0x0218, B:116:0x021c, B:118:0x0220, B:121:0x0227, B:123:0x022b, B:125:0x022f, B:127:0x0233, B:128:0x0234, B:129:0x0239, B:130:0x023a, B:131:0x0241, B:132:0x0242, B:133:0x0249, B:134:0x024a), top: B:141:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:127:0x0233 A[Catch: all -> 0x0224, TryCatch #1 {all -> 0x0224, blocks: (B:112:0x0211, B:114:0x0218, B:116:0x021c, B:118:0x0220, B:121:0x0227, B:123:0x022b, B:125:0x022f, B:127:0x0233, B:128:0x0234, B:129:0x0239, B:130:0x023a, B:131:0x0241, B:132:0x0242, B:133:0x0249, B:134:0x024a), top: B:141:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:128:0x0234 A[Catch: all -> 0x0224, TryCatch #1 {all -> 0x0224, blocks: (B:112:0x0211, B:114:0x0218, B:116:0x021c, B:118:0x0220, B:121:0x0227, B:123:0x022b, B:125:0x022f, B:127:0x0233, B:128:0x0234, B:129:0x0239, B:130:0x023a, B:131:0x0241, B:132:0x0242, B:133:0x0249, B:134:0x024a), top: B:141:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:130:0x023a A[Catch: all -> 0x0224, TryCatch #1 {all -> 0x0224, blocks: (B:112:0x0211, B:114:0x0218, B:116:0x021c, B:118:0x0220, B:121:0x0227, B:123:0x022b, B:125:0x022f, B:127:0x0233, B:128:0x0234, B:129:0x0239, B:130:0x023a, B:131:0x0241, B:132:0x0242, B:133:0x0249, B:134:0x024a), top: B:141:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:132:0x0242 A[Catch: all -> 0x0224, TryCatch #1 {all -> 0x0224, blocks: (B:112:0x0211, B:114:0x0218, B:116:0x021c, B:118:0x0220, B:121:0x0227, B:123:0x022b, B:125:0x022f, B:127:0x0233, B:128:0x0234, B:129:0x0239, B:130:0x023a, B:131:0x0241, B:132:0x0242, B:133:0x0249, B:134:0x024a), top: B:141:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:134:0x024a A[Catch: all -> 0x0224, TRY_LEAVE, TryCatch #1 {all -> 0x0224, blocks: (B:112:0x0211, B:114:0x0218, B:116:0x021c, B:118:0x0220, B:121:0x0227, B:123:0x022b, B:125:0x022f, B:127:0x0233, B:128:0x0234, B:129:0x0239, B:130:0x023a, B:131:0x0241, B:132:0x0242, B:133:0x0249, B:134:0x024a), top: B:141:0x0211 }] */
    /* JADX WARN: Code duplicated, block: B:57:0x012a A[Catch: all -> 0x0136, TryCatch #2 {all -> 0x0136, blocks: (B:55:0x0123, B:57:0x012a, B:59:0x012e, B:61:0x0132, B:64:0x0139, B:66:0x013d, B:68:0x0141, B:70:0x0145, B:71:0x0146, B:72:0x014b, B:73:0x014c, B:74:0x0153, B:75:0x0154, B:76:0x015b, B:77:0x015c), top: B:142:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x013d A[Catch: all -> 0x0136, TryCatch #2 {all -> 0x0136, blocks: (B:55:0x0123, B:57:0x012a, B:59:0x012e, B:61:0x0132, B:64:0x0139, B:66:0x013d, B:68:0x0141, B:70:0x0145, B:71:0x0146, B:72:0x014b, B:73:0x014c, B:74:0x0153, B:75:0x0154, B:76:0x015b, B:77:0x015c), top: B:142:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0141 A[Catch: all -> 0x0136, TryCatch #2 {all -> 0x0136, blocks: (B:55:0x0123, B:57:0x012a, B:59:0x012e, B:61:0x0132, B:64:0x0139, B:66:0x013d, B:68:0x0141, B:70:0x0145, B:71:0x0146, B:72:0x014b, B:73:0x014c, B:74:0x0153, B:75:0x0154, B:76:0x015b, B:77:0x015c), top: B:142:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x0145 A[Catch: all -> 0x0136, TryCatch #2 {all -> 0x0136, blocks: (B:55:0x0123, B:57:0x012a, B:59:0x012e, B:61:0x0132, B:64:0x0139, B:66:0x013d, B:68:0x0141, B:70:0x0145, B:71:0x0146, B:72:0x014b, B:73:0x014c, B:74:0x0153, B:75:0x0154, B:76:0x015b, B:77:0x015c), top: B:142:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0146 A[Catch: all -> 0x0136, TryCatch #2 {all -> 0x0136, blocks: (B:55:0x0123, B:57:0x012a, B:59:0x012e, B:61:0x0132, B:64:0x0139, B:66:0x013d, B:68:0x0141, B:70:0x0145, B:71:0x0146, B:72:0x014b, B:73:0x014c, B:74:0x0153, B:75:0x0154, B:76:0x015b, B:77:0x015c), top: B:142:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:73:0x014c A[Catch: all -> 0x0136, TryCatch #2 {all -> 0x0136, blocks: (B:55:0x0123, B:57:0x012a, B:59:0x012e, B:61:0x0132, B:64:0x0139, B:66:0x013d, B:68:0x0141, B:70:0x0145, B:71:0x0146, B:72:0x014b, B:73:0x014c, B:74:0x0153, B:75:0x0154, B:76:0x015b, B:77:0x015c), top: B:142:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:75:0x0154 A[Catch: all -> 0x0136, TryCatch #2 {all -> 0x0136, blocks: (B:55:0x0123, B:57:0x012a, B:59:0x012e, B:61:0x0132, B:64:0x0139, B:66:0x013d, B:68:0x0141, B:70:0x0145, B:71:0x0146, B:72:0x014b, B:73:0x014c, B:74:0x0153, B:75:0x0154, B:76:0x015b, B:77:0x015c), top: B:142:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x015c A[Catch: all -> 0x0136, TRY_LEAVE, TryCatch #2 {all -> 0x0136, blocks: (B:55:0x0123, B:57:0x012a, B:59:0x012e, B:61:0x0132, B:64:0x0139, B:66:0x013d, B:68:0x0141, B:70:0x0145, B:71:0x0146, B:72:0x014b, B:73:0x014c, B:74:0x0153, B:75:0x0154, B:76:0x015b, B:77:0x015c), top: B:142:0x0123 }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ea, code lost:
    
        if (defpackage.bw1.x(r7, r8, r3) == r4) goto L102;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00fa, code lost:
    
        if (defpackage.bw1.x(r7, r8, r3) == r4) goto L102;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object d(defpackage.eq eqVar) throws Throwable {
        xl0 xl0Var;
        z14 z14VarA;
        z14 z14Var;
        z14 z14Var2;
        z14 z14VarA2;
        z14 z14Var3;
        z14 z14Var4;
        z14 z14Var5;
        z14 z14Var6;
        final qm0 qm0Var = this;
        defpackage.mo1 mo1Var = defpackage.mo1.a;
        if (eqVar instanceof xl0) {
            xl0Var = (xl0) eqVar;
            int i = xl0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                xl0Var.f = i - Integer.MIN_VALUE;
            } else {
                xl0Var = new xl0(qm0Var, eqVar);
            }
        } else {
            xl0Var = new xl0(qm0Var, eqVar);
        }
        Object obj = xl0Var.d;
        defpackage.ar arVar = defpackage.ar.a;
        int i2 = xl0Var.f;
        dq dqVar = null;
        if (i2 == 0) {
            ih0.E(obj);
            jd3 jd3Var = qm0Var.c;
            w31 w31Var = w31.X0;
            s24 s24Var = qm0Var.o;
            p10 p10Var = p10.a;
            if (p24.b().a == null) {
                z14VarA2 = jd3.a(jd3Var, w31Var, p10Var, s24Var);
                try {
                    Activity activityG = qm0Var.e.g();
                    if (activityG == null) {
                        f34.a(6, "No Activity context available for displaying the ad info dialog.", null);
                        qm0Var.k.set(false);
                        z14VarA2.close();
                        return mo1Var;
                    }
                    String str = qm0Var.m;
                    if (str == null) {
                        str = "";
                    }
                    final String strA = qm0Var.a(str, false);
                    String str2 = qm0Var.m;
                    if (str2 == null) {
                        str2 = "";
                    }
                    try {
                        AlertDialog.Builder negativeButton = new AlertDialog.Builder(activityG, R.style.Theme.Material.Dialog.Alert).setMessage(qm0Var.a(str2, true)).setTitle("Ad Information").setOnDismissListener(new defpackage.eb2(qm0Var, 2)).setNegativeButton("Close", new cb2(3, qm0Var));
                        if (qm0Var.f.Y0()) {
                            final int i3 = 0;
                            negativeButton.setNeutralButton("Copy", new DialogInterface.OnClickListener(qm0Var) { // from class: db2
                                public final /* synthetic */ qm0 b;

                                {
                                    this.b = qm0Var;
                                }

                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i4) {
                                    int i5 = i3;
                                    String str3 = strA;
                                    qm0 qm0Var2 = this.b;
                                    switch (i5) {
                                        case 0:
                                            qm0.a(qm0Var2, str3);
                                            break;
                                        default:
                                            qm0.b(qm0Var2, str3);
                                            break;
                                    }
                                }
                            });
                        }
                        final int i4 = 1;
                        negativeButton.setPositiveButton("Share", new DialogInterface.OnClickListener(qm0Var) { // from class: db2
                            public final /* synthetic */ qm0 b;

                            {
                                this.b = qm0Var;
                            }

                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i5) {
                                int i6 = i4;
                                String str3 = strA;
                                qm0 qm0Var2 = this.b;
                                switch (i6) {
                                    case 0:
                                        qm0.a(qm0Var2, str3);
                                        break;
                                    default:
                                        qm0.b(qm0Var2, str3);
                                        break;
                                }
                            }
                        });
                        pq pqVar = qm0Var.a;
                        bm0 bm0Var = new bm0(negativeButton, dqVar, 3);
                        xl0Var.a = qm0Var;
                        xl0Var.b = z14VarA2;
                        xl0Var.c = z14VarA2;
                        xl0Var.f = 1;
                    } catch (Throwable th) {
                        th = th;
                        z14Var4 = z14VarA2;
                        z14 z14VarA3 = p24.a();
                        z14VarA3.e().m = false;
                        z14VarA3.a(th);
                        qm0Var.k.set(false);
                        qm0Var.d.a("Failed to show ad info dialog", th);
                        z14Var5 = z14VarA2;
                        defpackage.lo2.g(z14Var5, null);
                        return mo1Var;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    z14Var3 = z14VarA2;
                    z14VarA2.b(th);
                    if (!(th instanceof de2)) {
                        throw th;
                    }
                    if (!(th instanceof tk1) && !(th instanceof CancellationException)) {
                        z14VarA2.a(th);
                    }
                    if (!(th instanceof tk1)) {
                        throw new n41(th);
                    }
                    if (!(th instanceof CancellationException)) {
                        throw new a21(th);
                    }
                    if (th instanceof a31) {
                        throw th;
                    }
                    throw new f21(th);
                }
            } else {
                z14VarA = p24.a(w31Var, p10Var, true);
                try {
                    Activity activityG2 = qm0Var.e.g();
                    if (activityG2 == null) {
                        f34.a(6, "No Activity context available for displaying the ad info dialog.", null);
                        qm0Var.k.set(false);
                        z14VarA.close();
                        return mo1Var;
                    }
                    String str3 = qm0Var.m;
                    if (str3 == null) {
                        str3 = "";
                    }
                    final String strA2 = qm0Var.a(str3, false);
                    String str4 = qm0Var.m;
                    if (str4 == null) {
                        str4 = "";
                    }
                    try {
                        AlertDialog.Builder negativeButton2 = new AlertDialog.Builder(activityG2, R.style.Theme.Material.Dialog.Alert).setMessage(qm0Var.a(str4, true)).setTitle("Ad Information").setOnDismissListener(new defpackage.eb2(qm0Var, 2)).setNegativeButton("Close", new cb2(3, qm0Var));
                        if (qm0Var.f.Y0()) {
                            final int i5 = 0;
                            negativeButton2.setNeutralButton("Copy", new DialogInterface.OnClickListener(qm0Var) { // from class: db2
                                public final /* synthetic */ qm0 b;

                                {
                                    this.b = qm0Var;
                                }

                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i6) {
                                    int i7 = i5;
                                    String str5 = strA2;
                                    qm0 qm0Var2 = this.b;
                                    switch (i7) {
                                        case 0:
                                            qm0.a(qm0Var2, str5);
                                            break;
                                        default:
                                            qm0.b(qm0Var2, str5);
                                            break;
                                    }
                                }
                            });
                        }
                        final int i6 = 1;
                        negativeButton2.setPositiveButton("Share", new DialogInterface.OnClickListener(qm0Var) { // from class: db2
                            public final /* synthetic */ qm0 b;

                            {
                                this.b = qm0Var;
                            }

                            @Override // android.content.DialogInterface.OnClickListener
                            public final void onClick(DialogInterface dialogInterface, int i7) {
                                int i8 = i6;
                                String str5 = strA2;
                                qm0 qm0Var2 = this.b;
                                switch (i8) {
                                    case 0:
                                        qm0.a(qm0Var2, str5);
                                        break;
                                    default:
                                        qm0.b(qm0Var2, str5);
                                        break;
                                }
                            }
                        });
                        pq pqVar2 = qm0Var.a;
                        bm0 bm0Var2 = new bm0(negativeButton2, dqVar, 3);
                        xl0Var.a = qm0Var;
                        xl0Var.b = z14VarA;
                        xl0Var.c = z14VarA;
                        xl0Var.f = 2;
                    } catch (Throwable th3) {
                        th = th3;
                        z14Var2 = z14VarA;
                        z14 z14VarA4 = p24.a();
                        z14VarA4.e().m = false;
                        z14VarA4.a(th);
                        qm0Var.k.set(false);
                        qm0Var.d.a("Failed to show ad info dialog", th);
                        z14Var6 = z14VarA;
                        defpackage.lo2.g(z14Var6, null);
                        return mo1Var;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    z14Var = z14VarA;
                    z14VarA.b(th);
                    if (!(th instanceof de2)) {
                        throw th;
                    }
                    if (!(th instanceof tk1)) {
                        z14VarA.a(th);
                    }
                    if (!(th instanceof tk1)) {
                        throw new n41(th);
                    }
                    if (!(th instanceof CancellationException)) {
                        throw new a21(th);
                    }
                    if (th instanceof a31) {
                        throw th;
                    }
                    throw new f21(th);
                }
            }
            return arVar;
        }
        if (i2 == 1) {
            z14Var5 = xl0Var.c;
            z14Var4 = xl0Var.b;
            qm0 qm0Var2 = xl0Var.a;
            try {
                ih0.E(obj);
            } catch (Throwable th5) {
                th = th5;
                z14VarA2 = z14Var5;
                qm0Var = qm0Var2;
                try {
                    z14 z14VarA5 = p24.a();
                    z14VarA5.e().m = false;
                    z14VarA5.a(th);
                    qm0Var.k.set(false);
                    qm0Var.d.a("Failed to show ad info dialog", th);
                    z14Var5 = z14VarA2;
                } catch (Throwable th6) {
                    th = th6;
                    z14Var3 = z14VarA2;
                    z14VarA2 = z14Var4;
                    try {
                        z14VarA2.b(th);
                        if (!(th instanceof de2)) {
                            throw th;
                        }
                        if (!(th instanceof tk1)) {
                            z14VarA2.a(th);
                        }
                        if (!(th instanceof tk1)) {
                            throw new n41(th);
                        }
                        if (!(th instanceof CancellationException)) {
                            throw new a21(th);
                        }
                        if (th instanceof a31) {
                            throw th;
                        }
                        throw new f21(th);
                    } catch (Throwable th7) {
                        try {
                            throw th7;
                        } catch (Throwable th8) {
                            defpackage.lo2.g(z14Var3, th7);
                            throw th8;
                        }
                    }
                }
            }
            defpackage.lo2.g(z14Var5, null);
        } else {
            if (i2 != 2) {
                cw1.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z14Var6 = xl0Var.c;
            z14Var2 = xl0Var.b;
            qm0 qm0Var3 = xl0Var.a;
            try {
                ih0.E(obj);
            } catch (Throwable th9) {
                th = th9;
                z14VarA = z14Var6;
                qm0Var = qm0Var3;
                try {
                    z14 z14VarA6 = p24.a();
                    z14VarA6.e().m = false;
                    z14VarA6.a(th);
                    qm0Var.k.set(false);
                    qm0Var.d.a("Failed to show ad info dialog", th);
                    z14Var6 = z14VarA;
                } catch (Throwable th10) {
                    th = th10;
                    z14Var = z14VarA;
                    z14VarA = z14Var2;
                    try {
                        z14VarA.b(th);
                        if (!(th instanceof de2)) {
                            throw th;
                        }
                        if (!(th instanceof tk1) && !(th instanceof CancellationException)) {
                            z14VarA.a(th);
                        }
                        if (!(th instanceof tk1)) {
                            throw new n41(th);
                        }
                        if (!(th instanceof CancellationException)) {
                            throw new a21(th);
                        }
                        if (th instanceof a31) {
                            throw th;
                        }
                        throw new f21(th);
                    } catch (Throwable th11) {
                        try {
                            throw th11;
                        } catch (Throwable th12) {
                            defpackage.lo2.g(z14Var, th11);
                            throw th12;
                        }
                    }
                }
            }
            defpackage.lo2.g(z14Var6, null);
        }
        return mo1Var;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0297  */
    /* JADX WARN: Code duplicated, block: B:121:0x02d3 A[Catch: all -> 0x02df, TryCatch #19 {all -> 0x02df, blocks: (B:119:0x02cc, B:121:0x02d3, B:123:0x02d7, B:125:0x02db, B:128:0x02e2, B:130:0x02e6, B:132:0x02ea, B:134:0x02ee, B:135:0x02ef, B:136:0x02f4, B:137:0x02f5, B:138:0x02fc, B:139:0x02fd, B:140:0x0304, B:141:0x0305), top: B:265:0x02cc }] */
    /* JADX WARN: Code duplicated, block: B:123:0x02d7 A[Catch: all -> 0x02df, TryCatch #19 {all -> 0x02df, blocks: (B:119:0x02cc, B:121:0x02d3, B:123:0x02d7, B:125:0x02db, B:128:0x02e2, B:130:0x02e6, B:132:0x02ea, B:134:0x02ee, B:135:0x02ef, B:136:0x02f4, B:137:0x02f5, B:138:0x02fc, B:139:0x02fd, B:140:0x0304, B:141:0x0305), top: B:265:0x02cc }] */
    /* JADX WARN: Code duplicated, block: B:130:0x02e6 A[Catch: all -> 0x02df, TryCatch #19 {all -> 0x02df, blocks: (B:119:0x02cc, B:121:0x02d3, B:123:0x02d7, B:125:0x02db, B:128:0x02e2, B:130:0x02e6, B:132:0x02ea, B:134:0x02ee, B:135:0x02ef, B:136:0x02f4, B:137:0x02f5, B:138:0x02fc, B:139:0x02fd, B:140:0x0304, B:141:0x0305), top: B:265:0x02cc }] */
    /* JADX WARN: Code duplicated, block: B:132:0x02ea A[Catch: all -> 0x02df, TryCatch #19 {all -> 0x02df, blocks: (B:119:0x02cc, B:121:0x02d3, B:123:0x02d7, B:125:0x02db, B:128:0x02e2, B:130:0x02e6, B:132:0x02ea, B:134:0x02ee, B:135:0x02ef, B:136:0x02f4, B:137:0x02f5, B:138:0x02fc, B:139:0x02fd, B:140:0x0304, B:141:0x0305), top: B:265:0x02cc }] */
    /* JADX WARN: Code duplicated, block: B:134:0x02ee A[Catch: all -> 0x02df, TryCatch #19 {all -> 0x02df, blocks: (B:119:0x02cc, B:121:0x02d3, B:123:0x02d7, B:125:0x02db, B:128:0x02e2, B:130:0x02e6, B:132:0x02ea, B:134:0x02ee, B:135:0x02ef, B:136:0x02f4, B:137:0x02f5, B:138:0x02fc, B:139:0x02fd, B:140:0x0304, B:141:0x0305), top: B:265:0x02cc }] */
    /* JADX WARN: Code duplicated, block: B:135:0x02ef A[Catch: all -> 0x02df, TryCatch #19 {all -> 0x02df, blocks: (B:119:0x02cc, B:121:0x02d3, B:123:0x02d7, B:125:0x02db, B:128:0x02e2, B:130:0x02e6, B:132:0x02ea, B:134:0x02ee, B:135:0x02ef, B:136:0x02f4, B:137:0x02f5, B:138:0x02fc, B:139:0x02fd, B:140:0x0304, B:141:0x0305), top: B:265:0x02cc }] */
    /* JADX WARN: Code duplicated, block: B:137:0x02f5 A[Catch: all -> 0x02df, TryCatch #19 {all -> 0x02df, blocks: (B:119:0x02cc, B:121:0x02d3, B:123:0x02d7, B:125:0x02db, B:128:0x02e2, B:130:0x02e6, B:132:0x02ea, B:134:0x02ee, B:135:0x02ef, B:136:0x02f4, B:137:0x02f5, B:138:0x02fc, B:139:0x02fd, B:140:0x0304, B:141:0x0305), top: B:265:0x02cc }] */
    /* JADX WARN: Code duplicated, block: B:139:0x02fd A[Catch: all -> 0x02df, TryCatch #19 {all -> 0x02df, blocks: (B:119:0x02cc, B:121:0x02d3, B:123:0x02d7, B:125:0x02db, B:128:0x02e2, B:130:0x02e6, B:132:0x02ea, B:134:0x02ee, B:135:0x02ef, B:136:0x02f4, B:137:0x02f5, B:138:0x02fc, B:139:0x02fd, B:140:0x0304, B:141:0x0305), top: B:265:0x02cc }] */
    /* JADX WARN: Code duplicated, block: B:141:0x0305 A[Catch: all -> 0x02df, TRY_LEAVE, TryCatch #19 {all -> 0x02df, blocks: (B:119:0x02cc, B:121:0x02d3, B:123:0x02d7, B:125:0x02db, B:128:0x02e2, B:130:0x02e6, B:132:0x02ea, B:134:0x02ee, B:135:0x02ef, B:136:0x02f4, B:137:0x02f5, B:138:0x02fc, B:139:0x02fd, B:140:0x0304, B:141:0x0305), top: B:265:0x02cc }] */
    /* JADX WARN: Code duplicated, block: B:158:0x0348 A[Catch: all -> 0x0074, TryCatch #16 {all -> 0x0074, blocks: (B:18:0x0068, B:24:0x007e, B:27:0x0093, B:162:0x036b, B:164:0x0373, B:171:0x0393, B:30:0x00a7, B:156:0x0340, B:158:0x0348), top: B:255:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:160:0x0364  */
    /* JADX WARN: Code duplicated, block: B:161:0x0366  */
    /* JADX WARN: Code duplicated, block: B:164:0x0373 A[Catch: all -> 0x0074, TRY_LEAVE, TryCatch #16 {all -> 0x0074, blocks: (B:18:0x0068, B:24:0x007e, B:27:0x0093, B:162:0x036b, B:164:0x0373, B:171:0x0393, B:30:0x00a7, B:156:0x0340, B:158:0x0348), top: B:255:0x0033 }] */
    /* JADX WARN: Code duplicated, block: B:169:0x038c  */
    /* JADX WARN: Code duplicated, block: B:170:0x038e  */
    /* JADX WARN: Code duplicated, block: B:174:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:177:0x03f0  */
    /* JADX WARN: Code duplicated, block: B:179:0x03f3  */
    /* JADX WARN: Code duplicated, block: B:180:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:181:0x03f7  */
    /* JADX WARN: Code duplicated, block: B:190:0x045d  */
    /* JADX WARN: Code duplicated, block: B:209:0x0496 A[Catch: all -> 0x04a2, TryCatch #2 {all -> 0x04a2, blocks: (B:207:0x048f, B:209:0x0496, B:211:0x049a, B:213:0x049e, B:216:0x04a5, B:218:0x04a9, B:220:0x04ad, B:222:0x04b1, B:223:0x04b2, B:224:0x04b7, B:225:0x04b8, B:226:0x04bf, B:227:0x04c0, B:228:0x04c7, B:229:0x04c8), top: B:238:0x048f }] */
    /* JADX WARN: Code duplicated, block: B:211:0x049a A[Catch: all -> 0x04a2, TryCatch #2 {all -> 0x04a2, blocks: (B:207:0x048f, B:209:0x0496, B:211:0x049a, B:213:0x049e, B:216:0x04a5, B:218:0x04a9, B:220:0x04ad, B:222:0x04b1, B:223:0x04b2, B:224:0x04b7, B:225:0x04b8, B:226:0x04bf, B:227:0x04c0, B:228:0x04c7, B:229:0x04c8), top: B:238:0x048f }] */
    /* JADX WARN: Code duplicated, block: B:218:0x04a9 A[Catch: all -> 0x04a2, TryCatch #2 {all -> 0x04a2, blocks: (B:207:0x048f, B:209:0x0496, B:211:0x049a, B:213:0x049e, B:216:0x04a5, B:218:0x04a9, B:220:0x04ad, B:222:0x04b1, B:223:0x04b2, B:224:0x04b7, B:225:0x04b8, B:226:0x04bf, B:227:0x04c0, B:228:0x04c7, B:229:0x04c8), top: B:238:0x048f }] */
    /* JADX WARN: Code duplicated, block: B:220:0x04ad A[Catch: all -> 0x04a2, TryCatch #2 {all -> 0x04a2, blocks: (B:207:0x048f, B:209:0x0496, B:211:0x049a, B:213:0x049e, B:216:0x04a5, B:218:0x04a9, B:220:0x04ad, B:222:0x04b1, B:223:0x04b2, B:224:0x04b7, B:225:0x04b8, B:226:0x04bf, B:227:0x04c0, B:228:0x04c7, B:229:0x04c8), top: B:238:0x048f }] */
    /* JADX WARN: Code duplicated, block: B:222:0x04b1 A[Catch: all -> 0x04a2, TryCatch #2 {all -> 0x04a2, blocks: (B:207:0x048f, B:209:0x0496, B:211:0x049a, B:213:0x049e, B:216:0x04a5, B:218:0x04a9, B:220:0x04ad, B:222:0x04b1, B:223:0x04b2, B:224:0x04b7, B:225:0x04b8, B:226:0x04bf, B:227:0x04c0, B:228:0x04c7, B:229:0x04c8), top: B:238:0x048f }] */
    /* JADX WARN: Code duplicated, block: B:223:0x04b2 A[Catch: all -> 0x04a2, TryCatch #2 {all -> 0x04a2, blocks: (B:207:0x048f, B:209:0x0496, B:211:0x049a, B:213:0x049e, B:216:0x04a5, B:218:0x04a9, B:220:0x04ad, B:222:0x04b1, B:223:0x04b2, B:224:0x04b7, B:225:0x04b8, B:226:0x04bf, B:227:0x04c0, B:228:0x04c7, B:229:0x04c8), top: B:238:0x048f }] */
    /* JADX WARN: Code duplicated, block: B:225:0x04b8 A[Catch: all -> 0x04a2, TryCatch #2 {all -> 0x04a2, blocks: (B:207:0x048f, B:209:0x0496, B:211:0x049a, B:213:0x049e, B:216:0x04a5, B:218:0x04a9, B:220:0x04ad, B:222:0x04b1, B:223:0x04b2, B:224:0x04b7, B:225:0x04b8, B:226:0x04bf, B:227:0x04c0, B:228:0x04c7, B:229:0x04c8), top: B:238:0x048f }] */
    /* JADX WARN: Code duplicated, block: B:227:0x04c0 A[Catch: all -> 0x04a2, TryCatch #2 {all -> 0x04a2, blocks: (B:207:0x048f, B:209:0x0496, B:211:0x049a, B:213:0x049e, B:216:0x04a5, B:218:0x04a9, B:220:0x04ad, B:222:0x04b1, B:223:0x04b2, B:224:0x04b7, B:225:0x04b8, B:226:0x04bf, B:227:0x04c0, B:228:0x04c7, B:229:0x04c8), top: B:238:0x048f }] */
    /* JADX WARN: Code duplicated, block: B:229:0x04c8 A[Catch: all -> 0x04a2, TRY_LEAVE, TryCatch #2 {all -> 0x04a2, blocks: (B:207:0x048f, B:209:0x0496, B:211:0x049a, B:213:0x049e, B:216:0x04a5, B:218:0x04a9, B:220:0x04ad, B:222:0x04b1, B:223:0x04b2, B:224:0x04b7, B:225:0x04b8, B:226:0x04bf, B:227:0x04c0, B:228:0x04c7, B:229:0x04c8), top: B:238:0x048f }] */
    /* JADX WARN: Code duplicated, block: B:68:0x0181 A[Catch: all -> 0x01c3, TryCatch #3 {all -> 0x01c3, blocks: (B:72:0x01a2, B:74:0x01aa, B:84:0x01ce, B:66:0x0179, B:68:0x0181), top: B:240:0x0179 }] */
    /* JADX WARN: Code duplicated, block: B:70:0x019d  */
    /* JADX WARN: Code duplicated, block: B:71:0x019f  */
    /* JADX WARN: Code duplicated, block: B:74:0x01aa A[Catch: all -> 0x01c3, TRY_LEAVE, TryCatch #3 {all -> 0x01c3, blocks: (B:72:0x01a2, B:74:0x01aa, B:84:0x01ce, B:66:0x0179, B:68:0x0181), top: B:240:0x0179 }] */
    /* JADX WARN: Code duplicated, block: B:77:0x01be  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:83:0x01c9  */
    /* JADX WARN: Code duplicated, block: B:87:0x0210  */
    /* JADX WARN: Code duplicated, block: B:90:0x022a  */
    /* JADX WARN: Code duplicated, block: B:92:0x022d  */
    /* JADX WARN: Code duplicated, block: B:93:0x022e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0231  */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0384, code lost:
    
        if (r5.c(r3) == r4) goto L189;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r14v1 */
    /* JADX WARN: Type inference failed for: r14v2 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [ads_mobile_sdk.z14] */
    /* JADX WARN: Type inference failed for: r1v42 */
    /* JADX WARN: Type inference failed for: r1v74 */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v36 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v0, types: [int] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v14, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v16 */
    /* JADX WARN: Type inference failed for: r5v17 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v21 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v35, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v37 */
    /* JADX WARN: Type inference failed for: r6v38 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v40 */
    /* JADX WARN: Type inference failed for: r6v49 */
    /* JADX WARN: Type inference failed for: r6v50 */
    /* JADX WARN: Type inference failed for: r6v51 */
    /* JADX WARN: Type inference failed for: r6v52 */
    /* JADX WARN: Type inference failed for: r6v53 */
    /* JADX WARN: Type inference failed for: r6v54 */
    /* JADX WARN: Type inference failed for: r6v55 */
    /* JADX WARN: Type inference failed for: r6v56 */
    /* JADX WARN: Type inference failed for: r6v57 */
    /* JADX WARN: Type inference failed for: r6v58 */
    /* JADX WARN: Type inference failed for: r6v59 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v60 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(defpackage.eq eqVar) throws Throwable {
        am0 am0Var;
        ?? r6;
        ?? r2;
        ?? r1;
        ?? r7;
        z14 z14VarA;
        defpackage.mo1 mo1Var;
        Activity activityG;
        Object objA;
        z14 z14Var;
        Activity activityG2;
        Closeable closeable;
        ?? r8;
        Activity activity;
        qm0 qm0Var;
        qm0 qm0Var2;
        Activity activity2;
        ?? r9;
        Closeable closeable2;
        ArrayList arrayList;
        int size;
        int size2;
        int size3;
        Object objB;
        final int i;
        ?? r5;
        qm0 qm0Var3;
        final int i2;
        ArrayList arrayList2;
        int i3;
        ?? r10;
        Closeable closeable3;
        Throwable th;
        Closeable closeable4;
        Closeable closeable5;
        int i4;
        Closeable closeable6;
        qm0 qm0Var4;
        final qm0 qm0Var5;
        Object objX;
        Closeable closeable7;
        ?? r11;
        Closeable closeable8;
        Activity activity3;
        qm0 qm0Var6;
        qm0 qm0Var7;
        Object objA2;
        qm0 qm0Var8;
        z14 z14Var2;
        Closeable closeable9;
        ArrayList arrayList3;
        int size4;
        int size5;
        int size6;
        Object objB2;
        ArrayList arrayList4;
        Activity activity4;
        final int i5;
        int i6;
        z14 z14Var3;
        Closeable closeable10;
        Throwable th2;
        Closeable closeable11;
        z14 z14Var4;
        final int i7;
        int i8;
        ?? r4;
        qm0 qm0Var9;
        final qm0 qm0Var10;
        pq pqVar;
        bm0 bm0Var;
        ?? r12;
        z14 z14Var5;
        int i9;
        qm0 qm0Var11 = this;
        defpackage.mo1 mo1Var2 = defpackage.mo1.a;
        if (!(eqVar instanceof am0) || (r7 = (i9 = (am0Var = (am0) eqVar).k) & Integer.MIN_VALUE) == 0) {
            am0Var = new am0(qm0Var11, eqVar);
        } else {
            am0Var.k = i9 - Integer.MIN_VALUE;
        }
        Object objA3 = am0Var.i;
        defpackage.ar arVar = defpackage.ar.a;
        ?? r13 = am0Var.k;
        ?? r14 = "Flick";
        ?? r15 = "Shake";
        try {
            try {
                try {
                    switch (r13) {
                        case 0:
                            ih0.E(objA3);
                            jd3 jd3Var = qm0Var11.c;
                            w31 w31Var = w31.Y0;
                            s24 s24Var = qm0Var11.o;
                            p10 p10Var = p10.a;
                            mo1Var = mo1Var2;
                            if (p24.b().a == null) {
                                dz2 dz2VarA = jd3.a(jd3Var, w31Var, p10Var, s24Var);
                                try {
                                    activityG2 = qm0Var11.e.g();
                                    if (activityG2 == null) {
                                        f34.a(6, "No Activity context available for opening ad inspector settings.", null);
                                        qm0Var11.k.set(false);
                                        dz2VarA.close();
                                        return mo1Var;
                                    }
                                    bi1 bi1Var = qm0Var11.j;
                                    am0Var.a = qm0Var11;
                                    am0Var.b = dz2VarA;
                                    am0Var.c = dz2VarA;
                                    am0Var.d = activityG2;
                                    am0Var.k = 1;
                                    bi1Var.getClass();
                                    Object objA4 = bi1.a(bi1Var, am0Var);
                                    if (objA4 != arVar) {
                                        dz2 dz2Var = dz2VarA;
                                        objA3 = objA4;
                                        closeable = dz2Var;
                                        r8 = dz2Var;
                                        try {
                                            if (((Boolean) objA3).booleanValue()) {
                                                activity = activityG2;
                                                qm0Var = qm0Var11;
                                                closeable2 = closeable;
                                                r9 = r8;
                                                arrayList = new ArrayList();
                                                arrayList.add("None");
                                                size = arrayList.size() - 1;
                                                arrayList.add("Shake");
                                                size2 = arrayList.size() - 1;
                                                arrayList.add("Flick");
                                                size3 = arrayList.size() - 1;
                                                bi1 bi1Var2 = qm0Var.j;
                                                am0Var.a = qm0Var;
                                                am0Var.b = r9;
                                                am0Var.c = closeable2;
                                                am0Var.d = activity;
                                                am0Var.e = arrayList;
                                                am0Var.f = size;
                                                am0Var.g = size2;
                                                am0Var.h = size3;
                                                am0Var.k = 4;
                                                bi1Var2.getClass();
                                                objB = bi1.b(bi1Var2, am0Var);
                                                closeable = closeable2;
                                                r8 = r9;
                                                if (objB != arVar) {
                                                    i = size2;
                                                    r5 = r9;
                                                    qm0Var3 = qm0Var;
                                                    i2 = size3;
                                                    arrayList2 = arrayList;
                                                    i3 = size;
                                                    objA3 = objB;
                                                    closeable5 = closeable2;
                                                    i4 = bb2.a[defpackage.i82.y(((hj1) objA3).y$1())];
                                                    if (i4 != 1) {
                                                        i3 = i2;
                                                    } else if (i4 != 2) {
                                                        i3 = i;
                                                    }
                                                    final AtomicInteger atomicInteger = new AtomicInteger(i3);
                                                    AlertDialog.Builder builder = new AlertDialog.Builder(activity, R.style.Theme.Material.Dialog.Alert);
                                                    builder.setTitle("Setup gesture");
                                                    builder.setSingleChoiceItems((CharSequence[]) arrayList2.toArray(new String[0]), i3, new cb2(4, atomicInteger));
                                                    builder.setOnCancelListener(new hw(3, qm0Var3));
                                                    builder.setNegativeButton("Dismiss", new cb2(2, qm0Var3));
                                                    final int i10 = i3;
                                                    qm0Var5 = qm0Var3;
                                                    qm0Var3 = qm0Var5;
                                                    builder.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: gb2
                                                        @Override // android.content.DialogInterface.OnClickListener
                                                        public final void onClick(DialogInterface dialogInterface, int i11) {
                                                            qm0 qm0Var12 = this.a;
                                                            qm0Var12.getClass();
                                                            f34.a(qm0Var12.b, (xh1) null, new em0(atomicInteger, i10, i2, qm0Var12, i, null), 3);
                                                        }
                                                    });
                                                    pq pqVar2 = qm0Var3.a;
                                                    bm0 bm0Var2 = new bm0(builder, null, 0);
                                                    am0Var.a = qm0Var3;
                                                    am0Var.b = r5;
                                                    am0Var.c = closeable5;
                                                    am0Var.d = null;
                                                    am0Var.e = null;
                                                    am0Var.k = 5;
                                                    objX = bw1.x(pqVar2, bm0Var2, am0Var);
                                                    closeable = closeable5;
                                                    r8 = bm0Var2;
                                                    if (objX != arVar) {
                                                        closeable7 = closeable5;
                                                        defpackage.lo2.g(closeable7, null);
                                                        return mo1Var;
                                                    }
                                                }
                                            } else {
                                                bi1 bi1Var3 = qm0Var11.j;
                                                String str = qm0Var11.l;
                                                wj0 wj0Var = qm0Var11.n;
                                                am0Var.a = qm0Var11;
                                                am0Var.b = r8;
                                                am0Var.c = closeable;
                                                am0Var.d = activityG2;
                                                qm0Var2 = qm0Var11;
                                                am0Var.k = 2;
                                                bi1Var3.getClass();
                                                objA3 = bi1.a(bi1Var3, str, wj0Var, am0Var);
                                                if (objA3 == arVar) {
                                                    closeable = closeable;
                                                    r8 = r8;
                                                } else {
                                                    activity2 = activityG2;
                                                    qm0Var = qm0Var2;
                                                    closeable3 = closeable;
                                                    r10 = r8;
                                                    if (((Boolean) objA3).booleanValue()) {
                                                        activity = activity2;
                                                        closeable2 = closeable3;
                                                        r9 = r10;
                                                        arrayList = new ArrayList();
                                                        arrayList.add("None");
                                                        size = arrayList.size() - 1;
                                                        arrayList.add("Shake");
                                                        size2 = arrayList.size() - 1;
                                                        arrayList.add("Flick");
                                                        size3 = arrayList.size() - 1;
                                                        bi1 bi1Var4 = qm0Var.j;
                                                        am0Var.a = qm0Var;
                                                        am0Var.b = r9;
                                                        am0Var.c = closeable2;
                                                        am0Var.d = activity;
                                                        am0Var.e = arrayList;
                                                        am0Var.f = size;
                                                        am0Var.g = size2;
                                                        am0Var.h = size3;
                                                        am0Var.k = 4;
                                                        bi1Var4.getClass();
                                                        objB = bi1.b(bi1Var4, am0Var);
                                                        closeable = closeable2;
                                                        r8 = r9;
                                                        if (objB != arVar) {
                                                            i = size2;
                                                            r5 = r9;
                                                            qm0Var3 = qm0Var;
                                                            i2 = size3;
                                                            arrayList2 = arrayList;
                                                            i3 = size;
                                                            objA3 = objB;
                                                            closeable5 = closeable2;
                                                            try {
                                                                i4 = bb2.a[defpackage.i82.y(((hj1) objA3).y$1())];
                                                                if (i4 != 1) {
                                                                    i3 = i2;
                                                                } else if (i4 != 2) {
                                                                    i3 = i;
                                                                }
                                                                final AtomicInteger atomicInteger2 = new AtomicInteger(i3);
                                                                try {
                                                                    AlertDialog.Builder builder2 = new AlertDialog.Builder(activity, R.style.Theme.Material.Dialog.Alert);
                                                                    builder2.setTitle("Setup gesture");
                                                                    builder2.setSingleChoiceItems((CharSequence[]) arrayList2.toArray(new String[0]), i3, new cb2(4, atomicInteger2));
                                                                    builder2.setOnCancelListener(new hw(3, qm0Var3));
                                                                    builder2.setNegativeButton("Dismiss", new cb2(2, qm0Var3));
                                                                    final int i11 = i3;
                                                                    qm0Var5 = qm0Var3;
                                                                    try {
                                                                        qm0Var3 = qm0Var5;
                                                                        builder2.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: gb2
                                                                            @Override // android.content.DialogInterface.OnClickListener
                                                                            public final void onClick(DialogInterface dialogInterface, int i12) {
                                                                                qm0 qm0Var12 = this.a;
                                                                                qm0Var12.getClass();
                                                                                f34.a(qm0Var12.b, (xh1) null, new em0(atomicInteger2, i11, i2, qm0Var12, i, null), 3);
                                                                            }
                                                                        });
                                                                        pq pqVar3 = qm0Var3.a;
                                                                        bm0 bm0Var3 = new bm0(builder2, null, 0);
                                                                        am0Var.a = qm0Var3;
                                                                        am0Var.b = r5;
                                                                        am0Var.c = closeable5;
                                                                        am0Var.d = null;
                                                                        am0Var.e = null;
                                                                        am0Var.k = 5;
                                                                        objX = bw1.x(pqVar3, bm0Var3, am0Var);
                                                                        closeable = closeable5;
                                                                        r8 = bm0Var3;
                                                                        if (objX != arVar) {
                                                                            closeable7 = closeable5;
                                                                            defpackage.lo2.g(closeable7, null);
                                                                            return mo1Var;
                                                                        }
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        qm0Var3 = qm0Var5;
                                                                        closeable6 = closeable5;
                                                                        qm0Var4 = qm0Var3;
                                                                        r11 = r5;
                                                                        try {
                                                                            z14 z14VarA2 = p24.a();
                                                                            z14VarA2.e().m = false;
                                                                            z14VarA2.a(th);
                                                                            qm0Var4.k.set(false);
                                                                            qm0Var4.d.a("Failed to show inspector settings dialog", th);
                                                                            closeable7 = closeable6;
                                                                            break;
                                                                        } catch (Throwable th4) {
                                                                            th = th4;
                                                                            r14 = closeable6;
                                                                            r15 = r11;
                                                                            r2 = r14;
                                                                            r1 = r15;
                                                                            try {
                                                                                r1.b(th);
                                                                                if (!(th instanceof de2)) {
                                                                                    throw th;
                                                                                }
                                                                                if (!(th instanceof tk1) && !(th instanceof CancellationException)) {
                                                                                    r1.a(th);
                                                                                }
                                                                                if (!(th instanceof tk1)) {
                                                                                    throw new n41(th);
                                                                                }
                                                                                if (!(th instanceof CancellationException)) {
                                                                                    throw new a21(th);
                                                                                }
                                                                                if (th instanceof a31) {
                                                                                    throw th;
                                                                                }
                                                                                throw new f21(th);
                                                                            } catch (Throwable th5) {
                                                                                try {
                                                                                    throw th5;
                                                                                } catch (Throwable th6) {
                                                                                    defpackage.lo2.g(r2, th5);
                                                                                    throw th6;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                } catch (Throwable th7) {
                                                                    th = th7;
                                                                }
                                                            } catch (Throwable th8) {
                                                                th = th8;
                                                                r1 = r5;
                                                                r2 = closeable5;
                                                                r1.b(th);
                                                                if (!(th instanceof de2)) {
                                                                    throw th;
                                                                }
                                                                if (!(th instanceof tk1)) {
                                                                    r1.a(th);
                                                                }
                                                                if (!(th instanceof tk1)) {
                                                                    throw new n41(th);
                                                                }
                                                                if (!(th instanceof CancellationException)) {
                                                                    throw new a21(th);
                                                                }
                                                                if (th instanceof a31) {
                                                                    throw th;
                                                                }
                                                                throw new f21(th);
                                                            }
                                                        }
                                                    } else {
                                                        am0Var.a = r10;
                                                        am0Var.b = closeable3;
                                                        th = null;
                                                        am0Var.c = null;
                                                        am0Var.d = null;
                                                        am0Var.k = 3;
                                                        closeable = closeable3;
                                                        r8 = r10;
                                                        if (qm0Var.c(am0Var) != arVar) {
                                                            closeable4 = closeable3;
                                                            defpackage.lo2.g(closeable4, th);
                                                            return mo1Var;
                                                        }
                                                    }
                                                }
                                            }
                                        } catch (Throwable th9) {
                                            th = th9;
                                            r14 = closeable;
                                            r6 = r8;
                                            r15 = r6;
                                            r2 = r14;
                                            r1 = r15;
                                            r1.b(th);
                                            if (!(th instanceof de2)) {
                                                throw th;
                                            }
                                            if (!(th instanceof tk1)) {
                                                r1.a(th);
                                            }
                                            if (!(th instanceof tk1)) {
                                                throw new n41(th);
                                            }
                                            if (!(th instanceof CancellationException)) {
                                                throw new a21(th);
                                            }
                                            if (th instanceof a31) {
                                                throw th;
                                            }
                                            throw new f21(th);
                                        }
                                    }
                                } catch (Throwable th10) {
                                    th = th10;
                                    r2 = dz2VarA;
                                    r1 = dz2VarA;
                                    r1.b(th);
                                    if (!(th instanceof de2)) {
                                        throw th;
                                    }
                                    if (!(th instanceof tk1)) {
                                        r1.a(th);
                                    }
                                    if (!(th instanceof tk1)) {
                                        throw new n41(th);
                                    }
                                    if (!(th instanceof CancellationException)) {
                                        throw new a21(th);
                                    }
                                    if (th instanceof a31) {
                                        throw th;
                                    }
                                    throw new f21(th);
                                }
                                break;
                            } else {
                                z14VarA = p24.a(w31Var, p10Var, true);
                                try {
                                    activityG = qm0Var11.e.g();
                                    if (activityG == null) {
                                        f34.a(6, "No Activity context available for opening ad inspector settings.", null);
                                        qm0Var11.k.set(false);
                                        z14VarA.close();
                                        return mo1Var;
                                    }
                                    bi1 bi1Var5 = qm0Var11.j;
                                    am0Var.a = qm0Var11;
                                    am0Var.b = z14VarA;
                                    am0Var.c = z14VarA;
                                    am0Var.d = activityG;
                                    am0Var.k = 6;
                                    bi1Var5.getClass();
                                    objA = bi1.a(bi1Var5, am0Var);
                                    if (objA != arVar) {
                                        z14 z14Var6 = z14VarA;
                                        z14Var = z14Var6;
                                        closeable8 = z14Var6;
                                        if (((Boolean) objA).booleanValue()) {
                                            qm0 qm0Var12 = qm0Var11;
                                            activity3 = activityG;
                                            qm0Var6 = qm0Var12;
                                            closeable9 = closeable8;
                                            z14Var2 = z14Var;
                                            arrayList3 = new ArrayList();
                                            arrayList3.add("None");
                                            size4 = arrayList3.size() - 1;
                                            arrayList3.add("Shake");
                                            size5 = arrayList3.size() - 1;
                                            arrayList3.add("Flick");
                                            size6 = arrayList3.size() - 1;
                                            bi1 bi1Var6 = qm0Var6.j;
                                            am0Var.a = qm0Var6;
                                            am0Var.b = z14Var2;
                                            am0Var.c = closeable9;
                                            am0Var.d = activity3;
                                            am0Var.e = arrayList3;
                                            am0Var.f = size4;
                                            am0Var.g = size5;
                                            am0Var.h = size6;
                                            am0Var.k = 9;
                                            bi1Var6.getClass();
                                            objB2 = bi1.b(bi1Var6, am0Var);
                                            if (objB2 != arVar) {
                                                arrayList4 = arrayList3;
                                                objA3 = objB2;
                                                activity4 = activity3;
                                                i5 = size6;
                                                i6 = size4;
                                                r7 = closeable9;
                                                z14Var4 = z14Var2;
                                                i7 = size5;
                                                z14VarA = z14Var4;
                                                i8 = bb2.a[defpackage.i82.y(((hj1) objA3).y$1())];
                                                if (i8 != 1) {
                                                    i6 = i5;
                                                } else if (i8 != 2) {
                                                    i6 = i7;
                                                }
                                                final AtomicInteger atomicInteger3 = new AtomicInteger(i6);
                                                AlertDialog.Builder builder3 = new AlertDialog.Builder(activity4, R.style.Theme.Material.Dialog.Alert);
                                                builder3.setTitle("Setup gesture");
                                                builder3.setSingleChoiceItems((CharSequence[]) arrayList4.toArray(new String[0]), i6, new cb2(4, atomicInteger3));
                                                builder3.setOnCancelListener(new hw(3, qm0Var6));
                                                builder3.setNegativeButton("Dismiss", new cb2(2, qm0Var6));
                                                qm0Var10 = qm0Var6;
                                                final int i12 = i6;
                                                qm0Var6 = qm0Var10;
                                                builder3.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: gb2
                                                    @Override // android.content.DialogInterface.OnClickListener
                                                    public final void onClick(DialogInterface dialogInterface, int i13) {
                                                        qm0 qm0Var13 = this.a;
                                                        qm0Var13.getClass();
                                                        f34.a(qm0Var13.b, (xh1) null, new em0(atomicInteger3, i12, i5, qm0Var13, i7, null), 3);
                                                    }
                                                });
                                                pqVar = qm0Var6.a;
                                                bm0Var = new bm0(builder3, null, 0);
                                                am0Var.a = qm0Var6;
                                                am0Var.b = z14VarA;
                                                am0Var.c = r7;
                                                am0Var.d = null;
                                                am0Var.e = null;
                                                am0Var.k = 10;
                                                if (bw1.x(pqVar, bm0Var, am0Var) != arVar) {
                                                    r12 = r7;
                                                    defpackage.lo2.g(r12, null);
                                                    return mo1Var;
                                                }
                                            }
                                        } else {
                                            bi1 bi1Var7 = qm0Var11.j;
                                            String str2 = qm0Var11.l;
                                            wj0 wj0Var2 = qm0Var11.n;
                                            am0Var.a = qm0Var11;
                                            am0Var.b = z14Var;
                                            am0Var.c = closeable8;
                                            am0Var.d = activityG;
                                            qm0Var7 = qm0Var11;
                                            am0Var.k = 7;
                                            bi1Var7.getClass();
                                            objA2 = bi1.a(bi1Var7, str2, wj0Var2, am0Var);
                                            if (objA2 == arVar) {
                                                Activity activity5 = activityG;
                                                objA3 = objA2;
                                                activity3 = activity5;
                                                qm0Var8 = qm0Var7;
                                                closeable10 = closeable8;
                                                z14Var3 = z14Var;
                                                if (!((Boolean) objA3).booleanValue()) {
                                                    am0Var.a = z14Var3;
                                                    am0Var.b = closeable10;
                                                    th2 = null;
                                                    am0Var.c = null;
                                                    am0Var.d = null;
                                                    am0Var.k = 8;
                                                    closeable11 = closeable10;
                                                    break;
                                                } else {
                                                    qm0Var6 = qm0Var8;
                                                    closeable9 = closeable10;
                                                    z14Var2 = z14Var3;
                                                    arrayList3 = new ArrayList();
                                                    arrayList3.add("None");
                                                    size4 = arrayList3.size() - 1;
                                                    arrayList3.add("Shake");
                                                    size5 = arrayList3.size() - 1;
                                                    arrayList3.add("Flick");
                                                    size6 = arrayList3.size() - 1;
                                                    bi1 bi1Var8 = qm0Var6.j;
                                                    am0Var.a = qm0Var6;
                                                    am0Var.b = z14Var2;
                                                    am0Var.c = closeable9;
                                                    am0Var.d = activity3;
                                                    am0Var.e = arrayList3;
                                                    am0Var.f = size4;
                                                    am0Var.g = size5;
                                                    am0Var.h = size6;
                                                    am0Var.k = 9;
                                                    bi1Var8.getClass();
                                                    objB2 = bi1.b(bi1Var8, am0Var);
                                                    if (objB2 != arVar) {
                                                        arrayList4 = arrayList3;
                                                        objA3 = objB2;
                                                        activity4 = activity3;
                                                        i5 = size6;
                                                        i6 = size4;
                                                        r7 = closeable9;
                                                        z14Var4 = z14Var2;
                                                        i7 = size5;
                                                        z14VarA = z14Var4;
                                                        try {
                                                            i8 = bb2.a[defpackage.i82.y(((hj1) objA3).y$1())];
                                                            if (i8 != 1) {
                                                                i6 = i5;
                                                            } else if (i8 != 2) {
                                                                i6 = i7;
                                                            }
                                                            final AtomicInteger atomicInteger4 = new AtomicInteger(i6);
                                                            try {
                                                                AlertDialog.Builder builder4 = new AlertDialog.Builder(activity4, R.style.Theme.Material.Dialog.Alert);
                                                                builder4.setTitle("Setup gesture");
                                                                builder4.setSingleChoiceItems((CharSequence[]) arrayList4.toArray(new String[0]), i6, new cb2(4, atomicInteger4));
                                                                builder4.setOnCancelListener(new hw(3, qm0Var6));
                                                                builder4.setNegativeButton("Dismiss", new cb2(2, qm0Var6));
                                                                qm0Var10 = qm0Var6;
                                                                final int i13 = i6;
                                                                try {
                                                                    qm0Var6 = qm0Var10;
                                                                    builder4.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: gb2
                                                                        @Override // android.content.DialogInterface.OnClickListener
                                                                        public final void onClick(DialogInterface dialogInterface, int i14) {
                                                                            qm0 qm0Var13 = this.a;
                                                                            qm0Var13.getClass();
                                                                            f34.a(qm0Var13.b, (xh1) null, new em0(atomicInteger4, i13, i5, qm0Var13, i7, null), 3);
                                                                        }
                                                                    });
                                                                    pqVar = qm0Var6.a;
                                                                    bm0Var = new bm0(builder4, null, 0);
                                                                    am0Var.a = qm0Var6;
                                                                    am0Var.b = z14VarA;
                                                                    am0Var.c = r7;
                                                                    am0Var.d = null;
                                                                    am0Var.e = null;
                                                                    am0Var.k = 10;
                                                                    if (bw1.x(pqVar, bm0Var, am0Var) != arVar) {
                                                                        r12 = r7;
                                                                        defpackage.lo2.g(r12, null);
                                                                        return mo1Var;
                                                                    }
                                                                } catch (Throwable th11) {
                                                                    th = th11;
                                                                    qm0Var6 = qm0Var10;
                                                                    r4 = r7;
                                                                    qm0Var9 = qm0Var6;
                                                                    z14Var5 = z14VarA;
                                                                    try {
                                                                        z14 z14VarA3 = p24.a();
                                                                        z14VarA3.e().m = false;
                                                                        z14VarA3.a(th);
                                                                        qm0Var9.k.set(false);
                                                                        qm0Var9.d.a("Failed to show inspector settings dialog", th);
                                                                        r12 = r4;
                                                                        break;
                                                                    } catch (Throwable th12) {
                                                                        th = th12;
                                                                        r7 = r4;
                                                                        z14 z14Var7 = z14Var5;
                                                                        z14VarA = z14Var7;
                                                                        try {
                                                                            z14VarA.b(th);
                                                                            if (th instanceof de2) {
                                                                                throw th;
                                                                            }
                                                                            if (!(th instanceof tk1) && !(th instanceof CancellationException)) {
                                                                                z14VarA.a(th);
                                                                            }
                                                                            if (th instanceof tk1) {
                                                                                throw new n41(th);
                                                                            }
                                                                            if (th instanceof CancellationException) {
                                                                                throw new a21(th);
                                                                            }
                                                                            if (th instanceof a31) {
                                                                                throw th;
                                                                            }
                                                                            throw new f21(th);
                                                                        } catch (Throwable th13) {
                                                                            try {
                                                                                throw th13;
                                                                            } catch (Throwable th14) {
                                                                                defpackage.lo2.g(r7, th13);
                                                                                throw th14;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th15) {
                                                                th = th15;
                                                            }
                                                        } catch (Throwable th16) {
                                                            th = th16;
                                                            z14VarA.b(th);
                                                            if (th instanceof de2) {
                                                                throw th;
                                                            }
                                                            if (!(th instanceof tk1)) {
                                                                z14VarA.a(th);
                                                            }
                                                            if (th instanceof tk1) {
                                                                throw new n41(th);
                                                            }
                                                            if (th instanceof CancellationException) {
                                                                throw new a21(th);
                                                            }
                                                            if (th instanceof a31) {
                                                                throw th;
                                                            }
                                                            throw new f21(th);
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                } catch (Throwable th17) {
                                    th = th17;
                                    r7 = z14VarA;
                                    z14VarA.b(th);
                                    if (th instanceof de2) {
                                        throw th;
                                    }
                                    if (!(th instanceof tk1)) {
                                        z14VarA.a(th);
                                    }
                                    if (th instanceof tk1) {
                                        throw new n41(th);
                                    }
                                    if (th instanceof CancellationException) {
                                        throw new a21(th);
                                    }
                                    if (th instanceof a31) {
                                        throw th;
                                    }
                                    throw new f21(th);
                                }
                            }
                            return arVar;
                        case 1:
                            Activity activity6 = am0Var.d;
                            Closeable closeable12 = am0Var.c;
                            z14 z14Var8 = (z14) am0Var.b;
                            qm0 qm0Var13 = (qm0) am0Var.a;
                            ih0.E(objA3);
                            mo1Var = mo1Var2;
                            closeable = closeable12;
                            activityG2 = activity6;
                            qm0Var11 = qm0Var13;
                            r8 = z14Var8;
                            if (((Boolean) objA3).booleanValue()) {
                                bi1 bi1Var9 = qm0Var11.j;
                                String str3 = qm0Var11.l;
                                wj0 wj0Var3 = qm0Var11.n;
                                am0Var.a = qm0Var11;
                                am0Var.b = r8;
                                am0Var.c = closeable;
                                am0Var.d = activityG2;
                                qm0Var2 = qm0Var11;
                                am0Var.k = 2;
                                bi1Var9.getClass();
                                objA3 = bi1.a(bi1Var9, str3, wj0Var3, am0Var);
                                if (objA3 == arVar) {
                                    closeable = closeable;
                                    r8 = r8;
                                } else {
                                    activity2 = activityG2;
                                    qm0Var = qm0Var2;
                                    closeable3 = closeable;
                                    r10 = r8;
                                    if (((Boolean) objA3).booleanValue()) {
                                        am0Var.a = r10;
                                        am0Var.b = closeable3;
                                        th = null;
                                        am0Var.c = null;
                                        am0Var.d = null;
                                        am0Var.k = 3;
                                        closeable = closeable3;
                                        r8 = r10;
                                        if (qm0Var.c(am0Var) != arVar) {
                                            closeable4 = closeable3;
                                            defpackage.lo2.g(closeable4, th);
                                            return mo1Var;
                                        }
                                    } else {
                                        activity = activity2;
                                        closeable2 = closeable3;
                                        r9 = r10;
                                        arrayList = new ArrayList();
                                        arrayList.add("None");
                                        size = arrayList.size() - 1;
                                        arrayList.add("Shake");
                                        size2 = arrayList.size() - 1;
                                        arrayList.add("Flick");
                                        size3 = arrayList.size() - 1;
                                        bi1 bi1Var10 = qm0Var.j;
                                        am0Var.a = qm0Var;
                                        am0Var.b = r9;
                                        am0Var.c = closeable2;
                                        am0Var.d = activity;
                                        am0Var.e = arrayList;
                                        am0Var.f = size;
                                        am0Var.g = size2;
                                        am0Var.h = size3;
                                        am0Var.k = 4;
                                        bi1Var10.getClass();
                                        objB = bi1.b(bi1Var10, am0Var);
                                        closeable = closeable2;
                                        r8 = r9;
                                        if (objB != arVar) {
                                            i = size2;
                                            r5 = r9;
                                            qm0Var3 = qm0Var;
                                            i2 = size3;
                                            arrayList2 = arrayList;
                                            i3 = size;
                                            objA3 = objB;
                                            closeable5 = closeable2;
                                            i4 = bb2.a[defpackage.i82.y(((hj1) objA3).y$1())];
                                            if (i4 != 1) {
                                                i3 = i2;
                                            } else if (i4 != 2) {
                                                i3 = i;
                                            }
                                            final AtomicInteger atomicInteger5 = new AtomicInteger(i3);
                                            AlertDialog.Builder builder5 = new AlertDialog.Builder(activity, R.style.Theme.Material.Dialog.Alert);
                                            builder5.setTitle("Setup gesture");
                                            builder5.setSingleChoiceItems((CharSequence[]) arrayList2.toArray(new String[0]), i3, new cb2(4, atomicInteger5));
                                            builder5.setOnCancelListener(new hw(3, qm0Var3));
                                            builder5.setNegativeButton("Dismiss", new cb2(2, qm0Var3));
                                            final int i14 = i3;
                                            qm0Var5 = qm0Var3;
                                            qm0Var3 = qm0Var5;
                                            builder5.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: gb2
                                                @Override // android.content.DialogInterface.OnClickListener
                                                public final void onClick(DialogInterface dialogInterface, int i15) {
                                                    qm0 qm0Var14 = this.a;
                                                    qm0Var14.getClass();
                                                    f34.a(qm0Var14.b, (xh1) null, new em0(atomicInteger5, i14, i2, qm0Var14, i, null), 3);
                                                }
                                            });
                                            pq pqVar4 = qm0Var3.a;
                                            bm0 bm0Var4 = new bm0(builder5, null, 0);
                                            am0Var.a = qm0Var3;
                                            am0Var.b = r5;
                                            am0Var.c = closeable5;
                                            am0Var.d = null;
                                            am0Var.e = null;
                                            am0Var.k = 5;
                                            objX = bw1.x(pqVar4, bm0Var4, am0Var);
                                            closeable = closeable5;
                                            r8 = bm0Var4;
                                            if (objX != arVar) {
                                                closeable7 = closeable5;
                                                defpackage.lo2.g(closeable7, null);
                                                return mo1Var;
                                            }
                                        }
                                    }
                                }
                            } else {
                                activity = activityG2;
                                qm0Var = qm0Var11;
                                closeable2 = closeable;
                                r9 = r8;
                                arrayList = new ArrayList();
                                arrayList.add("None");
                                size = arrayList.size() - 1;
                                arrayList.add("Shake");
                                size2 = arrayList.size() - 1;
                                arrayList.add("Flick");
                                size3 = arrayList.size() - 1;
                                bi1 bi1Var11 = qm0Var.j;
                                am0Var.a = qm0Var;
                                am0Var.b = r9;
                                am0Var.c = closeable2;
                                am0Var.d = activity;
                                am0Var.e = arrayList;
                                am0Var.f = size;
                                am0Var.g = size2;
                                am0Var.h = size3;
                                am0Var.k = 4;
                                bi1Var11.getClass();
                                objB = bi1.b(bi1Var11, am0Var);
                                closeable = closeable2;
                                r8 = r9;
                                if (objB != arVar) {
                                    i = size2;
                                    r5 = r9;
                                    qm0Var3 = qm0Var;
                                    i2 = size3;
                                    arrayList2 = arrayList;
                                    i3 = size;
                                    objA3 = objB;
                                    closeable5 = closeable2;
                                    i4 = bb2.a[defpackage.i82.y(((hj1) objA3).y$1())];
                                    if (i4 != 1) {
                                        i3 = i2;
                                    } else if (i4 != 2) {
                                        i3 = i;
                                    }
                                    final AtomicInteger atomicInteger6 = new AtomicInteger(i3);
                                    AlertDialog.Builder builder6 = new AlertDialog.Builder(activity, R.style.Theme.Material.Dialog.Alert);
                                    builder6.setTitle("Setup gesture");
                                    builder6.setSingleChoiceItems((CharSequence[]) arrayList2.toArray(new String[0]), i3, new cb2(4, atomicInteger6));
                                    builder6.setOnCancelListener(new hw(3, qm0Var3));
                                    builder6.setNegativeButton("Dismiss", new cb2(2, qm0Var3));
                                    final int i15 = i3;
                                    qm0Var5 = qm0Var3;
                                    qm0Var3 = qm0Var5;
                                    builder6.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: gb2
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i16) {
                                            qm0 qm0Var14 = this.a;
                                            qm0Var14.getClass();
                                            f34.a(qm0Var14.b, (xh1) null, new em0(atomicInteger6, i15, i2, qm0Var14, i, null), 3);
                                        }
                                    });
                                    pq pqVar5 = qm0Var3.a;
                                    bm0 bm0Var5 = new bm0(builder6, null, 0);
                                    am0Var.a = qm0Var3;
                                    am0Var.b = r5;
                                    am0Var.c = closeable5;
                                    am0Var.d = null;
                                    am0Var.e = null;
                                    am0Var.k = 5;
                                    objX = bw1.x(pqVar5, bm0Var5, am0Var);
                                    closeable = closeable5;
                                    r8 = bm0Var5;
                                    if (objX != arVar) {
                                        closeable7 = closeable5;
                                        defpackage.lo2.g(closeable7, null);
                                        return mo1Var;
                                    }
                                }
                            }
                            return arVar;
                        case 2:
                            activity2 = am0Var.d;
                            Closeable closeable13 = am0Var.c;
                            z14 z14Var9 = (z14) am0Var.b;
                            qm0Var = (qm0) am0Var.a;
                            ih0.E(objA3);
                            mo1Var = mo1Var2;
                            closeable3 = closeable13;
                            r10 = z14Var9;
                            if (((Boolean) objA3).booleanValue()) {
                                am0Var.a = r10;
                                am0Var.b = closeable3;
                                th = null;
                                am0Var.c = null;
                                am0Var.d = null;
                                am0Var.k = 3;
                                closeable = closeable3;
                                r8 = r10;
                                if (qm0Var.c(am0Var) != arVar) {
                                    closeable4 = closeable3;
                                    defpackage.lo2.g(closeable4, th);
                                    return mo1Var;
                                }
                            } else {
                                activity = activity2;
                                closeable2 = closeable3;
                                r9 = r10;
                                arrayList = new ArrayList();
                                arrayList.add("None");
                                size = arrayList.size() - 1;
                                arrayList.add("Shake");
                                size2 = arrayList.size() - 1;
                                arrayList.add("Flick");
                                size3 = arrayList.size() - 1;
                                bi1 bi1Var12 = qm0Var.j;
                                am0Var.a = qm0Var;
                                am0Var.b = r9;
                                am0Var.c = closeable2;
                                am0Var.d = activity;
                                am0Var.e = arrayList;
                                am0Var.f = size;
                                am0Var.g = size2;
                                am0Var.h = size3;
                                am0Var.k = 4;
                                bi1Var12.getClass();
                                objB = bi1.b(bi1Var12, am0Var);
                                closeable = closeable2;
                                r8 = r9;
                                if (objB != arVar) {
                                    i = size2;
                                    r5 = r9;
                                    qm0Var3 = qm0Var;
                                    i2 = size3;
                                    arrayList2 = arrayList;
                                    i3 = size;
                                    objA3 = objB;
                                    closeable5 = closeable2;
                                    i4 = bb2.a[defpackage.i82.y(((hj1) objA3).y$1())];
                                    if (i4 != 1) {
                                        i3 = i2;
                                    } else if (i4 != 2) {
                                        i3 = i;
                                    }
                                    final AtomicInteger atomicInteger7 = new AtomicInteger(i3);
                                    AlertDialog.Builder builder7 = new AlertDialog.Builder(activity, R.style.Theme.Material.Dialog.Alert);
                                    builder7.setTitle("Setup gesture");
                                    builder7.setSingleChoiceItems((CharSequence[]) arrayList2.toArray(new String[0]), i3, new cb2(4, atomicInteger7));
                                    builder7.setOnCancelListener(new hw(3, qm0Var3));
                                    builder7.setNegativeButton("Dismiss", new cb2(2, qm0Var3));
                                    final int i16 = i3;
                                    qm0Var5 = qm0Var3;
                                    qm0Var3 = qm0Var5;
                                    builder7.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: gb2
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i17) {
                                            qm0 qm0Var14 = this.a;
                                            qm0Var14.getClass();
                                            f34.a(qm0Var14.b, (xh1) null, new em0(atomicInteger7, i16, i2, qm0Var14, i, null), 3);
                                        }
                                    });
                                    pq pqVar6 = qm0Var3.a;
                                    bm0 bm0Var6 = new bm0(builder7, null, 0);
                                    am0Var.a = qm0Var3;
                                    am0Var.b = r5;
                                    am0Var.c = closeable5;
                                    am0Var.d = null;
                                    am0Var.e = null;
                                    am0Var.k = 5;
                                    objX = bw1.x(pqVar6, bm0Var6, am0Var);
                                    closeable = closeable5;
                                    r8 = bm0Var6;
                                    if (objX != arVar) {
                                        closeable7 = closeable5;
                                        defpackage.lo2.g(closeable7, null);
                                        return mo1Var;
                                    }
                                }
                            }
                            return arVar;
                        case 3:
                            Closeable closeable14 = am0Var.b;
                            ih0.E(objA3);
                            mo1Var = mo1Var2;
                            th = null;
                            closeable4 = closeable14;
                            defpackage.lo2.g(closeable4, th);
                            return mo1Var;
                        case 4:
                            int i17 = am0Var.h;
                            int i18 = am0Var.g;
                            i3 = am0Var.f;
                            arrayList2 = am0Var.e;
                            activity = am0Var.d;
                            Closeable closeable15 = am0Var.c;
                            z14 z14Var10 = (z14) am0Var.b;
                            qm0Var3 = (qm0) am0Var.a;
                            ih0.E(objA3);
                            i2 = i17;
                            mo1Var = mo1Var2;
                            i = i18;
                            closeable5 = closeable15;
                            r5 = z14Var10;
                            i4 = bb2.a[defpackage.i82.y(((hj1) objA3).y$1())];
                            if (i4 != 1) {
                                i3 = i2;
                            } else if (i4 != 2) {
                                i3 = i;
                            }
                            final AtomicInteger atomicInteger8 = new AtomicInteger(i3);
                            AlertDialog.Builder builder8 = new AlertDialog.Builder(activity, R.style.Theme.Material.Dialog.Alert);
                            builder8.setTitle("Setup gesture");
                            builder8.setSingleChoiceItems((CharSequence[]) arrayList2.toArray(new String[0]), i3, new cb2(4, atomicInteger8));
                            builder8.setOnCancelListener(new hw(3, qm0Var3));
                            builder8.setNegativeButton("Dismiss", new cb2(2, qm0Var3));
                            final int i19 = i3;
                            qm0Var5 = qm0Var3;
                            qm0Var3 = qm0Var5;
                            builder8.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: gb2
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i110) {
                                    qm0 qm0Var14 = this.a;
                                    qm0Var14.getClass();
                                    f34.a(qm0Var14.b, (xh1) null, new em0(atomicInteger8, i19, i2, qm0Var14, i, null), 3);
                                }
                            });
                            pq pqVar7 = qm0Var3.a;
                            bm0 bm0Var7 = new bm0(builder8, null, 0);
                            am0Var.a = qm0Var3;
                            am0Var.b = r5;
                            am0Var.c = closeable5;
                            am0Var.d = null;
                            am0Var.e = null;
                            am0Var.k = 5;
                            objX = bw1.x(pqVar7, bm0Var7, am0Var);
                            closeable = closeable5;
                            r8 = bm0Var7;
                            if (objX != arVar) {
                                closeable7 = closeable5;
                                defpackage.lo2.g(closeable7, null);
                                return mo1Var;
                            }
                            return arVar;
                        case 5:
                            Closeable closeable16 = am0Var.c;
                            z14 z14Var11 = (z14) am0Var.b;
                            qm0Var4 = (qm0) am0Var.a;
                            try {
                                ih0.E(objA3);
                                mo1Var = mo1Var2;
                                closeable7 = closeable16;
                            } catch (Throwable th18) {
                                th = th18;
                                mo1Var = mo1Var2;
                                closeable6 = closeable16;
                                r11 = z14Var11;
                                z14 z14VarA4 = p24.a();
                                z14VarA4.e().m = false;
                                z14VarA4.a(th);
                                qm0Var4.k.set(false);
                                qm0Var4.d.a("Failed to show inspector settings dialog", th);
                                closeable7 = closeable6;
                                break;
                            }
                            defpackage.lo2.g(closeable7, null);
                            return mo1Var;
                        case 6:
                            Activity activity7 = am0Var.d;
                            Closeable closeable17 = am0Var.c;
                            z14 z14Var12 = (z14) am0Var.b;
                            qm0 qm0Var14 = (qm0) am0Var.a;
                            ih0.E(objA3);
                            mo1Var = mo1Var2;
                            objA = objA3;
                            activityG = activity7;
                            qm0Var11 = qm0Var14;
                            closeable8 = closeable17;
                            z14Var = z14Var12;
                            if (((Boolean) objA).booleanValue()) {
                                bi1 bi1Var13 = qm0Var11.j;
                                String str4 = qm0Var11.l;
                                wj0 wj0Var4 = qm0Var11.n;
                                am0Var.a = qm0Var11;
                                am0Var.b = z14Var;
                                am0Var.c = closeable8;
                                am0Var.d = activityG;
                                qm0Var7 = qm0Var11;
                                am0Var.k = 7;
                                bi1Var13.getClass();
                                objA2 = bi1.a(bi1Var13, str4, wj0Var4, am0Var);
                                if (objA2 == arVar) {
                                    Activity activity8 = activityG;
                                    objA3 = objA2;
                                    activity3 = activity8;
                                    qm0Var8 = qm0Var7;
                                    closeable10 = closeable8;
                                    z14Var3 = z14Var;
                                    if (!((Boolean) objA3).booleanValue()) {
                                        am0Var.a = z14Var3;
                                        am0Var.b = closeable10;
                                        th2 = null;
                                        am0Var.c = null;
                                        am0Var.d = null;
                                        am0Var.k = 8;
                                        closeable11 = closeable10;
                                    } else {
                                        qm0Var6 = qm0Var8;
                                        closeable9 = closeable10;
                                        z14Var2 = z14Var3;
                                        arrayList3 = new ArrayList();
                                        arrayList3.add("None");
                                        size4 = arrayList3.size() - 1;
                                        arrayList3.add("Shake");
                                        size5 = arrayList3.size() - 1;
                                        arrayList3.add("Flick");
                                        size6 = arrayList3.size() - 1;
                                        bi1 bi1Var14 = qm0Var6.j;
                                        am0Var.a = qm0Var6;
                                        am0Var.b = z14Var2;
                                        am0Var.c = closeable9;
                                        am0Var.d = activity3;
                                        am0Var.e = arrayList3;
                                        am0Var.f = size4;
                                        am0Var.g = size5;
                                        am0Var.h = size6;
                                        am0Var.k = 9;
                                        bi1Var14.getClass();
                                        objB2 = bi1.b(bi1Var14, am0Var);
                                        if (objB2 != arVar) {
                                            arrayList4 = arrayList3;
                                            objA3 = objB2;
                                            activity4 = activity3;
                                            i5 = size6;
                                            i6 = size4;
                                            r7 = closeable9;
                                            z14Var4 = z14Var2;
                                            i7 = size5;
                                            z14VarA = z14Var4;
                                            i8 = bb2.a[defpackage.i82.y(((hj1) objA3).y$1())];
                                            if (i8 != 1) {
                                                i6 = i5;
                                            } else if (i8 != 2) {
                                                i6 = i7;
                                            }
                                            final AtomicInteger atomicInteger9 = new AtomicInteger(i6);
                                            AlertDialog.Builder builder9 = new AlertDialog.Builder(activity4, R.style.Theme.Material.Dialog.Alert);
                                            builder9.setTitle("Setup gesture");
                                            builder9.setSingleChoiceItems((CharSequence[]) arrayList4.toArray(new String[0]), i6, new cb2(4, atomicInteger9));
                                            builder9.setOnCancelListener(new hw(3, qm0Var6));
                                            builder9.setNegativeButton("Dismiss", new cb2(2, qm0Var6));
                                            qm0Var10 = qm0Var6;
                                            final int i110 = i6;
                                            qm0Var6 = qm0Var10;
                                            builder9.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: gb2
                                                @Override // android.content.DialogInterface.OnClickListener
                                                public final void onClick(DialogInterface dialogInterface, int i111) {
                                                    qm0 qm0Var15 = this.a;
                                                    qm0Var15.getClass();
                                                    f34.a(qm0Var15.b, (xh1) null, new em0(atomicInteger9, i110, i5, qm0Var15, i7, null), 3);
                                                }
                                            });
                                            pqVar = qm0Var6.a;
                                            bm0Var = new bm0(builder9, null, 0);
                                            am0Var.a = qm0Var6;
                                            am0Var.b = z14VarA;
                                            am0Var.c = r7;
                                            am0Var.d = null;
                                            am0Var.e = null;
                                            am0Var.k = 10;
                                            if (bw1.x(pqVar, bm0Var, am0Var) != arVar) {
                                                r12 = r7;
                                                defpackage.lo2.g(r12, null);
                                                return mo1Var;
                                            }
                                        }
                                    }
                                    break;
                                }
                            } else {
                                qm0 qm0Var15 = qm0Var11;
                                activity3 = activityG;
                                qm0Var6 = qm0Var15;
                                closeable9 = closeable8;
                                z14Var2 = z14Var;
                                arrayList3 = new ArrayList();
                                arrayList3.add("None");
                                size4 = arrayList3.size() - 1;
                                arrayList3.add("Shake");
                                size5 = arrayList3.size() - 1;
                                arrayList3.add("Flick");
                                size6 = arrayList3.size() - 1;
                                bi1 bi1Var15 = qm0Var6.j;
                                am0Var.a = qm0Var6;
                                am0Var.b = z14Var2;
                                am0Var.c = closeable9;
                                am0Var.d = activity3;
                                am0Var.e = arrayList3;
                                am0Var.f = size4;
                                am0Var.g = size5;
                                am0Var.h = size6;
                                am0Var.k = 9;
                                bi1Var15.getClass();
                                objB2 = bi1.b(bi1Var15, am0Var);
                                if (objB2 != arVar) {
                                    arrayList4 = arrayList3;
                                    objA3 = objB2;
                                    activity4 = activity3;
                                    i5 = size6;
                                    i6 = size4;
                                    r7 = closeable9;
                                    z14Var4 = z14Var2;
                                    i7 = size5;
                                    z14VarA = z14Var4;
                                    i8 = bb2.a[defpackage.i82.y(((hj1) objA3).y$1())];
                                    if (i8 != 1) {
                                        i6 = i5;
                                    } else if (i8 != 2) {
                                        i6 = i7;
                                    }
                                    final AtomicInteger atomicInteger10 = new AtomicInteger(i6);
                                    AlertDialog.Builder builder10 = new AlertDialog.Builder(activity4, R.style.Theme.Material.Dialog.Alert);
                                    builder10.setTitle("Setup gesture");
                                    builder10.setSingleChoiceItems((CharSequence[]) arrayList4.toArray(new String[0]), i6, new cb2(4, atomicInteger10));
                                    builder10.setOnCancelListener(new hw(3, qm0Var6));
                                    builder10.setNegativeButton("Dismiss", new cb2(2, qm0Var6));
                                    qm0Var10 = qm0Var6;
                                    final int i111 = i6;
                                    qm0Var6 = qm0Var10;
                                    builder10.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: gb2
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i112) {
                                            qm0 qm0Var16 = this.a;
                                            qm0Var16.getClass();
                                            f34.a(qm0Var16.b, (xh1) null, new em0(atomicInteger10, i111, i5, qm0Var16, i7, null), 3);
                                        }
                                    });
                                    pqVar = qm0Var6.a;
                                    bm0Var = new bm0(builder10, null, 0);
                                    am0Var.a = qm0Var6;
                                    am0Var.b = z14VarA;
                                    am0Var.c = r7;
                                    am0Var.d = null;
                                    am0Var.e = null;
                                    am0Var.k = 10;
                                    if (bw1.x(pqVar, bm0Var, am0Var) != arVar) {
                                        r12 = r7;
                                        defpackage.lo2.g(r12, null);
                                        return mo1Var;
                                    }
                                }
                            }
                            return arVar;
                        case 7:
                            activity3 = am0Var.d;
                            Closeable closeable18 = am0Var.c;
                            z14 z14Var13 = (z14) am0Var.b;
                            qm0Var8 = (qm0) am0Var.a;
                            ih0.E(objA3);
                            mo1Var = mo1Var2;
                            closeable10 = closeable18;
                            z14Var3 = z14Var13;
                            if (!((Boolean) objA3).booleanValue()) {
                                am0Var.a = z14Var3;
                                am0Var.b = closeable10;
                                th2 = null;
                                am0Var.c = null;
                                am0Var.d = null;
                                am0Var.k = 8;
                                closeable11 = closeable10;
                                break;
                            } else {
                                qm0Var6 = qm0Var8;
                                closeable9 = closeable10;
                                z14Var2 = z14Var3;
                                arrayList3 = new ArrayList();
                                arrayList3.add("None");
                                size4 = arrayList3.size() - 1;
                                arrayList3.add("Shake");
                                size5 = arrayList3.size() - 1;
                                arrayList3.add("Flick");
                                size6 = arrayList3.size() - 1;
                                bi1 bi1Var16 = qm0Var6.j;
                                am0Var.a = qm0Var6;
                                am0Var.b = z14Var2;
                                am0Var.c = closeable9;
                                am0Var.d = activity3;
                                am0Var.e = arrayList3;
                                am0Var.f = size4;
                                am0Var.g = size5;
                                am0Var.h = size6;
                                am0Var.k = 9;
                                bi1Var16.getClass();
                                objB2 = bi1.b(bi1Var16, am0Var);
                                if (objB2 != arVar) {
                                    arrayList4 = arrayList3;
                                    objA3 = objB2;
                                    activity4 = activity3;
                                    i5 = size6;
                                    i6 = size4;
                                    r7 = closeable9;
                                    z14Var4 = z14Var2;
                                    i7 = size5;
                                    z14VarA = z14Var4;
                                    i8 = bb2.a[defpackage.i82.y(((hj1) objA3).y$1())];
                                    if (i8 != 1) {
                                        i6 = i5;
                                    } else if (i8 != 2) {
                                        i6 = i7;
                                    }
                                    final AtomicInteger atomicInteger11 = new AtomicInteger(i6);
                                    AlertDialog.Builder builder11 = new AlertDialog.Builder(activity4, R.style.Theme.Material.Dialog.Alert);
                                    builder11.setTitle("Setup gesture");
                                    builder11.setSingleChoiceItems((CharSequence[]) arrayList4.toArray(new String[0]), i6, new cb2(4, atomicInteger11));
                                    builder11.setOnCancelListener(new hw(3, qm0Var6));
                                    builder11.setNegativeButton("Dismiss", new cb2(2, qm0Var6));
                                    qm0Var10 = qm0Var6;
                                    final int i112 = i6;
                                    qm0Var6 = qm0Var10;
                                    builder11.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: gb2
                                        @Override // android.content.DialogInterface.OnClickListener
                                        public final void onClick(DialogInterface dialogInterface, int i113) {
                                            qm0 qm0Var16 = this.a;
                                            qm0Var16.getClass();
                                            f34.a(qm0Var16.b, (xh1) null, new em0(atomicInteger11, i112, i5, qm0Var16, i7, null), 3);
                                        }
                                    });
                                    pqVar = qm0Var6.a;
                                    bm0Var = new bm0(builder11, null, 0);
                                    am0Var.a = qm0Var6;
                                    am0Var.b = z14VarA;
                                    am0Var.c = r7;
                                    am0Var.d = null;
                                    am0Var.e = null;
                                    am0Var.k = 10;
                                    if (bw1.x(pqVar, bm0Var, am0Var) != arVar) {
                                        r12 = r7;
                                        defpackage.lo2.g(r12, null);
                                        return mo1Var;
                                    }
                                }
                            }
                            return arVar;
                        case 8:
                            Closeable closeable19 = am0Var.b;
                            ih0.E(objA3);
                            mo1Var = mo1Var2;
                            th2 = null;
                            closeable11 = closeable19;
                            defpackage.lo2.g(closeable11, th2);
                            return mo1Var;
                        case 9:
                            int i20 = am0Var.h;
                            size5 = am0Var.g;
                            i6 = am0Var.f;
                            arrayList4 = am0Var.e;
                            activity4 = am0Var.d;
                            Closeable closeable20 = am0Var.c;
                            z14 z14Var14 = (z14) am0Var.b;
                            qm0Var6 = (qm0) am0Var.a;
                            ih0.E(objA3);
                            i5 = i20;
                            mo1Var = mo1Var2;
                            r7 = closeable20;
                            z14Var4 = z14Var14;
                            i7 = size5;
                            z14VarA = z14Var4;
                            i8 = bb2.a[defpackage.i82.y(((hj1) objA3).y$1())];
                            if (i8 != 1) {
                                i6 = i5;
                            } else if (i8 != 2) {
                                i6 = i7;
                            }
                            final AtomicInteger atomicInteger12 = new AtomicInteger(i6);
                            AlertDialog.Builder builder12 = new AlertDialog.Builder(activity4, R.style.Theme.Material.Dialog.Alert);
                            builder12.setTitle("Setup gesture");
                            builder12.setSingleChoiceItems((CharSequence[]) arrayList4.toArray(new String[0]), i6, new cb2(4, atomicInteger12));
                            builder12.setOnCancelListener(new hw(3, qm0Var6));
                            builder12.setNegativeButton("Dismiss", new cb2(2, qm0Var6));
                            qm0Var10 = qm0Var6;
                            final int i113 = i6;
                            qm0Var6 = qm0Var10;
                            builder12.setPositiveButton("Save", new DialogInterface.OnClickListener() { // from class: gb2
                                @Override // android.content.DialogInterface.OnClickListener
                                public final void onClick(DialogInterface dialogInterface, int i114) {
                                    qm0 qm0Var16 = this.a;
                                    qm0Var16.getClass();
                                    f34.a(qm0Var16.b, (xh1) null, new em0(atomicInteger12, i113, i5, qm0Var16, i7, null), 3);
                                }
                            });
                            pqVar = qm0Var6.a;
                            bm0Var = new bm0(builder12, null, 0);
                            am0Var.a = qm0Var6;
                            am0Var.b = z14VarA;
                            am0Var.c = r7;
                            am0Var.d = null;
                            am0Var.e = null;
                            am0Var.k = 10;
                            if (bw1.x(pqVar, bm0Var, am0Var) != arVar) {
                                r12 = r7;
                                defpackage.lo2.g(r12, null);
                                return mo1Var;
                            }
                            return arVar;
                        case 10:
                            Closeable closeable21 = am0Var.c;
                            z14 z14Var15 = (z14) am0Var.b;
                            qm0Var9 = (qm0) am0Var.a;
                            try {
                                ih0.E(objA3);
                                mo1Var = mo1Var2;
                                r12 = closeable21;
                            } catch (Throwable th19) {
                                th = th19;
                                mo1Var = mo1Var2;
                                r4 = closeable21;
                                z14Var5 = z14Var15;
                                z14 z14VarA5 = p24.a();
                                z14VarA5.e().m = false;
                                z14VarA5.a(th);
                                qm0Var9.k.set(false);
                                qm0Var9.d.a("Failed to show inspector settings dialog", th);
                                r12 = r4;
                                break;
                            }
                            defpackage.lo2.g(r12, null);
                            return mo1Var;
                        default:
                            cw1.t("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                } catch (Throwable th20) {
                    th = th20;
                }
            } catch (Throwable th21) {
                th = th21;
                r14 = r13;
                r6 = r7;
            }
        } catch (Throwable th22) {
            th = th22;
        }
    }

    public static final void b(qm0 qm0Var, String str) {
        qm0Var.getClass();
        boolean zY0 = qm0Var.f.Y0();
        Activity activityG = qm0Var.e.g();
        if (activityG == null) {
            return;
        }
        if (zY0) {
            byte[] bytes = str.getBytes(wl.a);
            bytes.getClass();
            if (bytes.length > 100000) {
                Toast.makeText(activityG.getApplicationContext(), "Text too large to share, please use Copy", 1).show();
                f34.a(qm0Var.b, (defpackage.xh1) null, new cm0(qm0Var, null, 7), 3);
                return;
            }
        }
        qm0Var.g.a(Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.TEXT", str), "Share via"));
        if (zY0) {
            return;
        }
        qm0Var.k.set(false);
    }

    /* JADX WARN: Code duplicated, block: B:103:0x01fc A[Catch: all -> 0x01f5, TryCatch #5 {all -> 0x01f5, blocks: (B:92:0x01e2, B:94:0x01e9, B:96:0x01ed, B:98:0x01f1, B:101:0x01f8, B:103:0x01fc, B:105:0x0200, B:107:0x0204, B:108:0x0205, B:109:0x020a, B:110:0x020b, B:111:0x0212, B:112:0x0213, B:113:0x021a, B:114:0x021b), top: B:128:0x01e2 }] */
    /* JADX WARN: Code duplicated, block: B:105:0x0200 A[Catch: all -> 0x01f5, TryCatch #5 {all -> 0x01f5, blocks: (B:92:0x01e2, B:94:0x01e9, B:96:0x01ed, B:98:0x01f1, B:101:0x01f8, B:103:0x01fc, B:105:0x0200, B:107:0x0204, B:108:0x0205, B:109:0x020a, B:110:0x020b, B:111:0x0212, B:112:0x0213, B:113:0x021a, B:114:0x021b), top: B:128:0x01e2 }] */
    /* JADX WARN: Code duplicated, block: B:107:0x0204 A[Catch: all -> 0x01f5, TryCatch #5 {all -> 0x01f5, blocks: (B:92:0x01e2, B:94:0x01e9, B:96:0x01ed, B:98:0x01f1, B:101:0x01f8, B:103:0x01fc, B:105:0x0200, B:107:0x0204, B:108:0x0205, B:109:0x020a, B:110:0x020b, B:111:0x0212, B:112:0x0213, B:113:0x021a, B:114:0x021b), top: B:128:0x01e2 }] */
    /* JADX WARN: Code duplicated, block: B:108:0x0205 A[Catch: all -> 0x01f5, TryCatch #5 {all -> 0x01f5, blocks: (B:92:0x01e2, B:94:0x01e9, B:96:0x01ed, B:98:0x01f1, B:101:0x01f8, B:103:0x01fc, B:105:0x0200, B:107:0x0204, B:108:0x0205, B:109:0x020a, B:110:0x020b, B:111:0x0212, B:112:0x0213, B:113:0x021a, B:114:0x021b), top: B:128:0x01e2 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x020b A[Catch: all -> 0x01f5, TryCatch #5 {all -> 0x01f5, blocks: (B:92:0x01e2, B:94:0x01e9, B:96:0x01ed, B:98:0x01f1, B:101:0x01f8, B:103:0x01fc, B:105:0x0200, B:107:0x0204, B:108:0x0205, B:109:0x020a, B:110:0x020b, B:111:0x0212, B:112:0x0213, B:113:0x021a, B:114:0x021b), top: B:128:0x01e2 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x0213 A[Catch: all -> 0x01f5, TryCatch #5 {all -> 0x01f5, blocks: (B:92:0x01e2, B:94:0x01e9, B:96:0x01ed, B:98:0x01f1, B:101:0x01f8, B:103:0x01fc, B:105:0x0200, B:107:0x0204, B:108:0x0205, B:109:0x020a, B:110:0x020b, B:111:0x0212, B:112:0x0213, B:113:0x021a, B:114:0x021b), top: B:128:0x01e2 }] */
    /* JADX WARN: Code duplicated, block: B:114:0x021b A[Catch: all -> 0x01f5, TRY_LEAVE, TryCatch #5 {all -> 0x01f5, blocks: (B:92:0x01e2, B:94:0x01e9, B:96:0x01ed, B:98:0x01f1, B:101:0x01f8, B:103:0x01fc, B:105:0x0200, B:107:0x0204, B:108:0x0205, B:109:0x020a, B:110:0x020b, B:111:0x0212, B:112:0x0213, B:113:0x021a, B:114:0x021b), top: B:128:0x01e2 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x0125 A[Catch: all -> 0x0079, TryCatch #6 {all -> 0x0079, blocks: (B:86:0x01d6, B:27:0x0073, B:45:0x011f, B:47:0x0125, B:49:0x012a), top: B:129:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x012a A[Catch: all -> 0x0079, TRY_LEAVE, TryCatch #6 {all -> 0x0079, blocks: (B:86:0x01d6, B:27:0x0073, B:45:0x011f, B:47:0x0125, B:49:0x012a), top: B:129:0x0073 }] */
    /* JADX WARN: Code duplicated, block: B:52:0x0137 A[Catch: all -> 0x0173, TryCatch #4 {all -> 0x0173, blocks: (B:50:0x0133, B:52:0x0137, B:54:0x0168, B:61:0x0176, B:82:0x01c4), top: B:127:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:60:0x0175  */
    /* JADX WARN: Code duplicated, block: B:64:0x018f  */
    /* JADX WARN: Code duplicated, block: B:67:0x0196 A[Catch: all -> 0x0062, TryCatch #2 {all -> 0x0062, blocks: (B:22:0x005d, B:65:0x0192, B:67:0x0196, B:71:0x019c), top: B:123:0x005d }] */
    /* JADX WARN: Code duplicated, block: B:74:0x01b1  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code duplicated, block: B:82:0x01c4 A[Catch: all -> 0x0173, TRY_ENTER, TRY_LEAVE, TryCatch #4 {all -> 0x0173, blocks: (B:50:0x0133, B:52:0x0137, B:54:0x0168, B:61:0x0176, B:82:0x01c4), top: B:127:0x0133 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01e9 A[Catch: all -> 0x01f5, TryCatch #5 {all -> 0x01f5, blocks: (B:92:0x01e2, B:94:0x01e9, B:96:0x01ed, B:98:0x01f1, B:101:0x01f8, B:103:0x01fc, B:105:0x0200, B:107:0x0204, B:108:0x0205, B:109:0x020a, B:110:0x020b, B:111:0x0212, B:112:0x0213, B:113:0x021a, B:114:0x021b), top: B:128:0x01e2 }] */
    /* JADX WARN: Code duplicated, block: B:96:0x01ed A[Catch: all -> 0x01f5, TryCatch #5 {all -> 0x01f5, blocks: (B:92:0x01e2, B:94:0x01e9, B:96:0x01ed, B:98:0x01f1, B:101:0x01f8, B:103:0x01fc, B:105:0x0200, B:107:0x0204, B:108:0x0205, B:109:0x020a, B:110:0x020b, B:111:0x0212, B:112:0x0213, B:113:0x021a, B:114:0x021b), top: B:128:0x01e2 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v21 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v42 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v2, types: [ads_mobile_sdk.z14, java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r12v8 */
    /* JADX WARN: Type inference failed for: r12v9 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [ads_mobile_sdk.z14] */
    /* JADX WARN: Type inference failed for: r13v10, types: [ads_mobile_sdk.z14] */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v7, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v8 */
    /* JADX WARN: Type inference failed for: r1v31 */
    /* JADX WARN: Type inference failed for: r1v32, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v35 */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v8, types: [ads_mobile_sdk.z14] */
    /* JADX WARN: Type inference failed for: r3v0, types: [int] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v21, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v24, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10, types: [ads_mobile_sdk.z14] */
    /* JADX WARN: Type inference failed for: r7v12, types: [ads_mobile_sdk.z14] */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8 */
    public final Object a(defpackage.eq eqVar) throws Throwable {
        rl0 rl0Var;
        ?? r13;
        ?? A;
        ta1 ta1Var;
        qm0 qm0Var;
        s32 s32Var;
        ?? r3;
        ?? r7;
        qm0 qm0Var2;
        defpackage.fi2 fi2Var;
        sa3 sa3Var;
        m21 q21Var;
        String strA;
        ?? r1;
        bi1 bi1Var;
        ?? r6;
        String str;
        ?? r0;
        boolean z;
        ?? r8;
        ?? r4;
        ?? r2;
        ?? r9;
        bi1 bi1Var2;
        String str2;
        ?? r5;
        String str3;
        ?? r10;
        ?? r11;
        if (eqVar instanceof rl0) {
            rl0Var = (rl0) eqVar;
            int i = rl0Var.i;
            if ((i & Integer.MIN_VALUE) != 0) {
                rl0Var.i = i - Integer.MIN_VALUE;
            } else {
                rl0Var = new rl0(this, eqVar);
            }
        } else {
            rl0Var = new rl0(this, eqVar);
        }
        Object objB = rl0Var.g;
        ?? r12 = rl0Var.i;
        String str4 = "";
        String str5 = null;
        defpackage.ar arVar = defpackage.ar.a;
        try {
            if (r12 == 0) {
                ih0.E(objB);
                WeakHashMap weakHashMap = p24.a;
                A = p24.a(w31.U0, p10.a, true);
                try {
                    s32 s32Var2 = this.i;
                    ta1Var = new ta1();
                    iz0 iz0Var = this.f;
                    iz0Var.getClass();
                    String str6 = (String) iz0Var.a("gads:drx_debug:in_app_preview_status_url", "https://www.google.com/dfp/inAppPreview", is.a$25);
                    rl0Var.a = this;
                    rl0Var.b = A;
                    rl0Var.c = A;
                    rl0Var.d = ta1Var;
                    rl0Var.e = s32Var2;
                    rl0Var.i = 1;
                    String str7 = this.l;
                    bi1 bi1Var3 = this.j;
                    bi1Var3.getClass();
                    Comparable comparableA = bi1.a(bi1Var3, str6, str7, null, rl0Var);
                    if (comparableA != arVar) {
                        qm0Var = this;
                        s32Var = s32Var2;
                        objB = comparableA;
                        r13 = A;
                        A = A;
                    }
                    return arVar;
                } catch (Throwable th) {
                    th = th;
                    r13 = A;
                    r13.b(th);
                    if (!(th instanceof de2)) {
                        if (!(th instanceof tk1) && !(th instanceof CancellationException)) {
                            r13.a(th);
                        }
                        if (!(th instanceof tk1)) {
                            if (!(th instanceof CancellationException)) {
                                if (th instanceof a31) {
                                    throw th;
                                }
                                throw new f21(th);
                            }
                            throw new a21(th);
                        }
                        throw new n41(th);
                    }
                    throw th;
                }
            }
            if (r12 != 1) {
                if (r12 == 2) {
                    r11 = (Closeable) rl0Var.c;
                    r10 = (z14) rl0Var.b;
                    qm0 qm0Var3 = (qm0) rl0Var.a;
                    try {
                        ih0.E(objB);
                        qm0Var2 = qm0Var3;
                        r3 = r11;
                        r7 = r10;
                        fi2Var = (defpackage.fi2) objB;
                        if (fi2Var instanceof m21) {
                            q21Var = (m21) fi2Var;
                        } else {
                            fi2Var.getClass();
                            try {
                                sa3Var = ((wa1) ((u21) fi2Var).b).d;
                                if (sa3Var != null) {
                                    wj0 wj0Var = (wj0) new md0().c(sa3.a(sa3Var), new defpackage.zn1(wj0.class));
                                    qm0Var2.h.g.set(pv1.a(wj0Var, "gct", ""));
                                    strA = pv1.a(wj0Var, "status", "");
                                    if (!strA.equals("0") || strA.equals("2")) {
                                        r1 = 1;
                                    } else {
                                        r1 = 0;
                                    }
                                    bi1Var = qm0Var2.j;
                                    rl0Var.a = qm0Var2;
                                    rl0Var.b = r7;
                                    rl0Var.c = r3;
                                    rl0Var.d = strA;
                                    rl0Var.f = r1;
                                    rl0Var.i = 3;
                                    bi1Var.getClass();
                                    if (bi1.a(bi1Var, (boolean) r1, rl0Var) != arVar) {
                                        r6 = r3;
                                        str = strA;
                                        r0 = r1;
                                        r9 = r7;
                                        bi1Var2 = qm0Var2.j;
                                        if (r0 != 0) {
                                            str4 = str3;
                                        }
                                        rl0Var.a = r9;
                                        rl0Var.b = r6;
                                        rl0Var.c = str;
                                        rl0Var.d = null;
                                        rl0Var.i = 4;
                                        bi1Var2.getClass();
                                        if (bi1.a(bi1Var2, str4, rl0Var) != arVar) {
                                            str2 = str;
                                            r5 = r6;
                                            u21 u21Var = new u21(str2);
                                            defpackage.lo2.g(r5, null);
                                            return u21Var;
                                        }
                                    }
                                    return arVar;
                                }
                                q21Var = new q21("Null response body when fetching creative preview token", 1);
                            } catch (Throwable th2) {
                                th = th2;
                                r4 = r3;
                                r8 = r7;
                                r2 = r8;
                                z = false;
                                q21Var = new n21(th, false ? 1 : 0, str5, 6);
                                r10 = r2;
                                r11 = r4;
                            }
                        }
                        z = false;
                        r11 = r3;
                        r10 = r7;
                        f34.a(q21Var, z);
                        defpackage.lo2.g(r11, null);
                        return q21Var;
                    } catch (Throwable th3) {
                        th = th3;
                        A = r11;
                        r13 = r10;
                        try {
                            r13.b(th);
                            if (!(th instanceof de2)) {
                                if (!(th instanceof tk1)) {
                                    r13.a(th);
                                }
                                if (!(th instanceof tk1)) {
                                    if (!(th instanceof CancellationException)) {
                                        if (th instanceof a31) {
                                            throw th;
                                        }
                                        throw new f21(th);
                                    }
                                    throw new a21(th);
                                }
                                throw new n41(th);
                            }
                            throw th;
                        } catch (Throwable th4) {
                            try {
                                throw th4;
                            } catch (Throwable th5) {
                                defpackage.lo2.g(A, th4);
                                throw th5;
                            }
                        }
                    }
                }
                if (r12 == 3) {
                    int i2 = rl0Var.f;
                    str = (String) rl0Var.d;
                    r6 = (Closeable) rl0Var.c;
                    r9 = (z14) rl0Var.b;
                    qm0Var2 = (qm0) rl0Var.a;
                    try {
                        ih0.E(objB);
                        r0 = i2;
                        r6 = r6;
                        r9 = r9;
                        bi1Var2 = qm0Var2.j;
                        if (r0 != 0 && (str3 = qm0Var2.l) != null) {
                            str4 = str3;
                        }
                        rl0Var.a = r9;
                        rl0Var.b = r6;
                        rl0Var.c = str;
                        rl0Var.d = null;
                        rl0Var.i = 4;
                        bi1Var2.getClass();
                        if (bi1.a(bi1Var2, str4, rl0Var) != arVar) {
                            str2 = str;
                            r5 = r6;
                        }
                        return arVar;
                    } catch (Throwable th6) {
                        th = th6;
                        r4 = r6;
                        r8 = r9;
                        r2 = r8;
                        z = false;
                        q21Var = new n21(th, false ? 1 : 0, str5, 6);
                        r10 = r2;
                        r11 = r4;
                        f34.a(q21Var, z);
                        defpackage.lo2.g(r11, null);
                        return q21Var;
                    }
                }
                if (r12 != 4) {
                    cw1.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                str2 = (String) rl0Var.c;
                r4 = rl0Var.b;
                r2 = (z14) rl0Var.a;
                try {
                    ih0.E(objB);
                    r5 = r4;
                } catch (Throwable th7) {
                    th = th7;
                    z = false;
                    q21Var = new n21(th, false ? 1 : 0, str5, 6);
                    r10 = r2;
                    r11 = r4;
                    f34.a(q21Var, z);
                    defpackage.lo2.g(r11, null);
                    return q21Var;
                }
                u21 u21Var2 = new u21(str2);
                defpackage.lo2.g(r5, null);
                return u21Var2;
            }
            s32Var = rl0Var.e;
            ta1Var = (ta1) rl0Var.d;
            A = (Closeable) rl0Var.c;
            r13 = (z14) rl0Var.b;
            qm0Var = (qm0) rl0Var.a;
            try {
                ih0.E(objB);
                A = A;
                r13 = r13;
            } catch (Throwable th8) {
                th = th8;
                r13.b(th);
                if (!(th instanceof de2)) {
                    if (!(th instanceof tk1)) {
                        r13.a(th);
                    }
                    if (!(th instanceof tk1)) {
                        if (!(th instanceof CancellationException)) {
                            if (th instanceof a31) {
                                throw th;
                            }
                            throw new f21(th);
                        }
                        throw new a21(th);
                    }
                    throw new n41(th);
                }
                throw th;
            }
            String string = ((Uri) objB).toString();
            string.getClass();
            ta1Var.b(string);
            ua1 ua1VarA = ta1Var.a();
            iz0 iz0Var2 = qm0Var.f;
            iz0Var2.getClass();
            int i3 = qy.d;
            qy qyVar = (qy) iz0Var2.a("gads:drx_debug:timeout_ms", new qy(b5.T(5, sy.SECONDS)), is.a$17);
            rl0Var.a = qm0Var;
            rl0Var.b = r13;
            rl0Var.c = A;
            rl0Var.d = null;
            rl0Var.e = null;
            rl0Var.i = 2;
            objB = s32.b(s32Var, ua1VarA, qyVar, rl0Var, 28);
            if (objB != arVar) {
                r3 = A;
                r7 = r13;
                qm0Var2 = qm0Var;
                fi2Var = (defpackage.fi2) objB;
                if (fi2Var instanceof m21) {
                    q21Var = (m21) fi2Var;
                } else {
                    fi2Var.getClass();
                    sa3Var = ((wa1) ((u21) fi2Var).b).d;
                    if (sa3Var != null) {
                        wj0 wj0Var2 = (wj0) new md0().c(sa3.a(sa3Var), new defpackage.zn1(wj0.class));
                        qm0Var2.h.g.set(pv1.a(wj0Var2, "gct", ""));
                        strA = pv1.a(wj0Var2, "status", "");
                        if (strA.equals("0")) {
                            r1 = 1;
                        } else {
                            r1 = 1;
                        }
                        bi1Var = qm0Var2.j;
                        rl0Var.a = qm0Var2;
                        rl0Var.b = r7;
                        rl0Var.c = r3;
                        rl0Var.d = strA;
                        rl0Var.f = r1;
                        rl0Var.i = 3;
                        bi1Var.getClass();
                        if (bi1.a(bi1Var, (boolean) r1, rl0Var) != arVar) {
                            r6 = r3;
                            str = strA;
                            r0 = r1;
                            r9 = r7;
                            bi1Var2 = qm0Var2.j;
                            if (r0 != 0) {
                                str4 = str3;
                            }
                            rl0Var.a = r9;
                            rl0Var.b = r6;
                            rl0Var.c = str;
                            rl0Var.d = null;
                            rl0Var.i = 4;
                            bi1Var2.getClass();
                            if (bi1.a(bi1Var2, str4, rl0Var) != arVar) {
                                str2 = str;
                                r5 = r6;
                                u21 u21Var3 = new u21(str2);
                                defpackage.lo2.g(r5, null);
                                return u21Var3;
                            }
                        }
                    } else {
                        q21Var = new q21("Null response body when fetching creative preview token", 1);
                    }
                }
                z = false;
                r11 = r3;
                r10 = r7;
                f34.a(q21Var, z);
                defpackage.lo2.g(r11, null);
                return q21Var;
            }
            return arVar;
        } catch (Throwable th9) {
            th = th9;
            r13 = rl0Var;
            A = r12;
        }
    }

    public final String a(String str, boolean z) {
        if (str.length() != 0) {
            Pattern patternCompile = Pattern.compile("\\+");
            patternCompile.getClass();
            String strReplaceAll = patternCompile.matcher(str).replaceAll("%20");
            strReplaceAll.getClass();
            Uri uriBuild = new Uri.Builder().encodedQuery(strReplaceAll).build();
            uriBuild.getClass();
            String string = defpackage.jh1.u0(kn.t0(this.g.d(uriBuild).entrySet(), "\n\n", 0, new sl0(this, z), 30)).toString();
            if (!defpackage.jh1.n0(string)) {
                return string;
            }
        }
        return "No debug information";
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0047 A[PHI: r3 r5 r7
      0x0047: PHI (r3v3 ads_mobile_sdk.qm0) = (r3v0 ads_mobile_sdk.qm0), (r3v1 ads_mobile_sdk.qm0), (r3v4 ads_mobile_sdk.qm0) binds: [B:20:0x0045, B:14:0x0032, B:4:0x000b] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r5v3 android.app.Activity) = (r5v0 android.app.Activity), (r5v1 android.app.Activity), (r5v4 android.app.Activity) binds: [B:20:0x0045, B:14:0x0032, B:4:0x000b] A[DONT_GENERATE, DONT_INLINE]
      0x0047: PHI (r7v3 ads_mobile_sdk.pm0) = (r7v0 ads_mobile_sdk.pm0), (r7v1 ads_mobile_sdk.pm0), (r7v4 ads_mobile_sdk.pm0) binds: [B:20:0x0045, B:14:0x0032, B:4:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:24:0x006c  */
    /* JADX WARN: Code duplicated, block: B:26:0x006f A[RETURN] */
    public final Object a(Activity activity, String str, pm0 pm0Var) throws Throwable {
        qm0 qm0Var;
        Activity activity2;
        pm0 pm0Var2;
        Object objA;
        int iHashCode = str.hashCode();
        defpackage.ar arVar = defpackage.ar.a;
        defpackage.mo1 mo1Var = defpackage.mo1.a;
        switch (iHashCode) {
            case 48:
                qm0Var = this;
                activity2 = activity;
                pm0Var2 = pm0Var;
                if (!str.equals("0")) {
                    f34.a(6, "Invalid creative preview status: ".concat(str.substring(0, Math.min(50, str.length()))), null);
                    objA = a(qm0Var, (String) null, activity2, false, (defpackage.eq) pm0Var2, 10);
                    if (objA != arVar) {
                        objA = mo1Var;
                    }
                    if (objA == arVar) {
                        return objA;
                    }
                } else {
                    Object objA2 = a(qm0Var, "The device is successfully linked for creative preview.", activity2, false, (defpackage.eq) pm0Var2, 1);
                    if (objA2 != arVar) {
                        objA2 = mo1Var;
                    }
                    if (objA2 == arVar) {
                        return objA2;
                    }
                }
                return mo1Var;
            case 49:
                qm0Var = this;
                activity2 = activity;
                pm0Var2 = pm0Var;
                if (str.equals("1")) {
                    Object objC = qm0Var.c(pm0Var2);
                    if (objC == arVar) {
                        return objC;
                    }
                } else {
                    f34.a(6, "Invalid creative preview status: ".concat(str.substring(0, Math.min(50, str.length()))), null);
                    objA = a(qm0Var, (String) null, activity2, false, (defpackage.eq) pm0Var2, 10);
                    if (objA != arVar) {
                        objA = mo1Var;
                    }
                    if (objA == arVar) {
                        return objA;
                    }
                }
                return mo1Var;
            case 50:
                if (str.equals("2")) {
                    Object objA3 = a(this, "There was no creative pushed from DFP to the device.", activity, true, (defpackage.eq) pm0Var, 1);
                    if (objA3 != arVar) {
                        objA3 = mo1Var;
                    }
                    if (objA3 == arVar) {
                        return objA3;
                    }
                }
                return mo1Var;
            default:
                qm0Var = this;
                activity2 = activity;
                pm0Var2 = pm0Var;
                f34.a(6, "Invalid creative preview status: ".concat(str.substring(0, Math.min(50, str.length()))), null);
                objA = a(qm0Var, (String) null, activity2, false, (defpackage.eq) pm0Var2, 10);
                if (objA != arVar) {
                    objA = mo1Var;
                }
                if (objA == arVar) {
                    return objA;
                }
                return mo1Var;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0192 A[Catch: all -> 0x018b, TryCatch #10 {all -> 0x018b, blocks: (B:97:0x0178, B:99:0x017f, B:101:0x0183, B:103:0x0187, B:106:0x018e, B:108:0x0192, B:110:0x0196, B:112:0x019a, B:113:0x019b, B:114:0x01a0, B:115:0x01a1, B:116:0x01a8, B:117:0x01a9, B:118:0x01b0, B:119:0x01b1), top: B:141:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:110:0x0196 A[Catch: all -> 0x018b, TryCatch #10 {all -> 0x018b, blocks: (B:97:0x0178, B:99:0x017f, B:101:0x0183, B:103:0x0187, B:106:0x018e, B:108:0x0192, B:110:0x0196, B:112:0x019a, B:113:0x019b, B:114:0x01a0, B:115:0x01a1, B:116:0x01a8, B:117:0x01a9, B:118:0x01b0, B:119:0x01b1), top: B:141:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:112:0x019a A[Catch: all -> 0x018b, TryCatch #10 {all -> 0x018b, blocks: (B:97:0x0178, B:99:0x017f, B:101:0x0183, B:103:0x0187, B:106:0x018e, B:108:0x0192, B:110:0x0196, B:112:0x019a, B:113:0x019b, B:114:0x01a0, B:115:0x01a1, B:116:0x01a8, B:117:0x01a9, B:118:0x01b0, B:119:0x01b1), top: B:141:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:113:0x019b A[Catch: all -> 0x018b, TryCatch #10 {all -> 0x018b, blocks: (B:97:0x0178, B:99:0x017f, B:101:0x0183, B:103:0x0187, B:106:0x018e, B:108:0x0192, B:110:0x0196, B:112:0x019a, B:113:0x019b, B:114:0x01a0, B:115:0x01a1, B:116:0x01a8, B:117:0x01a9, B:118:0x01b0, B:119:0x01b1), top: B:141:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:115:0x01a1 A[Catch: all -> 0x018b, TryCatch #10 {all -> 0x018b, blocks: (B:97:0x0178, B:99:0x017f, B:101:0x0183, B:103:0x0187, B:106:0x018e, B:108:0x0192, B:110:0x0196, B:112:0x019a, B:113:0x019b, B:114:0x01a0, B:115:0x01a1, B:116:0x01a8, B:117:0x01a9, B:118:0x01b0, B:119:0x01b1), top: B:141:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:117:0x01a9 A[Catch: all -> 0x018b, TryCatch #10 {all -> 0x018b, blocks: (B:97:0x0178, B:99:0x017f, B:101:0x0183, B:103:0x0187, B:106:0x018e, B:108:0x0192, B:110:0x0196, B:112:0x019a, B:113:0x019b, B:114:0x01a0, B:115:0x01a1, B:116:0x01a8, B:117:0x01a9, B:118:0x01b0, B:119:0x01b1), top: B:141:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:119:0x01b1 A[Catch: all -> 0x018b, TRY_LEAVE, TryCatch #10 {all -> 0x018b, blocks: (B:97:0x0178, B:99:0x017f, B:101:0x0183, B:103:0x0187, B:106:0x018e, B:108:0x0192, B:110:0x0196, B:112:0x019a, B:113:0x019b, B:114:0x01a0, B:115:0x01a1, B:116:0x01a8, B:117:0x01a9, B:118:0x01b0, B:119:0x01b1), top: B:141:0x0178 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x00e6 A[Catch: all -> 0x00f2, TryCatch #1 {all -> 0x00f2, blocks: (B:49:0x00df, B:51:0x00e6, B:53:0x00ea, B:55:0x00ee, B:58:0x00f5, B:60:0x00f9, B:62:0x00fd, B:64:0x0101, B:65:0x0102, B:66:0x0107, B:67:0x0108, B:68:0x010f, B:69:0x0110, B:70:0x0117, B:71:0x0118), top: B:125:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:60:0x00f9 A[Catch: all -> 0x00f2, TryCatch #1 {all -> 0x00f2, blocks: (B:49:0x00df, B:51:0x00e6, B:53:0x00ea, B:55:0x00ee, B:58:0x00f5, B:60:0x00f9, B:62:0x00fd, B:64:0x0101, B:65:0x0102, B:66:0x0107, B:67:0x0108, B:68:0x010f, B:69:0x0110, B:70:0x0117, B:71:0x0118), top: B:125:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:62:0x00fd A[Catch: all -> 0x00f2, TryCatch #1 {all -> 0x00f2, blocks: (B:49:0x00df, B:51:0x00e6, B:53:0x00ea, B:55:0x00ee, B:58:0x00f5, B:60:0x00f9, B:62:0x00fd, B:64:0x0101, B:65:0x0102, B:66:0x0107, B:67:0x0108, B:68:0x010f, B:69:0x0110, B:70:0x0117, B:71:0x0118), top: B:125:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0101 A[Catch: all -> 0x00f2, TryCatch #1 {all -> 0x00f2, blocks: (B:49:0x00df, B:51:0x00e6, B:53:0x00ea, B:55:0x00ee, B:58:0x00f5, B:60:0x00f9, B:62:0x00fd, B:64:0x0101, B:65:0x0102, B:66:0x0107, B:67:0x0108, B:68:0x010f, B:69:0x0110, B:70:0x0117, B:71:0x0118), top: B:125:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:65:0x0102 A[Catch: all -> 0x00f2, TryCatch #1 {all -> 0x00f2, blocks: (B:49:0x00df, B:51:0x00e6, B:53:0x00ea, B:55:0x00ee, B:58:0x00f5, B:60:0x00f9, B:62:0x00fd, B:64:0x0101, B:65:0x0102, B:66:0x0107, B:67:0x0108, B:68:0x010f, B:69:0x0110, B:70:0x0117, B:71:0x0118), top: B:125:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:67:0x0108 A[Catch: all -> 0x00f2, TryCatch #1 {all -> 0x00f2, blocks: (B:49:0x00df, B:51:0x00e6, B:53:0x00ea, B:55:0x00ee, B:58:0x00f5, B:60:0x00f9, B:62:0x00fd, B:64:0x0101, B:65:0x0102, B:66:0x0107, B:67:0x0108, B:68:0x010f, B:69:0x0110, B:70:0x0117, B:71:0x0118), top: B:125:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:69:0x0110 A[Catch: all -> 0x00f2, TryCatch #1 {all -> 0x00f2, blocks: (B:49:0x00df, B:51:0x00e6, B:53:0x00ea, B:55:0x00ee, B:58:0x00f5, B:60:0x00f9, B:62:0x00fd, B:64:0x0101, B:65:0x0102, B:66:0x0107, B:67:0x0108, B:68:0x010f, B:69:0x0110, B:70:0x0117, B:71:0x0118), top: B:125:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:71:0x0118 A[Catch: all -> 0x00f2, TRY_LEAVE, TryCatch #1 {all -> 0x00f2, blocks: (B:49:0x00df, B:51:0x00e6, B:53:0x00ea, B:55:0x00ee, B:58:0x00f5, B:60:0x00f9, B:62:0x00fd, B:64:0x0101, B:65:0x0102, B:66:0x0107, B:67:0x0108, B:68:0x010f, B:69:0x0110, B:70:0x0117, B:71:0x0118), top: B:125:0x00df }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Code duplicated, block: B:99:0x017f A[Catch: all -> 0x018b, TryCatch #10 {all -> 0x018b, blocks: (B:97:0x0178, B:99:0x017f, B:101:0x0183, B:103:0x0187, B:106:0x018e, B:108:0x0192, B:110:0x0196, B:112:0x019a, B:113:0x019b, B:114:0x01a0, B:115:0x01a1, B:116:0x01a8, B:117:0x01a9, B:118:0x01b0, B:119:0x01b1), top: B:141:0x0178 }] */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00b7, code lost:
    
        if (r1.a(r0, r4) == r5) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0152, code lost:
    
        if (r1.a(r0, r4) == r5) goto L87;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(qm0 qm0Var, String str, String str2, wj0 wj0Var, s24 s24Var, defpackage.eq eqVar) throws Throwable {
        ul0 ul0Var;
        z14 z14VarA;
        z14 z14Var;
        z14 z14Var2;
        z14 z14VarA2;
        z14 z14Var3;
        z14 z14Var4;
        z14 z14Var5;
        z14 z14Var6;
        qm0 qm0Var2 = qm0Var;
        defpackage.mo1 mo1Var = defpackage.mo1.a;
        if (eqVar instanceof ul0) {
            ul0Var = (ul0) eqVar;
            int i = ul0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ul0Var.f = i - Integer.MIN_VALUE;
            } else {
                ul0Var = new ul0(qm0Var2, eqVar);
            }
        } else {
            ul0Var = new ul0(qm0Var2, eqVar);
        }
        Object obj = ul0Var.d;
        defpackage.ar arVar = defpackage.ar.a;
        int i2 = ul0Var.f;
        if (i2 == 0) {
            ih0.E(obj);
            if (!qm0Var2.k.getAndSet(true)) {
                qm0Var2.l = str;
                qm0Var2.m = str2;
                qm0Var2.n = wj0Var;
                qm0Var2.o = s24Var;
                jd3 jd3Var = qm0Var2.c;
                w31 w31Var = w31.S0;
                p10 p10Var = p10.a;
                if (p24.b().a == null) {
                    z14VarA2 = jd3.a(jd3Var, w31Var, p10Var, s24Var);
                    try {
                        Activity activityG = qm0Var2.e.g();
                        if (activityG == null) {
                            q.c("Can not display debug menu without an Activity context.", null);
                            f34.a(6, "No Activity context available for displaying the debug menu.", null);
                            qm0Var2.k.set(false);
                            z14VarA2.close();
                            return mo1Var;
                        }
                        String packageName = activityG.getPackageName();
                        packageName.getClass();
                        qm0Var2.p = packageName;
                        try {
                            ul0Var.a = qm0Var2;
                            ul0Var.b = z14VarA2;
                            ul0Var.c = z14VarA2;
                            ul0Var.f = 1;
                        } catch (Throwable th) {
                            th = th;
                            z14Var4 = z14VarA2;
                            qm0Var2.k.set(false);
                            z14 z14VarA3 = p24.a();
                            z14VarA3.e().m = false;
                            z14VarA3.a(th);
                            qm0Var2.d.a("Failed to show debug menu dialog", th);
                            z14Var5 = z14VarA2;
                            defpackage.lo2.g(z14Var5, null);
                            return mo1Var;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        z14Var3 = z14VarA2;
                        z14VarA2.b(th);
                        if (!(th instanceof de2)) {
                            if (!(th instanceof tk1) && !(th instanceof CancellationException)) {
                                z14VarA2.a(th);
                            }
                            if (!(th instanceof tk1)) {
                                if (!(th instanceof CancellationException)) {
                                    if (th instanceof a31) {
                                        throw th;
                                    }
                                    throw new f21(th);
                                }
                                throw new a21(th);
                            }
                            throw new n41(th);
                        }
                        throw th;
                    }
                } else {
                    z14VarA = p24.a(w31Var, p10Var, true);
                    try {
                        Activity activityG2 = qm0Var2.e.g();
                        if (activityG2 == null) {
                            q.c("Can not display debug menu without an Activity context.", null);
                            f34.a(6, "No Activity context available for displaying the debug menu.", null);
                            qm0Var2.k.set(false);
                            z14VarA.close();
                            return mo1Var;
                        }
                        String packageName2 = activityG2.getPackageName();
                        packageName2.getClass();
                        qm0Var2.p = packageName2;
                        try {
                            ul0Var.a = qm0Var2;
                            ul0Var.b = z14VarA;
                            ul0Var.c = z14VarA;
                            ul0Var.f = 2;
                        } catch (Throwable th3) {
                            th = th3;
                            z14Var2 = z14VarA;
                            qm0Var2.k.set(false);
                            z14 z14VarA4 = p24.a();
                            z14VarA4.e().m = false;
                            z14VarA4.a(th);
                            qm0Var2.d.a("Failed to show debug menu dialog", th);
                            z14Var6 = z14VarA;
                            defpackage.lo2.g(z14Var6, null);
                            return mo1Var;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        z14Var = z14VarA;
                        z14VarA.b(th);
                        if (!(th instanceof de2)) {
                            if (!(th instanceof tk1)) {
                                z14VarA.a(th);
                            }
                            if (!(th instanceof tk1)) {
                                if (!(th instanceof CancellationException)) {
                                    if (th instanceof a31) {
                                        throw th;
                                    }
                                    throw new f21(th);
                                }
                                throw new a21(th);
                            }
                            throw new n41(th);
                        }
                        throw th;
                    }
                }
                return arVar;
            }
        } else if (i2 == 1) {
            z14Var5 = ul0Var.c;
            z14Var4 = ul0Var.b;
            qm0 qm0Var3 = ul0Var.a;
            try {
                ih0.E(obj);
            } catch (Throwable th5) {
                th = th5;
                z14VarA2 = z14Var5;
                qm0Var2 = qm0Var3;
                try {
                    qm0Var2.k.set(false);
                    z14 z14VarA5 = p24.a();
                    z14VarA5.e().m = false;
                    z14VarA5.a(th);
                    qm0Var2.d.a("Failed to show debug menu dialog", th);
                    z14Var5 = z14VarA2;
                } catch (Throwable th6) {
                    th = th6;
                    z14Var3 = z14VarA2;
                    z14VarA2 = z14Var4;
                    try {
                        z14VarA2.b(th);
                        if (!(th instanceof de2)) {
                            if (!(th instanceof tk1)) {
                                z14VarA2.a(th);
                            }
                            if (!(th instanceof tk1)) {
                                if (!(th instanceof CancellationException)) {
                                    if (th instanceof a31) {
                                        throw th;
                                    }
                                    throw new f21(th);
                                }
                                throw new a21(th);
                            }
                            throw new n41(th);
                        }
                        throw th;
                    } catch (Throwable th7) {
                        try {
                            throw th7;
                        } catch (Throwable th8) {
                            defpackage.lo2.g(z14Var3, th7);
                            throw th8;
                        }
                    }
                }
            }
            defpackage.lo2.g(z14Var5, null);
        } else {
            if (i2 != 2) {
                cw1.t("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z14Var6 = ul0Var.c;
            z14Var2 = ul0Var.b;
            qm0 qm0Var4 = ul0Var.a;
            try {
                ih0.E(obj);
            } catch (Throwable th9) {
                th = th9;
                z14VarA = z14Var6;
                qm0Var2 = qm0Var4;
                try {
                    qm0Var2.k.set(false);
                    z14 z14VarA6 = p24.a();
                    z14VarA6.e().m = false;
                    z14VarA6.a(th);
                    qm0Var2.d.a("Failed to show debug menu dialog", th);
                    z14Var6 = z14VarA;
                } catch (Throwable th10) {
                    th = th10;
                    z14Var = z14VarA;
                    z14VarA = z14Var2;
                    try {
                        z14VarA.b(th);
                        if (!(th instanceof de2)) {
                            if (!(th instanceof tk1) && !(th instanceof CancellationException)) {
                                z14VarA.a(th);
                            }
                            if (!(th instanceof tk1)) {
                                if (!(th instanceof CancellationException)) {
                                    if (th instanceof a31) {
                                        throw th;
                                    }
                                    throw new f21(th);
                                }
                                throw new a21(th);
                            }
                            throw new n41(th);
                        }
                        throw th;
                    } catch (Throwable th11) {
                        try {
                            throw th11;
                        } catch (Throwable th12) {
                            defpackage.lo2.g(z14Var, th11);
                            throw th12;
                        }
                    }
                }
            }
            defpackage.lo2.g(z14Var6, null);
        }
        return mo1Var;
    }

    public static final void a(qm0 qm0Var, String str) {
        qm0Var.getClass();
        Activity activityG = qm0Var.e.g();
        if (activityG != null) {
            ClipboardManager clipboardManager = (ClipboardManager) activityG.getSystemService(ClipboardManager.class);
            if (clipboardManager == null) {
                Toast.makeText(activityG.getApplicationContext(), "Copy failed, unable to access clipboard", 0).show();
            } else {
                try {
                    clipboardManager.setPrimaryClip(ClipData.newPlainText("Ad Information", str));
                    Toast.makeText(activityG.getApplicationContext(), "Copied to clipboard", 0).show();
                } catch (Throwable unused) {
                    Toast.makeText(activityG.getApplicationContext(), "Copy failed, possibly due to size", 1).show();
                }
            }
        }
        f34.a(qm0Var.b, (defpackage.xh1) null, new cm0(qm0Var, null, 8), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object a(Activity activity, defpackage.eq eqVar) throws Throwable {
        fm0 fm0Var;
        ArrayList arrayList;
        int size;
        String str;
        String str2;
        i51 i51Var;
        Activity activity2;
        final int i;
        final int i2;
        i51 i51Var2;
        qm0 qm0Var;
        if (eqVar instanceof fm0) {
            fm0Var = (fm0) eqVar;
            int i3 = fm0Var.k;
            if ((i3 & Integer.MIN_VALUE) != 0) {
                fm0Var.k = i3 - Integer.MIN_VALUE;
            } else {
                fm0Var = new fm0(this, eqVar);
            }
        } else {
            fm0Var = new fm0(this, eqVar);
        }
        Object obj = fm0Var.i;
        int i4 = fm0Var.k;
        defpackage.mo1 mo1Var = defpackage.mo1.a;
        int i5 = 0;
        dq dqVar = null;
        int i6 = 1;
        defpackage.ar arVar = defpackage.ar.a;
        if (i4 == 0) {
            ih0.E(obj);
            Activity activityG = activity == null ? this.e.g() : activity;
            if (activityG == null) {
                f34.a(6, "No Activity context available for displaying the debug menu.", null);
                this.k.set(false);
                return mo1Var;
            }
            arrayList = new ArrayList();
            arrayList.add("Ad information");
            size = arrayList.size() - 1;
            lo loVar = this.h;
            Object obj2 = loVar.g.get();
            obj2.getClass();
            if (defpackage.jh1.n0((CharSequence) obj2)) {
                str = "Creative preview";
            } else {
                str = "Creative preview (enabled)";
            }
            arrayList.add(str);
            int size2 = arrayList.size() - 1;
            if (loVar.h.get()) {
                str2 = "Troubleshooting (enabled)";
            } else {
                str2 = "Troubleshooting";
            }
            arrayList.add(str2);
            int size3 = arrayList.size() - 1;
            i51Var = new i51();
            i51Var.a = -1;
            i51 i51Var3 = new i51();
            i51Var3.a = -1;
            fm0Var.a = this;
            fm0Var.b = activityG;
            fm0Var.c = arrayList;
            fm0Var.d = i51Var;
            fm0Var.e = i51Var3;
            fm0Var.f = size;
            fm0Var.g = size2;
            fm0Var.h = size3;
            fm0Var.k = 1;
            bi1 bi1Var = this.j;
            bi1Var.getClass();
            Object objC = bi1.c(bi1Var, fm0Var);
            if (objC != arVar) {
                activity2 = activityG;
                obj = objC;
                i = size3;
                i2 = size2;
                i51Var2 = i51Var3;
                qm0Var = this;
            }
        }
        if (i4 != 1) {
            if (i4 == 2) {
                ih0.E(obj);
                return mo1Var;
            }
            cw1.t("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        int i7 = fm0Var.h;
        int i8 = fm0Var.g;
        size = fm0Var.f;
        i51Var2 = fm0Var.e;
        i51Var = fm0Var.d;
        arrayList = fm0Var.c;
        activity2 = fm0Var.b;
        qm0Var = fm0Var.a;
        ih0.E(obj);
        i = i7;
        i2 = i8;
        final int i9 = size;
        if (!((Boolean) obj).booleanValue()) {
            arrayList.add("Open ad inspector");
            i51Var.a = arrayList.size() - 1;
            arrayList.add("Ad inspector settings");
            i51Var2.a = arrayList.size() - 1;
        }
        final i51 i51Var4 = i51Var2;
        final i51 i51Var5 = i51Var;
        final qm0 qm0Var2 = qm0Var;
        AlertDialog.Builder items = new AlertDialog.Builder(activity2, R.style.Theme.Material.Dialog.Alert).setTitle("Select a debug mode").setNegativeButton("Close", new cb2(i5, qm0Var)).setOnDismissListener(new defpackage.eb2(qm0Var, 1)).setItems((CharSequence[]) arrayList.toArray(new String[0]), new DialogInterface.OnClickListener() { // from class: fb2
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                qm0 qm0Var3 = qm0Var2;
                qm0Var3.getClass();
                zq zqVar = qm0Var3.b;
                i51 i51Var6 = i51Var4;
                i51Var6.getClass();
                i51 i51Var7 = i51Var5;
                i51Var7.getClass();
                if (i10 == i9) {
                    f34.a(zqVar, (xh1) null, new cm0(qm0Var3, null, 2), 3);
                    return;
                }
                if (i10 == i51Var6.a) {
                    f34.a(zqVar, (xh1) null, new cm0(qm0Var3, null, 3), 3);
                    return;
                }
                if (i10 == i51Var7.a) {
                    f34.a(zqVar, (xh1) null, new cm0(qm0Var3, null, 4), 3);
                    return;
                }
                if (i10 == i2) {
                    f34.a(zqVar, (xh1) null, new cm0(qm0Var3, null, 5), 3);
                    return;
                }
                if (i10 == i) {
                    f34.a(zqVar, (xh1) null, new cm0(qm0Var3, null, 6), 3);
                    return;
                }
                q.c("Unsupported debug menu option: " + i10, null);
                qm0Var3.k.set(false);
            }
        });
        pq pqVar = qm0Var.a;
        bm0 bm0Var = new bm0(items, dqVar, i6);
        fm0Var.a = null;
        fm0Var.b = null;
        fm0Var.c = null;
        fm0Var.d = null;
        fm0Var.e = null;
        fm0Var.k = 2;
        return bw1.x(pqVar, bm0Var, fm0Var) == arVar ? arVar : mo1Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(boolean z, String str, Activity activity, boolean z2, defpackage.eq eqVar) throws Throwable {
        mm0 mm0Var;
        String str2;
        if (eqVar instanceof mm0) {
            mm0Var = (mm0) eqVar;
            int i = mm0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                mm0Var.d = i - Integer.MIN_VALUE;
            } else {
                mm0Var = new mm0(this, eqVar);
            }
        } else {
            mm0Var = new mm0(this, eqVar);
        }
        Object obj = mm0Var.b;
        int i2 = mm0Var.d;
        defpackage.mo1 mo1Var = defpackage.mo1.a;
        int i3 = 1;
        dq dqVar = null;
        try {
            if (i2 != 0) {
                if (i2 != 1) {
                    cw1.t("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                qm0 qm0Var = mm0Var.a;
                ih0.E(obj);
                return mo1Var;
            }
            ih0.E(obj);
            if (activity == null) {
                activity = this.e.g();
            }
            if (activity == null) {
                f34.a(6, "No Activity context available for showing status dialog.", null);
                this.k.set(false);
                return mo1Var;
            }
            AlertDialog.Builder builder = new AlertDialog.Builder(activity, R.style.Theme.Material.Dialog.Alert);
            if (z) {
                str2 = "Error";
            } else {
                str2 = "Info";
            }
            builder.setTitle(str2);
            builder.setMessage(str);
            builder.setOnDismissListener(new defpackage.eb2(this, 0));
            if (z2) {
                builder.setNegativeButton("Dismiss", (DialogInterface.OnClickListener) null);
                builder.setPositiveButton("Learn More", new cb2(i3, this));
            } else {
                builder.setNeutralButton("Dismiss", (DialogInterface.OnClickListener) null);
            }
            pq pqVar = this.a;
            bm0 bm0Var = new bm0(builder, dqVar, 2);
            mm0Var.a = this;
            mm0Var.d = 1;
            Object objX = bw1.x(pqVar, bm0Var, mm0Var);
            defpackage.ar arVar = defpackage.ar.a;
            return objX == arVar ? arVar : mo1Var;
        } catch (Throwable th) {
            z14 z14VarA = p24.a();
            z14VarA.e().m = false;
            z14VarA.a(th);
            this.k.set(false);
            this.d.a("Failed to show status dialog", th);
            return mo1Var;
        }
    }

    public static /* synthetic */ Object a(qm0 qm0Var, String str, Activity activity, boolean z, defpackage.eq eqVar, int i) {
        boolean z2 = (i & 1) == 0;
        if ((i & 2) != 0) {
            str = "In-app preview failed to load because of a system error. Please try again later.";
        }
        if ((i & 4) != 0) {
            activity = null;
        }
        boolean z3 = (i & 8) != 0 ? false : z;
        return qm0Var.a(z2, str, activity, z3, eqVar);
    }
}
