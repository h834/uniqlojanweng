package com.fastretailing.data.product.entity;

import a0.f;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RestrictedQuantityPrice.kt */
@Metadata
/* loaded from: classes.dex */
public final class RestrictedQuantityPrice {

    @b("currency")
    private final String currency;

    @b("discountFlag")
    private final boolean discountFlag;

    @b("maxQuantity")
    private final int maxQuantity;

    @b("price")
    private final Float price;

    public RestrictedQuantityPrice(String str, Float f10, boolean z10, int i10) {
        this.currency = str;
        this.price = f10;
        this.discountFlag = z10;
        this.maxQuantity = i10;
    }

    public static /* synthetic */ RestrictedQuantityPrice copy$default(RestrictedQuantityPrice restrictedQuantityPrice, String str, Float f10, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = restrictedQuantityPrice.currency;
        }
        if ((i11 & 2) != 0) {
            f10 = restrictedQuantityPrice.price;
        }
        if ((i11 & 4) != 0) {
            z10 = restrictedQuantityPrice.discountFlag;
        }
        if ((i11 & 8) != 0) {
            i10 = restrictedQuantityPrice.maxQuantity;
        }
        return restrictedQuantityPrice.copy(str, f10, z10, i10);
    }

    public final String component1() {
        return this.currency;
    }

    public final Float component2() {
        return this.price;
    }

    public final boolean component3() {
        return this.discountFlag;
    }

    public final int component4() {
        return this.maxQuantity;
    }

    @NotNull
    public final RestrictedQuantityPrice copy(String str, Float f10, boolean z10, int i10) {
        return new RestrictedQuantityPrice(str, f10, z10, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RestrictedQuantityPrice)) {
            return false;
        }
        RestrictedQuantityPrice restrictedQuantityPrice = (RestrictedQuantityPrice) obj;
        if (Intrinsics.a(this.currency, restrictedQuantityPrice.currency) && Intrinsics.a(this.price, restrictedQuantityPrice.price) && this.discountFlag == restrictedQuantityPrice.discountFlag && this.maxQuantity == restrictedQuantityPrice.maxQuantity) {
            return true;
        }
        return false;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final boolean getDiscountFlag() {
        return this.discountFlag;
    }

    public final int getMaxQuantity() {
        return this.maxQuantity;
    }

    public final Float getPrice() {
        return this.price;
    }

    public int hashCode() {
        int hashCode;
        String str = this.currency;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        Float f10 = this.price;
        if (f10 != null) {
            i10 = f10.hashCode();
        }
        return Integer.hashCode(this.maxQuantity) + f.d(this.discountFlag, (i11 + i10) * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("RestrictedQuantityPrice(currency=");
        sb2.append(this.currency);
        sb2.append(", price=");
        sb2.append(this.price);
        sb2.append(", discountFlag=");
        sb2.append(this.discountFlag);
        sb2.append(", maxQuantity=");
        return androidx.activity.b.g(sb2, this.maxQuantity, ')');
    }
}
