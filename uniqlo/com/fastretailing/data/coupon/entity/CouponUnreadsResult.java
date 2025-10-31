package com.fastretailing.data.coupon.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponUnreadsResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class CouponUnreadsResult {

    @b("count")
    private final Integer count;

    public CouponUnreadsResult(Integer num) {
        this.count = num;
    }

    public static /* synthetic */ CouponUnreadsResult copy$default(CouponUnreadsResult couponUnreadsResult, Integer num, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = couponUnreadsResult.count;
        }
        return couponUnreadsResult.copy(num);
    }

    public final Integer component1() {
        return this.count;
    }

    @NotNull
    public final CouponUnreadsResult copy(Integer num) {
        return new CouponUnreadsResult(num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CouponUnreadsResult) && Intrinsics.a(this.count, ((CouponUnreadsResult) obj).count)) {
            return true;
        }
        return false;
    }

    public final Integer getCount() {
        return this.count;
    }

    public int hashCode() {
        Integer num = this.count;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    @NotNull
    public String toString() {
        return a.m(new StringBuilder("CouponUnreadsResult(count="), this.count, ')');
    }
}
