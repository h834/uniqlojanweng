package kj;

import android.app.Application;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideFavoritesDataManagerV1Factory.java */
/* loaded from: classes2.dex */
public final class l implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21099a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f21100b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f21101c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f21102d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f21103e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a f21104f;

    public /* synthetic */ l(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, int i10) {
        this.f21099a = i10;
        this.f21100b = dVar;
        this.f21101c = dVar2;
        this.f21102d = dVar3;
        this.f21103e = dVar4;
        this.f21104f = dVar5;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f21099a;
        wr.a aVar = this.f21104f;
        wr.a aVar2 = this.f21103e;
        wr.a aVar3 = this.f21102d;
        wr.a aVar4 = this.f21101c;
        wr.a aVar5 = this.f21100b;
        switch (i10) {
            case 0:
                v7.a collectionRemote = (v7.a) aVar5.get();
                r8.g0 productLocal = (r8.g0) aVar4.get();
                a8.f devicesDataManager = (a8.f) aVar3.get();
                w7.x favoriteProductMapper = (w7.x) aVar2.get();
                w7.x favoriteAllMapper = (w7.x) aVar.get();
                Intrinsics.checkNotNullParameter(collectionRemote, "collectionRemote");
                Intrinsics.checkNotNullParameter(productLocal, "productLocal");
                Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
                Intrinsics.checkNotNullParameter(favoriteProductMapper, "favoriteProductMapper");
                Intrinsics.checkNotNullParameter(favoriteAllMapper, "favoriteAllMapper");
                return new c8.k(collectionRemote, favoriteProductMapper, favoriteAllMapper, devicesDataManager, productLocal);
            case 1:
                rk.d dVar = new rk.d((an.a0) aVar5.get(), (rk.l) aVar4.get(), (wq.o) aVar3.get(), (wq.o) aVar2.get());
                dVar.A = (q8.v) aVar.get();
                return dVar;
            case 2:
                return new ql.c((n8.a) aVar5.get(), (l7.a) aVar4.get(), (wq.o) aVar3.get(), (wq.o) aVar2.get(), (an.i1) aVar.get());
            case 3:
                return new zl.k3((Application) aVar5.get(), (zl.g2) aVar4.get(), (an.a0) aVar3.get(), (vk.b) aVar2.get(), (hj.j) aVar.get());
            case 4:
                return new bm.c((wq.o) aVar5.get(), (wq.o) aVar4.get(), (an.i1) aVar3.get(), (r8.a) aVar2.get(), (q8.w) aVar.get());
            default:
                return new rm.b((wq.o) aVar5.get(), (wq.o) aVar4.get(), (an.i1) aVar3.get(), (v8.a) aVar2.get(), (h8.a) aVar.get());
        }
    }
}
