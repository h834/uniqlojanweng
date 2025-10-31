package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductAlterationPrice.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductAlterationPrice {

    @b("currency")
    private final String currency;

    @b("currencys")
    private final PriceCurrency priceCurrency;

    @b("rebateInfo")
    private final ProductAlterationRebateInfo rebateInfo;

    @b("value")
    private final Double value;

    public ProductAlterationPrice(String str, PriceCurrency priceCurrency, Double d5, ProductAlterationRebateInfo productAlterationRebateInfo) {
        this.currency = str;
        this.priceCurrency = priceCurrency;
        this.value = d5;
        this.rebateInfo = productAlterationRebateInfo;
    }

    public static /* synthetic */ ProductAlterationPrice copy$default(ProductAlterationPrice productAlterationPrice, String str, PriceCurrency priceCurrency, Double d5, ProductAlterationRebateInfo productAlterationRebateInfo, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productAlterationPrice.currency;
        }
        if ((i10 & 2) != 0) {
            priceCurrency = productAlterationPrice.priceCurrency;
        }
        if ((i10 & 4) != 0) {
            d5 = productAlterationPrice.value;
        }
        if ((i10 & 8) != 0) {
            productAlterationRebateInfo = productAlterationPrice.rebateInfo;
        }
        return productAlterationPrice.copy(str, priceCurrency, d5, productAlterationRebateInfo);
    }

    public final String component1() {
        return this.currency;
    }

    public final PriceCurrency component2() {
        return this.priceCurrency;
    }

    public final Double component3() {
        return this.value;
    }

    public final ProductAlterationRebateInfo component4() {
        return this.rebateInfo;
    }

    @NotNull
    public final ProductAlterationPrice copy(String str, PriceCurrency priceCurrency, Double d5, ProductAlterationRebateInfo productAlterationRebateInfo) {
        return new ProductAlterationPrice(str, priceCurrency, d5, productAlterationRebateInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductAlterationPrice)) {
            return false;
        }
        ProductAlterationPrice productAlterationPrice = (ProductAlterationPrice) obj;
        if (Intrinsics.a(this.currency, productAlterationPrice.currency) && Intrinsics.a(this.priceCurrency, productAlterationPrice.priceCurrency) && Intrinsics.a(this.value, productAlterationPrice.value) && Intrinsics.a(this.rebateInfo, productAlterationPrice.rebateInfo)) {
            return true;
        }
        return false;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final PriceCurrency getPriceCurrency() {
        return this.priceCurrency;
    }

    public final ProductAlterationRebateInfo getRebateInfo() {
        return this.rebateInfo;
    }

    public final Double getValue() {
        return this.value;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        String str = this.currency;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        PriceCurrency priceCurrency = this.priceCurrency;
        if (priceCurrency == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = priceCurrency.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Double d5 = this.value;
        if (d5 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = d5.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        ProductAlterationRebateInfo productAlterationRebateInfo = this.rebateInfo;
        if (productAlterationRebateInfo != null) {
            i10 = productAlterationRebateInfo.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public String toString() {
        return "ProductAlterationPrice(currency=" + this.currency + ", priceCurrency=" + this.priceCurrency + ", value=" + this.value + ", rebateInfo=" + this.rebateInfo + ')';
    }
}
