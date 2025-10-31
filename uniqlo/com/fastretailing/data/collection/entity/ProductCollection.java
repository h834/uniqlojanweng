package com.fastretailing.data.collection.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCollection.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductCollection {

    @b("result")
    private final ProductCollectionResult result;

    @b("status")
    private final String status;

    public ProductCollection(String str, ProductCollectionResult productCollectionResult) {
        this.status = str;
        this.result = productCollectionResult;
    }

    public static /* synthetic */ ProductCollection copy$default(ProductCollection productCollection, String str, ProductCollectionResult productCollectionResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = productCollection.status;
        }
        if ((i10 & 2) != 0) {
            productCollectionResult = productCollection.result;
        }
        return productCollection.copy(str, productCollectionResult);
    }

    public final String component1() {
        return this.status;
    }

    public final ProductCollectionResult component2() {
        return this.result;
    }

    @NotNull
    public final ProductCollection copy(String str, ProductCollectionResult productCollectionResult) {
        return new ProductCollection(str, productCollectionResult);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCollection)) {
            return false;
        }
        ProductCollection productCollection = (ProductCollection) obj;
        if (Intrinsics.a(this.status, productCollection.status) && Intrinsics.a(this.result, productCollection.result)) {
            return true;
        }
        return false;
    }

    public final ProductCollectionResult getResult() {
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
        ProductCollectionResult productCollectionResult = this.result;
        if (productCollectionResult != null) {
            i10 = productCollectionResult.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "ProductCollection(status=" + this.status + ", result=" + this.result + ')';
    }
}
