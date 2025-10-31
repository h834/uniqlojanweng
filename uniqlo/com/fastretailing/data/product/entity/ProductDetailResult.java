package com.fastretailing.data.product.entity;

import a0.a;
import a0.f;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductDetailResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class ProductDetailResult {

    @b("breadcrumbs")
    private final Breadcrumbs breadcrumbs;

    @b("careInstruction")
    private final String careInstruction;

    @b("cmsPromotionalMessage")
    private final CmsPromotionalMessage cmsPromotionalMessage;

    @b("colors")
    private final List<ProductColorSpa> colors;

    @b("composition")
    private final String composition;

    @b("designDetail")
    private final String designDetail;

    @b("freeInformation")
    private final String freeInformation;

    @b("genderName")
    private final String genderName;

    @b("images")
    private final ProductImagesSpa images;
    private final boolean isFlowerProduct;

    @b("l1Ids")
    private final List<String> l1Ids;

    @b("l2s")
    private final List<L2> l2s;

    @b("longDescription")
    private final String longDescription;

    @b("name")
    private final String name;

    @b("nextModelProducts")
    private final List<NextModelProductsSpa> nextModelProducts;

    @b("plds")
    private final List<ProductPldSpa> plds;

    @b("priceGroup")
    private final String priceGroup;

    @b("productId")
    @NotNull
    private final String productId;

    @b("productSync")
    @NotNull
    private final ProductSync productSync;

    @b("productType")
    private final String productType;

    @b("promoConditionText")
    private final String promoConditionText;

    @b("promoId")
    private final String promoId;

    @b("promoType")
    private final Integer promoType;

    @b("promotionText")
    private final String promotionText;

    @b("purchaseLimit")
    private final PurchaseLimit purchaseLimit;

    @b("rating")
    private final ProductRating rating;

    @b("representative")
    private final ProductRepresentative representative;

    @b("shortDescription")
    private final String shortDescription;

    @b("sizeChartUrl")
    private final String sizeChartUrl;

    @b("sizeInformation")
    private final String sizeInformation;

    @b("sizes")
    private final List<ProductSizeSpa> sizes;

    @b("tags")
    private final List<ProductTag> tags;

    @b("taxPolicy")
    private final String taxPolicy;

    @b("topCategories")
    @NotNull
    private final List<String> topCategories;

    @b("washingInformation")
    private final String washingInformation;

    @b("writeReviewAvailable")
    private final Boolean writeReviewAvailable;

    public ProductDetailResult(@NotNull List<String> topCategories, @NotNull String productId, String str, @NotNull ProductSync productSync, Breadcrumbs breadcrumbs, String str2, List<ProductColorSpa> list, String str3, String str4, String str5, String str6, ProductImagesSpa productImagesSpa, List<String> list2, List<L2> list3, String str7, String str8, List<ProductPldSpa> list4, String str9, String str10, String str11, String str12, Integer num, ProductRating productRating, ProductRepresentative productRepresentative, String str13, String str14, String str15, List<ProductSizeSpa> list5, String str16, PurchaseLimit purchaseLimit, String str17, Boolean bool, List<NextModelProductsSpa> list6, List<ProductTag> list7, boolean z10, CmsPromotionalMessage cmsPromotionalMessage) {
        Intrinsics.checkNotNullParameter(topCategories, "topCategories");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productSync, "productSync");
        this.topCategories = topCategories;
        this.productId = productId;
        this.productType = str;
        this.productSync = productSync;
        this.breadcrumbs = breadcrumbs;
        this.careInstruction = str2;
        this.colors = list;
        this.composition = str3;
        this.designDetail = str4;
        this.freeInformation = str5;
        this.genderName = str6;
        this.images = productImagesSpa;
        this.l1Ids = list2;
        this.l2s = list3;
        this.longDescription = str7;
        this.name = str8;
        this.plds = list4;
        this.priceGroup = str9;
        this.promoConditionText = str10;
        this.promotionText = str11;
        this.promoId = str12;
        this.promoType = num;
        this.rating = productRating;
        this.representative = productRepresentative;
        this.shortDescription = str13;
        this.sizeChartUrl = str14;
        this.sizeInformation = str15;
        this.sizes = list5;
        this.washingInformation = str16;
        this.purchaseLimit = purchaseLimit;
        this.taxPolicy = str17;
        this.writeReviewAvailable = bool;
        this.nextModelProducts = list6;
        this.tags = list7;
        this.isFlowerProduct = z10;
        this.cmsPromotionalMessage = cmsPromotionalMessage;
    }

    @NotNull
    public final List<String> component1() {
        return this.topCategories;
    }

    public final String component10() {
        return this.freeInformation;
    }

    public final String component11() {
        return this.genderName;
    }

    public final ProductImagesSpa component12() {
        return this.images;
    }

    public final List<String> component13() {
        return this.l1Ids;
    }

    public final List<L2> component14() {
        return this.l2s;
    }

    public final String component15() {
        return this.longDescription;
    }

    public final String component16() {
        return this.name;
    }

    public final List<ProductPldSpa> component17() {
        return this.plds;
    }

    public final String component18() {
        return this.priceGroup;
    }

    public final String component19() {
        return this.promoConditionText;
    }

    @NotNull
    public final String component2() {
        return this.productId;
    }

    public final String component20() {
        return this.promotionText;
    }

    public final String component21() {
        return this.promoId;
    }

    public final Integer component22() {
        return this.promoType;
    }

    public final ProductRating component23() {
        return this.rating;
    }

    public final ProductRepresentative component24() {
        return this.representative;
    }

    public final String component25() {
        return this.shortDescription;
    }

    public final String component26() {
        return this.sizeChartUrl;
    }

    public final String component27() {
        return this.sizeInformation;
    }

    public final List<ProductSizeSpa> component28() {
        return this.sizes;
    }

    public final String component29() {
        return this.washingInformation;
    }

    public final String component3() {
        return this.productType;
    }

    public final PurchaseLimit component30() {
        return this.purchaseLimit;
    }

    public final String component31() {
        return this.taxPolicy;
    }

    public final Boolean component32() {
        return this.writeReviewAvailable;
    }

    public final List<NextModelProductsSpa> component33() {
        return this.nextModelProducts;
    }

    public final List<ProductTag> component34() {
        return this.tags;
    }

    public final boolean component35() {
        return this.isFlowerProduct;
    }

    public final CmsPromotionalMessage component36() {
        return this.cmsPromotionalMessage;
    }

    @NotNull
    public final ProductSync component4() {
        return this.productSync;
    }

    public final Breadcrumbs component5() {
        return this.breadcrumbs;
    }

    public final String component6() {
        return this.careInstruction;
    }

    public final List<ProductColorSpa> component7() {
        return this.colors;
    }

    public final String component8() {
        return this.composition;
    }

    public final String component9() {
        return this.designDetail;
    }

    @NotNull
    public final ProductDetailResult copy(@NotNull List<String> topCategories, @NotNull String productId, String str, @NotNull ProductSync productSync, Breadcrumbs breadcrumbs, String str2, List<ProductColorSpa> list, String str3, String str4, String str5, String str6, ProductImagesSpa productImagesSpa, List<String> list2, List<L2> list3, String str7, String str8, List<ProductPldSpa> list4, String str9, String str10, String str11, String str12, Integer num, ProductRating productRating, ProductRepresentative productRepresentative, String str13, String str14, String str15, List<ProductSizeSpa> list5, String str16, PurchaseLimit purchaseLimit, String str17, Boolean bool, List<NextModelProductsSpa> list6, List<ProductTag> list7, boolean z10, CmsPromotionalMessage cmsPromotionalMessage) {
        Intrinsics.checkNotNullParameter(topCategories, "topCategories");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productSync, "productSync");
        return new ProductDetailResult(topCategories, productId, str, productSync, breadcrumbs, str2, list, str3, str4, str5, str6, productImagesSpa, list2, list3, str7, str8, list4, str9, str10, str11, str12, num, productRating, productRepresentative, str13, str14, str15, list5, str16, purchaseLimit, str17, bool, list6, list7, z10, cmsPromotionalMessage);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ProductDetailResult)) {
            return false;
        }
        ProductDetailResult productDetailResult = (ProductDetailResult) obj;
        if (Intrinsics.a(this.topCategories, productDetailResult.topCategories) && Intrinsics.a(this.productId, productDetailResult.productId) && Intrinsics.a(this.productType, productDetailResult.productType) && Intrinsics.a(this.productSync, productDetailResult.productSync) && Intrinsics.a(this.breadcrumbs, productDetailResult.breadcrumbs) && Intrinsics.a(this.careInstruction, productDetailResult.careInstruction) && Intrinsics.a(this.colors, productDetailResult.colors) && Intrinsics.a(this.composition, productDetailResult.composition) && Intrinsics.a(this.designDetail, productDetailResult.designDetail) && Intrinsics.a(this.freeInformation, productDetailResult.freeInformation) && Intrinsics.a(this.genderName, productDetailResult.genderName) && Intrinsics.a(this.images, productDetailResult.images) && Intrinsics.a(this.l1Ids, productDetailResult.l1Ids) && Intrinsics.a(this.l2s, productDetailResult.l2s) && Intrinsics.a(this.longDescription, productDetailResult.longDescription) && Intrinsics.a(this.name, productDetailResult.name) && Intrinsics.a(this.plds, productDetailResult.plds) && Intrinsics.a(this.priceGroup, productDetailResult.priceGroup) && Intrinsics.a(this.promoConditionText, productDetailResult.promoConditionText) && Intrinsics.a(this.promotionText, productDetailResult.promotionText) && Intrinsics.a(this.promoId, productDetailResult.promoId) && Intrinsics.a(this.promoType, productDetailResult.promoType) && Intrinsics.a(this.rating, productDetailResult.rating) && Intrinsics.a(this.representative, productDetailResult.representative) && Intrinsics.a(this.shortDescription, productDetailResult.shortDescription) && Intrinsics.a(this.sizeChartUrl, productDetailResult.sizeChartUrl) && Intrinsics.a(this.sizeInformation, productDetailResult.sizeInformation) && Intrinsics.a(this.sizes, productDetailResult.sizes) && Intrinsics.a(this.washingInformation, productDetailResult.washingInformation) && Intrinsics.a(this.purchaseLimit, productDetailResult.purchaseLimit) && Intrinsics.a(this.taxPolicy, productDetailResult.taxPolicy) && Intrinsics.a(this.writeReviewAvailable, productDetailResult.writeReviewAvailable) && Intrinsics.a(this.nextModelProducts, productDetailResult.nextModelProducts) && Intrinsics.a(this.tags, productDetailResult.tags) && this.isFlowerProduct == productDetailResult.isFlowerProduct && Intrinsics.a(this.cmsPromotionalMessage, productDetailResult.cmsPromotionalMessage)) {
            return true;
        }
        return false;
    }

    public final Breadcrumbs getBreadcrumbs() {
        return this.breadcrumbs;
    }

    public final String getCareInstruction() {
        return this.careInstruction;
    }

    public final CmsPromotionalMessage getCmsPromotionalMessage() {
        return this.cmsPromotionalMessage;
    }

    public final List<ProductColorSpa> getColors() {
        return this.colors;
    }

    public final String getComposition() {
        return this.composition;
    }

    public final String getDesignDetail() {
        return this.designDetail;
    }

    public final String getFreeInformation() {
        return this.freeInformation;
    }

    public final String getGenderName() {
        return this.genderName;
    }

    public final ProductImagesSpa getImages() {
        return this.images;
    }

    public final List<String> getL1Ids() {
        return this.l1Ids;
    }

    public final List<L2> getL2s() {
        return this.l2s;
    }

    public final String getLongDescription() {
        return this.longDescription;
    }

    public final String getName() {
        return this.name;
    }

    public final List<NextModelProductsSpa> getNextModelProducts() {
        return this.nextModelProducts;
    }

    public final List<ProductPldSpa> getPlds() {
        return this.plds;
    }

    public final String getPriceGroup() {
        return this.priceGroup;
    }

    @NotNull
    public final String getProductId() {
        return this.productId;
    }

    @NotNull
    public final ProductSync getProductSync() {
        return this.productSync;
    }

    public final String getProductType() {
        return this.productType;
    }

    public final String getPromoConditionText() {
        return this.promoConditionText;
    }

    public final String getPromoId() {
        return this.promoId;
    }

    public final Integer getPromoType() {
        return this.promoType;
    }

    public final String getPromotionText() {
        return this.promotionText;
    }

    public final PurchaseLimit getPurchaseLimit() {
        return this.purchaseLimit;
    }

    public final ProductRating getRating() {
        return this.rating;
    }

    public final ProductRepresentative getRepresentative() {
        return this.representative;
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

    public final List<ProductSizeSpa> getSizes() {
        return this.sizes;
    }

    public final List<ProductTag> getTags() {
        return this.tags;
    }

    public final String getTaxPolicy() {
        return this.taxPolicy;
    }

    @NotNull
    public final List<String> getTopCategories() {
        return this.topCategories;
    }

    public final String getWashingInformation() {
        return this.washingInformation;
    }

    public final Boolean getWriteReviewAvailable() {
        return this.writeReviewAvailable;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int hashCode12;
        int hashCode13;
        int hashCode14;
        int hashCode15;
        int hashCode16;
        int hashCode17;
        int hashCode18;
        int hashCode19;
        int hashCode20;
        int hashCode21;
        int hashCode22;
        int hashCode23;
        int hashCode24;
        int hashCode25;
        int hashCode26;
        int hashCode27;
        int hashCode28;
        int hashCode29;
        int hashCode30;
        int hashCode31;
        int d5 = a.d(this.productId, this.topCategories.hashCode() * 31, 31);
        String str = this.productType;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode32 = (this.productSync.hashCode() + ((d5 + hashCode) * 31)) * 31;
        Breadcrumbs breadcrumbs = this.breadcrumbs;
        if (breadcrumbs == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = breadcrumbs.hashCode();
        }
        int i11 = (hashCode32 + hashCode2) * 31;
        String str2 = this.careInstruction;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        List<ProductColorSpa> list = this.colors;
        if (list == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        String str3 = this.composition;
        if (str3 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str3.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        String str4 = this.designDetail;
        if (str4 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str4.hashCode();
        }
        int i15 = (i14 + hashCode6) * 31;
        String str5 = this.freeInformation;
        if (str5 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str5.hashCode();
        }
        int i16 = (i15 + hashCode7) * 31;
        String str6 = this.genderName;
        if (str6 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str6.hashCode();
        }
        int i17 = (i16 + hashCode8) * 31;
        ProductImagesSpa productImagesSpa = this.images;
        if (productImagesSpa == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = productImagesSpa.hashCode();
        }
        int i18 = (i17 + hashCode9) * 31;
        List<String> list2 = this.l1Ids;
        if (list2 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = list2.hashCode();
        }
        int i19 = (i18 + hashCode10) * 31;
        List<L2> list3 = this.l2s;
        if (list3 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = list3.hashCode();
        }
        int i20 = (i19 + hashCode11) * 31;
        String str7 = this.longDescription;
        if (str7 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str7.hashCode();
        }
        int i21 = (i20 + hashCode12) * 31;
        String str8 = this.name;
        if (str8 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str8.hashCode();
        }
        int i22 = (i21 + hashCode13) * 31;
        List<ProductPldSpa> list4 = this.plds;
        if (list4 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = list4.hashCode();
        }
        int i23 = (i22 + hashCode14) * 31;
        String str9 = this.priceGroup;
        if (str9 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = str9.hashCode();
        }
        int i24 = (i23 + hashCode15) * 31;
        String str10 = this.promoConditionText;
        if (str10 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = str10.hashCode();
        }
        int i25 = (i24 + hashCode16) * 31;
        String str11 = this.promotionText;
        if (str11 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = str11.hashCode();
        }
        int i26 = (i25 + hashCode17) * 31;
        String str12 = this.promoId;
        if (str12 == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = str12.hashCode();
        }
        int i27 = (i26 + hashCode18) * 31;
        Integer num = this.promoType;
        if (num == null) {
            hashCode19 = 0;
        } else {
            hashCode19 = num.hashCode();
        }
        int i28 = (i27 + hashCode19) * 31;
        ProductRating productRating = this.rating;
        if (productRating == null) {
            hashCode20 = 0;
        } else {
            hashCode20 = productRating.hashCode();
        }
        int i29 = (i28 + hashCode20) * 31;
        ProductRepresentative productRepresentative = this.representative;
        if (productRepresentative == null) {
            hashCode21 = 0;
        } else {
            hashCode21 = productRepresentative.hashCode();
        }
        int i30 = (i29 + hashCode21) * 31;
        String str13 = this.shortDescription;
        if (str13 == null) {
            hashCode22 = 0;
        } else {
            hashCode22 = str13.hashCode();
        }
        int i31 = (i30 + hashCode22) * 31;
        String str14 = this.sizeChartUrl;
        if (str14 == null) {
            hashCode23 = 0;
        } else {
            hashCode23 = str14.hashCode();
        }
        int i32 = (i31 + hashCode23) * 31;
        String str15 = this.sizeInformation;
        if (str15 == null) {
            hashCode24 = 0;
        } else {
            hashCode24 = str15.hashCode();
        }
        int i33 = (i32 + hashCode24) * 31;
        List<ProductSizeSpa> list5 = this.sizes;
        if (list5 == null) {
            hashCode25 = 0;
        } else {
            hashCode25 = list5.hashCode();
        }
        int i34 = (i33 + hashCode25) * 31;
        String str16 = this.washingInformation;
        if (str16 == null) {
            hashCode26 = 0;
        } else {
            hashCode26 = str16.hashCode();
        }
        int i35 = (i34 + hashCode26) * 31;
        PurchaseLimit purchaseLimit = this.purchaseLimit;
        if (purchaseLimit == null) {
            hashCode27 = 0;
        } else {
            hashCode27 = purchaseLimit.hashCode();
        }
        int i36 = (i35 + hashCode27) * 31;
        String str17 = this.taxPolicy;
        if (str17 == null) {
            hashCode28 = 0;
        } else {
            hashCode28 = str17.hashCode();
        }
        int i37 = (i36 + hashCode28) * 31;
        Boolean bool = this.writeReviewAvailable;
        if (bool == null) {
            hashCode29 = 0;
        } else {
            hashCode29 = bool.hashCode();
        }
        int i38 = (i37 + hashCode29) * 31;
        List<NextModelProductsSpa> list6 = this.nextModelProducts;
        if (list6 == null) {
            hashCode30 = 0;
        } else {
            hashCode30 = list6.hashCode();
        }
        int i39 = (i38 + hashCode30) * 31;
        List<ProductTag> list7 = this.tags;
        if (list7 == null) {
            hashCode31 = 0;
        } else {
            hashCode31 = list7.hashCode();
        }
        int d10 = f.d(this.isFlowerProduct, (i39 + hashCode31) * 31, 31);
        CmsPromotionalMessage cmsPromotionalMessage = this.cmsPromotionalMessage;
        if (cmsPromotionalMessage != null) {
            i10 = cmsPromotionalMessage.hashCode();
        }
        return d10 + i10;
    }

    public final boolean isFlowerProduct() {
        return this.isFlowerProduct;
    }

    @NotNull
    public String toString() {
        return "ProductDetailResult(topCategories=" + this.topCategories + ", productId=" + this.productId + ", productType=" + this.productType + ", productSync=" + this.productSync + ", breadcrumbs=" + this.breadcrumbs + ", careInstruction=" + this.careInstruction + ", colors=" + this.colors + ", composition=" + this.composition + ", designDetail=" + this.designDetail + ", freeInformation=" + this.freeInformation + ", genderName=" + this.genderName + ", images=" + this.images + ", l1Ids=" + this.l1Ids + ", l2s=" + this.l2s + ", longDescription=" + this.longDescription + ", name=" + this.name + ", plds=" + this.plds + ", priceGroup=" + this.priceGroup + ", promoConditionText=" + this.promoConditionText + ", promotionText=" + this.promotionText + ", promoId=" + this.promoId + ", promoType=" + this.promoType + ", rating=" + this.rating + ", representative=" + this.representative + ", shortDescription=" + this.shortDescription + ", sizeChartUrl=" + this.sizeChartUrl + ", sizeInformation=" + this.sizeInformation + ", sizes=" + this.sizes + ", washingInformation=" + this.washingInformation + ", purchaseLimit=" + this.purchaseLimit + ", taxPolicy=" + this.taxPolicy + ", writeReviewAvailable=" + this.writeReviewAvailable + ", nextModelProducts=" + this.nextModelProducts + ", tags=" + this.tags + ", isFlowerProduct=" + this.isFlowerProduct + ", cmsPromotionalMessage=" + this.cmsPromotionalMessage + ')';
    }

    public /* synthetic */ ProductDetailResult(List list, String str, String str2, ProductSync productSync, Breadcrumbs breadcrumbs, String str3, List list2, String str4, String str5, String str6, String str7, ProductImagesSpa productImagesSpa, List list3, List list4, String str8, String str9, List list5, String str10, String str11, String str12, String str13, Integer num, ProductRating productRating, ProductRepresentative productRepresentative, String str14, String str15, String str16, List list6, String str17, PurchaseLimit purchaseLimit, String str18, Boolean bool, List list7, List list8, boolean z10, CmsPromotionalMessage cmsPromotionalMessage, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, str, str2, productSync, breadcrumbs, str3, list2, str4, str5, str6, str7, productImagesSpa, list3, list4, str8, str9, list5, str10, str11, str12, str13, num, productRating, productRepresentative, str14, str15, str16, list6, str17, purchaseLimit, str18, bool, list7, list8, (i11 & 4) != 0 ? Intrinsics.a(str2, "flower") : z10, cmsPromotionalMessage);
    }
}
