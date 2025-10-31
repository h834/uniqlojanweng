package sk;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class i0 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<h0> f30964a;

    public i0(@NotNull ArrayList items) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.f30964a = items;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof i0) && Intrinsics.a(this.f30964a, ((i0) obj).f30964a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f30964a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("LinkListDataList(items="), this.f30964a, ")");
    }
}
