package hn;

import a2.p;
import an.i1;
import an.o1;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.strictmode.GetTargetFragmentRequestCodeUsageViolation;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import gk.n;
import ij.al;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.k0;
import lj.o;
import ms.z;
import org.jetbrains.annotations.NotNull;
import s1.c;

/* compiled from: AccountLogoutFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends Fragment implements ie0, je0 {

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public static final C0215a f16032l0;

    /* renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f16033m0;

    /* renamed from: f0, reason: collision with root package name */
    public r0.b f16034f0;
    public i1 g0;

    /* renamed from: i0, reason: collision with root package name */
    public sj.f f16036i0;

    /* renamed from: j0, reason: collision with root package name */
    public rk.d f16037j0;

    /* renamed from: h0, reason: collision with root package name */
    @NotNull
    public final an.i f16035h0 = an.j.a(this);

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final xq.a f16038k0 = new xq.a();

    /* compiled from: AccountLogoutFragment.kt */
    /* renamed from: hn.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0215a {
    }

    /* compiled from: AccountLogoutFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<o1, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a fragment = a.this;
            Fragment z10 = fragment.z(true);
            if (z10 != null) {
                c.b bVar = s1.c.f30280a;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                GetTargetFragmentRequestCodeUsageViolation getTargetFragmentRequestCodeUsageViolation = new GetTargetFragmentRequestCodeUsageViolation(fragment);
                s1.c.c(getTargetFragmentRequestCodeUsageViolation);
                c.b a10 = s1.c.a(fragment);
                if (a10.f30282a.contains(c.a.DETECT_TARGET_FRAGMENT_USAGE) && s1.c.e(a10, a.class, GetTargetFragmentRequestCodeUsageViolation.class)) {
                    s1.c.b(a10, getTargetFragmentRequestCodeUsageViolation);
                }
                z10.I(fragment.f3305r, -1, null);
            }
            o.f(fragment).onBackPressed();
            return Unit.f21786a;
        }
    }

    /* compiled from: AccountLogoutFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<o1, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            new sj.g().z0(a.this.t(), null);
            return Unit.f21786a;
        }
    }

    /* compiled from: AccountLogoutFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d<T> implements yq.e {
        public d() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            n it = (n) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            C0215a c0215a = a.f16032l0;
            a aVar = a.this;
            View view = aVar.s0().f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            sj.f fVar = aVar.f16036i0;
            if (fVar != null) {
                i1 i1Var = aVar.g0;
                if (i1Var != null) {
                    o.i(aVar, it, view, fVar, i1Var, 0, false, 48);
                    return;
                } else {
                    Intrinsics.k("networkStateObserver");
                    throw null;
                }
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    static {
        ms.l lVar = new ms.l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentAccountLogoutBinding;");
        z.f23717a.getClass();
        f16033m0 = new ts.h[]{lVar};
        f16032l0 = new C0215a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.f16034f0;
        if (bVar != null) {
            this.f16036i0 = (sj.f) new r0(this, bVar).a(sj.f.class);
            r0.b bVar2 = this.f16034f0;
            if (bVar2 != null) {
                v f02 = f0();
                this.f16037j0 = (rk.d) p.e(f02, "requireActivity(...)", f02, bVar2, rk.d.class);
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
        int i10 = al.F;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        al alVar = (al) h1.v.Y(inflater, R.layout.fragment_account_logout, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(alVar, "inflate(...)");
        this.f16035h0.b(this, f16033m0[0], alVar);
        o.f(this).setSupportActionBar(s0().D);
        s0().D.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
        al s02 = s0();
        sj.f fVar = this.f16036i0;
        if (fVar != null) {
            s02.n0(fVar);
            sj.f fVar2 = this.f16036i0;
            if (fVar2 != null) {
                Resources x10 = x();
                Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                cr.k h = or.c.h(k0.b(fVar2.A, x10), null, null, new b(), 3);
                xq.a aVar = this.f16038k0;
                or.a.a(h, aVar);
                sj.f fVar3 = this.f16036i0;
                if (fVar3 != null) {
                    Resources x11 = x();
                    Intrinsics.checkNotNullExpressionValue(x11, "getResources(...)");
                    or.a.a(or.c.h(k0.b(fVar3.C, x11), null, null, new c(), 3), aVar);
                    sj.f fVar4 = this.f16036i0;
                    if (fVar4 != null) {
                        xq.b v4 = fVar4.s().r(vq.b.a()).v(new d(), ar.a.f6230e, ar.a.f6228c);
                        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                        or.a.a(v4, aVar);
                        sj.f fVar5 = this.f16036i0;
                        if (fVar5 != null) {
                            sj.f.y(fVar5, false, false, 3);
                            View view = s0().f15082e;
                            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                            return view;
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

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f16038k0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            o.f(this).onBackPressed();
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        this.M = true;
        rk.d dVar = this.f16037j0;
        if (dVar != null) {
            dVar.t(-1);
        } else {
            Intrinsics.k("bottomNavViewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        rk.d dVar = this.f16037j0;
        if (dVar != null) {
            dVar.t(1);
        } else {
            Intrinsics.k("bottomNavViewModel");
            throw null;
        }
    }

    @Override // jj.je0
    public final boolean b() {
        return true;
    }

    @Override // jj.je0
    public final boolean e() {
        return false;
    }

    @Override // jj.je0
    public final String m() {
        return null;
    }

    @Override // jj.je0
    public final String n() {
        return null;
    }

    public final al s0() {
        return (al) this.f16035h0.a(this, f16033m0[0]);
    }
}
