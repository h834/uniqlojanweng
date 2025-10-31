package fo;

import androidx.recyclerview.widget.RecyclerView;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.uniqlo.sg.catalogue.R;
import ij.zb;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class o2 extends hp.a<zb> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14192d;

    /* renamed from: e, reason: collision with root package name */
    public zb f14193e;

    public o2(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14192d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_store_inventories;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof o2;
    }

    @Override // hp.a
    public final void w(zb zbVar, int i10) {
        zb viewBinding = zbVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.o0(this.f14192d);
        viewBinding.n0(Boolean.FALSE);
        gp.e eVar = new gp.e();
        RecyclerView recyclerView = viewBinding.G.C;
        FlexboxLayoutManager flexboxLayoutManager = new FlexboxLayoutManager(viewBinding.f15082e.getContext());
        flexboxLayoutManager.f1(2);
        recyclerView.setLayoutManager(flexboxLayoutManager);
        recyclerView.setAdapter(eVar);
        this.f14193e = viewBinding;
    }
}
