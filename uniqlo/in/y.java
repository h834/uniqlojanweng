package in;

import com.uniqlo.sg.catalogue.R;
import ij.ni;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: VideoSettingMenuItem.kt */
/* loaded from: classes2.dex */
public final class y extends hp.a<ni> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final uj.q f17156d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final uj.p f17157e;

    public y(@NotNull uj.q viewModel, @NotNull uj.p item) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(item, "item");
        this.f17156d = viewModel;
        this.f17157e = item;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_video_setting_menu_item;
    }

    @Override // hp.a
    public final void w(ni niVar, int i10) {
        ni viewBinding = niVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        uj.p pVar = this.f17157e;
        boolean isLast = pVar.isLast();
        viewBinding.q0(this.f17156d);
        viewBinding.n0(pVar);
        viewBinding.o0(Boolean.valueOf(!isLast));
        viewBinding.p0(Boolean.valueOf(isLast));
    }
}
