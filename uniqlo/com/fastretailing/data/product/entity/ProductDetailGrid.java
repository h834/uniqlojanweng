package com.fastretailing.data.product.entity;

import a0.a;
import a2.p;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailGrid.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductDetailGrid {

    @b("colors")
    @NotNull
    private final List<ProductColorSpa> colors;

    @b("genderName")
    @NotNull
    private final String genderName;

    @b("images")
    @NotNull
    private final ProductListImageSpa images;

    @b("l1Id")
    @NotNull
    private final String l1Id;

    @b("name")
    @NotNull
    private final String name;

    @b("plds")
    @NotNull
    private final List<ProductPldSpa> plds;

    @b("priceGroup")
    @NotNull
    private final String priceGroup;

    @b("prices")
    @NotNull
    private final ProductPriceSpa prices;

    @b("productId")
    @NotNull
    private final String productId;

    @b("promotionText")
    private final String promotionText;

    @b("rating")
    @NotNull
    private final ProductCommonRating rating;

    @b("representative")
    @NotNull
    private final ProductRepresentative representative;

    @b("sizes")
    @NotNull
    private final List<ProductSizeSpa> sizes;

    @b("storeStockOnly")
    private final Boolean storeStockOnly;

    public ProductDetailGrid(@NotNull List<ProductColorSpa> colors, @NotNull String genderName, @NotNull ProductListImageSpa images, @NotNull String l1Id, @NotNull String name, @NotNull List<ProductPldSpa> plds, @NotNull ProductPriceSpa prices, @NotNull String productId, @NotNull String priceGroup, @NotNull ProductCommonRating rating, @NotNull ProductRepresentative representative, String str, @NotNull List<ProductSizeSpa> sizes, Boolean bool) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(genderName, "genderName");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(plds, "plds");
        Intrinsics.checkNotNullParameter(prices, "prices");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        Intrinsics.checkNotNullParameter(rating, "rating");
        Intrinsics.checkNotNullParameter(representative, "representative");
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        this.colors = colors;
        this.genderName = genderName;
        this.images = images;
        this.l1Id = l1Id;
        this.name = name;
        this.plds = plds;
        this.prices = prices;
        this.productId = productId;
        this.priceGroup = priceGroup;
        this.rating = rating;
        this.representative = representative;
        this.promotionText = str;
        this.sizes = sizes;
        this.storeStockOnly = bool;
    }

    public static /* synthetic */ ProductDetailGrid copy$default(ProductDetailGrid productDetailGrid, List list, String str, ProductListImageSpa productListImageSpa, String str2, String str3, List list2, ProductPriceSpa productPriceSpa, String str4, String str5, ProductCommonRating productCommonRating, ProductRepresentative productRepresentative, String str6, List list3, Boolean bool, int i10, Object obj) {
        List list4;
        String str7;
        ProductListImageSpa productListImageSpa2;
        String str8;
        String str9;
        List list5;
        ProductPriceSpa productPriceSpa2;
        String str10;
        String str11;
        ProductCommonRating productCommonRating2;
        ProductRepresentative productRepresentative2;
        String str12;
        List list6;
        Boolean bool2;
        if ((i10 & 1) != 0) {
            list4 = productDetailGrid.colors;
        } else {
            list4 = list;
        }
        if ((i10 & 2) != 0) {
            str7 = productDetailGrid.genderName;
        } else {
            str7 = str;
        }
        if ((i10 & 4) != 0) {
            productListImageSpa2 = productDetailGrid.images;
        } else {
            productListImageSpa2 = productListImageSpa;
        }
        if ((i10 & 8) != 0) {
            str8 = productDetailGrid.l1Id;
        } else {
            str8 = str2;
        }
        if ((i10 & 16) != 0) {
            str9 = productDetailGrid.name;
        } else {
            str9 = str3;
        }
        if ((i10 & 32) != 0) {
            list5 = productDetailGrid.plds;
        } else {
            list5 = list2;
        }
        if ((i10 & 64) != 0) {
            productPriceSpa2 = productDetailGrid.prices;
        } else {
            productPriceSpa2 = productPriceSpa;
        }
        if ((i10 & 128) != 0) {
            str10 = productDetailGrid.productId;
        } else {
            str10 = str4;
        }
        if ((i10 & 256) != 0) {
            str11 = productDetailGrid.priceGroup;
        } else {
            str11 = str5;
        }
        if ((i10 & 512) != 0) {
            productCommonRating2 = productDetailGrid.rating;
        } else {
            productCommonRating2 = productCommonRating;
        }
        if ((i10 & 1024) != 0) {
            productRepresentative2 = productDetailGrid.representative;
        } else {
            productRepresentative2 = productRepresentative;
        }
        if ((i10 & 2048) != 0) {
            str12 = productDetailGrid.promotionText;
        } else {
            str12 = str6;
        }
        if ((i10 & 4096) != 0) {
            list6 = productDetailGrid.sizes;
        } else {
            list6 = list3;
        }
        if ((i10 & 8192) != 0) {
            bool2 = productDetailGrid.storeStockOnly;
        } else {
            bool2 = bool;
        }
        return productDetailGrid.copy(list4, str7, productListImageSpa2, str8, str9, list5, productPriceSpa2, str10, str11, productCommonRating2, productRepresentative2, str12, list6, bool2);
    }

    @NotNull
    public final List<ProductColorSpa> component1() {
        return this.colors;
    }

    @NotNull
    public final ProductCommonRating component10() {
        return this.rating;
    }

    @NotNull
    public final ProductRepresentative component11() {
        return this.representative;
    }

    public final String component12() {
        return this.promotionText;
    }

    @NotNull
    public final List<ProductSizeSpa> component13() {
        return this.sizes;
    }

    public final Boolean component14() {
        return this.storeStockOnly;
    }

    @NotNull
    public final String component2() {
        return this.genderName;
    }

    @NotNull
    public final ProductListImageSpa component3() {
        return this.images;
    }

    @NotNull
    public final String component4() {
        return this.l1Id;
    }

    @NotNull
    public final String component5() {
        return this.name;
    }

    @NotNull
    public final List<ProductPldSpa> component6() {
        return this.plds;
    }

    @NotNull
    public final ProductPriceSpa component7() {
        return this.prices;
    }

    @NotNull
    public final String component8() {
        return this.productId;
    }

    @NotNull
    public final String component9() {
        return this.priceGroup;
    }

    @NotNull
    public final ProductDetailGrid copy(@NotNull List<ProductColorSpa> colors, @NotNull String genderName, @NotNull ProductListImageSpa images, @NotNull String l1Id, @NotNull String name, @NotNull List<ProductPldSpa> plds, @NotNull ProductPriceSpa prices, @NotNull String productId, @NotNull String priceGroup, @NotNull ProductCommonRating rating, @NotNull ProductRepresentative representative, String str, @NotNull List<ProductSizeSpa> sizes, Boolean bool) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(genderName, "genderName");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(plds, "plds");
        Intrinsics.checkNotNullParameter(prices, "prices");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        Intrinsics.checkNotNullParameter(rating, "rating");
        Intrinsics.checkNotNullParameter(representative, "representative");
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        return new ProductDetailGrid(colors, genderName, images, l1Id, name, plds, prices, productId, priceGroup, rating, representative, str, sizes, bool);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductDetailGrid)) {
            return false;
        }
        ProductDetailGrid productDetailGrid = (ProductDetailGrid) obj;
        if (Intrinsics.a(this.colors, productDetailGrid.colors) && Intrinsics.a(this.genderName, productDetailGrid.genderName) && Intrinsics.a(this.images, productDetailGrid.images) && Intrinsics.a(this.l1Id, productDetailGrid.l1Id) && Intrinsics.a(this.name, productDetailGrid.name) && Intrinsics.a(this.plds, productDetailGrid.plds) && Intrinsics.a(this.prices, productDetailGrid.prices) && Intrinsics.a(this.productId, productDetailGrid.productId) && Intrinsics.a(this.priceGroup, productDetailGrid.priceGroup) && Intrinsics.a(this.rating, productDetailGrid.rating) && Intrinsics.a(this.representative, productDetailGrid.representative) && Intrinsics.a(this.promotionText, productDetailGrid.promotionText) && Intrinsics.a(this.sizes, productDetailGrid.sizes) && Intrinsics.a(this.storeStockOnly, productDetailGrid.storeStockOnly)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<ProductColorSpa> getColors() {
        return this.colors;
    }

    @NotNull
    public final String getGenderName() {
        return this.genderName;
    }

    @NotNull
    public final ProductListImageSpa getImages() {
        return this.images;
    }

    @NotNull
    public final String getL1Id() {
        return this.l1Id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<ProductPldSpa> getPlds() {
        return this.plds;
    }

    @NotNull
    public final String getPriceGroup() {
        return this.priceGroup;
    }

    @NotNull
    public final ProductPriceSpa getPrices() {
        return this.prices;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionText() {
        return this.promotionText;
    }

    @NotNull
    public final ProductCommonRating getRating() {
        return this.rating;
    }

    @NotNull
    public final ProductRepresentative getRepresentative() {
        return this.representative;
    }

    @NotNull
    public final List<ProductSizeSpa> getSizes() {
        return this.sizes;
    }

    public final Boolean getStoreStockOnly() {
        return this.storeStockOnly;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = (this.representative.hashCode() + ((this.rating.hashCode() + a.d(this.priceGroup, a.d(this.productId, (this.prices.hashCode() + p.c(this.plds, a.d(this.name, a.d(this.l1Id, (this.images.hashCode() + a.d(this.genderName, this.colors.hashCode() * 31, 31)) * 31, 31), 31), 31)) * 31, 31), 31)) * 31)) * 31;
        String str = this.promotionText;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int c10 = p.c(this.sizes, (hashCode2 + hashCode) * 31, 31);
        Boolean bool = this.storeStockOnly;
        if (bool != null) {
            i10 = bool.hashCode();
        }
        return c10 + i10;
    }

    @NotNull
    public String toString() {
        return "ProductDetailGrid(colors=" + this.colors + ", genderName=" + this.genderName + ", images=" + this.images + ", l1Id=" + this.l1Id + ", name=" + this.name + ", plds=" + this.plds + ", prices=" + this.prices + ", productId=" + this.productId + ", priceGroup=" + this.priceGroup + ", rating=" + this.rating + ", representative=" + this.representative + ", promotionText=" + this.promotionText + ", sizes=" + this.sizes + ", storeStockOnly=" + this.storeStockOnly + ')';
    }
}
