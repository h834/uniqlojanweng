package com.fastretailing.data.product.entity.local;

import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductCache.kt */
/* loaded from: classes.dex */
public final class b {
    private static final /* synthetic */ fs.a $ENTRIES;
    private static final /* synthetic */ b[] $VALUES;

    @NotNull
    private final String code;
    public static final b GenderName = new b("GenderName", 0, "genderName");
    public static final b SalesStart = new b("SalesStart", 1, "salesStart");
    public static final b NewSku = new b("NewSku", 2, "newSKU");
    public static final b ExtraLargeStoreOnly = new b("ExtraLargeStoreOnly", 3, "extraLargeStoreOnly");
    public static final b LargeStoreOnly = new b("LargeStoreOnly", 4, "largeStoreOnly");
    public static final b LimitedStore = new b("LimitedStore", 5, "limitedStore");
    public static final b OnlineOnly = new b("OnlineOnly", 6, "onlineOnly");
    public static final b PreSales = new b("PreSales", 7, "preSales");
    public static final b ComingSoon = new b("ComingSoon", 8, "comingSoon");
    public static final b MemberOnly = new b("MemberOnly", 9, "memberOnly");
    public static final b DailyLimited = new b("DailyLimited", 10, "dailyLimited");
    public static final b OnlineLimited = new b("OnlineLimited", 11, "onlineLimited");
    public static final b LimitedOffer = new b("LimitedOffer", 12, "limitedOffer");
    public static final b Discount = new b("Discount", 13, "discount");
    public static final b MultiBuy = new b("MultiBuy", 14, "multibuy");
    public static final b SpecialPrice = new b("SpecialPrice", 15, "specialPrice");
    public static final b NewPrice = new b("NewPrice", 16, "newPrice");
    public static final b AppmemberLimited = new b("AppmemberLimited", 17, "appmemberLimited");

    private static final /* synthetic */ b[] $values() {
        return new b[]{GenderName, SalesStart, NewSku, ExtraLargeStoreOnly, LargeStoreOnly, LimitedStore, OnlineOnly, PreSales, ComingSoon, MemberOnly, DailyLimited, OnlineLimited, LimitedOffer, Discount, MultiBuy, SpecialPrice, NewPrice, AppmemberLimited};
    }

    static {
        b[] $values = $values();
        $VALUES = $values;
        $ENTRIES = fs.b.a($values);
    }

    private b(String str, int i10, String str2) {
        this.code = str2;
    }

    @NotNull
    public static fs.a<b> getEntries() {
        return $ENTRIES;
    }

    public static b valueOf(String str) {
        return (b) Enum.valueOf(b.class, str);
    }

    public static b[] values() {
        return (b[]) $VALUES.clone();
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }
}
