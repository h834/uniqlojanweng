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
public final class CmsImagePlusTextItem extends CmsItem {

    @b("children")
    @NotNull
    private final List<CmsImageItem> children;

    @b("description")
    private final String description;

    @b("gaCategory")
    private final String gaCategory;

    @b("gaLabel")
    private final String gaLabel;

    @b("head")
    private final String head;

    @b("headColor")
    private final String headColor;

    @b("link")
    private final String link;

    @b("title")
    private final String title;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmsImagePlusTextItem(String str, String str2, String str3, String str4, String str5, @NotNull List<CmsImageItem> children, String str6, String str7) {
        super(LayoutType.CMS_IMAGE_PLUS_TEXT);
        Intrinsics.checkNotNullParameter(children, "children");
        this.head = str;
        this.headColor = str2;
        this.link = str3;
        this.title = str4;
        this.description = str5;
        this.children = children;
        this.gaCategory = str6;
        this.gaLabel = str7;
    }

    public static /* synthetic */ CmsImagePlusTextItem copy$default(CmsImagePlusTextItem cmsImagePlusTextItem, String str, String str2, String str3, String str4, String str5, List list, String str6, String str7, int i10, Object obj) {
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        List list2;
        String str13;
        String str14;
        if ((i10 & 1) != 0) {
            str8 = cmsImagePlusTextItem.head;
        } else {
            str8 = str;
        }
        if ((i10 & 2) != 0) {
            str9 = cmsImagePlusTextItem.headColor;
        } else {
            str9 = str2;
        }
        if ((i10 & 4) != 0) {
            str10 = cmsImagePlusTextItem.link;
        } else {
            str10 = str3;
        }
        if ((i10 & 8) != 0) {
            str11 = cmsImagePlusTextItem.title;
        } else {
            str11 = str4;
        }
        if ((i10 & 16) != 0) {
            str12 = cmsImagePlusTextItem.description;
        } else {
            str12 = str5;
        }
        if ((i10 & 32) != 0) {
            list2 = cmsImagePlusTextItem.children;
        } else {
            list2 = list;
        }
        if ((i10 & 64) != 0) {
            str13 = cmsImagePlusTextItem.gaCategory;
        } else {
            str13 = str6;
        }
        if ((i10 & 128) != 0) {
            str14 = cmsImagePlusTextItem.gaLabel;
        } else {
            str14 = str7;
        }
        return cmsImagePlusTextItem.copy(str8, str9, str10, str11, str12, list2, str13, str14);
    }

    public final String component1() {
        return this.head;
    }

    public final String component2() {
        return this.headColor;
    }

    public final String component3() {
        return this.link;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.description;
    }

    @NotNull
    public final List<CmsImageItem> component6() {
        return this.children;
    }

    public final String component7() {
        return this.gaCategory;
    }

    public final String component8() {
        return this.gaLabel;
    }

    @NotNull
    public final CmsImagePlusTextItem copy(String str, String str2, String str3, String str4, String str5, @NotNull List<CmsImageItem> children, String str6, String str7) {
        Intrinsics.checkNotNullParameter(children, "children");
        return new CmsImagePlusTextItem(str, str2, str3, str4, str5, children, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsImagePlusTextItem)) {
            return false;
        }
        CmsImagePlusTextItem cmsImagePlusTextItem = (CmsImagePlusTextItem) obj;
        if (Intrinsics.a(this.head, cmsImagePlusTextItem.head) && Intrinsics.a(this.headColor, cmsImagePlusTextItem.headColor) && Intrinsics.a(this.link, cmsImagePlusTextItem.link) && Intrinsics.a(this.title, cmsImagePlusTextItem.title) && Intrinsics.a(this.description, cmsImagePlusTextItem.description) && Intrinsics.a(this.children, cmsImagePlusTextItem.children) && Intrinsics.a(this.gaCategory, cmsImagePlusTextItem.gaCategory) && Intrinsics.a(this.gaLabel, cmsImagePlusTextItem.gaLabel)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<CmsImageItem> getChildren() {
        return this.children;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getGaCategory() {
        return this.gaCategory;
    }

    public final String getGaLabel() {
        return this.gaLabel;
    }

    public final String getHead() {
        return this.head;
    }

    public final String getHeadColor() {
        return this.headColor;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        String str = this.head;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.headColor;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.link;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.title;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.description;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int c10 = p.c(this.children, (i14 + hashCode5) * 31, 31);
        String str6 = this.gaCategory;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i15 = (c10 + hashCode6) * 31;
        String str7 = this.gaLabel;
        if (str7 != null) {
            i10 = str7.hashCode();
        }
        return i15 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsImagePlusTextItem(head=");
        sb2.append(this.head);
        sb2.append(", headColor=");
        sb2.append(this.headColor);
        sb2.append(", link=");
        sb2.append(this.link);
        sb2.append(", title=");
        sb2.append(this.title);
        sb2.append(", description=");
        sb2.append(this.description);
        sb2.append(", children=");
        sb2.append(this.children);
        sb2.append(", gaCategory=");
        sb2.append(this.gaCategory);
        sb2.append(", gaLabel=");
        return androidx.activity.b.h(sb2, this.gaLabel, ')');
    }
}
