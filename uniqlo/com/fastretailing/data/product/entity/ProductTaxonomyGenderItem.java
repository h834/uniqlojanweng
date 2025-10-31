package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductTaxonomyGenderItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductTaxonomyGenderItem implements ProductTaxonomyCodeItemBase {

    @b("genderKey")
    private final String genderKey;

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final int f8016id;

    @b("name")
    private final String name;

    public ProductTaxonomyGenderItem(int i10, String str, String str2) {
        this.f8016id = i10;
        this.name = str;
        this.genderKey = str2;
    }

    public static /* synthetic */ ProductTaxonomyGenderItem copy$default(ProductTaxonomyGenderItem productTaxonomyGenderItem, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = productTaxonomyGenderItem.f8016id;
        }
        if ((i11 & 2) != 0) {
            str = productTaxonomyGenderItem.name;
        }
        if ((i11 & 4) != 0) {
            str2 = productTaxonomyGenderItem.genderKey;
        }
        return productTaxonomyGenderItem.copy(i10, str, str2);
    }

    public final int component1() {
        return this.f8016id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.genderKey;
    }

    @NotNull
    public final ProductTaxonomyGenderItem copy(int i10, String str, String str2) {
        return new ProductTaxonomyGenderItem(i10, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductTaxonomyGenderItem)) {
            return false;
        }
        ProductTaxonomyGenderItem productTaxonomyGenderItem = (ProductTaxonomyGenderItem) obj;
        if (this.f8016id == productTaxonomyGenderItem.f8016id && Intrinsics.a(this.name, productTaxonomyGenderItem.name) && Intrinsics.a(this.genderKey, productTaxonomyGenderItem.genderKey)) {
            return true;
        }
        return false;
    }

    public final String getGenderKey() {
        return this.genderKey;
    }

    @Override // com.fastretailing.data.product.entity.ProductTaxonomyCodeItemBase
    public int getId() {
        return this.f8016id;
    }

    @Override // com.fastretailing.data.product.entity.ProductTaxonomyCodeItemBase
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.f8016id) * 31;
        String str = this.name;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode2 + hashCode) * 31;
        String str2 = this.genderKey;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductTaxonomyGenderItem(id=");
        sb2.append(this.f8016id);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", genderKey=");
        return androidx.activity.b.h(sb2, this.genderKey, ')');
    }
}
