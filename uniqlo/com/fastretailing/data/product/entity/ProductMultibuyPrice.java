package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductMultibuyPrice.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductMultibuyPrice {

    @b("conditions")
    private final List<ProductMultibuyPriceCondition> conditions;

    @b("discountFlag")
    private final boolean discountFlag;

    public ProductMultibuyPrice(boolean z10, List<ProductMultibuyPriceCondition> list) {
        this.discountFlag = z10;
        this.conditions = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductMultibuyPrice copy$default(ProductMultibuyPrice productMultibuyPrice, boolean z10, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = productMultibuyPrice.discountFlag;
        }
        if ((i10 & 2) != 0) {
            list = productMultibuyPrice.conditions;
        }
        return productMultibuyPrice.copy(z10, list);
    }

    public final boolean component1() {
        return this.discountFlag;
    }

    public final List<ProductMultibuyPriceCondition> component2() {
        return this.conditions;
    }

    @NotNull
    public final ProductMultibuyPrice copy(boolean z10, List<ProductMultibuyPriceCondition> list) {
        return new ProductMultibuyPrice(z10, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductMultibuyPrice)) {
            return false;
        }
        ProductMultibuyPrice productMultibuyPrice = (ProductMultibuyPrice) obj;
        if (this.discountFlag == productMultibuyPrice.discountFlag && Intrinsics.a(this.conditions, productMultibuyPrice.conditions)) {
            return true;
        }
        return false;
    }

    public final List<ProductMultibuyPriceCondition> getConditions() {
        return this.conditions;
    }

    public final boolean getDiscountFlag() {
        return this.discountFlag;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = Boolean.hashCode(this.discountFlag) * 31;
        List<ProductMultibuyPriceCondition> list = this.conditions;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductMultibuyPrice(discountFlag=");
        sb2.append(this.discountFlag);
        sb2.append(", conditions=");
        return x.j(sb2, this.conditions, ')');
    }
}
