package hj;

import ag.x;
import android.app.Application;
import android.content.Context;
import com.appsflyer.AFInAppEventParameterName;
import com.appsflyer.AFInAppEventType;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerLib;
import hj.a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.z;

/* compiled from: AppsFlyerManager.kt */
/* loaded from: classes2.dex */
public final class c implements hj.b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Context f15942a;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: AppsFlyerManager.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;

        @NotNull
        private final String type;
        public static final a TUTORIAL = new a("TUTORIAL", 0, AFInAppEventType.TUTORIAL_COMPLETION);
        public static final a REGISTER = new a("REGISTER", 1, AFInAppEventType.COMPLETE_REGISTRATION);
        public static final a LOGIN = new a("LOGIN", 2, AFInAppEventType.LOGIN);
        public static final a SEARCH = new a("SEARCH", 3, AFInAppEventType.SEARCH);
        public static final a PDP = new a("PDP", 4, AFInAppEventType.CONTENT_VIEW);
        public static final a WISH_LIST = new a("WISH_LIST", 5, AFInAppEventType.ADD_TO_WISH_LIST);
        public static final a CART = new a("CART", 6, AFInAppEventType.ADD_TO_CART);
        public static final a PURCHASE_EC = new a("PURCHASE_EC", 7, AFInAppEventType.PURCHASE);
        public static final a PURCHASE_STORE = new a("PURCHASE_STORE", 8, AFInAppEventType.PURCHASE);
        public static final a COUPON = new a("COUPON", 9, AFInAppEventParameterName.COUPON_CODE);
        public static final a SCAN = new a("SCAN", 10, "scan");
        public static final a PUSH = new a("PUSH", 11, AFInAppEventType.OPENED_FROM_PUSH_NOTIFICATION);

        private static final /* synthetic */ a[] $values() {
            return new a[]{TUTORIAL, REGISTER, LOGIN, SEARCH, PDP, WISH_LIST, CART, PURCHASE_EC, PURCHASE_STORE, COUPON, SCAN, PUSH};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private a(String str, int i10, String str2) {
            this.type = str2;
        }

        @NotNull
        public static fs.a<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        @NotNull
        public final String getType() {
            return this.type;
        }
    }

    /* compiled from: AppsFlyerManager.kt */
    /* loaded from: classes2.dex */
    public static final class b implements AppsFlyerConversionListener {
        @Override // com.appsflyer.AppsFlyerConversionListener
        public final void onAppOpenAttribution(Map<String, String> map) {
            vt.a.f33658a.a("AppsFlyer onAppOpen_attribute: " + map, new Object[0]);
        }

        @Override // com.appsflyer.AppsFlyerConversionListener
        public final void onAttributionFailure(String str) {
            vt.a.f33658a.g(a0.a.k("AppsFlyer error onAttributionFailure :  ", str), new Object[0]);
        }

        @Override // com.appsflyer.AppsFlyerConversionListener
        public final void onConversionDataFail(String str) {
            vt.a.f33658a.g(a0.a.k("AppsFlyer error onAttributionFailure :  ", str), new Object[0]);
        }

        @Override // com.appsflyer.AppsFlyerConversionListener
        public final void onConversionDataSuccess(Map<String, Object> map) {
            vt.a.f33658a.a("AppsFlyer conversion_attribute", new Object[0]);
        }
    }

    public c(@NotNull Application context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f15942a = context;
    }

    public static void m(c cVar, a aVar, String str, String str2, String str3, String str4, Float f10, Integer num, String str5, String str6, String str7, int i10) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        if ((i10 & 64) != 0) {
            f10 = null;
        }
        if ((i10 & 128) != 0) {
            num = null;
        }
        if ((i10 & 256) != 0) {
            str5 = null;
        }
        if ((i10 & 512) != 0) {
            str6 = null;
        }
        if ((i10 & 1024) != 0) {
            str7 = null;
        }
        cVar.getClass();
        HashMap hashMap = new HashMap();
        if (str != null) {
            hashMap.put(AFInAppEventParameterName.CONTENT_TYPE, str);
        }
        if (str2 != null) {
            hashMap.put(AFInAppEventParameterName.CONTENT_ID, str2);
        }
        if (str3 != null) {
            hashMap.put(AFInAppEventParameterName.SEARCH_STRING, str3);
        }
        if (str4 != null) {
            hashMap.put(AFInAppEventParameterName.REVENUE, str4);
        }
        if (f10 != null) {
            hashMap.put(AFInAppEventParameterName.PRICE, Float.valueOf(f10.floatValue()));
        }
        if (num != null) {
            hashMap.put(AFInAppEventParameterName.QUANTITY, Integer.valueOf(num.intValue()));
        }
        if (str5 != null) {
            hashMap.put(AFInAppEventParameterName.CURRENCY, str5);
        }
        if (str6 != null) {
            hashMap.put("af_order_id", str6);
        }
        if (str7 != null) {
            hashMap.put("as_coupon_code", str7);
        }
        AppsFlyerLib.getInstance().logEvent(cVar.f15942a, aVar.getType(), hashMap);
    }

    @Override // hj.b
    public final void a(@NotNull String productId, @NotNull String productName) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productName, "productName");
        m(this, a.PDP, productName, productId, null, null, null, null, null, null, null, 2040);
    }

    @Override // hj.b
    public final void b(@NotNull String searchText, @NotNull ArrayList productNames) {
        Intrinsics.checkNotNullParameter(productNames, "productNames");
        Intrinsics.checkNotNullParameter(searchText, "searchText");
        m(this, a.SEARCH, z.z(productNames, ",", null, null, null, 62), null, searchText, null, null, null, null, null, null, 2036);
    }

    @Override // hj.b
    public final void c(@NotNull Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        AppsFlyerLib.getInstance().init("E5Kkf2rsEFmTLbP2iqC9yG", new b(), this.f15942a).start(application);
    }

    @Override // hj.b
    public final void d() {
        m(this, a.REGISTER, null, null, null, null, null, null, null, null, null, 2046);
    }

    @Override // hj.b
    public final void e() {
        m(this, a.SCAN, null, null, null, null, null, null, null, null, null, 2046);
    }

    @Override // hj.b
    public final void f(@NotNull String str, int i10, @NotNull String str2, @NotNull String str3, float f10) {
        x.l(str, "currency", str2, "productName", str3, "productId");
        m(this, a.CART, str2, str3, null, null, Float.valueOf(f10), Integer.valueOf(i10), str, null, null, 1592);
    }

    @Override // hj.b
    public final void g() {
        m(this, a.LOGIN, null, null, null, null, null, null, null, null, null, 2046);
    }

    @Override // hj.b
    public final void h(@NotNull List<String> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        m(this, a.COUPON, null, null, null, null, null, null, null, null, z.z(ids, ",", null, null, null, 62), 1022);
    }

    @Override // hj.b
    public final void i() {
        m(this, a.TUTORIAL, null, null, null, null, null, null, null, null, null, 2046);
    }

    @Override // hj.b
    public final void j() {
        m(this, a.PUSH, null, null, null, null, null, null, null, null, null, 2046);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0045  */
    @Override // hj.b
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(@NotNull a.C0211a event) {
        a.C0211a.d dVar;
        a.C0211a.c cVar;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        Float f10;
        Integer num;
        a.C0211a.b a10;
        String str7;
        String str8;
        String str9;
        a.C0211a.C0212a a11;
        a.C0211a.C0212a a12;
        a.C0211a.c[] b9;
        boolean z10;
        Intrinsics.checkNotNullParameter(event, "event");
        a.C0211a.b a13 = event.a();
        String str10 = null;
        if (a13 != null) {
            dVar = a13.b();
        } else {
            dVar = null;
        }
        if (dVar != null && (b9 = dVar.b()) != null) {
            Intrinsics.checkNotNullParameter(b9, "<this>");
            if (b9.length == 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                cVar = b9[0];
                a aVar = a.PURCHASE_EC;
                if (dVar == null && (a12 = dVar.a()) != null) {
                    str = a12.c();
                } else {
                    str = null;
                }
                if (str != null) {
                    str2 = "";
                } else {
                    str2 = str;
                }
                if (cVar == null) {
                    str3 = cVar.c();
                } else {
                    str3 = null;
                }
                if (str3 != null) {
                    str4 = "";
                } else {
                    str4 = str3;
                }
                if (cVar == null) {
                    str5 = cVar.b();
                } else {
                    str5 = null;
                }
                if (str5 != null) {
                    str6 = "";
                } else {
                    str6 = str5;
                }
                if (cVar == null) {
                    f10 = cVar.d();
                } else {
                    f10 = null;
                }
                if (cVar == null) {
                    num = cVar.e();
                } else {
                    num = null;
                }
                a10 = event.a();
                if (a10 == null) {
                    str7 = a10.a();
                } else {
                    str7 = null;
                }
                if (str7 != null) {
                    str8 = "";
                } else {
                    str8 = str7;
                }
                if (dVar != null && (a11 = dVar.a()) != null) {
                    str10 = a11.b();
                }
                if (str10 != null) {
                    str9 = "";
                } else {
                    str9 = str10;
                }
                m(this, aVar, str4, str6, null, str2, f10, num, str8, str9, null, 1064);
            }
        }
        cVar = null;
        a aVar2 = a.PURCHASE_EC;
        if (dVar == null) {
        }
        str = null;
        if (str != null) {
        }
        if (cVar == null) {
        }
        if (str3 != null) {
        }
        if (cVar == null) {
        }
        if (str5 != null) {
        }
        if (cVar == null) {
        }
        if (cVar == null) {
        }
        a10 = event.a();
        if (a10 == null) {
        }
        if (str7 != null) {
        }
        if (dVar != null) {
            str10 = a11.b();
        }
        if (str10 != null) {
        }
        m(this, aVar2, str4, str6, null, str2, f10, num, str8, str9, null, 1064);
    }

    @Override // hj.b
    public final void l(@NotNull String productName, @NotNull String productId) {
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(productId, "productId");
        m(this, a.WISH_LIST, productName, productId, null, null, null, null, null, null, null, 2040);
    }
}
