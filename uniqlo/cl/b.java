package cl;

import an.i1;
import an.o1;
import android.content.SharedPreferences;
import ar.a;
import com.fastretailing.data.uqpay.entity.PayInformation;
import gk.o;
import h9.s0;
import hr.h0;
import java.util.LinkedHashMap;
import jj.jq;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import l7.a;
import org.jetbrains.annotations.NotNull;
import xl.q0;

/* compiled from: NewWebLoginUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class b extends gk.a implements cl.a {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final l7.a<hl.b, tj.a> f7473g;

    @NotNull
    public final q8.b h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final c8.i<nk.e, nk.a> f7474i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final y7.a f7475j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final bl.c f7476k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final hj.b f7477l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final s8.a<zm.a> f7478m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final q8.w f7479n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> f7480o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final g9.h f7481p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final a8.z f7482q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final an.a0 f7483r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final q8.a f7484s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final k7.b f7485t;
    public String u;

    /* renamed from: v, reason: collision with root package name */
    public String f7486v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f7487w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f7488x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f7489y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f7490z;

    /* compiled from: NewWebLoginUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f7491a;

        static {
            int[] iArr = new int[n9.j.values().length];
            try {
                iArr[n9.j.ENABLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f7491a = iArr;
        }
    }

    /* compiled from: NewWebLoginUseCaseImpl.kt */
    /* renamed from: cl.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0091b<T, R> implements yq.j {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f7493b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ boolean f7494c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ boolean f7495d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ ms.y<PayInformation> f7496e;

        public C0091b(String str, boolean z10, boolean z11, ms.y<PayInformation> yVar) {
            this.f7493b = str;
            this.f7494c = z10;
            this.f7495d = z11;
            this.f7496e = yVar;
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            String basketId = (String) obj;
            Intrinsics.checkNotNullParameter(basketId, "basketId");
            b bVar = b.this;
            return bVar.f7473g.c(this.f7493b, basketId, true, this.f7494c, this.f7495d, this.f7496e.f23716a).g(new h(bVar));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull l7.a<hl.b, tj.a> accountDataManager, @NotNull q8.b accountPreferencesDataManager, @NotNull c8.i<nk.e, nk.a> favoriteDataManager, @NotNull y7.a cookieDataManager, @NotNull bl.c loginUrlProvider, @NotNull hj.b appsFlyerManager, @NotNull s8.a<zm.a> remoteConfigDataManager, @NotNull q8.w commonPreferencesDataManager, @NotNull r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> productDataManager, @NotNull g9.h paymentHelper, @NotNull a8.z localDataManager, @NotNull an.a0 featureFlagsConfiguration, @NotNull q8.a accountPreferences, @NotNull k7.b endpoint) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(accountDataManager, "accountDataManager");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        Intrinsics.checkNotNullParameter(favoriteDataManager, "favoriteDataManager");
        Intrinsics.checkNotNullParameter(cookieDataManager, "cookieDataManager");
        Intrinsics.checkNotNullParameter(loginUrlProvider, "loginUrlProvider");
        Intrinsics.checkNotNullParameter(appsFlyerManager, "appsFlyerManager");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(productDataManager, "productDataManager");
        Intrinsics.checkNotNullParameter(paymentHelper, "paymentHelper");
        Intrinsics.checkNotNullParameter(localDataManager, "localDataManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.f7473g = accountDataManager;
        this.h = accountPreferencesDataManager;
        this.f7474i = favoriteDataManager;
        this.f7475j = cookieDataManager;
        this.f7476k = loginUrlProvider;
        this.f7477l = appsFlyerManager;
        this.f7478m = remoteConfigDataManager;
        this.f7479n = commonPreferencesDataManager;
        this.f7480o = productDataManager;
        this.f7481p = paymentHelper;
        this.f7482q = localDataManager;
        this.f7483r = featureFlagsConfiguration;
        this.f7484s = accountPreferences;
        this.f7485t = endpoint;
        this.f7487w = androidx.activity.b.l("create(...)");
        this.f7488x = androidx.activity.b.l("create(...)");
        this.f7489y = androidx.activity.b.l("create(...)");
        this.f7490z = androidx.activity.b.l("create(...)");
    }

    @Override // cl.a
    @NotNull
    public final h0 C4() {
        tr.b<String> bVar = this.f7490z;
        bVar.getClass();
        h0 r10 = new hr.a0(bVar).x(this.f14800a).r(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        return r10;
    }

    @Override // cl.a
    @NotNull
    public final dr.o E() {
        hr.a0 E = this.f7473g.E();
        d dVar = new d(this);
        E.getClass();
        dr.o k10 = new hr.v(E, dVar).o(this.f14800a).k(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
        return k10;
    }

    @Override // cl.a
    @NotNull
    public final h0 F0() {
        tr.b<String> bVar = this.f7489y;
        bVar.getClass();
        h0 r10 = new hr.a0(bVar).x(this.f14800a).r(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        return r10;
    }

    @Override // cl.a
    @NotNull
    public final wq.b F3() {
        return this.f7480o.C();
    }

    @Override // cl.a
    @NotNull
    public final wq.b H(boolean z10, boolean z11, boolean z12) {
        return a.C0288a.a(this.f7473g, z10, z11, z12, false, 8);
    }

    @Override // cl.a
    @NotNull
    public final h0 K2() {
        h0 r10 = this.f7488x.x(this.f14800a).r(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        return r10;
    }

    @Override // cl.a
    @NotNull
    public final ir.p L2() {
        bl.c cVar = this.f7476k;
        String d5 = cVar.d(33);
        this.u = d5;
        String d10 = cVar.d(32);
        this.f7486v = d10;
        ir.p g4 = wq.p.f(cVar.e(d5, d10)).k(this.f14800a).g(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(g4, "observeOn(...)");
        return g4;
    }

    @Override // cl.a
    public final void V2(long j10) {
        gk.a.G5(this, this.f7479n.Y(j10), null, 3);
    }

    @Override // cl.a
    @NotNull
    public final wq.j<Boolean> c() {
        return this.h.c();
    }

    @Override // cl.a
    @NotNull
    public final h0 d5() {
        tr.b<o1> bVar = this.f7487w;
        bVar.getClass();
        h0 r10 = new hr.l(new hr.a0(bVar), new g(this), ar.a.f6229d, ar.a.f6228c).x(this.f14800a).r(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        return r10;
    }

    @Override // cl.a
    @NotNull
    public final ir.p e5() {
        ir.p g4 = wq.p.f(this.f7476k.c()).k(this.f14800a).g(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(g4, "observeOn(...)");
        return g4;
    }

    @Override // cl.a
    public final void g1(@NotNull LinkedHashMap queryMap) {
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        String str = this.u;
        if (str == null) {
            return;
        }
        if (Intrinsics.a(str, queryMap.get("state")) && this.f7486v != null) {
            String str2 = (String) queryMap.get("code");
            Unit unit = null;
            if (str2 != null) {
                vt.a.f33658a.a("Login successful with code value = ".concat(str2), new Object[0]);
                ir.n x10 = this.f7478m.x();
                zm.a aVar = new zm.a(null, null, null, null, 0, null, -1);
                x10.getClass();
                ir.r s12 = new ir.r(new ir.h(new ir.r(x10, null, aVar), rg.b.f29680b), new i2.x(1), null);
                Intrinsics.checkNotNullExpressionValue(s12, "onErrorReturn(...)");
                ir.k s22 = this.h.f();
                Intrinsics.checkNotNullParameter(s12, "s1");
                Intrinsics.checkNotNullParameter(s22, "s2");
                wq.p m4 = wq.p.m(s12, s22, jq.f18884b);
                Intrinsics.checkNotNullExpressionValue(m4, "Single.zip(s1, s2, BiFun…n { t, u -> Pair(t, u) })");
                ir.i iVar = new ir.i(new ir.h(m4, new e(this, str2)), new f(this));
                Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
                gk.a.G5(this, iVar, null, 3);
                unit = Unit.f21786a;
            }
            if (unit == null) {
                vt.a.f33658a.a("code null", new Object[0]);
                return;
            }
            return;
        }
        C5(new gk.o(new IllegalStateException("Saved state " + this.u + " did not match state returned from server " + queryMap.get("state")), null, null, null, null, 30));
    }

    @Override // cl.a
    @NotNull
    public final wq.j<tj.a> j() {
        return this.f7473g.j();
    }

    @Override // cl.a
    @NotNull
    public final ir.h j2() {
        ir.n x10 = this.f7478m.x();
        zm.a aVar = new zm.a(null, null, null, null, 0, null, -1);
        x10.getClass();
        ir.h hVar = new ir.h(new ir.r(x10, null, aVar), new i(this));
        Intrinsics.checkNotNullExpressionValue(hVar, "flatMap(...)");
        return hVar;
    }

    @Override // cl.a
    public final void k0() {
        this.f7482q.k0();
    }

    @Override // cl.a
    @NotNull
    public final ir.p q2() {
        ir.p g4 = wq.p.f(this.f7476k.b()).k(this.f14800a).g(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(g4, "observeOn(...)");
        return g4;
    }

    @Override // cl.a
    public final void r(boolean z10) {
        this.f7479n.r(z10);
    }

    /* JADX WARN: Type inference failed for: r14v0, types: [T, com.fastretailing.data.uqpay.entity.PayInformation] */
    @Override // cl.a
    public final void t1(@NotNull String url, boolean z10, boolean z11) {
        boolean z12;
        n9.h hVar;
        String str;
        Intrinsics.checkNotNullParameter(url, "url");
        g9.h hVar2 = this.f7481p;
        n9.j q10 = hVar2.f14693a.q();
        ms.y yVar = new ms.y();
        if (q10 == n9.j.ENABLE || q10 == n9.j.DISABLE) {
            h9.q qVar = hVar2.f14693a;
            if (!qVar.f15693c.f20726b) {
                s0 s0Var = qVar.f15698i;
                if (s0Var != null) {
                    SharedPreferences sharedPreferences = s0Var.f15730a;
                    if (sharedPreferences != null) {
                        String string = sharedPreferences.getString("default_card", "");
                        if (string != null && string.length() != 0) {
                            z12 = false;
                        } else {
                            z12 = true;
                        }
                        if (z12) {
                            hVar = new n9.h("", "", "");
                        } else {
                            Object d5 = new jh.h().d(n9.h.class, string);
                            Intrinsics.checkNotNullExpressionValue(d5, "fromJson(...)");
                            hVar = (n9.h) d5;
                        }
                        if (a.f7491a[q10.ordinal()] == 1) {
                            str = "ENABLED";
                        } else {
                            str = "TEMPORARILY_DISABLED";
                        }
                        yVar.f23716a = new PayInformation(str, qVar.o(), hVar.b(), hVar.a(), hVar.c());
                    } else {
                        Intrinsics.k("sharedPreferences");
                        throw null;
                    }
                } else {
                    Intrinsics.k("local");
                    throw null;
                }
            }
        }
        ir.k f10 = this.h.f();
        C0091b c0091b = new C0091b(url, z10, z11, yVar);
        f10.getClass();
        ir.i iVar = new ir.i(f10, c0091b);
        Intrinsics.checkNotNullExpressionValue(iVar, "flatMapCompletable(...)");
        o.c resolutionType = o.c.UNDEFINED;
        Intrinsics.checkNotNullParameter(iVar, "<this>");
        Intrinsics.checkNotNullParameter(resolutionType, "resolutionType");
        o.a aVar = o.a.DEFAULT;
        dr.s o10 = iVar.k(this.f14801b).o(this.f14800a);
        gk.i iVar2 = new gk.i(this);
        a.i iVar3 = ar.a.f6229d;
        a.h hVar3 = ar.a.f6228c;
        dr.p l10 = o10.h(iVar2, iVar3, hVar3, hVar3).g(new gk.j(this, aVar, null, resolutionType)).l();
        cr.f fVar = new cr.f(new c8.q(this, 6));
        l10.b(fVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
        or.a.a(fVar, this.f14805f);
    }

    @Override // cl.a
    @NotNull
    public final ir.p v2() {
        ir.p g4 = wq.p.f(this.f7476k.a()).k(this.f14800a).g(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(g4, "observeOn(...)");
        return g4;
    }

    @Override // cl.a
    public final boolean w() {
        return this.f7479n.w();
    }
}
