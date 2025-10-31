package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class PriceCurrency {

    @b("code")
    private final String code;

    @b("symbol")
    private final String symbol;

    public PriceCurrency(String str, String str2) {
        this.code = str;
        this.symbol = str2;
    }

    public static /* synthetic */ PriceCurrency copy$default(PriceCurrency priceCurrency, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = priceCurrency.code;
        }
        if ((i10 & 2) != 0) {
            str2 = priceCurrency.symbol;
        }
        return priceCurrency.copy(str, str2);
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.symbol;
    }

    @NotNull
    public final PriceCurrency copy(String str, String str2) {
        return new PriceCurrency(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PriceCurrency)) {
            return false;
        }
        PriceCurrency priceCurrency = (PriceCurrency) obj;
        if (Intrinsics.a(this.code, priceCurrency.code) && Intrinsics.a(this.symbol, priceCurrency.symbol)) {
            return true;
        }
        return false;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getSymbol() {
        return this.symbol;
    }

    public int hashCode() {
        int hashCode;
        String str = this.code;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.symbol;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("PriceCurrency(code=");
        sb2.append(this.code);
        sb2.append(", symbol=");
        return androidx.activity.b.h(sb2, this.symbol, ')');
    }
}
