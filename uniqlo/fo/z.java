package fo;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import ij.x9;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.t;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class z extends hp.a<x9> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final t.a f14403d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14404e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f14405f;

    /* renamed from: g, reason: collision with root package name */
    public final int f14406g;

    public z(@NotNull t.a data, @NotNull wl.i1 viewModel, boolean z10, int i10) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14403d = data;
        this.f14404e = viewModel;
        this.f14405f = z10;
        this.f14406g = i10;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_image_plus_text;
    }

    @Override // hp.a
    public final void w(x9 x9Var, int i10) {
        x9 viewBinding = x9Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        Context context = viewBinding.f15082e.getContext();
        t.a aVar = this.f14403d;
        viewBinding.n0(aVar);
        viewBinding.o0(this.f14404e);
        if (!this.f14405f) {
            ConstraintLayout constraintLayout = viewBinding.G;
            Intrinsics.c(constraintLayout);
            lj.b.r(constraintLayout, lj.k.b(Integer.valueOf(this.f14406g)));
        }
        viewBinding.D.setTextColor(context.getColor(aVar.f36087l));
    }
}
