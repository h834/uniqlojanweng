package com.uniqlo.ja.catalogue.view.mobile.productsearch;

import a2.p;
import an.o1;
import an.r;
import an.s;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.k;
import androidx.lifecycle.r0;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.sg.catalogue.R;
import dm.q;
import hr.h0;
import hr.w0;
import ij.yn;
import java.io.Serializable;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import org.jetbrains.annotations.NotNull;
import um.z;
import y4.w;
import zl.n;

/* compiled from: ProductSearchFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends wn.a {
    public static final /* synthetic */ int D0 = 0;
    public yn A0;

    /* renamed from: t0, reason: collision with root package name */
    public r f11037t0;

    /* renamed from: u0, reason: collision with root package name */
    public dm.o f11038u0;

    /* renamed from: v0, reason: collision with root package name */
    public q f11039v0;

    /* renamed from: w0, reason: collision with root package name */
    public zl.n f11040w0;

    /* renamed from: x0, reason: collision with root package name */
    public rk.d f11041x0;

    /* renamed from: y0, reason: collision with root package name */
    public z f11042y0;

    /* renamed from: s0, reason: collision with root package name */
    @NotNull
    public final xq.a f11036s0 = new xq.a();

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public String f11043z0 = "";

    @NotNull
    public final yr.d B0 = yr.e.a(new n());

    @NotNull
    public final yr.d C0 = yr.e.a(new o());

    /* compiled from: ProductSearchFragment.kt */
    /* renamed from: com.uniqlo.ja.catalogue.view.mobile.productsearch.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0144a {
        @NotNull
        public static a a(boolean z10, n.a aVar, String str) {
            a aVar2 = new a();
            Bundle bundle = new Bundle();
            if (aVar != null) {
                bundle.putSerializable("preset_aggregations", aVar);
            }
            bundle.putBoolean("from_deep_link", z10);
            bundle.putString("unique_key", str);
            aVar2.k0(bundle);
            return aVar2;
        }
    }

    /* compiled from: ProductSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends y4.z {
        public b() {
        }

        @Override // y4.w.d
        public final void c(@NotNull w transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
            int i10 = a.D0;
            a aVar = a.this;
            if (aVar.W.f3764d.isAtLeast(k.b.STARTED)) {
                h0 r10 = wq.j.z(aVar.x().getInteger(R.integer.delay_ripple), TimeUnit.MILLISECONDS).r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                or.a.a(or.c.h(r10, null, null, oo.a.f26749a, 3), aVar.f11036s0);
            }
        }
    }

    /* compiled from: ProductSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<Boolean> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            int i10 = a.D0;
            return Boolean.valueOf(a.this.z0());
        }
    }

    /* compiled from: ProductSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<o1, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = a.this;
            fn.a w02 = aVar.w0();
            rk.d dVar = aVar.f11041x0;
            if (dVar != null) {
                Integer valueOf = Integer.valueOf(dVar.D);
                if ((w02.f14016a instanceof HomeActivity) && valueOf != null) {
                    w02.n(valueOf.intValue());
                }
                return Unit.f21786a;
            }
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    /* compiled from: ProductSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<String, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            Intrinsics.c(str2);
            a aVar = a.this;
            aVar.f11043z0 = str2;
            q qVar = aVar.f11039v0;
            if (qVar != null) {
                qVar.C(im.e.Keyword, str2);
                return Unit.f21786a;
            }
            Intrinsics.k("contentsViewModel");
            throw null;
        }
    }

    /* compiled from: ProductSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<String, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            Intrinsics.c(str2);
            a aVar = a.this;
            aVar.f11043z0 = str2;
            yn ynVar = aVar.A0;
            if (ynVar != null) {
                ynVar.C.D.setText(str2);
                yn ynVar2 = aVar.A0;
                if (ynVar2 != null) {
                    ynVar2.C.D.setSelection(str2.length());
                    return Unit.f21786a;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: ProductSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<o1, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = a.this;
            q qVar = aVar.f11039v0;
            if (qVar != null) {
                qVar.C(im.e.Keyword, aVar.f11043z0);
                return Unit.f21786a;
            }
            Intrinsics.k("contentsViewModel");
            throw null;
        }
    }

    /* compiled from: ProductSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<o1, Unit> {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = a.this;
            zl.n nVar = aVar.f11040w0;
            if (nVar != null) {
                nVar.f38819w1.s(false);
                aVar.A0();
                return Unit.f21786a;
            }
            Intrinsics.k("keywordProductListViewModel");
            throw null;
        }
    }

    /* compiled from: ProductSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function1<o1, Unit> {
        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            v f02 = a.this.f0();
            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
            lj.a.a(f02);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function1<o1, Unit> {
        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a.this.w0().k();
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<o1, Unit> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a.this.f0().onBackPressed();
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l extends ms.j implements Function1<String, Unit> {
        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            q qVar = a.this.f11039v0;
            if (qVar != null) {
                Intrinsics.c(str2);
                qVar.D(str2);
                return Unit.f21786a;
            }
            Intrinsics.k("contentsViewModel");
            throw null;
        }
    }

    /* compiled from: ProductSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m extends ms.j implements Function1<Boolean, Unit> {
        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            if (!bool.booleanValue()) {
                yn ynVar = a.this.A0;
                if (ynVar != null) {
                    ynVar.C.D.clearFocus();
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n extends ms.j implements Function0<n.a> {
        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final n.a invoke() {
            Serializable serializable;
            Bundle bundle = a.this.f3302i;
            if (bundle != null) {
                serializable = bundle.getSerializable("preset_aggregations");
            } else {
                serializable = null;
            }
            if (!(serializable instanceof n.a)) {
                return null;
            }
            return (n.a) serializable;
        }
    }

    /* compiled from: ProductSearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o extends ms.j implements Function0<String> {
        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String str;
            Bundle bundle = a.this.f3302i;
            if (bundle != null) {
                str = bundle.getString("unique_key", po.f.HOME.getKey());
            } else {
                str = null;
            }
            if (str == null) {
                return po.f.HOME.getKey();
            }
            return str;
        }
    }

    public final void A0() {
        zl.n nVar = this.f11040w0;
        if (nVar != null) {
            nVar.S();
            zl.n nVar2 = this.f11040w0;
            if (nVar2 != null) {
                nVar2.I.c(o1.f1589a);
                zl.n nVar3 = this.f11040w0;
                if (nVar3 != null) {
                    nVar3.Q();
                    zl.n nVar4 = this.f11040w0;
                    if (nVar4 != null) {
                        nVar4.T0.s(0);
                        return;
                    } else {
                        Intrinsics.k("keywordProductListViewModel");
                        throw null;
                    }
                }
                Intrinsics.k("keywordProductListViewModel");
                throw null;
            }
            Intrinsics.k("keywordProductListViewModel");
            throw null;
        }
        Intrinsics.k("keywordProductListViewModel");
        throw null;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        this.f11038u0 = (dm.o) new r0(this, x0()).a(dm.o.class);
        this.f11039v0 = (q) new r0(this, x0()).a(q.class);
        this.f11040w0 = (zl.n) new r0(this, x0()).a(zl.n.class);
        this.f11042y0 = (z) new r0(this, x0()).a(z.class);
        r0.b x02 = x0();
        v f02 = f0();
        this.f11041x0 = (rk.d) p.e(f02, "requireActivity(...)", f02, x02, rk.d.class);
        Fragment.d dVar = this.R;
        w wVar = null;
        if (dVar == null) {
            obj = null;
        } else {
            obj = dVar.f3326l;
        }
        if (obj instanceof w) {
            wVar = (w) obj;
        }
        if (wVar != null) {
            wVar.b(new b());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        boolean z10;
        super.K(bundle);
        Bundle bundle2 = this.f3302i;
        if (bundle2 != null && !bundle2.getBoolean("from_deep_link")) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            lj.o.g(this, new c());
        }
        if (bundle == null) {
            androidx.fragment.app.h0 t7 = t();
            androidx.fragment.app.a e10 = a0.a.e(t7, t7);
            String parentType = (String) this.C0.getValue();
            Intrinsics.checkNotNullParameter(parentType, "parentType");
            po.p pVar = new po.p();
            Bundle bundle3 = new Bundle();
            bundle3.putString("parent_type", parentType);
            pVar.k0(bundle3);
            e10.e(R.id.container, pVar, null);
            e10.c(null);
            e10.g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LayoutInflater from = LayoutInflater.from(u());
        int i10 = yn.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        boolean z10 = false;
        yn ynVar = (yn) h1.v.Y(from, R.layout.fragment_product_search, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(ynVar, "inflate(...)");
        this.A0 = ynVar;
        if (ynVar != null) {
            View view = ynVar.C.f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            s0.e(view, "search_bar");
            yn ynVar2 = this.A0;
            if (ynVar2 != null) {
                EditText searchEditText = ynVar2.C.D;
                Intrinsics.checkNotNullExpressionValue(searchEditText, "searchEditText");
                s0.e(searchEditText, "search_hint");
                i.c f10 = lj.o.f(this);
                yn ynVar3 = this.A0;
                if (ynVar3 != null) {
                    f10.setSupportActionBar(ynVar3.D);
                    yn ynVar4 = this.A0;
                    if (ynVar4 != null) {
                        ynVar4.D.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
                        Bundle bundle2 = this.f3302i;
                        if (bundle2 != null && !bundle2.getBoolean("from_deep_link")) {
                            z10 = true;
                        }
                        if (z10) {
                            yn ynVar5 = this.A0;
                            if (ynVar5 != null) {
                                ynVar5.D.setNavigationOnClickListener(new f4.d(this, 13));
                            } else {
                                Intrinsics.k("binding");
                                throw null;
                            }
                        }
                        yn ynVar6 = this.A0;
                        if (ynVar6 != null) {
                            return ynVar6.f15082e;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void O() {
        this.f11036s0.d();
        super.O();
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            dm.o oVar = this.f11038u0;
            if (oVar != null) {
                oVar.f12072t.s("");
                o1 o1Var = o1.f1589a;
                oVar.f12068p.c(o1Var);
                oVar.f12065e.c(o1Var);
                return true;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Y() {
        v s10 = s();
        if (s10 != null) {
            lj.a.a(s10);
        }
        rk.d dVar = this.f11041x0;
        if (dVar != null) {
            dVar.t(-1);
            this.M = true;
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        hr.l a10;
        boolean z10;
        boolean z11;
        boolean z12;
        Intrinsics.checkNotNullParameter(view, "view");
        yn ynVar = this.A0;
        if (ynVar != null) {
            dm.o oVar = this.f11038u0;
            if (oVar != null) {
                ynVar.p0(oVar);
                yn ynVar2 = this.A0;
                if (ynVar2 != null) {
                    q qVar = this.f11039v0;
                    if (qVar != null) {
                        ynVar2.n0(qVar);
                        yn ynVar3 = this.A0;
                        if (ynVar3 != null) {
                            zl.n nVar = this.f11040w0;
                            if (nVar != null) {
                                ynVar3.o0(nVar);
                                r rVar = this.f11037t0;
                                if (rVar != null) {
                                    cr.k a11 = rVar.a();
                                    xq.a aVar = this.f11036s0;
                                    or.a.a(a11, aVar);
                                    yr.d dVar = this.B0;
                                    if (((n.a) dVar.getValue()) == null) {
                                        dm.o oVar2 = this.f11038u0;
                                        if (oVar2 != null) {
                                            String str = oVar2.f12072t.f15070b;
                                            if (str != null && str.length() != 0) {
                                                z12 = false;
                                            } else {
                                                z12 = true;
                                            }
                                            if (z12) {
                                                v f02 = f0();
                                                Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
                                                yn ynVar4 = this.A0;
                                                if (ynVar4 != null) {
                                                    EditText searchEditText = ynVar4.C.D;
                                                    Intrinsics.checkNotNullExpressionValue(searchEditText, "searchEditText");
                                                    lj.a.c(f02, searchEditText);
                                                } else {
                                                    Intrinsics.k("binding");
                                                    throw null;
                                                }
                                            }
                                        } else {
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
                                    }
                                    dm.o oVar3 = this.f11038u0;
                                    if (oVar3 != null) {
                                        h0 r10 = oVar3.f12067i.r(vq.b.a());
                                        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                        or.a.a(or.c.h(r10, null, null, new e(), 3), aVar);
                                        q qVar2 = this.f11039v0;
                                        if (qVar2 != null) {
                                            h0 r11 = qVar2.A.r(vq.b.a());
                                            Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                            or.a.a(or.c.h(r11, null, null, new f(), 3), aVar);
                                            zl.n nVar2 = this.f11040w0;
                                            if (nVar2 != null) {
                                                h0 r12 = nVar2.J.r(vq.b.a());
                                                Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                                or.a.a(or.c.h(r12, null, null, new g(), 3), aVar);
                                                dm.o oVar4 = this.f11038u0;
                                                if (oVar4 != null) {
                                                    h0 r13 = oVar4.f12065e.r(vq.b.a());
                                                    Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                                    or.a.a(or.c.h(r13, null, null, new h(), 3), aVar);
                                                    dm.o oVar5 = this.f11038u0;
                                                    if (oVar5 != null) {
                                                        h0 r14 = oVar5.f12068p.r(vq.b.a());
                                                        Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                                        or.a.a(or.c.h(r14, null, null, new i(), 3), aVar);
                                                        dm.o oVar6 = this.f11038u0;
                                                        if (oVar6 != null) {
                                                            h0 r15 = oVar6.f12069q.r(vq.b.a());
                                                            Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                                            or.a.a(or.c.h(r15, null, null, new j(), 3), aVar);
                                                            dm.o oVar7 = this.f11038u0;
                                                            if (oVar7 != null) {
                                                                or.a.a(or.c.h(oVar7.f12071s, null, null, new k(), 3), aVar);
                                                                dm.o oVar8 = this.f11038u0;
                                                                if (oVar8 != null) {
                                                                    hr.k j10 = oVar8.f12066f.j();
                                                                    Intrinsics.checkNotNullExpressionValue(j10, "distinctUntilChanged(...)");
                                                                    or.a.a(or.c.h(j10, null, null, new l(), 3), aVar);
                                                                    rk.d dVar2 = this.f11041x0;
                                                                    if (dVar2 != null) {
                                                                        or.a.a(or.c.h(dVar2.f29745q, null, null, new m(), 3), aVar);
                                                                        n.a aVar2 = (n.a) dVar.getValue();
                                                                        if (aVar2 != null) {
                                                                            dm.o oVar9 = this.f11038u0;
                                                                            if (oVar9 != null) {
                                                                                h1.o<String> oVar10 = oVar9.f12072t;
                                                                                String str2 = aVar2.f38823a;
                                                                                oVar10.s(str2);
                                                                                zl.n nVar3 = this.f11040w0;
                                                                                if (nVar3 != null) {
                                                                                    nVar3.A1 = aVar2;
                                                                                    Bundle bundle2 = this.f3302i;
                                                                                    if (bundle2 != null) {
                                                                                        z10 = bundle2.getBoolean("from_deep_link");
                                                                                    } else {
                                                                                        z10 = false;
                                                                                    }
                                                                                    nVar3.f38816s1 = z10;
                                                                                    zl.n nVar4 = this.f11040w0;
                                                                                    if (nVar4 != null) {
                                                                                        im.e eVar = im.e.Other;
                                                                                        Bundle bundle3 = this.f3302i;
                                                                                        if (bundle3 != null) {
                                                                                            z11 = bundle3.getBoolean("from_deep_link");
                                                                                        } else {
                                                                                            z11 = false;
                                                                                        }
                                                                                        nVar4.Z(eVar, str2, z11);
                                                                                    } else {
                                                                                        Intrinsics.k("keywordProductListViewModel");
                                                                                        throw null;
                                                                                    }
                                                                                } else {
                                                                                    Intrinsics.k("keywordProductListViewModel");
                                                                                    throw null;
                                                                                }
                                                                            } else {
                                                                                Intrinsics.k("viewModel");
                                                                                throw null;
                                                                            }
                                                                        }
                                                                        zl.n nVar5 = this.f11040w0;
                                                                        if (nVar5 != null) {
                                                                            h0 r16 = nVar5.f38792y0.r(vq.b.a());
                                                                            Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                                                                            r rVar2 = this.f11037t0;
                                                                            if (rVar2 != null) {
                                                                                a10 = an.p.a(r16, rVar2, s.f1595a);
                                                                                w0 y10 = a10.y(400L, TimeUnit.MILLISECONDS);
                                                                                Intrinsics.checkNotNullExpressionValue(y10, "throttleFirst(...)");
                                                                                or.a.a(or.c.h(y10, null, null, new d(), 3), aVar);
                                                                                z zVar = this.f11042y0;
                                                                                if (zVar != null) {
                                                                                    zVar.f32753p.A2(false);
                                                                                    return;
                                                                                } else {
                                                                                    Intrinsics.k("storeSelectionViewModel");
                                                                                    throw null;
                                                                                }
                                                                            }
                                                                            Intrinsics.k("doubleClickPreventer");
                                                                            throw null;
                                                                        }
                                                                        Intrinsics.k("keywordProductListViewModel");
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
                                                        Intrinsics.k("viewModel");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("viewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("viewModel");
                                                throw null;
                                            }
                                            Intrinsics.k("keywordProductListViewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("contentsViewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                                Intrinsics.k("doubleClickPreventer");
                                throw null;
                            }
                            Intrinsics.k("keywordProductListViewModel");
                            throw null;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("contentsViewModel");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // wn.a, jj.je0
    public final boolean b() {
        return false;
    }

    @Override // wn.a
    @NotNull
    public final String v0() {
        return "";
    }

    public final boolean z0() {
        boolean z10;
        yn ynVar = this.A0;
        if (ynVar != null) {
            ynVar.C.D.setText("");
            q qVar = this.f11039v0;
            if (qVar != null) {
                h1.n nVar = qVar.f12076s;
                if (lj.g.b(nVar)) {
                    nVar.s(false);
                }
                h1.n nVar2 = qVar.B;
                if (lj.g.b(nVar2)) {
                    nVar2.s(false);
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    return true;
                }
                A0();
                q qVar2 = this.f11039v0;
                if (qVar2 != null) {
                    qVar2.B.s(false);
                    zl.n nVar3 = this.f11040w0;
                    if (nVar3 != null) {
                        h1.n nVar4 = nVar3.f38819w1;
                        if (!lj.g.b(nVar4)) {
                            return false;
                        }
                        nVar4.s(false);
                        nVar3.f38821y1.c("");
                        return true;
                    }
                    Intrinsics.k("keywordProductListViewModel");
                    throw null;
                }
                Intrinsics.k("contentsViewModel");
                throw null;
            }
            Intrinsics.k("contentsViewModel");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // wn.a
    public final void y0() {
    }
}
