package defpackage;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import java.util.ArrayList;
import java.util.Set;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public abstract class z72 {
    public static final int a = Runtime.getRuntime().availableProcessors();

    public static ci a(Intent intent, String str) {
        if (intent == null) {
            bi biVarA = ci.a();
            biVarA.a = 6;
            biVarA.c = "An internal error occurred.";
            return biVarA.a();
        }
        bi biVarA2 = ci.a();
        biVarA2.a = i(intent.getExtras(), str);
        biVarA2.c = e(intent.getExtras(), str);
        return biVarA2.a();
    }

    public static g31 b(String str, String str2, Set set) {
        g31 g31Var = null;
        if (str == null || str2 == null) {
            g("BillingHelper", "Received a null purchase data.");
            return null;
        }
        try {
            g31 g31Var2 = new g31(str, str2);
            try {
                set.isEmpty();
                return g31Var2;
            } catch (JSONException e) {
                e = e;
                g31Var = g31Var2;
                e.toString();
                return g31Var;
            }
        } catch (JSONException e2) {
            e = e2;
        }
    }

    public static Bundle c(ci ciVar, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("RESPONSE_CODE", ciVar.a);
        bundle.putString("DEBUG_MESSAGE", ciVar.c);
        bundle.putInt("LOG_REASON", k62.b(i));
        return bundle;
    }

    public static Bundle d(od2 od2Var, ArrayList arrayList, e32 e32Var) {
        Bundle bundle = new Bundle();
        f(bundle, od2Var);
        bundle.putBoolean("enablePendingPurchases", true);
        bundle.putString("SKU_DETAILS_RESPONSE_FORMAT", "PRODUCT_DETAILS");
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_MULTIPLE_OFFERS", new ArrayList<>(c82.l("subs", "inapp")));
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_PREORDER_OFFERS", new ArrayList<>(c82.l("inapp")));
        bundle.putStringArrayList("PRODUCT_TYPES_TO_RETURN_RENT_OFFERS", new ArrayList<>(c82.l("inapp")));
        bundle.putBoolean("SHOULD_RETURN_UNFETCHED_PRODUCTS", true);
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<String> arrayList3 = new ArrayList<>();
        ArrayList<String> arrayList4 = new ArrayList<>();
        int size = arrayList.size();
        int i = 0;
        boolean z = false;
        boolean z2 = false;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((k31) obj).getClass();
            arrayList2.add(null);
            z |= !TextUtils.isEmpty(null);
            arrayList4.add(null);
            z2 |= !TextUtils.isEmpty(null);
        }
        if (z) {
            bundle.putStringArrayList("SKU_OFFER_ID_TOKEN_LIST", arrayList2);
        }
        if (!arrayList3.isEmpty()) {
            bundle.putStringArrayList("SKU_SERIALIZED_DOCID_LIST", arrayList3);
        }
        if (z2) {
            bundle.putStringArrayList("SKU_DYNAMIC_PRODUCT_TOKEN_LIST", arrayList4);
        }
        return bundle;
    }

    public static String e(Bundle bundle, String str) {
        if (bundle == null) {
            return "";
        }
        Object obj = bundle.get("DEBUG_MESSAGE");
        if (obj == null) {
            g(str, "getDebugMessageFromBundle() got null response code, assuming OK");
            return "";
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        "Unexpected type for debug message: ".concat(obj.getClass().getName());
        return "";
    }

    public static void f(Bundle bundle, od2 od2Var) {
        bundle.putString("playBillingLibraryVersion", od2Var.a);
        String str = od2Var.b;
        if (str != null) {
            bundle.putString("playBillingLibraryWrapperVersion", str);
        }
        bundle.putLong("billingClientSessionId", od2Var.c);
        if (TextUtils.isEmpty(null)) {
            return;
        }
        bundle.putString("accountName", null);
    }

    public static void g(String str, String str2) {
        if (!Log.isLoggable(str, 2) || str2.isEmpty()) {
            return;
        }
        int i = 40000;
        while (!str2.isEmpty() && i > 0) {
            int iMin = Math.min(str2.length(), Math.min(4000, i));
            str2.substring(0, iMin);
            str2 = str2.substring(iMin);
            i -= iMin;
        }
    }

    public static int h(Bundle bundle) {
        if (bundle != null) {
            try {
                Object obj = bundle.get("LOG_REASON");
                if (obj != null) {
                    if (obj instanceof Integer) {
                        return k62.a(((Integer) obj).intValue());
                    }
                    "Unexpected type for bundle log reason: ".concat(obj.getClass().getName());
                    return 1;
                }
            } catch (Throwable th) {
                th.getMessage();
                return 1;
            }
        }
        return 1;
    }

    public static int i(Bundle bundle, String str) {
        if (bundle == null) {
            return 6;
        }
        Object obj = bundle.get("RESPONSE_CODE");
        if (obj == null) {
            g(str, "getResponseCodeFromBundle() got null response code, assuming OK");
            return 0;
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        "Unexpected type for bundle response code: ".concat(obj.getClass().getName());
        return 6;
    }
}
