package xl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStylingBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<r1> f35805a;

    public a1(@NotNull List<r1> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f35805a = items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a1) && Intrinsics.a(this.f35805a, ((a1) obj).f35805a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f35805a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("ProductStyleHintBusinessModel(items="), this.f35805a, ")");
    }
}
