package bp;

import android.content.res.Resources;
import android.widget.TextView;
import com.uniqlo.sg.catalogue.R;
import ij.ji;
import ij.y1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v0.x;
import vm.v;
import xl.c1;
import xl.s1;

/* compiled from: StylingListPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class n implements d9.g<c1> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final v f6934a;

    /* renamed from: b, reason: collision with root package name */
    public final int f6935b;

    /* compiled from: StylingListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<y1> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final c1 f6936d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final v f6937e;

        /* renamed from: f, reason: collision with root package name */
        public final int f6938f;

        public a(@NotNull c1 item, @NotNull v viewModel, int i10) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f6936d = item;
            this.f6937e = viewModel;
            this.f6938f = i10;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_default_styling_list_items;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f6938f;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof a) && Intrinsics.a(((a) other).f6936d, this.f6936d)) {
                return true;
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof a) && Intrinsics.a(((a) other).f6936d.b(), this.f6936d.b())) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(y1 y1Var, int i10) {
            y1 viewBinding = y1Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f6936d);
            viewBinding.o0(this.f6937e);
        }
    }

    /* compiled from: StylingListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class b extends hp.a<ji> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final s1 f6939d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final v f6940e;

        /* renamed from: f, reason: collision with root package name */
        public final int f6941f;

        public b(@NotNull s1 item, @NotNull v viewModel, int i10) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f6939d = item;
            this.f6940e = viewModel;
            this.f6941f = i10;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_user_styling_list_items;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f6941f;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof b) && Intrinsics.a(((b) other).f6939d, this.f6939d)) {
                return true;
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof b) && Intrinsics.a(((b) other).f6939d.f36075a, this.f6939d.f36075a)) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(ji jiVar, int i10) {
            ji viewBinding = jiVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f6939d);
            viewBinding.o0(this.f6940e);
            TextView name = viewBinding.I;
            Intrinsics.checkNotNullExpressionValue(name, "name");
            Intrinsics.checkNotNullExpressionValue(x.a(name, new o(name, viewBinding)), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
        }
    }

    public n(@NotNull v viewModel, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f6934a = viewModel;
        this.f6935b = resources.getInteger(R.integer.styling_list_column_num);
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
        return this.f6935b;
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
    public final gp.i g(c1 c1Var) {
        c1 content = c1Var;
        Intrinsics.checkNotNullParameter(content, "content");
        boolean z10 = content instanceof s1;
        int i10 = this.f6935b;
        v vVar = this.f6934a;
        if (z10) {
            return new b((s1) content, vVar, i10);
        }
        return new a(content, vVar, i10);
    }
}
