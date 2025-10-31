package ln;

import an.a0;
import an.i1;
import an.o1;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a1;
import androidx.fragment.app.h0;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import ar.a;
import com.google.android.material.tabs.TabLayout;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.sg.catalogue.R;
import ek.p;
import ek.t;
import gk.o;
import hr.w0;
import ij.ql;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import jj.je0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import org.jetbrains.annotations.NotNull;
import sn.w;
import vt.a;
import zr.b0;

/* compiled from: ChildCategoryFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class c extends Fragment implements ie0, je0 {

    /* renamed from: v0, reason: collision with root package name */
    public static final /* synthetic */ int f22594v0 = 0;

    /* renamed from: f0, reason: collision with root package name */
    public r0.b f22595f0;
    public fn.a g0;

    /* renamed from: h0, reason: collision with root package name */
    public i1 f22596h0;

    /* renamed from: i0, reason: collision with root package name */
    public hj.a f22597i0;

    /* renamed from: j0, reason: collision with root package name */
    public k7.b f22598j0;

    /* renamed from: k0, reason: collision with root package name */
    public a0 f22599k0;

    /* renamed from: l0, reason: collision with root package name */
    public ak.d f22600l0;

    /* renamed from: m0, reason: collision with root package name */
    public rk.d f22601m0;

    /* renamed from: n0, reason: collision with root package name */
    public ql f22602n0;

    /* renamed from: o0, reason: collision with root package name */
    @NotNull
    public final xq.a f22603o0 = new xq.a();

    /* renamed from: p0, reason: collision with root package name */
    @NotNull
    public final yr.d f22604p0 = yr.e.a(new a());

    /* renamed from: q0, reason: collision with root package name */
    @NotNull
    public final yr.d f22605q0 = yr.e.a(new m());

    /* renamed from: r0, reason: collision with root package name */
    @NotNull
    public final yr.d f22606r0 = yr.e.a(new b());

    /* renamed from: s0, reason: collision with root package name */
    @NotNull
    public final ArrayList f22607s0 = new ArrayList();

    /* renamed from: t0, reason: collision with root package name */
    @NotNull
    public final xq.a f22608t0 = new xq.a();

    /* renamed from: u0, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f22609u0 = androidx.activity.b.l("create(...)");

    /* compiled from: ChildCategoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ms.j implements Function0<String> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle = c.this.f3302i;
            if (bundle != null) {
                return bundle.getString("arg_gender_key");
            }
            return null;
        }
    }

    /* compiled from: ChildCategoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<Integer> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            Bundle bundle = c.this.f3302i;
            if (bundle != null) {
                return Integer.valueOf(bundle.getInt("arg_gender_position"));
            }
            return null;
        }
    }

    /* compiled from: ChildCategoryFragment.kt */
    /* renamed from: ln.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0299c<T> implements yq.e {
        public C0299c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            ql qlVar = c.this.f22602n0;
            if (qlVar != null) {
                qlVar.E.setUserInputEnabled(true);
            } else {
                Intrinsics.k("binding");
                throw null;
            }
        }
    }

    /* compiled from: ChildCategoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f22613a = new d();

        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable throwable = th2;
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            a.C0488a c0488a = vt.a.f33658a;
            throwable.printStackTrace();
            Unit unit = Unit.f21786a;
            c0488a.a("ChildCategoryFragment openDestination: " + unit, new Object[0]);
            return unit;
        }
    }

    /* compiled from: ChildCategoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<t, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(t tVar) {
            t tVar2 = tVar;
            Intrinsics.c(tVar2);
            int i10 = c.f22594v0;
            c cVar = c.this;
            cVar.getClass();
            if (tVar2 instanceof ek.c) {
                fn.a aVar = cVar.g0;
                if (aVar != null) {
                    v f02 = cVar.f0();
                    Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
                    a0 a0Var = cVar.f22599k0;
                    if (a0Var != null) {
                        k7.b bVar = cVar.f22598j0;
                        if (bVar != null) {
                            ek.c cVar2 = (ek.c) tVar2;
                            an.m mVar = new an.m(new ln.i(aVar, f02, a0Var, bVar, cVar2.f13028d));
                            Uri parse = Uri.parse(cVar2.f13029e);
                            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                            mVar.a(parse);
                        } else {
                            Intrinsics.k("endpoint");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("featureFlagsConfiguration");
                        throw null;
                    }
                } else {
                    Intrinsics.k("navigator");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ChildCategoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<o1, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            c cVar = c.this;
            if (cVar.s() instanceof HomeActivity) {
                v s10 = cVar.s();
                Intrinsics.d(s10, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity");
                ((HomeActivity) s10).y().f29749v.c(o1.f1589a);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ChildCategoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<o, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o oVar) {
            String str;
            o oVar2 = oVar;
            c cVar = c.this;
            if (((Boolean) cVar.f22605q0.getValue()).booleanValue()) {
                hj.a aVar = cVar.f22597i0;
                if (aVar != null) {
                    oVar2.getClass();
                    hj.a.b(aVar, "Search", "Click_Category", "Category", 0L, null, null, null, null, null, null, null, null, null, null, 129016);
                } else {
                    Intrinsics.k("analyticsManager");
                    throw null;
                }
            }
            Context u = cVar.u();
            if (u != null) {
                oVar2.getClass();
                str = u.getString(R.string.text_app_search_tab_category_all, null);
            } else {
                str = null;
            }
            fn.a aVar2 = cVar.g0;
            if (aVar2 != null) {
                im.e eVar = im.e.Category;
                oVar2.getClass();
                aVar2.B(0, 0, eVar, null, null, null, null, str, null);
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: ChildCategoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<TabLayout.g, Unit> {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(TabLayout.g gVar) {
            int i10;
            TabLayout.g it = gVar;
            Intrinsics.checkNotNullParameter(it, "it");
            c cVar = c.this;
            ak.d dVar = cVar.f22600l0;
            if (dVar != null) {
                int i11 = it.f9524e;
                ak.d.G = i11;
                dVar.f1148p.B5(i11);
                dVar.u.c(Integer.valueOf(i11));
                hj.j.t(dVar.f1149q, "cms", "click_cms_content", null, null, null, null, null, null, null, null, null, null, "l2", null, null, null, null, "screen_view", "/app/" + dVar.F[i11], 253948);
                int i12 = it.f9524e;
                ql qlVar = cVar.f22602n0;
                if (qlVar != null) {
                    ViewPager2 viewPager2 = qlVar.E;
                    RecyclerView.f adapter = viewPager2.getAdapter();
                    if (adapter != null) {
                        i10 = adapter.m();
                    } else {
                        i10 = 0;
                    }
                    if (i10 > i12 && viewPager2.getCurrentItem() != i12) {
                        viewPager2.c(i12, false);
                    }
                    return Unit.f21786a;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: ChildCategoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function1<o1, Unit> {
        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            rk.d dVar = c.this.f22601m0;
            if (dVar != null) {
                dVar.f29749v.c(o1.f1589a);
                return Unit.f21786a;
            }
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    /* compiled from: ChildCategoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function1<gk.n, Unit> {

        /* compiled from: ChildCategoryFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f22620a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.ACCESS_RESTRICTION.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f22620a = iArr;
            }
        }

        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            int i10;
            h0 h0Var;
            a1 a1Var;
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            o.a aVar = it.h;
            if (aVar == null) {
                i10 = -1;
            } else {
                i10 = a.f22620a[aVar.ordinal()];
            }
            boolean z10 = true;
            c fragment = c.this;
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
                        ak.d dVar = fragment.f22600l0;
                        if (dVar != null) {
                            String message = dVar.f1148p.a();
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
                            h0Var.c0("positive_listener", a1Var, new a1.d(new ln.d(fragment), 7));
                            bundle.putInt("positive_label", R.string.text_ok);
                            e9.a aVar2 = new e9.a();
                            aVar2.k0(bundle);
                            aVar2.z0(fragment.t(), "");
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
            } else {
                ql qlVar = fragment.f22602n0;
                if (qlVar != null) {
                    View view = qlVar.f15082e;
                    Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                    ak.d dVar2 = fragment.f22600l0;
                    if (dVar2 != null) {
                        i1 i1Var = fragment.f22596h0;
                        if (i1Var != null) {
                            lj.o.i(fragment, it, view, dVar2, i1Var, 0, true, 16);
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
    }

    /* compiled from: ChildCategoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k<T> implements yq.e {
        public k() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:35:0x009b, code lost:
        
            if ((!r2.isEmpty()) == true) goto L40;
         */
        @Override // yq.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void accept(Object obj) {
            int i10;
            List<ek.n> items;
            boolean z10;
            ek.m mVar;
            c cVar = c.this;
            ArrayList arrayList = cVar.f22607s0;
            arrayList.clear();
            for (int i11 = 0; i11 < 4; i11++) {
                arrayList.add(new ln.b());
            }
            ql qlVar = cVar.f22602n0;
            if (qlVar != null) {
                RecyclerView.f adapter = qlVar.E.getAdapter();
                if (adapter != null) {
                    adapter.p();
                }
                ak.d dVar = cVar.f22600l0;
                if (dVar != null) {
                    Pair<ek.m, Integer> F = dVar.E.F();
                    if (F != null) {
                        i10 = F.f21785b.intValue();
                    } else {
                        i10 = 0;
                    }
                    ql qlVar2 = cVar.f22602n0;
                    if (qlVar2 != null) {
                        qlVar2.E.c(i10, false);
                        Iterator it = arrayList.iterator();
                        int i12 = 0;
                        while (it.hasNext()) {
                            Object next = it.next();
                            int i13 = i12 + 1;
                            if (i12 >= 0) {
                                ln.b bVar = (ln.b) next;
                                ak.d dVar2 = cVar.f22600l0;
                                if (dVar2 != null) {
                                    Pair<ek.m, Integer> F2 = dVar2.E.F();
                                    if (F2 != null && (mVar = F2.f21784a) != null) {
                                        p pVar = mVar.f13130a.get(Integer.valueOf(i12));
                                        if (pVar == null) {
                                            pVar = new p(b0.f39229a);
                                        }
                                        items = pVar.f13174a;
                                    } else {
                                        items = null;
                                    }
                                    if (items != null) {
                                        z10 = true;
                                    }
                                    z10 = false;
                                    if (z10) {
                                        bVar.getClass();
                                        Intrinsics.checkNotNullParameter(items, "items");
                                        if (bVar.f22585i0 != null) {
                                            bVar.s0(items);
                                        }
                                        bVar.f22589m0 = items;
                                    }
                                    i12 = i13;
                                } else {
                                    Intrinsics.k("viewModel");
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
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    /* compiled from: ChildCategoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l<T> implements yq.e {
        public l() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            ql qlVar = c.this.f22602n0;
            if (qlVar != null) {
                qlVar.E.setUserInputEnabled(false);
            } else {
                Intrinsics.k("binding");
                throw null;
            }
        }
    }

    /* compiled from: ChildCategoryFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m extends ms.j implements Function0<Boolean> {
        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z10;
            Bundle bundle = c.this.f3302i;
            if (bundle != null) {
                z10 = bundle.getBoolean("arg_should_send_event");
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f22595f0;
        if (bVar != null) {
            this.f22600l0 = (ak.d) new r0(this, bVar).a(ak.d.class);
            r0.b bVar2 = this.f22595f0;
            if (bVar2 != null) {
                v f02 = f0();
                this.f22601m0 = (rk.d) a2.p.e(f02, "requireActivity(...)", f02, bVar2, rk.d.class);
                return;
            } else {
                Intrinsics.k("viewModelFactory");
                throw null;
            }
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = ql.G;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        ql qlVar = (ql) h1.v.Y(inflater, R.layout.fragment_child_category, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(qlVar, "inflate(...)");
        this.f22602n0 = qlVar;
        if (qlVar != null) {
            ak.d dVar = this.f22600l0;
            if (dVar != null) {
                qlVar.n0(dVar);
                ql qlVar2 = this.f22602n0;
                if (qlVar2 != null) {
                    View view = qlVar2.f15082e;
                    Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                    return view;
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

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f22603o0.d();
        this.f22608t0.d();
        ak.d dVar = this.f22600l0;
        if (dVar != null) {
            dVar.y(ak.d.G);
            rk.d dVar2 = this.f22601m0;
            if (dVar2 != null) {
                dVar2.B.c(Integer.valueOf(ak.d.G));
                rk.d dVar3 = this.f22601m0;
                if (dVar3 != null) {
                    dVar3.D = ak.d.G;
                    this.M = true;
                    return;
                } else {
                    Intrinsics.k("bottomNavigationViewModel");
                    throw null;
                }
            }
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Integer valueOf;
        TabLayout.g gVar;
        Integer num;
        Intrinsics.checkNotNullParameter(view, "view");
        ak.d dVar = this.f22600l0;
        if (dVar != null) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            hr.j i10 = dVar.A.i(300L, timeUnit);
            kr.f fVar = sr.a.f31337c;
            hr.h0 r10 = i10.x(fVar).r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            cr.k h10 = or.c.h(r10, null, null, new f(), 3);
            xq.a aVar = this.f22603o0;
            or.a.a(h10, aVar);
            ak.d dVar2 = this.f22600l0;
            if (dVar2 != null) {
                hr.h0 r11 = dVar2.f1152t.h(200L, timeUnit).x(fVar).r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                or.a.a(or.c.h(r11, null, null, new g(), 3), aVar);
                ql qlVar = this.f22602n0;
                if (qlVar != null) {
                    TabLayout tabLayout = qlVar.C;
                    tabLayout.j();
                    ak.d dVar3 = this.f22600l0;
                    if (dVar3 != null) {
                        Integer[] numArr = dVar3.F;
                        ArrayList arrayList = new ArrayList(numArr.length);
                        int length = numArr.length;
                        int i11 = 0;
                        int i12 = 0;
                        while (i11 < length) {
                            int i13 = i12 + 1;
                            int intValue = numArr[i11].intValue();
                            TabLayout.g h11 = tabLayout.h();
                            String obj = tabLayout.getResources().getText(intValue).toString();
                            Locale locale = Locale.ROOT;
                            String upperCase = obj.toUpperCase(locale);
                            Integer[] numArr2 = numArr;
                            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                            h11.f9523d = upperCase;
                            TabLayout.i iVar = h11.f9527i;
                            if (iVar != null) {
                                iVar.e();
                            }
                            String upperCase2 = tabLayout.getResources().getText(intValue).toString().toUpperCase(locale);
                            Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                            h11.b(upperCase2);
                            h11.f9520a = Integer.valueOf(i12);
                            tabLayout.a(h11, tabLayout.f9493b.isEmpty());
                            arrayList.add(Unit.f21786a);
                            i11++;
                            numArr = numArr2;
                            i12 = i13;
                        }
                        yr.d dVar4 = this.f22606r0;
                        if (((Integer) dVar4.getValue()) != null && ((num = (Integer) dVar4.getValue()) == null || num.intValue() != 0)) {
                            valueOf = (Integer) dVar4.getValue();
                        } else {
                            rk.d dVar5 = this.f22601m0;
                            if (dVar5 != null) {
                                valueOf = Integer.valueOf(dVar5.D);
                            } else {
                                Intrinsics.k("bottomNavigationViewModel");
                                throw null;
                            }
                        }
                        if (valueOf != null) {
                            ak.d.G = valueOf.intValue();
                        }
                        if (valueOf != null) {
                            int intValue2 = valueOf.intValue();
                            ql qlVar2 = this.f22602n0;
                            if (qlVar2 != null) {
                                gVar = qlVar2.C.g(intValue2);
                            } else {
                                Intrinsics.k("binding");
                                throw null;
                            }
                        } else {
                            gVar = null;
                        }
                        if (gVar != null) {
                            gVar.a();
                        }
                        ql qlVar3 = this.f22602n0;
                        if (qlVar3 != null) {
                            ViewPager2 viewPager2 = qlVar3.E;
                            if (viewPager2.getAdapter() == null) {
                                viewPager2.setAdapter(new w(this.f22607s0, this));
                                viewPager2.a(new ln.e(qlVar3));
                                ak.d dVar6 = this.f22600l0;
                                if (dVar6 != null) {
                                    viewPager2.setOffscreenPageLimit(dVar6.F.length);
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            }
                            ql qlVar4 = this.f22602n0;
                            if (qlVar4 != null) {
                                TabLayout genderTab = qlVar4.C;
                                Intrinsics.checkNotNullExpressionValue(genderTab, "genderTab");
                                s0.b(genderTab, new h());
                                hr.h0 r12 = this.f22609u0.r(vq.b.a());
                                TimeUnit timeUnit2 = TimeUnit.MILLISECONDS;
                                w0 y10 = r12.y(400L, timeUnit2);
                                Intrinsics.checkNotNullExpressionValue(y10, "throttleFirst(...)");
                                or.a.a(or.c.h(y10, null, null, new i(), 3), aVar);
                                ak.d dVar7 = this.f22600l0;
                                if (dVar7 != null) {
                                    or.a.a(or.c.h(a0.a.h(dVar7.s(), "observeOn(...)"), null, null, new j(), 3), aVar);
                                    ak.d dVar8 = this.f22600l0;
                                    if (dVar8 != null) {
                                        hr.h0 r13 = dVar8.E.r(vq.b.a());
                                        k kVar = new k();
                                        a.m mVar = ar.a.f6230e;
                                        a.h hVar = ar.a.f6228c;
                                        xq.b v4 = r13.v(kVar, mVar, hVar);
                                        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                        or.a.a(v4, aVar);
                                        ak.d dVar9 = this.f22600l0;
                                        if (dVar9 != null) {
                                            xq.b v10 = dVar9.f1156y.r(vq.b.a()).v(new l(), mVar, hVar);
                                            Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                                            or.a.a(v10, aVar);
                                            ak.d dVar10 = this.f22600l0;
                                            if (dVar10 != null) {
                                                xq.b v11 = dVar10.f1157z.r(vq.b.a()).v(new C0299c(), mVar, hVar);
                                                Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
                                                or.a.a(v11, aVar);
                                                long integer = x().getInteger(R.integer.delay_ripple);
                                                ak.d dVar11 = this.f22600l0;
                                                if (dVar11 != null) {
                                                    or.a.a(or.c.h(a0.a.g(dVar11.C.y(400L, timeUnit2).i(integer, timeUnit2), "observeOn(...)"), d.f22613a, null, new e(), 2), this.f22608t0);
                                                    ak.d dVar12 = this.f22600l0;
                                                    if (dVar12 != null) {
                                                        dm.b bVar = dVar12.f1148p;
                                                        wq.j f10 = wq.j.f(bVar.T1(), bVar.g0(), fe.b.f13767a);
                                                        Intrinsics.checkNotNullExpressionValue(f10, "combineLatest(...)");
                                                        or.a.a(or.c.h(f10, null, null, new ak.i(dVar12), 3), dVar12.f29715i);
                                                        ak.d dVar13 = this.f22600l0;
                                                        if (dVar13 != null) {
                                                            String str = (String) this.f22604p0.getValue();
                                                            dm.b bVar2 = dVar13.f1148p;
                                                            bVar2.A0();
                                                            bVar2.v0();
                                                            ak.h hVar2 = new ak.h(str, dVar13);
                                                            wq.j<em.j> source1 = bVar2.b0();
                                                            wq.j<Integer> source2 = bVar2.u().l();
                                                            Intrinsics.checkNotNullExpressionValue(source2, "toObservable(...)");
                                                            wq.j<Integer> source3 = bVar2.g0();
                                                            Intrinsics.checkNotNullParameter(source1, "source1");
                                                            Intrinsics.checkNotNullParameter(source2, "source2");
                                                            Intrinsics.checkNotNullParameter(source3, "source3");
                                                            wq.j e10 = wq.j.e(source1, source2, source3, mp.t.f23569n0);
                                                            Intrinsics.checkNotNullExpressionValue(e10, "Observable.combineLatest… -> Triple(t1, t2, t3) })");
                                                            e10.getClass();
                                                            hr.o oVar = new hr.o(e10);
                                                            wq.o oVar2 = dVar13.f1151s;
                                                            Objects.requireNonNull(oVar2, "scheduler is null");
                                                            fr.e c10 = new fr.h(oVar, oVar2).c(dVar13.f1150r);
                                                            Intrinsics.checkNotNullExpressionValue(c10, "observeOn(...)");
                                                            or.a.a(or.c.i(c10, new ak.e(dVar13, hVar2)), dVar13.f29715i);
                                                            ak.d dVar14 = this.f22600l0;
                                                            if (dVar14 != null) {
                                                                dm.b bVar3 = dVar14.f1148p;
                                                                hr.h0 r14 = bVar3.N().j().r(dVar14.f1150r);
                                                                Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                                                or.a.a(or.c.h(r14, new ak.j(dVar14), null, new ak.k(dVar14), 2), dVar14.f29715i);
                                                                bVar3.x();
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
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // jj.je0
    public final boolean b() {
        return false;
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
}
