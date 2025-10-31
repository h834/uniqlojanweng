package v8;

import com.fastretailing.data.product.entity.ProductBaseSku;
import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductColorCache;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import com.fastretailing.data.search.entity.RecommendedStoresResponseV1;
import com.fastretailing.data.search.entity.SearchProductItem;
import com.fastretailing.data.search.entity.SearchProductResult;
import com.fastretailing.data.search.entity.SearchProducts;
import com.fastretailing.data.search.entity.SearchStoreResult;
import com.fastretailing.data.search.entity.SearchStores;
import hr.f0;
import io.objectbox.relation.ToMany;
import io.objectbox.relation.ToOne;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r8.g0;
import v8.a;
import v8.b0;

/* compiled from: SearchDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class b<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> implements v8.a<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final b0 f33052a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final g0 f33053b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final x8.j f33054c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final y8.b f33055d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final w7.x<PRODUCT, SearchProducts> f33056e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final w7.x<STORE, SearchStoreResult> f33057f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final w7.x<RECOMMENDED_STORE, RecommendedStoresResponseV1> f33058g;

    @NotNull
    public final a8.f h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<String, PRODUCT>> f33059i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<String, STORE>> f33060j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final tr.b<Throwable> f33061k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<String, RECOMMENDED_STORE>> f33062l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final tr.b<Throwable> f33063m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final tr.a<PRODUCT> f33064n;

    /* compiled from: SearchDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> f33065a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f33066b;

        public a(b<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> bVar, String str) {
            this.f33065a = bVar;
            this.f33066b = str;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            ArrayList arrayList;
            List<SearchProductItem> items;
            ToMany<ProductSkuCache> toMany;
            SearchProducts it = (SearchProducts) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            SearchProductResult result = it.getResult();
            if (result != null && (items = result.getItems()) != null) {
                List<SearchProductItem> list = items;
                arrayList = new ArrayList(zr.q.i(list));
                for (SearchProductItem searchProductItem : list) {
                    Intrinsics.checkNotNullParameter(searchProductItem, "<this>");
                    ProductCache product = new ProductCache(0L, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, null, null, null, null, null, false, 0L, null, null, null, null, null, null, null, null, null, null, false, false, null, null, null, null, null, null, null, null, null, null, null, null, -1, 32767, null);
                    product.r0(searchProductItem.getPrices());
                    product.c0(searchProductItem.getFlags());
                    product.w0(searchProductItem.getRating());
                    product.s0(searchProductItem.getProductId());
                    product.q0(searchProductItem.getPriceGroupSequence());
                    product.g0(searchProductItem.getL1Id());
                    product.n0(searchProductItem.getName());
                    product.d0(searchProductItem.getGenderName());
                    product.J0(searchProductItem.getTopCategories());
                    product.y0(searchProductItem.getRepColorDisplayCode());
                    product.z0(searchProductItem.getRepSku());
                    product.j0(searchProductItem.getListImages());
                    List<ProductColor> colors = searchProductItem.getColors();
                    if (colors != null) {
                        for (ProductColor productColor : colors) {
                            ToMany<ProductColorCache> toMany2 = product.colors;
                            if (toMany2 != null) {
                                toMany2.add(com.fastretailing.data.product.entity.local.g.f(productColor, product, false));
                            }
                        }
                    }
                    ProductBaseSku repSku = searchProductItem.getRepSku();
                    if (repSku != null && (toMany = product.skus) != null) {
                        Intrinsics.checkNotNullParameter(repSku, "<this>");
                        Intrinsics.checkNotNullParameter(product, "product");
                        ProductSkuCache productSkuCache = new ProductSkuCache(0L, repSku.getL2Id(), repSku.getAlterationGroupId(), repSku.getSkuCode(), null, null, null, repSku.getColor(), repSku.getSize(), repSku.getPld(), null, repSku.getSalesAvailable(), repSku.getDisplayAvailable(), repSku.isFavorite(), null, null, null, null, false, null, null, null, null, null, null, 33539185, null);
                        ToOne<ProductCache> toOne = productSkuCache.product;
                        if (toOne != null) {
                            toOne.c(product);
                        }
                        toMany.add(productSkuCache);
                    }
                    product.A0(searchProductItem.getSalesAvailable());
                    product.b0(searchProductItem.getDisplayAvailable());
                    product.H0(searchProductItem.getSizes());
                    product.p0(searchProductItem.getPlds());
                    arrayList.add(product);
                }
            } else {
                arrayList = null;
            }
            b<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> bVar = this.f33065a;
            if (arrayList != null) {
                bVar.f33053b.e(arrayList);
            }
            PRODUCT a10 = bVar.f33056e.a(it);
            bVar.f33059i.c(new Pair<>(this.f33066b, a10));
            bVar.f33064n.c(a10);
        }
    }

    /* compiled from: SearchDataManagerV1Impl.kt */
    /* renamed from: v8.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0476b extends ms.j implements Function0<wq.b> {
        public final /* synthetic */ Integer A;
        public final /* synthetic */ Integer B;
        public final /* synthetic */ String C;
        public final /* synthetic */ String D;
        public final /* synthetic */ boolean E;
        public final /* synthetic */ String F;
        public final /* synthetic */ String G;
        public final /* synthetic */ boolean H;
        public final /* synthetic */ String I;

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> f33067a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f33068b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ Integer f33069c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ Integer f33070d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ String f33071e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f33072f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ Boolean f33073i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ Integer f33074p;

        /* renamed from: q, reason: collision with root package name */
        public final /* synthetic */ String f33075q;

        /* renamed from: r, reason: collision with root package name */
        public final /* synthetic */ Integer f33076r;

        /* renamed from: s, reason: collision with root package name */
        public final /* synthetic */ Set<String> f33077s;

        /* renamed from: t, reason: collision with root package name */
        public final /* synthetic */ Set<String> f33078t;
        public final /* synthetic */ Set<String> u;

        /* renamed from: v, reason: collision with root package name */
        public final /* synthetic */ Set<String> f33079v;

        /* renamed from: w, reason: collision with root package name */
        public final /* synthetic */ Set<String> f33080w;

        /* renamed from: x, reason: collision with root package name */
        public final /* synthetic */ String f33081x;

        /* renamed from: y, reason: collision with root package name */
        public final /* synthetic */ Integer f33082y;

        /* renamed from: z, reason: collision with root package name */
        public final /* synthetic */ Integer f33083z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0476b(b<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> bVar, String str, Integer num, Integer num2, String str2, String str3, Boolean bool, Integer num3, String str4, Integer num4, Set<String> set, Set<String> set2, Set<String> set3, Set<String> set4, Set<String> set5, String str5, Integer num5, Integer num6, Integer num7, Integer num8, String str6, String str7, boolean z10, String str8, String str9, boolean z11, String str10) {
            super(0);
            this.f33067a = bVar;
            this.f33068b = str;
            this.f33069c = num;
            this.f33070d = num2;
            this.f33071e = str2;
            this.f33072f = str3;
            this.f33073i = bool;
            this.f33074p = num3;
            this.f33075q = str4;
            this.f33076r = num4;
            this.f33077s = set;
            this.f33078t = set2;
            this.u = set3;
            this.f33079v = set4;
            this.f33080w = set5;
            this.f33081x = str5;
            this.f33082y = num5;
            this.f33083z = num6;
            this.A = num7;
            this.B = num8;
            this.C = str6;
            this.D = str7;
            this.E = z10;
            this.F = str8;
            this.G = str9;
            this.H = z11;
            this.I = str10;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f33067a.s0(this.f33068b, this.f33069c, this.f33070d, this.f33071e, this.f33072f, this.f33073i, this.f33074p, this.f33075q, this.f33076r, this.f33077s, this.f33078t, this.u, this.f33079v, this.f33080w, this.f33081x, this.f33082y, this.f33083z, this.A, this.B, this.C, this.D, this.E, this.F, this.G, this.H, this.I);
        }
    }

    /* compiled from: SearchDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class c<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> f33084a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f33085b;

        public c(b<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> bVar, String str) {
            this.f33084a = bVar;
            this.f33085b = str;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            SearchStores it = (SearchStores) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            SearchStoreResult result = it.getResult();
            if (result != null) {
                b<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> bVar = this.f33084a;
                bVar.f33060j.c(new Pair<>(this.f33085b, bVar.f33057f.a(result)));
            }
        }
    }

    /* compiled from: SearchDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class d extends ms.j implements Function0<wq.b> {
        public final /* synthetic */ Boolean A;
        public final /* synthetic */ int B;
        public final /* synthetic */ int C;
        public final /* synthetic */ String D;
        public final /* synthetic */ boolean E;

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> f33086a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f33087b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ String f33088c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ String f33089d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ a.b f33090e;

        /* renamed from: f, reason: collision with root package name */
        public final /* synthetic */ String f33091f;

        /* renamed from: i, reason: collision with root package name */
        public final /* synthetic */ String f33092i;

        /* renamed from: p, reason: collision with root package name */
        public final /* synthetic */ String f33093p;

        /* renamed from: q, reason: collision with root package name */
        public final /* synthetic */ String f33094q;

        /* renamed from: r, reason: collision with root package name */
        public final /* synthetic */ a.e f33095r;

        /* renamed from: s, reason: collision with root package name */
        public final /* synthetic */ a.d f33096s;

        /* renamed from: t, reason: collision with root package name */
        public final /* synthetic */ a.f f33097t;
        public final /* synthetic */ String u;

        /* renamed from: v, reason: collision with root package name */
        public final /* synthetic */ String f33098v;

        /* renamed from: w, reason: collision with root package name */
        public final /* synthetic */ boolean f33099w;

        /* renamed from: x, reason: collision with root package name */
        public final /* synthetic */ Integer f33100x;

        /* renamed from: y, reason: collision with root package name */
        public final /* synthetic */ String f33101y;

        /* renamed from: z, reason: collision with root package name */
        public final /* synthetic */ Boolean f33102z;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(b<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> bVar, String str, String str2, String str3, a.b bVar2, String str4, String str5, String str6, String str7, a.e eVar, a.d dVar, a.f fVar, String str8, String str9, boolean z10, Integer num, String str10, Boolean bool, Boolean bool2, int i10, int i11, String str11, boolean z11) {
            super(0);
            this.f33086a = bVar;
            this.f33087b = str;
            this.f33088c = str2;
            this.f33089d = str3;
            this.f33090e = bVar2;
            this.f33091f = str4;
            this.f33092i = str5;
            this.f33093p = str6;
            this.f33094q = str7;
            this.f33095r = eVar;
            this.f33096s = dVar;
            this.f33097t = fVar;
            this.u = str8;
            this.f33098v = str9;
            this.f33099w = z10;
            this.f33100x = num;
            this.f33101y = str10;
            this.f33102z = bool;
            this.A = bool2;
            this.B = i10;
            this.C = i11;
            this.D = str11;
            this.E = z11;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f33086a.A0(this.f33087b, this.f33088c, this.f33089d, this.f33090e, this.f33091f, this.f33092i, this.f33093p, this.f33094q, this.f33095r, this.f33096s, this.f33097t, this.u, this.f33098v, this.f33099w, this.f33100x, this.f33101y, this.f33102z, this.A, this.B, this.C, this.D, this.E);
        }
    }

    /* compiled from: SearchDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class e<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ b<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> f33103a;

        public e(b<PRODUCT, STORE, RECOMMENDED_STORE, STORELIST> bVar) {
            this.f33103a = bVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            this.f33103a.f33061k.c(it);
        }
    }

    public b(@NotNull b0 remote, @NotNull g0 productLocal, @NotNull x8.j storeLocal, @NotNull y8.b storeSelectionLocal, @NotNull w7.x<PRODUCT, SearchProducts> searchProductsMapper, @NotNull w7.x<STORE, SearchStoreResult> searchStoresMapper, @NotNull w7.x<RECOMMENDED_STORE, RecommendedStoresResponseV1> recommendedStoresMapper, @NotNull a8.f devicesDataManager) {
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(productLocal, "productLocal");
        Intrinsics.checkNotNullParameter(storeLocal, "storeLocal");
        Intrinsics.checkNotNullParameter(storeSelectionLocal, "storeSelectionLocal");
        Intrinsics.checkNotNullParameter(searchProductsMapper, "searchProductsMapper");
        Intrinsics.checkNotNullParameter(searchStoresMapper, "searchStoresMapper");
        Intrinsics.checkNotNullParameter(recommendedStoresMapper, "recommendedStoresMapper");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f33052a = remote;
        this.f33053b = productLocal;
        this.f33054c = storeLocal;
        this.f33055d = storeSelectionLocal;
        this.f33056e = searchProductsMapper;
        this.f33057f = searchStoresMapper;
        this.f33058g = recommendedStoresMapper;
        this.h = devicesDataManager;
        this.f33059i = androidx.activity.b.l("create(...)");
        this.f33060j = androidx.activity.b.l("create(...)");
        this.f33061k = androidx.activity.b.l("create(...)");
        this.f33062l = androidx.activity.b.l("create(...)");
        this.f33063m = androidx.activity.b.l("create(...)");
        tr.a<PRODUCT> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f33064n = D;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v8.a
    @NotNull
    public final wq.b A0(String str, String str2, String str3, a.b bVar, String str4, String str5, String str6, String str7, a.e eVar, a.d dVar, a.f fVar, String str8, String str9, boolean z10, Integer num, String str10, Boolean bool, Boolean bool2, int i10, int i11, String str11, boolean z11) {
        ArrayList arrayList;
        String str12;
        String str13 = (eVar == null || dVar == null) ? null : dVar.getValue() + eVar.getValue();
        String name = fVar != null ? fVar.name() : null;
        w7.s.h(Boolean.valueOf(z10));
        List L = str8 != null ? kotlin.text.r.L(str8, new String[]{","}) : null;
        if (L != null) {
            List<String> list = L;
            ArrayList arrayList2 = new ArrayList(zr.q.i(list));
            for (String value : list) {
                a.c.Companion.getClass();
                Intrinsics.checkNotNullParameter(value, "value");
                if (Intrinsics.a(value, a.c.BABY.getValue())) {
                    str12 = "BABY";
                } else if (Intrinsics.a(value, a.c.KIDS.getValue())) {
                    str12 = "KIDS";
                } else if (Intrinsics.a(value, a.c.MATERNITY.getValue())) {
                    str12 = "MATERNITY";
                } else if (Intrinsics.a(value, a.c.WOMEN.getValue())) {
                    str12 = "WOMEN";
                } else {
                    str12 = Intrinsics.a(value, a.c.MEN.getValue()) ? "MEN" : null;
                }
                arrayList2.add(str12);
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        String z12 = arrayList != null ? zr.z.z(arrayList, ",", null, null, null, 62) : null;
        Boolean bool3 = num == 0 ? (Boolean) num : Boolean.TRUE;
        Integer h = w7.s.h(bool);
        Integer h10 = w7.s.h(bool2);
        String value2 = bVar != null ? bVar.getValue() : null;
        b0 b0Var = this.f33052a;
        b0.a aVar = b0Var.f33104a;
        w7.b bVar2 = b0Var.f33105b;
        dr.q g4 = w7.s.a(ag.x.d(new ir.f(w7.s.d(aVar.c(bVar2.a(), bVar2.B0(), bVar2.getLocale(), str2, str3, str4, str5, str6, str7, i10, i11, str13, name, str9, z12, bool3, str10, h, h10, value2, null), b0Var.f33106c), new c(this, str)), "ignoreElement(...)"), this.h, z11, new d(this, str, str2, str3, bVar, str4, str5, str6, str7, eVar, dVar, fVar, str8, str9, z10, num, str10, bool, bool2, i10, i11, str11, z11)).g(new e(this));
        Intrinsics.checkNotNullExpressionValue(g4, "doOnError(...)");
        return g4;
    }

    @Override // v8.a
    @NotNull
    public final f0 B0(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        f fVar = new f(key);
        tr.b<Pair<String, PRODUCT>> bVar = this.f33059i;
        bVar.getClass();
        f0 f0Var = new f0(new hr.s(bVar, fVar), g.f33119a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // v8.a
    @NotNull
    public final wq.j<STORELIST> C0() {
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // v8.a
    @NotNull
    public final wq.b D0(@NotNull String l2Id, String str) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // v8.a
    @NotNull
    public final tr.a E0() {
        return this.f33055d.f36725b;
    }

    @Override // v8.a
    @NotNull
    public final wq.j<PRODUCT> F0(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // v8.a
    @NotNull
    public final hr.a0 G0() {
        tr.a<PRODUCT> aVar = this.f33064n;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // v8.a
    @NotNull
    public final f0 H0(String str) {
        tr.b<Pair<String, RECOMMENDED_STORE>> bVar = this.f33062l;
        bVar.getClass();
        f0 f0Var = new f0(new hr.s(new hr.a0(bVar), new h(str)), i.f33121a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // v8.a
    @NotNull
    public final wq.b I0(int i10, @NotNull String key, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(key, "key");
        b0 b0Var = this.f33052a;
        w7.b bVar = b0Var.f33105b;
        dr.q g4 = w7.s.a(ag.x.d(new ir.f(w7.s.d(b0Var.f33104a.a(bVar.a(), bVar.B0(), i10), b0Var.f33106c), new v8.c(this, key)), "ignoreElement(...)"), this.h, z10, new v8.d(this, key, i10, str, z10)).g(new v8.e(this));
        Intrinsics.checkNotNullExpressionValue(g4, "doOnError(...)");
        return g4;
    }

    @Override // v8.a
    @NotNull
    public final y8.a P() {
        return this.f33055d.b();
    }

    @Override // v8.a
    @NotNull
    public final wq.j<STORELIST> a() {
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // v8.a
    @NotNull
    public final wq.b o0(String str, String str2, @NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // v8.a
    @NotNull
    public final wq.j<STORELIST> p0() {
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // v8.a
    @NotNull
    public final wq.b q0(@NotNull String l2Id, String str, String str2, a.b bVar, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, Integer num, int i10) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // v8.a
    @NotNull
    public final wq.j<PRODUCT> r0(@NotNull String storeId, @NotNull String gender) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(gender, "gender");
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // v8.a
    @NotNull
    public final wq.b s0(@NotNull String key, Integer num, Integer num2, String str, String str2, Boolean bool, Integer num3, String str3, Integer num4, Set<String> set, Set<String> set2, Set<String> set3, Set<String> set4, Set<String> set5, String str4, Integer num5, Integer num6, Integer num7, Integer num8, String str5, String str6, boolean z10, String str7, String str8, boolean z11, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f33053b.g().m();
        b0 b0Var = this.f33052a;
        b0Var.getClass();
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        b0.a aVar = b0Var.f33104a;
        w7.b bVar = b0Var.f33105b;
        return w7.s.a(ag.x.d(new ir.f(w7.s.d(aVar.b(bVar.a(), bVar.B0(), bVar.getLocale(), num, num2, str, num3, set != null ? w7.s.g(set) : null, set3 != null ? w7.s.g(set3) : null, set4 != null ? w7.s.g(set4) : null, set5 != null ? w7.s.g(set5) : null, str4, num5, num6, num7, num8, str5, str6, z10, str7, str8, set2 != null ? w7.s.g(set2) : null, imageRatio), b0Var.f33106c), new a(this, key)), "ignoreElement(...)"), this.h, z11, new C0476b(this, key, num, num2, str, str2, bool, num3, str3, num4, set, set2, set3, set4, set5, str4, num5, num6, num7, num8, str5, str6, z10, str7, str8, z11, imageRatio));
    }

    @Override // v8.a
    @NotNull
    public final f0 t0(String str) {
        tr.b<Pair<String, STORE>> bVar = this.f33060j;
        bVar.getClass();
        f0 f0Var = new f0(new hr.s(new hr.a0(bVar), new j(str)), k.f33123a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // v8.a
    @NotNull
    public final hr.a0 u0() {
        tr.b<Throwable> bVar = this.f33063m;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // v8.a
    @NotNull
    public final hr.a0 v0() {
        tr.b<Throwable> bVar = this.f33061k;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // v8.a
    public final void w0(@NotNull y8.a storeSelection) {
        Intrinsics.checkNotNullParameter(storeSelection, "storeSelection");
        this.f33055d.c(storeSelection);
    }

    @Override // v8.a
    public final void x0() {
        this.f33055d.a();
    }

    @Override // v8.a
    @NotNull
    public final wq.b y0(Boolean bool, Boolean bool2, a.b bVar, String str, String str2, String str3, String str4, int i10) {
        throw new UnsupportedOperationException("The operation is not supported.");
    }

    @Override // v8.a
    @NotNull
    public final wq.b z0(@NotNull String storeId, @NotNull String gender) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(gender, "gender");
        throw new UnsupportedOperationException("The operation is not supported.");
    }
}
