package qo;

import am.e;
import com.uniqlo.sg.catalogue.R;
import ij.g3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterSizeCell.kt */
/* loaded from: classes2.dex */
public final class v0 extends hp.a<g3> {

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ int f28767g = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final e.f f28768d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final h1.n f28769e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final dm.y f28770f;

    public v0(@NotNull e.f item, @NotNull h1.n isSelected, @NotNull dm.y viewModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(isSelected, "isSelected");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f28768d = item;
        this.f28769e = isSelected;
        this.f28770f = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_filter_size_checkbox;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof v0) && Intrinsics.a(((v0) other).f28768d, this.f28768d)) {
            return true;
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof v0) && Intrinsics.a(this.f28768d.f1252a, ((v0) other).f28768d.f1252a)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(g3 g3Var, int i10) {
        g3 viewBinding = g3Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.o0(this.f28768d);
        viewBinding.n0(this.f28769e);
        viewBinding.f15082e.setOnClickListener(new aj.e(4, viewBinding, this));
    }
}
