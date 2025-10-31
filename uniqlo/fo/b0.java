package fo;

import android.content.Context;
import android.widget.TextView;
import com.uniqlo.sg.catalogue.R;
import ij.td;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.t;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class b0 extends hp.a<td> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final t.e f14029d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14030e;

    public b0(@NotNull t.e data, @NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14029d = data;
        this.f14030e = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_ticker;
    }

    @Override // hp.a
    public final void w(td tdVar, int i10) {
        boolean z10;
        td viewBinding = tdVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        Context context = viewBinding.f15082e.getContext();
        t.e eVar = this.f14029d;
        viewBinding.p0(eVar);
        viewBinding.q0(this.f14030e);
        viewBinding.o0(Boolean.valueOf(eVar.f36111m));
        xl.p1 p1Var = xl.p1.WITH_LINK;
        xl.p1 p1Var2 = eVar.f36110l;
        int i11 = 1;
        if (p1Var2 == p1Var) {
            z10 = true;
        } else {
            z10 = false;
        }
        viewBinding.n0(Boolean.valueOf(z10));
        viewBinding.f15082e.setBackgroundColor(context.getColor(eVar.f36108j));
        int color = context.getColor(eVar.f36109k);
        TextView textView = viewBinding.E;
        textView.setTextColor(color);
        if (p1Var2 == p1Var) {
            i11 = 8388611;
        }
        textView.setGravity(i11);
    }
}
