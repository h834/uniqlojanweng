package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsProductCollectionItem extends CmsItem {

    @b("gaCategory")
    @NotNull
    private final String gaCategory;

    @b("productIds")
    private final ProductIds productIds;

    @b("type")
    private final String type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmsProductCollectionItem(String str, ProductIds productIds, @NotNull String gaCategory) {
        super(LayoutType.CMS_PRODUCT_COLLECTION);
        Intrinsics.checkNotNullParameter(gaCategory, "gaCategory");
        this.type = str;
        this.productIds = productIds;
        this.gaCategory = gaCategory;
    }

    public static /* synthetic */ CmsProductCollectionItem copy$default(CmsProductCollectionItem cmsProductCollectionItem, String str, ProductIds productIds, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cmsProductCollectionItem.type;
        }
        if ((i10 & 2) != 0) {
            productIds = cmsProductCollectionItem.productIds;
        }
        if ((i10 & 4) != 0) {
            str2 = cmsProductCollectionItem.gaCategory;
        }
        return cmsProductCollectionItem.copy(str, productIds, str2);
    }

    public final String component1() {
        return this.type;
    }

    public final ProductIds component2() {
        return this.productIds;
    }

    @NotNull
    public final String component3() {
        return this.gaCategory;
    }

    @NotNull
    public final CmsProductCollectionItem copy(String str, ProductIds productIds, @NotNull String gaCategory) {
        Intrinsics.checkNotNullParameter(gaCategory, "gaCategory");
        return new CmsProductCollectionItem(str, productIds, gaCategory);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsProductCollectionItem)) {
            return false;
        }
        CmsProductCollectionItem cmsProductCollectionItem = (CmsProductCollectionItem) obj;
        if (Intrinsics.a(this.type, cmsProductCollectionItem.type) && Intrinsics.a(this.productIds, cmsProductCollectionItem.productIds) && Intrinsics.a(this.gaCategory, cmsProductCollectionItem.gaCategory)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getGaCategory() {
        return this.gaCategory;
    }

    public final ProductIds getProductIds() {
        return this.productIds;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        String str = this.type;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        ProductIds productIds = this.productIds;
        if (productIds != null) {
            i10 = productIds.hashCode();
        }
        return this.gaCategory.hashCode() + ((i11 + i10) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsProductCollectionItem(type=");
        sb2.append(this.type);
        sb2.append(", productIds=");
        sb2.append(this.productIds);
        sb2.append(", gaCategory=");
        return androidx.activity.b.h(sb2, this.gaCategory, ')');
    }
}
