package com.fastretailing.data.product.entity;

import ag.x;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimilarProductsResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class SimilarPagination {

    @b("count")
    private final int count;

    @b("offset")
    private final int offset;

    @b("total")
    private final int total;

    public SimilarPagination(int i10, int i11, int i12) {
        this.count = i10;
        this.total = i11;
        this.offset = i12;
    }

    public static /* synthetic */ SimilarPagination copy$default(SimilarPagination similarPagination, int i10, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i10 = similarPagination.count;
        }
        if ((i13 & 2) != 0) {
            i11 = similarPagination.total;
        }
        if ((i13 & 4) != 0) {
            i12 = similarPagination.offset;
        }
        return similarPagination.copy(i10, i11, i12);
    }

    public final int component1() {
        return this.count;
    }

    public final int component2() {
        return this.total;
    }

    public final int component3() {
        return this.offset;
    }

    @NotNull
    public final SimilarPagination copy(int i10, int i11, int i12) {
        return new SimilarPagination(i10, i11, i12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimilarPagination)) {
            return false;
        }
        SimilarPagination similarPagination = (SimilarPagination) obj;
        if (this.count == similarPagination.count && this.total == similarPagination.total && this.offset == similarPagination.offset) {
            return true;
        }
        return false;
    }

    public final int getCount() {
        return this.count;
    }

    public final int getOffset() {
        return this.offset;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        return Integer.hashCode(this.offset) + x.c(this.total, Integer.hashCode(this.count) * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SimilarPagination(count=");
        sb2.append(this.count);
        sb2.append(", total=");
        sb2.append(this.total);
        sb2.append(", offset=");
        return androidx.activity.b.g(sb2, this.offset, ')');
    }
}
