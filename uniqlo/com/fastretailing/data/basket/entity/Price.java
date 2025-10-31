package com.fastretailing.data.basket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderSummaryEntry.kt */
@Metadata
/* loaded from: classes.dex */
public final class Price {

    @b("currency")
    @NotNull
    private final Currency currency;

    @b("value")
    private final float value;

    public Price(@NotNull Currency currency, float f10) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.currency = currency;
        this.value = f10;
    }

    public static /* synthetic */ Price copy$default(Price price, Currency currency, float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            currency = price.currency;
        }
        if ((i10 & 2) != 0) {
            f10 = price.value;
        }
        return price.copy(currency, f10);
    }

    @NotNull
    public final Currency component1() {
        return this.currency;
    }

    public final float component2() {
        return this.value;
    }

    @NotNull
    public final Price copy(@NotNull Currency currency, float f10) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new Price(currency, f10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Price)) {
            return false;
        }
        Price price = (Price) obj;
        if (Intrinsics.a(this.currency, price.currency) && Float.compare(this.value, price.value) == 0) {
            return true;
        }
        return false;
    }

    @NotNull
    public final Currency getCurrency() {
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
        return "Price(currency=" + this.currency + ", value=" + this.value + ')';
    }
}
