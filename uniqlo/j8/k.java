package j8;

import ag.x;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MappingResult.kt */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("sections")
    @NotNull
    private final List<l> f17860a;

    public k(@NotNull List<l> sections) {
        Intrinsics.checkNotNullParameter(sections, "sections");
        this.f17860a = sections;
    }

    @NotNull
    public final List<l> a() {
        return this.f17860a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof k) && Intrinsics.a(this.f17860a, ((k) obj).f17860a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f17860a.hashCode();
    }

    @NotNull
    public final String toString() {
        return x.j(new StringBuilder("MappingResult(sections="), this.f17860a, ')');
    }
}
