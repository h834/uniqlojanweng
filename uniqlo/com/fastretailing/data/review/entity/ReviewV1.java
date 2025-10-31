package com.fastretailing.data.review.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewV1.kt */
@Metadata
/* loaded from: classes.dex */
public final class ReviewV1 {

    @b("result")
    private final ReviewResultV1 result;

    @b("status")
    private final String status;

    public ReviewV1(String str, ReviewResultV1 reviewResultV1) {
        this.status = str;
        this.result = reviewResultV1;
    }

    public static /* synthetic */ ReviewV1 copy$default(ReviewV1 reviewV1, String str, ReviewResultV1 reviewResultV1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = reviewV1.status;
        }
        if ((i10 & 2) != 0) {
            reviewResultV1 = reviewV1.result;
        }
        return reviewV1.copy(str, reviewResultV1);
    }

    public final String component1() {
        return this.status;
    }

    public final ReviewResultV1 component2() {
        return this.result;
    }

    @NotNull
    public final ReviewV1 copy(String str, ReviewResultV1 reviewResultV1) {
        return new ReviewV1(str, reviewResultV1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReviewV1)) {
            return false;
        }
        ReviewV1 reviewV1 = (ReviewV1) obj;
        if (Intrinsics.a(this.status, reviewV1.status) && Intrinsics.a(this.result, reviewV1.result)) {
            return true;
        }
        return false;
    }

    public final ReviewResultV1 getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        String str = this.status;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        ReviewResultV1 reviewResultV1 = this.result;
        if (reviewResultV1 != null) {
            i10 = reviewResultV1.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "ReviewV1(status=" + this.status + ", result=" + this.result + ')';
    }
}
