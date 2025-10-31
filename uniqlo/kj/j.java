package kj;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideCouponDataManagerV1Factory.java */
/* loaded from: classes2.dex */
public final class j implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21057a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f21058b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f21059c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f21060d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f21061e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a f21062f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a f21063g;

    public /* synthetic */ j(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, lp.d dVar6, int i10) {
        this.f21057a = i10;
        this.f21058b = dVar;
        this.f21059c = dVar2;
        this.f21060d = dVar3;
        this.f21061e = dVar4;
        this.f21062f = dVar5;
        this.f21063g = dVar6;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f21057a;
        wr.a aVar = this.f21063g;
        wr.a aVar2 = this.f21062f;
        wr.a aVar3 = this.f21061e;
        wr.a aVar4 = this.f21060d;
        wr.a aVar5 = this.f21059c;
        wr.a aVar6 = this.f21058b;
        switch (i10) {
            case 0:
                z7.w remote = (z7.w) aVar6.get();
                z7.u couponLocal = (z7.u) aVar5.get();
                w7.x couponListMapper = (w7.x) aVar4.get();
                w7.x unreadCouponMapper = (w7.x) aVar3.get();
                w7.x couponDetailMapper = (w7.x) aVar2.get();
                a8.f devicesDataManager = (a8.f) aVar.get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                Intrinsics.checkNotNullParameter(couponLocal, "couponLocal");
                Intrinsics.checkNotNullParameter(couponListMapper, "couponListMapper");
                Intrinsics.checkNotNullParameter(unreadCouponMapper, "unreadCouponMapper");
                Intrinsics.checkNotNullParameter(couponDetailMapper, "couponDetailMapper");
                Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
                return new z7.j(remote, couponLocal, couponListMapper, unreadCouponMapper, couponDetailMapper, devicesDataManager);
            case 1:
                return new ol.p((wq.o) aVar6.get(), (wq.o) aVar5.get(), (an.i1) aVar4.get(), (q8.w) aVar3.get(), (q8.b) aVar2.get(), (an.a0) aVar.get());
            default:
                return new um.z((um.a) aVar6.get(), (com.uniqlo.ja.catalogue.screen.storelist.a) aVar5.get(), (an.a0) aVar4.get(), (hj.j) aVar3.get(), (wq.o) aVar2.get(), (wq.o) aVar.get());
        }
    }
}
