package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.product.entity.Breadcrumbs;
import com.fastretailing.data.product.entity.CmsPromotionalMessage;
import com.fastretailing.data.product.entity.CollectionModelProduct;
import com.fastretailing.data.product.entity.NextModelProduct;
import com.fastretailing.data.product.entity.ProductAlteration;
import com.fastretailing.data.product.entity.ProductBaseSku;
import com.fastretailing.data.product.entity.ProductFlag;
import com.fastretailing.data.product.entity.ProductKingPromotion;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductMaterial;
import com.fastretailing.data.product.entity.ProductMultiBuy;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductRating;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.ProductSubImage;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import io.objectbox.BoxStore;
import io.objectbox.annotation.Entity;
import io.objectbox.relation.ToMany;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;
import zr.p;

/* compiled from: ProductCache.kt */
@Metadata
@Entity
/* loaded from: classes.dex */
public final class ProductCache {
    transient BoxStore __boxStore;
    private Map<String, ProductAlteration> alterations;
    private Breadcrumbs breadcrumbs;
    private String catchCopy;
    private CmsPromotionalMessage cmsPromotionalMessage;
    private List<CollectionModelProduct> collectionModelProduct;
    public ToMany<ProductColorCache> colors;
    private String customerServiceInformation;
    private String designDetail;
    private boolean displayAvailable;
    private List<ProductFlag> flags;
    private String genderName;

    /* renamed from: id, reason: collision with root package name */
    private long f8018id;
    private boolean isValid;
    private ProductKingPromotion kingPromotion;
    private String l1Id;
    private List<String> l1Ids;
    private String l2Id;
    private ProductListImage listImages;
    private String longDescription;
    private ProductMaterial material;
    private ProductMultiBuy multiBuy;
    private String name;
    private List<NextModelProduct> nextModelProduct;
    private List<ProductPld> plds;
    private String priceGroupSequence;
    private SalesPriceSummary prices;
    private String productId;
    private String productType;
    private String promoConditionText;
    private String promoId;
    private ProductRating rating;
    private long refreshTimeStamp;
    private String repColorDisplayCode;
    private ProductBaseSku repSku;
    private boolean salesAvailable;
    private ProductPld selectedPld;
    private ProductSize selectedSize;
    private String shortDescription;
    private List<n> similarProducts;
    private String sizeChartUrl;
    private String sizeInformation;
    private List<ProductSize> sizes;
    public ToMany<ProductSkuCache> skus;
    private List<ProductSubImage> subImages;
    private List<String> topCategories;
    private List<m> viewingProductTags;
    private boolean writeReviewAvailable;

    public ProductCache() {
        this(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, 0L, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, -1, 32767, null);
    }

    public static ProductCache a(ProductCache productCache, ProductSize productSize, ProductPld productPld) {
        return new ProductCache(0L, productCache.subImages, productCache.catchCopy, productCache.shortDescription, productCache.longDescription, productCache.customerServiceInformation, productCache.rating, productCache.sizeInformation, productCache.sizeChartUrl, productCache.multiBuy, productCache.kingPromotion, productCache.flags, productCache.material, productCache.alterations, productCache.l1Ids, productCache.writeReviewAvailable, productCache.promoConditionText, productCache.prices, productSize, productPld, productCache.l2Id, productCache.isValid, productCache.refreshTimeStamp, productCache.productId, productCache.productType, productCache.priceGroupSequence, productCache.l1Id, productCache.name, productCache.genderName, productCache.topCategories, productCache.repColorDisplayCode, productCache.repSku, productCache.listImages, productCache.salesAvailable, productCache.displayAvailable, productCache.sizes, productCache.plds, productCache.nextModelProduct, productCache.collectionModelProduct, productCache.viewingProductTags, productCache.similarProducts, productCache.breadcrumbs, null, null, productCache.promoId, productCache.cmsPromotionalMessage, null, 0, 19456, null);
    }

    public final String A() {
        return this.productId;
    }

    public final void A0(boolean z10) {
        this.salesAvailable = z10;
    }

    public final String B() {
        return this.productType;
    }

    public final void B0(ProductPld productPld) {
        this.selectedPld = productPld;
    }

    public final String C() {
        return this.promoConditionText;
    }

    public final void C0(ProductSize productSize) {
        this.selectedSize = productSize;
    }

    public final String D() {
        return this.promoId;
    }

    public final void D0(String str) {
        this.shortDescription = str;
    }

    public final ProductRating E() {
        return this.rating;
    }

    public final void E0(List<n> list) {
        this.similarProducts = list;
    }

    public final long F() {
        return this.refreshTimeStamp;
    }

    public final void F0(String str) {
        this.sizeChartUrl = str;
    }

    public final String G() {
        return this.repColorDisplayCode;
    }

    public final void G0(String str) {
        this.sizeInformation = str;
    }

    public final ProductBaseSku H() {
        return this.repSku;
    }

    public final void H0(List<ProductSize> list) {
        this.sizes = list;
    }

    public final boolean I() {
        return this.salesAvailable;
    }

    public final void I0(List<ProductSubImage> list) {
        this.subImages = list;
    }

    public final ProductPld J() {
        return this.selectedPld;
    }

    public final void J0(List<String> list) {
        this.topCategories = list;
    }

    public final ProductSize K() {
        return this.selectedSize;
    }

    public final void K0(List<m> list) {
        this.viewingProductTags = list;
    }

    public final String L() {
        return this.shortDescription;
    }

    public final void L0(boolean z10) {
        this.writeReviewAvailable = z10;
    }

    public final List<n> M() {
        return this.similarProducts;
    }

    public final String N() {
        return this.sizeChartUrl;
    }

    public final String O() {
        return this.sizeInformation;
    }

    public final List<ProductSize> P() {
        return this.sizes;
    }

    public final List<ProductSubImage> Q() {
        return this.subImages;
    }

    public final List<String> R() {
        return this.topCategories;
    }

    public final List<m> S() {
        return this.viewingProductTags;
    }

    public final boolean T() {
        return this.writeReviewAvailable;
    }

    public final boolean U() {
        return this.isValid;
    }

    public final void V(Map<String, ProductAlteration> map) {
        this.alterations = map;
    }

    public final void W(Breadcrumbs breadcrumbs) {
        this.breadcrumbs = breadcrumbs;
    }

    public final void X(String str) {
        this.catchCopy = str;
    }

    public final void Y(CmsPromotionalMessage cmsPromotionalMessage) {
        this.cmsPromotionalMessage = cmsPromotionalMessage;
    }

    public final void Z(String str) {
        this.customerServiceInformation = str;
    }

    public final void a0(String str) {
        this.designDetail = str;
    }

    public final void b(@NotNull ProductCache that) {
        Intrinsics.checkNotNullParameter(that, "that");
        this.f8018id = that.f8018id;
        if (this.subImages == null) {
            this.subImages = that.subImages;
        }
        if (this.catchCopy == null) {
            this.catchCopy = that.catchCopy;
        }
        if (this.shortDescription == null) {
            this.shortDescription = that.shortDescription;
        }
        if (this.longDescription == null) {
            this.longDescription = that.longDescription;
        }
        if (this.customerServiceInformation == null) {
            this.customerServiceInformation = that.customerServiceInformation;
        }
        if (this.rating == null) {
            this.rating = that.rating;
        }
        if (this.sizeInformation == null) {
            this.sizeInformation = that.sizeInformation;
        }
        if (this.sizeChartUrl == null) {
            this.sizeChartUrl = that.sizeChartUrl;
        }
        if (this.multiBuy == null) {
            this.multiBuy = that.multiBuy;
        }
        if (this.kingPromotion == null) {
            this.kingPromotion = that.kingPromotion;
        }
        if (this.flags == null) {
            this.flags = that.flags;
        }
        if (this.material == null) {
            this.material = that.material;
        }
        if (this.l1Ids == null) {
            this.l1Ids = that.l1Ids;
        }
        if (this.prices == null) {
            this.prices = that.prices;
        }
        if (this.selectedSize == null) {
            this.selectedSize = that.selectedSize;
        }
        if (this.selectedPld == null) {
            this.selectedPld = that.selectedPld;
        }
        if (this.l2Id == null) {
            this.l2Id = that.l2Id;
        }
        if (this.productId == null) {
            this.productId = that.productId;
        }
        if (this.productType == null) {
            this.productType = that.productType;
        }
        if (this.priceGroupSequence == null) {
            this.priceGroupSequence = that.priceGroupSequence;
        }
        if (this.l1Id == null) {
            this.l1Id = that.l1Id;
        }
        if (this.name == null) {
            this.name = that.name;
        }
        if (this.genderName == null) {
            this.genderName = that.genderName;
        }
        if (this.repColorDisplayCode == null) {
            this.repColorDisplayCode = that.repColorDisplayCode;
        }
        if (this.repSku == null) {
            this.repSku = that.repSku;
        }
        if (this.listImages == null) {
            this.listImages = that.listImages;
        }
        if (this.sizes == null) {
            this.sizes = that.sizes;
        }
        if (this.plds == null) {
            this.plds = that.plds;
        }
        if (this.nextModelProduct == null) {
            this.nextModelProduct = that.nextModelProduct;
        }
        if (this.collectionModelProduct == null) {
            this.collectionModelProduct = that.collectionModelProduct;
        }
        List<m> list = this.viewingProductTags;
        if (list == null) {
            this.viewingProductTags = list;
        }
        if (this.similarProducts == null) {
            this.similarProducts = that.similarProducts;
        }
        if (this.breadcrumbs == null) {
            this.breadcrumbs = that.breadcrumbs;
        }
        if (this.topCategories == null) {
            this.topCategories = that.topCategories;
        }
    }

    public final void b0(boolean z10) {
        this.displayAvailable = z10;
    }

    public final Map<String, ProductAlteration> c() {
        return this.alterations;
    }

    public final void c0(List<ProductFlag> list) {
        this.flags = list;
    }

    public final Breadcrumbs d() {
        return this.breadcrumbs;
    }

    public final void d0(String str) {
        this.genderName = str;
    }

    public final String e() {
        return this.catchCopy;
    }

    public final void e0(long j10) {
        this.f8018id = j10;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ProductCache)) {
            return false;
        }
        ToMany<ProductColorCache> toMany = this.colors;
        if ((toMany != null && ((ProductCache) obj).colors == null) || (toMany == null && ((ProductCache) obj).colors != null)) {
            return false;
        }
        if (toMany != null) {
            ProductCache productCache = (ProductCache) obj;
            if (productCache.colors != null && toMany != null) {
                int i10 = 0;
                for (ProductColorCache productColorCache : toMany) {
                    int i11 = i10 + 1;
                    if (i10 >= 0) {
                        ProductColorCache productColorCache2 = productColorCache;
                        ToMany<ProductColorCache> toMany2 = productCache.colors;
                        Intrinsics.c(toMany2);
                        if (toMany2.size() <= i10) {
                            return false;
                        }
                        ToMany<ProductColorCache> toMany3 = productCache.colors;
                        Intrinsics.c(toMany3);
                        if (!Intrinsics.a(productColorCache2, toMany3.get(i10))) {
                            return false;
                        }
                        i10 = i11;
                    } else {
                        p.h();
                        throw null;
                    }
                }
            }
        }
        return Intrinsics.a(this.productId, ((ProductCache) obj).productId);
    }

    public final CmsPromotionalMessage f() {
        return this.cmsPromotionalMessage;
    }

    public final void f0(ProductKingPromotion productKingPromotion) {
        this.kingPromotion = productKingPromotion;
    }

    public final List<CollectionModelProduct> g() {
        return this.collectionModelProduct;
    }

    public final void g0(String str) {
        this.l1Id = str;
    }

    public final String h() {
        return this.customerServiceInformation;
    }

    public final void h0(List<String> list) {
        this.l1Ids = list;
    }

    public final int hashCode() {
        int i10;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        int i31;
        int i32;
        int i33;
        int i34;
        int i35;
        int i36;
        int i37;
        int i38;
        int i39;
        int i40;
        int i41;
        int i42;
        int i43;
        int i44;
        int hashCode = Long.hashCode(this.f8018id) * 31;
        List<ProductSubImage> list = this.subImages;
        int i45 = 0;
        if (list != null) {
            i10 = list.hashCode();
        } else {
            i10 = 0;
        }
        int i46 = (hashCode + i10) * 31;
        String str = this.catchCopy;
        if (str != null) {
            i11 = str.hashCode();
        } else {
            i11 = 0;
        }
        int i47 = (i46 + i11) * 31;
        String str2 = this.shortDescription;
        if (str2 != null) {
            i12 = str2.hashCode();
        } else {
            i12 = 0;
        }
        int i48 = (i47 + i12) * 31;
        String str3 = this.longDescription;
        if (str3 != null) {
            i13 = str3.hashCode();
        } else {
            i13 = 0;
        }
        int i49 = (i48 + i13) * 31;
        String str4 = this.customerServiceInformation;
        if (str4 != null) {
            i14 = str4.hashCode();
        } else {
            i14 = 0;
        }
        int i50 = (i49 + i14) * 31;
        ProductRating productRating = this.rating;
        if (productRating != null) {
            i15 = productRating.hashCode();
        } else {
            i15 = 0;
        }
        int i51 = (i50 + i15) * 31;
        String str5 = this.sizeInformation;
        if (str5 != null) {
            i16 = str5.hashCode();
        } else {
            i16 = 0;
        }
        int i52 = (i51 + i16) * 31;
        String str6 = this.sizeChartUrl;
        if (str6 != null) {
            i17 = str6.hashCode();
        } else {
            i17 = 0;
        }
        int i53 = (i52 + i17) * 31;
        ProductMultiBuy productMultiBuy = this.multiBuy;
        if (productMultiBuy != null) {
            i18 = productMultiBuy.hashCode();
        } else {
            i18 = 0;
        }
        int i54 = (i53 + i18) * 31;
        ProductKingPromotion productKingPromotion = this.kingPromotion;
        if (productKingPromotion != null) {
            i19 = productKingPromotion.hashCode();
        } else {
            i19 = 0;
        }
        int i55 = (i54 + i19) * 31;
        List<ProductFlag> list2 = this.flags;
        if (list2 != null) {
            i20 = list2.hashCode();
        } else {
            i20 = 0;
        }
        int i56 = (i55 + i20) * 31;
        ProductMaterial productMaterial = this.material;
        if (productMaterial != null) {
            i21 = productMaterial.hashCode();
        } else {
            i21 = 0;
        }
        int i57 = (i56 + i21) * 31;
        Map<String, ProductAlteration> map = this.alterations;
        if (map != null) {
            i22 = map.hashCode();
        } else {
            i22 = 0;
        }
        int i58 = (i57 + i22) * 31;
        SalesPriceSummary salesPriceSummary = this.prices;
        if (salesPriceSummary != null) {
            i23 = salesPriceSummary.hashCode();
        } else {
            i23 = 0;
        }
        int i59 = (i58 + i23) * 31;
        ProductSize productSize = this.selectedSize;
        if (productSize != null) {
            i24 = productSize.hashCode();
        } else {
            i24 = 0;
        }
        int i60 = (i59 + i24) * 31;
        ProductPld productPld = this.selectedPld;
        if (productPld != null) {
            i25 = productPld.hashCode();
        } else {
            i25 = 0;
        }
        int b9 = a2.p.b(this.refreshTimeStamp, a0.f.d(this.isValid, (i60 + i25) * 31, 31), 31);
        String str7 = this.productId;
        if (str7 != null) {
            i26 = str7.hashCode();
        } else {
            i26 = 0;
        }
        int i61 = (b9 + i26) * 31;
        String str8 = this.productType;
        if (str8 != null) {
            i27 = str8.hashCode();
        } else {
            i27 = 0;
        }
        int i62 = (i61 + i27) * 31;
        String str9 = this.l1Id;
        if (str9 != null) {
            i28 = str9.hashCode();
        } else {
            i28 = 0;
        }
        int i63 = (i62 + i28) * 31;
        String str10 = this.name;
        if (str10 != null) {
            i29 = str10.hashCode();
        } else {
            i29 = 0;
        }
        int i64 = (i63 + i29) * 31;
        String str11 = this.genderName;
        if (str11 != null) {
            i30 = str11.hashCode();
        } else {
            i30 = 0;
        }
        int i65 = (i64 + i30) * 31;
        String str12 = this.repColorDisplayCode;
        if (str12 != null) {
            i31 = str12.hashCode();
        } else {
            i31 = 0;
        }
        int i66 = (i65 + i31) * 31;
        ProductBaseSku productBaseSku = this.repSku;
        if (productBaseSku != null) {
            i32 = productBaseSku.hashCode();
        } else {
            i32 = 0;
        }
        int i67 = (i66 + i32) * 31;
        ProductListImage productListImage = this.listImages;
        if (productListImage != null) {
            i33 = productListImage.hashCode();
        } else {
            i33 = 0;
        }
        int d5 = a0.f.d(this.displayAvailable, a0.f.d(this.salesAvailable, (i67 + i33) * 31, 31), 31);
        List<ProductSize> list3 = this.sizes;
        if (list3 != null) {
            i34 = list3.hashCode();
        } else {
            i34 = 0;
        }
        int i68 = (d5 + i34) * 31;
        List<ProductPld> list4 = this.plds;
        if (list4 != null) {
            i35 = list4.hashCode();
        } else {
            i35 = 0;
        }
        int i69 = (i68 + i35) * 31;
        ToMany<ProductColorCache> toMany = this.colors;
        if (toMany != null) {
            i36 = toMany.hashCode();
        } else {
            i36 = 0;
        }
        int i70 = (i69 + i36) * 31;
        ToMany<ProductSkuCache> toMany2 = this.skus;
        if (toMany2 != null) {
            i37 = toMany2.hashCode();
        } else {
            i37 = 0;
        }
        int i71 = (i70 + i37) * 31;
        List<NextModelProduct> list5 = this.nextModelProduct;
        if (list5 != null) {
            i38 = list5.hashCode();
        } else {
            i38 = 0;
        }
        int i72 = (i71 + i38) * 31;
        List<CollectionModelProduct> list6 = this.collectionModelProduct;
        if (list6 != null) {
            i39 = list6.hashCode();
        } else {
            i39 = 0;
        }
        int i73 = (i72 + i39) * 31;
        List<m> list7 = this.viewingProductTags;
        if (list7 != null) {
            i40 = list7.hashCode();
        } else {
            i40 = 0;
        }
        int i74 = (i73 + i40) * 31;
        List<n> list8 = this.similarProducts;
        if (list8 != null) {
            i41 = list8.hashCode();
        } else {
            i41 = 0;
        }
        int i75 = (i74 + i41) * 31;
        Breadcrumbs breadcrumbs = this.breadcrumbs;
        if (breadcrumbs != null) {
            i42 = breadcrumbs.hashCode();
        } else {
            i42 = 0;
        }
        int i76 = (i75 + i42) * 31;
        List<String> list9 = this.topCategories;
        if (list9 != null) {
            i43 = list9.hashCode();
        } else {
            i43 = 0;
        }
        int i77 = (i76 + i43) * 31;
        String str13 = this.promoId;
        if (str13 != null) {
            i44 = str13.hashCode();
        } else {
            i44 = 0;
        }
        int i78 = (i77 + i44) * 31;
        CmsPromotionalMessage cmsPromotionalMessage = this.cmsPromotionalMessage;
        if (cmsPromotionalMessage != null) {
            i45 = cmsPromotionalMessage.hashCode();
        }
        return i78 + i45;
    }

    public final String i() {
        return this.designDetail;
    }

    public final void i0(String str) {
        this.l2Id = str;
    }

    public final boolean j() {
        return this.displayAvailable;
    }

    public final void j0(ProductListImage productListImage) {
        this.listImages = productListImage;
    }

    public final List<ProductFlag> k() {
        return this.flags;
    }

    public final void k0(String str) {
        this.longDescription = str;
    }

    public final String l() {
        return this.genderName;
    }

    public final void l0(ProductMaterial productMaterial) {
        this.material = productMaterial;
    }

    public final long m() {
        return this.f8018id;
    }

    public final void m0(ProductMultiBuy productMultiBuy) {
        this.multiBuy = productMultiBuy;
    }

    public final ProductKingPromotion n() {
        return this.kingPromotion;
    }

    public final void n0(String str) {
        this.name = str;
    }

    public final String o() {
        return this.l1Id;
    }

    public final void o0(ArrayList arrayList) {
        this.nextModelProduct = arrayList;
    }

    public final List<String> p() {
        return this.l1Ids;
    }

    public final void p0(List<ProductPld> list) {
        this.plds = list;
    }

    public final String q() {
        return this.l2Id;
    }

    public final void q0(String str) {
        this.priceGroupSequence = str;
    }

    public final ProductListImage r() {
        return this.listImages;
    }

    public final void r0(SalesPriceSummary salesPriceSummary) {
        this.prices = salesPriceSummary;
    }

    public final String s() {
        return this.longDescription;
    }

    public final void s0(String str) {
        this.productId = str;
    }

    public final ProductMaterial t() {
        return this.material;
    }

    public final void t0(String str) {
        this.productType = str;
    }

    @NotNull
    public final String toString() {
        return "repSku = " + this.repSku + ", sku = " + this.skus + ", l1id = " + this.l1Id + ", productId = " + this.productId;
    }

    public final ProductMultiBuy u() {
        return this.multiBuy;
    }

    public final void u0(String str) {
        this.promoConditionText = str;
    }

    public final String v() {
        return this.name;
    }

    public final void v0(String str) {
        this.promoId = str;
    }

    public final List<NextModelProduct> w() {
        return this.nextModelProduct;
    }

    public final void w0(ProductRating productRating) {
        this.rating = productRating;
    }

    public final List<ProductPld> x() {
        return this.plds;
    }

    public final void x0(long j10) {
        this.refreshTimeStamp = j10;
    }

    public final String y() {
        return this.priceGroupSequence;
    }

    public final void y0(String str) {
        this.repColorDisplayCode = str;
    }

    public final SalesPriceSummary z() {
        return this.prices;
    }

    public final void z0(ProductBaseSku productBaseSku) {
        this.repSku = productBaseSku;
    }

    public ProductCache(long j10, List<ProductSubImage> list, String str, String str2, String str3, String str4, ProductRating productRating, String str5, String str6, ProductMultiBuy productMultiBuy, ProductKingPromotion productKingPromotion, List<ProductFlag> list2, ProductMaterial productMaterial, Map<String, ProductAlteration> map, List<String> list3, boolean z10, String str7, SalesPriceSummary salesPriceSummary, ProductSize productSize, ProductPld productPld, String str8, boolean z11, long j11, String str9, String str10, String str11, String str12, String str13, String str14, List<String> list4, String str15, ProductBaseSku productBaseSku, ProductListImage productListImage, boolean z12, boolean z13, List<ProductSize> list5, List<ProductPld> list6, List<NextModelProduct> list7, List<CollectionModelProduct> list8, List<m> list9, List<n> list10, Breadcrumbs breadcrumbs, ToMany<ProductColorCache> toMany, ToMany<ProductSkuCache> toMany2, String str16, CmsPromotionalMessage cmsPromotionalMessage, String str17) {
        this.f8018id = j10;
        this.subImages = list;
        this.catchCopy = str;
        this.shortDescription = str2;
        this.longDescription = str3;
        this.customerServiceInformation = str4;
        this.rating = productRating;
        this.sizeInformation = str5;
        this.sizeChartUrl = str6;
        this.multiBuy = productMultiBuy;
        this.kingPromotion = productKingPromotion;
        this.flags = list2;
        this.material = productMaterial;
        this.alterations = map;
        this.l1Ids = list3;
        this.writeReviewAvailable = z10;
        this.promoConditionText = str7;
        this.prices = salesPriceSummary;
        this.selectedSize = productSize;
        this.selectedPld = productPld;
        this.l2Id = str8;
        this.isValid = z11;
        this.refreshTimeStamp = j11;
        this.productId = str9;
        this.productType = str10;
        this.priceGroupSequence = str11;
        this.l1Id = str12;
        this.name = str13;
        this.genderName = str14;
        this.topCategories = list4;
        this.repColorDisplayCode = str15;
        this.repSku = productBaseSku;
        this.listImages = productListImage;
        this.salesAvailable = z12;
        this.displayAvailable = z13;
        this.sizes = list5;
        this.plds = list6;
        this.nextModelProduct = list7;
        this.collectionModelProduct = list8;
        this.viewingProductTags = list9;
        this.similarProducts = list10;
        this.breadcrumbs = breadcrumbs;
        this.colors = toMany;
        this.skus = toMany2;
        this.promoId = str16;
        this.cmsPromotionalMessage = cmsPromotionalMessage;
        this.designDetail = str17;
        this.colors = new ToMany<>(this, h.f8109r);
        this.skus = new ToMany<>(this, h.f8110s);
    }

    public ProductCache(long j10, List list, String str, String str2, String str3, String str4, ProductRating productRating, String str5, String str6, ProductMultiBuy productMultiBuy, ProductKingPromotion productKingPromotion, List list2, ProductMaterial productMaterial, Map map, List list3, boolean z10, String str7, SalesPriceSummary salesPriceSummary, ProductSize productSize, ProductPld productPld, String str8, boolean z11, long j11, String str9, String str10, String str11, String str12, String str13, String str14, List list4, String str15, ProductBaseSku productBaseSku, ProductListImage productListImage, boolean z12, boolean z13, List list5, List list6, List list7, List list8, List list9, List list10, Breadcrumbs breadcrumbs, ToMany toMany, ToMany toMany2, String str16, CmsPromotionalMessage cmsPromotionalMessage, String str17, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? 0L : j10, (i10 & 2) != 0 ? b0.f39229a : list, (i10 & 4) != 0 ? null : str, (i10 & 8) != 0 ? null : str2, (i10 & 16) != 0 ? null : str3, (i10 & 32) != 0 ? null : str4, (i10 & 64) != 0 ? null : productRating, (i10 & 128) != 0 ? null : str5, (i10 & 256) != 0 ? null : str6, (i10 & 512) != 0 ? null : productMultiBuy, (i10 & 1024) != 0 ? null : productKingPromotion, (i10 & 2048) != 0 ? null : list2, (i10 & 4096) != 0 ? null : productMaterial, (i10 & 8192) != 0 ? null : map, (i10 & 16384) != 0 ? b0.f39229a : list3, (i10 & 32768) != 0 ? false : z10, (i10 & 65536) != 0 ? null : str7, (i10 & 131072) != 0 ? null : salesPriceSummary, (i10 & 262144) != 0 ? null : productSize, (i10 & 524288) != 0 ? null : productPld, (i10 & 1048576) != 0 ? null : str8, (i10 & 2097152) != 0 ? false : z11, (i10 & 4194304) != 0 ? System.currentTimeMillis() : j11, (i10 & 8388608) != 0 ? null : str9, (i10 & 16777216) != 0 ? null : str10, (i10 & 33554432) != 0 ? null : str11, (i10 & 67108864) != 0 ? null : str12, (i10 & 134217728) != 0 ? null : str13, (i10 & 268435456) != 0 ? null : str14, (i10 & 536870912) != 0 ? null : list4, (i10 & 1073741824) != 0 ? null : str15, (i10 & Integer.MIN_VALUE) != 0 ? null : productBaseSku, (i11 & 1) != 0 ? null : productListImage, (i11 & 2) != 0 ? false : z12, (i11 & 4) == 0 ? z13 : false, (i11 & 8) != 0 ? null : list5, (i11 & 16) != 0 ? null : list6, (i11 & 32) != 0 ? null : list7, (i11 & 64) != 0 ? null : list8, (i11 & 128) != 0 ? null : list9, (i11 & 256) != 0 ? null : list10, (i11 & 512) != 0 ? null : breadcrumbs, (i11 & 1024) != 0 ? null : toMany, (i11 & 2048) != 0 ? null : toMany2, (i11 & 4096) != 0 ? null : str16, (i11 & 8192) != 0 ? null : cmsPromotionalMessage, (i11 & 16384) != 0 ? null : str17);
    }
}
