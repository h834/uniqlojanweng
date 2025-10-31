package ap;

import com.uniqlo.sg.catalogue.R;
import ij.eh;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import um.z;

/* compiled from: StoreSelectionItems.kt */
/* loaded from: classes2.dex */
public final class j extends hp.a<eh> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final z f6206d;

    public j(@NotNull z viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f6206d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_store_selection_location;
    }

    @Override // hp.a
    public final void w(eh ehVar, int i10) {
        eh viewBinding = ehVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f6206d);
    }
}
