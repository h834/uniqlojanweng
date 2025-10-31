package em;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchHistoryBusinessModel.kt */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<g> f13336a;

    public h(@NotNull ArrayList searchHistories) {
        Intrinsics.checkNotNullParameter(searchHistories, "searchHistories");
        this.f13336a = searchHistories;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof h) && Intrinsics.a(this.f13336a, ((h) obj).f13336a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f13336a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("SearchHistoryBusinessModel(searchHistories="), this.f13336a, ")");
    }
}
