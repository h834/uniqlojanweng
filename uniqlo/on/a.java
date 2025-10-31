package on;

import an.i;
import an.j;
import an.o1;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.h0;
import androidx.lifecycle.r0;
import androidx.viewpager.widget.ViewPager;
import com.uniqlo.sg.catalogue.R;
import h1.g;
import h1.v;
import ij.wl;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o;
import mk.z;
import ms.l;
import org.jetbrains.annotations.NotNull;
import ts.h;

/* compiled from: FavoriteFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends wn.a implements ViewPager.i {

    /* renamed from: v0, reason: collision with root package name */
    public static final /* synthetic */ h<Object>[] f26705v0;

    /* renamed from: s0, reason: collision with root package name */
    public z f26706s0;

    /* renamed from: t0, reason: collision with root package name */
    @NotNull
    public final i f26707t0 = j.a(this);

    /* renamed from: u0, reason: collision with root package name */
    @NotNull
    public final xq.a f26708u0 = new xq.a();

    /* compiled from: FavoriteFragment.kt */
    /* renamed from: on.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0348a extends ms.j implements Function1<o1, Unit> {
        public C0348a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            h<Object>[] hVarArr = a.f26705v0;
            a.this.z0().C.setExpanded(true);
            return Unit.f21786a;
        }
    }

    static {
        l lVar = new l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentFavoriteBinding;");
        ms.z.f23717a.getClass();
        f26705v0 = new h[]{lVar};
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        this.f26706s0 = (z) new r0(this, x0()).a(z.class);
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = wl.F;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        i.c cVar = null;
        wl wlVar = (wl) v.Y(inflater, R.layout.fragment_favorite, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(wlVar, "inflate(...)");
        this.f26707t0.b(this, f26705v0[0], wlVar);
        wl z02 = z0();
        h0 t7 = t();
        Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
        Resources x10 = x();
        Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
        z02.E.setAdapter(new c(t7, x10));
        androidx.fragment.app.v s10 = s();
        if (s10 instanceof i.c) {
            cVar = (i.c) s10;
        }
        if (cVar != null) {
            cVar.setSupportActionBar(z0().D);
        }
        z0().E.b(this);
        xn.g.D0.getClass();
        Intrinsics.checkNotNullParameter("wishlist", "eventCategory");
        xn.g gVar = new xn.g();
        gVar.C0 = "wishlist";
        gVar.z0(t(), "NotificationDialogFragment");
        return z0().f15082e;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void O() {
        this.f26708u0.d();
        super.O();
    }

    @Override // androidx.fragment.app.Fragment
    public final void R(boolean z10) {
        if (!z10) {
            o.f(this).setSupportActionBar(z0().D);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        z zVar = this.f26706s0;
        if (zVar != null) {
            hr.h0 r10 = zVar.f23302d.r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            or.a.a(or.c.h(r10, null, null, new C0348a(), 3), this.f26708u0);
            return;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.viewpager.widget.ViewPager.i
    public final void a(int i10) {
        z zVar = this.f26706s0;
        if (zVar != null) {
            zVar.f23302d.c(o1.f1589a);
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // wn.a
    @NotNull
    public final String v0() {
        return "Wishlist";
    }

    @Override // wn.a
    public final void y0() {
        hj.j.t(u0(), "header_menu", "click_cart", "wishlist", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }

    public final wl z0() {
        return (wl) this.f26707t0.a(this, f26705v0[0]);
    }

    @Override // androidx.viewpager.widget.ViewPager.i
    public final void k(int i10) {
    }

    @Override // androidx.viewpager.widget.ViewPager.i
    public final void i(float f10, int i10, int i11) {
    }
}
