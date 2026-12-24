package defpackage;

import android.text.TextUtils;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public final class g31 {
    public final String a;
    public final String b;
    public final JSONObject c;
    public ArrayList d;

    public g31(String str, String str2) {
        this.a = str;
        this.b = str2;
        this.c = new JSONObject(str);
        int i = qc2.c;
        Object[] objArr = i72.i;
    }

    public final ArrayList a() {
        ArrayList arrayList = new ArrayList();
        JSONObject jSONObject = this.c;
        int i = 0;
        if (jSONObject.has("productIds")) {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("productIds");
            if (jSONArrayOptJSONArray != null) {
                while (i < jSONArrayOptJSONArray.length()) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i));
                    i++;
                }
            }
        } else {
            if (jSONObject.has("productId")) {
                arrayList.add(jSONObject.optString("productId"));
                return arrayList;
            }
            if (this.d != null || jSONObject.has("products")) {
                ArrayList arrayList2 = this.d;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                    if (jSONObject.has("products")) {
                        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("products");
                        if (jSONArrayOptJSONArray2 != null) {
                            for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(i2);
                                if (jSONObjectOptJSONObject != null) {
                                    arrayList2.add(new f31(jSONObjectOptJSONObject));
                                }
                            }
                        }
                    } else {
                        ArrayList arrayListA = a();
                        int iOptInt = jSONObject.optInt("quantity", 1);
                        Boolean boolValueOf = jSONObject.has("autoRenewing") ? Boolean.valueOf(jSONObject.optBoolean("autoRenewing")) : null;
                        int i3 = 0;
                        while (i3 < arrayListA.size()) {
                            arrayList2.add(new f31((String) arrayListA.get(i3), i3 == 0 ? iOptInt : 1, i3 == 0 ? boolValueOf : null));
                            i3++;
                        }
                    }
                    this.d = arrayList2;
                }
                int size = arrayList2.size();
                while (i < size) {
                    Object obj = arrayList2.get(i);
                    i++;
                    arrayList.add(((f31) obj).a);
                }
            }
        }
        return arrayList;
    }

    public final String b() {
        JSONObject jSONObject = this.c;
        return jSONObject.optString("token", jSONObject.optString("purchaseToken"));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g31)) {
            return false;
        }
        g31 g31Var = (g31) obj;
        return TextUtils.equals(this.a, g31Var.a) && TextUtils.equals(this.b, g31Var.b);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Purchase. Json: " + this.a;
    }
}
