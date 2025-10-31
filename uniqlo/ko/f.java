package ko;

import android.content.res.Resources;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import ij.b9;
import ij.vc;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.m1;

/* compiled from: ProductListERPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class f implements d9.g<zl.g0> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final m1 f21548a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Resources f21549b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f21550c;

    /* renamed from: d, reason: collision with root package name */
    public final int f21551d;

    /* compiled from: ProductListERPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<b9> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final zl.g0 f21552d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final m1 f21553e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final Resources f21554f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final String f21555g;

        public a(@NotNull zl.g0 item, @NotNull m1 viewModel, @NotNull Resources resources, @NotNull String imageRatio) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(resources, "resources");
            Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
            this.f21552d = item;
            this.f21553e = viewModel;
            this.f21554f = resources;
            this.f21555g = imageRatio;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f21554f.getInteger(R.integer.product_list_column_num);
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof a) {
                if (Intrinsics.a(this.f21552d, ((a) other).f21552d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof a) && Intrinsics.a(this.f21552d.f38616f, ((a) other).f21552d.f38616f)) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(b9 b9Var, int i10) {
            b9 viewBinding = b9Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            zl.g0 g0Var = this.f21552d;
            viewBinding.o0(g0Var);
            m1 m1Var = this.f21553e;
            viewBinding.p0(m1Var);
            viewBinding.n0(this.f21555g);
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

    /* compiled from: ProductListERPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class b extends hp.a<vc> {

        /* renamed from: d, reason: collision with root package name */
        public final int f21556d = R.drawable.placeholder_grey_rectangle;

        /* renamed from: e, reason: collision with root package name */
        public final int f21557e;

        public b(int i10) {
            this.f21557e = i10;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_placeholder;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f21557e;
        }

        @Override // hp.a
        public final void w(vc vcVar, int i10) {
            vc viewBinding = vcVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.E.setImageResource(this.f21556d);
            viewBinding.H();
        }
    }

    public f(@NotNull m1 productListViewModel, @NotNull Resources resources, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f21548a = productListViewModel;
        this.f21549b = resources;
        this.f21550c = imageRatio;
        this.f21551d = resources.getInteger(R.integer.product_list_column_num);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> a() {
        return new mn.a();
    }

    @Override // d9.g
    public final gp.i<?> b() {
        return null;
    }

    @Override // d9.g
    public final gp.i c(d9.k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new mn.a();
    }

    @Override // d9.g
    public final int d() {
        return this.f21551d;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> f() {
        return new b(this.f21551d);
    }

    @Override // d9.g
    public final gp.i g(zl.g0 g0Var) {
        zl.g0 content = g0Var;
        Intrinsics.checkNotNullParameter(content, "content");
        return new a(content, this.f21548a, this.f21549b, this.f21550c);
    }
}
