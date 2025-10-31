package fo;

import android.widget.TextView;
import com.uniqlo.sg.catalogue.R;
import ij.tc;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class o3 extends hp.a<tc> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final xl.s1 f14194d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14195e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final xl.e1 f14196f;

    public o3(@NotNull xl.s1 item, @NotNull wl.i1 viewModel, @NotNull xl.e1 type) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(type, "type");
        this.f14194d = item;
        this.f14195e = viewModel;
        this.f14196f = type;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_user_stylings;
    }

    @Override // hp.a
    public final void w(tc tcVar, int i10) {
        tc viewBinding = tcVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.p0(this.f14195e);
        viewBinding.n0(this.f14194d);
        viewBinding.o0(this.f14196f);
        TextView name = viewBinding.H;
        Intrinsics.checkNotNullExpressionValue(name, "name");
        Intrinsics.checkNotNullExpressionValue(v0.x.a(name, new n3(name, viewBinding)), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
    }
}
