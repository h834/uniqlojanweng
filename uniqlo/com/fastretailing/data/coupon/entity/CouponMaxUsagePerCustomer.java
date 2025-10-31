package com.fastretailing.data.coupon.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponMaxUsagePerCustomer.kt */
@Metadata
/* loaded from: classes.dex */
public final class CouponMaxUsagePerCustomer {

    @b("count")
    private final Integer count;

    @b("infinite")
    private final Boolean infinite;

    public CouponMaxUsagePerCustomer(Boolean bool, Integer num) {
        this.infinite = bool;
        this.count = num;
    }

    public static /* synthetic */ CouponMaxUsagePerCustomer copy$default(CouponMaxUsagePerCustomer couponMaxUsagePerCustomer, Boolean bool, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = couponMaxUsagePerCustomer.infinite;
        }
        if ((i10 & 2) != 0) {
            num = couponMaxUsagePerCustomer.count;
        }
        return couponMaxUsagePerCustomer.copy(bool, num);
    }

    public final Boolean component1() {
        return this.infinite;
    }

    public final Integer component2() {
        return this.count;
    }

    @NotNull
    public final CouponMaxUsagePerCustomer copy(Boolean bool, Integer num) {
        return new CouponMaxUsagePerCustomer(bool, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponMaxUsagePerCustomer)) {
            return false;
        }
        CouponMaxUsagePerCustomer couponMaxUsagePerCustomer = (CouponMaxUsagePerCustomer) obj;
        if (Intrinsics.a(this.infinite, couponMaxUsagePerCustomer.infinite) && Intrinsics.a(this.count, couponMaxUsagePerCustomer.count)) {
            return true;
        }
        return false;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final Boolean getInfinite() {
        return this.infinite;
    }

    public int hashCode() {
        int hashCode;
        Boolean bool = this.infinite;
        int i10 = 0;
        if (bool == null) {
            hashCode = 0;
        } else {
            hashCode = bool.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num = this.count;
        if (num != null) {
            i10 = num.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CouponMaxUsagePerCustomer(infinite=");
        sb2.append(this.infinite);
        sb2.append(", count=");
        return a.m(sb2, this.count, ')');
    }
}
