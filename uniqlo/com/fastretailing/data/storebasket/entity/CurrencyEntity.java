package com.fastretailing.data.storebasket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: L2StoreBasketOrderSummaryEntryEntity.kt */
@Metadata
/* loaded from: classes.dex */
public final class CurrencyEntity {

    @b("code")
    @NotNull
    private final String code;

    @b("symbol")
    @NotNull
    private final String symbol;

    public CurrencyEntity(@NotNull String code, @NotNull String symbol) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        this.code = code;
        this.symbol = symbol;
    }

    public static /* synthetic */ CurrencyEntity copy$default(CurrencyEntity currencyEntity, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = currencyEntity.code;
        }
        if ((i10 & 2) != 0) {
            str2 = currencyEntity.symbol;
        }
        return currencyEntity.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.code;
    }

    @NotNull
    public final String component2() {
        return this.symbol;
    }

    @NotNull
    public final CurrencyEntity copy(@NotNull String code, @NotNull String symbol) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        return new CurrencyEntity(code, symbol);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CurrencyEntity)) {
            return false;
        }
        CurrencyEntity currencyEntity = (CurrencyEntity) obj;
        if (Intrinsics.a(this.code, currencyEntity.code) && Intrinsics.a(this.symbol, currencyEntity.symbol)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getCode() {
        return this.code;
    }

    @NotNull
    public final String getSymbol() {
        return this.symbol;
    }

    public int hashCode() {
        return this.symbol.hashCode() + (this.code.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CurrencyEntity(code=");
        sb2.append(this.code);
        sb2.append(", symbol=");
        return androidx.activity.b.h(sb2, this.symbol, ')');
    }
}
