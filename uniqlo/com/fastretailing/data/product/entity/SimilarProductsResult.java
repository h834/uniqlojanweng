package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimilarProductsResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class SimilarProductsResult {

    @b("items")
    private final List<SimilarProductItem> items;

    @b("pagination")
    private final SimilarPagination pagination;

    public SimilarProductsResult(SimilarPagination similarPagination, List<SimilarProductItem> list) {
        this.pagination = similarPagination;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SimilarProductsResult copy$default(SimilarProductsResult similarProductsResult, SimilarPagination similarPagination, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            similarPagination = similarProductsResult.pagination;
        }
        if ((i10 & 2) != 0) {
            list = similarProductsResult.items;
        }
        return similarProductsResult.copy(similarPagination, list);
    }

    public final SimilarPagination component1() {
        return this.pagination;
    }

    public final List<SimilarProductItem> component2() {
        return this.items;
    }

    @NotNull
    public final SimilarProductsResult copy(SimilarPagination similarPagination, List<SimilarProductItem> list) {
        return new SimilarProductsResult(similarPagination, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimilarProductsResult)) {
            return false;
        }
        SimilarProductsResult similarProductsResult = (SimilarProductsResult) obj;
        if (Intrinsics.a(this.pagination, similarProductsResult.pagination) && Intrinsics.a(this.items, similarProductsResult.items)) {
            return true;
        }
        return false;
    }

    public final List<SimilarProductItem> getItems() {
        return this.items;
    }

    public final SimilarPagination getPagination() {
        return this.pagination;
    }

    public int hashCode() {
        int hashCode;
        SimilarPagination similarPagination = this.pagination;
        int i10 = 0;
        if (similarPagination == null) {
            hashCode = 0;
        } else {
            hashCode = similarPagination.hashCode();
        }
        int i11 = hashCode * 31;
        List<SimilarProductItem> list = this.items;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SimilarProductsResult(pagination=");
        sb2.append(this.pagination);
        sb2.append(", items=");
        return x.j(sb2, this.items, ')');
    }
}
