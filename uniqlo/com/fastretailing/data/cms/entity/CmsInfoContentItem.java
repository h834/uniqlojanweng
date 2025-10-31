package com.fastretailing.data.cms.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsInfoContentItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsInfoContentItem {

    @b("_type")
    @NotNull
    private final String _type;

    @b("children")
    private final List<CmsInfoContentItemChild> content;

    @b("gaCategory")
    private final String gaCategory;

    @b("gaLabel")
    private final String gaLabel;

    @b("label")
    private final String label;

    @b("linkUrl")
    private final String linkUrl;

    @b("target")
    private final String target;

    @b("type")
    private final String type;

    @b("uppercase")
    private final Boolean uppercase;

    @b("url")
    private final String url;

    public CmsInfoContentItem(@NotNull String _type, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, List<CmsInfoContentItemChild> list) {
        Intrinsics.checkNotNullParameter(_type, "_type");
        this._type = _type;
        this.label = str;
        this.url = str2;
        this.linkUrl = str3;
        this.target = str4;
        this.type = str5;
        this.uppercase = bool;
        this.gaCategory = str6;
        this.gaLabel = str7;
        this.content = list;
    }

    public static /* synthetic */ CmsInfoContentItem copy$default(CmsInfoContentItem cmsInfoContentItem, String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, String str7, String str8, List list, int i10, Object obj) {
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        Boolean bool2;
        String str15;
        String str16;
        List list2;
        if ((i10 & 1) != 0) {
            str9 = cmsInfoContentItem._type;
        } else {
            str9 = str;
        }
        if ((i10 & 2) != 0) {
            str10 = cmsInfoContentItem.label;
        } else {
            str10 = str2;
        }
        if ((i10 & 4) != 0) {
            str11 = cmsInfoContentItem.url;
        } else {
            str11 = str3;
        }
        if ((i10 & 8) != 0) {
            str12 = cmsInfoContentItem.linkUrl;
        } else {
            str12 = str4;
        }
        if ((i10 & 16) != 0) {
            str13 = cmsInfoContentItem.target;
        } else {
            str13 = str5;
        }
        if ((i10 & 32) != 0) {
            str14 = cmsInfoContentItem.type;
        } else {
            str14 = str6;
        }
        if ((i10 & 64) != 0) {
            bool2 = cmsInfoContentItem.uppercase;
        } else {
            bool2 = bool;
        }
        if ((i10 & 128) != 0) {
            str15 = cmsInfoContentItem.gaCategory;
        } else {
            str15 = str7;
        }
        if ((i10 & 256) != 0) {
            str16 = cmsInfoContentItem.gaLabel;
        } else {
            str16 = str8;
        }
        if ((i10 & 512) != 0) {
            list2 = cmsInfoContentItem.content;
        } else {
            list2 = list;
        }
        return cmsInfoContentItem.copy(str9, str10, str11, str12, str13, str14, bool2, str15, str16, list2);
    }

    @NotNull
    public final String component1() {
        return this._type;
    }

    public final List<CmsInfoContentItemChild> component10() {
        return this.content;
    }

    public final String component2() {
        return this.label;
    }

    public final String component3() {
        return this.url;
    }

    public final String component4() {
        return this.linkUrl;
    }

    public final String component5() {
        return this.target;
    }

    public final String component6() {
        return this.type;
    }

    public final Boolean component7() {
        return this.uppercase;
    }

    public final String component8() {
        return this.gaCategory;
    }

    public final String component9() {
        return this.gaLabel;
    }

    @NotNull
    public final CmsInfoContentItem copy(@NotNull String _type, String str, String str2, String str3, String str4, String str5, Boolean bool, String str6, String str7, List<CmsInfoContentItemChild> list) {
        Intrinsics.checkNotNullParameter(_type, "_type");
        return new CmsInfoContentItem(_type, str, str2, str3, str4, str5, bool, str6, str7, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsInfoContentItem)) {
            return false;
        }
        CmsInfoContentItem cmsInfoContentItem = (CmsInfoContentItem) obj;
        if (Intrinsics.a(this._type, cmsInfoContentItem._type) && Intrinsics.a(this.label, cmsInfoContentItem.label) && Intrinsics.a(this.url, cmsInfoContentItem.url) && Intrinsics.a(this.linkUrl, cmsInfoContentItem.linkUrl) && Intrinsics.a(this.target, cmsInfoContentItem.target) && Intrinsics.a(this.type, cmsInfoContentItem.type) && Intrinsics.a(this.uppercase, cmsInfoContentItem.uppercase) && Intrinsics.a(this.gaCategory, cmsInfoContentItem.gaCategory) && Intrinsics.a(this.gaLabel, cmsInfoContentItem.gaLabel) && Intrinsics.a(this.content, cmsInfoContentItem.content)) {
            return true;
        }
        return false;
    }

    public final List<CmsInfoContentItemChild> getContent() {
        return this.content;
    }

    public final String getGaCategory() {
        return this.gaCategory;
    }

    public final String getGaLabel() {
        return this.gaLabel;
    }

    public final String getLabel() {
        return this.label;
    }

    public final String getLinkUrl() {
        return this.linkUrl;
    }

    public final String getTarget() {
        return this.target;
    }

    public final String getType() {
        return this.type;
    }

    public final Boolean getUppercase() {
        return this.uppercase;
    }

    public final String getUrl() {
        return this.url;
    }

    @NotNull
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
        int hashCode9 = this._type.hashCode() * 31;
        String str = this.label;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode9 + hashCode) * 31;
        String str2 = this.url;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.linkUrl;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.target;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.type;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Boolean bool = this.uppercase;
        if (bool == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = bool.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str6 = this.gaCategory;
        if (str6 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str6.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str7 = this.gaLabel;
        if (str7 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str7.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        List<CmsInfoContentItemChild> list = this.content;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i18 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsInfoContentItem(_type=");
        sb2.append(this._type);
        sb2.append(", label=");
        sb2.append(this.label);
        sb2.append(", url=");
        sb2.append(this.url);
        sb2.append(", linkUrl=");
        sb2.append(this.linkUrl);
        sb2.append(", target=");
        sb2.append(this.target);
        sb2.append(", type=");
        sb2.append(this.type);
        sb2.append(", uppercase=");
        sb2.append(this.uppercase);
        sb2.append(", gaCategory=");
        sb2.append(this.gaCategory);
        sb2.append(", gaLabel=");
        sb2.append(this.gaLabel);
        sb2.append(", content=");
        return x.j(sb2, this.content, ')');
    }
}
