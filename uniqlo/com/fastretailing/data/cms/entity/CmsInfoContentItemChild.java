package com.fastretailing.data.cms.entity;

import a0.a;
import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsInfoContentItemChild.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsInfoContentItemChild {

    @b("_type")
    private final String _type;

    @b("alt")
    private final String alt;

    @b("children")
    private final List<CmsInfoContent> children;

    @b("gaCategory")
    private final String gaCategory;

    @b("gaLabel")
    private final String gaLabel;

    @b("height")
    private final Integer height;

    @b("label")
    private final String label;

    @b("linkUrl")
    @NotNull
    private final String linkUrl;

    @b("src")
    private final String src;

    @b("type")
    @NotNull
    private final String type;

    @b("uppercase")
    private final Boolean uppercase;

    @b("width")
    private final Integer width;

    public CmsInfoContentItemChild(String str, @NotNull String type, Boolean bool, String str2, String str3, Integer num, Integer num2, String str4, @NotNull String linkUrl, String str5, String str6, List<CmsInfoContent> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        this._type = str;
        this.type = type;
        this.uppercase = bool;
        this.src = str2;
        this.alt = str3;
        this.height = num;
        this.width = num2;
        this.label = str4;
        this.linkUrl = linkUrl;
        this.gaCategory = str5;
        this.gaLabel = str6;
        this.children = list;
    }

    public final String component1() {
        return this._type;
    }

    public final String component10() {
        return this.gaCategory;
    }

    public final String component11() {
        return this.gaLabel;
    }

    public final List<CmsInfoContent> component12() {
        return this.children;
    }

    @NotNull
    public final String component2() {
        return this.type;
    }

    public final Boolean component3() {
        return this.uppercase;
    }

    public final String component4() {
        return this.src;
    }

    public final String component5() {
        return this.alt;
    }

    public final Integer component6() {
        return this.height;
    }

    public final Integer component7() {
        return this.width;
    }

    public final String component8() {
        return this.label;
    }

    @NotNull
    public final String component9() {
        return this.linkUrl;
    }

    @NotNull
    public final CmsInfoContentItemChild copy(String str, @NotNull String type, Boolean bool, String str2, String str3, Integer num, Integer num2, String str4, @NotNull String linkUrl, String str5, String str6, List<CmsInfoContent> list) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(linkUrl, "linkUrl");
        return new CmsInfoContentItemChild(str, type, bool, str2, str3, num, num2, str4, linkUrl, str5, str6, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsInfoContentItemChild)) {
            return false;
        }
        CmsInfoContentItemChild cmsInfoContentItemChild = (CmsInfoContentItemChild) obj;
        if (Intrinsics.a(this._type, cmsInfoContentItemChild._type) && Intrinsics.a(this.type, cmsInfoContentItemChild.type) && Intrinsics.a(this.uppercase, cmsInfoContentItemChild.uppercase) && Intrinsics.a(this.src, cmsInfoContentItemChild.src) && Intrinsics.a(this.alt, cmsInfoContentItemChild.alt) && Intrinsics.a(this.height, cmsInfoContentItemChild.height) && Intrinsics.a(this.width, cmsInfoContentItemChild.width) && Intrinsics.a(this.label, cmsInfoContentItemChild.label) && Intrinsics.a(this.linkUrl, cmsInfoContentItemChild.linkUrl) && Intrinsics.a(this.gaCategory, cmsInfoContentItemChild.gaCategory) && Intrinsics.a(this.gaLabel, cmsInfoContentItemChild.gaLabel) && Intrinsics.a(this.children, cmsInfoContentItemChild.children)) {
            return true;
        }
        return false;
    }

    public final String getAlt() {
        return this.alt;
    }

    public final List<CmsInfoContent> getChildren() {
        return this.children;
    }

    public final String getGaCategory() {
        return this.gaCategory;
    }

    public final String getGaLabel() {
        return this.gaLabel;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getLabel() {
        return this.label;
    }

    @NotNull
    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public final String getSrc() {
        return this.src;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public final Boolean getUppercase() {
        return this.uppercase;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final String get_type() {
        return this._type;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        String str = this._type;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int d5 = a.d(this.type, hashCode * 31, 31);
        Boolean bool = this.uppercase;
        if (bool == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bool.hashCode();
        }
        int i11 = (d5 + hashCode2) * 31;
        String str2 = this.src;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        String str3 = this.alt;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        Integer num = this.height;
        if (num == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = num.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        Integer num2 = this.width;
        if (num2 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = num2.hashCode();
        }
        int i15 = (i14 + hashCode6) * 31;
        String str4 = this.label;
        if (str4 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str4.hashCode();
        }
        int d10 = a.d(this.linkUrl, (i15 + hashCode7) * 31, 31);
        String str5 = this.gaCategory;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i16 = (d10 + hashCode8) * 31;
        String str6 = this.gaLabel;
        if (str6 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str6.hashCode();
        }
        int i17 = (i16 + hashCode9) * 31;
        List<CmsInfoContent> list = this.children;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i17 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsInfoContentItemChild(_type=");
        sb2.append(this._type);
        sb2.append(", type=");
        sb2.append(this.type);
        sb2.append(", uppercase=");
        sb2.append(this.uppercase);
        sb2.append(", src=");
        sb2.append(this.src);
        sb2.append(", alt=");
        sb2.append(this.alt);
        sb2.append(", height=");
        sb2.append(this.height);
        sb2.append(", width=");
        sb2.append(this.width);
        sb2.append(", label=");
        sb2.append(this.label);
        sb2.append(", linkUrl=");
        sb2.append(this.linkUrl);
        sb2.append(", gaCategory=");
        sb2.append(this.gaCategory);
        sb2.append(", gaLabel=");
        sb2.append(this.gaLabel);
        sb2.append(", children=");
        return x.j(sb2, this.children, ')');
    }
}
