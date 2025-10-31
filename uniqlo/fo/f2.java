package fo;

import com.uniqlo.sg.catalogue.R;
import ij.lb;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class f2 extends hp.a<lb> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14071d;

    public f2(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14071d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_other_shop;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof f2;
    }

    @Override // hp.a
    public final void w(lb lbVar, int i10) {
        lb viewBinding = lbVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14071d);
    }
}
