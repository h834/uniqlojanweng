package com.fastretailing.data.coupon.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponUnreads.kt */
@Metadata
/* loaded from: classes.dex */
public final class CouponUnreads {

    @b("result")
    private final CouponUnreadsResult result;

    @b("status")
    private final String status;

    public CouponUnreads(String str, CouponUnreadsResult couponUnreadsResult) {
        this.status = str;
        this.result = couponUnreadsResult;
    }

    public static /* synthetic */ CouponUnreads copy$default(CouponUnreads couponUnreads, String str, CouponUnreadsResult couponUnreadsResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = couponUnreads.status;
        }
        if ((i10 & 2) != 0) {
            couponUnreadsResult = couponUnreads.result;
        }
        return couponUnreads.copy(str, couponUnreadsResult);
    }

    public final String component1() {
        return this.status;
    }

    public final CouponUnreadsResult component2() {
        return this.result;
    }

    @NotNull
    public final CouponUnreads copy(String str, CouponUnreadsResult couponUnreadsResult) {
        return new CouponUnreads(str, couponUnreadsResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponUnreads)) {
            return false;
        }
        CouponUnreads couponUnreads = (CouponUnreads) obj;
        if (Intrinsics.a(this.status, couponUnreads.status) && Intrinsics.a(this.result, couponUnreads.result)) {
            return true;
        }
        return false;
    }

    public final CouponUnreadsResult getResult() {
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
        CouponUnreadsResult couponUnreadsResult = this.result;
        if (couponUnreadsResult != null) {
            i10 = couponUnreadsResult.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "CouponUnreads(status=" + this.status + ", result=" + this.result + ')';
    }
}
