package com.fastretailing.data.search.entity;

import com.fastretailing.data.product.entity.ProductBase;
import com.fastretailing.data.product.entity.ProductBaseSku;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductRating;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchProductItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class SearchProductItem extends ProductBase {

    @b("flags")
    private final List<ProductFlag> flags;

    @b("prices")
    private final SalesPriceSummary prices;

    @b("rating")
    private final ProductRating rating;

    public SearchProductItem(SalesPriceSummary salesPriceSummary, List<ProductFlag> list, ProductRating productRating, String str, String str2, String str3, String str4, String str5, List<String> list2, String str6, ProductBaseSku productBaseSku, ProductListImage productListImage, List<ProductColor> list3, boolean z10, boolean z11, List<ProductSize> list4, List<ProductPld> list5) {
        super(str, str2, str3, str4, str5, list2, str6, productBaseSku, productListImage, list3, z10, z11, list4, list5);
        this.prices = salesPriceSummary;
        this.flags = list;
        this.rating = productRating;
    }

    public final List<ProductFlag> getFlags() {
        return this.flags;
    }

    public final SalesPriceSummary getPrices() {
        return this.prices;
    }

    public final ProductRating getRating() {
        return this.rating;
    }

    @Override // com.fastretailing.data.product.entity.ProductBase
    @NotNull
    public String toString() {
        return "SearchProductItem(prices=" + this.prices + ", flags=" + this.flags + ", rating=" + this.rating + ')';
    }
}
