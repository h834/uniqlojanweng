package com.fastretailing.data.product.entity;

import ag.x;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductRating.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductRating {

    @b("average")
    private final float average;

    @b("count")
    private final Integer count;

    @b("fit")
    private final float fit;

    @b("rateCount")
    private final ProductRateCount rateCount;

    public ProductRating(float f10, Integer num, float f11, ProductRateCount productRateCount) {
        this.average = f10;
        this.count = num;
        this.fit = f11;
        this.rateCount = productRateCount;
    }

    public static /* synthetic */ ProductRating copy$default(ProductRating productRating, float f10, Integer num, float f11, ProductRateCount productRateCount, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = productRating.average;
        }
        if ((i10 & 2) != 0) {
            num = productRating.count;
        }
        if ((i10 & 4) != 0) {
            f11 = productRating.fit;
        }
        if ((i10 & 8) != 0) {
            productRateCount = productRating.rateCount;
        }
        return productRating.copy(f10, num, f11, productRateCount);
    }

    public final float component1() {
        return this.average;
    }

    public final Integer component2() {
        return this.count;
    }

    public final float component3() {
        return this.fit;
    }

    public final ProductRateCount component4() {
        return this.rateCount;
    }

    @NotNull
    public final ProductRating copy(float f10, Integer num, float f11, ProductRateCount productRateCount) {
        return new ProductRating(f10, num, f11, productRateCount);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductRating)) {
            return false;
        }
        ProductRating productRating = (ProductRating) obj;
        if (Float.compare(this.average, productRating.average) == 0 && Intrinsics.a(this.count, productRating.count) && Float.compare(this.fit, productRating.fit) == 0 && Intrinsics.a(this.rateCount, productRating.rateCount)) {
            return true;
        }
        return false;
    }

    public final float getAverage() {
        return this.average;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final float getFit() {
        return this.fit;
    }

    public final ProductRateCount getRateCount() {
        return this.rateCount;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = Float.hashCode(this.average) * 31;
        Integer num = this.count;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int b9 = x.b(this.fit, (hashCode2 + hashCode) * 31, 31);
        ProductRateCount productRateCount = this.rateCount;
        if (productRateCount != null) {
            i10 = productRateCount.hashCode();
        }
        return b9 + i10;
    }

    @NotNull
    public String toString() {
        return "ProductRating(average=" + this.average + ", count=" + this.count + ", fit=" + this.fit + ", rateCount=" + this.rateCount + ')';
    }
}
