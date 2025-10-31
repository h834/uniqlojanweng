package dn;

import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkStatus.kt */
/* loaded from: classes2.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f12147a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f12148b;

    public f(boolean z10, boolean z11) {
        this.f12147a = z10;
        this.f12148b = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (this.f12147a == fVar.f12147a && this.f12148b == fVar.f12148b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f12148b) + (Boolean.hashCode(this.f12147a) * 31);
    }

    @NotNull
    public final String toString() {
        return "NetworkStatus(wifiEnable=" + this.f12147a + ", mobileEnable=" + this.f12148b + ")";
    }

    public f() {
        this(false, false);
    }
}
