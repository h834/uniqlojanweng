package xl;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductPickupBusinessModel.kt */
/* loaded from: classes2.dex */
public final class q0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<String, List<r0>> f36044a;

    /* JADX WARN: Multi-variable type inference failed */
    public q0(@NotNull Map<String, ? extends List<r0>> pickupItems) {
        Intrinsics.checkNotNullParameter(pickupItems, "pickupItems");
        this.f36044a = pickupItems;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof q0) && Intrinsics.a(this.f36044a, ((q0) obj).f36044a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f36044a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "ProductPickupBusinessModel(pickupItems=" + this.f36044a + ")";
    }
}
