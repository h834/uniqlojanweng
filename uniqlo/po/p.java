package po;

import am.e;
import an.i1;
import an.o1;
import an.s1;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.TextView;
import androidx.appcompat.widget.d1;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.data.common.entity.SPAResponseT;
import com.fastretailing.design.paging.PagingAdapter;
import com.google.android.material.tabs.TabLayout;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.ja.catalogue.view.mobile.productsearch.ProductSearchActivity;
import com.uniqlo.ja.catalogue.view.mobile.store.StoreActivity;
import com.uniqlo.sg.catalogue.R;
import dm.q;
import em.e;
import em.g;
import gk.o;
import h1.k;
import hr.w0;
import ij.io;
import ij.ox;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import po.g;
import q8.a1;
import qn.a;
import qo.h1;
import ro.a;
import w7.v;
import zl.m1;
import zl.m3;
import zl.n;
import zl.t1;

/* compiled from: SearchContentsFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class p extends Fragment implements ie0, je0 {
    public static final /* synthetic */ int D0 = 0;
    public int A0;
    public fn.a g0;

    /* renamed from: h0, reason: collision with root package name */
    public r0.b f27810h0;

    /* renamed from: i0, reason: collision with root package name */
    public hj.a f27811i0;

    /* renamed from: j0, reason: collision with root package name */
    public hj.j f27812j0;

    /* renamed from: k0, reason: collision with root package name */
    public i1 f27813k0;

    /* renamed from: l0, reason: collision with root package name */
    public an.r f27814l0;

    /* renamed from: m0, reason: collision with root package name */
    public a1 f27815m0;

    /* renamed from: n0, reason: collision with root package name */
    public s1 f27816n0;

    /* renamed from: o0, reason: collision with root package name */
    public an.a0 f27817o0;

    /* renamed from: p0, reason: collision with root package name */
    public k7.b f27818p0;

    /* renamed from: q0, reason: collision with root package name */
    public dm.q f27819q0;

    /* renamed from: r0, reason: collision with root package name */
    public zl.n f27820r0;

    /* renamed from: s0, reason: collision with root package name */
    public rk.d f27821s0;

    /* renamed from: t0, reason: collision with root package name */
    public um.z f27822t0;

    /* renamed from: u0, reason: collision with root package name */
    public po.g f27823u0;

    /* renamed from: w0, reason: collision with root package name */
    public io f27825w0;

    /* renamed from: y0, reason: collision with root package name */
    public List<e.a> f27827y0;

    /* renamed from: z0, reason: collision with root package name */
    public int f27828z0;

    /* renamed from: f0, reason: collision with root package name */
    @NotNull
    public final xq.a f27809f0 = new xq.a();

    /* renamed from: v0, reason: collision with root package name */
    @NotNull
    public final ArrayList f27824v0 = new ArrayList();

    /* renamed from: x0, reason: collision with root package name */
    @NotNull
    public final u0 f27826x0 = new u0();

    @NotNull
    public final List<im.i> B0 = zr.p.e(new im.i(R.string.text_all, po.t.KEYWORDS), new im.i(R.string.text_category, po.t.CATEGORY), new im.i(R.string.text_search_feature_tab, po.t.FEATURES));

    @NotNull
    public final tr.b<o1> C0 = androidx.activity.b.l("create(...)");

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends RecyclerView.h {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final RecyclerView f27829a;

        public a(@NotNull RecyclerView recyclerView) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            this.f27829a = recyclerView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int i10, int i11) {
            if (i10 == 0) {
                this.f27829a.e0(0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void e(int i10, int i11) {
            if (i10 == 0 || i11 == 0) {
                this.f27829a.e0(0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int i10, int i11) {
            if (i10 == 0) {
                this.f27829a.e0(0);
            }
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a0 extends ms.j implements Function1<o1, Unit> {
        public a0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            p pVar = p.this;
            io ioVar = pVar.f27825w0;
            if (ioVar != null) {
                ioVar.N.removeAllViews();
                io ioVar2 = pVar.f27825w0;
                if (ioVar2 != null) {
                    ioVar2.O.setVisibility(8);
                    return Unit.f21786a;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f27831a;

        static {
            int[] iArr = new int[po.t.values().length];
            try {
                iArr[po.t.KEYWORDS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[po.t.CATEGORY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[po.t.FEATURES.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f27831a = iArr;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b0 extends ms.j implements Function1<o1, Unit> {
        public b0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            int i10 = ro.a.f30016k0;
            ro.a a10 = a.C0415a.a("keyword");
            int i11 = p.D0;
            p pVar = p.this;
            androidx.fragment.app.h0 t7 = pVar.h0().t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            t7.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(t7);
            io ioVar = pVar.f27825w0;
            if (ioVar != null) {
                aVar.e(ioVar.N.getId(), a10, null);
                aVar.g();
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<o1, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            fn.a w02 = p.this.w0();
            y8.c storeSelectionScenario = y8.c.O2O;
            Intrinsics.checkNotNullParameter(storeSelectionScenario, "storeSelectionScenario");
            int i10 = StoreActivity.f11091d;
            Activity activity = w02.f14016a;
            activity.startActivity(StoreActivity.a.a(activity, null, null, storeSelectionScenario));
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c0 extends ms.j implements Function1<o1, Unit> {
        public c0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            p pVar = p.this;
            fn.a w02 = pVar.w0();
            rk.d dVar = pVar.f27821s0;
            if (dVar != null) {
                Integer valueOf = Integer.valueOf(dVar.D);
                if ((w02.f14016a instanceof HomeActivity) && valueOf != null) {
                    w02.n(valueOf.intValue());
                }
                return Unit.f21786a;
            }
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<o1, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            fn.a w02 = p.this.w0();
            fn.a.S(w02, w02.f14020e.i(), w02.f14016a.getString(R.string.text_faq), null, null, null, 124);
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d0 extends ms.j implements Function1<o1, Unit> {
        public d0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            p.this.w0().C();
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<o1, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            p.this.w0().M();
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e0 extends ms.j implements Function1<Pair<? extends im.e, ? extends String>, Unit> {
        public e0() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends im.e, ? extends String> pair) {
            Pair<? extends im.e, ? extends String> pair2 = pair;
            im.e eVar = (im.e) pair2.f21784a;
            String str = (String) pair2.f21785b;
            p pVar = p.this;
            hj.a aVar = pVar.f27811i0;
            if (aVar != null) {
                hj.a.b(aVar, "Search", "Search", null, 0L, null, null, str, null, null, null, null, null, null, null, 130812);
                pVar.v0().k(pVar, str);
                zl.n nVar = pVar.f27820r0;
                if (nVar != null) {
                    nVar.Z(eVar, str, false);
                    androidx.fragment.app.v f02 = pVar.f0();
                    Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
                    lj.a.a(f02);
                    return Unit.f21786a;
                }
                Intrinsics.k("keywordProductListViewModel");
                throw null;
            }
            Intrinsics.k("analyticsManager");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<o1, Unit> {
        public f() {
            super(1);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x003d  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0049  */
        /* JADX WARN: Removed duplicated region for block: B:24:0x006e  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(o1 o1Var) {
            ViewPropertyAnimator viewPropertyAnimator;
            io ioVar;
            ViewPropertyAnimator alpha;
            ViewPropertyAnimator startDelay;
            p pVar = p.this;
            zl.n nVar = pVar.f27820r0;
            if (nVar != null) {
                nVar.S();
                io ioVar2 = pVar.f27825w0;
                if (ioVar2 != null) {
                    ViewPropertyAnimator animate = ioVar2.L.animate();
                    if (animate != null) {
                        Intrinsics.checkNotNullExpressionValue(pVar.g0(), "requireContext(...)");
                        ViewPropertyAnimator translationY = animate.translationY(lj.i.c(r4));
                        if (translationY != null) {
                            viewPropertyAnimator = translationY.withEndAction(new po.n(pVar, 0));
                            if (viewPropertyAnimator != null) {
                                viewPropertyAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                            }
                            ioVar = pVar.f27825w0;
                            if (ioVar == null) {
                                ViewPropertyAnimator animate2 = ioVar.F.E.animate();
                                if (animate2 != null && (alpha = animate2.alpha(1.0f)) != null && (startDelay = alpha.setStartDelay(100L)) != null) {
                                    startDelay.withStartAction(new po.o(pVar, 0));
                                }
                                return Unit.f21786a;
                            }
                            Intrinsics.k("binding");
                            throw null;
                        }
                    }
                    viewPropertyAnimator = null;
                    if (viewPropertyAnimator != null) {
                    }
                    ioVar = pVar.f27825w0;
                    if (ioVar == null) {
                    }
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            } else {
                Intrinsics.k("keywordProductListViewModel");
                throw null;
            }
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f0 extends ms.j implements Function1<o1, Unit> {
        public f0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            p.this.w0().M();
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<Pair<? extends Integer, ? extends zl.g0>, Unit> {
        public g() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Integer, ? extends zl.g0> pair) {
            Pair<? extends Integer, ? extends zl.g0> pair2 = pair;
            int intValue = ((Number) pair2.f21784a).intValue();
            zl.g0 g0Var = (zl.g0) pair2.f21785b;
            p pVar = p.this;
            io ioVar = pVar.f27825w0;
            if (ioVar != null) {
                RecyclerView.n layoutManager = ioVar.K.getLayoutManager();
                if (layoutManager != null && layoutManager.B(intValue) != null) {
                    hj.a aVar = pVar.f27811i0;
                    if (aVar != null) {
                        String str = g0Var.f38617i;
                        String str2 = g0Var.f38618p;
                        if (str2 == null) {
                            str2 = "";
                        }
                        hj.a.b(aVar, "Search", "click_product", str, 0L, str2, null, null, null, null, null, null, null, null, null, 131000);
                        fn.a.z(pVar.w0(), g0Var.f38616f, null, null, null, null, "Search", null, g0Var.A, null, null, false, null, 16062);
                    } else {
                        Intrinsics.k("analyticsManager");
                        throw null;
                    }
                }
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g0 extends ms.j implements Function1<o1, Unit> {
        public g0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            androidx.fragment.app.v f02 = p.this.f0();
            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
            lj.a.a(f02);
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<Pair<? extends View, ? extends zl.g0>, Unit> {
        public h() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends View, ? extends zl.g0> pair) {
            Pair<? extends View, ? extends zl.g0> pair2 = pair;
            zl.g0 g0Var = (zl.g0) pair2.f21785b;
            fn.a.z(p.this.w0(), g0Var.f38616f, null, null, null, null, "Search", null, g0Var.A, null, null, false, null, 16062);
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h0 extends ms.j implements Function1<Pair<? extends im.e, ? extends q.a>, Unit> {
        public h0() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends im.e, ? extends q.a> pair) {
            String str;
            String str2;
            String str3;
            Pair<? extends im.e, ? extends q.a> pair2 = pair;
            im.e eVar = (im.e) pair2.f21784a;
            q.a aVar = (q.a) pair2.f21785b;
            p pVar = p.this;
            Context u = pVar.u();
            if (u != null) {
                str = u.getString(R.string.text_app_search_tab_category_all, aVar.f12085c);
            } else {
                str = null;
            }
            String str4 = str;
            fn.a w02 = pVar.w0();
            int i10 = aVar.f12083a;
            int i11 = aVar.f12084b;
            String str5 = aVar.f12085c;
            Integer num = aVar.f12086d;
            List<em.a> list = aVar.f12087e;
            boolean z10 = !list.isEmpty();
            List<em.a> list2 = aVar.f12087e;
            if (!z10 || !(!list2.get(0).f13288e.isEmpty())) {
                str2 = "";
            } else {
                str2 = list2.get(0).f13288e.get(0);
            }
            if (!(!list2.isEmpty()) || !(!list2.get(0).f13288e.isEmpty())) {
                str3 = "";
            } else {
                str3 = list2.get(0).f13288e.get(1);
            }
            w02.B(i10, i11, eVar, num, str5, str2, str3, str4, list);
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function1<Pair<? extends String, ? extends String>, Unit> {
        public i() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends String> pair) {
            Pair<? extends String, ? extends String> pair2 = pair;
            int i10 = qn.a.D0;
            a.C0390a.a((String) pair2.f21784a, (String) pair2.f21785b).z0(p.this.t(), "");
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i0 extends ms.j implements Function1<String, Unit> {
        public i0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            p pVar = p.this;
            fn.a w02 = pVar.w0();
            androidx.fragment.app.v f02 = pVar.f0();
            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
            an.a0 u02 = pVar.u0();
            k7.b bVar = pVar.f27818p0;
            if (bVar != null) {
                an.m mVar = new an.m(new sn.n(w02, f02, u02, bVar, null));
                Uri parse = Uri.parse(str2);
                Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                mVar.a(parse);
                return Unit.f21786a;
            }
            Intrinsics.k("endpoint");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function1<Pair<? extends Boolean, ? extends em.e>, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ gp.l f27847a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p f27848b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(gp.l lVar, p pVar) {
            super(1);
            this.f27847a = lVar;
            this.f27848b = pVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:55:0x013a A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:59:? A[LOOP:2: B:47:0x0119->B:59:?, LOOP_END, SYNTHETIC] */
        /* JADX WARN: Type inference failed for: r0v21 */
        /* JADX WARN: Type inference failed for: r0v22 */
        /* JADX WARN: Type inference failed for: r0v23 */
        /* JADX WARN: Type inference failed for: r0v26, types: [zr.b0] */
        /* JADX WARN: Type inference failed for: r0v27, types: [java.util.ArrayList] */
        /* JADX WARN: Type inference failed for: r9v3, types: [java.util.ArrayList] */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(Pair<? extends Boolean, ? extends em.e> pair) {
            ?? r02;
            boolean z10;
            Pair<? extends Boolean, ? extends em.e> data = pair;
            Intrinsics.checkNotNullParameter(data, "data");
            boolean booleanValue = ((Boolean) data.f21784a).booleanValue();
            zr.b0 b0Var = null;
            gp.l lVar = this.f27847a;
            p pVar = this.f27848b;
            Object obj = data.f21785b;
            if (!booleanValue) {
                List<e.c> list = ((em.e) obj).f13290a;
                ArrayList arrayList = new ArrayList(zr.q.i(list));
                for (e.c cVar : list) {
                    dm.q qVar = pVar.f27819q0;
                    if (qVar != null) {
                        arrayList.add(new po.h(qVar, cVar));
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                lVar.D(arrayList, true);
            } else {
                em.e eVar = (em.e) obj;
                boolean c10 = lj.h.c(eVar.f13291b);
                List<e.b> list2 = eVar.f13292c;
                List<e.a> list3 = eVar.f13293d;
                if (!c10 || !lj.h.c(list3) || !lj.h.c(list2)) {
                    ArrayList arrayList2 = new ArrayList();
                    List<e.d> list4 = eVar.f13291b;
                    if (!lj.h.c(list4)) {
                        arrayList2.add("keywords");
                    }
                    if (!lj.h.c(list3)) {
                        arrayList2.add("categories");
                    }
                    if (!lj.h.c(list2)) {
                        arrayList2.add("features");
                    }
                    String z11 = zr.z.z(arrayList2, "_", null, null, null, 62);
                    dm.q qVar2 = pVar.f27819q0;
                    if (qVar2 != null) {
                        if (!qVar2.Q.f15069b) {
                            hj.j.t(pVar.v0(), "typeahead", "show_typeahead", z11, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                        }
                        dm.q qVar3 = pVar.f27819q0;
                        if (qVar3 != null) {
                            qVar3.Q.s(false);
                            ArrayList arrayList3 = new ArrayList();
                            if (list3 != null) {
                                for (e.a aVar : list3) {
                                    try {
                                    } catch (NoSuchElementException e10) {
                                        e10.printStackTrace();
                                    }
                                    for (Object obj2 : eVar.f13290a) {
                                        int i10 = ((e.c) obj2).f13309e;
                                        Integer b9 = aVar.b();
                                        if (b9 != null && i10 == b9.intValue()) {
                                            z10 = true;
                                            if (!z10) {
                                                e.c cVar2 = (e.c) obj2;
                                                arrayList3.add(e.a.a(aVar, cVar2.f13305a.f13286c, cVar2.f13306b.f13286c));
                                            }
                                        }
                                        z10 = false;
                                        if (!z10) {
                                        }
                                    }
                                    throw new NoSuchElementException("Collection contains no element matching the predicate.");
                                }
                            }
                            if (list4 != null) {
                                List<e.d> list5 = list4;
                                r02 = new ArrayList(zr.q.i(list5));
                                for (e.d dVar : list5) {
                                    dm.q qVar4 = pVar.f27819q0;
                                    if (qVar4 != null) {
                                        r02.add(new po.d(qVar4, dVar));
                                    } else {
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                }
                            } else {
                                r02 = 0;
                            }
                            if (r02 == 0) {
                                r02 = zr.b0.f39229a;
                            }
                            Collection collection = (Collection) r02;
                            ArrayList arrayList4 = new ArrayList(zr.q.i(arrayList3));
                            Iterator it = arrayList3.iterator();
                            while (it.hasNext()) {
                                e.a aVar2 = (e.a) it.next();
                                dm.q qVar5 = pVar.f27819q0;
                                if (qVar5 != null) {
                                    arrayList4.add(new po.a(qVar5, aVar2));
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            }
                            if (list2 != null) {
                                List<e.b> list6 = list2;
                                ?? arrayList5 = new ArrayList(zr.q.i(list6));
                                for (e.b bVar : list6) {
                                    dm.q qVar6 = pVar.f27819q0;
                                    if (qVar6 != null) {
                                        arrayList5.add(new po.b(qVar6, bVar));
                                    } else {
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                }
                                b0Var = arrayList5;
                            }
                            if (b0Var == null) {
                                b0Var = zr.b0.f39229a;
                            }
                            lVar.D(zr.z.D(zr.z.D(b0Var, arrayList4), collection), true);
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j0 extends ms.j implements Function1<Pair<? extends String, ? extends String>, Unit> {
        public j0() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends String> pair) {
            Pair<? extends String, ? extends String> pair2 = pair;
            p pVar = p.this;
            fn.a w02 = pVar.w0();
            androidx.fragment.app.v f02 = pVar.f0();
            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
            an.a0 u02 = pVar.u0();
            k7.b bVar = pVar.f27818p0;
            if (bVar != null) {
                an.m mVar = new an.m(new sn.n(w02, f02, u02, bVar, (String) pair2.f21785b));
                Uri parse = Uri.parse((String) pair2.f21784a);
                Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                mVar.a(parse);
                return Unit.f21786a;
            }
            Intrinsics.k("endpoint");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<List<? extends em.g>, Unit> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends em.g> list) {
            List<? extends em.g> list2 = list;
            Intrinsics.checkNotNullParameter(list2, "it");
            p pVar = p.this;
            po.g gVar = pVar.f27823u0;
            if (gVar != null) {
                dm.q viewModel = pVar.f27819q0;
                if (viewModel != null) {
                    Intrinsics.checkNotNullParameter(list2, "list");
                    Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                    if (!list2.isEmpty()) {
                        gp.l lVar = gVar.f27770d;
                        if (lVar != null) {
                            lVar.A();
                            list2.size();
                            gp.l lVar2 = gVar.f27769c;
                            if (lVar2 != null) {
                                List<? extends em.g> list3 = list2;
                                ArrayList arrayList = new ArrayList(zr.q.i(list3));
                                int i10 = 0;
                                for (Object obj : list3) {
                                    int i11 = i10 + 1;
                                    if (i10 >= 0) {
                                        arrayList.add(new g.a((em.g) obj, viewModel));
                                        i10 = i11;
                                    } else {
                                        zr.p.h();
                                        throw null;
                                    }
                                }
                                lVar2.D(arrayList, true);
                                gVar.f27767a.p();
                            } else {
                                Intrinsics.k("historySection");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("emptySection");
                            throw null;
                        }
                    } else {
                        gp.l lVar3 = gVar.f27770d;
                        if (lVar3 != null) {
                            lVar3.C(new d9.b(R.layout.cell_history_empty, 1));
                            gp.l lVar4 = gVar.f27769c;
                            if (lVar4 != null) {
                                lVar4.D(zr.b0.f39229a, true);
                            } else {
                                Intrinsics.k("historySection");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("emptySection");
                            throw null;
                        }
                    }
                    return Unit.f21786a;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k0 extends ms.j implements Function1<String, Unit> {
        public k0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            p pVar = p.this;
            fn.a w02 = pVar.w0();
            androidx.fragment.app.v f02 = pVar.f0();
            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
            an.a0 u02 = pVar.u0();
            k7.b bVar = pVar.f27818p0;
            if (bVar != null) {
                an.m mVar = new an.m(new sn.n(w02, f02, u02, bVar, null));
                Uri parse = Uri.parse(str2);
                Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                mVar.a(parse);
                return Unit.f21786a;
            }
            Intrinsics.k("endpoint");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l extends d9.o {
        public l() {
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l0 extends ms.j implements Function1<Boolean, Unit> {
        public l0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            boolean z10;
            p pVar = p.this;
            Iterator it = pVar.f27824v0.iterator();
            int i10 = 0;
            while (true) {
                if (it.hasNext()) {
                    if (((qo.k0) it.next()).f28702d == em.b.STORE) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        break;
                    }
                    i10++;
                } else {
                    i10 = -1;
                    break;
                }
            }
            if (i10 >= 0) {
                io ioVar = pVar.f27825w0;
                if (ioVar != null) {
                    RecyclerView.f adapter = ioVar.H.F.getAdapter();
                    if (adapter != null) {
                        adapter.q(i10);
                    }
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m0 extends ms.j implements Function1<o1, Unit> {
        public m0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            p.this.f0().onBackPressed();
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n extends ms.j implements Function1<SPAResponseT<com.fastretailing.data.product.entity.local.o>, Unit> {
        public n() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(SPAResponseT<com.fastretailing.data.product.entity.local.o> sPAResponseT) {
            SPAResponseT<com.fastretailing.data.product.entity.local.o> it = sPAResponseT;
            Intrinsics.checkNotNullParameter(it, "it");
            p pVar = p.this;
            po.g gVar = pVar.f27823u0;
            if (gVar != null) {
                com.fastretailing.data.product.entity.local.o result = it.getResult();
                Intrinsics.c(result);
                ArrayList<com.fastretailing.data.product.entity.local.d> trendingList = result.a();
                zl.n keywordProductListViewModel = pVar.f27820r0;
                if (keywordProductListViewModel != null) {
                    androidx.fragment.app.v requireActivity = pVar.f0();
                    Intrinsics.checkNotNullExpressionValue(requireActivity, "requireActivity(...)");
                    dm.q searchContentsViewModel = pVar.f27819q0;
                    if (searchContentsViewModel != null) {
                        Intrinsics.checkNotNullParameter(trendingList, "trendingList");
                        Intrinsics.checkNotNullParameter(keywordProductListViewModel, "keywordProductListViewModel");
                        Intrinsics.checkNotNullParameter(requireActivity, "requireActivity");
                        Intrinsics.checkNotNullParameter(searchContentsViewModel, "searchContentsViewModel");
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it2 = trendingList.iterator();
                        while (true) {
                            boolean z10 = true;
                            if (!it2.hasNext()) {
                                break;
                            }
                            Object next = it2.next();
                            if (((com.fastretailing.data.product.entity.local.d) next).g() == null) {
                                z10 = false;
                            }
                            if (z10) {
                                arrayList.add(next);
                            }
                        }
                        ArrayList arrayList2 = new ArrayList(zr.q.i(arrayList));
                        Iterator it3 = arrayList.iterator();
                        while (it3.hasNext()) {
                            arrayList2.add(new g.b((com.fastretailing.data.product.entity.local.d) it3.next(), keywordProductListViewModel, requireActivity, searchContentsViewModel));
                        }
                        gp.l lVar = gVar.f27771e;
                        if (lVar != null) {
                            lVar.D(arrayList2, true);
                            return Unit.f21786a;
                        }
                        Intrinsics.k("trendingWordsSection");
                        throw null;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("keywordProductListViewModel");
                throw null;
            }
            Intrinsics.k("helper");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n0<T> implements yq.e {

        /* compiled from: SearchContentsFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f27859a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.ACCESS_RESTRICTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f27859a = iArr;
            }
        }

        public n0() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            int i10;
            androidx.fragment.app.h0 h0Var;
            androidx.fragment.app.a1 a1Var;
            gk.n it = (gk.n) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            o.a aVar = it.h;
            if (aVar == null) {
                i10 = -1;
            } else {
                i10 = a.f27859a[aVar.ordinal()];
            }
            boolean z10 = true;
            p fragment = p.this;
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
                        zl.n nVar = fragment.f27820r0;
                        if (nVar != null) {
                            String message = nVar.f38778r.a();
                            if (message.length() != 0) {
                                z10 = false;
                            }
                            if (z10) {
                                message = fragment.g0().getString(R.string.text_app_error_excessive_access_dialog_description);
                                Intrinsics.checkNotNullExpressionValue(message, "getString(...)");
                            }
                            Intrinsics.checkNotNullParameter(message, "message");
                            bundle.putString("message_string", message);
                            bundle.putBoolean("should_dismiss_on_touched_outside", false);
                            h0Var.c0("positive_listener", a1Var, new a1.d(new po.q(fragment), 7));
                            bundle.putInt("positive_label", R.string.text_ok);
                            e9.a aVar2 = new e9.a();
                            aVar2.k0(bundle);
                            aVar2.z0(fragment.t(), "");
                            return;
                        }
                        Intrinsics.k("keywordProductListViewModel");
                        throw null;
                    }
                    throw new IllegalStateException("Required value was null.");
                }
                throw new IllegalStateException("Required value was null.");
            }
            io ioVar = fragment.f27825w0;
            if (ioVar != null) {
                View view = ioVar.f15082e;
                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                zl.n nVar2 = fragment.f27820r0;
                if (nVar2 != null) {
                    i1 i1Var = fragment.f27813k0;
                    if (i1Var != null) {
                        lj.o.i(fragment, it, view, nVar2, i1Var, 0, false, 48);
                        return;
                    } else {
                        Intrinsics.k("networkStateObserver");
                        throw null;
                    }
                }
                Intrinsics.k("keywordProductListViewModel");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o extends ms.j implements Function1<String, Unit> {
        public o() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            hj.j.t(p.this.v0(), "search_by_trendword", "click_search_box", str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o0 extends ms.j implements Function1<e.b, Unit> {
        public o0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(e.b bVar) {
            boolean z10;
            e.b bVar2 = bVar;
            p pVar = p.this;
            hj.a aVar = pVar.f27811i0;
            if (aVar != null) {
                hj.a.b(aVar, "Search", "Search", null, 0L, null, null, bVar2.a(), null, null, null, null, null, null, null, 130812);
                hj.j v02 = pVar.v0();
                String a10 = bVar2.a();
                if (a10 == null) {
                    a10 = "";
                }
                v02.k(pVar, a10);
                String b9 = bVar2.b();
                if (b9 != null) {
                    if (b9.length() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        fn.a w02 = pVar.w0();
                        String a11 = bVar2.a();
                        k7.b bVar3 = pVar.f27818p0;
                        if (bVar3 != null) {
                            an.m mVar = new an.m(new po.r(bVar3, w02, a11));
                            Uri parse = Uri.parse(bVar2.b());
                            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                            mVar.a(parse);
                        } else {
                            Intrinsics.k("endpoint");
                            throw null;
                        }
                    }
                }
                androidx.fragment.app.v f02 = pVar.f0();
                Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
                lj.a.a(f02);
                return Unit.f21786a;
            }
            Intrinsics.k("analyticsManager");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* renamed from: po.p$p, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0375p extends ms.j implements Function1<em.g, Unit> {
        public C0375p() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(em.g gVar) {
            int i10;
            Integer num;
            Integer num2;
            String str;
            String str2;
            Integer num3;
            Integer num4;
            em.g history = gVar;
            dm.q qVar = p.this.f27819q0;
            String str3 = null;
            if (qVar != null) {
                Intrinsics.c(history);
                Intrinsics.checkNotNullParameter(history, "history");
                hj.a.b(qVar.f12074q, "Search", "Click_SearchHistory", "SearchHistory", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                int i11 = q.b.f12090a[history.f13322b.ordinal()];
                if (i11 != 1) {
                    String str4 = history.f13324d;
                    if (i11 != 2) {
                        if (i11 != 3) {
                            if (i11 == 4) {
                                qVar.f12080x.c(str4);
                                qVar.F(history);
                            }
                        } else {
                            int i12 = 0;
                            g.a aVar = history.f13326f;
                            if (aVar != null && (num4 = aVar.f13332a) != null) {
                                i10 = num4.intValue();
                            } else {
                                i10 = 0;
                            }
                            g.a aVar2 = history.f13327g;
                            if (aVar2 != null && (num3 = aVar2.f13332a) != null) {
                                i12 = num3.intValue();
                            }
                            int i13 = i12;
                            String str5 = history.f13329j;
                            g.a aVar3 = history.h;
                            if (aVar3 != null) {
                                num = aVar3.f13332a;
                            } else {
                                num = null;
                            }
                            em.j jVar = qVar.R;
                            gk.c0 c0Var = gk.c0.CATEGORY;
                            if (aVar2 != null) {
                                num2 = aVar2.f13332a;
                            } else {
                                num2 = null;
                            }
                            ArrayList a10 = jVar.a(c0Var, num2);
                            if (aVar != null) {
                                str = aVar.f13333b;
                            } else {
                                str = null;
                            }
                            if (aVar != null) {
                                str2 = aVar.f13334c;
                            } else {
                                str2 = null;
                            }
                            if (aVar2 != null) {
                                str3 = aVar2.f13334c;
                            }
                            qVar.f12079w.c(new Pair<>(im.e.HistoryCategory, new q.a(i10, i13, str5, num, a10, str, str2, str3)));
                            qVar.F(history);
                        }
                    } else {
                        qVar.f12078v.c(new e.b(history.f13330k, str4, null));
                        qVar.F(history);
                    }
                } else {
                    tr.b<String> bVar = qVar.A;
                    String str6 = history.f13323c;
                    bVar.c(str6);
                    qVar.C(im.e.HistoryKeyword, str6);
                }
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class p0 extends ms.j implements Function1<d9.c, Unit> {
        public p0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.c cVar) {
            zl.n nVar = p.this.f27820r0;
            if (nVar != null) {
                m1.z(nVar, false, true, null, null, null, null, 104);
                return Unit.f21786a;
            }
            Intrinsics.k("keywordProductListViewModel");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class q extends ms.j implements Function1<o1, Unit> {
        public q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            fn.a w02 = p.this.w0();
            y8.c storeSelectionScenario = y8.c.O2O;
            Intrinsics.checkNotNullParameter(storeSelectionScenario, "storeSelectionScenario");
            int i10 = StoreActivity.f11091d;
            Activity activity = w02.f14016a;
            activity.startActivity(StoreActivity.a.a(activity, null, null, storeSelectionScenario));
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class q0 extends ms.j implements Function1<yr.l<? extends em.f, ? extends zl.b, ? extends am.g>, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<zl.g0> f27865a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ p f27866b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public q0(PagingAdapter<? super zl.g0> pagingAdapter, p pVar) {
            super(1);
            this.f27865a = pagingAdapter;
            this.f27866b = pVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(yr.l<? extends em.f, ? extends zl.b, ? extends am.g> lVar) {
            yr.l<? extends em.f, ? extends zl.b, ? extends am.g> lVar2 = lVar;
            am.g gVar = (am.g) lVar2.f37749c;
            ArrayList arrayList = new ArrayList();
            List<zl.h0> list = gVar.f1266b;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : list) {
                if (((zl.h0) obj).f38652a instanceof zl.g0) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                zl.f0 f0Var = ((zl.h0) it.next()).f38652a;
                Intrinsics.d(f0Var, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.productlist.ProductItem");
                arrayList.add((zl.g0) f0Var);
            }
            this.f27865a.S(arrayList, true);
            dm.q qVar = this.f27866b.f27819q0;
            if (qVar != null) {
                qVar.B.s(qVar.f12076s.f15069b);
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class r extends ms.j implements Function1<e.c, Unit> {
        public r() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(e.c cVar) {
            Integer num;
            g.a aVar;
            g.a aVar2;
            Integer num2;
            String str;
            g.a aVar3;
            e.c suggestion = cVar;
            dm.q qVar = p.this.f27819q0;
            if (qVar != null) {
                Intrinsics.c(suggestion);
                Intrinsics.checkNotNullParameter(suggestion, "suggestion");
                em.a aVar4 = suggestion.f13305a;
                int i10 = aVar4.f13284a;
                em.a aVar5 = suggestion.f13306b;
                int i11 = aVar5.f13284a;
                String str2 = aVar5.f13285b;
                em.a aVar6 = suggestion.f13307c;
                if (aVar6 != null) {
                    num = Integer.valueOf(aVar6.f13284a);
                } else {
                    num = null;
                }
                qVar.f12079w.c(new Pair<>(im.e.SuggestCategory, new q.a(i10, i11, str2, num, suggestion.f13308d, aVar4.f13285b, null, null)));
                em.i iVar = em.i.CATEGORY;
                Integer valueOf = Integer.valueOf(aVar4.f13284a);
                String str3 = aVar4.f13285b;
                if (str3 != null) {
                    aVar = new g.a(valueOf, str3, aVar4.f13286c);
                } else {
                    aVar = null;
                }
                Integer valueOf2 = Integer.valueOf(aVar5.f13284a);
                String str4 = aVar5.f13285b;
                if (str4 != null) {
                    aVar2 = new g.a(valueOf2, str4, aVar5.f13286c);
                } else {
                    aVar2 = null;
                }
                if (aVar6 != null) {
                    num2 = Integer.valueOf(aVar6.f13284a);
                } else {
                    num2 = null;
                }
                if (aVar6 != null) {
                    str = aVar6.f13285b;
                } else {
                    str = null;
                }
                if (str != null) {
                    aVar3 = new g.a(num2, str, null);
                } else {
                    aVar3 = null;
                }
                qVar.F(new em.g(iVar, (String) null, (String) null, 0L, aVar, aVar2, aVar3, suggestion.f13311g.ordinal(), 29));
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class r0 extends ms.j implements Function1<List<? extends m3>, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ p f27868a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<m3> f27869b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r0(PagingAdapter pagingAdapter, p pVar) {
            super(1);
            this.f27868a = pVar;
            this.f27869b = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends m3> list) {
            List<? extends m3> list2 = list;
            Intrinsics.c(list2);
            ArrayList arrayList = new ArrayList();
            for (Object obj : list2) {
                if (true ^ ((m3) obj).f38810b.isEmpty()) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                p pVar = this.f27868a;
                hj.j v02 = pVar.v0();
                zl.n nVar = pVar.f27820r0;
                if (nVar != null) {
                    hj.j.t(v02, "queryrelaxation", "display_queryrelaxation", null, null, null, null, null, null, null, null, null, nVar.t1, null, null, null, null, null, null, null, 1044476);
                } else {
                    Intrinsics.k("keywordProductListViewModel");
                    throw null;
                }
            }
            this.f27869b.S(arrayList, true);
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class s extends ms.j implements Function1<e.d, Unit> {
        public s() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(e.d dVar) {
            String str;
            g.a aVar;
            e.d suggestion = dVar;
            p pVar = p.this;
            dm.q qVar = pVar.f27819q0;
            if (qVar != null) {
                qVar.Q.s(true);
                p.s0(pVar, suggestion.c(), "keywords");
                dm.q qVar2 = pVar.f27819q0;
                if (qVar2 != null) {
                    Intrinsics.checkNotNullParameter(suggestion, "suggestion");
                    im.e eVar = im.e.HistoryKeyword;
                    String c10 = suggestion.c();
                    if (c10 == null) {
                        c10 = "";
                    }
                    qVar2.u.c(new Pair<>(eVar, c10));
                    qVar2.f12076s.s(false);
                    String c11 = suggestion.c();
                    if (c11 == null) {
                        c11 = "";
                    }
                    qVar2.A.c(c11);
                    em.i iVar = em.i.KEYWORD;
                    String c12 = suggestion.c();
                    if (c12 == null) {
                        str = "";
                    } else {
                        str = c12;
                    }
                    long currentTimeMillis = System.currentTimeMillis();
                    Integer b9 = suggestion.b();
                    String a10 = suggestion.a();
                    if (a10 != null) {
                        aVar = new g.a(b9, a10, null);
                    } else {
                        aVar = null;
                    }
                    qVar2.F(new em.g(iVar, str, (String) null, currentTimeMillis, aVar, (g.a) null, (g.a) null, 0, 457));
                    return Unit.f21786a;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class s0 extends ms.j implements Function1<d9.h, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<zl.g0> f27871a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public s0(PagingAdapter<? super zl.g0> pagingAdapter) {
            super(1);
            this.f27871a = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.h hVar) {
            d9.h hVar2 = hVar;
            Intrinsics.c(hVar2);
            this.f27871a.N(hVar2, true);
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class t extends ms.j implements Function1<e.b, Unit> {
        public t() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(e.b bVar) {
            String str;
            String str2;
            e.b suggestion = bVar;
            String a10 = suggestion.a();
            p pVar = p.this;
            p.s0(pVar, a10, "features");
            dm.q qVar = pVar.f27819q0;
            if (qVar != null) {
                Intrinsics.checkNotNullParameter(suggestion, "suggestion");
                qVar.f12078v.c(suggestion);
                qVar.f12076s.s(false);
                em.i iVar = em.i.FEATURE;
                String a11 = suggestion.a();
                if (a11 == null) {
                    str = "";
                } else {
                    str = a11;
                }
                String b9 = suggestion.b();
                if (b9 == null) {
                    str2 = "";
                } else {
                    str2 = b9;
                }
                qVar.F(new em.g(iVar, str, str2, 0L, (g.a) null, (g.a) null, (g.a) null, 0, 497));
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class t0 extends ms.j implements Function1<String, Unit> {
        public t0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            Intrinsics.c(str2);
            n.a aVar = new n.a(str2, null, null, null, null, null, null, null, null, 1022);
            int i10 = ProductSearchActivity.f11031d;
            p pVar = p.this;
            Context context = pVar.g0();
            Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) ProductSearchActivity.class);
            intent.putExtra("preset_aggregations", aVar);
            intent.putExtra("from_deep_link", true);
            pVar.q0(intent);
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class u extends ms.j implements Function1<e.a, Unit> {
        public u() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(e.a aVar) {
            e.a aVar2 = aVar;
            String h = aVar2.h();
            p pVar = p.this;
            p.s0(pVar, h, "categories");
            dm.q qVar = pVar.f27819q0;
            if (qVar != null) {
                qVar.B(aVar2, false);
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class u0 extends k.a {
        public u0() {
        }

        /* JADX WARN: Removed duplicated region for block: B:62:0x011a  */
        /* JADX WARN: Removed duplicated region for block: B:65:0x0126  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x0147  */
        @Override // h1.k.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void e(int i10, @NotNull h1.k sender) {
            ViewPropertyAnimator viewPropertyAnimator;
            io ioVar;
            ViewPropertyAnimator alpha;
            ViewPropertyAnimator startDelay;
            ViewPropertyAnimator viewPropertyAnimator2;
            ViewPropertyAnimator translationY;
            ViewPropertyAnimator startDelay2;
            Intrinsics.checkNotNullParameter(sender, "sender");
            p fragment = p.this;
            zl.n nVar = fragment.f27820r0;
            if (nVar != null) {
                int i11 = 1;
                if (nVar.f38819w1.f15069b) {
                    hj.a aVar = fragment.f27811i0;
                    if (aVar != null) {
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        String y10 = fragment.y(R.string.ProductSearchFragment_SearchResult);
                        Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
                        aVar.d(y10, null);
                        io ioVar2 = fragment.f27825w0;
                        if (ioVar2 != null) {
                            ViewPropertyAnimator alpha2 = ioVar2.F.f15082e.animate().alpha(0.0f);
                            if (alpha2 != null) {
                                alpha2.withEndAction(new d1(fragment, 21));
                            }
                            io ioVar3 = fragment.f27825w0;
                            if (ioVar3 != null) {
                                Intrinsics.checkNotNullExpressionValue(fragment.g0(), "requireContext(...)");
                                ioVar3.L.setY(lj.i.c(r9));
                                io ioVar4 = fragment.f27825w0;
                                if (ioVar4 != null) {
                                    ViewPropertyAnimator animate = ioVar4.L.animate();
                                    if (animate != null && (translationY = animate.translationY(0.0f)) != null && (startDelay2 = translationY.setStartDelay(100L)) != null) {
                                        viewPropertyAnimator2 = startDelay2.withStartAction(new po.l(fragment, i11));
                                    } else {
                                        viewPropertyAnimator2 = null;
                                    }
                                    if (viewPropertyAnimator2 != null) {
                                        viewPropertyAnimator2.setInterpolator(new AccelerateDecelerateInterpolator());
                                    }
                                    rk.d dVar = fragment.f27821s0;
                                    if (dVar != null) {
                                        dVar.t(-1);
                                        io ioVar5 = fragment.f27825w0;
                                        if (ioVar5 != null) {
                                            ioVar5.C.setVisibility(0);
                                            if (fragment.u0().Y0()) {
                                                zl.n nVar2 = fragment.f27820r0;
                                                if (nVar2 != null) {
                                                    Boolean bool = Boolean.FALSE;
                                                    m1.z(nVar2, true, false, bool, bool, nVar2.f38770l1, bool, 40);
                                                    return;
                                                } else {
                                                    Intrinsics.k("keywordProductListViewModel");
                                                    throw null;
                                                }
                                            }
                                            return;
                                        }
                                        Intrinsics.k("binding");
                                        throw null;
                                    }
                                    Intrinsics.k("bottomNavigationViewModel");
                                    throw null;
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
                    Intrinsics.k("analyticsManager");
                    throw null;
                }
                lj.g.c(nVar.f38820x1, false);
                zl.n nVar3 = fragment.f27820r0;
                if (nVar3 != null) {
                    nVar3.S();
                    io ioVar6 = fragment.f27825w0;
                    if (ioVar6 != null) {
                        ViewPropertyAnimator animate2 = ioVar6.L.animate();
                        if (animate2 != null) {
                            Intrinsics.checkNotNullExpressionValue(fragment.g0(), "requireContext(...)");
                            ViewPropertyAnimator translationY2 = animate2.translationY(lj.i.c(r0));
                            if (translationY2 != null) {
                                viewPropertyAnimator = translationY2.withEndAction(new po.m(fragment, i11));
                                if (viewPropertyAnimator != null) {
                                    viewPropertyAnimator.setInterpolator(new AccelerateDecelerateInterpolator());
                                }
                                ioVar = fragment.f27825w0;
                                if (ioVar == null) {
                                    ViewPropertyAnimator animate3 = ioVar.F.E.animate();
                                    if (animate3 != null && (alpha = animate3.alpha(1.0f)) != null && (startDelay = alpha.setStartDelay(100L)) != null) {
                                        startDelay.withStartAction(new po.n(fragment, 1));
                                        return;
                                    }
                                    return;
                                }
                                Intrinsics.k("binding");
                                throw null;
                            }
                        }
                        viewPropertyAnimator = null;
                        if (viewPropertyAnimator != null) {
                        }
                        ioVar = fragment.f27825w0;
                        if (ioVar == null) {
                        }
                    } else {
                        Intrinsics.k("binding");
                        throw null;
                    }
                } else {
                    Intrinsics.k("keywordProductListViewModel");
                    throw null;
                }
            } else {
                Intrinsics.k("keywordProductListViewModel");
                throw null;
            }
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class v extends ms.j implements Function1<o1, Unit> {
        public v() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            p pVar = p.this;
            if (lj.h.c(pVar.f27827y0)) {
                zl.n nVar = pVar.f27820r0;
                if (nVar != null) {
                    List<e.a> list = nVar.L;
                    pVar.f27827y0 = list;
                    nVar.M = list;
                } else {
                    Intrinsics.k("keywordProductListViewModel");
                    throw null;
                }
            }
            int i10 = qo.a.I0;
            List<e.a> list2 = pVar.f27827y0;
            qo.a aVar = new qo.a();
            aVar.H0 = list2;
            Bundle bundle = new Bundle();
            bundle.putBoolean("from_text_search", true);
            bundle.putBoolean("form_target_Key_search", false);
            aVar.k0(bundle);
            androidx.fragment.app.h0 t7 = pVar.h0().t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            aVar.z0(t7, "");
            return Unit.f21786a;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class w extends ms.j implements Function1<em.b, Unit> {
        public w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(em.b bVar) {
            em.b bVar2 = bVar;
            p pVar = p.this;
            io ioVar = pVar.f27825w0;
            if (ioVar != null) {
                ioVar.E.removeAllViews();
                int i10 = h1.f28684n0;
                Intrinsics.c(bVar2);
                h1 a10 = h1.a.a(bVar2, true, false);
                androidx.fragment.app.h0 t7 = pVar.h0().t();
                Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
                t7.getClass();
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(t7);
                io ioVar2 = pVar.f27825w0;
                if (ioVar2 != null) {
                    aVar.e(ioVar2.E.getId(), a10, null);
                    aVar.g();
                    return Unit.f21786a;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class x extends ms.j implements Function1<TextView, Unit> {
        public x() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(TextView textView) {
            TextView textView2 = textView;
            p pVar = p.this;
            io ioVar = pVar.f27825w0;
            if (ioVar != null) {
                ioVar.D.setVisibility(0);
                io ioVar2 = pVar.f27825w0;
                if (ioVar2 != null) {
                    ViewGroup.LayoutParams layoutParams = ioVar2.D.getLayoutParams();
                    Intrinsics.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    io ioVar3 = pVar.f27825w0;
                    if (ioVar3 != null) {
                        marginLayoutParams.topMargin = ioVar3.H.E.getHeight();
                        io ioVar4 = pVar.f27825w0;
                        if (ioVar4 != null) {
                            ioVar4.D.setLayoutParams(marginLayoutParams);
                            textView2.setTypeface(null, 1);
                            textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_up_arrow, 0);
                            io ioVar5 = pVar.f27825w0;
                            if (ioVar5 != null) {
                                ioVar5.K.post(new po.o(pVar, 1));
                                textView2.post(new s1.a(23, pVar, textView2));
                                return Unit.f21786a;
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
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class y extends ms.j implements Function1<TextView, Unit> {
        public y() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(TextView textView) {
            TextView textView2 = textView;
            p pVar = p.this;
            io ioVar = pVar.f27825w0;
            if (ioVar != null) {
                ioVar.O.setVisibility(0);
                textView2.post(new s1.b(17, pVar, textView2));
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class z extends ms.j implements Function1<o1, Unit> {
        public z() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            io ioVar = p.this.f27825w0;
            if (ioVar != null) {
                ioVar.D.setVisibility(8);
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void s0(p pVar, String str, String str2) {
        Pair pair;
        io ioVar = pVar.f27825w0;
        if (ioVar != null) {
            int i10 = b.f27831a[pVar.B0.get(ioVar.R.getSelectedTabPosition()).f17086b.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 == 3) {
                        pair = new Pair(str2, "click_typeahead_feature_tab");
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    pair = new Pair(str2, "click_typeahead_category_tab");
                }
            } else {
                pair = new Pair(str2, "click_typeahead_all_tab");
            }
            hj.j.t(pVar.v0(), "typeahead", (String) pair.f21785b, (String) pair.f21784a, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, null, 1044472);
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        String key;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f27810h0;
        if (bVar != null) {
            Fragment h02 = h0();
            this.f27819q0 = (dm.q) a2.p.d(h02, "requireParentFragment(...)", h02, bVar, dm.q.class);
            r0.b bVar2 = this.f27810h0;
            if (bVar2 != null) {
                Fragment h03 = h0();
                this.f27820r0 = (zl.n) a2.p.d(h03, "requireParentFragment(...)", h03, bVar2, zl.n.class);
                r0.b bVar3 = this.f27810h0;
                if (bVar3 != null) {
                    androidx.fragment.app.v f02 = f0();
                    this.f27821s0 = (rk.d) a2.p.e(f02, "requireActivity(...)", f02, bVar3, rk.d.class);
                    r0.b bVar4 = this.f27810h0;
                    if (bVar4 != null) {
                        androidx.fragment.app.v f03 = f0();
                        this.f27822t0 = (um.z) a2.p.e(f03, "requireActivity(...)", f03, bVar4, um.z.class);
                        a1 a1Var = this.f27815m0;
                        if (a1Var != null) {
                            this.f27816n0 = lj.l0.a(a1Var);
                            zl.n nVar = this.f27820r0;
                            if (nVar != null) {
                                Bundle bundle = this.f3302i;
                                if (bundle != null) {
                                    key = bundle.getString("parent_type");
                                } else {
                                    key = null;
                                }
                                if (key != null) {
                                    Intrinsics.checkNotNullParameter(key, "key");
                                    nVar.f38822z1 = key;
                                    zl.o oVar = new zl.o(nVar);
                                    tr.a<String> aVar = nVar.f38821y1;
                                    aVar.getClass();
                                    hr.s sVar = new hr.s(aVar, oVar);
                                    wq.o oVar2 = nVar.f38815q1;
                                    hr.s0 x10 = sVar.x(oVar2);
                                    wq.o oVar3 = nVar.f38814p1;
                                    hr.h0 r10 = x10.r(oVar3);
                                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                    cr.k h10 = or.c.h(r10, zl.p.f38844a, null, new zl.q(nVar), 2);
                                    xq.a aVar2 = nVar.f29715i;
                                    or.a.a(h10, aVar2);
                                    m1.H(nVar, nVar.f38819w1, null, 2);
                                    String str = nVar.f38822z1;
                                    if (str != null) {
                                        hr.s0 x11 = nVar.f38811m1.o1(str).r(oVar3).x(oVar2);
                                        Intrinsics.checkNotNullExpressionValue(x11, "subscribeOn(...)");
                                        or.a.a(or.c.h(x11, zl.s.f38917a, null, new zl.t(nVar), 2), aVar2);
                                        hr.h0 r11 = nVar.f38774p.x1().r(nVar.f38789x);
                                        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                        or.a.a(or.c.h(r11, zl.s1.f38920a, null, new t1(nVar), 2), aVar2);
                                        h1.o<gk.w> oVar4 = nVar.G0;
                                        oVar4.h(new zl.r(oVar4, nVar));
                                        return;
                                    }
                                    Intrinsics.k("key");
                                    throw null;
                                }
                                throw new IllegalStateException("Required value was null.".toString());
                            }
                            Intrinsics.k("keywordProductListViewModel");
                            throw null;
                        }
                        Intrinsics.k("regionPreferences");
                        throw null;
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
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LayoutInflater from = LayoutInflater.from(u());
        int i10 = io.W;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        io ioVar = (io) h1.v.Y(from, R.layout.fragment_search_contents, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(ioVar, "inflate(...)");
        this.f27825w0 = ioVar;
        if (ioVar != null) {
            ioVar.Q.setColorSchemeResources(android.R.color.black);
            io ioVar2 = this.f27825w0;
            if (ioVar2 != null) {
                return ioVar2.f15082e;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f27809f0.d();
        zl.n nVar = this.f27820r0;
        if (nVar != null) {
            nVar.f38819w1.c(this.f27826x0);
            this.M = true;
        } else {
            Intrinsics.k("keywordProductListViewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Y() {
        PagingAdapter.ScrollControlLayoutManager scrollControlLayoutManager;
        int i10;
        View B;
        io ioVar = this.f27825w0;
        if (ioVar != null) {
            RecyclerView.n layoutManager = ioVar.K.getLayoutManager();
            if (layoutManager instanceof PagingAdapter.ScrollControlLayoutManager) {
                scrollControlLayoutManager = (PagingAdapter.ScrollControlLayoutManager) layoutManager;
            } else {
                scrollControlLayoutManager = null;
            }
            if (scrollControlLayoutManager != null) {
                int Z0 = scrollControlLayoutManager.Z0();
                this.f27828z0 = Z0;
                if (Z0 >= 0 && (B = scrollControlLayoutManager.B(Z0)) != null) {
                    i10 = B.getTop();
                } else {
                    i10 = 0;
                }
                this.A0 = i10;
            }
            androidx.fragment.app.v s10 = s();
            if (s10 != null) {
                lj.a.a(s10);
            }
            rk.d dVar = this.f27821s0;
            if (dVar != null) {
                dVar.t(-1);
                this.M = true;
                return;
            } else {
                Intrinsics.k("bottomNavigationViewModel");
                throw null;
            }
        }
        Intrinsics.k("binding");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        hr.l a10;
        hr.l a11;
        hr.l a12;
        hr.l a13;
        hr.l a14;
        hr.l a15;
        hr.l a16;
        hr.l a17;
        hr.l a18;
        hr.l a19;
        hr.l a20;
        hr.l a21;
        hr.l a22;
        hr.l a23;
        hr.l a24;
        hr.l a25;
        Intrinsics.checkNotNullParameter(view, "view");
        io ioVar = this.f27825w0;
        if (ioVar != null) {
            dm.q qVar = this.f27819q0;
            if (qVar != null) {
                ioVar.p0(qVar);
                io ioVar2 = this.f27825w0;
                if (ioVar2 != null) {
                    zl.n nVar = this.f27820r0;
                    if (nVar != null) {
                        ioVar2.o0(nVar);
                        io ioVar3 = this.f27825w0;
                        if (ioVar3 != null) {
                            rk.d dVar = this.f27821s0;
                            if (dVar != null) {
                                ioVar3.n0(dVar);
                                io ioVar4 = this.f27825w0;
                                if (ioVar4 != null) {
                                    ox oxVar = ioVar4.F.G;
                                    dm.q qVar2 = this.f27819q0;
                                    if (qVar2 != null) {
                                        oxVar.n0(qVar2);
                                        io ioVar5 = this.f27825w0;
                                        if (ioVar5 != null) {
                                            dm.q qVar3 = this.f27819q0;
                                            if (qVar3 != null) {
                                                ioVar5.F.o0(qVar3);
                                                po.g gVar = new po.g();
                                                this.f27823u0 = gVar;
                                                io ioVar6 = this.f27825w0;
                                                if (ioVar6 != null) {
                                                    RecyclerView trendingWordsList = ioVar6.F.J;
                                                    Intrinsics.checkNotNullExpressionValue(trendingWordsList, "trendingWordsList");
                                                    io ioVar7 = this.f27825w0;
                                                    if (ioVar7 != null) {
                                                        RecyclerView historyList = ioVar7.F.D;
                                                        Intrinsics.checkNotNullExpressionValue(historyList, "historyList");
                                                        gVar.a(trendingWordsList, historyList);
                                                        zl.n nVar2 = this.f27820r0;
                                                        if (nVar2 != null) {
                                                            Resources x10 = x();
                                                            Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                                                            v.a aVar = w7.v.Companion;
                                                            zl.n nVar3 = this.f27820r0;
                                                            if (nVar3 != null) {
                                                                String E = nVar3.E();
                                                                aVar.getClass();
                                                                PagingAdapter pagingAdapter = new PagingAdapter(new po.c(nVar2, x10, v.a.a(E)), false, 20);
                                                                io ioVar8 = this.f27825w0;
                                                                if (ioVar8 != null) {
                                                                    RecyclerView productSearchList = ioVar8.K;
                                                                    Intrinsics.checkNotNullExpressionValue(productSearchList, "productSearchList");
                                                                    pagingAdapter.P(productSearchList);
                                                                    io ioVar9 = this.f27825w0;
                                                                    if (ioVar9 != null) {
                                                                        RecyclerView productSearchList2 = ioVar9.K;
                                                                        Intrinsics.checkNotNullExpressionValue(productSearchList2, "productSearchList");
                                                                        pagingAdapter.A(new a(productSearchList2));
                                                                        zl.n nVar4 = this.f27820r0;
                                                                        if (nVar4 != null) {
                                                                            dm.q qVar4 = this.f27819q0;
                                                                            if (qVar4 != null) {
                                                                                PagingAdapter pagingAdapter2 = new PagingAdapter(new po.i(nVar4, qVar4), false, 20);
                                                                                io ioVar10 = this.f27825w0;
                                                                                if (ioVar10 != null) {
                                                                                    ioVar10.K.i(new l());
                                                                                    androidx.fragment.app.h0 t7 = t();
                                                                                    Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
                                                                                    Context g02 = g0();
                                                                                    Intrinsics.checkNotNullExpressionValue(g02, "requireContext(...)");
                                                                                    po.s sVar = new po.s(g02, t7);
                                                                                    io ioVar11 = this.f27825w0;
                                                                                    if (ioVar11 != null) {
                                                                                        ioVar11.S.setAdapter(sVar);
                                                                                        io ioVar12 = this.f27825w0;
                                                                                        if (ioVar12 != null) {
                                                                                            ioVar12.R.setupWithViewPager(ioVar12.S);
                                                                                            sVar.n(zr.z.M(this.B0));
                                                                                            cr.k a26 = t0().a();
                                                                                            xq.a aVar2 = this.f27809f0;
                                                                                            or.a.a(a26, aVar2);
                                                                                            io ioVar13 = this.f27825w0;
                                                                                            if (ioVar13 != null) {
                                                                                                m mVar = new m();
                                                                                                ArrayList<TabLayout.c> arrayList = ioVar13.R.T;
                                                                                                if (!arrayList.contains(mVar)) {
                                                                                                    arrayList.add(mVar);
                                                                                                }
                                                                                                dm.q qVar5 = this.f27819q0;
                                                                                                if (qVar5 != null) {
                                                                                                    hr.h0 r10 = qVar5.u.r(vq.b.a());
                                                                                                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                                                                                    or.a.a(or.c.h(r10, null, null, new e0(), 3), aVar2);
                                                                                                    if (u0().Y0()) {
                                                                                                        zl.n nVar5 = this.f27820r0;
                                                                                                        if (nVar5 != null) {
                                                                                                            nVar5.a0();
                                                                                                        } else {
                                                                                                            Intrinsics.k("keywordProductListViewModel");
                                                                                                            throw null;
                                                                                                        }
                                                                                                    }
                                                                                                    dm.q qVar6 = this.f27819q0;
                                                                                                    if (qVar6 != null) {
                                                                                                        hr.h0 r11 = qVar6.f12078v.r(vq.b.a());
                                                                                                        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                                                                                        or.a.a(or.c.h(r11, null, null, new o0(), 3), aVar2);
                                                                                                        hr.h0 r12 = pagingAdapter.f8179m.r(vq.b.a());
                                                                                                        Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                                                                                        or.a.a(or.c.h(r12, null, null, new p0(), 3), aVar2);
                                                                                                        zl.n nVar6 = this.f27820r0;
                                                                                                        if (nVar6 != null) {
                                                                                                            hr.h0 r13 = nVar6.U.r(vq.b.a());
                                                                                                            Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                                                                                            or.a.a(or.c.h(r13, null, null, new q0(pagingAdapter, this), 3), aVar2);
                                                                                                            if (u0().Y0()) {
                                                                                                                zl.n nVar7 = this.f27820r0;
                                                                                                                if (nVar7 != null) {
                                                                                                                    hr.h0 r14 = nVar7.V.r(vq.b.a());
                                                                                                                    Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                                                                                                    or.a.a(or.c.h(r14, null, null, new r0(pagingAdapter2, this), 3), aVar2);
                                                                                                                } else {
                                                                                                                    Intrinsics.k("keywordProductListViewModel");
                                                                                                                    throw null;
                                                                                                                }
                                                                                                            }
                                                                                                            zl.n nVar8 = this.f27820r0;
                                                                                                            if (nVar8 != null) {
                                                                                                                hr.h0 r15 = nVar8.f38769l0.r(vq.b.a());
                                                                                                                Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                                                                                                or.a.a(or.c.h(r15, null, null, new s0(pagingAdapter), 3), aVar2);
                                                                                                                zl.n nVar9 = this.f27820r0;
                                                                                                                if (nVar9 != null) {
                                                                                                                    nVar9.f38819w1.h(this.f27826x0);
                                                                                                                    zl.n nVar10 = this.f27820r0;
                                                                                                                    if (nVar10 != null) {
                                                                                                                        a10 = an.p.a(nVar10.A0, t0(), an.s.f1595a);
                                                                                                                        Resources x11 = x();
                                                                                                                        Intrinsics.checkNotNullExpressionValue(x11, "getResources(...)");
                                                                                                                        or.a.a(or.c.h(lj.k0.b(a10, x11), null, null, new t0(), 3), aVar2);
                                                                                                                        zl.n nVar11 = this.f27820r0;
                                                                                                                        if (nVar11 != null) {
                                                                                                                            a11 = an.p.a(nVar11.f38788w0, t0(), an.s.f1595a);
                                                                                                                            Resources x12 = x();
                                                                                                                            Intrinsics.checkNotNullExpressionValue(x12, "getResources(...)");
                                                                                                                            or.a.a(or.c.h(lj.k0.b(a11, x12), null, null, new c(), 3), aVar2);
                                                                                                                            dm.q qVar7 = this.f27819q0;
                                                                                                                            if (qVar7 != null) {
                                                                                                                                hr.h0 r16 = qVar7.G.r(vq.b.a());
                                                                                                                                Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                                                                                                                                or.a.a(or.c.h(r16, null, null, new d(), 3), aVar2);
                                                                                                                                dm.q qVar8 = this.f27819q0;
                                                                                                                                if (qVar8 != null) {
                                                                                                                                    hr.h0 r17 = qVar8.H.r(vq.b.a());
                                                                                                                                    Intrinsics.checkNotNullExpressionValue(r17, "observeOn(...)");
                                                                                                                                    or.a.a(or.c.h(r17, null, null, new e(), 3), aVar2);
                                                                                                                                    dm.q qVar9 = this.f27819q0;
                                                                                                                                    if (qVar9 != null) {
                                                                                                                                        hr.h0 r18 = qVar9.I.r(vq.b.a());
                                                                                                                                        Intrinsics.checkNotNullExpressionValue(r18, "observeOn(...)");
                                                                                                                                        or.a.a(or.c.h(r18, null, null, new f(), 3), aVar2);
                                                                                                                                        zl.n nVar12 = this.f27820r0;
                                                                                                                                        if (nVar12 != null) {
                                                                                                                                            a12 = an.p.a(nVar12.f38765j0, t0(), an.s.f1595a);
                                                                                                                                            Resources x13 = x();
                                                                                                                                            Intrinsics.checkNotNullExpressionValue(x13, "getResources(...)");
                                                                                                                                            or.a.a(or.c.h(lj.k0.b(a12, x13), null, null, new g(), 3), aVar2);
                                                                                                                                            zl.n nVar13 = this.f27820r0;
                                                                                                                                            if (nVar13 != null) {
                                                                                                                                                a13 = an.p.a(nVar13.f38767k0, t0(), an.s.f1595a);
                                                                                                                                                Resources x14 = x();
                                                                                                                                                Intrinsics.checkNotNullExpressionValue(x14, "getResources(...)");
                                                                                                                                                or.a.a(or.c.h(lj.k0.b(a13, x14), null, null, new h(), 3), aVar2);
                                                                                                                                                zl.n nVar14 = this.f27820r0;
                                                                                                                                                if (nVar14 != null) {
                                                                                                                                                    hr.h0 r19 = nVar14.B0.r(vq.b.a());
                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(r19, "observeOn(...)");
                                                                                                                                                    a14 = an.p.a(r19, t0(), an.s.f1595a);
                                                                                                                                                    or.a.a(or.c.h(a14, null, null, new i(), 3), aVar2);
                                                                                                                                                    gp.l lVar = new gp.l();
                                                                                                                                                    gp.e eVar = new gp.e();
                                                                                                                                                    eVar.D(lVar);
                                                                                                                                                    io ioVar14 = this.f27825w0;
                                                                                                                                                    if (ioVar14 != null) {
                                                                                                                                                        ioVar14.P.setAdapter(eVar);
                                                                                                                                                        Unit unit = Unit.f21786a;
                                                                                                                                                        dm.q qVar10 = this.f27819q0;
                                                                                                                                                        if (qVar10 != null) {
                                                                                                                                                            or.a.a(or.c.h(a2.p.h(qVar10.f12073p.r2(), "observeOn(...)"), null, null, new j(lVar, this), 3), aVar2);
                                                                                                                                                            dm.q qVar11 = this.f27819q0;
                                                                                                                                                            if (qVar11 != null) {
                                                                                                                                                                or.a.a(or.c.h(qVar11.E(), null, null, new k(), 3), aVar2);
                                                                                                                                                                if (u0().c1()) {
                                                                                                                                                                    dm.q qVar12 = this.f27819q0;
                                                                                                                                                                    if (qVar12 != null) {
                                                                                                                                                                        ir.p g4 = qVar12.A().k(sr.a.f31337c).g(vq.b.a());
                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(g4, "observeOn(...)");
                                                                                                                                                                        or.a.a(or.c.d(g4, or.c.f26909b, new n()), aVar2);
                                                                                                                                                                    } else {
                                                                                                                                                                        Intrinsics.k("viewModel");
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                dm.q qVar13 = this.f27819q0;
                                                                                                                                                                if (qVar13 != null) {
                                                                                                                                                                    hr.h0 r20 = qVar13.P.r(vq.b.a());
                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(r20, "observeOn(...)");
                                                                                                                                                                    or.a.a(or.c.h(r20, null, null, new o(), 3), aVar2);
                                                                                                                                                                    dm.q qVar14 = this.f27819q0;
                                                                                                                                                                    if (qVar14 != null) {
                                                                                                                                                                        hr.h0 r21 = qVar14.N.r(vq.b.a());
                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(r21, "observeOn(...)");
                                                                                                                                                                        a15 = an.p.a(r21, t0(), an.s.f1595a);
                                                                                                                                                                        or.a.a(or.c.h(a15, null, null, new C0375p(), 3), aVar2);
                                                                                                                                                                        dm.q qVar15 = this.f27819q0;
                                                                                                                                                                        if (qVar15 != null) {
                                                                                                                                                                            hr.h0 r22 = qVar15.O.r(vq.b.a());
                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(r22, "observeOn(...)");
                                                                                                                                                                            a16 = an.p.a(r22, t0(), an.s.f1595a);
                                                                                                                                                                            or.a.a(or.c.h(a16, null, null, new q(), 3), aVar2);
                                                                                                                                                                            dm.q qVar16 = this.f27819q0;
                                                                                                                                                                            if (qVar16 != null) {
                                                                                                                                                                                hr.h0 r23 = qVar16.J.r(vq.b.a());
                                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(r23, "observeOn(...)");
                                                                                                                                                                                a17 = an.p.a(r23, t0(), an.s.f1595a);
                                                                                                                                                                                or.a.a(or.c.h(a17, null, null, new r(), 3), aVar2);
                                                                                                                                                                                dm.q qVar17 = this.f27819q0;
                                                                                                                                                                                if (qVar17 != null) {
                                                                                                                                                                                    hr.h0 r24 = qVar17.K.r(vq.b.a());
                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(r24, "observeOn(...)");
                                                                                                                                                                                    a18 = an.p.a(r24, t0(), an.s.f1595a);
                                                                                                                                                                                    or.a.a(or.c.h(a18, null, null, new s(), 3), aVar2);
                                                                                                                                                                                    dm.q qVar18 = this.f27819q0;
                                                                                                                                                                                    if (qVar18 != null) {
                                                                                                                                                                                        hr.h0 r25 = qVar18.L.r(vq.b.a());
                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(r25, "observeOn(...)");
                                                                                                                                                                                        a19 = an.p.a(r25, t0(), an.s.f1595a);
                                                                                                                                                                                        or.a.a(or.c.h(a19, null, null, new t(), 3), aVar2);
                                                                                                                                                                                        dm.q qVar19 = this.f27819q0;
                                                                                                                                                                                        if (qVar19 != null) {
                                                                                                                                                                                            hr.h0 r26 = qVar19.M.r(vq.b.a());
                                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(r26, "observeOn(...)");
                                                                                                                                                                                            a20 = an.p.a(r26, t0(), an.s.f1595a);
                                                                                                                                                                                            or.a.a(or.c.h(a20, null, null, new u(), 3), aVar2);
                                                                                                                                                                                            gp.e eVar2 = new gp.e();
                                                                                                                                                                                            zl.n nVar15 = this.f27820r0;
                                                                                                                                                                                            if (nVar15 != null) {
                                                                                                                                                                                                boolean a110 = nVar15.f38787w.a1();
                                                                                                                                                                                                ArrayList arrayList2 = this.f27824v0;
                                                                                                                                                                                                if (a110) {
                                                                                                                                                                                                    em.b bVar = em.b.STORE;
                                                                                                                                                                                                    zl.n nVar16 = this.f27820r0;
                                                                                                                                                                                                    if (nVar16 != null) {
                                                                                                                                                                                                        s1 s1Var = this.f27816n0;
                                                                                                                                                                                                        if (s1Var != null) {
                                                                                                                                                                                                            arrayList2.add(new qo.k0(bVar, nVar16, s1Var, aVar2));
                                                                                                                                                                                                        } else {
                                                                                                                                                                                                            Intrinsics.k("region");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                    } else {
                                                                                                                                                                                                        Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                    }
                                                                                                                                                                                                }
                                                                                                                                                                                                em.b bVar2 = em.b.TAXONOMY;
                                                                                                                                                                                                zl.n nVar17 = this.f27820r0;
                                                                                                                                                                                                if (nVar17 != null) {
                                                                                                                                                                                                    s1 s1Var2 = this.f27816n0;
                                                                                                                                                                                                    if (s1Var2 != null) {
                                                                                                                                                                                                        arrayList2.add(new qo.k0(bVar2, nVar17, s1Var2, aVar2));
                                                                                                                                                                                                        em.b bVar3 = em.b.OTHER;
                                                                                                                                                                                                        zl.n nVar18 = this.f27820r0;
                                                                                                                                                                                                        if (nVar18 != null) {
                                                                                                                                                                                                            s1 s1Var3 = this.f27816n0;
                                                                                                                                                                                                            if (s1Var3 != null) {
                                                                                                                                                                                                                arrayList2.add(new qo.k0(bVar3, nVar18, s1Var3, aVar2));
                                                                                                                                                                                                                em.b bVar4 = em.b.SIZE;
                                                                                                                                                                                                                zl.n nVar19 = this.f27820r0;
                                                                                                                                                                                                                if (nVar19 != null) {
                                                                                                                                                                                                                    s1 s1Var4 = this.f27816n0;
                                                                                                                                                                                                                    if (s1Var4 != null) {
                                                                                                                                                                                                                        arrayList2.add(new qo.k0(bVar4, nVar19, s1Var4, aVar2));
                                                                                                                                                                                                                        em.b bVar5 = em.b.COLOR;
                                                                                                                                                                                                                        zl.n nVar20 = this.f27820r0;
                                                                                                                                                                                                                        if (nVar20 != null) {
                                                                                                                                                                                                                            s1 s1Var5 = this.f27816n0;
                                                                                                                                                                                                                            if (s1Var5 != null) {
                                                                                                                                                                                                                                arrayList2.add(new qo.k0(bVar5, nVar20, s1Var5, aVar2));
                                                                                                                                                                                                                                zl.n nVar21 = this.f27820r0;
                                                                                                                                                                                                                                if (nVar21 != null) {
                                                                                                                                                                                                                                    if (nVar21.f38787w.W()) {
                                                                                                                                                                                                                                        em.b bVar6 = em.b.PRICE;
                                                                                                                                                                                                                                        zl.n nVar22 = this.f27820r0;
                                                                                                                                                                                                                                        if (nVar22 != null) {
                                                                                                                                                                                                                                            s1 s1Var6 = this.f27816n0;
                                                                                                                                                                                                                                            if (s1Var6 != null) {
                                                                                                                                                                                                                                                arrayList2.add(new qo.k0(bVar6, nVar22, s1Var6, aVar2));
                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                Intrinsics.k("region");
                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                        } else {
                                                                                                                                                                                                                                            Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    eVar2.E(arrayList2);
                                                                                                                                                                                                                                    io ioVar15 = this.f27825w0;
                                                                                                                                                                                                                                    if (ioVar15 != null) {
                                                                                                                                                                                                                                        ioVar15.H.F.setAdapter(eVar2);
                                                                                                                                                                                                                                        Unit unit2 = Unit.f21786a;
                                                                                                                                                                                                                                        zl.n nVar23 = this.f27820r0;
                                                                                                                                                                                                                                        if (nVar23 != null) {
                                                                                                                                                                                                                                            hr.h0 r27 = nVar23.f38772n0.r(vq.b.a());
                                                                                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(r27, "observeOn(...)");
                                                                                                                                                                                                                                            a21 = an.p.a(r27, t0(), an.s.f1595a);
                                                                                                                                                                                                                                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                                                                                                                                                                                                                            w0 y10 = a21.y(400L, timeUnit);
                                                                                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(y10, "throttleFirst(...)");
                                                                                                                                                                                                                                            or.a.a(or.c.h(y10, null, null, new v(), 3), aVar2);
                                                                                                                                                                                                                                            zl.n nVar24 = this.f27820r0;
                                                                                                                                                                                                                                            if (nVar24 != null) {
                                                                                                                                                                                                                                                hr.h0 r28 = nVar24.f38777q0.r(vq.b.a());
                                                                                                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(r28, "observeOn(...)");
                                                                                                                                                                                                                                                or.a.a(or.c.h(r28, null, null, new w(), 3), aVar2);
                                                                                                                                                                                                                                                zl.n nVar25 = this.f27820r0;
                                                                                                                                                                                                                                                if (nVar25 != null) {
                                                                                                                                                                                                                                                    hr.h0 r29 = nVar25.f38779r0.r(vq.b.a());
                                                                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(r29, "observeOn(...)");
                                                                                                                                                                                                                                                    or.a.a(or.c.h(r29, null, null, new x(), 3), aVar2);
                                                                                                                                                                                                                                                    zl.n nVar26 = this.f27820r0;
                                                                                                                                                                                                                                                    if (nVar26 != null) {
                                                                                                                                                                                                                                                        hr.h0 r30 = nVar26.f38781s0.r(vq.b.a());
                                                                                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(r30, "observeOn(...)");
                                                                                                                                                                                                                                                        or.a.a(or.c.h(r30, null, null, new y(), 3), aVar2);
                                                                                                                                                                                                                                                        io ioVar16 = this.f27825w0;
                                                                                                                                                                                                                                                        if (ioVar16 != null) {
                                                                                                                                                                                                                                                            ioVar16.D.setOnTouchListener(new View.OnTouchListener() { // from class: po.k
                                                                                                                                                                                                                                                                @Override // android.view.View.OnTouchListener
                                                                                                                                                                                                                                                                public final boolean onTouch(View view2, MotionEvent motionEvent) {
                                                                                                                                                                                                                                                                    int i10 = p.D0;
                                                                                                                                                                                                                                                                    p this$0 = p.this;
                                                                                                                                                                                                                                                                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                                                                                                                                                                                                                                                                    zl.n nVar27 = this$0.f27820r0;
                                                                                                                                                                                                                                                                    if (nVar27 != null) {
                                                                                                                                                                                                                                                                        nVar27.Q();
                                                                                                                                                                                                                                                                        return true;
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                            });
                                                                                                                                                                                                                                                            io ioVar17 = this.f27825w0;
                                                                                                                                                                                                                                                            if (ioVar17 != null) {
                                                                                                                                                                                                                                                                final int i10 = 1;
                                                                                                                                                                                                                                                                ioVar17.O.setOnTouchListener(new View.OnTouchListener() { // from class: aj.g
                                                                                                                                                                                                                                                                    @Override // android.view.View.OnTouchListener
                                                                                                                                                                                                                                                                    public final boolean onTouch(View view2, MotionEvent motionEvent) {
                                                                                                                                                                                                                                                                        int i11 = i10;
                                                                                                                                                                                                                                                                        Object obj = this;
                                                                                                                                                                                                                                                                        switch (i11) {
                                                                                                                                                                                                                                                                            case 0:
                                                                                                                                                                                                                                                                                Function2 tmp0 = (Function2) obj;
                                                                                                                                                                                                                                                                                Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
                                                                                                                                                                                                                                                                                return ((Boolean) tmp0.invoke(view2, motionEvent)).booleanValue();
                                                                                                                                                                                                                                                                            default:
                                                                                                                                                                                                                                                                                po.p this$0 = (po.p) obj;
                                                                                                                                                                                                                                                                                int i12 = po.p.D0;
                                                                                                                                                                                                                                                                                Intrinsics.checkNotNullParameter(this$0, "this$0");
                                                                                                                                                                                                                                                                                zl.n nVar27 = this$0.f27820r0;
                                                                                                                                                                                                                                                                                if (nVar27 != null) {
                                                                                                                                                                                                                                                                                    nVar27.f38784u0.c(o1.f1589a);
                                                                                                                                                                                                                                                                                    return true;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                });
                                                                                                                                                                                                                                                                zl.n nVar27 = this.f27820r0;
                                                                                                                                                                                                                                                                if (nVar27 != null) {
                                                                                                                                                                                                                                                                    hr.h0 r31 = nVar27.f38783t0.r(vq.b.a());
                                                                                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(r31, "observeOn(...)");
                                                                                                                                                                                                                                                                    or.a.a(or.c.h(r31, null, null, new z(), 3), aVar2);
                                                                                                                                                                                                                                                                    zl.n nVar28 = this.f27820r0;
                                                                                                                                                                                                                                                                    if (nVar28 != null) {
                                                                                                                                                                                                                                                                        hr.h0 r32 = nVar28.f38784u0.r(vq.b.a());
                                                                                                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(r32, "observeOn(...)");
                                                                                                                                                                                                                                                                        or.a.a(or.c.h(r32, null, null, new a0(), 3), aVar2);
                                                                                                                                                                                                                                                                        zl.n nVar29 = this.f27820r0;
                                                                                                                                                                                                                                                                        if (nVar29 != null) {
                                                                                                                                                                                                                                                                            hr.h0 r33 = nVar29.f38773o0.r(vq.b.a());
                                                                                                                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(r33, "observeOn(...)");
                                                                                                                                                                                                                                                                            a22 = an.p.a(r33, t0(), an.s.f1595a);
                                                                                                                                                                                                                                                                            w0 y11 = a22.y(400L, timeUnit);
                                                                                                                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(y11, "throttleFirst(...)");
                                                                                                                                                                                                                                                                            or.a.a(or.c.h(y11, null, null, new b0(), 3), aVar2);
                                                                                                                                                                                                                                                                            zl.n nVar30 = this.f27820r0;
                                                                                                                                                                                                                                                                            if (nVar30 != null) {
                                                                                                                                                                                                                                                                                hr.h0 r34 = nVar30.f38792y0.r(vq.b.a());
                                                                                                                                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(r34, "observeOn(...)");
                                                                                                                                                                                                                                                                                a23 = an.p.a(r34, t0(), an.s.f1595a);
                                                                                                                                                                                                                                                                                w0 y12 = a23.y(400L, timeUnit);
                                                                                                                                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(y12, "throttleFirst(...)");
                                                                                                                                                                                                                                                                                or.a.a(or.c.h(y12, null, null, new c0(), 3), aVar2);
                                                                                                                                                                                                                                                                                zl.n nVar31 = this.f27820r0;
                                                                                                                                                                                                                                                                                if (nVar31 != null) {
                                                                                                                                                                                                                                                                                    hr.h0 r35 = nVar31.f38794z0.r(vq.b.a());
                                                                                                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(r35, "observeOn(...)");
                                                                                                                                                                                                                                                                                    a24 = an.p.a(r35, t0(), an.s.f1595a);
                                                                                                                                                                                                                                                                                    w0 y13 = a24.y(400L, timeUnit);
                                                                                                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(y13, "throttleFirst(...)");
                                                                                                                                                                                                                                                                                    or.a.a(or.c.h(y13, null, null, new d0(), 3), aVar2);
                                                                                                                                                                                                                                                                                    zl.n nVar32 = this.f27820r0;
                                                                                                                                                                                                                                                                                    if (nVar32 != null) {
                                                                                                                                                                                                                                                                                        hr.h0 r36 = nVar32.f38790x0.r(vq.b.a());
                                                                                                                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(r36, "observeOn(...)");
                                                                                                                                                                                                                                                                                        a25 = an.p.a(r36, t0(), an.s.f1595a);
                                                                                                                                                                                                                                                                                        or.a.a(or.c.h(a25, null, null, new f0(), 3), aVar2);
                                                                                                                                                                                                                                                                                        zl.n nVar33 = this.f27820r0;
                                                                                                                                                                                                                                                                                        if (nVar33 != null) {
                                                                                                                                                                                                                                                                                            hr.h0 r37 = nVar33.f38786v0.r(vq.b.a());
                                                                                                                                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(r37, "observeOn(...)");
                                                                                                                                                                                                                                                                                            or.a.a(or.c.h(r37, null, null, new g0(), 3), aVar2);
                                                                                                                                                                                                                                                                                            dm.q qVar20 = this.f27819q0;
                                                                                                                                                                                                                                                                                            if (qVar20 != null) {
                                                                                                                                                                                                                                                                                                Resources x15 = x();
                                                                                                                                                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(x15, "getResources(...)");
                                                                                                                                                                                                                                                                                                or.a.a(or.c.h(lj.k0.b(qVar20.f12079w, x15), null, null, new h0(), 3), aVar2);
                                                                                                                                                                                                                                                                                                dm.q qVar21 = this.f27819q0;
                                                                                                                                                                                                                                                                                                if (qVar21 != null) {
                                                                                                                                                                                                                                                                                                    Resources x16 = x();
                                                                                                                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(x16, "getResources(...)");
                                                                                                                                                                                                                                                                                                    or.a.a(or.c.h(lj.k0.b(qVar21.f12082z, x16), null, null, new i0(), 3), aVar2);
                                                                                                                                                                                                                                                                                                    dm.q qVar22 = this.f27819q0;
                                                                                                                                                                                                                                                                                                    if (qVar22 != null) {
                                                                                                                                                                                                                                                                                                        Resources x17 = x();
                                                                                                                                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(x17, "getResources(...)");
                                                                                                                                                                                                                                                                                                        or.a.a(or.c.h(lj.k0.b(qVar22.f12081y, x17), null, null, new j0(), 3), aVar2);
                                                                                                                                                                                                                                                                                                        dm.q qVar23 = this.f27819q0;
                                                                                                                                                                                                                                                                                                        if (qVar23 != null) {
                                                                                                                                                                                                                                                                                                            Resources x18 = x();
                                                                                                                                                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(x18, "getResources(...)");
                                                                                                                                                                                                                                                                                                            or.a.a(or.c.h(lj.k0.b(qVar23.f12080x, x18), null, null, new k0(), 3), aVar2);
                                                                                                                                                                                                                                                                                                            zl.n nVar34 = this.f27820r0;
                                                                                                                                                                                                                                                                                                            if (nVar34 != null) {
                                                                                                                                                                                                                                                                                                                hr.h0 r38 = nVar34.M0.r(vq.b.a());
                                                                                                                                                                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(r38, "observeOn(...)");
                                                                                                                                                                                                                                                                                                                or.a.a(or.c.h(r38, null, null, new l0(), 3), aVar2);
                                                                                                                                                                                                                                                                                                                w0 y14 = this.C0.r(vq.b.a()).y(400L, timeUnit);
                                                                                                                                                                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(y14, "throttleFirst(...)");
                                                                                                                                                                                                                                                                                                                or.a.a(or.c.h(y14, null, null, new m0(), 3), aVar2);
                                                                                                                                                                                                                                                                                                                zl.n nVar35 = this.f27820r0;
                                                                                                                                                                                                                                                                                                                if (nVar35 != null) {
                                                                                                                                                                                                                                                                                                                    cr.k u10 = nVar35.s().u(new n0());
                                                                                                                                                                                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(u10, "subscribe(...)");
                                                                                                                                                                                                                                                                                                                    or.a.a(u10, aVar2);
                                                                                                                                                                                                                                                                                                                    dm.q qVar24 = this.f27819q0;
                                                                                                                                                                                                                                                                                                                    if (qVar24 != null) {
                                                                                                                                                                                                                                                                                                                        qVar24.x();
                                                                                                                                                                                                                                                                                                                        io ioVar18 = this.f27825w0;
                                                                                                                                                                                                                                                                                                                        if (ioVar18 != null) {
                                                                                                                                                                                                                                                                                                                            ioVar18.f15082e.post(new po.l(this, 0));
                                                                                                                                                                                                                                                                                                                            um.z zVar = this.f27822t0;
                                                                                                                                                                                                                                                                                                                            if (zVar != null) {
                                                                                                                                                                                                                                                                                                                                zVar.f32753p.A2(false);
                                                                                                                                                                                                                                                                                                                                x0();
                                                                                                                                                                                                                                                                                                                                return;
                                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                                Intrinsics.k("storeSelectionViewModel");
                                                                                                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                                                                        Intrinsics.k("binding");
                                                                                                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                                                    Intrinsics.k("viewModel");
                                                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                                                Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                            Intrinsics.k("keywordProductListViewModel");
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
                                                                                                                                                                                                                                                                                        Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                                    Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                                Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                            Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                                        Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                                    Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                                Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                            Intrinsics.k("binding");
                                                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                                        Intrinsics.k("binding");
                                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                                    Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                                Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                            Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                                        }
                                                                                                                                                                                                                                        Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                                    }
                                                                                                                                                                                                                                    Intrinsics.k("binding");
                                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                                }
                                                                                                                                                                                                                                Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                                            }
                                                                                                                                                                                                                            Intrinsics.k("region");
                                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                                        }
                                                                                                                                                                                                                        Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                                    }
                                                                                                                                                                                                                    Intrinsics.k("region");
                                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                                }
                                                                                                                                                                                                                Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                                throw null;
                                                                                                                                                                                                            }
                                                                                                                                                                                                            Intrinsics.k("region");
                                                                                                                                                                                                            throw null;
                                                                                                                                                                                                        }
                                                                                                                                                                                                        Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                        throw null;
                                                                                                                                                                                                    }
                                                                                                                                                                                                    Intrinsics.k("region");
                                                                                                                                                                                                    throw null;
                                                                                                                                                                                                }
                                                                                                                                                                                                Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                                                                throw null;
                                                                                                                                                                                            }
                                                                                                                                                                                            Intrinsics.k("keywordProductListViewModel");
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
                                                                                                                                                    Intrinsics.k("binding");
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                Intrinsics.k("keywordProductListViewModel");
                                                                                                                                                throw null;
                                                                                                                                            }
                                                                                                                                            Intrinsics.k("keywordProductListViewModel");
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        Intrinsics.k("keywordProductListViewModel");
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
                                                                                                                        Intrinsics.k("keywordProductListViewModel");
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    Intrinsics.k("keywordProductListViewModel");
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                Intrinsics.k("keywordProductListViewModel");
                                                                                                                throw null;
                                                                                                            }
                                                                                                            Intrinsics.k("keywordProductListViewModel");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        Intrinsics.k("keywordProductListViewModel");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    Intrinsics.k("viewModel");
                                                                                                    throw null;
                                                                                                }
                                                                                                Intrinsics.k("viewModel");
                                                                                                throw null;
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
                                                                                Intrinsics.k("binding");
                                                                                throw null;
                                                                            }
                                                                            Intrinsics.k("viewModel");
                                                                            throw null;
                                                                        }
                                                                        Intrinsics.k("keywordProductListViewModel");
                                                                        throw null;
                                                                    }
                                                                    Intrinsics.k("binding");
                                                                    throw null;
                                                                }
                                                                Intrinsics.k("binding");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("keywordProductListViewModel");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("keywordProductListViewModel");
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
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                                Intrinsics.k("binding");
                                throw null;
                            }
                            Intrinsics.k("bottomNavigationViewModel");
                            throw null;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("keywordProductListViewModel");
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

    @Override // jj.je0
    public final boolean b() {
        return true;
    }

    @Override // jj.je0
    public final boolean e() {
        return true;
    }

    @Override // jj.je0
    public final String m() {
        return null;
    }

    @Override // jj.je0
    public final String n() {
        return null;
    }

    @NotNull
    public final an.r t0() {
        an.r rVar = this.f27814l0;
        if (rVar != null) {
            return rVar;
        }
        Intrinsics.k("doubleClickPreventer");
        throw null;
    }

    @NotNull
    public final an.a0 u0() {
        an.a0 a0Var = this.f27817o0;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.k("featureFlagsConfiguration");
        throw null;
    }

    @NotNull
    public final hj.j v0() {
        hj.j jVar = this.f27812j0;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.k("firebaseAnalyticsManager");
        throw null;
    }

    @NotNull
    public final fn.a w0() {
        fn.a aVar = this.g0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("navigator");
        throw null;
    }

    public final void x0() {
        io ioVar = this.f27825w0;
        if (ioVar != null) {
            ioVar.K.post(new po.m(this, 0));
        } else {
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: SearchContentsFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m implements TabLayout.d {

        /* compiled from: SearchContentsFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f27855a;

            static {
                int[] iArr = new int[po.t.values().length];
                try {
                    iArr[po.t.CATEGORY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[po.t.FEATURES.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f27855a = iArr;
            }
        }

        public m() {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void b(TabLayout.g gVar) {
            int i10;
            p pVar = p.this;
            List<im.i> list = pVar.B0;
            if (gVar != null) {
                i10 = gVar.f9524e;
            } else {
                i10 = 0;
            }
            int i11 = a.f27855a[list.get(i10).f17086b.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    hj.j.t(pVar.v0(), "typeahead", "click_tab", "features", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                    return;
                }
                return;
            }
            hj.j.t(pVar.v0(), "typeahead", "click_tab", "categories", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void a(TabLayout.g gVar) {
        }

        @Override // com.google.android.material.tabs.TabLayout.c
        public final void c(TabLayout.g gVar) {
        }
    }
}
