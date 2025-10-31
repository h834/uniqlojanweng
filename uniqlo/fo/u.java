package fo;

import com.uniqlo.sg.catalogue.R;
import ij.ba;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class u extends hp.a<ba> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14353d;

    public u(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14353d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_about_header;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof u;
    }

    @Override // hp.a
    public final void w(ba baVar, int i10) {
        ba viewBinding = baVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14353d);
    }
}
