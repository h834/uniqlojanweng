package ko;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RankingListPagingItemFactory.kt */
/* loaded from: classes2.dex */
public final class c0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f21510a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final zl.g0 f21511b;

    public c0(int i10, @NotNull zl.g0 item) {
        Intrinsics.checkNotNullParameter(item, "item");
        this.f21510a = i10;
        this.f21511b = item;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        if (this.f21510a == c0Var.f21510a && Intrinsics.a(this.f21511b, c0Var.f21511b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f21511b.hashCode() + (Integer.hashCode(this.f21510a) * 31);
    }

    @NotNull
    public final String toString() {
        return "RankingContentsItem(rank=" + this.f21510a + ", item=" + this.f21511b + ")";
    }
}
