package to;

import android.content.res.Resources;
import com.uniqlo.sg.catalogue.R;
import d9.g;
import d9.k;
import gk.o;
import gm.l;
import gp.i;
import ij.ve;
import ij.xe;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReviewPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class b implements g<hm.g> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final l f31806a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Resources f31807b;

    /* renamed from: c, reason: collision with root package name */
    public final int f31808c;

    /* compiled from: ReviewPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<ve> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final hm.g f31809d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final l f31810e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final Resources f31811f;

        public a(@NotNull hm.g item, @NotNull l viewModel, @NotNull Resources resources) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(resources, "resources");
            this.f31809d = item;
            this.f31810e = viewModel;
            this.f31811f = resources;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_review;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f31811f.getInteger(R.integer.review_list_column_num);
        }

        @Override // gp.i
        public final boolean r(@NotNull i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if (other instanceof a) {
                if (Intrinsics.a(this.f31809d, ((a) other).f31809d)) {
                    return true;
                }
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof a) && Intrinsics.a(this.f31809d.f16012r, ((a) other).f31809d.f16012r)) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(ve veVar, int i10) {
            ve viewBinding = veVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.o0(this.f31810e);
            viewBinding.n0(this.f31809d);
            viewBinding.H();
        }
    }

    /* compiled from: ReviewPagingItemFactory.kt */
    /* renamed from: to.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0446b extends hp.a<xe> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final l f31812d;

        public C0446b(@NotNull l viewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f31812d = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_review_failure;
        }

        @Override // hp.a
        public final void w(xe xeVar, int i10) {
            xe viewBinding = xeVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f31812d);
        }
    }

    public b(@NotNull l viewModel, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f31806a = viewModel;
        this.f31807b = resources;
        this.f31808c = resources.getInteger(R.integer.review_list_column_num);
    }

    @Override // d9.g
    @NotNull
    public final i<?> a() {
        return new d9.b(R.layout.cell_empty, 1);
    }

    @Override // d9.g
    public final i<?> b() {
        return null;
    }

    @Override // d9.g
    @NotNull
    public final i<?> c(@NotNull k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        Integer num = status.f11807a;
        int value = o.a.OFFLINE.getValue();
        l lVar = this.f31806a;
        if (num != null && num.intValue() == value) {
            return new ep.i(lVar);
        }
        return new C0446b(lVar);
    }

    @Override // d9.g
    public final int d() {
        return this.f31808c;
    }

    @Override // d9.g
    @NotNull
    public final i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final i<?> f() {
        return new d9.b(R.layout.cell_review_placeholder, this.f31808c);
    }

    @Override // d9.g
    public final i g(hm.g gVar) {
        hm.g content = gVar;
        Intrinsics.checkNotNullParameter(content, "content");
        return new a(content, this.f31806a, this.f31807b);
    }
}
