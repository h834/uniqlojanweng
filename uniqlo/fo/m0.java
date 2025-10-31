package fo;

import com.uniqlo.sg.catalogue.R;
import ij.za;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class m0 extends hp.a<za> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14156d;

    public m0(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14156d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_flower_store_header;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof m0;
    }

    @Override // hp.a
    public final void w(za zaVar, int i10) {
        za viewBinding = zaVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14156d);
    }
}
