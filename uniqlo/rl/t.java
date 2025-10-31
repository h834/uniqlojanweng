package rl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NormalizedOrderStatusData.kt */
/* loaded from: classes2.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final a f30011a;

    /* renamed from: b, reason: collision with root package name */
    public final float f30012b;

    public t(@NotNull a currency, float f10) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        this.f30011a = currency;
        this.f30012b = f10;
    }

    public final boolean equals(Object obj) {
        boolean z10;
        if (obj == null || !(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (!this.f30011a.equals(tVar.f30011a)) {
            return false;
        }
        if (this.f30012b == tVar.f30012b) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        return Float.hashCode(this.f30012b) + (this.f30011a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "PriceEntityData(currency=" + this.f30011a + ", value=" + this.f30012b + ")";
    }
}
