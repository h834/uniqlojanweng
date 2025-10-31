package ko;

import an.h2;
import an.s1;
import android.content.res.Resources;
import android.os.Parcelable;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import gk.o;
import ij.b9;
import ij.gw;
import ij.iw;
import ij.kw;
import ij.p9;
import ij.r9;
import ij.vc;
import ij.y0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.m1;
import zl.y3;
import zl.z3;

/* compiled from: ProductListPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class t implements d9.g<zl.h0> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final m1 f21717a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final hj.j f21718b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final Resources f21719c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wq.o f21720d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final Function2<zl.b, Integer, Unit> f21721e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final Function1<zl.b, Integer> f21722f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f21723g;

    @NotNull
    public final s1 h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final xq.a f21724i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final String f21725j;

    /* renamed from: k, reason: collision with root package name */
    public final int f21726k;

    /* compiled from: ProductListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class b extends hp.a<b9> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final zl.g0 f21733d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final m1 f21734e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final Resources f21735f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final String f21736g;

        public b(@NotNull zl.g0 item, @NotNull m1 viewModelCategory, @NotNull Resources resources, @NotNull String imageRatio) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModelCategory, "viewModelCategory");
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
            this.f21733d = item;
            this.f21734e = viewModelCategory;
            this.f21735f = resources;
            this.f21736g = imageRatio;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product;
        }

        public final boolean equals(Object obj) {
            b bVar;
            zl.g0 g0Var = null;
            if (obj instanceof b) {
                bVar = (b) obj;
            } else {
                bVar = null;
            }
            if (bVar != null) {
                g0Var = bVar.f21733d;
            }
            return Intrinsics.a(g0Var, this.f21733d);
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f21735f.getInteger(R.integer.product_list_column_num);
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            b bVar;
            zl.g0 g0Var;
            Intrinsics.checkNotNullParameter(other, "other");
            String str = null;
            if (other instanceof b) {
                bVar = (b) other;
            } else {
                bVar = null;
            }
            if (bVar != null && (g0Var = bVar.f21733d) != null) {
                str = g0Var.f38616f;
            }
            return Intrinsics.a(str, this.f21733d.f38616f);
        }

        @Override // hp.a
        public final void w(b9 b9Var, int i10) {
            b9 viewBinding = b9Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            zl.g0 g0Var = this.f21733d;
            viewBinding.o0(g0Var);
            m1 m1Var = this.f21734e;
            viewBinding.p0(m1Var);
            viewBinding.n0(this.f21736g);
            float f10 = g0Var.f38613c;
            String str = g0Var.f38612b;
            boolean z10 = m1Var.f38754c1;
            Float f11 = g0Var.B;
            String str2 = g0Var.C;
            boolean z11 = m1Var.f38756d1;
            PriceView priceView = viewBinding.H;
            Intrinsics.c(priceView);
            PriceView.d(priceView, f10, str, f11, str2, Boolean.valueOf(z10), z11, 48);
            viewBinding.H();
        }
    }

    /* compiled from: ProductListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class c extends hp.a<p9> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final m1 f21737d;

        public c(@NotNull m1 viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f21737d = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_empty;
        }

        @Override // hp.a
        public final void w(p9 p9Var, int i10) {
            p9 viewBinding = p9Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f21737d);
            viewBinding.o0(false);
        }
    }

    /* compiled from: ProductListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class d extends hp.a<r9> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final m1 f21738d;

        public d(@NotNull m1 viewModelCategory) {
            Intrinsics.checkNotNullParameter(viewModelCategory, "viewModelCategory");
            this.f21738d = viewModelCategory;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_failure;
        }

        @Override // hp.a
        public final void w(r9 r9Var, int i10) {
            r9 viewBinding = r9Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f21738d);
        }
    }

    /* compiled from: ProductListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class f extends hp.a<vc> {

        /* renamed from: d, reason: collision with root package name */
        public final int f21744d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final String f21745e;

        public f(int i10, @NotNull String imageRatio) {
            Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
            this.f21744d = i10;
            this.f21745e = imageRatio;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_placeholder;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f21744d;
        }

        @Override // hp.a
        public final void w(vc vcVar, int i10) {
            vc viewBinding = vcVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f21745e);
        }
    }

    /* compiled from: ProductListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class h extends hp.a<kw> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final m1 f21748d;

        public h(@NotNull m1 viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f21748d = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.view_product_list_store_inventory;
        }

        @Override // hp.a
        public final void w(kw kwVar, int i10) {
            kw viewBinding = kwVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f21748d);
            viewBinding.H();
        }
    }

    public t(@NotNull m1 viewModelCategory, @NotNull hj.j firebaseAnalyticsManager, @NotNull Resources resources, @NotNull wq.o observeOnScheduler, @NotNull m onBannerPageSelected, @NotNull n currentBannerIndex, boolean z10, @NotNull s1 region, @NotNull xq.a disposable, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(viewModelCategory, "viewModelCategory");
        Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
        Intrinsics.checkNotNullParameter(onBannerPageSelected, "onBannerPageSelected");
        Intrinsics.checkNotNullParameter(currentBannerIndex, "currentBannerIndex");
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(disposable, "disposable");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f21717a = viewModelCategory;
        this.f21718b = firebaseAnalyticsManager;
        this.f21719c = resources;
        this.f21720d = observeOnScheduler;
        this.f21721e = onBannerPageSelected;
        this.f21722f = currentBannerIndex;
        this.f21723g = z10;
        this.h = region;
        this.f21724i = disposable;
        this.f21725j = imageRatio;
        this.f21726k = resources.getInteger(R.integer.product_list_column_num);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> a() {
        return new c(this.f21717a);
    }

    @Override // d9.g
    public final gp.i<?> b() {
        return null;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> c(@NotNull d9.k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Integer num = status.f11807a;
        int value = o.a.OFFLINE.getValue();
        m1 m1Var = this.f21717a;
        if (num != null && num.intValue() == value) {
            return new ep.i(m1Var);
        }
        return new d(m1Var);
    }

    @Override // d9.g
    public final int d() {
        return this.f21726k;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> f() {
        return new f(this.f21726k, this.f21725j);
    }

    @Override // d9.g
    public final gp.i g(zl.h0 h0Var) {
        zl.h0 content = h0Var;
        Intrinsics.checkNotNullParameter(content, "content");
        zl.f0 f0Var = content.f38652a;
        boolean z10 = f0Var instanceof zl.g0;
        m1 m1Var = this.f21717a;
        if (z10) {
            return new b((zl.g0) f0Var, m1Var, this.f21719c, this.f21725j);
        }
        if (f0Var instanceof zl.b) {
            return new a(this.f21717a, this.f21718b, (zl.b) f0Var, this.f21720d, this.f21721e, this.f21722f);
        }
        if (f0Var instanceof y3) {
            lj.g.c(m1Var.f38764i1, true);
            lj.g.c(m1Var.f38768k1, false);
            return new g(m1Var);
        }
        if (f0Var instanceof zl.m) {
            return new e(m1Var, this.f21723g, this.h, this.f21724i);
        }
        if (f0Var instanceof z3) {
            return new h(m1Var);
        }
        return new c(m1Var);
    }

    /* compiled from: ProductListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<y0> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final m1 f21727d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final hj.j f21728e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final zl.b f21729f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final wq.o f21730g;

        @NotNull
        public final Function2<zl.b, Integer, Unit> h;

        /* renamed from: i, reason: collision with root package name */
        @NotNull
        public final Function1<zl.b, Integer> f21731i;

        /* renamed from: j, reason: collision with root package name */
        public xq.a f21732j;

        /* JADX WARN: Multi-variable type inference failed */
        public a(@NotNull m1 viewModel, @NotNull hj.j firebaseAnalyticsManager, @NotNull zl.b item, @NotNull wq.o observeOnScheduler, @NotNull Function2<? super zl.b, ? super Integer, Unit> onBannerPageSelected, @NotNull Function1<? super zl.b, Integer> currentBannerIndex) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(firebaseAnalyticsManager, "firebaseAnalyticsManager");
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(observeOnScheduler, "observeOnScheduler");
            Intrinsics.checkNotNullParameter(onBannerPageSelected, "onBannerPageSelected");
            Intrinsics.checkNotNullParameter(currentBannerIndex, "currentBannerIndex");
            this.f21727d = viewModel;
            this.f21728e = firebaseAnalyticsManager;
            this.f21729f = item;
            this.f21730g = observeOnScheduler;
            this.h = onBannerPageSelected;
            this.f21731i = currentBannerIndex;
        }

        public static final void y(a aVar, zl.a aVar2) {
            hj.j.t(aVar.f21728e, aVar2.f38520c, "display_banner", aVar2.f38521d, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_category_banner;
        }

        public final boolean equals(Object obj) {
            a aVar;
            zl.b bVar = null;
            if (obj instanceof a) {
                aVar = (a) obj;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                bVar = aVar.f21729f;
            }
            return Intrinsics.a(bVar, this.f21729f);
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            a aVar;
            Intrinsics.checkNotNullParameter(other, "other");
            zl.b bVar = null;
            if (other instanceof a) {
                aVar = (a) other;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                bVar = aVar.f21729f;
            }
            return Intrinsics.a(bVar, this.f21729f);
        }

        @Override // gp.i
        public final void v(gp.h hVar) {
            hp.b viewHolder = (hp.b) hVar;
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            xq.a aVar = this.f21732j;
            if (aVar != null) {
                aVar.d();
                super.v(viewHolder);
            } else {
                Intrinsics.k("disposables");
                throw null;
            }
        }

        @Override // hp.a
        public final void w(y0 y0Var, int i10) {
            y0 viewBinding = y0Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            RecyclerView recyclerView = viewBinding.D;
            zl.b bVar = this.f21729f;
            List<zl.a> list = bVar.f38526a;
            m1 m1Var = this.f21727d;
            recyclerView.setAdapter(new ko.d(m1Var, list));
            RecyclerView recyclerView2 = viewBinding.D;
            recyclerView2.getContext();
            recyclerView2.setLayoutManager(new LinearLayoutManager(0));
            androidx.recyclerview.widget.x xVar = new androidx.recyclerview.widget.x();
            recyclerView2.setOnFlingListener(null);
            xVar.a(recyclerView2);
            List<zl.a> list2 = bVar.f38526a;
            if (list2.size() > 1) {
                recyclerView2.h(new ko.a());
                Intrinsics.checkNotNullExpressionValue(recyclerView2, "recyclerView");
                h2.a(recyclerView2, "h,3:1.2");
            } else {
                Intrinsics.checkNotNullExpressionValue(recyclerView2, "recyclerView");
                h2.a(recyclerView2, "h,3:1");
            }
            recyclerView2.i(new q(this, viewBinding));
            viewBinding.n0(Integer.valueOf(list2.size()));
            recyclerView2.f5503y.add(new r(this));
            this.f21732j = new xq.a();
            if (!list2.isEmpty()) {
                Integer invoke = this.f21731i.invoke(bVar);
                Function2<zl.b, Integer, Unit> function2 = this.h;
                if (invoke == null) {
                    function2.invoke(bVar, 0);
                } else if (invoke.intValue() != 0 && invoke.intValue() < list2.size()) {
                    Intrinsics.checkNotNullExpressionValue(recyclerView2, "recyclerView");
                    recyclerView2.g0(invoke.intValue());
                } else if (invoke.intValue() != 0) {
                    Intrinsics.checkNotNullExpressionValue(recyclerView2, "recyclerView");
                    recyclerView2.g0(0);
                    function2.invoke(bVar, 0);
                }
            }
            tr.a<Integer> aVar = m1Var.f38751b0;
            hr.h0 r10 = a2.p.g(aVar, aVar, "hide(...)").r(this.f21730g);
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            cr.k h = or.c.h(r10, null, null, new s(this), 3);
            xq.a aVar2 = this.f21732j;
            if (aVar2 != null) {
                or.a.a(h, aVar2);
                viewBinding.H();
            } else {
                Intrinsics.k("disposables");
                throw null;
            }
        }

        @Override // hp.a, gp.i
        @NotNull
        /* renamed from: x */
        public final hp.b<y0> n(@NotNull View itemView) {
            Intrinsics.checkNotNullParameter(itemView, "itemView");
            hp.b<y0> n10 = super.n(itemView);
            n10.o(false);
            Intrinsics.checkNotNullExpressionValue(n10, "apply(...)");
            return n10;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10;
        }
    }

    /* compiled from: ProductListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class e extends hp.a<gw> implements d9.p {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final m1 f21739d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f21740e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final s1 f21741f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final xq.a f21742g;

        @NotNull
        public final gp.e<gp.h> h;

        /* renamed from: i, reason: collision with root package name */
        public gw f21743i;

        public e(@NotNull m1 viewModel, boolean z10, @NotNull s1 region, @NotNull xq.a disposable) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(region, "region");
            Intrinsics.checkNotNullParameter(disposable, "disposable");
            this.f21739d = viewModel;
            this.f21740e = z10;
            this.f21741f = region;
            this.f21742g = disposable;
            this.h = new gp.e<>();
        }

        @Override // gp.i
        public final int e() {
            return R.layout.view_product_list_filter;
        }

        public final boolean equals(Object obj) {
            return obj instanceof e;
        }

        public final int hashCode() {
            return this.h.hashCode() + ((this.f21741f.hashCode() + a0.f.d(this.f21740e, this.f21739d.hashCode() * 31, 31)) * 31);
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof e;
        }

        @Override // gp.i
        public final void t(gp.h hVar) {
            hp.b viewHolder = (hp.b) hVar;
            Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
            Parcelable parcelable = this.f21739d.F0;
            if (parcelable != null) {
                gw gwVar = this.f21743i;
                if (gwVar != null) {
                    RecyclerView.n layoutManager = gwVar.F.getLayoutManager();
                    if (layoutManager != null) {
                        layoutManager.p0(parcelable);
                        return;
                    }
                    return;
                }
                Intrinsics.k("viewBinding");
                throw null;
            }
        }

        @Override // hp.a
        public final void w(gw gwVar, int i10) {
            gw viewBinding = gwVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            this.f21743i = viewBinding;
            m1 m1Var = this.f21739d;
            viewBinding.n0(m1Var);
            ArrayList arrayList = new ArrayList();
            boolean a12 = m1Var.f38787w.a1();
            xq.a aVar = this.f21742g;
            s1 s1Var = this.f21741f;
            boolean z10 = this.f21740e;
            if (a12 && !z10) {
                arrayList.add(new qo.k0(em.b.STORE, m1Var, s1Var, aVar));
            }
            if (!z10) {
                arrayList.add(new qo.k0(em.b.OTHER, m1Var, s1Var, aVar));
            }
            arrayList.add(new qo.k0(em.b.SIZE, m1Var, s1Var, aVar));
            arrayList.add(new qo.k0(em.b.COLOR, m1Var, s1Var, aVar));
            if (m1Var.f38787w.W()) {
                arrayList.add(new qo.k0(em.b.PRICE, m1Var, s1Var, aVar));
            }
            gp.e<gp.h> eVar = this.h;
            eVar.F();
            eVar.E(arrayList);
            RecyclerView recyclerView = viewBinding.F;
            recyclerView.setAdapter(eVar);
            recyclerView.i(new u(this, viewBinding));
            lj.g.c(m1Var.W0, true);
            viewBinding.H();
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10;
        }
    }

    /* compiled from: ProductListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class g extends hp.a<iw> {

        /* renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int f21746e = 0;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final m1 f21747d;

        public g(@NotNull m1 viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f21747d = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.view_product_list_sort;
        }

        public final boolean equals(Object obj) {
            return obj instanceof g;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof g;
        }

        @Override // hp.a
        public final void w(iw iwVar, int i10) {
            iw viewBinding = iwVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f21747d);
            viewBinding.H();
            viewBinding.C.post(new l0.g(18, viewBinding, this));
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10;
        }
    }
}
