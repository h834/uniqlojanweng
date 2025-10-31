package fo;

import com.uniqlo.sg.catalogue.R;
import ij.ta;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class h extends hp.a<ta> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final xl.k f14083d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14084e;

    public h(@NotNull xl.k item, @NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14083d = item;
        this.f14084e = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_default_styling;
    }

    @Override // hp.a
    public final void w(ta taVar, int i10) {
        ta viewBinding = taVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.o0(this.f14084e);
        viewBinding.n0(this.f14083d);
    }
}
