package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SalesPriceSummarySpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class SalesPriceSummarySpa {

    @b("base")
    private final Price base;

    @b("promo")
    private final Price promo;

    /* compiled from: SalesPriceSummarySpa.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class Price {

        @b("currency")
        private final Currency currency;

        @b("value")
        private final Double value;

        public Price(Currency currency, Double d5) {
            this.currency = currency;
            this.value = d5;
        }

        public static /* synthetic */ Price copy$default(Price price, Currency currency, Double d5, int i10, Object obj) {
            if ((i10 & 1) != 0) {
                currency = price.currency;
            }
            if ((i10 & 2) != 0) {
                d5 = price.value;
            }
            return price.copy(currency, d5);
        }

        public final Currency component1() {
            return this.currency;
        }

        public final Double component2() {
            return this.value;
        }

        @NotNull
        public final Price copy(Currency currency, Double d5) {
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
            if (Intrinsics.a(this.currency, price.currency) && Intrinsics.a(this.value, price.value)) {
                return true;
            }
            return false;
        }

        public final Currency getCurrency() {
            return this.currency;
        }

        public final Double getValue() {
            return this.value;
        }

        public int hashCode() {
            int hashCode;
            Currency currency = this.currency;
            int i10 = 0;
            if (currency == null) {
                hashCode = 0;
            } else {
                hashCode = currency.hashCode();
            }
            int i11 = hashCode * 31;
            Double d5 = this.value;
            if (d5 != null) {
                i10 = d5.hashCode();
            }
            return i11 + i10;
        }

        @NotNull
        public String toString() {
            return "Price(currency=" + this.currency + ", value=" + this.value + ')';
        }
    }

    public SalesPriceSummarySpa(Price price, Price price2) {
        this.base = price;
        this.promo = price2;
    }

    public static /* synthetic */ SalesPriceSummarySpa copy$default(SalesPriceSummarySpa salesPriceSummarySpa, Price price, Price price2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            price = salesPriceSummarySpa.base;
        }
        if ((i10 & 2) != 0) {
            price2 = salesPriceSummarySpa.promo;
        }
        return salesPriceSummarySpa.copy(price, price2);
    }

    public final Price component1() {
        return this.base;
    }

    public final Price component2() {
        return this.promo;
    }

    @NotNull
    public final SalesPriceSummarySpa copy(Price price, Price price2) {
        return new SalesPriceSummarySpa(price, price2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SalesPriceSummarySpa)) {
            return false;
        }
        SalesPriceSummarySpa salesPriceSummarySpa = (SalesPriceSummarySpa) obj;
        if (Intrinsics.a(this.base, salesPriceSummarySpa.base) && Intrinsics.a(this.promo, salesPriceSummarySpa.promo)) {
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
        Double value;
        Price price = this.promo;
        if (price == null || (value = price.getValue()) == null) {
            Price price2 = this.base;
            if (price2 != null) {
                return price2.getValue();
            }
            return null;
        }
        return value;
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
        return "SalesPriceSummarySpa(base=" + this.base + ", promo=" + this.promo + ')';
    }
}
