package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import java.util.Map;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductImagesSpa {

    @b("chip")
    private final Map<String, String> chip;

    @b("features")
    private final Map<String, String> feature;

    @b("main")
    private final Map<String, ProductImageSpa> main;

    @b("sub")
    private final List<ProductImageSpa> sub;

    public ProductImagesSpa(Map<String, ProductImageSpa> map, Map<String, String> map2, Map<String, String> map3, List<ProductImageSpa> list) {
        this.main = map;
        this.chip = map2;
        this.feature = map3;
        this.sub = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductImagesSpa copy$default(ProductImagesSpa productImagesSpa, Map map, Map map2, Map map3, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = productImagesSpa.main;
        }
        if ((i10 & 2) != 0) {
            map2 = productImagesSpa.chip;
        }
        if ((i10 & 4) != 0) {
            map3 = productImagesSpa.feature;
        }
        if ((i10 & 8) != 0) {
            list = productImagesSpa.sub;
        }
        return productImagesSpa.copy(map, map2, map3, list);
    }

    public final Map<String, ProductImageSpa> component1() {
        return this.main;
    }

    public final Map<String, String> component2() {
        return this.chip;
    }

    public final Map<String, String> component3() {
        return this.feature;
    }

    public final List<ProductImageSpa> component4() {
        return this.sub;
    }

    @NotNull
    public final ProductImagesSpa copy(Map<String, ProductImageSpa> map, Map<String, String> map2, Map<String, String> map3, List<ProductImageSpa> list) {
        return new ProductImagesSpa(map, map2, map3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductImagesSpa)) {
            return false;
        }
        ProductImagesSpa productImagesSpa = (ProductImagesSpa) obj;
        if (Intrinsics.a(this.main, productImagesSpa.main) && Intrinsics.a(this.chip, productImagesSpa.chip) && Intrinsics.a(this.feature, productImagesSpa.feature) && Intrinsics.a(this.sub, productImagesSpa.sub)) {
            return true;
        }
        return false;
    }

    public final Map<String, String> getChip() {
        return this.chip;
    }

    public final Map<String, String> getFeature() {
        return this.feature;
    }

    public final Map<String, ProductImageSpa> getMain() {
        return this.main;
    }

    public final List<ProductImageSpa> getSub() {
        return this.sub;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        Map<String, ProductImageSpa> map = this.main;
        int i10 = 0;
        if (map == null) {
            hashCode = 0;
        } else {
            hashCode = map.hashCode();
        }
        int i11 = hashCode * 31;
        Map<String, String> map2 = this.chip;
        if (map2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = map2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Map<String, String> map3 = this.feature;
        if (map3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = map3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        List<ProductImageSpa> list = this.sub;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductImagesSpa(main=");
        sb2.append(this.main);
        sb2.append(", chip=");
        sb2.append(this.chip);
        sb2.append(", feature=");
        sb2.append(this.feature);
        sb2.append(", sub=");
        return x.j(sb2, this.sub, ')');
    }
}
