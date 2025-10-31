package com.fastretailing.data.search.entity;

import ag.x;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchProductPriceRange.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchProductPriceRange {

    @b("docCount")
    private final int docCount;

    @b("from")
    private final float from;

    @b("key")
    private final String key;

    /* renamed from: to, reason: collision with root package name */
    @b("to")
    private final float f8157to;

    public SearchProductPriceRange(String str, float f10, float f11, int i10) {
        this.key = str;
        this.from = f10;
        this.f8157to = f11;
        this.docCount = i10;
    }

    public static /* synthetic */ SearchProductPriceRange copy$default(SearchProductPriceRange searchProductPriceRange, String str, float f10, float f11, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = searchProductPriceRange.key;
        }
        if ((i11 & 2) != 0) {
            f10 = searchProductPriceRange.from;
        }
        if ((i11 & 4) != 0) {
            f11 = searchProductPriceRange.f8157to;
        }
        if ((i11 & 8) != 0) {
            i10 = searchProductPriceRange.docCount;
        }
        return searchProductPriceRange.copy(str, f10, f11, i10);
    }

    public final String component1() {
        return this.key;
    }

    public final float component2() {
        return this.from;
    }

    public final float component3() {
        return this.f8157to;
    }

    public final int component4() {
        return this.docCount;
    }

    @NotNull
    public final SearchProductPriceRange copy(String str, float f10, float f11, int i10) {
        return new SearchProductPriceRange(str, f10, f11, i10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchProductPriceRange)) {
            return false;
        }
        SearchProductPriceRange searchProductPriceRange = (SearchProductPriceRange) obj;
        if (Intrinsics.a(this.key, searchProductPriceRange.key) && Float.compare(this.from, searchProductPriceRange.from) == 0 && Float.compare(this.f8157to, searchProductPriceRange.f8157to) == 0 && this.docCount == searchProductPriceRange.docCount) {
            return true;
        }
        return false;
    }

    public final int getDocCount() {
        return this.docCount;
    }

    public final float getFrom() {
        return this.from;
    }

    public final String getKey() {
        return this.key;
    }

    public final float getTo() {
        return this.f8157to;
    }

    public int hashCode() {
        int hashCode;
        String str = this.key;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return Integer.hashCode(this.docCount) + x.b(this.f8157to, x.b(this.from, hashCode * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SearchProductPriceRange(key=");
        sb2.append(this.key);
        sb2.append(", from=");
        sb2.append(this.from);
        sb2.append(", to=");
        sb2.append(this.f8157to);
        sb2.append(", docCount=");
        return androidx.activity.b.g(sb2, this.docCount, ')');
    }
}
