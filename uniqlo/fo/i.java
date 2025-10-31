package fo;

import com.uniqlo.sg.catalogue.R;
import ij.va;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class i extends hp.a<va> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final xl.c1 f14094d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14095e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final xl.e1 f14096f;

    public i(@NotNull xl.c1 item, @NotNull wl.i1 viewModel, @NotNull xl.e1 type) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f14094d = item;
        this.f14095e = viewModel;
        this.f14096f = type;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_default_stylings;
    }

    @Override // hp.a
    public final void w(va vaVar, int i10) {
        va viewBinding = vaVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.p0(this.f14095e);
        viewBinding.n0(this.f14094d);
        viewBinding.o0(this.f14096f);
    }
}
