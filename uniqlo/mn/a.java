package mn;

import com.uniqlo.sg.catalogue.R;
import gp.i;
import ij.l8;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NoItemData.kt */
/* loaded from: classes2.dex */
public final class a extends hp.a<l8> {
    @Override // gp.i
    public final int e() {
        return R.layout.cell_no_item_data;
    }

    @Override // gp.i
    public final boolean r(@NotNull i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return s(other);
    }

    @Override // gp.i
    public final boolean s(@NotNull i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        if (super.s(other) && (other instanceof a)) {
            return true;
        }
        return false;
    }

    @Override // hp.a
    public final void w(l8 l8Var, int i10) {
        l8 viewBinding = l8Var;
        Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
    }
}
