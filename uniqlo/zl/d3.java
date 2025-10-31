package zl;

import ar.a;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductRecommendationListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class d3 extends j0 implements x2 {

    @NotNull
    public final r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final s7.a<sk.w, hl.h, bk.a, hl.a, hl.d> f38568v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final q8.b f38569w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final a8.f f38570x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final q8.w f38571y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(@NotNull s7.a cmsDataManager, @NotNull s7.e cmsInfoDataManager, @NotNull a8.f devicesDataManager, @NotNull c8.i favoriteDataManager, @NotNull d8.a queryHistoryDataManager, @NotNull j8.b mappingDataManager, @NotNull l8.a cmsERDataManager, @NotNull q8.b accountPreferencesDataManager, @NotNull q8.w commonPreferencesDataManager, @NotNull r8.a productDataManager, @NotNull s8.a remoteConfigDataManager, @NotNull v8.a searchDataManager, @NotNull hj.b appsFlyerManager, @NotNull an.i1 networkStateObserver, @NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler) {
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
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(cmsERDataManager, "cmsERDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        this.u = productDataManager;
        this.f38568v = cmsDataManager;
        this.f38569w = accountPreferencesDataManager;
        this.f38570x = devicesDataManager;
        this.f38571y = commonPreferencesDataManager;
    }

    @Override // zl.x2
    @NotNull
    public final hr.f0 D(String str) {
        tr.d source1 = this.u.a(str);
        c8.i<nk.e, nk.a> iVar = this.f38684i;
        wq.j<nk.a> source2 = iVar.e0();
        hr.f0 source3 = new hr.f0(iVar.f0().t(K5()).j(), b3.f38530a);
        Intrinsics.checkNotNullExpressionValue(source3, "map(...)");
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        Intrinsics.checkNotNullParameter(source3, "source3");
        wq.j e10 = wq.j.e(source1, source2, source3, mp.t.f23569n0);
        Intrinsics.checkNotNullExpressionValue(e10, "Observable.combineLatest… -> Triple(t1, t2, t3) })");
        yq.j jVar = c3.f38551a;
        e10.getClass();
        hr.f0 f0Var = new hr.f0(e10, jVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // zl.x2
    public final void s1(Boolean bool, Boolean bool2, Boolean bool3, Integer num, @NotNull String str, @NotNull String str2, @NotNull String str3, String str4, String str5, String str6, @NotNull String str7) {
        a0.a.t(str, "screen", str2, "eventId", str3, "scheme", str7, "screenType");
        hr.p l10 = this.f38568v.L().l();
        Intrinsics.checkNotNullExpressionValue(l10, "firstOrError(...)");
        hr.p l11 = this.u.b().l();
        Intrinsics.checkNotNullExpressionValue(l11, "firstOrError(...)");
        wq.p s32 = wq.p.m(l10, l11, new ac.g());
        Intrinsics.checkNotNullExpressionValue(s32, "Single.zip(s1, s2, BiFun…-> zipper.invoke(t, u) })");
        ir.k s12 = this.f38570x.u();
        ir.k s22 = this.f38569w.e();
        Intrinsics.checkNotNullParameter(s12, "s1");
        Intrinsics.checkNotNullParameter(s22, "s2");
        Intrinsics.checkNotNullParameter(s32, "s3");
        a7.g gVar = a7.g.f359z;
        Objects.requireNonNull(s12, "source1 is null");
        Objects.requireNonNull(s22, "source2 is null");
        wq.p n10 = wq.p.n(new a.b(gVar), s12, s22, s32);
        Intrinsics.checkNotNullExpressionValue(n10, "Single.zip(s1, s2, s3, F… -> Triple(t1, t2, t3) })");
        dr.s o10 = new ir.i(n10, new y2(this, str, str2, str3, str4, str6, str5, num, bool, str7, bool2, bool3)).k(this.f14801b).o(this.f14800a);
        z2 z2Var = new z2(this);
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        xq.b m4 = o10.h(z2Var, iVar, hVar, hVar).g(new a3(this)).f(new o7.b(this, 13)).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }
}
