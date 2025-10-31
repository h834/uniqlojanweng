package fo;

import com.uniqlo.sg.catalogue.R;
import ij.l9;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.t;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class c0 extends hp.a<l9> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14035d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f14036e;

    /* renamed from: f, reason: collision with root package name */
    public l9 f14037f;

    public c0(@NotNull t.c data, @NotNull wl.i1 viewModel, @NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        this.f14035d = viewModel;
        this.f14036e = imageRatio;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_collection_item;
    }

    @Override // hp.a
    public final void w(l9 l9Var, int i10) {
        l9 viewBinding = l9Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.f14037f = viewBinding;
        viewBinding.p0(this.f14035d);
        viewBinding.n0();
        viewBinding.C.setAdapter(new gp.e());
    }
}
