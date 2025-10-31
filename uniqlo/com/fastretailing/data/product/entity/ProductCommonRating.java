package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCommonRating.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductCommonRating {

    @b("average")
    private final double average;

    @b("count")
    private final int count;

    public ProductCommonRating(double d5, int i10) {
        this.average = d5;
        this.count = i10;
    }

    public static /* synthetic */ ProductCommonRating copy$default(ProductCommonRating productCommonRating, double d5, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            d5 = productCommonRating.average;
        }
        if ((i11 & 2) != 0) {
            i10 = productCommonRating.count;
        }
        return productCommonRating.copy(d5, i10);
    }

    public final double component1() {
        return this.average;
    }

    public final int component2() {
        return this.count;
    }

    @NotNull
    public final ProductCommonRating copy(double d5, int i10) {
        return new ProductCommonRating(d5, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCommonRating)) {
            return false;
        }
        ProductCommonRating productCommonRating = (ProductCommonRating) obj;
        if (Double.compare(this.average, productCommonRating.average) == 0 && this.count == productCommonRating.count) {
            return true;
        }
        return false;
    }

    public final double getAverage() {
        return this.average;
    }

    public final int getCount() {
        return this.count;
    }

    public int hashCode() {
        return Integer.hashCode(this.count) + (Double.hashCode(this.average) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductCommonRating(average=");
        sb2.append(this.average);
        sb2.append(", count=");
        return androidx.activity.b.g(sb2, this.count, ')');
    }
}
