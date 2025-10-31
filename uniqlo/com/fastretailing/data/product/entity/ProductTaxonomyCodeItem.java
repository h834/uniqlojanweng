package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductTaxonomyCodeItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductTaxonomyCodeItem implements ProductTaxonomyCodeItemBase {

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final int f8015id;

    @b("key")
    private final String key;

    @b("name")
    private final String name;

    public ProductTaxonomyCodeItem(int i10, String str, String str2) {
        this.f8015id = i10;
        this.name = str;
        this.key = str2;
    }

    public static /* synthetic */ ProductTaxonomyCodeItem copy$default(ProductTaxonomyCodeItem productTaxonomyCodeItem, int i10, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = productTaxonomyCodeItem.f8015id;
        }
        if ((i11 & 2) != 0) {
            str = productTaxonomyCodeItem.name;
        }
        if ((i11 & 4) != 0) {
            str2 = productTaxonomyCodeItem.key;
        }
        return productTaxonomyCodeItem.copy(i10, str, str2);
    }

    public final int component1() {
        return this.f8015id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.key;
    }

    @NotNull
    public final ProductTaxonomyCodeItem copy(int i10, String str, String str2) {
        return new ProductTaxonomyCodeItem(i10, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductTaxonomyCodeItem)) {
            return false;
        }
        ProductTaxonomyCodeItem productTaxonomyCodeItem = (ProductTaxonomyCodeItem) obj;
        if (this.f8015id == productTaxonomyCodeItem.f8015id && Intrinsics.a(this.name, productTaxonomyCodeItem.name) && Intrinsics.a(this.key, productTaxonomyCodeItem.key)) {
            return true;
        }
        return false;
    }

    @Override // com.fastretailing.data.product.entity.ProductTaxonomyCodeItemBase
    public int getId() {
        return this.f8015id;
    }

    public final String getKey() {
        return this.key;
    }

    @Override // com.fastretailing.data.product.entity.ProductTaxonomyCodeItemBase
    public String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.f8015id) * 31;
        String str = this.name;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode2 + hashCode) * 31;
        String str2 = this.key;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductTaxonomyCodeItem(id=");
        sb2.append(this.f8015id);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", key=");
        return androidx.activity.b.h(sb2, this.key, ')');
    }
}
