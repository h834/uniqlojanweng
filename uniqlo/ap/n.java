package ap;

import android.widget.Button;
import com.uniqlo.sg.catalogue.R;
import ij.kh;
import kotlin.jvm.internal.Intrinsics;
import lj.k0;
import lj.q0;
import org.jetbrains.annotations.NotNull;
import um.z;

/* compiled from: StoreSelectionItems.kt */
/* loaded from: classes2.dex */
public final class n extends hp.a<kh> {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final z f6214d;

    public n(@NotNull z viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.f6214d = viewModel;
    }

    @Override // gp.i
    public final int e() {
        return R.layout.cell_store_selection_selected_store;
    }

    @Override // hp.a
    public final void w(kh khVar, int i10) {
        kh viewBinding = khVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
        z zVar = this.f6214d;
        viewBinding.o0(zVar);
        viewBinding.n0(zVar.x());
        Button selectStoreButton = viewBinding.C;
        Intrinsics.checkNotNullExpressionValue(selectStoreButton, "selectStoreButton");
        int a10 = k0.a(16);
        Intrinsics.checkNotNullParameter(selectStoreButton, "<this>");
        selectStoreButton.post(new q0(selectStoreButton, a10));
    }
}
