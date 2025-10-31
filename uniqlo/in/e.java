package in;

import com.uniqlo.sg.catalogue.R;
import ij.g0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppSettingMenuItem.kt */
/* loaded from: classes2.dex */
public final class e extends hp.a<g0> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final uj.b f17109d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final uj.a f17110e;

    public e(@NotNull uj.b viewModel, @NotNull uj.a item) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(item, "item");
        this.f17109d = viewModel;
        this.f17110e = item;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_app_setting_menu_item;
    }

    @Override // hp.a
    public final void w(g0 g0Var, int i10) {
        g0 viewBinding = g0Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        uj.a aVar = this.f17110e;
        boolean isLast = aVar.isLast();
        viewBinding.q0(this.f17109d);
        viewBinding.n0(aVar);
        viewBinding.o0(Boolean.valueOf(!isLast));
        viewBinding.p0(Boolean.valueOf(isLast));
    }
}
