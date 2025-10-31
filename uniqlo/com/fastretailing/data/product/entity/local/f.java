package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.collection.entity.CollectionInventories;
import com.fastretailing.data.collection.entity.ProductCollectionItem;
import com.fastretailing.data.inventory.entity.EcInventory;
import com.fastretailing.data.inventory.entity.InventoryStockStatus;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductSalesPrice;
import com.fastretailing.data.product.entity.ProductSku;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import io.objectbox.relation.ToMany;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ProductCache.kt */
/* loaded from: classes.dex */
public final class f extends ms.j implements Function1<ProductCollectionItem, ProductCache> {

    /* renamed from: a, reason: collision with root package name */
    public static final f f8099a = new f();

    public f() {
        super(1);
    }

    @Override // kotlin.jvm.functions.Function1
    public final ProductCache invoke(ProductCollectionItem productCollectionItem) {
        ProductSalesPrice prices;
        ToMany<ProductColorCache> toMany;
        ToMany<ProductSkuCache> toMany2;
        boolean z10;
        InventoryStockStatus inventoryStockStatus;
        EcInventory ec2;
        EcInventory ec3;
        ProductCollectionItem it = productCollectionItem;
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(it, "<this>");
        ProductCache productCache = null;
        r2 = null;
        String str = null;
        if (it.getProduct() != null) {
            ProductCache productCache2 = new ProductCache(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, 0L, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, -1, 32767, null);
            productCache2.s0(it.getProduct().getProductId());
            productCache2.q0(it.getProduct().getPriceGroupSequence());
            productCache2.g0(it.getProduct().getL1Id());
            productCache2.n0(it.getProduct().getName());
            productCache2.d0(it.getProduct().getGenderName());
            productCache2.J0(it.getProduct().getTopCategories());
            productCache2.y0(it.getProduct().getRepColorDisplayCode());
            productCache2.z0(it.getProduct().getRepSku());
            productCache2.j0(it.getProduct().getListImages());
            ProductSku selectedSku = it.getProduct().getSelectedSku();
            if (selectedSku != null && (toMany2 = productCache2.skus) != null) {
                ProductSkuCache g4 = g.g(selectedSku, productCache2, true);
                Boolean isRepresentative = it.getProduct().isRepresentative();
                if (isRepresentative != null) {
                    z10 = isRepresentative.booleanValue();
                } else {
                    z10 = false;
                }
                g4.K(z10);
                CollectionInventories inventories = it.getInventories();
                if (inventories != null && (ec3 = inventories.getEc()) != null) {
                    inventoryStockStatus = ec3.getStockStatus();
                } else {
                    inventoryStockStatus = null;
                }
                g4.G(inventoryStockStatus);
                CollectionInventories inventories2 = it.getInventories();
                if (inventories2 != null && (ec2 = inventories2.getEc()) != null) {
                    str = ec2.getArrivalDescription();
                }
                g4.B(str);
                toMany2.add(g4);
            }
            ProductColor selectedColor = it.getProduct().getSelectedColor();
            if (selectedColor != null && (toMany = productCache2.colors) != null) {
                toMany.add(g.f(selectedColor, productCache2, true));
            }
            productCache2.A0(it.getProduct().getSalesAvailable());
            productCache2.b0(it.getProduct().getDisplayAvailable());
            productCache2.H0(it.getProduct().getSizes());
            productCache2.p0(it.getProduct().getPlds());
            productCache2.c0(it.getProduct().getFlags());
            SalesPriceSummary prices2 = it.getProduct().getPrices();
            if (prices2 != null) {
                productCache2.r0(prices2);
            } else {
                ProductSku selectedSku2 = it.getProduct().getSelectedSku();
                if (selectedSku2 != null && (prices = selectedSku2.getPrices()) != null) {
                    productCache2.r0(new SalesPriceSummary(prices.getCurrency(), (float) prices.getPrice(), prices.getDiscountFlag(), 0L, prices.getDualDisplayOriginalPrice(), false, null));
                }
            }
            productCache2.B0(it.getProduct().getSelectedPld());
            productCache2.C0(it.getProduct().getSelectedSize());
            productCache2.x0(System.currentTimeMillis());
            productCache = productCache2;
        }
        Intrinsics.c(productCache);
        return productCache;
    }
}
