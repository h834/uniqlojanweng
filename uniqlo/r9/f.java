package r9;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.r0;
import ar.a;
import com.uniqlo.sg.catalogue.R;
import g9.h;
import h9.t0;
import i9.y1;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentOnboardingFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class f extends g9.a implements j9.c, j9.d {

    /* renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ int f29514m0 = 0;
    public g9.h g0;

    /* renamed from: h0, reason: collision with root package name */
    public r0.b f29515h0;

    /* renamed from: i0, reason: collision with root package name */
    public i f29516i0;

    /* renamed from: j0, reason: collision with root package name */
    public y1 f29517j0;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final xq.a f29518k0 = new xq.a();

    /* renamed from: l0, reason: collision with root package name */
    public e f29519l0;

    /* compiled from: PaymentOnboardingFragment.kt */
    /* loaded from: classes.dex */
    public static final class a<T> implements yq.e {
        public a() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            y9.b it = (y9.b) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            int i10 = f.f29514m0;
            f fVar = f.this;
            fVar.getClass();
            h onClickYesAction = new h(fVar);
            o9.n onClickNoAction = o9.n.f25743a;
            Intrinsics.checkNotNullParameter(onClickYesAction, "onClickYesAction");
            Intrinsics.checkNotNullParameter(onClickNoAction, "onClickNoAction");
            o9.o oVar = new o9.o(onClickYesAction, onClickNoAction);
            androidx.fragment.app.h0 t7 = fVar.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            oVar.z0(t7, "");
        }
    }

    /* compiled from: PaymentOnboardingFragment.kt */
    /* loaded from: classes.dex */
    public static final class b<T> implements yq.e {
        public b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            f fVar = f.this;
            y1 u02 = fVar.u0();
            u02.E.v(fVar.v0().f29534t + 1, true);
        }
    }

    /* compiled from: PaymentOnboardingFragment.kt */
    /* loaded from: classes.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            f.t0(f.this);
        }
    }

    /* compiled from: PaymentOnboardingFragment.kt */
    /* loaded from: classes.dex */
    public static final class d<T> implements yq.e {
        public d() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Boolean bool = (Boolean) obj;
            f fVar = f.this;
            g9.h hVar = fVar.g0;
            if (hVar != null) {
                h.c cVar = hVar.f14696d;
                if (cVar != null) {
                    Intrinsics.c(bool);
                    cVar.N(bool.booleanValue());
                }
                fVar.f0().finish();
                return;
            }
            Intrinsics.k("paymentHelper");
            throw null;
        }
    }

    public static final void t0(f fVar) {
        i v02 = fVar.v0();
        t0 t0Var = v02.f29530p.f15692b;
        w7.b bVar = t0Var.f15735b;
        dr.j jVar = new dr.j(new ir.d(new ir.f(w7.s.f(t0Var.f15734a.d(bVar.B0(), bVar.getLocale()), t0Var.f15736c), new k(v02)), new l(v02)));
        Intrinsics.checkNotNullExpressionValue(jVar, "ignoreElement(...)");
        xq.b m4 = jVar.o(sr.a.f31337c).l().m();
        Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
        or.a.a(m4, fVar.f29518k0);
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f29515h0;
        if (bVar != null) {
            i iVar = (i) new r0(this, bVar).a(i.class);
            Intrinsics.checkNotNullParameter(iVar, "<set-?>");
            this.f29516i0 = iVar;
            androidx.fragment.app.h0 t7 = t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            this.f29519l0 = new e(t7, new m(v0()), new j(v0()));
            return;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = y1.F;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        y1 y1Var = (y1) h1.v.Y(inflater, R.layout.lib_payment_fragment_onboarding, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(y1Var, "inflate(...)");
        Intrinsics.checkNotNullParameter(y1Var, "<set-?>");
        this.f29517j0 = y1Var;
        y1 u02 = u0();
        v0();
        u02.n0();
        u0().E.setOffscreenPageLimit(3);
        g9.h hVar = this.g0;
        if (hVar != null) {
            h.a aVar = hVar.f14694b;
            if (aVar != null) {
                aVar.b();
            }
            View view = u0().f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            return view;
        }
        Intrinsics.k("paymentHelper");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f29518k0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        i.c cVar = (i.c) f0();
        cVar.setSupportActionBar(u0().D);
        i.a supportActionBar = cVar.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.m(true);
        }
        y1 u02 = u0();
        u02.D.setNavigationOnClickListener(new f4.g(this, 3));
        y1 u03 = u0();
        e eVar = this.f29519l0;
        if (eVar != null) {
            u03.E.setAdapter(eVar);
            u0().E.setCurrentItem(0);
            ms.y yVar = new ms.y();
            y1 u04 = u0();
            u04.E.b(new g(this, yVar));
            y1 u05 = u0();
            u05.C.setViewPager(u0().E);
            hr.h0 r10 = v0().v().r(vq.b.a());
            a aVar = new a();
            a.m mVar = ar.a.f6230e;
            a.h hVar = ar.a.f6228c;
            xq.b v4 = r10.v(aVar, mVar, hVar);
            Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
            xq.a aVar2 = this.f29518k0;
            or.a.a(v4, aVar2);
            i v02 = v0();
            xq.b v10 = v02.f29532r.r(vq.b.a()).v(new b(), mVar, hVar);
            Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
            or.a.a(v10, aVar2);
            i v03 = v0();
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            xq.b v11 = new hr.i0(v03.f29531q.y(500L, timeUnit)).v(new c(), mVar, hVar);
            Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
            or.a.a(v11, aVar2);
            xq.b v12 = v0().f29533s.y(500L, timeUnit).r(vq.b.a()).v(new d(), mVar, hVar);
            Intrinsics.checkNotNullExpressionValue(v12, "subscribe(...)");
            or.a.a(v12, aVar2);
            return;
        }
        Intrinsics.k("pagerAdapter");
        throw null;
    }

    @Override // j9.d
    public final boolean b() {
        return true;
    }

    @NotNull
    public final y1 u0() {
        y1 y1Var = this.f29517j0;
        if (y1Var != null) {
            return y1Var;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @NotNull
    public final i v0() {
        i iVar = this.f29516i0;
        if (iVar != null) {
            return iVar;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
