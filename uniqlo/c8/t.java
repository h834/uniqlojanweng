package c8;

import ar.a;
import com.fastretailing.data.collection.entity.BackInStock;
import com.fastretailing.data.collection.entity.CollectionProductsIdsV2;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.data.favorites.entity.FavoriteAllResult;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductSkuCache;
import hr.f0;
import io.objectbox.relation.ToMany;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r8.g0;

/* compiled from: FavoritesDataManagerV2Impl.kt */
/* loaded from: classes.dex */
public final class t<PRODUCT_COLLECTION, FAVORITE_ALL> implements i<PRODUCT_COLLECTION, FAVORITE_ALL> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final g0 f7274a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final v7.b f7275b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.x<PRODUCT_COLLECTION, com.fastretailing.data.product.entity.local.a> f7276c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final a8.f f7277d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final w7.x<FAVORITE_ALL, List<String>> f7278e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final c8.a f7279f;

    /* renamed from: g, reason: collision with root package name */
    public int f7280g;

    @NotNull
    public final tr.a<FAVORITE_ALL> h;

    /* compiled from: FavoritesDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public static final C0083a f7281c = new C0083a();

        /* renamed from: d, reason: collision with root package name */
        public static a f7282d;

        /* renamed from: a, reason: collision with root package name */
        public int f7283a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final tr.a<Integer> f7284b;

        /* compiled from: FavoritesDataManagerV2Impl.kt */
        /* renamed from: c8.t$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0083a {
        }

        public a() {
            tr.a<Integer> E = tr.a.E(Integer.valueOf(this.f7283a));
            Intrinsics.checkNotNullExpressionValue(E, "createDefault(...)");
            this.f7284b = E;
        }
    }

    /* compiled from: FavoritesDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class b extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t<PRODUCT_COLLECTION, FAVORITE_ALL> f7285a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<d0> f7286b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(t<PRODUCT_COLLECTION, FAVORITE_ALL> tVar, List<d0> list) {
            super(0);
            this.f7285a = tVar;
            this.f7286b = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f7285a.b(this.f7286b, false);
        }
    }

    /* compiled from: FavoritesDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class c extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t<PRODUCT_COLLECTION, FAVORITE_ALL> f7287a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<d0> f7288b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(t<PRODUCT_COLLECTION, FAVORITE_ALL> tVar, List<d0> list) {
            super(0);
            this.f7287a = tVar;
            this.f7288b = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f7287a.Z(this.f7288b, false);
        }
    }

    /* compiled from: FavoritesDataManagerV2Impl.kt */
    /* loaded from: classes.dex */
    public static final class d<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ t<PRODUCT_COLLECTION, FAVORITE_ALL> f7289a;

        public d(t<PRODUCT_COLLECTION, FAVORITE_ALL> tVar) {
            this.f7289a = tVar;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Set<String> set;
            Map<String, Object> favorites;
            SPAResponseT it = (SPAResponseT) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            FavoriteAllResult favoriteAllResult = (FavoriteAllResult) it.getResult();
            if (favoriteAllResult != null && (favorites = favoriteAllResult.getFavorites()) != null) {
                set = favorites.keySet();
            } else {
                set = null;
            }
            if (set == null) {
                set = zr.d0.f39238a;
            }
            ArrayList O = zr.z.O(set);
            t<PRODUCT_COLLECTION, FAVORITE_ALL> tVar = this.f7289a;
            List<ProductCache> h = tVar.f7274a.h();
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it2 = h.iterator();
            while (it2.hasNext()) {
                ToMany<ProductSkuCache> toMany = ((ProductCache) it2.next()).skus;
                if (toMany != null) {
                    for (ProductSkuCache productSkuCache : toMany) {
                        if (productSkuCache.t() != null && productSkuCache.i() != null) {
                            if (productSkuCache.u()) {
                                arrayList.add(productSkuCache.i());
                            } else {
                                arrayList2.add(productSkuCache.i());
                            }
                        }
                    }
                }
            }
            O.removeAll(arrayList2);
            O.addAll(arrayList);
            c8.a aVar = tVar.f7279f;
            aVar.b();
            aVar.c(O);
            tVar.h.c(tVar.f7278e.a(O));
        }
    }

    public t(@NotNull v7.b remote, @NotNull w7.x productCollectionMapper, @NotNull w7.x favoriteAllMapper, @NotNull a8.f devicesDataManager, @NotNull c8.a favoriteAllLocal, @NotNull g0 local) {
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(productCollectionMapper, "productCollectionMapper");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(favoriteAllMapper, "favoriteAllMapper");
        Intrinsics.checkNotNullParameter(favoriteAllLocal, "favoriteAllLocal");
        this.f7274a = local;
        this.f7275b = remote;
        this.f7276c = productCollectionMapper;
        this.f7277d = devicesDataManager;
        this.f7278e = favoriteAllMapper;
        this.f7279f = favoriteAllLocal;
        this.f7280g = -1;
        tr.a<FAVORITE_ALL> E = tr.a.E(favoriteAllMapper.a(favoriteAllLocal.a()));
        Intrinsics.checkNotNullExpressionValue(E, "createDefault(...)");
        this.h = E;
    }

    public static dr.q d(wq.b completable) {
        a.C0083a c0083a = a.f7281c;
        a aVar = a.f7282d;
        if (aVar == null) {
            synchronized (c0083a) {
                aVar = a.f7282d;
                if (aVar == null) {
                    aVar = new a();
                    a.f7282d = aVar;
                }
            }
        }
        Intrinsics.checkNotNullParameter(completable, "completable");
        int i10 = aVar.f7283a;
        aVar.f7283a = i10 + 1;
        u uVar = new u(i10);
        tr.a<Integer> aVar2 = aVar.f7284b;
        aVar2.getClass();
        dr.a aVar3 = new dr.a(new dr.j(new hr.d(aVar2, uVar)), completable);
        s sVar = new s(aVar, i10, 0);
        a.i iVar = ar.a.f6229d;
        dr.q h = aVar3.h(iVar, iVar, ar.a.f6228c, sVar);
        Intrinsics.checkNotNullExpressionValue(h, "doOnTerminate(...)");
        return h;
    }

    @Override // c8.i
    @NotNull
    public final wq.b Y() {
        v7.b bVar = this.f7275b;
        w7.b bVar2 = bVar.f33049b;
        return ag.x.d(new ir.f(w7.s.f(bVar.f33048a.e(bVar2.B0(), bVar2.getLocale()), bVar.f33050c), new d(this)), "ignoreElement(...)");
    }

    @Override // c8.i
    @NotNull
    public final wq.b Z(@NotNull List<d0> ids, boolean z10) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = ids.iterator();
        while (it.hasNext()) {
            String str = ((d0) it.next()).f7235e;
            if (str != null) {
                arrayList.add(str);
            }
        }
        c8.a aVar = this.f7279f;
        aVar.d(arrayList);
        this.h.c(this.f7278e.a(aVar.a()));
        dr.p l10 = this.f7274a.c(ids).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        return w7.s.a(d(l10), this.f7277d, z10, new c(this, ids));
    }

    public final dr.r a(boolean z10, List list) {
        List<d0> list2 = list;
        ArrayList ids = new ArrayList(zr.q.i(list2));
        for (d0 d0Var : list2) {
            String str = d0Var.f7235e;
            Intrinsics.c(str);
            Boolean bool = d0Var.f7236f;
            Intrinsics.c(bool);
            ids.add(new CollectionProductsIdsV2(str, bool.booleanValue()));
        }
        v7.b bVar = this.f7275b;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(ids, "ids");
        w7.b bVar2 = bVar.f33049b;
        return w7.s.a(w7.s.e(bVar.f33048a.a(bVar2.B0(), bVar2.getLocale(), ids, true), bVar.f33050c), this.f7277d, z10, new v(this, list));
    }

    @Override // c8.i
    @NotNull
    public final dr.r a0(int i10, final int i11, @NotNull String imageRatio, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        dr.c cVar = new dr.c(new yq.l() { // from class: c8.r
            /* JADX WARN: Code restructure failed: missing block: B:47:0x00b1, code lost:
            
                if (r3 == null) goto L31;
             */
            /* JADX WARN: Code restructure failed: missing block: B:58:0x00e5, code lost:
            
                if (r11 != false) goto L46;
             */
            /* JADX WARN: Code restructure failed: missing block: B:72:0x0109, code lost:
            
                if (r1 == null) goto L53;
             */
            @Override // yq.l
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object get() {
                wq.d dVar;
                wq.d dVar2;
                boolean z12;
                t this$0 = this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (i11 == 0) {
                    g0 g0Var = this$0.f7274a;
                    List<ProductCache> h = g0Var.h();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (ProductCache productCache : h) {
                        ToMany<ProductSkuCache> toMany = productCache.skus;
                        if (toMany != null) {
                            for (ProductSkuCache productSkuCache : toMany) {
                                if (productSkuCache.t() != null && productSkuCache.i() != null) {
                                    d0 d0Var = new d0(productCache.o(), (String) null, (String) null, (String) null, productSkuCache.i(), Boolean.valueOf(productSkuCache.w()), productSkuCache.s());
                                    if (!arrayList.contains(d0Var) && !arrayList2.contains(d0Var)) {
                                        if (productSkuCache.u()) {
                                            arrayList.add(d0Var);
                                        } else {
                                            arrayList2.add(d0Var);
                                        }
                                    }
                                }
                            }
                        }
                    }
                    List list = (List) b8.b.a(arrayList);
                    if (list != null) {
                        if (list.size() > 1) {
                            zr.t.k(list, new b0());
                        }
                        dVar = wq.b.e(this$0.a(true, list), g0Var.m(list));
                    }
                    dVar = dr.f.f12276a;
                    Intrinsics.c(dVar);
                    List list2 = (List) b8.b.a(arrayList2);
                    if (list2 != null) {
                        ArrayList arrayList3 = new ArrayList();
                        Iterator it = list2.iterator();
                        while (it.hasNext()) {
                            String str = ((d0) it.next()).f7235e;
                            if (str != null) {
                                if (str.length() > 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                            }
                            str = null;
                            if (str != null) {
                                arrayList3.add(str);
                            }
                        }
                        String g4 = w7.s.g(arrayList3);
                        if (g4 == null) {
                            g4 = "";
                        }
                        dVar2 = wq.b.e(this$0.c(g4, true), g0Var.m(list2));
                    }
                    dVar2 = dr.f.f12276a;
                    Intrinsics.c(dVar2);
                    wq.b e10 = wq.b.e(dVar, dVar2);
                    Intrinsics.checkNotNullExpressionValue(e10, "concatArray(...)");
                    return e10;
                }
                return dr.f.f12276a;
            }
        });
        wq.p<List<ProductCache>> i12 = this.f7274a.i(i10, i11);
        z zVar = new z(this, i10, i11, z10);
        i12.getClass();
        ir.i iVar = new ir.i(i12, zVar);
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        dr.a aVar = new dr.a(cVar, iVar);
        Intrinsics.checkNotNullExpressionValue(aVar, "concatWith(...)");
        return w7.s.a(d(aVar), this.f7277d, z11, new c0(this, i10, i11, imageRatio));
    }

    @NotNull
    public final wq.b b(@NotNull List<d0> ids, boolean z10) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = ids.iterator();
        while (it.hasNext()) {
            String str = ((d0) it.next()).f7235e;
            if (str != null) {
                arrayList.add(str);
            }
        }
        c8.a aVar = this.f7279f;
        aVar.c(arrayList);
        this.h.c(this.f7278e.a(aVar.a()));
        dr.p l10 = this.f7274a.j(ids).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        return w7.s.a(d(l10), this.f7277d, z10, new b(this, ids));
    }

    @Override // c8.i
    @NotNull
    public final wq.b b0() {
        dr.h hVar = new dr.h(new q(this, 0));
        Intrinsics.checkNotNullExpressionValue(hVar, "fromAction(...)");
        return hVar;
    }

    public final dr.r c(String ids, boolean z10) {
        v7.b bVar = this.f7275b;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(ids, "ids");
        w7.b bVar2 = bVar.f33049b;
        return w7.s.a(w7.s.e(bVar.f33048a.d(bVar2.B0(), bVar2.getLocale(), ids, true), bVar.f33050c), this.f7277d, z10, new w(this, ids));
    }

    @Override // c8.i
    @NotNull
    public final wq.b c0(String str, String str2, String str3, String str4, String str5, Boolean bool) {
        return b(zr.o.b(new d0(str, str2, str3, str4, str5, bool, 64)), true);
    }

    @Override // c8.i
    @NotNull
    public final dr.r d0(@NotNull BackInStock bis, boolean z10) {
        Intrinsics.checkNotNullParameter(bis, "bis");
        v7.b bVar = this.f7275b;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(bis, "bis");
        w7.b bVar2 = bVar.f33049b;
        return w7.s.a(w7.s.e(bVar.f33048a.c(bVar2.B0(), bVar2.getLocale(), bis, true), bVar.f33050c), this.f7277d, z10, new a0(this, bis));
    }

    @Override // c8.i
    @NotNull
    public final wq.j<FAVORITE_ALL> e0() {
        tr.a<FAVORITE_ALL> aVar = this.h;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // c8.i
    @NotNull
    public final f0 f0() {
        f0 l10 = this.f7274a.l();
        x xVar = new x(this);
        l10.getClass();
        f0 f0Var = new f0(l10, xVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // c8.i
    @NotNull
    public final wq.b g0(String str, String str2, String str3, String str4, String str5) {
        return Z(zr.o.b(new d0(str, str2, str3, str4, str5, (Boolean) null, 64)), true);
    }
}
