package o8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusCache.kt */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f25724a;

    /* renamed from: b, reason: collision with root package name */
    public final float f25725b;

    public k(@NotNull a currency, float f10) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.f25724a = currency;
        this.f25725b = f10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (Intrinsics.a(this.f25724a, kVar.f25724a) && Float.compare(this.f25725b, kVar.f25725b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f25725b) + (this.f25724a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "PriceEntityCache(currency=" + this.f25724a + ", value=" + this.f25725b + ')';
    }
}
