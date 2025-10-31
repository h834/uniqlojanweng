package bp;

import a2.p;
import an.i1;
import an.o1;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import d9.r;
import hr.h0;
import ij.gp;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.c1;
import xl.e1;
import xl.r1;
import zr.q;

/* compiled from: StyleHintListFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class g extends Fragment implements ie0, je0 {

    /* renamed from: o0, reason: collision with root package name */
    public static final /* synthetic */ int f6891o0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f6892f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public hj.a f6893h0;

    /* renamed from: i0, reason: collision with root package name */
    public hj.j f6894i0;

    /* renamed from: j0, reason: collision with root package name */
    public i1 f6895j0;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final yr.d f6896k0 = yr.e.a(new i());

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final yr.d f6897l0;

    /* renamed from: m0, reason: collision with root package name */
    public gp f6898m0;

    /* renamed from: n0, reason: collision with root package name */
    @NotNull
    public final xq.a f6899n0;

    /* compiled from: StyleHintListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<vm.f> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final vm.f invoke() {
            g gVar = g.this;
            r0.b bVar = gVar.g0;
            if (bVar != null) {
                v f02 = gVar.f0();
                return (vm.f) p.e(f02, "requireActivity(...)", f02, bVar, vm.f.class);
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    /* compiled from: StyleHintListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<List<? extends r1>, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ j f6901a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(j jVar) {
            super(1);
            this.f6901a = jVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends r1> list) {
            List<? extends r1> list2 = list;
            Intrinsics.c(list2);
            this.f6901a.T(list2);
            return Unit.f21786a;
        }
    }

    /* compiled from: StyleHintListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<d9.c, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.c cVar) {
            int i10 = g.f6891o0;
            g gVar = g.this;
            vm.i t02 = gVar.t0();
            String productId = gVar.s0();
            t02.getClass();
            Intrinsics.checkNotNullParameter(productId, "productId");
            t02.f33529p.Z2(productId, t02.f33532s.f34814b, true);
            return Unit.f21786a;
        }
    }

    /* compiled from: StyleHintListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d<T1, T2, R> implements yq.b {
        public d() {
        }

        @Override // yq.b
        public final Object apply(Object obj, Object obj2) {
            String str;
            List list = (List) obj;
            c1 c1Var = (c1) obj2;
            Intrinsics.c(list);
            List list2 = list;
            ArrayList arrayList = new ArrayList(q.i(list2));
            Iterator it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((r1) it.next()).f36066a);
            }
            Intrinsics.checkNotNullParameter(list, "<this>");
            int indexOf = list.indexOf(c1Var);
            g gVar = g.this;
            fn.a aVar = gVar.f6892f0;
            if (aVar != null) {
                aVar.Q(arrayList, e1.HINT, indexOf);
                String substring = gVar.s0().substring(1, 7);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                hj.a aVar2 = gVar.f6893h0;
                if (aVar2 != null) {
                    String str2 = (String) arrayList.get(indexOf);
                    Bundle bundle = gVar.f3302i;
                    if (bundle != null) {
                        str = bundle.getString("l2Id");
                    } else {
                        str = null;
                    }
                    hj.a.b(aVar2, "Styling", "Click_Styling", "StyleHint", 0L, str, null, null, null, null, null, null, str2, null, null, 122808);
                    hj.j jVar = gVar.f6894i0;
                    if (jVar != null) {
                        hj.j.t(jVar, "stylehint", "click_styling", (String) arrayList.get(indexOf), null, null, substring, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048536);
                        return Unit.f21786a;
                    }
                    Intrinsics.k("firebaseAnalyticsManager");
                    throw null;
                }
                Intrinsics.k("analyticsManager");
                throw null;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: StyleHintListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<wm.f, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(wm.f fVar) {
            wm.f fVar2 = fVar;
            g gVar = g.this;
            fn.a aVar = gVar.f6892f0;
            if (aVar != null) {
                String s02 = gVar.s0();
                Intrinsics.c(fVar2);
                String simpleName = g.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                aVar.O(s02, fVar2, simpleName);
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: StyleHintListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<o1, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            g gVar = g.this;
            fn.a aVar = gVar.f6892f0;
            if (aVar != null) {
                String productId = gVar.s0();
                Intrinsics.checkNotNullParameter(productId, "productId");
                wi.a a10 = aVar.a();
                if (a10 != null) {
                    int i10 = cp.a.f11175m0;
                    Intrinsics.checkNotNullParameter(productId, "productId");
                    cp.a aVar2 = new cp.a();
                    Bundle bundle = new Bundle();
                    bundle.putString("product_id", productId);
                    aVar2.k0(bundle);
                    a10.n(aVar2, a10.f34271d);
                }
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: StyleHintListFragment.kt */
    /* renamed from: bp.g$g, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0079g extends ms.j implements Function1<gk.n, Unit> {
        public C0079g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            g gVar = g.this;
            gp gpVar = gVar.f6898m0;
            if (gpVar != null) {
                View view = gpVar.f15082e;
                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                vm.i t02 = gVar.t0();
                i1 i1Var = gVar.f6895j0;
                if (i1Var != null) {
                    lj.o.i(gVar, it, view, t02, i1Var, 0, false, 48);
                    return Unit.f21786a;
                }
                Intrinsics.k("networkStateObserver");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: StyleHintListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function0<wl.i1> {
        public h() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final wl.i1 invoke() {
            g gVar = g.this;
            r0.b bVar = gVar.g0;
            if (bVar != null) {
                v f02 = gVar.f0();
                return (wl.i1) p.e(f02, "requireActivity(...)", f02, bVar, wl.i1.class);
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    /* compiled from: StyleHintListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function0<vm.i> {
        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final vm.i invoke() {
            g gVar = g.this;
            r0.b bVar = gVar.g0;
            if (bVar != null) {
                return (vm.i) new r0(gVar, bVar).a(vm.i.class);
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    public g() {
        yr.e.a(new h());
        this.f6897l0 = yr.e.a(new a());
        this.f6899n0 = new xq.a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        vm.i t02 = t0();
        tr.a<wm.e> observable = ((vm.f) this.f6897l0.getValue()).f33515v;
        String productId = s0();
        t02.getClass();
        Intrinsics.checkNotNullParameter(observable, "observable");
        Intrinsics.checkNotNullParameter(productId, "productId");
        h0 r10 = observable.r(t02.f33531r);
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, null, null, new vm.h(t02, productId), 3), t02.f29715i);
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = gp.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        gp gpVar = (gp) h1.v.Y(inflater, R.layout.fragment_style_hint_list, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(gpVar, "inflate(...)");
        this.f6898m0 = gpVar;
        if (gpVar != null) {
            gpVar.n0(t0());
            yr.d dVar = this.f6897l0;
            vm.f fVar = (vm.f) dVar.getValue();
            String s02 = s0();
            String simpleName = g.class.getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            fVar.y(s02, simpleName);
            i.c f10 = lj.o.f(this);
            gp gpVar2 = this.f6898m0;
            if (gpVar2 != null) {
                f10.setSupportActionBar(gpVar2.F);
                gp gpVar3 = this.f6898m0;
                if (gpVar3 != null) {
                    gpVar3.F.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
                    vm.i t02 = t0();
                    vm.f fVar2 = (vm.f) dVar.getValue();
                    Resources x10 = x();
                    Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                    j jVar = new j(new k(t02, fVar2, x10), t0(), (vm.f) dVar.getValue());
                    List<r1> F = t0().f33533t.F();
                    if (F != null) {
                        jVar.T(F);
                    }
                    gp gpVar4 = this.f6898m0;
                    if (gpVar4 != null) {
                        RecyclerView list = gpVar4.D;
                        Intrinsics.checkNotNullExpressionValue(list, "list");
                        jVar.P(list);
                        gp gpVar5 = this.f6898m0;
                        if (gpVar5 != null) {
                            DisplayMetrics displayMetrics = x().getDisplayMetrics();
                            Intrinsics.checkNotNullExpressionValue(displayMetrics, "getDisplayMetrics(...)");
                            gpVar5.D.h(new bp.a((int) lj.k.a(1, displayMetrics)));
                            gp gpVar6 = this.f6898m0;
                            if (gpVar6 != null) {
                                RecyclerView list2 = gpVar6.D;
                                Intrinsics.checkNotNullExpressionValue(list2, "list");
                                gp gpVar7 = this.f6898m0;
                                if (gpVar7 != null) {
                                    RecyclerView list3 = gpVar7.D;
                                    Intrinsics.checkNotNullExpressionValue(list3, "list");
                                    gp gpVar8 = this.f6898m0;
                                    if (gpVar8 != null) {
                                        ko.o oVar = new ko.o(list2, new r(list3, jVar, gpVar8.E));
                                        gp gpVar9 = this.f6898m0;
                                        if (gpVar9 != null) {
                                            gpVar9.D.h(oVar);
                                            vm.i t03 = t0();
                                            String productId = s0();
                                            t03.getClass();
                                            Intrinsics.checkNotNullParameter(productId, "productId");
                                            or.a.a(or.c.h(t03.f33529p.F4(productId), null, null, new vm.g(t03), 3), t03.f29715i);
                                            h0 r10 = t0().f33533t.r(vq.b.a());
                                            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                            cr.k h10 = or.c.h(r10, null, null, new b(jVar), 3);
                                            xq.a aVar = this.f6899n0;
                                            or.a.a(h10, aVar);
                                            h0 r11 = jVar.f8179m.r(vq.b.a());
                                            Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                            or.a.a(or.c.h(r11, null, null, new c(), 3), aVar);
                                            xq.b v4 = wq.j.f(t0().f33533t, t0().u, new d()).v(ar.a.f6229d, ar.a.f6230e, ar.a.f6228c);
                                            Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                            or.a.a(v4, aVar);
                                            or.a.a(or.c.h(a0.f.e(t0().f33534v, "observeOn(...)"), null, null, new e(), 3), aVar);
                                            or.a.a(or.c.h(a0.f.e(t0().f33535w, "observeOn(...)"), null, null, new f(), 3), aVar);
                                            or.a.a(or.c.h(a0.a.h(t0().s(), "observeOn(...)"), null, null, new C0079g(), 3), aVar);
                                            gp gpVar10 = this.f6898m0;
                                            if (gpVar10 != null) {
                                                return gpVar10.f15082e;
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

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.M = true;
        this.f6899n0.d();
    }

    @Override // jj.je0
    public final boolean b() {
        return true;
    }

    @Override // jj.je0
    public final boolean e() {
        return true;
    }

    @Override // jj.je0
    public final String m() {
        return null;
    }

    @Override // jj.je0
    public final String n() {
        return null;
    }

    public final String s0() {
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            str = bundle.getString("productId");
        } else {
            str = null;
        }
        if (str != null) {
            Intrinsics.checkNotNullExpressionValue(str, "requireNotNull(...)");
            return str;
        }
        throw new IllegalArgumentException("Required value was null.".toString());
    }

    public final vm.i t0() {
        return (vm.i) this.f6896k0.getValue();
    }
}
