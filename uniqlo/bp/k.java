package bp;

import android.content.res.Resources;
import android.widget.TextView;
import com.uniqlo.sg.catalogue.R;
import d9.p;
import ij.az;
import ij.hi;
import ij.yy;
import ij.zh;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import v0.x;
import xl.r1;

/* compiled from: StyleHintListPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class k implements d9.g<h> {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final vm.i f6912a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final vm.f f6913b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6914c;

    /* compiled from: StyleHintListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class a extends hp.a<yy> implements p {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final vm.i f6915d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final vm.f f6916e;

        public a(@NotNull vm.i viewModel, @NotNull vm.f filterViewModel) {
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
            this.f6915d = viewModel;
            this.f6916e = filterViewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.view_style_hint_list_filter;
        }

        @Override // hp.a
        public final void w(yy yyVar, int i10) {
            yy viewBinding = yyVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            vm.i iVar = this.f6915d;
            viewBinding.o0(iVar);
            vm.f fVar = this.f6916e;
            viewBinding.n0(fVar);
            List e10 = zr.p.e(new cp.p(wm.f.GENDER, iVar, fVar), new cp.p(wm.f.HEIGHT, iVar, fVar), new cp.p(wm.f.SIZE, iVar, fVar), new cp.p(wm.f.COLOR, iVar, fVar));
            gp.e eVar = new gp.e();
            eVar.E(e10);
            viewBinding.F.setAdapter(eVar);
        }
    }

    /* compiled from: StyleHintListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class b extends hp.a<az> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final vm.f f6917d;

        public b(@NotNull vm.f filterViewModel) {
            Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
            this.f6917d = filterViewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.view_style_hint_list_item_count;
        }

        @Override // hp.a
        public final void w(az azVar, int i10) {
            az viewBinding = azVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f6917d);
        }
    }

    /* compiled from: StyleHintListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class c extends hp.a<zh> {

        /* renamed from: e, reason: collision with root package name */
        public static final /* synthetic */ int f6918e = 0;

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final vm.f f6919d;

        public c(@NotNull vm.f filterViewModel) {
            Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
            this.f6919d = filterViewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_style_hint_result_empty_description;
        }

        @Override // hp.a
        public final void w(zh zhVar, int i10) {
            zh viewBinding = zhVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.C.setOnClickListener(new f4.g(this, 15));
        }
    }

    /* compiled from: StyleHintListPagingItemFactory.kt */
    /* loaded from: classes2.dex */
    public static final class d extends hp.a<hi> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final r1 f6920d;

        /* renamed from: e, reason: collision with root package name */
        @NotNull
        public final vm.i f6921e;

        /* renamed from: f, reason: collision with root package name */
        public final int f6922f;

        public d(@NotNull r1 item, @NotNull vm.i viewModel, int i10) {
            Intrinsics.checkNotNullParameter(item, "item");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f6920d = item;
            this.f6921e = viewModel;
            this.f6922f = i10;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_user_styling_list_item;
        }

        @Override // gp.i
        public final int q(int i10) {
            return i10 / this.f6922f;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof d) && Intrinsics.a(((d) other).f6920d, this.f6920d)) {
                return true;
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof d) && Intrinsics.a(((d) other).f6920d.f36066a, this.f6920d.f36066a)) {
                return true;
            }
            return false;
        }

        @Override // hp.a
        public final void w(hi hiVar, int i10) {
            hi viewBinding = hiVar;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f6920d);
            viewBinding.o0(this.f6921e);
            TextView name = viewBinding.I;
            Intrinsics.checkNotNullExpressionValue(name, "name");
            Intrinsics.checkNotNullExpressionValue(x.a(name, new l(name, viewBinding)), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
        }
    }

    public k(@NotNull vm.i viewModel, @NotNull vm.f filterViewModel, @NotNull Resources resources) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(filterViewModel, "filterViewModel");
        Intrinsics.checkNotNullParameter(resources, "resources");
        this.f6912a = viewModel;
        this.f6913b = filterViewModel;
        this.f6914c = resources.getInteger(R.integer.styling_list_column_num);
    }

    @Override // d9.g
    @NotNull
    public final gp.i<?> a() {
        return new c(this.f6913b);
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
        return this.f6914c;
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
    public final gp.i g(h hVar) {
        h content = hVar;
        Intrinsics.checkNotNullParameter(content, "content");
        boolean z10 = content instanceof f;
        vm.f fVar = this.f6913b;
        vm.i iVar = this.f6912a;
        if (z10) {
            return new a(iVar, fVar);
        }
        if (content instanceof i) {
            return new b(fVar);
        }
        if (content instanceof e) {
            return new d(((e) content).f6889a, iVar, this.f6914c);
        }
        throw new NoWhenBranchMatchedException();
    }
}
