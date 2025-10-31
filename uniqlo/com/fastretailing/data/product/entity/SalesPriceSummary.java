package com.fastretailing.data.product.entity;

import a0.f;
import a2.p;
import ag.x;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SalesPriceSummary.kt */
@Metadata
/* loaded from: classes.dex */
public final class SalesPriceSummary {

    @b("currency")
    private final String currency;

    @b("discountEndDate")
    private final long discountEndDate;

    @b("discountFlag")
    private final boolean discountFlag;

    @b("dualDisplayOriginalPrice")
    private final DualDisplayOriginalPrice dualDisplayOriginPrice;

    @b("multibuyFlag")
    private final boolean multibuyFlag;

    @b("price")
    private final float price;

    @b("restrictedQuantity")
    private final RestrictedQuantityPrice restrictedQuantity;

    public SalesPriceSummary(String str, float f10, boolean z10, long j10, DualDisplayOriginalPrice dualDisplayOriginalPrice, boolean z11, RestrictedQuantityPrice restrictedQuantityPrice) {
        this.currency = str;
        this.price = f10;
        this.discountFlag = z10;
        this.discountEndDate = j10;
        this.dualDisplayOriginPrice = dualDisplayOriginalPrice;
        this.multibuyFlag = z11;
        this.restrictedQuantity = restrictedQuantityPrice;
    }

    public static /* synthetic */ SalesPriceSummary copy$default(SalesPriceSummary salesPriceSummary, String str, float f10, boolean z10, long j10, DualDisplayOriginalPrice dualDisplayOriginalPrice, boolean z11, RestrictedQuantityPrice restrictedQuantityPrice, int i10, Object obj) {
        String str2;
        float f11;
        boolean z12;
        long j11;
        DualDisplayOriginalPrice dualDisplayOriginalPrice2;
        boolean z13;
        RestrictedQuantityPrice restrictedQuantityPrice2;
        if ((i10 & 1) != 0) {
            str2 = salesPriceSummary.currency;
        } else {
            str2 = str;
        }
        if ((i10 & 2) != 0) {
            f11 = salesPriceSummary.price;
        } else {
            f11 = f10;
        }
        if ((i10 & 4) != 0) {
            z12 = salesPriceSummary.discountFlag;
        } else {
            z12 = z10;
        }
        if ((i10 & 8) != 0) {
            j11 = salesPriceSummary.discountEndDate;
        } else {
            j11 = j10;
        }
        if ((i10 & 16) != 0) {
            dualDisplayOriginalPrice2 = salesPriceSummary.dualDisplayOriginPrice;
        } else {
            dualDisplayOriginalPrice2 = dualDisplayOriginalPrice;
        }
        if ((i10 & 32) != 0) {
            z13 = salesPriceSummary.multibuyFlag;
        } else {
            z13 = z11;
        }
        if ((i10 & 64) != 0) {
            restrictedQuantityPrice2 = salesPriceSummary.restrictedQuantity;
        } else {
            restrictedQuantityPrice2 = restrictedQuantityPrice;
        }
        return salesPriceSummary.copy(str2, f11, z12, j11, dualDisplayOriginalPrice2, z13, restrictedQuantityPrice2);
    }

    public final String component1() {
        return this.currency;
    }

    public final float component2() {
        return this.price;
    }

    public final boolean component3() {
        return this.discountFlag;
    }

    public final long component4() {
        return this.discountEndDate;
    }

    public final DualDisplayOriginalPrice component5() {
        return this.dualDisplayOriginPrice;
    }

    public final boolean component6() {
        return this.multibuyFlag;
    }

    public final RestrictedQuantityPrice component7() {
        return this.restrictedQuantity;
    }

    @NotNull
    public final SalesPriceSummary copy(String str, float f10, boolean z10, long j10, DualDisplayOriginalPrice dualDisplayOriginalPrice, boolean z11, RestrictedQuantityPrice restrictedQuantityPrice) {
        return new SalesPriceSummary(str, f10, z10, j10, dualDisplayOriginalPrice, z11, restrictedQuantityPrice);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SalesPriceSummary)) {
            return false;
        }
        SalesPriceSummary salesPriceSummary = (SalesPriceSummary) obj;
        if (Intrinsics.a(this.currency, salesPriceSummary.currency) && Float.compare(this.price, salesPriceSummary.price) == 0 && this.discountFlag == salesPriceSummary.discountFlag && this.discountEndDate == salesPriceSummary.discountEndDate && Intrinsics.a(this.dualDisplayOriginPrice, salesPriceSummary.dualDisplayOriginPrice) && this.multibuyFlag == salesPriceSummary.multibuyFlag && Intrinsics.a(this.restrictedQuantity, salesPriceSummary.restrictedQuantity)) {
            return true;
        }
        return false;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final long getDiscountEndDate() {
        return this.discountEndDate;
    }

    public final boolean getDiscountFlag() {
        return this.discountFlag;
    }

    public final DualDisplayOriginalPrice getDualDisplayOriginPrice() {
        return this.dualDisplayOriginPrice;
    }

    public final boolean getMultibuyFlag() {
        return this.multibuyFlag;
    }

    public final float getPrice() {
        return this.price;
    }

    public final RestrictedQuantityPrice getRestrictedQuantity() {
        return this.restrictedQuantity;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.currency;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int b9 = p.b(this.discountEndDate, f.d(this.discountFlag, x.b(this.price, hashCode * 31, 31), 31), 31);
        DualDisplayOriginalPrice dualDisplayOriginalPrice = this.dualDisplayOriginPrice;
        if (dualDisplayOriginalPrice == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = dualDisplayOriginalPrice.hashCode();
        }
        int d5 = f.d(this.multibuyFlag, (b9 + hashCode2) * 31, 31);
        RestrictedQuantityPrice restrictedQuantityPrice = this.restrictedQuantity;
        if (restrictedQuantityPrice != null) {
            i10 = restrictedQuantityPrice.hashCode();
        }
        return d5 + i10;
    }

    @NotNull
    public String toString() {
        return "SalesPriceSummary(currency=" + this.currency + ", price=" + this.price + ", discountFlag=" + this.discountFlag + ", discountEndDate=" + this.discountEndDate + ", dualDisplayOriginPrice=" + this.dualDisplayOriginPrice + ", multibuyFlag=" + this.multibuyFlag + ", restrictedQuantity=" + this.restrictedQuantity + ')';
    }
}
