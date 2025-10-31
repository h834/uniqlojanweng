package zl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListItem.kt */
/* loaded from: classes2.dex */
public final class h0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final f0 f38652a;

    public h0(@NotNull f0 layoutData) {
        Intrinsics.checkNotNullParameter(layoutData, "layoutData");
        this.f38652a = layoutData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof h0) && Intrinsics.a(this.f38652a, ((h0) obj).f38652a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f38652a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "ProductListItem(layoutData=" + this.f38652a + ")";
    }
}
