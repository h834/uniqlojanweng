package o8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusCache.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f25636a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f25637b;

    public a(@NotNull String code, @NotNull String symbol) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(symbol, "symbol");
        this.f25636a = code;
        this.f25637b = symbol;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f25636a, aVar.f25636a) && Intrinsics.a(this.f25637b, aVar.f25637b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f25637b.hashCode() + (this.f25636a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CurrencyEntityCache(code=");
        sb2.append(this.f25636a);
        sb2.append(", symbol=");
        return androidx.activity.b.h(sb2, this.f25637b, ')');
    }
}
