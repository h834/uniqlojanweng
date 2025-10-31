package fo;

import com.uniqlo.sg.catalogue.R;
import ij.fa;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class b extends hp.a<fa> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14028d;

    public b(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14028d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_add_to_cart;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof w;
    }

    @Override // hp.a
    public final void w(fa faVar, int i10) {
        fa viewBinding = faVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14028d);
    }
}
