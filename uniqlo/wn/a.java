package wn;

import a2.p;
import an.e1;
import an.i;
import android.content.Context;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.c1;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import hj.j;
import ij.gs;
import ij.kr;
import ij.oq;
import java.util.HashMap;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import lj.g;
import lj.o;
import lj.s0;
import ms.l;
import ms.z;
import org.jetbrains.annotations.NotNull;
import rk.d;
import t2.m;
import ts.h;
import xq.b;
import yq.e;

/* compiled from: MenuFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class a extends Fragment implements ie0, je0 {

    /* renamed from: r0, reason: collision with root package name */
    public static final /* synthetic */ h<Object>[] f34825r0;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f34826f0;
    public hj.a g0;

    /* renamed from: h0, reason: collision with root package name */
    public j f34827h0;

    /* renamed from: j0, reason: collision with root package name */
    public k f34829j0;

    /* renamed from: k0, reason: collision with root package name */
    public r0.b f34830k0;

    /* renamed from: l0, reason: collision with root package name */
    public jl.h f34831l0;

    /* renamed from: m0, reason: collision with root package name */
    public d f34832m0;

    /* renamed from: i0, reason: collision with root package name */
    @NotNull
    public final xq.a f34828i0 = new xq.a();

    /* renamed from: n0, reason: collision with root package name */
    @NotNull
    public final i f34833n0 = an.j.a(this);

    /* renamed from: o0, reason: collision with root package name */
    @NotNull
    public final i f34834o0 = an.j.a(this);

    /* renamed from: p0, reason: collision with root package name */
    @NotNull
    public final i f34835p0 = an.j.a(this);

    /* renamed from: q0, reason: collision with root package name */
    public boolean f34836q0 = true;

    /* compiled from: MenuFragment.kt */
    /* renamed from: wn.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0501a<T> implements e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ View f34837a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a f34838b;

        public C0501a(View view, a aVar) {
            this.f34837a = view;
            this.f34838b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // yq.e
        public final void accept(Object obj) {
            Pair pair = (Pair) obj;
            HashMap hashMap = (HashMap) pair.f21784a;
            String str = (String) pair.f21785b;
            View view = this.f34837a;
            view.post(new m(this.f34838b, view, hashMap, str, 1));
        }
    }

    static {
        l lVar = new l(a.class, "cartBadgeBinding", "getCartBadgeBinding()Lcom/uniqlo/ja/catalogue/databinding/LayoutCartWithBadgeBinding;");
        z.f23717a.getClass();
        f34825r0 = new h[]{lVar, new l(a.class, "wishlistMenuBinding", "getWishlistMenuBinding()Lcom/uniqlo/ja/catalogue/databinding/LayoutWishlistMenuBinding;"), new l(a.class, "notificationMenuBinding", "getNotificationMenuBinding()Lcom/uniqlo/ja/catalogue/databinding/LayoutNotificationWithBadgeBinding;")};
    }

    @Override // androidx.fragment.app.Fragment
    public void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        jl.h hVar = (jl.h) new r0(this, x0()).a(jl.h.class);
        Intrinsics.checkNotNullParameter(hVar, "<set-?>");
        this.f34831l0 = hVar;
        r0.b x02 = x0();
        v f02 = f0();
        this.f34832m0 = (d) p.e(f02, "requireActivity(...)", f02, x02, d.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x004a  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void L(@NotNull Menu menu, @NotNull MenuInflater inflater) {
        boolean z10;
        wi.a b9;
        Fragment fragment;
        d dVar;
        View actionView;
        int i10;
        View actionView2;
        int i11;
        View actionView3;
        Fragment fragment2;
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        inflater.inflate(R.menu.common_menu, menu);
        boolean z11 = true;
        if (s() instanceof HomeActivity) {
            v s10 = s();
            Intrinsics.d(s10, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity");
            HomeActivity homeActivity = (HomeActivity) s10;
            wi.a b10 = o.b(this);
            if (b10 != null) {
                fragment2 = b10.f();
            } else {
                fragment2 = null;
            }
            boolean z12 = fragment2 instanceof sn.j;
            boolean B = homeActivity.B();
            if (z12 && !B) {
                z10 = true;
                b9 = o.b(this);
                if (b9 == null) {
                    fragment = b9.f();
                } else {
                    fragment = null;
                }
                boolean z13 = fragment instanceof jn.e;
                dVar = this.f34832m0;
                if (dVar == null) {
                    e1 e1Var = (e1) g.a(dVar.f29747s);
                    MenuItem findItem = menu.findItem(R.id.cart);
                    h<?>[] hVarArr = f34825r0;
                    if (findItem != null && (actionView3 = findItem.getActionView()) != null) {
                        actionView3.setOnClickListener(new f4.o(this, 8));
                        c1.a(actionView3, y(R.string.text_cart));
                        int i12 = oq.G;
                        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
                        oq oqVar = (oq) h1.v.s(R.layout.layout_cart_with_badge, actionView3, null);
                        Intrinsics.checkNotNullExpressionValue(oqVar, "bind(...)");
                        h<?> hVar = hVarArr[0];
                        i iVar = this.f34833n0;
                        iVar.b(this, hVar, oqVar);
                        ((oq) iVar.a(this, hVarArr[0])).o0(t0());
                        if (s() instanceof HomeActivity) {
                            ((oq) iVar.a(this, hVarArr[0])).n0(Boolean.valueOf(z10));
                        }
                    }
                    menu.findItem(R.id.notification).setVisible(s() instanceof HomeActivity);
                    menu.findItem(R.id.wishlist).setVisible(s() instanceof HomeActivity);
                    MenuItem findItem2 = menu.findItem(R.id.notification);
                    if (findItem2 != null && (actionView2 = findItem2.getActionView()) != null) {
                        int i13 = kr.G;
                        DataBinderMapperImpl dataBinderMapperImpl2 = h1.g.f15062a;
                        kr krVar = (kr) h1.v.s(R.layout.layout_notification_with_badge, actionView2, null);
                        Intrinsics.checkNotNullExpressionValue(krVar, "bind(...)");
                        h<?> hVar2 = hVarArr[2];
                        i iVar2 = this.f34835p0;
                        iVar2.b(this, hVar2, krVar);
                        View notificationBadge = ((kr) iVar2.a(this, hVarArr[2])).C;
                        Intrinsics.checkNotNullExpressionValue(notificationBadge, "notificationBadge");
                        s0.g(notificationBadge);
                        if (s() != null && !z13) {
                            kr krVar2 = (kr) iVar2.a(this, hVarArr[2]);
                            d dVar2 = this.f34832m0;
                            if (dVar2 != null) {
                                krVar2.o0(dVar2);
                                if (z10) {
                                    i11 = R.drawable.icon_notification_white_outline;
                                } else if (e1Var == e1.NOTIFICATION) {
                                    i11 = R.drawable.icon_notification_filled;
                                } else {
                                    i11 = R.drawable.icon_notification_black_outline;
                                }
                                ((kr) iVar2.a(this, hVarArr[2])).n0(j0.a.getDrawable(f0(), i11));
                            } else {
                                Intrinsics.k("bottomNavigationViewModel");
                                throw null;
                            }
                        }
                    }
                    MenuItem findItem3 = menu.findItem(R.id.wishlist);
                    if (findItem3 != null && (actionView = findItem3.getActionView()) != null) {
                        if (z10 && (s() instanceof HomeActivity)) {
                            d dVar3 = this.f34832m0;
                            if (dVar3 != null) {
                                b v4 = dVar3.E.r(vq.b.a()).v(new C0501a(actionView, this), ar.a.f6230e, ar.a.f6228c);
                                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                this.f34829j0 = (k) v4;
                            } else {
                                Intrinsics.k("bottomNavigationViewModel");
                                throw null;
                            }
                        }
                        if (s() != null && !z13) {
                            int i14 = gs.F;
                            DataBinderMapperImpl dataBinderMapperImpl3 = h1.g.f15062a;
                            gs gsVar = (gs) h1.v.s(R.layout.layout_wishlist_menu, actionView, null);
                            Intrinsics.checkNotNullExpressionValue(gsVar, "bind(...)");
                            h<?> hVar3 = hVarArr[1];
                            i iVar3 = this.f34834o0;
                            iVar3.b(this, hVar3, gsVar);
                            gs gsVar2 = (gs) iVar3.a(this, hVarArr[1]);
                            d dVar4 = this.f34832m0;
                            if (dVar4 != null) {
                                gsVar2.o0(dVar4);
                                if (z10) {
                                    i10 = R.drawable.icon_favourite_white_outline;
                                } else if (e1Var == e1.WISHLIST) {
                                    i10 = R.drawable.icon_favourite_filled;
                                } else {
                                    i10 = R.drawable.icon_favourite_black_outline;
                                }
                                ((gs) iVar3.a(this, hVarArr[1])).n0(j0.a.getDrawable(f0(), i10));
                            } else {
                                Intrinsics.k("bottomNavigationViewModel");
                                throw null;
                            }
                        }
                    }
                    MenuItem findItem4 = menu.findItem(R.id.tutorial);
                    if (s() == null || !z13) {
                        z11 = false;
                    }
                    findItem4.setVisible(z11);
                    return;
                }
                Intrinsics.k("bottomNavigationViewModel");
                throw null;
            }
        }
        z10 = false;
        b9 = o.b(this);
        if (b9 == null) {
        }
        boolean z132 = fragment instanceof jn.e;
        dVar = this.f34832m0;
        if (dVar == null) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void O() {
        this.f34828i0.d();
        k kVar = this.f34829j0;
        if (kVar != null) {
            zq.b.dispose(kVar);
        }
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public void T() {
        this.M = true;
        t0().f20418i.d();
    }

    @Override // androidx.fragment.app.Fragment
    public void V() {
        Fragment fragment;
        this.M = true;
        t0().t();
        wi.a b9 = o.b(this);
        if (b9 != null) {
            fragment = b9.f();
        } else {
            fragment = null;
        }
        if (fragment instanceof sn.j) {
            t0().s(this.f34836q0);
        } else {
            t0().s(false);
        }
        this.f34836q0 = false;
    }

    public boolean b() {
        return true;
    }

    public boolean e() {
        return true;
    }

    public String m() {
        return null;
    }

    @Override // jj.je0
    public final String n() {
        return null;
    }

    @NotNull
    public final hj.a s0() {
        hj.a aVar = this.g0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("analyticsManager");
        throw null;
    }

    @NotNull
    public final jl.h t0() {
        jl.h hVar = this.f34831l0;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.k("cartBadgeViewModel");
        throw null;
    }

    @NotNull
    public final j u0() {
        j jVar = this.f34827h0;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.k("firebaseAnalyticsManager");
        throw null;
    }

    @NotNull
    public abstract String v0();

    @NotNull
    public final fn.a w0() {
        fn.a aVar = this.f34826f0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("navigator");
        throw null;
    }

    @NotNull
    public final r0.b x0() {
        r0.b bVar = this.f34830k0;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    public abstract void y0();
}
