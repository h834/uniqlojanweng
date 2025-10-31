package j8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Mapping.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("status")
    @NotNull
    private final String f17844a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("result")
    @NotNull
    private final k f17845b;

    public a(@NotNull k result) {
        Intrinsics.checkNotNullParameter("ok", "status");
        Intrinsics.checkNotNullParameter(result, "result");
        this.f17844a = "ok";
        this.f17845b = result;
    }

    @NotNull
    public final k a() {
        return this.f17845b;
    }

    @NotNull
    public final String b() {
        return this.f17844a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f17844a, aVar.f17844a) && Intrinsics.a(this.f17845b, aVar.f17845b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f17845b.hashCode() + (this.f17844a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "Mapping(status=" + this.f17844a + ", result=" + this.f17845b + ')';
    }
}
