package fo;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.os.Handler;
import android.view.Display;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.k;
import androidx.lifecycle.r0;
import com.uniqlo.ja.catalogue.view.mobile.product.ProductImageViewPager;
import com.uniqlo.sg.catalogue.R;
import dn.g;
import ij.on;
import java.util.ArrayList;
import java.util.Iterator;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import w7.v;

/* compiled from: ProductImageFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class o1 extends Fragment implements ie0, je0 {

    /* renamed from: p0, reason: collision with root package name */
    @NotNull
    public static final a f14176p0;

    /* renamed from: q0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f14177q0;
    public yl.a g0;

    /* renamed from: h0, reason: collision with root package name */
    public wl.i1 f14179h0;

    /* renamed from: i0, reason: collision with root package name */
    public r0.b f14180i0;

    /* renamed from: j0, reason: collision with root package name */
    public an.r f14181j0;

    /* renamed from: k0, reason: collision with root package name */
    public OkHttpClient f14182k0;

    /* renamed from: l0, reason: collision with root package name */
    public an.i1 f14183l0;

    /* renamed from: m0, reason: collision with root package name */
    public z1 f14184m0;

    /* renamed from: o0, reason: collision with root package name */
    public rk.d f14186o0;

    /* renamed from: f0, reason: collision with root package name */
    @NotNull
    public final an.i f14178f0 = an.j.a(this);

    /* renamed from: n0, reason: collision with root package name */
    @NotNull
    public final xq.a f14185n0 = new xq.a();

    /* compiled from: ProductImageFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: ProductImageFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends y4.z {
        public b() {
        }

        @Override // y4.w.d
        public final void c(@NotNull y4.w transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
            o1 o1Var = o1.this;
            if (!o1Var.W.f3764d.isAtLeast(k.b.STARTED)) {
                return;
            }
            a aVar = o1.f14176p0;
            o1Var.s0().E.setVisibility(0);
            new Handler().postDelayed(new androidx.activity.e(o1Var, 19), 1000L);
        }
    }

    /* compiled from: ProductImageFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<Boolean> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            o1 o1Var = o1.this;
            wl.i1 i1Var = o1Var.f14179h0;
            if (i1Var != null) {
                i1Var.f34549f3 = o1Var.s0().E.getCurrentItem();
                return Boolean.FALSE;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductImageFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<dn.f, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(dn.f fVar) {
            dn.f status = fVar;
            Intrinsics.checkNotNullParameter(status, "status");
            dn.g gVar = dn.g.f12149c;
            boolean b9 = g.a.b(status);
            z1 z1Var = o1.this.f14184m0;
            if (z1Var != null) {
                z1Var.f14417m = b9;
                if (b9) {
                    z1Var.h();
                } else {
                    z1Var.p(z1Var.h);
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductImageFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<an.o1, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(an.o1 o1Var) {
            o1 o1Var2 = o1.this;
            wl.i1 i1Var = o1Var2.f14179h0;
            if (i1Var != null) {
                i1Var.f34549f3 = o1Var2.s0().E.getCurrentItem();
                o1Var2.f0().onBackPressed();
                return Unit.f21786a;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
    }

    /* compiled from: ProductImageFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<Boolean, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean bool2 = bool;
            a aVar = o1.f14176p0;
            on s02 = o1.this.s0();
            Intrinsics.c(bool2);
            s02.D.setDragEnabled(bool2.booleanValue());
            return Unit.f21786a;
        }
    }

    static {
        ms.l lVar = new ms.l(o1.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentProductImageBinding;");
        ms.z.f23717a.getClass();
        f14177q0 = new ts.h[]{lVar};
        f14176p0 = new a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f14180i0;
        y4.w wVar = null;
        if (bVar != null) {
            this.g0 = (yl.a) new androidx.lifecycle.r0(this, bVar).a(yl.a.class);
            r0.b bVar2 = this.f14180i0;
            if (bVar2 != null) {
                Fragment h02 = h0();
                this.f14179h0 = (wl.i1) a2.p.d(h02, "requireParentFragment(...)", h02, bVar2, wl.i1.class);
                r0.b bVar3 = this.f14180i0;
                if (bVar3 != null) {
                    androidx.fragment.app.v f02 = f0();
                    this.f14186o0 = (rk.d) a2.p.e(f02, "requireActivity(...)", f02, bVar3, rk.d.class);
                    Fragment.d dVar = this.R;
                    if (dVar == null) {
                        obj = null;
                    } else {
                        obj = dVar.f3326l;
                    }
                    if (obj instanceof y4.w) {
                        wVar = (y4.w) obj;
                    }
                    if (wVar != null) {
                        wVar.b(new b());
                        return;
                    }
                    return;
                }
                Intrinsics.k("viewModelFactory");
                throw null;
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        lj.o.g(this, new c());
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i10;
        int i11;
        float f10;
        ArrayList productImageList;
        wl.i1 i1Var;
        String str;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i12 = on.L;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        int i13 = 0;
        on onVar = (on) h1.v.Y(inflater, R.layout.fragment_product_image, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(onVar, "inflate(...)");
        this.f14178f0.b(this, f14177q0[0], onVar);
        s0().j0(A());
        on s02 = s0();
        yl.a aVar = this.g0;
        if (aVar != null) {
            s02.q0(aVar);
            on s03 = s0();
            v.a aVar2 = w7.v.Companion;
            wl.i1 i1Var2 = this.f14179h0;
            if (i1Var2 != null) {
                String f02 = i1Var2.f0();
                aVar2.getClass();
                s03.n0(v.a.a(f02));
                on s04 = s0();
                int identifier = x().getIdentifier("status_bar_height", "dimen", "android");
                if (identifier > 0) {
                    i10 = x().getDimensionPixelSize(identifier);
                } else {
                    i10 = 0;
                }
                s04.p0(Integer.valueOf(i10));
                s0().o0(Integer.valueOf(t0()));
                wl.i1 i1Var3 = this.f14179h0;
                if (i1Var3 != null) {
                    h1.l lVar = i1Var3.f34571k2;
                    ArrayList imageUrls = new ArrayList(zr.q.i(lVar));
                    Iterator<T> it = lVar.iterator();
                    while (it.hasNext()) {
                        imageUrls.add(((xl.l0) it.next()).f35966a);
                    }
                    Bundle bundle2 = this.f3302i;
                    if (bundle2 != null) {
                        i13 = bundle2.getInt("selectedViewPagerPosition");
                    }
                    if (imageUrls.size() == 1) {
                        i11 = i13;
                    } else {
                        i11 = i13 - 1;
                    }
                    ProductImageViewPager productImageViewPager = s0().E;
                    productImageViewPager.setVisibility(4);
                    Point point = new Point();
                    f0().getWindowManager().getDefaultDisplay().getSize(point);
                    float f11 = point.x;
                    float t02 = point.y + t0();
                    if (f11 > t02) {
                        f10 = f11 / t02;
                    } else {
                        f10 = t02 / f11;
                    }
                    Context g0 = g0();
                    Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
                    yl.a aVar3 = this.g0;
                    if (aVar3 != null) {
                        wl.i1 i1Var4 = this.f14179h0;
                        if (i1Var4 != null) {
                            OkHttpClient okHttpClient = this.f14182k0;
                            if (okHttpClient != null) {
                                z1 z1Var = new z1(g0, aVar3, i1Var4, okHttpClient, f10, i13);
                                if (lVar.size() > 1) {
                                    productImageList = zr.z.D(zr.o.b(zr.z.t(lVar)), zr.z.D(lVar, zr.o.b(zr.z.A(lVar))));
                                } else {
                                    productImageList = lVar;
                                }
                                Intrinsics.checkNotNullParameter(productImageList, "productImageList");
                                ArrayList arrayList = z1Var.f14413i;
                                arrayList.clear();
                                arrayList.addAll(productImageList);
                                z1Var.h();
                                yl.a aVar4 = this.g0;
                                if (aVar4 != null) {
                                    Intrinsics.checkNotNullParameter(imageUrls, "imageUrls");
                                    h1.l lVar2 = aVar4.f37604d;
                                    lVar2.clear();
                                    lVar2.addAll(imageUrls);
                                    if (lVar2.size() > 1) {
                                        aVar4.f37605e.s(true);
                                    }
                                    this.f14184m0 = z1Var;
                                    productImageViewPager.setAdapter(z1Var);
                                    productImageViewPager.setCurrentItem(i13);
                                    productImageViewPager.setOffscreenPageLimit(lVar.size());
                                    ArrayList arrayList2 = productImageViewPager.f5877c0;
                                    if (arrayList2 != null) {
                                        arrayList2.clear();
                                    }
                                    productImageViewPager.b(new p1(this, lVar));
                                    try {
                                        i1Var = this.f14179h0;
                                    } catch (Exception e10) {
                                        te.c a10 = te.c.a();
                                        wl.i1 i1Var5 = this.f14179h0;
                                        if (i1Var5 != null) {
                                            a10.b("selectedSkuCode: " + i1Var5.E3);
                                            a10.b("imageUrls: " + imageUrls);
                                            a10.b("selectedPosition: " + i11);
                                            a10.c(e10);
                                            androidx.fragment.app.v s10 = s();
                                            if (s10 != null) {
                                                s10.finish();
                                            }
                                        } else {
                                            Intrinsics.k("productViewModel");
                                            throw null;
                                        }
                                    }
                                    if (i1Var != null) {
                                        if (i1Var.m4) {
                                            str = "";
                                        } else {
                                            str = (String) imageUrls.get(i11);
                                        }
                                        String str2 = str;
                                        ImageView productImagePlaceHolder = s0().G;
                                        Intrinsics.checkNotNullExpressionValue(productImagePlaceHolder, "productImagePlaceHolder");
                                        lj.z.d(productImagePlaceHolder, str2, null, lj.m0.MAIN, null, null, true, false, false, null, 3770);
                                        s0().D.setDismissListener(new q1(this));
                                        s0().D.setPositionChangeListener(new r1(this));
                                        View view = s0().f15082e;
                                        Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                                        return view;
                                    }
                                    Intrinsics.k("productViewModel");
                                    throw null;
                                }
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                            Intrinsics.k("videoOkHttpClient");
                            throw null;
                        }
                        Intrinsics.k("productViewModel");
                        throw null;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("productViewModel");
                throw null;
            }
            Intrinsics.k("productViewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        z1 z1Var = this.f14184m0;
        if (z1Var != null) {
            dn.b bVar = z1Var.f14415k;
            if (bVar != null) {
                bVar.b();
                vt.a.f33658a.a("destroy VideoPlayer", new Object[0]);
            }
            z1Var.f14415k = null;
            Iterator it = z1Var.f14414j.keySet().iterator();
            while (it.hasNext()) {
                int intValue = ((Number) it.next()).intValue();
                if (((xl.l0) z1Var.f14413i.get(intValue)).a()) {
                    z1Var.p(intValue);
                } else {
                    z1Var.n(intValue);
                }
            }
            z1Var.f14416l = false;
        }
        this.f14185n0.d();
        rk.d dVar = this.f14186o0;
        if (dVar != null) {
            dVar.t(-1);
            this.M = true;
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        dn.b bVar;
        this.M = true;
        vt.a.f33658a.a("onPause", new Object[0]);
        z1 z1Var = this.f14184m0;
        if (z1Var != null && (bVar = z1Var.f14415k) != null) {
            bVar.c();
        }
        f0().getWindow().clearFlags(512);
        rk.d dVar = this.f14186o0;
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
        vt.a.f33658a.a("onResume", new Object[0]);
        f0().getWindow().setFlags(512, 512);
        z1 z1Var = this.f14184m0;
        if (z1Var != null) {
            z1Var.o();
        }
        rk.d dVar = this.f14186o0;
        if (dVar != null) {
            dVar.t(1);
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        hr.l a10;
        Intrinsics.checkNotNullParameter(view, "view");
        rk.d dVar = this.f14186o0;
        if (dVar != null) {
            dVar.t(1);
            an.r rVar = this.f14181j0;
            if (rVar != null) {
                cr.k a11 = rVar.a();
                xq.a aVar = this.f14185n0;
                or.a.a(a11, aVar);
                an.i1 i1Var = this.f14183l0;
                if (i1Var != null) {
                    hr.h0 r10 = i1Var.f1518e.r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                    or.a.a(or.c.h(r10, null, null, new d(), 3), aVar);
                    yl.a aVar2 = this.g0;
                    if (aVar2 != null) {
                        an.r rVar2 = this.f14181j0;
                        if (rVar2 != null) {
                            a10 = an.p.a(aVar2.f37608p, rVar2, an.s.f1595a);
                            or.a.a(or.c.h(ag.x.e(a10, "observeOn(...)"), null, null, new e(), 3), aVar);
                            yl.a aVar3 = this.g0;
                            if (aVar3 != null) {
                                hr.h0 r11 = aVar3.f37609q.r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                or.a.a(or.c.h(r11, null, null, new f(), 3), aVar);
                                return;
                            }
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                        Intrinsics.k("doubleClickPreventer");
                        throw null;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("networkStateObserver");
                throw null;
            }
            Intrinsics.k("doubleClickPreventer");
            throw null;
        }
        Intrinsics.k("bottomNavigationViewModel");
        throw null;
    }

    @Override // jj.je0
    public final boolean b() {
        return true;
    }

    @Override // jj.je0
    public final boolean e() {
        return true;
    }

    @Override // jj.je0
    @NotNull
    public final String m() {
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            str = bundle.getString("productId");
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // jj.je0
    public final String n() {
        return null;
    }

    public final on s0() {
        return (on) this.f14178f0.a(this, f14177q0[0]);
    }

    public final int t0() {
        boolean z10;
        int identifier = x().getIdentifier("navigation_bar_height", "dimen", "android");
        if (identifier > 0) {
            Display defaultDisplay = f0().getWindowManager().getDefaultDisplay();
            Point point = new Point();
            Point point2 = new Point();
            defaultDisplay.getSize(point);
            defaultDisplay.getRealSize(point2);
            if (point2.y != point.y) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                return x().getDimensionPixelSize(identifier);
            }
        }
        return 0;
    }
}
