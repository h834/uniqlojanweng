package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductTaxonomyResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductTaxonomyResult {

    @b("categories")
    private final List<ProductTaxonomyItem> categories;

    @b("classes")
    private final List<ProductTaxonomyItem> classes;

    @b("genders")
    private final List<ProductTaxonomyGenderItem> genders;

    @b("subcategories")
    private final List<ProductTaxonomyItem> subcategories;

    public ProductTaxonomyResult(List<ProductTaxonomyGenderItem> list, List<ProductTaxonomyItem> list2, List<ProductTaxonomyItem> list3, List<ProductTaxonomyItem> list4) {
        this.genders = list;
        this.classes = list2;
        this.categories = list3;
        this.subcategories = list4;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductTaxonomyResult copy$default(ProductTaxonomyResult productTaxonomyResult, List list, List list2, List list3, List list4, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = productTaxonomyResult.genders;
        }
        if ((i10 & 2) != 0) {
            list2 = productTaxonomyResult.classes;
        }
        if ((i10 & 4) != 0) {
            list3 = productTaxonomyResult.categories;
        }
        if ((i10 & 8) != 0) {
            list4 = productTaxonomyResult.subcategories;
        }
        return productTaxonomyResult.copy(list, list2, list3, list4);
    }

    public final List<ProductTaxonomyGenderItem> component1() {
        return this.genders;
    }

    public final List<ProductTaxonomyItem> component2() {
        return this.classes;
    }

    public final List<ProductTaxonomyItem> component3() {
        return this.categories;
    }

    public final List<ProductTaxonomyItem> component4() {
        return this.subcategories;
    }

    @NotNull
    public final ProductTaxonomyResult copy(List<ProductTaxonomyGenderItem> list, List<ProductTaxonomyItem> list2, List<ProductTaxonomyItem> list3, List<ProductTaxonomyItem> list4) {
        return new ProductTaxonomyResult(list, list2, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductTaxonomyResult)) {
            return false;
        }
        ProductTaxonomyResult productTaxonomyResult = (ProductTaxonomyResult) obj;
        if (Intrinsics.a(this.genders, productTaxonomyResult.genders) && Intrinsics.a(this.classes, productTaxonomyResult.classes) && Intrinsics.a(this.categories, productTaxonomyResult.categories) && Intrinsics.a(this.subcategories, productTaxonomyResult.subcategories)) {
            return true;
        }
        return false;
    }

    public final List<ProductTaxonomyItem> getCategories() {
        return this.categories;
    }

    public final List<ProductTaxonomyItem> getClasses() {
        return this.classes;
    }

    public final List<ProductTaxonomyGenderItem> getGenders() {
        return this.genders;
    }

    public final List<ProductTaxonomyItem> getSubcategories() {
        return this.subcategories;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        List<ProductTaxonomyGenderItem> list = this.genders;
        int i10 = 0;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        List<ProductTaxonomyItem> list2 = this.classes;
        if (list2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<ProductTaxonomyItem> list3 = this.categories;
        if (list3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = list3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        List<ProductTaxonomyItem> list4 = this.subcategories;
        if (list4 != null) {
            i10 = list4.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductTaxonomyResult(genders=");
        sb2.append(this.genders);
        sb2.append(", classes=");
        sb2.append(this.classes);
        sb2.append(", categories=");
        sb2.append(this.categories);
        sb2.append(", subcategories=");
        return x.j(sb2, this.subcategories, ')');
    }
}
