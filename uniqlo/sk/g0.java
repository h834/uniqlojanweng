package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class g0 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f30933a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f30934b;

    public g0(@NotNull String title, boolean z10) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.f30933a = title;
        this.f30934b = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        if (Intrinsics.a(this.f30933a, g0Var.f30933a) && this.f30934b == g0Var.f30934b) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f30934b) + (this.f30933a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "LinkButtonData(title=" + this.f30933a + ", disable=" + this.f30934b + ")";
    }
}
