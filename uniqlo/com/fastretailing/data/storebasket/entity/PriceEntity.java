package com.fastretailing.data.storebasket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: L2StoreBasketOrderSummaryEntryEntity.kt */
@Metadata
/* loaded from: classes.dex */
public final class PriceEntity {

    @b("currency")
    @NotNull
    private final CurrencyEntity currency;

    @b("value")
    private final float value;

    public PriceEntity(@NotNull CurrencyEntity currency, float f10) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.currency = currency;
        this.value = f10;
    }

    public static /* synthetic */ PriceEntity copy$default(PriceEntity priceEntity, CurrencyEntity currencyEntity, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            currencyEntity = priceEntity.currency;
        }
        if ((i10 & 2) != 0) {
            f10 = priceEntity.value;
        }
        return priceEntity.copy(currencyEntity, f10);
    }

    @NotNull
    public final CurrencyEntity component1() {
        return this.currency;
    }

    public final float component2() {
        return this.value;
    }

    @NotNull
    public final PriceEntity copy(@NotNull CurrencyEntity currency, float f10) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new PriceEntity(currency, f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PriceEntity)) {
            return false;
        }
        PriceEntity priceEntity = (PriceEntity) obj;
        if (Intrinsics.a(this.currency, priceEntity.currency) && Float.compare(this.value, priceEntity.value) == 0) {
            return true;
        }
        return false;
    }

    @NotNull
    public final CurrencyEntity getCurrency() {
        return this.currency;
    }

    public final float getValue() {
        return this.value;
    }

    public int hashCode() {
        return Float.hashCode(this.value) + (this.currency.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "PriceEntity(currency=" + this.currency + ", value=" + this.value + ')';
    }
}
