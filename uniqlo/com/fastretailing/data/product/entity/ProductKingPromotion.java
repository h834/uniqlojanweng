package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductKingPromotion.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductKingPromotion {

    @b("description")
    private final String description;

    @b("promoId")
    private final String promoId;

    public ProductKingPromotion(String str, String str2) {
        this.promoId = str;
        this.description = str2;
    }

    public static /* synthetic */ ProductKingPromotion copy$default(ProductKingPromotion productKingPromotion, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productKingPromotion.promoId;
        }
        if ((i10 & 2) != 0) {
            str2 = productKingPromotion.description;
        }
        return productKingPromotion.copy(str, str2);
    }

    public final String component1() {
        return this.promoId;
    }

    public final String component2() {
        return this.description;
    }

    @NotNull
    public final ProductKingPromotion copy(String str, String str2) {
        return new ProductKingPromotion(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductKingPromotion)) {
            return false;
        }
        ProductKingPromotion productKingPromotion = (ProductKingPromotion) obj;
        if (Intrinsics.a(this.promoId, productKingPromotion.promoId) && Intrinsics.a(this.description, productKingPromotion.description)) {
            return true;
        }
        return false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getPromoId() {
        return this.promoId;
    }

    public int hashCode() {
        int hashCode;
        String str = this.promoId;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.description;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductKingPromotion(promoId=");
        sb2.append(this.promoId);
        sb2.append(", description=");
        return androidx.activity.b.h(sb2, this.description, ')');
    }
}
