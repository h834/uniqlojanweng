package com.fastretailing.data.coupon.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponListItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class CouponListItem {

    @b("coupon")
    private final CouponItem coupon;

    @b("memberCouponId")
    private final String memberCouponId;

    @b("usageData")
    private final CouponUsageData usageData;

    public CouponListItem(CouponItem couponItem, CouponUsageData couponUsageData, String str) {
        this.coupon = couponItem;
        this.usageData = couponUsageData;
        this.memberCouponId = str;
    }

    public static /* synthetic */ CouponListItem copy$default(CouponListItem couponListItem, CouponItem couponItem, CouponUsageData couponUsageData, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            couponItem = couponListItem.coupon;
        }
        if ((i10 & 2) != 0) {
            couponUsageData = couponListItem.usageData;
        }
        if ((i10 & 4) != 0) {
            str = couponListItem.memberCouponId;
        }
        return couponListItem.copy(couponItem, couponUsageData, str);
    }

    public final CouponItem component1() {
        return this.coupon;
    }

    public final CouponUsageData component2() {
        return this.usageData;
    }

    public final String component3() {
        return this.memberCouponId;
    }

    @NotNull
    public final CouponListItem copy(CouponItem couponItem, CouponUsageData couponUsageData, String str) {
        return new CouponListItem(couponItem, couponUsageData, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponListItem)) {
            return false;
        }
        CouponListItem couponListItem = (CouponListItem) obj;
        if (Intrinsics.a(this.coupon, couponListItem.coupon) && Intrinsics.a(this.usageData, couponListItem.usageData) && Intrinsics.a(this.memberCouponId, couponListItem.memberCouponId)) {
            return true;
        }
        return false;
    }

    public final CouponItem getCoupon() {
        return this.coupon;
    }

    public final String getMemberCouponId() {
        return this.memberCouponId;
    }

    public final CouponUsageData getUsageData() {
        return this.usageData;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        CouponItem couponItem = this.coupon;
        int i10 = 0;
        if (couponItem == null) {
            hashCode = 0;
        } else {
            hashCode = couponItem.hashCode();
        }
        int i11 = hashCode * 31;
        CouponUsageData couponUsageData = this.usageData;
        if (couponUsageData == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = couponUsageData.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str = this.memberCouponId;
        if (str != null) {
            i10 = str.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CouponListItem(coupon=");
        sb2.append(this.coupon);
        sb2.append(", usageData=");
        sb2.append(this.usageData);
        sb2.append(", memberCouponId=");
        return androidx.activity.b.h(sb2, this.memberCouponId, ')');
    }
}
