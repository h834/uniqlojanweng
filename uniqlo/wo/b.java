package wo;

import an.o1;
import android.view.View;
import com.fastretailing.design.widget.AutoFitRecyclerView;
import com.uniqlo.sg.catalogue.R;
import gp.l;
import ij.lf;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChangeGroupCell.kt */
/* loaded from: classes2.dex */
public final class b extends hp.a<lf> {
    public static final /* synthetic */ int h = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final pm.e f34843d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final pm.a f34844e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final l f34845f;

    /* renamed from: g, reason: collision with root package name */
    public lf f34846g;

    public b(@NotNull pm.e viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f34843d = viewModel;
        pm.a aVar = viewModel.f27613f;
        if (aVar != null) {
            this.f34844e = aVar;
            this.f34845f = new l();
        } else {
            Intrinsics.k("skuType");
            throw null;
        }
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_store_change_sku_group;
    }

    @Override // hp.a
    public final void w(lf lfVar, int i10) {
        lf viewBinding = lfVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        this.f34846g = viewBinding;
        AutoFitRecyclerView autoFitRecyclerView = viewBinding.E;
        gp.e eVar = new gp.e();
        eVar.D(this.f34845f);
        autoFitRecyclerView.setAdapter(eVar);
        pm.e eVar2 = this.f34843d;
        viewBinding.n0(eVar2);
        viewBinding.H();
        eVar2.f27614i.c(o1.f1589a);
    }

    @Override // hp.a, gp.i
    @NotNull
    /* renamed from: x */
    public final hp.b<lf> n(@NotNull View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        hp.b<lf> n10 = super.n(itemView);
        n10.o(false);
        Intrinsics.checkNotNullExpressionValue(n10, "apply(...)");
        return n10;
    }
}
