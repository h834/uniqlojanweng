package qm;

import org.jetbrains.annotations.NotNull;

/* compiled from: Point.kt */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final double f28556a = 37.785834d;

    /* renamed from: b, reason: collision with root package name */
    public final double f28557b = -122.406417d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Double.compare(this.f28556a, cVar.f28556a) == 0 && Double.compare(this.f28557b, cVar.f28557b) == 0) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Double.hashCode(this.f28557b) + (Double.hashCode(this.f28556a) * 31);
    }

    @NotNull
    public final String toString() {
        return "Point(lat=" + this.f28556a + ", lon=" + this.f28557b + ")";
    }
}
