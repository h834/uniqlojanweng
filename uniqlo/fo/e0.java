package fo;

import com.uniqlo.sg.catalogue.R;
import ij.pa;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class e0 extends hp.a<pa> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14065d;

    public e0(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14065d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_comment_footer;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof e0;
    }

    @Override // hp.a
    public final void w(pa paVar, int i10) {
        pa viewBinding = paVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14065d);
    }
}
