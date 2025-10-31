package po;

import android.content.res.Resources;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import gk.o;
import ij.bd;
import ij.dd;
import ij.p9;
import ij.vc;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.g0;

/* compiled from: KeywordProductListPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class c implements d9.g<g0> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final zl.n f27752a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Resources f27753b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f27754c;

    /* renamed from: d, reason: collision with root package name */
    public final int f27755d;

    /* compiled from: KeywordProductListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<bd> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final g0 f27756d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final zl.n f27757e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final Resources f27758f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final String f27759g;

        public a(@NotNull g0 item, @NotNull zl.n viewModel, @NotNull Resources resources, @NotNull String imageRatio) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
            this.f27756d = item;
            this.f27757e = viewModel;
            this.f27758f = resources;
            this.f27759g = imageRatio;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_search;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f27758f.getInteger(R.integer.product_list_column_num);
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof a) {
                if (Intrinsics.a(this.f27756d, ((a) other).f27756d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof a) && Intrinsics.a(this.f27756d.f38616f, ((a) other).f27756d.f38616f)) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(bd bdVar, int i10) {
            bd viewBinding = bdVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            g0 g0Var = this.f27756d;
            viewBinding.o0(g0Var);
            zl.n nVar = this.f27757e;
            viewBinding.p0(nVar);
            viewBinding.n0(this.f27759g);
            float f10 = g0Var.f38613c;
            String str = g0Var.f38612b;
            boolean z10 = nVar.f38754c1;
            Float f11 = g0Var.B;
            String str2 = g0Var.C;
            boolean z11 = nVar.f38756d1;
            PriceView priceView = viewBinding.H;
            Intrinsics.c(priceView);
            PriceView.d(priceView, f10, str, f11, str2, Boolean.valueOf(z10), z11, 48);
            viewBinding.H();
        }
    }

    /* compiled from: KeywordProductListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class b extends hp.a<p9> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final zl.n f27760d;

        public b(@NotNull zl.n productListViewModel) {
            Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
            this.f27760d = productListViewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_empty;
        }

        @Override // hp.a
        public final void w(p9 p9Var, int i10) {
            p9 viewBinding = p9Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            zl.n nVar = this.f27760d;
            viewBinding.n0(nVar);
            viewBinding.o0(nVar.f38787w.Y0());
        }
    }

    /* compiled from: KeywordProductListPagingItemFactory.kt */
    /* renamed from: po.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0374c extends hp.a<dd> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final zl.n f27761d;

        public C0374c(@NotNull zl.n viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f27761d = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_search_failure;
        }

        @Override // hp.a
        public final void w(dd ddVar, int i10) {
            dd viewBinding = ddVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f27761d);
        }
    }

    /* compiled from: KeywordProductListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class d extends hp.a<vc> {

        /* renamed from: d, reason: collision with root package name */
        public final int f27762d;

        /* renamed from: e, reason: collision with root package name */
        public final int f27763e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final String f27764f;

        public d(int i10, @NotNull String imageRatio) {
            Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
            this.f27762d = R.drawable.placeholder_grey_rectangle;
            this.f27763e = i10;
            this.f27764f = imageRatio;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_placeholder;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f27763e;
        }

        @Override // hp.a
        public final void w(vc vcVar, int i10) {
            vc viewBinding = vcVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f27764f);
            viewBinding.E.setImageResource(this.f27762d);
            viewBinding.H();
        }
    }

    public c(@NotNull zl.n productListViewModel, @NotNull Resources resources, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f27752a = productListViewModel;
        this.f27753b = resources;
        this.f27754c = imageRatio;
        this.f27755d = resources.getInteger(R.integer.product_list_column_num);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> a() {
        return new b(this.f27752a);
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
        zl.n nVar = this.f27752a;
        if (num != null && num.intValue() == value) {
            return new ep.i(nVar);
        }
        return new C0374c(nVar);
    }

    @Override // d9.g
    public final int d() {
        return this.f27755d;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> f() {
        return new d(this.f27755d, this.f27754c);
    }

    @Override // d9.g
    public final gp.i g(g0 g0Var) {
        g0 content = g0Var;
        Intrinsics.checkNotNullParameter(content, "content");
        return new a(content, this.f27752a, this.f27753b, this.f27754c);
    }
}
