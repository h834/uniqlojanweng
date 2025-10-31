package am;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductListBusinessModel.kt */
/* loaded from: classes2.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f1269a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f1270b;

    public i(@NotNull String code, @NotNull String name) {
        Intrinsics.checkNotNullParameter(code, "code");
        Intrinsics.checkNotNullParameter(name, "name");
        this.f1269a = code;
        this.f1270b = name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (Intrinsics.a(this.f1269a, iVar.f1269a) && Intrinsics.a(this.f1270b, iVar.f1270b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f1270b.hashCode() + (this.f1269a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Size(code=");
        sb2.append(this.f1269a);
        sb2.append(", name=");
        return a0.a.n(sb2, this.f1270b, ")");
    }
}
