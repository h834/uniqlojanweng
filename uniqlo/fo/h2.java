package fo;

import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import ij.nb;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class h2 extends hp.a<nb> {

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ int f14091f = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14092d;

    /* renamed from: e, reason: collision with root package name */
    public nb f14093e;

    public h2(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14092d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_plds;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof h2;
    }

    @Override // hp.a
    public final void w(nb nbVar, int i10) {
        nb viewBinding = nbVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.f14093e = viewBinding;
        gp.e eVar = new gp.e();
        eVar.f14956e = new a1.d(this, 20);
        viewBinding.n0(this.f14092d);
        RecyclerView recyclerView = viewBinding.G;
        recyclerView.setNestedScrollingEnabled(false);
        recyclerView.setAdapter(eVar);
    }
}
