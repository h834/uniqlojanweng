package fo;

import com.uniqlo.sg.catalogue.R;
import ij.p5;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class n extends hp.a<p5> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final ek.q1 f14163d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14164e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final xl.d f14165f;

    public n(@NotNull ek.q1 data, @NotNull wl.i1 productViewModel, @NotNull xl.d modalData) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(productViewModel, "productViewModel");
        Intrinsics.checkNotNullParameter(modalData, "modalData");
        this.f14163d = data;
        this.f14164e = productViewModel;
        this.f14165f = modalData;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_i_mark_item;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof n;
    }

    @Override // hp.a
    public final void w(p5 p5Var, int i10) {
        p5 viewBinding = p5Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14163d);
        viewBinding.p0(this.f14164e);
        viewBinding.o0(this.f14165f);
        viewBinding.H();
    }
}
