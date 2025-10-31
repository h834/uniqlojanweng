package fo;

import com.uniqlo.sg.catalogue.R;
import ij.rb;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class l2 extends hp.a<rb> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14154d;

    public l2(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14154d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_return_policy;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof l2;
    }

    @Override // hp.a
    public final void w(rb rbVar, int i10) {
        rb viewBinding = rbVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14154d);
    }
}
