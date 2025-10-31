package ko;

import an.i1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import ij.qn;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.k3;

/* compiled from: RecentlyViewedListTabFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class o0 extends wn.a {

    /* renamed from: w0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f21693w0;

    /* renamed from: s0, reason: collision with root package name */
    public i1 f21694s0;

    /* renamed from: t0, reason: collision with root package name */
    @NotNull
    public final an.i f21695t0 = an.j.a(this);

    /* renamed from: u0, reason: collision with root package name */
    @NotNull
    public final xq.a f21696u0 = new xq.a();

    /* renamed from: v0, reason: collision with root package name */
    public k3 f21697v0;

    static {
        ms.l lVar = new ms.l(o0.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentProductListRecentlyviewedBinding;");
        ms.z.f23717a.getClass();
        f21693w0 = new ts.h[]{lVar};
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b x02 = x0();
        androidx.fragment.app.v f02 = f0();
        this.f21697v0 = (k3) a2.p.e(f02, "requireActivity(...)", f02, x02, k3.class);
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = qn.E;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        qn qnVar = (qn) h1.v.Y(inflater, R.layout.fragment_product_list_recentlyviewed, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(qnVar, "inflate(...)");
        ts.h<?>[] hVarArr = f21693w0;
        ts.h<?> hVar = hVarArr[0];
        an.i iVar = this.f21695t0;
        iVar.b(this, hVar, qnVar);
        return ((qn) iVar.a(this, hVarArr[0])).f15082e;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void O() {
        this.f21696u0.d();
        super.O();
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            f0().onBackPressed();
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        i.c f10 = lj.o.f(this);
        f10.setSupportActionBar(((qn) this.f21695t0.a(this, f21693w0[0])).D);
        i.a supportActionBar = f10.getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.m(true);
            supportActionBar.n();
        }
        j.f21586h1.getClass();
        j jVar = new j();
        Bundle bundle2 = new Bundle();
        bundle2.putString("screenContext", "RecentlyViewed");
        jVar.k0(bundle2);
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(w());
        aVar.e(R.id.product_list_container, jVar, j.class.getName());
        aVar.g();
        k3 k3Var = this.f21697v0;
        if (k3Var != null) {
            hr.h0 r10 = k3Var.G().r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            or.a.a(or.c.h(r10, null, null, new m0(this), 3), this.f21696u0);
            return;
        }
        Intrinsics.k("tabListViewModel");
        throw null;
    }

    @Override // wn.a
    @NotNull
    public final String v0() {
        return "ProductRecentlyViewed";
    }

    @Override // wn.a
    public final void y0() {
        hj.j.t(u0(), "header_menu", "click_cart", "recently_viewed", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }
}
