package kj;

import android.content.SharedPreferences;
import com.fastretailing.data.barcodereader.entity.BarcodeHistory;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.KeywordSuggestionResult;
import com.fastretailing.data.product.entity.ProductPickup;
import com.fastretailing.data.product.entity.ProductRecommendationResult;
import com.fastretailing.data.product.entity.ProductResult;
import com.fastretailing.data.product.entity.ProductTaxonomyGenderItem;
import com.fastretailing.data.product.entity.ProductTaxonomyItem;
import com.fastretailing.data.product.entity.ProductTaxonomyResult;
import com.fastretailing.data.product.entity.TaxonomyReaderLocal;
import com.fastretailing.data.product.entity.local.ProductCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideProductDataManagerV1Factory.java */
/* loaded from: classes2.dex */
public final class p implements lp.b<r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f>> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<r8.g0> f21189a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<r8.x0> f21190b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<o7.a> f21191c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<w7.x<xl.y, ProductCache>> f21192d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a<w7.x<cm.a, ProductCache>> f21193e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a<w7.x<tm.a, ProductResult>> f21194f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a<w7.x<em.j, ProductTaxonomyResult>> f21195g;
    public final wr.a<w7.x<em.e, Pair<ProductTaxonomyResult, KeywordSuggestionResult>>> h;

    /* renamed from: i, reason: collision with root package name */
    public final wr.a<w7.x<em.f, yr.l<ProductTaxonomyGenderItem, ProductTaxonomyItem, ProductTaxonomyItem>>> f21196i;

    /* renamed from: j, reason: collision with root package name */
    public final wr.a<w7.x<xl.q0, ProductPickup>> f21197j;

    /* renamed from: k, reason: collision with root package name */
    public final wr.a<w7.x<xj.a, BarcodeHistory>> f21198k;

    /* renamed from: l, reason: collision with root package name */
    public final wr.a<w7.x<am.f, SPAResponseT<ProductRecommendationResult>>> f21199l;

    /* renamed from: m, reason: collision with root package name */
    public final wr.a<w7.x<am.f, SPAResponseT<ProductRecommendationResult>>> f21200m;

    /* renamed from: n, reason: collision with root package name */
    public final wr.a<w7.x<am.f, SPAResponseT<ProductRecommendationResult>>> f21201n;

    /* renamed from: o, reason: collision with root package name */
    public final wr.a<TaxonomyReaderLocal> f21202o;

    /* renamed from: p, reason: collision with root package name */
    public final wr.a<SharedPreferences> f21203p;

    /* renamed from: q, reason: collision with root package name */
    public final wr.a<q8.a> f21204q;

    /* renamed from: r, reason: collision with root package name */
    public final wr.a<a8.f> f21205r;

    public p(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, lp.d dVar6, lp.d dVar7, lp.d dVar8, lp.d dVar9, lp.d dVar10, lp.d dVar11, lp.d dVar12, lp.d dVar13, lp.d dVar14, lp.d dVar15, lp.d dVar16, lp.d dVar17, lp.d dVar18) {
        this.f21189a = dVar;
        this.f21190b = dVar2;
        this.f21191c = dVar3;
        this.f21192d = dVar4;
        this.f21193e = dVar5;
        this.f21194f = dVar6;
        this.f21195g = dVar7;
        this.h = dVar8;
        this.f21196i = dVar9;
        this.f21197j = dVar10;
        this.f21198k = dVar11;
        this.f21199l = dVar12;
        this.f21200m = dVar13;
        this.f21201n = dVar14;
        this.f21202o = dVar15;
        this.f21203p = dVar16;
        this.f21204q = dVar17;
        this.f21205r = dVar18;
    }

    @Override // wr.a
    public final Object get() {
        r8.g0 productLocal = this.f21189a.get();
        r8.x0 productRemote = this.f21190b.get();
        o7.a barcodeReaderLocal = this.f21191c.get();
        w7.x<xl.y, ProductCache> productMapper = this.f21192d.get();
        w7.x<cm.a, ProductCache> productDetailMapper = this.f21193e.get();
        w7.x<tm.a, ProductResult> storeListProductMapper = this.f21194f.get();
        w7.x<em.j, ProductTaxonomyResult> taxonomyMapper = this.f21195g.get();
        w7.x<em.e, Pair<ProductTaxonomyResult, KeywordSuggestionResult>> keywordSuggestionMapper = this.h.get();
        w7.x<em.f, yr.l<ProductTaxonomyGenderItem, ProductTaxonomyItem, ProductTaxonomyItem>> productCategoryDataMapper = this.f21196i.get();
        w7.x<xl.q0, ProductPickup> pickupMapper = this.f21197j.get();
        w7.x<xj.a, BarcodeHistory> barcodeHistoryMapper = this.f21198k.get();
        w7.x<am.f, SPAResponseT<ProductRecommendationResult>> recommendationMapper = this.f21199l.get();
        w7.x<am.f, SPAResponseT<ProductRecommendationResult>> rankingMapper = this.f21200m.get();
        w7.x<am.f, SPAResponseT<ProductRecommendationResult>> recentlyViewedMapper = this.f21201n.get();
        TaxonomyReaderLocal localTaxonomyReader = this.f21202o.get();
        SharedPreferences sharedPreferences = this.f21203p.get();
        q8.a accountPreferences = this.f21204q.get();
        a8.f devicesDataManager = this.f21205r.get();
        Intrinsics.checkNotNullParameter(productLocal, "productLocal");
        Intrinsics.checkNotNullParameter(productRemote, "productRemote");
        Intrinsics.checkNotNullParameter(barcodeReaderLocal, "barcodeReaderLocal");
        Intrinsics.checkNotNullParameter(productMapper, "productMapper");
        Intrinsics.checkNotNullParameter(productDetailMapper, "productDetailMapper");
        Intrinsics.checkNotNullParameter(storeListProductMapper, "storeListProductMapper");
        Intrinsics.checkNotNullParameter(taxonomyMapper, "taxonomyMapper");
        Intrinsics.checkNotNullParameter(keywordSuggestionMapper, "keywordSuggestionMapper");
        Intrinsics.checkNotNullParameter(productCategoryDataMapper, "productCategoryDataMapper");
        Intrinsics.checkNotNullParameter(pickupMapper, "pickupMapper");
        Intrinsics.checkNotNullParameter(barcodeHistoryMapper, "barcodeHistoryMapper");
        Intrinsics.checkNotNullParameter(recommendationMapper, "recommendationMapper");
        Intrinsics.checkNotNullParameter(rankingMapper, "rankingMapper");
        Intrinsics.checkNotNullParameter(recentlyViewedMapper, "recentlyViewedMapper");
        Intrinsics.checkNotNullParameter(localTaxonomyReader, "localTaxonomyReader");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        vt.a.f33658a.a("Initialized V1 PDM", new Object[0]);
        return new r8.n(sharedPreferences, barcodeReaderLocal, productMapper, productDetailMapper, storeListProductMapper, taxonomyMapper, keywordSuggestionMapper, productCategoryDataMapper, pickupMapper, barcodeHistoryMapper, recommendationMapper, rankingMapper, recentlyViewedMapper, devicesDataManager, accountPreferences, productLocal, productRemote, localTaxonomyReader);
    }
}
