package zl;

import gk.o;
import jj.jq;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductRecentlyViewedUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class t2 extends j0 implements s2 {

    @NotNull
    public final r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final q8.b f38927v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final a8.f f38928w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final q8.w f38929x;

    /* compiled from: ProductRecentlyViewedUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a<T, R> implements yq.j {
        public a() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // yq.j
        public final Object apply(Object obj) {
            Pair pair = (Pair) obj;
            Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
            String str = (String) pair.f21784a;
            String str2 = (String) pair.f21785b;
            t2 t2Var = t2.this;
            r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> aVar = t2Var.u;
            Intrinsics.c(str);
            Intrinsics.c(str2);
            return aVar.y(str, str2, t2Var.f38929x.e());
        }
    }

    /* compiled from: ProductRecentlyViewedUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            t2.this.u5();
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t2(@NotNull s7.a cmsDataManager, @NotNull s7.e cmsInfoDataManager, @NotNull a8.f devicesDataManager, @NotNull c8.i favoriteDataManager, @NotNull d8.a queryHistoryDataManager, @NotNull j8.b mappingDataManager, @NotNull l8.a cmsERDataManager, @NotNull q8.b accountPreferencesDataManager, @NotNull q8.w commonPreferencesDataManager, @NotNull r8.a productDataManager, @NotNull s8.a remoteConfigDataManager, @NotNull v8.a searchDataManager, @NotNull hj.b appsFlyerManager, @NotNull an.i1 networkStateObserver, @NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler) {
        super(cmsDataManager, cmsInfoDataManager, favoriteDataManager, queryHistoryDataManager, mappingDataManager, cmsERDataManager, commonPreferencesDataManager, productDataManager, remoteConfigDataManager, searchDataManager, appsFlyerManager, networkStateObserver, subscribeOnScheduler, observeOnScheduler);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(searchDataManager, "searchDataManager");
        Intrinsics.checkNotNullParameter(queryHistoryDataManager, "queryHistoryDataManager");
        Intrinsics.checkNotNullParameter(favoriteDataManager, "favoriteDataManager");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        Intrinsics.checkNotNullParameter(cmsInfoDataManager, "cmsInfoDataManager");
        Intrinsics.checkNotNullParameter(appsFlyerManager, "appsFlyerManager");
        Intrinsics.checkNotNullParameter(productDataManager, "productDataManager");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(mappingDataManager, "mappingDataManager");
        Intrinsics.checkNotNullParameter(cmsDataManager, "cmsDataManager");
        Intrinsics.checkNotNullParameter(cmsERDataManager, "cmsERDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        this.u = productDataManager;
        this.f38927v = accountPreferencesDataManager;
        this.f38928w = devicesDataManager;
        this.f38929x = commonPreferencesDataManager;
    }

    @Override // zl.s2
    @NotNull
    public final hr.f0 O4() {
        hr.a0 source1 = this.u.n();
        c8.i<nk.e, nk.a> iVar = this.f38684i;
        wq.j<nk.a> source2 = iVar.e0();
        hr.f0 source3 = new hr.f0(iVar.f0().t(K5()).j(), u2.f38949a);
        Intrinsics.checkNotNullExpressionValue(source3, "map(...)");
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        Intrinsics.checkNotNullParameter(source3, "source3");
        wq.j e10 = wq.j.e(source1, source2, source3, mp.t.f23569n0);
        Intrinsics.checkNotNullExpressionValue(e10, "Observable.combineLatest… -> Triple(t1, t2, t3) })");
        yq.j jVar = v2.f38971a;
        e10.getClass();
        hr.f0 f0Var = new hr.f0(e10, jVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // zl.s2
    public final void u5() {
        ir.k s12 = this.f38928w.u();
        ir.k s22 = this.f38927v.e();
        Intrinsics.checkNotNullParameter(s12, "s1");
        Intrinsics.checkNotNullParameter(s22, "s2");
        wq.p m4 = wq.p.m(s12, s22, jq.f18884b);
        Intrinsics.checkNotNullExpressionValue(m4, "Single.zip(s1, s2, BiFun…n { t, u -> Pair(t, u) })");
        dr.s o10 = new ir.i(m4, new a()).k(this.f14801b).o(this.f14800a);
        Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
        F5(o10, o.c.RETRY, new b());
    }
}
