package c8;

import com.fastretailing.data.collection.entity.BackInStock;
import com.fastretailing.data.collection.entity.CollectionProductsIdsV1;
import com.fastretailing.data.product.entity.local.ProductCache;
import com.fastretailing.data.product.entity.local.ProductColorCache;
import hr.e0;
import hr.f0;
import io.objectbox.relation.ToMany;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import r8.g0;

/* compiled from: FavoritesDataManagerV1Impl.kt */
/* loaded from: classes.dex */
public final class k<PRODUCT_COLLECTION, FAVORITE_ALL> implements i<PRODUCT_COLLECTION, FAVORITE_ALL> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final g0 f7240a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final v7.a f7241b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final w7.x<PRODUCT_COLLECTION, com.fastretailing.data.product.entity.local.a> f7242c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final w7.x<FAVORITE_ALL, List<String>> f7243d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final a8.f f7244e;

    /* renamed from: f, reason: collision with root package name */
    public int f7245f;

    /* compiled from: FavoritesDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k<PRODUCT_COLLECTION, FAVORITE_ALL> f7246a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<d0> f7247b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(k<PRODUCT_COLLECTION, FAVORITE_ALL> kVar, List<d0> list) {
            super(0);
            this.f7246a = kVar;
            this.f7247b = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f7246a.a(this.f7247b, false);
        }
    }

    /* compiled from: FavoritesDataManagerV1Impl.kt */
    /* loaded from: classes.dex */
    public static final class b extends ms.j implements Function0<wq.b> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ k<PRODUCT_COLLECTION, FAVORITE_ALL> f7248a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ List<d0> f7249b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(k<PRODUCT_COLLECTION, FAVORITE_ALL> kVar, List<d0> list) {
            super(0);
            this.f7248a = kVar;
            this.f7249b = list;
        }

        @Override // kotlin.jvm.functions.Function0
        public final wq.b invoke() {
            return this.f7248a.Z(this.f7249b, false);
        }
    }

    public k(@NotNull v7.a remote, @NotNull w7.x productCollectionMapper, @NotNull w7.x favoriteAllMapper, @NotNull a8.f devicesDataManager, @NotNull g0 local) {
        Intrinsics.checkNotNullParameter(local, "local");
        Intrinsics.checkNotNullParameter(remote, "remote");
        Intrinsics.checkNotNullParameter(productCollectionMapper, "productCollectionMapper");
        Intrinsics.checkNotNullParameter(favoriteAllMapper, "favoriteAllMapper");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        this.f7240a = local;
        this.f7241b = remote;
        this.f7242c = productCollectionMapper;
        this.f7243d = favoriteAllMapper;
        this.f7244e = devicesDataManager;
        this.f7245f = -1;
    }

    @Override // c8.i
    @NotNull
    public final wq.b Y() {
        dr.f fVar = dr.f.f12276a;
        Intrinsics.checkNotNullExpressionValue(fVar, "complete(...)");
        return fVar;
    }

    @Override // c8.i
    @NotNull
    public final wq.b Z(@NotNull List<d0> ids, boolean z10) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        dr.p l10 = w7.s.a(this.f7240a.c(ids), this.f7244e, z10, new b(this, ids)).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        return l10;
    }

    @NotNull
    public final wq.b a(@NotNull List<d0> ids, boolean z10) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        dr.p l10 = w7.s.a(this.f7240a.j(ids), this.f7244e, z10, new a(this, ids)).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        return l10;
    }

    @Override // c8.i
    @NotNull
    public final dr.r a0(int i10, final int i11, @NotNull String imageRatio, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        wq.p<List<ProductCache>> i12 = this.f7240a.i(i10, i11);
        o oVar = new o(this, i10, i11, imageRatio, z10);
        i12.getClass();
        wq.b e10 = wq.b.e(new dr.c(new yq.l() { // from class: c8.j
            /* JADX WARN: Code restructure failed: missing block: B:43:0x00f2, code lost:
            
                if (r3 == null) goto L28;
             */
            /* JADX WARN: Code restructure failed: missing block: B:52:0x015e, code lost:
            
                if (r1 == null) goto L37;
             */
            @Override // yq.l
            /*
                Code decompiled incorrectly, please refer to instructions dump.
            */
            public final Object get() {
                wq.d dVar;
                wq.d dVar2;
                k this$0 = this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                if (i11 == 0) {
                    g0 g0Var = this$0.f7240a;
                    List<ProductCache> h = g0Var.h();
                    ArrayList arrayList = new ArrayList();
                    ArrayList arrayList2 = new ArrayList();
                    for (ProductCache productCache : h) {
                        ToMany<ProductColorCache> toMany = productCache.colors;
                        if (toMany != null) {
                            for (ProductColorCache productColorCache : toMany) {
                                String o10 = productCache.o();
                                String a10 = productColorCache.a();
                                if (Intrinsics.a(productColorCache.j(), Boolean.FALSE) && o10 != null && a10 != null) {
                                    d0 d0Var = new d0(o10, a10, (String) null, (String) null, (String) null, (Boolean) null, 64);
                                    if (Intrinsics.a(productColorCache.i(), Boolean.TRUE)) {
                                        arrayList.add(d0Var);
                                    } else {
                                        arrayList2.add(d0Var);
                                    }
                                }
                            }
                        }
                    }
                    List list = (List) b8.b.a(arrayList);
                    v7.a aVar = this$0.f7241b;
                    if (list != null) {
                        List<d0> list2 = list;
                        ArrayList ids = new ArrayList(zr.q.i(list2));
                        for (d0 d0Var2 : list2) {
                            String str = d0Var2.f7231a;
                            Intrinsics.c(str);
                            String str2 = d0Var2.f7232b;
                            Intrinsics.c(str2);
                            ids.add(new CollectionProductsIdsV1(str, str2, d0Var2.f7233c, d0Var2.f7234d));
                        }
                        aVar.getClass();
                        Intrinsics.checkNotNullParameter(ids, "ids");
                        w7.b bVar = aVar.f33046b;
                        dVar = wq.b.e(w7.s.c(aVar.f33045a.a(bVar.a(), bVar.B0(), ids), aVar.f33047c), g0Var.m(list));
                    }
                    dVar = dr.f.f12276a;
                    Intrinsics.c(dVar);
                    List list3 = (List) b8.b.a(arrayList2);
                    if (list3 != null) {
                        List<d0> list4 = list3;
                        ArrayList ids2 = new ArrayList(zr.q.i(list4));
                        for (d0 d0Var3 : list4) {
                            String str3 = d0Var3.f7231a;
                            Intrinsics.c(str3);
                            String str4 = d0Var3.f7232b;
                            Intrinsics.c(str4);
                            ids2.add(new CollectionProductsIdsV1(str3, str4, d0Var3.f7233c, d0Var3.f7234d));
                        }
                        aVar.getClass();
                        Intrinsics.checkNotNullParameter(ids2, "ids");
                        w7.b bVar2 = aVar.f33046b;
                        dVar2 = wq.b.e(w7.s.c(aVar.f33045a.b(bVar2.a(), bVar2.B0(), ids2), aVar.f33047c), g0Var.m(list3));
                    }
                    dVar2 = dr.f.f12276a;
                    Intrinsics.c(dVar2);
                    wq.b e11 = wq.b.e(dVar, dVar2);
                    Intrinsics.checkNotNullExpressionValue(e11, "concatArray(...)");
                    return e11;
                }
                return dr.f.f12276a;
            }
        }), new ir.i(i12, oVar));
        Intrinsics.checkNotNullExpressionValue(e10, "concatArray(...)");
        return w7.s.a(e10, this.f7244e, z11, new p(this, i10, i11, imageRatio));
    }

    @Override // c8.i
    @NotNull
    public final wq.b b0() {
        dr.f fVar = dr.f.f12276a;
        Intrinsics.checkNotNullExpressionValue(fVar, "complete(...)");
        return fVar;
    }

    @Override // c8.i
    @NotNull
    public final wq.b c0(String str, String str2, String str3, String str4, String str5, Boolean bool) {
        return a(zr.o.b(new d0(str, str2, str3, str4, (String) null, (Boolean) null, 64)), true);
    }

    @Override // c8.i
    @NotNull
    public final dr.r d0(@NotNull BackInStock bis, boolean z10) {
        Intrinsics.checkNotNullParameter(bis, "bis");
        v7.a aVar = this.f7241b;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(bis, "bis");
        w7.b bVar = aVar.f33046b;
        return w7.s.a(w7.s.c(aVar.f33045a.d(bVar.a(), bVar.B0(), bVar.getLocale(), bis), aVar.f33047c), this.f7244e, z10, new m(this, bis));
    }

    @Override // c8.i
    @NotNull
    public final wq.j<FAVORITE_ALL> e0() {
        e0 p10 = wq.j.p(this.f7243d.a(zr.b0.f39229a));
        Intrinsics.checkNotNullExpressionValue(p10, "just(...)");
        return p10;
    }

    @Override // c8.i
    @NotNull
    public final f0 f0() {
        f0 l10 = this.f7240a.l();
        l lVar = new l(this);
        l10.getClass();
        f0 f0Var = new f0(l10, lVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // c8.i
    @NotNull
    public final wq.b g0(String str, String str2, String str3, String str4, String str5) {
        return Z(zr.o.b(new d0(str, str2, str3, str4, (String) null, (Boolean) null, 64)), true);
    }
}
