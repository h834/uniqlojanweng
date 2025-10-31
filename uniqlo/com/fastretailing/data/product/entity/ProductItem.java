package com.fastretailing.data.product.entity;

import a0.a;
import a0.f;
import a2.p;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductItem {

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
    @NotNull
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
    private final boolean storeStockOnly;

    public ProductItem(@NotNull List<ProductColorSpa> colors, @NotNull String genderName, @NotNull ProductListImageSpa images, @NotNull String l1Id, @NotNull String name, @NotNull List<ProductPldSpa> plds, @NotNull ProductPriceSpa prices, @NotNull String productId, @NotNull String priceGroup, @NotNull ProductCommonRating rating, @NotNull ProductRepresentative representative, @NotNull String promotionText, @NotNull List<ProductSizeSpa> sizes, boolean z10) {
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
        Intrinsics.checkNotNullParameter(promotionText, "promotionText");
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
        this.promotionText = promotionText;
        this.sizes = sizes;
        this.storeStockOnly = z10;
    }

    public static /* synthetic */ ProductItem copy$default(ProductItem productItem, List list, String str, ProductListImageSpa productListImageSpa, String str2, String str3, List list2, ProductPriceSpa productPriceSpa, String str4, String str5, ProductCommonRating productCommonRating, ProductRepresentative productRepresentative, String str6, List list3, boolean z10, int i10, Object obj) {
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
        boolean z11;
        if ((i10 & 1) != 0) {
            list4 = productItem.colors;
        } else {
            list4 = list;
        }
        if ((i10 & 2) != 0) {
            str7 = productItem.genderName;
        } else {
            str7 = str;
        }
        if ((i10 & 4) != 0) {
            productListImageSpa2 = productItem.images;
        } else {
            productListImageSpa2 = productListImageSpa;
        }
        if ((i10 & 8) != 0) {
            str8 = productItem.l1Id;
        } else {
            str8 = str2;
        }
        if ((i10 & 16) != 0) {
            str9 = productItem.name;
        } else {
            str9 = str3;
        }
        if ((i10 & 32) != 0) {
            list5 = productItem.plds;
        } else {
            list5 = list2;
        }
        if ((i10 & 64) != 0) {
            productPriceSpa2 = productItem.prices;
        } else {
            productPriceSpa2 = productPriceSpa;
        }
        if ((i10 & 128) != 0) {
            str10 = productItem.productId;
        } else {
            str10 = str4;
        }
        if ((i10 & 256) != 0) {
            str11 = productItem.priceGroup;
        } else {
            str11 = str5;
        }
        if ((i10 & 512) != 0) {
            productCommonRating2 = productItem.rating;
        } else {
            productCommonRating2 = productCommonRating;
        }
        if ((i10 & 1024) != 0) {
            productRepresentative2 = productItem.representative;
        } else {
            productRepresentative2 = productRepresentative;
        }
        if ((i10 & 2048) != 0) {
            str12 = productItem.promotionText;
        } else {
            str12 = str6;
        }
        if ((i10 & 4096) != 0) {
            list6 = productItem.sizes;
        } else {
            list6 = list3;
        }
        if ((i10 & 8192) != 0) {
            z11 = productItem.storeStockOnly;
        } else {
            z11 = z10;
        }
        return productItem.copy(list4, str7, productListImageSpa2, str8, str9, list5, productPriceSpa2, str10, str11, productCommonRating2, productRepresentative2, str12, list6, z11);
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

    @NotNull
    public final String component12() {
        return this.promotionText;
    }

    @NotNull
    public final List<ProductSizeSpa> component13() {
        return this.sizes;
    }

    public final boolean component14() {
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
    public final ProductItem copy(@NotNull List<ProductColorSpa> colors, @NotNull String genderName, @NotNull ProductListImageSpa images, @NotNull String l1Id, @NotNull String name, @NotNull List<ProductPldSpa> plds, @NotNull ProductPriceSpa prices, @NotNull String productId, @NotNull String priceGroup, @NotNull ProductCommonRating rating, @NotNull ProductRepresentative representative, @NotNull String promotionText, @NotNull List<ProductSizeSpa> sizes, boolean z10) {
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
        Intrinsics.checkNotNullParameter(promotionText, "promotionText");
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        return new ProductItem(colors, genderName, images, l1Id, name, plds, prices, productId, priceGroup, rating, representative, promotionText, sizes, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductItem)) {
            return false;
        }
        ProductItem productItem = (ProductItem) obj;
        if (Intrinsics.a(this.colors, productItem.colors) && Intrinsics.a(this.genderName, productItem.genderName) && Intrinsics.a(this.images, productItem.images) && Intrinsics.a(this.l1Id, productItem.l1Id) && Intrinsics.a(this.name, productItem.name) && Intrinsics.a(this.plds, productItem.plds) && Intrinsics.a(this.prices, productItem.prices) && Intrinsics.a(this.productId, productItem.productId) && Intrinsics.a(this.priceGroup, productItem.priceGroup) && Intrinsics.a(this.rating, productItem.rating) && Intrinsics.a(this.representative, productItem.representative) && Intrinsics.a(this.promotionText, productItem.promotionText) && Intrinsics.a(this.sizes, productItem.sizes) && this.storeStockOnly == productItem.storeStockOnly) {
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

    @NotNull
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

    public final boolean getStoreStockOnly() {
        return this.storeStockOnly;
    }

    public int hashCode() {
        return Boolean.hashCode(this.storeStockOnly) + p.c(this.sizes, a.d(this.promotionText, (this.representative.hashCode() + ((this.rating.hashCode() + a.d(this.priceGroup, a.d(this.productId, (this.prices.hashCode() + p.c(this.plds, a.d(this.name, a.d(this.l1Id, (this.images.hashCode() + a.d(this.genderName, this.colors.hashCode() * 31, 31)) * 31, 31), 31), 31)) * 31, 31), 31)) * 31)) * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("ProductItem(colors=");
        sb2.append(this.colors);
        sb2.append(", genderName=");
        sb2.append(this.genderName);
        sb2.append(", images=");
        sb2.append(this.images);
        sb2.append(", l1Id=");
        sb2.append(this.l1Id);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", plds=");
        sb2.append(this.plds);
        sb2.append(", prices=");
        sb2.append(this.prices);
        sb2.append(", productId=");
        sb2.append(this.productId);
        sb2.append(", priceGroup=");
        sb2.append(this.priceGroup);
        sb2.append(", rating=");
        sb2.append(this.rating);
        sb2.append(", representative=");
        sb2.append(this.representative);
        sb2.append(", promotionText=");
        sb2.append(this.promotionText);
        sb2.append(", sizes=");
        sb2.append(this.sizes);
        sb2.append(", storeStockOnly=");
        return f.l(sb2, this.storeStockOnly, ')');
    }
}
