package ko;

import an.o1;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.sg.catalogue.R;
import hr.s0;
import ij.uw;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qn.a;
import w7.v;
import zl.k3;
import zl.m1;
import zl.n3;
import zl.o3;
import zl.p3;

/* compiled from: RankingListFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class d0 extends Fragment implements ie0 {

    /* renamed from: s0, reason: collision with root package name */
    @NotNull
    public static final a f21515s0;

    /* renamed from: t0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f21516t0;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f21517f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public hj.a f21518h0;

    /* renamed from: i0, reason: collision with root package name */
    public an.r f21519i0;

    /* renamed from: j0, reason: collision with root package name */
    public p3 f21520j0;

    /* renamed from: k0, reason: collision with root package name */
    public k3 f21521k0;

    /* renamed from: l0, reason: collision with root package name */
    public rk.d f21522l0;

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public final an.d0 f21523m0 = new an.d0("storeId", null);

    /* renamed from: n0, reason: collision with root package name */
    @NotNull
    public final yr.d f21524n0 = yr.e.a(new b());

    /* renamed from: o0, reason: collision with root package name */
    @NotNull
    public final yr.d f21525o0 = yr.e.a(new c());

    /* renamed from: p0, reason: collision with root package name */
    @NotNull
    public final an.d0 f21526p0 = new an.d0("screenType", null);

    /* renamed from: q0, reason: collision with root package name */
    @NotNull
    public final xq.a f21527q0 = new xq.a();

    /* renamed from: r0, reason: collision with root package name */
    @NotNull
    public final an.i f21528r0 = an.j.a(this);

    /* compiled from: RankingListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: RankingListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<Boolean> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return lj.o.a(d0.this, "isDiscountFiler");
        }
    }

    /* compiled from: RankingListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<Boolean> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return lj.o.a(d0.this, "isLimitedOffer");
        }
    }

    /* compiled from: RankingListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends RecyclerView.h {
        public d() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int i10, int i11) {
            if (i10 == 0) {
                a aVar = d0.f21515s0;
                d0.this.s0().C.e0(0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void e(int i10, int i11) {
            if (i10 == 0 || i11 == 0) {
                a aVar = d0.f21515s0;
                d0.this.s0().C.e0(0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int i10, int i11) {
            if (i10 == 0) {
                a aVar = d0.f21515s0;
                d0.this.s0().C.e0(0);
            }
        }
    }

    /* compiled from: RankingListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<yr.l<? extends em.f, ? extends zl.b, ? extends am.g>, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<c0> f21532a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public e(PagingAdapter<? super c0> pagingAdapter) {
            super(1);
            this.f21532a = pagingAdapter;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(yr.l<? extends em.f, ? extends zl.b, ? extends am.g> lVar) {
            yr.l<? extends em.f, ? extends zl.b, ? extends am.g> lVar2 = lVar;
            List<zl.h0> list = ((am.g) lVar2.f37749c).f1266b;
            ArrayList arrayList = new ArrayList(zr.q.i(list));
            int i10 = 0;
            for (Object obj : list) {
                int i11 = i10 + 1;
                if (i10 >= 0) {
                    zl.f0 f0Var = ((zl.h0) obj).f38652a;
                    Intrinsics.d(f0Var, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.productlist.ProductItem");
                    arrayList.add(new c0(i11, (zl.g0) f0Var));
                    i10 = i11;
                } else {
                    zr.p.h();
                    throw null;
                }
            }
            this.f21532a.S(arrayList, false);
            return Unit.f21786a;
        }
    }

    /* compiled from: RankingListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<d9.h, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<c0> f21533a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public f(PagingAdapter<? super c0> pagingAdapter) {
            super(1);
            this.f21533a = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.h hVar) {
            d9.h hVar2 = hVar;
            Intrinsics.c(hVar2);
            this.f21533a.N(hVar2, true);
            return Unit.f21786a;
        }
    }

    /* compiled from: RankingListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g<T> implements yq.e {
        public g() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            gk.n errorData = (gk.n) obj;
            Intrinsics.checkNotNullParameter(errorData, "it");
            k3 k3Var = d0.this.f21521k0;
            if (k3Var != null) {
                Intrinsics.checkNotNullParameter(errorData, "errorData");
                k3Var.B.c(errorData);
            } else {
                Intrinsics.k("tabListViewModel");
                throw null;
            }
        }
    }

    /* compiled from: RankingListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<o1, Unit> {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            o1 it = o1Var;
            Intrinsics.checkNotNullParameter(it, "it");
            p3 p3Var = d0.this.f21520j0;
            if (p3Var != null) {
                p3Var.v();
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: RankingListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function1<Pair<? extends String, ? extends String>, Unit> {
        public i() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends String> pair) {
            Pair<? extends String, ? extends String> pair2 = pair;
            int i10 = qn.a.D0;
            a.C0390a.a((String) pair2.f21784a, (String) pair2.f21785b).z0(d0.this.t(), "");
            return Unit.f21786a;
        }
    }

    /* compiled from: RankingListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function1<Pair<? extends Integer, ? extends zl.g0>, Unit> {
        public j() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Integer, ? extends zl.g0> pair) {
            Pair<? extends Integer, ? extends zl.g0> pair2 = pair;
            int intValue = ((Number) pair2.f21784a).intValue();
            zl.g0 g0Var = (zl.g0) pair2.f21785b;
            a aVar = d0.f21515s0;
            d0 d0Var = d0.this;
            RecyclerView.n layoutManager = d0Var.s0().C.getLayoutManager();
            if (layoutManager != null && layoutManager.B(intValue) != null && d0Var.G()) {
                hj.a aVar2 = d0Var.f21518h0;
                if (aVar2 != null) {
                    hj.a.b(aVar2, "ProductSalesRanking", "click_product", g0Var.f38617i, 1L, null, null, null, null, null, null, null, null, null, null, 131056);
                    fn.a aVar3 = d0Var.f21517f0;
                    if (aVar3 != null) {
                        fn.a.z(aVar3, g0Var.f38616f, null, null, null, null, "ProductSalesRanking", null, g0Var.A, null, null, false, null, 16062);
                    } else {
                        Intrinsics.k("navigator");
                        throw null;
                    }
                } else {
                    Intrinsics.k("analyticsManager");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    static {
        ms.r rVar = new ms.r(d0.class, "storeId", "getStoreId()Ljava/lang/String;");
        ms.z.f23717a.getClass();
        f21516t0 = new ts.h[]{rVar, new ms.r(d0.class, "screenType", "getScreenType()Ljava/lang/String;"), new ms.l(d0.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/ViewRankingListContainerBinding;")};
        f21515s0 = new a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        androidx.lifecycle.p0 b9;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.g0;
        if (bVar != null) {
            androidx.fragment.app.v f02 = f0();
            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
            String t02 = t0();
            if (t02 == null) {
                b9 = new r0(f02, bVar).a(p3.class);
            } else {
                b9 = new r0(f02, bVar).b(p3.class, t02);
            }
            this.f21520j0 = (p3) b9;
            r0.b bVar2 = this.g0;
            if (bVar2 != null) {
                Fragment h02 = h0();
                this.f21521k0 = (k3) a2.p.d(h02, "requireParentFragment(...)", h02, bVar2, k3.class);
                r0.b bVar3 = this.g0;
                if (bVar3 != null) {
                    androidx.fragment.app.v f03 = f0();
                    this.f21522l0 = (rk.d) a2.p.e(f03, "requireActivity(...)", f03, bVar3, rk.d.class);
                    p3 p3Var = this.f21520j0;
                    if (p3Var != null) {
                        m1.H(p3Var, null, null, 3);
                        return;
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                Intrinsics.k("viewModelFactory");
                throw null;
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        hr.l a10;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        K(bundle);
        p3 p3Var = this.f21520j0;
        if (p3Var != null) {
            String gender = t0();
            ts.h<?>[] hVarArr = f21516t0;
            String str = (String) this.f21523m0.a(this, hVarArr[0]);
            Boolean bool = (Boolean) this.f21524n0.getValue();
            String screenType = (String) this.f21526p0.a(this, hVarArr[1]);
            if (screenType == null) {
                screenType = "screen_home_best_ranking";
            }
            Boolean bool2 = (Boolean) this.f21525o0.getValue();
            Intrinsics.checkNotNullParameter(gender, "gender");
            Intrinsics.checkNotNullParameter(screenType, "screenType");
            p3Var.f38871p1 = gender;
            p3Var.f38872q1 = str;
            p3Var.r1 = bool;
            p3Var.t1 = screenType;
            p3Var.f38873s1 = bool2;
            s0 x10 = p3Var.f38868m1.Q4(gender, str).r(p3Var.f38869n1).x(p3Var.f38870o1);
            Intrinsics.checkNotNullExpressionValue(x10, "subscribeOn(...)");
            or.a.a(or.c.h(x10, n3.f38838a, null, new o3(p3Var), 2), p3Var.f29715i);
            int i10 = uw.G;
            DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
            uw uwVar = (uw) h1.v.Y(inflater, R.layout.view_ranking_list_container, viewGroup, false, null);
            Intrinsics.checkNotNullExpressionValue(uwVar, "inflate(...)");
            this.f21528r0.b(this, hVarArr[2], uwVar);
            uw s02 = s0();
            p3 p3Var2 = this.f21520j0;
            if (p3Var2 != null) {
                s02.o0(p3Var2);
                uw s03 = s0();
                rk.d dVar = this.f21522l0;
                if (dVar != null) {
                    s03.n0(dVar);
                    s0().D.setColorSchemeResources(android.R.color.black);
                    p3 p3Var3 = this.f21520j0;
                    if (p3Var3 != null) {
                        m1.x(p3Var3, false, false, null, null, false, 60);
                        p3 p3Var4 = this.f21520j0;
                        if (p3Var4 != null) {
                            Resources x11 = x();
                            Intrinsics.checkNotNullExpressionValue(x11, "getResources(...)");
                            v.a aVar = w7.v.Companion;
                            p3 p3Var5 = this.f21520j0;
                            if (p3Var5 != null) {
                                String E = p3Var5.E();
                                aVar.getClass();
                                PagingAdapter pagingAdapter = new PagingAdapter(new e0(p3Var4, x11, v.a.a(E)), false, 20);
                                RecyclerView productList = s0().C;
                                Intrinsics.checkNotNullExpressionValue(productList, "productList");
                                pagingAdapter.P(productList);
                                pagingAdapter.A(new d());
                                an.r rVar = this.f21519i0;
                                if (rVar != null) {
                                    cr.k a11 = rVar.a();
                                    xq.a aVar2 = this.f21527q0;
                                    or.a.a(a11, aVar2);
                                    p3 p3Var6 = this.f21520j0;
                                    if (p3Var6 != null) {
                                        hr.h0 r10 = p3Var6.U.r(vq.b.a());
                                        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                        or.a.a(or.c.h(r10, null, null, new e(pagingAdapter), 3), aVar2);
                                        p3 p3Var7 = this.f21520j0;
                                        if (p3Var7 != null) {
                                            hr.h0 r11 = p3Var7.f38769l0.r(vq.b.a());
                                            Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                            or.a.a(or.c.h(r11, null, null, new f(pagingAdapter), 3), aVar2);
                                            p3 p3Var8 = this.f21520j0;
                                            if (p3Var8 != null) {
                                                xq.b v4 = p3Var8.s().v(new g(), ar.a.f6230e, ar.a.f6228c);
                                                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                                or.a.a(v4, aVar2);
                                                k3 k3Var = this.f21521k0;
                                                if (k3Var != null) {
                                                    tr.b<o1> bVar = k3Var.C;
                                                    or.a.a(or.c.h(androidx.activity.b.b(bVar, bVar, "hide(...)"), null, null, new h(), 3), aVar2);
                                                    p3 p3Var9 = this.f21520j0;
                                                    if (p3Var9 != null) {
                                                        hr.h0 r12 = p3Var9.B0.r(vq.b.a());
                                                        Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                                        an.r rVar2 = this.f21519i0;
                                                        if (rVar2 != null) {
                                                            a10 = an.p.a(r12, rVar2, an.s.f1595a);
                                                            or.a.a(or.c.h(a10, null, null, new i(), 3), aVar2);
                                                            p3 p3Var10 = this.f21520j0;
                                                            if (p3Var10 != null) {
                                                                Resources x12 = x();
                                                                Intrinsics.checkNotNullExpressionValue(x12, "getResources(...)");
                                                                s0 x13 = lj.k0.b(p3Var10.f38765j0, x12).x(sr.a.f31337c);
                                                                Intrinsics.checkNotNullExpressionValue(x13, "subscribeOn(...)");
                                                                or.a.a(or.c.h(x13, null, null, new j(), 3), aVar2);
                                                                return s0().f15082e;
                                                            }
                                                            Intrinsics.k("viewModel");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("doubleClickPreventer");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("viewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("tabListViewModel");
                                                throw null;
                                            }
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                                Intrinsics.k("doubleClickPreventer");
                                throw null;
                            }
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("bottomNavigationViewModel");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f21527q0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        hj.a aVar = this.f21518h0;
        if (aVar != null) {
            aVar.c(this);
        } else {
            Intrinsics.k("analyticsManager");
            throw null;
        }
    }

    public final uw s0() {
        return (uw) this.f21528r0.a(this, f21516t0[2]);
    }

    @NotNull
    public final String t0() {
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            String lowerCase = "WOMEN".toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            str = bundle.getString("gender", lowerCase);
        } else {
            str = null;
        }
        if (str == null) {
            String lowerCase2 = "WOMEN".toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
            return lowerCase2;
        }
        return str;
    }
}
