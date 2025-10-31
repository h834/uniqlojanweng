package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsImagePlusTextCollectionItem extends CmsItem {

    @b("items")
    @NotNull
    private final List<CmsItem> items;

    @b("layout")
    @NotNull
    private final String layout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CmsImagePlusTextCollectionItem(@NotNull String layout, @NotNull List<? extends CmsItem> items) {
        super(LayoutType.CMS_IMAGE_PLUS_TEXT_COLLECTION);
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(items, "items");
        this.layout = layout;
        this.items = items;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsImagePlusTextCollectionItem copy$default(CmsImagePlusTextCollectionItem cmsImagePlusTextCollectionItem, String str, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cmsImagePlusTextCollectionItem.layout;
        }
        if ((i10 & 2) != 0) {
            list = cmsImagePlusTextCollectionItem.items;
        }
        return cmsImagePlusTextCollectionItem.copy(str, list);
    }

    @NotNull
    public final String component1() {
        return this.layout;
    }

    @NotNull
    public final List<CmsItem> component2() {
        return this.items;
    }

    @NotNull
    public final CmsImagePlusTextCollectionItem copy(@NotNull String layout, @NotNull List<? extends CmsItem> items) {
        Intrinsics.checkNotNullParameter(layout, "layout");
        Intrinsics.checkNotNullParameter(items, "items");
        return new CmsImagePlusTextCollectionItem(layout, items);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsImagePlusTextCollectionItem)) {
            return false;
        }
        CmsImagePlusTextCollectionItem cmsImagePlusTextCollectionItem = (CmsImagePlusTextCollectionItem) obj;
        if (Intrinsics.a(this.layout, cmsImagePlusTextCollectionItem.layout) && Intrinsics.a(this.items, cmsImagePlusTextCollectionItem.items)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<CmsItem> getItems() {
        return this.items;
    }

    @NotNull
    public final String getLayout() {
        return this.layout;
    }

    public int hashCode() {
        return this.items.hashCode() + (this.layout.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsImagePlusTextCollectionItem(layout=");
        sb2.append(this.layout);
        sb2.append(", items=");
        return x.j(sb2, this.items, ')');
    }
}
