package u9;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BankSelectionCell.kt */
/* loaded from: classes.dex */
public final class m0 extends hp.a<i9.w> {
    @Override // gp.i
    public final int e() {
        return R.layout.lib_payment_cell_bank_selection_separator;
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof m0;
    }

    @Override // hp.a
    public final void w(i9.w wVar, int i10) {
        i9.w viewBinding = wVar;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
    }
}
