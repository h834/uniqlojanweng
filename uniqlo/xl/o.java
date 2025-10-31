package xl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeStylingListBusinessModel.kt */
/* loaded from: classes2.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<n> f36014a;

    public o(@NotNull List<n> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f36014a = items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof o) && Intrinsics.a(this.f36014a, ((o) obj).f36014a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f36014a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("HomeStylingListBusinessModel(items="), this.f36014a, ")");
    }
}
