package hl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PdpCmsBusinessModel.kt */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<e> f15969a;

    public d(@NotNull ArrayList items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f15969a = items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof d) && Intrinsics.a(this.f15969a, ((d) obj).f15969a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f15969a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("PdpCmsBusinessModel(items="), this.f15969a, ")");
    }
}
