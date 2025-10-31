package cp;

import an.i1;
import an.o1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import hr.h0;
import ij.ep;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StyleHintAllFilterFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends Fragment implements ie0 {

    /* renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ int f11175m0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public r0.b f11176f0;
    public i1 g0;

    /* renamed from: h0, reason: collision with root package name */
    public vm.d f11177h0;

    /* renamed from: i0, reason: collision with root package name */
    public vm.f f11178i0;

    /* renamed from: j0, reason: collision with root package name */
    public wl.i1 f11179j0;

    /* renamed from: k0, reason: collision with root package name */
    public ep f11180k0;

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final xq.a f11181l0 = new xq.a();

    /* compiled from: StyleHintAllFilterFragment.kt */
    /* renamed from: cp.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0149a extends ms.j implements Function1<wm.f, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ cp.b f11182a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ cp.b f11183b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ cp.b f11184c;

        /* renamed from: d, reason: collision with root package name */
        public final /* synthetic */ cp.b f11185d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0149a(cp.b bVar, cp.b bVar2, cp.b bVar3, cp.b bVar4) {
            super(1);
            this.f11182a = bVar;
            this.f11183b = bVar2;
            this.f11184c = bVar3;
            this.f11185d = bVar4;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(wm.f fVar) {
            wm.f fVar2 = fVar;
            for (cp.b bVar : zr.p.e(this.f11182a, this.f11183b, this.f11184c, this.f11185d)) {
                if (bVar.f11189e != fVar2) {
                    gp.b bVar2 = bVar.f11190f;
                    if (bVar2 != null) {
                        if (bVar2.f14952b) {
                            bVar2.s();
                            bVar.y();
                            bVar.z();
                        }
                    } else {
                        Intrinsics.k("expandableGroup");
                        throw null;
                    }
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: StyleHintAllFilterFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<o1, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a.this.f0().onBackPressed();
            return Unit.f21786a;
        }
    }

    /* compiled from: StyleHintAllFilterFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<gk.n, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            a aVar = a.this;
            ep epVar = aVar.f11180k0;
            if (epVar != null) {
                View view = epVar.f15082e;
                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                vm.f fVar = aVar.f11178i0;
                if (fVar != null) {
                    i1 i1Var = aVar.g0;
                    if (i1Var != null) {
                        lj.o.i(aVar, it, view, fVar, i1Var, 0, false, 48);
                        return Unit.f21786a;
                    }
                    Intrinsics.k("networkStateObserver");
                    throw null;
                }
                Intrinsics.k("filterViewModel");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f11176f0;
        if (bVar != null) {
            this.f11177h0 = (vm.d) new r0(this, bVar).a(vm.d.class);
            r0.b bVar2 = this.f11176f0;
            if (bVar2 != null) {
                v f02 = f0();
                this.f11178i0 = (vm.f) a2.p.e(f02, "requireActivity(...)", f02, bVar2, vm.f.class);
                r0.b bVar3 = this.f11176f0;
                if (bVar3 != null) {
                    v f03 = f0();
                    wl.i1 i1Var = (wl.i1) a2.p.e(f03, "requireActivity(...)", f03, bVar3, wl.i1.class);
                    this.f11179j0 = i1Var;
                    vm.f fVar = this.f11178i0;
                    if (fVar != null) {
                        if (i1Var != null) {
                            fVar.A(i1Var.f34528b1);
                            vm.f fVar2 = this.f11178i0;
                            if (fVar2 != null) {
                                wl.i1 i1Var2 = this.f11179j0;
                                if (i1Var2 != null) {
                                    fVar2.z(i1Var2.f34533c1);
                                    return;
                                } else {
                                    Intrinsics.k("productViewModel");
                                    throw null;
                                }
                            }
                            Intrinsics.k("filterViewModel");
                            throw null;
                        }
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                    Intrinsics.k("filterViewModel");
                    throw null;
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
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        vm.f fVar = this.f11178i0;
        if (fVar != null) {
            Bundle bundle2 = this.f3302i;
            if (bundle2 != null) {
                str = bundle2.getString("product_id");
            } else {
                str = null;
            }
            if (str != null) {
                String simpleName = a.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                fVar.y(str, simpleName);
                LayoutInflater from = LayoutInflater.from(u());
                int i10 = ep.J;
                DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
                ep epVar = (ep) h1.v.Y(from, R.layout.fragment_style_hint_all_filter, viewGroup, false, null);
                Intrinsics.checkNotNullExpressionValue(epVar, "inflate(...)");
                this.f11180k0 = epVar;
                if (epVar != null) {
                    vm.f fVar2 = this.f11178i0;
                    if (fVar2 != null) {
                        epVar.n0(fVar2);
                        vm.d dVar = this.f11177h0;
                        if (dVar != null) {
                            cp.b bVar = new cp.b(dVar, wm.f.GENDER);
                            gp.b bVar2 = new gp.b(bVar);
                            vm.f fVar3 = this.f11178i0;
                            if (fVar3 != null) {
                                bVar2.q(new k(fVar3));
                                vm.d dVar2 = this.f11177h0;
                                if (dVar2 != null) {
                                    cp.b bVar3 = new cp.b(dVar2, wm.f.HEIGHT);
                                    gp.b bVar4 = new gp.b(bVar3);
                                    vm.f fVar4 = this.f11178i0;
                                    if (fVar4 != null) {
                                        bVar4.q(new n(fVar4));
                                        vm.d dVar3 = this.f11177h0;
                                        if (dVar3 != null) {
                                            cp.b bVar5 = new cp.b(dVar3, wm.f.SIZE);
                                            gp.b bVar6 = new gp.b(bVar5);
                                            vm.f fVar5 = this.f11178i0;
                                            if (fVar5 != null) {
                                                bVar6.q(new e(fVar5));
                                                vm.d dVar4 = this.f11177h0;
                                                if (dVar4 != null) {
                                                    cp.b bVar7 = new cp.b(dVar4, wm.f.COLOR);
                                                    gp.b bVar8 = new gp.b(bVar7);
                                                    vm.f fVar6 = this.f11178i0;
                                                    if (fVar6 != null) {
                                                        bVar8.q(new h(fVar6));
                                                        gp.e eVar = new gp.e();
                                                        eVar.D(bVar2);
                                                        eVar.D(bVar4);
                                                        eVar.D(bVar6);
                                                        eVar.D(bVar8);
                                                        ep epVar2 = this.f11180k0;
                                                        if (epVar2 != null) {
                                                            epVar2.H.setAdapter(eVar);
                                                            vm.d dVar5 = this.f11177h0;
                                                            if (dVar5 != null) {
                                                                h0 r10 = dVar5.f33508d.r(vq.b.a());
                                                                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                                                cr.k h = or.c.h(r10, null, null, new C0149a(bVar5, bVar7, bVar3, bVar), 3);
                                                                xq.a aVar = this.f11181l0;
                                                                or.a.a(h, aVar);
                                                                vm.f fVar7 = this.f11178i0;
                                                                if (fVar7 != null) {
                                                                    h0 r11 = fVar7.f33518y.r(vq.b.a());
                                                                    Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                                                    or.a.a(or.c.h(r11, null, null, new b(), 3), aVar);
                                                                    vm.f fVar8 = this.f11178i0;
                                                                    if (fVar8 != null) {
                                                                        or.a.a(or.c.h(a0.a.h(fVar8.s(), "observeOn(...)"), null, null, new c(), 3), aVar);
                                                                        ep epVar3 = this.f11180k0;
                                                                        if (epVar3 != null) {
                                                                            View view = epVar3.f15082e;
                                                                            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                                                                            return view;
                                                                        }
                                                                        Intrinsics.k("binding");
                                                                        throw null;
                                                                    }
                                                                    Intrinsics.k("filterViewModel");
                                                                    throw null;
                                                                }
                                                                Intrinsics.k("filterViewModel");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("viewModel");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("binding");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("filterViewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("viewModel");
                                                throw null;
                                            }
                                            Intrinsics.k("filterViewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("filterViewModel");
                                    throw null;
                                }
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                            Intrinsics.k("filterViewModel");
                            throw null;
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    Intrinsics.k("filterViewModel");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            throw new IllegalStateException("Required value was null.".toString());
        }
        Intrinsics.k("filterViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.M = true;
        this.f11181l0.d();
    }
}
