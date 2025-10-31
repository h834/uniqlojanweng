package an;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: CustomUriParser.kt */
/* loaded from: classes2.dex */
public final class a1 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a1[] $VALUES;

    /* renamed from: id, reason: collision with root package name */
    private final int f1272id;
    public static final a1 HOME = new a1("HOME", 0, 1);
    public static final a1 FAVORITE_PRODUCTS = new a1("FAVORITE_PRODUCTS", 1, 2);
    public static final a1 MEMBER = new a1("MEMBER", 2, 6);
    public static final a1 COUPONS = new a1("COUPONS", 3, 7);
    public static final a1 COUPONS_STORE = new a1("COUPONS_STORE", 4, 8);
    public static final a1 COUPONS_EC = new a1("COUPONS_EC", 5, 9);
    public static final a1 COUPON_DETAIL = new a1("COUPON_DETAIL", 6, 10);
    public static final a1 MEMBER_ORDER_HISTORY = new a1("MEMBER_ORDER_HISTORY", 7, 11);
    public static final a1 MEMBER_ORDER_HISTORY_DETAIL = new a1("MEMBER_ORDER_HISTORY_DETAIL", 8, 110);
    public static final a1 PURCHASE_HISTORY = new a1("PURCHASE_HISTORY", 9, 12);
    public static final a1 SCAN = new a1("SCAN", 10, 13);
    public static final a1 SCAN_MANUAL = new a1("SCAN_MANUAL", 11, 14);
    public static final a1 PRODUCT_LIST_CATEGORY = new a1("PRODUCT_LIST_CATEGORY", 12, 16);
    public static final a1 PRODUCT_DETAIL = new a1("PRODUCT_DETAIL", 13, 17);
    public static final a1 STORES = new a1("STORES", 14, 18);
    public static final a1 STORE_DETAIL = new a1("STORE_DETAIL", 15, 19);
    public static final a1 PRODUCT_SEARCH = new a1("PRODUCT_SEARCH", 16, 20);
    public static final a1 CART = new a1("CART", 17, 21);
    public static final a1 MESSAGES = new a1("MESSAGES", 18, 22);
    public static final a1 APP_SETTINGS = new a1("APP_SETTINGS", 19, 23);
    public static final a1 ACCOUNT_SETTINGS = new a1("ACCOUNT_SETTINGS", 20, 24);
    public static final a1 ACCOUNT_LINK = new a1("ACCOUNT_LINK", 21, 25);
    public static final a1 ACCOUNT_UNLINK = new a1("ACCOUNT_UNLINK", 22, 26);
    public static final a1 ONBOARDING = new a1("ONBOARDING", 23, 27);
    public static final a1 PRODUCT_PICKUP = new a1("PRODUCT_PICKUP", 24, 28);
    public static final a1 WEB_HOME = new a1("WEB_HOME", 25, 29);
    public static final a1 CATALOG_L3_CATEGORY = new a1("CATALOG_L3_CATEGORY", 26, 30);
    public static final a1 CATALOG_L3_CLASS = new a1("CATALOG_L3_CLASS", 27, 31);
    public static final a1 CATALOG_L2 = new a1("CATALOG_L2", 28, 32);
    public static final a1 PAYMENT_STATUS = new a1("PAYMENT_STATUS", 29, 33);
    public static final a1 UQPAY_REGISTRATION = new a1("UQPAY_REGISTRATION", 30, 34);
    public static final a1 PRODUCT_MULTI_BY = new a1("PRODUCT_MULTI_BY", 31, 35);
    public static final a1 PRODUCT_PICKUP_FEATURE_KEY = new a1("PRODUCT_PICKUP_FEATURE_KEY", 32, 36);
    public static final a1 IN_APP_MESSAGE = new a1("IN_APP_MESSAGE", 33, 37);
    public static final a1 STORE_SELECTION = new a1("STORE_SELECTION", 34, 38);
    public static final a1 AFFILIATE = new a1("AFFILIATE", 35, 39);
    public static final a1 NOTIFICATION_SETTING = new a1("NOTIFICATION_SETTING", 36, 40);
    public static final a1 RANKING = new a1("RANKING", 37, 41);
    public static final a1 ITEM_RECOMMENDATION = new a1("ITEM_RECOMMENDATION", 38, 42);

    private static final /* synthetic */ a1[] $values() {
        return new a1[]{HOME, FAVORITE_PRODUCTS, MEMBER, COUPONS, COUPONS_STORE, COUPONS_EC, COUPON_DETAIL, MEMBER_ORDER_HISTORY, MEMBER_ORDER_HISTORY_DETAIL, PURCHASE_HISTORY, SCAN, SCAN_MANUAL, PRODUCT_LIST_CATEGORY, PRODUCT_DETAIL, STORES, STORE_DETAIL, PRODUCT_SEARCH, CART, MESSAGES, APP_SETTINGS, ACCOUNT_SETTINGS, ACCOUNT_LINK, ACCOUNT_UNLINK, ONBOARDING, PRODUCT_PICKUP, WEB_HOME, CATALOG_L3_CATEGORY, CATALOG_L3_CLASS, CATALOG_L2, PAYMENT_STATUS, UQPAY_REGISTRATION, PRODUCT_MULTI_BY, PRODUCT_PICKUP_FEATURE_KEY, IN_APP_MESSAGE, STORE_SELECTION, AFFILIATE, NOTIFICATION_SETTING, RANKING, ITEM_RECOMMENDATION};
    }

    static {
        a1[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private a1(String str, int i10, int i11) {
        this.f1272id = i11;
    }

    @NotNull
    public static fs.a<a1> getEntries() {
        return $ENTRIES;
    }

    public static a1 valueOf(String str) {
        return (a1) Enum.valueOf(a1.class, str);
    }

    public static a1[] values() {
        return (a1[]) $VALUES.clone();
    }

    public final int getId() {
        return this.f1272id;
    }
}
