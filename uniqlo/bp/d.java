package bp;

import android.content.res.Resources;
import com.uniqlo.sg.catalogue.R;
import ij.w1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StyleBookListPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class d implements d9.g<xl.k> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final vm.c f6884a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6885b;

    /* compiled from: StyleBookListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<w1> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final xl.k f6886d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final vm.c f6887e;

        /* renamed from: f, reason: collision with root package name */
        public final int f6888f;

        public a(@NotNull xl.k item, @NotNull vm.c viewModel, int i10) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f6886d = item;
            this.f6887e = viewModel;
            this.f6888f = i10;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_default_styling_list_item;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f6888f;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof a) && Intrinsics.a(((a) other).f6886d, this.f6886d)) {
                return true;
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof a) && Intrinsics.a(((a) other).f6886d.f35958a, this.f6886d.f35958a)) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(w1 w1Var, int i10) {
            w1 viewBinding = w1Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f6886d);
            viewBinding.o0(this.f6887e);
        }
    }

    public d(@NotNull vm.c viewModel, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f6884a = viewModel;
        this.f6885b = resources.getInteger(R.integer.styling_list_column_num);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> a() {
        throw new yr.g("An operation is not implemented: Not implemented");
    }

    @Override // d9.g
    public final gp.i<?> b() {
        return null;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> c(@NotNull d9.k status) {
        Intrinsics.checkNotNullParameter(status, "status");
        throw new yr.g("An operation is not implemented: Not implemented");
    }

    @Override // d9.g
    public final int d() {
        return this.f6885b;
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> e() {
        return new d9.b(R.layout.cell_loading_now, 1);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> f() {
        throw new yr.g("An operation is not implemented: Not implemented");
    }

    @Override // d9.g
    public final gp.i g(xl.k kVar) {
        xl.k content = kVar;
        Intrinsics.checkNotNullParameter(content, "content");
        return new a(content, this.f6884a, this.f6885b);
    }
}
