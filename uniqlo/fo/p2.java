package fo;

import com.uniqlo.sg.catalogue.R;
import ij.ld;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class p2 extends hp.a<ld> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14206d;

    public p2(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14206d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_store_inventory_header_item;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof p2;
    }

    @Override // hp.a
    public final void w(ld ldVar, int i10) {
        ld viewBinding = ldVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14206d);
    }
}
