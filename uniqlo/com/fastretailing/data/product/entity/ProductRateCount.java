package com.fastretailing.data.product.entity;

import ag.x;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductRateCount.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductRateCount {

    @b("five")
    private final int five;

    @b("four")
    private final int four;

    @b("one")
    private final int one;

    @b("three")
    private final int three;

    @b("two")
    private final int two;

    public ProductRateCount(int i10, int i11, int i12, int i13, int i14) {
        this.one = i10;
        this.two = i11;
        this.three = i12;
        this.four = i13;
        this.five = i14;
    }

    public static /* synthetic */ ProductRateCount copy$default(ProductRateCount productRateCount, int i10, int i11, int i12, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i10 = productRateCount.one;
        }
        if ((i15 & 2) != 0) {
            i11 = productRateCount.two;
        }
        int i16 = i11;
        if ((i15 & 4) != 0) {
            i12 = productRateCount.three;
        }
        int i17 = i12;
        if ((i15 & 8) != 0) {
            i13 = productRateCount.four;
        }
        int i18 = i13;
        if ((i15 & 16) != 0) {
            i14 = productRateCount.five;
        }
        return productRateCount.copy(i10, i16, i17, i18, i14);
    }

    public final int component1() {
        return this.one;
    }

    public final int component2() {
        return this.two;
    }

    public final int component3() {
        return this.three;
    }

    public final int component4() {
        return this.four;
    }

    public final int component5() {
        return this.five;
    }

    @NotNull
    public final ProductRateCount copy(int i10, int i11, int i12, int i13, int i14) {
        return new ProductRateCount(i10, i11, i12, i13, i14);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductRateCount)) {
            return false;
        }
        ProductRateCount productRateCount = (ProductRateCount) obj;
        if (this.one == productRateCount.one && this.two == productRateCount.two && this.three == productRateCount.three && this.four == productRateCount.four && this.five == productRateCount.five) {
            return true;
        }
        return false;
    }

    public final int getFive() {
        return this.five;
    }

    public final int getFour() {
        return this.four;
    }

    public final int getOne() {
        return this.one;
    }

    public final int getThree() {
        return this.three;
    }

    public final int getTwo() {
        return this.two;
    }

    public int hashCode() {
        return Integer.hashCode(this.five) + x.c(this.four, x.c(this.three, x.c(this.two, Integer.hashCode(this.one) * 31, 31), 31), 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductRateCount(one=");
        sb2.append(this.one);
        sb2.append(", two=");
        sb2.append(this.two);
        sb2.append(", three=");
        sb2.append(this.three);
        sb2.append(", four=");
        sb2.append(this.four);
        sb2.append(", five=");
        return androidx.activity.b.g(sb2, this.five, ')');
    }
}
