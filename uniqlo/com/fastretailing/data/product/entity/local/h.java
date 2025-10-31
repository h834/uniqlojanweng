package com.fastretailing.data.product.entity.local;

import com.fastretailing.data.common.entity.local.StringListConverter;
import com.fastretailing.data.product.entity.Breadcrumbs;
import com.fastretailing.data.product.entity.CmsPromotionalMessage;
import com.fastretailing.data.product.entity.ProductBaseSku;
import com.fastretailing.data.product.entity.ProductKingPromotion;
import com.fastretailing.data.product.entity.ProductListImage;
import com.fastretailing.data.product.entity.ProductMaterial;
import com.fastretailing.data.product.entity.ProductMultiBuy;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductRating;
import com.fastretailing.data.product.entity.ProductSize;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import com.fastretailing.data.product.entity.local.ProductCacheCursor;
import io.objectbox.relation.ToOne;
import java.util.List;
import java.util.Map;

/* compiled from: ProductCache_.java */
/* loaded from: classes.dex */
public final class h implements io.objectbox.c<ProductCache> {

    /* renamed from: a, reason: collision with root package name */
    public static final ProductCacheCursor.a f8100a = new ProductCacheCursor.a();

    /* renamed from: b, reason: collision with root package name */
    public static final e f8101b = new e();

    /* renamed from: c, reason: collision with root package name */
    public static final h f8102c;

    /* renamed from: d, reason: collision with root package name */
    public static final io.objectbox.f<ProductCache> f8103d;

    /* renamed from: e, reason: collision with root package name */
    public static final io.objectbox.f<ProductCache> f8104e;

    /* renamed from: f, reason: collision with root package name */
    public static final io.objectbox.f<ProductCache> f8105f;

    /* renamed from: i, reason: collision with root package name */
    public static final io.objectbox.f<ProductCache> f8106i;

    /* renamed from: p, reason: collision with root package name */
    public static final io.objectbox.f<ProductCache> f8107p;

    /* renamed from: q, reason: collision with root package name */
    public static final io.objectbox.f<ProductCache>[] f8108q;

    /* renamed from: r, reason: collision with root package name */
    public static final yp.b<ProductCache, ProductColorCache> f8109r;

    /* renamed from: s, reason: collision with root package name */
    public static final yp.b<ProductCache, ProductSkuCache> f8110s;

    /* compiled from: ProductCache_.java */
    /* loaded from: classes.dex */
    public class a implements vp.f<ProductCache, ProductColorCache> {
    }

    /* compiled from: ProductCache_.java */
    /* loaded from: classes.dex */
    public class b implements vp.g<ProductColorCache, ProductCache> {
        @Override // vp.g
        public final ToOne<ProductCache> B(ProductColorCache productColorCache) {
            return productColorCache.product;
        }
    }

    /* compiled from: ProductCache_.java */
    /* loaded from: classes.dex */
    public class c implements vp.f<ProductCache, ProductSkuCache> {
    }

    /* compiled from: ProductCache_.java */
    /* loaded from: classes.dex */
    public class d implements vp.g<ProductSkuCache, ProductCache> {
        @Override // vp.g
        public final ToOne<ProductCache> B(ProductSkuCache productSkuCache) {
            return productSkuCache.product;
        }
    }

    /* compiled from: ProductCache_.java */
    /* loaded from: classes.dex */
    public static final class e implements vp.b<ProductCache> {
        @Override // vp.b
        public final long getId(ProductCache productCache) {
            return productCache.m();
        }
    }

    static {
        h hVar = new h();
        f8102c = hVar;
        io.objectbox.f<ProductCache> fVar = new io.objectbox.f<>(hVar, 9, "id", "id");
        f8103d = fVar;
        io.objectbox.f<ProductCache> fVar2 = new io.objectbox.f<>(hVar, 1, 24, "subImages", false, "subImages", ProductSubImagesConverter.class, List.class);
        io.objectbox.f<ProductCache> fVar3 = new io.objectbox.f<>(hVar, 2, 10, "catchCopy");
        io.objectbox.f<ProductCache> fVar4 = new io.objectbox.f<>(hVar, 3, 11, "shortDescription");
        io.objectbox.f<ProductCache> fVar5 = new io.objectbox.f<>(hVar, 4, 12, "longDescription");
        io.objectbox.f<ProductCache> fVar6 = new io.objectbox.f<>(hVar, 5, 43, "customerServiceInformation");
        io.objectbox.f<ProductCache> fVar7 = new io.objectbox.f<>(hVar, 6, 25, "rating", false, "rating", ProductRatingConverter.class, ProductRating.class);
        io.objectbox.f<ProductCache> fVar8 = new io.objectbox.f<>(hVar, 7, 13, "sizeInformation");
        io.objectbox.f<ProductCache> fVar9 = new io.objectbox.f<>(hVar, 8, 14, "sizeChartUrl");
        io.objectbox.f<ProductCache> fVar10 = new io.objectbox.f<>(hVar, 9, 36, "multiBuy", false, "multiBuy", ProductMultiBuyConverter.class, ProductMultiBuy.class);
        io.objectbox.f<ProductCache> fVar11 = new io.objectbox.f<>(hVar, 10, 37, "kingPromotion", false, "kingPromotion", ProductKingPromotionConverter.class, ProductKingPromotion.class);
        io.objectbox.f<ProductCache> fVar12 = new io.objectbox.f<>(hVar, 11, 26, "flags", false, "flags", ProductFragListConverter.class, List.class);
        io.objectbox.f<ProductCache> fVar13 = new io.objectbox.f<>(hVar, 12, 27, "material", false, "material", ProductMaterialConverter.class, ProductMaterial.class);
        io.objectbox.f<ProductCache> fVar14 = new io.objectbox.f<>(hVar, 13, 34, "alterations", false, "alterations", ProductAlterationConverter.class, Map.class);
        io.objectbox.f<ProductCache> fVar15 = new io.objectbox.f<>(hVar, 14, 39, "l1Ids", false, "l1Ids", StringListConverter.class, List.class);
        io.objectbox.f<ProductCache> fVar16 = new io.objectbox.f<>(hVar, 15, 44, "writeReviewAvailable");
        io.objectbox.f<ProductCache> fVar17 = new io.objectbox.f<>(hVar, 16, 52, "promoConditionText");
        io.objectbox.f<ProductCache> fVar18 = new io.objectbox.f<>(hVar, 17, 29, "prices", false, "prices", SalesPriceSummaryConverter.class, SalesPriceSummary.class);
        io.objectbox.f<ProductCache> fVar19 = new io.objectbox.f<>(hVar, 18, 31, "selectedSize", false, "selectedSize", ProductSizeConverter.class, ProductSize.class);
        io.objectbox.f<ProductCache> fVar20 = new io.objectbox.f<>(hVar, 19, 32, "selectedPld", false, "selectedPld", ProductPldConverter.class, ProductPld.class);
        io.objectbox.f<ProductCache> fVar21 = new io.objectbox.f<>(hVar, 20, 40, "l2Id");
        io.objectbox.f<ProductCache> fVar22 = new io.objectbox.f<>(hVar, 21, 19, "isValid");
        io.objectbox.f<ProductCache> fVar23 = new io.objectbox.f<>(hVar, 22, 33, "refreshTimeStamp");
        f8104e = fVar23;
        io.objectbox.f<ProductCache> fVar24 = new io.objectbox.f<>(hVar, 23, 1, "productId");
        f8105f = fVar24;
        io.objectbox.f<ProductCache> fVar25 = new io.objectbox.f<>(hVar, 24, 47, "productType");
        io.objectbox.f<ProductCache> fVar26 = new io.objectbox.f<>(hVar, 25, 38, "priceGroupSequence");
        f8106i = fVar26;
        io.objectbox.f<ProductCache> fVar27 = new io.objectbox.f<>(hVar, 26, 2, "l1Id");
        f8107p = fVar27;
        f8108q = new io.objectbox.f[]{fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10, fVar11, fVar12, fVar13, fVar14, fVar15, fVar16, fVar17, fVar18, fVar19, fVar20, fVar21, fVar22, fVar23, fVar24, fVar25, fVar26, fVar27, new io.objectbox.f<>(hVar, 27, 3, "name"), new io.objectbox.f<>(hVar, 28, 4, "genderName"), new io.objectbox.f<>(hVar, 29, 53, "topCategories", false, "topCategories", StringListConverter.class, List.class), new io.objectbox.f<>(hVar, 30, 5, "repColorDisplayCode"), new io.objectbox.f<>(hVar, 31, 35, "repSku", false, "repSku", ProductSkuConverter.class, ProductBaseSku.class), new io.objectbox.f<>(hVar, 32, 20, "listImages", false, "listImages", ProductListImageConverter.class, ProductListImage.class), new io.objectbox.f<>(hVar, 33, 8, "salesAvailable"), new io.objectbox.f<>(hVar, 34, 16, "displayAvailable"), new io.objectbox.f<>(hVar, 35, 22, "sizes", false, "sizes", ProductSizeListConverter.class, List.class), new io.objectbox.f<>(hVar, 36, 23, "plds", false, "plds", ProductPldListConverter.class, List.class), new io.objectbox.f<>(hVar, 37, 46, "nextModelProduct", false, "nextModelProduct", NextModelProductConverter.class, List.class), new io.objectbox.f<>(hVar, 38, 51, "collectionModelProduct", false, "collectionModelProduct", CollectionModelProductConverter.class, List.class), new io.objectbox.f<>(hVar, 39, 48, "viewingProductTags", false, "viewingProductTags", ViewingProductTagConverter.class, List.class), new io.objectbox.f<>(hVar, 40, 49, "similarProducts", false, "similarProducts", SimilarProductItemConverter.class, List.class), new io.objectbox.f<>(hVar, 41, 50, "breadcrumbs", false, "breadcrumbs", BreadCrumbsConverter.class, Breadcrumbs.class), new io.objectbox.f<>(hVar, 42, 54, "promoId"), new io.objectbox.f<>(hVar, 43, 57, "cmsPromotionalMessage", false, "cmsPromotionalMessage", CmsPromotionalMessageConverter.class, CmsPromotionalMessage.class), new io.objectbox.f<>(hVar, 44, 58, "designDetail")};
        f8109r = new yp.b<>(hVar, i.f8113c, new a(), i.f8117i, new b());
        f8110s = new yp.b<>(hVar, l.f8125c, new c(), l.f8130p, new d());
    }

    @Override // io.objectbox.c
    public final io.objectbox.f<ProductCache>[] getAllProperties() {
        return f8108q;
    }

    @Override // io.objectbox.c
    public final vp.a<ProductCache> getCursorFactory() {
        return f8100a;
    }

    @Override // io.objectbox.c
    public final String getDbName() {
        return "ProductCache";
    }

    @Override // io.objectbox.c
    public final Class<ProductCache> getEntityClass() {
        return ProductCache.class;
    }

    @Override // io.objectbox.c
    public final int getEntityId() {
        return 9;
    }

    @Override // io.objectbox.c
    public final String getEntityName() {
        return "ProductCache";
    }

    @Override // io.objectbox.c
    public final vp.b<ProductCache> getIdGetter() {
        return f8101b;
    }
}
