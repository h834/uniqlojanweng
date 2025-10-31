package com.fastretailing.data.cms.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsLayout.kt */
@Metadata
/* loaded from: classes.dex */
public final class ImageVideoLayout {

    @b("altText")
    private final String altText;

    @b("height")
    private final Integer height;

    @b("imageUrl")
    private final String imageUrl;

    @b("loop")
    private final Boolean loop;

    @b("videoUrl")
    private final String videoUrl;

    @b("width")
    private final Integer width;

    public ImageVideoLayout(String str, String str2, Boolean bool, String str3, Integer num, Integer num2) {
        this.imageUrl = str;
        this.videoUrl = str2;
        this.loop = bool;
        this.altText = str3;
        this.height = num;
        this.width = num2;
    }

    public static /* synthetic */ ImageVideoLayout copy$default(ImageVideoLayout imageVideoLayout, String str, String str2, Boolean bool, String str3, Integer num, Integer num2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = imageVideoLayout.imageUrl;
        }
        if ((i10 & 2) != 0) {
            str2 = imageVideoLayout.videoUrl;
        }
        String str4 = str2;
        if ((i10 & 4) != 0) {
            bool = imageVideoLayout.loop;
        }
        Boolean bool2 = bool;
        if ((i10 & 8) != 0) {
            str3 = imageVideoLayout.altText;
        }
        String str5 = str3;
        if ((i10 & 16) != 0) {
            num = imageVideoLayout.height;
        }
        Integer num3 = num;
        if ((i10 & 32) != 0) {
            num2 = imageVideoLayout.width;
        }
        return imageVideoLayout.copy(str, str4, bool2, str5, num3, num2);
    }

    public final String component1() {
        return this.imageUrl;
    }

    public final String component2() {
        return this.videoUrl;
    }

    public final Boolean component3() {
        return this.loop;
    }

    public final String component4() {
        return this.altText;
    }

    public final Integer component5() {
        return this.height;
    }

    public final Integer component6() {
        return this.width;
    }

    @NotNull
    public final ImageVideoLayout copy(String str, String str2, Boolean bool, String str3, Integer num, Integer num2) {
        return new ImageVideoLayout(str, str2, bool, str3, num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImageVideoLayout)) {
            return false;
        }
        ImageVideoLayout imageVideoLayout = (ImageVideoLayout) obj;
        if (Intrinsics.a(this.imageUrl, imageVideoLayout.imageUrl) && Intrinsics.a(this.videoUrl, imageVideoLayout.videoUrl) && Intrinsics.a(this.loop, imageVideoLayout.loop) && Intrinsics.a(this.altText, imageVideoLayout.altText) && Intrinsics.a(this.height, imageVideoLayout.height) && Intrinsics.a(this.width, imageVideoLayout.width)) {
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

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final Boolean getLoop() {
        return this.loop;
    }

    public final String getVideoUrl() {
        return this.videoUrl;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        String str = this.imageUrl;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.videoUrl;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Boolean bool = this.loop;
        if (bool == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.altText;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Integer num = this.height;
        if (num == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = num.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Integer num2 = this.width;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return i15 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ImageVideoLayout(imageUrl=");
        sb2.append(this.imageUrl);
        sb2.append(", videoUrl=");
        sb2.append(this.videoUrl);
        sb2.append(", loop=");
        sb2.append(this.loop);
        sb2.append(", altText=");
        sb2.append(this.altText);
        sb2.append(", height=");
        sb2.append(this.height);
        sb2.append(", width=");
        return a.m(sb2, this.width, ')');
    }
}
