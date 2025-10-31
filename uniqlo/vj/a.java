package vj;

import org.jetbrains.annotations.NotNull;

/* compiled from: DeliverySegment.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f33496a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f33497b;

    public a(int i10, boolean z10) {
        this.f33496a = i10;
        this.f33497b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f33496a == aVar.f33496a && this.f33497b == aVar.f33497b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f33497b) + (Integer.hashCode(this.f33496a) * 31);
    }

    @NotNull
    public final String toString() {
        return "DeliverySegment(deliverySegmentId=" + this.f33496a + ", isEnabled=" + this.f33497b + ")";
    }
}
