package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListImage.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductListImage {

    @b("chip")
    private final List<ProductImage> chip;

    @b("features")
    private List<FeatureImage> features;

    @b("main")
    private final List<ProductImage> main;

    public ProductListImage(List<ProductImage> list, List<ProductImage> list2, List<FeatureImage> list3) {
        this.main = list;
        this.chip = list2;
        this.features = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductListImage copy$default(ProductListImage productListImage, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = productListImage.main;
        }
        if ((i10 & 2) != 0) {
            list2 = productListImage.chip;
        }
        if ((i10 & 4) != 0) {
            list3 = productListImage.features;
        }
        return productListImage.copy(list, list2, list3);
    }

    public final List<ProductImage> component1() {
        return this.main;
    }

    public final List<ProductImage> component2() {
        return this.chip;
    }

    public final List<FeatureImage> component3() {
        return this.features;
    }

    @NotNull
    public final ProductListImage copy(List<ProductImage> list, List<ProductImage> list2, List<FeatureImage> list3) {
        return new ProductListImage(list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductListImage)) {
            return false;
        }
        ProductListImage productListImage = (ProductListImage) obj;
        if (Intrinsics.a(this.main, productListImage.main) && Intrinsics.a(this.chip, productListImage.chip) && Intrinsics.a(this.features, productListImage.features)) {
            return true;
        }
        return false;
    }

    public final List<ProductImage> getChip() {
        return this.chip;
    }

    public final List<FeatureImage> getFeatures() {
        return this.features;
    }

    public final List<ProductImage> getMain() {
        return this.main;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        List<ProductImage> list = this.main;
        int i10 = 0;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        List<ProductImage> list2 = this.chip;
        if (list2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<FeatureImage> list3 = this.features;
        if (list3 != null) {
            i10 = list3.hashCode();
        }
        return i12 + i10;
    }

    public final void setFeatures(List<FeatureImage> list) {
        this.features = list;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductListImage(main=");
        sb2.append(this.main);
        sb2.append(", chip=");
        sb2.append(this.chip);
        sb2.append(", features=");
        return x.j(sb2, this.features, ')');
    }
}
