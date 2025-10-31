package ap;

import com.uniqlo.sg.catalogue.R;
import ij.ch;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import um.z;

/* compiled from: StoreSelectionItems.kt */
/* loaded from: classes2.dex */
public final class f extends hp.a<ch> {

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ int f6161e = 0;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final z f6162d;

    public f(@NotNull z viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f6162d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_store_selection_filter;
    }

    @Override // hp.a
    public final void w(ch chVar, int i10) {
        ch viewBinding = chVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.n0(Boolean.FALSE);
        viewBinding.f15082e.setOnClickListener(new ao.f(3, this, viewBinding));
        viewBinding.H();
    }
}
