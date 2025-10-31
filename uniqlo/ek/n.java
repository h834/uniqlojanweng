package ek;

import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class n implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final o f13133a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<? extends t> f13134b;

    public n(@NotNull o layoutData, @NotNull List<? extends t> destinations) {
        Intrinsics.checkNotNullParameter(layoutData, "layoutData");
        Intrinsics.checkNotNullParameter(destinations, "destinations");
        this.f13133a = layoutData;
        this.f13134b = destinations;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (Intrinsics.a(this.f13133a, nVar.f13133a) && Intrinsics.a(this.f13134b, nVar.f13134b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13134b.hashCode() + (this.f13133a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "CmsERItem(layoutData=" + this.f13133a + ", destinations=" + this.f13134b + ")";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public n(@NotNull o layoutData, @NotNull t destination) {
        this(layoutData, (List<? extends t>) zr.o.b(destination));
        Intrinsics.checkNotNullParameter(layoutData, "layoutData");
        Intrinsics.checkNotNullParameter(destination, "destination");
    }

    public n(o oVar) {
        this(oVar, zr.b0.f39229a);
    }
}
