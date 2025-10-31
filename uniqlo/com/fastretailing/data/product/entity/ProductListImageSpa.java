package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import java.util.Map;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListImageSpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductListImageSpa {

    @b("chip")
    @NotNull
    private final Map<String, String> chip;

    @b("features")
    @NotNull
    private final Map<String, String> features;

    @b("main")
    @NotNull
    private final Map<String, ProductImageSpa> main;

    @b("sub")
    private final List<ProductImageSpa> sub;

    public ProductListImageSpa(@NotNull Map<String, ProductImageSpa> main, @NotNull Map<String, String> chip, @NotNull Map<String, String> features, List<ProductImageSpa> list) {
        Intrinsics.checkNotNullParameter(main, "main");
        Intrinsics.checkNotNullParameter(chip, "chip");
        Intrinsics.checkNotNullParameter(features, "features");
        this.main = main;
        this.chip = chip;
        this.features = features;
        this.sub = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductListImageSpa copy$default(ProductListImageSpa productListImageSpa, Map map, Map map2, Map map3, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = productListImageSpa.main;
        }
        if ((i10 & 2) != 0) {
            map2 = productListImageSpa.chip;
        }
        if ((i10 & 4) != 0) {
            map3 = productListImageSpa.features;
        }
        if ((i10 & 8) != 0) {
            list = productListImageSpa.sub;
        }
        return productListImageSpa.copy(map, map2, map3, list);
    }

    @NotNull
    public final Map<String, ProductImageSpa> component1() {
        return this.main;
    }

    @NotNull
    public final Map<String, String> component2() {
        return this.chip;
    }

    @NotNull
    public final Map<String, String> component3() {
        return this.features;
    }

    public final List<ProductImageSpa> component4() {
        return this.sub;
    }

    @NotNull
    public final ProductListImageSpa copy(@NotNull Map<String, ProductImageSpa> main, @NotNull Map<String, String> chip, @NotNull Map<String, String> features, List<ProductImageSpa> list) {
        Intrinsics.checkNotNullParameter(main, "main");
        Intrinsics.checkNotNullParameter(chip, "chip");
        Intrinsics.checkNotNullParameter(features, "features");
        return new ProductListImageSpa(main, chip, features, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductListImageSpa)) {
            return false;
        }
        ProductListImageSpa productListImageSpa = (ProductListImageSpa) obj;
        if (Intrinsics.a(this.main, productListImageSpa.main) && Intrinsics.a(this.chip, productListImageSpa.chip) && Intrinsics.a(this.features, productListImageSpa.features) && Intrinsics.a(this.sub, productListImageSpa.sub)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final Map<String, String> getChip() {
        return this.chip;
    }

    @NotNull
    public final Map<String, String> getFeatures() {
        return this.features;
    }

    @NotNull
    public final Map<String, ProductImageSpa> getMain() {
        return this.main;
    }

    public final List<ProductImageSpa> getSub() {
        return this.sub;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (this.features.hashCode() + ((this.chip.hashCode() + (this.main.hashCode() * 31)) * 31)) * 31;
        List<ProductImageSpa> list = this.sub;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductListImageSpa(main=");
        sb2.append(this.main);
        sb2.append(", chip=");
        sb2.append(this.chip);
        sb2.append(", features=");
        sb2.append(this.features);
        sb2.append(", sub=");
        return x.j(sb2, this.sub, ')');
    }
}
