package o8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusCache.kt */
/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f25638a;

    public b(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.f25638a = name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof b) && Intrinsics.a(this.f25638a, ((b) obj).f25638a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f25638a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.h(new StringBuilder("OrderStatusCategoryLabelCache(name="), this.f25638a, ')');
    }
}
