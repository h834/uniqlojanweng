package kj;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideFavoritesDataManagerV2Factory.java */
/* loaded from: classes2.dex */
public final class m implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21121a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f21122b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f21123c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f21124d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f21125e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a f21126f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a f21127g;

    public /* synthetic */ m(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, lp.d dVar6, int i10) {
        this.f21121a = i10;
        this.f21122b = dVar;
        this.f21123c = dVar2;
        this.f21124d = dVar3;
        this.f21125e = dVar4;
        this.f21126f = dVar5;
        this.f21127g = dVar6;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f21121a;
        wr.a aVar = this.f21127g;
        wr.a aVar2 = this.f21126f;
        wr.a aVar3 = this.f21125e;
        wr.a aVar4 = this.f21124d;
        wr.a aVar5 = this.f21123c;
        wr.a aVar6 = this.f21122b;
        switch (i10) {
            case 0:
                v7.b collectionRemote = (v7.b) aVar6.get();
                r8.g0 productLocal = (r8.g0) aVar5.get();
                a8.f devicesDataManager = (a8.f) aVar4.get();
                w7.x favoriteProductMapper = (w7.x) aVar3.get();
                w7.x favoriteAllMapper = (w7.x) aVar2.get();
                c8.a favoriteAllLocal = (c8.a) aVar.get();
                Intrinsics.checkNotNullParameter(collectionRemote, "collectionRemote");
                Intrinsics.checkNotNullParameter(productLocal, "productLocal");
                Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
                Intrinsics.checkNotNullParameter(favoriteProductMapper, "favoriteProductMapper");
                Intrinsics.checkNotNullParameter(favoriteAllMapper, "favoriteAllMapper");
                Intrinsics.checkNotNullParameter(favoriteAllLocal, "favoriteAllLocal");
                return new c8.t(collectionRemote, favoriteProductMapper, favoriteAllMapper, devicesDataManager, favoriteAllLocal, productLocal);
            case 1:
                a8.v remote = (a8.v) aVar6.get();
                q8.a accountPreferences = (q8.a) aVar5.get();
                q8.y0 oldAccountPreferences = (q8.y0) aVar4.get();
                a8.d deviceNameProvider = (a8.d) aVar3.get();
                a8.b0 loginHashProvider = (a8.b0) aVar2.get();
                String channelKey = (String) aVar.get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
                Intrinsics.checkNotNullParameter(oldAccountPreferences, "oldAccountPreferences");
                Intrinsics.checkNotNullParameter(deviceNameProvider, "deviceNameProvider");
                Intrinsics.checkNotNullParameter(loginHashProvider, "loginHashProvider");
                Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                return new a8.i(deviceNameProvider, remote, loginHashProvider, accountPreferences, oldAccountPreferences, channelKey);
            case 2:
                z8.l storeBasketRemote = (z8.l) aVar6.get();
                z8.a storeBasketCount = (z8.a) aVar5.get();
                a8.f devicesDataManager2 = (a8.f) aVar4.get();
                w7.x basketProductCountMapper = (w7.x) aVar3.get();
                w7.x l2StoreBasketResultMapper = (w7.x) aVar2.get();
                w7.x l2StoreBasketsResultMapper = (w7.x) aVar.get();
                Intrinsics.checkNotNullParameter(storeBasketRemote, "storeBasketRemote");
                Intrinsics.checkNotNullParameter(storeBasketCount, "storeBasketCount");
                Intrinsics.checkNotNullParameter(devicesDataManager2, "devicesDataManager");
                Intrinsics.checkNotNullParameter(basketProductCountMapper, "basketProductCountMapper");
                Intrinsics.checkNotNullParameter(l2StoreBasketResultMapper, "l2StoreBasketResultMapper");
                Intrinsics.checkNotNullParameter(l2StoreBasketsResultMapper, "l2StoreBasketsResultMapper");
                return new z8.k(storeBasketRemote, storeBasketCount, devicesDataManager2, basketProductCountMapper, l2StoreBasketResultMapper, l2StoreBasketsResultMapper);
            case 3:
                return new lk.b((wq.o) aVar6.get(), (wq.o) aVar5.get(), (an.i1) aVar4.get(), (q8.w) aVar3.get(), (s8.a) aVar2.get(), (n7.a) aVar.get());
            case 4:
                return new pk.e((wq.o) aVar6.get(), (wq.o) aVar5.get(), (an.i1) aVar4.get(), (r8.a) aVar3.get(), (c8.i) aVar2.get(), (q8.w) aVar.get());
            default:
                return new wl.j((wq.o) aVar6.get(), (wq.o) aVar5.get(), (an.i1) aVar4.get(), (q7.a) aVar3.get(), (an.a0) aVar2.get(), (q8.w) aVar.get());
        }
    }
}
