package xl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f36012a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f36013b;

    public n0(@NotNull String promoId, @NotNull String description) {
        Intrinsics.checkNotNullParameter(promoId, "promoId");
        Intrinsics.checkNotNullParameter(description, "description");
        this.f36012a = promoId;
        this.f36013b = description;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        if (Intrinsics.a(this.f36012a, n0Var.f36012a) && Intrinsics.a(this.f36013b, n0Var.f36013b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f36013b.hashCode() + (this.f36012a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductKingPromotion(promoId=");
        sb2.append(this.f36012a);
        sb2.append(", description=");
        return a0.a.n(sb2, this.f36013b, ")");
    }
}
