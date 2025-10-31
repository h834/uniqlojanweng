package xl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<s> f36052a;

    public r() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof r) && Intrinsics.a(this.f36052a, ((r) obj).f36052a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f36052a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("NextProductBusinessModel(nextModel="), this.f36052a, ")");
    }

    public r(int i10) {
        this(zr.b0.f39229a);
    }

    public r(@NotNull List<s> nextModel) {
        Intrinsics.checkNotNullParameter(nextModel, "nextModel");
        this.f36052a = nextModel;
    }
}
