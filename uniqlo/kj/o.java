package kj;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideInventoryDataManagerV2Factory.java */
/* loaded from: classes2.dex */
public final class o implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21167a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f21168b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f21169c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f21170d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f21171e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a f21172f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a f21173g;

    public /* synthetic */ o(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, lp.d dVar6, int i10) {
        this.f21167a = i10;
        this.f21168b = dVar;
        this.f21169c = dVar2;
        this.f21170d = dVar3;
        this.f21171e = dVar4;
        this.f21172f = dVar5;
        this.f21173g = dVar6;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f21167a;
        wr.a aVar = this.f21173g;
        wr.a aVar2 = this.f21172f;
        wr.a aVar3 = this.f21171e;
        wr.a aVar4 = this.f21170d;
        wr.a aVar5 = this.f21169c;
        wr.a aVar6 = this.f21168b;
        switch (i10) {
            case 0:
                e8.o remote = (e8.o) aVar6.get();
                r8.y0 productRemote = (r8.y0) aVar5.get();
                r8.g0 productLocal = (r8.g0) aVar4.get();
                w7.x inventoryStoresMapperV2 = (w7.x) aVar3.get();
                w7.x productStoreInventoryMapperV2 = (w7.x) aVar2.get();
                w7.x inventoryL2sMapper = (w7.x) aVar.get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                Intrinsics.checkNotNullParameter(productRemote, "productRemote");
                Intrinsics.checkNotNullParameter(productLocal, "productLocal");
                Intrinsics.checkNotNullParameter(inventoryStoresMapperV2, "inventoryStoresMapperV2");
                Intrinsics.checkNotNullParameter(productStoreInventoryMapperV2, "productStoreInventoryMapperV2");
                Intrinsics.checkNotNullParameter(inventoryL2sMapper, "inventoryL2sMapper");
                return new e8.f(remote, productRemote, productLocal, inventoryStoresMapperV2, productStoreInventoryMapperV2, inventoryL2sMapper);
            case 1:
                k8.l remote2 = (k8.l) aVar6.get();
                k8.k local = (k8.k) aVar5.get();
                q8.w commonPreferencesDataManager = (q8.w) aVar4.get();
                w7.x messageMapper = (w7.x) aVar3.get();
                a8.f devicesDataManager = (a8.f) aVar2.get();
                a8.d deviceNameProvider = (a8.d) aVar.get();
                Intrinsics.checkNotNullParameter(remote2, "remote");
                Intrinsics.checkNotNullParameter(local, "local");
                Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
                Intrinsics.checkNotNullParameter(messageMapper, "messageMapper");
                Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
                Intrinsics.checkNotNullParameter(deviceNameProvider, "deviceNameProvider");
                return new k8.j(messageMapper, deviceNameProvider, devicesDataManager, local, remote2, commonPreferencesDataManager);
            case 2:
                return new sj.f((il.a) aVar6.get(), (an.a0) aVar5.get(), (hj.j) aVar4.get(), (g9.h) aVar3.get(), (wq.o) aVar2.get(), (wq.o) aVar.get());
            case 3:
                return new dl.b((wq.o) aVar6.get(), (wq.o) aVar5.get(), ((Integer) aVar4.get()).intValue(), (an.i1) aVar3.get(), (a8.f) aVar2.get(), (s8.a) aVar.get());
            default:
                return new kl.b((wq.o) aVar6.get(), (wq.o) aVar5.get(), (an.i1) aVar4.get(), (q8.w) aVar3.get(), (s7.a) aVar2.get(), (k8.a) aVar.get());
        }
    }
}
