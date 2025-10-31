package ln;

import ak.m;
import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import bk.a;
import com.uniqlo.sg.catalogue.R;
import em.g;
import h1.v;
import ij.i9;
import kotlin.jvm.internal.Intrinsics;
import ln.l;
import org.jetbrains.annotations.NotNull;
import sk.k2;

/* compiled from: NewCategoryPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class l implements d9.g<a> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final ak.m f22686a;

    /* renamed from: b, reason: collision with root package name */
    public final int f22687b;

    /* compiled from: NewCategoryPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public boolean f22688a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final a.c f22689b;

        public a(boolean z10, @NotNull a.c category) {
            Intrinsics.checkNotNullParameter(category, "category");
            this.f22688a = z10;
            this.f22689b = category;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f22688a == aVar.f22688a && Intrinsics.a(this.f22689b, aVar.f22689b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f22689b.hashCode() + (Boolean.hashCode(this.f22688a) * 31);
        }

        @NotNull
        public final String toString() {
            return "CategoryItem(isSelected=" + this.f22688a + ", category=" + this.f22689b + ")";
        }
    }

    /* compiled from: NewCategoryPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ip.a<i9> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final a f22690d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final ak.m f22691e;

        public b(@NotNull a item, @NotNull ak.m viewModel) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f22690d = item;
            this.f22691e = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_category_search_new;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof b) {
                if (Intrinsics.a(this.f22690d, ((b) other).f22690d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof b) && Intrinsics.a(this.f22690d.f22689b.f6845a, ((b) other).f22690d.f22689b.f6845a)) {
                return true;
            }
            return false;
        }

        @Override // ip.a
        public final void w(i9 i9Var, final int i10) {
            final i9 viewBinding = i9Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            a aVar = this.f22690d;
            viewBinding.o0(Boolean.valueOf(aVar.f22688a));
            viewBinding.n0(aVar.f22689b);
            viewBinding.C.setOnClickListener(new View.OnClickListener() { // from class: ln.m
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    i9 viewBinding2 = i9.this;
                    Intrinsics.checkNotNullParameter(viewBinding2, "$viewBinding");
                    l.b this$0 = this;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    viewBinding2.o0(Boolean.TRUE);
                    ak.m mVar = this$0.f22691e;
                    a.c category = this$0.f22690d.f22689b;
                    mVar.getClass();
                    Intrinsics.checkNotNullParameter(category, "category");
                    mVar.f1177t.c(new m.d(category, mVar.f1178v));
                    mVar.f1178v = i10;
                    sk.m mVar2 = category.f6848d;
                    if (mVar2 instanceof k2) {
                        mVar.f1174q.H4(new em.g(em.i.FEATURE, category.f6845a, ((k2) mVar2).f31003e, 0L, (g.a) null, (g.a) null, (g.a) null, 0, 497));
                    }
                }
            });
            viewBinding.H();
        }

        @Override // ip.a
        public final i9 x(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            int i10 = i9.F;
            DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
            i9 i9Var = (i9) v.s(R.layout.cell_product_category_search_new, view, null);
            Intrinsics.checkNotNullExpressionValue(i9Var, "bind(...)");
            return i9Var;
        }
    }

    public l(int i10, @NotNull ak.m viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f22686a = viewModel;
        this.f22687b = i10;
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
        return this.f22687b;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> e() {
        return new d9.a(R.layout.cell_product_category_search_placeholder, this.f22687b);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> f() {
        return new d9.a(R.layout.cell_product_category_search_placeholder, this.f22687b);
    }

    @Override // d9.g
    public final gp.i g(a aVar) {
        a content = aVar;
        Intrinsics.checkNotNullParameter(content, "content");
        return new b(content, this.f22686a);
    }
}
