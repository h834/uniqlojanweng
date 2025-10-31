package com.fastretailing.data.cms.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsDestination.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductIdPriceGroup {

    @b("priceGroup")
    @NotNull
    private final String priceGroup;

    @b("productId")
    @NotNull
    private final String productId;

    public ProductIdPriceGroup(@NotNull String productId, @NotNull String priceGroup) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        this.productId = productId;
        this.priceGroup = priceGroup;
    }

    public static /* synthetic */ ProductIdPriceGroup copy$default(ProductIdPriceGroup productIdPriceGroup, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productIdPriceGroup.productId;
        }
        if ((i10 & 2) != 0) {
            str2 = productIdPriceGroup.priceGroup;
        }
        return productIdPriceGroup.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.productId;
    }

    @NotNull
    public final String component2() {
        return this.priceGroup;
    }

    @NotNull
    public final ProductIdPriceGroup copy(@NotNull String productId, @NotNull String priceGroup) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        return new ProductIdPriceGroup(productId, priceGroup);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductIdPriceGroup)) {
            return false;
        }
        ProductIdPriceGroup productIdPriceGroup = (ProductIdPriceGroup) obj;
        if (Intrinsics.a(this.productId, productIdPriceGroup.productId) && Intrinsics.a(this.priceGroup, productIdPriceGroup.priceGroup)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getPriceGroup() {
        return this.priceGroup;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public int hashCode() {
        return this.priceGroup.hashCode() + (this.productId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductIdPriceGroup(productId=");
        sb2.append(this.productId);
        sb2.append(", priceGroup=");
        return androidx.activity.b.h(sb2, this.priceGroup, ')');
    }
}
