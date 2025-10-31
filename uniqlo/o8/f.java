package o8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusCache.kt */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f25662a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f25663b;

    public f(@NotNull String currencyCode, @NotNull String value) {
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f25662a = currencyCode;
        this.f25663b = value;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (Intrinsics.a(this.f25662a, fVar.f25662a) && Intrinsics.a(this.f25663b, fVar.f25663b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f25663b.hashCode() + (this.f25662a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OrderStatusPaymentPriceCache(currencyCode=");
        sb2.append(this.f25662a);
        sb2.append(", value=");
        return androidx.activity.b.h(sb2, this.f25663b, ')');
    }
}
