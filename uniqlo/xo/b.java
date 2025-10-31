package xo;

import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreDetailItems.kt */
/* loaded from: classes2.dex */
public final class b extends gp.i<gp.h> {
    @Override // gp.i
    public final int e() {
        return R.layout.cell_store_detail_border;
    }

    @Override // gp.i
    public final void k(@NotNull gp.h viewHolder) {
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
    }

    @Override // gp.i
    public final boolean s(@NotNull gp.i<?> other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return other instanceof b;
    }
}
