package no;

import org.jetbrains.annotations.NotNull;

/* compiled from: LineUpImagePlusTextList.kt */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f24600a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f24601b;

    public d(boolean z10, boolean z11) {
        this.f24600a = z10;
        this.f24601b = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f24600a == dVar.f24600a && this.f24601b == dVar.f24601b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f24601b) + (Boolean.hashCode(this.f24600a) * 31);
    }

    @NotNull
    public final String toString() {
        return "LineUpItemStatus(isActive=" + this.f24600a + ", isRightAnimation=" + this.f24601b + ")";
    }
}
