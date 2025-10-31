package rl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NormalizedOrderStatusData.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f29896a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f29897b;

    public a(@NotNull String code, @NotNull String symbol) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        this.f29896a = code;
        this.f29897b = symbol;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (!Intrinsics.a(this.f29896a, aVar.f29896a) || !Intrinsics.a(this.f29897b, aVar.f29897b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f29897b.hashCode() + (this.f29896a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CurrencyEntityData(code=");
        sb2.append(this.f29896a);
        sb2.append(", symbol=");
        return a0.a.n(sb2, this.f29897b, ")");
    }
}
