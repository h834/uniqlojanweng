package ap;

import com.uniqlo.sg.catalogue.R;
import ij.ih;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import um.z;

/* compiled from: StoreSelectionItems.kt */
/* loaded from: classes2.dex */
public final class m extends hp.a<ih> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final z f6213d;

    public m(@NotNull z viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f6213d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_store_selection_search;
    }

    @Override // hp.a
    public final void w(ih ihVar, int i10) {
        ih viewBinding = ihVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f6213d);
    }
}
