package fo;

import com.uniqlo.sg.catalogue.R;
import ij.ra;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class f0 extends hp.a<ra> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14069d;

    public f0(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14069d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_comment_header;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof f0;
    }

    @Override // hp.a
    public final void w(ra raVar, int i10) {
        ra viewBinding = raVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14069d);
    }
}
