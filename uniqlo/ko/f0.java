package ko;

import an.i1;
import an.o1;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.uniqlo.sg.catalogue.R;
import hr.w0;
import ij.ao;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import ko.d0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.s0;
import org.jetbrains.annotations.NotNull;
import zl.g3;
import zl.k3;
import zl.r2;

/* compiled from: RankingListTabFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class f0 extends wn.a {

    @NotNull
    public static final a E0;
    public static final /* synthetic */ ts.h<Object>[] F0;

    /* renamed from: s0, reason: collision with root package name */
    public i1 f21558s0;

    /* renamed from: u0, reason: collision with root package name */
    public r2 f21560u0;

    /* renamed from: v0, reason: collision with root package name */
    public k3 f21561v0;

    /* renamed from: t0, reason: collision with root package name */
    @NotNull
    public final an.i f21559t0 = an.j.a(this);

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f21562w0 = androidx.activity.b.l("create(...)");

    /* renamed from: x0, reason: collision with root package name */
    @NotNull
    public final xq.a f21563x0 = new xq.a();

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public final an.d0 f21564y0 = new an.d0("arg_store_id", null);

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final an.d0 f21565z0 = new an.d0("arg_gender", null);

    @NotNull
    public final an.d0 A0 = new an.d0("screenType", null);

    @NotNull
    public final an.d0 B0 = new an.d0("screenTitle", null);

    @NotNull
    public final yr.d C0 = yr.e.a(new c());

    @NotNull
    public final yr.d D0 = yr.e.a(new d());

    /* compiled from: RankingListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: RankingListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends androidx.fragment.app.q0 {

        /* renamed from: j, reason: collision with root package name */
        @NotNull
        public final List<g3.a> f21566j;

        /* renamed from: k, reason: collision with root package name */
        public final String f21567k;

        /* renamed from: l, reason: collision with root package name */
        public final Boolean f21568l;

        /* renamed from: m, reason: collision with root package name */
        @NotNull
        public final String f21569m;

        /* renamed from: n, reason: collision with root package name */
        public final Boolean f21570n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(@NotNull androidx.fragment.app.h0 fm2, @NotNull List<g3.a> tabItems, String str, Boolean bool, @NotNull String screenType, @NotNull Context context, Boolean bool2) {
            super(fm2, 1);
            Intrinsics.checkNotNullParameter(fm2, "fm");
            Intrinsics.checkNotNullParameter(tabItems, "tabItems");
            Intrinsics.checkNotNullParameter(screenType, "screenType");
            Intrinsics.checkNotNullParameter(context, "context");
            this.f21566j = tabItems;
            this.f21567k = str;
            this.f21568l = bool;
            this.f21569m = screenType;
            this.f21570n = bool2;
        }

        @Override // c5.a
        public final int c() {
            return this.f21566j.size();
        }

        @Override // c5.a
        @NotNull
        public final CharSequence e(int i10) {
            return this.f21566j.get(i10).f38638b;
        }

        @Override // androidx.fragment.app.q0
        @NotNull
        public final Fragment m(int i10) {
            g3.a aVar = this.f21566j.get(i10);
            d0.a aVar2 = d0.f21515s0;
            String str = aVar.f38644p;
            aVar2.getClass();
            String screenType = this.f21569m;
            Intrinsics.checkNotNullParameter(screenType, "screenType");
            d0 d0Var = new d0();
            Bundle bundle = new Bundle();
            bundle.putString("gender", str);
            bundle.putString("storeId", this.f21567k);
            Boolean bool = this.f21568l;
            if (bool != null) {
                bundle.putBoolean("isDiscountFiler", bool.booleanValue());
            }
            bundle.putString("screenType", screenType);
            Boolean bool2 = this.f21570n;
            if (bool2 != null) {
                bundle.putBoolean("isLimitedOffer", bool2.booleanValue());
            }
            d0Var.k0(bundle);
            return d0Var;
        }
    }

    /* compiled from: RankingListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function0<Boolean> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return lj.o.a(f0.this, "isDiscountFiler");
        }
    }

    /* compiled from: RankingListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function0<Boolean> {
        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return lj.o.a(f0.this, "isLimitedOffer");
        }
    }

    /* compiled from: RankingListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<o1, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            f0.this.f0().onBackPressed();
            return Unit.f21786a;
        }
    }

    /* compiled from: RankingListTabFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<g3, Unit> {
        public f() {
            super(1);
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x0044, code lost:
        
            if (r3 != null) goto L12;
         */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(g3 g3Var) {
            String str;
            g3 g3Var2 = g3Var;
            Intrinsics.c(g3Var2);
            a aVar = f0.E0;
            f0 f0Var = f0.this;
            ao z02 = f0Var.z0();
            ts.h<?>[] hVarArr = f0.F0;
            String str2 = (String) f0Var.B0.a(f0Var, hVarArr[4]);
            if (str2 != null) {
                String lowerCase = str2.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                if (lowerCase != null) {
                    List L = kotlin.text.r.L(lowerCase, new String[]{" "});
                    if (L != null) {
                        str = zr.z.z(L, " ", null, null, g0.f21578a, 30);
                    }
                }
            }
            str = "";
            z02.E.setText(str);
            ao z03 = f0Var.z0();
            androidx.fragment.app.h0 t7 = f0Var.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            List<g3.a> list = g3Var2.f38635c;
            String str3 = (String) f0Var.f21564y0.a(f0Var, hVarArr[1]);
            Boolean bool = (Boolean) f0Var.C0.getValue();
            String str4 = (String) f0Var.A0.a(f0Var, hVarArr[3]);
            if (str4 == null) {
                str4 = "screen_home_best_ranking";
            }
            Context g0 = f0Var.g0();
            Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
            z03.G.setAdapter(new b(t7, list, str3, bool, str4, g0, (Boolean) f0Var.D0.getValue()));
            ao z04 = f0Var.z0();
            List<g3.a> list2 = g3Var2.f38635c;
            z04.G.setOffscreenPageLimit(list2.size());
            ao z05 = f0Var.z0();
            z05.D.setupWithViewPager(f0Var.z0().G);
            TabLayout tab = f0Var.z0().D;
            Intrinsics.checkNotNullExpressionValue(tab, "tab");
            s0.b(tab, new h0(f0Var));
            List<g3.a> list3 = list2;
            int i10 = 0;
            for (Object obj : list3) {
                int i11 = i10 + 1;
                if (i10 >= 0) {
                    g3.a aVar2 = (g3.a) obj;
                    ts.h<?> hVar = f0.F0[2];
                    an.d0 d0Var = f0Var.f21565z0;
                    if (lj.o0.f((String) d0Var.a(f0Var, hVar))) {
                        ao z06 = f0Var.z0();
                        ArrayList arrayList = new ArrayList(zr.q.i(list3));
                        Iterator<T> it = list3.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((g3.a) it.next()).f38644p);
                        }
                        TabLayout.g g4 = z06.D.g(arrayList.indexOf((String) d0Var.a(f0Var, f0.F0[2])));
                        if (g4 != null) {
                            g4.a();
                        }
                    } else {
                        int i12 = aVar2.f38637a;
                        Integer num = g3Var2.f38636d;
                        if (num != null && i12 == num.intValue()) {
                            TabLayout.g g10 = f0Var.z0().D.g(i10);
                            if (g10 != null) {
                                g10.a();
                            }
                            String str5 = list2.get(i10).f38638b;
                            hj.j u02 = f0Var.u0();
                            Locale ROOT = Locale.ROOT;
                            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
                            String lowerCase2 = str5.toLowerCase(ROOT);
                            Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                            u02.g(f0Var, lowerCase2);
                        }
                    }
                    i10 = i11;
                } else {
                    zr.p.h();
                    throw null;
                }
            }
            ViewPager viewPager = f0Var.z0().G;
            Intrinsics.checkNotNullExpressionValue(viewPager, "viewPager");
            lj.b.t(viewPager, new i0(f0Var));
            k3 k3Var = f0Var.f21561v0;
            if (k3Var != null) {
                hr.h0 r10 = k3Var.G().r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                or.a.a(or.c.h(r10, null, null, new j0(f0Var), 3), f0Var.f21563x0);
                return Unit.f21786a;
            }
            Intrinsics.k("tabListVm");
            throw null;
        }
    }

    static {
        ms.l lVar = new ms.l(f0.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentRankingListTabBinding;");
        ms.z.f23717a.getClass();
        F0 = new ts.h[]{lVar, new ms.r(f0.class, "storeId", "getStoreId()Ljava/lang/String;"), new ms.r(f0.class, "gender", "getGender()Ljava/lang/String;"), new ms.r(f0.class, "screenType", "getScreenType()Ljava/lang/String;"), new ms.r(f0.class, "screenTitle", "getScreenTitle()Ljava/lang/String;")};
        E0 = new a();
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        this.f21560u0 = (r2) new r0(this, x0()).a(r2.class);
        this.f21561v0 = (k3) new r0(this, x0()).a(k3.class);
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = ao.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        ao aoVar = (ao) h1.v.Y(inflater, R.layout.fragment_ranking_list_tab, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(aoVar, "inflate(...)");
        this.f21559t0.b(this, F0[0], aoVar);
        return z0().f15082e;
    }

    @Override // wn.a, androidx.fragment.app.Fragment
    public final void O() {
        this.f21563x0.d();
        super.O();
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            this.f21562w0.c(o1.f1589a);
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        lj.o.f(this).setSupportActionBar(z0().F);
        z0().F.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
        w0 y10 = this.f21562w0.r(vq.b.a()).y(400L, TimeUnit.MILLISECONDS);
        Intrinsics.checkNotNullExpressionValue(y10, "throttleFirst(...)");
        cr.k h = or.c.h(y10, null, null, new e(), 3);
        xq.a aVar = this.f21563x0;
        or.a.a(h, aVar);
        r2 r2Var = this.f21560u0;
        if (r2Var != null) {
            hr.h0 r10 = r2Var.f38913q.r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            or.a.a(or.c.h(r10, null, null, new f(), 3), aVar);
            r2 r2Var2 = this.f21560u0;
            if (r2Var2 != null) {
                r2Var2.j(null, null, null, null, null);
                return;
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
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
        return "ProductRanking";
    }

    @Override // wn.a
    public final void y0() {
        hj.j.t(u0(), "header_menu", "click_cart", "sales_ranking", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
    }

    public final ao z0() {
        return (ao) this.f21559t0.a(this, F0[0]);
    }
}
