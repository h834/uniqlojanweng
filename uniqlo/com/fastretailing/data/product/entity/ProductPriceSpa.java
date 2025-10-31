package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductPriceSpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductPriceSpa {

    @b("base")
    private final Price base;

    @b("promo")
    private final Price promo;

    /* compiled from: ProductPriceSpa.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Currency {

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

    /* compiled from: ProductPriceSpa.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Price {

        @b("currency")
        @NotNull
        private final Currency currency;

        @b("value")
        private final double value;

        public Price(@NotNull Currency currency, double d5) {
            Intrinsics.checkNotNullParameter(currency, "currency");
            this.currency = currency;
            this.value = d5;
        }

        public static /* synthetic */ Price copy$default(Price price, Currency currency, double d5, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                currency = price.currency;
            }
            if ((i10 & 2) != 0) {
                d5 = price.value;
            }
            return price.copy(currency, d5);
        }

        @NotNull
        public final Currency component1() {
            return this.currency;
        }

        public final double component2() {
            return this.value;
        }

        @NotNull
        public final Price copy(@NotNull Currency currency, double d5) {
            Intrinsics.checkNotNullParameter(currency, "currency");
            return new Price(currency, d5);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Price)) {
                return false;
            }
            Price price = (Price) obj;
            if (Intrinsics.a(this.currency, price.currency) && Double.compare(this.value, price.value) == 0) {
                return true;
            }
            return false;
        }

        @NotNull
        public final Currency getCurrency() {
            return this.currency;
        }

        public final double getValue() {
            return this.value;
        }

        public int hashCode() {
            return Double.hashCode(this.value) + (this.currency.hashCode() * 31);
        }

        @NotNull
        public String toString() {
            return "Price(currency=" + this.currency + ", value=" + this.value + ')';
        }
    }

    public ProductPriceSpa(Price price, Price price2) {
        this.base = price;
        this.promo = price2;
    }

    public static /* synthetic */ ProductPriceSpa copy$default(ProductPriceSpa productPriceSpa, Price price, Price price2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            price = productPriceSpa.base;
        }
        if ((i10 & 2) != 0) {
            price2 = productPriceSpa.promo;
        }
        return productPriceSpa.copy(price, price2);
    }

    public final Price component1() {
        return this.base;
    }

    public final Price component2() {
        return this.promo;
    }

    @NotNull
    public final ProductPriceSpa copy(Price price, Price price2) {
        return new ProductPriceSpa(price, price2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductPriceSpa)) {
            return false;
        }
        ProductPriceSpa productPriceSpa = (ProductPriceSpa) obj;
        if (Intrinsics.a(this.base, productPriceSpa.base) && Intrinsics.a(this.promo, productPriceSpa.promo)) {
            return true;
        }
        return false;
    }

    public final Price getBase() {
        return this.base;
    }

    public final Currency getCurrency() {
        Currency currency;
        Price price = this.promo;
        if (price == null || (currency = price.getCurrency()) == null) {
            Price price2 = this.base;
            if (price2 != null) {
                return price2.getCurrency();
            }
            return null;
        }
        return currency;
    }

    public final Double getPrice() {
        Price price = this.promo;
        if (price != null || (price = this.base) != null) {
            return Double.valueOf(price.getValue());
        }
        return null;
    }

    public final Price getPromo() {
        return this.promo;
    }

    public int hashCode() {
        int hashCode;
        Price price = this.base;
        int i10 = 0;
        if (price == null) {
            hashCode = 0;
        } else {
            hashCode = price.hashCode();
        }
        int i11 = hashCode * 31;
        Price price2 = this.promo;
        if (price2 != null) {
            i10 = price2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "ProductPriceSpa(base=" + this.base + ", promo=" + this.promo + ')';
    }
}
