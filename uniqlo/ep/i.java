package ep;

import com.uniqlo.sg.catalogue.R;
import ij.t8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OfflineItem.kt */
/* loaded from: classes2.dex */
public final class i extends hp.a<t8> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final rj.a f13353d;

    public i(@NotNull rj.a viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f13353d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_offline;
    }

    @Override // hp.a
    public final void w(t8 t8Var, int i10) {
        t8 viewBinding = t8Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(this.f13353d);
    }
}
