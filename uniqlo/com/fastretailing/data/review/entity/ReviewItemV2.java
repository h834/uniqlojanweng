package com.fastretailing.data.review.entity;

import a0.f;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewItemV2.kt */
@Metadata
/* loaded from: classes.dex */
public final class ReviewItemV2 {

    @b("ageRange")
    private final String ageGroup;

    @b("location")
    private final String authorLocation;

    @b("name")
    private final String authorNickname;

    @b("bvId")
    private final Integer bvId;

    @b("fit")
    private final Integer fitRating;

    @b("shoeSize")
    private final String footSize;

    @b("gender")
    private final String gender;

    @b("heightRange")
    private final String heightRange;

    @b("helpfulCount")
    private final Integer helpfulCount;

    /* renamed from: id, reason: collision with root package name */
    @b("reviewId")
    private final int f8156id;

    @b("isIncentivized")
    private final boolean isIncentivized;

    @b("purchasedSize")
    private final String purchasedSize;

    @b("rate")
    private final Integer rating;

    @b("comment")
    private final String reviewText;

    @b("createDate")
    private final String submissionTime;

    @b("title")
    private final String title;

    @b("userCanLike")
    private final boolean userCanLike;

    @b("userCanReport")
    private final boolean userCanReport;

    @b("weightRange")
    private final String weightRange;

    public ReviewItemV2(int i10, String str, Integer num, Integer num2, Integer num3, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Integer num4, boolean z10, boolean z11, boolean z12) {
        this.f8156id = i10;
        this.authorLocation = str;
        this.bvId = num;
        this.rating = num2;
        this.fitRating = num3;
        this.submissionTime = str2;
        this.reviewText = str3;
        this.title = str4;
        this.authorNickname = str5;
        this.purchasedSize = str6;
        this.gender = str7;
        this.ageGroup = str8;
        this.heightRange = str9;
        this.weightRange = str10;
        this.footSize = str11;
        this.helpfulCount = num4;
        this.userCanLike = z10;
        this.userCanReport = z11;
        this.isIncentivized = z12;
    }

    public static /* synthetic */ ReviewItemV2 copy$default(ReviewItemV2 reviewItemV2, int i10, String str, Integer num, Integer num2, Integer num3, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Integer num4, boolean z10, boolean z11, boolean z12, int i11, Object obj) {
        int i12;
        String str12;
        Integer num5;
        Integer num6;
        Integer num7;
        String str13;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        Integer num8;
        boolean z13;
        boolean z14;
        boolean z15;
        if ((i11 & 1) != 0) {
            i12 = reviewItemV2.f8156id;
        } else {
            i12 = i10;
        }
        if ((i11 & 2) != 0) {
            str12 = reviewItemV2.authorLocation;
        } else {
            str12 = str;
        }
        if ((i11 & 4) != 0) {
            num5 = reviewItemV2.bvId;
        } else {
            num5 = num;
        }
        if ((i11 & 8) != 0) {
            num6 = reviewItemV2.rating;
        } else {
            num6 = num2;
        }
        if ((i11 & 16) != 0) {
            num7 = reviewItemV2.fitRating;
        } else {
            num7 = num3;
        }
        if ((i11 & 32) != 0) {
            str13 = reviewItemV2.submissionTime;
        } else {
            str13 = str2;
        }
        if ((i11 & 64) != 0) {
            str14 = reviewItemV2.reviewText;
        } else {
            str14 = str3;
        }
        if ((i11 & 128) != 0) {
            str15 = reviewItemV2.title;
        } else {
            str15 = str4;
        }
        if ((i11 & 256) != 0) {
            str16 = reviewItemV2.authorNickname;
        } else {
            str16 = str5;
        }
        if ((i11 & 512) != 0) {
            str17 = reviewItemV2.purchasedSize;
        } else {
            str17 = str6;
        }
        if ((i11 & 1024) != 0) {
            str18 = reviewItemV2.gender;
        } else {
            str18 = str7;
        }
        if ((i11 & 2048) != 0) {
            str19 = reviewItemV2.ageGroup;
        } else {
            str19 = str8;
        }
        if ((i11 & 4096) != 0) {
            str20 = reviewItemV2.heightRange;
        } else {
            str20 = str9;
        }
        if ((i11 & 8192) != 0) {
            str21 = reviewItemV2.weightRange;
        } else {
            str21 = str10;
        }
        String str23 = str21;
        if ((i11 & 16384) != 0) {
            str22 = reviewItemV2.footSize;
        } else {
            str22 = str11;
        }
        String str24 = str22;
        if ((i11 & 32768) != 0) {
            num8 = reviewItemV2.helpfulCount;
        } else {
            num8 = num4;
        }
        Integer num9 = num8;
        if ((i11 & 65536) != 0) {
            z13 = reviewItemV2.userCanLike;
        } else {
            z13 = z10;
        }
        boolean z16 = z13;
        if ((i11 & 131072) != 0) {
            z14 = reviewItemV2.userCanReport;
        } else {
            z14 = z11;
        }
        if ((i11 & 262144) != 0) {
            z15 = reviewItemV2.isIncentivized;
        } else {
            z15 = z12;
        }
        return reviewItemV2.copy(i12, str12, num5, num6, num7, str13, str14, str15, str16, str17, str18, str19, str20, str23, str24, num9, z16, z14, z15);
    }

    public final int component1() {
        return this.f8156id;
    }

    public final String component10() {
        return this.purchasedSize;
    }

    public final String component11() {
        return this.gender;
    }

    public final String component12() {
        return this.ageGroup;
    }

    public final String component13() {
        return this.heightRange;
    }

    public final String component14() {
        return this.weightRange;
    }

    public final String component15() {
        return this.footSize;
    }

    public final Integer component16() {
        return this.helpfulCount;
    }

    public final boolean component17() {
        return this.userCanLike;
    }

    public final boolean component18() {
        return this.userCanReport;
    }

    public final boolean component19() {
        return this.isIncentivized;
    }

    public final String component2() {
        return this.authorLocation;
    }

    public final Integer component3() {
        return this.bvId;
    }

    public final Integer component4() {
        return this.rating;
    }

    public final Integer component5() {
        return this.fitRating;
    }

    public final String component6() {
        return this.submissionTime;
    }

    public final String component7() {
        return this.reviewText;
    }

    public final String component8() {
        return this.title;
    }

    public final String component9() {
        return this.authorNickname;
    }

    @NotNull
    public final ReviewItemV2 copy(int i10, String str, Integer num, Integer num2, Integer num3, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, Integer num4, boolean z10, boolean z11, boolean z12) {
        return new ReviewItemV2(i10, str, num, num2, num3, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, num4, z10, z11, z12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReviewItemV2)) {
            return false;
        }
        ReviewItemV2 reviewItemV2 = (ReviewItemV2) obj;
        if (this.f8156id == reviewItemV2.f8156id && Intrinsics.a(this.authorLocation, reviewItemV2.authorLocation) && Intrinsics.a(this.bvId, reviewItemV2.bvId) && Intrinsics.a(this.rating, reviewItemV2.rating) && Intrinsics.a(this.fitRating, reviewItemV2.fitRating) && Intrinsics.a(this.submissionTime, reviewItemV2.submissionTime) && Intrinsics.a(this.reviewText, reviewItemV2.reviewText) && Intrinsics.a(this.title, reviewItemV2.title) && Intrinsics.a(this.authorNickname, reviewItemV2.authorNickname) && Intrinsics.a(this.purchasedSize, reviewItemV2.purchasedSize) && Intrinsics.a(this.gender, reviewItemV2.gender) && Intrinsics.a(this.ageGroup, reviewItemV2.ageGroup) && Intrinsics.a(this.heightRange, reviewItemV2.heightRange) && Intrinsics.a(this.weightRange, reviewItemV2.weightRange) && Intrinsics.a(this.footSize, reviewItemV2.footSize) && Intrinsics.a(this.helpfulCount, reviewItemV2.helpfulCount) && this.userCanLike == reviewItemV2.userCanLike && this.userCanReport == reviewItemV2.userCanReport && this.isIncentivized == reviewItemV2.isIncentivized) {
            return true;
        }
        return false;
    }

    public final String getAgeGroup() {
        return this.ageGroup;
    }

    public final String getAuthorLocation() {
        return this.authorLocation;
    }

    public final String getAuthorNickname() {
        return this.authorNickname;
    }

    public final Integer getBvId() {
        return this.bvId;
    }

    public final Integer getFitRating() {
        return this.fitRating;
    }

    public final String getFootSize() {
        return this.footSize;
    }

    public final String getGender() {
        return this.gender;
    }

    public final String getHeightRange() {
        return this.heightRange;
    }

    public final Integer getHelpfulCount() {
        return this.helpfulCount;
    }

    public final int getId() {
        return this.f8156id;
    }

    public final String getPurchasedSize() {
        return this.purchasedSize;
    }

    public final Integer getRating() {
        return this.rating;
    }

    public final String getReviewText() {
        return this.reviewText;
    }

    public final String getSubmissionTime() {
        return this.submissionTime;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean getUserCanLike() {
        return this.userCanLike;
    }

    public final boolean getUserCanReport() {
        return this.userCanReport;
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
        int hashCode13;
        int hashCode14;
        int hashCode15 = Integer.hashCode(this.f8156id) * 31;
        String str = this.authorLocation;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode15 + hashCode) * 31;
        Integer num = this.bvId;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num2 = this.rating;
        if (num2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = num2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Integer num3 = this.fitRating;
        if (num3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = num3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str2 = this.submissionTime;
        if (str2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str2.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str3 = this.reviewText;
        if (str3 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str3.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str4 = this.title;
        if (str4 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str4.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str5 = this.authorNickname;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str6 = this.purchasedSize;
        if (str6 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str6.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str7 = this.gender;
        if (str7 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str7.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str8 = this.ageGroup;
        if (str8 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str8.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str9 = this.heightRange;
        if (str9 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str9.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        String str10 = this.weightRange;
        if (str10 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str10.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        String str11 = this.footSize;
        if (str11 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str11.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        Integer num4 = this.helpfulCount;
        if (num4 != null) {
            i10 = num4.hashCode();
        }
        return Boolean.hashCode(this.isIncentivized) + f.d(this.userCanReport, f.d(this.userCanLike, (i24 + i10) * 31, 31), 31);
    }

    public final boolean isIncentivized() {
        return this.isIncentivized;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ReviewItemV2(id=");
        sb2.append(this.f8156id);
        sb2.append(", authorLocation=");
        sb2.append(this.authorLocation);
        sb2.append(", bvId=");
        sb2.append(this.bvId);
        sb2.append(", rating=");
        sb2.append(this.rating);
        sb2.append(", fitRating=");
        sb2.append(this.fitRating);
        sb2.append(", submissionTime=");
        sb2.append(this.submissionTime);
        sb2.append(", reviewText=");
        sb2.append(this.reviewText);
        sb2.append(", title=");
        sb2.append(this.title);
        sb2.append(", authorNickname=");
        sb2.append(this.authorNickname);
        sb2.append(", purchasedSize=");
        sb2.append(this.purchasedSize);
        sb2.append(", gender=");
        sb2.append(this.gender);
        sb2.append(", ageGroup=");
        sb2.append(this.ageGroup);
        sb2.append(", heightRange=");
        sb2.append(this.heightRange);
        sb2.append(", weightRange=");
        sb2.append(this.weightRange);
        sb2.append(", footSize=");
        sb2.append(this.footSize);
        sb2.append(", helpfulCount=");
        sb2.append(this.helpfulCount);
        sb2.append(", userCanLike=");
        sb2.append(this.userCanLike);
        sb2.append(", userCanReport=");
        sb2.append(this.userCanReport);
        sb2.append(", isIncentivized=");
        return f.l(sb2, this.isIncentivized, ')');
    }
}
