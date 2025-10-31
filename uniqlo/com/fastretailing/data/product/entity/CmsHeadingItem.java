package com.fastretailing.data.product.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsHeadingItem extends CmsItem {

    @b("align")
    private final String align;

    @b("color")
    private final String color;

    @b("content")
    private final String content;

    @b("gaCategory")
    @NotNull
    private final String gaCategory;

    @b("gaLabel")
    @NotNull
    private final String gaLabel;

    @b("htmlTag")
    private final String htmlTag;

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    private final String f8004id;

    @b("margins")
    private final String margins;

    @b("subContent")
    private final String subContent;

    @b("type")
    private final String type;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmsHeadingItem(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, @NotNull String gaCategory, @NotNull String gaLabel) {
        super(LayoutType.CMS_HEADING);
        Intrinsics.checkNotNullParameter(gaCategory, "gaCategory");
        Intrinsics.checkNotNullParameter(gaLabel, "gaLabel");
        this.content = str;
        this.subContent = str2;
        this.type = str3;
        this.htmlTag = str4;
        this.align = str5;
        this.color = str6;
        this.f8004id = str7;
        this.margins = str8;
        this.gaCategory = gaCategory;
        this.gaLabel = gaLabel;
    }

    public static /* synthetic */ CmsHeadingItem copy$default(CmsHeadingItem cmsHeadingItem, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, int i10, Object obj) {
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        if ((i10 & 1) != 0) {
            str11 = cmsHeadingItem.content;
        } else {
            str11 = str;
        }
        if ((i10 & 2) != 0) {
            str12 = cmsHeadingItem.subContent;
        } else {
            str12 = str2;
        }
        if ((i10 & 4) != 0) {
            str13 = cmsHeadingItem.type;
        } else {
            str13 = str3;
        }
        if ((i10 & 8) != 0) {
            str14 = cmsHeadingItem.htmlTag;
        } else {
            str14 = str4;
        }
        if ((i10 & 16) != 0) {
            str15 = cmsHeadingItem.align;
        } else {
            str15 = str5;
        }
        if ((i10 & 32) != 0) {
            str16 = cmsHeadingItem.color;
        } else {
            str16 = str6;
        }
        if ((i10 & 64) != 0) {
            str17 = cmsHeadingItem.f8004id;
        } else {
            str17 = str7;
        }
        if ((i10 & 128) != 0) {
            str18 = cmsHeadingItem.margins;
        } else {
            str18 = str8;
        }
        if ((i10 & 256) != 0) {
            str19 = cmsHeadingItem.gaCategory;
        } else {
            str19 = str9;
        }
        if ((i10 & 512) != 0) {
            str20 = cmsHeadingItem.gaLabel;
        } else {
            str20 = str10;
        }
        return cmsHeadingItem.copy(str11, str12, str13, str14, str15, str16, str17, str18, str19, str20);
    }

    public final String component1() {
        return this.content;
    }

    @NotNull
    public final String component10() {
        return this.gaLabel;
    }

    public final String component2() {
        return this.subContent;
    }

    public final String component3() {
        return this.type;
    }

    public final String component4() {
        return this.htmlTag;
    }

    public final String component5() {
        return this.align;
    }

    public final String component6() {
        return this.color;
    }

    public final String component7() {
        return this.f8004id;
    }

    public final String component8() {
        return this.margins;
    }

    @NotNull
    public final String component9() {
        return this.gaCategory;
    }

    @NotNull
    public final CmsHeadingItem copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, @NotNull String gaCategory, @NotNull String gaLabel) {
        Intrinsics.checkNotNullParameter(gaCategory, "gaCategory");
        Intrinsics.checkNotNullParameter(gaLabel, "gaLabel");
        return new CmsHeadingItem(str, str2, str3, str4, str5, str6, str7, str8, gaCategory, gaLabel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsHeadingItem)) {
            return false;
        }
        CmsHeadingItem cmsHeadingItem = (CmsHeadingItem) obj;
        if (Intrinsics.a(this.content, cmsHeadingItem.content) && Intrinsics.a(this.subContent, cmsHeadingItem.subContent) && Intrinsics.a(this.type, cmsHeadingItem.type) && Intrinsics.a(this.htmlTag, cmsHeadingItem.htmlTag) && Intrinsics.a(this.align, cmsHeadingItem.align) && Intrinsics.a(this.color, cmsHeadingItem.color) && Intrinsics.a(this.f8004id, cmsHeadingItem.f8004id) && Intrinsics.a(this.margins, cmsHeadingItem.margins) && Intrinsics.a(this.gaCategory, cmsHeadingItem.gaCategory) && Intrinsics.a(this.gaLabel, cmsHeadingItem.gaLabel)) {
            return true;
        }
        return false;
    }

    public final String getAlign() {
        return this.align;
    }

    public final String getColor() {
        return this.color;
    }

    public final String getContent() {
        return this.content;
    }

    @NotNull
    public final String getGaCategory() {
        return this.gaCategory;
    }

    @NotNull
    public final String getGaLabel() {
        return this.gaLabel;
    }

    public final String getHtmlTag() {
        return this.htmlTag;
    }

    public final String getId() {
        return this.f8004id;
    }

    public final String getMargins() {
        return this.margins;
    }

    public final String getSubContent() {
        return this.subContent;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        String str = this.content;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.subContent;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.type;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.htmlTag;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.align;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.color;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str7 = this.f8004id;
        if (str7 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str7.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str8 = this.margins;
        if (str8 != null) {
            i10 = str8.hashCode();
        }
        return this.gaLabel.hashCode() + a.d(this.gaCategory, (i17 + i10) * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsHeadingItem(content=");
        sb2.append(this.content);
        sb2.append(", subContent=");
        sb2.append(this.subContent);
        sb2.append(", type=");
        sb2.append(this.type);
        sb2.append(", htmlTag=");
        sb2.append(this.htmlTag);
        sb2.append(", align=");
        sb2.append(this.align);
        sb2.append(", color=");
        sb2.append(this.color);
        sb2.append(", id=");
        sb2.append(this.f8004id);
        sb2.append(", margins=");
        sb2.append(this.margins);
        sb2.append(", gaCategory=");
        sb2.append(this.gaCategory);
        sb2.append(", gaLabel=");
        return androidx.activity.b.h(sb2, this.gaLabel, ')');
    }
}
