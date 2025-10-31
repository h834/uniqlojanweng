package qj;

import a2.p;
import an.i;
import an.i1;
import an.j;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import hr.h0;
import ij.sp;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lj.o;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import pj.g;
import ts.h;

/* compiled from: WithdrawalFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends Fragment implements ie0, je0 {

    /* renamed from: n0, reason: collision with root package name */
    @NotNull
    public static final C0387a f28493n0;

    /* renamed from: o0, reason: collision with root package name */
    public static final /* synthetic */ h<Object>[] f28494o0;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f28495f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public hj.a f28496h0;

    /* renamed from: i0, reason: collision with root package name */
    public i1 f28497i0;

    /* renamed from: j0, reason: collision with root package name */
    public g f28498j0;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final i f28499k0 = j.a(this);

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final xq.a f28500l0 = new xq.a();

    /* renamed from: m0, reason: collision with root package name */
    public rk.d f28501m0;

    /* compiled from: WithdrawalFragment.kt */
    /* renamed from: qj.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0387a {
    }

    static {
        l lVar = new l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentWithdrawalFromAppMembershipBinding;");
        z.f23717a.getClass();
        f28494o0 = new h[]{lVar};
        f28493n0 = new C0387a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.g0;
        if (bVar != null) {
            v f02 = f0();
            this.f28501m0 = (rk.d) p.e(f02, "requireActivity(...)", f02, bVar, rk.d.class);
            l0();
            return;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        r0.b bVar = this.g0;
        if (bVar != null) {
            g gVar = (g) new r0(this, bVar).a(g.class);
            this.f28498j0 = gVar;
            if (gVar != null) {
                h0 r10 = gVar.f27538s.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                k h = or.c.h(r10, null, null, new b(this), 3);
                xq.a aVar = this.f28500l0;
                or.a.a(h, aVar);
                g gVar2 = this.f28498j0;
                if (gVar2 != null) {
                    h0 r11 = gVar2.f27537r.r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                    or.a.a(or.c.h(r11, null, null, new c(this), 3), aVar);
                    g gVar3 = this.f28498j0;
                    if (gVar3 != null) {
                        or.a.a(or.c.h(a0.a.h(gVar3.s(), "observeOn(...)"), null, null, new d(this), 3), aVar);
                        return;
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = sp.F;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        sp spVar = (sp) h1.v.Y(inflater, R.layout.fragment_withdrawal_from_app_membership, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(spVar, "inflate(...)");
        this.f28499k0.b(this, f28494o0[0], spVar);
        sp s02 = s0();
        g gVar = this.f28498j0;
        if (gVar != null) {
            s02.n0(gVar);
            o.f(this).setSupportActionBar(s0().C);
            s0().C.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
            return s0().f15082e;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.M = true;
        this.f28500l0.d();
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
        rk.d dVar = this.f28501m0;
        if (dVar != null) {
            dVar.t(-1);
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        rk.d dVar = this.f28501m0;
        if (dVar != null) {
            dVar.t(1);
        } else {
            Intrinsics.k("bottomNavigationViewModel");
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

    public final sp s0() {
        return (sp) this.f28499k0.a(this, f28494o0[0]);
    }
}
