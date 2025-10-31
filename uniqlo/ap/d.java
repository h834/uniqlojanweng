package ap;

import com.uniqlo.sg.catalogue.R;
import ij.gh;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreSelectionItems.kt */
/* loaded from: classes2.dex */
public final class d extends hp.a<gh> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final sm.d f6160d;

    public d(@NotNull sm.d viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f6160d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_store_selection_product;
    }

    @Override // hp.a
    public final void w(gh ghVar, int i10) {
        gh viewBinding = ghVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f6160d);
    }
}
