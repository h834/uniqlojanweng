package kj;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideBasketOrderDataManagerV2Factory.java */
/* loaded from: classes2.dex */
public final class g implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20994a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f20995b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f20996c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f20997d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f20998e;

    public /* synthetic */ g(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, int i10) {
        this.f20994a = i10;
        this.f20995b = dVar;
        this.f20996c = dVar2;
        this.f20997d = dVar3;
        this.f20998e = dVar4;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f20994a;
        wr.a aVar = this.f20998e;
        wr.a aVar2 = this.f20997d;
        wr.a aVar3 = this.f20996c;
        wr.a aVar4 = this.f20995b;
        switch (i10) {
            case 0:
                p7.j remote = (p7.j) aVar4.get();
                p7.h local = (p7.h) aVar3.get();
                a8.f devicesDataManager = (a8.f) aVar2.get();
                w7.x addBasketMapperV2 = (w7.x) aVar.get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                Intrinsics.checkNotNullParameter(local, "local");
                Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
                Intrinsics.checkNotNullParameter(addBasketMapperV2, "addBasketMapperV2");
                return new p7.e(local, remote, addBasketMapperV2, devicesDataManager);
            case 1:
                e8.n remote2 = (e8.n) aVar4.get();
                w7.x inventoryL2sMapper = (w7.x) aVar3.get();
                w7.x inventoryStoresMapper = (w7.x) aVar2.get();
                a8.f devicesDataManager2 = (a8.f) aVar.get();
                Intrinsics.checkNotNullParameter(remote2, "remote");
                Intrinsics.checkNotNullParameter(inventoryL2sMapper, "inventoryL2sMapper");
                Intrinsics.checkNotNullParameter(inventoryStoresMapper, "inventoryStoresMapper");
                Intrinsics.checkNotNullParameter(devicesDataManager2, "devicesDataManager");
                return new e8.b(remote2, inventoryL2sMapper, inventoryStoresMapper, devicesDataManager2);
            case 2:
                u8.e remote3 = (u8.e) aVar4.get();
                w7.x reviewMapper = (w7.x) aVar3.get();
                w7.x reviewCountsMapper = (w7.x) aVar2.get();
                a8.f devicesDataManager3 = (a8.f) aVar.get();
                Intrinsics.checkNotNullParameter(remote3, "remote");
                Intrinsics.checkNotNullParameter(reviewMapper, "reviewMapper");
                Intrinsics.checkNotNullParameter(reviewCountsMapper, "reviewCountsMapper");
                Intrinsics.checkNotNullParameter(devicesDataManager3, "devicesDataManager");
                return new u8.c(remote3, reviewMapper, reviewCountsMapper, devicesDataManager3);
            case 3:
                com.fastretailing.data.product.entity.local.j productIqSharedPrefLocal = (com.fastretailing.data.product.entity.local.j) aVar4.get();
                f8.f iqRemote = (f8.f) aVar3.get();
                w7.x iqConfigMapper = (w7.x) aVar2.get();
                a8.f devicesDataManager4 = (a8.f) aVar.get();
                Intrinsics.checkNotNullParameter(productIqSharedPrefLocal, "productIqSharedPrefLocal");
                Intrinsics.checkNotNullParameter(iqRemote, "iqRemote");
                Intrinsics.checkNotNullParameter(iqConfigMapper, "iqConfigMapper");
                Intrinsics.checkNotNullParameter(devicesDataManager4, "devicesDataManager");
                return new f8.e(productIqSharedPrefLocal, iqRemote, iqConfigMapper, devicesDataManager4);
            case 4:
                j8.h remote4 = (j8.h) aVar4.get();
                j8.f local2 = (j8.f) aVar3.get();
                w7.x mappingMapper = (w7.x) aVar2.get();
                a8.f devicesDataManager5 = (a8.f) aVar.get();
                Intrinsics.checkNotNullParameter(remote4, "remote");
                Intrinsics.checkNotNullParameter(local2, "local");
                Intrinsics.checkNotNullParameter(mappingMapper, "mappingMapper");
                Intrinsics.checkNotNullParameter(devicesDataManager5, "devicesDataManager");
                return new j8.e(remote4, local2, mappingMapper, devicesDataManager5);
            case 5:
                r8.y0 remote5 = (r8.y0) aVar4.get();
                w7.x productStyleBookMapper = (w7.x) aVar3.get();
                w7.x productStyleHintMapper = (w7.x) aVar2.get();
                w7.x homeStylingMapper = (w7.x) aVar.get();
                Intrinsics.checkNotNullParameter(remote5, "remote");
                Intrinsics.checkNotNullParameter(productStyleBookMapper, "productStyleBookMapper");
                Intrinsics.checkNotNullParameter(productStyleHintMapper, "productStyleHintMapper");
                Intrinsics.checkNotNullParameter(homeStylingMapper, "homeStylingMapper");
                return new r8.z1(remote5, productStyleBookMapper, productStyleHintMapper, homeStylingMapper);
            case 6:
                return new ok.d((ok.a) aVar4.get(), (wl.b0) aVar3.get(), (hj.a) aVar2.get(), (hj.d) aVar.get());
            case 7:
                return new zk.c((wq.o) aVar4.get(), (wq.o) aVar3.get(), (g8.a) aVar2.get(), (an.i1) aVar.get());
            case 8:
                return new fm.b((wq.o) aVar4.get(), (wq.o) aVar3.get(), (an.i1) aVar2.get(), (a8.f0) aVar.get());
            default:
                return new sm.d((sm.b) aVar4.get(), (hj.j) aVar3.get(), (wq.o) aVar2.get(), (wq.o) aVar.get());
        }
    }
}
