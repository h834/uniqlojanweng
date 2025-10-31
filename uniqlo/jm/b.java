package jm;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchRecommendedStoresBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<a> f20430a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final List<a> f20431b;

    public b(@NotNull ArrayList _stores) {
        Intrinsics.checkNotNullParameter(_stores, "_stores");
        this.f20430a = _stores;
        this.f20431b = _stores;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof b) && Intrinsics.a(this.f20430a, ((b) obj).f20430a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f20430a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("SearchRecommendedStoresBusinessModel(_stores="), this.f20430a, ")");
    }
}
