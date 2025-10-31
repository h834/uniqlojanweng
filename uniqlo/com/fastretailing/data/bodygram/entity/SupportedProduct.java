package com.fastretailing.data.bodygram.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GarmentSupportResponse.kt */
@Metadata
/* loaded from: classes.dex */
public final class SupportedProduct {

    @b("brandId")
    @NotNull
    private final String brandId;

    @b("garmentSku")
    @NotNull
    private final String productSku;

    public SupportedProduct(@NotNull String brandId, @NotNull String productSku) {
        Intrinsics.checkNotNullParameter(brandId, "brandId");
        Intrinsics.checkNotNullParameter(productSku, "productSku");
        this.brandId = brandId;
        this.productSku = productSku;
    }

    public static /* synthetic */ SupportedProduct copy$default(SupportedProduct supportedProduct, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = supportedProduct.brandId;
        }
        if ((i10 & 2) != 0) {
            str2 = supportedProduct.productSku;
        }
        return supportedProduct.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.brandId;
    }

    @NotNull
    public final String component2() {
        return this.productSku;
    }

    @NotNull
    public final SupportedProduct copy(@NotNull String brandId, @NotNull String productSku) {
        Intrinsics.checkNotNullParameter(brandId, "brandId");
        Intrinsics.checkNotNullParameter(productSku, "productSku");
        return new SupportedProduct(brandId, productSku);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SupportedProduct)) {
            return false;
        }
        SupportedProduct supportedProduct = (SupportedProduct) obj;
        if (Intrinsics.a(this.brandId, supportedProduct.brandId) && Intrinsics.a(this.productSku, supportedProduct.productSku)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getBrandId() {
        return this.brandId;
    }

    @NotNull
    public final String getProductSku() {
        return this.productSku;
    }

    public int hashCode() {
        return this.productSku.hashCode() + (this.brandId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SupportedProduct(brandId=");
        sb2.append(this.brandId);
        sb2.append(", productSku=");
        return androidx.activity.b.h(sb2, this.productSku, ')');
    }
}
