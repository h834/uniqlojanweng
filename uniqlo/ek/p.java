package ek;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERBusinessModel.kt */
/* loaded from: classes2.dex */
public final class p extends l {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<n> f13174a;

    public p(@NotNull List<n> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f13174a = items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof p) && Intrinsics.a(this.f13174a, ((p) obj).f13174a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13174a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("CmsERNavigationBusinessModel(items="), this.f13174a, ")");
    }
}
