package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductMultibuyPriceCondition.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductMultibuyPriceCondition {

    @b("currency")
    private final String currency;

    @b("price")
    private final double price;

    @b("requiredPrice")
    private final double requiredPrice;

    @b("requiredQuantity")
    private final int requiredQuantity;

    public ProductMultibuyPriceCondition(int i10, double d5, double d10, String str) {
        this.requiredQuantity = i10;
        this.requiredPrice = d5;
        this.price = d10;
        this.currency = str;
    }

    public static /* synthetic */ ProductMultibuyPriceCondition copy$default(ProductMultibuyPriceCondition productMultibuyPriceCondition, int i10, double d5, double d10, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = productMultibuyPriceCondition.requiredQuantity;
        }
        if ((i11 & 2) != 0) {
            d5 = productMultibuyPriceCondition.requiredPrice;
        }
        double d11 = d5;
        if ((i11 & 4) != 0) {
            d10 = productMultibuyPriceCondition.price;
        }
        double d12 = d10;
        if ((i11 & 8) != 0) {
            str = productMultibuyPriceCondition.currency;
        }
        return productMultibuyPriceCondition.copy(i10, d11, d12, str);
    }

    public final int component1() {
        return this.requiredQuantity;
    }

    public final double component2() {
        return this.requiredPrice;
    }

    public final double component3() {
        return this.price;
    }

    public final String component4() {
        return this.currency;
    }

    @NotNull
    public final ProductMultibuyPriceCondition copy(int i10, double d5, double d10, String str) {
        return new ProductMultibuyPriceCondition(i10, d5, d10, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductMultibuyPriceCondition)) {
            return false;
        }
        ProductMultibuyPriceCondition productMultibuyPriceCondition = (ProductMultibuyPriceCondition) obj;
        if (this.requiredQuantity == productMultibuyPriceCondition.requiredQuantity && Double.compare(this.requiredPrice, productMultibuyPriceCondition.requiredPrice) == 0 && Double.compare(this.price, productMultibuyPriceCondition.price) == 0 && Intrinsics.a(this.currency, productMultibuyPriceCondition.currency)) {
            return true;
        }
        return false;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final double getPrice() {
        return this.price;
    }

    public final double getRequiredPrice() {
        return this.requiredPrice;
    }

    public final int getRequiredQuantity() {
        return this.requiredQuantity;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (Double.hashCode(this.price) + ((Double.hashCode(this.requiredPrice) + (Integer.hashCode(this.requiredQuantity) * 31)) * 31)) * 31;
        String str = this.currency;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductMultibuyPriceCondition(requiredQuantity=");
        sb2.append(this.requiredQuantity);
        sb2.append(", requiredPrice=");
        sb2.append(this.requiredPrice);
        sb2.append(", price=");
        sb2.append(this.price);
        sb2.append(", currency=");
        return androidx.activity.b.h(sb2, this.currency, ')');
    }
}
