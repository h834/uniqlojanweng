package com.fastretailing.data.collection.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCollectionResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductCollectionResult {

    @b("items")
    private final List<ProductCollectionItem> items;

    @b("total")
    private final int total;

    public ProductCollectionResult(int i10, List<ProductCollectionItem> list) {
        this.total = i10;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ProductCollectionResult copy$default(ProductCollectionResult productCollectionResult, int i10, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = productCollectionResult.total;
        }
        if ((i11 & 2) != 0) {
            list = productCollectionResult.items;
        }
        return productCollectionResult.copy(i10, list);
    }

    public final int component1() {
        return this.total;
    }

    public final List<ProductCollectionItem> component2() {
        return this.items;
    }

    @NotNull
    public final ProductCollectionResult copy(int i10, List<ProductCollectionItem> list) {
        return new ProductCollectionResult(i10, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCollectionResult)) {
            return false;
        }
        ProductCollectionResult productCollectionResult = (ProductCollectionResult) obj;
        if (this.total == productCollectionResult.total && Intrinsics.a(this.items, productCollectionResult.items)) {
            return true;
        }
        return false;
    }

    public final List<ProductCollectionItem> getItems() {
        return this.items;
    }

    public final int getTotal() {
        return this.total;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = Integer.hashCode(this.total) * 31;
        List<ProductCollectionItem> list = this.items;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        return hashCode2 + hashCode;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductCollectionResult(total=");
        sb2.append(this.total);
        sb2.append(", items=");
        return x.j(sb2, this.items, ')');
    }
}
