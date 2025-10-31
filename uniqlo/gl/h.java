package gl;

import an.a0;
import an.i1;
import an.j1;
import an.s1;
import ar.a;
import gl.c;
import gl.j;
import hr.i0;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import lj.l0;
import org.jetbrains.annotations.NotNull;
import q8.a1;
import sk.w;

/* compiled from: MemberUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class h extends gk.a implements d {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final a8.f f14878g;

    @NotNull
    public final z7.a<kk.a, Integer, ik.a> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final s7.a<w, hl.h, bk.a, hl.a, hl.d> f14879i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final q8.w f14880j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final q8.b f14881k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final a0 f14882l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final tr.b<String> f14883m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull a8.f devicesDataManager, @NotNull z7.a<kk.a, Integer, ik.a> couponDataManager, @NotNull s7.a<w, hl.h, bk.a, hl.a, hl.d> cmsDataManager, @NotNull q8.w commonPreferencesDataManager, @NotNull q8.b accountPreferencesDataManager, @NotNull a0 featureFlagsConfiguration) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(devicesDataManager, "devicesDataManager");
        Intrinsics.checkNotNullParameter(couponDataManager, "couponDataManager");
        Intrinsics.checkNotNullParameter(cmsDataManager, "cmsDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        Intrinsics.checkNotNullParameter(accountPreferencesDataManager, "accountPreferencesDataManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        this.f14878g = devicesDataManager;
        this.h = couponDataManager;
        this.f14879i = cmsDataManager;
        this.f14880j = commonPreferencesDataManager;
        this.f14881k = accountPreferencesDataManager;
        this.f14882l = featureFlagsConfiguration;
        this.f14883m = androidx.activity.b.l("create(...)");
        Intrinsics.checkNotNullExpressionValue(new tr.b(), "create(...)");
    }

    @Override // gl.d
    public final void J2() {
        xq.b m4 = this.h.d(Boolean.TRUE, true).k(this.f14801b).o(this.f14800a).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // gl.d
    @NotNull
    public final wq.j<Integer> L4() {
        return this.h.b();
    }

    @Override // gl.d
    public final void N4() {
        xq.b m4 = this.f14879i.z0().k(this.f14801b).o(this.f14800a).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // gl.d
    @NotNull
    public final List<c> R3() {
        List<c> list;
        c.a aVar = c.Companion;
        a0 a0Var = this.f14882l;
        boolean z10 = a0Var instanceof j1;
        boolean b02 = a0Var.b0();
        boolean K = a0Var.K();
        boolean D0 = a0Var.D0();
        boolean E0 = a0Var.E0();
        boolean X = a0Var.X();
        aVar.getClass();
        if (z10) {
            list = c.PLSTMenuList;
            return list;
        }
        ArrayList arrayList = new ArrayList();
        if (b02) {
            arrayList.add(c.STORE_LOCATOR);
        }
        a1 a1Var = ac.g.f451b;
        if (a1Var != null) {
            if (l0.a(a1Var) == s1.JP) {
                arrayList.add(c.QUESTIONNAIRE);
            }
            if (K) {
                arrayList.add(c.FUN_CONTENTS);
            }
            arrayList.add(c.HOW_TO_USE);
            if (D0) {
                arrayList.add(c.SHOPPING_GUIDE);
            }
            arrayList.add(c.FAQ);
            arrayList.add(c.TERMS_AND_CONDITIONS);
            arrayList.add(c.PRIVACY_POLICY);
            if (E0) {
                arrayList.add(c.SPECIFIED_COMMERCIAL_TRANSACTION);
            }
            if (X) {
                arrayList.add(c.PRIVACY_SETTINGS);
                return arrayList;
            }
            return arrayList;
        }
        Intrinsics.k("regionPreferences");
        throw null;
    }

    @Override // gl.d
    @NotNull
    public final i0 S() {
        wq.j<hl.h> S = this.f14879i.S();
        S.getClass();
        i0 i0Var = new i0(S);
        Intrinsics.checkNotNullExpressionValue(i0Var, "onErrorComplete(...)");
        return i0Var;
    }

    @Override // gl.d
    public final void T0() {
        xq.b m4 = this.f14879i.A0().k(this.f14801b).o(this.f14800a).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // gl.d
    @NotNull
    public final wq.j<String> h0() {
        return this.f14879i.h0();
    }

    @Override // gl.d
    @NotNull
    public final List<c> j3() {
        List<c> list;
        List<c> list2;
        c.a aVar = c.Companion;
        boolean z10 = this.f14882l instanceof j1;
        aVar.getClass();
        if (z10) {
            list2 = c.PLSTIconList;
            return list2;
        }
        list = c.UQIconList;
        return list;
    }

    @Override // gl.d
    public final void k3(j.b bVar) {
        wq.p<String> v4 = this.f14878g.v(false);
        e eVar = new e(this);
        v4.getClass();
        dr.s o10 = new dr.j(new ir.f(v4, eVar)).g(new f(this, bVar)).l().k(this.f14801b).o(this.f14800a);
        g gVar = new g(this);
        a.i iVar = ar.a.f6229d;
        a.h hVar = ar.a.f6228c;
        dr.q h = o10.h(gVar, iVar, hVar, hVar);
        cr.f fVar = new cr.f(new o7.b(this, 9));
        h.b(fVar);
        Intrinsics.checkNotNullExpressionValue(fVar, "subscribe(...)");
        or.a.a(fVar, this.f14805f);
    }

    @Override // gl.d
    public final void n0(@NotNull String ticker) {
        Intrinsics.checkNotNullParameter(ticker, "ticker");
        this.f14879i.n0(ticker);
    }

    @Override // gl.d
    @NotNull
    public final hr.a0 p() {
        tr.b<String> bVar = this.f14883m;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // gl.d
    @NotNull
    public final wq.j<hl.a> t0() {
        return this.f14879i.t0();
    }
}
