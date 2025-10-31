package mm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: L2StoreBasketResultBusinessModel.kt */
/* loaded from: classes2.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final b f23342a;

    /* renamed from: b, reason: collision with root package name */
    public final float f23343b;

    public g(@NotNull b currency, float f10) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.f23342a = currency;
        this.f23343b = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (Intrinsics.a(this.f23342a, gVar.f23342a) && Float.compare(this.f23343b, gVar.f23343b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f23343b) + (this.f23342a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "Price(currency=" + this.f23342a + ", value=" + this.f23343b + ")";
    }
}
