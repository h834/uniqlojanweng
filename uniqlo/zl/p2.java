package zl;

import gk.o;
import hr.o0;
import jj.jq;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductRankingListUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class p2 extends j0 implements g2 {

    @NotNull
    public final q8.w A;

    @NotNull
    public final v8.a<am.f, jm.c, jm.b, qm.f> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> f38863v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final q8.b f38864w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final a8.f f38865x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final q8.a f38866y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final y7.a f38867z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull an.i1 networkStateObserver, @NotNull v8.a<am.f, jm.c, jm.b, qm.f> searchDataManager, @NotNull d8.a<em.h> queryHistoryDataManager, @NotNull c8.i<nk.e, nk.a> favoriteDataManager, @NotNull j8.b<fl.a> mappingDataManager, @NotNull s8.a<zm.a> remoteConfigDataManager, @NotNull s7.e<am.b> cmsInfoDataManager, @NotNull hj.b appsFlyerManager, @NotNull r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> productDataManager, @NotNull q8.b accountPreferencesDataManager, @NotNull a8.f devicesDataManager, @NotNull q8.a accountPreferences, @NotNull y7.a cookieDataManager, @NotNull q8.w commonPreferencesDataManager, @NotNull s7.a<sk.w, hl.h, bk.a, hl.a, hl.d> cmsDataManager, @NotNull l8.a<ek.l> cmsERDataManager) {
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
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(cookieDataManager, "cookieDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(cmsDataManager, "cmsDataManager");
        Intrinsics.checkNotNullParameter(cmsERDataManager, "cmsERDataManager");
        this.u = searchDataManager;
        this.f38863v = productDataManager;
        this.f38864w = accountPreferencesDataManager;
        this.f38865x = devicesDataManager;
        this.f38866y = accountPreferences;
        this.f38867z = cookieDataManager;
        this.A = commonPreferencesDataManager;
    }

    @Override // zl.g2
    public final void E3(Boolean bool, Boolean bool2, Boolean bool3, @NotNull String gender, String str, @NotNull String screenType) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        ir.k s12 = this.f38865x.u();
        ir.k s22 = this.f38864w.e();
        Intrinsics.checkNotNullParameter(s12, "s1");
        Intrinsics.checkNotNullParameter(s22, "s2");
        wq.p m4 = wq.p.m(s12, s22, jq.f18884b);
        Intrinsics.checkNotNullExpressionValue(m4, "Single.zip(s1, s2, BiFun…n { t, u -> Pair(t, u) })");
        dr.s o10 = new ir.i(m4, new h2(str, this, gender, bool, screenType, bool3, bool2)).k(this.f14801b).o(this.f14800a);
        Intrinsics.checkNotNullExpressionValue(o10, "subscribeOn(...)");
        F5(o10, o.c.RETRY, new i2(this, gender, str, screenType, bool2, bool3));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // zl.g2
    @NotNull
    public final hr.f0 Q4(@NotNull String gender, String str) {
        boolean z10;
        wq.j<am.f> source1;
        Intrinsics.checkNotNullParameter(gender, "gender");
        if (gender.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, xl.q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> aVar = this.f38863v;
        if (z10) {
            wq.j f10 = wq.j.f(aVar.g0(), new hr.f0(q1(false), l2.f38746a), new a0.a());
            m2 m2Var = new m2(str, this);
            f10.getClass();
            int i10 = wq.e.f34873a;
            ar.b.a(i10, "bufferSize");
            if (f10 instanceof br.d) {
                Object obj = ((br.d) f10).get();
                if (obj == null) {
                    source1 = hr.q.f16424a;
                } else {
                    source1 = new o0.b(m2Var, obj);
                }
            } else {
                source1 = new hr.t0(f10, m2Var, i10);
            }
            Intrinsics.checkNotNullExpressionValue(source1, "switchMap(...)");
        } else if (str == null) {
            source1 = aVar.k(gender);
        } else {
            source1 = this.u.r0(str, gender);
        }
        c8.i<nk.e, nk.a> iVar = this.f38684i;
        wq.j<nk.a> source2 = iVar.e0();
        hr.f0 source3 = new hr.f0(iVar.f0().t(K5()).j(), n2.f38837a);
        Intrinsics.checkNotNullExpressionValue(source3, "map(...)");
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        Intrinsics.checkNotNullParameter(source3, "source3");
        wq.j e10 = wq.j.e(source1, source2, source3, mp.t.f23569n0);
        Intrinsics.checkNotNullExpressionValue(e10, "Observable.combineLatest… -> Triple(t1, t2, t3) })");
        yq.j jVar = o2.f38842a;
        e10.getClass();
        hr.f0 f0Var = new hr.f0(e10, jVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // zl.g2
    @NotNull
    public final String d() {
        String d5 = this.f38866y.d();
        if (d5 == null) {
            return "";
        }
        return d5;
    }

    @Override // zl.g2
    @NotNull
    public final wq.b f(@NotNull String url, @NotNull String value) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(value, "value");
        return this.f38867z.f(url, value);
    }

    @Override // zl.g2
    @NotNull
    public final hr.f0 l0() {
        wq.j<T> source1 = this.f38863v.u().l();
        Intrinsics.checkNotNullExpressionValue(source1, "toObservable(...)");
        hr.f0 source2 = new hr.f0(q1(false), j2.f38714a);
        Intrinsics.checkNotNullExpressionValue(source2, "map(...)");
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
        Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
        yq.j jVar = k2.f38718a;
        f10.getClass();
        hr.f0 f0Var = new hr.f0(f10, jVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }
}
