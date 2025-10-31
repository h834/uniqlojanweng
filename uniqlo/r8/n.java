package r8;

import android.content.SharedPreferences;
import com.fastretailing.data.barcodereader.entity.BarcodeHistory;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.KeywordSuggestionResult;
import com.fastretailing.data.product.entity.ProductPickup;
import com.fastretailing.data.product.entity.ProductRecommendationResult;
import com.fastretailing.data.product.entity.ProductResult;
import com.fastretailing.data.product.entity.ProductTaxonomy;
import com.fastretailing.data.product.entity.ProductTaxonomyGenderItem;
import com.fastretailing.data.product.entity.ProductTaxonomyItem;
import com.fastretailing.data.product.entity.ProductTaxonomyResult;
import com.fastretailing.data.product.entity.RecommendedResponseV1;
import com.fastretailing.data.product.entity.TaxonomyReaderLocal;
import com.fastretailing.data.product.entity.local.ProductCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r8.a;
import r8.x0;

/* compiled from: ProductDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> implements r8.a<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> {

    @NotNull
    public final tr.a<RecommendationProductListT> A;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final g0 f29288a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final x0 f29289b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final o7.a f29290c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final w7.x<ProductT, ProductCache> f29291d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final w7.x<ProductDetailT, ProductCache> f29292e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final w7.x<StoreListProductT, ProductResult> f29293f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final w7.x<ProductTaxonomyT, ProductTaxonomyResult> f29294g;

    @NotNull
    public final w7.x<KeywordSuggestionT, Pair<ProductTaxonomyResult, KeywordSuggestionResult>> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final w7.x<ProductCategoryDataT, yr.l<ProductTaxonomyGenderItem, ProductTaxonomyItem, ProductTaxonomyItem>> f29295i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final w7.x<ProductPickupT, ProductPickup> f29296j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final w7.x<BarcodeReaderT, BarcodeHistory> f29297k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final w7.x<RecommendationProductListT, SPAResponseT<ProductRecommendationResult>> f29298l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final w7.x<RecommendationProductListT, SPAResponseT<ProductRecommendationResult>> f29299m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final w7.x<RecommendationProductListT, SPAResponseT<ProductRecommendationResult>> f29300n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final TaxonomyReaderLocal f29301o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f29302p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final a8.f f29303q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final q8.a f29304r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.a<Boolean> f29305s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.a<Integer> f29306t;

    @NotNull
    public final tr.a<List<BarcodeReaderT>> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<BarcodeReaderT> f29307v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.a<ProductT> f29308w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.a<Pair<String, CollectionModelT>> f29309x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final w7.y<RecommendationProductListT> f29310y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final w7.y<RecommendationProductListT> f29311z;

    /* compiled from: ProductDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29312a;

        public a(n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> nVar) {
            this.f29312a = nVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            List<RecommendedResponseV1> list;
            List<RecommendedResponseV1> list2;
            n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> nVar;
            boolean z10;
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            ProductRecommendationResult productRecommendationResult = (ProductRecommendationResult) it.getResult();
            if (productRecommendationResult != null) {
                ProductRecommendationResult.ProductItemResult general = productRecommendationResult.getGeneral();
                List<RecommendedResponseV1> list3 = null;
                if (general != null) {
                    list = general.getItems();
                } else {
                    list = null;
                }
                if (list == null) {
                    list = zr.b0.f39229a;
                }
                List<RecommendedResponseV1> list4 = list;
                ProductRecommendationResult.ProductItemResult ranking = productRecommendationResult.getRanking();
                if (ranking != null) {
                    list2 = ranking.getItems();
                } else {
                    list2 = null;
                }
                if (list2 == null) {
                    list2 = zr.b0.f39229a;
                }
                ArrayList D = zr.z.D(list2, list4);
                ProductRecommendationResult.ProductItemResult history = productRecommendationResult.getHistory();
                if (history != null) {
                    list3 = history.getItems();
                }
                if (list3 == null) {
                    list3 = zr.b0.f39229a;
                }
                ArrayList D2 = zr.z.D(list3, D);
                ArrayList arrayList = new ArrayList();
                Iterator it2 = D2.iterator();
                while (true) {
                    boolean hasNext = it2.hasNext();
                    nVar = this.f29312a;
                    if (!hasNext) {
                        break;
                    }
                    Object next = it2.next();
                    String productId = ((RecommendedResponseV1) next).getProductId();
                    if (productId != null) {
                        z10 = !nVar.f29288a.n(productId);
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList(zr.q.i(arrayList));
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    arrayList2.add(com.fastretailing.data.product.entity.local.g.e((RecommendedResponseV1) it3.next()));
                }
                nVar.f29288a.e(arrayList2);
            }
        }
    }

    /* compiled from: ProductDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class b<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29313a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f29314b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f29315c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f29316d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ boolean f29317e;

        public b(n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> nVar, String str, boolean z10, String str2, boolean z11) {
            this.f29313a = nVar;
            this.f29314b = str;
            this.f29315c = z10;
            this.f29316d = str2;
            this.f29317e = z11;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            SPAResponseT<ProductRecommendationResult> it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> nVar = this.f29313a;
            nVar.f29310y.b(nVar.f29298l.a(it), this.f29314b);
            if (this.f29315c) {
                String str = this.f29316d;
                if (str == null) {
                    str = "";
                }
                nVar.f29311z.b(nVar.f29299m.a(it), str);
            }
            if (this.f29317e) {
                nVar.A.c(nVar.f29300n.a(it));
            }
        }
    }

    /* compiled from: ProductDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class c<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29318a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f29319b;

        public c(n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> nVar, String str) {
            this.f29318a = nVar;
            this.f29319b = str;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> nVar = this.f29318a;
            nVar.f29310y.b(nVar.f29298l.a(new SPAResponseT<>("", null)), this.f29319b);
        }
    }

    /* compiled from: ProductDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class d extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29320a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f29321b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f29322c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f29323d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f29324e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f29325f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f29326i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ String f29327p;

        /* renamed from: q, reason: collision with root package name */
        public final /* synthetic */ String f29328q;

        /* renamed from: r, reason: collision with root package name */
        public final /* synthetic */ Integer f29329r;

        /* renamed from: s, reason: collision with root package name */
        public final /* synthetic */ boolean f29330s;

        /* renamed from: t, reason: collision with root package name */
        public final /* synthetic */ boolean f29331t;
        public final /* synthetic */ boolean u;

        /* renamed from: v, reason: collision with root package name */
        public final /* synthetic */ Boolean f29332v;

        /* renamed from: w, reason: collision with root package name */
        public final /* synthetic */ String f29333w;

        /* renamed from: x, reason: collision with root package name */
        public final /* synthetic */ Boolean f29334x;

        /* renamed from: y, reason: collision with root package name */
        public final /* synthetic */ String f29335y;

        /* renamed from: z, reason: collision with root package name */
        public final /* synthetic */ Boolean f29336z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> nVar, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Integer num, boolean z10, boolean z11, boolean z12, Boolean bool, String str9, Boolean bool2, String str10, Boolean bool3) {
            super(0);
            this.f29320a = nVar;
            this.f29321b = str;
            this.f29322c = str2;
            this.f29323d = str3;
            this.f29324e = str4;
            this.f29325f = str5;
            this.f29326i = str6;
            this.f29327p = str7;
            this.f29328q = str8;
            this.f29329r = num;
            this.f29330s = z10;
            this.f29331t = z11;
            this.u = z12;
            this.f29332v = bool;
            this.f29333w = str9;
            this.f29334x = bool2;
            this.f29335y = str10;
            this.f29336z = bool3;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f29320a.e(this.f29321b, this.f29322c, this.f29323d, this.f29324e, this.f29325f, this.f29326i, this.f29327p, this.f29328q, this.f29329r, this.f29330s, this.f29331t, this.u, this.f29332v, this.f29333w, this.f29334x, this.f29335y, this.f29336z);
        }
    }

    /* compiled from: ProductDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class e<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29337a;

        public e(n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> nVar) {
            this.f29337a = nVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            ProductTaxonomy it = (ProductTaxonomy) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            ProductTaxonomyResult result = it.getResult();
            n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> nVar = this.f29337a;
            if (result != null) {
                nVar.f29301o.writeTaxonomyTree(result);
            }
            nVar.f29305s.c(Boolean.FALSE);
        }
    }

    /* compiled from: ProductDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class f extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29338a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Boolean f29339b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f29340c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> nVar, Boolean bool, boolean z10) {
            super(0);
            this.f29338a = nVar;
            this.f29339b = bool;
            this.f29340c = z10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f29338a.J(this.f29339b, this.f29340c);
        }
    }

    /* compiled from: ProductDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class g<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29341a;

        public g(n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> nVar) {
            this.f29341a = nVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            this.f29341a.f29305s.c(Boolean.FALSE);
        }
    }

    /* compiled from: ProductDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class h<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29342a;

        public h(n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> nVar) {
            this.f29342a = nVar;
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> nVar = this.f29342a;
            return nVar.h.a(new Pair<>(nVar.f29301o.readTaxonomyTree(), it.getResult()));
        }
    }

    /* compiled from: ProductDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class i extends ms.j implements Function0<wq.p<KeywordSuggestionT>> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> f29343a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f29344b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ int f29345c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f29346d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ int f29347e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(n<ProductT, ProductDetailT, StoreListProductT, ProductTaxonomyT, KeywordSuggestionT, ProductCategoryDataT, ProductPickupT, RecommendationProductListT, BarcodeReaderT, StoreModeProductT, PDPBannerT, NextModelT, CollectionModelT> nVar, String str, int i10, int i11, int i12) {
            super(0);
            this.f29343a = nVar;
            this.f29344b = str;
            this.f29345c = i10;
            this.f29346d = i11;
            this.f29347e = i12;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return this.f29343a.x(this.f29344b, this.f29345c, this.f29346d, this.f29347e);
        }
    }

    public n(@NotNull SharedPreferences sharedPreferences, @NotNull o7.a barcodeReaderLocal, @NotNull w7.x productDetailsMapper, @NotNull w7.x productMaterialsMapper, @NotNull w7.x storeListProductMapper, @NotNull w7.x taxonomyMapper, @NotNull w7.x keywordSuggestionMapper, @NotNull w7.x productCategoryDataMapper, @NotNull w7.x pickupMapper, @NotNull w7.x barcodeHistoryMapper, @NotNull w7.x recommendationMapper, @NotNull w7.x rankingMapper, @NotNull w7.x recentlyViewedMapper, @NotNull a8.f devicesDataManager, @NotNull q8.a accountPreferences, @NotNull g0 productLocal, @NotNull x0 productRemote, @NotNull TaxonomyReaderLocal localTaxonomy) {
        Intrinsics.checkNotNullParameter(productLocal, "productLocal");
        Intrinsics.checkNotNullParameter(productRemote, "productRemote");
        Intrinsics.checkNotNullParameter(barcodeReaderLocal, "barcodeReaderLocal");
        Intrinsics.checkNotNullParameter(productDetailsMapper, "productDetailsMapper");
        Intrinsics.checkNotNullParameter(productMaterialsMapper, "productMaterialsMapper");
        Intrinsics.checkNotNullParameter(storeListProductMapper, "storeListProductMapper");
        Intrinsics.checkNotNullParameter(taxonomyMapper, "taxonomyMapper");
        Intrinsics.checkNotNullParameter(keywordSuggestionMapper, "keywordSuggestionMapper");
        Intrinsics.checkNotNullParameter(productCategoryDataMapper, "productCategoryDataMapper");
        Intrinsics.checkNotNullParameter(pickupMapper, "pickupMapper");
        Intrinsics.checkNotNullParameter(barcodeHistoryMapper, "barcodeHistoryMapper");
        Intrinsics.checkNotNullParameter(recommendationMapper, "recommendationMapper");
        Intrinsics.checkNotNullParameter(rankingMapper, "rankingMapper");
        Intrinsics.checkNotNullParameter(recentlyViewedMapper, "recentlyViewedMapper");
        Intrinsics.checkNotNullParameter(localTaxonomy, "localTaxonomy");
        Intrinsics.checkNotNullParameter(sharedPreferences, "sharedPreferences");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        this.f29288a = productLocal;
        this.f29289b = productRemote;
        this.f29290c = barcodeReaderLocal;
        this.f29291d = productDetailsMapper;
        this.f29292e = productMaterialsMapper;
        this.f29293f = storeListProductMapper;
        this.f29294g = taxonomyMapper;
        this.h = keywordSuggestionMapper;
        this.f29295i = productCategoryDataMapper;
        this.f29296j = pickupMapper;
        this.f29297k = barcodeHistoryMapper;
        this.f29298l = recommendationMapper;
        this.f29299m = rankingMapper;
        this.f29300n = recentlyViewedMapper;
        this.f29301o = localTaxonomy;
        this.f29302p = sharedPreferences;
        this.f29303q = devicesDataManager;
        this.f29304r = accountPreferences;
        tr.a<Boolean> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f29305s = D;
        tr.a<Integer> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.f29306t = D2;
        Intrinsics.checkNotNullExpressionValue(tr.a.D(), "create(...)");
        tr.a<List<BarcodeReaderT>> D3 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D3, "create(...)");
        this.u = D3;
        this.f29307v = androidx.activity.b.l("create(...)");
        tr.a<ProductT> D4 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D4, "create(...)");
        this.f29308w = D4;
        tr.a<Pair<String, CollectionModelT>> D5 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D5, "create(...)");
        this.f29309x = D5;
        this.f29310y = new w7.y<>(0);
        this.f29311z = new w7.y<>(0);
        tr.a<RecommendationProductListT> D6 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D6, "create(...)");
        this.A = D6;
    }

    @Override // r8.a
    @NotNull
    public final wq.p<SPAResponseT<com.fastretailing.data.product.entity.local.o>> A() {
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // r8.a
    @NotNull
    public final dr.h B(int i10) {
        dr.h hVar = new dr.h(new q8.g0(this, i10, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // r8.a
    @NotNull
    public final wq.b C() {
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // r8.a
    @NotNull
    public final ir.k D() {
        ir.k kVar = new ir.k(new r8.c(this, 0));
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // r8.a
    @NotNull
    public final hr.f0 E(@NotNull String productId, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        hr.f0 f10 = this.f29288a.f(productId, null);
        o oVar = new o(this);
        f10.getClass();
        hr.f0 f0Var = new hr.f0(f10, oVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.a
    @NotNull
    public final wq.b F(@NotNull String productId, String str, @NotNull String imageRatio, boolean z10) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        return w7.s.a(ag.x.d(new ir.f(this.f29289b.a(productId, imageRatio), new l(this)), "ignoreElement(...)"), this.f29303q, z10, new m(this, productId, str, z10, imageRatio));
    }

    @Override // r8.a
    @NotNull
    public final hr.a0 G() {
        tr.a<Boolean> aVar = this.f29305s;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // r8.a
    @NotNull
    public final dr.r H(@NotNull String l3Id, @NotNull String imageRatio, boolean z10) {
        Intrinsics.checkNotNullParameter(l3Id, "l3Id");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        x0 x0Var = this.f29289b;
        x0Var.getClass();
        Intrinsics.checkNotNullParameter(l3Id, "l3Id");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        x0.a aVar = x0Var.f29467a;
        w7.b bVar = x0Var.f29469c;
        ir.i iVar = new ir.i(new ir.f(w7.s.d(aVar.b(bVar.a(), bVar.B0(), l3Id, bVar.getLocale(), imageRatio), x0Var.f29470d), new r8.e(this)), new r8.g(this, l3Id));
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        return w7.s.a(iVar, this.f29303q, z10, new r8.h(this, l3Id, z10, imageRatio));
    }

    @Override // r8.a
    @NotNull
    public final wq.b I(@NotNull String str, @NotNull String str2, @NotNull String str3, boolean z10) {
        ag.x.l(str, "productId", str2, "priceGroupSequence", str3, "imageRatio");
        dr.j jVar = new dr.j(new ir.n(this.f29289b.a(str, str3), new j(this)));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        return w7.s.a(jVar, this.f29303q, z10, new k(this, str, str2, z10, str3));
    }

    @Override // r8.a
    @NotNull
    public final wq.b J(Boolean bool, boolean z10) {
        this.f29305s.c(Boolean.TRUE);
        x0 x0Var = this.f29289b;
        w7.b bVar = x0Var.f29469c;
        dr.p l10 = w7.s.a(ag.x.d(new ir.f(w7.s.d(x0Var.f29467a.a(bVar.a(), bVar.B0(), bVar.getLocale(), bool), x0Var.f29470d), new e(this)), "ignoreElement(...)"), this.f29303q, z10, new f(this, bool, z10)).g(new g(this)).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        return l10;
    }

    @Override // r8.a
    @NotNull
    public final wq.b K(@NotNull String l2Id) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // r8.a
    @NotNull
    public final wq.j<PDPBannerT> L(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // r8.a
    @NotNull
    public final tr.d a(String str) {
        if (str == null) {
            str = "";
        }
        return this.f29310y.a(str);
    }

    @Override // r8.a
    @NotNull
    public final hr.k b() {
        hr.k j10 = this.f29306t.t(Integer.valueOf(this.f29302p.getInt("product_home_spinner_gender", 0))).j();
        Intrinsics.checkNotNullExpressionValue(j10, "distinctUntilChanged(...)");
        return j10;
    }

    @Override // r8.a
    @NotNull
    public final wq.b c() {
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // r8.a
    @NotNull
    public final wq.b d(@NotNull String trackingId, @NotNull String sub, @NotNull String gender, Boolean bool, @NotNull String screenType, @NotNull String imageRatio, Boolean bool2, Boolean bool3) {
        Intrinsics.checkNotNullParameter(trackingId, "trackingId");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        return a.C0406a.b(this, "home", trackingId, sub, null, "general", null, gender, null, 30, true, false, false, bool, screenType, bool3, imageRatio, bool2, 2048);
    }

    @Override // r8.a
    @NotNull
    public final wq.b e(@NotNull String screen, @NotNull String trackingId, @NotNull String sub, String str, @NotNull String scheme, String str2, String str3, String str4, Integer num, boolean z10, boolean z11, boolean z12, Boolean bool, @NotNull String screenType, Boolean bool2, @NotNull String imageRatio, Boolean bool3) {
        String screen2;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(trackingId, "trackingId");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        if (Intrinsics.a(screen, "navigation")) {
            screen2 = "home";
        } else {
            screen2 = screen;
        }
        if (str2 != null && !Intrinsics.a(screen, "navigation")) {
            str6 = str2;
        } else {
            if (!z10 && !Intrinsics.a(screen, "navigation")) {
                str5 = this.f29304r.V();
            } else {
                str5 = null;
            }
            str6 = str5;
        }
        x0 x0Var = this.f29289b;
        x0Var.getClass();
        Intrinsics.checkNotNullParameter(screen2, "screen");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        x0.a aVar = x0Var.f29467a;
        w7.b bVar = x0Var.f29469c;
        dr.j jVar = new dr.j(new ir.d(new ir.f(new ir.f(w7.s.d(aVar.c(bVar.B0(), bVar.a(), z10, screen2, scheme, bVar.getLocale(), num, str6, bool, bool2, str3, imageRatio, bool3), x0Var.f29470d), new a(this)), new b(this, screenType, z10, str3, z11)), new c(this, screenType)));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        return w7.s.a(jVar, this.f29303q, false, new d(this, screen, trackingId, sub, str, scheme, str2, str3, str4, num, z10, z11, z12, bool, screenType, bool2, imageRatio, bool3));
    }

    @Override // r8.a
    @NotNull
    public final dr.j f() {
        ir.m b9 = this.f29290c.b();
        r8.i iVar = new r8.i(this);
        b9.getClass();
        return ag.x.d(new ir.f(b9, iVar), "ignoreElement(...)");
    }

    @Override // r8.a
    @NotNull
    public final dr.h g(int i10) {
        dr.h hVar = new dr.h(new c8.s(this, i10, 1));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // r8.a
    @NotNull
    public final wq.j<Integer> g0() {
        return b();
    }

    @Override // r8.a
    @NotNull
    public final hr.a0 h(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        ok.b bVar = new ok.b(productId);
        tr.a<Pair<String, CollectionModelT>> aVar = this.f29309x;
        aVar.getClass();
        hr.a0 a0Var = new hr.a0(new hr.f0(new hr.s(aVar, bVar), r8.d.f29156a));
        Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
        return a0Var;
    }

    @Override // r8.a
    @NotNull
    public final wq.j<Boolean> i() {
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // r8.a
    @NotNull
    public final Pair<Boolean, Integer> j(@NotNull List<Pair<Integer, String>> genderList, @NotNull List<String> genders) {
        Intrinsics.checkNotNullParameter(genderList, "genderList");
        Intrinsics.checkNotNullParameter(genders, "genders");
        return new Pair<>(Boolean.FALSE, Integer.valueOf(this.f29302p.getInt("product_home_spinner_gender", 0)));
    }

    @Override // r8.a
    @NotNull
    public final tr.d k(@NotNull String gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        return this.f29311z.a(gender);
    }

    @Override // r8.a
    @NotNull
    public final wq.j<StoreModeProductT> l() {
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // r8.a
    @NotNull
    public final wq.b m(@NotNull String epc, boolean z10) {
        Intrinsics.checkNotNullParameter(epc, "epc");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // r8.a
    @NotNull
    public final hr.a0 n() {
        tr.a<RecommendationProductListT> aVar = this.A;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // r8.a
    @NotNull
    public final wq.j<NextModelT> o(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // r8.a
    @NotNull
    public final hr.a0 p() {
        tr.a<List<BarcodeReaderT>> aVar = this.u;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // r8.a
    @NotNull
    public final hr.a0 q() {
        tr.a<ProductT> aVar = this.f29308w;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // r8.a
    @NotNull
    public final wq.j<List<StoreModeProductT>> r() {
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // r8.a
    @NotNull
    public final hr.a0 s() {
        tr.b<BarcodeReaderT> bVar = this.f29307v;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // r8.a
    @NotNull
    public final hr.f0 t(@NotNull String productId, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        hr.f0 f10 = this.f29288a.f(productId, null);
        q qVar = new q(this);
        f10.getClass();
        hr.f0 f0Var = new hr.f0(f10, qVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.a
    @NotNull
    public final ir.m u() {
        ir.m f10 = wq.p.f(Integer.valueOf(this.f29302p.getInt("product_gender", -1)));
        Intrinsics.checkNotNullExpressionValue(f10, "just(...)");
        return f10;
    }

    @Override // r8.a
    @NotNull
    public final hr.f0 v(@NotNull String productId, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        hr.f0 f10 = this.f29288a.f(productId, null);
        p pVar = new p(this);
        f10.getClass();
        hr.f0 f0Var = new hr.f0(f10, pVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.a
    @NotNull
    public final ir.k w(final Integer num, final Integer num2, final Integer num3) {
        ir.k kVar = new ir.k(new Callable() { // from class: r8.b
            @Override // java.util.concurrent.Callable
            public final Object call() {
                ProductTaxonomyGenderItem productTaxonomyGenderItem;
                ProductTaxonomyItem productTaxonomyItem;
                boolean z10;
                Object obj;
                boolean z11;
                Object obj2;
                boolean z12;
                n this$0 = n.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                ProductTaxonomyResult readTaxonomyTree = this$0.f29301o.readTaxonomyTree();
                List<ProductTaxonomyGenderItem> genders = readTaxonomyTree.getGenders();
                Object obj3 = null;
                if (genders != null) {
                    Iterator<T> it = genders.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj2 = it.next();
                            int id2 = ((ProductTaxonomyGenderItem) obj2).getId();
                            Integer num4 = num;
                            if (num4 != null && id2 == num4.intValue()) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                break;
                            }
                        } else {
                            obj2 = null;
                            break;
                        }
                    }
                    productTaxonomyGenderItem = (ProductTaxonomyGenderItem) obj2;
                } else {
                    productTaxonomyGenderItem = null;
                }
                List<ProductTaxonomyItem> classes = readTaxonomyTree.getClasses();
                if (classes != null) {
                    Iterator<T> it2 = classes.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            obj = it2.next();
                            int id3 = ((ProductTaxonomyItem) obj).getId();
                            Integer num5 = num2;
                            if (num5 != null && id3 == num5.intValue()) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (z11) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    productTaxonomyItem = (ProductTaxonomyItem) obj;
                } else {
                    productTaxonomyItem = null;
                }
                List<ProductTaxonomyItem> categories = readTaxonomyTree.getCategories();
                if (categories != null) {
                    Iterator<T> it3 = categories.iterator();
                    while (true) {
                        if (!it3.hasNext()) {
                            break;
                        }
                        Object next = it3.next();
                        int id4 = ((ProductTaxonomyItem) next).getId();
                        Integer num6 = num3;
                        if (num6 != null && id4 == num6.intValue()) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            obj3 = next;
                            break;
                        }
                    }
                    obj3 = (ProductTaxonomyItem) obj3;
                }
                return this$0.f29295i.a(new yr.l<>(productTaxonomyGenderItem, productTaxonomyItem, obj3));
            }
        });
        Intrinsics.checkNotNullExpressionValue(kVar, "fromCallable(...)");
        return kVar;
    }

    @Override // r8.a
    @NotNull
    public final wq.p<KeywordSuggestionT> x(@NotNull String keyword, int i10, int i11, int i12) {
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        x0 x0Var = this.f29289b;
        x0Var.getClass();
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        z0 z0Var = x0Var.f29471e;
        w7.b bVar = x0Var.f29469c;
        ir.n nVar = new ir.n(w7.s.f(z0Var.i(bVar.B0(), bVar.getLocale(), keyword, i10, i11, i12), x0Var.f29470d), new h(this));
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        return w7.s.b(nVar, this.f29303q, true, new i(this, keyword, i10, i11, i12));
    }

    @Override // r8.a
    @NotNull
    public final wq.b y(@NotNull String trackingId, @NotNull String sub, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(trackingId, "trackingId");
        Intrinsics.checkNotNullParameter(sub, "sub");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        return e("home", trackingId, sub, null, "apphome_rr", null, null, null, 30, false, true, true, null, "", null, imageRatio, null);
    }

    @Override // r8.a
    @NotNull
    public final dr.q z() {
        dr.q f10 = this.f29290c.c().f(new o7.b(this, 2));
        Intrinsics.checkNotNullExpressionValue(f10, "doOnComplete(...)");
        return f10;
    }
}
