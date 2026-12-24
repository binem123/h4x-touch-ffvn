package ads_mobile_sdk;

import defpackage.ok0;
import java.util.Map;

/* compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* loaded from: classes.dex */
public final class ic1 {
    public static final /* synthetic */ ok0[] b = {defpackage.wg2.d(ic1.class, "impressionData", "getImpressionData()Ljava/util/Map;")};
    public final vm a;

    public ic1() {
        Object obj = null;
        this.a = new vm(1, obj, obj);
    }

    public final String a() {
        Object obj;
        String str;
        Object obj2;
        ok0[] ok0VarArr = b;
        ok0 ok0Var = ok0VarArr[0];
        vm vmVar = this.a;
        Map map = (Map) vmVar.getValue(this, ok0Var);
        if (map != null) {
            obj = map.get("targetAppId");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        if (str == null) {
            Map map2 = (Map) vmVar.getValue(this, ok0VarArr[0]);
            if (map2 != null) {
                obj2 = map2.get("targetPackageName");
            } else {
                obj2 = null;
            }
            if (!(obj2 instanceof String)) {
                return null;
            }
            return (String) obj2;
        }
        return str;
    }
}
