package com.fastretailing.data.bodygram.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BodyGramProductInfo.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductInfo {

    @b("brandId")
    @NotNull
    private final String brandId;

    @b("garmentSku")
    @NotNull
    private final String garmentSku;

    public ProductInfo(@NotNull String brandId, @NotNull String garmentSku) {
        Intrinsics.checkNotNullParameter(brandId, "brandId");
        Intrinsics.checkNotNullParameter(garmentSku, "garmentSku");
        this.brandId = brandId;
        this.garmentSku = garmentSku;
    }

    public static /* synthetic */ ProductInfo copy$default(ProductInfo productInfo, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productInfo.brandId;
        }
        if ((i10 & 2) != 0) {
            str2 = productInfo.garmentSku;
        }
        return productInfo.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.brandId;
    }

    @NotNull
    public final String component2() {
        return this.garmentSku;
    }

    @NotNull
    public final ProductInfo copy(@NotNull String brandId, @NotNull String garmentSku) {
        Intrinsics.checkNotNullParameter(brandId, "brandId");
        Intrinsics.checkNotNullParameter(garmentSku, "garmentSku");
        return new ProductInfo(brandId, garmentSku);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductInfo)) {
            return false;
        }
        ProductInfo productInfo = (ProductInfo) obj;
        if (Intrinsics.a(this.brandId, productInfo.brandId) && Intrinsics.a(this.garmentSku, productInfo.garmentSku)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getBrandId() {
        return this.brandId;
    }

    @NotNull
    public final String getGarmentSku() {
        return this.garmentSku;
    }

    public int hashCode() {
        return this.garmentSku.hashCode() + (this.brandId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductInfo(brandId=");
        sb2.append(this.brandId);
        sb2.append(", garmentSku=");
        return androidx.activity.b.h(sb2, this.garmentSku, ')');
    }
}
