package com.fastretailing.data.product.entity;

import ag.x;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RecommendedRating.kt */
@Metadata
/* loaded from: classes.dex */
public final class Rating {

    @b("average")
    private final double average;

    @b("count")
    private final int count;

    @b("fit")
    private final double fit;

    @b("rateCount")
    @NotNull
    private final RateCount rateCount;

    public Rating(double d5, int i10, double d10, @NotNull RateCount rateCount) {
        Intrinsics.checkNotNullParameter(rateCount, "rateCount");
        this.average = d5;
        this.count = i10;
        this.fit = d10;
        this.rateCount = rateCount;
    }

    public static /* synthetic */ Rating copy$default(Rating rating, double d5, int i10, double d10, RateCount rateCount, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            d5 = rating.average;
        }
        double d11 = d5;
        if ((i11 & 2) != 0) {
            i10 = rating.count;
        }
        int i12 = i10;
        if ((i11 & 4) != 0) {
            d10 = rating.fit;
        }
        double d12 = d10;
        if ((i11 & 8) != 0) {
            rateCount = rating.rateCount;
        }
        return rating.copy(d11, i12, d12, rateCount);
    }

    public final double component1() {
        return this.average;
    }

    public final int component2() {
        return this.count;
    }

    public final double component3() {
        return this.fit;
    }

    @NotNull
    public final RateCount component4() {
        return this.rateCount;
    }

    @NotNull
    public final Rating copy(double d5, int i10, double d10, @NotNull RateCount rateCount) {
        Intrinsics.checkNotNullParameter(rateCount, "rateCount");
        return new Rating(d5, i10, d10, rateCount);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Rating)) {
            return false;
        }
        Rating rating = (Rating) obj;
        if (Double.compare(this.average, rating.average) == 0 && this.count == rating.count && Double.compare(this.fit, rating.fit) == 0 && Intrinsics.a(this.rateCount, rating.rateCount)) {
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

    public final double getFit() {
        return this.fit;
    }

    @NotNull
    public final RateCount getRateCount() {
        return this.rateCount;
    }

    public int hashCode() {
        return this.rateCount.hashCode() + ((Double.hashCode(this.fit) + x.c(this.count, Double.hashCode(this.average) * 31, 31)) * 31);
    }

    @NotNull
    public String toString() {
        return "Rating(average=" + this.average + ", count=" + this.count + ", fit=" + this.fit + ", rateCount=" + this.rateCount + ')';
    }
}
