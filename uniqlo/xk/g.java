package xk;

import an.i1;
import hr.f0;
import ir.k;
import jj.jq;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import q8.w;
import wq.o;
import wq.p;
import xk.a;
import xl.q0;
import xl.r;
import xl.t;
import xl.y;
import yq.l;
import zr.b0;

/* compiled from: ItemRecommendationUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class g extends gk.a implements a {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final q8.b f35781g;

    @NotNull
    public final w h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final a8.f f35782i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final r8.a<y, cm.a, tm.a, em.j, em.e, em.f, q0, am.f, xj.a, ul.b, t, r, xl.f> f35783j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final c8.i<nk.e, nk.a> f35784k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(@NotNull o subscribeOnScheduler, @NotNull o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull q8.b accountPreferencesDataManager, @NotNull w commonPreferencesDataManager, @NotNull a8.f devicesDataManager, @NotNull r8.a<y, cm.a, tm.a, em.j, em.e, em.f, q0, am.f, xj.a, ul.b, t, r, xl.f> productDataManager, @NotNull c8.i<nk.e, nk.a> favoritesDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(productDataManager, "productDataManager");
        Intrinsics.checkNotNullParameter(favoritesDataManager, "favoritesDataManager");
        this.f35781g = accountPreferencesDataManager;
        this.h = commonPreferencesDataManager;
        this.f35782i = devicesDataManager;
        this.f35783j = productDataManager;
        this.f35784k = favoritesDataManager;
    }

    @Override // xk.a
    @NotNull
    public final f0 D(String str) {
        tr.d source1 = this.f35783j.a(str);
        c8.i<nk.e, nk.a> iVar = this.f35784k;
        wq.j<nk.a> source2 = iVar.e0();
        f0 source3 = new f0(iVar.f0().t(new nk.e(0, 0, b0.f39229a)).j(), e.f35779a);
        Intrinsics.checkNotNullExpressionValue(source3, "map(...)");
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        Intrinsics.checkNotNullParameter(source3, "source3");
        wq.j e10 = wq.j.e(source1, source2, source3, mp.t.f23569n0);
        Intrinsics.checkNotNullExpressionValue(e10, "Observable.combineLatest… -> Triple(t1, t2, t3) })");
        yq.j jVar = f.f35780a;
        e10.getClass();
        f0 f0Var = new f0(e10, jVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    @Override // xk.a
    public final void k1(@NotNull final a.C0518a recommendationRequest) {
        Intrinsics.checkNotNullParameter(recommendationRequest, "recommendationRequest");
        dr.c cVar = new dr.c(new l() { // from class: xk.b
            @Override // yq.l
            public final Object get() {
                g this$0 = g.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                a.C0518a req = recommendationRequest;
                Intrinsics.checkNotNullParameter(req, "$req");
                k s12 = this$0.f35782i.u();
                k s22 = this$0.f35781g.e();
                Intrinsics.checkNotNullParameter(s12, "s1");
                Intrinsics.checkNotNullParameter(s22, "s2");
                p m4 = p.m(s12, s22, jq.f18884b);
                Intrinsics.checkNotNullExpressionValue(m4, "Single.zip(s1, s2, BiFun…n { t, u -> Pair(t, u) })");
                return new ir.i(m4, new c(this$0, req)).g(d.f35778a);
            }
        });
        Intrinsics.checkNotNullExpressionValue(cVar, "defer(...)");
        gk.a.G5(this, cVar, null, 3);
    }
}
