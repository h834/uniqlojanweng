package dm;

import an.i1;
import an.o1;
import ar.a;
import com.fastretailing.data.common.entity.SPAResponseT;
import em.e;
import em.g;
import gk.o;
import hr.h0;
import hr.j0;
import hr.s0;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.q0;

/* compiled from: ProductSearchUseCaseImpl.kt */
/* loaded from: classes2.dex */
public final class h extends gk.a implements dm.b {

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> f12024g;

    @NotNull
    public final d8.a<em.h> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final s8.a<zm.a> f12025i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final q8.a f12026j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final y7.a f12027k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final l8.a<ek.l> f12028l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final q8.w f12029m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final tr.a<Pair<Boolean, em.e>> f12030n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final xq.a f12031o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final tr.b<zm.a> f12032p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f12033q;

    /* compiled from: ProductSearchUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class a<T> implements yq.e {
        public a() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            o.a b9;
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            b9 = gk.p.b(it, o.a.DEFAULT);
            o.a aVar = o.a.ACCESS_RESTRICTION;
            h hVar = h.this;
            if (b9 == aVar) {
                hVar.C5(new gk.o(it, null, aVar, null, null, 26));
            } else {
                hVar.C5(new gk.o(it, null, o.a.OFFLINE, new dm.g(hVar), o.c.RETRY, 2));
            }
            hVar.E5();
        }
    }

    /* compiled from: ProductSearchUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class b<T> implements yq.e {
        public b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            zm.a it = (zm.a) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            h.this.f12032p.c(it);
        }
    }

    /* compiled from: ProductSearchUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            h.this.f12032p.onError(it);
        }
    }

    /* compiled from: ProductSearchUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<Exception, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Exception exc) {
            Exception it = exc;
            Intrinsics.checkNotNullParameter(it, "it");
            h.this.f12032p.onError(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductSearchUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class e<T> implements yq.e {
        public e() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xq.b it = (xq.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            h.this.D5();
        }
    }

    /* compiled from: ProductSearchUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class f<T> implements yq.k {

        /* renamed from: a, reason: collision with root package name */
        public static final f<T> f12039a = new f<>();

        @Override // yq.k
        public final boolean test(Object obj) {
            return !((Boolean) obj).booleanValue();
        }
    }

    /* compiled from: ProductSearchUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class g<T, R> implements yq.j {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ String f12041b;

        public g(String str) {
            this.f12041b = str;
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            ((Boolean) obj).booleanValue();
            h hVar = h.this;
            ir.n x10 = hVar.f12025i.x();
            zm.a aVar = new zm.a(null, null, null, null, 0, null, -1);
            x10.getClass();
            ir.h hVar2 = new ir.h(new ir.r(x10, null, aVar), new dm.f(hVar, this.f12041b));
            Intrinsics.checkNotNullExpressionValue(hVar2, "flatMap(...)");
            return hVar2;
        }
    }

    /* compiled from: ProductSearchUseCaseImpl.kt */
    /* renamed from: dm.h$h, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0163h<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final C0163h<T, R> f12042a = new C0163h<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            Throwable error = (Throwable) obj;
            Intrinsics.checkNotNullParameter(error, "error");
            vt.a.f33658a.a(androidx.activity.b.e("fetchKeyWordSuggestion error : ", error), new Object[0]);
            return hr.q.f16424a;
        }
    }

    /* compiled from: ProductSearchUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function1<em.e, Unit> {
        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(em.e eVar) {
            boolean z10;
            boolean z11;
            em.e it = eVar;
            Intrinsics.checkNotNullParameter(it, "it");
            List<e.d> list = it.f13291b;
            boolean z12 = false;
            if (list != null && !list.isEmpty()) {
                z10 = false;
            } else {
                z10 = true;
            }
            h hVar = h.this;
            if (z10) {
                List<e.b> list2 = it.f13292c;
                if (list2 != null && !list2.isEmpty()) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (z11) {
                    List<e.a> list3 = it.f13293d;
                    if (list3 == null || list3.isEmpty()) {
                        z12 = true;
                    }
                    if (z12) {
                        hVar.f12030n.c(new Pair<>(Boolean.FALSE, it));
                        hVar.E5();
                        return Unit.f21786a;
                    }
                }
            }
            hVar.f12030n.c(new Pair<>(Boolean.TRUE, it));
            hVar.E5();
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductSearchUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class j<T> implements yq.e {
        public j() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            boolean booleanValue = ((Boolean) obj).booleanValue();
            h hVar = h.this;
            if (booleanValue) {
                hVar.D5();
            } else {
                hVar.E5();
            }
        }
    }

    /* compiled from: ProductSearchUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class k<T> implements yq.k {

        /* renamed from: a, reason: collision with root package name */
        public static final k<T> f12045a = new k<>();

        @Override // yq.k
        public final boolean test(Object obj) {
            return !((Boolean) obj).booleanValue();
        }
    }

    /* compiled from: ProductSearchUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class l<T, R> implements yq.j {
        public l() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            ((Boolean) obj).booleanValue();
            h hVar = h.this;
            ir.k D = hVar.f12024g.D();
            dm.j jVar = new dm.j(hVar);
            D.getClass();
            ir.s sVar = new ir.s(new ir.d(D, jVar), dm.k.f12052a);
            Intrinsics.checkNotNullExpressionValue(sVar, "onErrorResumeNext(...)");
            return sVar;
        }
    }

    /* compiled from: ProductSearchUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class m<T> implements yq.e {
        public m() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            xq.b it = (xq.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            h.this.D5();
        }
    }

    /* compiled from: ProductSearchUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class n<T> implements yq.e {
        public n() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Throwable it = (Throwable) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            h.this.E5();
        }
    }

    /* compiled from: ProductSearchUseCaseImpl.kt */
    /* loaded from: classes2.dex */
    public static final class o extends ms.j implements Function1<Boolean, Unit> {
        public o() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean isLoading = bool;
            Intrinsics.checkNotNullParameter(isLoading, "isLoading");
            boolean booleanValue = isLoading.booleanValue();
            h hVar = h.this;
            if (booleanValue) {
                hVar.D5();
            } else {
                hVar.E5();
            }
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@NotNull wq.o subscribeOnScheduler, @NotNull wq.o observeOnScheduler, @NotNull i1 networkStateObserver, @NotNull r8.a<xl.y, cm.a, tm.a, em.j, em.e, em.f, q0, am.f, xj.a, ul.b, xl.t, xl.r, xl.f> productDataManager, @NotNull d8.a<em.h> queryHistoryDataManager, @NotNull s8.a<zm.a> remoteConfigDataManager, @NotNull q8.a accountPreferences, @NotNull y7.a cookieDataManager, @NotNull l8.a<ek.l> cmsERDataManager, @NotNull q8.w commonPreferencesDataManager) {
        super(subscribeOnScheduler, observeOnScheduler, networkStateObserver);
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(networkStateObserver, "networkStateObserver");
        Intrinsics.checkNotNullParameter(productDataManager, "productDataManager");
        Intrinsics.checkNotNullParameter(queryHistoryDataManager, "queryHistoryDataManager");
        Intrinsics.checkNotNullParameter(remoteConfigDataManager, "remoteConfigDataManager");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(cookieDataManager, "cookieDataManager");
        Intrinsics.checkNotNullParameter(cmsERDataManager, "cmsERDataManager");
        Intrinsics.checkNotNullParameter(commonPreferencesDataManager, "commonPreferencesDataManager");
        this.f12024g = productDataManager;
        this.h = queryHistoryDataManager;
        this.f12025i = remoteConfigDataManager;
        this.f12026j = accountPreferences;
        this.f12027k = cookieDataManager;
        this.f12028l = cmsERDataManager;
        this.f12029m = commonPreferencesDataManager;
        tr.a<Pair<Boolean, em.e>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f12030n = D;
        this.f12031o = new xq.a();
        this.f12032p = androidx.activity.b.l("create(...)");
        this.f12033q = androidx.activity.b.l("create(...)");
    }

    @Override // dm.b
    public final void A0() {
        s0 x10 = this.f12028l.A0().r(this.f14801b).x(this.f14800a);
        m mVar = new m();
        a.h hVar = ar.a.f6228c;
        hr.l lVar = new hr.l(new hr.m(x10, mVar, hVar), ar.a.f6229d, new n(), hVar);
        Intrinsics.checkNotNullExpressionValue(lVar, "doOnError(...)");
        or.a.a(or.c.h(lVar, null, null, new o(), 3), this.f12031o);
    }

    @Override // dm.b
    public final void B(int i10) {
        xq.b m4 = this.f12024g.B(i10).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // dm.b
    public final void B5(int i10) {
        xq.b m4 = this.f12024g.g(i10).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // dm.b
    public final void H4(@NotNull em.g history) {
        Integer num;
        String str;
        Integer num2;
        String str2;
        Integer num3;
        String str3;
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(history, "history");
        d8.a<em.h> aVar = this.h;
        int value = history.f13322b.getValue();
        String str6 = history.f13323c;
        String str7 = history.f13324d;
        g.a aVar2 = history.f13326f;
        if (aVar2 != null) {
            num = aVar2.f13332a;
        } else {
            num = null;
        }
        if (aVar2 != null) {
            str = aVar2.f13333b;
        } else {
            str = null;
        }
        g.a aVar3 = history.f13327g;
        if (aVar3 != null) {
            num2 = aVar3.f13332a;
        } else {
            num2 = null;
        }
        if (aVar3 != null) {
            str2 = aVar3.f13333b;
        } else {
            str2 = null;
        }
        g.a aVar4 = history.h;
        if (aVar4 != null) {
            num3 = aVar4.f13332a;
        } else {
            num3 = null;
        }
        if (aVar4 != null) {
            str3 = aVar4.f13333b;
        } else {
            str3 = null;
        }
        int i10 = history.f13328i;
        if (aVar2 != null) {
            str4 = aVar2.f13334c;
        } else {
            str4 = null;
        }
        if (aVar3 != null) {
            str5 = aVar3.f13334c;
        } else {
            str5 = null;
        }
        gk.a.G5(this, aVar.v0(value, str6, str7, num, str, num2, str2, num3, str3, i10, str4, str5), null, 3);
    }

    @Override // dm.b
    @NotNull
    public final hr.a0 N() {
        tr.b<zm.a> bVar = this.f12032p;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // dm.b
    public final void R(long j10) {
        gk.a.G5(this, this.h.R(j10), null, 3);
    }

    @Override // dm.b
    @NotNull
    public final hr.a0 S3() {
        tr.b<o1> bVar = this.f12033q;
        return androidx.activity.b.b(bVar, bVar, "hide(...)");
    }

    @Override // dm.b
    @NotNull
    public final wq.j<ek.l> T1() {
        return this.f12028l.c();
    }

    @Override // dm.b
    @NotNull
    public final ir.s W2() {
        wq.p<SPAResponseT<com.fastretailing.data.product.entity.local.o>> A = this.f12024g.A();
        dm.m mVar = new dm.m(this);
        A.getClass();
        ir.s sVar = new ir.s(new ir.d(A, mVar), a7.g.f346d);
        Intrinsics.checkNotNullExpressionValue(sVar, "onErrorResumeNext(...)");
        return sVar;
    }

    @Override // dm.b
    @NotNull
    public final String a() {
        return this.f12029m.a();
    }

    @Override // dm.b
    @NotNull
    public final wq.j<Integer> b() {
        return this.f12024g.b();
    }

    @Override // dm.b
    @NotNull
    public final wq.j<em.j> b0() {
        hr.x xVar = new hr.x(new hr.s(new hr.l(this.f12024g.G().r(this.f14801b).x(this.f14800a), new j(), ar.a.f6229d, ar.a.f6228c), k.f12045a), new l());
        Intrinsics.checkNotNullExpressionValue(xVar, "flatMapSingle(...)");
        return xVar;
    }

    @Override // gk.a, gk.d0
    public final void dispose() {
        super.dispose();
        this.f12031o.d();
    }

    @Override // dm.b
    public final void g(int i10) {
        xq.b m4 = this.f12029m.F0(i10, true).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, this.f14805f);
    }

    @Override // dm.b
    @NotNull
    public final wq.j<Integer> g0() {
        return this.f12024g.g0();
    }

    @Override // dm.b
    @NotNull
    public final h0 k4() {
        h0 r10 = this.h.w0().x(this.f14800a).r(this.f14801b);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        return r10;
    }

    @Override // dm.b
    @NotNull
    public final hr.a0 r2() {
        tr.a<Pair<Boolean, em.e>> aVar = this.f12030n;
        return a2.p.g(aVar, aVar, "hide(...)");
    }

    @Override // dm.b
    @NotNull
    public final wq.p<Integer> u() {
        return this.f12024g.u();
    }

    @Override // dm.b
    public final void u0() {
        gk.a.G5(this, this.h.u0(), null, 3);
    }

    @Override // dm.b
    public final void v0() {
        dr.p l10 = this.f12028l.v0().g(new a()).l();
        Intrinsics.checkNotNullExpressionValue(l10, "onErrorComplete(...)");
        gk.a.G5(this, l10, null, 3);
    }

    @Override // dm.b
    public final void x() {
        s8.a<zm.a> aVar = this.f12025i;
        ir.n x10 = aVar.x();
        b bVar = new b();
        x10.getClass();
        dr.j jVar = new dr.j(new ir.d(new ir.f(x10, bVar), new c()));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        gk.a.G5(this, jVar, null, 3);
        or.a.a(or.c.h(aVar.a(), null, null, new d(), 3), this.f14805f);
    }

    @Override // dm.b
    public final void y5(@NotNull String text) {
        boolean z10;
        Intrinsics.checkNotNullParameter(text, "text");
        xq.a aVar = this.f12031o;
        aVar.d();
        if (text.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            this.f12030n.c(new Pair<>(Boolean.FALSE, new em.e(zr.b0.f39229a, null, null, null)));
        } else {
            j0 j0Var = new j0(new hr.x(new hr.s(new hr.m(this.f12024g.G().r(this.f14801b).x(this.f14800a), new e(), ar.a.f6228c), f.f12039a), new g(text)), C0163h.f12042a);
            Intrinsics.checkNotNullExpressionValue(j0Var, "onErrorResumeNext(...)");
            or.a.a(or.c.h(j0Var, null, null, new i(), 3), aVar);
        }
    }
}
