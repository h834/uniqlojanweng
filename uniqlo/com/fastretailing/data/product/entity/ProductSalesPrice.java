package com.fastretailing.data.product.entity;

import a0.f;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSalesPrice.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductSalesPrice {

    @b("basePriceChangedFlag")
    private final boolean basePriceChangedFlag;

    @b("currency")
    @NotNull
    private final String currency;

    @b("discountFlag")
    private final boolean discountFlag;

    @b("dualDisplayOriginalPrice")
    private final DualDisplayOriginalPrice dualDisplayOriginalPrice;

    @b("price")
    private final double price;

    public ProductSalesPrice(@NotNull String currency, double d5, boolean z10, boolean z11, DualDisplayOriginalPrice dualDisplayOriginalPrice) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.currency = currency;
        this.price = d5;
        this.basePriceChangedFlag = z10;
        this.discountFlag = z11;
        this.dualDisplayOriginalPrice = dualDisplayOriginalPrice;
    }

    public static /* synthetic */ ProductSalesPrice copy$default(ProductSalesPrice productSalesPrice, String str, double d5, boolean z10, boolean z11, DualDisplayOriginalPrice dualDisplayOriginalPrice, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productSalesPrice.currency;
        }
        if ((i10 & 2) != 0) {
            d5 = productSalesPrice.price;
        }
        double d10 = d5;
        if ((i10 & 4) != 0) {
            z10 = productSalesPrice.basePriceChangedFlag;
        }
        boolean z12 = z10;
        if ((i10 & 8) != 0) {
            z11 = productSalesPrice.discountFlag;
        }
        boolean z13 = z11;
        if ((i10 & 16) != 0) {
            dualDisplayOriginalPrice = productSalesPrice.dualDisplayOriginalPrice;
        }
        return productSalesPrice.copy(str, d10, z12, z13, dualDisplayOriginalPrice);
    }

    @NotNull
    public final String component1() {
        return this.currency;
    }

    public final double component2() {
        return this.price;
    }

    public final boolean component3() {
        return this.basePriceChangedFlag;
    }

    public final boolean component4() {
        return this.discountFlag;
    }

    public final DualDisplayOriginalPrice component5() {
        return this.dualDisplayOriginalPrice;
    }

    @NotNull
    public final ProductSalesPrice copy(@NotNull String currency, double d5, boolean z10, boolean z11, DualDisplayOriginalPrice dualDisplayOriginalPrice) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        return new ProductSalesPrice(currency, d5, z10, z11, dualDisplayOriginalPrice);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductSalesPrice)) {
            return false;
        }
        ProductSalesPrice productSalesPrice = (ProductSalesPrice) obj;
        if (Intrinsics.a(this.currency, productSalesPrice.currency) && Double.compare(this.price, productSalesPrice.price) == 0 && this.basePriceChangedFlag == productSalesPrice.basePriceChangedFlag && this.discountFlag == productSalesPrice.discountFlag && Intrinsics.a(this.dualDisplayOriginalPrice, productSalesPrice.dualDisplayOriginalPrice)) {
            return true;
        }
        return false;
    }

    public final boolean getBasePriceChangedFlag() {
        return this.basePriceChangedFlag;
    }

    @NotNull
    public final String getCurrency() {
        return this.currency;
    }

    public final boolean getDiscountFlag() {
        return this.discountFlag;
    }

    public final DualDisplayOriginalPrice getDualDisplayOriginalPrice() {
        return this.dualDisplayOriginalPrice;
    }

    public final double getPrice() {
        return this.price;
    }

    public int hashCode() {
        int hashCode;
        int d5 = f.d(this.discountFlag, f.d(this.basePriceChangedFlag, (Double.hashCode(this.price) + (this.currency.hashCode() * 31)) * 31, 31), 31);
        DualDisplayOriginalPrice dualDisplayOriginalPrice = this.dualDisplayOriginalPrice;
        if (dualDisplayOriginalPrice == null) {
            hashCode = 0;
        } else {
            hashCode = dualDisplayOriginalPrice.hashCode();
        }
        return d5 + hashCode;
    }

    @NotNull
    public String toString() {
        return "ProductSalesPrice(currency=" + this.currency + ", price=" + this.price + ", basePriceChangedFlag=" + this.basePriceChangedFlag + ", discountFlag=" + this.discountFlag + ", dualDisplayOriginalPrice=" + this.dualDisplayOriginalPrice + ')';
    }
}
