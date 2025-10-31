package com.fastretailing.data.collection.entity;

import a0.f;
import a2.p;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionPrices.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionPrices {

    @b("currency")
    private final String currency;

    @b("discountEndDate")
    private final long discountEndDate;

    @b("discountFlag")
    private final boolean discountFlag;

    @b("multibuyFlag")
    private final boolean multibuyFlag;

    @b("price")
    private final double price;

    @b("restrictedQuantity")
    private final CollectionRestrictedQuantity restrictedQuantity;

    public CollectionPrices(String str, double d5, boolean z10, long j10, boolean z11, CollectionRestrictedQuantity collectionRestrictedQuantity) {
        this.currency = str;
        this.price = d5;
        this.discountFlag = z10;
        this.discountEndDate = j10;
        this.multibuyFlag = z11;
        this.restrictedQuantity = collectionRestrictedQuantity;
    }

    public static /* synthetic */ CollectionPrices copy$default(CollectionPrices collectionPrices, String str, double d5, boolean z10, long j10, boolean z11, CollectionRestrictedQuantity collectionRestrictedQuantity, int i10, Object obj) {
        String str2;
        double d10;
        boolean z12;
        long j11;
        boolean z13;
        CollectionRestrictedQuantity collectionRestrictedQuantity2;
        if ((i10 & 1) != 0) {
            str2 = collectionPrices.currency;
        } else {
            str2 = str;
        }
        if ((i10 & 2) != 0) {
            d10 = collectionPrices.price;
        } else {
            d10 = d5;
        }
        if ((i10 & 4) != 0) {
            z12 = collectionPrices.discountFlag;
        } else {
            z12 = z10;
        }
        if ((i10 & 8) != 0) {
            j11 = collectionPrices.discountEndDate;
        } else {
            j11 = j10;
        }
        if ((i10 & 16) != 0) {
            z13 = collectionPrices.multibuyFlag;
        } else {
            z13 = z11;
        }
        if ((i10 & 32) != 0) {
            collectionRestrictedQuantity2 = collectionPrices.restrictedQuantity;
        } else {
            collectionRestrictedQuantity2 = collectionRestrictedQuantity;
        }
        return collectionPrices.copy(str2, d10, z12, j11, z13, collectionRestrictedQuantity2);
    }

    public final String component1() {
        return this.currency;
    }

    public final double component2() {
        return this.price;
    }

    public final boolean component3() {
        return this.discountFlag;
    }

    public final long component4() {
        return this.discountEndDate;
    }

    public final boolean component5() {
        return this.multibuyFlag;
    }

    public final CollectionRestrictedQuantity component6() {
        return this.restrictedQuantity;
    }

    @NotNull
    public final CollectionPrices copy(String str, double d5, boolean z10, long j10, boolean z11, CollectionRestrictedQuantity collectionRestrictedQuantity) {
        return new CollectionPrices(str, d5, z10, j10, z11, collectionRestrictedQuantity);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionPrices)) {
            return false;
        }
        CollectionPrices collectionPrices = (CollectionPrices) obj;
        if (Intrinsics.a(this.currency, collectionPrices.currency) && Double.compare(this.price, collectionPrices.price) == 0 && this.discountFlag == collectionPrices.discountFlag && this.discountEndDate == collectionPrices.discountEndDate && this.multibuyFlag == collectionPrices.multibuyFlag && Intrinsics.a(this.restrictedQuantity, collectionPrices.restrictedQuantity)) {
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

    public final boolean getMultibuyFlag() {
        return this.multibuyFlag;
    }

    public final double getPrice() {
        return this.price;
    }

    public final CollectionRestrictedQuantity getRestrictedQuantity() {
        return this.restrictedQuantity;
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
        int d5 = f.d(this.multibuyFlag, p.b(this.discountEndDate, f.d(this.discountFlag, (Double.hashCode(this.price) + (hashCode * 31)) * 31, 31), 31), 31);
        CollectionRestrictedQuantity collectionRestrictedQuantity = this.restrictedQuantity;
        if (collectionRestrictedQuantity != null) {
            i10 = collectionRestrictedQuantity.hashCode();
        }
        return d5 + i10;
    }

    @NotNull
    public String toString() {
        return "CollectionPrices(currency=" + this.currency + ", price=" + this.price + ", discountFlag=" + this.discountFlag + ", discountEndDate=" + this.discountEndDate + ", multibuyFlag=" + this.multibuyFlag + ", restrictedQuantity=" + this.restrictedQuantity + ')';
    }
}
