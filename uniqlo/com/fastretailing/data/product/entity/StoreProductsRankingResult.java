package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreProductsRankingResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class StoreProductsRankingResult {

    @b("aggregations")
    private final ProductAggregations aggregations;

    @b("items")
    private final List<ProductDetailGrid> items;

    public StoreProductsRankingResult(ProductAggregations productAggregations, List<ProductDetailGrid> list) {
        this.aggregations = productAggregations;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StoreProductsRankingResult copy$default(StoreProductsRankingResult storeProductsRankingResult, ProductAggregations productAggregations, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            productAggregations = storeProductsRankingResult.aggregations;
        }
        if ((i10 & 2) != 0) {
            list = storeProductsRankingResult.items;
        }
        return storeProductsRankingResult.copy(productAggregations, list);
    }

    public final ProductAggregations component1() {
        return this.aggregations;
    }

    public final List<ProductDetailGrid> component2() {
        return this.items;
    }

    @NotNull
    public final StoreProductsRankingResult copy(ProductAggregations productAggregations, List<ProductDetailGrid> list) {
        return new StoreProductsRankingResult(productAggregations, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof StoreProductsRankingResult)) {
            return false;
        }
        StoreProductsRankingResult storeProductsRankingResult = (StoreProductsRankingResult) obj;
        if (Intrinsics.a(this.aggregations, storeProductsRankingResult.aggregations) && Intrinsics.a(this.items, storeProductsRankingResult.items)) {
            return true;
        }
        return false;
    }

    public final ProductAggregations getAggregations() {
        return this.aggregations;
    }

    public final List<ProductDetailGrid> getItems() {
        return this.items;
    }

    public int hashCode() {
        int hashCode;
        ProductAggregations productAggregations = this.aggregations;
        int i10 = 0;
        if (productAggregations == null) {
            hashCode = 0;
        } else {
            hashCode = productAggregations.hashCode();
        }
        int i11 = hashCode * 31;
        List<ProductDetailGrid> list = this.items;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("StoreProductsRankingResult(aggregations=");
        sb2.append(this.aggregations);
        sb2.append(", items=");
        return x.j(sb2, this.items, ')');
    }
}
