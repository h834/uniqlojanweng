package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductTaxonomy.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductTaxonomy {

    @b("result")
    private final ProductTaxonomyResult result;

    @b("status")
    private final String status;

    public ProductTaxonomy(String str, ProductTaxonomyResult productTaxonomyResult) {
        this.status = str;
        this.result = productTaxonomyResult;
    }

    public static /* synthetic */ ProductTaxonomy copy$default(ProductTaxonomy productTaxonomy, String str, ProductTaxonomyResult productTaxonomyResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productTaxonomy.status;
        }
        if ((i10 & 2) != 0) {
            productTaxonomyResult = productTaxonomy.result;
        }
        return productTaxonomy.copy(str, productTaxonomyResult);
    }

    public final String component1() {
        return this.status;
    }

    public final ProductTaxonomyResult component2() {
        return this.result;
    }

    @NotNull
    public final ProductTaxonomy copy(String str, ProductTaxonomyResult productTaxonomyResult) {
        return new ProductTaxonomy(str, productTaxonomyResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductTaxonomy)) {
            return false;
        }
        ProductTaxonomy productTaxonomy = (ProductTaxonomy) obj;
        if (Intrinsics.a(this.status, productTaxonomy.status) && Intrinsics.a(this.result, productTaxonomy.result)) {
            return true;
        }
        return false;
    }

    public final ProductTaxonomyResult getResult() {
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
        ProductTaxonomyResult productTaxonomyResult = this.result;
        if (productTaxonomyResult != null) {
            i10 = productTaxonomyResult.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "ProductTaxonomy(status=" + this.status + ", result=" + this.result + ')';
    }
}
