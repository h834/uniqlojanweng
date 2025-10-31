package com.fastretailing.data.storebasket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: L2StoreBasketOrderSummaryEntryEntity.kt */
@Metadata
/* loaded from: classes.dex */
public final class L2StoreBasketOrderSummaryEntryEntity {

    @b("label")
    @NotNull
    private final String label;

    @b("price")
    @NotNull
    private final PriceEntity price;

    public L2StoreBasketOrderSummaryEntryEntity(@NotNull PriceEntity price, @NotNull String label) {
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(label, "label");
        this.price = price;
        this.label = label;
    }

    public static /* synthetic */ L2StoreBasketOrderSummaryEntryEntity copy$default(L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity, PriceEntity priceEntity, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            priceEntity = l2StoreBasketOrderSummaryEntryEntity.price;
        }
        if ((i10 & 2) != 0) {
            str = l2StoreBasketOrderSummaryEntryEntity.label;
        }
        return l2StoreBasketOrderSummaryEntryEntity.copy(priceEntity, str);
    }

    @NotNull
    public final PriceEntity component1() {
        return this.price;
    }

    @NotNull
    public final String component2() {
        return this.label;
    }

    @NotNull
    public final L2StoreBasketOrderSummaryEntryEntity copy(@NotNull PriceEntity price, @NotNull String label) {
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(label, "label");
        return new L2StoreBasketOrderSummaryEntryEntity(price, label);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L2StoreBasketOrderSummaryEntryEntity)) {
            return false;
        }
        L2StoreBasketOrderSummaryEntryEntity l2StoreBasketOrderSummaryEntryEntity = (L2StoreBasketOrderSummaryEntryEntity) obj;
        if (Intrinsics.a(this.price, l2StoreBasketOrderSummaryEntryEntity.price) && Intrinsics.a(this.label, l2StoreBasketOrderSummaryEntryEntity.label)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final PriceEntity getPrice() {
        return this.price;
    }

    public int hashCode() {
        return this.label.hashCode() + (this.price.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("L2StoreBasketOrderSummaryEntryEntity(price=");
        sb2.append(this.price);
        sb2.append(", label=");
        return androidx.activity.b.h(sb2, this.label, ')');
    }
}
