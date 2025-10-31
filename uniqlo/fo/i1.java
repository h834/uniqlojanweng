package fo;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import ij.vd;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.t;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class i1 extends hp.a<vd> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final t.d f14098d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f14099e;

    /* renamed from: f, reason: collision with root package name */
    public final int f14100f;

    public i1(@NotNull t.d data, boolean z10) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f14098d = data;
        this.f14099e = z10;
        this.f14100f = 16;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_title_item;
    }

    @Override // hp.a
    public final void w(vd vdVar, int i10) {
        vd viewBinding = vdVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        if (!this.f14099e) {
            ConstraintLayout constraintLayout = viewBinding.C;
            Intrinsics.c(constraintLayout);
            lj.b.r(constraintLayout, lj.k.b(Integer.valueOf(this.f14100f)));
        }
        viewBinding.n0(this.f14098d);
    }
}
