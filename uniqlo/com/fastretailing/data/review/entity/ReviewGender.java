package com.fastretailing.data.review.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewGender.kt */
@Metadata
/* loaded from: classes.dex */
public final class ReviewGender {

    @b("code")
    private final Integer code;

    @b("name")
    private final String name;

    public ReviewGender(Integer num, String str) {
        this.code = num;
        this.name = str;
    }

    public static /* synthetic */ ReviewGender copy$default(ReviewGender reviewGender, Integer num, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = reviewGender.code;
        }
        if ((i10 & 2) != 0) {
            str = reviewGender.name;
        }
        return reviewGender.copy(num, str);
    }

    public final Integer component1() {
        return this.code;
    }

    public final String component2() {
        return this.name;
    }

    @NotNull
    public final ReviewGender copy(Integer num, String str) {
        return new ReviewGender(num, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReviewGender)) {
            return false;
        }
        ReviewGender reviewGender = (ReviewGender) obj;
        if (Intrinsics.a(this.code, reviewGender.code) && Intrinsics.a(this.name, reviewGender.name)) {
            return true;
        }
        return false;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int hashCode;
        Integer num = this.code;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.name;
        if (str != null) {
            i10 = str.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ReviewGender(code=");
        sb2.append(this.code);
        sb2.append(", name=");
        return androidx.activity.b.h(sb2, this.name, ')');
    }
}
