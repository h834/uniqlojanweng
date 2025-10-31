package fo;

import com.uniqlo.sg.catalogue.R;
import ij.te;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductItems.kt */
/* loaded from: classes2.dex */
public final class b3 extends hp.a<te> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wl.i1 f14032d;

    /* renamed from: e, reason: collision with root package name */
    public List<xl.e> f14033e;

    /* renamed from: f, reason: collision with root package name */
    public te f14034f;

    public b3(@NotNull wl.i1 viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f14032d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_regional_promotion_item;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof b3;
    }

    @Override // hp.a
    public final void w(te teVar, int i10) {
        xl.e eVar;
        ek.n nVar;
        te viewBinding = teVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.o0(this.f14032d);
        if (!lj.h.c(this.f14033e)) {
            List<xl.e> list = this.f14033e;
            ek.o oVar = null;
            if (list != null) {
                eVar = (xl.e) zr.z.t(list);
            } else {
                eVar = null;
            }
            if (eVar != null && (nVar = eVar.f35856b) != null) {
                oVar = nVar.f13133a;
            }
            if (oVar instanceof ek.q1) {
                ek.o oVar2 = eVar.f35856b.f13133a;
                Intrinsics.d(oVar2, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.cmsER.businessmodel.TextLayoutData");
                viewBinding.n0((ek.q1) oVar2);
            }
        }
        this.f14034f = viewBinding;
    }
}
