package com.fastretailing.data.review.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewRating.kt */
@Metadata
/* loaded from: classes.dex */
public final class ReviewRating {

    @b("average")
    private final Float average;

    @b("count")
    private final Integer count;

    @b("fit")
    private final Float fit;

    @b("rateCount")
    private final ReviewRateCount rateCount;

    public ReviewRating(Float f10, Integer num, Float f11, ReviewRateCount reviewRateCount) {
        this.average = f10;
        this.count = num;
        this.fit = f11;
        this.rateCount = reviewRateCount;
    }

    public static /* synthetic */ ReviewRating copy$default(ReviewRating reviewRating, Float f10, Integer num, Float f11, ReviewRateCount reviewRateCount, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            f10 = reviewRating.average;
        }
        if ((i10 & 2) != 0) {
            num = reviewRating.count;
        }
        if ((i10 & 4) != 0) {
            f11 = reviewRating.fit;
        }
        if ((i10 & 8) != 0) {
            reviewRateCount = reviewRating.rateCount;
        }
        return reviewRating.copy(f10, num, f11, reviewRateCount);
    }

    public final Float component1() {
        return this.average;
    }

    public final Integer component2() {
        return this.count;
    }

    public final Float component3() {
        return this.fit;
    }

    public final ReviewRateCount component4() {
        return this.rateCount;
    }

    @NotNull
    public final ReviewRating copy(Float f10, Integer num, Float f11, ReviewRateCount reviewRateCount) {
        return new ReviewRating(f10, num, f11, reviewRateCount);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReviewRating)) {
            return false;
        }
        ReviewRating reviewRating = (ReviewRating) obj;
        if (Intrinsics.a(this.average, reviewRating.average) && Intrinsics.a(this.count, reviewRating.count) && Intrinsics.a(this.fit, reviewRating.fit) && Intrinsics.a(this.rateCount, reviewRating.rateCount)) {
            return true;
        }
        return false;
    }

    public final Float getAverage() {
        return this.average;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final Float getFit() {
        return this.fit;
    }

    public final ReviewRateCount getRateCount() {
        return this.rateCount;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        Float f10 = this.average;
        int i10 = 0;
        if (f10 == null) {
            hashCode = 0;
        } else {
            hashCode = f10.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num = this.count;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Float f11 = this.fit;
        if (f11 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = f11.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        ReviewRateCount reviewRateCount = this.rateCount;
        if (reviewRateCount != null) {
            i10 = reviewRateCount.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public String toString() {
        return "ReviewRating(average=" + this.average + ", count=" + this.count + ", fit=" + this.fit + ", rateCount=" + this.rateCount + ')';
    }
}
