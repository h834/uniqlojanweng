package rk;

import ak.d;
import an.o1;
import android.app.Application;
import com.fastretailing.data.cms.entity.CmsDataType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Timer;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sk.s1;
import sk.u1;
import zl.g2;
import zl.s2;
import zl.x2;

/* compiled from: HomeViewModel.kt */
/* loaded from: classes2.dex */
public final class u0 extends rj.d {

    @NotNull
    public final g2 A;

    @NotNull
    public final s2 B;

    @NotNull
    public final mk.c C;

    @NotNull
    public final il.a D;

    @NotNull
    public final hj.a E;

    @NotNull
    public final an.a0 F;

    @NotNull
    public final hj.j G;

    @NotNull
    public final hj.d H;

    @NotNull
    public final um.a I;

    @NotNull
    public final vk.b J;
    public boolean K;

    @NotNull
    public List<String> L;
    public boolean M;

    @NotNull
    public final tr.b<o1> N;

    @NotNull
    public final tr.b<Integer> O;

    @NotNull
    public final tr.b<o1> P;

    @NotNull
    public final tr.b<o1> Q;

    @NotNull
    public final tr.b<o1> R;

    @NotNull
    public final tr.b<sk.s0> S;

    @NotNull
    public final tr.b<d9.h> T;

    @NotNull
    public final tr.b<sk.m> U;

    @NotNull
    public final tr.b<o1> V;

    @NotNull
    public final h1.o<Boolean> W;

    @NotNull
    public final h1.o<Boolean> X;

    @NotNull
    public final h1.o<String> Y;

    @NotNull
    public final tr.b<Integer> Z;

    /* renamed from: a0, reason: collision with root package name */
    @NotNull
    public final tr.b<ln.o> f29831a0;

    /* renamed from: b0, reason: collision with root package name */
    @NotNull
    public final tr.b<Pair<String, String>> f29832b0;

    /* renamed from: c0, reason: collision with root package name */
    @NotNull
    public final tr.a<List<sk.x>> f29833c0;

    /* renamed from: d0, reason: collision with root package name */
    public boolean f29834d0;

    @NotNull
    public List<d.c> e0;

    /* renamed from: f0, reason: collision with root package name */
    @NotNull
    public final tr.a<sk.w> f29835f0;

    @NotNull
    public List<sk.t> g0;

    /* renamed from: h0, reason: collision with root package name */
    public String f29836h0;

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public final LinkedHashMap f29837i0;

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final h1.n f29838j0;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final tr.a<List<sk.s0>> f29839k0;

    /* renamed from: l0, reason: collision with root package name */
    public final boolean f29840l0;

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public final h1.n f29841m0;

    /* renamed from: n0, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f29842n0;

    /* renamed from: o0, reason: collision with root package name */
    @NotNull
    public final tr.b<vl.a> f29843o0;

    /* renamed from: p0, reason: collision with root package name */
    @NotNull
    public final tr.a<o1> f29844p0;

    /* renamed from: q0, reason: collision with root package name */
    @NotNull
    public final ArrayList<String> f29845q0;

    /* renamed from: r0, reason: collision with root package name */
    @NotNull
    public final tr.b<Integer> f29846r0;

    /* renamed from: s0, reason: collision with root package name */
    @NotNull
    public final h1.o<String> f29847s0;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final Application f29848x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final l f29849y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final x2 f29850z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(@NotNull Application application, @NotNull l homeUseCase, @NotNull x2 recommendationListUseCase, @NotNull g2 rankingListUseCase, @NotNull s2 recentlyViewedUseCase, @NotNull mk.c favoriteListUseCase, @NotNull il.a membershipUseCase, @NotNull hj.a analyticsManager, @NotNull an.a0 featureFlagsConfiguration, @NotNull hj.j firebaseAnalyticsManager, @NotNull hj.d certonaDataCollectionManager, @NotNull um.a storeSelectionUseCase, @NotNull vk.b iqUseCase) {
        super(homeUseCase, iqUseCase);
        Intrinsics.checkNotNullParameter(application, "application");
        Intrinsics.checkNotNullParameter(homeUseCase, "homeUseCase");
        Intrinsics.checkNotNullParameter(recommendationListUseCase, "recommendationListUseCase");
        Intrinsics.checkNotNullParameter(rankingListUseCase, "rankingListUseCase");
        Intrinsics.checkNotNullParameter(recentlyViewedUseCase, "recentlyViewedUseCase");
        Intrinsics.checkNotNullParameter(favoriteListUseCase, "favoriteListUseCase");
        Intrinsics.checkNotNullParameter(membershipUseCase, "membershipUseCase");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(certonaDataCollectionManager, "certonaDataCollectionManager");
        Intrinsics.checkNotNullParameter(storeSelectionUseCase, "storeSelectionUseCase");
        Intrinsics.checkNotNullParameter(iqUseCase, "iqUseCase");
        this.f29848x = application;
        this.f29849y = homeUseCase;
        this.f29850z = recommendationListUseCase;
        this.A = rankingListUseCase;
        this.B = recentlyViewedUseCase;
        this.C = favoriteListUseCase;
        this.D = membershipUseCase;
        this.E = analyticsManager;
        this.F = featureFlagsConfiguration;
        this.G = firebaseAnalyticsManager;
        this.H = certonaDataCollectionManager;
        this.I = storeSelectionUseCase;
        this.J = iqUseCase;
        zr.b0 b0Var = zr.b0.f39229a;
        this.L = b0Var;
        this.N = androidx.activity.b.l("create(...)");
        this.O = androidx.activity.b.l("create(...)");
        this.P = androidx.activity.b.l("create(...)");
        this.Q = androidx.activity.b.l("create(...)");
        this.R = androidx.activity.b.l("create(...)");
        this.S = androidx.activity.b.l("create(...)");
        this.T = androidx.activity.b.l("create(...)");
        this.U = androidx.activity.b.l("create(...)");
        this.V = androidx.activity.b.l("create(...)");
        Boolean bool = Boolean.FALSE;
        this.W = new h1.o<>(bool);
        this.X = new h1.o<>(bool);
        this.Y = new h1.o<>("");
        this.Z = androidx.activity.b.l("create(...)");
        this.f29831a0 = androidx.activity.b.l("create(...)");
        this.f29832b0 = androidx.activity.b.l("create(...)");
        tr.a<List<sk.x>> D = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D, "create(...)");
        this.f29833c0 = D;
        this.f29834d0 = true;
        this.e0 = b0Var;
        tr.a<sk.w> D2 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D2, "create(...)");
        this.f29835f0 = D2;
        this.g0 = b0Var;
        this.f29837i0 = new LinkedHashMap();
        this.f29838j0 = new h1.n(false);
        tr.a<List<sk.s0>> D3 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D3, "create(...)");
        this.f29839k0 = D3;
        this.f29840l0 = featureFlagsConfiguration.g0();
        this.f29841m0 = new h1.n(false);
        this.f29842n0 = androidx.activity.b.l("create(...)");
        this.f29843o0 = androidx.activity.b.l("create(...)");
        tr.a<o1> D4 = tr.a.D();
        Intrinsics.checkNotNullExpressionValue(D4, "create(...)");
        this.f29844p0 = D4;
        this.f29845q0 = new ArrayList<>();
        this.f29846r0 = androidx.activity.b.l("create(...)");
        this.f29847s0 = new h1.o<>("");
    }

    public static final void G(u0 u0Var, String str, boolean z10, int i10, String str2, String str3, String str4, CmsDataType cmsDataType) {
        u0Var.getClass();
        new Timer().schedule(new z(u0Var, str, z10, i10, str2, str3, str4, cmsDataType), 200L);
    }

    public static final xl.v0 H(u0 u0Var, am.f fVar) {
        int i10;
        String str;
        Float f10;
        String str2;
        String str3;
        String str4;
        u0Var.getClass();
        Integer num = fVar.f1259b;
        if (num != null) {
            i10 = num.intValue();
        } else {
            i10 = 0;
        }
        ArrayList b9 = fVar.b();
        ArrayList arrayList = new ArrayList(zr.q.i(b9));
        Iterator it = b9.iterator();
        while (it.hasNext()) {
            am.c cVar = (am.c) it.next();
            String str5 = cVar.f1209a;
            String str6 = cVar.f1213e;
            String str7 = cVar.f1212d;
            Float valueOf = Float.valueOf(cVar.f1210b);
            String str8 = cVar.f1214f;
            List<xl.g0> list = cVar.f1220m;
            Boolean valueOf2 = Boolean.valueOf(cVar.f1211c);
            Boolean valueOf3 = Boolean.valueOf(cVar.f1224q);
            List<String> list2 = cVar.f1216i;
            String str9 = cVar.f1215g;
            String str10 = cVar.f1219l;
            Iterator it2 = it;
            String str11 = cVar.h;
            int i11 = i10;
            Float f11 = cVar.f1226s;
            String str12 = cVar.f1227t;
            ArrayList arrayList2 = arrayList;
            String str13 = cVar.f1225r;
            Float f12 = cVar.f1222o;
            Integer num2 = cVar.f1223p;
            List<am.i> list3 = cVar.f1221n;
            if (list3 != null) {
                str2 = str10;
                int size = list3.size();
                str = str12;
                if (size != 0 && size != 1) {
                    f10 = f11;
                    str4 = ag.x.h(((am.i) zr.z.t(list3)).f1270b, "-", ((am.i) zr.z.A(list3)).f1270b);
                } else {
                    f10 = f11;
                    am.i iVar = (am.i) zr.z.v(list3);
                    if (iVar != null) {
                        str4 = iVar.f1270b;
                    } else {
                        str4 = null;
                    }
                    if (str4 == null) {
                        str4 = "";
                    }
                }
                if (str4 != null) {
                    str3 = str4;
                    xl.p pVar = new xl.p(str5, str6, str7, valueOf, str8, list, valueOf2, valueOf3, list2, str9, str2, str11, f10, str, str13, f12, num2, list3, str3, cVar.f1217j);
                    h1.n nVar = cVar.f1229w;
                    Intrinsics.checkNotNullParameter(nVar, "<set-?>");
                    pVar.u = nVar;
                    arrayList2.add(pVar);
                    it = it2;
                    arrayList = arrayList2;
                    i10 = i11;
                }
            } else {
                str = str12;
                f10 = f11;
                str2 = str10;
            }
            str3 = "";
            xl.p pVar2 = new xl.p(str5, str6, str7, valueOf, str8, list, valueOf2, valueOf3, list2, str9, str2, str11, f10, str, str13, f12, num2, list3, str3, cVar.f1217j);
            h1.n nVar2 = cVar.f1229w;
            Intrinsics.checkNotNullParameter(nVar2, "<set-?>");
            pVar2.u = nVar2;
            arrayList2.add(pVar2);
            it = it2;
            arrayList = arrayList2;
            i10 = i11;
        }
        return new xl.v0(i10, fVar.f1260c, zr.z.O(arrayList));
    }

    public final xl.v0 I() {
        return new xl.v0(0, null, new ArrayList());
    }

    @NotNull
    public final hr.f0 J() {
        l lVar = this.f29849y;
        wq.j<List<String>> source1 = lVar.L();
        wq.j<Integer> source2 = lVar.b();
        Intrinsics.checkNotNullParameter(source1, "source1");
        Intrinsics.checkNotNullParameter(source2, "source2");
        tr.a<o1> source3 = this.f29844p0;
        Intrinsics.checkNotNullParameter(source3, "source3");
        wq.j e10 = wq.j.e(source1, source2, source3, mp.t.f23569n0);
        Intrinsics.checkNotNullExpressionValue(e10, "Observable.combineLatest… -> Triple(t1, t2, t3) })");
        a0 a0Var = new a0(this);
        e10.getClass();
        hr.f0 f0Var = new hr.f0(e10, a0Var);
        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
        return f0Var;
    }

    public final void K(sk.m mVar) {
        String str;
        if (mVar instanceof u1) {
            str = "you_may_also_like";
        } else if (mVar instanceof s1) {
            str = "sales_ranking";
        } else {
            str = null;
        }
        String str2 = str;
        if (str2 != null) {
            hj.j.t(this.G, str2, "click_view_more", null, null, this.f29847s0.f15070b, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048556);
        }
        if (mVar != null) {
            this.U.c(mVar);
        }
    }

    public final void L() {
        boolean V0 = this.F.V0();
        h1.o<Boolean> oVar = this.f29723q;
        if (V0) {
            Boolean bool = (Boolean) lj.g.a(this.W);
            if (bool != null) {
                boolean booleanValue = bool.booleanValue();
                oVar.s(Boolean.valueOf(booleanValue));
                this.f29724r.c(Boolean.valueOf(booleanValue));
            }
            if (Intrinsics.a(lj.g.a(this.X), Boolean.TRUE)) {
                F((String) lj.g.a(this.Y));
                return;
            } else {
                x();
                return;
            }
        }
        oVar.s(Boolean.FALSE);
        x();
    }
}
