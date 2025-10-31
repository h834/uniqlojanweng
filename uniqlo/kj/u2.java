package kj;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: DataManagerModule_ProvideStoreDataManagerFactory.java */
/* loaded from: classes2.dex */
public final class u2 implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21333a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f21334b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f21335c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f21336d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f21337e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a f21338f;

    public /* synthetic */ u2(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, int i10) {
        this.f21333a = i10;
        this.f21334b = dVar;
        this.f21335c = dVar2;
        this.f21336d = dVar3;
        this.f21337e = dVar4;
        this.f21338f = dVar5;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f21333a;
        wr.a aVar = this.f21338f;
        wr.a aVar2 = this.f21337e;
        wr.a aVar3 = this.f21336d;
        wr.a aVar4 = this.f21335c;
        wr.a aVar5 = this.f21334b;
        switch (i10) {
            case 0:
                x8.m remote = (x8.m) aVar5.get();
                x8.j local = (x8.j) aVar4.get();
                w7.x storeAreaMapper = (w7.x) aVar3.get();
                w7.x storeDetailMapper = (w7.x) aVar2.get();
                a8.f devicesDataManager = (a8.f) aVar.get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                Intrinsics.checkNotNullParameter(local, "local");
                Intrinsics.checkNotNullParameter(storeAreaMapper, "storeAreaMapper");
                Intrinsics.checkNotNullParameter(storeDetailMapper, "storeDetailMapper");
                Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
                return new x8.i(remote, local, storeAreaMapper, storeDetailMapper, devicesDataManager);
            case 1:
                return new nm.c((wq.o) aVar5.get(), (wq.o) aVar4.get(), (an.i1) aVar3.get(), (x8.a) aVar2.get(), (q8.w) aVar.get());
            default:
                return new sm.c((wq.o) aVar5.get(), (wq.o) aVar4.get(), (an.i1) aVar3.get(), (r8.a) aVar2.get(), (q8.w) aVar.get());
        }
    }
}
