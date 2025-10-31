package com.fastretailing.data.coupon.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Coupon.kt */
@Metadata
/* loaded from: classes.dex */
public final class Coupon {

    @b("result")
    private final CouponItem result;

    @b("status")
    private final String status;

    public Coupon(String str, CouponItem couponItem) {
        this.status = str;
        this.result = couponItem;
    }

    public static /* synthetic */ Coupon copy$default(Coupon coupon, String str, CouponItem couponItem, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = coupon.status;
        }
        if ((i10 & 2) != 0) {
            couponItem = coupon.result;
        }
        return coupon.copy(str, couponItem);
    }

    public final String component1() {
        return this.status;
    }

    public final CouponItem component2() {
        return this.result;
    }

    @NotNull
    public final Coupon copy(String str, CouponItem couponItem) {
        return new Coupon(str, couponItem);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Coupon)) {
            return false;
        }
        Coupon coupon = (Coupon) obj;
        if (Intrinsics.a(this.status, coupon.status) && Intrinsics.a(this.result, coupon.result)) {
            return true;
        }
        return false;
    }

    public final CouponItem getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        String str = this.status;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        CouponItem couponItem = this.result;
        if (couponItem != null) {
            i10 = couponItem.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "Coupon(status=" + this.status + ", result=" + this.result + ')';
    }
}
