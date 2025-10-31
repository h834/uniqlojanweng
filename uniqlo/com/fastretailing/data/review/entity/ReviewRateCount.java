package com.fastretailing.data.review.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewRateCount.kt */
@Metadata
/* loaded from: classes.dex */
public final class ReviewRateCount {

    @b("five")
    private final Integer five;

    @b("four")
    private final Integer four;

    @b("one")
    private final Integer one;

    @b("three")
    private final Integer three;

    @b("two")
    private final Integer two;

    public ReviewRateCount(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        this.one = num;
        this.two = num2;
        this.three = num3;
        this.four = num4;
        this.five = num5;
    }

    public static /* synthetic */ ReviewRateCount copy$default(ReviewRateCount reviewRateCount, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = reviewRateCount.one;
        }
        if ((i10 & 2) != 0) {
            num2 = reviewRateCount.two;
        }
        Integer num6 = num2;
        if ((i10 & 4) != 0) {
            num3 = reviewRateCount.three;
        }
        Integer num7 = num3;
        if ((i10 & 8) != 0) {
            num4 = reviewRateCount.four;
        }
        Integer num8 = num4;
        if ((i10 & 16) != 0) {
            num5 = reviewRateCount.five;
        }
        return reviewRateCount.copy(num, num6, num7, num8, num5);
    }

    public final Integer component1() {
        return this.one;
    }

    public final Integer component2() {
        return this.two;
    }

    public final Integer component3() {
        return this.three;
    }

    public final Integer component4() {
        return this.four;
    }

    public final Integer component5() {
        return this.five;
    }

    @NotNull
    public final ReviewRateCount copy(Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        return new ReviewRateCount(num, num2, num3, num4, num5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReviewRateCount)) {
            return false;
        }
        ReviewRateCount reviewRateCount = (ReviewRateCount) obj;
        if (Intrinsics.a(this.one, reviewRateCount.one) && Intrinsics.a(this.two, reviewRateCount.two) && Intrinsics.a(this.three, reviewRateCount.three) && Intrinsics.a(this.four, reviewRateCount.four) && Intrinsics.a(this.five, reviewRateCount.five)) {
            return true;
        }
        return false;
    }

    public final Integer getFive() {
        return this.five;
    }

    public final Integer getFour() {
        return this.four;
    }

    public final Integer getOne() {
        return this.one;
    }

    public final Integer getThree() {
        return this.three;
    }

    public final Integer getTwo() {
        return this.two;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        Integer num = this.one;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num2 = this.two;
        if (num2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num3 = this.three;
        if (num3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = num3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Integer num4 = this.four;
        if (num4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = num4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Integer num5 = this.five;
        if (num5 != null) {
            i10 = num5.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ReviewRateCount(one=");
        sb2.append(this.one);
        sb2.append(", two=");
        sb2.append(this.two);
        sb2.append(", three=");
        sb2.append(this.three);
        sb2.append(", four=");
        sb2.append(this.four);
        sb2.append(", five=");
        return a.m(sb2, this.five, ')');
    }
}
