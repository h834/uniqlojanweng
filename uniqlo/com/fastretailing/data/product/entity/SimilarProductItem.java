package com.fastretailing.data.product.entity;

import a0.a;
import a2.p;
import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SimilarProductsResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class SimilarProductItem {

    @b("colors")
    @NotNull
    private final List<SimilarProductColor> colors;

    @b("genderCategory")
    @NotNull
    private final String genderCategory;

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
    private final List<ProductPld> plds;

    @b("priceGroup")
    @NotNull
    private final String priceGroup;

    @b("prices")
    @NotNull
    private final ProductPriceSpa prices;

    @b("productId")
    @NotNull
    private final String productId;

    @b("productType")
    @NotNull
    private final String productType;

    @b("promotionText")
    private final String promotionText;

    @b("rating")
    @NotNull
    private final ProductRating rating;

    @b("representative")
    @NotNull
    private final ProductRepresentative representative;

    @b("sizes")
    @NotNull
    private final List<ProductSizeSpa> sizes;

    @b("storeStockOnly")
    private final Boolean storeStockOnly;

    @b("tags")
    private final List<SimilarProductTag> tags;

    public SimilarProductItem(@NotNull List<SimilarProductColor> colors, @NotNull String genderCategory, @NotNull ProductListImageSpa images, @NotNull String l1Id, @NotNull String name, @NotNull List<ProductPld> plds, @NotNull ProductPriceSpa prices, @NotNull String productId, @NotNull String productType, @NotNull String priceGroup, @NotNull ProductRating rating, @NotNull ProductRepresentative representative, String str, @NotNull List<ProductSizeSpa> sizes, Boolean bool, List<SimilarProductTag> list) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(genderCategory, "genderCategory");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(plds, "plds");
        Intrinsics.checkNotNullParameter(prices, "prices");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        Intrinsics.checkNotNullParameter(rating, "rating");
        Intrinsics.checkNotNullParameter(representative, "representative");
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        this.colors = colors;
        this.genderCategory = genderCategory;
        this.images = images;
        this.l1Id = l1Id;
        this.name = name;
        this.plds = plds;
        this.prices = prices;
        this.productId = productId;
        this.productType = productType;
        this.priceGroup = priceGroup;
        this.rating = rating;
        this.representative = representative;
        this.promotionText = str;
        this.sizes = sizes;
        this.storeStockOnly = bool;
        this.tags = list;
    }

    public static /* synthetic */ SimilarProductItem copy$default(SimilarProductItem similarProductItem, List list, String str, ProductListImageSpa productListImageSpa, String str2, String str3, List list2, ProductPriceSpa productPriceSpa, String str4, String str5, String str6, ProductRating productRating, ProductRepresentative productRepresentative, String str7, List list3, Boolean bool, List list4, int i10, Object obj) {
        List list5;
        String str8;
        ProductListImageSpa productListImageSpa2;
        String str9;
        String str10;
        List list6;
        ProductPriceSpa productPriceSpa2;
        String str11;
        String str12;
        String str13;
        ProductRating productRating2;
        ProductRepresentative productRepresentative2;
        String str14;
        List list7;
        Boolean bool2;
        List list8;
        if ((i10 & 1) != 0) {
            list5 = similarProductItem.colors;
        } else {
            list5 = list;
        }
        if ((i10 & 2) != 0) {
            str8 = similarProductItem.genderCategory;
        } else {
            str8 = str;
        }
        if ((i10 & 4) != 0) {
            productListImageSpa2 = similarProductItem.images;
        } else {
            productListImageSpa2 = productListImageSpa;
        }
        if ((i10 & 8) != 0) {
            str9 = similarProductItem.l1Id;
        } else {
            str9 = str2;
        }
        if ((i10 & 16) != 0) {
            str10 = similarProductItem.name;
        } else {
            str10 = str3;
        }
        if ((i10 & 32) != 0) {
            list6 = similarProductItem.plds;
        } else {
            list6 = list2;
        }
        if ((i10 & 64) != 0) {
            productPriceSpa2 = similarProductItem.prices;
        } else {
            productPriceSpa2 = productPriceSpa;
        }
        if ((i10 & 128) != 0) {
            str11 = similarProductItem.productId;
        } else {
            str11 = str4;
        }
        if ((i10 & 256) != 0) {
            str12 = similarProductItem.productType;
        } else {
            str12 = str5;
        }
        if ((i10 & 512) != 0) {
            str13 = similarProductItem.priceGroup;
        } else {
            str13 = str6;
        }
        if ((i10 & 1024) != 0) {
            productRating2 = similarProductItem.rating;
        } else {
            productRating2 = productRating;
        }
        if ((i10 & 2048) != 0) {
            productRepresentative2 = similarProductItem.representative;
        } else {
            productRepresentative2 = productRepresentative;
        }
        if ((i10 & 4096) != 0) {
            str14 = similarProductItem.promotionText;
        } else {
            str14 = str7;
        }
        if ((i10 & 8192) != 0) {
            list7 = similarProductItem.sizes;
        } else {
            list7 = list3;
        }
        List list9 = list7;
        if ((i10 & 16384) != 0) {
            bool2 = similarProductItem.storeStockOnly;
        } else {
            bool2 = bool;
        }
        if ((i10 & 32768) != 0) {
            list8 = similarProductItem.tags;
        } else {
            list8 = list4;
        }
        return similarProductItem.copy(list5, str8, productListImageSpa2, str9, str10, list6, productPriceSpa2, str11, str12, str13, productRating2, productRepresentative2, str14, list9, bool2, list8);
    }

    @NotNull
    public final List<SimilarProductColor> component1() {
        return this.colors;
    }

    @NotNull
    public final String component10() {
        return this.priceGroup;
    }

    @NotNull
    public final ProductRating component11() {
        return this.rating;
    }

    @NotNull
    public final ProductRepresentative component12() {
        return this.representative;
    }

    public final String component13() {
        return this.promotionText;
    }

    @NotNull
    public final List<ProductSizeSpa> component14() {
        return this.sizes;
    }

    public final Boolean component15() {
        return this.storeStockOnly;
    }

    public final List<SimilarProductTag> component16() {
        return this.tags;
    }

    @NotNull
    public final String component2() {
        return this.genderCategory;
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
    public final List<ProductPld> component6() {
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
        return this.productType;
    }

    @NotNull
    public final SimilarProductItem copy(@NotNull List<SimilarProductColor> colors, @NotNull String genderCategory, @NotNull ProductListImageSpa images, @NotNull String l1Id, @NotNull String name, @NotNull List<ProductPld> plds, @NotNull ProductPriceSpa prices, @NotNull String productId, @NotNull String productType, @NotNull String priceGroup, @NotNull ProductRating rating, @NotNull ProductRepresentative representative, String str, @NotNull List<ProductSizeSpa> sizes, Boolean bool, List<SimilarProductTag> list) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(genderCategory, "genderCategory");
        Intrinsics.checkNotNullParameter(images, "images");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(plds, "plds");
        Intrinsics.checkNotNullParameter(prices, "prices");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        Intrinsics.checkNotNullParameter(rating, "rating");
        Intrinsics.checkNotNullParameter(representative, "representative");
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        return new SimilarProductItem(colors, genderCategory, images, l1Id, name, plds, prices, productId, productType, priceGroup, rating, representative, str, sizes, bool, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimilarProductItem)) {
            return false;
        }
        SimilarProductItem similarProductItem = (SimilarProductItem) obj;
        if (Intrinsics.a(this.colors, similarProductItem.colors) && Intrinsics.a(this.genderCategory, similarProductItem.genderCategory) && Intrinsics.a(this.images, similarProductItem.images) && Intrinsics.a(this.l1Id, similarProductItem.l1Id) && Intrinsics.a(this.name, similarProductItem.name) && Intrinsics.a(this.plds, similarProductItem.plds) && Intrinsics.a(this.prices, similarProductItem.prices) && Intrinsics.a(this.productId, similarProductItem.productId) && Intrinsics.a(this.productType, similarProductItem.productType) && Intrinsics.a(this.priceGroup, similarProductItem.priceGroup) && Intrinsics.a(this.rating, similarProductItem.rating) && Intrinsics.a(this.representative, similarProductItem.representative) && Intrinsics.a(this.promotionText, similarProductItem.promotionText) && Intrinsics.a(this.sizes, similarProductItem.sizes) && Intrinsics.a(this.storeStockOnly, similarProductItem.storeStockOnly) && Intrinsics.a(this.tags, similarProductItem.tags)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<SimilarProductColor> getColors() {
        return this.colors;
    }

    @NotNull
    public final String getGenderCategory() {
        return this.genderCategory;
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
    public final List<ProductPld> getPlds() {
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
    public final String getProductType() {
        return this.productType;
    }

    public final String getPromotionText() {
        return this.promotionText;
    }

    @NotNull
    public final ProductRating getRating() {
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

    public final List<SimilarProductTag> getTags() {
        return this.tags;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = (this.representative.hashCode() + ((this.rating.hashCode() + a.d(this.priceGroup, a.d(this.productType, a.d(this.productId, (this.prices.hashCode() + p.c(this.plds, a.d(this.name, a.d(this.l1Id, (this.images.hashCode() + a.d(this.genderCategory, this.colors.hashCode() * 31, 31)) * 31, 31), 31), 31)) * 31, 31), 31), 31)) * 31)) * 31;
        String str = this.promotionText;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int c10 = p.c(this.sizes, (hashCode3 + hashCode) * 31, 31);
        Boolean bool = this.storeStockOnly;
        if (bool == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bool.hashCode();
        }
        int i11 = (c10 + hashCode2) * 31;
        List<SimilarProductTag> list = this.tags;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("SimilarProductItem(colors=");
        sb2.append(this.colors);
        sb2.append(", genderCategory=");
        sb2.append(this.genderCategory);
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
        sb2.append(", productType=");
        sb2.append(this.productType);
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
        sb2.append(this.storeStockOnly);
        sb2.append(", tags=");
        return x.j(sb2, this.tags, ')');
    }
}
