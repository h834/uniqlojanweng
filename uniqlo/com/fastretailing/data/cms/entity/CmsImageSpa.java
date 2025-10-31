package com.fastretailing.data.cms.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsImageSpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsImageSpa {

    @b("_type")
    @NotNull
    private final String _type;

    @b("altText")
    private final String altText;

    @b("height")
    private final Integer height;

    @b("largeImageRatio")
    private final String largeImageRatio;

    @b("largeImageUrl")
    private final String largeImageUrl;

    @b("smallMediumImageRatio")
    private final String smallMediumImageRatio;

    @b("smallMediumImageUrl")
    private final String smallMediumImageUrl;

    @b("width")
    private final Integer width;

    public CmsImageSpa(@NotNull String _type, String str, String str2, String str3, String str4, String str5, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(_type, "_type");
        this._type = _type;
        this.smallMediumImageUrl = str;
        this.largeImageUrl = str2;
        this.smallMediumImageRatio = str3;
        this.largeImageRatio = str4;
        this.altText = str5;
        this.height = num;
        this.width = num2;
    }

    public static /* synthetic */ CmsImageSpa copy$default(CmsImageSpa cmsImageSpa, String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2, int i10, Object obj) {
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        Integer num3;
        Integer num4;
        if ((i10 & 1) != 0) {
            str7 = cmsImageSpa._type;
        } else {
            str7 = str;
        }
        if ((i10 & 2) != 0) {
            str8 = cmsImageSpa.smallMediumImageUrl;
        } else {
            str8 = str2;
        }
        if ((i10 & 4) != 0) {
            str9 = cmsImageSpa.largeImageUrl;
        } else {
            str9 = str3;
        }
        if ((i10 & 8) != 0) {
            str10 = cmsImageSpa.smallMediumImageRatio;
        } else {
            str10 = str4;
        }
        if ((i10 & 16) != 0) {
            str11 = cmsImageSpa.largeImageRatio;
        } else {
            str11 = str5;
        }
        if ((i10 & 32) != 0) {
            str12 = cmsImageSpa.altText;
        } else {
            str12 = str6;
        }
        if ((i10 & 64) != 0) {
            num3 = cmsImageSpa.height;
        } else {
            num3 = num;
        }
        if ((i10 & 128) != 0) {
            num4 = cmsImageSpa.width;
        } else {
            num4 = num2;
        }
        return cmsImageSpa.copy(str7, str8, str9, str10, str11, str12, num3, num4);
    }

    @NotNull
    public final String component1() {
        return this._type;
    }

    public final String component2() {
        return this.smallMediumImageUrl;
    }

    public final String component3() {
        return this.largeImageUrl;
    }

    public final String component4() {
        return this.smallMediumImageRatio;
    }

    public final String component5() {
        return this.largeImageRatio;
    }

    public final String component6() {
        return this.altText;
    }

    public final Integer component7() {
        return this.height;
    }

    public final Integer component8() {
        return this.width;
    }

    @NotNull
    public final CmsImageSpa copy(@NotNull String _type, String str, String str2, String str3, String str4, String str5, Integer num, Integer num2) {
        Intrinsics.checkNotNullParameter(_type, "_type");
        return new CmsImageSpa(_type, str, str2, str3, str4, str5, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsImageSpa)) {
            return false;
        }
        CmsImageSpa cmsImageSpa = (CmsImageSpa) obj;
        if (Intrinsics.a(this._type, cmsImageSpa._type) && Intrinsics.a(this.smallMediumImageUrl, cmsImageSpa.smallMediumImageUrl) && Intrinsics.a(this.largeImageUrl, cmsImageSpa.largeImageUrl) && Intrinsics.a(this.smallMediumImageRatio, cmsImageSpa.smallMediumImageRatio) && Intrinsics.a(this.largeImageRatio, cmsImageSpa.largeImageRatio) && Intrinsics.a(this.altText, cmsImageSpa.altText) && Intrinsics.a(this.height, cmsImageSpa.height) && Intrinsics.a(this.width, cmsImageSpa.width)) {
            return true;
        }
        return false;
    }

    public final String getAltText() {
        return this.altText;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final String getLargeImageRatio() {
        return this.largeImageRatio;
    }

    public final String getLargeImageUrl() {
        return this.largeImageUrl;
    }

    public final String getSmallMediumImageRatio() {
        return this.smallMediumImageRatio;
    }

    public final String getSmallMediumImageUrl() {
        return this.smallMediumImageUrl;
    }

    public final Integer getWidth() {
        return this.width;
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
        int hashCode7 = this._type.hashCode() * 31;
        String str = this.smallMediumImageUrl;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode7 + hashCode) * 31;
        String str2 = this.largeImageUrl;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.smallMediumImageRatio;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.largeImageRatio;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.altText;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Integer num = this.height;
        if (num == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = num.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Integer num2 = this.width;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return i16 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsImageSpa(_type=");
        sb2.append(this._type);
        sb2.append(", smallMediumImageUrl=");
        sb2.append(this.smallMediumImageUrl);
        sb2.append(", largeImageUrl=");
        sb2.append(this.largeImageUrl);
        sb2.append(", smallMediumImageRatio=");
        sb2.append(this.smallMediumImageRatio);
        sb2.append(", largeImageRatio=");
        sb2.append(this.largeImageRatio);
        sb2.append(", altText=");
        sb2.append(this.altText);
        sb2.append(", height=");
        sb2.append(this.height);
        sb2.append(", width=");
        return a.m(sb2, this.width, ')');
    }
}
