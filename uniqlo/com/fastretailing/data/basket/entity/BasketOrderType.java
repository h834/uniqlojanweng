package com.fastretailing.data.basket.entity;

import fs.a;
import fs.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: BasketOrderType.kt */
@Metadata
/* loaded from: classes.dex */
public final class BasketOrderType {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ BasketOrderType[] $VALUES;
    public static final BasketOrderType ALTERATION = new BasketOrderType("ALTERATION", 0);
    public static final BasketOrderType SUBTOTAL = new BasketOrderType("SUBTOTAL", 1);
    public static final BasketOrderType ITEMS_SUBTOTAL = new BasketOrderType("ITEMS_SUBTOTAL", 2);
    public static final BasketOrderType SHIPPING = new BasketOrderType("SHIPPING", 3);
    public static final BasketOrderType COUPON = new BasketOrderType("COUPON", 4);
    public static final BasketOrderType GIFT = new BasketOrderType("GIFT", 5);
    public static final BasketOrderType HANDLING = new BasketOrderType("HANDLING", 6);
    public static final BasketOrderType TAX = new BasketOrderType("TAX", 7);
    public static final BasketOrderType ADJUSTMENT = new BasketOrderType("ADJUSTMENT", 8);
    public static final BasketOrderType TOTAL = new BasketOrderType("TOTAL", 9);

    private static final /* synthetic */ BasketOrderType[] $values() {
        return new BasketOrderType[]{ALTERATION, SUBTOTAL, ITEMS_SUBTOTAL, SHIPPING, COUPON, GIFT, HANDLING, TAX, ADJUSTMENT, TOTAL};
    }

    static {
        BasketOrderType[] $values = $values();
        $VALUES = $values;
        $ENTRIES = b.a($values);
    }

    private BasketOrderType(String str, int i10) {
    }

    @NotNull
    public static a<BasketOrderType> getEntries() {
        return $ENTRIES;
    }

    public static BasketOrderType valueOf(String str) {
        return (BasketOrderType) Enum.valueOf(BasketOrderType.class, str);
    }

    public static BasketOrderType[] values() {
        return (BasketOrderType[]) $VALUES.clone();
    }
}
