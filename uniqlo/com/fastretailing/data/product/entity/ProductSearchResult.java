package com.fastretailing.data.product.entity;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductSearchResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductSearchResult {

    @NotNull
    private ProductResultSpa result;
    private List<String> searchColorCondition;

    public ProductSearchResult(List<String> list, @NotNull ProductResultSpa result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.searchColorCondition = list;
        this.result = result;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductSearchResult copy$default(ProductSearchResult productSearchResult, List list, ProductResultSpa productResultSpa, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = productSearchResult.searchColorCondition;
        }
        if ((i10 & 2) != 0) {
            productResultSpa = productSearchResult.result;
        }
        return productSearchResult.copy(list, productResultSpa);
    }

    public final List<String> component1() {
        return this.searchColorCondition;
    }

    @NotNull
    public final ProductResultSpa component2() {
        return this.result;
    }

    @NotNull
    public final ProductSearchResult copy(List<String> list, @NotNull ProductResultSpa result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new ProductSearchResult(list, result);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductSearchResult)) {
            return false;
        }
        ProductSearchResult productSearchResult = (ProductSearchResult) obj;
        if (Intrinsics.a(this.searchColorCondition, productSearchResult.searchColorCondition) && Intrinsics.a(this.result, productSearchResult.result)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final ProductResultSpa getResult() {
        return this.result;
    }

    public final List<String> getSearchColorCondition() {
        return this.searchColorCondition;
    }

    public int hashCode() {
        int hashCode;
        List<String> list = this.searchColorCondition;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        return this.result.hashCode() + (hashCode * 31);
    }

    public final void setResult(@NotNull ProductResultSpa productResultSpa) {
        Intrinsics.checkNotNullParameter(productResultSpa, "<set-?>");
        this.result = productResultSpa;
    }

    public final void setSearchColorCondition(List<String> list) {
        this.searchColorCondition = list;
    }

    @NotNull
    public String toString() {
        return "ProductSearchResult(searchColorCondition=" + this.searchColorCondition + ", result=" + this.result + ')';
    }
}
