package com.fastretailing.data.review.entity;

import a0.f;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import u8.g;
import w7.z;

/* compiled from: ReviewResultV2.kt */
@Metadata
/* loaded from: classes.dex */
public final class ReviewResultV2 {

    @b("breadcrumbs")
    private final g breadcrumbs;

    @b("isAuthorized")
    private final boolean isAuthorized;

    @b("reviews")
    private final List<ReviewItemV2> items;

    @b("pagination")
    private final z pagination;

    @b("rating")
    private final ReviewRating rating;

    public ReviewResultV2(z zVar, List<ReviewItemV2> list, ReviewRating reviewRating, g gVar, boolean z10) {
        this.pagination = zVar;
        this.items = list;
        this.rating = reviewRating;
        this.breadcrumbs = gVar;
        this.isAuthorized = z10;
    }

    public static /* synthetic */ ReviewResultV2 copy$default(ReviewResultV2 reviewResultV2, z zVar, List list, ReviewRating reviewRating, g gVar, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            zVar = reviewResultV2.pagination;
        }
        if ((i10 & 2) != 0) {
            list = reviewResultV2.items;
        }
        List list2 = list;
        if ((i10 & 4) != 0) {
            reviewRating = reviewResultV2.rating;
        }
        ReviewRating reviewRating2 = reviewRating;
        if ((i10 & 8) != 0) {
            gVar = reviewResultV2.breadcrumbs;
        }
        g gVar2 = gVar;
        if ((i10 & 16) != 0) {
            z10 = reviewResultV2.isAuthorized;
        }
        return reviewResultV2.copy(zVar, list2, reviewRating2, gVar2, z10);
    }

    public final z component1() {
        return this.pagination;
    }

    public final List<ReviewItemV2> component2() {
        return this.items;
    }

    public final ReviewRating component3() {
        return this.rating;
    }

    public final g component4() {
        return this.breadcrumbs;
    }

    public final boolean component5() {
        return this.isAuthorized;
    }

    @NotNull
    public final ReviewResultV2 copy(z zVar, List<ReviewItemV2> list, ReviewRating reviewRating, g gVar, boolean z10) {
        return new ReviewResultV2(zVar, list, reviewRating, gVar, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ReviewResultV2)) {
            return false;
        }
        ReviewResultV2 reviewResultV2 = (ReviewResultV2) obj;
        if (Intrinsics.a(this.pagination, reviewResultV2.pagination) && Intrinsics.a(this.items, reviewResultV2.items) && Intrinsics.a(this.rating, reviewResultV2.rating) && Intrinsics.a(this.breadcrumbs, reviewResultV2.breadcrumbs) && this.isAuthorized == reviewResultV2.isAuthorized) {
            return true;
        }
        return false;
    }

    public final g getBreadcrumbs() {
        return this.breadcrumbs;
    }

    public final List<ReviewItemV2> getItems() {
        return this.items;
    }

    public final z getPagination() {
        return this.pagination;
    }

    public final ReviewRating getRating() {
        return this.rating;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        z zVar = this.pagination;
        int i10 = 0;
        if (zVar == null) {
            hashCode = 0;
        } else {
            hashCode = zVar.hashCode();
        }
        int i11 = hashCode * 31;
        List<ReviewItemV2> list = this.items;
        if (list == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        ReviewRating reviewRating = this.rating;
        if (reviewRating == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = reviewRating.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        g gVar = this.breadcrumbs;
        if (gVar != null) {
            i10 = gVar.hashCode();
        }
        return Boolean.hashCode(this.isAuthorized) + ((i13 + i10) * 31);
    }

    public final boolean isAuthorized() {
        return this.isAuthorized;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ReviewResultV2(pagination=");
        sb2.append(this.pagination);
        sb2.append(", items=");
        sb2.append(this.items);
        sb2.append(", rating=");
        sb2.append(this.rating);
        sb2.append(", breadcrumbs=");
        sb2.append(this.breadcrumbs);
        sb2.append(", isAuthorized=");
        return f.l(sb2, this.isAuthorized, ')');
    }
}
