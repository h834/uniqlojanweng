package com.fastretailing.data.collection.entity;

import com.fastretailing.data.product.entity.ProductBase;
import com.fastretailing.data.product.entity.ProductBaseSku;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.ProductSku;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import java.util.List;
import kh.b;
import kotlin.Metadata;

/* compiled from: CollectionProduct.kt */
@Metadata
/* loaded from: classes.dex */
public final class CollectionProduct extends ProductBase {

    @b("flags")
    private final List<ProductFlag> flags;

    @b("isRepresentative")
    private final Boolean isRepresentative;

    @b("prices")
    private final SalesPriceSummary prices;

    @b("selectedColor")
    private final ProductColor selectedColor;

    @b("selectedPld")
    private final ProductPld selectedPld;

    @b("selectedSize")
    private final ProductSize selectedSize;

    @b("selectedSku")
    private final ProductSku selectedSku;

    public CollectionProduct(ProductColor productColor, ProductSize productSize, ProductPld productPld, SalesPriceSummary salesPriceSummary, List<ProductFlag> list, ProductSku productSku, Boolean bool, String str, String str2, String str3, String str4, String str5, List<String> list2, String str6, ProductBaseSku productBaseSku, ProductListImage productListImage, List<ProductColor> list3, boolean z10, boolean z11, List<ProductSize> list4, List<ProductPld> list5) {
        super(str, str2, str3, str4, str5, list2, str6, productBaseSku, productListImage, list3, z10, z11, list4, list5);
        this.selectedColor = productColor;
        this.selectedSize = productSize;
        this.selectedPld = productPld;
        this.prices = salesPriceSummary;
        this.flags = list;
        this.selectedSku = productSku;
        this.isRepresentative = bool;
    }

    public final List<ProductFlag> getFlags() {
        return this.flags;
    }

    public final SalesPriceSummary getPrices() {
        return this.prices;
    }

    public final ProductColor getSelectedColor() {
        return this.selectedColor;
    }

    public final ProductPld getSelectedPld() {
        return this.selectedPld;
    }

    public final ProductSize getSelectedSize() {
        return this.selectedSize;
    }

    public final ProductSku getSelectedSku() {
        return this.selectedSku;
    }

    public final Boolean isRepresentative() {
        return this.isRepresentative;
    }
}
