package ko;

import android.content.res.Resources;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import gk.o;
import ij.he;
import ij.je;
import ij.r9;
import ij.vc;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zl.m1;
import zl.p3;

/* compiled from: RankingListPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class e0 implements d9.g<c0> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final m1 f21538a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f21539b;

    /* renamed from: c, reason: collision with root package name */
    public final int f21540c;

    /* compiled from: RankingListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<he> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final c0 f21541d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final m1 f21542e;

        /* renamed from: f, reason: collision with root package name */
        public final int f21543f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final String f21544g;

        public a(@NotNull c0 contents, @NotNull m1 viewModel, int i10, @NotNull String imageRatio) {
            Intrinsics.checkNotNullParameter(contents, "contents");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
            this.f21541d = contents;
            this.f21542e = viewModel;
            this.f21543f = i10;
            this.f21544g = imageRatio;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_ranking_product;
        }

        public final boolean equals(Object obj) {
            a aVar;
            c0 c0Var = null;
            if (obj instanceof a) {
                aVar = (a) obj;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                c0Var = aVar.f21541d;
            }
            return Intrinsics.a(c0Var, this.f21541d);
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f21543f;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            a aVar;
            c0 c0Var;
            zl.g0 g0Var;
            Intrinsics.checkNotNullParameter(other, "other");
            String str = null;
            if (other instanceof a) {
                aVar = (a) other;
            } else {
                aVar = null;
            }
            if (aVar != null && (c0Var = aVar.f21541d) != null && (g0Var = c0Var.f21511b) != null) {
                str = g0Var.f38616f;
            }
            c0 c0Var2 = this.f21541d;
            if (Intrinsics.a(str, c0Var2.f21511b.f38616f) && ((a) other).f21541d.f21510a == c0Var2.f21510a) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(he heVar, int i10) {
            he viewBinding = heVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            c0 c0Var = this.f21541d;
            viewBinding.o0(c0Var.f21511b);
            m1 m1Var = this.f21542e;
            viewBinding.q0(m1Var);
            viewBinding.n0(this.f21544g);
            PriceView priceView = viewBinding.G;
            Intrinsics.checkNotNullExpressionValue(priceView, "priceView");
            zl.g0 g0Var = c0Var.f21511b;
            PriceView.d(priceView, g0Var.f38613c, g0Var.f38612b, null, null, Boolean.valueOf(m1Var.f38754c1), m1Var.f38756d1, 60);
            viewBinding.p0(Integer.valueOf(c0Var.f21510a));
            viewBinding.H();
        }
    }

    /* compiled from: RankingListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class b extends hp.a<r9> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final m1 f21545d;

        public b(@NotNull m1 viewModelCategory) {
            Intrinsics.checkNotNullParameter(viewModelCategory, "viewModelCategory");
            this.f21545d = viewModelCategory;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_failure;
        }

        @Override // hp.a
        public final void w(r9 r9Var, int i10) {
            r9 viewBinding = r9Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f21545d);
        }
    }

    /* compiled from: RankingListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class c extends hp.a<je> {
        @Override // gp.i
        public final int e() {
            return R.layout.cell_ranking_product_footer;
        }

        @Override // hp.a
        public final void w(je jeVar, int i10) {
            je viewBinding = jeVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        }
    }

    /* compiled from: RankingListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class d extends hp.a<vc> {

        /* renamed from: d, reason: collision with root package name */
        public final int f21546d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final String f21547e;

        public d(int i10, @NotNull String imageRatio) {
            Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
            this.f21546d = i10;
            this.f21547e = imageRatio;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_product_placeholder;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f21546d;
        }

        @Override // hp.a
        public final void w(vc vcVar, int i10) {
            vc viewBinding = vcVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f21547e);
        }
    }

    public e0(@NotNull p3 viewModel, @NotNull Resources resources, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f21538a = viewModel;
        this.f21539b = imageRatio;
        this.f21540c = resources.getInteger(R.integer.ranking_list_column_num);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> a() {
        return new ep.c();
    }

    @Override // d9.g
    public final gp.i<?> b() {
        return new c();
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> c(@NotNull d9.k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Integer num = status.f11807a;
        int value = o.a.OFFLINE.getValue();
        m1 m1Var = this.f21538a;
        if (num != null && num.intValue() == value) {
            return new ep.i(m1Var);
        }
        return new b(m1Var);
    }

    @Override // d9.g
    public final int d() {
        return this.f21540c;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> f() {
        return new d(this.f21540c, this.f21539b);
    }

    @Override // d9.g
    public final gp.i g(c0 c0Var) {
        c0 content = c0Var;
        Intrinsics.checkNotNullParameter(content, "content");
        return new a(content, this.f21538a, this.f21540c, this.f21539b);
    }
}
