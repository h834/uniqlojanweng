package fo;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class l0 extends hp.a<ij.q2> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14149d;

    public l0(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14149d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_feature_list_item;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof l0;
    }

    @Override // hp.a
    public final void w(ij.q2 q2Var, int i10) {
        List<xl.l0> list;
        ij.q2 viewBinding = q2Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        gp.e eVar = new gp.e();
        RecyclerView recyclerView = viewBinding.C;
        recyclerView.getContext();
        recyclerView.setLayoutManager(new LinearLayoutManager(1));
        recyclerView.setAdapter(eVar);
        recyclerView.setHasFixedSize(false);
        recyclerView.setNestedScrollingEnabled(false);
        eVar.F();
        wl.i1 i1Var = this.f14149d;
        xl.y yVar = i1Var.f34605r3;
        if (yVar != null && (list = yVar.f36179g) != null) {
            for (xl.l0 l0Var : list) {
                eVar.D(new k0(i1Var, l0Var.f35966a, l0Var.f35972g));
            }
        }
    }
}
