package yo;

import com.uniqlo.sg.catalogue.R;
import gk.x;
import ij.hf;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pm.l0;

/* compiled from: RecommendStoreListSectionCell.kt */
/* loaded from: classes2.dex */
public final class a extends hp.a<hf> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final qm.g f37625d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final l0 f37626e;

    public a(@NotNull qm.g item, @NotNull l0 storeListViewModel) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(storeListViewModel, "storeListViewModel");
        this.f37625d = item;
        this.f37626e = storeListViewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_store;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if ((other instanceof a) && Intrinsics.a(this.f37625d.f28576k, ((a) other).f37625d.f28576k)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(hf hfVar, int i10) {
        boolean z10;
        hf viewBinding = hfVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        l0 l0Var = this.f37626e;
        h1.l lVar = l0Var.H0;
        qm.g gVar = this.f37625d;
        boolean contains = lVar.contains(String.valueOf(gVar.f28576k));
        viewBinding.q0(l0Var);
        viewBinding.o0(gVar);
        viewBinding.n0(Boolean.valueOf(contains));
        viewBinding.p0(Boolean.FALSE);
        x xVar = gVar.f28573g;
        if (xVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if ((xVar == x.LOW_STOCK || xVar == x.IN_STOCK) && l0Var.G0.f15069b && contains && l0Var.f27677w.F0()) {
                l0Var.B(String.valueOf(gVar.f28576k));
                if (l0Var.f27664p.U3()) {
                    int i11 = l0Var.f27683z;
                    if (i11 == -1 || i11 >= i10) {
                        l0Var.A = true;
                        l0Var.f27683z = i10;
                        viewBinding.p0(Boolean.TRUE);
                    }
                }
            }
        }
    }
}
