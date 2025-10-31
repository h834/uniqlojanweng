package fo;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class f extends hp.a<ij.s1> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14068d;

    public f(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14068d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_coupon_promotion_item;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof f;
    }

    @Override // hp.a
    public final void w(ij.s1 s1Var, int i10) {
        ij.s1 viewBinding = s1Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14068d);
    }
}
