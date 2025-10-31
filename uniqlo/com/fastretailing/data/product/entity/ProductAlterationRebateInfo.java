package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductAlterationRebateInfo.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductAlterationRebateInfo {

    @b("priceWithRebate")
    private final Double priceWithRebate;

    @b("rebateThreshold")
    private final Double rebateThreshold;

    public ProductAlterationRebateInfo(Double d5, Double d10) {
        this.rebateThreshold = d5;
        this.priceWithRebate = d10;
    }

    public static /* synthetic */ ProductAlterationRebateInfo copy$default(ProductAlterationRebateInfo productAlterationRebateInfo, Double d5, Double d10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            d5 = productAlterationRebateInfo.rebateThreshold;
        }
        if ((i10 & 2) != 0) {
            d10 = productAlterationRebateInfo.priceWithRebate;
        }
        return productAlterationRebateInfo.copy(d5, d10);
    }

    public final Double component1() {
        return this.rebateThreshold;
    }

    public final Double component2() {
        return this.priceWithRebate;
    }

    @NotNull
    public final ProductAlterationRebateInfo copy(Double d5, Double d10) {
        return new ProductAlterationRebateInfo(d5, d10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductAlterationRebateInfo)) {
            return false;
        }
        ProductAlterationRebateInfo productAlterationRebateInfo = (ProductAlterationRebateInfo) obj;
        if (Intrinsics.a(this.rebateThreshold, productAlterationRebateInfo.rebateThreshold) && Intrinsics.a(this.priceWithRebate, productAlterationRebateInfo.priceWithRebate)) {
            return true;
        }
        return false;
    }

    public final Double getPriceWithRebate() {
        return this.priceWithRebate;
    }

    public final Double getRebateThreshold() {
        return this.rebateThreshold;
    }

    public int hashCode() {
        int hashCode;
        Double d5 = this.rebateThreshold;
        int i10 = 0;
        if (d5 == null) {
            hashCode = 0;
        } else {
            hashCode = d5.hashCode();
        }
        int i11 = hashCode * 31;
        Double d10 = this.priceWithRebate;
        if (d10 != null) {
            i10 = d10.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "ProductAlterationRebateInfo(rebateThreshold=" + this.rebateThreshold + ", priceWithRebate=" + this.priceWithRebate + ')';
    }
}
