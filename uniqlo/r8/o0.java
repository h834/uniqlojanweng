package r8;

import com.fastretailing.data.product.entity.ProductColor;
import com.fastretailing.data.product.entity.ProductPld;
import com.fastretailing.data.product.entity.ProductSize;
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
import jj.jq;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductLocalV1.kt */
/* loaded from: classes.dex */
public final class o0 implements g0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final io.objectbox.a<ProductCache> f29354a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final io.objectbox.a<ProductColorCache> f29355b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final tr.b<List<ProductCache>> f29356c;

    public o0(@NotNull io.objectbox.a<ProductCache> productBox, @NotNull io.objectbox.a<ProductColorCache> colorBox) {
        Intrinsics.checkNotNullParameter(productBox, "productBox");
        Intrinsics.checkNotNullParameter(colorBox, "colorBox");
        this.f29354a = productBox;
        this.f29355b = colorBox;
        this.f29356c = androidx.activity.b.l("create(...)");
    }

    public static final void p(o0 o0Var, ProductCache productCache) {
        boolean z10;
        o0Var.getClass();
        if (System.currentTimeMillis() - productCache.F() < 3600000) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            productCache.r0(null);
            ToMany<ProductSkuCache> toMany = productCache.skus;
            if (toMany != null) {
                Iterator<ProductSkuCache> it = toMany.iterator();
                while (it.hasNext()) {
                    it.next().I();
                }
            }
            productCache.c0(zr.b0.f39229a);
        }
    }

    @Override // r8.g0
    public final void a() {
        this.f29354a.f17323a.s0(new androidx.activity.n(this, 9));
    }

    @Override // r8.g0
    @NotNull
    public final dr.h b(@NotNull final List productsToRemove, @NotNull final ArrayList productsToAdd) {
        Intrinsics.checkNotNullParameter(productsToRemove, "productsToRemove");
        Intrinsics.checkNotNullParameter(productsToAdd, "productsToAdd");
        dr.h hVar = new dr.h(new yq.a() { // from class: r8.i0
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v10, types: [java.util.ArrayList] */
            /* JADX WARN: Type inference failed for: r5v7, types: [zr.b0] */
            /* JADX WARN: Type inference failed for: r5v8, types: [java.lang.Iterable] */
            @Override // yq.a
            public final void run() {
                Object obj;
                ProductColorCache productColorCache;
                ProductColorCache productColorCache2;
                ?? r52;
                List productsToRemove2 = productsToRemove;
                Intrinsics.checkNotNullParameter(productsToRemove2, "$productsToRemove");
                o0 this$0 = this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                List updates = productsToAdd;
                Intrinsics.checkNotNullParameter(updates, "$productsToAdd");
                ArrayList O = zr.z.O(zr.b0.f39229a);
                Iterator it = productsToRemove2.iterator();
                while (it.hasNext()) {
                    ToMany<ProductColorCache> toMany = ((ProductCache) it.next()).colors;
                    if (toMany != null) {
                        ArrayList arrayList = new ArrayList();
                        for (ProductColorCache productColorCache3 : toMany) {
                            if (Intrinsics.a(productColorCache3.i(), Boolean.TRUE)) {
                                arrayList.add(productColorCache3);
                            }
                        }
                        r52 = new ArrayList(zr.q.i(arrayList));
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            r52.add((ProductColorCache) it2.next());
                        }
                    } else {
                        r52 = zr.b0.f39229a;
                    }
                    zr.u.l(r52, O);
                }
                this$0.f29355b.l(O);
                Intrinsics.checkNotNullParameter(updates, "updates");
                ArrayList c10 = c8.f.c(updates);
                io.objectbox.a<ProductCache> aVar = this$0.f29354a;
                QueryBuilder<ProductCache> i10 = aVar.i();
                Intrinsics.checkNotNullExpressionValue(i10, "query(...)");
                io.objectbox.f<ProductCache> productId = com.fastretailing.data.product.entity.local.h.f8105f;
                Intrinsics.checkNotNullExpressionValue(productId, "productId");
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = c10.iterator();
                while (it3.hasNext()) {
                    String A = ((ProductCache) it3.next()).A();
                    if (A != null) {
                        arrayList2.add(A);
                    }
                }
                i10.h(productId, (String[]) arrayList2.toArray(new String[0]), QueryBuilder.b.CASE_INSENSITIVE);
                Intrinsics.checkNotNullExpressionValue(i10, "`in`(property, values, stringOrder)");
                List<ProductCache> M = i10.a().M();
                Intrinsics.checkNotNullExpressionValue(M, "find(...)");
                Iterator it4 = c10.iterator();
                while (it4.hasNext()) {
                    ProductCache productCache = (ProductCache) it4.next();
                    aVar.a(productCache);
                    Iterator it5 = M.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            obj = it5.next();
                            if (Intrinsics.a(productCache.A(), ((ProductCache) obj).A())) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    ProductCache productCache2 = (ProductCache) obj;
                    if (productCache2 != null) {
                        productCache.b(productCache2);
                        ToMany<ProductColorCache> toMany2 = productCache.colors;
                        if (toMany2 != null) {
                            Iterator<ProductColorCache> it6 = toMany2.iterator();
                            while (it6.hasNext()) {
                                ProductColorCache next = it6.next();
                                ToMany<ProductColorCache> toMany3 = productCache2.colors;
                                if (toMany3 != null) {
                                    Iterator<ProductColorCache> it7 = toMany3.iterator();
                                    while (true) {
                                        if (it7.hasNext()) {
                                            productColorCache2 = it7.next();
                                            if (Intrinsics.a(next.a(), productColorCache2.a())) {
                                                break;
                                            }
                                        } else {
                                            productColorCache2 = null;
                                            break;
                                        }
                                    }
                                    productColorCache = productColorCache2;
                                } else {
                                    productColorCache = null;
                                }
                                if (productColorCache != null) {
                                    Iterator<ProductColorCache> it8 = it6;
                                    next.n(productColorCache.e());
                                    Integer g4 = productColorCache.g();
                                    if (g4 != null) {
                                        next.o(Integer.valueOf(g4.intValue()));
                                    }
                                    if (Intrinsics.a(productColorCache.j(), Boolean.FALSE)) {
                                        next.p(productColorCache.j());
                                        next.q(productColorCache.h());
                                    }
                                    it6 = it8;
                                }
                            }
                        }
                        this$0.r(productCache, productCache2);
                    }
                    productCache.x0(System.currentTimeMillis());
                }
                aVar.h(c10);
                if (updates.isEmpty() && this$0.q(0, 1).isEmpty()) {
                    this$0.f29356c.c(zr.b0.f39229a);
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
        boolean z10 = false;
        dr.h hVar = new dr.h(new h0(ids, this, z10, z10));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // r8.g0
    public final void d(@NotNull LinkedHashMap inventories) {
        Intrinsics.checkNotNullParameter(inventories, "inventories");
        throw new UnsupportedOperationException("V1 doesn't support this function.");
    }

    @Override // r8.g0
    public final void e(@NotNull List<ProductCache> updates) {
        Object obj;
        ProductColorCache productColorCache;
        ProductColorCache productColorCache2;
        Intrinsics.checkNotNullParameter(updates, "updates");
        ArrayList c10 = c8.f.c(updates);
        io.objectbox.a<ProductCache> aVar = this.f29354a;
        QueryBuilder<ProductCache> i10 = aVar.i();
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
        List<ProductCache> M = i10.a().M();
        Intrinsics.checkNotNullExpressionValue(M, "find(...)");
        Iterator it2 = c10.iterator();
        while (it2.hasNext()) {
            ProductCache productCache = (ProductCache) it2.next();
            aVar.a(productCache);
            Iterator<T> it3 = M.iterator();
            while (true) {
                if (it3.hasNext()) {
                    obj = it3.next();
                    if (Intrinsics.a(productCache.A(), ((ProductCache) obj).A())) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            ProductCache productCache2 = (ProductCache) obj;
            if (productCache2 != null) {
                productCache.b(productCache2);
                ToMany<ProductColorCache> toMany = productCache.colors;
                if (toMany != null) {
                    for (ProductColorCache productColorCache3 : toMany) {
                        ToMany<ProductColorCache> toMany2 = productCache2.colors;
                        if (toMany2 != null) {
                            Iterator<ProductColorCache> it4 = toMany2.iterator();
                            while (true) {
                                if (it4.hasNext()) {
                                    productColorCache2 = it4.next();
                                    if (Intrinsics.a(productColorCache3.a(), productColorCache2.a())) {
                                        break;
                                    }
                                } else {
                                    productColorCache2 = null;
                                    break;
                                }
                            }
                            productColorCache = productColorCache2;
                        } else {
                            productColorCache = null;
                        }
                        if (productColorCache != null) {
                            productColorCache3.n(productColorCache.e());
                            Integer g4 = productColorCache.g();
                            if (g4 != null) {
                                productColorCache3.o(Integer.valueOf(g4.intValue()));
                            }
                            productColorCache3.m(productColorCache.i());
                            if (Intrinsics.a(productColorCache.j(), Boolean.FALSE)) {
                                productColorCache3.p(productColorCache.j());
                                productColorCache3.q(productColorCache.h());
                            }
                        }
                    }
                }
                r(productCache, productCache2);
            }
            productCache.x0(System.currentTimeMillis());
        }
        aVar.h(c10);
    }

    @Override // r8.g0
    @NotNull
    public final hr.f0 f(@NotNull String productId, String str) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        QueryBuilder<ProductCache> i10 = this.f29354a.i();
        i10.e(com.fastretailing.data.product.entity.local.h.f8105f, productId, QueryBuilder.b.CASE_INSENSITIVE);
        hr.f0 f0Var = new hr.f0(new hr.s(zp.c.a(i10.a()), jq.f18885c), new n0(this));
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.g0
    @NotNull
    public final dr.h g() {
        dr.h hVar = new dr.h(new l7.q(this, 4));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // r8.g0
    @NotNull
    public final List<ProductCache> h() {
        QueryBuilder<ProductCache> i10 = this.f29354a.i();
        i10.j(com.fastretailing.data.product.entity.local.h.f8109r).f(com.fastretailing.data.product.entity.local.i.f8115e, false);
        List<ProductCache> M = i10.a().M();
        Intrinsics.checkNotNullExpressionValue(M, "find(...)");
        return M;
    }

    @Override // r8.g0
    @NotNull
    public final wq.p<List<ProductCache>> i(final int i10, final int i11) {
        if (i10 > 0 && i11 >= 0) {
            ir.a aVar = new ir.a(new wq.s() { // from class: r8.j0
                @Override // wq.s
                public final void h(a.C0246a it) {
                    o0 this$0 = o0.this;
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
        dr.h hVar = new dr.h(new h0(ids, this, true, false));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // r8.g0
    public final int k() {
        int i10;
        QueryBuilder<ProductColorCache> i11 = this.f29355b.i();
        i11.l(com.fastretailing.data.product.entity.local.i.f8116f);
        List<ProductColorCache> M = i11.a().M();
        Intrinsics.checkNotNullExpressionValue(M, "find(...)");
        List<ProductColorCache> list = M;
        ArrayList arrayList = new ArrayList(zr.q.i(list));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            Integer h = ((ProductColorCache) it.next()).h();
            if (h != null) {
                i10 = h.intValue();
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
        QueryBuilder<ProductCache> i10 = this.f29354a.i();
        QueryBuilder<TARGET> j10 = i10.j(com.fastretailing.data.product.entity.local.h.f8109r);
        j10.f(com.fastretailing.data.product.entity.local.i.f8114d, true);
        j10.c(QueryBuilder.a.OR);
        j10.f(com.fastretailing.data.product.entity.local.i.f8115e, false);
        hr.h a10 = zp.c.a(i10.a());
        tr.b<List<ProductCache>> bVar = this.f29356c;
        bVar.getClass();
        wq.j q10 = wq.j.q(bVar, a10);
        m0 m0Var = new m0(this);
        q10.getClass();
        hr.f0 f0Var = new hr.f0(q10, m0Var);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // r8.g0
    @NotNull
    public final dr.h m(@NotNull List syncedCollectionIds) {
        Intrinsics.checkNotNullParameter(syncedCollectionIds, "syncedCollectionIds");
        dr.h hVar = new dr.h(new o7.c(3, this, syncedCollectionIds));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    @Override // r8.g0
    public final boolean n(@NotNull String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        QueryBuilder<ProductCache> i10 = this.f29354a.i();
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
        QueryBuilder<ProductCache> i12 = this.f29354a.i();
        QueryBuilder<TARGET> j10 = i12.j(com.fastretailing.data.product.entity.local.h.f8109r);
        j10.f(com.fastretailing.data.product.entity.local.i.f8114d, true);
        j10.c(QueryBuilder.a.OR);
        j10.f(com.fastretailing.data.product.entity.local.i.f8115e, false);
        List<ProductCache> M = i12.a().M();
        Intrinsics.checkNotNullExpressionValue(M, "find(...)");
        ArrayList d5 = c8.f.d(M);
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

    /* JADX WARN: Removed duplicated region for block: B:38:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:? A[LOOP:1: B:9:0x001d->B:41:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void r(ProductCache productCache, ProductCache productCache2) {
        String str;
        String str2;
        boolean z10;
        String str3;
        String str4;
        String str5;
        String str6;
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
                        ProductSkuCache productSkuCache3 = next;
                        ProductColor d5 = productSkuCache.d();
                        if (d5 != null) {
                            str = d5.getCode();
                        } else {
                            str = null;
                        }
                        ProductColor d10 = productSkuCache3.d();
                        if (d10 != null) {
                            str2 = d10.getCode();
                        } else {
                            str2 = null;
                        }
                        if (Intrinsics.a(str, str2)) {
                            ProductSize q10 = productSkuCache.q();
                            if (q10 != null) {
                                str3 = q10.getCode();
                            } else {
                                str3 = null;
                            }
                            ProductSize q11 = productSkuCache3.q();
                            if (q11 != null) {
                                str4 = q11.getCode();
                            } else {
                                str4 = null;
                            }
                            if (Intrinsics.a(str3, str4)) {
                                ProductPld l10 = productSkuCache.l();
                                if (l10 != null) {
                                    str5 = l10.getCode();
                                } else {
                                    str5 = null;
                                }
                                ProductPld l11 = productSkuCache3.l();
                                if (l11 != null) {
                                    str6 = l11.getCode();
                                } else {
                                    str6 = null;
                                }
                                if (Intrinsics.a(str5, str6)) {
                                    z10 = true;
                                    if (!z10) {
                                        productSkuCache2 = next;
                                        break;
                                    }
                                }
                            }
                        }
                        z10 = false;
                        if (!z10) {
                        }
                    }
                    productSkuCache2 = productSkuCache2;
                }
                if (productSkuCache2 != null) {
                    productSkuCache.F(productSkuCache2.h());
                }
            }
        }
    }
}
