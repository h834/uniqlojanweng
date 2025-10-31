package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PromotionResult.kt */
/* loaded from: classes.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("id")
    @NotNull
    private final String f20737a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("image")
    @NotNull
    private final x f20738b;

    @NotNull
    public final String a() {
        return this.f20737a;
    }

    @NotNull
    public final x b() {
        return this.f20738b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (Intrinsics.a(this.f20737a, yVar.f20737a) && Intrinsics.a(this.f20738b, yVar.f20738b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f20738b.hashCode() + (this.f20737a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "PromotionResult(id=" + this.f20737a + ", image=" + this.f20738b + ')';
    }
}
