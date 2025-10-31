package com.fastretailing.data.product.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class PurchaseLimit {

    @b("colorLimit")
    private final Integer colorLimit;

    @b("productLimit")
    private final Integer productLimit;

    public PurchaseLimit(Integer num, Integer num2) {
        this.productLimit = num;
        this.colorLimit = num2;
    }

    public static /* synthetic */ PurchaseLimit copy$default(PurchaseLimit purchaseLimit, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = purchaseLimit.productLimit;
        }
        if ((i10 & 2) != 0) {
            num2 = purchaseLimit.colorLimit;
        }
        return purchaseLimit.copy(num, num2);
    }

    public final Integer component1() {
        return this.productLimit;
    }

    public final Integer component2() {
        return this.colorLimit;
    }

    @NotNull
    public final PurchaseLimit copy(Integer num, Integer num2) {
        return new PurchaseLimit(num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PurchaseLimit)) {
            return false;
        }
        PurchaseLimit purchaseLimit = (PurchaseLimit) obj;
        if (Intrinsics.a(this.productLimit, purchaseLimit.productLimit) && Intrinsics.a(this.colorLimit, purchaseLimit.colorLimit)) {
            return true;
        }
        return false;
    }

    public final Integer getColorLimit() {
        return this.colorLimit;
    }

    public final Integer getProductLimit() {
        return this.productLimit;
    }

    public int hashCode() {
        int hashCode;
        Integer num = this.productLimit;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num2 = this.colorLimit;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("PurchaseLimit(productLimit=");
        sb2.append(this.productLimit);
        sb2.append(", colorLimit=");
        return a.m(sb2, this.colorLimit, ')');
    }
}
