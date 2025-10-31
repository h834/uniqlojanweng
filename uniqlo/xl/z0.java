package xl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStylingBusinessModel.kt */
/* loaded from: classes2.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<k> f36225a;

    public z0(@NotNull List<k> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f36225a = items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof z0) && Intrinsics.a(this.f36225a, ((z0) obj).f36225a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f36225a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("ProductStyleBookBusinessModel(items="), this.f36225a, ")");
    }
}
