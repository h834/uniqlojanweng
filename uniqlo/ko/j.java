package ko;

import am.e;
import an.i1;
import an.k;
import an.o1;
import an.s1;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import ar.a;
import com.fastretailing.design.paging.PagingAdapter;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.sg.catalogue.R;
import dn.g;
import ek.j1;
import fo.g2;
import fo.t2;
import hj.d;
import ij.ew;
import ij.lt;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import ko.f;
import ko.j;
import ko.t;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import qn.a;
import qo.h1;
import ro.a;
import w7.v;
import zl.c;
import zl.f3;
import zl.k3;
import zl.m1;
import zl.r3;
import zl.s3;
import zl.t3;
import zl.v3;
import zl.w3;
import zl.x3;
import zl.y1;
import zl.y3;
import zl.z3;

/* compiled from: ProductListFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class j extends Fragment implements ie0 {

    /* renamed from: h1, reason: collision with root package name */
    @NotNull
    public static final b f21586h1;

    /* renamed from: i1, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f21587i1;
    public im.e A0;
    public mo.e0 Z0;

    /* renamed from: a1, reason: collision with root package name */
    public ko.o f21588a1;

    /* renamed from: b1, reason: collision with root package name */
    public int f21589b1;

    /* renamed from: c1, reason: collision with root package name */
    public int f21590c1;

    /* renamed from: d1, reason: collision with root package name */
    public int f21591d1;

    /* renamed from: e1, reason: collision with root package name */
    public lo.b f21592e1;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f21593f0;

    /* renamed from: f1, reason: collision with root package name */
    public ek.f f21594f1;
    public r0.b g0;

    /* renamed from: g1, reason: collision with root package name */
    public boolean f21595g1;

    /* renamed from: h0, reason: collision with root package name */
    public hj.a f21596h0;

    /* renamed from: i0, reason: collision with root package name */
    public hj.j f21597i0;

    /* renamed from: j0, reason: collision with root package name */
    public an.r f21598j0;

    /* renamed from: k0, reason: collision with root package name */
    public q8.a1 f21599k0;

    /* renamed from: l0, reason: collision with root package name */
    public s1 f21600l0;

    /* renamed from: m0, reason: collision with root package name */
    public k7.b f21601m0;

    /* renamed from: n0, reason: collision with root package name */
    public an.a0 f21602n0;

    /* renamed from: o0, reason: collision with root package name */
    public OkHttpClient f21603o0;

    /* renamed from: p0, reason: collision with root package name */
    public i1 f21604p0;

    /* renamed from: q0, reason: collision with root package name */
    public m1 f21605q0;

    /* renamed from: r0, reason: collision with root package name */
    public k3 f21606r0;

    /* renamed from: s0, reason: collision with root package name */
    public zl.c f21607s0;

    /* renamed from: t0, reason: collision with root package name */
    public rk.d f21608t0;

    /* renamed from: u0, reason: collision with root package name */
    public um.z f21609u0;

    /* renamed from: v0, reason: collision with root package name */
    public List<e.a> f21610v0;

    /* renamed from: z0, reason: collision with root package name */
    public Integer f21614z0;

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public final xq.a f21611w0 = new xq.a();

    /* renamed from: x0, reason: collision with root package name */
    @NotNull
    public final an.i f21612x0 = an.j.a(this);

    /* renamed from: y0, reason: collision with root package name */
    @NotNull
    public c f21613y0 = c.Other;

    @NotNull
    public final yr.d B0 = yr.e.a(new f1());

    @NotNull
    public final yr.d C0 = yr.e.a(new l());

    @NotNull
    public final yr.d D0 = yr.e.a(new g());

    @NotNull
    public final yr.d E0 = yr.e.a(new f());

    @NotNull
    public final yr.d F0 = yr.e.a(new h());

    @NotNull
    public final yr.d G0 = yr.e.a(new e());

    @NotNull
    public final yr.d H0 = yr.e.a(new y0());

    @NotNull
    public final an.d0 I0 = new an.d0("store_selection_scenario", y8.c.O2O);

    @NotNull
    public final yr.d J0 = yr.e.a(new b1());

    @NotNull
    public final yr.d K0 = yr.e.a(new C0277j());

    @NotNull
    public final yr.d L0 = yr.e.a(new a1());

    @NotNull
    public final yr.d M0 = yr.e.a(new p());

    @NotNull
    public final an.d0 N0 = new an.d0("storeId", null);

    @NotNull
    public final an.d0 O0 = new an.d0("title", null);

    @NotNull
    public final an.d0 P0 = new an.d0("gender", null);

    @NotNull
    public final yr.d Q0 = yr.e.a(new i());

    @NotNull
    public final yr.d R0 = yr.e.a(new k());

    @NotNull
    public final yr.d S0 = yr.e.a(new d1());

    @NotNull
    public final yr.d T0 = yr.e.a(new e1());

    @NotNull
    public final yr.d U0 = yr.e.a(new z0());

    @NotNull
    public final yr.d V0 = yr.e.a(new m());

    @NotNull
    public final yr.d W0 = yr.e.a(new c1());

    @NotNull
    public final yr.d X0 = yr.e.a(new o());

    @NotNull
    public final yr.d Y0 = yr.e.a(new n());

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a extends RecyclerView.h {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final RecyclerView f21615a;

        public a(@NotNull RecyclerView recyclerView) {
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            this.f21615a = recyclerView;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void d(int i10, int i11) {
            if (i10 == 0) {
                this.f21615a.e0(0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void e(int i10, int i11) {
            if (i10 == 0 || i11 == 0) {
                this.f21615a.e0(0);
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.h
        public final void f(int i10, int i11) {
            if (i10 == 0) {
                this.f21615a.e0(0);
            }
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a0 extends ms.j implements Function1<TextView, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final a0 f21616a = new a0();

        public a0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(TextView textView) {
            TextView textView2 = textView;
            textView2.setCompoundDrawablesWithIntrinsicBounds(0, 0, R.drawable.ic_up_arrow, 0);
            textView2.setTypeface(null, 1);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a1 extends ms.j implements Function0<String> {
        public a1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle = j.this.f3302i;
            if (bundle != null) {
                return bundle.getString("scheme");
            }
            return null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b {
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b0 extends ms.j implements Function1<TextView, Unit> {
        public b0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(TextView textView) {
            TextView textView2 = textView;
            b bVar = j.f21586h1;
            j jVar = j.this;
            jVar.t0().J.setVisibility(0);
            textView2.post(new s1.b(14, jVar, textView2));
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b1 extends ms.j implements Function0<String> {
        public b1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle = j.this.f3302i;
            if (bundle != null) {
                return bundle.getString("screen");
            }
            return null;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ c[] $VALUES;
        public static final c Recommendation = new c("Recommendation", 0);
        public static final c RecentlyViewed = new c("RecentlyViewed", 1);
        public static final c Category = new c("Category", 2);
        public static final c Other = new c("Other", 3);

        /* compiled from: ProductListFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f21620a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.Category.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.Other.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[c.Recommendation.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[c.RecentlyViewed.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f21620a = iArr;
            }
        }

        private static final /* synthetic */ c[] $values() {
            return new c[]{Recommendation, RecentlyViewed, Category, Other};
        }

        static {
            c[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private c(String str, int i10) {
        }

        @NotNull
        public static fs.a<c> getEntries() {
            return $ENTRIES;
        }

        public static c valueOf(String str) {
            return (c) Enum.valueOf(c.class, str);
        }

        public static c[] values() {
            return (c[]) $VALUES.clone();
        }

        public final boolean hasSortAndFilter() {
            int i10 = a.f21620a[ordinal()];
            if (i10 == 1 || i10 == 2) {
                return true;
            }
            return false;
        }

        public final boolean showShadow() {
            int i10 = a.f21620a[ordinal()];
            if (i10 != 3 && i10 != 4) {
                return false;
            }
            return true;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c0 extends ms.j implements Function1<o1, Unit> {
        public c0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            j jVar = j.this;
            k3 k3Var = jVar.f21606r0;
            if (k3Var != null) {
                k3Var.H.c(o1.f1589a);
            }
            jVar.t0().C.setVisibility(8);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c1 extends ms.j implements Function0<String> {
        public c1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle = j.this.f3302i;
            if (bundle != null) {
                return bundle.getString("screenType");
            }
            return null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class d {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f21623a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f21624b;

        static {
            int[] iArr = new int[c.values().length];
            try {
                iArr[c.Recommendation.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[c.RecentlyViewed.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f21623a = iArr;
            int[] iArr2 = new int[im.e.values().length];
            try {
                iArr2[im.e.HistoryCategory.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[im.e.SuggestCategory.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f21624b = iArr2;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d0 extends ms.j implements Function1<o1, Unit> {
        public d0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            b bVar = j.f21586h1;
            j jVar = j.this;
            jVar.t0().I.removeAllViews();
            jVar.t0().J.setVisibility(8);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d1 extends ms.j implements Function0<String> {
        public d1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle = j.this.f3302i;
            if (bundle != null) {
                return bundle.getString("sizeFilter");
            }
            return null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function0<String> {
        public e() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle = j.this.f3302i;
            if (bundle != null) {
                return bundle.getString("category");
            }
            return null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e0 extends ms.j implements Function1<o1, Unit> {
        public e0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            int i10 = ro.a.f30016k0;
            ro.a a10 = a.C0415a.a("category");
            j jVar = j.this;
            androidx.fragment.app.h0 t7 = jVar.t();
            androidx.fragment.app.a e10 = a0.a.e(t7, t7);
            e10.e(jVar.t0().I.getId(), a10, null);
            e10.g();
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e1 extends ms.j implements Function0<String> {
        public e1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle = j.this.f3302i;
            if (bundle != null) {
                return bundle.getString("sortFilter");
            }
            return null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function0<Integer> {
        public f() {
            super(0);
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000d, code lost:
        
            if (r1.containsKey("categoryId") == true) goto L8;
         */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Integer invoke() {
            boolean z10;
            Bundle bundle;
            j jVar = j.this;
            Bundle bundle2 = jVar.f3302i;
            if (bundle2 != null) {
                z10 = true;
            }
            z10 = false;
            if (z10 && (bundle = jVar.f3302i) != null) {
                return Integer.valueOf(bundle.getInt("categoryId"));
            }
            return null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f0 extends ms.j implements Function1<ek.f, Unit> {
        public f0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(ek.f fVar) {
            b bVar = j.f21586h1;
            j.this.z0(fVar, 0, 0);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f1 extends ms.j implements Function0<String> {

        /* compiled from: ProductListFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f21633a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.Other.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f21633a = iArr;
            }
        }

        public f1() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle;
            String string;
            j jVar = j.this;
            if (a.f21633a[jVar.f21613y0.ordinal()] == 1 && (bundle = jVar.f3302i) != null && (string = bundle.getString("target_key")) != null) {
                k.a.Companion.getClass();
                return k.a.C0021a.a(string);
            }
            return null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function0<Integer> {
        public g() {
            super(0);
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000d, code lost:
        
            if (r1.containsKey("classId") == true) goto L8;
         */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Integer invoke() {
            boolean z10;
            Bundle bundle;
            j jVar = j.this;
            Bundle bundle2 = jVar.f3302i;
            if (bundle2 != null) {
                z10 = true;
            }
            z10 = false;
            if (z10 && (bundle = jVar.f3302i) != null) {
                return Integer.valueOf(bundle.getInt("classId"));
            }
            return null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g0 extends ms.j implements Function1<String, Unit> {
        public g0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            j jVar = j.this;
            fn.a v02 = jVar.v0();
            androidx.fragment.app.v f02 = jVar.f0();
            Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
            an.a0 a0Var = jVar.f21602n0;
            if (a0Var != null) {
                k7.b bVar = jVar.f21601m0;
                if (bVar != null) {
                    an.m mVar = new an.m(new t2(v02, f02, a0Var, bVar));
                    Uri parse = Uri.parse(str2);
                    Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                    mVar.a(parse);
                    return Unit.f21786a;
                }
                Intrinsics.k("endpoint");
                throw null;
            }
            Intrinsics.k("featureFlagsConfiguration");
            throw null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function0<String> {
        public h() {
            super(0);
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000d, code lost:
        
            if (r1.containsKey("classPath") == true) goto L8;
         */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final String invoke() {
            boolean z10;
            Bundle bundle;
            j jVar = j.this;
            Bundle bundle2 = jVar.f3302i;
            if (bundle2 != null) {
                z10 = true;
            }
            z10 = false;
            if (z10 && (bundle = jVar.f3302i) != null) {
                return bundle.getString("classPath");
            }
            return null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h0 extends ms.j implements Function1<o1, Unit> {
        public h0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            j jVar = j.this;
            jVar.v0().N(jVar, y8.c.O2O);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function0<String> {
        public i() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle = j.this.f3302i;
            if (bundle != null) {
                return bundle.getString("colorFilter");
            }
            return null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i0 extends ms.j implements Function1<o1, Unit> {
        public i0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            HomeActivity homeActivity;
            j jVar = j.this;
            if (jVar.s() instanceof HomeActivity) {
                androidx.fragment.app.v s10 = jVar.s();
                if (s10 instanceof HomeActivity) {
                    homeActivity = (HomeActivity) s10;
                } else {
                    homeActivity = null;
                }
                if (homeActivity != null) {
                    homeActivity.D(an.e1.NAVIGATION);
                }
                ws.h.c(androidx.lifecycle.s.a(jVar), null, new ko.l(jVar, null), 3);
            } else {
                fn.a v02 = jVar.v0();
                rk.d dVar = jVar.f21608t0;
                if (dVar != null) {
                    Integer valueOf = Integer.valueOf(dVar.D);
                    if ((v02.f14016a instanceof HomeActivity) && valueOf != null) {
                        v02.n(valueOf.intValue());
                    }
                } else {
                    Intrinsics.k("bottomNavigationViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* renamed from: ko.j$j, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0277j extends ms.j implements Function0<String> {
        public C0277j() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle = j.this.f3302i;
            if (bundle != null) {
                return bundle.getString("eventId");
            }
            return null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j0 extends ms.j implements Function1<o1, Unit> {
        public j0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            j.this.v0().C();
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function0<String> {
        public k() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle = j.this.f3302i;
            if (bundle != null) {
                return bundle.getString("flagFilter");
            }
            return null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k0 extends ms.j implements Function1<o1, Unit> {
        public k0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            j.this.v0().M();
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l extends ms.j implements Function0<Integer> {
        public l() {
            super(0);
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000d, code lost:
        
            if (r1.containsKey("genderId") == true) goto L8;
         */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Integer invoke() {
            boolean z10;
            Bundle bundle;
            j jVar = j.this;
            Bundle bundle2 = jVar.f3302i;
            if (bundle2 != null) {
                z10 = true;
            }
            z10 = false;
            if (z10 && (bundle = jVar.f3302i) != null) {
                return Integer.valueOf(bundle.getInt("genderId"));
            }
            return null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l0 extends ms.j implements Function1<Pair<? extends String, ? extends String>, Unit> {
        public l0() {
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

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m extends ms.j implements Function0<Boolean> {
        public m() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return lj.o.a(j.this, "isDiscountFiler");
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m0 extends ms.j implements Function1<o1, Unit> {
        public m0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            Unit unit;
            j jVar = j.this;
            zl.c cVar = jVar.f21607s0;
            Integer num = null;
            if (cVar != null) {
                cVar.a0(false);
                unit = Unit.f21786a;
            } else {
                unit = null;
            }
            if (unit == null) {
                m1 m1Var = jVar.f21605q0;
                if (m1Var != null) {
                    zl.c cVar2 = jVar.f21607s0;
                    if (cVar2 != null) {
                        num = cVar2.f38770l1;
                    }
                    m1.x(m1Var, false, false, null, num, false, 44);
                } else {
                    Intrinsics.k("productListViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n extends ms.j implements Function0<Boolean> {
        public n() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return lj.o.a(j.this, "isLimitedOffer");
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n0 extends ms.j implements Function1<dn.f, Unit> {
        public n0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(dn.f fVar) {
            dn.f status = fVar;
            Intrinsics.checkNotNullParameter(status, "status");
            dn.g gVar = dn.g.f12149c;
            boolean b9 = g.a.b(status);
            j jVar = j.this;
            mo.e0 e0Var = jVar.Z0;
            if (e0Var != null) {
                int m4 = e0Var.m();
                ArrayList arrayList = new ArrayList(m4);
                for (int i10 = 0; i10 < m4; i10++) {
                    arrayList.add(e0Var.I(i10));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof mo.s) {
                        arrayList2.add(next);
                    }
                }
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    mo.s sVar = (mo.s) it2.next();
                    sVar.f23436j = b9;
                    sVar.f23435i = b9;
                    sVar.A();
                }
                Unit unit = Unit.f21786a;
            }
            mo.e0 e0Var2 = jVar.Z0;
            if (e0Var2 != null) {
                e0Var2.p();
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o extends ms.j implements Function0<Boolean> {
        public o() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return lj.o.a(j.this, "isNewFilter");
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o0 extends ms.j implements Function1<ek.t, Unit> {
        public o0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(ek.t tVar) {
            ek.t tVar2 = tVar;
            Intrinsics.c(tVar2);
            b bVar = j.f21586h1;
            j jVar = j.this;
            jVar.getClass();
            if (tVar2 instanceof ek.c) {
                fn.a v02 = jVar.v0();
                androidx.fragment.app.v f02 = jVar.f0();
                Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
                an.a0 a0Var = jVar.f21602n0;
                if (a0Var != null) {
                    k7.b bVar2 = jVar.f21601m0;
                    if (bVar2 != null) {
                        ek.c cVar = (ek.c) tVar2;
                        an.m mVar = new an.m(new sn.n(v02, f02, a0Var, bVar2, cVar.f13028d));
                        Uri parse = Uri.parse(cVar.f13029e);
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
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class p extends ms.j implements Function0<String> {
        public p() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle = j.this.f3302i;
            if (bundle != null) {
                return bundle.getString("itemIds");
            }
            return null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class p0<T> implements yq.e {
        public p0() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000c, code lost:
        
            if (r1.f38539w1 == true) goto L8;
         */
        @Override // yq.e
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void accept(Object obj) {
            boolean z10;
            mo.e0 e0Var;
            gp.l lVar;
            zl.g0 productItem = (zl.g0) obj;
            j jVar = j.this;
            zl.c cVar = jVar.f21607s0;
            if (cVar != null) {
                z10 = true;
            }
            z10 = false;
            if (z10 && (e0Var = jVar.Z0) != null) {
                Intrinsics.c(productItem);
                Intrinsics.checkNotNullParameter(productItem, "product");
                gp.l lVar2 = e0Var.B;
                int i10 = lVar2.i();
                for (int i11 = 0; i11 < i10; i11++) {
                    gp.i item = lVar2.getItem(i11);
                    if (item instanceof mo.g0) {
                        mo.g0 g0Var = (mo.g0) item;
                        g0Var.getClass();
                        Intrinsics.checkNotNullParameter(productItem, "productItem");
                        List<zl.g0> list = g0Var.f23383f;
                        if (list != null) {
                            int i12 = 0;
                            for (T t7 : list) {
                                int i13 = i12 + 1;
                                if (i12 >= 0) {
                                    zl.g0 g0Var2 = (zl.g0) t7;
                                    if (Intrinsics.a(g0Var2.f38616f, productItem.f38616f)) {
                                        boolean z11 = g0Var2.f38627z;
                                        boolean z12 = productItem.f38627z;
                                        if (z11 != z12) {
                                            g0Var2.f38627z = z12;
                                            PagingAdapter<? super zl.g0> pagingAdapter = g0Var.h;
                                            if (pagingAdapter != null && (lVar = pagingAdapter.f8180n) != null) {
                                                lVar.f14969a.a(lVar, i12, g0Var2);
                                            }
                                        }
                                    }
                                    i12 = i13;
                                } else {
                                    zr.p.h();
                                    throw null;
                                }
                            }
                        } else {
                            continue;
                        }
                    }
                }
            }
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class q extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final q f21654a = new q();

        public q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class q0<T> implements yq.e {
        public q0() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            ek.n0 n0Var;
            h1.o<ek.n0> oVar;
            j jVar = j.this;
            zl.c cVar = jVar.f21607s0;
            String str = null;
            if (cVar != null && (oVar = cVar.f38766j1) != null) {
                Intrinsics.checkNotNullParameter(oVar, "<this>");
                n0Var = oVar.f15070b;
            } else {
                n0Var = null;
            }
            mo.e0 e0Var = jVar.Z0;
            if (e0Var != null) {
                e0Var.B.s();
            }
            zl.c cVar2 = jVar.f21607s0;
            if (cVar2 != null) {
                if (n0Var != null) {
                    str = n0Var.f13140f;
                }
                cVar2.d0(str);
            }
            zl.c cVar3 = jVar.f21607s0;
            if (cVar3 != null) {
                cVar3.c0(false);
            }
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class r extends ms.j implements Function1<Integer, Unit> {
        public r() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Integer num) {
            Integer position = num;
            Intrinsics.checkNotNullParameter(position, "position");
            m1 m1Var = j.this.f21605q0;
            if (m1Var != null) {
                m1Var.f38751b0.c(Integer.valueOf(position.intValue()));
                return Unit.f21786a;
            }
            Intrinsics.k("productListViewModel");
            throw null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class r0 extends RecyclerView.s {
        public r0() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.s
        public final void b(@NotNull RecyclerView recyclerView, int i10, int i11) {
            int i12;
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            j jVar = j.this;
            if (i11 > 0) {
                i12 = jVar.f21589b1 - i11;
            } else {
                i12 = jVar.f21589b1 + i11;
            }
            jVar.f21589b1 = i12;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class s extends ms.j implements Function1<d9.h, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ yr.d<no.h> f21658a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(yr.d<no.h> dVar) {
            super(1);
            this.f21658a = dVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.h hVar) {
            d9.h hVar2 = hVar;
            b bVar = j.f21586h1;
            no.h value = this.f21658a.getValue();
            Intrinsics.c(hVar2);
            value.N(hVar2, true);
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class s0 extends ms.j implements Function1<ek.q, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ms.y<ko.o> f21660b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s0(ms.y<ko.o> yVar) {
            super(1);
            this.f21660b = yVar;
        }

        /* JADX WARN: Removed duplicated region for block: B:17:0x0189  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x01a9  */
        /* JADX WARN: Removed duplicated region for block: B:30:0x01ae  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x01b3  */
        /* JADX WARN: Removed duplicated region for block: B:40:0x01c5  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x01e2  */
        /* JADX WARN: Removed duplicated region for block: B:52:0x01ab  */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(ek.q qVar) {
            boolean z10;
            h1.o<Integer> oVar;
            h1.o<Integer> oVar2;
            h1.o<Integer> oVar3;
            h1.o<Integer> oVar4;
            h1.o<Integer> oVar5;
            zl.c cVar;
            boolean z11;
            m1 m1Var;
            d9.r rVar;
            h1.o<ek.n0> oVar6;
            ek.n0 n0Var;
            String str;
            boolean z12;
            int i10;
            Integer num;
            ek.q businessModel = qVar;
            j jVar = j.this;
            m1 m1Var2 = jVar.f21605q0;
            if (m1Var2 != null) {
                int i11 = 1;
                if (lj.g.b(m1Var2.V0)) {
                    mo.e0 e0Var = jVar.Z0;
                    if (e0Var != null) {
                        i10 = e0Var.m();
                    } else {
                        i10 = 0;
                    }
                    if (i10 > 0) {
                        jVar.t0().N.setVisibility(0);
                        jVar.t0().M.setVisibility(8);
                        m1 m1Var3 = jVar.f21605q0;
                        if (m1Var3 != null) {
                            zl.c cVar2 = jVar.f21607s0;
                            if (cVar2 != null) {
                                num = cVar2.f38770l1;
                            } else {
                                num = null;
                            }
                            m1.x(m1Var3, true, false, null, num, true, 12);
                            if (jVar.t0().C.getVisibility() == 0) {
                                j.s0(jVar);
                            }
                            cVar = jVar.f21607s0;
                            if (cVar != null && (oVar6 = cVar.f38766j1) != null) {
                                Intrinsics.checkNotNullParameter(oVar6, "<this>");
                                n0Var = oVar6.f15070b;
                                if (n0Var != null && (str = n0Var.f13140f) != null) {
                                    if (str.length() != 0) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        z11 = true;
                                        if (z11) {
                                            m1 m1Var4 = jVar.f21605q0;
                                            if (m1Var4 != null) {
                                                lj.g.c(m1Var4.f38764i1, false);
                                            } else {
                                                Intrinsics.k("productListViewModel");
                                                throw null;
                                            }
                                        }
                                        m1Var = jVar.f21605q0;
                                        if (m1Var != null) {
                                            lj.g.c(m1Var.f38768k1, true);
                                            ko.o oVar7 = this.f21660b.f23716a;
                                            if (oVar7 != null && (rVar = oVar7.f21689a) != null) {
                                                ViewGroup viewGroup = rVar.f11813c;
                                                if (viewGroup != null) {
                                                    viewGroup.removeAllViews();
                                                }
                                                rVar.f11814d = null;
                                            }
                                            return Unit.f21786a;
                                        }
                                        Intrinsics.k("productListViewModel");
                                        throw null;
                                    }
                                }
                            }
                            z11 = false;
                            if (z11) {
                            }
                            m1Var = jVar.f21605q0;
                            if (m1Var != null) {
                            }
                        } else {
                            Intrinsics.k("productListViewModel");
                            throw null;
                        }
                    }
                }
                jVar.f21589b1 = 0;
                zl.c cVar3 = jVar.f21607s0;
                if (cVar3 != null && (oVar5 = cVar3.E1) != null) {
                    oVar5.s(0);
                }
                zl.c cVar4 = jVar.f21607s0;
                if (cVar4 != null && (oVar4 = cVar4.Z0) != null) {
                    oVar4.s(0);
                }
                zl.c cVar5 = jVar.f21607s0;
                if (cVar5 != null && (oVar3 = cVar5.F1) != null) {
                    oVar3.s(0);
                }
                zl.c cVar6 = jVar.f21607s0;
                if (cVar6 != null && (oVar2 = cVar6.X0) != null) {
                    oVar2.s(0);
                }
                zl.c cVar7 = jVar.f21607s0;
                if (cVar7 != null && (oVar = cVar7.Y0) != null) {
                    oVar.s(0);
                }
                m1 m1Var5 = jVar.f21605q0;
                if (m1Var5 != null) {
                    m1Var5.V0.s(false);
                    m1 m1Var6 = jVar.f21605q0;
                    if (m1Var6 != null) {
                        m1Var6.W0.s(false);
                        jVar.t0().D.removeAllViews();
                        mo.e0 e0Var2 = jVar.Z0;
                        if (e0Var2 != null) {
                            Intrinsics.c(businessModel);
                            j1 sort = new j1();
                            an.a0 a0Var = jVar.f21602n0;
                            if (a0Var != null) {
                                if (a0Var.G0() && jVar.f21613y0.hasSortAndFilter()) {
                                    z10 = true;
                                } else {
                                    z10 = false;
                                }
                                boolean hasSortAndFilter = jVar.f21613y0.hasSortAndFilter();
                                boolean f10 = lj.o0.f(jVar.x0());
                                Intrinsics.checkNotNullParameter(businessModel, "businessModel");
                                Intrinsics.checkNotNullParameter(sort, "sort");
                                as.b bVar = new as.b();
                                List<ek.n> list = businessModel.f13184c;
                                if (list != null) {
                                    Iterator<T> it = list.iterator();
                                    while (it.hasNext()) {
                                        bVar.add((ek.n) it.next());
                                    }
                                }
                                if (z10 && !f10) {
                                    bVar.add(new ek.n(ek.m1.f13132a));
                                }
                                if (hasSortAndFilter) {
                                    bVar.add(new ek.n(ek.v.f13241a));
                                }
                                bVar.add(new ek.n(sort, zr.b0.f39229a));
                                List<ek.n> list2 = businessModel.f13185d;
                                if (list2 != null) {
                                    Iterator<T> it2 = list2.iterator();
                                    while (it2.hasNext()) {
                                        bVar.add((ek.n) it2.next());
                                    }
                                }
                                as.b a10 = zr.o.a(bVar);
                                a10.a();
                                e0Var2.f23369z = a10.isEmpty();
                                e0Var2.S(a10, false);
                                e0Var2.f8180n.q(e0Var2.B);
                            } else {
                                Intrinsics.k("featureFlagsConfiguration");
                                throw null;
                            }
                        }
                        jVar.t0().N.setVisibility(0);
                        jVar.t0().M.setVisibility(8);
                        jVar.t0().F.post(new ko.i(jVar, i11));
                        if (jVar.t0().C.getVisibility() == 0) {
                        }
                        cVar = jVar.f21607s0;
                        if (cVar != null) {
                            Intrinsics.checkNotNullParameter(oVar6, "<this>");
                            n0Var = oVar6.f15070b;
                            if (n0Var != null) {
                                if (str.length() != 0) {
                                }
                                if (z12) {
                                }
                            }
                        }
                        z11 = false;
                        if (z11) {
                        }
                        m1Var = jVar.f21605q0;
                        if (m1Var != null) {
                        }
                    } else {
                        Intrinsics.k("productListViewModel");
                        throw null;
                    }
                } else {
                    Intrinsics.k("productListViewModel");
                    throw null;
                }
            } else {
                Intrinsics.k("productListViewModel");
                throw null;
            }
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class t extends ms.j implements Function1<gk.n, Unit> {
        public t() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            gk.n errorData = nVar;
            Intrinsics.checkNotNullParameter(errorData, "it");
            k3 k3Var = j.this.f21606r0;
            if (k3Var != null) {
                Intrinsics.checkNotNullParameter(errorData, "errorData");
                k3Var.B.c(errorData);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class t0 extends ms.j implements Function1<Pair<? extends List<? extends ek.n>, ? extends Boolean>, Unit> {
        public t0() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends List<? extends ek.n>, ? extends Boolean> pair) {
            j jVar;
            zl.c cVar;
            Pair<? extends List<? extends ek.n>, ? extends Boolean> pair2 = pair;
            List list = (List) pair2.f21784a;
            boolean booleanValue = ((Boolean) pair2.f21785b).booleanValue();
            Iterator it = list.iterator();
            while (true) {
                boolean hasNext = it.hasNext();
                jVar = j.this;
                if (!hasNext) {
                    break;
                }
                ek.n nVar = (ek.n) it.next();
                mo.e0 e0Var = jVar.Z0;
                if (e0Var != null) {
                    e0Var.T(nVar.f13133a);
                }
            }
            if (booleanValue && (cVar = jVar.f21607s0) != null) {
                cVar.c0(true);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class u extends ms.j implements Function1<Boolean, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ yr.d<no.h> f21663a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(yr.d<no.h> dVar) {
            super(1);
            this.f21663a = dVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            b bVar = j.f21586h1;
            this.f21663a.getValue().p();
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class u0 extends ms.j implements Function1<Pair<? extends am.g, ? extends String>, Unit> {
        public u0() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends am.g, ? extends String> pair) {
            mo.e0 e0Var;
            Pair<? extends am.g, ? extends String> pair2 = pair;
            am.g gVar = (am.g) pair2.f21784a;
            String subCategoryId = (String) pair2.f21785b;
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
            j jVar = j.this;
            if (subCategoryId != null && (e0Var = jVar.Z0) != null) {
                Intrinsics.checkNotNullParameter(subCategoryId, "subCategoryId");
                gp.l lVar = e0Var.B;
                int i10 = lVar.i();
                int i11 = 0;
                while (true) {
                    if (i11 < i10) {
                        gp.i item = lVar.getItem(i11);
                        if (item instanceof mo.g0) {
                            mo.g0 g0Var = (mo.g0) item;
                            if (Intrinsics.a(g0Var.f23384g, subCategoryId)) {
                                g0Var.f23383f = arrayList;
                                PagingAdapter<? super zl.g0> pagingAdapter = g0Var.h;
                                if (pagingAdapter != null) {
                                    pagingAdapter.S(arrayList, true);
                                }
                            }
                        }
                        i11++;
                    } else {
                        ek.i1 layoutData = new ek.i1(arrayList, subCategoryId);
                        zr.b0 destinations = zr.b0.f39229a;
                        Intrinsics.checkNotNullParameter(layoutData, "layoutData");
                        Intrinsics.checkNotNullParameter(destinations, "destinations");
                        e0Var.T(layoutData);
                        break;
                    }
                }
            }
            zl.c cVar = jVar.f21607s0;
            if (cVar != null) {
                cVar.c0(true);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class v extends ms.j implements Function1<o1, Unit> {
        public v() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            o1 it = o1Var;
            Intrinsics.checkNotNullParameter(it, "it");
            m1 m1Var = j.this.f21605q0;
            if (m1Var != null) {
                m1Var.v();
                return Unit.f21786a;
            }
            Intrinsics.k("productListViewModel");
            throw null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class v0 extends ms.j implements Function1<yr.l<? extends em.f, ? extends zl.b, ? extends am.g>, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ ms.y<ko.o> f21667b;

        /* renamed from: c, reason: collision with root package name */
        public final /* synthetic */ yr.d<no.h> f21668c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v0(ms.y<ko.o> yVar, yr.d<no.h> dVar) {
            super(1);
            this.f21667b = yVar;
            this.f21668c = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(yr.l<? extends em.f, ? extends zl.b, ? extends am.g> lVar) {
            boolean z10;
            boolean z11;
            ko.o oVar;
            d9.r rVar;
            int i10;
            int i11;
            Pair pair;
            yr.l<? extends em.f, ? extends zl.b, ? extends am.g> lVar2 = lVar;
            em.f fVar = (em.f) lVar2.f37747a;
            zl.b banner = (zl.b) lVar2.f37748b;
            am.g gVar = (am.g) lVar2.f37749c;
            j jVar = j.this;
            zl.c cVar = jVar.f21607s0;
            if (cVar != null && cVar.f38539w1) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                int size = gVar.f1266b.size();
                ko.o oVar2 = this.f21667b.f23716a;
                if (oVar2 != null) {
                    oVar2.f21691c = size;
                }
                no.h value = this.f21668c.getValue();
                y3 sort = new y3(size);
                an.a0 a0Var = jVar.f21602n0;
                if (a0Var != null) {
                    if (a0Var.G0() && jVar.f21613y0.hasSortAndFilter()) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    boolean hasSortAndFilter = jVar.f21613y0.hasSortAndFilter();
                    boolean f10 = lj.o0.f(jVar.x0());
                    value.getClass();
                    Intrinsics.checkNotNullParameter(banner, "banner");
                    Intrinsics.checkNotNullParameter(sort, "sort");
                    List<zl.h0> products = gVar.f1266b;
                    Intrinsics.checkNotNullParameter(products, "products");
                    value.A = products.isEmpty();
                    as.b bVar = new as.b();
                    bVar.add(new zl.h0(banner));
                    if (z11 && !f10) {
                        bVar.add(new zl.h0(z3.f39049a));
                    }
                    if (hasSortAndFilter) {
                        bVar.add(new zl.h0(zl.m.f38747a));
                    }
                    bVar.add(new zl.h0(sort));
                    as.b a10 = zr.o.a(bVar);
                    value.f24615z = a10.a();
                    value.S(zr.z.D(products, a10), false);
                    Integer num = jVar.f21614z0;
                    m1 m1Var = jVar.f21605q0;
                    if (m1Var != null) {
                        if (!Intrinsics.a(num, m1Var.e0)) {
                            m1 m1Var2 = jVar.f21605q0;
                            if (m1Var2 != null) {
                                Integer num2 = m1Var2.e0;
                                if (num2 != null) {
                                    i10 = num2.intValue();
                                } else {
                                    i10 = 0;
                                }
                                im.e eVar = jVar.A0;
                                if (eVar == null) {
                                    i11 = -1;
                                } else {
                                    i11 = d.f21624b[eVar.ordinal()];
                                }
                                if (i11 != 1) {
                                    if (i11 != 2) {
                                        pair = null;
                                    } else {
                                        StringBuilder m4 = a2.p.m(fVar.f13316b, "/");
                                        m4.append(fVar.f13318d);
                                        m4.append("/");
                                        m4.append(fVar.f13320f);
                                        pair = new Pair("click_search_box", m4.toString());
                                    }
                                } else {
                                    StringBuilder m7 = a2.p.m(fVar.f13316b, "/");
                                    m7.append(fVar.f13318d);
                                    m7.append("/");
                                    m7.append(fVar.f13320f);
                                    pair = new Pair("click_search_history", m7.toString());
                                }
                                if (pair != null) {
                                    String str = (String) pair.f21784a;
                                    String str2 = (String) pair.f21785b;
                                    hj.j jVar2 = jVar.f21597i0;
                                    if (jVar2 != null) {
                                        jVar2.q(i10, str2, str);
                                    } else {
                                        Intrinsics.k("firebaseAnalyticsManager");
                                        throw null;
                                    }
                                }
                                jVar.A0 = null;
                                m1 m1Var3 = jVar.f21605q0;
                                if (m1Var3 != null) {
                                    jVar.f21614z0 = m1Var3.e0;
                                } else {
                                    Intrinsics.k("productListViewModel");
                                    throw null;
                                }
                            } else {
                                Intrinsics.k("productListViewModel");
                                throw null;
                            }
                        }
                        jVar.t0().N.setVisibility(8);
                        m1 m1Var4 = jVar.f21605q0;
                        if (m1Var4 != null) {
                            if (lj.g.b(m1Var4.V0) && (oVar = jVar.f21588a1) != null && (rVar = oVar.f21689a) != null) {
                                ViewGroup viewGroup = rVar.f11813c;
                                if (viewGroup != null) {
                                    viewGroup.removeAllViews();
                                }
                                rVar.f11814d = null;
                            }
                            jVar.t0().M.setVisibility(0);
                            if (jVar.t0().C.getVisibility() == 0) {
                                j.s0(jVar);
                            }
                        } else {
                            Intrinsics.k("productListViewModel");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("productListViewModel");
                        throw null;
                    }
                } else {
                    Intrinsics.k("featureFlagsConfiguration");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class w extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final w f21669a = new w();

        public w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class w0 extends ms.j implements Function1<d9.c, Unit> {
        public w0() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d9.c cVar) {
            Integer num;
            j jVar = j.this;
            m1 m1Var = jVar.f21605q0;
            if (m1Var != null) {
                zl.c cVar2 = jVar.f21607s0;
                if (cVar2 != null) {
                    num = cVar2.f38770l1;
                } else {
                    num = null;
                }
                m1.x(m1Var, false, true, null, num, false, 44);
                return Unit.f21786a;
            }
            Intrinsics.k("productListViewModel");
            throw null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class x extends ms.j implements Function1<Pair<? extends Integer, ? extends zl.g0>, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ yr.d<no.h> f21672b;

        /* compiled from: ProductListFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f21673a;

            static {
                int[] iArr = new int[c.values().length];
                try {
                    iArr[c.Recommendation.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[c.RecentlyViewed.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f21673a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public x(yr.d<no.h> dVar) {
            super(1);
            this.f21672b = dVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Pair<? extends Integer, ? extends zl.g0> pair) {
            boolean z10;
            t.b bVar;
            View B;
            String str;
            g2 g2Var;
            mo.e0 e0Var;
            int i10;
            gp.i iVar;
            f.a aVar;
            Integer num;
            Pair<? extends Integer, ? extends zl.g0> pair2 = pair;
            int intValue = ((Number) pair2.f21784a).intValue();
            zl.g0 productItem = (zl.g0) pair2.f21785b;
            j jVar = j.this;
            zl.c cVar = jVar.f21607s0;
            if (cVar != null && cVar.f38539w1) {
                z10 = true;
            } else {
                z10 = false;
            }
            wi.a aVar2 = null;
            if (z10) {
                if (jVar.t0().F.getLayoutManager() != null && (e0Var = jVar.Z0) != null) {
                    Intrinsics.checkNotNullParameter(productItem, "product");
                    gp.l lVar = e0Var.B;
                    int i11 = lVar.i();
                    for (int i12 = 0; i12 < i11; i12++) {
                        gp.i item = lVar.getItem(i12);
                        if (item instanceof mo.g0) {
                            mo.g0 g0Var = (mo.g0) item;
                            g0Var.getClass();
                            Intrinsics.checkNotNullParameter(productItem, "productItem");
                            List<zl.g0> list = g0Var.f23383f;
                            if (list != null) {
                                Iterator<T> it = list.iterator();
                                int i13 = 0;
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    int i14 = i13 + 1;
                                    if (i13 >= 0) {
                                        if (Intrinsics.a(((zl.g0) next).f38616f, productItem.f38616f)) {
                                            PagingAdapter<? super zl.g0> pagingAdapter = g0Var.h;
                                            if (pagingAdapter != null) {
                                                i10 = pagingAdapter.f8184r.size();
                                            } else {
                                                i10 = 0;
                                            }
                                            if (i13 < i10) {
                                                PagingAdapter<? super zl.g0> pagingAdapter2 = g0Var.h;
                                                if (pagingAdapter2 != null) {
                                                    iVar = pagingAdapter2.I(i13);
                                                } else {
                                                    iVar = null;
                                                }
                                                if (iVar instanceof f.a) {
                                                    aVar = (f.a) iVar;
                                                } else {
                                                    aVar = null;
                                                }
                                                if (aVar != null) {
                                                    PagingAdapter<? super zl.g0> pagingAdapter3 = g0Var.h;
                                                    if (pagingAdapter3 != null) {
                                                        num = Integer.valueOf(pagingAdapter3.H(aVar));
                                                    } else {
                                                        num = null;
                                                    }
                                                    if (num != null) {
                                                        int intValue2 = num.intValue();
                                                        lt ltVar = g0Var.f23385i;
                                                        if (ltVar != null) {
                                                            RecyclerView.n layoutManager = ltVar.C.getLayoutManager();
                                                            if (layoutManager != null) {
                                                                B = layoutManager.B(intValue2);
                                                            }
                                                        } else {
                                                            Intrinsics.k("viewBinding");
                                                            throw null;
                                                        }
                                                    }
                                                }
                                            }
                                        } else {
                                            i13 = i14;
                                        }
                                    } else {
                                        zr.p.h();
                                        throw null;
                                    }
                                }
                            }
                            B = null;
                            if (B != null) {
                                break;
                            }
                        }
                    }
                }
                B = null;
            } else {
                RecyclerView.n layoutManager2 = jVar.t0().E.getLayoutManager();
                if (layoutManager2 != null) {
                    no.h value = this.f21672b.getValue();
                    value.getClass();
                    Intrinsics.checkNotNullParameter(layoutManager2, "layoutManager");
                    gp.l lVar2 = value.f8180n;
                    int i15 = lVar2.i();
                    vt.a.f33658a.a(a0.a.j("findProductItemView : ", i15, " : ", value.f24615z + intValue), new Object[0]);
                    int i16 = intValue + value.f24615z;
                    if (i16 < i15) {
                        gp.i item2 = lVar2.getItem(i16);
                        if (item2 instanceof t.b) {
                            bVar = (t.b) item2;
                        } else {
                            bVar = null;
                        }
                        if (bVar != null) {
                            B = layoutManager2.B(value.H(bVar));
                        }
                    }
                }
                B = null;
            }
            if (B != null && ((ImageView) B.findViewById(R.id.product_imageView)) != null) {
                int i17 = a.f21673a[jVar.f21613y0.ordinal()];
                if (i17 != 1) {
                    if (i17 != 2) {
                        str = "ProductCategory";
                    } else {
                        str = "RecentlyViewed";
                    }
                } else {
                    str = "ProductRecommendation";
                }
                hj.a aVar3 = jVar.f21596h0;
                if (aVar3 != null) {
                    String str2 = productItem.f38617i;
                    String str3 = productItem.f38618p;
                    if (str3 == null) {
                        str3 = "";
                    }
                    hj.a.b(aVar3, str, "click_product", str2, 0L, str3, null, null, null, null, null, null, null, null, null, 131000);
                    fn.a v02 = jVar.v0();
                    String str4 = productItem.f38616f;
                    String str5 = productItem.f38615e;
                    String str6 = productItem.A;
                    Fragment fragment = jVar.D;
                    if (fragment instanceof g2) {
                        g2Var = (g2) fragment;
                    } else {
                        g2Var = null;
                    }
                    if (g2Var != null) {
                        aVar2 = g2Var.f14081f0;
                    }
                    fn.a.z(v02, str4, null, null, null, str5, str, null, str6, null, null, false, aVar2, 7822);
                } else {
                    Intrinsics.k("analyticsManager");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class x0 extends ms.j implements Function0<no.h> {
        public x0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final no.h invoke() {
            j jVar = j.this;
            m1 m1Var = jVar.f21605q0;
            if (m1Var != null) {
                hj.j jVar2 = jVar.f21597i0;
                if (jVar2 != null) {
                    Resources x10 = jVar.x();
                    Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                    wq.o a10 = vq.b.a();
                    Intrinsics.checkNotNullExpressionValue(a10, "mainThread(...)");
                    ko.m mVar = new ko.m(jVar);
                    ko.n nVar = new ko.n(jVar);
                    boolean f10 = lj.o0.f(jVar.x0());
                    s1 s1Var = jVar.f21600l0;
                    if (s1Var != null) {
                        xq.a aVar = jVar.f21611w0;
                        v.a aVar2 = w7.v.Companion;
                        m1 m1Var2 = jVar.f21605q0;
                        if (m1Var2 != null) {
                            String E = m1Var2.E();
                            aVar2.getClass();
                            ko.t tVar = new ko.t(m1Var, jVar2, x10, a10, mVar, nVar, f10, s1Var, aVar, v.a.a(E));
                            m1 m1Var3 = jVar.f21605q0;
                            if (m1Var3 != null) {
                                return new no.h(tVar, m1Var3, jVar.f21611w0);
                            }
                            Intrinsics.k("productListViewModel");
                            throw null;
                        }
                        Intrinsics.k("productListViewModel");
                        throw null;
                    }
                    Intrinsics.k("region");
                    throw null;
                }
                Intrinsics.k("firebaseAnalyticsManager");
                throw null;
            }
            Intrinsics.k("productListViewModel");
            throw null;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class y extends ms.j implements Function1<o1, Unit> {
        public y() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            boolean z10;
            j jVar = j.this;
            List<e.a> list = jVar.f21610v0;
            if (list != null && !list.isEmpty()) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                m1 m1Var = jVar.f21605q0;
                if (m1Var != null) {
                    List<e.a> list2 = m1Var.L;
                    jVar.f21610v0 = list2;
                    m1Var.M = list2;
                } else {
                    Intrinsics.k("productListViewModel");
                    throw null;
                }
            }
            int i10 = qo.a.I0;
            boolean f10 = lj.o0.f(jVar.x0());
            List<e.a> list3 = jVar.f21610v0;
            qo.a aVar = new qo.a();
            aVar.H0 = list3;
            Bundle bundle = new Bundle();
            bundle.putBoolean("from_text_search", false);
            bundle.putBoolean("form_target_Key_search", f10);
            aVar.k0(bundle);
            aVar.z0(jVar.t(), "");
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class y0 extends ms.j implements Function0<Integer> {
        public y0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Integer invoke() {
            int i10;
            Bundle bundle = j.this.f3302i;
            if (bundle != null) {
                i10 = bundle.getInt("position");
            } else {
                i10 = 0;
            }
            return Integer.valueOf(i10);
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class z extends ms.j implements Function1<em.b, Unit> {
        public z() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(em.b bVar) {
            em.b bVar2 = bVar;
            j jVar = j.this;
            j.s0(jVar);
            jVar.t0().D.removeAllViews();
            int i10 = h1.f28684n0;
            Intrinsics.c(bVar2);
            h1 a10 = h1.a.a(bVar2, false, lj.o0.f(jVar.x0()));
            androidx.fragment.app.h0 t7 = jVar.t();
            androidx.fragment.app.a e10 = a0.a.e(t7, t7);
            e10.e(jVar.t0().D.getId(), a10, null);
            e10.g();
            k3 k3Var = jVar.f21606r0;
            if (k3Var != null) {
                k3Var.G.c(o1.f1589a);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: ProductListFragment.kt */
    /* loaded from: classes2.dex */
    public static final class z0 extends ms.j implements Function0<String> {
        public z0() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle = j.this.f3302i;
            if (bundle != null) {
                return bundle.getString("priceFilter");
            }
            return null;
        }
    }

    static {
        ms.l lVar = new ms.l(j.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/ViewProductListContainerBinding;");
        ms.z.f23717a.getClass();
        f21587i1 = new ts.h[]{lVar, new ms.r(j.class, "storeSelectionScenario", "getStoreSelectionScenario()Lcom/fastretailing/data/store/entity/local/StoreSelectionScenario;"), new ms.r(j.class, "storeId", "getStoreId()Ljava/lang/String;"), new ms.r(j.class, "title", "getTitle()Ljava/lang/String;"), new ms.r(j.class, "gender", "getGender()Ljava/lang/String;")};
        f21586h1 = new b();
    }

    public static final void s0(j jVar) {
        Boolean bool;
        zl.c cVar;
        h1.o<Integer> oVar;
        h1.o<Integer> oVar2;
        h1.o<Integer> oVar3;
        h1.o<Integer> oVar4;
        h1.o<Integer> oVar5;
        d9.r rVar;
        boolean z10;
        ko.o oVar6 = jVar.f21588a1;
        int i10 = 0;
        if (oVar6 != null && (rVar = oVar6.f21689a) != null) {
            if (rVar.f11814d == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            bool = Boolean.valueOf(z10);
        } else {
            bool = null;
        }
        if (Intrinsics.a(bool, Boolean.TRUE) && (cVar = jVar.f21607s0) != null && (oVar = cVar.E1) != null) {
            Intrinsics.checkNotNullParameter(oVar, "<this>");
            Integer num = oVar.f15070b;
            if (num != null) {
                int intValue = num.intValue();
                zl.c cVar2 = jVar.f21607s0;
                if (cVar2 != null && (oVar2 = cVar2.Z0) != null) {
                    Intrinsics.checkNotNullParameter(oVar2, "<this>");
                    Integer num2 = oVar2.f15070b;
                    if (num2 != null) {
                        int intValue2 = num2.intValue();
                        zl.c cVar3 = jVar.f21607s0;
                        if (cVar3 != null && (oVar3 = cVar3.X0) != null) {
                            Intrinsics.checkNotNullParameter(oVar3, "<this>");
                            Integer num3 = oVar3.f15070b;
                            if (num3 != null) {
                                int intValue3 = num3.intValue();
                                zl.c cVar4 = jVar.f21607s0;
                                if (cVar4 != null && (oVar4 = cVar4.Y0) != null) {
                                    Intrinsics.checkNotNullParameter(oVar4, "<this>");
                                    Integer num4 = oVar4.f15070b;
                                    if (num4 != null) {
                                        int intValue4 = num4.intValue();
                                        zl.c cVar5 = jVar.f21607s0;
                                        if (cVar5 != null && (oVar5 = cVar5.F1) != null) {
                                            Intrinsics.checkNotNullParameter(oVar5, "<this>");
                                            Integer num5 = oVar5.f15070b;
                                            if (num5 != null) {
                                                int intValue5 = intValue + intValue2 + intValue3 + intValue4 + num5.intValue();
                                                m1 m1Var = jVar.f21605q0;
                                                if (m1Var != null) {
                                                    jVar.t0().F.f0(0, (intValue5 + m1Var.f38760g1) - jVar.f21589b1, false);
                                                } else {
                                                    Intrinsics.k("productListViewModel");
                                                    throw null;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        new Handler(Looper.getMainLooper()).postDelayed(new ko.i(jVar, i10), 600L);
    }

    public final void A0(int i10) {
        t0().C.setVisibility(0);
        ViewGroup.LayoutParams layoutParams = t0().C.getLayoutParams();
        Intrinsics.d(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.topMargin = i10;
        t0().C.setLayoutParams(marginLayoutParams);
    }

    @Override // androidx.fragment.app.Fragment
    public final void I(int i10, int i11, Intent intent) {
        super.I(i10, i11, intent);
        if (i10 == 1 && i11 == -1) {
            m1 m1Var = this.f21605q0;
            zl.c cVar = null;
            if (m1Var != null) {
                if (m1Var instanceof zl.c) {
                    cVar = (zl.c) m1Var;
                }
                if (cVar != null) {
                    cVar.e0(y8.c.O2O);
                    return;
                }
                return;
            }
            Intrinsics.k("productListViewModel");
            throw null;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(35:1|(1:270)|5|(1:7)(1:269)|8|(1:10)(1:268)|11|(3:13|(3:15|(5:17|(1:19)(1:243)|20|(2:22|(2:24|(1:26)(2:238|239))(2:240|241))(1:242)|27)(1:244)|(1:29)(2:236|237))(1:245)|30)(4:246|(1:267)(2:250|(1:266)(1:254))|255|(5:257|(1:259)|260|(1:262)|263)(2:264|265))|31|(1:235)(1:35)|36|(2:38|(2:40|(2:42|(2:44|(2:46|(21:48|49|(1:227)(1:53)|54|(2:56|(2:58|(2:60|(2:62|(2:64|(5:66|(2:69|67)|70|71|(1:73)(2:74|75))(2:77|(1:79)(2:80|81))))(2:82|83)))(2:84|85))|86|(1:226)(1:90)|(2:92|(2:94|(2:96|(2:98|(12:100|(5:102|(2:105|103)|106|107|(1:109)(2:214|215))(2:216|(1:218)(2:219|220))|110|(1:213)(1:114)|(2:116|(2:118|(2:120|(2:122|(2:124|(5:126|(5:129|(2:132|130)|133|134|127)|135|136|(1:138)(2:139|140))(5:141|(2:144|142)|145|146|(1:148)(2:149|150))))(2:151|152)))(2:153|154))|155|156|157|(1:211)|(2:162|(2:164|(3:166|(1:168)(1:170)|169))(2:171|172))|173|(4:175|(3:191|(1:193)(1:195)|194)|196|(4:198|(1:200)|201|(2:203|204)(2:205|206))(2:207|208))(2:209|210)))(2:221|222)))(2:223|224))|225|110|(1:112)|213|(0)|155|156|157|(1:159)|211|(0)|173|(0)(0))(2:228|229)))(2:230|231)))(2:232|233))|234|49|(1:51)|227|54|(0)|86|(1:88)|226|(0)|225|110|(0)|213|(0)|155|156|157|(0)|211|(0)|173|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x06ce, code lost:
    
        java.lang.System.out.println((java.lang.Object) "NumberFormat Exception: invalid input string");
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0578  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x0691 A[Catch: NumberFormatException -> 0x06ce, TryCatch #0 {NumberFormatException -> 0x06ce, blocks: (B:157:0x0689, B:159:0x0691, B:162:0x069a, B:164:0x069e, B:166:0x06a6, B:168:0x06b2, B:169:0x06bc, B:171:0x06c9, B:172:0x06cd), top: B:156:0x0689 }] */
    /* JADX WARN: Removed duplicated region for block: B:162:0x069a A[Catch: NumberFormatException -> 0x06ce, TryCatch #0 {NumberFormatException -> 0x06ce, blocks: (B:157:0x0689, B:159:0x0691, B:162:0x069a, B:164:0x069e, B:166:0x06a6, B:168:0x06b2, B:169:0x06bc, B:171:0x06c9, B:172:0x06cd), top: B:156:0x0689 }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x06d9  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x07be  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x04b1  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void J(@NotNull Context context) {
        String str;
        Serializable serializable;
        im.e eVar;
        x3 x3Var;
        String str2;
        String str3;
        an.d0 d0Var;
        ts.h<?>[] hVarArr;
        h1.n nVar;
        x3 x3Var2;
        boolean z10;
        boolean z11;
        String str4;
        boolean z12;
        String str5;
        boolean z13;
        String str6;
        String str7;
        boolean z14;
        m1 m1Var;
        List<e.a> list;
        List<e.d> list2;
        List<e.b> list3;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        Boolean bool4;
        Integer num;
        String str8;
        Integer num2;
        x3 x3Var3;
        Unit unit;
        hr.f0 P3;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        Bundle bundle = this.f3302i;
        if (bundle == null || (str = bundle.getString("screenContext")) == null) {
            str = "Other";
        }
        this.f21613y0 = c.valueOf(str);
        Bundle bundle2 = this.f3302i;
        if (bundle2 != null) {
            serializable = bundle2.getSerializable("search_kind");
        } else {
            serializable = null;
        }
        if (serializable instanceof im.e) {
            eVar = (im.e) serializable;
        } else {
            eVar = null;
        }
        this.A0 = eVar;
        int i10 = d.f21623a[this.f21613y0.ordinal()];
        an.d0 d0Var2 = this.I0;
        ts.h<?>[] hVarArr2 = f21587i1;
        if (i10 != 1) {
            if (i10 != 2) {
                r0.b y02 = y0();
                Fragment h02 = h0();
                this.f21606r0 = (k3) a2.p.d(h02, "requireParentFragment(...)", h02, y02, k3.class);
                zl.c cVar = (zl.c) new androidx.lifecycle.r0(this, y0()).a(zl.c.class);
                cVar.f38749a0 = Integer.valueOf(w0());
                Integer num3 = (Integer) this.C0.getValue();
                if (num3 != null) {
                    c.C0550c taxonomyPath = new c.C0550c(num3.intValue(), (Integer) this.D0.getValue(), (Integer) this.E0.getValue());
                    String x02 = x0();
                    String str9 = (String) this.G0.getValue();
                    y8.c storeSelectionScenario = (y8.c) d0Var2.a(this, hVarArr2[1]);
                    String str10 = (String) this.F0.getValue();
                    Integer valueOf = Integer.valueOf(w0());
                    Intrinsics.checkNotNullParameter(taxonomyPath, "taxonomyPath");
                    Intrinsics.checkNotNullParameter(storeSelectionScenario, "storeSelectionScenario");
                    cVar.e0(storeSelectionScenario);
                    cVar.f38770l1 = valueOf;
                    cVar.D1 = taxonomyPath;
                    if (x02 == null) {
                        cVar.f38542z1 = c.b.LIST_FOR_CATEGORY;
                    } else {
                        cVar.f38542z1 = c.b.LIST_FOR_TARGETKEY;
                        cVar.A1 = x02;
                    }
                    cVar.B1 = str9;
                    cVar.C1 = str10;
                    int i11 = c.d.f38548a[cVar.f38542z1.ordinal()];
                    if (i11 != 1) {
                        if (i11 == 2) {
                            zl.i0 i0Var = cVar.f38531m1;
                            int i12 = cVar.b0().f38545a;
                            Integer num4 = cVar.b0().f38546b;
                            if (num4 != null) {
                                P3 = i0Var.D1(i12, num4.intValue(), cVar.b0().f38547c, null, cVar.f38770l1);
                            } else {
                                throw new IllegalStateException("Required value was null.".toString());
                            }
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        String str11 = cVar.A1;
                        Intrinsics.c(str11);
                        P3 = cVar.f38531m1.P3(Integer.valueOf(cVar.b0().f38545a), str11);
                    }
                    hr.s0 x10 = P3.r(cVar.f38533o1).x(cVar.f38534p1);
                    Intrinsics.checkNotNullExpressionValue(x10, "subscribeOn(...)");
                    or.a.a(or.c.h(x10, zl.h.f38651a, null, new zl.i(cVar), 2), cVar.f29715i);
                    h1.o<gk.w> oVar = cVar.G0;
                    oVar.h(new zl.g(oVar, cVar));
                    cVar.R.c(zl.b.f38525b);
                    cVar.T.c(new em.f("", "", "", "", "", ""));
                    unit = Unit.f21786a;
                } else {
                    unit = null;
                }
                if (unit != null) {
                    this.f21607s0 = cVar;
                    x3Var3 = cVar;
                } else {
                    throw new IllegalStateException("If isCategory is true, taxonomyPath must not be null.");
                }
            } else {
                r0.b y03 = y0();
                androidx.fragment.app.v f02 = f0();
                this.f21606r0 = (k3) a2.p.e(f02, "requireActivity(...)", f02, y03, k3.class);
                r0.b y04 = y0();
                androidx.fragment.app.v f03 = f0();
                t3 t3Var = (t3) a2.p.e(f03, "requireActivity(...)", f03, y04, t3.class);
                hr.s0 x11 = t3Var.f38932m1.O4().r(t3Var.f38933n1).x(t3Var.f38934o1);
                Intrinsics.checkNotNullExpressionValue(x11, "subscribeOn(...)");
                or.a.a(or.c.h(x11, r3.f38916a, null, new s3(t3Var), 2), t3Var.f29715i);
                x3Var3 = t3Var;
            }
            nVar = null;
            d0Var = d0Var2;
            hVarArr = hVarArr2;
            str3 = "";
            str2 = "requireActivity(...)";
            x3Var2 = x3Var3;
        } else {
            Fragment fragment = this.D;
            if (fragment != null && (fragment instanceof ko.p0)) {
                Fragment fragment2 = ((ko.p0) fragment).D;
                if (fragment2 != null && (fragment2 instanceof g2)) {
                    x3Var = (x3) new androidx.lifecycle.r0(fragment2, y0()).a(x3.class);
                } else {
                    r0.b y05 = y0();
                    androidx.fragment.app.v f04 = f0();
                    x3Var = (x3) a2.p.e(f04, "requireActivity(...)", f04, y05, x3.class);
                }
            } else {
                r0.b y06 = y0();
                androidx.fragment.app.v f05 = f0();
                x3Var = (x3) a2.p.e(f05, "requireActivity(...)", f05, y06, x3.class);
            }
            String screen = (String) this.J0.getValue();
            if (screen != null) {
                String str12 = (String) this.K0.getValue();
                String scheme = (String) this.L0.getValue();
                if (scheme == null) {
                    scheme = "";
                }
                String str13 = (String) this.M0.getValue();
                String str14 = (String) this.N0.a(this, hVarArr2[2]);
                String str15 = (String) this.O0.a(this, hVarArr2[3]);
                String str16 = (String) this.P0.a(this, hVarArr2[4]);
                Boolean bool5 = (Boolean) this.V0.getValue();
                String screenType = (String) this.W0.getValue();
                if (screenType == null) {
                    screenType = "";
                }
                str2 = "requireActivity(...)";
                Boolean bool6 = (Boolean) this.X0.getValue();
                str3 = "";
                Boolean bool7 = (Boolean) this.Y0.getValue();
                d0Var = d0Var2;
                x3Var.getClass();
                hVarArr = hVarArr2;
                Intrinsics.checkNotNullParameter(screen, "screen");
                Intrinsics.checkNotNullParameter(scheme, "scheme");
                Intrinsics.checkNotNullParameter(screenType, "screenType");
                x3Var.r1 = screen;
                x3Var.f39008s1 = str12;
                x3Var.t1 = scheme;
                x3Var.f39009u1 = str13;
                x3Var.f39010v1 = str16;
                x3Var.f39011w1 = 30;
                x3Var.f39006p1.s(str15);
                x3Var.f39007q1.s(Boolean.valueOf(lj.o0.f(str14)));
                x3Var.f39012x1 = bool5;
                x3Var.f39013y1 = screenType;
                x3Var.f39014z1 = bool6;
                x3Var.A1 = bool7;
                hr.s0 x12 = x3Var.f39003m1.D(screenType).r(x3Var.f39004n1).x(x3Var.f39005o1);
                Intrinsics.checkNotNullExpressionValue(x12, "subscribeOn(...)");
                or.a.a(or.c.h(x12, v3.f38972a, null, new w3(x3Var), 2), x3Var.f29715i);
                nVar = null;
                x3Var2 = x3Var;
            } else {
                throw new IllegalStateException("Required value was null.".toString());
            }
        }
        this.f21605q0 = x3Var2;
        m1.H(x3Var2, nVar, (y8.c) d0Var.a(this, hVarArr[1]), 1);
        yr.d dVar = this.U0;
        String str17 = (String) dVar.getValue();
        boolean z15 = false;
        if (str17 != null && str17.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            m1 m1Var2 = this.f21605q0;
            if (m1Var2 != null) {
                List<e.d> list4 = m1Var2.D.f15070b;
                Intrinsics.c(list4);
                if (list4.isEmpty()) {
                    m1 m1Var3 = this.f21605q0;
                    if (m1Var3 != null) {
                        Boolean bool8 = m1Var3.R0.f15070b;
                        Intrinsics.c(bool8);
                        if (!bool8.booleanValue()) {
                            String str18 = (String) dVar.getValue();
                            Intrinsics.c(str18);
                            String str19 = (String) kotlin.text.r.L(str18, new String[]{"-"}).get(0);
                            String str20 = (String) dVar.getValue();
                            Intrinsics.c(str20);
                            String str21 = (String) kotlin.text.r.L(str20, new String[]{"-"}).get(1);
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(new e.d(Float.parseFloat(str19), 0, false));
                            z11 = true;
                            arrayList.add(new e.d(Float.parseFloat(str21), 1, false));
                            m1 m1Var4 = this.f21605q0;
                            if (m1Var4 != null) {
                                m1Var4.D.s(arrayList);
                                yr.d dVar2 = this.Q0;
                                str4 = (String) dVar2.getValue();
                                if (str4 == null && str4.length() != 0) {
                                    z12 = false;
                                } else {
                                    z12 = z11;
                                }
                                if (!z12) {
                                    m1 m1Var5 = this.f21605q0;
                                    if (m1Var5 != null) {
                                        List<e.a> list5 = m1Var5.B.f15070b;
                                        Intrinsics.c(list5);
                                        if (list5.isEmpty()) {
                                            m1 m1Var6 = this.f21605q0;
                                            if (m1Var6 != null) {
                                                Boolean bool9 = m1Var6.P0.f15070b;
                                                Intrinsics.c(bool9);
                                                if (!bool9.booleanValue()) {
                                                    String str22 = (String) dVar2.getValue();
                                                    Intrinsics.c(str22);
                                                    if (kotlin.text.r.q(str22, ",", false)) {
                                                        ArrayList arrayList2 = new ArrayList();
                                                        String str23 = (String) dVar2.getValue();
                                                        Intrinsics.c(str23);
                                                        List L = kotlin.text.r.L(str23, new String[]{","});
                                                        ArrayList arrayList3 = new ArrayList(zr.q.i(L));
                                                        Iterator it = L.iterator();
                                                        while (it.hasNext()) {
                                                            arrayList3.add(Boolean.valueOf(arrayList2.add(new e.a("", "", null, "", (String) it.next()))));
                                                        }
                                                        m1 m1Var7 = this.f21605q0;
                                                        if (m1Var7 != null) {
                                                            m1Var7.B.s(arrayList2);
                                                        } else {
                                                            Intrinsics.k("productListViewModel");
                                                            throw null;
                                                        }
                                                    } else {
                                                        ArrayList arrayList4 = new ArrayList();
                                                        String str24 = (String) dVar2.getValue();
                                                        Intrinsics.c(str24);
                                                        arrayList4.add(new e.a("", "", null, "", str24));
                                                        m1 m1Var8 = this.f21605q0;
                                                        if (m1Var8 != null) {
                                                            m1Var8.B.s(arrayList4);
                                                        } else {
                                                            Intrinsics.k("productListViewModel");
                                                            throw null;
                                                        }
                                                    }
                                                }
                                            } else {
                                                Intrinsics.k("productListViewModel");
                                                throw null;
                                            }
                                        }
                                    } else {
                                        Intrinsics.k("productListViewModel");
                                        throw null;
                                    }
                                }
                                yr.d dVar3 = this.R0;
                                str5 = (String) dVar3.getValue();
                                if (str5 == null && str5.length() != 0) {
                                    z13 = false;
                                } else {
                                    z13 = z11;
                                }
                                if (!z13) {
                                    m1 m1Var9 = this.f21605q0;
                                    if (m1Var9 != null) {
                                        List<e.b> list6 = m1Var9.H.f15070b;
                                        Intrinsics.c(list6);
                                        if (list6.isEmpty()) {
                                            m1 m1Var10 = this.f21605q0;
                                            if (m1Var10 != null) {
                                                Boolean bool10 = m1Var10.Q0.f15070b;
                                                Intrinsics.c(bool10);
                                                if (!bool10.booleanValue()) {
                                                    String str25 = (String) dVar3.getValue();
                                                    Intrinsics.c(str25);
                                                    if (kotlin.text.r.q(str25, ",", false)) {
                                                        ArrayList arrayList5 = new ArrayList();
                                                        String str26 = (String) dVar3.getValue();
                                                        Intrinsics.c(str26);
                                                        List L2 = kotlin.text.r.L(str26, new String[]{","});
                                                        ArrayList arrayList6 = new ArrayList(zr.q.i(L2));
                                                        Iterator it2 = L2.iterator();
                                                        while (it2.hasNext()) {
                                                            arrayList6.add(Boolean.valueOf(arrayList5.add(new e.b((String) it2.next(), str3))));
                                                        }
                                                        str6 = str3;
                                                        m1 m1Var11 = this.f21605q0;
                                                        if (m1Var11 != null) {
                                                            m1Var11.H.s(arrayList5);
                                                        } else {
                                                            Intrinsics.k("productListViewModel");
                                                            throw null;
                                                        }
                                                    } else {
                                                        str6 = str3;
                                                        ArrayList arrayList7 = new ArrayList();
                                                        String str27 = (String) dVar3.getValue();
                                                        Intrinsics.c(str27);
                                                        arrayList7.add(new e.b(str27, str6));
                                                        m1 m1Var12 = this.f21605q0;
                                                        if (m1Var12 != null) {
                                                            m1Var12.H.s(arrayList7);
                                                        } else {
                                                            Intrinsics.k("productListViewModel");
                                                            throw null;
                                                        }
                                                    }
                                                    yr.d dVar4 = this.S0;
                                                    str7 = (String) dVar4.getValue();
                                                    if (str7 == null && str7.length() != 0) {
                                                        z14 = false;
                                                    } else {
                                                        z14 = z11;
                                                    }
                                                    if (!z14) {
                                                        m1 m1Var13 = this.f21605q0;
                                                        if (m1Var13 != null) {
                                                            List<e.f> list7 = m1Var13.C.f15070b;
                                                            Intrinsics.c(list7);
                                                            if (list7.isEmpty()) {
                                                                m1 m1Var14 = this.f21605q0;
                                                                if (m1Var14 != null) {
                                                                    Boolean bool11 = m1Var14.S0.f15070b;
                                                                    Intrinsics.c(bool11);
                                                                    if (!bool11.booleanValue()) {
                                                                        String str28 = (String) dVar4.getValue();
                                                                        Intrinsics.c(str28);
                                                                        if (kotlin.text.r.q(str28, ",", false)) {
                                                                            ArrayList arrayList8 = new ArrayList();
                                                                            String str29 = (String) dVar4.getValue();
                                                                            Intrinsics.c(str29);
                                                                            List L3 = kotlin.text.r.L(str29, new String[]{","});
                                                                            ArrayList arrayList9 = new ArrayList(zr.q.i(L3));
                                                                            Iterator it3 = L3.iterator();
                                                                            while (it3.hasNext()) {
                                                                                List b9 = zr.o.b((String) it3.next());
                                                                                ArrayList arrayList10 = new ArrayList(zr.q.i(b9));
                                                                                Iterator it4 = b9.iterator();
                                                                                while (it4.hasNext()) {
                                                                                    arrayList10.add((String) it4.next());
                                                                                }
                                                                                arrayList9.add(Boolean.valueOf(arrayList8.add(new e.f(str6, zr.z.R(arrayList10)))));
                                                                            }
                                                                            m1 m1Var15 = this.f21605q0;
                                                                            if (m1Var15 != null) {
                                                                                m1Var15.C.s(arrayList8);
                                                                            } else {
                                                                                Intrinsics.k("productListViewModel");
                                                                                throw null;
                                                                            }
                                                                        } else {
                                                                            ArrayList arrayList11 = new ArrayList();
                                                                            String str30 = (String) dVar4.getValue();
                                                                            Intrinsics.c(str30);
                                                                            List b10 = zr.o.b(str30);
                                                                            ArrayList arrayList12 = new ArrayList(zr.q.i(b10));
                                                                            Iterator it5 = b10.iterator();
                                                                            while (it5.hasNext()) {
                                                                                arrayList12.add((String) it5.next());
                                                                            }
                                                                            arrayList11.add(new e.f(str6, zr.z.R(arrayList12)));
                                                                            m1 m1Var16 = this.f21605q0;
                                                                            if (m1Var16 != null) {
                                                                                m1Var16.C.s(arrayList11);
                                                                            } else {
                                                                                Intrinsics.k("productListViewModel");
                                                                                throw null;
                                                                            }
                                                                        }
                                                                    }
                                                                } else {
                                                                    Intrinsics.k("productListViewModel");
                                                                    throw null;
                                                                }
                                                            }
                                                        } else {
                                                            Intrinsics.k("productListViewModel");
                                                            throw null;
                                                        }
                                                    }
                                                    yr.d dVar5 = this.T0;
                                                    str8 = (String) dVar5.getValue();
                                                    if (str8 != null || str8.length() == 0) {
                                                        z15 = z11;
                                                    }
                                                    if (!z15) {
                                                        m1 m1Var17 = this.f21605q0;
                                                        if (m1Var17 != null) {
                                                            h1.o<gk.w> oVar2 = m1Var17.G0;
                                                            if (oVar2.f15070b == gk.w.RECOMMENDED) {
                                                                gk.w[] values = gk.w.values();
                                                                String str31 = (String) dVar5.getValue();
                                                                if (str31 != null) {
                                                                    num2 = Integer.valueOf(Integer.parseInt(str31));
                                                                } else {
                                                                    num2 = null;
                                                                }
                                                                Intrinsics.c(num2);
                                                                oVar2.s(values[num2.intValue()]);
                                                            }
                                                        } else {
                                                            Intrinsics.k("productListViewModel");
                                                            throw null;
                                                        }
                                                    }
                                                    m1Var = this.f21605q0;
                                                    if (m1Var != null) {
                                                        Integer num5 = m1Var.f38749a0;
                                                        List<e.f> list8 = m1Var.C.f15070b;
                                                        if (list8 != null && (list = m1Var.B.f15070b) != null && (list2 = m1Var.D.f15070b) != null && (list3 = m1Var.H.f15070b) != null && (bool = m1Var.P0.f15070b) != null && (bool2 = m1Var.S0.f15070b) != null && (bool3 = m1Var.R0.f15070b) != null && (bool4 = m1Var.Q0.f15070b) != null) {
                                                            f3 f3Var = m1Var.f38780s;
                                                            e.c cVar2 = m1Var.A.f15070b;
                                                            if (cVar2 != null) {
                                                                num = Integer.valueOf(cVar2.getCode());
                                                            } else {
                                                                num = null;
                                                            }
                                                            f3Var.a(num5, num, list8, list, list2, list3, m1Var.L, m1Var.f38755d0, bool.booleanValue(), bool2.booleanValue(), bool3.booleanValue(), bool4.booleanValue());
                                                        }
                                                        r0.b y07 = y0();
                                                        androidx.fragment.app.v f06 = f0();
                                                        String str32 = str2;
                                                        this.f21608t0 = (rk.d) a2.p.e(f06, str32, f06, y07, rk.d.class);
                                                        r0.b y08 = y0();
                                                        androidx.fragment.app.v f07 = f0();
                                                        this.f21609u0 = (um.z) a2.p.e(f07, str32, f07, y08, um.z.class);
                                                        m1 m1Var18 = this.f21605q0;
                                                        if (m1Var18 != null) {
                                                            m1Var18.f38749a0 = Integer.valueOf(w0());
                                                            k3 k3Var = this.f21606r0;
                                                            if (k3Var != null) {
                                                                tr.a<Integer> aVar = k3Var.E;
                                                                or.a.a(or.c.h(a2.p.h(a2.p.g(aVar, aVar, "hide(...)"), "observeOn(...)"), q.f21654a, null, new r(), 2), this.f21611w0);
                                                            }
                                                            q8.a1 a1Var = this.f21599k0;
                                                            if (a1Var != null) {
                                                                this.f21600l0 = lj.l0.a(a1Var);
                                                                return;
                                                            } else {
                                                                Intrinsics.k("regionPreferences");
                                                                throw null;
                                                            }
                                                        }
                                                        Intrinsics.k("productListViewModel");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("productListViewModel");
                                                    throw null;
                                                }
                                            } else {
                                                Intrinsics.k("productListViewModel");
                                                throw null;
                                            }
                                        }
                                    } else {
                                        Intrinsics.k("productListViewModel");
                                        throw null;
                                    }
                                }
                                str6 = str3;
                                yr.d dVar42 = this.S0;
                                str7 = (String) dVar42.getValue();
                                if (str7 == null) {
                                }
                                z14 = z11;
                                if (!z14) {
                                }
                                yr.d dVar52 = this.T0;
                                str8 = (String) dVar52.getValue();
                                if (str8 != null) {
                                }
                                z15 = z11;
                                if (!z15) {
                                }
                                m1Var = this.f21605q0;
                                if (m1Var != null) {
                                }
                            } else {
                                Intrinsics.k("productListViewModel");
                                throw null;
                            }
                        }
                    } else {
                        Intrinsics.k("productListViewModel");
                        throw null;
                    }
                }
            } else {
                Intrinsics.k("productListViewModel");
                throw null;
            }
        }
        z11 = true;
        yr.d dVar22 = this.Q0;
        str4 = (String) dVar22.getValue();
        if (str4 == null) {
        }
        z12 = z11;
        if (!z12) {
        }
        yr.d dVar32 = this.R0;
        str5 = (String) dVar32.getValue();
        if (str5 == null) {
        }
        z13 = z11;
        if (!z13) {
        }
        str6 = str3;
        yr.d dVar422 = this.S0;
        str7 = (String) dVar422.getValue();
        if (str7 == null) {
        }
        z14 = z11;
        if (!z14) {
        }
        yr.d dVar522 = this.T0;
        str8 = (String) dVar522.getValue();
        if (str8 != null) {
        }
        z15 = z11;
        if (!z15) {
        }
        m1Var = this.f21605q0;
        if (m1Var != null) {
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        Unit unit;
        String str;
        super.K(bundle);
        m1 m1Var = this.f21605q0;
        Integer num = null;
        if (m1Var != null) {
            Integer num2 = (Integer) this.C0.getValue();
            Integer num3 = (Integer) this.D0.getValue();
            Integer num4 = (Integer) this.E0.getValue();
            m1Var.W = num2;
            m1Var.X = num3;
            m1Var.Y = num4;
            zl.c cVar = this.f21607s0;
            if (cVar != null && cVar.f38542z1 == c.b.LIST_FOR_CATEGORY && (str = cVar.C1) != null) {
                xq.b v4 = cVar.f38531m1.F2(str).r(cVar.f38533o1).v(new zl.d(cVar), zl.e.f38572a, ar.a.f6228c);
                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                or.a.a(v4, cVar.I1);
            }
            zl.c cVar2 = this.f21607s0;
            if (cVar2 != null) {
                cVar2.a0(true);
                unit = Unit.f21786a;
            } else {
                unit = null;
            }
            if (unit == null) {
                m1 m1Var2 = this.f21605q0;
                if (m1Var2 != null) {
                    zl.c cVar3 = this.f21607s0;
                    if (cVar3 != null) {
                        num = cVar3.f38770l1;
                    }
                    m1.x(m1Var2, false, false, null, num, false, 44);
                    return;
                }
                Intrinsics.k("productListViewModel");
                throw null;
            }
            return;
        }
        Intrinsics.k("productListViewModel");
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v13, types: [androidx.recyclerview.widget.RecyclerView$m, T, ko.o] */
    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        hr.l a10;
        hr.l a11;
        hr.l a12;
        hr.l a13;
        hr.l a14;
        hr.l a15;
        hr.l a16;
        hr.l a17;
        hr.l a18;
        tr.b<y9.g> bVar;
        tr.b<zl.g0> bVar2;
        tr.a<Pair<am.g, String>> aVar;
        tr.a<Pair<List<ek.n>, Boolean>> aVar2;
        tr.a<ek.q> aVar3;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        super.K(bundle);
        m1 m1Var = this.f21605q0;
        if (m1Var != null) {
            or.a.a(or.c.h(m1Var.f38774p.i(), null, null, y1.f39027a, 3), m1Var.f29715i);
            m1 m1Var2 = this.f21605q0;
            if (m1Var2 != null) {
                m1Var2.D0.s(this.f21613y0.hasSortAndFilter());
                m1 m1Var3 = this.f21605q0;
                if (m1Var3 != null) {
                    m1Var3.E0.s(this.f21613y0.showShadow());
                    int i10 = ew.Q;
                    DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
                    ew ewVar = (ew) h1.v.Y(inflater, R.layout.view_product_list_container, viewGroup, false, null);
                    Intrinsics.checkNotNullExpressionValue(ewVar, "inflate(...)");
                    this.f21612x0.b(this, f21587i1[0], ewVar);
                    ew t02 = t0();
                    m1 m1Var4 = this.f21605q0;
                    if (m1Var4 != null) {
                        t02.o0(m1Var4);
                        ew t03 = t0();
                        rk.d dVar = this.f21608t0;
                        if (dVar != null) {
                            t03.n0(dVar);
                            t0().M.setColorSchemeResources(android.R.color.black);
                            t0().N.setColorSchemeResources(android.R.color.black);
                            yr.d a19 = yr.e.a(new x0());
                            zl.c cVar = this.f21607s0;
                            xq.a aVar4 = this.f21611w0;
                            if (cVar != null) {
                                int integer = x().getInteger(R.integer.product_search_category_list_column_num);
                                Context g02 = g0();
                                Intrinsics.checkNotNullExpressionValue(g02, "requireContext(...)");
                                OkHttpClient okHttpClient = this.f21603o0;
                                if (okHttpClient != null) {
                                    boolean f10 = lj.o0.f(x0());
                                    s1 s1Var = this.f21600l0;
                                    if (s1Var != null) {
                                        this.Z0 = new mo.e0(new ko.b(integer, cVar, g02, okHttpClient, f10, s1Var, this.f21611w0), cVar, aVar4);
                                        Unit unit = Unit.f21786a;
                                    } else {
                                        Intrinsics.k("region");
                                        throw null;
                                    }
                                } else {
                                    Intrinsics.k("videoOkHttpClient");
                                    throw null;
                                }
                            }
                            no.h hVar = (no.h) a19.getValue();
                            RecyclerView productList = t0().E;
                            Intrinsics.checkNotNullExpressionValue(productList, "productList");
                            hVar.P(productList);
                            no.h hVar2 = (no.h) a19.getValue();
                            RecyclerView productList2 = t0().E;
                            Intrinsics.checkNotNullExpressionValue(productList2, "productList");
                            hVar2.A(new a(productList2));
                            ms.y yVar = new ms.y();
                            RecyclerView productList3 = t0().E;
                            Intrinsics.checkNotNullExpressionValue(productList3, "productList");
                            RecyclerView productList4 = t0().E;
                            Intrinsics.checkNotNullExpressionValue(productList4, "productList");
                            ?? oVar = new ko.o(productList3, new d9.r(productList4, (no.h) a19.getValue(), t0().K));
                            yVar.f23716a = oVar;
                            t0().E.h(oVar);
                            Unit unit2 = Unit.f21786a;
                            mo.e0 e0Var = this.Z0;
                            if (e0Var != null) {
                                RecyclerView recyclerView = t0().F;
                                Intrinsics.checkNotNullExpressionValue(recyclerView, "productListPLPTemplate");
                                Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                                recyclerView.setItemViewCacheSize(20);
                                recyclerView.setAdapter(e0Var);
                                recyclerView.getContext();
                                PagingAdapter.ScrollControlLayoutManager scrollControlLayoutManager = new PagingAdapter.ScrollControlLayoutManager(e0Var.f14957f);
                                scrollControlLayoutManager.U = true;
                                recyclerView.setLayoutManager(scrollControlLayoutManager);
                                scrollControlLayoutManager.S = e0Var.f14959i;
                                recyclerView.setItemAnimator(null);
                                recyclerView.i(new mo.d0(e0Var));
                            }
                            mo.e0 e0Var2 = this.Z0;
                            if (e0Var2 != null) {
                                RecyclerView productListPLPTemplate = t0().F;
                                Intrinsics.checkNotNullExpressionValue(productListPLPTemplate, "productListPLPTemplate");
                                e0Var2.A(new a(productListPLPTemplate));
                            }
                            t0().F.i(new r0());
                            mo.e0 e0Var3 = this.Z0;
                            if (e0Var3 != null) {
                                RecyclerView productListPLPTemplate2 = t0().F;
                                Intrinsics.checkNotNullExpressionValue(productListPLPTemplate2, "productListPLPTemplate");
                                RecyclerView productListPLPTemplate3 = t0().F;
                                Intrinsics.checkNotNullExpressionValue(productListPLPTemplate3, "productListPLPTemplate");
                                ko.o oVar2 = new ko.o(productListPLPTemplate2, new d9.r(productListPLPTemplate3, e0Var3, t0().L));
                                this.f21588a1 = oVar2;
                                t0().F.h(oVar2);
                            }
                            or.a.a(u0().a(), aVar4);
                            zl.c cVar2 = this.f21607s0;
                            if (cVar2 != null && (aVar3 = cVar2.f38535q1) != null) {
                                or.a.a(or.c.h(aVar3.r(vq.b.a()), null, null, new s0(yVar), 3), aVar4);
                            }
                            zl.c cVar3 = this.f21607s0;
                            if (cVar3 != null && (aVar2 = cVar3.r1) != null) {
                                or.a.a(or.c.h(aVar2.r(vq.b.a()), null, null, new t0(), 3), aVar4);
                            }
                            zl.c cVar4 = this.f21607s0;
                            if (cVar4 != null && (aVar = cVar4.P) != null) {
                                or.a.a(or.c.h(aVar.r(vq.b.a()), null, null, new u0(), 3), aVar4);
                            }
                            m1 m1Var5 = this.f21605q0;
                            if (m1Var5 != null) {
                                hr.h0 r10 = m1Var5.U.r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                or.a.a(or.c.h(r10, null, null, new v0(yVar, a19), 3), aVar4);
                                or.a.a(or.c.h(a0.f.e(((no.h) a19.getValue()).f8179m, "observeOn(...)"), null, null, new w0(), 3), aVar4);
                                m1 m1Var6 = this.f21605q0;
                                if (m1Var6 != null) {
                                    hr.h0 r11 = m1Var6.f38769l0.r(vq.b.a());
                                    Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                    or.a.a(or.c.h(r11, null, null, new s(a19), 3), aVar4);
                                    m1 m1Var7 = this.f21605q0;
                                    if (m1Var7 != null) {
                                        or.a.a(or.c.h(m1Var7.s(), null, null, new t(), 3), aVar4);
                                        m1 m1Var8 = this.f21605q0;
                                        if (m1Var8 != null) {
                                            or.a.a(or.c.h(m1Var8.M0, null, null, new u(a19), 3), aVar4);
                                            k3 k3Var = this.f21606r0;
                                            if (k3Var != null) {
                                                tr.b<o1> bVar3 = k3Var.C;
                                                or.a.a(or.c.h(androidx.activity.b.b(bVar3, bVar3, "hide(...)"), null, null, new v(), 3), aVar4);
                                            }
                                            m1 m1Var9 = this.f21605q0;
                                            if (m1Var9 != null) {
                                                Resources x10 = x();
                                                Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                                                hr.s0 x11 = lj.k0.b(m1Var9.f38765j0, x10).x(sr.a.f31337c);
                                                Intrinsics.checkNotNullExpressionValue(x11, "subscribeOn(...)");
                                                or.a.a(or.c.h(x11, w.f21669a, null, new x(a19), 2), aVar4);
                                                m1 m1Var10 = this.f21605q0;
                                                if (m1Var10 != null) {
                                                    hr.h0 r12 = m1Var10.f38772n0.r(vq.b.a());
                                                    Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                                    a10 = an.p.a(r12, u0(), an.s.f1595a);
                                                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                                    hr.w0 y10 = a10.y(400L, timeUnit);
                                                    Intrinsics.checkNotNullExpressionValue(y10, "throttleFirst(...)");
                                                    or.a.a(or.c.h(y10, null, null, new y(), 3), aVar4);
                                                    m1 m1Var11 = this.f21605q0;
                                                    if (m1Var11 != null) {
                                                        hr.h0 r13 = m1Var11.f38777q0.r(vq.b.a());
                                                        Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                                        or.a.a(or.c.h(r13, null, null, new z(), 3), aVar4);
                                                        m1 m1Var12 = this.f21605q0;
                                                        if (m1Var12 != null) {
                                                            hr.h0 r14 = m1Var12.f38779r0.r(vq.b.a());
                                                            Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                                            or.a.a(or.c.h(r14, null, null, a0.f21616a, 3), aVar4);
                                                            m1 m1Var13 = this.f21605q0;
                                                            if (m1Var13 != null) {
                                                                hr.h0 r15 = m1Var13.f38781s0.r(vq.b.a());
                                                                Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                                                or.a.a(or.c.h(r15, null, null, new b0(), 3), aVar4);
                                                                final ms.w wVar = new ms.w();
                                                                final ms.w wVar2 = new ms.w();
                                                                t0().C.setOnTouchListener(new View.OnTouchListener() { // from class: ko.g
                                                                    @Override // android.view.View.OnTouchListener
                                                                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                                                                        j.b bVar4 = j.f21586h1;
                                                                        ms.w downX = ms.w.this;
                                                                        Intrinsics.checkNotNullParameter(downX, "$downX");
                                                                        ms.w downY = wVar2;
                                                                        Intrinsics.checkNotNullParameter(downY, "$downY");
                                                                        j this$0 = this;
                                                                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                                                                        int action = motionEvent.getAction();
                                                                        if (action != 0) {
                                                                            if (action != 1) {
                                                                                return false;
                                                                            }
                                                                            float x12 = motionEvent.getX();
                                                                            float y11 = motionEvent.getY();
                                                                            float f11 = downX.f23714a - x12;
                                                                            float f12 = downY.f23714a - y11;
                                                                            float f13 = 100;
                                                                            if (Math.abs(f11) >= f13 || Math.abs(f12) >= f13) {
                                                                                return true;
                                                                            }
                                                                            m1 m1Var14 = this$0.f21605q0;
                                                                            if (m1Var14 != null) {
                                                                                m1Var14.Q();
                                                                                k3 k3Var2 = this$0.f21606r0;
                                                                                if (k3Var2 == null) {
                                                                                    return true;
                                                                                }
                                                                                k3Var2.H.c(o1.f1589a);
                                                                                return true;
                                                                            }
                                                                            Intrinsics.k("productListViewModel");
                                                                            throw null;
                                                                        }
                                                                        downX.f23714a = motionEvent.getX();
                                                                        downY.f23714a = motionEvent.getY();
                                                                        return true;
                                                                    }
                                                                });
                                                                t0().J.setOnTouchListener(new View.OnTouchListener() { // from class: ko.h
                                                                    @Override // android.view.View.OnTouchListener
                                                                    public final boolean onTouch(View view, MotionEvent motionEvent) {
                                                                        j.b bVar4 = j.f21586h1;
                                                                        ms.w downX = ms.w.this;
                                                                        Intrinsics.checkNotNullParameter(downX, "$downX");
                                                                        ms.w downY = wVar2;
                                                                        Intrinsics.checkNotNullParameter(downY, "$downY");
                                                                        j this$0 = this;
                                                                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                                                                        int action = motionEvent.getAction();
                                                                        if (action != 0) {
                                                                            if (action != 1) {
                                                                                return false;
                                                                            }
                                                                            float x12 = motionEvent.getX();
                                                                            float y11 = motionEvent.getY();
                                                                            float f11 = downX.f23714a - x12;
                                                                            float f12 = downY.f23714a - y11;
                                                                            float f13 = 100;
                                                                            if (Math.abs(f11) >= f13 || Math.abs(f12) >= f13) {
                                                                                return true;
                                                                            }
                                                                            m1 m1Var14 = this$0.f21605q0;
                                                                            if (m1Var14 != null) {
                                                                                m1Var14.f38784u0.c(o1.f1589a);
                                                                                return true;
                                                                            }
                                                                            Intrinsics.k("productListViewModel");
                                                                            throw null;
                                                                        }
                                                                        downX.f23714a = motionEvent.getX();
                                                                        downY.f23714a = motionEvent.getY();
                                                                        return true;
                                                                    }
                                                                });
                                                                m1 m1Var14 = this.f21605q0;
                                                                if (m1Var14 != null) {
                                                                    hr.h0 r16 = m1Var14.f38783t0.r(vq.b.a());
                                                                    Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                                                                    or.a.a(or.c.h(r16, null, null, new c0(), 3), aVar4);
                                                                    m1 m1Var15 = this.f21605q0;
                                                                    if (m1Var15 != null) {
                                                                        hr.h0 r17 = m1Var15.f38784u0.r(vq.b.a());
                                                                        Intrinsics.checkNotNullExpressionValue(r17, "observeOn(...)");
                                                                        or.a.a(or.c.h(r17, null, null, new d0(), 3), aVar4);
                                                                        m1 m1Var16 = this.f21605q0;
                                                                        if (m1Var16 != null) {
                                                                            hr.h0 r18 = m1Var16.f38773o0.r(vq.b.a());
                                                                            Intrinsics.checkNotNullExpressionValue(r18, "observeOn(...)");
                                                                            a11 = an.p.a(r18, u0(), an.s.f1595a);
                                                                            hr.w0 y11 = a11.y(400L, timeUnit);
                                                                            Intrinsics.checkNotNullExpressionValue(y11, "throttleFirst(...)");
                                                                            or.a.a(or.c.h(y11, null, null, new e0(), 3), aVar4);
                                                                            m1 m1Var17 = this.f21605q0;
                                                                            if (m1Var17 != null) {
                                                                                hr.h0 r19 = m1Var17.f38775p0.r(vq.b.a());
                                                                                Intrinsics.checkNotNullExpressionValue(r19, "observeOn(...)");
                                                                                a12 = an.p.a(r19, u0(), an.s.f1595a);
                                                                                hr.w0 y12 = a12.y(400L, timeUnit);
                                                                                Intrinsics.checkNotNullExpressionValue(y12, "throttleFirst(...)");
                                                                                or.a.a(or.c.h(y12, null, null, new f0(), 3), aVar4);
                                                                                m1 m1Var18 = this.f21605q0;
                                                                                if (m1Var18 != null) {
                                                                                    hr.h0 r20 = m1Var18.Z.r(vq.b.a());
                                                                                    Intrinsics.checkNotNullExpressionValue(r20, "observeOn(...)");
                                                                                    a13 = an.p.a(r20, u0(), an.s.f1595a);
                                                                                    hr.w0 y13 = a13.y(400L, timeUnit);
                                                                                    Intrinsics.checkNotNullExpressionValue(y13, "throttleFirst(...)");
                                                                                    or.a.a(or.c.h(y13, null, null, new g0(), 3), aVar4);
                                                                                    m1 m1Var19 = this.f21605q0;
                                                                                    if (m1Var19 != null) {
                                                                                        hr.h0 r21 = m1Var19.f38788w0.r(vq.b.a());
                                                                                        Intrinsics.checkNotNullExpressionValue(r21, "observeOn(...)");
                                                                                        a14 = an.p.a(r21, u0(), an.s.f1595a);
                                                                                        or.a.a(or.c.h(a14, null, null, new h0(), 3), aVar4);
                                                                                        m1 m1Var20 = this.f21605q0;
                                                                                        if (m1Var20 != null) {
                                                                                            hr.h0 r22 = m1Var20.f38792y0.r(vq.b.a());
                                                                                            Intrinsics.checkNotNullExpressionValue(r22, "observeOn(...)");
                                                                                            a15 = an.p.a(r22, u0(), an.s.f1595a);
                                                                                            hr.w0 y14 = a15.y(400L, timeUnit);
                                                                                            Intrinsics.checkNotNullExpressionValue(y14, "throttleFirst(...)");
                                                                                            or.a.a(or.c.h(y14, null, null, new i0(), 3), aVar4);
                                                                                            m1 m1Var21 = this.f21605q0;
                                                                                            if (m1Var21 != null) {
                                                                                                hr.h0 r23 = m1Var21.f38794z0.r(vq.b.a());
                                                                                                Intrinsics.checkNotNullExpressionValue(r23, "observeOn(...)");
                                                                                                a16 = an.p.a(r23, u0(), an.s.f1595a);
                                                                                                hr.w0 y15 = a16.y(400L, timeUnit);
                                                                                                Intrinsics.checkNotNullExpressionValue(y15, "throttleFirst(...)");
                                                                                                or.a.a(or.c.h(y15, null, null, new j0(), 3), aVar4);
                                                                                                m1 m1Var22 = this.f21605q0;
                                                                                                if (m1Var22 != null) {
                                                                                                    hr.h0 r24 = m1Var22.f38790x0.r(vq.b.a());
                                                                                                    Intrinsics.checkNotNullExpressionValue(r24, "observeOn(...)");
                                                                                                    a17 = an.p.a(r24, u0(), an.s.f1595a);
                                                                                                    or.a.a(or.c.h(a17, null, null, new k0(), 3), aVar4);
                                                                                                    m1 m1Var23 = this.f21605q0;
                                                                                                    if (m1Var23 != null) {
                                                                                                        hr.h0 r25 = m1Var23.B0.r(vq.b.a());
                                                                                                        Intrinsics.checkNotNullExpressionValue(r25, "observeOn(...)");
                                                                                                        a18 = an.p.a(r25, u0(), an.s.f1595a);
                                                                                                        or.a.a(or.c.h(a18, null, null, new l0(), 3), aVar4);
                                                                                                        m1 m1Var24 = this.f21605q0;
                                                                                                        if (m1Var24 != null) {
                                                                                                            hr.h0 r26 = m1Var24.J.r(vq.b.a());
                                                                                                            Intrinsics.checkNotNullExpressionValue(r26, "observeOn(...)");
                                                                                                            or.a.a(or.c.h(r26, null, null, new m0(), 3), aVar4);
                                                                                                            i1 i1Var = this.f21604p0;
                                                                                                            if (i1Var != null) {
                                                                                                                hr.h0 r27 = i1Var.f1518e.r(vq.b.a());
                                                                                                                Intrinsics.checkNotNullExpressionValue(r27, "observeOn(...)");
                                                                                                                or.a.a(or.c.h(r27, null, null, new n0(), 3), aVar4);
                                                                                                                long integer2 = x().getInteger(R.integer.delay_ripple);
                                                                                                                m1 m1Var25 = this.f21605q0;
                                                                                                                if (m1Var25 != null) {
                                                                                                                    or.a.a(or.c.h(a0.a.g(m1Var25.f38753c0.y(400L, timeUnit).i(integer2, timeUnit), "observeOn(...)"), null, null, new o0(), 3), aVar4);
                                                                                                                    zl.c cVar5 = this.f21607s0;
                                                                                                                    a.h hVar3 = ar.a.f6228c;
                                                                                                                    a.m mVar = ar.a.f6230e;
                                                                                                                    if (cVar5 != null && (bVar2 = cVar5.C0) != null) {
                                                                                                                        or.a.a(bVar2.r(vq.b.a()).v(new p0(), mVar, hVar3), aVar4);
                                                                                                                    }
                                                                                                                    zl.c cVar6 = this.f21607s0;
                                                                                                                    if (cVar6 != null && (bVar = cVar6.G1) != null) {
                                                                                                                        or.a.a(bVar.r(vq.b.a()).v(new q0(), mVar, hVar3), aVar4);
                                                                                                                    }
                                                                                                                    if (w0() == 0) {
                                                                                                                        zl.c cVar7 = this.f21607s0;
                                                                                                                        if (cVar7 != null) {
                                                                                                                            cVar7.f38540x1 = true;
                                                                                                                        }
                                                                                                                        um.z zVar = this.f21609u0;
                                                                                                                        if (zVar != null) {
                                                                                                                            zVar.f32753p.A2(false);
                                                                                                                        } else {
                                                                                                                            Intrinsics.k("storeSelectionViewModel");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    t0().E.post(new androidx.activity.n(this, 17));
                                                                                                                    View view = t0().f15082e;
                                                                                                                    Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                                                                                                                    return view;
                                                                                                                }
                                                                                                                Intrinsics.k("productListViewModel");
                                                                                                                throw null;
                                                                                                            }
                                                                                                            Intrinsics.k("networkStateObserver");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        Intrinsics.k("productListViewModel");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    Intrinsics.k("productListViewModel");
                                                                                                    throw null;
                                                                                                }
                                                                                                Intrinsics.k("productListViewModel");
                                                                                                throw null;
                                                                                            }
                                                                                            Intrinsics.k("productListViewModel");
                                                                                            throw null;
                                                                                        }
                                                                                        Intrinsics.k("productListViewModel");
                                                                                        throw null;
                                                                                    }
                                                                                    Intrinsics.k("productListViewModel");
                                                                                    throw null;
                                                                                }
                                                                                Intrinsics.k("productListViewModel");
                                                                                throw null;
                                                                            }
                                                                            Intrinsics.k("productListViewModel");
                                                                            throw null;
                                                                        }
                                                                        Intrinsics.k("productListViewModel");
                                                                        throw null;
                                                                    }
                                                                    Intrinsics.k("productListViewModel");
                                                                    throw null;
                                                                }
                                                                Intrinsics.k("productListViewModel");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("productListViewModel");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("productListViewModel");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("productListViewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("productListViewModel");
                                                throw null;
                                            }
                                            Intrinsics.k("productListViewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("productListViewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("productListViewModel");
                                    throw null;
                                }
                                Intrinsics.k("productListViewModel");
                                throw null;
                            }
                            Intrinsics.k("productListViewModel");
                            throw null;
                        }
                        Intrinsics.k("bottomNavigationViewModel");
                        throw null;
                    }
                    Intrinsics.k("productListViewModel");
                    throw null;
                }
                Intrinsics.k("productListViewModel");
                throw null;
            }
            Intrinsics.k("productListViewModel");
            throw null;
        }
        Intrinsics.k("productListViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        mo.e0 e0Var = this.Z0;
        if (e0Var != null) {
            int m4 = e0Var.m();
            ArrayList arrayList = new ArrayList(m4);
            for (int i10 = 0; i10 < m4; i10++) {
                arrayList.add(e0Var.I(i10));
            }
            ArrayList<mo.s> arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof mo.s) {
                    arrayList2.add(next);
                }
            }
            for (mo.s sVar : arrayList2) {
                dn.b bVar = sVar.h;
                if (bVar != null) {
                    vt.a.f33658a.a("destroy VideoPlayer", new Object[0]);
                    bVar.b();
                }
                sVar.h = null;
            }
        }
        this.f21611w0.d();
        zl.c cVar = this.f21607s0;
        if (cVar != null) {
            cVar.f38536s1.d();
            cVar.I1.d();
        }
        rk.d dVar = this.f21608t0;
        if (dVar != null) {
            dVar.C.c(-1);
            this.M = true;
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void R(boolean z10) {
        lo.b bVar;
        if (s() instanceof HomeActivity) {
            androidx.fragment.app.v s10 = s();
            Intrinsics.d(s10, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity");
            if (((HomeActivity) s10).N.contains(ko.w.class.getSimpleName()) && (bVar = this.f21592e1) != null) {
                if (z10) {
                    if (bVar.D() && bVar.O != null) {
                        bVar.s0();
                        this.f21595g1 = true;
                        return;
                    }
                    return;
                }
                if (this.f21595g1) {
                    z0(this.f21594f1, bVar.E0, bVar.F0);
                    this.f21595g1 = false;
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        PagingAdapter.ScrollControlLayoutManager scrollControlLayoutManager;
        View B;
        mo.e0 e0Var = this.Z0;
        int i10 = 0;
        if (e0Var != null) {
            int m4 = e0Var.m();
            ArrayList arrayList = new ArrayList(m4);
            for (int i11 = 0; i11 < m4; i11++) {
                arrayList.add(e0Var.I(i11));
            }
            ArrayList<mo.s> arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof mo.s) {
                    arrayList2.add(next);
                }
            }
            for (mo.s sVar : arrayList2) {
                sVar.f23435i = false;
                sVar.A();
            }
        }
        RecyclerView.n layoutManager = t0().E.getLayoutManager();
        if (layoutManager instanceof PagingAdapter.ScrollControlLayoutManager) {
            scrollControlLayoutManager = (PagingAdapter.ScrollControlLayoutManager) layoutManager;
        } else {
            scrollControlLayoutManager = null;
        }
        if (scrollControlLayoutManager != null) {
            int Z0 = scrollControlLayoutManager.Z0();
            this.f21590c1 = Z0;
            if (Z0 >= 0 && (B = scrollControlLayoutManager.B(Z0)) != null) {
                i10 = B.getTop();
            }
            this.f21591d1 = i10;
        }
        this.M = true;
        rk.d dVar = this.f21608t0;
        if (dVar != null) {
            Integer F = dVar.f29744p.F();
            if (F == null) {
                F = -1;
            }
            dVar.C.c(F);
            rk.d dVar2 = this.f21608t0;
            if (dVar2 != null) {
                dVar2.t(-1);
                return;
            } else {
                Intrinsics.k("bottomNavigationViewModel");
                throw null;
            }
        }
        Intrinsics.k("bottomNavigationViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        zl.c cVar;
        String str;
        this.M = true;
        m1 m1Var = this.f21605q0;
        if (m1Var != null) {
            m1Var.Q();
            if (this.f21613y0 == c.Category) {
                m1 m1Var2 = this.f21605q0;
                if (m1Var2 != null) {
                    if (m1Var2 instanceof zl.c) {
                        cVar = (zl.c) m1Var2;
                    } else {
                        cVar = null;
                    }
                    if (cVar != null) {
                        hj.d dVar = cVar.f38785v;
                        Integer num = cVar.b0().f38547c;
                        if (num != null) {
                            str = num.toString();
                        } else {
                            str = null;
                        }
                        d.a.a(dVar, "APPCATEGORY", null, null, str, 6);
                    }
                } else {
                    Intrinsics.k("productListViewModel");
                    throw null;
                }
            }
            rk.d dVar2 = this.f21608t0;
            if (dVar2 != null) {
                hr.h0 r10 = dVar2.C.x(sr.a.f31337c).r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                or.a.a(or.c.h(r10, null, null, new ko.k(this), 3), this.f21611w0);
                mo.e0 e0Var = this.Z0;
                if (e0Var != null) {
                    int m4 = e0Var.m();
                    ArrayList arrayList = new ArrayList(m4);
                    for (int i10 = 0; i10 < m4; i10++) {
                        arrayList.add(e0Var.I(i10));
                    }
                    ArrayList<mo.s> arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (next instanceof mo.s) {
                            arrayList2.add(next);
                        }
                    }
                    for (mo.s sVar : arrayList2) {
                        if (sVar.f23437k) {
                            sVar.f23435i = true;
                            sVar.A();
                        }
                    }
                    return;
                }
                return;
            }
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
        Intrinsics.k("productListViewModel");
        throw null;
    }

    public final ew t0() {
        return (ew) this.f21612x0.a(this, f21587i1[0]);
    }

    @NotNull
    public final an.r u0() {
        an.r rVar = this.f21598j0;
        if (rVar != null) {
            return rVar;
        }
        Intrinsics.k("doubleClickPreventer");
        throw null;
    }

    @NotNull
    public final fn.a v0() {
        fn.a aVar = this.f21593f0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("navigator");
        throw null;
    }

    public final int w0() {
        return ((Number) this.H0.getValue()).intValue();
    }

    public final String x0() {
        return (String) this.B0.getValue();
    }

    @NotNull
    public final r0.b y0() {
        r0.b bVar = this.g0;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    public final void z0(ek.f fVar, int i10, int i11) {
        lo.b bVar;
        this.f21594f1 = fVar;
        lo.b bVar2 = new lo.b();
        bVar2.G0 = fVar;
        bVar2.H0 = null;
        bVar2.E0 = i10;
        bVar2.F0 = i11;
        this.f21592e1 = bVar2;
        if ((!bVar2.D()) && (bVar = this.f21592e1) != null) {
            bVar.z0(t(), "plpBottomSheet");
        }
    }
}
