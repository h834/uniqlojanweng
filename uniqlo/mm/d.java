package mm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: L2StoreBasketResultBusinessModel.kt */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final g f23333a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f23334b;

    public d(@NotNull g price, @NotNull String label) {
        Intrinsics.checkNotNullParameter(price, "price");
        Intrinsics.checkNotNullParameter(label, "label");
        this.f23333a = price;
        this.f23334b = label;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (Intrinsics.a(this.f23333a, dVar.f23333a) && Intrinsics.a(this.f23334b, dVar.f23334b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f23334b.hashCode() + (this.f23333a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "L2StoreBasketOrderSummaryEntry(price=" + this.f23333a + ", label=" + this.f23334b + ")";
    }
}
