package com.fastretailing.data.review.entity;

import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewResultV1.kt */
@Metadata
/* loaded from: classes.dex */
public final class ReviewResultV1 {

    @b("items")
    private final List<ReviewItemV1> items;

    @b("rating")
    private final ReviewRating rating;

    @b("total")
    private final Integer total;

    public ReviewResultV1(Integer num, List<ReviewItemV1> list, ReviewRating reviewRating) {
        this.total = num;
        this.items = list;
        this.rating = reviewRating;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ReviewResultV1 copy$default(ReviewResultV1 reviewResultV1, Integer num, List list, ReviewRating reviewRating, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            num = reviewResultV1.total;
        }
        if ((i10 & 2) != 0) {
            list = reviewResultV1.items;
        }
        if ((i10 & 4) != 0) {
            reviewRating = reviewResultV1.rating;
        }
        return reviewResultV1.copy(num, list, reviewRating);
    }

    public final Integer component1() {
        return this.total;
    }

    public final List<ReviewItemV1> component2() {
        return this.items;
    }

    public final ReviewRating component3() {
        return this.rating;
    }

    @NotNull
    public final ReviewResultV1 copy(Integer num, List<ReviewItemV1> list, ReviewRating reviewRating) {
        return new ReviewResultV1(num, list, reviewRating);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReviewResultV1)) {
            return false;
        }
        ReviewResultV1 reviewResultV1 = (ReviewResultV1) obj;
        if (Intrinsics.a(this.total, reviewResultV1.total) && Intrinsics.a(this.items, reviewResultV1.items) && Intrinsics.a(this.rating, reviewResultV1.rating)) {
            return true;
        }
        return false;
    }

    public final List<ReviewItemV1> getItems() {
        return this.items;
    }

    public final ReviewRating getRating() {
        return this.rating;
    }

    public final Integer getTotal() {
        return this.total;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        Integer num = this.total;
        int i10 = 0;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i11 = hashCode * 31;
        List<ReviewItemV1> list = this.items;
        if (list == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        ReviewRating reviewRating = this.rating;
        if (reviewRating != null) {
            i10 = reviewRating.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        return "ReviewResultV1(total=" + this.total + ", items=" + this.items + ", rating=" + this.rating + ')';
    }
}
