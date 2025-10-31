package v8;

import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.product.entity.ProductItem;
import com.fastretailing.data.product.entity.ProductResultSpa;
import com.fastretailing.data.product.entity.ProductSearchResult;
import com.fastretailing.data.product.entity.StoreProductsRankingResult;
import com.fastretailing.data.search.entity.SearchRecommendedStore;
import com.fastretailing.data.search.entity.SearchStoreItem;
import com.fastretailing.data.search.entity.SearchStoreResult;
import com.fastretailing.data.store.entity.StoreList;
import com.fastretailing.data.store.entity.StoreStockDetailList;
import hr.f0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r8.g0;
import r8.y0;
import v8.a;
import v8.c0;
import zr.n0;

/* compiled from: SearchDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class l<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> implements v8.a<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final y0 f33124a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final c0 f33125b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final g0 f33126c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final x8.j f33127d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final y8.b f33128e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final w7.x<PRODUCT, ProductSearchResult> f33129f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final w7.x<STORE, SearchStoreResult> f33130g;

    @NotNull
    public final w7.x<RECOMMENDED_STORE, SPAResponseT<List<SearchRecommendedStore>>> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final w7.x<STORELIST, SPAResponseT<StoreList>> f33131i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final w7.x<STORELIST, SPAResponseT<StoreStockDetailList>> f33132j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final a8.f f33133k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final w7.x<PRODUCT, SPAResponseT<StoreProductsRankingResult>> f33134l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<String, PRODUCT>> f33135m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<String, STORE>> f33136n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final tr.b<Throwable> f33137o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<String, RECOMMENDED_STORE>> f33138p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.b<Throwable> f33139q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final tr.b<STORELIST> f33140r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final tr.b<Throwable> f33141s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final tr.b<STORELIST> f33142t;

    @NotNull
    public final tr.b<STORELIST> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final tr.b<Throwable> f33143v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.a<PRODUCT> f33144w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.a<Pair<String, PRODUCT>> f33145x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final w7.y<PRODUCT> f33146y;

    /* compiled from: SearchDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> f33147a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f33148b;

        public a(l<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> lVar, String str) {
            this.f33147a = lVar;
            this.f33148b = str;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            ArrayList arrayList;
            SPAResponseT productResultResponse = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(productResultResponse, "productResultResponse");
            ProductResultSpa productResultSpa = (ProductResultSpa) productResultResponse.getResult();
            if (productResultSpa != null) {
                l<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> lVar = this.f33147a;
                lVar.f33145x.c(new Pair<>(this.f33148b, lVar.f33129f.a(new ProductSearchResult(null, productResultSpa))));
                List<ProductResultSpa.RelaxedQueryItems> relaxedQueryItems = productResultSpa.getRelaxedQueryItems();
                ArrayList arrayList2 = new ArrayList(zr.q.i(relaxedQueryItems));
                Iterator<T> it = relaxedQueryItems.iterator();
                while (it.hasNext()) {
                    List<ProductItem> items = ((ProductResultSpa.RelaxedQueryItems) it.next()).getItems();
                    if (items != null) {
                        List<ProductItem> list = items;
                        arrayList = new ArrayList(zr.q.i(list));
                        Iterator<T> it2 = list.iterator();
                        while (it2.hasNext()) {
                            arrayList.add(com.fastretailing.data.product.entity.local.g.c((ProductItem) it2.next()));
                        }
                        lVar.f33126c.e(arrayList);
                    } else {
                        arrayList = null;
                    }
                    arrayList2.add(arrayList);
                }
            }
        }
    }

    /* compiled from: SearchDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class b<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> f33149a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Set<String> f33150b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f33151c;

        public b(l<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> lVar, Set<String> set, String str) {
            this.f33149a = lVar;
            this.f33150b = set;
            this.f33151c = str;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            List list;
            SPAResponseT productResultResponse = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(productResultResponse, "productResultResponse");
            ProductResultSpa productResultSpa = (ProductResultSpa) productResultResponse.getResult();
            if (productResultSpa != null) {
                List<ProductItem> items = productResultSpa.getItems();
                l<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> lVar = this.f33149a;
                if (items != null) {
                    List<ProductItem> list2 = items;
                    ArrayList arrayList = new ArrayList(zr.q.i(list2));
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        arrayList.add(com.fastretailing.data.product.entity.local.g.c((ProductItem) it.next()));
                    }
                    lVar.f33126c.e(arrayList);
                }
                w7.x<PRODUCT, ProductSearchResult> xVar = lVar.f33129f;
                Set<String> set = this.f33150b;
                if (set != null) {
                    list = zr.z.M(set);
                } else {
                    list = null;
                }
                PRODUCT a10 = xVar.a(new ProductSearchResult(list, productResultSpa));
                lVar.f33135m.c(new Pair<>(this.f33151c, a10));
                lVar.f33144w.c(a10);
            }
        }
    }

    /* compiled from: SearchDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class c<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> f33152a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f33153b;

        public c(l<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> lVar, String str) {
            this.f33152a = lVar;
            this.f33153b = str;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            SearchStoreResult searchStoreResult = (SearchStoreResult) it.getResult();
            if (searchStoreResult != null) {
                l<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> lVar = this.f33152a;
                lVar.f33136n.c(new Pair<>(this.f33153b, lVar.f33130g.a(searchStoreResult)));
                List<SearchStoreItem> items = searchStoreResult.getItems();
                if (items != null) {
                    lVar.f33127d.c(items);
                }
            }
        }
    }

    /* compiled from: SearchDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class d<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> f33154a;

        public d(l<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> lVar) {
            this.f33154a = lVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            this.f33154a.f33137o.c(it);
        }
    }

    /* compiled from: SearchDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class e extends ms.j implements Function0<wq.b> {
        public final /* synthetic */ Boolean A;
        public final /* synthetic */ int B;
        public final /* synthetic */ int C;
        public final /* synthetic */ String D;

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ l<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> f33155a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f33156b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f33157c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f33158d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ a.b f33159e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f33160f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f33161i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ String f33162p;

        /* renamed from: q, reason: collision with root package name */
        public final /* synthetic */ String f33163q;

        /* renamed from: r, reason: collision with root package name */
        public final /* synthetic */ a.e f33164r;

        /* renamed from: s, reason: collision with root package name */
        public final /* synthetic */ a.d f33165s;

        /* renamed from: t, reason: collision with root package name */
        public final /* synthetic */ a.f f33166t;
        public final /* synthetic */ String u;

        /* renamed from: v, reason: collision with root package name */
        public final /* synthetic */ String f33167v;

        /* renamed from: w, reason: collision with root package name */
        public final /* synthetic */ boolean f33168w;

        /* renamed from: x, reason: collision with root package name */
        public final /* synthetic */ Integer f33169x;

        /* renamed from: y, reason: collision with root package name */
        public final /* synthetic */ String f33170y;

        /* renamed from: z, reason: collision with root package name */
        public final /* synthetic */ Boolean f33171z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(l<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> lVar, String str, String str2, String str3, a.b bVar, String str4, String str5, String str6, String str7, a.e eVar, a.d dVar, a.f fVar, String str8, String str9, boolean z10, Integer num, String str10, Boolean bool, Boolean bool2, int i10, int i11, String str11) {
            super(0);
            this.f33155a = lVar;
            this.f33156b = str;
            this.f33157c = str2;
            this.f33158d = str3;
            this.f33159e = bVar;
            this.f33160f = str4;
            this.f33161i = str5;
            this.f33162p = str6;
            this.f33163q = str7;
            this.f33164r = eVar;
            this.f33165s = dVar;
            this.f33166t = fVar;
            this.u = str8;
            this.f33167v = str9;
            this.f33168w = z10;
            this.f33169x = num;
            this.f33170y = str10;
            this.f33171z = bool;
            this.A = bool2;
            this.B = i10;
            this.C = i11;
            this.D = str11;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f33155a.A0(this.f33156b, this.f33157c, this.f33158d, this.f33159e, this.f33160f, this.f33161i, this.f33162p, this.f33163q, this.f33164r, this.f33165s, this.f33166t, this.u, this.f33167v, this.f33168w, this.f33169x, this.f33170y, this.f33171z, this.A, this.B, this.C, this.D, false);
        }
    }

    /* compiled from: SearchDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class f<T> implements yq.k {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ String f33172a;

        public f(String str) {
            this.f33172a = str;
        }

        @Override // yq.k
        public final boolean test(Object obj) {
            return Intrinsics.a(((Pair) obj).f21784a, this.f33172a);
        }
    }

    /* compiled from: SearchDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class g<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final g<T, R> f33173a = new g<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            return ((Pair) obj).f21785b;
        }
    }

    public l(@NotNull y0 productRemote, @NotNull c0 remote, @NotNull g0 productLocal, @NotNull x8.j storeLocal, @NotNull y8.b storeSelectionLocal, @NotNull w7.x<PRODUCT, ProductSearchResult> searchProductsMapper, @NotNull w7.x<STORE, SearchStoreResult> searchStoresMapper, @NotNull w7.x<RECOMMENDED_STORE, SPAResponseT<List<SearchRecommendedStore>>> recommendedStoresMapper, @NotNull w7.x<STORELIST, SPAResponseT<StoreList>> storeListMapper, @NotNull w7.x<STORELIST, SPAResponseT<StoreStockDetailList>> storeStockDetailListMapper, @NotNull a8.f devicesDataManager, @NotNull w7.x<PRODUCT, SPAResponseT<StoreProductsRankingResult>> storeProductRankingMapper) {
        Intrinsics.checkNotNullParameter(productRemote, "productRemote");
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(productLocal, "productLocal");
        Intrinsics.checkNotNullParameter(storeLocal, "storeLocal");
        Intrinsics.checkNotNullParameter(storeSelectionLocal, "storeSelectionLocal");
        Intrinsics.checkNotNullParameter(searchProductsMapper, "searchProductsMapper");
        Intrinsics.checkNotNullParameter(searchStoresMapper, "searchStoresMapper");
        Intrinsics.checkNotNullParameter(recommendedStoresMapper, "recommendedStoresMapper");
        Intrinsics.checkNotNullParameter(storeListMapper, "storeListMapper");
        Intrinsics.checkNotNullParameter(storeStockDetailListMapper, "storeStockDetailListMapper");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(storeProductRankingMapper, "storeProductRankingMapper");
        this.f33124a = productRemote;
        this.f33125b = remote;
        this.f33126c = productLocal;
        this.f33127d = storeLocal;
        this.f33128e = storeSelectionLocal;
        this.f33129f = searchProductsMapper;
        this.f33130g = searchStoresMapper;
        this.h = recommendedStoresMapper;
        this.f33131i = storeListMapper;
        this.f33132j = storeStockDetailListMapper;
        this.f33133k = devicesDataManager;
        this.f33134l = storeProductRankingMapper;
        this.f33135m = androidx.activity.b.l("create(...)");
        this.f33136n = androidx.activity.b.l("create(...)");
        this.f33137o = androidx.activity.b.l("create(...)");
        this.f33138p = androidx.activity.b.l("create(...)");
        this.f33139q = androidx.activity.b.l("create(...)");
        this.f33140r = androidx.activity.b.l("create(...)");
        this.f33141s = androidx.activity.b.l("create(...)");
        this.f33142t = androidx.activity.b.l("create(...)");
        this.u = androidx.activity.b.l("create(...)");
        this.f33143v = androidx.activity.b.l("create(...)");
        tr.a<PRODUCT> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f33144w = D;
        tr.a<Pair<String, PRODUCT>> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.f33145x = D2;
        this.f33146y = new w7.y<>(0);
    }

    @Override // v8.a
    @NotNull
    public final wq.b A0(String str, String str2, String str3, a.b bVar, String str4, String str5, String str6, String str7, a.e eVar, a.d dVar, a.f fVar, String str8, String str9, boolean z10, Integer num, String str10, Boolean bool, Boolean bool2, int i10, int i11, String str11, boolean z11) {
        String str12;
        String str13 = null;
        if (bVar != null) {
            str12 = bVar.getValue();
        } else {
            str12 = null;
        }
        if (fVar != null) {
            str13 = Integer.valueOf(fVar.getValue()).toString();
        }
        String str14 = str13;
        c0 c0Var = this.f33125b;
        c0.a aVar = c0Var.f33109a;
        w7.b bVar2 = c0Var.f33110b;
        dr.j jVar = new dr.j(new ir.d(new ir.f(w7.s.f(aVar.c(bVar2.B0(), bVar2.getLocale(), str11, str7, str6, str12, str4, str5, str14, str8, num, i10, i11, true), c0Var.f33111c), new c(this, str)), new d(this)));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        return w7.s.a(jVar, this.f33133k, z11, new e(this, str, str2, str3, bVar, str4, str5, str6, str7, eVar, dVar, fVar, str8, str9, z10, num, str10, bool, bool2, i10, i11, str11));
    }

    @Override // v8.a
    @NotNull
    public final f0 B0(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        v vVar = new v(key);
        tr.b<Pair<String, PRODUCT>> bVar = this.f33135m;
        bVar.getClass();
        f0 f0Var = new f0(new hr.s(bVar, vVar), w.f33190a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // v8.a
    @NotNull
    public final wq.j<STORELIST> C0() {
        tr.b<STORELIST> bVar = this.f33142t;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // v8.a
    @NotNull
    public final wq.b D0(@NotNull String l2Id, String str) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        return ag.x.d(new ir.f(this.f33125b.a(l2Id, null, null, null, null, null, null, null, str, null, null, null, 0), new o(this)), "ignoreElement(...)");
    }

    @Override // v8.a
    @NotNull
    public final tr.a E0() {
        return this.f33128e.f36725b;
    }

    @Override // v8.a
    @NotNull
    public final wq.j<PRODUCT> F0(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        tr.a<Pair<String, PRODUCT>> aVar = this.f33145x;
        aVar.getClass();
        f0 f0Var = new f0(new hr.s(new hr.a0(aVar), new f(key)), g.f33173a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // v8.a
    @NotNull
    public final hr.a0 G0() {
        tr.a<PRODUCT> aVar = this.f33144w;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // v8.a
    @NotNull
    public final f0 H0(String str) {
        tr.b<Pair<String, RECOMMENDED_STORE>> bVar = this.f33138p;
        bVar.getClass();
        f0 f0Var = new f0(new hr.s(new hr.a0(bVar), new x(str)), y.f33192a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // v8.a
    @NotNull
    public final wq.b I0(int i10, @NotNull String key, String str, boolean z10) {
        boolean z11;
        String str2;
        Intrinsics.checkNotNullParameter(key, "key");
        c0 c0Var = this.f33125b;
        c0.a aVar = c0Var.f33109a;
        w7.b bVar = c0Var.f33110b;
        String B0 = bVar.B0();
        String locale = bVar.getLocale();
        if (str != null && str.length() != 0) {
            z11 = false;
        } else {
            z11 = true;
        }
        if (z11) {
            str2 = null;
        } else {
            str2 = str;
        }
        return w7.s.a(ag.x.d(new ir.f(w7.s.f(aVar.d(B0, locale, i10, str2, true), c0Var.f33111c), new m(this, key)), "ignoreElement(...)"), this.f33133k, z10, new n(this, key, i10, str));
    }

    @Override // v8.a
    @NotNull
    public final y8.a P() {
        return this.f33128e.b();
    }

    @Override // v8.a
    @NotNull
    public final wq.j<STORELIST> a() {
        tr.b<STORELIST> bVar = this.u;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // v8.a
    @NotNull
    public final wq.b o0(String str, String str2, @NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return ag.x.d(new ir.f(this.f33124a.g(null, null, str, str2, Boolean.TRUE, null, null, null, null, null, null, null, null, null, null, null, null), new a(this, key)), "ignoreElement(...)");
    }

    @Override // v8.a
    @NotNull
    public final wq.j<STORELIST> p0() {
        tr.b<STORELIST> bVar = this.f33140r;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // v8.a
    @NotNull
    public final wq.b q0(@NotNull String l2Id, String str, String str2, a.b bVar, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, Integer num, int i10) {
        String str9;
        Boolean bool2;
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        c0 c0Var = this.f33125b;
        if (bVar != null) {
            str9 = bVar.getValue();
        } else {
            str9 = null;
        }
        Boolean bool3 = Boolean.TRUE;
        if (Intrinsics.a(bool, bool3)) {
            bool2 = bool3;
        } else {
            bool2 = null;
        }
        dr.j jVar = new dr.j(new ir.d(new ir.f(c0Var.a(l2Id, str, str2, str9, str3, str4, str5, str6, str7, str8, bool2, num, i10), new p(this)), new q(this)));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        return jVar;
    }

    @Override // v8.a
    @NotNull
    public final wq.j<PRODUCT> r0(@NotNull String storeId, @NotNull String gender) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(gender, "gender");
        return this.f33146y.a(storeId + gender);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00ae, code lost:
    
        if (r2.equals("comingSoon") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00fc, code lost:
    
        r2 = r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00b7, code lost:
    
        if (r2.equals("appmemberLimited") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00cc, code lost:
    
        if (r2.equals("discount") == false) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00f9, code lost:
    
        if (r2.equals("limitedOffer") == false) goto L80;
     */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0111  */
    @Override // v8.a
    @NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final wq.b s0(@NotNull String key, Integer num, Integer num2, String str, String str2, Boolean bool, Integer num3, String str3, Integer num4, Set<String> set, Set<String> set2, Set<String> set3, Set<String> set4, Set<String> set5, String str4, Integer num5, Integer num6, Integer num7, Integer num8, String str5, String str6, boolean z10, String str7, String str8, boolean z11, @NotNull String imageRatio) {
        Set<String> set6;
        Set<String> b9;
        String str9;
        String str10 = str4;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f33126c.g().l().m();
        String str11 = (num4 == null || num4.intValue() == 0) ? null : str3 == null || str3.length() == 0 ? null : str3;
        int intValue = ((num4 != null && num4.intValue() == 1 && str11 == null) || num4 == null) ? 0 : num4.intValue();
        ArrayList arrayList = new ArrayList();
        if (num5 != null) {
            arrayList.add(num5);
        }
        if (num6 != null) {
            arrayList.add(num6);
        }
        if (num7 != null) {
            arrayList.add(num7);
        }
        if (num8 != null) {
            arrayList.add(num8);
        }
        String z12 = zr.z.z(arrayList, ",", null, null, null, 62);
        y0 y0Var = this.f33124a;
        Integer valueOf = Integer.valueOf(intValue);
        if (num7 == null) {
            if (set5 == null || set5.isEmpty()) {
                if (str10 == null) {
                    b9 = null;
                } else {
                    switch (str4.hashCode()) {
                        case -1004452638:
                            str9 = "limitedOffer";
                            break;
                        case -124833196:
                            if (str10.equals("onlineEarlyAccess")) {
                                str10 = "preSales";
                                break;
                            }
                            break;
                        case -28833446:
                            if (str10.equals("newArrivals")) {
                                str10 = "salesStart,newSKU";
                                break;
                            }
                            break;
                        case 30119307:
                            if (str10.equals("onlineExclusive")) {
                                str10 = "onlineOnly";
                                break;
                            }
                            break;
                        case 273184065:
                            str9 = "discount";
                            break;
                        case 1213097337:
                            if (str10.equals("storeLimited")) {
                                str10 = "limitedStore";
                                break;
                            }
                            break;
                        case 1218897183:
                            str9 = "appmemberLimited";
                            break;
                        case 1894333340:
                            str9 = "comingSoon";
                            break;
                    }
                    b9 = n0.b(str10);
                }
                set6 = b9;
                return ag.x.d(new ir.f(y0Var.g(num, num2, str, str2, bool, num3, str11, valueOf, set, set3, set6, !(z12.length() == 0) ? null : z12, num7, str5, str6, str7, str8), new b(this, set, key)), "ignoreElement(...)");
            }
        }
        set6 = set5;
        return ag.x.d(new ir.f(y0Var.g(num, num2, str, str2, bool, num3, str11, valueOf, set, set3, set6, !(z12.length() == 0) ? null : z12, num7, str5, str6, str7, str8), new b(this, set, key)), "ignoreElement(...)");
    }

    @Override // v8.a
    @NotNull
    public final f0 t0(String str) {
        tr.b<Pair<String, STORE>> bVar = this.f33136n;
        bVar.getClass();
        f0 f0Var = new f0(new hr.s(new hr.a0(bVar), new z(str)), a0.f33051a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // v8.a
    @NotNull
    public final hr.a0 u0() {
        tr.b<Throwable> bVar = this.f33139q;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // v8.a
    @NotNull
    public final hr.a0 v0() {
        tr.b<Throwable> bVar = this.f33137o;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // v8.a
    public final void w0(@NotNull y8.a storeSelection) {
        Intrinsics.checkNotNullParameter(storeSelection, "storeSelection");
        this.f33128e.c(storeSelection);
    }

    @Override // v8.a
    public final void x0() {
        this.f33128e.a();
    }

    @Override // v8.a
    @NotNull
    public final wq.b y0(Boolean bool, Boolean bool2, a.b bVar, String str, String str2, String str3, String str4, int i10) {
        String str5;
        if (bVar != null) {
            str5 = bVar.getValue();
        } else {
            str5 = null;
        }
        String str6 = str5;
        c0 c0Var = this.f33125b;
        c0.a aVar = c0Var.f33109a;
        w7.b bVar2 = c0Var.f33110b;
        dr.j jVar = new dr.j(new ir.d(new ir.f(w7.s.f(aVar.a(bVar2.B0(), bVar2.getLocale(), bool, bool2, str6, str, str2, str3, str4, i10, 20, true), c0Var.f33111c), new r(this)), new s(this)));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        return jVar;
    }

    @Override // v8.a
    @NotNull
    public final wq.b z0(@NotNull String storeId, @NotNull String gender) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(gender, "gender");
        String str = storeId + gender;
        c0 c0Var = this.f33125b;
        c0Var.getClass();
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(gender, "gender");
        c0.a aVar = c0Var.f33109a;
        w7.b bVar = c0Var.f33110b;
        dr.j jVar = new dr.j(new ir.d(new ir.f(w7.s.f(aVar.e(bVar.B0(), bVar.getLocale(), storeId, gender, 20, true), c0Var.f33111c), new t(this, str)), new u(this, str)));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        return jVar;
    }
}
