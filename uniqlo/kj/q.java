package kj;

import android.content.SharedPreferences;
import com.fastretailing.data.barcodereader.entity.BarcodeHistory;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.personalcheckout.entity.ScanProduct;
import com.fastretailing.data.product.entity.KeywordSuggestionResult;
import com.fastretailing.data.product.entity.ProductDetailResult;
import com.fastretailing.data.product.entity.ProductRecommendationResult;
import com.fastretailing.data.product.entity.ProductResult;
import com.fastretailing.data.product.entity.ProductResultSpa;
import com.fastretailing.data.product.entity.ProductTaxonomyGenderItem;
import com.fastretailing.data.product.entity.ProductTaxonomyItem;
import com.fastretailing.data.product.entity.ProductTaxonomyResult;
import com.fastretailing.data.product.entity.TaxonomyReaderLocal;
import com.fastretailing.data.product.entity.local.ProductCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideProductDataManagerV2Factory.java */
/* loaded from: classes2.dex */
public final class q implements lp.b<r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f>> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<r8.g0> f21224a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<r8.y0> f21225b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<o7.a> f21226c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<com.fastretailing.data.product.entity.local.j> f21227d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a<p8.d> f21228e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a<y8.b> f21229f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a<w7.x<xl.y, ProductCache>> f21230g;
    public final wr.a<w7.x<cm.a, ProductCache>> h;

    /* renamed from: i, reason: collision with root package name */
    public final wr.a<w7.x<tm.a, ProductResult>> f21231i;

    /* renamed from: j, reason: collision with root package name */
    public final wr.a<w7.x<em.j, ProductTaxonomyResult>> f21232j;

    /* renamed from: k, reason: collision with root package name */
    public final wr.a<w7.x<em.e, Pair<ProductTaxonomyResult, KeywordSuggestionResult>>> f21233k;

    /* renamed from: l, reason: collision with root package name */
    public final wr.a<w7.x<em.f, yr.l<ProductTaxonomyGenderItem, ProductTaxonomyItem, ProductTaxonomyItem>>> f21234l;

    /* renamed from: m, reason: collision with root package name */
    public final wr.a<w7.x<xl.q0, ProductResultSpa>> f21235m;

    /* renamed from: n, reason: collision with root package name */
    public final wr.a<w7.x<am.f, SPAResponseT<ProductRecommendationResult>>> f21236n;

    /* renamed from: o, reason: collision with root package name */
    public final wr.a<w7.x<am.f, SPAResponseT<ProductRecommendationResult>>> f21237o;

    /* renamed from: p, reason: collision with root package name */
    public final wr.a<w7.x<am.f, SPAResponseT<ProductRecommendationResult>>> f21238p;

    /* renamed from: q, reason: collision with root package name */
    public final wr.a<w7.x<xj.a, BarcodeHistory>> f21239q;

    /* renamed from: r, reason: collision with root package name */
    public final wr.a<w7.x<ul.b, ScanProduct>> f21240r;

    /* renamed from: s, reason: collision with root package name */
    public final wr.a<w7.x<xl.t, SPAResponseT<ProductDetailResult>>> f21241s;

    /* renamed from: t, reason: collision with root package name */
    public final wr.a<w7.x<xl.r, SPAResponseT<ProductDetailResult>>> f21242t;
    public final wr.a<w7.x<xl.f, SPAResponseT<ProductDetailResult>>> u;

    /* renamed from: v, reason: collision with root package name */
    public final wr.a<TaxonomyReaderLocal> f21243v;

    /* renamed from: w, reason: collision with root package name */
    public final wr.a<SharedPreferences> f21244w;

    /* renamed from: x, reason: collision with root package name */
    public final wr.a<q8.v> f21245x;

    /* renamed from: y, reason: collision with root package name */
    public final wr.a<q8.a> f21246y;

    /* renamed from: z, reason: collision with root package name */
    public final wr.a<a8.f> f21247z;

    public q(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, lp.d dVar6, lp.d dVar7, lp.d dVar8, lp.d dVar9, lp.d dVar10, lp.d dVar11, lp.d dVar12, lp.d dVar13, lp.d dVar14, lp.d dVar15, lp.d dVar16, lp.d dVar17, lp.d dVar18, lp.d dVar19, lp.d dVar20, lp.d dVar21, lp.d dVar22, lp.d dVar23, lp.d dVar24, lp.d dVar25, lp.d dVar26) {
        this.f21224a = dVar;
        this.f21225b = dVar2;
        this.f21226c = dVar3;
        this.f21227d = dVar4;
        this.f21228e = dVar5;
        this.f21229f = dVar6;
        this.f21230g = dVar7;
        this.h = dVar8;
        this.f21231i = dVar9;
        this.f21232j = dVar10;
        this.f21233k = dVar11;
        this.f21234l = dVar12;
        this.f21235m = dVar13;
        this.f21236n = dVar14;
        this.f21237o = dVar15;
        this.f21238p = dVar16;
        this.f21239q = dVar17;
        this.f21240r = dVar18;
        this.f21241s = dVar19;
        this.f21242t = dVar20;
        this.u = dVar21;
        this.f21243v = dVar22;
        this.f21244w = dVar23;
        this.f21245x = dVar24;
        this.f21246y = dVar25;
        this.f21247z = dVar26;
    }

    @Override // wr.a
    public final Object get() {
        r8.g0 productLocal = this.f21224a.get();
        r8.y0 productRemote = this.f21225b.get();
        o7.a barcodeReaderLocal = this.f21226c.get();
        com.fastretailing.data.product.entity.local.j productIqSharedPrefLocal = this.f21227d.get();
        p8.d storeModeLocal = this.f21228e.get();
        y8.b storeSelectionLocal = this.f21229f.get();
        w7.x<xl.y, ProductCache> productMapper = this.f21230g.get();
        w7.x<cm.a, ProductCache> productDetailMapper = this.h.get();
        w7.x<tm.a, ProductResult> storeListProductMapper = this.f21231i.get();
        w7.x<em.j, ProductTaxonomyResult> taxonomyMapper = this.f21232j.get();
        w7.x<em.e, Pair<ProductTaxonomyResult, KeywordSuggestionResult>> keywordSuggestionMapper = this.f21233k.get();
        w7.x<em.f, yr.l<ProductTaxonomyGenderItem, ProductTaxonomyItem, ProductTaxonomyItem>> productCategoryDataMapper = this.f21234l.get();
        w7.x<xl.q0, ProductResultSpa> pickupMapper = this.f21235m.get();
        w7.x<am.f, SPAResponseT<ProductRecommendationResult>> recommendationMapper = this.f21236n.get();
        w7.x<am.f, SPAResponseT<ProductRecommendationResult>> rankingMapper = this.f21237o.get();
        w7.x<am.f, SPAResponseT<ProductRecommendationResult>> recentlyViewedMapper = this.f21238p.get();
        w7.x<xj.a, BarcodeHistory> barcodeHistoryMapper = this.f21239q.get();
        w7.x<ul.b, ScanProduct> storeModeMapper = this.f21240r.get();
        w7.x<xl.t, SPAResponseT<ProductDetailResult>> pdpBannerMapper = this.f21241s.get();
        w7.x<xl.r, SPAResponseT<ProductDetailResult>> nextModelMapper = this.f21242t.get();
        w7.x<xl.f, SPAResponseT<ProductDetailResult>> collectionModelMapper = this.u.get();
        TaxonomyReaderLocal localTaxonomyReader = this.f21243v.get();
        SharedPreferences sharedPreferences = this.f21244w.get();
        q8.v commonPreferences = this.f21245x.get();
        q8.a accountPreferences = this.f21246y.get();
        a8.f devicesDataManager = this.f21247z.get();
        Intrinsics.checkNotNullParameter(productLocal, "productLocal");
        Intrinsics.checkNotNullParameter(productRemote, "productRemote");
        Intrinsics.checkNotNullParameter(barcodeReaderLocal, "barcodeReaderLocal");
        Intrinsics.checkNotNullParameter(productIqSharedPrefLocal, "productIqSharedPrefLocal");
        Intrinsics.checkNotNullParameter(storeModeLocal, "storeModeLocal");
        Intrinsics.checkNotNullParameter(storeSelectionLocal, "storeSelectionLocal");
        Intrinsics.checkNotNullParameter(productMapper, "productMapper");
        Intrinsics.checkNotNullParameter(productDetailMapper, "productDetailMapper");
        Intrinsics.checkNotNullParameter(storeListProductMapper, "storeListProductMapper");
        Intrinsics.checkNotNullParameter(taxonomyMapper, "taxonomyMapper");
        Intrinsics.checkNotNullParameter(keywordSuggestionMapper, "keywordSuggestionMapper");
        Intrinsics.checkNotNullParameter(productCategoryDataMapper, "productCategoryDataMapper");
        Intrinsics.checkNotNullParameter(pickupMapper, "pickupMapper");
        Intrinsics.checkNotNullParameter(recommendationMapper, "recommendationMapper");
        Intrinsics.checkNotNullParameter(rankingMapper, "rankingMapper");
        Intrinsics.checkNotNullParameter(recentlyViewedMapper, "recentlyViewedMapper");
        Intrinsics.checkNotNullParameter(barcodeHistoryMapper, "barcodeHistoryMapper");
        Intrinsics.checkNotNullParameter(storeModeMapper, "storeModeMapper");
        Intrinsics.checkNotNullParameter(pdpBannerMapper, "pdpBannerMapper");
        Intrinsics.checkNotNullParameter(nextModelMapper, "nextModelMapper");
        Intrinsics.checkNotNullParameter(collectionModelMapper, "collectionModelMapper");
        Intrinsics.checkNotNullParameter(localTaxonomyReader, "localTaxonomyReader");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(commonPreferences, "commonPreferences");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        vt.a.f33658a.a("Initialized V2 PDM", new Object[0]);
        return new r8.t(productLocal, productRemote, barcodeReaderLocal, productIqSharedPrefLocal, storeModeLocal, storeSelectionLocal, productMapper, productDetailMapper, storeListProductMapper, taxonomyMapper, keywordSuggestionMapper, productCategoryDataMapper, pickupMapper, recommendationMapper, rankingMapper, recentlyViewedMapper, barcodeHistoryMapper, storeModeMapper, pdpBannerMapper, nextModelMapper, collectionModelMapper, localTaxonomyReader, sharedPreferences, commonPreferences, accountPreferences, devicesDataManager);
    }
}
