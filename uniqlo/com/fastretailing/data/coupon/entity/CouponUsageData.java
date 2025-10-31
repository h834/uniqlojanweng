package com.fastretailing.data.coupon.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponUsageData.kt */
@Metadata
/* loaded from: classes.dex */
public final class CouponUsageData {

    @b("deliveredAt")
    private final Integer deliveredAt;

    @b("latestReactivatedAt")
    private final Integer latestReactivatedAt;

    @b("latestUsedAt")
    private final Integer latestUsedAt;

    @b("useCnt")
    private final Integer useCnt;

    public CouponUsageData(Integer num, Integer num2, Integer num3, Integer num4) {
        this.deliveredAt = num;
        this.latestReactivatedAt = num2;
        this.latestUsedAt = num3;
        this.useCnt = num4;
    }

    public static /* synthetic */ CouponUsageData copy$default(CouponUsageData couponUsageData, Integer num, Integer num2, Integer num3, Integer num4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = couponUsageData.deliveredAt;
        }
        if ((i10 & 2) != 0) {
            num2 = couponUsageData.latestReactivatedAt;
        }
        if ((i10 & 4) != 0) {
            num3 = couponUsageData.latestUsedAt;
        }
        if ((i10 & 8) != 0) {
            num4 = couponUsageData.useCnt;
        }
        return couponUsageData.copy(num, num2, num3, num4);
    }

    public final Integer component1() {
        return this.deliveredAt;
    }

    public final Integer component2() {
        return this.latestReactivatedAt;
    }

    public final Integer component3() {
        return this.latestUsedAt;
    }

    public final Integer component4() {
        return this.useCnt;
    }

    @NotNull
    public final CouponUsageData copy(Integer num, Integer num2, Integer num3, Integer num4) {
        return new CouponUsageData(num, num2, num3, num4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponUsageData)) {
            return false;
        }
        CouponUsageData couponUsageData = (CouponUsageData) obj;
        if (Intrinsics.a(this.deliveredAt, couponUsageData.deliveredAt) && Intrinsics.a(this.latestReactivatedAt, couponUsageData.latestReactivatedAt) && Intrinsics.a(this.latestUsedAt, couponUsageData.latestUsedAt) && Intrinsics.a(this.useCnt, couponUsageData.useCnt)) {
            return true;
        }
        return false;
    }

    public final Integer getDeliveredAt() {
        return this.deliveredAt;
    }

    public final Integer getLatestReactivatedAt() {
        return this.latestReactivatedAt;
    }

    public final Integer getLatestUsedAt() {
        return this.latestUsedAt;
    }

    public final Integer getUseCnt() {
        return this.useCnt;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        Integer num = this.deliveredAt;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num2 = this.latestReactivatedAt;
        if (num2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num3 = this.latestUsedAt;
        if (num3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = num3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Integer num4 = this.useCnt;
        if (num4 != null) {
            i10 = num4.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CouponUsageData(deliveredAt=");
        sb2.append(this.deliveredAt);
        sb2.append(", latestReactivatedAt=");
        sb2.append(this.latestReactivatedAt);
        sb2.append(", latestUsedAt=");
        sb2.append(this.latestUsedAt);
        sb2.append(", useCnt=");
        return a.m(sb2, this.useCnt, ')');
    }
}
