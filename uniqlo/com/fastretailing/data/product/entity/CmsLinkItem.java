package com.fastretailing.data.product.entity;

import a2.p;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsLinkItem extends CmsItem {

    @b("children")
    @NotNull
    private final List<CmsImageItem> children;

    @b("gaCategory")
    private final String gaCategory;

    @b("gaLabel")
    private final String gaLabel;

    @b("url")
    private final String url;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmsLinkItem(String str, @NotNull List<CmsImageItem> children, String str2, String str3) {
        super(LayoutType.CMS_LINK);
        Intrinsics.checkNotNullParameter(children, "children");
        this.url = str;
        this.children = children;
        this.gaCategory = str2;
        this.gaLabel = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsLinkItem copy$default(CmsLinkItem cmsLinkItem, String str, List list, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cmsLinkItem.url;
        }
        if ((i10 & 2) != 0) {
            list = cmsLinkItem.children;
        }
        if ((i10 & 4) != 0) {
            str2 = cmsLinkItem.gaCategory;
        }
        if ((i10 & 8) != 0) {
            str3 = cmsLinkItem.gaLabel;
        }
        return cmsLinkItem.copy(str, list, str2, str3);
    }

    public final String component1() {
        return this.url;
    }

    @NotNull
    public final List<CmsImageItem> component2() {
        return this.children;
    }

    public final String component3() {
        return this.gaCategory;
    }

    public final String component4() {
        return this.gaLabel;
    }

    @NotNull
    public final CmsLinkItem copy(String str, @NotNull List<CmsImageItem> children, String str2, String str3) {
        Intrinsics.checkNotNullParameter(children, "children");
        return new CmsLinkItem(str, children, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsLinkItem)) {
            return false;
        }
        CmsLinkItem cmsLinkItem = (CmsLinkItem) obj;
        if (Intrinsics.a(this.url, cmsLinkItem.url) && Intrinsics.a(this.children, cmsLinkItem.children) && Intrinsics.a(this.gaCategory, cmsLinkItem.gaCategory) && Intrinsics.a(this.gaLabel, cmsLinkItem.gaLabel)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<CmsImageItem> getChildren() {
        return this.children;
    }

    public final String getGaCategory() {
        return this.gaCategory;
    }

    public final String getGaLabel() {
        return this.gaLabel;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.url;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int c10 = p.c(this.children, hashCode * 31, 31);
        String str2 = this.gaCategory;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (c10 + hashCode2) * 31;
        String str3 = this.gaLabel;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsLinkItem(url=");
        sb2.append(this.url);
        sb2.append(", children=");
        sb2.append(this.children);
        sb2.append(", gaCategory=");
        sb2.append(this.gaCategory);
        sb2.append(", gaLabel=");
        return androidx.activity.b.h(sb2, this.gaLabel, ')');
    }
}
