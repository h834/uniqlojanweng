package fo;

import com.uniqlo.sg.catalogue.R;
import ij.db;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class a2 extends hp.a<db> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14027d;

    public a2(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14027d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_material;
    }

    @Override // gp.i
    public final boolean r(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof a2) && Intrinsics.a(((a2) other).f14027d.B1, this.f14027d.B1)) {
            return true;
        }
        return false;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof a2;
    }

    @Override // hp.a
    public final void w(db dbVar, int i10) {
        db viewBinding = dbVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14027d);
    }
}
