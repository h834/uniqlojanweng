package sk;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<x> f31102a;

    public v(@NotNull List<x> items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f31102a = items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof v) && Intrinsics.a(this.f31102a, ((v) obj).f31102a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f31102a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("HomeBusinessModel(items="), this.f31102a, ")");
    }
}
