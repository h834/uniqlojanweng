package com.fastretailing.data.collection.entity;

import a0.f;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionRestrictedQuantity.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionRestrictedQuantity {

    @b("currency")
    private final String currency;

    @b("discountFlag")
    private final boolean discountFlag;

    @b("maxQuantity")
    private final int maxQuantity;

    @b("price")
    private final double price;

    public CollectionRestrictedQuantity(String str, double d5, boolean z10, int i10) {
        this.currency = str;
        this.price = d5;
        this.discountFlag = z10;
        this.maxQuantity = i10;
    }

    public static /* synthetic */ CollectionRestrictedQuantity copy$default(CollectionRestrictedQuantity collectionRestrictedQuantity, String str, double d5, boolean z10, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = collectionRestrictedQuantity.currency;
        }
        if ((i11 & 2) != 0) {
            d5 = collectionRestrictedQuantity.price;
        }
        double d10 = d5;
        if ((i11 & 4) != 0) {
            z10 = collectionRestrictedQuantity.discountFlag;
        }
        boolean z11 = z10;
        if ((i11 & 8) != 0) {
            i10 = collectionRestrictedQuantity.maxQuantity;
        }
        return collectionRestrictedQuantity.copy(str, d10, z11, i10);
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

    public final int component4() {
        return this.maxQuantity;
    }

    @NotNull
    public final CollectionRestrictedQuantity copy(String str, double d5, boolean z10, int i10) {
        return new CollectionRestrictedQuantity(str, d5, z10, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionRestrictedQuantity)) {
            return false;
        }
        CollectionRestrictedQuantity collectionRestrictedQuantity = (CollectionRestrictedQuantity) obj;
        if (Intrinsics.a(this.currency, collectionRestrictedQuantity.currency) && Double.compare(this.price, collectionRestrictedQuantity.price) == 0 && this.discountFlag == collectionRestrictedQuantity.discountFlag && this.maxQuantity == collectionRestrictedQuantity.maxQuantity) {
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

    public final double getPrice() {
        return this.price;
    }

    public int hashCode() {
        int hashCode;
        String str = this.currency;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return Integer.hashCode(this.maxQuantity) + f.d(this.discountFlag, (Double.hashCode(this.price) + (hashCode * 31)) * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionRestrictedQuantity(currency=");
        sb2.append(this.currency);
        sb2.append(", price=");
        sb2.append(this.price);
        sb2.append(", discountFlag=");
        sb2.append(this.discountFlag);
        sb2.append(", maxQuantity=");
        return androidx.activity.b.g(sb2, this.maxQuantity, ')');
    }
}
