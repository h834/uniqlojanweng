package so;

import an.s1;
import com.uniqlo.sg.catalogue.R;
import fm.d;
import ij.re;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RegionItem.kt */
/* loaded from: classes2.dex */
public final class a extends hp.a<re> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final s1 f31299d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f31300e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final d f31301f;

    public a(@NotNull s1 region, boolean z10, @NotNull d viewModel) {
        Intrinsics.checkNotNullParameter(region, "region");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f31299d = region;
        this.f31300e = z10;
        this.f31301f = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_region_setting;
    }

    @Override // hp.a
    public final void w(re reVar, int i10) {
        re viewBinding = reVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.o0(this.f31299d);
        viewBinding.p0(this.f31300e);
        viewBinding.n0(this.f31301f);
    }
}
