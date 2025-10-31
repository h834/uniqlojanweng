package com.fastretailing.data.coupon.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponList.kt */
@Metadata
/* loaded from: classes.dex */
public final class CouponList {

    @b("result")
    private final CouponResult result;

    @b("status")
    private final String status;

    public CouponList(String str, CouponResult couponResult) {
        this.status = str;
        this.result = couponResult;
    }

    public static /* synthetic */ CouponList copy$default(CouponList couponList, String str, CouponResult couponResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = couponList.status;
        }
        if ((i10 & 2) != 0) {
            couponResult = couponList.result;
        }
        return couponList.copy(str, couponResult);
    }

    public final String component1() {
        return this.status;
    }

    public final CouponResult component2() {
        return this.result;
    }

    @NotNull
    public final CouponList copy(String str, CouponResult couponResult) {
        return new CouponList(str, couponResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponList)) {
            return false;
        }
        CouponList couponList = (CouponList) obj;
        if (Intrinsics.a(this.status, couponList.status) && Intrinsics.a(this.result, couponList.result)) {
            return true;
        }
        return false;
    }

    public final CouponResult getResult() {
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
        CouponResult couponResult = this.result;
        if (couponResult != null) {
            i10 = couponResult.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "CouponList(status=" + this.status + ", result=" + this.result + ')';
    }
}
