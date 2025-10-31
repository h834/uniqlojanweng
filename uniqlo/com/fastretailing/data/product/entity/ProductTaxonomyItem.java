package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductTaxonomyItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductTaxonomyItem implements ProductTaxonomyCodeItemBase {

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final int f8017id;

    @b("key")
    private final String key;

    @b("name")
    private final String name;

    @b("parents")
    private final List<ProductTaxonomyCodeItem> parents;

    public ProductTaxonomyItem(int i10, String str, String str2, List<ProductTaxonomyCodeItem> list) {
        this.f8017id = i10;
        this.name = str;
        this.key = str2;
        this.parents = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductTaxonomyItem copy$default(ProductTaxonomyItem productTaxonomyItem, int i10, String str, String str2, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = productTaxonomyItem.f8017id;
        }
        if ((i11 & 2) != 0) {
            str = productTaxonomyItem.name;
        }
        if ((i11 & 4) != 0) {
            str2 = productTaxonomyItem.key;
        }
        if ((i11 & 8) != 0) {
            list = productTaxonomyItem.parents;
        }
        return productTaxonomyItem.copy(i10, str, str2, list);
    }

    public final int component1() {
        return this.f8017id;
    }

    public final String component2() {
        return this.name;
    }

    public final String component3() {
        return this.key;
    }

    public final List<ProductTaxonomyCodeItem> component4() {
        return this.parents;
    }

    @NotNull
    public final ProductTaxonomyItem copy(int i10, String str, String str2, List<ProductTaxonomyCodeItem> list) {
        return new ProductTaxonomyItem(i10, str, str2, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductTaxonomyItem)) {
            return false;
        }
        ProductTaxonomyItem productTaxonomyItem = (ProductTaxonomyItem) obj;
        if (this.f8017id == productTaxonomyItem.f8017id && Intrinsics.a(this.name, productTaxonomyItem.name) && Intrinsics.a(this.key, productTaxonomyItem.key) && Intrinsics.a(this.parents, productTaxonomyItem.parents)) {
            return true;
        }
        return false;
    }

    @Override // com.fastretailing.data.product.entity.ProductTaxonomyCodeItemBase
    public int getId() {
        return this.f8017id;
    }

    public final String getKey() {
        return this.key;
    }

    @Override // com.fastretailing.data.product.entity.ProductTaxonomyCodeItemBase
    public String getName() {
        return this.name;
    }

    public final List<ProductTaxonomyCodeItem> getParents() {
        return this.parents;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = Integer.hashCode(this.f8017id) * 31;
        String str = this.name;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode3 + hashCode) * 31;
        String str2 = this.key;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<ProductTaxonomyCodeItem> list = this.parents;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductTaxonomyItem(id=");
        sb2.append(this.f8017id);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", key=");
        sb2.append(this.key);
        sb2.append(", parents=");
        return x.j(sb2, this.parents, ')');
    }
}
