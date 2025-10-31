package com.fastretailing.data.collection.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCollectionItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductCollectionItem {

    @b("inventories")
    private final CollectionInventories inventories;

    @b("product")
    private final CollectionProduct product;

    public ProductCollectionItem(CollectionProduct collectionProduct, CollectionInventories collectionInventories) {
        this.product = collectionProduct;
        this.inventories = collectionInventories;
    }

    public static /* synthetic */ ProductCollectionItem copy$default(ProductCollectionItem productCollectionItem, CollectionProduct collectionProduct, CollectionInventories collectionInventories, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            collectionProduct = productCollectionItem.product;
        }
        if ((i10 & 2) != 0) {
            collectionInventories = productCollectionItem.inventories;
        }
        return productCollectionItem.copy(collectionProduct, collectionInventories);
    }

    public final CollectionProduct component1() {
        return this.product;
    }

    public final CollectionInventories component2() {
        return this.inventories;
    }

    @NotNull
    public final ProductCollectionItem copy(CollectionProduct collectionProduct, CollectionInventories collectionInventories) {
        return new ProductCollectionItem(collectionProduct, collectionInventories);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductCollectionItem)) {
            return false;
        }
        ProductCollectionItem productCollectionItem = (ProductCollectionItem) obj;
        if (Intrinsics.a(this.product, productCollectionItem.product) && Intrinsics.a(this.inventories, productCollectionItem.inventories)) {
            return true;
        }
        return false;
    }

    public final CollectionInventories getInventories() {
        return this.inventories;
    }

    public final CollectionProduct getProduct() {
        return this.product;
    }

    public int hashCode() {
        int hashCode;
        CollectionProduct collectionProduct = this.product;
        int i10 = 0;
        if (collectionProduct == null) {
            hashCode = 0;
        } else {
            hashCode = collectionProduct.hashCode();
        }
        int i11 = hashCode * 31;
        CollectionInventories collectionInventories = this.inventories;
        if (collectionInventories != null) {
            i10 = collectionInventories.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "ProductCollectionItem(product=" + this.product + ", inventories=" + this.inventories + ')';
    }
}
