package ul;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreModeMaintenance.kt */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f32693a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f32694b;

    public c(@NotNull String message, boolean z10) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.f32693a = z10;
        this.f32694b = message;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f32693a == cVar.f32693a && Intrinsics.a(this.f32694b, cVar.f32694b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f32694b.hashCode() + (Boolean.hashCode(this.f32693a) * 31);
    }

    @NotNull
    public final String toString() {
        return "StoreModeMaintenance(enabled=" + this.f32693a + ", message=" + this.f32694b + ")";
    }
}
