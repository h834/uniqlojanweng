package com.fastretailing.data.search.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchProductResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchProductResult {

    @b("aggregation")
    private final SearchProductAggregation aggregation;

    @b("items")
    private final List<SearchProductItem> items;

    @b("total")
    private final int total;

    public SearchProductResult(int i10, SearchProductAggregation searchProductAggregation, List<SearchProductItem> list) {
        this.total = i10;
        this.aggregation = searchProductAggregation;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SearchProductResult copy$default(SearchProductResult searchProductResult, int i10, SearchProductAggregation searchProductAggregation, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = searchProductResult.total;
        }
        if ((i11 & 2) != 0) {
            searchProductAggregation = searchProductResult.aggregation;
        }
        if ((i11 & 4) != 0) {
            list = searchProductResult.items;
        }
        return searchProductResult.copy(i10, searchProductAggregation, list);
    }

    public final int component1() {
        return this.total;
    }

    public final SearchProductAggregation component2() {
        return this.aggregation;
    }

    public final List<SearchProductItem> component3() {
        return this.items;
    }

    @NotNull
    public final SearchProductResult copy(int i10, SearchProductAggregation searchProductAggregation, List<SearchProductItem> list) {
        return new SearchProductResult(i10, searchProductAggregation, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchProductResult)) {
            return false;
        }
        SearchProductResult searchProductResult = (SearchProductResult) obj;
        if (this.total == searchProductResult.total && Intrinsics.a(this.aggregation, searchProductResult.aggregation) && Intrinsics.a(this.items, searchProductResult.items)) {
            return true;
        }
        return false;
    }

    public final SearchProductAggregation getAggregation() {
        return this.aggregation;
    }

    public final List<SearchProductItem> getItems() {
        return this.items;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.total) * 31;
        SearchProductAggregation searchProductAggregation = this.aggregation;
        int i10 = 0;
        if (searchProductAggregation == null) {
            hashCode = 0;
        } else {
            hashCode = searchProductAggregation.hashCode();
        }
        int i11 = (hashCode2 + hashCode) * 31;
        List<SearchProductItem> list = this.items;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SearchProductResult(total=");
        sb2.append(this.total);
        sb2.append(", aggregation=");
        sb2.append(this.aggregation);
        sb2.append(", items=");
        return x.j(sb2, this.items, ')');
    }
}
