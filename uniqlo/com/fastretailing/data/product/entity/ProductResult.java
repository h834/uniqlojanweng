package com.fastretailing.data.product.entity;

import java.util.List;
import java.util.Map;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductResult extends ProductBase {

    @b("alterations")
    private final Map<String, ProductAlteration> alterations;

    @b("catchCopy")
    private String catchCopy;

    @b("cmsPromotionalMessage")
    private final CmsPromotionalMessage cmsPromotionalMessage;

    @b("customerServiceInformation")
    private String customerServiceInformation;

    @b("designDetail")
    private final String designDetail;

    @b("flags")
    private List<ProductFlag> flags;

    @b("kingPromotion")
    private ProductKingPromotion kingPromotion;

    @b("l1Ids")
    private final List<String> l1Ids;

    @b("longDescription")
    private String longDescription;

    @b("material")
    private ProductMaterial material;

    @b("multiBuy")
    private ProductMultiBuy multiBuy;

    @b("promoConditionText")
    private final String promoConditionText;

    @b("promoId")
    private final String promoId;

    @b("rating")
    private ProductRating rating;

    @b("shortDescription")
    private String shortDescription;

    @b("sizeChartUrl")
    private String sizeChartUrl;

    @b("sizeInformation")
    private String sizeInformation;

    @b("skus")
    private final List<ProductSku> skus;

    @b("subImages")
    private List<ProductSubImage> subImages;

    @b("writeReviewAvailable")
    private final boolean writeReviewAvailable;

    public /* synthetic */ ProductResult(List list, String str, String str2, String str3, String str4, ProductRating productRating, String str5, String str6, String str7, String str8, ProductMultiBuy productMultiBuy, ProductKingPromotion productKingPromotion, List list2, ProductMaterial productMaterial, List list3, Map map, List list4, boolean z10, CmsPromotionalMessage cmsPromotionalMessage, String str9, String str10, String str11, String str12, String str13, List list5, String str14, ProductBaseSku productBaseSku, ProductListImage productListImage, List list6, boolean z11, boolean z12, List list7, List list8, String str15, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : list, (i10 & 2) != 0 ? null : str, (i10 & 4) != 0 ? null : str2, (i10 & 8) != 0 ? null : str3, (i10 & 16) != 0 ? null : str4, (i10 & 32) != 0 ? null : productRating, (i10 & 64) != 0 ? null : str5, (i10 & 128) != 0 ? null : str6, (i10 & 256) != 0 ? null : str7, (i10 & 512) != 0 ? null : str8, (i10 & 1024) != 0 ? null : productMultiBuy, (i10 & 2048) != 0 ? null : productKingPromotion, (i10 & 4096) != 0 ? null : list2, (i10 & 8192) != 0 ? null : productMaterial, (i10 & 16384) != 0 ? null : list3, (32768 & i10) != 0 ? null : map, (65536 & i10) != 0 ? null : list4, z10, (i10 & 262144) != 0 ? null : cmsPromotionalMessage, str9, str10, str11, str12, str13, list5, str14, productBaseSku, productListImage, list6, z11, z12, list7, list8, str15);
    }

    @NotNull
    public final ProductResult copy(List<ProductSubImage> list, String str, String str2, String str3, String str4, ProductRating productRating, String str5, String str6, ProductMultiBuy productMultiBuy, ProductKingPromotion productKingPromotion, List<ProductFlag> list2, ProductMaterial productMaterial, List<ProductSku> list3, Map<String, ProductAlteration> map, List<String> list4, boolean z10, String str7, String str8, String str9, String str10, String str11, List<String> list5, String str12, ProductBaseSku productBaseSku, ProductListImage productListImage, List<ProductColor> list6, boolean z11, boolean z12, List<ProductSize> list7, List<ProductPld> list8, String str13, String str14, CmsPromotionalMessage cmsPromotionalMessage, String str15) {
        return new ProductResult(list, str, str2, str3, str4, productRating, str5, str6, str13, str14, productMultiBuy, productKingPromotion, list2, productMaterial, list3, map, list4, z10, cmsPromotionalMessage, str7, str8, str9, str10, str11, list5, str12, productBaseSku, productListImage, list6, z11, z12, list7, list8, str15);
    }

    public final Map<String, ProductAlteration> getAlterations() {
        return this.alterations;
    }

    public final String getCatchCopy() {
        return this.catchCopy;
    }

    public final CmsPromotionalMessage getCmsPromotionalMessage() {
        return this.cmsPromotionalMessage;
    }

    public final String getCustomerServiceInformation() {
        return this.customerServiceInformation;
    }

    public final String getDesignDetail() {
        return this.designDetail;
    }

    public final List<ProductFlag> getFlags() {
        return this.flags;
    }

    public final ProductKingPromotion getKingPromotion() {
        return this.kingPromotion;
    }

    public final List<String> getL1Ids() {
        return this.l1Ids;
    }

    public final String getLongDescription() {
        return this.longDescription;
    }

    public final ProductMaterial getMaterial() {
        return this.material;
    }

    public final ProductMultiBuy getMultiBuy() {
        return this.multiBuy;
    }

    public final String getPromoConditionText() {
        return this.promoConditionText;
    }

    public final String getPromoId() {
        return this.promoId;
    }

    public final ProductRating getRating() {
        return this.rating;
    }

    public final String getShortDescription() {
        return this.shortDescription;
    }

    public final String getSizeChartUrl() {
        return this.sizeChartUrl;
    }

    public final String getSizeInformation() {
        return this.sizeInformation;
    }

    public final List<ProductSku> getSkus() {
        return this.skus;
    }

    public final List<ProductSubImage> getSubImages() {
        return this.subImages;
    }

    public final boolean getWriteReviewAvailable() {
        return this.writeReviewAvailable;
    }

    public final void setCatchCopy(String str) {
        this.catchCopy = str;
    }

    public final void setCustomerServiceInformation(String str) {
        this.customerServiceInformation = str;
    }

    public final void setFlags(List<ProductFlag> list) {
        this.flags = list;
    }

    public final void setKingPromotion(ProductKingPromotion productKingPromotion) {
        this.kingPromotion = productKingPromotion;
    }

    public final void setLongDescription(String str) {
        this.longDescription = str;
    }

    public final void setMaterial(ProductMaterial productMaterial) {
        this.material = productMaterial;
    }

    public final void setMultiBuy(ProductMultiBuy productMultiBuy) {
        this.multiBuy = productMultiBuy;
    }

    public final void setRating(ProductRating productRating) {
        this.rating = productRating;
    }

    public final void setShortDescription(String str) {
        this.shortDescription = str;
    }

    public final void setSizeChartUrl(String str) {
        this.sizeChartUrl = str;
    }

    public final void setSizeInformation(String str) {
        this.sizeInformation = str;
    }

    public final void setSubImages(List<ProductSubImage> list) {
        this.subImages = list;
    }

    public ProductResult(List<ProductSubImage> list, String str, String str2, String str3, String str4, ProductRating productRating, String str5, String str6, String str7, String str8, ProductMultiBuy productMultiBuy, ProductKingPromotion productKingPromotion, List<ProductFlag> list2, ProductMaterial productMaterial, List<ProductSku> list3, Map<String, ProductAlteration> map, List<String> list4, boolean z10, CmsPromotionalMessage cmsPromotionalMessage, String str9, String str10, String str11, String str12, String str13, List<String> list5, String str14, ProductBaseSku productBaseSku, ProductListImage productListImage, List<ProductColor> list6, boolean z11, boolean z12, List<ProductSize> list7, List<ProductPld> list8, String str15) {
        super(str9, str10, str11, str12, str13, list5, str14, productBaseSku, productListImage, list6, z11, z12, list7, list8);
        this.subImages = list;
        this.catchCopy = str;
        this.shortDescription = str2;
        this.longDescription = str3;
        this.customerServiceInformation = str4;
        this.rating = productRating;
        this.sizeInformation = str5;
        this.sizeChartUrl = str6;
        this.promoId = str7;
        this.promoConditionText = str8;
        this.multiBuy = productMultiBuy;
        this.kingPromotion = productKingPromotion;
        this.flags = list2;
        this.material = productMaterial;
        this.skus = list3;
        this.alterations = map;
        this.l1Ids = list4;
        this.writeReviewAvailable = z10;
        this.cmsPromotionalMessage = cmsPromotionalMessage;
        this.designDetail = str15;
    }
}
