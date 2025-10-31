package com.fastretailing.data.coupon.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponResultSpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class CouponResultSpa {

    @b("items")
    private final CouponItemSpa result;

    public CouponResultSpa(CouponItemSpa couponItemSpa) {
        this.result = couponItemSpa;
    }

    public static /* synthetic */ CouponResultSpa copy$default(CouponResultSpa couponResultSpa, CouponItemSpa couponItemSpa, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            couponItemSpa = couponResultSpa.result;
        }
        return couponResultSpa.copy(couponItemSpa);
    }

    public final CouponItemSpa component1() {
        return this.result;
    }

    @NotNull
    public final CouponResultSpa copy(CouponItemSpa couponItemSpa) {
        return new CouponResultSpa(couponItemSpa);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CouponResultSpa) && Intrinsics.a(this.result, ((CouponResultSpa) obj).result)) {
            return true;
        }
        return false;
    }

    public final CouponItemSpa getResult() {
        return this.result;
    }

    public int hashCode() {
        CouponItemSpa couponItemSpa = this.result;
        if (couponItemSpa == null) {
            return 0;
        }
        return couponItemSpa.hashCode();
    }

    @NotNull
    public String toString() {
        return "CouponResultSpa(result=" + this.result + ')';
    }
}
