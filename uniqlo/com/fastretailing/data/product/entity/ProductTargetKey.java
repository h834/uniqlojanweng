package com.fastretailing.data.product.entity;

import fs.a;
import fs.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProductTargetKey.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductTargetKey {
    private static final /* synthetic */ a $ENTRIES;
    private static final /* synthetic */ ProductTargetKey[] $VALUES;

    @NotNull
    private final String value;
    public static final ProductTargetKey NEW_ARRIVALS = new ProductTargetKey("NEW_ARRIVALS", 0, "newArrivals");
    public static final ProductTargetKey DISCOUNT = new ProductTargetKey("DISCOUNT", 1, "discount");
    public static final ProductTargetKey STORE_LIMITED = new ProductTargetKey("STORE_LIMITED", 2, "storeLimited");
    public static final ProductTargetKey LIMITED_OFFER = new ProductTargetKey("LIMITED_OFFER", 3, "limitedOffer");
    public static final ProductTargetKey COMING_SOON = new ProductTargetKey("COMING_SOON", 4, "comingSoon");

    private static final /* synthetic */ ProductTargetKey[] $values() {
        return new ProductTargetKey[]{NEW_ARRIVALS, DISCOUNT, STORE_LIMITED, LIMITED_OFFER, COMING_SOON};
    }

    static {
        ProductTargetKey[] $values = $values();
        $VALUES = $values;
        $ENTRIES = b.a($values);
    }

    private ProductTargetKey(String str, int i10, String str2) {
        this.value = str2;
    }

    @NotNull
    public static a<ProductTargetKey> getEntries() {
        return $ENTRIES;
    }

    public static ProductTargetKey valueOf(String str) {
        return (ProductTargetKey) Enum.valueOf(ProductTargetKey.class, str);
    }

    public static ProductTargetKey[] values() {
        return (ProductTargetKey[]) $VALUES.clone();
    }

    @NotNull
    public final String getValue() {
        return this.value;
    }
}
