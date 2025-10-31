package com.fastretailing.data.basket.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderSummaryEntry.kt */
@Metadata
/* loaded from: classes.dex */
public final class Currency {

    @b("code")
    @NotNull
    private final String code;

    @b("symbol")
    @NotNull
    private final String symbol;

    public Currency(@NotNull String code, @NotNull String symbol) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        this.code = code;
        this.symbol = symbol;
    }

    public static /* synthetic */ Currency copy$default(Currency currency, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = currency.code;
        }
        if ((i10 & 2) != 0) {
            str2 = currency.symbol;
        }
        return currency.copy(str, str2);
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
    public final Currency copy(@NotNull String code, @NotNull String symbol) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        return new Currency(code, symbol);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Currency)) {
            return false;
        }
        Currency currency = (Currency) obj;
        if (Intrinsics.a(this.code, currency.code) && Intrinsics.a(this.symbol, currency.symbol)) {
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
        StringBuilder sb2 = new StringBuilder("Currency(code=");
        sb2.append(this.code);
        sb2.append(", symbol=");
        return androidx.activity.b.h(sb2, this.symbol, ')');
    }
}
