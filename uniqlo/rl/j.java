package rl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NormalizedOrderStatusData.kt */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f29923a;

    public j(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f29923a = name;
    }

    public final boolean equals(Object obj) {
        if (obj != null && (obj instanceof j)) {
            return Intrinsics.a(this.f29923a, ((j) obj).f29923a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f29923a.hashCode();
    }

    @NotNull
    public final String toString() {
        return a0.a.n(new StringBuilder("OrderStatusCategoryLabelData(name="), this.f29923a, ")");
    }
}
