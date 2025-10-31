package an;

import android.content.UriMatcher;
import android.net.Uri;
import cn.b;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CustomUriParser.kt */
/* loaded from: classes2.dex */
public final class m {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final UriMatcher f1580b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final UriMatcher f1581c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public static final UriMatcher f1582d;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final e2 f1583a;

    /* compiled from: CustomUriParser.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        public static final void a(a aVar, UriMatcher uriMatcher, String str, int i10) {
            if (Intrinsics.a("uq", r1.UQ.getCode())) {
                b.c cVar = b.c.f7565a;
                if (!Intrinsics.a(cVar, cVar)) {
                    uriMatcher.addURI("prodtest.uniqlo.com", str, i10);
                    vt.a.f33658a.a("***Environment: environment is not production", new Object[0]);
                }
                uriMatcher.addURI("www.uniqlo.com", str, i10);
                return;
            }
            if (Intrinsics.a("uq", r1.PL.getCode())) {
                b.c cVar2 = b.c.f7565a;
                if (!Intrinsics.a(cVar2, cVar2)) {
                    uriMatcher.addURI("prodtest.plst.com", str, i10);
                }
                uriMatcher.addURI("www.plst.com", str, i10);
            }
        }

        public static int b(@NotNull Uri uri) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(uri, "<this>");
            if (Intrinsics.a(uri.getScheme(), "https")) {
                return m.f1580b.match(uri);
            }
            if (lj.k.c(uri)) {
                return n.b(m.f1581c, uri);
            }
            return -1;
        }
    }

    static {
        a aVar = new a();
        UriMatcher uriMatcher = new UriMatcher(-1);
        a1 a1Var = a1.HOME;
        a.a(aVar, uriMatcher, "/*/*/app/home/", a1Var.getId());
        a1 a1Var2 = a1.FAVORITE_PRODUCTS;
        a.a(aVar, uriMatcher, "/*/*/wishlist/products/", a1Var2.getId());
        a.a(aVar, uriMatcher, "/*/*/wishlist/", a1Var2.getId());
        a1 a1Var3 = a1.MEMBER;
        a.a(aVar, uriMatcher, "/*/*/member/", a1Var3.getId());
        a1 a1Var4 = a1.COUPONS;
        a.a(aVar, uriMatcher, "/*/*/member/coupons/", a1Var4.getId());
        a.a(aVar, uriMatcher, "/*/*/member/coupon/wallet-store/", a1.COUPONS_STORE.getId());
        a.a(aVar, uriMatcher, "/*/*/member/coupon/wallet-online-store/", a1.COUPONS_EC.getId());
        a.a(aVar, uriMatcher, "/*/*/member/coupons/*", a1.COUPON_DETAIL.getId());
        a1 a1Var5 = a1.MEMBER_ORDER_HISTORY;
        a.a(aVar, uriMatcher, "/*/*/member/orders/", a1Var5.getId());
        a.a(aVar, uriMatcher, "/*/*/member/orders/online-store/*", a1.MEMBER_ORDER_HISTORY_DETAIL.getId());
        a.a(aVar, uriMatcher, "/*/*/member/purchase/history/", a1.PURCHASE_HISTORY.getId());
        a1 a1Var6 = a1.SCAN;
        a.a(aVar, uriMatcher, "/*/*/app/scan/", a1Var6.getId());
        a1 a1Var7 = a1.SCAN_MANUAL;
        a.a(aVar, uriMatcher, "/*/*/app/scan/manual/", a1Var7.getId());
        a1 a1Var8 = a1.PRODUCT_SEARCH;
        a.a(aVar, uriMatcher, "/*/*/products/", a1Var8.getId());
        a1 a1Var9 = a1.PRODUCT_DETAIL;
        a.a(aVar, uriMatcher, "/*/*/products/*", a1Var9.getId());
        a1 a1Var10 = a1.STORES;
        a.a(aVar, uriMatcher, "/*/*/stores/", a1Var10.getId());
        a1 a1Var11 = a1.STORE_DETAIL;
        a.a(aVar, uriMatcher, "/*/*/stores/*", a1Var11.getId());
        a.a(aVar, uriMatcher, "/*/*/search/", a1Var8.getId());
        a.a(aVar, uriMatcher, "/*/*/cart/", a1.CART.getId());
        a1 a1Var12 = a1.MESSAGES;
        a.a(aVar, uriMatcher, "/*/*/app/message/", a1Var12.getId());
        a1 a1Var13 = a1.APP_SETTINGS;
        a.a(aVar, uriMatcher, "/*/*/app/settings/", a1Var13.getId());
        a.a(aVar, uriMatcher, "/*/*/app/account/settings/", a1.ACCOUNT_SETTINGS.getId());
        a.a(aVar, uriMatcher, "/*/*/app/account/link/", a1.ACCOUNT_LINK.getId());
        a1 a1Var14 = a1.ACCOUNT_UNLINK;
        a.a(aVar, uriMatcher, "/*/*/app/account/unlink/", a1Var14.getId());
        a.a(aVar, uriMatcher, "/*/*/app/onboarding/*", a1.ONBOARDING.getId());
        a1 a1Var15 = a1.PRODUCT_MULTI_BY;
        a.a(aVar, uriMatcher, "/*/*/feature/multi-buy/*", a1Var15.getId());
        a.a(aVar, uriMatcher, "/*/*/feature/multi-buy", a1Var15.getId());
        a.a(aVar, uriMatcher, "/*/*/feature/store-selection/", a1.STORE_SELECTION.getId());
        a.a(aVar, uriMatcher, "/*/*/feature/*/*", a1.PRODUCT_PICKUP.getId());
        a.a(aVar, uriMatcher, "/*/*/feature/*", a1.PRODUCT_PICKUP_FEATURE_KEY.getId());
        a.a(aVar, uriMatcher, "/*/*", a1.WEB_HOME.getId());
        a.a(aVar, uriMatcher, "/*/*/products/*/#", a1Var9.getId());
        a1 a1Var16 = a1.CATALOG_L3_CATEGORY;
        a.a(aVar, uriMatcher, "/*/*/men/*/*", a1Var16.getId());
        a.a(aVar, uriMatcher, "/*/*/women/*/*", a1Var16.getId());
        a.a(aVar, uriMatcher, "/*/*/kids/*/*", a1Var16.getId());
        a.a(aVar, uriMatcher, "/*/*/baby/*/*", a1Var16.getId());
        a1 a1Var17 = a1.CATALOG_L3_CLASS;
        a.a(aVar, uriMatcher, "/*/*/men/*", a1Var17.getId());
        a.a(aVar, uriMatcher, "/*/*/women/*", a1Var17.getId());
        a.a(aVar, uriMatcher, "/*/*/kids/*", a1Var17.getId());
        a.a(aVar, uriMatcher, "/*/*/baby/*", a1Var17.getId());
        a1 a1Var18 = a1.CATALOG_L2;
        a.a(aVar, uriMatcher, "/*/*/men", a1Var18.getId());
        a.a(aVar, uriMatcher, "/*/*/women", a1Var18.getId());
        a.a(aVar, uriMatcher, "/*/*/kids", a1Var18.getId());
        a.a(aVar, uriMatcher, "/*/*/baby", a1Var18.getId());
        a1 a1Var19 = a1.PAYMENT_STATUS;
        a.a(aVar, uriMatcher, "/*/*/checkout/complete/app/paymentstatus", a1Var19.getId());
        a.a(aVar, uriMatcher, "/*/*/app/uqpay/onboarding", a1.UQPAY_REGISTRATION.getId());
        a1 a1Var20 = a1.AFFILIATE;
        a.a(aVar, uriMatcher, "/*/api/affiliates", a1Var20.getId());
        a.a(aVar, uriMatcher, "/*/*/*/ranking/*", a1.RANKING.getId());
        a.a(aVar, uriMatcher, "/*/*/*/recommendation/*", a1.ITEM_RECOMMENDATION.getId());
        f1580b = uriMatcher;
        UriMatcher uriMatcher2 = new UriMatcher(-1);
        uriMatcher2.addURI("home", null, a1Var.getId());
        uriMatcher2.addURI("favorite_item", null, a1Var2.getId());
        uriMatcher2.addURI("coupons", null, a1Var4.getId());
        uriMatcher2.addURI("orderhistory", null, a1Var5.getId());
        uriMatcher2.addURI("barcode_scan", null, a1Var6.getId());
        uriMatcher2.addURI("barcode_manual", null, a1Var7.getId());
        uriMatcher2.addURI("storelocator", null, a1Var10.getId());
        uriMatcher2.addURI("store_detail", null, a1Var11.getId());
        uriMatcher2.addURI("itemsearch", null, a1Var8.getId());
        uriMatcher2.addURI("message", null, a1Var12.getId());
        uriMatcher2.addURI("settings", null, a1Var13.getId());
        uriMatcher2.addURI("unlinkage", null, a1Var14.getId());
        uriMatcher2.addURI("membership", null, a1Var3.getId());
        uriMatcher2.addURI("push-notification-setting", null, a1.NOTIFICATION_SETTING.getId());
        uriMatcher2.addURI("payment_status", null, a1Var19.getId());
        f1581c = uriMatcher2;
        UriMatcher uriMatcher3 = new UriMatcher(-1);
        uriMatcher3.addURI("www.uniqlo.com", "/*/api/affiliates", a1Var20.getId());
        b.c cVar = b.c.f7565a;
        if (!Intrinsics.a(cVar, cVar)) {
            uriMatcher3.addURI("prodtest.uniqlo.com", "/*/api/affiliates", a1Var20.getId());
        }
        f1582d = uriMatcher3;
    }

    public m(@NotNull k listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f1583a = listener;
    }

    public final boolean a(@NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(uri, "<this>");
        boolean a10 = Intrinsics.a(uri.getScheme(), "https");
        e2 e2Var = this.f1583a;
        if (a10) {
            return e2Var.a(f1580b.match(uri), uri);
        }
        if (lj.k.c(uri)) {
            return e2Var.a(n.b(f1581c, uri), uri);
        }
        vt.a.f33658a.g(androidx.activity.b.d("URI does not have valid scheme: ", uri), new Object[0]);
        return true;
    }
}
