package ko;

import an.e1;
import an.i1;
import an.o1;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.r0;
import androidx.viewpager.widget.ViewPager;
import ar.a;
import com.fastretailing.data.preferences.entity.IqChatSetting;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.sg.catalogue.R;
import hr.w0;
import ij.ov;
import ij.un;
import io.b;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import ko.w;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rj.d;
import vt.a;
import zl.f2;
import zl.f3;
import zl.g3;
import zl.h3;
import zl.i3;
import zl.j3;
import zl.k3;
import zl.l3;
import zl.z1;

/* compiled from: ProductListTabFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class w extends wn.a {

    @NotNull
    public static final a O0;
    public static final /* synthetic */ ts.h<Object>[] P0;

    @NotNull
    public final an.d0 D0;

    @NotNull
    public final tr.b<o1> E0;

    @NotNull
    public final xq.a F0;

    @NotNull
    public final yr.d G0;
    public ko.p H0;
    public String I0;
    public String J0;
    public String K0;
    public int L0;
    public io.b M0;
    public zk.d N0;

    /* renamed from: s0, reason: collision with root package name */
    public i1 f21751s0;

    /* renamed from: t0, reason: collision with root package name */
    public an.a0 f21752t0;

    /* renamed from: u0, reason: collision with root package name */
    public k7.b f21753u0;

    /* renamed from: v0, reason: collision with root package name */
    public f3 f21754v0;

    /* renamed from: x0, reason: collision with root package name */
    public l3 f21756x0;

    /* renamed from: y0, reason: collision with root package name */
    public k3 f21757y0;

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public final an.i f21755w0 = an.j.a(this);

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final yr.d f21758z0 = yr.e.a(new c());

    @NotNull
    public final yr.d A0 = yr.e.a(new t());

    @NotNull
    public final yr.d B0 = yr.e.a(new b());

    @NotNull
    public final yr.d C0 = yr.e.a(new u());

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<zl.x> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final zl.x invoke() {
            Serializable serializable;
            Bundle bundle = w.this.f3302i;
            if (bundle != null) {
                serializable = bundle.getSerializable("productCatalogL3");
            } else {
                serializable = null;
            }
            if (!(serializable instanceof zl.x)) {
                return null;
            }
            return (zl.x) serializable;
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<g3> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final g3 invoke() {
            Serializable serializable;
            Bundle bundle = w.this.f3302i;
            if (bundle != null) {
                serializable = bundle.getSerializable("productTabList");
            } else {
                serializable = null;
            }
            if (!(serializable instanceof g3)) {
                return null;
            }
            return (g3) serializable;
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function0<Boolean> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            Bundle bundle = w.this.f3302i;
            if (bundle != null) {
                return Boolean.valueOf(bundle.getBoolean("is_live_station_available", false));
            }
            return null;
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function0<Unit> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            k3 k3Var = w.this.f21757y0;
            if (k3Var != null) {
                k3Var.E();
                return Unit.f21786a;
            }
            Intrinsics.k("tabListVm");
            throw null;
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function0<Unit> {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            k3 k3Var = w.this.f21757y0;
            if (k3Var != null) {
                k3Var.D();
                return Unit.f21786a;
            }
            Intrinsics.k("tabListVm");
            throw null;
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g<T> implements yq.e {
        public g() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            zl.u uVar = (zl.u) ((HashMap) obj).get(zk.e.L3);
            Unit unit = null;
            w wVar = w.this;
            if (uVar != null) {
                if (Intrinsics.a((Boolean) wVar.G0.getValue(), Boolean.TRUE) && uVar.f38946s) {
                    un z02 = wVar.z0();
                    zk.d dVar = wVar.N0;
                    if (dVar != null) {
                        z02.o0(dVar);
                        z02.n0(uVar);
                        ov ovVar = z02.D;
                        ovVar.o0(0);
                        ovVar.D.getViewTreeObserver().addOnGlobalLayoutListener(new fo.o0(z02, 1));
                    } else {
                        Intrinsics.k("liveStationBannerViewModel");
                        throw null;
                    }
                } else {
                    wVar.D0(false);
                }
                unit = Unit.f21786a;
            }
            if (unit == null) {
                a aVar = w.O0;
                wVar.D0(false);
            }
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<al.b, Unit> {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(al.b bVar) {
            zk.d dVar = w.this.N0;
            if (dVar != null) {
                dVar.f38514s.s(dVar.f38515t);
                return Unit.f21786a;
            }
            Intrinsics.k("liveStationBannerViewModel");
            throw null;
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i<T> implements yq.e {
        public i() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            a aVar = w.O0;
            un z02 = w.this.z0();
            z02.G.setOnTouchListener(new View.OnTouchListener() { // from class: ko.v
                @Override // android.view.View.OnTouchListener
                public final boolean onTouch(View view, MotionEvent motionEvent) {
                    w.a aVar2 = w.O0;
                    return true;
                }
            });
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j<T> implements yq.e {
        public j() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            a aVar = w.O0;
            w.this.z0().G.setOnTouchListener(null);
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<o1, Unit> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            w.this.f0().onBackPressed();
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final l f21769a = new l();

        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            a.C0488a c0488a = vt.a.f33658a;
            it.printStackTrace();
            Unit unit = Unit.f21786a;
            c0488a.b("ProductListTabFragment " + unit, new Object[0]);
            return unit;
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m extends ms.j implements Function1<g3, Unit> {
        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(g3 g3Var) {
            String str;
            boolean z10;
            g3.a aVar;
            String str2;
            TabLayout.g g4;
            boolean z11;
            g3 g3Var2 = g3Var;
            Intrinsics.c(g3Var2);
            a aVar2 = w.O0;
            w wVar = w.this;
            un z02 = wVar.z0();
            Context u = wVar.u();
            Integer num = g3Var2.f38634b;
            String str3 = g3Var2.f38633a;
            if (str3 == null) {
                if (num != null) {
                    int intValue = num.intValue();
                    if (u != null) {
                        str = u.getString(intValue);
                    }
                }
                str = null;
            } else {
                str = str3;
            }
            z02.F.setTitle(str);
            int i10 = 0;
            if (wVar.H0 == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                androidx.fragment.app.h0 t7 = wVar.t();
                Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
                im.e eVar = (im.e) wVar.C0.getValue();
                List<g3.a> list = g3Var2.f38635c;
                if (((g3) wVar.f21758z0.getValue()) != null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                ko.p pVar = new ko.p(t7, eVar, list, z11, (y8.c) wVar.D0.a(wVar, w.P0[1]));
                y listener = new y(g3Var2, wVar);
                Intrinsics.checkNotNullParameter(listener, "listener");
                pVar.f21702n = listener;
                wVar.H0 = pVar;
                Context g0 = wVar.g0();
                if (str3 == null) {
                    if (num != null) {
                        str3 = g0.getString(num.intValue());
                    } else {
                        str3 = null;
                    }
                }
                wVar.I0 = str3;
            }
            wVar.z0().G.setAdapter(wVar.H0);
            wVar.z0().E.setupWithViewPager(wVar.z0().G);
            List<g3.a> list2 = g3Var2.f38635c;
            if (!lj.h.c(list2)) {
                int size = list2.size() - 1;
                View childAt = wVar.z0().E.getChildAt(0);
                Intrinsics.d(childAt, "null cannot be cast to non-null type android.view.ViewGroup");
                View childAt2 = ((ViewGroup) childAt).getChildAt(size);
                if (childAt2 != null) {
                    ViewGroup.LayoutParams layoutParams = childAt2.getLayoutParams();
                    Intrinsics.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    Float valueOf = Float.valueOf(wVar.x().getDimension(R.dimen.xxs_spacer));
                    DisplayMetrics metrics = Resources.getSystem().getDisplayMetrics();
                    Intrinsics.checkNotNullExpressionValue(metrics, "getDisplayMetrics(...)");
                    Intrinsics.checkNotNullParameter(valueOf, "<this>");
                    Intrinsics.checkNotNullParameter(metrics, "metrics");
                    marginLayoutParams.rightMargin = (int) (valueOf.floatValue() * metrics.density);
                    childAt2.setLayoutParams(marginLayoutParams);
                }
            }
            if (!wVar.A0()) {
                wVar.z0().E.setTabMode(0);
            }
            if (z10) {
                for (Object obj : list2) {
                    int i11 = i10 + 1;
                    if (i10 >= 0) {
                        int i12 = ((g3.a) obj).f38637a;
                        Integer num2 = g3Var2.f38636d;
                        if (num2 != null && i12 == num2.intValue() && (g4 = wVar.z0().E.g(i10)) != null) {
                            g4.a();
                        }
                        i10 = i11;
                    } else {
                        zr.p.h();
                        throw null;
                    }
                }
            }
            if (wVar.A0()) {
                if (wVar.z0().E.getSelectedTabPosition() < list2.size() && (aVar = (g3.a) zr.z.w(wVar.z0().E.getSelectedTabPosition(), list2)) != null && (str2 = aVar.f38642f) != null) {
                    wVar.u0().f(wVar, str2, aVar.f38638b);
                }
                ViewPager viewPager = wVar.z0().G;
                Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
                lj.b.t(viewPager, new x(g3Var2, wVar));
            }
            k3 k3Var = wVar.f21757y0;
            if (k3Var != null) {
                hr.h0 r10 = k3Var.G().r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                or.a.a(or.c.h(r10, null, null, new z(wVar), 3), wVar.F0);
                return Unit.f21786a;
            }
            Intrinsics.k("tabListVm");
            throw null;
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final n f21771a = new n();

        public n() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.i(it, "pop fragment error", new Object[0]);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o extends ms.j implements Function1<String, Unit> {
        public o() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            HomeActivity homeActivity;
            String str2 = str;
            w wVar = w.this;
            wi.a b9 = lj.o.b(wVar);
            if (b9 != null) {
                b9.f34280n.d(b9.f34271d);
            }
            if (wVar.s() instanceof HomeActivity) {
                androidx.fragment.app.v s10 = wVar.s();
                if (s10 instanceof HomeActivity) {
                    homeActivity = (HomeActivity) s10;
                } else {
                    homeActivity = null;
                }
                if (homeActivity != null) {
                    homeActivity.D(e1.NAVIGATION);
                }
            } else {
                fn.a w02 = wVar.w0();
                Intrinsics.c(str2);
                w02.h(str2);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class p extends ms.j implements Function1<d.a, Unit> {
        public p() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d.a aVar) {
            String str;
            d.a aVar2 = aVar;
            w wVar = w.this;
            if (wVar.L0 == 0) {
                str = "";
            } else {
                str = wVar.J0;
            }
            k3 k3Var = wVar.f21757y0;
            if (k3Var != null) {
                an.a0 a0Var = wVar.f21752t0;
                if (a0Var != null) {
                    String str2 = a0Var.q0() + "?pageInfo=l3&appType=native_app&gender=" + wVar.K0 + "&category=" + wVar.I0 + "&subCategory=" + str;
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    k3Var.u = str2;
                    k7.b bVar = wVar.f21753u0;
                    if (bVar != null) {
                        String url = bVar.i(false);
                        k3 k3Var2 = wVar.f21757y0;
                        if (k3Var2 != null) {
                            String value = "fr-app-session-id=" + k3Var2.f29727v;
                            Intrinsics.checkNotNullParameter(url, "url");
                            Intrinsics.checkNotNullParameter(value, "value");
                            dr.o k10 = k3Var2.f38720y.f(url, value).k(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
                            or.a.a(or.c.j(k10, null, new j3(k3Var2), 1), k3Var2.f29715i);
                            if (Intrinsics.a(aVar2, d.a.b.f29730a)) {
                                wVar.u0().b("l3");
                            }
                            if (Intrinsics.a(aVar2, d.a.C0414a.f29729a)) {
                                wVar.u0().a("l3");
                            }
                            return Unit.f21786a;
                        }
                        Intrinsics.k("tabListVm");
                        throw null;
                    }
                    Intrinsics.k("endpoint");
                    throw null;
                }
                Intrinsics.k("featureFlagsConfiguration");
                throw null;
            }
            Intrinsics.k("tabListVm");
            throw null;
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class q extends ms.j implements Function1<o1, Unit> {
        public q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            w wVar = w.this;
            boolean z10 = wVar.f0() instanceof HomeActivity;
            fn.a w02 = wVar.w0();
            k3 k3Var = wVar.f21757y0;
            if (k3Var != null) {
                w02.l(k3Var.u);
                return Unit.f21786a;
            }
            Intrinsics.k("tabListVm");
            throw null;
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class r extends ms.j implements Function1<String, Unit> {
        public r() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String it = str;
            Intrinsics.checkNotNullParameter(it, "it");
            a aVar = w.O0;
            w.this.B0(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class s<T> implements yq.e {
        public s() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Boolean bool = (Boolean) obj;
            Intrinsics.c(bool);
            if (bool.booleanValue()) {
                w wVar = w.this;
                if (!wVar.A0()) {
                    wVar.u0().c();
                }
            }
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class t extends ms.j implements Function0<z1> {
        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final z1 invoke() {
            Serializable serializable;
            Bundle bundle = w.this.f3302i;
            if (bundle != null) {
                serializable = bundle.getSerializable("productPickupList");
            } else {
                serializable = null;
            }
            if (!(serializable instanceof z1)) {
                return null;
            }
            return (z1) serializable;
        }
    }

    /* compiled from: ProductListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class u extends ms.j implements Function0<im.e> {
        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final im.e invoke() {
            Serializable serializable;
            Bundle bundle = w.this.f3302i;
            if (bundle != null) {
                serializable = bundle.getSerializable("search_kind");
            } else {
                serializable = null;
            }
            if (!(serializable instanceof im.e)) {
                return null;
            }
            return (im.e) serializable;
        }
    }

    static {
        ms.l lVar = new ms.l(w.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentProductListTabBinding;");
        ms.z.f23717a.getClass();
        P0 = new ts.h[]{lVar, new ms.r(w.class, "storeSelectionScenario", "getStoreSelectionScenario()Lcom/fastretailing/data/store/entity/local/StoreSelectionScenario;")};
        O0 = new a();
    }

    public w() {
        y8.c cVar = y8.c.O2O;
        Intrinsics.checkNotNullParameter("store_selection_scenario", "key");
        this.D0 = new an.d0("store_selection_scenario", cVar);
        this.E0 = androidx.activity.b.l("create(...)");
        this.F0 = new xq.a();
        this.G0 = yr.e.a(new d());
        this.I0 = "";
        this.J0 = "";
        this.K0 = "";
    }

    public final boolean A0() {
        if (((z1) this.A0.getValue()) != null) {
            return true;
        }
        return false;
    }

    public final void B0(String str) {
        boolean z10;
        io.b bVar = this.M0;
        if (bVar != null) {
            aj.h hVar = bVar.f17161b;
            hVar.j();
            hVar.n(bVar.f17160a);
        }
        io.b bVar2 = null;
        this.M0 = null;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return;
        }
        if (A0()) {
            k3 k3Var = this.f21757y0;
            if (k3Var != null) {
                k3Var.f29723q.s(Boolean.FALSE);
                return;
            } else {
                Intrinsics.k("tabListVm");
                throw null;
            }
        }
        Context u10 = u();
        if (u10 != null) {
            bVar2 = b.a.a(u10, this);
        }
        this.M0 = bVar2;
        if (bVar2 != null) {
            FloatingActionButton iqChatButton = z0().C.C;
            Intrinsics.checkNotNullExpressionValue(iqChatButton, "iqChatButton");
            io.b.a(bVar2, iqChatButton, str, new e(), new f());
        }
    }

    public final void C0() {
        if (Intrinsics.a((Boolean) this.G0.getValue(), Boolean.TRUE)) {
            zk.d dVar = this.N0;
            if (dVar != null) {
                xq.b v4 = dVar.f38516v.r(vq.b.a()).v(new g(), ar.a.f6230e, ar.a.f6228c);
                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                xq.a aVar = this.F0;
                or.a.a(v4, aVar);
                zk.d dVar2 = this.N0;
                if (dVar2 != null) {
                    hr.h0 r10 = dVar2.f38512q.r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                    or.a.a(or.c.h(r10, null, null, new h(), 3), aVar);
                    zk.d dVar3 = this.N0;
                    if (dVar3 != null) {
                        dVar3.x();
                        zk.d dVar4 = this.N0;
                        if (dVar4 != null) {
                            dVar4.f38511p.f0();
                            return;
                        } else {
                            Intrinsics.k("liveStationBannerViewModel");
                            throw null;
                        }
                    }
                    Intrinsics.k("liveStationBannerViewModel");
                    throw null;
                }
                Intrinsics.k("liveStationBannerViewModel");
                throw null;
            }
            Intrinsics.k("liveStationBannerViewModel");
            throw null;
        }
        D0(false);
    }

    public final void D0(boolean z10) {
        if (s() instanceof HomeActivity) {
            ((HomeActivity) f0()).L(false);
        }
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        l3 l3Var;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        yr.d dVar = this.A0;
        z1 z1Var = (z1) dVar.getValue();
        yr.d dVar2 = this.B0;
        if (z1Var != null) {
            l3Var = (l3) new r0(this, x0()).a(f2.class);
        } else if (((zl.x) dVar2.getValue()) != null) {
            l3Var = (l3) new r0(this, x0()).a(zl.y.class);
        } else {
            l3Var = (l3) new r0(this, x0()).a(zl.d0.class);
        }
        this.f21756x0 = l3Var;
        r0.b x02 = x0();
        androidx.fragment.app.v f02 = f0();
        this.N0 = (zk.d) a2.p.e(f02, "requireActivity(...)", f02, x02, zk.d.class);
        this.f21757y0 = (k3) new r0(this, x0()).a(k3.class);
        l3 l3Var2 = this.f21756x0;
        if (l3Var2 != null) {
            l3Var2.j((g3) this.f21758z0.getValue(), (z1) dVar.getValue(), (zl.x) dVar2.getValue(), (y8.c) this.D0.a(this, P0[1]), context);
            return;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = un.K;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        un unVar = (un) h1.v.Y(inflater, R.layout.fragment_product_list_tab, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(unVar, "inflate(...)");
        this.f21755w0.b(this, P0[0], unVar);
        un z02 = z0();
        k3 k3Var = this.f21757y0;
        if (k3Var != null) {
            z02.p0(k3Var);
            k3 k3Var2 = this.f21757y0;
            if (k3Var2 != null) {
                String d5 = k3Var2.f38720y.d();
                Intrinsics.checkNotNullParameter(d5, "<set-?>");
                k3Var2.f29727v = d5;
                if (bundle == null && this.H0 == null) {
                    if (this.f21754v0 != null) {
                        f3.f38606c.clear();
                        f3.f38607d.clear();
                    } else {
                        Intrinsics.k("filterManager");
                        throw null;
                    }
                }
                return z0().f15082e;
            }
            Intrinsics.k("tabListVm");
            throw null;
        }
        Intrinsics.k("tabListVm");
        throw null;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void O() {
        this.F0.d();
        super.O();
    }

    @Override // androidx.fragment.app.Fragment
    public final void R(boolean z10) {
        if (s() instanceof HomeActivity) {
            androidx.fragment.app.v s10 = s();
            Intrinsics.d(s10, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity");
            if (((HomeActivity) s10).N.contains(w.class.getSimpleName())) {
                if (z10) {
                    androidx.fragment.app.v s11 = s();
                    Intrinsics.d(s11, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity");
                    sn.g gVar = ((HomeActivity) s11).B;
                    if (gVar != null) {
                        gVar.b();
                        D0(false);
                        return;
                    } else {
                        Intrinsics.k("helper");
                        throw null;
                    }
                }
                C0();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            this.E0.c(o1.f1589a);
            return true;
        }
        return false;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        if (!A0()) {
            k3 k3Var = this.f21757y0;
            if (k3Var != null) {
                k3Var.f29724r.c(Boolean.FALSE);
            } else {
                Intrinsics.k("tabListVm");
                throw null;
            }
        }
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void V() {
        super.V();
        k3 k3Var = this.f21757y0;
        if (k3Var != null) {
            k3Var.F(k3Var.y());
            if (!A0()) {
                k3 k3Var2 = this.f21757y0;
                if (k3Var2 != null) {
                    Boolean bool = k3Var2.f29723q.f15070b;
                    if (bool != null) {
                        k3Var2.f29724r.c(bool);
                    }
                } else {
                    Intrinsics.k("tabListVm");
                    throw null;
                }
            }
            C0();
            return;
        }
        Intrinsics.k("tabListVm");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Y() {
        this.M = true;
        D0(false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        zl.w wVar;
        Intrinsics.checkNotNullParameter(view, "view");
        lj.o.f(this).setSupportActionBar(z0().F);
        z0().F.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
        w0 y10 = this.E0.r(vq.b.a()).y(400L, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(y10, "throttleFirst(...)");
        int i10 = 3;
        cr.k h10 = or.c.h(y10, null, null, new k(), 3);
        xq.a aVar = this.F0;
        or.a.a(h10, aVar);
        l3 l3Var = this.f21756x0;
        if (l3Var != null) {
            hr.h0 r10 = l3Var.i().r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            or.a.a(or.c.h(r10, l.f21769a, null, new m(), 2), aVar);
            l3 l3Var2 = this.f21756x0;
            if (l3Var2 != null) {
                if (l3Var2 instanceof zl.w) {
                    wVar = (zl.w) l3Var2;
                } else {
                    wVar = null;
                }
                if (wVar != null) {
                    or.a.a(or.c.h(a0.f.e(wVar.a(), "observeOn(...)"), n.f21771a, null, new o(), 2), aVar);
                }
                k3 k3Var = this.f21757y0;
                if (k3Var != null) {
                    hr.h0 r11 = k3Var.f29725s.r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                    or.a.a(or.c.h(r11, null, null, new p(), 3), aVar);
                    k3 k3Var2 = this.f21757y0;
                    if (k3Var2 != null) {
                        hr.h0 r12 = k3Var2.f29728w.r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                        or.a.a(or.c.h(r12, null, null, new q(), 3), aVar);
                        k3 k3Var3 = this.f21757y0;
                        if (k3Var3 != null) {
                            or.a.a(or.c.h(a2.p.h(k3Var3.C(), "observeOn(...)"), null, null, new r(), 3), aVar);
                            k3 k3Var4 = this.f21757y0;
                            if (k3Var4 != null) {
                                hr.k j10 = k3Var4.f29724r.j();
                                s sVar = new s();
                                a.m mVar = ar.a.f6230e;
                                a.h hVar = ar.a.f6228c;
                                xq.b v4 = j10.v(sVar, mVar, hVar);
                                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                or.a.a(v4, aVar);
                                k3 k3Var5 = this.f21757y0;
                                if (k3Var5 != null) {
                                    if (k3Var5.f38721z.V0()) {
                                        wq.j<wk.a> source1 = k3Var5.A.V3("l3");
                                        wq.j<IqChatSetting> source2 = k3Var5.f29722p.y();
                                        Intrinsics.checkNotNullParameter(source1, "source1");
                                        Intrinsics.checkNotNullParameter(source2, "source2");
                                        wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
                                        Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
                                        hr.h0 r13 = f10.j().r(vq.b.a());
                                        Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                        or.a.a(or.c.h(r13, h3.f38661a, null, new i3(k3Var5), 2), k3Var5.f29715i);
                                    } else {
                                        Boolean bool = Boolean.FALSE;
                                        k3Var5.f29723q.s(bool);
                                        k3Var5.f29724r.c(bool);
                                        k3Var5.x();
                                    }
                                    z0().C.C.addOnLayoutChangeListener(new f4.n(this, i10));
                                    if (A0()) {
                                        k3 k3Var6 = this.f21757y0;
                                        if (k3Var6 != null) {
                                            k3Var6.f29723q.s(Boolean.FALSE);
                                            k3 k3Var7 = this.f21757y0;
                                            if (k3Var7 != null) {
                                                k3Var7.x();
                                            } else {
                                                Intrinsics.k("tabListVm");
                                                throw null;
                                            }
                                        } else {
                                            Intrinsics.k("tabListVm");
                                            throw null;
                                        }
                                    } else {
                                        k3 k3Var8 = this.f21757y0;
                                        if (k3Var8 != null) {
                                            Intrinsics.checkNotNullParameter("l3", "page");
                                            Intrinsics.checkNotNullParameter("app", "appType");
                                            k3Var8.A.C1("l3");
                                        } else {
                                            Intrinsics.k("tabListVm");
                                            throw null;
                                        }
                                    }
                                    k3 k3Var9 = this.f21757y0;
                                    if (k3Var9 != null) {
                                        xq.b v10 = k3Var9.G.r(vq.b.a()).v(new i(), mVar, hVar);
                                        Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                                        or.a.a(v10, aVar);
                                        k3 k3Var10 = this.f21757y0;
                                        if (k3Var10 != null) {
                                            xq.b v11 = k3Var10.H.r(vq.b.a()).v(new j(), mVar, hVar);
                                            Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
                                            or.a.a(v11, aVar);
                                            return;
                                        }
                                        Intrinsics.k("tabListVm");
                                        throw null;
                                    }
                                    Intrinsics.k("tabListVm");
                                    throw null;
                                }
                                Intrinsics.k("tabListVm");
                                throw null;
                            }
                            Intrinsics.k("tabListVm");
                            throw null;
                        }
                        Intrinsics.k("tabListVm");
                        throw null;
                    }
                    Intrinsics.k("tabListVm");
                    throw null;
                }
                Intrinsics.k("tabListVm");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // wn.a, jj.je0
    public final boolean b() {
        return false;
    }

    @Override // wn.a
    @NotNull
    public final String v0() {
        l3 l3Var = this.f21756x0;
        if (l3Var != null) {
            if (l3Var instanceof zl.d0) {
                return "ProductCategory";
            }
            return "ProductPickUp";
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // wn.a
    public final void y0() {
        hj.j.t(u0(), "header_menu", "click_cart", "search_result", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }

    public final un z0() {
        return (un) this.f21755w0.a(this, P0[0]);
    }
}
