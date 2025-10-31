package com.fastretailing.data.product.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductPrice.kt */
@Metadata
/* loaded from: classes.dex */
public final class Base {

    @NotNull
    private final Currency currency;
    private final long value;

    public Base(@NotNull Currency currency, long j10) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.currency = currency;
        this.value = j10;
    }

    public static /* synthetic */ Base copy$default(Base base, Currency currency, long j10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            currency = base.currency;
        }
        if ((i10 & 2) != 0) {
            j10 = base.value;
        }
        return base.copy(currency, j10);
    }

    @NotNull
    public final Currency component1() {
        return this.currency;
    }

    public final long component2() {
        return this.value;
    }

    @NotNull
    public final Base copy(@NotNull Currency currency, long j10) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new Base(currency, j10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Base)) {
            return false;
        }
        Base base = (Base) obj;
        if (Intrinsics.a(this.currency, base.currency) && this.value == base.value) {
            return true;
        }
        return false;
    }

    @NotNull
    public final Currency getCurrency() {
        return this.currency;
    }

    public final long getValue() {
        return this.value;
    }

    public int hashCode() {
        return Long.hashCode(this.value) + (this.currency.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "Base(currency=" + this.currency + ", value=" + this.value + ')';
    }
}
