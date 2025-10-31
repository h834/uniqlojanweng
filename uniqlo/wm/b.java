package wm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterState.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f34808a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f34809b;

    public b(@NotNull String name, @NotNull String sizeCode) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(sizeCode, "sizeCode");
        this.f34808a = name;
        this.f34809b = sizeCode;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f34808a, bVar.f34808a) && Intrinsics.a(this.f34809b, bVar.f34809b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f34809b.hashCode() + (this.f34808a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ClothesSizeFilterOption(name=");
        sb2.append(this.f34808a);
        sb2.append(", sizeCode=");
        return a0.a.n(sb2, this.f34809b, ")");
    }
}
