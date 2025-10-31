package com.fastretailing.data.search.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchProducts.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchProducts {

    @b("result")
    private final SearchProductResult result;

    @b("status")
    private final String status;

    public SearchProducts(String str, SearchProductResult searchProductResult) {
        this.status = str;
        this.result = searchProductResult;
    }

    public static /* synthetic */ SearchProducts copy$default(SearchProducts searchProducts, String str, SearchProductResult searchProductResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = searchProducts.status;
        }
        if ((i10 & 2) != 0) {
            searchProductResult = searchProducts.result;
        }
        return searchProducts.copy(str, searchProductResult);
    }

    public final String component1() {
        return this.status;
    }

    public final SearchProductResult component2() {
        return this.result;
    }

    @NotNull
    public final SearchProducts copy(String str, SearchProductResult searchProductResult) {
        return new SearchProducts(str, searchProductResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchProducts)) {
            return false;
        }
        SearchProducts searchProducts = (SearchProducts) obj;
        if (Intrinsics.a(this.status, searchProducts.status) && Intrinsics.a(this.result, searchProducts.result)) {
            return true;
        }
        return false;
    }

    public final SearchProductResult getResult() {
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
        SearchProductResult searchProductResult = this.result;
        if (searchProductResult != null) {
            i10 = searchProductResult.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "SearchProducts(status=" + this.status + ", result=" + this.result + ')';
    }
}
