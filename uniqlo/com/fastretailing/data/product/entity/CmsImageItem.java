package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsImageItem extends CmsItem {

    @b("gaCategory")
    private final String gaCategory;

    @b("gaLabel")
    private final String gaLabel;

    @b("smallMediumImageUrl")
    private final String imageUrl;

    public CmsImageItem(String str, String str2, String str3) {
        super(LayoutType.CMS_IMAGE);
        this.imageUrl = str;
        this.gaCategory = str2;
        this.gaLabel = str3;
    }

    public static /* synthetic */ CmsImageItem copy$default(CmsImageItem cmsImageItem, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cmsImageItem.imageUrl;
        }
        if ((i10 & 2) != 0) {
            str2 = cmsImageItem.gaCategory;
        }
        if ((i10 & 4) != 0) {
            str3 = cmsImageItem.gaLabel;
        }
        return cmsImageItem.copy(str, str2, str3);
    }

    public final String component1() {
        return this.imageUrl;
    }

    public final String component2() {
        return this.gaCategory;
    }

    public final String component3() {
        return this.gaLabel;
    }

    @NotNull
    public final CmsImageItem copy(String str, String str2, String str3) {
        return new CmsImageItem(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsImageItem)) {
            return false;
        }
        CmsImageItem cmsImageItem = (CmsImageItem) obj;
        if (Intrinsics.a(this.imageUrl, cmsImageItem.imageUrl) && Intrinsics.a(this.gaCategory, cmsImageItem.gaCategory) && Intrinsics.a(this.gaLabel, cmsImageItem.gaLabel)) {
            return true;
        }
        return false;
    }

    public final String getGaCategory() {
        return this.gaCategory;
    }

    public final String getGaLabel() {
        return this.gaLabel;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.imageUrl;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.gaCategory;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.gaLabel;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsImageItem(imageUrl=");
        sb2.append(this.imageUrl);
        sb2.append(", gaCategory=");
        sb2.append(this.gaCategory);
        sb2.append(", gaLabel=");
        return androidx.activity.b.h(sb2, this.gaLabel, ')');
    }
}
