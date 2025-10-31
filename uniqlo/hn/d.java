package hn;

import com.uniqlo.sg.catalogue.R;
import ij.c0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountMenuHelper.kt */
/* loaded from: classes2.dex */
public final class d extends hp.a<c0> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final sj.f f16045d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final sj.a f16046e;

    public d(@NotNull sj.f viewModel, @NotNull sj.a item) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(item, "item");
        this.f16045d = viewModel;
        this.f16046e = item;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_account_menu_item_with_sub_title;
    }

    @Override // hp.a
    public final void w(c0 c0Var, int i10) {
        c0 viewBinding = c0Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        sj.f fVar = this.f16045d;
        sj.b bVar = fVar.E;
        sj.a aVar = this.f16046e;
        boolean isLast = aVar.isLast(bVar);
        viewBinding.q0(fVar);
        viewBinding.n0(aVar);
        viewBinding.o0(Boolean.valueOf(!isLast));
        viewBinding.p0(Boolean.valueOf(isLast));
    }
}
