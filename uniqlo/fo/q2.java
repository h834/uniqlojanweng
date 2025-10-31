package fo;

import com.uniqlo.sg.catalogue.R;
import ij.bc;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class q2 extends hp.a<bc> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14210d;

    /* renamed from: e, reason: collision with root package name */
    public final xl.m1 f14211e;

    public q2(@NotNull wl.i1 viewModel, xl.m1 m1Var) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14210d = viewModel;
        this.f14211e = m1Var;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_store_inventory;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof q2;
    }

    @Override // hp.a
    public final void w(bc bcVar, int i10) {
        bc viewBinding = bcVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.o0(this.f14210d);
        viewBinding.n0(this.f14211e);
    }
}
