package on;

import an.i1;
import an.o1;
import an.r;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a1;
import androidx.fragment.app.h0;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import ar.a;
import bo.a;
import com.fastretailing.data.collection.entity.RegistrationItem;
import com.fastretailing.design.paging.PagingAdapter;
import com.google.android.material.snackbar.Snackbar;
import com.uniqlo.sg.catalogue.R;
import fo.p;
import gk.o;
import go.d;
import hr.a0;
import hr.f0;
import hr.s0;
import hr.x;
import ij.yl;
import il.a;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import kn.a;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import mk.q;
import mk.s;
import mk.t;
import mk.u;
import mk.v;
import mk.z;
import org.jetbrains.annotations.NotNull;
import w7.v;

/* compiled from: FavoriteProductListFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class d extends Fragment implements ie0 {

    /* renamed from: r0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f26720r0;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f26721f0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public hj.a f26722h0;

    /* renamed from: i0, reason: collision with root package name */
    public hj.j f26723i0;

    /* renamed from: j0, reason: collision with root package name */
    public i1 f26724j0;

    /* renamed from: k0, reason: collision with root package name */
    public r f26725k0;

    /* renamed from: l0, reason: collision with root package name */
    public v f26726l0;

    /* renamed from: m0, reason: collision with root package name */
    public wl.e f26727m0;

    /* renamed from: n0, reason: collision with root package name */
    public z f26728n0;

    /* renamed from: o0, reason: collision with root package name */
    public jl.h f26729o0;

    /* renamed from: p0, reason: collision with root package name */
    @NotNull
    public final an.i f26730p0 = an.j.a(this);

    /* renamed from: q0, reason: collision with root package name */
    @NotNull
    public final xq.a f26731q0 = new xq.a();

    /* compiled from: FavoriteProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function1<o1, Unit> {
        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            d dVar = d.this;
            fn.a aVar = dVar.f26721f0;
            if (aVar != null) {
                aVar.m(dVar, 12);
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: FavoriteProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function1<Pair<? extends Boolean, ? extends xl.b>, Unit> {
        public b() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Boolean, ? extends xl.b> pair) {
            Pair<? extends Boolean, ? extends xl.b> pair2 = pair;
            xl.b bVar = (xl.b) pair2.f21785b;
            a.C0276a c0276a = kn.a.F0;
            float f10 = bVar.f35809d;
            String str = bVar.f35808c;
            int i10 = bVar.f35807b;
            boolean z10 = bVar.f35811f;
            float f11 = bVar.f35810e;
            float f12 = bVar.f35812g;
            boolean booleanValue = ((Boolean) pair2.f21784a).booleanValue();
            c0276a.getClass();
            kn.a a10 = a.C0276a.a(f10, str, i10, z10, f11, f12, booleanValue, null, "");
            d dVar = d.this;
            h0 w10 = dVar.w();
            Intrinsics.checkNotNullExpressionValue(w10, "requireFragmentManager(...)");
            a10.z0(w10, null);
            jl.h hVar = dVar.f26729o0;
            if (hVar != null) {
                hVar.s(true);
                return Unit.f21786a;
            }
            Intrinsics.k("cartBadgeViewModel");
            throw null;
        }
    }

    /* compiled from: FavoriteProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {

        /* compiled from: FavoriteProductListFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f26735a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.ACCESS_RESTRICTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f26735a = iArr;
            }
        }

        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            int i10;
            h0 h0Var;
            a1 a1Var;
            gk.n it = (gk.n) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            o.a aVar = it.h;
            if (aVar == null) {
                i10 = -1;
            } else {
                i10 = a.f26735a[aVar.ordinal()];
            }
            Object obj2 = null;
            boolean z10 = true;
            d fragment = d.this;
            if (i10 == 1) {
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
                        v vVar = fragment.f26726l0;
                        if (vVar != null) {
                            String message = vVar.f23280p.a();
                            if (message.length() != 0) {
                                z10 = false;
                            }
                            if (z10) {
                                message = fragment.g0().getString(R.string.text_app_error_excessive_access_dialog_description);
                                Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                            }
                            Intrinsics.checkNotNullParameter(message, "message");
                            bundle.putString("message_string", message);
                            h0Var.c0("positive_listener", a1Var, new a1.d(obj2, 7));
                            bundle.putInt("positive_label", R.string.text_ok);
                            e9.a aVar2 = new e9.a();
                            aVar2.k0(bundle);
                            aVar2.z0(fragment.t(), "");
                            return;
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    throw new IllegalStateException("Required value was null.");
                }
                throw new IllegalStateException("Required value was null.");
            }
            ts.h<Object>[] hVarArr = d.f26720r0;
            View view = fragment.s0().f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            v vVar2 = fragment.f26726l0;
            if (vVar2 != null) {
                i1 i1Var = fragment.f26724j0;
                if (i1Var != null) {
                    lj.o.i(fragment, it, view, vVar2, i1Var, 0, false, 48);
                    return;
                } else {
                    Intrinsics.k("networkStateObserver");
                    throw null;
                }
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: FavoriteProductListFragment.kt */
    /* renamed from: on.d$d, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0350d<T> implements yq.e {

        /* compiled from: FavoriteProductListFragment.kt */
        /* renamed from: on.d$d$a */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f26737a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.ACCESS_RESTRICTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f26737a = iArr;
            }
        }

        public C0350d() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            int i10;
            h0 h0Var;
            a1 a1Var;
            gk.n it = (gk.n) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            o.a aVar = it.h;
            if (aVar == null) {
                i10 = -1;
            } else {
                i10 = a.f26737a[aVar.ordinal()];
            }
            Object obj2 = null;
            d fragment = d.this;
            if (i10 == 1) {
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
                        bundle.putInt("message", R.string.text_app_error_excessive_access_dialog_description);
                        h0Var.c0("positive_listener", a1Var, new a1.d(obj2, 7));
                        bundle.putInt("positive_label", R.string.text_ok);
                        e9.a aVar2 = new e9.a();
                        aVar2.k0(bundle);
                        aVar2.z0(fragment.t(), "");
                        return;
                    }
                    throw new IllegalStateException("Required value was null.");
                }
                throw new IllegalStateException("Required value was null.");
            }
            ts.h<Object>[] hVarArr = d.f26720r0;
            View view = fragment.s0().f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            v vVar = fragment.f26726l0;
            if (vVar != null) {
                i1 i1Var = fragment.f26724j0;
                if (i1Var != null) {
                    lj.o.i(fragment, it, view, vVar, i1Var, 0, false, 48);
                    return;
                } else {
                    Intrinsics.k("networkStateObserver");
                    throw null;
                }
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: FavoriteProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<gk.n, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            ts.h<Object>[] hVarArr = d.f26720r0;
            d dVar = d.this;
            View view = dVar.s0().f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            wl.e eVar = dVar.f26727m0;
            if (eVar != null) {
                i1 i1Var = dVar.f26724j0;
                if (i1Var != null) {
                    lj.o.i(dVar, it, view, eVar, i1Var, 0, false, 48);
                    return Unit.f21786a;
                }
                Intrinsics.k("networkStateObserver");
                throw null;
            }
            Intrinsics.k("bisViewModel");
            throw null;
        }
    }

    /* compiled from: FavoriteProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<d9.c, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.c cVar) {
            v vVar = d.this.f26726l0;
            if (vVar != null) {
                v.y(vVar, false, null, 3);
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: FavoriteProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<List<? extends nk.b>, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<nk.b> f26741b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public g(PagingAdapter<? super nk.b> pagingAdapter) {
            super(1);
            this.f26741b = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends nk.b> list) {
            List<? extends nk.b> list2 = list;
            Context g0 = d.this.g0();
            Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
            if (!lj.i.h(lj.i.a(g0))) {
                Intrinsics.c(list2);
                list2 = nk.d.a(list2);
            }
            Intrinsics.c(list2);
            this.f26741b.S(list2, false);
            return Unit.f21786a;
        }
    }

    /* compiled from: FavoriteProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<d9.h, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<nk.b> f26742a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public h(PagingAdapter<? super nk.b> pagingAdapter) {
            super(1);
            this.f26742a = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.h hVar) {
            d9.h hVar2 = hVar;
            Intrinsics.c(hVar2);
            this.f26742a.N(hVar2, true);
            return Unit.f21786a;
        }
    }

    /* compiled from: FavoriteProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function1<Pair<? extends Integer, ? extends nk.b>, Unit> {
        public i() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Integer, ? extends nk.b> pair) {
            View B;
            nk.b bVar;
            Pair<? extends Integer, ? extends nk.b> pair2 = pair;
            int intValue = ((Number) pair2.f21784a).intValue();
            nk.b bVar2 = (nk.b) pair2.f21785b;
            ts.h<Object>[] hVarArr = d.f26720r0;
            d dVar = d.this;
            RecyclerView.n layoutManager = dVar.s0().E.getLayoutManager();
            if (layoutManager != null && (B = layoutManager.B(intValue)) != null) {
                hj.a aVar = dVar.f26722h0;
                String str = null;
                if (aVar != null) {
                    hj.a.b(aVar, "WishlistProducts", "click_product", bVar2.f24463c, 0L, bVar2.f24465e, null, null, null, null, null, null, null, null, null, 131000);
                    fn.a aVar2 = dVar.f26721f0;
                    if (aVar2 != null) {
                        String str2 = bVar2.f24461a;
                        String str3 = bVar2.f24472m;
                        String str4 = bVar2.f24475p;
                        if (!bVar2.u) {
                            bVar = bVar2;
                        } else {
                            bVar = null;
                        }
                        if (bVar != null) {
                            str = bVar.f24479t;
                        }
                        fn.a.z(aVar2, str2, str3, str4, str, bVar2.f24466f, "WishlistProducts", null, bVar2.E, null, null, false, null, 16000);
                    } else {
                        Intrinsics.k("navigator");
                        throw null;
                    }
                } else {
                    Intrinsics.k("analyticsManager");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: FavoriteProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function1<o1, Unit> {
        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            h0 i10;
            fn.a aVar = d.this.f26721f0;
            if (aVar != null) {
                sl.a type = sl.a.LOCATION_STORE_LIST;
                Intrinsics.checkNotNullParameter(type, "type");
                wi.a a10 = aVar.a();
                if (a10 != null && (i10 = a10.i()) != null) {
                    bo.a.L0.getClass();
                    l9.e.a(a.C0077a.a(type, "display_type_dialog", false), i10, "");
                }
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: FavoriteProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<o1, Unit> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            ts.h<Object>[] hVarArr = d.f26720r0;
            d dVar = d.this;
            dVar.s0().E.g0(0);
            new Handler(Looper.getMainLooper()).postDelayed(new n1.g(dVar, 26), 100L);
            return Unit.f21786a;
        }
    }

    /* compiled from: FavoriteProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l extends ms.j implements Function1<o1, Unit> {
        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            int i10 = p.A0;
            d dVar = d.this;
            String y10 = dVar.y(R.string.text_bis_login_required);
            Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
            p.a.a(y10).z0(dVar.w(), null);
            return Unit.f21786a;
        }
    }

    /* compiled from: FavoriteProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m extends ms.j implements Function1<RegistrationItem, Unit> {
        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(RegistrationItem registrationItem) {
            RegistrationItem registrationItem2 = registrationItem;
            int i10 = go.d.D0;
            Intrinsics.c(registrationItem2);
            go.d a10 = d.a.a(registrationItem2);
            h0 w10 = d.this.w();
            Intrinsics.checkNotNullExpressionValue(w10, "getParentFragmentManager(...)");
            a10.z0(w10, null);
            return Unit.f21786a;
        }
    }

    /* compiled from: FavoriteProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n extends ms.j implements Function1<String, Unit> {
        public n() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            go.b bVar = new go.b();
            h0 w10 = d.this.w();
            Intrinsics.checkNotNullExpressionValue(w10, "getParentFragmentManager(...)");
            bVar.z0(w10, null);
            return Unit.f21786a;
        }
    }

    static {
        ms.l lVar = new ms.l(d.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentFavoriteProductListBinding;");
        ms.z.f23717a.getClass();
        f26720r0 = new ts.h[]{lVar};
    }

    @Override // androidx.fragment.app.Fragment
    public final void I(int i10, int i11, Intent intent) {
        if (i10 == 12 && i11 == -1) {
            v vVar = this.f26726l0;
            if (vVar != null) {
                a.C0237a.a(vVar.f23282r, false, false, false, 7);
                View view = s0().f15082e;
                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                String text = y(R.string.text_login_complete);
                Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(text, "text");
                Snackbar i12 = Snackbar.i(view, text, -1);
                Intrinsics.checkNotNullExpressionValue(i12, "make(...)");
                Intrinsics.checkNotNullParameter(i12, "<this>");
                ((TextView) i12.f9442i.findViewById(R.id.snackbar_action)).setAllCaps(false);
                i12.l();
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        on.a aVar;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        Fragment fragment = this.D;
        if (fragment instanceof on.a) {
            aVar = (on.a) fragment;
        } else {
            aVar = null;
        }
        if (aVar != null) {
            this.f26728n0 = (z) new r0(aVar, t0()).a(z.class);
            r0.b t02 = t0();
            androidx.fragment.app.v f02 = f0();
            this.f26727m0 = (wl.e) a2.p.e(f02, "requireActivity(...)", f02, t02, wl.e.class);
            r0.b t03 = t0();
            androidx.fragment.app.v f03 = f0();
            r0.b t04 = t0();
            androidx.fragment.app.v f04 = f0();
            this.f26726l0 = (v) a2.p.e(f04, "requireActivity(...)", f04, t04, v.class);
            this.f26729o0 = (jl.h) new r0(aVar, t0()).a(jl.h.class);
            v vVar = this.f26726l0;
            if (vVar != null) {
                v.y(vVar, true, null, 2);
                mk.c cVar = vVar.f23280p;
                cr.k h10 = or.c.h(cVar.S2(), mk.m.f23271a, null, new mk.n(vVar), 2);
                xq.a aVar2 = vVar.f29715i;
                or.a.a(h10, aVar2);
                a0 j42 = cVar.j4();
                wq.o oVar = vVar.f23285v;
                s0 x10 = j42.x(oVar);
                Intrinsics.checkNotNullExpressionValue(x10, "subscribeOn(...)");
                or.a.a(or.c.h(x10, null, null, new mk.o(vVar), 3), aVar2);
                yj.c cVar2 = vVar.f23281q;
                s0 x11 = cVar2.j4().x(oVar);
                Intrinsics.checkNotNullExpressionValue(x11, "subscribeOn(...)");
                or.a.a(or.c.h(x11, null, null, new mk.p(vVar), 3), aVar2);
                a0 v4 = cVar2.v();
                q qVar = new q(vVar);
                v4.getClass();
                x xVar = new x(v4, qVar);
                Intrinsics.checkNotNullExpressionValue(xVar, "flatMapSingle(...)");
                or.a.a(or.c.h(xVar, mk.r.f23276a, null, new s(vVar), 2), aVar2);
                s0 x12 = vVar.s().x(oVar);
                Intrinsics.checkNotNullExpressionValue(x12, "subscribeOn(...)");
                or.a.a(or.c.h(x12, null, null, new t(vVar), 3), aVar2);
                xq.b v10 = vVar.f23282r.j().v(new u(vVar), ar.a.f6230e, ar.a.f6228c);
                Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                or.a.a(v10, aVar2);
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        hr.l a10;
        hr.l a11;
        float b9;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = yl.I;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        int i11 = 0;
        yl ylVar = (yl) h1.v.Y(inflater, R.layout.fragment_favorite_product_list, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(ylVar, "inflate(...)");
        this.f26730p0.b(this, f26720r0[0], ylVar);
        yl s02 = s0();
        v vVar = this.f26726l0;
        if (vVar != null) {
            s02.n0(vVar);
            v vVar2 = this.f26726l0;
            if (vVar2 != null) {
                if (vVar2.A) {
                    v.y(vVar2, true, null, 2);
                }
                v vVar3 = this.f26726l0;
                if (vVar3 != null) {
                    Resources x10 = x();
                    Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                    v.a aVar = w7.v.Companion;
                    mk.v vVar4 = this.f26726l0;
                    if (vVar4 != null) {
                        String e10 = vVar4.f23280p.e();
                        aVar.getClass();
                        PagingAdapter pagingAdapter = new PagingAdapter(new on.b(vVar3, x10, v.a.a(e10)), false, 20);
                        RecyclerView productList = s0().E;
                        Intrinsics.checkNotNullExpressionValue(productList, "productList");
                        pagingAdapter.P(productList);
                        mk.v vVar5 = this.f26726l0;
                        if (vVar5 != null) {
                            pagingAdapter.S(vVar5.D, true);
                            r rVar = this.f26725k0;
                            if (rVar != null) {
                                cr.k a12 = rVar.a();
                                xq.a aVar2 = this.f26731q0;
                                or.a.a(a12, aVar2);
                                long integer = x().getInteger(R.integer.delay_ripple);
                                s0().F.setColorSchemeResources(android.R.color.black);
                                hr.h0 r10 = pagingAdapter.f8179m.r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                or.a.a(or.c.h(r10, null, null, new f(), 3), aVar2);
                                mk.v vVar6 = this.f26726l0;
                                if (vVar6 != null) {
                                    hr.h0 r11 = vVar6.G.r(vq.b.a());
                                    Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                    or.a.a(or.c.h(r11, null, null, new g(pagingAdapter), 3), aVar2);
                                    mk.v vVar7 = this.f26726l0;
                                    if (vVar7 != null) {
                                        hr.h0 r12 = vVar7.O.r(vq.b.a());
                                        Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                        or.a.a(or.c.h(r12, null, null, new h(pagingAdapter), 3), aVar2);
                                        mk.v vVar8 = this.f26726l0;
                                        if (vVar8 != null) {
                                            hr.j i12 = vVar8.E.i(integer, TimeUnit.MILLISECONDS);
                                            Intrinsics.checkNotNullExpressionValue(i12, "delay(...)");
                                            r rVar2 = this.f26725k0;
                                            if (rVar2 != null) {
                                                a10 = an.p.a(i12, rVar2, an.s.f1595a);
                                                hr.h0 r13 = a10.x(sr.a.f31337c).r(vq.b.a());
                                                Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                                or.a.a(or.c.h(r13, null, null, new i(), 3), aVar2);
                                                mk.v vVar9 = this.f26726l0;
                                                if (vVar9 != null) {
                                                    hr.h0 r14 = vVar9.F.r(vq.b.a());
                                                    Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                                    r rVar3 = this.f26725k0;
                                                    if (rVar3 != null) {
                                                        a11 = an.p.a(r14, rVar3, an.s.f1595a);
                                                        or.a.a(or.c.h(a11, null, null, new j(), 3), aVar2);
                                                        mk.v vVar10 = this.f26726l0;
                                                        if (vVar10 != null) {
                                                            hr.h0 r15 = vVar10.I.r(vq.b.a());
                                                            Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                                            or.a.a(or.c.h(r15, null, null, new k(), 3), aVar2);
                                                            mk.v vVar11 = this.f26726l0;
                                                            if (vVar11 != null) {
                                                                hr.h0 r16 = vVar11.M.r(vq.b.a());
                                                                Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                                                                or.a.a(or.c.h(r16, null, null, new l(), 3), aVar2);
                                                                mk.v vVar12 = this.f26726l0;
                                                                if (vVar12 != null) {
                                                                    hr.h0 r17 = vVar12.N.r(vq.b.a());
                                                                    Intrinsics.checkNotNullExpressionValue(r17, "observeOn(...)");
                                                                    or.a.a(or.c.h(r17, null, null, new m(), 3), aVar2);
                                                                    wl.e eVar = this.f26727m0;
                                                                    if (eVar != null) {
                                                                        hr.h0 r18 = eVar.f34402r.r(vq.b.a());
                                                                        Intrinsics.checkNotNullExpressionValue(r18, "observeOn(...)");
                                                                        or.a.a(or.c.h(r18, null, null, new n(), 3), aVar2);
                                                                        mk.v vVar13 = this.f26726l0;
                                                                        if (vVar13 != null) {
                                                                            hr.h0 r19 = vVar13.C.r(vq.b.a());
                                                                            Intrinsics.checkNotNullExpressionValue(r19, "observeOn(...)");
                                                                            or.a.a(or.c.h(r19, null, null, new a(), 3), aVar2);
                                                                            mk.v vVar14 = this.f26726l0;
                                                                            if (vVar14 != null) {
                                                                                hr.h0 r20 = vVar14.J.r(vq.b.a());
                                                                                Intrinsics.checkNotNullExpressionValue(r20, "observeOn(...)");
                                                                                or.a.a(or.c.h(r20, null, null, new b(), 3), aVar2);
                                                                                mk.v vVar15 = this.f26726l0;
                                                                                if (vVar15 != null) {
                                                                                    f0 s10 = vVar15.s();
                                                                                    c cVar = new c();
                                                                                    a.m mVar = ar.a.f6230e;
                                                                                    a.h hVar = ar.a.f6228c;
                                                                                    xq.b v4 = s10.v(cVar, mVar, hVar);
                                                                                    Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                                                                    or.a.a(v4, aVar2);
                                                                                    mk.v vVar16 = this.f26726l0;
                                                                                    if (vVar16 != null) {
                                                                                        a0 J4 = vVar16.f23281q.J4();
                                                                                        mk.j jVar = new mk.j(vVar16);
                                                                                        a.i iVar = ar.a.f6229d;
                                                                                        J4.getClass();
                                                                                        f0 f0Var = new f0(new hr.l(J4, jVar, iVar, hVar), new mk.k(vVar16));
                                                                                        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
                                                                                        xq.b v10 = f0Var.v(new C0350d(), mVar, hVar);
                                                                                        Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                                                                                        or.a.a(v10, aVar2);
                                                                                        wl.e eVar2 = this.f26727m0;
                                                                                        if (eVar2 != null) {
                                                                                            or.a.a(or.c.h(a0.a.h(eVar2.s(), "observeOn(...)"), null, null, new e(), 3), aVar2);
                                                                                            mk.v vVar17 = this.f26726l0;
                                                                                            if (vVar17 != null) {
                                                                                                ConstraintLayout view = s0().D;
                                                                                                Intrinsics.checkNotNullExpressionValue(view, "layoutTools");
                                                                                                Intrinsics.checkNotNullParameter(view, "view");
                                                                                                Intrinsics.checkNotNullParameter(view, "<this>");
                                                                                                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                                                                                                if (layoutParams instanceof CoordinatorLayout.f) {
                                                                                                    Intrinsics.d(view.getLayoutParams(), "null cannot be cast to non-null type androidx.coordinatorlayout.widget.CoordinatorLayout.LayoutParams");
                                                                                                    b9 = lj.k.b(Double.valueOf(((ViewGroup.MarginLayoutParams) ((CoordinatorLayout.f) r14)).bottomMargin + 88.0d));
                                                                                                } else if (layoutParams instanceof FrameLayout.LayoutParams) {
                                                                                                    Intrinsics.d(view.getLayoutParams(), "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
                                                                                                    b9 = lj.k.b(Double.valueOf(((FrameLayout.LayoutParams) r14).bottomMargin + 108.0d));
                                                                                                } else if (layoutParams instanceof ConstraintLayout.b) {
                                                                                                    Intrinsics.d(view.getLayoutParams(), "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
                                                                                                    b9 = lj.k.b(Double.valueOf(((ViewGroup.MarginLayoutParams) ((ConstraintLayout.b) r14)).bottomMargin + 108.0d));
                                                                                                } else {
                                                                                                    if (layoutParams instanceof LinearLayout.LayoutParams) {
                                                                                                        Intrinsics.d(view.getLayoutParams(), "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                                                                                                        b9 = lj.k.b(Double.valueOf(((LinearLayout.LayoutParams) r14).bottomMargin + 108.0d));
                                                                                                    }
                                                                                                    vVar17.L.s(i11);
                                                                                                    return s0().f15082e;
                                                                                                }
                                                                                                i11 = (int) b9;
                                                                                                vVar17.L.s(i11);
                                                                                                return s0().f15082e;
                                                                                            }
                                                                                            Intrinsics.k("viewModel");
                                                                                            throw null;
                                                                                        }
                                                                                        Intrinsics.k("bisViewModel");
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
                                                                    Intrinsics.k("bisViewModel");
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
                                                    Intrinsics.k("doubleClickPreventer");
                                                    throw null;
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
                                    Intrinsics.k("viewModel");
                                    throw null;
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
    public final void O() {
        this.f26731q0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        mk.v vVar = this.f26726l0;
        if (vVar != null) {
            vVar.H.s(Boolean.valueOf(lj.o.e(this)));
            hj.j jVar = this.f26723i0;
            if (jVar != null) {
                hj.j.i(jVar, this, null, null, 30);
                return;
            } else {
                Intrinsics.k("firebaseAnalyticsManager");
                throw null;
            }
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Y() {
        this.M = true;
        if (this.f26726l0 != null) {
            if (!r1.B.isEmpty()) {
                mk.v vVar = this.f26726l0;
                if (vVar != null) {
                    mk.v.y(vVar, false, vVar.z(), 1);
                    return;
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
            return;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    public final yl s0() {
        return (yl) this.f26730p0.a(this, f26720r0[0]);
    }

    @NotNull
    public final r0.b t0() {
        r0.b bVar = this.g0;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }
}
