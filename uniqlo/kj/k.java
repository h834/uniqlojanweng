package kj;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideCouponDataManagerV2Factory.java */
/* loaded from: classes2.dex */
public final class k implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f21077a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f21078b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f21079c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f21080d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f21081e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a f21082f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a f21083g;

    public /* synthetic */ k(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, lp.d dVar6, int i10) {
        this.f21077a = i10;
        this.f21078b = dVar;
        this.f21079c = dVar2;
        this.f21080d = dVar3;
        this.f21081e = dVar4;
        this.f21082f = dVar5;
        this.f21083g = dVar6;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f21077a;
        wr.a aVar = this.f21083g;
        wr.a aVar2 = this.f21082f;
        wr.a aVar3 = this.f21081e;
        wr.a aVar4 = this.f21080d;
        wr.a aVar5 = this.f21079c;
        wr.a aVar6 = this.f21078b;
        switch (i10) {
            case 0:
                z7.x remote = (z7.x) aVar6.get();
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
                return new z7.s(remote, couponLocal, couponListMapper, unreadCouponMapper, couponDetailMapper, devicesDataManager);
            case 1:
                return new nj.o((wq.o) aVar6.get(), (wq.o) aVar5.get(), (an.i1) aVar4.get(), (k8.a) aVar3.get(), (q8.w) aVar2.get(), (a8.f) aVar.get());
            case 2:
                return new qk.b((wq.o) aVar6.get(), (wq.o) aVar5.get(), ((Integer) aVar4.get()).intValue(), (an.i1) aVar3.get(), (a8.f) aVar2.get(), (s8.a) aVar.get());
            default:
                cl.b0 b0Var = new cl.b0((cl.a) aVar6.get(), (xm.i) aVar5.get(), (vk.b) aVar4.get(), (g9.h) aVar3.get());
                b0Var.A = (y7.a) aVar.get();
                return b0Var;
        }
    }
}
