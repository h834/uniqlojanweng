package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DualDisplayOriginalPrice.kt */
@Metadata
/* loaded from: classes.dex */
public final class DualDisplayOriginalPrice {

    @b("currency")
    private final String currency;

    @b("price")
    private final Float price;

    @b("shouldDisplayDualPrice")
    private final Boolean shouldDisplayDualPrice;

    public DualDisplayOriginalPrice(Boolean bool, String str, Float f10) {
        this.shouldDisplayDualPrice = bool;
        this.currency = str;
        this.price = f10;
    }

    public static /* synthetic */ DualDisplayOriginalPrice copy$default(DualDisplayOriginalPrice dualDisplayOriginalPrice, Boolean bool, String str, Float f10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            bool = dualDisplayOriginalPrice.shouldDisplayDualPrice;
        }
        if ((i10 & 2) != 0) {
            str = dualDisplayOriginalPrice.currency;
        }
        if ((i10 & 4) != 0) {
            f10 = dualDisplayOriginalPrice.price;
        }
        return dualDisplayOriginalPrice.copy(bool, str, f10);
    }

    public final Boolean component1() {
        return this.shouldDisplayDualPrice;
    }

    public final String component2() {
        return this.currency;
    }

    public final Float component3() {
        return this.price;
    }

    @NotNull
    public final DualDisplayOriginalPrice copy(Boolean bool, String str, Float f10) {
        return new DualDisplayOriginalPrice(bool, str, f10);
    }

    public final String displayedCurrency() {
        if (Intrinsics.a(this.shouldDisplayDualPrice, Boolean.TRUE)) {
            return this.currency;
        }
        return null;
    }

    public final Float displayedPrice() {
        if (Intrinsics.a(this.shouldDisplayDualPrice, Boolean.TRUE)) {
            return this.price;
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DualDisplayOriginalPrice)) {
            return false;
        }
        DualDisplayOriginalPrice dualDisplayOriginalPrice = (DualDisplayOriginalPrice) obj;
        if (Intrinsics.a(this.shouldDisplayDualPrice, dualDisplayOriginalPrice.shouldDisplayDualPrice) && Intrinsics.a(this.currency, dualDisplayOriginalPrice.currency) && Intrinsics.a(this.price, dualDisplayOriginalPrice.price)) {
            return true;
        }
        return false;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final Float getPrice() {
        return this.price;
    }

    public final Boolean getShouldDisplayDualPrice() {
        return this.shouldDisplayDualPrice;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        Boolean bool = this.shouldDisplayDualPrice;
        int i10 = 0;
        if (bool == null) {
            hashCode = 0;
        } else {
            hashCode = bool.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.currency;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Float f10 = this.price;
        if (f10 != null) {
            i10 = f10.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        return "DualDisplayOriginalPrice(shouldDisplayDualPrice=" + this.shouldDisplayDualPrice + ", currency=" + this.currency + ", price=" + this.price + ')';
    }
}
