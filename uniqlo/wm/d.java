package wm;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilterState.kt */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f34810a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final c f34811b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<String> f34812c;

    public d(@NotNull String name, @NotNull c filterCode, @NotNull List<String> codes) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(filterCode, "filterCode");
        Intrinsics.checkNotNullParameter(codes, "codes");
        this.f34810a = name;
        this.f34811b = filterCode;
        this.f34812c = codes;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (Intrinsics.a(this.f34810a, dVar.f34810a) && this.f34811b == dVar.f34811b && Intrinsics.a(this.f34812c, dVar.f34812c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f34812c.hashCode() + ((this.f34811b.hashCode() + (this.f34810a.hashCode() * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ColorFilterOption(name=");
        sb2.append(this.f34810a);
        sb2.append(", filterCode=");
        sb2.append(this.f34811b);
        sb2.append(", codes=");
        return androidx.activity.b.i(sb2, this.f34812c, ")");
    }
}
