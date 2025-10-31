package hn;

import com.uniqlo.sg.catalogue.R;
import ij.a0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountMenuHelper.kt */
/* loaded from: classes2.dex */
public final class c extends hp.a<a0> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final sj.f f16043d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final sj.a f16044e;

    public c(@NotNull sj.f viewModel, @NotNull sj.a item) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(item, "item");
        this.f16043d = viewModel;
        this.f16044e = item;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_account_menu_item;
    }

    @Override // hp.a
    public final void w(a0 a0Var, int i10) {
        a0 viewBinding = a0Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        sj.f fVar = this.f16043d;
        sj.b bVar = fVar.E;
        sj.a aVar = this.f16044e;
        boolean isLast = aVar.isLast(bVar);
        viewBinding.q0(fVar);
        viewBinding.n0(aVar);
        viewBinding.o0(Boolean.valueOf(!isLast));
        viewBinding.p0(Boolean.valueOf(isLast));
    }
}
