package vo;

import an.o1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.h0;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import dm.q;
import ij.go;
import im.j;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o;
import org.jetbrains.annotations.NotNull;
import po.p;
import q8.v;
import zl.n;

/* compiled from: SearchFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends wn.a {
    public static final /* synthetic */ int A0 = 0;

    /* renamed from: s0, reason: collision with root package name */
    public j f33600s0;

    /* renamed from: t0, reason: collision with root package name */
    public q f33601t0;

    /* renamed from: u0, reason: collision with root package name */
    public n f33602u0;

    /* renamed from: v0, reason: collision with root package name */
    public rk.d f33603v0;

    /* renamed from: x0, reason: collision with root package name */
    public go f33605x0;

    /* renamed from: z0, reason: collision with root package name */
    public v f33607z0;

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public final yr.d f33604w0 = yr.e.a(new C0485a());

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final xq.a f33606y0 = new xq.a();

    /* compiled from: SearchFragment.kt */
    /* renamed from: vo.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0485a extends ms.j implements Function0<Integer> {
        public C0485a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Bundle bundle = a.this.f3302i;
            if (bundle != null) {
                return Integer.valueOf(bundle.getInt("arg_gender_position"));
            }
            return null;
        }
    }

    /* compiled from: SearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<Boolean> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z10;
            boolean z11;
            int i10;
            a aVar = a.this;
            q qVar = aVar.f33601t0;
            if (qVar != null) {
                h1.n nVar = qVar.f12076s;
                boolean z12 = false;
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
                if (!z10) {
                    q qVar2 = aVar.f33601t0;
                    if (qVar2 != null) {
                        qVar2.B.s(false);
                        n nVar3 = aVar.f33602u0;
                        if (nVar3 != null) {
                            h1.n nVar4 = nVar3.f38819w1;
                            if (lj.g.b(nVar4)) {
                                nVar4.s(false);
                                nVar3.f38821y1.c("");
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            if (!z11) {
                                ArrayList<androidx.fragment.app.a> arrayList = aVar.t().f3421d;
                                if (arrayList != null) {
                                    i10 = arrayList.size();
                                } else {
                                    i10 = 0;
                                }
                                if (i10 > 0) {
                                    j jVar = aVar.f33600s0;
                                    if (jVar != null) {
                                        jVar.f17093r.s(false);
                                        aVar.t().P();
                                    } else {
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                }
                                return Boolean.valueOf(z12);
                            }
                        } else {
                            Intrinsics.k("keywordProductListViewModel");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("contentsViewModel");
                        throw null;
                    }
                }
                z12 = true;
                return Boolean.valueOf(z12);
            }
            Intrinsics.k("contentsViewModel");
            throw null;
        }
    }

    /* compiled from: SearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<String, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            q qVar = a.this.f33601t0;
            if (qVar != null) {
                im.e eVar = im.e.Keyword;
                Intrinsics.c(str2);
                qVar.C(eVar, str2);
                return Unit.f21786a;
            }
            Intrinsics.k("contentsViewModel");
            throw null;
        }
    }

    /* compiled from: SearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<o1, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            androidx.fragment.app.v f02 = a.this.f0();
            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
            lj.a.a(f02);
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<o1, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a.this.w0().k();
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<o1, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a.this.f0().onBackPressed();
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<String, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            q qVar = a.this.f33601t0;
            if (qVar != null) {
                Intrinsics.c(str2);
                qVar.D(str2);
                return Unit.f21786a;
            }
            Intrinsics.k("contentsViewModel");
            throw null;
        }
    }

    /* compiled from: SearchFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<o1, Unit> {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            h0 t7 = a.this.t();
            androidx.fragment.app.a e10 = a0.a.e(t7, t7);
            int i10 = p.D0;
            String parentType = po.f.SEARCH_TAB.getKey();
            Intrinsics.checkNotNullParameter(parentType, "parentType");
            p pVar = new p();
            Bundle bundle = new Bundle();
            bundle.putString("parent_type", parentType);
            pVar.k0(bundle);
            e10.e(R.id.container, pVar, null);
            e10.c(null);
            e10.g();
            return Unit.f21786a;
        }
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        this.f33600s0 = (j) new r0(this, x0()).a(j.class);
        this.f33601t0 = (q) new r0(this, x0()).a(q.class);
        this.f33602u0 = (n) new r0(this, x0()).a(n.class);
        r0.b x02 = x0();
        androidx.fragment.app.v f02 = f0();
        this.f33603v0 = (rk.d) a2.p.e(f02, "requireActivity(...)", f02, x02, rk.d.class);
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        o.g(this, new b());
        if (bundle == null) {
            h0 t7 = t();
            androidx.fragment.app.a e10 = a0.a.e(t7, t7);
            Integer num = (Integer) this.f33604w0.getValue();
            ln.c cVar = new ln.c();
            Bundle bundle2 = new Bundle();
            bundle2.putString("arg_gender_key", null);
            bundle2.putBoolean("arg_should_send_event", true);
            if (num != null) {
                bundle2.putInt("arg_gender_position", num.intValue());
            }
            cVar.k0(bundle2);
            e10.e(R.id.container, cVar, null);
            e10.g();
        }
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        i.c cVar;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = go.F;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        go goVar = (go) h1.v.Y(inflater, R.layout.fragment_search, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(goVar, "inflate(...)");
        this.f33605x0 = goVar;
        androidx.fragment.app.v s10 = s();
        if (s10 instanceof i.c) {
            cVar = (i.c) s10;
        } else {
            cVar = null;
        }
        if (cVar != null) {
            go goVar2 = this.f33605x0;
            if (goVar2 != null) {
                cVar.setSupportActionBar(goVar2.D);
                i.a supportActionBar = cVar.getSupportActionBar();
                if (supportActionBar != null) {
                    supportActionBar.p("");
                }
            } else {
                Intrinsics.k("binding");
                throw null;
            }
        }
        go goVar3 = this.f33605x0;
        if (goVar3 != null) {
            View view = goVar3.f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            return view;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void O() {
        this.f33606y0.d();
        super.O();
    }

    @Override // androidx.fragment.app.Fragment
    public final void Y() {
        androidx.fragment.app.v s10 = s();
        if (s10 != null) {
            lj.a.a(s10);
        }
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        go goVar = this.f33605x0;
        if (goVar != null) {
            if (this.f33600s0 != null) {
                goVar.q0();
                go goVar2 = this.f33605x0;
                if (goVar2 != null) {
                    q qVar = this.f33601t0;
                    if (qVar != null) {
                        goVar2.o0(qVar);
                        go goVar3 = this.f33605x0;
                        if (goVar3 != null) {
                            n nVar = this.f33602u0;
                            if (nVar != null) {
                                goVar3.p0(nVar);
                                go goVar4 = this.f33605x0;
                                if (goVar4 != null) {
                                    rk.d dVar = this.f33603v0;
                                    if (dVar != null) {
                                        goVar4.n0(dVar);
                                        j jVar = this.f33600s0;
                                        if (jVar != null) {
                                            hr.h0 r10 = jVar.f17088e.r(vq.b.a());
                                            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                            k h10 = or.c.h(r10, null, null, new c(), 3);
                                            xq.a aVar = this.f33606y0;
                                            or.a.a(h10, aVar);
                                            j jVar2 = this.f33600s0;
                                            if (jVar2 != null) {
                                                hr.h0 r11 = jVar2.f17089f.r(vq.b.a());
                                                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                                or.a.a(or.c.h(r11, null, null, new d(), 3), aVar);
                                                j jVar3 = this.f33600s0;
                                                if (jVar3 != null) {
                                                    hr.h0 r12 = jVar3.f17090i.r(vq.b.a());
                                                    Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                                    or.a.a(or.c.h(r12, null, null, new e(), 3), aVar);
                                                    j jVar4 = this.f33600s0;
                                                    if (jVar4 != null) {
                                                        or.a.a(or.c.h(jVar4.f17091p, null, null, new f(), 3), aVar);
                                                        j jVar5 = this.f33600s0;
                                                        if (jVar5 != null) {
                                                            hr.k j10 = jVar5.f17087d.j();
                                                            Intrinsics.checkNotNullExpressionValue(j10, "distinctUntilChanged(...)");
                                                            or.a.a(or.c.h(j10, null, null, new g(), 3), aVar);
                                                            j jVar6 = this.f33600s0;
                                                            if (jVar6 != null) {
                                                                hr.h0 r13 = jVar6.f17092q.x(sr.a.f31337c).r(vq.b.a());
                                                                Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                                                or.a.a(or.c.h(r13, null, null, new h(), 3), aVar);
                                                                return;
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
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("bottomNavigationViewModel");
                                    throw null;
                                }
                                Intrinsics.k("binding");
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

    @Override // wn.a
    @NotNull
    public final String v0() {
        return "Search";
    }

    @Override // wn.a
    public final void y0() {
        hj.j.t(u0(), "header_menu", "click_cart", "search", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }
}
