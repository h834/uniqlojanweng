package zl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductPickupListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class c2 extends j0 implements a2 {

    @NotNull
    public final r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final q8.w f38550v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c2(@NotNull s7.a cmsDataManager, @NotNull s7.e cmsInfoDataManager, @NotNull c8.i favoriteDataManager, @NotNull d8.a queryHistoryDataManager, @NotNull j8.b mappingDataManager, @NotNull l8.a cmsERDataManager, @NotNull q8.w commonPreferencesDataManager, @NotNull r8.a productDataManager, @NotNull s8.a remoteConfigDataManager, @NotNull v8.a searchDataManager, @NotNull hj.b appsFlyerManager, @NotNull an.i1 networkStateObserver, @NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler) {
        super(cmsDataManager, cmsInfoDataManager, favoriteDataManager, queryHistoryDataManager, mappingDataManager, cmsERDataManager, commonPreferencesDataManager, productDataManager, remoteConfigDataManager, searchDataManager, appsFlyerManager, networkStateObserver, subscribeOnScheduler, observeOnScheduler);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(searchDataManager, "searchDataManager");
        Intrinsics.checkNotNullParameter(queryHistoryDataManager, "queryHistoryDataManager");
        Intrinsics.checkNotNullParameter(favoriteDataManager, "favoriteDataManager");
        Intrinsics.checkNotNullParameter(mappingDataManager, "mappingDataManager");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        Intrinsics.checkNotNullParameter(cmsInfoDataManager, "cmsInfoDataManager");
        Intrinsics.checkNotNullParameter(appsFlyerManager, "appsFlyerManager");
        Intrinsics.checkNotNullParameter(productDataManager, "productDataManager");
        Intrinsics.checkNotNullParameter(cmsDataManager, "cmsDataManager");
        Intrinsics.checkNotNullParameter(cmsERDataManager, "cmsERDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        this.u = productDataManager;
        this.f38550v = commonPreferencesDataManager;
    }

    @Override // zl.a2
    @NotNull
    public final ir.n R0(int i10) {
        ir.m u = this.u.u();
        ci.b bVar = new ci.b(i10);
        u.getClass();
        ir.n nVar = new ir.n(u, bVar);
        Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
        return nVar;
    }

    @Override // zl.a2
    @NotNull
    public final hr.f0 l0() {
        hr.f0 f0Var = new hr.f0(q1(false), b2.f38529a);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }
}
