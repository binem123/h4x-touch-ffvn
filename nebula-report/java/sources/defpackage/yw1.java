package defpackage;

import ads_mobile_sdk.dn2;
import ads_mobile_sdk.p24;
import ads_mobile_sdk.rk1;
import ads_mobile_sdk.z14;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-d17705ea069da9ccb575643b50fa8bb529de19a5e360148c6b85602fd6dbb8e7 */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class yw1 {
    public static int _a(int i) {
        switch (i) {
            case 0:
                return 1;
            case 1:
                return 2;
            case 2:
                return 3;
            case 3:
                return 4;
            case 4:
                return 5;
            case 5:
                return 6;
            case 6:
                return 7;
            case 7:
                return 8;
            case 8:
                return 9;
            case 9:
                return 10;
            case 10:
                return 11;
            case 11:
                return 12;
            case 12:
                return 13;
            default:
                return 0;
        }
    }

    public static final mp0 _d(int i) {
        switch (i82.y(i)) {
            case 0:
            case 7:
            case 8:
            case 10:
            case 11:
            case 17:
            case 18:
            case 19:
                return mp0.b;
            case 1:
            case 5:
            case 6:
                return mp0.c;
            case 2:
            case 12:
                return mp0.e;
            case 3:
                return mp0.h;
            case 4:
                return mp0.d;
            case 9:
                return mp0.k;
            case 13:
                return mp0.j;
            case 14:
                return mp0.i;
            case 15:
                return mp0.f;
            case 16:
                return mp0.g;
            default:
                cw1.q();
                return null;
        }
    }

    public static final int _getNumber$2(int i) {
        if (i == 8) {
            rk1.a();
            throw null;
        }
        switch (i) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 6;
            case 8:
                return -1;
            default:
                throw null;
        }
    }

    public static /* synthetic */ String a(int i) {
        if (i == 1) {
            return "_ac";
        }
        if (i == 2) {
            return "_ai";
        }
        if (i == 3) {
            return "_ar";
        }
        throw null;
    }

    public static /* synthetic */ int b(int i) {
        if (i == 1) {
            return 0;
        }
        if (i == 2) {
            return 1;
        }
        if (i == 3) {
            return 2;
        }
        if (i == 4) {
            return -1;
        }
        throw null;
    }

    public static /* synthetic */ int c(int i) {
        switch (i) {
            case 1:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
            case 7:
                return 6;
            case 8:
                return 7;
            case 9:
                return 8;
            case 10:
                return 9;
            case 11:
                return 10;
            case 12:
                return 11;
            case 13:
                return 12;
            case 14:
                return 13;
            case 15:
                return 14;
            case 16:
                return 15;
            case 17:
                return 22;
            case 18:
                return 23;
            case 19:
                return 24;
            case 20:
                return 25;
            case 21:
                return 26;
            case 22:
                return 27;
            case 23:
                return 28;
            case 24:
                return 29;
            case 25:
                return 30;
            case 26:
                return 31;
            case 27:
                return 32;
            case 28:
                return 33;
            case 29:
                return 34;
            case 30:
                return 35;
            case 31:
                return 36;
            case 32:
                return 37;
            case 33:
                return 38;
            case 34:
                return 39;
            default:
                throw null;
        }
    }

    public static int d(int i, int i2, int i3) {
        return i3 - (Integer.numberOfLeadingZeros(i) * i2);
    }

    public static int e(int i, int i2, long j) {
        return (Long.hashCode(j) + i) * i2;
    }

    public static int f(ArrayList arrayList, int i, int i2) {
        return (arrayList.hashCode() + i) * i2;
    }

    public static dn2 g(Exception exc) {
        z14 z14VarA = p24.a();
        z14VarA.a(exc);
        return z14VarA.e();
    }

    public static ClassCastException h(Object obj) {
        obj.getClass();
        return new ClassCastException();
    }

    public static ClassCastException i(Iterator it) {
        it.next().getClass();
        return new ClassCastException();
    }

    public static String j(int i, int i2, String str, String str2) {
        return str + i + str2 + i2;
    }

    public static String k(int i, String str) {
        return str + i;
    }

    public static String l(String str, int i, String str2) {
        return str + i + str2;
    }

    public static String m(String str, String str2) {
        return str + str2;
    }

    public static String n(String str, String str2, String str3) {
        return str + str2 + str3;
    }

    public static String o(String str, String str2, String str3, String str4, String str5) {
        return str + str2 + str3 + str4 + str5;
    }

    public static StringBuilder p(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        return sb;
    }

    public static void q(StringBuilder sb, String str, String str2, String str3, String str4) {
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
    }

    public static /* synthetic */ String r(int i) {
        switch (i) {
            case 1:
                return "API_METHOD_UNSPECIFIED";
            case 2:
                return "LAUNCH_BILLING_FLOW";
            case 3:
                return "ACKNOWLEDGE_PURCHASE";
            case 4:
                return "CONSUME_ASYNC";
            case 5:
                return "IS_FEATURE_SUPPORTED";
            case 6:
                return "START_CONNECTION";
            case 7:
                return "QUERY_PRODUCT_DETAILS_ASYNC";
            case 8:
                return "QUERY_SKU_DETAILS_ASYNC";
            case 9:
                return "QUERY_PURCHASES_ASYNC";
            case 10:
                return "QUERY_PURCHASES";
            case 11:
                return "QUERY_PURCHASE_HISTORY_ASYNC";
            case 12:
                return "END_CONNECTION";
            case 13:
                return "GET_BILLING_CONFIG_ASYNC";
            case 14:
                return "IS_ALTERNATIVE_BILLING_ONLY_AVAILABLE_ASYNC";
            case 15:
                return "CREATE_ALTERNATIVE_BILLING_ONLY_REPORTING_DETAILS_ASYNC";
            case 16:
                return "SHOW_ALTERNATIVE_BILLING_ONLY_INFORMATION_DIALOG";
            case 17:
                return "IS_EXTERNAL_OFFER_AVAILABLE_ASYNC";
            case 18:
                return "CREATE_EXTERNAL_OFFER_REPORTING_DETAILS_ASYNC";
            case 19:
                return "SHOW_EXTERNAL_OFFER_INFORMATION_DIALOG";
            case 20:
                return "START_BILLING_OVERRIDE_SERVICE_CONNECTION";
            case 21:
                return "END_BILLING_OVERRIDE_SERVICE_CONNECTION";
            case 22:
                return "GET_BILLING_OVERRIDE";
            case 23:
                return "GET_BILLING_CONFIG_DELEGATION_ASYNC";
            case 24:
                return "SHOW_IN_APP_MESSAGES";
            case 25:
                return "LAUNCH_REDEEM_CODE_FLOW";
            case 26:
                return "PURCHASES_UPDATED_BROADCAST";
            case 27:
                return "IS_BILLING_PROGRAM_AVAILABLE_ASYNC";
            case 28:
                return "LAUNCH_EXTERNAL_OFFER_FLOW";
            case 29:
                return "CREATE_BILLING_PROGRAM_REPORTING_DETAILS_ASYNC";
            case 30:
                return "INITIALIZE";
            case 31:
                return "LAUNCH_EXTERNAL_LINK";
            case 32:
                return "LAUNCH_SUBSCRIPTION_MANAGEMENT_ACTION_FLOW";
            case 33:
                return "SHOW_BILLING_PROGRAM_INFORMATION_DIALOG";
            case 34:
                return "GET_BILLING_CHOICE_INFO_ASYNC";
            default:
                throw null;
        }
    }

    public static /* synthetic */ String s(int i) {
        switch (i) {
            case 1:
                return "INTERNAL_ERROR";
            case 2:
                return "INVALID_REQUEST";
            case 3:
                return "NO_FILL";
            case 4:
                return "APP_ID_MISSING";
            case 5:
                return "NETWORK_ERROR";
            case 6:
                return "INVALID_AD_UNIT_ID";
            case 7:
                return "INVALID_AD_SIZE";
            case 8:
                return "MEDIATION_SHOW_ERROR";
            case 9:
                return "NOT_READY";
            case 10:
                return "AD_RESPONSE_ALREADY_USED";
            case 11:
                return "APP_NOT_FOREGROUND";
            case 12:
                return "INTERNAL_SHOW_ERROR";
            case 13:
                return "MEDIATION_NO_FILL";
            case 14:
                return "INVALID_AD_RESPONSE";
            case 15:
                return "REQUEST_ID_MISMATCH";
            case 16:
                return "TIMEOUT";
            case 17:
                return "CANCELLED";
            case 18:
                return "WEB_VIEW_DESTROYED_ERROR";
            case 19:
                return "ADAPTER_INITIALIZATION_ERROR";
            case 20:
                return "INVALID_DATA_URL";
            default:
                return "null";
        }
    }

    public static /* synthetic */ String t(int i) {
        if (i == 1) {
            return "CLICK";
        }
        if (i != 2) {
            return i != 3 ? "null" : "REWARD";
        }
        return "IMPRESSION";
    }
}
