package am;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListBusinessModel.kt */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1231a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f1232b;

    public d(@NotNull String code, @NotNull String name) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f1231a = code;
        this.f1232b = name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (Intrinsics.a(this.f1231a, dVar.f1231a) && Intrinsics.a(this.f1232b, dVar.f1232b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1232b.hashCode() + (this.f1231a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Pld(code=");
        sb2.append(this.f1231a);
        sb2.append(", name=");
        return a0.a.n(sb2, this.f1232b, ")");
    }
}
