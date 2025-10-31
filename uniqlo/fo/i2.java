package fo;

import com.uniqlo.sg.catalogue.R;
import ij.pb;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class i2 extends hp.a<pb> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14101d;

    public i2(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14101d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_price;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof i2;
    }

    @Override // hp.a
    public final void w(pb pbVar, int i10) {
        pb viewBinding = pbVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14101d);
    }
}
