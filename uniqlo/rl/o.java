package rl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NormalizedOrderStatusData.kt */
/* loaded from: classes2.dex */
public final class o {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f29971a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f29972b;

    public o(@NotNull String currencyCode, @NotNull String value) {
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(value, "value");
        this.f29971a = currencyCode;
        this.f29972b = value;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof o)) {
            return false;
        }
        o oVar = (o) obj;
        if (!Intrinsics.a(this.f29971a, oVar.f29971a) || !Intrinsics.a(this.f29972b, oVar.f29972b)) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return this.f29972b.hashCode() + (this.f29971a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OrderStatusPaymentPriceData(currencyCode=");
        sb2.append(this.f29971a);
        sb2.append(", value=");
        return a0.a.n(sb2, this.f29972b, ")");
    }
}
