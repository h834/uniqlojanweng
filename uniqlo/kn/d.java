package kn;

import android.content.res.Resources;
import com.uniqlo.sg.catalogue.R;
import d9.g;
import gp.i;
import ij.u0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yj.k;
import yj.l;

/* compiled from: CartPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class d implements g<l> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final k f21488a;

    /* renamed from: b, reason: collision with root package name */
    public final int f21489b;

    /* compiled from: CartPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<u0> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final l f21490d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final k f21491e;

        public a(@NotNull k viewModel, @NotNull l loadingItemViewModel) {
            Intrinsics.checkNotNullParameter(loadingItemViewModel, "loadingItemViewModel");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f21490d = loadingItemViewModel;
            this.f21491e = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_cart;
        }

        @Override // gp.i
        public final boolean r(@NotNull i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof a) && Intrinsics.a(this.f21490d.f37588d, ((a) other).f21490d.f37588d)) {
                return true;
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof a) && Intrinsics.a(this.f21490d.f37588d.f38493a, ((a) other).f21490d.f37588d.f38493a)) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(u0 u0Var, int i10) {
            u0 viewBinding = u0Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f21490d);
            viewBinding.o0(this.f21491e);
            viewBinding.H();
        }
    }

    public d(@NotNull k viewModel, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f21488a = viewModel;
        this.f21489b = resources.getInteger(R.integer.cart_list_column_num);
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
    public final i<?> c(@NotNull d9.k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new yr.g("An operation is not implemented: not implemented");
    }

    @Override // d9.g
    public final int d() {
        return this.f21489b;
    }

    @Override // d9.g
    @NotNull
    public final i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final i<?> f() {
        return new d9.b(R.layout.cell_product_placeholder, this.f21489b);
    }

    @Override // d9.g
    public final i g(l lVar) {
        l content = lVar;
        Intrinsics.checkNotNullParameter(content, "content");
        return new a(this.f21488a, content);
    }
}
