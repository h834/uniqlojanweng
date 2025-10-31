package fo;

import com.uniqlo.sg.catalogue.R;
import ij.jc;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class r2 extends hp.a<jc> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14216d;

    public r2(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14216d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_store_select;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof r2;
    }

    @Override // hp.a
    public final void w(jc jcVar, int i10) {
        jc viewBinding = jcVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14216d);
    }
}
