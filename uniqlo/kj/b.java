package kj;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideAccountDataManagerForPaymentV1Factory.java */
/* loaded from: classes2.dex */
public final class b implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20884a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f20885b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f20886c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f20887d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f20888e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a f20889f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a f20890g;
    public final wr.a h;

    /* renamed from: i, reason: collision with root package name */
    public final wr.a f20891i;

    public /* synthetic */ b(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, lp.d dVar6, lp.d dVar7, lp.d dVar8, int i10) {
        this.f20884a = i10;
        this.f20885b = dVar;
        this.f20886c = dVar2;
        this.f20887d = dVar3;
        this.f20888e = dVar4;
        this.f20889f = dVar5;
        this.f20890g = dVar6;
        this.h = dVar7;
        this.f20891i = dVar8;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f20884a;
        wr.a aVar = this.f20891i;
        wr.a aVar2 = this.h;
        wr.a aVar3 = this.f20890g;
        wr.a aVar4 = this.f20889f;
        wr.a aVar5 = this.f20888e;
        wr.a aVar6 = this.f20887d;
        wr.a aVar7 = this.f20886c;
        wr.a aVar8 = this.f20885b;
        switch (i10) {
            case 0:
                l7.f0 remote = (l7.f0) aVar8.get();
                l7.i0 local = (l7.i0) aVar7.get();
                w7.x memberMapper = (w7.x) aVar6.get();
                y7.a cookieDataManager = (y7.a) aVar5.get();
                w7.x accountSettingMapper = (w7.x) aVar4.get();
                a8.f devicesDataManager = (a8.f) aVar3.get();
                w7.a apiErrorHandler = (w7.a) aVar2.get();
                q8.b accountPreferencesDataManager = (q8.b) aVar.get();
                Intrinsics.checkNotNullParameter(remote, "remote");
                Intrinsics.checkNotNullParameter(local, "local");
                Intrinsics.checkNotNullParameter(memberMapper, "memberMapper");
                Intrinsics.checkNotNullParameter(cookieDataManager, "cookieDataManager");
                Intrinsics.checkNotNullParameter(accountSettingMapper, "accountSettingMapper");
                Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
                Intrinsics.checkNotNullParameter(apiErrorHandler, "apiErrorHandler");
                Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
                return new l7.p(remote, local, apiErrorHandler, memberMapper, accountSettingMapper, cookieDataManager, devicesDataManager, accountPreferencesDataManager);
            case 1:
                return new wj.g((wq.o) aVar8.get(), (wq.o) aVar7.get(), (an.i1) aVar6.get(), (String) aVar5.get(), (q8.w) aVar4.get(), (q8.b) aVar3.get(), (p7.a) aVar2.get(), (r8.a) aVar.get());
            default:
                return new tl.j((tl.c) aVar8.get(), (il.a) aVar7.get(), (hj.b) aVar6.get(), (an.a0) aVar5.get(), (hj.j) aVar4.get(), (h9.q) aVar3.get(), (wq.o) aVar2.get(), (wq.o) aVar.get());
        }
    }
}
