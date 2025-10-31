package fo;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import com.uniqlo.ja.catalogue.view.mobile.deeplink.DeepLinkActivity;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;
import com.uniqlo.sg.catalogue.R;
import ij.wn;
import java.io.Serializable;
import jj.he0;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductParentFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class g2 extends Fragment implements ie0, he0 {
    public static final /* synthetic */ int g0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public wi.a f14081f0;

    /* compiled from: ProductParentFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends androidx.activity.p {
        public a() {
            super(true);
        }

        @Override // androidx.activity.p
        public final void a() {
            g2.this.t0();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        wi.a aVar;
        Serializable serializable;
        g2 g2Var = this;
        super.K(bundle);
        if (bundle == null) {
            androidx.fragment.app.h0 t7 = t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            wi.a aVar2 = new wi.a(t7, R.id.product_fragment_container);
            aVar2.f34275i = 0;
            int i10 = t0.f14230b1;
            String productId = g2Var.s0("productId");
            if (productId != null) {
                String s02 = g2Var.s0("colorDisplayCode");
                String s03 = g2Var.s0("sizeDisplayCode");
                String s04 = g2Var.s0("pldDisplayCode");
                String s05 = g2Var.s0("category");
                String s06 = g2Var.s0("sharedElementImageUrl");
                Bundle bundle2 = g2Var.f3302i;
                String str = null;
                if (bundle2 != null) {
                    serializable = bundle2.getSerializable("sharedElementImageSize");
                    aVar = aVar2;
                } else {
                    aVar = aVar2;
                    serializable = null;
                }
                Intrinsics.d(serializable, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.ext.RequestSize");
                lj.m0 sharedElementImageSize = (lj.m0) serializable;
                String s07 = g2Var.s0("priceGroupSequence");
                String s08 = g2Var.s0("alternationType");
                String s09 = g2Var.s0("alternationLength");
                Bundle bundle3 = g2Var.f3302i;
                boolean z10 = false;
                if (bundle3 != null) {
                    z10 = bundle3.getBoolean("fromScan", false);
                }
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(sharedElementImageSize, "sharedElementImageSize");
                t0 t0Var = new t0();
                Bundle bundle4 = new Bundle();
                bundle4.putString("productId", productId);
                bundle4.putString("colorDisplayCode", s02);
                bundle4.putString("sizeDisplayCode", s03);
                bundle4.putString("pldDisplayCode", s04);
                bundle4.putString("category", s05);
                bundle4.putString("sharedElementImageUrl", s06);
                bundle4.putSerializable("sharedElementImageSize", sharedElementImageSize);
                bundle4.putString("priceGroupSequence", s07);
                Bundle bundle5 = t0Var.f3302i;
                if (bundle5 != null) {
                    str = bundle5.getString("semiOrderMode");
                }
                bundle4.putString("semiOrderMode", str);
                bundle4.putString("alternationType", s08);
                bundle4.putString("alternationLength", s09);
                bundle4.putBoolean("fromScan", z10);
                t0Var.k0(bundle4);
                wi.a aVar3 = aVar;
                aVar3.p(zr.o.b(t0Var));
                wi.a.k(aVar3, bundle);
                g2Var = this;
                g2Var.f14081f0 = aVar3;
            } else {
                throw new IllegalStateException("Required value was null.".toString());
            }
        }
        f0().getOnBackPressedDispatcher().a(g2Var, new a());
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = wn.D;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        wn wnVar = (wn) h1.v.Y(inflater, R.layout.fragment_product_parent, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(wnVar, "inflate(...)");
        if (wnVar != null) {
            View view = wnVar.f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            return view;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void W(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        wi.a aVar = this.f14081f0;
        if (aVar != null) {
            aVar.m(outState);
        }
    }

    @Override // jj.he0
    public final wi.a f() {
        return this.f14081f0;
    }

    public final String s0(String str) {
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            return bundle.getString(str);
        }
        return null;
    }

    public final void t0() {
        HomeActivity homeActivity;
        DeepLinkActivity deepLinkActivity;
        HomeActivity homeActivity2;
        DeepLinkActivity deepLinkActivity2;
        NewWebLoginActivity newWebLoginActivity;
        g2 g2Var;
        wi.a aVar;
        try {
            wi.a aVar2 = this.f14081f0;
            if (aVar2 != null) {
                aVar2.f34280n.d(aVar2.f34271d);
            }
        } catch (Exception unused) {
            NewWebLoginActivity newWebLoginActivity2 = null;
            try {
                Fragment fragment = this.D;
                if (fragment != null && (fragment instanceof g2)) {
                    if (fragment instanceof g2) {
                        g2Var = (g2) fragment;
                    } else {
                        g2Var = null;
                    }
                    if (g2Var != null && (aVar = g2Var.f14081f0) != null) {
                        aVar.f34280n.d(aVar.f34271d);
                        return;
                    }
                    return;
                }
                androidx.fragment.app.v s10 = s();
                if (s10 instanceof HomeActivity) {
                    homeActivity2 = (HomeActivity) s10;
                } else {
                    homeActivity2 = null;
                }
                if (homeActivity2 != null) {
                    homeActivity2.E();
                }
                androidx.fragment.app.v s11 = s();
                if (s11 instanceof DeepLinkActivity) {
                    deepLinkActivity2 = (DeepLinkActivity) s11;
                } else {
                    deepLinkActivity2 = null;
                }
                if (deepLinkActivity2 != null) {
                    deepLinkActivity2.x();
                }
                androidx.fragment.app.v s12 = s();
                if (s12 instanceof NewWebLoginActivity) {
                    newWebLoginActivity = (NewWebLoginActivity) s12;
                } else {
                    newWebLoginActivity = null;
                }
                if (newWebLoginActivity != null) {
                    newWebLoginActivity.t();
                }
            } catch (Exception unused2) {
                androidx.fragment.app.v s13 = s();
                if (s13 instanceof HomeActivity) {
                    homeActivity = (HomeActivity) s13;
                } else {
                    homeActivity = null;
                }
                if (homeActivity != null) {
                    homeActivity.E();
                }
                androidx.fragment.app.v s14 = s();
                if (s14 instanceof DeepLinkActivity) {
                    deepLinkActivity = (DeepLinkActivity) s14;
                } else {
                    deepLinkActivity = null;
                }
                if (deepLinkActivity != null) {
                    deepLinkActivity.x();
                }
                androidx.fragment.app.v s15 = s();
                if (s15 instanceof NewWebLoginActivity) {
                    newWebLoginActivity2 = (NewWebLoginActivity) s15;
                }
                if (newWebLoginActivity2 != null) {
                    newWebLoginActivity2.t();
                }
            }
        }
    }
}
