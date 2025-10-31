package sn;

import an.a0;
import an.i1;
import an.o1;
import android.content.Context;
import android.net.Uri;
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
import dn.g;
import hr.h0;
import ij.em;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import k7.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import rk.u0;
import sk.k2;
import sk.p1;
import sk.s1;
import sk.u1;
import sk.v1;
import sk.x;
import sk.z1;
import sn.m;
import vt.a;

/* compiled from: HomeFragmentContent.kt */
@Metadata
/* loaded from: classes2.dex */
public final class l extends Fragment implements ie0 {

    /* renamed from: f0, reason: collision with root package name */
    public em f31239f0;
    public u0 g0;

    /* renamed from: h0, reason: collision with root package name */
    public rk.d f31240h0;

    /* renamed from: i0, reason: collision with root package name */
    public i1 f31241i0;

    /* renamed from: j0, reason: collision with root package name */
    public r0.b f31242j0;

    /* renamed from: k0, reason: collision with root package name */
    public OkHttpClient f31243k0;

    /* renamed from: l0, reason: collision with root package name */
    public PagingAdapter<? super x> f31244l0;

    /* renamed from: m0, reason: collision with root package name */
    @NotNull
    public final xq.a f31245m0 = new xq.a();

    /* renamed from: n0, reason: collision with root package name */
    @NotNull
    public final xq.a f31246n0 = new xq.a();

    /* renamed from: o0, reason: collision with root package name */
    public List<x> f31247o0;

    /* compiled from: HomeFragmentContent.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<d9.h, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.h hVar) {
            d9.h hVar2 = hVar;
            PagingAdapter<? super x> pagingAdapter = l.this.f31244l0;
            if (pagingAdapter != null) {
                Intrinsics.c(hVar2);
                pagingAdapter.N(hVar2, false);
                return Unit.f21786a;
            }
            Intrinsics.k("pagingAdapter");
            throw null;
        }
    }

    /* compiled from: HomeFragmentContent.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<o1, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            gp.i iVar;
            l lVar = l.this;
            PagingAdapter<? super x> pagingAdapter = lVar.f31244l0;
            if (pagingAdapter != null) {
                int m4 = pagingAdapter.m();
                int i10 = 0;
                while (true) {
                    if (i10 < m4) {
                        iVar = pagingAdapter.I(i10);
                        Intrinsics.checkNotNullExpressionValue(iVar, "getItem(...)");
                        if (iVar instanceof m.a) {
                            break;
                        }
                        i10++;
                    } else {
                        iVar = null;
                        break;
                    }
                }
                m.a aVar = (m.a) iVar;
                if (aVar != null) {
                    PagingAdapter<? super x> pagingAdapter2 = lVar.f31244l0;
                    if (pagingAdapter2 != null) {
                        pagingAdapter2.f8180n.y(aVar);
                    } else {
                        Intrinsics.k("pagingAdapter");
                        throw null;
                    }
                }
                return Unit.f21786a;
            }
            Intrinsics.k("pagingAdapter");
            throw null;
        }
    }

    /* compiled from: HomeFragmentContent.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<dn.f, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(dn.f fVar) {
            dn.f status = fVar;
            Intrinsics.checkNotNullParameter(status, "status");
            dn.g gVar = dn.g.f12149c;
            boolean b9 = g.a.b(status);
            PagingAdapter<? super x> pagingAdapter = l.this.f31244l0;
            if (pagingAdapter != null) {
                int m4 = pagingAdapter.m();
                ArrayList arrayList = new ArrayList(m4);
                for (int i10 = 0; i10 < m4; i10++) {
                    arrayList.add(pagingAdapter.I(i10));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof o) {
                        arrayList2.add(next);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    ((o) it2.next()).c(b9);
                }
                return Unit.f21786a;
            }
            Intrinsics.k("pagingAdapter");
            throw null;
        }
    }

    /* compiled from: HomeFragmentContent.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<sk.m, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(sk.m mVar) {
            String str;
            String str2;
            Object obj;
            Object obj2;
            Object obj3;
            Object obj4;
            String str3;
            String str4;
            String str5;
            sk.m mVar2 = mVar;
            Fragment fragment = l.this.D;
            if (fragment instanceof j) {
                Intrinsics.d(fragment, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.home.HomeFragment");
                j jVar = (j) fragment;
                rk.d dVar = jVar.f31194x0;
                if (dVar != null) {
                    dVar.s();
                    if (mVar2 != null) {
                        a.C0488a c0488a = vt.a.f33658a;
                        u0 u0Var = jVar.f31193w0;
                        if (u0Var != null) {
                            c0488a.a(a0.a.k("SelectedGenderName: ", u0Var.f29836h0), new Object[0]);
                            boolean a10 = Intrinsics.a(mVar2.f31004a, "CMS");
                            String str6 = mVar2.f31005b;
                            if (a10) {
                                hj.a s02 = jVar.s0();
                                String h = ag.x.h(mVar2.f31004a, "_", str6);
                                u0 u0Var2 = jVar.f31193w0;
                                if (u0Var2 != null) {
                                    hj.a.b(s02, "CMS", "Click", h, 0L, null, null, null, null, null, u0Var2.f29836h0, null, null, null, null, 129016);
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            }
                            u0 u0Var3 = jVar.f31193w0;
                            if (u0Var3 != null) {
                                String str7 = u0Var3.f29836h0;
                                if (str7 != null) {
                                    Locale locale = Locale.ROOT;
                                    str = a2.p.k(locale, "ROOT", str7, locale, "toLowerCase(...)");
                                } else {
                                    str = null;
                                }
                                if (Intrinsics.a(str, "top")) {
                                    str2 = "uniqlo_top";
                                } else {
                                    u0 u0Var4 = jVar.f31193w0;
                                    if (u0Var4 != null) {
                                        str2 = u0Var4.f29836h0;
                                    } else {
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                }
                                boolean z10 = mVar2 instanceof sk.h;
                                if (z10 || (mVar2 instanceof z1) || Intrinsics.a(mVar2.f31004a, "ProductRecommendation") || Intrinsics.a(mVar2.f31004a, "ProductSalesRanking") || Intrinsics.a(mVar2.f31004a, "RecentlyViewed") || Intrinsics.a(mVar2.f31004a, "ProductPickUp") || Intrinsics.a(mVar2.f31004a, "blank")) {
                                    obj = "ProductRecommendation";
                                    obj2 = "ProductSalesRanking";
                                    obj3 = "ProductPickUp";
                                    obj4 = "RecentlyViewed";
                                } else {
                                    hj.j u02 = jVar.u0();
                                    String h10 = ag.x.h(mVar2.f31004a, "_", str6);
                                    obj = "ProductRecommendation";
                                    obj2 = "ProductSalesRanking";
                                    obj4 = "RecentlyViewed";
                                    obj3 = "ProductPickUp";
                                    hj.j.t(u02, "cms", "click_cms_content", h10, null, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048552);
                                }
                                if (mVar2 instanceof sk.d) {
                                    fn.a w02 = jVar.w0();
                                    androidx.fragment.app.v f02 = jVar.f0();
                                    Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
                                    a0 a0Var = jVar.f31192v0;
                                    if (a0Var != null) {
                                        sk.d dVar2 = (sk.d) mVar2;
                                        an.m mVar3 = new an.m(new n(w02, f02, a0Var, jVar.A0(), dVar2.f30893d));
                                        Uri parse = Uri.parse(dVar2.f30894e);
                                        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                                        mVar3.a(parse);
                                    } else {
                                        Intrinsics.k("featureFlagsConfiguration");
                                        throw null;
                                    }
                                } else if (z10) {
                                    hj.j u03 = jVar.u0();
                                    sk.h hVar = (sk.h) mVar2;
                                    StringBuilder m4 = a2.p.m(hVar.f31004a, "_");
                                    m4.append(hVar.f31005b);
                                    hj.j.t(u03, "category_module", "click_category", m4.toString(), null, str2, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048552);
                                    fn.a w03 = jVar.w0();
                                    androidx.fragment.app.v f03 = jVar.f0();
                                    Intrinsics.checkNotNullExpressionValue(f03, "requireActivity(...)");
                                    a0 a0Var2 = jVar.f31192v0;
                                    if (a0Var2 != null) {
                                        an.m mVar4 = new an.m(new n(w03, f03, a0Var2, jVar.A0(), hVar.f30945e));
                                        Uri parse2 = Uri.parse(hVar.f30946f);
                                        Intrinsics.checkNotNullExpressionValue(parse2, "parse(...)");
                                        mVar4.a(parse2);
                                    } else {
                                        Intrinsics.k("featureFlagsConfiguration");
                                        throw null;
                                    }
                                } else if (mVar2 instanceof k2) {
                                    k2 k2Var = (k2) mVar2;
                                    fn.a.S(jVar.w0(), k2Var.f31003e, k2Var.f31002d, null, null, null, 124);
                                } else {
                                    String str8 = "";
                                    if (mVar2 instanceof v1) {
                                        fn.a w04 = jVar.w0();
                                        v1 v1Var = (v1) mVar2;
                                        String str9 = v1Var.f31112s;
                                        if (str9 != null) {
                                            str8 = str9;
                                        }
                                        fn.a.w(w04, str8, null, v1Var.f31113t, 10);
                                    } else if (mVar2 instanceof p1) {
                                        hj.a s03 = jVar.s0();
                                        p1 p1Var = (p1) mVar2;
                                        String str10 = p1Var.f31004a;
                                        String str11 = p1Var.f31043e;
                                        String str12 = p1Var.f31044f;
                                        u0 u0Var5 = jVar.f31193w0;
                                        if (u0Var5 != null) {
                                            hj.a.b(s03, str10, "click_product", str11, 0L, str12, null, null, null, null, u0Var5.f29836h0, null, null, null, null, 128952);
                                            if (!Intrinsics.a(p1Var.f31004a, obj) && !Intrinsics.a(p1Var.f31004a, obj2) && !Intrinsics.a(p1Var.f31004a, obj4) && !Intrinsics.a(p1Var.f31004a, obj3)) {
                                                hj.j u04 = jVar.u0();
                                                String str13 = p1Var.f31046p;
                                                if (str13 == null) {
                                                    str5 = "";
                                                } else {
                                                    str5 = str13;
                                                }
                                                String str14 = p1Var.f31043e;
                                                u0 u0Var6 = jVar.f31193w0;
                                                if (u0Var6 != null) {
                                                    hj.j.t(u04, str5, "click_product", str14, null, u0Var6.f29836h0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048552);
                                                } else {
                                                    Intrinsics.k("viewModel");
                                                    throw null;
                                                }
                                            }
                                            fn.a w05 = jVar.w0();
                                            String str15 = p1Var.f31042d;
                                            String str16 = p1Var.f31045i;
                                            if (str16 == null) {
                                                if (jVar.A0().f20612c == b.f.V2) {
                                                    str16 = "00";
                                                } else {
                                                    str4 = null;
                                                    fn.a.z(w05, str15, null, null, null, null, p1Var.f31004a, null, str4, null, null, false, null, 16062);
                                                }
                                            }
                                            str4 = str16;
                                            fn.a.z(w05, str15, null, null, null, null, p1Var.f31004a, null, str4, null, null, false, null, 16062);
                                        } else {
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
                                    } else if (mVar2 instanceof s1) {
                                        fn.a.D(jVar.w0(), null, "screen_home_best_ranking_view_more", null, null, 35);
                                    } else if (mVar2 instanceof u1) {
                                        u1 u1Var = (u1) mVar2;
                                        String str17 = u1Var.f31097c;
                                        Boolean bool = u1Var.f31098d;
                                        String str18 = u1Var.f31100f;
                                        Boolean bool2 = u1Var.f31099e;
                                        Boolean bool3 = u1Var.f31101i;
                                        fn.a w06 = jVar.w0();
                                        u0 u0Var7 = jVar.f31193w0;
                                        if (u0Var7 != null) {
                                            String str19 = u0Var7.f29836h0;
                                            if (str18 == null) {
                                                str3 = "";
                                            } else {
                                                str3 = str18;
                                            }
                                            fn.a.E(w06, "home", "", str17, "", str19, str18, false, bool, str3, bool2, bool3, null, 4128);
                                        } else {
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
                                    } else if (!(mVar2 instanceof z1)) {
                                        c0488a.g("Invalid destination: " + mVar2, new Object[0]);
                                    } else {
                                        jVar.u0();
                                        throw null;
                                    }
                                }
                            } else {
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    }
                } else {
                    Intrinsics.k("bottomNavigationViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f31242j0;
        if (bVar != null) {
            this.g0 = (u0) new r0(this, bVar).a(u0.class);
            r0.b bVar2 = this.f31242j0;
            if (bVar2 != null) {
                androidx.fragment.app.v f02 = f0();
                this.f31240h0 = (rk.d) a2.p.e(f02, "requireActivity(...)", f02, bVar2, rk.d.class);
                return;
            } else {
                Intrinsics.k("viewModelFactory");
                throw null;
            }
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LayoutInflater from = LayoutInflater.from(u());
        int i10 = em.D;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        em emVar = (em) h1.v.Y(from, R.layout.fragment_home_content, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(emVar, "inflate(...)");
        this.f31239f0 = emVar;
        u0 u0Var = this.g0;
        if (u0Var != null) {
            rk.d dVar = this.f31240h0;
            if (dVar != null) {
                xq.a aVar = this.f31245m0;
                Context g0 = g0();
                Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
                OkHttpClient okHttpClient = this.f31243k0;
                if (okHttpClient != null) {
                    PagingAdapter<? super x> pagingAdapter = new PagingAdapter<>(new m(u0Var, dVar, aVar, g0, okHttpClient), false, 20);
                    this.f31244l0 = pagingAdapter;
                    em emVar2 = this.f31239f0;
                    if (emVar2 != null) {
                        RecyclerView recyclerView = emVar2.C;
                        Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
                        pagingAdapter.P(recyclerView);
                        em emVar3 = this.f31239f0;
                        if (emVar3 != null) {
                            RecyclerView.n layoutManager = emVar3.C.getLayoutManager();
                            Intrinsics.d(layoutManager, "null cannot be cast to non-null type com.fastretailing.design.paging.PagingAdapter.ScrollControlLayoutManager");
                            ((PagingAdapter.ScrollControlLayoutManager) layoutManager).U = false;
                            u0 u0Var2 = this.g0;
                            if (u0Var2 != null) {
                                h0 r10 = u0Var2.T.r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                cr.k h = or.c.h(r10, null, null, new a(), 3);
                                xq.a aVar2 = this.f31245m0;
                                or.a.a(h, aVar2);
                                u0 u0Var3 = this.g0;
                                if (u0Var3 != null) {
                                    h0 r11 = u0Var3.V.r(vq.b.a());
                                    Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                    or.a.a(or.c.h(r11, null, null, new b(), 3), aVar2);
                                    i1 i1Var = this.f31241i0;
                                    if (i1Var != null) {
                                        h0 r12 = i1Var.f1518e.r(vq.b.a());
                                        Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                        or.a.a(or.c.h(r12, null, null, new c(), 3), aVar2);
                                        List<x> list = this.f31247o0;
                                        if (list != null) {
                                            s0(list);
                                        }
                                        em emVar4 = this.f31239f0;
                                        if (emVar4 != null) {
                                            View view = emVar4.f15082e;
                                            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                                            return view;
                                        }
                                        Intrinsics.k("binding");
                                        throw null;
                                    }
                                    Intrinsics.k("networkStateObserver");
                                    throw null;
                                }
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("videoOkHttpClient");
                throw null;
            }
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        PagingAdapter<? super x> pagingAdapter = this.f31244l0;
        if (pagingAdapter != null) {
            int m4 = pagingAdapter.m();
            ArrayList arrayList = new ArrayList(m4);
            for (int i10 = 0; i10 < m4; i10++) {
                arrayList.add(pagingAdapter.I(i10));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof o) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((o) it.next()).a();
            }
            this.f31245m0.d();
            this.M = true;
            return;
        }
        Intrinsics.k("pagingAdapter");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        this.M = true;
        PagingAdapter<? super x> pagingAdapter = this.f31244l0;
        if (pagingAdapter != null) {
            int m4 = pagingAdapter.m();
            ArrayList arrayList = new ArrayList(m4);
            for (int i10 = 0; i10 < m4; i10++) {
                arrayList.add(pagingAdapter.I(i10));
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (obj instanceof o) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                ((o) it.next()).b();
            }
            PagingAdapter<? super x> pagingAdapter2 = this.f31244l0;
            if (pagingAdapter2 != null) {
                int m7 = pagingAdapter2.m();
                ArrayList arrayList3 = new ArrayList(m7);
                for (int i11 = 0; i11 < m7; i11++) {
                    arrayList3.add(pagingAdapter2.I(i11));
                }
                ArrayList arrayList4 = new ArrayList();
                for (Object obj2 : arrayList3) {
                    if (obj2 instanceof v) {
                        arrayList4.add(obj2);
                    }
                }
                Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    ((v) it2.next()).a();
                }
                this.f31246n0.d();
                return;
            }
            Intrinsics.k("pagingAdapter");
            throw null;
        }
        Intrinsics.k("pagingAdapter");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        PagingAdapter<? super x> pagingAdapter = this.f31244l0;
        if (pagingAdapter != null) {
            int m4 = pagingAdapter.m();
            ArrayList arrayList = new ArrayList(m4);
            for (int i10 = 0; i10 < m4; i10++) {
                arrayList.add(pagingAdapter.I(i10));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof o) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                ((o) it2.next()).f();
            }
            PagingAdapter<? super x> pagingAdapter2 = this.f31244l0;
            if (pagingAdapter2 != null) {
                int m7 = pagingAdapter2.m();
                ArrayList arrayList3 = new ArrayList(m7);
                for (int i11 = 0; i11 < m7; i11++) {
                    arrayList3.add(pagingAdapter2.I(i11));
                }
                ArrayList arrayList4 = new ArrayList();
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    if (next2 instanceof v) {
                        arrayList4.add(next2);
                    }
                }
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    ((v) it4.next()).b();
                }
                u0 u0Var = this.g0;
                if (u0Var != null) {
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    or.a.a(or.c.h(a0.a.g(u0Var.U.y(400L, timeUnit).i(x().getInteger(R.integer.delay_ripple), timeUnit), "observeOn(...)"), null, null, new d(), 3), this.f31246n0);
                    return;
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
            Intrinsics.k("pagingAdapter");
            throw null;
        }
        Intrinsics.k("pagingAdapter");
        throw null;
    }

    public final void s0(List<x> list) {
        if (list.isEmpty()) {
            u0 u0Var = this.g0;
            if (u0Var != null) {
                if (Intrinsics.a(u0Var.f29836h0, "for YOU")) {
                    u0 u0Var2 = this.g0;
                    if (u0Var2 != null) {
                        if (u0Var2.M) {
                            em emVar = this.f31239f0;
                            if (emVar != null) {
                                RecyclerView recyclerView = emVar.C;
                                Intrinsics.checkNotNullExpressionValue(recyclerView, "recyclerView");
                                s0.g(recyclerView);
                                return;
                            }
                            Intrinsics.k("binding");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }
        em emVar2 = this.f31239f0;
        if (emVar2 != null) {
            RecyclerView recyclerView2 = emVar2.C;
            Intrinsics.checkNotNullExpressionValue(recyclerView2, "recyclerView");
            s0.i(recyclerView2);
            PagingAdapter<? super x> pagingAdapter = this.f31244l0;
            if (pagingAdapter != null) {
                pagingAdapter.S(list, true);
                return;
            } else {
                Intrinsics.k("pagingAdapter");
                throw null;
            }
        }
        Intrinsics.k("binding");
        throw null;
    }
}
