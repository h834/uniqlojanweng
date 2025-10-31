package com.fastretailing.data.search.entity;

import ag.x;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchProductRatingRange.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchProductRatingRange {

    @b("accumulate")
    private final int accumulate;

    @b("count")
    private final int count;

    @b("key")
    private final float key;

    public SearchProductRatingRange(float f10, int i10, int i11) {
        this.key = f10;
        this.accumulate = i10;
        this.count = i11;
    }

    public static /* synthetic */ SearchProductRatingRange copy$default(SearchProductRatingRange searchProductRatingRange, float f10, int i10, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            f10 = searchProductRatingRange.key;
        }
        if ((i12 & 2) != 0) {
            i10 = searchProductRatingRange.accumulate;
        }
        if ((i12 & 4) != 0) {
            i11 = searchProductRatingRange.count;
        }
        return searchProductRatingRange.copy(f10, i10, i11);
    }

    public final float component1() {
        return this.key;
    }

    public final int component2() {
        return this.accumulate;
    }

    public final int component3() {
        return this.count;
    }

    @NotNull
    public final SearchProductRatingRange copy(float f10, int i10, int i11) {
        return new SearchProductRatingRange(f10, i10, i11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchProductRatingRange)) {
            return false;
        }
        SearchProductRatingRange searchProductRatingRange = (SearchProductRatingRange) obj;
        if (Float.compare(this.key, searchProductRatingRange.key) == 0 && this.accumulate == searchProductRatingRange.accumulate && this.count == searchProductRatingRange.count) {
            return true;
        }
        return false;
    }

    public final int getAccumulate() {
        return this.accumulate;
    }

    public final int getCount() {
        return this.count;
    }

    public final float getKey() {
        return this.key;
    }

    public int hashCode() {
        return Integer.hashCode(this.count) + x.c(this.accumulate, Float.hashCode(this.key) * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SearchProductRatingRange(key=");
        sb2.append(this.key);
        sb2.append(", accumulate=");
        sb2.append(this.accumulate);
        sb2.append(", count=");
        return androidx.activity.b.g(sb2, this.count, ')');
    }
}
