package wl;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductSkuFlagCode.kt */
/* loaded from: classes2.dex */
public final class a0 {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ a0[] $VALUES;

    @NotNull
    private final String value;
    public static final a0 EXTRA_LARGE_STORE_ONLY = new a0("EXTRA_LARGE_STORE_ONLY", 0, "extraLargeStoreOnly");
    public static final a0 LARGE_STORE_ONLY = new a0("LARGE_STORE_ONLY", 1, "largeStoreOnly");
    public static final a0 LIMITED_STORE = new a0("LIMITED_STORE", 2, "limitedStore");
    public static final a0 NEW_PRICE = new a0("NEW_PRICE", 3, "newPrice");
    public static final a0 PRE_SALES = new a0("PRE_SALES", 4, "preSales");
    public static final a0 SALES_START = new a0("SALES_START", 5, "salesStart");
    public static final a0 NEW_SKU = new a0("NEW_SKU", 6, "newSKU");
    public static final a0 ONLINE_ONLY = new a0("ONLINE_ONLY", 7, "onlineOnly");
    public static final a0 ONLINE_LIMITED = new a0("ONLINE_LIMITED", 8, "onlineLimited");
    public static final a0 LIMITED_OFFER = new a0("LIMITED_OFFER", 9, "limitedOffer");
    public static final a0 MULTI_BUY = new a0("MULTI_BUY", 10, "multibuy");
    public static final a0 DISCOUNT = new a0("DISCOUNT", 11, "discount");
    public static final a0 COMING_SOON = new a0("COMING_SOON", 12, "comingSoon");
    public static final a0 MEMBER_ONLY = new a0("MEMBER_ONLY", 13, "membersOnly");
    public static final a0 DAILY_LIMITED = new a0("DAILY_LIMITED", 14, "dailyLimited");
    public static final a0 SPECIAL_PRICE = new a0("SPECIAL_PRICE", 15, "specialPrice");
    public static final a0 APP_MEMBER_LIMITED = new a0("APP_MEMBER_LIMITED", 16, "appmemberLimited");

    private static final /* synthetic */ a0[] $values() {
        return new a0[]{EXTRA_LARGE_STORE_ONLY, LARGE_STORE_ONLY, LIMITED_STORE, NEW_PRICE, PRE_SALES, SALES_START, NEW_SKU, ONLINE_ONLY, ONLINE_LIMITED, LIMITED_OFFER, MULTI_BUY, DISCOUNT, COMING_SOON, MEMBER_ONLY, DAILY_LIMITED, SPECIAL_PRICE, APP_MEMBER_LIMITED};
    }

    static {
        a0[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private a0(String str, int i10, String str2) {
        this.value = str2;
    }

    @NotNull
    public static fs.a<a0> getEntries() {
        return $ENTRIES;
    }

    public static a0 valueOf(String str) {
        return (a0) Enum.valueOf(a0.class, str);
    }

    public static a0[] values() {
        return (a0[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
