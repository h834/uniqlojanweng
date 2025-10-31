package mm;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: L2StoreBasketsResultBusinessModel.kt */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<e> f23341a;

    public f(@NotNull List<e> stores) {
        Intrinsics.checkNotNullParameter(stores, "stores");
        this.f23341a = stores;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof f) && Intrinsics.a(this.f23341a, ((f) obj).f23341a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f23341a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("L2StoreBasketsResultBusinessModel(stores="), this.f23341a, ")");
    }
}
