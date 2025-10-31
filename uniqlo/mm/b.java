package mm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: L2StoreBasketResultBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f23326a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f23327b;

    public b(@NotNull String code, @NotNull String symbol) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        this.f23326a = code;
        this.f23327b = symbol;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f23326a, bVar.f23326a) && Intrinsics.a(this.f23327b, bVar.f23327b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f23327b.hashCode() + (this.f23326a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Currency(code=");
        sb2.append(this.f23326a);
        sb2.append(", symbol=");
        return a0.a.n(sb2, this.f23327b, ")");
    }
}
