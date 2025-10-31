package zo;

import com.uniqlo.sg.catalogue.R;
import ij.ky;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreListFilterSearch.kt */
/* loaded from: classes2.dex */
public final class t extends hp.a<ky> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final pm.s f39212d;

    public t(@NotNull pm.s viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f39212d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.view_store_list_filter_search;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof t;
    }

    @Override // hp.a
    public final void w(ky kyVar, int i10) {
        ky viewBinding = kyVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f39212d);
    }
}
