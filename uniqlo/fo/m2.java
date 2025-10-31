package fo;

import android.content.Context;
import android.view.View;
import com.uniqlo.ja.catalogue.view.widget.SimilarProductsTableView;
import com.uniqlo.sg.catalogue.R;
import ij.vb;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class m2 extends hp.a<vb> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14159d;

    /* renamed from: e, reason: collision with root package name */
    public vb f14160e;

    public m2(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14159d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_product_item_similar_products;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof m2;
    }

    @Override // hp.a
    public final void w(vb vbVar, int i10) {
        vb viewBinding = vbVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.f14160e = viewBinding;
        wl.i1 i1Var = this.f14159d;
        viewBinding.n0(i1Var);
        View view = viewBinding.f15082e;
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        com.uniqlo.ja.catalogue.view.widget.a aVar = new com.uniqlo.ja.catalogue.view.widget.a(context, 0);
        SimilarProductsTableView similarProductsTableView = viewBinding.E;
        similarProductsTableView.setViewingProductBackground(aVar);
        Context context2 = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        com.uniqlo.ja.catalogue.view.widget.a aVar2 = new com.uniqlo.ja.catalogue.view.widget.a(context2, 1);
        similarProductsTableView.setSimilarProductsBackground(aVar2);
        similarProductsTableView.setOnScrollListener(aVar2);
        similarProductsTableView.setOnClickSimilarProductListener(i1Var);
        similarProductsTableView.setBffVersion2(i1Var.B1());
    }
}
