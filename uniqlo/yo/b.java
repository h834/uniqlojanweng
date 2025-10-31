package yo;

import com.uniqlo.sg.catalogue.R;
import ij.le;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pm.l0;

/* compiled from: RecommendStoreListSectionCell.kt */
/* loaded from: classes2.dex */
public final class b extends hp.a<le> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final l0 f37627d;

    public b(@NotNull l0 storeListViewModel) {
        Intrinsics.checkNotNullParameter(storeListViewModel, "storeListViewModel");
        this.f37627d = storeListViewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_recommend_store_description;
    }

    @Override // hp.a
    public final void w(le leVar, int i10) {
        le viewBinding = leVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f37627d);
    }
}
