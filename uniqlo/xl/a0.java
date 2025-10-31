package xl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCollectionBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<b0> f35804a;

    public a0(@NotNull List<b0> productItems) {
        Intrinsics.checkNotNullParameter(productItems, "productItems");
        this.f35804a = productItems;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a0) && Intrinsics.a(this.f35804a, ((a0) obj).f35804a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f35804a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("ProductCollectionBusinessModel(productItems="), this.f35804a, ")");
    }
}
