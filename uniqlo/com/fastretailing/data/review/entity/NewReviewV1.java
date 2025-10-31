package com.fastretailing.data.review.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.u;

/* compiled from: NewReviewV1.kt */
@Metadata
/* loaded from: classes.dex */
public final class NewReviewV1 {

    @b("ageRange")
    private final ReviewAgeRange ageRange;

    @b("comment")
    private final String comment;

    @b("fit")
    private final Integer fit;

    @b("gender")
    private final u gender;

    @b("location")
    private final String location;

    @b("name")
    private final String name;

    @b("rate")
    private final Integer rate;

    @b("recommendFlag")
    private final Boolean recommendFlag;

    @b("title")
    private final String title;

    public NewReviewV1(Integer num, Integer num2, Boolean bool, String str, String str2, String str3, ReviewAgeRange reviewAgeRange, u uVar, String str4) {
        this.rate = num;
        this.fit = num2;
        this.recommendFlag = bool;
        this.title = str;
        this.comment = str2;
        this.name = str3;
        this.ageRange = reviewAgeRange;
        this.gender = uVar;
        this.location = str4;
    }

    public static /* synthetic */ NewReviewV1 copy$default(NewReviewV1 newReviewV1, Integer num, Integer num2, Boolean bool, String str, String str2, String str3, ReviewAgeRange reviewAgeRange, u uVar, String str4, int i10, Object obj) {
        Integer num3;
        Integer num4;
        Boolean bool2;
        String str5;
        String str6;
        String str7;
        ReviewAgeRange reviewAgeRange2;
        u uVar2;
        String str8;
        if ((i10 & 1) != 0) {
            num3 = newReviewV1.rate;
        } else {
            num3 = num;
        }
        if ((i10 & 2) != 0) {
            num4 = newReviewV1.fit;
        } else {
            num4 = num2;
        }
        if ((i10 & 4) != 0) {
            bool2 = newReviewV1.recommendFlag;
        } else {
            bool2 = bool;
        }
        if ((i10 & 8) != 0) {
            str5 = newReviewV1.title;
        } else {
            str5 = str;
        }
        if ((i10 & 16) != 0) {
            str6 = newReviewV1.comment;
        } else {
            str6 = str2;
        }
        if ((i10 & 32) != 0) {
            str7 = newReviewV1.name;
        } else {
            str7 = str3;
        }
        if ((i10 & 64) != 0) {
            reviewAgeRange2 = newReviewV1.ageRange;
        } else {
            reviewAgeRange2 = reviewAgeRange;
        }
        if ((i10 & 128) != 0) {
            uVar2 = newReviewV1.gender;
        } else {
            uVar2 = uVar;
        }
        if ((i10 & 256) != 0) {
            str8 = newReviewV1.location;
        } else {
            str8 = str4;
        }
        return newReviewV1.copy(num3, num4, bool2, str5, str6, str7, reviewAgeRange2, uVar2, str8);
    }

    public final Integer component1() {
        return this.rate;
    }

    public final Integer component2() {
        return this.fit;
    }

    public final Boolean component3() {
        return this.recommendFlag;
    }

    public final String component4() {
        return this.title;
    }

    public final String component5() {
        return this.comment;
    }

    public final String component6() {
        return this.name;
    }

    public final ReviewAgeRange component7() {
        return this.ageRange;
    }

    public final u component8() {
        return this.gender;
    }

    public final String component9() {
        return this.location;
    }

    @NotNull
    public final NewReviewV1 copy(Integer num, Integer num2, Boolean bool, String str, String str2, String str3, ReviewAgeRange reviewAgeRange, u uVar, String str4) {
        return new NewReviewV1(num, num2, bool, str, str2, str3, reviewAgeRange, uVar, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewReviewV1)) {
            return false;
        }
        NewReviewV1 newReviewV1 = (NewReviewV1) obj;
        if (Intrinsics.a(this.rate, newReviewV1.rate) && Intrinsics.a(this.fit, newReviewV1.fit) && Intrinsics.a(this.recommendFlag, newReviewV1.recommendFlag) && Intrinsics.a(this.title, newReviewV1.title) && Intrinsics.a(this.comment, newReviewV1.comment) && Intrinsics.a(this.name, newReviewV1.name) && this.ageRange == newReviewV1.ageRange && this.gender == newReviewV1.gender && Intrinsics.a(this.location, newReviewV1.location)) {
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

    public final Integer getFit() {
        return this.fit;
    }

    public final u getGender() {
        return this.gender;
    }

    public final String getLocation() {
        return this.location;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getRate() {
        return this.rate;
    }

    public final Boolean getRecommendFlag() {
        return this.recommendFlag;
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
        int hashCode7;
        int hashCode8;
        Integer num = this.rate;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num2 = this.fit;
        if (num2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Boolean bool = this.recommendFlag;
        if (bool == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str = this.title;
        if (str == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str2 = this.comment;
        if (str2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str2.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str3 = this.name;
        if (str3 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str3.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        ReviewAgeRange reviewAgeRange = this.ageRange;
        if (reviewAgeRange == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = reviewAgeRange.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        u uVar = this.gender;
        if (uVar == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = uVar.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str4 = this.location;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return i18 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("NewReviewV1(rate=");
        sb2.append(this.rate);
        sb2.append(", fit=");
        sb2.append(this.fit);
        sb2.append(", recommendFlag=");
        sb2.append(this.recommendFlag);
        sb2.append(", title=");
        sb2.append(this.title);
        sb2.append(", comment=");
        sb2.append(this.comment);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", ageRange=");
        sb2.append(this.ageRange);
        sb2.append(", gender=");
        sb2.append(this.gender);
        sb2.append(", location=");
        return androidx.activity.b.h(sb2, this.location, ')');
    }
}
