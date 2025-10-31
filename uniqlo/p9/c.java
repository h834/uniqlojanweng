package p9;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.viewpager.widget.ViewPager;
import ar.a;
import com.uniqlo.sg.catalogue.R;
import i9.m1;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CardDeactivateFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class c extends Fragment implements j9.c, j9.d {

    /* renamed from: k0, reason: collision with root package name */
    public static final /* synthetic */ int f27218k0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public g9.h f27219f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public h f27220h0;

    /* renamed from: i0, reason: collision with root package name */
    public m1 f27221i0;

    /* renamed from: j0, reason: collision with root package name */
    @NotNull
    public final xq.a f27222j0 = new xq.a();

    /* compiled from: CardDeactivateFragment.kt */
    /* loaded from: classes.dex */
    public static final class a extends ms.j implements Function1<y9.b, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.b bVar) {
            y9.b it = bVar;
            Intrinsics.checkNotNullParameter(it, "it");
            c cVar = c.this;
            m1 m1Var = cVar.f27221i0;
            if (m1Var != null) {
                y9.c.d(cVar, it, m1Var.f15082e);
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: CardDeactivateFragment.kt */
    /* loaded from: classes.dex */
    public static final class b<T> implements yq.e {
        public b() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            ((ViewPager) c.this.f0().findViewById(R.id.view_pager)).setCurrentItem(0);
        }
    }

    /* compiled from: CardDeactivateFragment.kt */
    /* renamed from: p9.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0365c extends ms.j implements Function1<y9.g, Unit> {
        public C0365c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            c.this.f0().onBackPressed();
            return Unit.f21786a;
        }
    }

    /* compiled from: CardDeactivateFragment.kt */
    /* loaded from: classes.dex */
    public static final class d<T> implements yq.e {
        public d() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            c cVar = c.this;
            Toast.makeText(cVar.g0(), R.string.text_uqpay_withdrawal_complete, 0).show();
            cVar.f0().finish();
        }
    }

    /* compiled from: CardDeactivateFragment.kt */
    /* loaded from: classes.dex */
    public static final class e<T> implements yq.e {
        public e() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            c cVar = c.this;
            g9.h hVar = cVar.f27219f0;
            if (hVar != null) {
                hVar.c("UqpayWithdraw");
                c1 c1Var = new c1();
                androidx.fragment.app.h0 t7 = cVar.t();
                Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
                c1Var.z0(t7, null);
                return;
            }
            Intrinsics.k("paymentHelper");
            throw null;
        }
    }

    /* compiled from: CardDeactivateFragment.kt */
    /* loaded from: classes.dex */
    public static final class f<T> implements yq.e {
        public f() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            d1 d1Var = new d1();
            androidx.fragment.app.h0 t7 = c.this.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            d1Var.z0(t7, null);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.g0;
        if (bVar != null) {
            this.f27220h0 = (h) new androidx.lifecycle.r0(this, bVar).a(h.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        h hVar = this.f27220h0;
        if (hVar != null) {
            cr.k h = or.c.h(a2.p.h(hVar.v(), "observeOn(...)"), null, null, new a(), 3);
            xq.a aVar = this.f27222j0;
            or.a.a(h, aVar);
            h hVar2 = this.f27220h0;
            if (hVar2 != null) {
                hr.h0 r10 = hVar2.f27257s.r(vq.b.a());
                b bVar = new b();
                a.i iVar = ar.a.f6229d;
                a.h hVar3 = ar.a.f6228c;
                or.a.a(or.c.h(a0.a.g(new hr.l(r10, bVar, iVar, hVar3).i(500L, TimeUnit.MILLISECONDS), "observeOn(...)"), null, null, new C0365c(), 3), aVar);
                h hVar4 = this.f27220h0;
                if (hVar4 != null) {
                    hr.h0 r11 = hVar4.f27258t.r(vq.b.a());
                    d dVar = new d();
                    a.m mVar = ar.a.f6230e;
                    xq.b v4 = r11.v(dVar, mVar, hVar3);
                    Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                    or.a.a(v4, aVar);
                    h hVar5 = this.f27220h0;
                    if (hVar5 != null) {
                        xq.b v10 = hVar5.u.r(vq.b.a()).v(new e(), mVar, hVar3);
                        Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                        or.a.a(v10, aVar);
                        h hVar6 = this.f27220h0;
                        if (hVar6 != null) {
                            xq.b v11 = hVar6.f27259v.r(vq.b.a()).v(new f(), mVar, hVar3);
                            Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
                            or.a.a(v11, aVar);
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

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = m1.G;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        m1 m1Var = (m1) h1.v.Y(inflater, R.layout.lib_payment_fragment_card_deactivate, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(m1Var, "inflate(...)");
        this.f27221i0 = m1Var;
        if (m1Var != null) {
            h hVar = this.f27220h0;
            if (hVar != null) {
                m1Var.n0(hVar);
                i.c cVar = (i.c) f0();
                m1 m1Var2 = this.f27221i0;
                if (m1Var2 != null) {
                    cVar.setSupportActionBar(m1Var2.E);
                    i.a supportActionBar = cVar.getSupportActionBar();
                    if (supportActionBar != null) {
                        supportActionBar.m(true);
                    }
                    m1 m1Var3 = this.f27221i0;
                    if (m1Var3 != null) {
                        m1Var3.E.setNavigationOnClickListener(new f4.d(this, 2));
                        m1 m1Var4 = this.f27221i0;
                        if (m1Var4 != null) {
                            return m1Var4.f15082e;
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
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.M = true;
        this.f27222j0.d();
    }

    @Override // j9.d
    public final boolean b() {
        return true;
    }
}
