package cp;

import com.uniqlo.sg.catalogue.R;
import ij.rh;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StyleHintFilterClothesSizeItem.kt */
/* loaded from: classes2.dex */
public final class c extends hp.a<rh> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wm.b f11192d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final vm.f f11193e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f11194f;

    public c(@NotNull wm.b item, @NotNull vm.f viewModel, boolean z10) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f11192d = item;
        this.f11193e = viewModel;
        this.f11194f = z10;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_style_hint_filter_clothes_size;
    }

    @Override // hp.a
    public final void w(rh rhVar, int i10) {
        rh viewBinding = rhVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.o0(this.f11192d);
        viewBinding.p0(this.f11193e);
        viewBinding.n0(Boolean.valueOf(this.f11194f));
    }
}
