package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBarcodeReaderResultSpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductBarcodeReaderResultSpa {

    @b("color")
    private final ProductColorSpa color;

    @b("communicationCode")
    @NotNull
    private final String communicationCode;

    @b("display")
    private final Boolean display;

    @b("genderName")
    private final String genderName;

    @b("images")
    private final ProductListImageSpa images;

    @b("imsL2Id")
    @NotNull
    private final String imsL2Id;

    @b("l1Ids")
    private final List<String> l1Ids;

    @b("l2Id")
    @NotNull
    private final String l2Id;

    @b("name")
    private final String name;

    @b("pld")
    private final ProductPldSpa pld;

    @b("priceGroup")
    private final String priceGroup;

    @b("prices")
    private final SalesPriceSummarySpa prices;

    @b("productId")
    private final String productId;

    @b("rating")
    private final ProductRating rating;

    @b("representative")
    private final ProductRepresentative representative;

    @b("sales")
    private final Boolean sales;

    @b("size")
    private final ProductSizeSpa size;

    public ProductBarcodeReaderResultSpa(@NotNull String str, ProductColorSpa productColorSpa, Boolean bool, String str2, ProductListImageSpa productListImageSpa, @NotNull String str3, List<String> list, @NotNull String str4, String str5, ProductPldSpa productPldSpa, String str6, String str7, ProductRating productRating, ProductRepresentative productRepresentative, Boolean bool2, ProductSizeSpa productSizeSpa, SalesPriceSummarySpa salesPriceSummarySpa) {
        x.l(str, "communicationCode", str3, "imsL2Id", str4, "l2Id");
        this.communicationCode = str;
        this.color = productColorSpa;
        this.display = bool;
        this.genderName = str2;
        this.images = productListImageSpa;
        this.imsL2Id = str3;
        this.l1Ids = list;
        this.l2Id = str4;
        this.name = str5;
        this.pld = productPldSpa;
        this.priceGroup = str6;
        this.productId = str7;
        this.rating = productRating;
        this.representative = productRepresentative;
        this.sales = bool2;
        this.size = productSizeSpa;
        this.prices = salesPriceSummarySpa;
    }

    public final ProductColorSpa getColor() {
        return this.color;
    }

    @NotNull
    public final String getCommunicationCode() {
        return this.communicationCode;
    }

    public final Boolean getDisplay() {
        return this.display;
    }

    public final String getGenderName() {
        return this.genderName;
    }

    public final ProductListImageSpa getImages() {
        return this.images;
    }

    @NotNull
    public final String getImsL2Id() {
        return this.imsL2Id;
    }

    public final List<String> getL1Ids() {
        return this.l1Ids;
    }

    @NotNull
    public final String getL2Id() {
        return this.l2Id;
    }

    public final String getName() {
        return this.name;
    }

    public final ProductPldSpa getPld() {
        return this.pld;
    }

    public final String getPriceGroup() {
        return this.priceGroup;
    }

    public final SalesPriceSummarySpa getPrices() {
        return this.prices;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final ProductRating getRating() {
        return this.rating;
    }

    public final ProductRepresentative getRepresentative() {
        return this.representative;
    }

    public final Boolean getSales() {
        return this.sales;
    }

    public final ProductSizeSpa getSize() {
        return this.size;
    }
}
