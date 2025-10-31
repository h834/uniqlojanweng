package kj;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideAccountDataManagerV1Factory.java */
/* loaded from: classes2.dex */
public final class d implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20925a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f20926b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f20927c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f20928d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f20929e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a f20930f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a f20931g;
    public final wr.a h;

    /* renamed from: i, reason: collision with root package name */
    public final wr.a f20932i;

    public /* synthetic */ d(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, lp.d dVar6, lp.d dVar7, lp.d dVar8, int i10) {
        this.f20925a = i10;
        this.f20926b = dVar;
        this.f20927c = dVar2;
        this.f20928d = dVar3;
        this.f20929e = dVar4;
        this.f20930f = dVar5;
        this.f20931g = dVar6;
        this.h = dVar7;
        this.f20932i = dVar8;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f20925a;
        wr.a aVar = this.f20932i;
        wr.a aVar2 = this.h;
        wr.a aVar3 = this.f20931g;
        wr.a aVar4 = this.f20930f;
        wr.a aVar5 = this.f20929e;
        wr.a aVar6 = this.f20928d;
        wr.a aVar7 = this.f20927c;
        wr.a aVar8 = this.f20926b;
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
            default:
                return new tl.d((wq.o) aVar8.get(), (wq.o) aVar7.get(), (an.i1) aVar6.get(), (q8.w) aVar5.get(), (r8.a) aVar4.get(), (hj.j) aVar3.get(), (p8.b) aVar2.get(), (s8.a) aVar.get());
        }
    }
}
