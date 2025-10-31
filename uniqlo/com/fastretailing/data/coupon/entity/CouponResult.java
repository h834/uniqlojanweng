package com.fastretailing.data.coupon.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CouponResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class CouponResult {

    @b("count")
    private final Integer count;

    @b("items")
    private final List<CouponListItem> items;

    @b("total")
    private final Integer total;

    public CouponResult(Integer num, Integer num2, List<CouponListItem> list) {
        this.count = num;
        this.total = num2;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CouponResult copy$default(CouponResult couponResult, Integer num, Integer num2, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = couponResult.count;
        }
        if ((i10 & 2) != 0) {
            num2 = couponResult.total;
        }
        if ((i10 & 4) != 0) {
            list = couponResult.items;
        }
        return couponResult.copy(num, num2, list);
    }

    public final Integer component1() {
        return this.count;
    }

    public final Integer component2() {
        return this.total;
    }

    public final List<CouponListItem> component3() {
        return this.items;
    }

    @NotNull
    public final CouponResult copy(Integer num, Integer num2, List<CouponListItem> list) {
        return new CouponResult(num, num2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CouponResult)) {
            return false;
        }
        CouponResult couponResult = (CouponResult) obj;
        if (Intrinsics.a(this.count, couponResult.count) && Intrinsics.a(this.total, couponResult.total) && Intrinsics.a(this.items, couponResult.items)) {
            return true;
        }
        return false;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final List<CouponListItem> getItems() {
        return this.items;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        Integer num = this.count;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num2 = this.total;
        if (num2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<CouponListItem> list = this.items;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CouponResult(count=");
        sb2.append(this.count);
        sb2.append(", total=");
        sb2.append(this.total);
        sb2.append(", items=");
        return x.j(sb2, this.items, ')');
    }
}
