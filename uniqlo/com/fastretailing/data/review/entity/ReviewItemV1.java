package com.fastretailing.data.review.entity;

import a0.f;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewItemV1.kt */
@Metadata
/* loaded from: classes.dex */
public final class ReviewItemV1 {

    @b("ageRange")
    private final ReviewAgeRange ageRange;

    @b("comment")
    private final String comment;

    @b("createDate")
    private final Long createData;

    @b("fit")
    private final Integer fit;

    @b("shoeSize")
    private final String footSize;

    @b("gender")
    private final ReviewGender gender;

    @b("heightRange")
    private final String heightRange;

    @b("location")
    private final String location;

    @b("name")
    private final String name;

    @b("purchasedSize")
    private final String purchasedSize;

    @b("rate")
    private final Integer rate;

    @b("recommend")
    private final boolean recommend;

    @b("title")
    private final String title;

    @b("weightRange")
    private final String weightRange;

    public ReviewItemV1(String str, String str2, String str3, String str4, ReviewAgeRange reviewAgeRange, String str5, Integer num, ReviewGender reviewGender, String str6, String str7, Integer num2, boolean z10, String str8, Long l10) {
        this.heightRange = str;
        this.weightRange = str2;
        this.footSize = str3;
        this.purchasedSize = str4;
        this.ageRange = reviewAgeRange;
        this.comment = str5;
        this.fit = num;
        this.gender = reviewGender;
        this.location = str6;
        this.name = str7;
        this.rate = num2;
        this.recommend = z10;
        this.title = str8;
        this.createData = l10;
    }

    public static /* synthetic */ ReviewItemV1 copy$default(ReviewItemV1 reviewItemV1, String str, String str2, String str3, String str4, ReviewAgeRange reviewAgeRange, String str5, Integer num, ReviewGender reviewGender, String str6, String str7, Integer num2, boolean z10, String str8, Long l10, int i10, Object obj) {
        String str9;
        String str10;
        String str11;
        String str12;
        ReviewAgeRange reviewAgeRange2;
        String str13;
        Integer num3;
        ReviewGender reviewGender2;
        String str14;
        String str15;
        Integer num4;
        boolean z11;
        String str16;
        Long l11;
        if ((i10 & 1) != 0) {
            str9 = reviewItemV1.heightRange;
        } else {
            str9 = str;
        }
        if ((i10 & 2) != 0) {
            str10 = reviewItemV1.weightRange;
        } else {
            str10 = str2;
        }
        if ((i10 & 4) != 0) {
            str11 = reviewItemV1.footSize;
        } else {
            str11 = str3;
        }
        if ((i10 & 8) != 0) {
            str12 = reviewItemV1.purchasedSize;
        } else {
            str12 = str4;
        }
        if ((i10 & 16) != 0) {
            reviewAgeRange2 = reviewItemV1.ageRange;
        } else {
            reviewAgeRange2 = reviewAgeRange;
        }
        if ((i10 & 32) != 0) {
            str13 = reviewItemV1.comment;
        } else {
            str13 = str5;
        }
        if ((i10 & 64) != 0) {
            num3 = reviewItemV1.fit;
        } else {
            num3 = num;
        }
        if ((i10 & 128) != 0) {
            reviewGender2 = reviewItemV1.gender;
        } else {
            reviewGender2 = reviewGender;
        }
        if ((i10 & 256) != 0) {
            str14 = reviewItemV1.location;
        } else {
            str14 = str6;
        }
        if ((i10 & 512) != 0) {
            str15 = reviewItemV1.name;
        } else {
            str15 = str7;
        }
        if ((i10 & 1024) != 0) {
            num4 = reviewItemV1.rate;
        } else {
            num4 = num2;
        }
        if ((i10 & 2048) != 0) {
            z11 = reviewItemV1.recommend;
        } else {
            z11 = z10;
        }
        if ((i10 & 4096) != 0) {
            str16 = reviewItemV1.title;
        } else {
            str16 = str8;
        }
        if ((i10 & 8192) != 0) {
            l11 = reviewItemV1.createData;
        } else {
            l11 = l10;
        }
        return reviewItemV1.copy(str9, str10, str11, str12, reviewAgeRange2, str13, num3, reviewGender2, str14, str15, num4, z11, str16, l11);
    }

    public final String component1() {
        return this.heightRange;
    }

    public final String component10() {
        return this.name;
    }

    public final Integer component11() {
        return this.rate;
    }

    public final boolean component12() {
        return this.recommend;
    }

    public final String component13() {
        return this.title;
    }

    public final Long component14() {
        return this.createData;
    }

    public final String component2() {
        return this.weightRange;
    }

    public final String component3() {
        return this.footSize;
    }

    public final String component4() {
        return this.purchasedSize;
    }

    public final ReviewAgeRange component5() {
        return this.ageRange;
    }

    public final String component6() {
        return this.comment;
    }

    public final Integer component7() {
        return this.fit;
    }

    public final ReviewGender component8() {
        return this.gender;
    }

    public final String component9() {
        return this.location;
    }

    @NotNull
    public final ReviewItemV1 copy(String str, String str2, String str3, String str4, ReviewAgeRange reviewAgeRange, String str5, Integer num, ReviewGender reviewGender, String str6, String str7, Integer num2, boolean z10, String str8, Long l10) {
        return new ReviewItemV1(str, str2, str3, str4, reviewAgeRange, str5, num, reviewGender, str6, str7, num2, z10, str8, l10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReviewItemV1)) {
            return false;
        }
        ReviewItemV1 reviewItemV1 = (ReviewItemV1) obj;
        if (Intrinsics.a(this.heightRange, reviewItemV1.heightRange) && Intrinsics.a(this.weightRange, reviewItemV1.weightRange) && Intrinsics.a(this.footSize, reviewItemV1.footSize) && Intrinsics.a(this.purchasedSize, reviewItemV1.purchasedSize) && this.ageRange == reviewItemV1.ageRange && Intrinsics.a(this.comment, reviewItemV1.comment) && Intrinsics.a(this.fit, reviewItemV1.fit) && Intrinsics.a(this.gender, reviewItemV1.gender) && Intrinsics.a(this.location, reviewItemV1.location) && Intrinsics.a(this.name, reviewItemV1.name) && Intrinsics.a(this.rate, reviewItemV1.rate) && this.recommend == reviewItemV1.recommend && Intrinsics.a(this.title, reviewItemV1.title) && Intrinsics.a(this.createData, reviewItemV1.createData)) {
            return true;
        }
        return false;
    }

    public final ReviewAgeRange getAgeRange() {
        return this.ageRange;
    }

    public final String getComment() {
        return this.comment;
    }

    public final Long getCreateData() {
        return this.createData;
    }

    public final Integer getFit() {
        return this.fit;
    }

    public final String getFootSize() {
        return this.footSize;
    }

    public final ReviewGender getGender() {
        return this.gender;
    }

    public final String getHeightRange() {
        return this.heightRange;
    }

    public final String getLocation() {
        return this.location;
    }

    public final String getName() {
        return this.name;
    }

    public final String getPurchasedSize() {
        return this.purchasedSize;
    }

    public final Integer getRate() {
        return this.rate;
    }

    public final boolean getRecommend() {
        return this.recommend;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getWeightRange() {
        return this.weightRange;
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
        int hashCode10;
        int hashCode11;
        int hashCode12;
        String str = this.heightRange;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.weightRange;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.footSize;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.purchasedSize;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        ReviewAgeRange reviewAgeRange = this.ageRange;
        if (reviewAgeRange == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = reviewAgeRange.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str5 = this.comment;
        if (str5 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str5.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Integer num = this.fit;
        if (num == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = num.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        ReviewGender reviewGender = this.gender;
        if (reviewGender == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = reviewGender.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str6 = this.location;
        if (str6 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str6.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str7 = this.name;
        if (str7 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str7.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        Integer num2 = this.rate;
        if (num2 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = num2.hashCode();
        }
        int d5 = f.d(this.recommend, (i20 + hashCode11) * 31, 31);
        String str8 = this.title;
        if (str8 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str8.hashCode();
        }
        int i21 = (d5 + hashCode12) * 31;
        Long l10 = this.createData;
        if (l10 != null) {
            i10 = l10.hashCode();
        }
        return i21 + i10;
    }

    @NotNull
    public String toString() {
        return "ReviewItemV1(heightRange=" + this.heightRange + ", weightRange=" + this.weightRange + ", footSize=" + this.footSize + ", purchasedSize=" + this.purchasedSize + ", ageRange=" + this.ageRange + ", comment=" + this.comment + ", fit=" + this.fit + ", gender=" + this.gender + ", location=" + this.location + ", name=" + this.name + ", rate=" + this.rate + ", recommend=" + this.recommend + ", title=" + this.title + ", createData=" + this.createData + ')';
    }
}
