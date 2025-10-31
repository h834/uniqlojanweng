package sn;

import an.e1;
import an.f2;
import an.i1;
import an.o1;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.view.WindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.b;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import ar.a;
import com.fastretailing.data.preferences.entity.IqChatSetting;
import com.fastretailing.design.paging.PagingAdapter;
import com.google.android.flexbox.FlexboxLayout;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.android.material.tabs.TabLayout;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.ja.catalogue.view.mobile.store.StoreActivity;
import com.uniqlo.sg.catalogue.R;
import dn.g;
import gk.o;
import ho.g;
import ij.cm;
import ij.gu;
import ij.nj;
import ij.pu;
import ij.wx;
import io.b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import org.jetbrains.annotations.NotNull;
import qn.a;
import rj.d;
import rk.l0;
import rk.m0;
import rk.n0;
import rk.p0;
import rk.t0;
import rk.u0;
import rk.w0;
import rk.x0;
import sk.b1;
import sk.i2;
import sk.j2;
import sk.r0;
import sk.s0;
import sk.z0;
import v0.x0;
import wl.h2;
import zl.x2;

/* compiled from: HomeFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class j extends wn.a {
    public static final /* synthetic */ int J0 = 0;
    public zk.d A0;
    public cm B0;
    public androidx.appcompat.app.b D0;
    public io.b F0;
    public int G0;
    public boolean H0;

    /* renamed from: s0, reason: collision with root package name */
    public k7.b f31189s0;

    /* renamed from: t0, reason: collision with root package name */
    public i1 f31190t0;

    /* renamed from: u0, reason: collision with root package name */
    public an.r f31191u0;

    /* renamed from: v0, reason: collision with root package name */
    public an.a0 f31192v0;

    /* renamed from: w0, reason: collision with root package name */
    public u0 f31193w0;

    /* renamed from: x0, reason: collision with root package name */
    public rk.d f31194x0;

    /* renamed from: y0, reason: collision with root package name */
    public x0 f31195y0;

    /* renamed from: z0, reason: collision with root package name */
    public h2 f31196z0;

    @NotNull
    public final xq.a C0 = new xq.a();

    @NotNull
    public final sn.b E0 = new sn.b();

    @NotNull
    public final ArrayList I0 = new ArrayList();

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            u0 u0Var = j.this.f31193w0;
            if (u0Var != null) {
                u0Var.E();
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a0 extends ms.j implements Function1<o1, Unit> {
        public a0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            androidx.appcompat.app.b bVar = j.this.D0;
            if (bVar != null) {
                bVar.dismiss();
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            u0 u0Var = j.this.f31193w0;
            if (u0Var != null) {
                u0Var.D();
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b0 extends ms.j implements Function1<o1, Unit> {
        public b0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            j fragment = j.this;
            hj.a.b(fragment.s0(), "GenderTab", "Click", "UniqloTop", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
            hj.j u02 = fragment.u0();
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            hj.j.j(u02, "/app/home", j.class.getName(), null, null, null, null, "l1", null, 188);
            fn.a w02 = fragment.w0();
            f2 f2Var = w02.f14017b;
            String d5 = f2Var.f1489a.d();
            w7.b bVar = f2Var.f1490b;
            fn.a.S(w02, d5 + "/" + bVar.B0() + "/" + bVar.getLocale() + "?nointercept", null, null, null, null, 126);
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            zl.u uVar = (zl.u) ((HashMap) obj).get(zk.e.L1);
            Unit unit = null;
            j jVar = j.this;
            if (uVar != null) {
                if (uVar.f38946s) {
                    final cm cmVar = jVar.B0;
                    if (cmVar != null) {
                        zk.d dVar = jVar.A0;
                        if (dVar != null) {
                            cmVar.o0(dVar);
                            cmVar.n0(uVar);
                            cmVar.K.D.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: sn.h
                                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                                public final void onGlobalLayout() {
                                    int i10 = j.J0;
                                    cm this_apply = cm.this;
                                    Intrinsics.checkNotNullParameter(this_apply, "$this_apply");
                                    if (this_apply.K.D.getVisibility() == 0) {
                                        this_apply.K.G.setSelected(true);
                                    }
                                }
                            });
                        } else {
                            Intrinsics.k("liveStationBannerViewModel");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("binding");
                        throw null;
                    }
                } else {
                    int i10 = j.J0;
                    jVar.G0(false);
                }
                unit = Unit.f21786a;
            }
            if (unit == null) {
                int i11 = j.J0;
                jVar.G0(false);
            }
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c0 extends ms.j implements Function1<s0, Unit> {
        public c0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(s0 s0Var) {
            s0 s0Var2 = s0Var;
            j jVar = j.this;
            rk.d dVar = jVar.f31194x0;
            if (dVar != null) {
                dVar.s();
                if (o0.f(s0Var2.f31077c) && jVar.s() != null) {
                    fn.a w02 = jVar.w0();
                    androidx.fragment.app.v f02 = jVar.f0();
                    Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
                    an.a0 a0Var = jVar.f31192v0;
                    if (a0Var != null) {
                        an.m mVar = new an.m(new sn.n(w02, f02, a0Var, jVar.A0(), null));
                        Uri parse = Uri.parse(s0Var2.f31077c);
                        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                        mVar.a(parse);
                    } else {
                        Intrinsics.k("featureFlagsConfiguration");
                        throw null;
                    }
                }
                return Unit.f21786a;
            }
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<al.b, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(al.b bVar) {
            zk.d dVar = j.this.A0;
            if (dVar != null) {
                dVar.f38514s.s(dVar.f38515t);
                return Unit.f21786a;
            }
            Intrinsics.k("liveStationBannerViewModel");
            throw null;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d0 extends ms.j implements Function1<Pair<? extends String, ? extends String>, Unit> {
        public d0() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends String, ? extends String> pair) {
            Pair<? extends String, ? extends String> pair2 = pair;
            int i10 = qn.a.D0;
            a.C0390a.a((String) pair2.f21784a, (String) pair2.f21785b).z0(j.this.t(), "");
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e<T, R> implements yq.j {

        /* renamed from: a, reason: collision with root package name */
        public static final e<T, R> f31205a = new e<>();

        @Override // yq.j
        public final Object apply(Object obj) {
            Pair it = (Pair) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            return (List) it.f21784a;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e0 extends ms.j implements Function1<Integer, Unit> {
        public e0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Integer num) {
            String str;
            String str2;
            String str3;
            String str4;
            Integer num2 = num;
            j jVar = j.this;
            u0 u0Var = jVar.f31193w0;
            if (u0Var != null) {
                Intrinsics.c(num2);
                int intValue = num2.intValue();
                boolean z10 = false;
                hr.p k10 = u0Var.f29849y.b().k(0);
                Intrinsics.checkNotNullExpressionValue(k10, "first(...)");
                or.a.a(or.c.d(k10, or.c.f26909b, new l0(u0Var, intValue)), u0Var.f29715i);
                rk.d dVar = jVar.f31194x0;
                if (dVar != null) {
                    dVar.D = num2.intValue();
                    rk.d dVar2 = jVar.f31194x0;
                    if (dVar2 != null) {
                        if (dVar2.f29753z != num2.intValue()) {
                            rk.d dVar3 = jVar.f31194x0;
                            if (dVar3 != null) {
                                dVar3.f29753z = num2.intValue();
                                u0 u0Var2 = jVar.f31193w0;
                                if (u0Var2 != null) {
                                    sk.t tVar = (sk.t) zr.z.w(num2.intValue(), u0Var2.g0);
                                    if (tVar != null) {
                                        u0 u0Var3 = jVar.f31193w0;
                                        if (u0Var3 != null) {
                                            if (kotlin.text.n.j(tVar.f31080a, u0Var3.f29836h0, true)) {
                                                hj.j u02 = jVar.u0();
                                                String str5 = tVar.f31083d;
                                                if (str5 == null) {
                                                    str3 = "";
                                                } else {
                                                    str3 = str5;
                                                }
                                                String str6 = tVar.f31084e;
                                                if (str6 == null) {
                                                    str4 = "";
                                                } else {
                                                    str4 = str6;
                                                }
                                                hj.j.t(u02, str3, "click_tab", str4, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                                            }
                                        } else {
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
                                    }
                                    hj.a s02 = jVar.s0();
                                    u0 u0Var4 = jVar.f31193w0;
                                    if (u0Var4 != null) {
                                        String str7 = u0Var4.f29836h0;
                                        if (str7 != null) {
                                            String upperCase = str7.toUpperCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                            str = upperCase;
                                        } else {
                                            str = null;
                                        }
                                        hj.a.b(s02, "GenderTab", "Click", str, 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                                        hj.j u03 = jVar.u0();
                                        u0 u0Var5 = jVar.f31193w0;
                                        if (u0Var5 != null) {
                                            String str8 = u0Var5.f29836h0;
                                            if (str8 != null) {
                                                Locale locale = Locale.ROOT;
                                                str2 = a2.p.k(locale, "ROOT", str8, locale, "toLowerCase(...)");
                                            } else {
                                                str2 = null;
                                            }
                                            u03.e(jVar, str2);
                                        } else {
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
                                    } else {
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("bottomNavigationViewModel");
                                throw null;
                            }
                        }
                        if (num2.intValue() == 0 || num2.intValue() == 5) {
                            z10 = true;
                        }
                        if (z10) {
                            u0 u0Var6 = jVar.f31193w0;
                            if (u0Var6 != null) {
                                u0Var6.f29723q.s(Boolean.FALSE);
                                u0Var6.x();
                            } else {
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                        } else {
                            u0 u0Var7 = jVar.f31193w0;
                            if (u0Var7 != null) {
                                u0Var7.L();
                            } else {
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                        }
                        return Unit.f21786a;
                    }
                    Intrinsics.k("bottomNavigationViewModel");
                    throw null;
                }
                Intrinsics.k("bottomNavigationViewModel");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f<T> implements yq.k {
        public f() {
        }

        @Override // yq.k
        public final boolean test(Object obj) {
            boolean z10;
            List genders = (List) obj;
            Intrinsics.checkNotNullParameter(genders, "genders");
            List list = genders;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (!kotlin.text.n.k((String) it.next())) {
                        z10 = true;
                        break;
                    }
                }
            }
            z10 = false;
            if (z10) {
                u0 u0Var = j.this.f31193w0;
                if (u0Var != null) {
                    if (u0Var.f29836h0 != null) {
                        return true;
                    }
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
            return false;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f0 extends ms.j implements Function1<TabLayout.g, Unit> {
        public f0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(TabLayout.g gVar) {
            TabLayout.g it = gVar;
            Intrinsics.checkNotNullParameter(it, "it");
            j jVar = j.this;
            u0 u0Var = jVar.f31193w0;
            if (u0Var != null) {
                hr.s0 x10 = u0Var.f29849y.b().x(sr.a.f31337c);
                cr.d dVar = new cr.d();
                x10.d(dVar);
                if (dVar.getCount() != 0) {
                    try {
                        dVar.await();
                    } catch (InterruptedException e10) {
                        dVar.dispose();
                        throw nr.e.c(e10);
                    }
                }
                Throwable th2 = dVar.f11251b;
                if (th2 == null) {
                    Object obj = dVar.f11250a;
                    if (obj != null) {
                        Intrinsics.checkNotNullExpressionValue(obj, "blockingFirst(...)");
                        if (((Number) obj).intValue() != it.f9524e) {
                            rk.d dVar2 = jVar.f31194x0;
                            if (dVar2 != null) {
                                dVar2.s();
                            } else {
                                Intrinsics.k("bottomNavigationViewModel");
                                throw null;
                            }
                        }
                        u0 u0Var2 = jVar.f31193w0;
                        if (u0Var2 != null) {
                            Object obj2 = it.f9520a;
                            Intrinsics.d(obj2, "null cannot be cast to non-null type kotlin.Int");
                            int intValue = ((Integer) obj2).intValue();
                            String valueOf = String.valueOf(it.f9522c);
                            u0Var2.f29847s0.s(valueOf);
                            u0Var2.f29836h0 = valueOf;
                            u0Var2.O.c(Integer.valueOf(intValue));
                            u0Var2.N.c(o1.f1589a);
                            j.z0(jVar, it.f9524e + 1);
                            return Unit.f21786a;
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    throw new NoSuchElementException();
                }
                throw nr.e.c(th2);
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<List<? extends String>, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends String> list) {
            String str;
            List<? extends String> it = list;
            Intrinsics.checkNotNullParameter(it, "it");
            j jVar = j.this;
            Context u = jVar.u();
            if (u != null) {
                hj.a s02 = jVar.s0();
                String string = u.getString(R.string.HomeFragment);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                u0 u0Var = jVar.f31193w0;
                if (u0Var != null) {
                    String str2 = u0Var.f29836h0;
                    if (str2 != null) {
                        Locale ROOT = Locale.ROOT;
                        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                        str = str2.toUpperCase(ROOT);
                        Intrinsics.checkNotNullExpressionValue(str, "toUpperCase(...)");
                    } else {
                        str = null;
                    }
                    s02.d(string, str);
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
            rk.d dVar = jVar.f31194x0;
            if (dVar != null) {
                ir.t k10 = dVar.f29740d.c3().g(dVar.f29741e).k(dVar.f29742f);
                Intrinsics.checkNotNullExpressionValue(k10, "subscribeOn(...)");
                or.a.a(or.c.d(k10, or.c.f26909b, new rk.b(dVar)), dVar.G);
                return Unit.f21786a;
            }
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g0 extends ms.j implements Function1<Pair<? extends List<? extends String>, ? extends Integer>, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ms.y<List<String>> f31211b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g0(ms.y<List<String>> yVar) {
            super(1);
            this.f31211b = yVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v2, types: [java.util.List, T, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends List<? extends String>, ? extends Integer> pair) {
            boolean z10;
            boolean z11;
            boolean z12;
            int label;
            Pair<? extends List<? extends String>, ? extends Integer> pair2 = pair;
            Intrinsics.checkNotNullParameter(pair2, "<name for destructuring parameter 0>");
            ?? genders = (List) pair2.f21784a;
            int intValue = ((Number) pair2.f21785b).intValue();
            if (!genders.isEmpty()) {
                Iterable iterable = (Iterable) genders;
                if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                    Iterator it = iterable.iterator();
                    while (it.hasNext()) {
                        if (((String) it.next()).length() == 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            z11 = true;
                            break;
                        }
                    }
                }
                z11 = false;
                if (!z11) {
                    j jVar = j.this;
                    u0 u0Var = jVar.f31193w0;
                    if (u0Var != null) {
                        if (u0Var.f29838j0.f15069b) {
                            cm cmVar = jVar.B0;
                            if (cmVar != null) {
                                cmVar.C.C.setVisibility(0);
                                androidx.fragment.app.v activity = jVar.s();
                                if (activity != null) {
                                    u0 homeViewModel = jVar.f31193w0;
                                    if (homeViewModel != null) {
                                        jVar.E0.getClass();
                                        Intrinsics.checkNotNullParameter(activity, "activity");
                                        Intrinsics.checkNotNullParameter(genders, "genders");
                                        Intrinsics.checkNotNullParameter(homeViewModel, "homeViewModel");
                                        b.a aVar = new b.a(activity);
                                        LayoutInflater layoutInflater = activity.getLayoutInflater();
                                        int i10 = nj.F;
                                        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
                                        nj njVar = (nj) h1.v.Y(layoutInflater, R.layout.dialog_gender_switch, null, false, null);
                                        Intrinsics.checkNotNullExpressionValue(njVar, "inflate(...)");
                                        njVar.n0(homeViewModel);
                                        aVar.setView(njVar.f15082e);
                                        LinearLayout linearLayout = njVar.D;
                                        if (linearLayout.getChildCount() > 0) {
                                            linearLayout.removeAllViews();
                                        }
                                        int i11 = 0;
                                        for (Object obj : iterable) {
                                            int i12 = i11 + 1;
                                            if (i11 >= 0) {
                                                String str = (String) obj;
                                                LayoutInflater from = LayoutInflater.from(linearLayout.getContext());
                                                int i13 = wx.F;
                                                DataBinderMapperImpl dataBinderMapperImpl2 = h1.g.f15062a;
                                                wx wxVar = (wx) h1.v.Y(from, R.layout.view_spinner_dropdown_text, linearLayout, true, null);
                                                wxVar.p0(homeViewModel);
                                                rk.k.Companion.getClass();
                                                if (str != null) {
                                                    switch (str.hashCode()) {
                                                        case 107990:
                                                            if (str.equals("men")) {
                                                                label = rk.k.MEN.getLabel();
                                                                break;
                                                            }
                                                            break;
                                                        case 3015894:
                                                            if (str.equals("baby")) {
                                                                label = rk.k.BABY.getLabel();
                                                                break;
                                                            }
                                                            break;
                                                        case 3291757:
                                                            if (str.equals("kids")) {
                                                                label = rk.k.KIDS.getLabel();
                                                                break;
                                                            }
                                                            break;
                                                        case 113313790:
                                                            if (str.equals("women")) {
                                                                label = rk.k.WOMEN.getLabel();
                                                                break;
                                                            }
                                                            break;
                                                    }
                                                }
                                                label = rk.k.WOMEN.getLabel();
                                                wxVar.n0(activity.getString(label));
                                                wxVar.o0(Integer.valueOf(i11));
                                                i11 = i12;
                                            } else {
                                                zr.p.h();
                                                throw null;
                                            }
                                        }
                                        androidx.appcompat.app.b create = aVar.create();
                                        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
                                        create.setCancelable(true);
                                        Window window = create.getWindow();
                                        if (window != null) {
                                            WindowManager.LayoutParams attributes = window.getAttributes();
                                            attributes.x = activity.getResources().getDimensionPixelSize(R.dimen.m_spacing);
                                            attributes.y = activity.getResources().getDimensionPixelSize(R.dimen.home_gender_switch_dialog_top_margin);
                                            window.clearFlags(2);
                                            window.setBackgroundDrawable(new ColorDrawable(0));
                                            attributes.gravity = 8388659;
                                            window.setAttributes(attributes);
                                        }
                                        jVar.D0 = create;
                                    } else {
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                }
                            } else {
                                Intrinsics.k("binding");
                                throw null;
                            }
                        } else {
                            ms.y<List<String>> yVar = this.f31211b;
                            if (!Intrinsics.a(genders, yVar.f23716a)) {
                                cm cmVar2 = jVar.B0;
                                if (cmVar2 != null) {
                                    TabLayout tabLayout = cmVar2.F;
                                    tabLayout.j();
                                    ArrayList arrayList = new ArrayList(zr.q.i(iterable));
                                    int i14 = 0;
                                    for (Object obj2 : iterable) {
                                        int i15 = i14 + 1;
                                        if (i14 >= 0) {
                                            String str2 = (String) obj2;
                                            TabLayout.g h = tabLayout.h();
                                            h.f9523d = str2;
                                            TabLayout.i iVar = h.f9527i;
                                            if (iVar != null) {
                                                iVar.e();
                                            }
                                            String upperCase = str2.toUpperCase(Locale.ROOT);
                                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                                            h.b(upperCase);
                                            h.f9520a = Integer.valueOf(i14);
                                            if (intValue == i14) {
                                                z12 = true;
                                            } else {
                                                z12 = false;
                                            }
                                            tabLayout.a(h, z12);
                                            arrayList.add(Unit.f21786a);
                                            i14 = i15;
                                        } else {
                                            zr.p.h();
                                            throw null;
                                        }
                                    }
                                    jVar.G0 = intValue;
                                    jVar.H0 = true;
                                } else {
                                    Intrinsics.k("binding");
                                    throw null;
                                }
                            }
                            yVar.f23716a = genders;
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

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h<T> implements yq.e {
        public h() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // yq.e
        public final void accept(Object obj) {
            boolean z10;
            boolean z11;
            Pair pair = (Pair) obj;
            Intrinsics.checkNotNullParameter(pair, "<name for destructuring parameter 0>");
            List list = (List) pair.f21784a;
            boolean booleanValue = ((Boolean) pair.f21785b).booleanValue();
            if ((!list.isEmpty()) && booleanValue) {
                List list2 = list;
                final int i10 = 0;
                if (!(list2 instanceof Collection) || !list2.isEmpty()) {
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        if (((String) it.next()).length() == 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (z10) {
                            z11 = true;
                            break;
                        }
                    }
                }
                z11 = false;
                if (!z11) {
                    final j jVar = j.this;
                    cm cmVar = jVar.B0;
                    if (cmVar != null) {
                        cmVar.H.C.setVisibility(0);
                        cm cmVar2 = jVar.B0;
                        if (cmVar2 != null) {
                            if (cmVar2.H.D.getChildCount() > 0) {
                                cm cmVar3 = jVar.B0;
                                if (cmVar3 != null) {
                                    cmVar3.H.D.removeAllViews();
                                } else {
                                    Intrinsics.k("binding");
                                    throw null;
                                }
                            }
                            ArrayList arrayList = new ArrayList(zr.q.i(list2));
                            for (T t7 : list2) {
                                int i11 = i10 + 1;
                                if (i10 >= 0) {
                                    String str = (String) t7;
                                    cm cmVar4 = jVar.B0;
                                    if (cmVar4 != null) {
                                        LayoutInflater from = LayoutInflater.from(cmVar4.H.C.getContext());
                                        cm cmVar5 = jVar.B0;
                                        if (cmVar5 != null) {
                                            FlexboxLayout flexboxLayout = cmVar5.H.D;
                                            int i12 = pu.E;
                                            DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
                                            pu puVar = (pu) h1.v.Y(from, R.layout.view_home_gender_spinner_tutorial_text, flexboxLayout, true, null);
                                            puVar.n0(Integer.valueOf(i10));
                                            puVar.o0(str);
                                            puVar.C.setOnClickListener(new View.OnClickListener() { // from class: sn.i
                                                @Override // android.view.View.OnClickListener
                                                public final void onClick(View view) {
                                                    String str2;
                                                    int i13 = j.J0;
                                                    j this$0 = j.this;
                                                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                                                    cm cmVar6 = this$0.B0;
                                                    String str3 = null;
                                                    if (cmVar6 != null) {
                                                        cmVar6.H.C.setVisibility(8);
                                                        u0 u0Var = this$0.f31193w0;
                                                        if (u0Var != null) {
                                                            xq.b m4 = u0Var.f29849y.j0().f(new c8.s(u0Var, i10, 3)).k(vq.b.a()).m();
                                                            Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
                                                            or.a.a(m4, u0Var.f29715i);
                                                            hj.j u02 = this$0.u0();
                                                            u0 u0Var2 = this$0.f31193w0;
                                                            if (u0Var2 != null) {
                                                                String str4 = u0Var2.f29836h0;
                                                                if (str4 != null) {
                                                                    str2 = str4.toLowerCase(Locale.ROOT);
                                                                    Intrinsics.checkNotNullExpressionValue(str2, "toLowerCase(...)");
                                                                } else {
                                                                    str2 = null;
                                                                }
                                                                u02.e(this$0, str2);
                                                                hj.a s02 = this$0.s0();
                                                                u0 u0Var3 = this$0.f31193w0;
                                                                if (u0Var3 != null) {
                                                                    String str5 = u0Var3.f29836h0;
                                                                    if (str5 != null) {
                                                                        str3 = str5.toUpperCase(Locale.ROOT);
                                                                        Intrinsics.checkNotNullExpressionValue(str3, "toUpperCase(...)");
                                                                    }
                                                                    hj.a.b(s02, "GenderTab", "Click", str3, 0L, null, null, null, null, null, null, null, null, null, null, 131064);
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
                                                    Intrinsics.k("binding");
                                                    throw null;
                                                }
                                            });
                                            arrayList.add(puVar);
                                            i10 = i11;
                                        } else {
                                            Intrinsics.k("binding");
                                            throw null;
                                        }
                                    } else {
                                        Intrinsics.k("binding");
                                        throw null;
                                    }
                                } else {
                                    zr.p.h();
                                    throw null;
                                }
                            }
                            return;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
            }
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h0 extends ms.j implements Function1<String, Unit> {
        public h0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String it = str;
            Intrinsics.checkNotNullParameter(it, "it");
            int i10 = j.J0;
            j.this.B0(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function1<o1, Unit> {
        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            int i10 = j.J0;
            j jVar = j.this;
            hj.a s02 = jVar.s0();
            u0 u0Var = jVar.f31193w0;
            if (u0Var != null) {
                hj.a.b(s02, "Home", "Click_SearchBox", "SearchBox", 0L, null, null, null, null, null, u0Var.f29836h0, null, null, null, null, 129016);
                hj.j.t(jVar.u0(), "header_menu", "click_menu", "search", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                fn.a w02 = jVar.w0();
                cm cmVar = jVar.B0;
                if (cmVar != null) {
                    gu guVar = cmVar.C;
                    w02.H(false, null, guVar.G, guVar.E);
                    return Unit.f21786a;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i0<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ms.y<ArrayList<s0>> f31215a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<s0> f31216b;

        /* JADX WARN: Multi-variable type inference failed */
        public i0(ms.y<ArrayList<s0>> yVar, PagingAdapter<? super s0> pagingAdapter) {
            this.f31215a = yVar;
            this.f31216b = pagingAdapter;
        }

        /* JADX WARN: Type inference failed for: r0v0, types: [T, java.util.ArrayList] */
        @Override // yq.e
        public final void accept(Object obj) {
            ?? r02 = (T) new ArrayList();
            ms.y<ArrayList<s0>> yVar = this.f31215a;
            yVar.f23716a = r02;
            r02.addAll((List) obj);
            this.f31216b.S(yVar.f23716a, true);
        }
    }

    /* compiled from: HomeFragment.kt */
    /* renamed from: sn.j$j, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0434j extends ms.j implements Function1<o1, Unit> {
        public C0434j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            j.this.w0().k();
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j0<T> implements yq.e {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ ms.y<ArrayList<s0>> f31218a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<s0> f31219b;

        /* JADX WARN: Multi-variable type inference failed */
        public j0(ms.y<ArrayList<s0>> yVar, PagingAdapter<? super s0> pagingAdapter) {
            this.f31218a = yVar;
            this.f31219b = pagingAdapter;
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Integer num = (Integer) obj;
            Intrinsics.c(num);
            int intValue = num.intValue();
            ms.y<ArrayList<s0>> yVar = this.f31218a;
            if (intValue < yVar.f23716a.size() && num.intValue() >= 0) {
                yVar.f23716a.remove(num.intValue());
                ArrayList<s0> arrayList = yVar.f23716a;
                PagingAdapter<s0> pagingAdapter = this.f31219b;
                pagingAdapter.S(arrayList, true);
                pagingAdapter.f5550a.f(num.intValue(), 1);
            }
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<Integer, Unit> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Integer num) {
            Integer num2 = num;
            cm cmVar = j.this.B0;
            if (cmVar != null) {
                Intrinsics.c(num2);
                TabLayout.g g4 = cmVar.F.g(num2.intValue());
                if (g4 != null) {
                    g4.a();
                }
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k0 extends ms.j implements Function1<e1, Unit> {
        public k0() {
            super(1);
        }

        /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(e1 e1Var) {
            androidx.datastore.preferences.protobuf.m mVar;
            sk.x xVar;
            e1 e1Var2 = e1Var;
            if (e1Var2 == e1.HOME || e1Var2 == e1.Default) {
                j jVar = j.this;
                u0 u0Var = jVar.f31193w0;
                if (u0Var != null) {
                    sk.w F = u0Var.f29835f0.F();
                    if (F != null) {
                        rk.d dVar = jVar.f31194x0;
                        if (dVar != null) {
                            List<sk.x> list = F.a(dVar.D).f31102a;
                            if (list != null && (xVar = (sk.x) zr.z.v(list)) != null) {
                                mVar = xVar.f31125a;
                                if (mVar instanceof z0) {
                                    rk.d dVar2 = jVar.f31194x0;
                                    if (dVar2 != null) {
                                        dVar2.f29743i.c(Integer.valueOf(((z0) mVar).f31146b));
                                    } else {
                                        Intrinsics.k("bottomNavigationViewModel");
                                        throw null;
                                    }
                                }
                            }
                        } else {
                            Intrinsics.k("bottomNavigationViewModel");
                            throw null;
                        }
                    }
                    mVar = null;
                    if (mVar instanceof z0) {
                    }
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l<T> implements yq.k {

        /* renamed from: a, reason: collision with root package name */
        public static final l<T> f31222a = new l<>();

        @Override // yq.k
        public final boolean test(Object obj) {
            return !((Boolean) obj).booleanValue();
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m extends ms.j implements Function1<Boolean, Unit> {
        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            j jVar = j.this;
            jVar.w0().q(1, false);
            jVar.f0().finish();
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n extends ms.j implements Function1<List<? extends sk.x>, Unit> {
        public n() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(List<? extends sk.x> list) {
            List<? extends sk.x> it = list;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.f("Updated: homeScreen()", new Object[0]);
            int i10 = j.J0;
            j.this.F0(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o extends ms.j implements Function1<Integer, Unit> {
        public o() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Integer num) {
            Integer num2 = num;
            cm cmVar = j.this.B0;
            if (cmVar != null) {
                Intrinsics.c(num2);
                TabLayout.g g4 = cmVar.F.g(num2.intValue());
                if (g4 != null) {
                    g4.a();
                }
                return Unit.f21786a;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class p extends ms.j implements Function1<ln.o, Unit> {
        public p() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(ln.o oVar) {
            Intrinsics.c(oVar);
            int i10 = j.J0;
            j.this.getClass();
            throw null;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class q extends ms.j implements Function1<d.a, Unit> {
        public q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d.a aVar) {
            d.a aVar2 = aVar;
            j jVar = j.this;
            u0 u0Var = jVar.f31193w0;
            if (u0Var != null) {
                String str = u0Var.f29836h0;
                an.a0 a0Var = jVar.f31192v0;
                if (a0Var != null) {
                    String str2 = a0Var.q0() + "?pageInfo=l2&appType=native_app&gender=" + str;
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    u0Var.u = str2;
                    String url = jVar.A0().i(false);
                    u0 u0Var2 = jVar.f31193w0;
                    if (u0Var2 != null) {
                        String value = "fr-app-session-id=" + u0Var2.f29727v;
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(value, "value");
                        dr.o k10 = u0Var2.f29849y.f(url, value).k(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
                        or.a.a(or.c.j(k10, null, new m0(u0Var2), 1), u0Var2.f29715i);
                        if (Intrinsics.a(aVar2, d.a.b.f29730a)) {
                            jVar.u0().b("l2");
                        }
                        if (Intrinsics.a(aVar2, d.a.C0414a.f29729a)) {
                            jVar.u0().a("l2");
                        }
                        return Unit.f21786a;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("featureFlagsConfiguration");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class r extends ms.j implements Function1<o1, Unit> {
        public r() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            j jVar = j.this;
            boolean z10 = jVar.f0() instanceof HomeActivity;
            fn.a w02 = jVar.w0();
            u0 u0Var = jVar.f31193w0;
            if (u0Var != null) {
                w02.l(u0Var.u);
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class s extends ms.j implements Function1<o1, Unit> {
        public s() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            lj.o.f(j.this).invalidateOptionsMenu();
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class t extends ms.j implements Function1<o1, Unit> {
        public t() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            fn.a w02 = j.this.w0();
            y8.c storeSelectionScenario = y8.c.PERSONALIZED_STORE;
            Intrinsics.checkNotNullParameter(storeSelectionScenario, "storeSelectionScenario");
            int i10 = StoreActivity.f11091d;
            Activity activity = w02.f14016a;
            activity.startActivity(StoreActivity.a.a(activity, null, null, storeSelectionScenario));
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class u extends ms.j implements Function1<vl.a, Unit> {
        public u() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(vl.a aVar) {
            vl.a aVar2 = aVar;
            fn.a w02 = j.this.w0();
            Intrinsics.c(aVar2);
            w02.v(aVar2);
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class v extends ms.j implements Function1<String, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final v f31232a = new v();

        public v() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            if (str2 != null && str2.hashCode() == 1828880983) {
                str2.equals("dialogTagExcessiveError");
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class w extends ms.j implements Function1<gk.n, Unit> {

        /* compiled from: HomeFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f31234a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.ACCESS_RESTRICTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f31234a = iArr;
            }
        }

        public w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            int i10;
            int i11;
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            j jVar = j.this;
            u0 u0Var = jVar.f31193w0;
            if (u0Var != null) {
                boolean z10 = true;
                u0Var.K = true;
                if (jVar.s() instanceof HomeActivity) {
                    androidx.fragment.app.v s10 = jVar.s();
                    Intrinsics.d(s10, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity");
                    i10 = ((HomeActivity) s10).F;
                } else {
                    i10 = 0;
                }
                o.a aVar = it.h;
                if (aVar == null) {
                    i11 = -1;
                } else {
                    i11 = a.f31234a[aVar.ordinal()];
                }
                if (i11 == 1) {
                    g.a aVar2 = ho.g.B0;
                    u0 u0Var2 = jVar.f31193w0;
                    if (u0Var2 != null) {
                        String a10 = u0Var2.C.a();
                        if (a10.length() != 0) {
                            z10 = false;
                        }
                        if (z10) {
                            a10 = jVar.g0().getString(R.string.text_app_error_excessive_access_dialog_description);
                            Intrinsics.checkNotNullExpressionValue(a10, "getString(...)");
                        }
                        aVar2.getClass();
                        g.a.a(a10, R.string.text_app_error_excessive_access_dialog_title, R.string.text_ok, "dialogTagExcessiveError", "AccessRestriction").z0(jVar.t(), "");
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                } else {
                    cm cmVar = jVar.B0;
                    if (cmVar != null) {
                        View view = cmVar.f15082e;
                        Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                        u0 u0Var3 = jVar.f31193w0;
                        if (u0Var3 != null) {
                            i1 i1Var = jVar.f31190t0;
                            if (i1Var != null) {
                                lj.o.i(jVar, it, view, u0Var3, i1Var, i10, false, 32);
                            } else {
                                Intrinsics.k("networkStateObserver");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("binding");
                        throw null;
                    }
                }
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class x<T> implements yq.e {
        public x() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            gk.n it = (gk.n) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.h == o.a.LIVE_STATION) {
                int i10 = j.J0;
                j jVar = j.this;
                jVar.D0();
                jVar.E0(false);
            }
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class y<T> implements yq.e {
        public y() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Boolean bool = (Boolean) obj;
            Intrinsics.c(bool);
            if (bool.booleanValue()) {
                j.this.u0().c();
            }
        }
    }

    /* compiled from: HomeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class z<T> implements yq.e {
        public z() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            int i10;
            int i11;
            int i12;
            List<sk.x> items;
            int i13;
            j jVar;
            Iterator it;
            String str;
            ArrayList arrayList;
            int i14;
            b1 b1Var;
            j jVar2;
            Iterator it2;
            String str2;
            ArrayList arrayList2;
            Iterator<T> it3;
            int i15;
            Iterator<T> it4;
            i2 i2Var;
            List<sk.t> list;
            j jVar3 = j.this;
            u0 u0Var = jVar3.f31193w0;
            String str3 = "viewModel";
            if (u0Var != null) {
                sk.w F = u0Var.f29835f0.F();
                int i16 = 0;
                if (F != null && (list = F.f31116c) != null) {
                    i10 = list.size();
                } else {
                    i10 = 0;
                }
                ArrayList arrayList3 = jVar3.I0;
                arrayList3.clear();
                if (i10 > 0) {
                    int i17 = i10 + 2;
                    int i18 = 1;
                    if (1 <= i17) {
                        int i19 = 1;
                        while (true) {
                            arrayList3.add(new sn.l());
                            if (i19 == i17) {
                                break;
                            } else {
                                i19++;
                            }
                        }
                    }
                    cm cmVar = jVar3.B0;
                    if (cmVar != null) {
                        RecyclerView.f adapter = cmVar.I.getAdapter();
                        if (adapter != null) {
                            adapter.p();
                        }
                        if (jVar3.H0) {
                            i11 = jVar3.G0 + 1;
                        } else {
                            i11 = 1;
                        }
                        cm cmVar2 = jVar3.B0;
                        if (cmVar2 != null) {
                            cmVar2.I.c(i11, false);
                            Iterator it5 = arrayList3.iterator();
                            int i20 = 0;
                            while (it5.hasNext()) {
                                Object next = it5.next();
                                int i21 = i20 + 1;
                                if (i20 >= 0) {
                                    sn.l lVar = (sn.l) next;
                                    if (i20 == 0) {
                                        i12 = zr.p.d(arrayList3) - 2;
                                    } else if (i20 == zr.p.d(arrayList3)) {
                                        i12 = i16;
                                    } else {
                                        i12 = i20 - 1;
                                    }
                                    u0 u0Var2 = jVar3.f31193w0;
                                    if (u0Var2 != null) {
                                        sk.w F2 = u0Var2.f29835f0.F();
                                        if (F2 != null) {
                                            items = F2.a(i12).f31102a;
                                        } else {
                                            items = null;
                                        }
                                        if (items != null && ((items.isEmpty() ? 1 : 0) ^ i18) == i18) {
                                            i13 = i18;
                                        } else {
                                            i13 = i16;
                                        }
                                        if (i13 != 0) {
                                            if (i20 != 0 && i20 != zr.p.d(arrayList3)) {
                                                lVar.getClass();
                                                Intrinsics.checkNotNullParameter(items, "items");
                                                if (lVar.f31239f0 != null) {
                                                    lVar.s0(items);
                                                }
                                                lVar.f31247o0 = items;
                                            } else {
                                                List<sk.x> list2 = items;
                                                ArrayList items2 = new ArrayList(zr.q.i(list2));
                                                Iterator<T> it6 = list2.iterator();
                                                while (it6.hasNext()) {
                                                    sk.x xVar = (sk.x) it6.next();
                                                    androidx.datastore.preferences.protobuf.m mVar = xVar.f31125a;
                                                    Intrinsics.d(mVar, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.home.businessmodel.MediaBannerVerticalListData");
                                                    z0 z0Var = (z0) mVar;
                                                    List<r0> list3 = z0Var.f31145a;
                                                    ArrayList listItems = new ArrayList(zr.q.i(list3));
                                                    Iterator<T> it7 = list3.iterator();
                                                    while (it7.hasNext()) {
                                                        r0 r0Var = (r0) it7.next();
                                                        i2 i2Var2 = r0Var.f31051a;
                                                        if (i2Var2 != null) {
                                                            b1Var = i2Var2.f30966a;
                                                        } else {
                                                            b1Var = null;
                                                        }
                                                        if (i2Var2 != null) {
                                                            if (b1Var instanceof j2) {
                                                                j2 j2Var = (j2) b1Var;
                                                                jVar2 = jVar3;
                                                                String posterImage = j2Var.f30990a;
                                                                it2 = it5;
                                                                String altText = j2Var.f30992c;
                                                                it3 = it7;
                                                                boolean z10 = j2Var.f30993d;
                                                                i15 = i21;
                                                                Integer num = j2Var.f30994e;
                                                                it4 = it6;
                                                                Integer num2 = j2Var.f30995f;
                                                                arrayList2 = arrayList3;
                                                                Integer num3 = j2Var.f30996g;
                                                                dn.h videoPlayerData = j2Var.h;
                                                                str2 = str3;
                                                                Intrinsics.checkNotNullParameter(posterImage, "posterImage");
                                                                Intrinsics.checkNotNullParameter("", "videoUrl");
                                                                Intrinsics.checkNotNullParameter(altText, "altText");
                                                                Intrinsics.checkNotNullParameter(videoPlayerData, "videoPlayerData");
                                                                b1Var = new j2(posterImage, "", altText, z10, num, num2, num3, videoPlayerData);
                                                            } else {
                                                                jVar2 = jVar3;
                                                                it2 = it5;
                                                                str2 = str3;
                                                                arrayList2 = arrayList3;
                                                                it3 = it7;
                                                                i15 = i21;
                                                                it4 = it6;
                                                            }
                                                            i2Var = new i2(b1Var);
                                                        } else {
                                                            jVar2 = jVar3;
                                                            it2 = it5;
                                                            str2 = str3;
                                                            arrayList2 = arrayList3;
                                                            it3 = it7;
                                                            i15 = i21;
                                                            it4 = it6;
                                                            i2Var = null;
                                                        }
                                                        listItems.add(new r0(i2Var, r0Var.f31052b, r0Var.f31053c, r0Var.f31054d, r0Var.f31055e, r0Var.f31056f, r0Var.f31057g, r0Var.h, r0Var.f31058i, r0Var.f31059j, r0Var.f31060k, r0Var.f31061l, r0Var.f31062m, r0Var.f31063n, r0Var.f31064o, r0Var.f31065p, r0Var.f31066q, r0Var.f31067r));
                                                        it7 = it3;
                                                        jVar3 = jVar2;
                                                        it5 = it2;
                                                        i21 = i15;
                                                        it6 = it4;
                                                        arrayList3 = arrayList2;
                                                        str3 = str2;
                                                    }
                                                    j jVar4 = jVar3;
                                                    Iterator it8 = it5;
                                                    String str4 = str3;
                                                    int i22 = z0Var.f31146b;
                                                    sk.e eVar = z0Var.f31147c;
                                                    gp.e<?> eVar2 = z0Var.f31148d;
                                                    e7.c<Drawable> cVar = z0Var.f31149e;
                                                    boolean z11 = z0Var.f31150f;
                                                    Intrinsics.checkNotNullParameter(listItems, "listItems");
                                                    items2.add(sk.x.a(xVar, new z0(listItems, i22, eVar, eVar2, cVar, z11)));
                                                    jVar3 = jVar4;
                                                    it5 = it8;
                                                    arrayList3 = arrayList3;
                                                    str3 = str4;
                                                }
                                                jVar = jVar3;
                                                it = it5;
                                                str = str3;
                                                arrayList = arrayList3;
                                                i14 = i21;
                                                lVar.getClass();
                                                Intrinsics.checkNotNullParameter(items2, "items");
                                                if (lVar.f31239f0 != null) {
                                                    lVar.s0(items2);
                                                }
                                                lVar.f31247o0 = items2;
                                                jVar3 = jVar;
                                                it5 = it;
                                                i20 = i14;
                                                arrayList3 = arrayList;
                                                str3 = str;
                                                i16 = 0;
                                                i18 = 1;
                                            }
                                        }
                                        jVar = jVar3;
                                        it = it5;
                                        str = str3;
                                        arrayList = arrayList3;
                                        i14 = i21;
                                        jVar3 = jVar;
                                        it5 = it;
                                        i20 = i14;
                                        arrayList3 = arrayList;
                                        str3 = str;
                                        i16 = 0;
                                        i18 = 1;
                                    } else {
                                        Intrinsics.k(str3);
                                        throw null;
                                    }
                                } else {
                                    zr.p.h();
                                    throw null;
                                }
                            }
                            return;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("binding");
                    throw null;
                }
                sn.l lVar2 = new sn.l();
                arrayList3.add(lVar2);
                zr.b0 items3 = zr.b0.f39229a;
                Intrinsics.checkNotNullParameter(items3, "items");
                if (lVar2.f31239f0 != null) {
                    lVar2.s0(items3);
                }
                lVar2.f31247o0 = items3;
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    public static final void z0(j jVar, int i10) {
        int i11;
        cm cmVar = jVar.B0;
        if (cmVar != null) {
            RecyclerView.f adapter = cmVar.I.getAdapter();
            if (adapter != null) {
                i11 = adapter.m();
            } else {
                i11 = 0;
            }
            if (i11 > i10) {
                cm cmVar2 = jVar.B0;
                if (cmVar2 != null) {
                    if (cmVar2.I.getCurrentItem() != i10) {
                        cm cmVar3 = jVar.B0;
                        if (cmVar3 != null) {
                            cmVar3.I.c(i10, false);
                            return;
                        } else {
                            Intrinsics.k("binding");
                            throw null;
                        }
                    }
                    return;
                }
                Intrinsics.k("binding");
                throw null;
            }
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @NotNull
    public final k7.b A0() {
        k7.b bVar = this.f31189s0;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.k("endpoint");
        throw null;
    }

    public final void B0(String str) {
        boolean z10;
        io.b bVar;
        io.b bVar2 = this.F0;
        if (bVar2 != null) {
            aj.h hVar = bVar2.f17161b;
            hVar.j();
            hVar.n(bVar2.f17160a);
        }
        this.F0 = null;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (z10) {
            return;
        }
        Context u10 = u();
        if (u10 != null) {
            bVar = b.a.a(u10, this);
        } else {
            bVar = null;
        }
        this.F0 = bVar;
        if (bVar != null) {
            cm cmVar = this.B0;
            if (cmVar != null) {
                FloatingActionButton iqChatButton = cmVar.J.C;
                Intrinsics.checkNotNullExpressionValue(iqChatButton, "iqChatButton");
                io.b.a(bVar, iqChatButton, str, new a(), new b());
                return;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    public final void C0() {
        zk.d dVar = this.A0;
        if (dVar != null) {
            xq.b v4 = dVar.f38516v.r(vq.b.a()).v(new c(), ar.a.f6230e, ar.a.f6228c);
            Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
            xq.a aVar = this.C0;
            or.a.a(v4, aVar);
            zk.d dVar2 = this.A0;
            if (dVar2 != null) {
                hr.h0 r10 = dVar2.f38512q.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                or.a.a(or.c.h(r10, null, null, new d(), 3), aVar);
                zk.d dVar3 = this.A0;
                if (dVar3 != null) {
                    dVar3.x();
                    zk.d dVar4 = this.A0;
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

    public final void D0() {
        an.w xVar;
        i.c f10 = lj.o.f(this);
        Intrinsics.checkNotNullParameter(f10, "<this>");
        f10.getWindow().setFlags(512, 512);
        if (s() instanceof HomeActivity) {
            androidx.fragment.app.v s10 = s();
            Intrinsics.d(s10, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity");
            HomeActivity homeActivity = (HomeActivity) s10;
            sn.d applyBottomEdgeDelegate = new sn.d(homeActivity);
            sn.e applyTopEdgeDelegate = sn.e.f31180a;
            Intrinsics.checkNotNullParameter(applyBottomEdgeDelegate, "applyBottomEdgeDelegate");
            Intrinsics.checkNotNullParameter(applyTopEdgeDelegate, "applyTopEdgeDelegate");
            if (Build.VERSION.SDK_INT >= 29) {
                xVar = new an.y(applyBottomEdgeDelegate);
            } else {
                xVar = new an.x(applyBottomEdgeDelegate, applyTopEdgeDelegate);
            }
            Window window = homeActivity.getWindow();
            Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
            View findViewById = homeActivity.findViewById(R.id.main_container);
            Intrinsics.checkNotNullExpressionValue(findViewById, "findViewById(...)");
            Resources.Theme theme = homeActivity.getTheme();
            Intrinsics.checkNotNullExpressionValue(theme, "getTheme(...)");
            xVar.a(window, findViewById, theme);
        }
    }

    public final void E0(boolean z10) {
        int i10;
        if (z10) {
            cm cmVar = this.B0;
            if (cmVar != null) {
                Context g02 = g0();
                Intrinsics.checkNotNullExpressionValue(g02, "requireContext(...)");
                cmVar.K.o0(Integer.valueOf(lj.i.e(g02)));
                cm cmVar2 = this.B0;
                if (cmVar2 != null) {
                    cmVar2.D.setPadding(0, 0, 0, 0);
                    return;
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            }
            Intrinsics.k("binding");
            throw null;
        }
        cm cmVar3 = this.B0;
        if (cmVar3 != null) {
            Context u10 = u();
            if (u10 != null) {
                i10 = lj.i.e(u10);
            } else {
                i10 = 0;
            }
            cmVar3.D.setPadding(0, i10, 0, 0);
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }

    public final void F0(List<sk.x> list) {
        Fragment z10 = t().z("for_you_fragment");
        boolean z11 = false;
        if (list.isEmpty()) {
            u0 u0Var = this.f31193w0;
            if (u0Var != null) {
                if (Intrinsics.a(u0Var.f29836h0, "for YOU")) {
                    u0 u0Var2 = this.f31193w0;
                    if (u0Var2 != null) {
                        if (u0Var2.M) {
                            cm cmVar = this.B0;
                            if (cmVar != null) {
                                ViewPager2 homeViewPager = cmVar.I;
                                Intrinsics.checkNotNullExpressionValue(homeViewPager, "homeViewPager");
                                lj.s0.g(homeViewPager);
                                cm cmVar2 = this.B0;
                                if (cmVar2 != null) {
                                    FrameLayout homeFlutterViewContainer = cmVar2.G;
                                    Intrinsics.checkNotNullExpressionValue(homeFlutterViewContainer, "homeFlutterViewContainer");
                                    lj.s0.i(homeFlutterViewContainer);
                                    if (z10 == null) {
                                        androidx.fragment.app.h0 h0Var = this.A;
                                        if (h0Var != null) {
                                            z11 = h0Var.M();
                                        }
                                        if (!z11) {
                                            androidx.fragment.app.h0 t7 = t();
                                            androidx.fragment.app.a e10 = a0.a.e(t7, t7);
                                            e10.e(R.id.home_flutter_view_container, new p003do.a(), "for_you_fragment");
                                            e10.h();
                                            return;
                                        }
                                        return;
                                    }
                                    return;
                                }
                                Intrinsics.k("binding");
                                throw null;
                            }
                            Intrinsics.k("binding");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }
        if (z10 != null) {
            androidx.fragment.app.h0 h0Var2 = this.A;
            if (h0Var2 != null) {
                z11 = h0Var2.M();
            }
            if (!z11) {
                androidx.fragment.app.h0 t10 = t();
                t10.getClass();
                androidx.fragment.app.a aVar = new androidx.fragment.app.a(t10);
                aVar.n(z10);
                aVar.h();
            }
        }
        cm cmVar3 = this.B0;
        if (cmVar3 != null) {
            FrameLayout homeFlutterViewContainer2 = cmVar3.G;
            Intrinsics.checkNotNullExpressionValue(homeFlutterViewContainer2, "homeFlutterViewContainer");
            lj.s0.g(homeFlutterViewContainer2);
            cm cmVar4 = this.B0;
            if (cmVar4 != null) {
                ViewPager2 homeViewPager2 = cmVar4.I;
                Intrinsics.checkNotNullExpressionValue(homeViewPager2, "homeViewPager");
                lj.s0.i(homeViewPager2);
                return;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }

    public final void G0(boolean z10) {
        if (s() instanceof HomeActivity) {
            ((HomeActivity) f0()).L(false);
        }
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        this.f31193w0 = (u0) new androidx.lifecycle.r0(this, x0()).a(u0.class);
        r0.b x02 = x0();
        androidx.fragment.app.v f02 = f0();
        this.A0 = (zk.d) a2.p.e(f02, "requireActivity(...)", f02, x02, zk.d.class);
        r0.b x03 = x0();
        androidx.fragment.app.v f03 = f0();
        this.f31194x0 = (rk.d) a2.p.e(f03, "requireActivity(...)", f03, x03, rk.d.class);
        r0.b x04 = x0();
        androidx.fragment.app.v f04 = f0();
        this.f31195y0 = (x0) a2.p.e(f04, "requireActivity(...)", f04, x04, x0.class);
        this.f31196z0 = (h2) new androidx.lifecycle.r0(this, x0()).a(h2.class);
        u0 u0Var = this.f31193w0;
        if (u0Var != null) {
            rk.l lVar = u0Var.f29849y;
            cr.k h10 = or.c.h(a2.p.h(lVar.j4(), "observeOn(...)"), null, null, new rk.o0(u0Var), 3);
            xq.a aVar = u0Var.f29715i;
            or.a.a(h10, aVar);
            or.a.a(or.c.h(a0.a.h(u0Var.s(), "observeOn(...)"), null, null, new p0(u0Var), 3), aVar);
            lVar.z1();
            lVar.x2();
            wq.j<em.j> source1 = lVar.b0();
            wq.j<Integer> source2 = lVar.u().l();
            Intrinsics.checkNotNullExpressionValue(source2, "toObservable(...)");
            Intrinsics.checkNotNullParameter(source1, "source1");
            Intrinsics.checkNotNullParameter(source2, "source2");
            wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
            Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
            or.a.a(or.c.h(f10, null, null, new rk.r0(u0Var), 3), aVar);
            xq.b v4 = lVar.c1().v(new rk.s0(u0Var), ar.a.f6230e, ar.a.f6228c);
            Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
            or.a.a(v4, aVar);
            u0Var.J.C1("l2");
            x0 x0Var = this.f31195y0;
            if (x0Var != null) {
                ir.t k10 = x0Var.f29884d.m0().g(vq.b.a()).k(sr.a.f31337c);
                Intrinsics.checkNotNullExpressionValue(k10, "subscribeOn(...)");
                or.a.a(or.c.d(k10, or.c.f26909b, new w0(x0Var)), x0Var.f29886f);
                u0 u0Var2 = this.f31193w0;
                if (u0Var2 != null) {
                    u0Var2.f29849y.B2();
                    u0 u0Var3 = this.f31193w0;
                    if (u0Var3 != null) {
                        hr.o oVar = new hr.o(new hr.s(new hr.f0(u0Var3.J().r(vq.b.a()), e.f31205a), new f()));
                        Intrinsics.checkNotNullExpressionValue(oVar, "firstElement(...)");
                        or.a.a(or.c.i(oVar, new g()), this.C0);
                        u0 u0Var4 = this.f31193w0;
                        if (u0Var4 != null) {
                            u0Var4.f29722p.h5();
                            return;
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("scanActionMenuViewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r11v14, types: [java.util.List, T, java.lang.Object, zr.b0] */
    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        i.c cVar;
        List<sk.x> list;
        cr.g d5;
        hr.l a10;
        wq.j<Pair<List<String>, Boolean>> p10;
        hr.l a11;
        hr.l a12;
        String str;
        String str2;
        String str3;
        a.m mVar;
        a.h hVar;
        long j10;
        cr.g d10;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        LayoutInflater from = LayoutInflater.from(u());
        int i10 = cm.P;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        cm cmVar = (cm) h1.v.Y(from, R.layout.fragment_home, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(cmVar, "inflate(...)");
        this.B0 = cmVar;
        if (cmVar != null) {
            LinearLayout searchView = cmVar.C.G;
            Intrinsics.checkNotNullExpressionValue(searchView, "searchView");
            lj.s0.e(searchView, "search_bar");
            cm cmVar2 = this.B0;
            if (cmVar2 != null) {
                TextView searchHint = cmVar2.C.E;
                Intrinsics.checkNotNullExpressionValue(searchHint, "searchHint");
                lj.s0.e(searchHint, "search_hint");
                cm cmVar3 = this.B0;
                if (cmVar3 != null) {
                    ImageView searchIcon = cmVar3.C.F;
                    Intrinsics.checkNotNullExpressionValue(searchIcon, "searchIcon");
                    lj.s0.e(searchIcon, "search_icon");
                    androidx.fragment.app.v s10 = s();
                    if (s10 instanceof i.c) {
                        cVar = (i.c) s10;
                    } else {
                        cVar = null;
                    }
                    if (cVar != null) {
                        cm cmVar4 = this.B0;
                        if (cmVar4 != null) {
                            cVar.setSupportActionBar(cmVar4.C.H);
                            Unit unit = Unit.f21786a;
                        } else {
                            Intrinsics.k("binding");
                            throw null;
                        }
                    }
                    cm cmVar5 = this.B0;
                    if (cmVar5 != null) {
                        u0 u0Var = this.f31193w0;
                        if (u0Var != null) {
                            cmVar5.p0(u0Var);
                            u0 u0Var2 = this.f31193w0;
                            if (u0Var2 != null) {
                                or.a.a(or.c.h(u0Var2.f29849y.i(), null, null, n0.f29783a, 3), u0Var2.f29715i);
                                cm cmVar6 = this.B0;
                                if (cmVar6 != null) {
                                    if (cmVar6.I.getAdapter() == null) {
                                        cm cmVar7 = this.B0;
                                        if (cmVar7 != null) {
                                            cmVar7.I.setAdapter(new sn.w(this.I0, this));
                                            cm cmVar8 = this.B0;
                                            if (cmVar8 != null) {
                                                cmVar8.I.a(new sn.k(this));
                                            } else {
                                                Intrinsics.k("binding");
                                                throw null;
                                            }
                                        } else {
                                            Intrinsics.k("binding");
                                            throw null;
                                        }
                                    }
                                    u0 u0Var3 = this.f31193w0;
                                    if (u0Var3 != null) {
                                        tr.a<List<sk.x>> aVar = u0Var3.f29833c0;
                                        if (!aVar.G()) {
                                            aVar = null;
                                        }
                                        if (aVar != null) {
                                            list = aVar.F();
                                        } else {
                                            list = null;
                                        }
                                        if (list != null) {
                                            F0(list);
                                            Unit unit2 = Unit.f21786a;
                                        }
                                        u0 u0Var4 = this.f31193w0;
                                        if (u0Var4 != null) {
                                            d5 = or.c.d(u0Var4.f29849y.f4(), or.c.f26909b, new t0(u0Var4));
                                            or.a.a(d5, u0Var4.f29715i);
                                            an.r rVar = this.f31191u0;
                                            if (rVar != null) {
                                                cr.k a13 = rVar.a();
                                                xq.a aVar2 = this.C0;
                                                or.a.a(a13, aVar2);
                                                long integer = x().getInteger(R.integer.delay_ripple);
                                                u0 u0Var5 = this.f31193w0;
                                                if (u0Var5 != null) {
                                                    hr.h0 r10 = u0Var5.N.r(vq.b.a());
                                                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                                    or.a.a(or.c.h(r10, null, null, new a0(), 3), aVar2);
                                                    u0 u0Var6 = this.f31193w0;
                                                    if (u0Var6 != null) {
                                                        hr.h0 r11 = u0Var6.P.r(vq.b.a());
                                                        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                                        or.a.a(or.c.h(r11, null, null, new b0(), 3), aVar2);
                                                        u0 u0Var7 = this.f31193w0;
                                                        if (u0Var7 != null) {
                                                            hr.h0 r12 = u0Var7.S.r(vq.b.a());
                                                            Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                                            or.a.a(or.c.h(r12, null, null, new c0(), 3), aVar2);
                                                            u0 u0Var8 = this.f31193w0;
                                                            if (u0Var8 != null) {
                                                                hr.h0 r13 = u0Var8.f29832b0.r(vq.b.a());
                                                                Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                                                an.r rVar2 = this.f31191u0;
                                                                if (rVar2 != null) {
                                                                    a10 = an.p.a(r13, rVar2, an.s.f1595a);
                                                                    or.a.a(or.c.h(a10, null, null, new d0(), 3), aVar2);
                                                                    u0 u0Var9 = this.f31193w0;
                                                                    if (u0Var9 != null) {
                                                                        hr.h0 r14 = u0Var9.O.r(vq.b.a());
                                                                        Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                                                        or.a.a(or.c.h(r14, null, null, new e0(), 3), aVar2);
                                                                        cm cmVar9 = this.B0;
                                                                        if (cmVar9 != null) {
                                                                            cmVar9.C.C.setOnClickListener(new f4.e(this, 7));
                                                                            cm cmVar10 = this.B0;
                                                                            if (cmVar10 != null) {
                                                                                TabLayout genderTab = cmVar10.F;
                                                                                Intrinsics.checkNotNullExpressionValue(genderTab, "genderTab");
                                                                                lj.s0.b(genderTab, new f0());
                                                                                cm cmVar11 = this.B0;
                                                                                if (cmVar11 != null) {
                                                                                    cmVar11.C.C.setVisibility(8);
                                                                                    ms.y yVar = new ms.y();
                                                                                    ?? r112 = zr.b0.f39229a;
                                                                                    yVar.f23716a = r112;
                                                                                    u0 u0Var10 = this.f31193w0;
                                                                                    if (u0Var10 != null) {
                                                                                        or.a.a(or.c.h(a0.a.h(u0Var10.J(), "observeOn(...)"), null, null, new g0(yVar), 3), aVar2);
                                                                                        u0 u0Var11 = this.f31193w0;
                                                                                        if (u0Var11 != null) {
                                                                                            if (u0Var11.f29838j0.f15069b) {
                                                                                                p10 = u0Var11.f29849y.W1();
                                                                                            } else {
                                                                                                p10 = wq.j.p(new Pair(r112, Boolean.FALSE));
                                                                                                Intrinsics.checkNotNullExpressionValue(p10, "just(...)");
                                                                                            }
                                                                                            hr.h0 r15 = p10.r(vq.b.a());
                                                                                            h hVar2 = new h();
                                                                                            a.m mVar2 = ar.a.f6230e;
                                                                                            a.h hVar3 = ar.a.f6228c;
                                                                                            xq.b v4 = r15.v(hVar2, mVar2, hVar3);
                                                                                            Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                                                                            or.a.a(v4, aVar2);
                                                                                            u0 u0Var12 = this.f31193w0;
                                                                                            if (u0Var12 != null) {
                                                                                                an.r rVar3 = this.f31191u0;
                                                                                                if (rVar3 != null) {
                                                                                                    a11 = an.p.a(u0Var12.Q, rVar3, an.s.f1595a);
                                                                                                    or.a.a(or.c.h(ag.x.e(a11, "observeOn(...)"), null, null, new i(), 3), aVar2);
                                                                                                    u0 u0Var13 = this.f31193w0;
                                                                                                    if (u0Var13 != null) {
                                                                                                        an.r rVar4 = this.f31191u0;
                                                                                                        if (rVar4 != null) {
                                                                                                            a12 = an.p.a(u0Var13.R, rVar4, an.s.f1595a);
                                                                                                            or.a.a(or.c.h(ag.x.e(a12, "observeOn(...)"), null, null, new C0434j(), 3), aVar2);
                                                                                                            u0 u0Var14 = this.f31193w0;
                                                                                                            if (u0Var14 != null) {
                                                                                                                hr.h0 r16 = u0Var14.Z.r(vq.b.a());
                                                                                                                Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                                                                                                                or.a.a(or.c.h(r16, null, null, new k(), 3), aVar2);
                                                                                                                u0 u0Var15 = this.f31193w0;
                                                                                                                if (u0Var15 != null) {
                                                                                                                    ir.p g4 = u0Var15.f29849y.A().g(vq.b.a());
                                                                                                                    Intrinsics.checkNotNullExpressionValue(g4, "observeOn(...)");
                                                                                                                    fr.e c10 = new fr.c(g4, l.f31222a).c(vq.b.a());
                                                                                                                    Intrinsics.checkNotNullExpressionValue(c10, "observeOn(...)");
                                                                                                                    or.a.a(or.c.i(c10, new m()), aVar2);
                                                                                                                    u0 u0Var16 = this.f31193w0;
                                                                                                                    if (u0Var16 != null) {
                                                                                                                        tr.a<List<sk.x>> aVar3 = u0Var16.f29833c0;
                                                                                                                        if (aVar3.G()) {
                                                                                                                            str2 = "binding";
                                                                                                                            str = "viewModel";
                                                                                                                            j10 = integer;
                                                                                                                            str3 = "subscribe(...)";
                                                                                                                            mVar = mVar2;
                                                                                                                            hVar = hVar3;
                                                                                                                        } else {
                                                                                                                            rk.l lVar = u0Var16.f29849y;
                                                                                                                            wq.j<sk.v> S4 = lVar.S4();
                                                                                                                            rk.b0 b0Var = new rk.b0(u0Var16);
                                                                                                                            str = "viewModel";
                                                                                                                            a.i iVar = ar.a.f6229d;
                                                                                                                            S4.getClass();
                                                                                                                            str2 = "binding";
                                                                                                                            hr.l lVar2 = new hr.l(S4, b0Var, iVar, hVar3);
                                                                                                                            Intrinsics.checkNotNullExpressionValue(lVar2, "doOnNext(...)");
                                                                                                                            hr.g t7 = lVar.g4().t(new xl.a0(r112));
                                                                                                                            String pageType = yk.b.RECOMMENDED_FOR_YOU.getPageType();
                                                                                                                            x2 x2Var = u0Var16.f29850z;
                                                                                                                            hr.f0 D = x2Var.D(pageType);
                                                                                                                            str3 = "subscribe(...)";
                                                                                                                            rk.d0 d0Var = new rk.d0(u0Var16);
                                                                                                                            D.getClass();
                                                                                                                            mVar = mVar2;
                                                                                                                            hr.g t10 = new hr.f0(D, d0Var).t(u0Var16.I());
                                                                                                                            hr.f0 D2 = x2Var.D(yk.b.RECOMMENDED_DISCOUNT_FOR_YOU.getPageType());
                                                                                                                            rk.e0 e0Var = new rk.e0(u0Var16);
                                                                                                                            D2.getClass();
                                                                                                                            hVar = hVar3;
                                                                                                                            hr.g t11 = new hr.f0(D2, e0Var).t(u0Var16.I());
                                                                                                                            hr.f0 D3 = x2Var.D(yk.b.RECOMMENDED_NEW_FOR_YOU.getPageType());
                                                                                                                            rk.f0 f0Var = new rk.f0(u0Var16);
                                                                                                                            D3.getClass();
                                                                                                                            hr.g t12 = new hr.f0(D3, f0Var).t(u0Var16.I());
                                                                                                                            j10 = integer;
                                                                                                                            hr.f0 Q4 = u0Var16.A.Q4("", null);
                                                                                                                            rk.g0 g0Var = new rk.g0(u0Var16);
                                                                                                                            Q4.getClass();
                                                                                                                            hr.g t13 = new hr.f0(Q4, g0Var).t(u0Var16.I());
                                                                                                                            hr.f0 O4 = u0Var16.B.O4();
                                                                                                                            rk.h0 h0Var = new rk.h0(u0Var16);
                                                                                                                            O4.getClass();
                                                                                                                            hr.g t14 = new hr.f0(O4, h0Var).t(u0Var16.I());
                                                                                                                            hr.g t15 = lVar.h4().t(new Pair(null, new xl.o(r112)));
                                                                                                                            um.a aVar4 = u0Var16.I;
                                                                                                                            wq.j g10 = wq.j.g(new wq.m[]{lVar2, t7, t10, t11, t12, t13, t14, t15, aVar4.X2().t(aVar4.P())}, new a.f(new rk.i0(u0Var16)), wq.e.f34873a);
                                                                                                                            Intrinsics.checkNotNullExpressionValue(g10, "combineLatest(...)");
                                                                                                                            or.a.a(or.c.h(g10, null, null, new rk.j0(u0Var16), 3), u0Var16.f29715i);
                                                                                                                        }
                                                                                                                        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                                                                                                        kr.b bVar = sr.a.f31336b;
                                                                                                                        Objects.requireNonNull(timeUnit, "unit is null");
                                                                                                                        Objects.requireNonNull(bVar, "scheduler is null");
                                                                                                                        hr.h0 r17 = new hr.n0(aVar3, timeUnit, bVar).r(vq.b.a());
                                                                                                                        Intrinsics.checkNotNullExpressionValue(r17, "observeOn(...)");
                                                                                                                        or.a.a(or.c.h(r17, null, null, new n(), 3), aVar2);
                                                                                                                        rk.d dVar = this.f31194x0;
                                                                                                                        if (dVar != null) {
                                                                                                                            hr.h0 r18 = dVar.B.r(vq.b.a());
                                                                                                                            Intrinsics.checkNotNullExpressionValue(r18, "observeOn(...)");
                                                                                                                            or.a.a(or.c.h(r18, null, null, new o(), 3), aVar2);
                                                                                                                            u0 u0Var17 = this.f31193w0;
                                                                                                                            if (u0Var17 != null) {
                                                                                                                                or.a.a(or.c.h(a0.a.g(u0Var17.f29831a0.y(400L, timeUnit).i(j10, timeUnit), "observeOn(...)"), null, null, new p(), 3), aVar2);
                                                                                                                                u0 u0Var18 = this.f31193w0;
                                                                                                                                if (u0Var18 != null) {
                                                                                                                                    hr.h0 r19 = u0Var18.f29725s.r(vq.b.a());
                                                                                                                                    Intrinsics.checkNotNullExpressionValue(r19, "observeOn(...)");
                                                                                                                                    or.a.a(or.c.h(r19, null, null, new q(), 3), aVar2);
                                                                                                                                    u0 u0Var19 = this.f31193w0;
                                                                                                                                    if (u0Var19 != null) {
                                                                                                                                        hr.h0 r20 = u0Var19.f29728w.r(vq.b.a());
                                                                                                                                        Intrinsics.checkNotNullExpressionValue(r20, "observeOn(...)");
                                                                                                                                        or.a.a(or.c.h(r20, null, null, new r(), 3), aVar2);
                                                                                                                                        x0 x0Var = this.f31195y0;
                                                                                                                                        if (x0Var != null) {
                                                                                                                                            hr.h0 r21 = x0Var.f29885e.r(vq.b.a());
                                                                                                                                            Intrinsics.checkNotNullExpressionValue(r21, "observeOn(...)");
                                                                                                                                            or.a.a(or.c.h(r21, null, null, new s(), 3), aVar2);
                                                                                                                                            u0 u0Var20 = this.f31193w0;
                                                                                                                                            if (u0Var20 != null) {
                                                                                                                                                hr.h0 r22 = u0Var20.f29842n0.r(vq.b.a());
                                                                                                                                                Intrinsics.checkNotNullExpressionValue(r22, "observeOn(...)");
                                                                                                                                                or.a.a(or.c.h(r22, null, null, new t(), 3), aVar2);
                                                                                                                                                u0 u0Var21 = this.f31193w0;
                                                                                                                                                if (u0Var21 != null) {
                                                                                                                                                    hr.h0 r23 = u0Var21.f29843o0.r(vq.b.a());
                                                                                                                                                    Intrinsics.checkNotNullExpressionValue(r23, "observeOn(...)");
                                                                                                                                                    or.a.a(or.c.h(r23, null, null, new u(), 3), aVar2);
                                                                                                                                                    h2 h2Var = this.f31196z0;
                                                                                                                                                    if (h2Var != null) {
                                                                                                                                                        hr.h0 r24 = h2Var.f34519e.r(vq.b.a());
                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(r24, "observeOn(...)");
                                                                                                                                                        or.a.a(or.c.h(r24, null, null, v.f31232a, 3), aVar2);
                                                                                                                                                        u0 u0Var22 = this.f31193w0;
                                                                                                                                                        if (u0Var22 != null) {
                                                                                                                                                            or.a.a(or.c.h(a0.a.h(u0Var22.s(), "observeOn(...)"), null, null, new w(), 3), aVar2);
                                                                                                                                                            zk.d dVar2 = this.A0;
                                                                                                                                                            if (dVar2 != null) {
                                                                                                                                                                a.m mVar3 = mVar;
                                                                                                                                                                a.h hVar4 = hVar;
                                                                                                                                                                xq.b v10 = dVar2.s().r(vq.b.a()).v(new x(), mVar3, hVar4);
                                                                                                                                                                String str4 = str3;
                                                                                                                                                                Intrinsics.checkNotNullExpressionValue(v10, str4);
                                                                                                                                                                or.a.a(v10, aVar2);
                                                                                                                                                                Context u10 = u();
                                                                                                                                                                if (u10 != null) {
                                                                                                                                                                    if (this.f31190t0 != null) {
                                                                                                                                                                        dn.f b9 = i1.b(u10);
                                                                                                                                                                        dn.g gVar = dn.g.f12149c;
                                                                                                                                                                        g.a.b(b9);
                                                                                                                                                                    } else {
                                                                                                                                                                        Intrinsics.k("networkStateObserver");
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                }
                                                                                                                                                                u0 u0Var23 = this.f31193w0;
                                                                                                                                                                if (u0Var23 != null) {
                                                                                                                                                                    if (u0Var23.K || lj.h.c(u0Var23.f29833c0.F())) {
                                                                                                                                                                        u0 u0Var24 = this.f31193w0;
                                                                                                                                                                        if (u0Var24 != null) {
                                                                                                                                                                            u0Var24.K = false;
                                                                                                                                                                            d10 = or.c.d(u0Var24.f29849y.K(), or.c.f26909b, new rk.x(u0Var24));
                                                                                                                                                                            or.a.a(d10, u0Var24.f29715i);
                                                                                                                                                                            u0 u0Var25 = this.f31193w0;
                                                                                                                                                                            if (u0Var25 != null) {
                                                                                                                                                                                u0Var25.f29849y.Y();
                                                                                                                                                                            } else {
                                                                                                                                                                                Intrinsics.k(str);
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                        } else {
                                                                                                                                                                            Intrinsics.k(str);
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                    }
                                                                                                                                                                    u0 u0Var26 = this.f31193w0;
                                                                                                                                                                    if (u0Var26 != null) {
                                                                                                                                                                        xq.b v11 = u0Var26.f29724r.j().v(new y(), mVar3, hVar4);
                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(v11, str4);
                                                                                                                                                                        or.a.a(v11, aVar2);
                                                                                                                                                                        u0 u0Var27 = this.f31193w0;
                                                                                                                                                                        if (u0Var27 != null) {
                                                                                                                                                                            xq.b v12 = u0Var27.f29835f0.r(vq.b.a()).v(new z(), mVar3, hVar4);
                                                                                                                                                                            Intrinsics.checkNotNullExpressionValue(v12, str4);
                                                                                                                                                                            or.a.a(v12, aVar2);
                                                                                                                                                                            u0 u0Var28 = this.f31193w0;
                                                                                                                                                                            if (u0Var28 != null) {
                                                                                                                                                                                String d11 = u0Var28.f29849y.d();
                                                                                                                                                                                Intrinsics.checkNotNullParameter(d11, "<set-?>");
                                                                                                                                                                                u0Var28.f29727v = d11;
                                                                                                                                                                                vt.a.f33658a.a("***Environment: endpoint is " + A0(), new Object[0]);
                                                                                                                                                                                u0 u0Var29 = this.f31193w0;
                                                                                                                                                                                if (u0Var29 != null) {
                                                                                                                                                                                    if (u0Var29.F.V0()) {
                                                                                                                                                                                        wq.j<wk.a> source1 = u0Var29.J.V3("l2");
                                                                                                                                                                                        wq.j<IqChatSetting> source2 = u0Var29.f29722p.y();
                                                                                                                                                                                        Intrinsics.checkNotNullParameter(source1, "source1");
                                                                                                                                                                                        Intrinsics.checkNotNullParameter(source2, "source2");
                                                                                                                                                                                        wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
                                                                                                                                                                                        hr.i0 i0Var = new hr.i0(f10.j());
                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(i0Var, "onErrorComplete(...)");
                                                                                                                                                                                        or.a.a(or.c.h(i0Var, null, null, new rk.c0(u0Var29), 3), u0Var29.f29715i);
                                                                                                                                                                                    } else {
                                                                                                                                                                                        Boolean bool = Boolean.FALSE;
                                                                                                                                                                                        u0Var29.W.s(bool);
                                                                                                                                                                                        u0Var29.X.s(bool);
                                                                                                                                                                                    }
                                                                                                                                                                                    cm cmVar12 = this.B0;
                                                                                                                                                                                    if (cmVar12 != null) {
                                                                                                                                                                                        View view = cmVar12.f15082e;
                                                                                                                                                                                        Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                                                                                                                                                                                        return view;
                                                                                                                                                                                    }
                                                                                                                                                                                    Intrinsics.k(str2);
                                                                                                                                                                                    throw null;
                                                                                                                                                                                }
                                                                                                                                                                                Intrinsics.k(str);
                                                                                                                                                                                throw null;
                                                                                                                                                                            }
                                                                                                                                                                            Intrinsics.k(str);
                                                                                                                                                                            throw null;
                                                                                                                                                                        }
                                                                                                                                                                        Intrinsics.k(str);
                                                                                                                                                                        throw null;
                                                                                                                                                                    }
                                                                                                                                                                    Intrinsics.k(str);
                                                                                                                                                                    throw null;
                                                                                                                                                                }
                                                                                                                                                                Intrinsics.k(str);
                                                                                                                                                                throw null;
                                                                                                                                                            }
                                                                                                                                                            Intrinsics.k("liveStationBannerViewModel");
                                                                                                                                                            throw null;
                                                                                                                                                        }
                                                                                                                                                        Intrinsics.k(str);
                                                                                                                                                        throw null;
                                                                                                                                                    }
                                                                                                                                                    Intrinsics.k("simpleMessageDialogViewModel");
                                                                                                                                                    throw null;
                                                                                                                                                }
                                                                                                                                                Intrinsics.k(str);
                                                                                                                                                throw null;
                                                                                                                                            }
                                                                                                                                            Intrinsics.k(str);
                                                                                                                                            throw null;
                                                                                                                                        }
                                                                                                                                        Intrinsics.k("scanActionMenuViewModel");
                                                                                                                                        throw null;
                                                                                                                                    }
                                                                                                                                    Intrinsics.k(str);
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                                Intrinsics.k(str);
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                            Intrinsics.k(str);
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        Intrinsics.k("bottomNavigationViewModel");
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
                                            Intrinsics.k("doubleClickPreventer");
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

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void O() {
        androidx.appcompat.app.b bVar = this.D0;
        if (bVar != null) {
            bVar.dismiss();
        }
        this.C0.d();
        super.O();
    }

    @Override // androidx.fragment.app.Fragment
    public final void R(boolean z10) {
        if (!z10) {
            i.c f10 = lj.o.f(this);
            cm cmVar = this.B0;
            if (cmVar != null) {
                f10.setSupportActionBar(cmVar.C.H);
            } else {
                Intrinsics.k("binding");
                throw null;
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId != R.id.scan && itemId != R.id.scan_check_in) {
            return false;
        }
        hj.j.t(u0(), "header_menu", "click_menu", "scan", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
        if (lj.o.c(this)) {
            w0().G();
        } else {
            w0().u(sl.a.CAMERA_BARCODE_READER);
        }
        return true;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        androidx.appcompat.app.b bVar = this.D0;
        if (bVar != null) {
            bVar.dismiss();
        }
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void V() {
        super.V();
        C0();
        u0 u0Var = this.f31193w0;
        if (u0Var != null) {
            u0Var.F(u0Var.y());
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void X() {
        this.M = true;
        D0();
        C0();
    }

    @Override // androidx.fragment.app.Fragment
    public final void Y() {
        x0.e cVar;
        this.M = true;
        if (s() instanceof HomeActivity) {
            androidx.fragment.app.v s10 = s();
            Intrinsics.d(s10, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity");
            HomeActivity homeActivity = (HomeActivity) s10;
            homeActivity.F = 0;
            Intrinsics.checkNotNullParameter(homeActivity, "<this>");
            v0.t0.a(homeActivity.getWindow(), true);
            homeActivity.getWindow().setStatusBarColor(-1);
            Window window = homeActivity.getWindow();
            View findViewById = homeActivity.findViewById(R.id.content);
            if (Build.VERSION.SDK_INT >= 30) {
                cVar = new x0.d(window);
            } else {
                cVar = new x0.c(window, findViewById);
            }
            cVar.c(true);
            cVar.b(true);
            ij.g gVar = homeActivity.f10915x;
            if (gVar != null) {
                View view = gVar.F.f15082e;
                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.bottomMargin = 0;
                    view.setLayoutParams(marginLayoutParams);
                    androidx.fragment.app.v s11 = s();
                    Intrinsics.d(s11, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity");
                    HomeActivity homeActivity2 = (HomeActivity) s11;
                    Intrinsics.checkNotNullParameter(homeActivity2, "<this>");
                    homeActivity2.getWindow().clearFlags(512);
                } else {
                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                }
            } else {
                Intrinsics.k("binding");
                throw null;
            }
        }
        G0(false);
    }

    /* JADX WARN: Type inference failed for: r5v4, types: [T, java.util.ArrayList] */
    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        u0 u0Var = this.f31193w0;
        if (u0Var != null) {
            cr.k h10 = or.c.h(a2.p.h(u0Var.C(), "observeOn(...)"), null, null, new h0(), 3);
            xq.a aVar = this.C0;
            or.a.a(h10, aVar);
            cm cmVar = this.B0;
            if (cmVar != null) {
                cmVar.J.C.addOnLayoutChangeListener(new mc.b(this, 1));
                u0 u0Var2 = this.f31193w0;
                if (u0Var2 != null) {
                    PagingAdapter pagingAdapter = new PagingAdapter(new sn.a(u0Var2), false, 20);
                    cm cmVar2 = this.B0;
                    if (cmVar2 != null) {
                        RecyclerView rvFloatingTickers = cmVar2.L;
                        Intrinsics.checkNotNullExpressionValue(rvFloatingTickers, "rvFloatingTickers");
                        pagingAdapter.P(rvFloatingTickers);
                        ms.y yVar = new ms.y();
                        yVar.f23716a = new ArrayList();
                        u0 u0Var3 = this.f31193w0;
                        if (u0Var3 != null) {
                            hr.h0 r10 = u0Var3.f29839k0.r(vq.b.a());
                            i0 i0Var = new i0(yVar, pagingAdapter);
                            a.m mVar = ar.a.f6230e;
                            a.h hVar = ar.a.f6228c;
                            xq.b v4 = r10.v(i0Var, mVar, hVar);
                            Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                            or.a.a(v4, aVar);
                            u0 u0Var4 = this.f31193w0;
                            if (u0Var4 != null) {
                                xq.b v10 = u0Var4.f29846r0.r(vq.b.a()).v(new j0(yVar, pagingAdapter), mVar, hVar);
                                Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                                or.a.a(v10, aVar);
                                rk.d dVar = this.f31194x0;
                                if (dVar != null) {
                                    hr.h0 r11 = dVar.f29748t.r(vq.b.a());
                                    Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                    or.a.a(or.c.h(r11, null, null, new k0(), 3), aVar);
                                    u0 u0Var5 = this.f31193w0;
                                    if (u0Var5 != null) {
                                        or.a.a(or.c.h(u0Var5.f29849y.o4(), null, null, new rk.y(u0Var5), 3), u0Var5.f29715i);
                                        return;
                                    } else {
                                        Intrinsics.k("viewModel");
                                        throw null;
                                    }
                                }
                                Intrinsics.k("bottomNavigationViewModel");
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
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // wn.a, jj.je0
    public final boolean b() {
        return false;
    }

    @Override // wn.a, jj.je0
    public final boolean e() {
        return false;
    }

    @Override // wn.a
    @NotNull
    public final String v0() {
        return "Home";
    }

    @Override // wn.a
    public final void y0() {
        rk.d dVar = this.f31194x0;
        if (dVar != null) {
            dVar.s();
            hj.j.t(u0(), "header_menu", "click_cart", "home", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }
}
