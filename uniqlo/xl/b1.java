package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductStylingBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final d1 f35835a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final d1 f35836b;

    public b1(@NotNull d1 stylingBook, @NotNull d1 stylingHint) {
        Intrinsics.checkNotNullParameter(stylingBook, "stylingBook");
        Intrinsics.checkNotNullParameter(stylingHint, "stylingHint");
        this.f35835a = stylingBook;
        this.f35836b = stylingHint;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        if (Intrinsics.a(this.f35835a, b1Var.f35835a) && Intrinsics.a(this.f35836b, b1Var.f35836b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f35836b.hashCode() + (this.f35835a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "ProductStylingBusinessModel(stylingBook=" + this.f35835a + ", stylingHint=" + this.f35836b + ")";
    }
}
