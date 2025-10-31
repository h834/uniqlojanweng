package zl;

import am.e;
import android.os.Parcelable;
import android.view.View;
import android.widget.TextView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteButton;
import gk.o;
import hj.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt.a;
import zl.c;

/* compiled from: ProductListViewModel.kt */
/* loaded from: classes2.dex */
public abstract class m1 extends rj.a {

    @NotNull
    public final h1.o<e.c> A;

    @NotNull
    public final tr.b<String> A0;

    @NotNull
    public final h1.o<List<e.a>> B;

    @NotNull
    public final tr.b<Pair<String, String>> B0;

    @NotNull
    public final h1.o<List<e.f>> C;

    @NotNull
    public final tr.b<g0> C0;

    @NotNull
    public final h1.o<List<e.d>> D;

    @NotNull
    public final h1.n D0;

    @NotNull
    public final h1.o<e.h> E;

    @NotNull
    public final h1.n E0;

    @NotNull
    public final h1.o<e.h> F;
    public Parcelable F0;

    @NotNull
    public final h1.o<e.h> G;

    @NotNull
    public final h1.o<gk.w> G0;

    @NotNull
    public final h1.o<List<e.b>> H;
    public Integer H0;

    @NotNull
    public final tr.b<an.o1> I;

    @NotNull
    public final h1.q I0;

    @NotNull
    public final tr.b<an.o1> J;

    @NotNull
    public final h1.q J0;

    @NotNull
    public final h1.n K;

    @NotNull
    public final h1.n K0;

    @NotNull
    public List<e.a> L;

    @NotNull
    public final h1.n L0;
    public List<e.a> M;

    @NotNull
    public final tr.b<Boolean> M0;

    @NotNull
    public final tr.a<Boolean> N;

    @NotNull
    public final h1.n N0;

    @NotNull
    public final tr.a<am.g> O;

    @NotNull
    public final h1.n O0;

    @NotNull
    public final tr.a<Pair<am.g, String>> P;

    @NotNull
    public final h1.o<Boolean> P0;

    @NotNull
    public final h1.o<e.g> Q;

    @NotNull
    public final h1.o<Boolean> Q0;

    @NotNull
    public final tr.a<zl.b> R;

    @NotNull
    public final h1.o<Boolean> R0;

    @NotNull
    public final tr.a<Boolean> S;

    @NotNull
    public final h1.o<Boolean> S0;

    @NotNull
    public final tr.a<em.f> T;

    @NotNull
    public final h1.q T0;

    @NotNull
    public final tr.a<yr.l<em.f, zl.b, am.g>> U;

    @NotNull
    public final h1.o<Map<String, em.c>> U0;

    @NotNull
    public final tr.a<List<m3>> V;

    @NotNull
    public final h1.n V0;
    public Integer W;

    @NotNull
    public final h1.n W0;
    public Integer X;

    @NotNull
    public final h1.o<Integer> X0;
    public Integer Y;

    @NotNull
    public final h1.o<Integer> Y0;

    @NotNull
    public final tr.b<String> Z;

    @NotNull
    public final h1.o<Integer> Z0;

    /* renamed from: a0, reason: collision with root package name */
    public Integer f38749a0;

    /* renamed from: a1, reason: collision with root package name */
    @NotNull
    public final h1.n f38750a1;

    /* renamed from: b0, reason: collision with root package name */
    @NotNull
    public final tr.a<Integer> f38751b0;

    /* renamed from: b1, reason: collision with root package name */
    @NotNull
    public final h1.n f38752b1;

    /* renamed from: c0, reason: collision with root package name */
    @NotNull
    public final tr.b<ek.t> f38753c0;

    /* renamed from: c1, reason: collision with root package name */
    public final boolean f38754c1;

    /* renamed from: d0, reason: collision with root package name */
    public am.e f38755d0;

    /* renamed from: d1, reason: collision with root package name */
    public final boolean f38756d1;
    public Integer e0;

    /* renamed from: e1, reason: collision with root package name */
    @NotNull
    public final tr.b<xl.b0> f38757e1;

    /* renamed from: f0, reason: collision with root package name */
    @NotNull
    public y8.c f38758f0;

    /* renamed from: f1, reason: collision with root package name */
    @NotNull
    public final tr.b<xl.b0> f38759f1;
    public e.c g0;

    /* renamed from: g1, reason: collision with root package name */
    public int f38760g1;

    /* renamed from: h0, reason: collision with root package name */
    public Pair<? extends List<String>, ? extends List<m3>> f38761h0;

    /* renamed from: h1, reason: collision with root package name */
    public String f38762h1;

    /* renamed from: i0, reason: collision with root package name */
    public String f38763i0;

    /* renamed from: i1, reason: collision with root package name */
    @NotNull
    public final h1.n f38764i1;

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<Integer, g0>> f38765j0;

    /* renamed from: j1, reason: collision with root package name */
    @NotNull
    public final h1.o<ek.n0> f38766j1;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<View, g0>> f38767k0;

    /* renamed from: k1, reason: collision with root package name */
    @NotNull
    public final h1.n f38768k1;

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final tr.b<d9.h> f38769l0;

    /* renamed from: l1, reason: collision with root package name */
    public Integer f38770l1;

    /* renamed from: m0, reason: collision with root package name */
    public em.b f38771m0;

    /* renamed from: n0, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f38772n0;

    /* renamed from: o0, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f38773o0;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final i0 f38774p;

    /* renamed from: p0, reason: collision with root package name */
    @NotNull
    public final tr.b<ek.f> f38775p0;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final um.a f38776q;

    /* renamed from: q0, reason: collision with root package name */
    @NotNull
    public final tr.b<em.b> f38777q0;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final mk.c f38778r;

    /* renamed from: r0, reason: collision with root package name */
    @NotNull
    public final tr.b<TextView> f38779r0;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final f3 f38780s;

    /* renamed from: s0, reason: collision with root package name */
    @NotNull
    public final tr.b<TextView> f38781s0;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final hj.a f38782t;

    /* renamed from: t0, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f38783t0;

    @NotNull
    public final hj.j u;

    /* renamed from: u0, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f38784u0;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final hj.d f38785v;

    /* renamed from: v0, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f38786v0;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final an.a0 f38787w;

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f38788w0;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final wq.o f38789x;

    /* renamed from: x0, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f38790x0;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final wq.o f38791y;

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f38792y0;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final h1.o<e.g> f38793z;

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final tr.b<an.o1> f38794z0;

    /* compiled from: ProductListViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<Boolean, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            d9.h mVar;
            Boolean it = bool;
            Intrinsics.checkNotNullParameter(it, "it");
            m1 m1Var = m1.this;
            m1Var.K0.s(it.booleanValue());
            if (!it.booleanValue()) {
                mVar = new d9.l();
            } else {
                mVar = new d9.m();
            }
            m1Var.f38769l0.c(mVar);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<gk.n, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            Integer num;
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            tr.b<d9.h> bVar = m1.this.f38769l0;
            o.a aVar = it.h;
            if (aVar != null) {
                num = Integer.valueOf(aVar.getValue());
            } else {
                num = null;
            }
            bVar.c(new d9.k(num));
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ xl.b0 f38798b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(xl.b0 b0Var) {
            super(0);
            this.f38798b = b0Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            m1.this.f38757e1.c(this.f38798b);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<Long, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Long l10) {
            Long it = l10;
            Intrinsics.checkNotNullParameter(it, "it");
            m1 m1Var = m1.this;
            m1Var.N0.s(true);
            m1Var.O0.s(false);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function0<Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g0 f38800a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(g0 g0Var) {
            super(0);
            this.f38800a = g0Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            a.C0488a c0488a = vt.a.f33658a;
            g0 g0Var = this.f38800a;
            StringBuilder o10 = a0.f.o("Product added to favorites for L1ID ", g0Var.f38617i, " and color code ");
            o10.append(g0Var.f38624w);
            o10.append(" and L2ID ");
            o10.append(g0Var.f38618p);
            c0488a.a(o10.toString(), new Object[0]);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function0<Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g0 f38801a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(g0 g0Var) {
            super(0);
            this.f38801a = g0Var;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            a.C0488a c0488a = vt.a.f33658a;
            g0 g0Var = this.f38801a;
            StringBuilder o10 = a0.f.o("Product added to favorites for L1ID ", g0Var.f38617i, " and color code ");
            o10.append(g0Var.f38624w);
            o10.append(" and L2ID ");
            o10.append(g0Var.f38618p);
            c0488a.a(o10.toString(), new Object[0]);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ g0 f38802a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ boolean f38803b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ am.g f38804c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ int f38805d;

        /* renamed from: e, reason: collision with root package name */
        public final /* synthetic */ m1 f38806e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(g0 g0Var, boolean z10, am.g gVar, int i10, m1 m1Var) {
            super(1);
            this.f38802a = g0Var;
            this.f38803b = z10;
            this.f38804c = gVar;
            this.f38805d = i10;
            this.f38806e = m1Var;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Intrinsics.checkNotNullParameter(th2, "<anonymous parameter 0>");
            g0 a10 = g0.a(this.f38802a, !this.f38803b);
            am.g gVar = this.f38804c;
            List<h0> list = gVar.f1266b;
            int i10 = this.f38805d;
            list.remove(i10);
            gVar.f1266b.add(i10, new h0(a10));
            this.f38806e.O.c(gVar);
            return Unit.f21786a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(@NotNull i0 productListUseCase, @NotNull um.a storeSelectionUseCase, @NotNull mk.c favoriteListUsecase, @NotNull f3 filterManager, @NotNull hj.a analyticsManager, @NotNull hj.j firebaseAnalyticsManager, @NotNull hj.d certonaDataCollectionManager, @NotNull an.a0 featureFlagsConfiguration, @NotNull wq.o observeOnScheduler, @NotNull wq.o computationScheduler) {
        super(productListUseCase);
        Intrinsics.checkNotNullParameter(productListUseCase, "productListUseCase");
        Intrinsics.checkNotNullParameter(storeSelectionUseCase, "storeSelectionUseCase");
        Intrinsics.checkNotNullParameter(favoriteListUsecase, "favoriteListUsecase");
        Intrinsics.checkNotNullParameter(filterManager, "filterManager");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(certonaDataCollectionManager, "certonaDataCollectionManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(computationScheduler, "computationScheduler");
        this.f38774p = productListUseCase;
        this.f38776q = storeSelectionUseCase;
        this.f38778r = favoriteListUsecase;
        this.f38780s = filterManager;
        this.f38782t = analyticsManager;
        this.u = firebaseAnalyticsManager;
        this.f38785v = certonaDataCollectionManager;
        this.f38787w = featureFlagsConfiguration;
        this.f38789x = observeOnScheduler;
        this.f38791y = computationScheduler;
        this.f38793z = new h1.o<>();
        this.A = new h1.o<>();
        zr.b0 b0Var = zr.b0.f39229a;
        this.B = new h1.o<>(b0Var);
        this.C = new h1.o<>(b0Var);
        this.D = new h1.o<>(b0Var);
        this.E = new h1.o<>();
        this.F = new h1.o<>();
        this.G = new h1.o<>();
        this.H = new h1.o<>(b0Var);
        this.I = androidx.activity.b.l("create(...)");
        this.J = androidx.activity.b.l("create(...)");
        this.K = new h1.n(false);
        this.L = b0Var;
        tr.a<Boolean> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.N = D;
        tr.a<am.g> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.O = D2;
        tr.a<Pair<am.g, String>> D3 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D3, "create(...)");
        this.P = D3;
        this.Q = new h1.o<>();
        tr.a<zl.b> D4 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D4, "create(...)");
        this.R = D4;
        tr.a<Boolean> D5 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D5, "create(...)");
        this.S = D5;
        tr.a<em.f> D6 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D6, "create(...)");
        this.T = D6;
        tr.a<yr.l<em.f, zl.b, am.g>> D7 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D7, "create(...)");
        this.U = D7;
        tr.a<List<m3>> D8 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D8, "create(...)");
        this.V = D8;
        new h1.n(false);
        new h1.n(false);
        tr.b<String> bVar = new tr.b<>();
        Intrinsics.checkNotNullExpressionValue(bVar, "create(...)");
        this.Z = bVar;
        tr.a<Integer> E = tr.a.E(0);
        Intrinsics.checkNotNullExpressionValue(E, "createDefault(...)");
        this.f38751b0 = E;
        this.f38753c0 = androidx.activity.b.l("create(...)");
        this.e0 = 0;
        this.f38758f0 = y8.c.O2O;
        this.f38765j0 = androidx.activity.b.l("create(...)");
        this.f38767k0 = androidx.activity.b.l("create(...)");
        this.f38769l0 = androidx.activity.b.l("create(...)");
        this.f38772n0 = androidx.activity.b.l("create(...)");
        this.f38773o0 = androidx.activity.b.l("create(...)");
        this.f38775p0 = androidx.activity.b.l("create(...)");
        this.f38777q0 = androidx.activity.b.l("create(...)");
        this.f38779r0 = androidx.activity.b.l("create(...)");
        this.f38781s0 = androidx.activity.b.l("create(...)");
        this.f38783t0 = androidx.activity.b.l("create(...)");
        this.f38784u0 = androidx.activity.b.l("create(...)");
        this.f38786v0 = androidx.activity.b.l("create(...)");
        this.f38788w0 = androidx.activity.b.l("create(...)");
        this.f38790x0 = androidx.activity.b.l("create(...)");
        this.f38792y0 = androidx.activity.b.l("create(...)");
        this.f38794z0 = androidx.activity.b.l("create(...)");
        this.A0 = androidx.activity.b.l("create(...)");
        Intrinsics.checkNotNullExpressionValue(new tr.b(), "create(...)");
        tr.b<Pair<String, String>> bVar2 = new tr.b<>();
        Intrinsics.checkNotNullExpressionValue(bVar2, "create(...)");
        this.B0 = bVar2;
        this.C0 = androidx.activity.b.l("create(...)");
        this.D0 = new h1.n(true);
        this.E0 = new h1.n(false);
        this.G0 = new h1.o<>(gk.w.RECOMMENDED);
        this.H0 = 0;
        this.I0 = new h1.q(0);
        this.J0 = new h1.q(0);
        this.K0 = new h1.n(true);
        this.L0 = new h1.n(false);
        this.M0 = androidx.activity.b.l("create(...)");
        this.N0 = new h1.n(true);
        this.O0 = new h1.n(false);
        Boolean bool = Boolean.FALSE;
        this.P0 = new h1.o<>(bool);
        this.Q0 = new h1.o<>(bool);
        this.R0 = new h1.o<>(bool);
        this.S0 = new h1.o<>(bool);
        this.T0 = new h1.q(0);
        this.U0 = new h1.o<>();
        this.V0 = new h1.n(false);
        this.W0 = new h1.n(false);
        this.X0 = new h1.o<>(0);
        this.Y0 = new h1.o<>(0);
        this.Z0 = new h1.o<>(0);
        this.f38750a1 = new h1.n(!Intrinsics.a("uq", an.r1.PL.getCode()));
        this.f38752b1 = new h1.n(false);
        featureFlagsConfiguration.I0();
        this.f38754c1 = false;
        this.f38756d1 = featureFlagsConfiguration.g0();
        this.f38757e1 = androidx.activity.b.l("create(...)");
        this.f38759f1 = androidx.activity.b.l("create(...)");
        this.f38764i1 = new h1.n(true);
        this.f38766j1 = new h1.o<>();
        this.f38768k1 = new h1.n(false);
        hr.h0 r10 = productListUseCase.j4().r(observeOnScheduler);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, null, null, new a(), 3), this.f29715i);
        hr.h0 r11 = s().r(observeOnScheduler);
        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
        or.a.a(or.c.h(r11, null, null, new b(), 3), this.f29715i);
    }

    public static void H(m1 m1Var, h1.n nVar, y8.c cVar, int i10) {
        h1.n showSearchResult;
        y8.c storeSelectionScenario;
        v vVar;
        gk.w wVar;
        boolean z10;
        if ((i10 & 1) != 0) {
            showSearchResult = new h1.n(true);
        } else {
            showSearchResult = nVar;
        }
        if ((i10 & 2) != 0) {
            storeSelectionScenario = y8.c.O2O;
        } else {
            storeSelectionScenario = cVar;
        }
        Intrinsics.checkNotNullParameter(showSearchResult, "showSearchResult");
        Intrinsics.checkNotNullParameter(storeSelectionScenario, "storeSelectionScenario");
        tr.a<em.f> source1 = m1Var.T;
        Intrinsics.checkNotNullParameter(source1, "source1");
        tr.a<Boolean> source2 = m1Var.S;
        Intrinsics.checkNotNullParameter(source2, "source2");
        wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
        Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
        wq.o oVar = m1Var.f38789x;
        hr.h0 r10 = f10.r(oVar);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        cr.k h = or.c.h(r10, null, null, new u1(m1Var), 3);
        xq.a aVar = m1Var.f29715i;
        or.a.a(h, aVar);
        Intrinsics.checkNotNullParameter(source1, "source1");
        tr.a<zl.b> source22 = m1Var.R;
        Intrinsics.checkNotNullParameter(source22, "source2");
        tr.a<am.g> source3 = m1Var.O;
        Intrinsics.checkNotNullParameter(source3, "source3");
        wq.j e10 = wq.j.e(source1, source22, source3, mp.t.f23569n0);
        Intrinsics.checkNotNullExpressionValue(e10, "Observable.combineLatest… -> Triple(t1, t2, t3) })");
        hr.h0 r11 = e10.r(oVar);
        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
        or.a.a(or.c.h(r11, null, null, new v1(m1Var), 3), aVar);
        e.c C = m1Var.C();
        m1Var.g0 = C;
        if (C != null) {
            m1Var.A.s(C);
        }
        Integer num = m1Var.f38749a0;
        f3 f3Var = m1Var.f38780s;
        f3Var.getClass();
        if (num == null) {
            vVar = null;
        } else {
            vVar = (v) f3.f38606c.get(num);
        }
        List<e.a> list = (List) f3.f38607d.get(num);
        if (list != null) {
            m1Var.L = list;
        }
        if (vVar != null) {
            m1Var.P0.s(vVar.f38966g);
            m1Var.S0.s(vVar.h);
            m1Var.R0.s(vVar.f38967i);
            m1Var.Q0.s(vVar.f38968j);
            m1Var.C.s(vVar.f38960a);
            m1Var.B.s(vVar.f38961b);
            m1Var.D.s(vVar.f38962c);
            m1Var.H.s(vVar.f38963d);
            Integer num2 = vVar.f38965f;
            if (num2 != null) {
                int intValue = num2.intValue();
                gk.w.Companion.getClass();
                gk.w[] values = gk.w.values();
                int length = values.length;
                int i11 = 0;
                while (true) {
                    if (i11 < length) {
                        wVar = values[i11];
                        if (wVar.getValue() == intValue) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            break;
                        } else {
                            i11++;
                        }
                    } else {
                        wVar = null;
                        break;
                    }
                }
                m1Var.G0.s(wVar);
            }
            m1Var.L0.s(m1Var.J());
            m1Var.f38755d0 = vVar.f38964e;
        }
        xq.b v4 = f3Var.f38608a.j().r(oVar).v(new w1(m1Var), ar.a.f6230e, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
        or.a.a(v4, aVar);
        hr.h0 r12 = m1Var.f38776q.X2().r(oVar);
        Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
        or.a.a(or.c.h(r12, null, null, new x1(showSearchResult, m1Var), 3), aVar);
    }

    @NotNull
    public static ArrayList Y(@NotNull am.f model) {
        String str;
        String str2;
        String str3;
        int i10;
        float f10;
        List<xl.g0> list;
        String str4;
        String str5;
        String str6;
        Intrinsics.checkNotNullParameter(model, "model");
        ArrayList b9 = model.b();
        ArrayList arrayList = new ArrayList(zr.q.i(b9));
        Iterator it = b9.iterator();
        while (it.hasNext()) {
            am.c cVar = (am.c) it.next();
            String str7 = cVar.f1209a;
            if (str7 == null) {
                str = "";
            } else {
                str = str7;
            }
            String str8 = cVar.f1212d;
            if (str8 == null) {
                str2 = "";
            } else {
                str2 = str8;
            }
            float f11 = cVar.f1210b;
            boolean z10 = cVar.f1211c;
            String str9 = cVar.f1213e;
            if (str9 == null) {
                str3 = "";
            } else {
                str3 = str9;
            }
            String str10 = cVar.f1214f;
            String str11 = cVar.f1215g;
            String str12 = cVar.h;
            List<String> list2 = cVar.f1216i;
            Integer num = cVar.f1223p;
            if (num != null) {
                i10 = num.intValue();
            } else {
                i10 = 0;
            }
            int i11 = i10;
            String str13 = cVar.f1230x;
            Float f12 = cVar.f1222o;
            if (f12 != null) {
                f10 = f12.floatValue();
            } else {
                f10 = 0.0f;
            }
            float f13 = f10;
            String str14 = cVar.f1217j;
            Iterator it2 = it;
            String str15 = cVar.f1218k;
            String str16 = cVar.f1219l;
            ArrayList arrayList2 = arrayList;
            List<xl.g0> list3 = cVar.f1220m;
            String str17 = null;
            List<am.i> list4 = cVar.f1221n;
            if (list4 != null) {
                list = list3;
                int size = list4.size();
                str4 = str16;
                if (size != 0 && size != 1) {
                    str6 = ag.x.h(((am.i) zr.z.t(list4)).f1270b, "-", ((am.i) zr.z.A(list4)).f1270b);
                } else {
                    am.i iVar = (am.i) zr.z.v(list4);
                    if (iVar != null) {
                        str17 = iVar.f1270b;
                    }
                    if (str17 == null) {
                        str6 = "";
                    } else {
                        str6 = str17;
                    }
                }
                str5 = str6;
            } else {
                list = list3;
                str4 = str16;
                str5 = null;
            }
            arrayList = arrayList2;
            arrayList.add(new h0(new g0(str, str2, f11, z10, str3, str10, str11, str12, list2, i11, str13, f13, str14, str15, str4, list, str5, cVar.f1224q, cVar.f1225r, cVar.f1226s, cVar.f1227t, cVar.u)));
            it = it2;
        }
        return arrayList;
    }

    public static void x(m1 m1Var, boolean z10, boolean z11, Integer num, Integer num2, boolean z12, int i10) {
        Integer num3;
        Integer num4;
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        if ((i10 & 2) != 0) {
            z11 = false;
        }
        if ((i10 & 8) != 0) {
            num = null;
        }
        if ((i10 & 32) != 0) {
            z12 = false;
        }
        m1Var.y(z10, z11, z12, num);
        if (!z11) {
            Integer num5 = m1Var.W;
            xq.a aVar = m1Var.f29715i;
            wq.o oVar = m1Var.f38789x;
            i0 i0Var = m1Var.f38774p;
            if (num5 != null && (num3 = m1Var.X) != null && (num4 = m1Var.Y) != null) {
                ir.p g4 = i0Var.m2(num5, num3, num4).g(oVar);
                Intrinsics.checkNotNullExpressionValue(g4, "observeOn(...)");
                or.a.a(or.c.d(g4, new q1(m1Var), new r1(m1Var)), aVar);
            } else {
                m1Var.T.c(new em.f("", "", "", "", "", ""));
            }
            if (!m1Var.f38787w.M()) {
                m1Var.S.c(Boolean.FALSE);
            } else {
                ir.p g10 = i0Var.f2().g(oVar);
                Intrinsics.checkNotNullExpressionValue(g10, "observeOn(...)");
                or.a.a(or.c.d(g10, new o1(m1Var), new p1(m1Var)), aVar);
            }
            m1Var.R.c(zl.b.f38525b);
        }
    }

    public static /* synthetic */ void z(m1 m1Var, boolean z10, boolean z11, Boolean bool, Boolean bool2, Integer num, Boolean bool3, int i10) {
        if ((i10 & 1) != 0) {
            z10 = false;
        }
        m1Var.y(z10, z11, false, null);
    }

    public final List<String> A() {
        List<e.a> list = this.B.f15070b;
        if (list != null) {
            List<e.a> list2 = list;
            ArrayList arrayList = new ArrayList(zr.q.i(list2));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((e.a) it.next()).f1245e);
            }
            return (List) lj.h.d(arrayList);
        }
        return null;
    }

    public final List<String> B() {
        List<e.a> list = this.B.f15070b;
        if (list != null) {
            List<e.a> list2 = list;
            ArrayList arrayList = new ArrayList(zr.q.i(list2));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((e.a) it.next()).f1241a);
            }
            return (List) lj.h.d(arrayList);
        }
        return null;
    }

    public final e.c C() {
        this.f38780s.getClass();
        Integer num = f3.f38605b;
        if (num != null) {
            int intValue = num.intValue();
            if (K()) {
                return e.c.STORE_ONLY;
            }
            e.c.a aVar = e.c.Companion;
            Integer valueOf = Integer.valueOf(intValue);
            aVar.getClass();
            return e.c.a.a(valueOf);
        }
        return null;
    }

    public final List<String> D() {
        List<e.b> list = this.H.f15070b;
        if (list != null) {
            List<e.b> list2 = list;
            ArrayList arrayList = new ArrayList(zr.q.i(list2));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((e.b) it.next()).f1246a);
            }
            return (List) lj.h.d(arrayList);
        }
        return null;
    }

    @NotNull
    public final String E() {
        boolean z10;
        String str = this.f38762h1;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        mk.c cVar = this.f38778r;
        if (z10) {
            this.f38762h1 = cVar.e();
        }
        String str2 = this.f38762h1;
        if (str2 == null) {
            return cVar.e();
        }
        return str2;
    }

    public final String F() {
        boolean z10;
        List<e.d> list = this.D.f15070b;
        if (list != null && !list.isEmpty()) {
            if (list.get(1).f1249b == Float.MAX_VALUE) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return list.get(0).f1249b + "-";
            }
            return list.get(0).f1249b + "-" + list.get(1).f1249b;
        }
        return null;
    }

    public final List<String> G() {
        List<e.f> list = this.C.f15070b;
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                zr.u.l(((e.f) it.next()).f1252a, arrayList);
            }
            return (List) lj.h.d(arrayList);
        }
        return null;
    }

    public final boolean I() {
        if (this.f38787w.x() == an.l.V2) {
            return true;
        }
        return false;
    }

    public final boolean J() {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        e.c cVar;
        e.g gVar = this.f38793z.f15070b;
        h1.o<e.c> oVar = this.A;
        if (gVar == null ? oVar.f15070b != e.c.ONLINE_ONLY : !((cVar = oVar.f15070b) != e.c.ONLINE_ONLY && cVar != e.c.STORE_ONLY)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (oVar.f15070b != null && z10) {
            return true;
        }
        List<e.a> list = this.B.f15070b;
        if (list != null && !list.isEmpty()) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            return true;
        }
        List<e.f> list2 = this.C.f15070b;
        if (list2 != null && !list2.isEmpty()) {
            z12 = true;
        } else {
            z12 = false;
        }
        if (z12) {
            return true;
        }
        List<e.b> list3 = this.H.f15070b;
        if (list3 != null && !list3.isEmpty()) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (z13) {
            return true;
        }
        List<e.d> list4 = this.D.f15070b;
        if (list4 != null && !list4.isEmpty()) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (z14 || this.E.f15070b != null || this.F.f15070b != null || this.G.f15070b != null) {
            return true;
        }
        return false;
    }

    public final boolean K() {
        if (this.f38758f0 == y8.c.PERSONALIZED_STORE) {
            return true;
        }
        return false;
    }

    public final void L(@NotNull View view, @NotNull xl.b0 item) {
        FavoriteButton favoriteButton;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(item, "item");
        if (Intrinsics.a(item.h, Boolean.TRUE)) {
            this.f38757e1.c(item);
            return;
        }
        if (view instanceof FavoriteButton) {
            favoriteButton = (FavoriteButton) view;
        } else {
            favoriteButton = null;
        }
        if (favoriteButton != null) {
            favoriteButton.i(new c(item));
        }
    }

    public final void M(@NotNull g0 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (I()) {
            String str = item.f38616f;
            String str2 = item.A;
            if (str2 == null) {
                str2 = "00";
            }
            this.B0.c(new Pair<>(str, str2));
            return;
        }
        am.g F = this.O.F();
        if (F != null) {
            R(F, item);
        }
        Pair<am.g, String> F2 = this.P.F();
        if (F2 != null) {
            R(F2.f21784a, item);
        }
    }

    public final void N(ek.t tVar) {
        if (tVar != null) {
            String str = tVar.f13204a;
            if (!Intrinsics.a(str, "blank")) {
                String str2 = tVar.f13205b;
                if (!Intrinsics.a(str2, "blank")) {
                    hj.j.t(this.u, "cms", "click_cms_content", ag.x.h(str, "_", str2), null, null, null, null, null, null, null, null, null, null, null, null, null, null, "ua_event", null, 786424);
                }
            }
            this.f38753c0.c(tVar);
        }
    }

    public final void O(@NotNull g0 item) {
        List<h0> list;
        Integer valueOf;
        am.g gVar;
        List<h0> list2;
        Intrinsics.checkNotNullParameter(item, "item");
        tr.a<am.g> aVar = this.O;
        int i10 = -1;
        int i11 = 0;
        if (aVar.F() == null) {
            Pair<am.g, String> F = this.P.F();
            if (F != null && (gVar = F.f21784a) != null && (list2 = gVar.f1266b) != null) {
                Iterator<h0> it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (Intrinsics.a(it.next().f38652a, item)) {
                        i10 = i11;
                        break;
                    }
                    i11++;
                }
                valueOf = Integer.valueOf(i10);
            }
            valueOf = null;
        } else {
            am.g F2 = aVar.F();
            if (F2 != null && (list = F2.f1266b) != null) {
                Iterator<h0> it2 = list.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    if (Intrinsics.a(it2.next().f38652a, item)) {
                        i10 = i11;
                        break;
                    }
                    i11++;
                }
                valueOf = Integer.valueOf(i10);
            }
            valueOf = null;
        }
        if (valueOf != null) {
            this.f38765j0.c(new Pair<>(valueOf, item));
        }
        T(item);
    }

    public void P() {
        this.O0.s(true);
        hr.h0 r10 = wq.j.A(1L, TimeUnit.SECONDS, this.f38791y).r(this.f38789x);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, null, null, new d(), 3), this.f29715i);
    }

    public final void Q() {
        this.f38771m0 = null;
        this.K.s(false);
        this.f38783t0.c(an.o1.f1589a);
        this.f38752b1.s(false);
    }

    public final void R(@NotNull am.g data, @NotNull g0 item) {
        int i10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(item, "item");
        boolean z10 = !item.f38627z;
        Iterator<h0> it = data.f1266b.iterator();
        int i11 = 0;
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.a(it.next().f38652a, item)) {
                    i10 = i11;
                    break;
                }
                i11++;
            } else {
                i10 = -1;
                break;
            }
        }
        if (i10 < 0) {
            return;
        }
        g0 a10 = g0.a(item, z10);
        List<h0> list = data.f1266b;
        list.remove(i10);
        list.add(i10, new h0(a10));
        this.O.c(data);
        this.C0.c(a10);
        g gVar = new g(item, z10, data, i10, this);
        xq.a aVar = this.f29715i;
        String str8 = item.f38616f;
        String str9 = item.f38618p;
        if (z10) {
            boolean z11 = this instanceof n;
            if (z11) {
                hj.a aVar2 = this.f38782t;
                if (str9 == null) {
                    str7 = "";
                } else {
                    str7 = str9;
                }
                hj.a.b(aVar2, "Search", "Add_WishlistProduct", null, 0L, str7, null, null, null, null, null, null, null, null, null, 131004);
            } else if (this instanceof zl.c) {
                zl.c cVar = (zl.c) this;
                String str10 = cVar.B1;
                if (str10 != null) {
                    hj.a aVar3 = this.f38782t;
                    if (str9 == null) {
                        str5 = "";
                    } else {
                        str5 = str9;
                    }
                    hj.a.b(aVar3, str10, "Add_WishlistProduct", null, 0L, str5, null, null, null, null, null, null, null, null, null, 131004);
                } else {
                    hj.a aVar4 = cVar.f38782t;
                    if (str9 == null) {
                        str4 = "";
                    } else {
                        str4 = str9;
                    }
                    hj.a.b(aVar4, "ProductCategory", "Add_WishlistProduct", null, 0L, str4, null, null, null, null, null, null, null, null, null, 131004);
                }
            }
            if (z11) {
                W("APPSEARCH", str8, true);
            } else if ((this instanceof zl.c) && ((zl.c) this).f38542z1 == c.b.LIST_FOR_CATEGORY) {
                W("APPCATEGORY", str8, true);
            }
            or.a.a(or.c.f(this.f38774p.F(item.f38616f, item.f38611a, item.f38617i, item.f38624w, null, null, item.f38618p), gVar, new e(item)), aVar);
            if (this instanceof p3) {
                str6 = "sales_ranking";
            } else if (this instanceof t3) {
                str6 = "recently_viewed";
            } else if (this instanceof x3) {
                str6 = "you_may_also_like";
            } else {
                str6 = "search_result";
            }
            String str11 = str6;
            hj.j jVar = this.u;
            String str12 = item.f38617i;
            String str13 = item.f38611a;
            double d5 = item.f38613c;
            hj.j.o(jVar, str12, str13, Double.valueOf(d5), Double.valueOf(d5), str11, item.f38616f, item.f38617i);
            return;
        }
        if (this instanceof n) {
            hj.a aVar5 = this.f38782t;
            if (str9 == null) {
                str3 = "";
            } else {
                str3 = str9;
            }
            hj.a.b(aVar5, "Search", "Delete_WishlistProduct", null, 0L, str3, null, null, null, null, null, null, null, null, null, 131004);
            W("APPSEARCH", str8, false);
        } else if (this instanceof zl.c) {
            zl.c cVar2 = (zl.c) this;
            String str14 = cVar2.B1;
            if (str14 != null) {
                hj.a aVar6 = this.f38782t;
                if (str9 == null) {
                    str2 = "";
                } else {
                    str2 = str9;
                }
                hj.a.b(aVar6, str14, "Delete_WishlistProduct", null, 0L, str2, null, null, null, null, null, null, null, null, null, 131004);
            } else {
                hj.a aVar7 = cVar2.f38782t;
                if (str9 == null) {
                    str = "";
                } else {
                    str = str9;
                }
                hj.a.b(aVar7, "ProductCategory", "Delete_WishlistProduct", null, 0L, str, null, null, null, null, null, null, null, null, null, 131004);
            }
            if (cVar2.f38542z1 == c.b.LIST_FOR_CATEGORY) {
                W("APPCATEGORY", str8, false);
            }
        }
        or.a.a(or.c.f(this.f38774p.G(item.f38617i, item.f38624w, null, null, item.f38618p), gVar, new f(item)), aVar);
    }

    public final void S() {
        e.c C = C();
        if (C != null) {
            this.A.s(C);
        }
        zr.b0 b0Var = zr.b0.f39229a;
        this.B.s(b0Var);
        this.C.s(b0Var);
        this.D.s(b0Var);
        this.H.s(b0Var);
        this.E.s(null);
        this.F.s(null);
        this.G.s(null);
        Integer num = this.f38749a0;
        this.f38780s.getClass();
        if (num != null) {
            int intValue = num.intValue();
            LinkedHashMap linkedHashMap = f3.f38606c;
            v vVar = (v) linkedHashMap.get(Integer.valueOf(intValue));
            if (vVar != null) {
                vVar.f38960a = null;
            }
            v vVar2 = (v) linkedHashMap.get(Integer.valueOf(intValue));
            if (vVar2 != null) {
                vVar2.f38961b = null;
            }
            v vVar3 = (v) linkedHashMap.get(Integer.valueOf(intValue));
            if (vVar3 != null) {
                vVar3.f38962c = null;
            }
            v vVar4 = (v) linkedHashMap.get(Integer.valueOf(intValue));
            if (vVar4 != null) {
                vVar4.f38963d = null;
            }
            v vVar5 = (v) linkedHashMap.get(Integer.valueOf(intValue));
            if (vVar5 != null) {
                vVar5.f38965f = null;
            }
            f3.f38607d.clear();
        }
    }

    public void T(@NotNull g0 item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public final void U(String str, String str2) {
        hj.j.t(this.u, "search_not_found", str, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }

    public void V(@NotNull gk.w sort) {
        Intrinsics.checkNotNullParameter(sort, "sort");
    }

    public final void W(String str, String str2, boolean z10) {
        String str3;
        hj.d dVar = this.f38785v;
        if (z10) {
            str3 = "wishlist_op";
        } else {
            str3 = "wishlistremove_op";
        }
        d.a.a(dVar, str, str3, str2, null, 8);
    }

    public final void X(@NotNull am.f model) {
        e.g gVar;
        Intrinsics.checkNotNullParameter(model, "model");
        if (this.f38755d0 == null) {
            this.f38755d0 = model.f1261d;
        }
        Integer num = this.e0;
        if (num != null && num.intValue() == 0) {
            this.e0 = model.f1259b;
        }
        am.e eVar = model.f1261d;
        if (eVar != null) {
            gVar = eVar.f1233a;
        } else {
            gVar = null;
        }
        this.Q.s(gVar);
        int i10 = 0;
        this.K0.s(false);
        Integer num2 = model.f1259b;
        if (num2 != null) {
            i10 = num2.intValue();
        }
        this.O.c(new am.g(i10, zr.z.O(Y(model))));
    }

    public abstract void y(boolean z10, boolean z11, boolean z12, Integer num);
}
