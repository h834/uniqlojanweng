package kj;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideSearchDataManagerV2Factory.java */
/* loaded from: classes2.dex */
public final class r implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21262a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f21263b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f21264c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f21265d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f21266e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a f21267f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a f21268g;
    public final wr.a h;

    /* renamed from: i, reason: collision with root package name */
    public final wr.a f21269i;

    /* renamed from: j, reason: collision with root package name */
    public final wr.a f21270j;

    /* renamed from: k, reason: collision with root package name */
    public final wr.a f21271k;

    /* renamed from: l, reason: collision with root package name */
    public final wr.a f21272l;

    /* renamed from: m, reason: collision with root package name */
    public final wr.a f21273m;

    public /* synthetic */ r(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, lp.d dVar6, lp.d dVar7, lp.d dVar8, lp.d dVar9, lp.d dVar10, lp.d dVar11, lp.d dVar12, int i10) {
        this.f21262a = i10;
        this.f21263b = dVar;
        this.f21264c = dVar2;
        this.f21265d = dVar3;
        this.f21266e = dVar4;
        this.f21267f = dVar5;
        this.f21268g = dVar6;
        this.h = dVar7;
        this.f21269i = dVar8;
        this.f21270j = dVar9;
        this.f21271k = dVar10;
        this.f21272l = dVar11;
        this.f21273m = dVar12;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f21262a;
        wr.a aVar = this.f21273m;
        wr.a aVar2 = this.f21272l;
        wr.a aVar3 = this.f21271k;
        wr.a aVar4 = this.f21270j;
        wr.a aVar5 = this.f21269i;
        wr.a aVar6 = this.h;
        wr.a aVar7 = this.f21268g;
        wr.a aVar8 = this.f21267f;
        wr.a aVar9 = this.f21266e;
        wr.a aVar10 = this.f21265d;
        wr.a aVar11 = this.f21264c;
        wr.a aVar12 = this.f21263b;
        switch (i10) {
            case 0:
                r8.y0 productRemote = (r8.y0) aVar12.get();
                v8.c0 remote = (v8.c0) aVar11.get();
                r8.g0 productLocal = (r8.g0) aVar10.get();
                x8.j storeLocal = (x8.j) aVar9.get();
                y8.b storeSelectionLocal = (y8.b) aVar8.get();
                w7.x searchProductMapper = (w7.x) aVar7.get();
                w7.x searchStoreMapper = (w7.x) aVar6.get();
                w7.x recommendedStoreMapper = (w7.x) aVar5.get();
                w7.x storeListMapper = (w7.x) aVar4.get();
                w7.x storeStockDetailListMapper = (w7.x) aVar3.get();
                a8.f devicesDataManager = (a8.f) aVar2.get();
                w7.x storeProductsRankingMapper = (w7.x) aVar.get();
                Intrinsics.checkNotNullParameter(productRemote, "productRemote");
                Intrinsics.checkNotNullParameter(remote, "remote");
                Intrinsics.checkNotNullParameter(productLocal, "productLocal");
                Intrinsics.checkNotNullParameter(storeLocal, "storeLocal");
                Intrinsics.checkNotNullParameter(storeSelectionLocal, "storeSelectionLocal");
                Intrinsics.checkNotNullParameter(searchProductMapper, "searchProductMapper");
                Intrinsics.checkNotNullParameter(searchStoreMapper, "searchStoreMapper");
                Intrinsics.checkNotNullParameter(recommendedStoreMapper, "recommendedStoreMapper");
                Intrinsics.checkNotNullParameter(storeListMapper, "storeListMapper");
                Intrinsics.checkNotNullParameter(storeStockDetailListMapper, "storeStockDetailListMapper");
                Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
                Intrinsics.checkNotNullParameter(storeProductsRankingMapper, "storeProductsRankingMapper");
                return new v8.l(productRemote, remote, productLocal, storeLocal, storeSelectionLocal, searchProductMapper, searchStoreMapper, recommendedStoreMapper, storeListMapper, storeStockDetailListMapper, devicesDataManager, storeProductsRankingMapper);
            case 1:
                return new zl.n((zl.i0) aVar12.get(), (um.a) aVar11.get(), (mk.c) aVar10.get(), (zl.f3) aVar9.get(), (hj.a) aVar8.get(), (hj.j) aVar7.get(), (hj.b) aVar6.get(), (hj.d) aVar5.get(), (an.a0) aVar4.get(), (wq.o) aVar3.get(), (wq.o) aVar2.get(), (wq.o) aVar.get());
            default:
                return new zm.e((wq.o) aVar12.get(), (wq.o) aVar11.get(), (an.i1) aVar10.get(), ((Integer) aVar9.get()).intValue(), (zm.c) aVar8.get(), (a8.f) aVar7.get(), (s8.a) aVar6.get(), (z7.a) aVar5.get(), (l7.a) aVar4.get(), (q8.b) aVar3.get(), (q8.w) aVar2.get(), (g9.h) aVar.get());
        }
    }
}
