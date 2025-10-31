package cp;

import com.uniqlo.sg.catalogue.R;
import ij.vh;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StyleHintFilterGenderItem.kt */
/* loaded from: classes2.dex */
public final class i extends hp.a<vh> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final wm.g f11207d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final vm.f f11208e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f11209f;

    public i(@NotNull wm.g item, @NotNull vm.f viewModel, boolean z10) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f11207d = item;
        this.f11208e = viewModel;
        this.f11209f = z10;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_style_hint_filter_gender;
    }

    @Override // hp.a
    public final void w(vh vhVar, int i10) {
        vh viewBinding = vhVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        viewBinding.q0(this.f11208e);
        wm.g gVar = this.f11207d;
        viewBinding.o0(gVar);
        String string = viewBinding.f15082e.getContext().getString(gVar.getTitleResId());
        wm.g gVar2 = wm.g.ALL;
        Intrinsics.c(string);
        if (gVar != gVar2) {
            string = string.toUpperCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(string, "toUpperCase(...)");
        }
        viewBinding.p0(string);
        viewBinding.n0(Boolean.valueOf(this.f11209f));
    }
}
