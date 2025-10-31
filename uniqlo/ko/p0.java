package ko;

import an.o1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a1;
import androidx.lifecycle.r0;
import androidx.viewpager2.widget.ViewPager2;
import com.uniqlo.sg.catalogue.R;
import fo.g2;
import gk.o;
import hr.w0;
import ij.sn;
import java.util.concurrent.TimeUnit;
import ko.j;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import org.jetbrains.annotations.NotNull;
import zl.x3;

/* compiled from: RecommendationListFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class p0 extends wn.a {

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public static final a f21704w0;

    /* renamed from: x0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f21705x0;

    /* renamed from: t0, reason: collision with root package name */
    public x3 f21707t0;

    /* renamed from: s0, reason: collision with root package name */
    @NotNull
    public final an.i f21706s0 = an.j.a(this);

    /* renamed from: u0, reason: collision with root package name */
    @NotNull
    public final xq.a f21708u0 = new xq.a();

    /* renamed from: v0, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f21709v0 = androidx.activity.b.l("create(...)");

    /* compiled from: RecommendationListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: RecommendationListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<o1, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            p0.this.f0().onBackPressed();
            return Unit.f21786a;
        }
    }

    /* compiled from: RecommendationListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<gk.n, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            androidx.fragment.app.h0 h0Var;
            a1 a1Var;
            boolean z10;
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.h == o.a.ACCESS_RESTRICTION) {
                p0 fragment = p0.this;
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                Bundle bundle = new Bundle();
                if (fragment == null || (h0Var = fragment.t()) == null) {
                    h0Var = null;
                }
                if (h0Var != null) {
                    if (fragment != null) {
                        a1Var = fragment.A();
                    } else {
                        a1Var = null;
                    }
                    if (a1Var != null) {
                        bundle.putInt("title", R.string.text_app_error_excessive_access_dialog_title);
                        x3 x3Var = fragment.f21707t0;
                        if (x3Var != null) {
                            String message = x3Var.f38778r.a();
                            if (message.length() == 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                message = fragment.g0().getString(R.string.text_app_error_excessive_access_dialog_description);
                                Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                            }
                            Intrinsics.checkNotNullParameter(message, "message");
                            bundle.putString("message_string", message);
                            bundle.putBoolean("should_dismiss_on_touched_outside", false);
                            h0Var.c0("positive_listener", a1Var, new a1.d(new q0(fragment), 7));
                            bundle.putInt("positive_label", R.string.text_ok);
                            e9.a aVar = new e9.a();
                            aVar.k0(bundle);
                            aVar.z0(fragment.t(), "");
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    } else {
                        throw new IllegalStateException("Required value was null.");
                    }
                } else {
                    throw new IllegalStateException("Required value was null.");
                }
            }
            return Unit.f21786a;
        }
    }

    static {
        ms.l lVar = new ms.l(p0.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentProductListRecommendationBinding;");
        ms.z.f23717a.getClass();
        f21705x0 = new ts.h[]{lVar};
        f21704w0 = new a();
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        x3 x3Var;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        Fragment fragment = this.D;
        if (fragment != null && (fragment instanceof g2)) {
            r0.b x02 = x0();
            Fragment h02 = h0();
            x3Var = (x3) a2.p.d(h02, "requireParentFragment(...)", h02, x02, x3.class);
        } else {
            r0.b x03 = x0();
            androidx.fragment.app.v f02 = f0();
            x3Var = (x3) a2.p.e(f02, "requireActivity(...)", f02, x03, x3.class);
        }
        this.f21707t0 = x3Var;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        Boolean bool;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = sn.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        boolean z10 = false;
        sn snVar = (sn) h1.v.Y(inflater, R.layout.fragment_product_list_recommendation, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(snVar, "inflate(...)");
        this.f21706s0.b(this, f21705x0[0], snVar);
        sn z02 = z0();
        x3 x3Var = this.f21707t0;
        if (x3Var != null) {
            z02.n0(x3Var);
            Bundle bundle2 = this.f3302i;
            if (bundle2 != null) {
                str = bundle2.getString("gender");
            } else {
                str = null;
            }
            Bundle bundle3 = this.f3302i;
            if (bundle3 != null) {
                bool = Boolean.valueOf(bundle3.getBoolean("fromPdp"));
            } else {
                bool = null;
            }
            hj.j u02 = u0();
            if (bool != null) {
                z10 = bool.booleanValue();
            }
            Intrinsics.checkNotNullParameter(this, "frag");
            if (z10) {
                hj.j.j(u02, "/app/similar_items", p0.class.getName(), null, null, null, null, "recommendation", null, 188);
            } else {
                hj.j.j(u02, a0.a.k("/app/you_may_also_like/", str), p0.class.getName(), null, null, null, null, "recommendation", null, 188);
            }
            w0 y10 = this.f21709v0.r(vq.b.a()).y(400L, TimeUnit.MILLISECONDS);
            Intrinsics.checkNotNullExpressionValue(y10, "throttleFirst(...)");
            cr.k h = or.c.h(y10, null, null, new b(), 3);
            xq.a aVar = this.f21708u0;
            or.a.a(h, aVar);
            x3 x3Var2 = this.f21707t0;
            if (x3Var2 != null) {
                or.a.a(or.c.h(a0.a.h(x3Var2.s(), "observeOn(...)"), null, null, new c(), 3), aVar);
                return z0().f15082e;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void O() {
        this.f21708u0.d();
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
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Intrinsics.checkNotNullParameter(view, "view");
        lj.o.f(this).setSupportActionBar(z0().E);
        z0().E.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
        Fragment fragment = this.D;
        if (fragment != null && (fragment instanceof g2)) {
            sn z02 = z0();
            z02.E.setNavigationOnClickListener(new f4.o(this, 11));
        }
        Bundle bundle2 = this.f3302i;
        if (bundle2 != null) {
            str = bundle2.getString("screen");
        } else {
            str = null;
        }
        Bundle bundle3 = this.f3302i;
        if (bundle3 != null) {
            str2 = bundle3.getString("eventId");
        } else {
            str2 = null;
        }
        Bundle bundle4 = this.f3302i;
        if (bundle4 != null) {
            str3 = bundle4.getString("scheme");
        } else {
            str3 = null;
        }
        Bundle bundle5 = this.f3302i;
        if (bundle5 != null) {
            str4 = bundle5.getString("itemIds");
        } else {
            str4 = null;
        }
        Bundle bundle6 = this.f3302i;
        if (bundle6 != null) {
            str5 = bundle6.getString("storeId");
        } else {
            str5 = null;
        }
        Bundle bundle7 = this.f3302i;
        if (bundle7 != null) {
            str6 = bundle7.getString("title");
        } else {
            str6 = null;
        }
        Bundle bundle8 = this.f3302i;
        if (bundle8 != null) {
            str7 = bundle8.getString("gender");
        } else {
            str7 = null;
        }
        j.b bVar = j.f21586h1;
        Boolean a10 = lj.o.a(this, "isDiscountFiler");
        Bundle bundle9 = this.f3302i;
        String str9 = str7;
        if (bundle9 != null) {
            str8 = bundle9.getString("screenType");
        } else {
            str8 = null;
        }
        Boolean a11 = lj.o.a(this, "isNewFilter");
        Boolean a12 = lj.o.a(this, "isLimitedOffer");
        bVar.getClass();
        j jVar = new j();
        Bundle bundle10 = new Bundle();
        bundle10.putString("screen", str);
        bundle10.putString("eventId", str2);
        bundle10.putString("scheme", str3);
        bundle10.putString("itemIds", str4);
        bundle10.putString("storeId", str5);
        bundle10.putString("title", str6);
        bundle10.putString("gender", str9);
        bundle10.putString("screenContext", "Recommendation");
        if (a10 != null) {
            bundle10.putBoolean("isDiscountFiler", a10.booleanValue());
        }
        bundle10.putString("screenType", str8);
        if (a11 != null) {
            bundle10.putBoolean("isNewFilter", a11.booleanValue());
        }
        if (a12 != null) {
            bundle10.putBoolean("isLimitedOffer", a12.booleanValue());
        }
        jVar.k0(bundle10);
        Fragment fragment2 = this.D;
        if (fragment2 != null && (fragment2 instanceof g2)) {
            FrameLayout productListContainer = z0().C;
            Intrinsics.checkNotNullExpressionValue(productListContainer, "productListContainer");
            s0.g(productListContainer);
            ViewPager2 viewPager = z0().F;
            Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
            s0.i(viewPager);
            ViewPager2 viewPager2 = z0().F;
            if (viewPager2.getAdapter() == null) {
                viewPager2.setAdapter(new sn.w(zr.o.b(jVar), this));
                viewPager2.setOffscreenPageLimit(1);
                return;
            }
            return;
        }
        FrameLayout productListContainer2 = z0().C;
        Intrinsics.checkNotNullExpressionValue(productListContainer2, "productListContainer");
        s0.i(productListContainer2);
        ViewPager2 viewPager3 = z0().F;
        Intrinsics.checkNotNullExpressionValue(viewPager3, "viewPager");
        s0.g(viewPager3);
        androidx.fragment.app.a aVar = new androidx.fragment.app.a(w());
        aVar.e(R.id.product_list_container, jVar, j.class.getName());
        aVar.g();
    }

    @Override // wn.a, jj.je0
    public final boolean b() {
        return false;
    }

    @Override // wn.a
    @NotNull
    public final String v0() {
        return "ProductRecommendation";
    }

    @Override // wn.a
    public final void y0() {
        boolean z10;
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            z10 = bundle.getBoolean("fromPdp");
        } else {
            z10 = false;
        }
        if (z10) {
            str = "similar_items";
        } else {
            str = "you_may_also_like";
        }
        hj.j.t(u0(), "header_menu", "click_cart", str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }

    public final sn z0() {
        return (sn) this.f21706s0.a(this, f21705x0[0]);
    }
}
