package ln;

import android.content.res.Resources;
import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import bk.a;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import ij.nd;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewSubCategoryPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class n implements d9.g<a.C0076a> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Resources f22695a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final ak.m f22696b;

    /* renamed from: c, reason: collision with root package name */
    public final int f22697c;

    /* compiled from: NewSubCategoryPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends ip.a<nd> {

        /* renamed from: g, reason: collision with root package name */
        public static final /* synthetic */ int f22698g = 0;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final a.C0076a f22699d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final ak.m f22700e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final Resources f22701f;

        public a(@NotNull a.C0076a item, @NotNull ak.m viewModel, @NotNull Resources resources) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(resources, "resources");
            this.f22699d = item;
            this.f22700e = viewModel;
            this.f22701f = resources;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_sub_category_search;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f22701f.getInteger(R.integer.product_search_sub_category_list_column_num);
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof a) {
                if (Intrinsics.a(this.f22699d, ((a) other).f22699d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof a) && Intrinsics.a(this.f22699d.f6837a, ((a) other).f22699d.f6837a)) {
                return true;
            }
            return false;
        }

        @Override // ip.a
        public final void w(nd ndVar, int i10) {
            nd viewBinding = ndVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f22699d);
            viewBinding.f15082e.setOnClickListener(new f4.e(this, 6));
            viewBinding.H();
        }

        @Override // ip.a
        public final nd x(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            int i10 = nd.F;
            DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
            nd ndVar = (nd) v.s(R.layout.cell_product_sub_category_search, view, null);
            Intrinsics.checkNotNullExpressionValue(ndVar, "bind(...)");
            return ndVar;
        }
    }

    public n(@NotNull Resources resources, @NotNull ak.m viewModel) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f22695a = resources;
        this.f22696b = viewModel;
        this.f22697c = 2;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> a() {
        return new k();
    }

    @Override // d9.g
    public final gp.i<?> b() {
        return null;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> c(@NotNull d9.k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        return new k();
    }

    @Override // d9.g
    public final int d() {
        return this.f22697c;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> e() {
        return new d9.a(R.layout.cell_product_sub_category_search_placeholder, this.f22697c);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> f() {
        return new d9.a(R.layout.cell_product_sub_category_search_placeholder, this.f22697c);
    }

    @Override // d9.g
    public final gp.i g(a.C0076a c0076a) {
        a.C0076a content = c0076a;
        Intrinsics.checkNotNullParameter(content, "content");
        return new a(content, this.f22696b, this.f22695a);
    }
}
