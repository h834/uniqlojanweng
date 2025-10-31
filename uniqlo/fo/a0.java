package fo;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import ij.z8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.t;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class a0 extends hp.a<z8> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final t.b f14022d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14023e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f14024f;

    /* renamed from: g, reason: collision with root package name */
    public final int f14025g;

    public a0(@NotNull t.b data, @NotNull wl.i1 viewModel, boolean z10, int i10) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14022d = data;
        this.f14023e = viewModel;
        this.f14024f = z10;
        this.f14025g = i10;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_banner;
    }

    @Override // hp.a
    public final void w(z8 z8Var, int i10) {
        z8 viewBinding = z8Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f14022d);
        viewBinding.o0(this.f14023e);
        if (!this.f14024f) {
            ConstraintLayout constraintLayout = viewBinding.C;
            Intrinsics.c(constraintLayout);
            lj.b.r(constraintLayout, lj.k.b(Integer.valueOf(this.f14025g)));
        }
    }
}
