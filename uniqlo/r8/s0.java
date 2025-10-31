package r8;

import com.fastretailing.data.inventory.entity.EcInventory;
import com.fastretailing.data.inventory.entity.InventoryStockStatus;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductColorCache;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import io.objectbox.query.QueryBuilder;
import io.objectbox.relation.ToMany;
import ir.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductLocalV2.kt */
/* loaded from: classes.dex */
public final class s0 implements g0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.objectbox.a<ProductCache> f29391a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.objectbox.a<ProductSkuCache> f29392b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final io.objectbox.a<ProductColorCache> f29393c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final tr.b<List<ProductCache>> f29394d;

    /* compiled from: ProductLocalV2.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List<c8.d0> f29395a;

        public a(List<c8.d0> list) {
            this.f29395a = list;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            te.c.a().b("addToFavorites(): changeFavoriteStates() is failed. ids " + this.f29395a);
            te.c.a().c(it);
        }
    }

    /* compiled from: ProductLocalV2.kt */
    /* loaded from: classes.dex */
    public static final class b<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ List<c8.d0> f29396a;

        public b(List<c8.d0> list) {
            this.f29396a = list;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            te.c.a().b("removeFromFavorites(): changeFavoriteStates() is failed. ids " + this.f29396a);
            te.c.a().c(it);
        }
    }

    public s0(@NotNull io.objectbox.a<ProductCache> productBox, @NotNull io.objectbox.a<ProductSkuCache> productSkuBox, @NotNull io.objectbox.a<ProductColorCache> colorBox) {
        Intrinsics.checkNotNullParameter(productBox, "productBox");
        Intrinsics.checkNotNullParameter(productSkuBox, "productSkuBox");
        Intrinsics.checkNotNullParameter(colorBox, "colorBox");
        this.f29391a = productBox;
        this.f29392b = productSkuBox;
        this.f29393c = colorBox;
        this.f29394d = androidx.activity.b.l("create(...)");
    }

    public static final void p(s0 s0Var, ProductCache productCache) {
        boolean z10;
        s0Var.getClass();
        if (System.currentTimeMillis() - productCache.F() < 3600000) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            productCache.r0(null);
            ToMany<ProductSkuCache> toMany = productCache.skus;
            if (toMany != null) {
                for (ProductSkuCache productSkuCache : toMany) {
                    productSkuCache.I();
                    productSkuCache.G(null);
                    productSkuCache.B(null);
                }
            }
            productCache.c0(zr.b0.f39229a);
        }
    }

    public static void r(ProductCache productCache, ProductCache productCache2) {
        ToMany<ProductColorCache> toMany = productCache.colors;
        if (toMany != null) {
            for (ProductColorCache productColorCache : toMany) {
                ToMany<ProductColorCache> toMany2 = productCache2.colors;
                ProductColorCache productColorCache2 = null;
                if (toMany2 != null) {
                    Iterator<ProductColorCache> it = toMany2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ProductColorCache next = it.next();
                        if (Intrinsics.a(productColorCache.a(), next.a())) {
                            productColorCache2 = next;
                            break;
                        }
                    }
                    productColorCache2 = productColorCache2;
                }
                if (productColorCache2 != null) {
                    productColorCache.n(productColorCache2.e());
                    Integer g4 = productColorCache2.g();
                    if (g4 != null) {
                        productColorCache.o(Integer.valueOf(g4.intValue()));
                    }
                    if (Intrinsics.a(productColorCache2.j(), Boolean.FALSE)) {
                        productColorCache.m(productColorCache2.i());
                        productColorCache.p(productColorCache2.j());
                        productColorCache.q(productColorCache2.h());
                    }
                }
            }
        }
    }

    @Override // r8.g0
    public final void a() {
        this.f29391a.f17323a.s0(new n1.g(this, 13));
    }

    @Override // r8.g0
    @NotNull
    public final dr.h b(@NotNull final List productsToRemove, @NotNull final ArrayList productsToAdd) {
        Intrinsics.checkNotNullParameter(productsToRemove, "productsToRemove");
        Intrinsics.checkNotNullParameter(productsToAdd, "productsToAdd");
        dr.h hVar = new dr.h(new yq.a() { // from class: r8.q0
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v0, types: [zr.b0] */
            /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Iterable] */
            /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
            @Override // yq.a
            public final void run() {
                ?? r52;
                List productsToRemove2 = productsToRemove;
                Intrinsics.checkNotNullParameter(productsToRemove2, "$productsToRemove");
                s0 this$0 = this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                List<ProductCache> productsToAdd2 = productsToAdd;
                Intrinsics.checkNotNullParameter(productsToAdd2, "$productsToAdd");
                ArrayList O = zr.z.O(zr.b0.f39229a);
                Iterator it = productsToRemove2.iterator();
                while (it.hasNext()) {
                    ToMany<ProductSkuCache> toMany = ((ProductCache) it.next()).skus;
                    if (toMany != null) {
                        r52 = new ArrayList();
                        for (ProductSkuCache productSkuCache : toMany) {
                            if (productSkuCache.u()) {
                                r52.add(productSkuCache);
                            }
                        }
                    } else {
                        r52 = zr.b0.f39229a;
                    }
                    zr.u.l(r52, O);
                }
                this$0.f29392b.l(O);
                this$0.e(productsToAdd2);
                if (productsToAdd2.isEmpty() && this$0.q(0, 1).isEmpty()) {
                    this$0.f29394d.c(zr.b0.f39229a);
                }
            }
        });
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // r8.g0
    @NotNull
    public final wq.b c(@NotNull List<c8.d0> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        dr.h hVar = new dr.h(new p0(ids, this, false));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        dr.q g4 = hVar.g(new b(ids));
        Intrinsics.checkNotNullExpressionValue(g4, "doOnError(...)");
        return g4;
    }

    @Override // r8.g0
    public final void d(@NotNull LinkedHashMap inventories) {
        InventoryStockStatus inventoryStockStatus;
        String str;
        Intrinsics.checkNotNullParameter(inventories, "inventories");
        String[] strArr = (String[]) inventories.keySet().toArray(new String[0]);
        io.objectbox.a<ProductSkuCache> aVar = this.f29392b;
        QueryBuilder<ProductSkuCache> i10 = aVar.i();
        Intrinsics.checkNotNullExpressionValue(i10, "query(...)");
        io.objectbox.f<ProductSkuCache> l2Id = com.fastretailing.data.product.entity.local.l.f8126d;
        Intrinsics.checkNotNullExpressionValue(l2Id, "l2Id");
        i10.h(l2Id, strArr, QueryBuilder.b.CASE_INSENSITIVE);
        Intrinsics.checkNotNullExpressionValue(i10, "`in`(property, values, stringOrder)");
        List<ProductSkuCache> M = i10.a().M();
        Intrinsics.checkNotNullExpressionValue(M, "find(...)");
        for (ProductSkuCache productSkuCache : M) {
            EcInventory ecInventory = (EcInventory) inventories.get(productSkuCache.i());
            Boolean bool = null;
            if (ecInventory != null) {
                inventoryStockStatus = ecInventory.getStockStatus();
            } else {
                inventoryStockStatus = null;
            }
            productSkuCache.G(inventoryStockStatus);
            if (ecInventory != null) {
                str = ecInventory.getArrivalDescription();
            } else {
                str = null;
            }
            productSkuCache.B(str);
            if (ecInventory != null) {
                bool = Boolean.valueOf(ecInventory.getBackInStock());
            }
            productSkuCache.C(bool);
        }
        aVar.h(M);
    }

    @Override // r8.g0
    public final synchronized void e(@NotNull List<ProductCache> updates) {
        Object obj;
        boolean z10;
        Intrinsics.checkNotNullParameter(updates, "updates");
        ArrayList c10 = c8.h.c(updates);
        QueryBuilder<ProductCache> i10 = this.f29391a.i();
        Intrinsics.checkNotNullExpressionValue(i10, "query(...)");
        io.objectbox.f<ProductCache> productId = com.fastretailing.data.product.entity.local.h.f8105f;
        Intrinsics.checkNotNullExpressionValue(productId, "productId");
        ArrayList arrayList = new ArrayList();
        Iterator it = c10.iterator();
        while (it.hasNext()) {
            String A = ((ProductCache) it.next()).A();
            if (A != null) {
                arrayList.add(A);
            }
        }
        i10.h(productId, (String[]) arrayList.toArray(new String[0]), QueryBuilder.b.CASE_INSENSITIVE);
        Intrinsics.checkNotNullExpressionValue(i10, "`in`(property, values, stringOrder)");
        io.objectbox.f<ProductCache> priceGroupSequence = com.fastretailing.data.product.entity.local.h.f8106i;
        Intrinsics.checkNotNullExpressionValue(priceGroupSequence, "priceGroupSequence");
        ArrayList arrayList2 = new ArrayList();
        Iterator it2 = c10.iterator();
        while (it2.hasNext()) {
            String y10 = ((ProductCache) it2.next()).y();
            if (y10 != null) {
                arrayList2.add(y10);
            }
        }
        i10.h(priceGroupSequence, (String[]) arrayList2.toArray(new String[0]), QueryBuilder.b.CASE_INSENSITIVE);
        Intrinsics.checkNotNullExpressionValue(i10, "`in`(property, values, stringOrder)");
        List<ProductCache> M = i10.a().M();
        Intrinsics.checkNotNullExpressionValue(M, "find(...)");
        Iterator it3 = c10.iterator();
        while (it3.hasNext()) {
            ProductCache productCache = (ProductCache) it3.next();
            this.f29391a.a(productCache);
            Iterator<T> it4 = M.iterator();
            while (true) {
                if (it4.hasNext()) {
                    obj = it4.next();
                    ProductCache productCache2 = (ProductCache) obj;
                    if (Intrinsics.a(productCache.A(), productCache2.A()) && Intrinsics.a(productCache2.y(), productCache.y())) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            ProductCache productCache3 = (ProductCache) obj;
            if (productCache3 != null) {
                productCache.b(productCache3);
                s(productCache, productCache3);
                r(productCache, productCache3);
            }
            productCache.x0(System.currentTimeMillis());
        }
        this.f29391a.h(c10);
    }

    @Override // r8.g0
    @NotNull
    public final hr.f0 f(@NotNull String productId, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        QueryBuilder<ProductCache> i10 = this.f29391a.i();
        io.objectbox.f<ProductCache> fVar = com.fastretailing.data.product.entity.local.h.f8105f;
        QueryBuilder.b bVar = QueryBuilder.b.CASE_INSENSITIVE;
        i10.e(fVar, productId, bVar);
        io.objectbox.f<ProductCache> fVar2 = com.fastretailing.data.product.entity.local.h.f8106i;
        if (str == null) {
            str = "";
        }
        i10.e(fVar2, str, bVar);
        hr.f0 f0Var = new hr.f0(new hr.s(zp.c.a(i10.a()), pm.i0.f27632b), new w0(this));
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.g0
    @NotNull
    public final dr.h g() {
        dr.h hVar = new dr.h(new c8.q(this, 2));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // r8.g0
    @NotNull
    public final List<ProductCache> h() {
        QueryBuilder<ProductCache> i10 = this.f29391a.i();
        i10.j(com.fastretailing.data.product.entity.local.h.f8110s).f(com.fastretailing.data.product.entity.local.l.f8128f, false);
        List<ProductCache> M = i10.a().M();
        Intrinsics.checkNotNullExpressionValue(M, "find(...)");
        return M;
    }

    @Override // r8.g0
    @NotNull
    public final wq.p<List<ProductCache>> i(final int i10, final int i11) {
        if (i10 > 0 && i11 >= 0) {
            ir.a aVar = new ir.a(new wq.s() { // from class: r8.r0
                @Override // wq.s
                public final void h(a.C0246a it) {
                    s0 this$0 = s0.this;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(it, "it");
                    it.c(this$0.q(i11, i10));
                }
            });
            Intrinsics.checkNotNullExpressionValue(aVar, "create(...)");
            return aVar;
        }
        ir.m f10 = wq.p.f(zr.b0.f39229a);
        Intrinsics.checkNotNullExpressionValue(f10, "just(...)");
        return f10;
    }

    @Override // r8.g0
    @NotNull
    public final wq.b j(@NotNull List<c8.d0> ids) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        dr.h hVar = new dr.h(new p0(ids, this, true));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        dr.q g4 = hVar.g(new a(ids));
        Intrinsics.checkNotNullExpressionValue(g4, "doOnError(...)");
        return g4;
    }

    @Override // r8.g0
    public final int k() {
        int i10;
        QueryBuilder<ProductSkuCache> i11 = this.f29392b.i();
        i11.l(com.fastretailing.data.product.entity.local.l.f8129i);
        List<ProductSkuCache> M = i11.a().M();
        Intrinsics.checkNotNullExpressionValue(M, "find(...)");
        List<ProductSkuCache> list = M;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Integer t7 = ((ProductSkuCache) it.next()).t();
            if (t7 != null) {
                i10 = t7.intValue();
            } else {
                i10 = 0;
            }
            arrayList.add(Integer.valueOf(i10));
        }
        return zr.z.H(arrayList);
    }

    @Override // r8.g0
    @NotNull
    public final hr.f0 l() {
        QueryBuilder<ProductCache> i10 = this.f29391a.i();
        QueryBuilder<TARGET> j10 = i10.j(com.fastretailing.data.product.entity.local.h.f8110s);
        j10.f(com.fastretailing.data.product.entity.local.l.f8127e, true);
        j10.c(QueryBuilder.a.OR);
        j10.f(com.fastretailing.data.product.entity.local.l.f8128f, false);
        hr.h a10 = zp.c.a(i10.a());
        tr.b<List<ProductCache>> bVar = this.f29394d;
        bVar.getClass();
        wq.j q10 = wq.j.q(bVar, a10);
        v0 v0Var = new v0(this);
        q10.getClass();
        hr.f0 f0Var = new hr.f0(q10, v0Var);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.g0
    @NotNull
    public final dr.h m(@NotNull List syncedCollectionIds) {
        Intrinsics.checkNotNullParameter(syncedCollectionIds, "syncedCollectionIds");
        dr.h hVar = new dr.h(new q8.i0(1, this, syncedCollectionIds));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // r8.g0
    public final boolean n(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        QueryBuilder<ProductCache> i10 = this.f29391a.i();
        i10.e(com.fastretailing.data.product.entity.local.h.f8105f, productId, QueryBuilder.b.CASE_INSENSITIVE);
        if (i10.a().count() > 0) {
            return true;
        }
        return false;
    }

    @Override // r8.g0
    public final void o(@NotNull ProductCache update) {
        Intrinsics.checkNotNullParameter(update, "update");
        e(zr.o.b(update));
    }

    public final List<ProductCache> q(int i10, int i11) {
        QueryBuilder<ProductCache> i12 = this.f29391a.i();
        QueryBuilder<TARGET> j10 = i12.j(com.fastretailing.data.product.entity.local.h.f8110s);
        j10.f(com.fastretailing.data.product.entity.local.l.f8127e, true);
        j10.c(QueryBuilder.a.OR);
        j10.l(com.fastretailing.data.product.entity.local.l.f8129i);
        List<ProductCache> M = i12.a().M();
        Intrinsics.checkNotNullExpressionValue(M, "find(...)");
        ArrayList d5 = c8.h.d(M);
        if (d5.size() <= i10) {
            return zr.b0.f39229a;
        }
        int size = d5.size();
        int i13 = i11 + i10;
        if (size > i13) {
            size = i13;
        }
        return d5.subList(i10, size);
    }

    public final void s(ProductCache productCache, ProductCache productCache2) {
        ToMany<ProductSkuCache> toMany = productCache.skus;
        if (toMany != null) {
            for (ProductSkuCache productSkuCache : toMany) {
                ToMany<ProductSkuCache> toMany2 = productCache2.skus;
                ProductSkuCache productSkuCache2 = null;
                if (toMany2 != null) {
                    Iterator<ProductSkuCache> it = toMany2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        ProductSkuCache next = it.next();
                        if (Intrinsics.a(productSkuCache.i(), next.i())) {
                            productSkuCache2 = next;
                            break;
                        }
                    }
                    productSkuCache2 = productSkuCache2;
                }
                if (productSkuCache2 != null) {
                    productSkuCache.F(productSkuCache2.h());
                    Integer s10 = productSkuCache2.s();
                    if (s10 != null) {
                        productSkuCache.L(Integer.valueOf(s10.intValue()));
                    }
                    if (Intrinsics.a(productSkuCache2.x(), Boolean.FALSE)) {
                        productSkuCache.M(productSkuCache2.x());
                        productSkuCache.N(productSkuCache2.t());
                        productSkuCache.E(productSkuCache2.u());
                        productSkuCache.K(productSkuCache2.w());
                    } else if (productSkuCache2.u()) {
                        productSkuCache.E(productSkuCache2.u());
                        productSkuCache.K(productSkuCache2.w());
                    }
                    if (productSkuCache.a() == null) {
                        productSkuCache.A(productSkuCache2.a());
                    }
                    if (productSkuCache.k() == null) {
                        productSkuCache.G(productSkuCache2.k());
                    }
                    if (productSkuCache.b() == null) {
                        productSkuCache.B(productSkuCache2.b());
                    }
                    if (productSkuCache.f() == null) {
                        productSkuCache.D(productSkuCache2.f());
                    }
                    if (productSkuCache.n() == null) {
                        productSkuCache.J(productSkuCache2.n());
                    }
                    if (productSkuCache.v() == null) {
                        productSkuCache.H(productSkuCache2.v());
                    }
                }
            }
        }
    }
}
