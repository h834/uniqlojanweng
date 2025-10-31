package fo;

import android.widget.TextView;
import com.uniqlo.sg.catalogue.R;
import ij.rc;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class m3 extends hp.a<rc> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final xl.r1 f14161d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14162e;

    public m3(@NotNull xl.r1 item, @NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14161d = item;
        this.f14162e = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_user_styling;
    }

    @Override // hp.a
    public final void w(rc rcVar, int i10) {
        rc viewBinding = rcVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.o0(this.f14162e);
        viewBinding.n0(this.f14161d);
        TextView name = viewBinding.H;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        Intrinsics.checkNotNullExpressionValue(v0.x.a(name, new l3(name, viewBinding)), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
    }
}
