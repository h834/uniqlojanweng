package cp;

import com.uniqlo.sg.catalogue.R;
import ij.xh;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StyleHintFilterModelHeightItem.kt */
/* loaded from: classes2.dex */
public final class l extends hp.a<xh> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wm.h f11214d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final vm.f f11215e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f11216f;

    public l(@NotNull wm.h item, @NotNull vm.f viewModel, boolean z10) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f11214d = item;
        this.f11215e = viewModel;
        this.f11216f = z10;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_style_hint_filter_model_height;
    }

    @Override // hp.a
    public final void w(xh xhVar, int i10) {
        xh viewBinding = xhVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.o0(this.f11214d);
        viewBinding.p0(this.f11215e);
        viewBinding.n0(Boolean.valueOf(this.f11216f));
    }
}
