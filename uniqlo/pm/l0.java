package pm;

import an.o1;
import java.util.Calendar;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wl.i1;

/* compiled from: StoreListViewModel.kt */
/* loaded from: classes2.dex */
public final class l0 extends rj.a {
    public boolean A;

    @NotNull
    public final h1.n A0;
    public String B;

    @NotNull
    public final h1.n B0;
    public String C;

    @NotNull
    public final tr.b<o1> C0;
    public String D;

    @NotNull
    public final tr.b<o1> D0;
    public String E;

    @NotNull
    public final hr.f0 E0;
    public String F;

    @NotNull
    public final tr.b<qm.g> F0;
    public String G;

    @NotNull
    public final h1.n G0;
    public String H;

    @NotNull
    public final h1.l H0;
    public String I;

    @NotNull
    public final tr.b<o1> I0;
    public boolean J;

    @NotNull
    public final tr.b<o1> J0;

    @NotNull
    public final tr.a<List<qm.g>> K;
    public boolean K0;

    @NotNull
    public final tr.a<Boolean> L;

    @NotNull
    public final tr.a<List<qm.g>> M;
    public qm.g N;

    @NotNull
    public final h1.n O;

    @NotNull
    public final h1.n P;
    public Pair<Double, Double> Q;

    @NotNull
    public final tr.b<Pair<Integer, qm.g>> R;
    public String S;
    public String T;
    public String U;
    public String V;
    public String W;
    public List<String> X;
    public double Y;
    public String Z;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f27651a0;

    /* renamed from: b0, reason: collision with root package name */
    @NotNull
    public String f27652b0;

    /* renamed from: c0, reason: collision with root package name */
    @NotNull
    public String f27653c0;

    /* renamed from: d0, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f27654d0;
    public tj.a e0;

    /* renamed from: f0, reason: collision with root package name */
    public Runnable f27655f0;
    public boolean g0;

    /* renamed from: h0, reason: collision with root package name */
    public boolean f27656h0;

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f27657i0;

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f27658j0;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f27659k0;

    /* renamed from: l0, reason: collision with root package name */
    public q f27660l0;

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public final tr.b<d9.h> f27661m0;

    /* renamed from: n0, reason: collision with root package name */
    @NotNull
    public final h1.n f27662n0;

    /* renamed from: o0, reason: collision with root package name */
    @NotNull
    public final h1.n f27663o0;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final com.uniqlo.ja.catalogue.screen.storelist.a f27664p;

    /* renamed from: p0, reason: collision with root package name */
    @NotNull
    public final h1.n f27665p0;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final il.a f27666q;

    /* renamed from: q0, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f27667q0;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final wl.b0 f27668r;

    /* renamed from: r0, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f27669r0;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final um.a f27670s;

    /* renamed from: s0, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<String, String>> f27671s0;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final Calendar f27672t;

    /* renamed from: t0, reason: collision with root package name */
    @NotNull
    public final tr.b<mm.e> f27673t0;

    @NotNull
    public final hj.a u;

    /* renamed from: u0, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f27674u0;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final hj.j f27675v;

    /* renamed from: v0, reason: collision with root package name */
    @NotNull
    public final tr.b<mm.f> f27676v0;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final an.a0 f27677w;

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public final tr.b<mm.a> f27678w0;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final wq.o f27679x;

    /* renamed from: x0, reason: collision with root package name */
    @NotNull
    public final tr.b<i1.a> f27680x0;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final wq.o f27681y;

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f27682y0;

    /* renamed from: z, reason: collision with root package name */
    public int f27683z;

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final h1.n f27684z0;

    /* compiled from: StoreListViewModel.kt */
    /* loaded from: classes2.dex */
    public static final class a<T, R> implements yq.j {
        public a() {
        }

        @Override // yq.j
        public final Object apply(Object obj) {
            gk.o it = (gk.o) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return l0.this.w(it);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(@NotNull com.uniqlo.ja.catalogue.screen.storelist.a useCase, @NotNull il.a membershipUseCase, @NotNull wl.b0 productUseCase, @NotNull um.a storeSelectionUseCase, @NotNull Calendar calendar, @NotNull hj.a analyticsManager, @NotNull hj.j firebaseAnalyticsManager, @NotNull an.a0 featureFlagsConfiguration, @NotNull qm.c location, @NotNull wq.o observeOnScheduler, @NotNull wq.o subscribeOnScheduler) {
        super(useCase);
        Intrinsics.checkNotNullParameter(useCase, "useCase");
        Intrinsics.checkNotNullParameter(membershipUseCase, "membershipUseCase");
        Intrinsics.checkNotNullParameter(productUseCase, "productUseCase");
        Intrinsics.checkNotNullParameter(storeSelectionUseCase, "storeSelectionUseCase");
        Intrinsics.checkNotNullParameter(calendar, "calendar");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(location, "location");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(subscribeOnScheduler, "subscribeOnScheduler");
        this.f27664p = useCase;
        this.f27666q = membershipUseCase;
        this.f27668r = productUseCase;
        this.f27670s = storeSelectionUseCase;
        this.f27672t = calendar;
        this.u = analyticsManager;
        this.f27675v = firebaseAnalyticsManager;
        this.f27677w = featureFlagsConfiguration;
        this.f27679x = observeOnScheduler;
        this.f27681y = subscribeOnScheduler;
        this.f27683z = -1;
        tr.a<List<qm.g>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.K = D;
        tr.a<Boolean> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.L = D2;
        tr.a<List<qm.g>> D3 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D3, "create(...)");
        this.M = D3;
        this.O = new h1.n(false);
        this.P = new h1.n(false);
        this.R = androidx.activity.b.l("create(...)");
        this.f27652b0 = "";
        this.f27653c0 = "";
        this.f27654d0 = androidx.activity.b.l("create(...)");
        this.f27657i0 = androidx.activity.b.l("create(...)");
        this.f27658j0 = androidx.activity.b.l("create(...)");
        this.f27659k0 = androidx.activity.b.l("create(...)");
        this.f27661m0 = androidx.activity.b.l("create(...)");
        this.f27662n0 = new h1.n(false);
        this.f27663o0 = new h1.n(false);
        this.f27665p0 = new h1.n(false);
        this.f27667q0 = androidx.activity.b.l("create(...)");
        this.f27669r0 = androidx.activity.b.l("create(...)");
        this.f27671s0 = androidx.activity.b.l("create(...)");
        this.f27673t0 = androidx.activity.b.l("create(...)");
        this.f27674u0 = androidx.activity.b.l("create(...)");
        this.f27676v0 = androidx.activity.b.l("create(...)");
        this.f27678w0 = androidx.activity.b.l("create(...)");
        this.f27680x0 = androidx.activity.b.l("create(...)");
        this.f27682y0 = new h1.o<>("");
        this.f27684z0 = new h1.n(false);
        this.A0 = new h1.n(false);
        this.B0 = new h1.n(false);
        this.C0 = androidx.activity.b.l("create(...)");
        this.D0 = androidx.activity.b.l("create(...)");
        hr.a0 O3 = useCase.O3();
        a aVar = new a();
        O3.getClass();
        hr.f0 f0Var = new hr.f0(O3, aVar);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        this.E0 = f0Var;
        this.F0 = androidx.activity.b.l("create(...)");
        this.G0 = new h1.n(false);
        this.H0 = new h1.l();
        this.I0 = androidx.activity.b.l("create(...)");
        this.J0 = androidx.activity.b.l("create(...)");
    }

    public final void A(@NotNull qm.g item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.N = item;
        gk.l lVar = item.f28578m;
        gk.l lVar2 = gk.l.RECOMMEND;
        String str = item.f28576k;
        if (lVar == lVar2) {
            hj.a.b(this.u, "FindInStore", "Click_StoreInventory", "Recommend", 1L, z(), null, null, null, null, null, null, null, null, null, 130992);
            hj.j.t(this.f27675v, "find_in_store", "click_store_inventory", "recommend", null, null, null, lj.o0.l(str), z(), null, null, null, null, null, null, null, null, null, null, null, 1048248);
        } else if (this.f27656h0) {
            hj.a.b(this.u, "FindInStore", "Click_StoreInventory", "Keyword", 1L, z(), null, null, null, null, null, null, null, null, null, 130992);
            hj.j.t(this.f27675v, "find_in_store", "click_store_inventory", "keyword", null, null, null, lj.o0.l(str), z(), null, null, null, null, null, null, null, null, null, null, null, 1048248);
        } else {
            hj.a.b(this.u, "FindInStore", "Click_StoreInventory", "Geo", 1L, z(), null, null, null, null, null, null, null, null, null, 130992);
            hj.j.t(this.f27675v, "find_in_store", "click_store_inventory", "geo", null, null, null, lj.o0.l(str), z(), null, null, null, null, null, null, null, null, null, null, null, 1048248);
        }
        if (this.g0) {
            x();
        } else {
            this.f27669r0.c(o1.f1589a);
        }
    }

    public final void B(@NotNull String storeId) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        if (!this.J) {
            hj.j.t(this.f27675v, "floor_map", "display_floor_map", "search_in_other_stores", null, null, null, Long.valueOf(Long.parseLong(storeId)), null, null, null, null, null, null, null, null, null, null, null, null, 1048504);
            this.J = true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x000f, code lost:
    
        if (r1.f31711c == true) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void x() {
        boolean z10;
        n1.g gVar = new n1.g(this, 22);
        tj.a aVar = this.e0;
        if (aVar != null) {
            z10 = true;
        }
        z10 = false;
        if (z10) {
            gVar.run();
            return;
        }
        vt.a.f33658a.a("fetchBasket is executed without linkage", new Object[0]);
        this.f27655f0 = gVar;
        this.f27680x0.c(i1.a.STORE_INVENTORY_PURCHASE);
    }

    public final void y(String str) {
        String str2;
        gk.y yVar;
        String str3;
        gk.b0 b0Var;
        gk.b0 b0Var2;
        String str4;
        List<gk.a0> list;
        boolean z10;
        Integer valueOf;
        List<gk.z> list2;
        String z11;
        q qVar;
        gk.y yVar2;
        String num;
        String str5;
        String obj;
        if (str != null) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.V = str;
        }
        q qVar2 = this.f27660l0;
        String str6 = null;
        if (qVar2 != null && (str5 = qVar2.f27707b) != null && (obj = kotlin.text.r.S(str5).toString()) != null) {
            str2 = lj.o0.i(obj);
        } else {
            str2 = null;
        }
        q qVar3 = this.f27660l0;
        if (qVar3 != null) {
            yVar = qVar3.f27708c;
        } else {
            yVar = null;
        }
        if (!Intrinsics.a(yVar, gk.y.f14869d) && (qVar = this.f27660l0) != null && (yVar2 = qVar.f27708c) != null && (num = Integer.valueOf(yVar2.f14871a).toString()) != null) {
            str3 = lj.o0.i(num);
        } else {
            str3 = null;
        }
        q qVar4 = this.f27660l0;
        if (qVar4 != null) {
            b0Var = qVar4.f27709d;
        } else {
            b0Var = null;
        }
        if (b0Var != gk.b0.NORMAL && qVar4 != null) {
            b0Var2 = qVar4.f27709d;
        } else {
            b0Var2 = null;
        }
        if (qVar4 != null && (list2 = qVar4.f27710e) != null && (z11 = zr.z.z(list2, ",", null, null, n0.f27691a, 30)) != null) {
            str4 = lj.o0.i(z11);
        } else {
            str4 = null;
        }
        q qVar5 = this.f27660l0;
        if (qVar5 != null) {
            list = qVar5.f27711f;
        } else {
            list = null;
        }
        List<gk.a0> list3 = list;
        if (list3 != null && !list3.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            valueOf = null;
        } else {
            valueOf = Integer.valueOf(gk.a0.TRUE.getRawValue());
        }
        q qVar6 = this.f27660l0;
        if (qVar6 != null) {
            this.O.s(qVar6.a());
        }
        this.f27656h0 = lj.o0.f(str2);
        com.uniqlo.ja.catalogue.screen.storelist.a aVar = this.f27664p;
        if (this.f27677w.a0()) {
            str6 = z();
        }
        aVar.a4("key_search_stores", str, str6, str2, str3, b0Var2, str4, valueOf);
    }

    @NotNull
    public final String z() {
        String str = this.U;
        if (str != null) {
            return str;
        }
        Intrinsics.k("skuL2Id");
        throw null;
    }
}
