package kj;

import kotlin.jvm.internal.Intrinsics;

/* compiled from: ConditionalDataManagerModule_ProvideAccountDataManagerV2Factory.java */
/* loaded from: classes2.dex */
public final class e implements lp.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f20949a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a f20950b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a f20951c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a f20952d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a f20953e;

    /* renamed from: f, reason: collision with root package name */
    public final wr.a f20954f;

    /* renamed from: g, reason: collision with root package name */
    public final wr.a f20955g;
    public final wr.a h;

    /* renamed from: i, reason: collision with root package name */
    public final wr.a f20956i;

    public /* synthetic */ e(lp.d dVar, lp.d dVar2, lp.d dVar3, lp.d dVar4, lp.d dVar5, lp.d dVar6, lp.d dVar7, lp.d dVar8, int i10) {
        this.f20949a = i10;
        this.f20950b = dVar;
        this.f20951c = dVar2;
        this.f20952d = dVar3;
        this.f20953e = dVar4;
        this.f20954f = dVar5;
        this.f20955g = dVar6;
        this.h = dVar7;
        this.f20956i = dVar8;
    }

    @Override // wr.a
    public final Object get() {
        int i10 = this.f20949a;
        wr.a aVar = this.f20956i;
        wr.a aVar2 = this.h;
        wr.a aVar3 = this.f20955g;
        wr.a aVar4 = this.f20954f;
        wr.a aVar5 = this.f20953e;
        wr.a aVar6 = this.f20952d;
        wr.a aVar7 = this.f20951c;
        wr.a aVar8 = this.f20950b;
        switch (i10) {
            case 0:
                l7.g0 remote = (l7.g0) aVar8.get();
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
                return new l7.e0(remote, local, apiErrorHandler, memberMapper, accountSettingMapper, cookieDataManager, devicesDataManager, accountPreferencesDataManager);
            default:
                v8.b0 remote2 = (v8.b0) aVar8.get();
                r8.g0 productLocal = (r8.g0) aVar7.get();
                x8.j storeLocal = (x8.j) aVar6.get();
                y8.b storeSelectionLocal = (y8.b) aVar5.get();
                w7.x searchProductMapper = (w7.x) aVar4.get();
                w7.x searchStoreMapper = (w7.x) aVar3.get();
                w7.x recommendedStoreMapper = (w7.x) aVar2.get();
                a8.f devicesDataManager2 = (a8.f) aVar.get();
                Intrinsics.checkNotNullParameter(remote2, "remote");
                Intrinsics.checkNotNullParameter(productLocal, "productLocal");
                Intrinsics.checkNotNullParameter(storeLocal, "storeLocal");
                Intrinsics.checkNotNullParameter(storeSelectionLocal, "storeSelectionLocal");
                Intrinsics.checkNotNullParameter(searchProductMapper, "searchProductMapper");
                Intrinsics.checkNotNullParameter(searchStoreMapper, "searchStoreMapper");
                Intrinsics.checkNotNullParameter(recommendedStoreMapper, "recommendedStoreMapper");
                Intrinsics.checkNotNullParameter(devicesDataManager2, "devicesDataManager");
                return new v8.b(remote2, productLocal, storeLocal, storeSelectionLocal, searchProductMapper, searchStoreMapper, recommendedStoreMapper, devicesDataManager2);
        }
    }
}
