package ms;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageReference.kt */
/* loaded from: classes2.dex */
public final class n implements c {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Class<?> f23711a;

    public n(@NotNull Class jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter("", "moduleName");
        this.f23711a = jClass;
    }

    @Override // ms.c
    @NotNull
    public final Class<?> a() {
        return this.f23711a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof n) {
            if (Intrinsics.a(this.f23711a, ((n) obj).f23711a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f23711a.hashCode();
    }

    @NotNull
    public final String toString() {
        return this.f23711a.toString() + " (Kotlin reflection is not available)";
    }
}
