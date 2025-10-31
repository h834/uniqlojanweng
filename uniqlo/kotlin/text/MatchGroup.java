package kotlin.text;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;

/* compiled from: Regex.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MatchGroup {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f21821a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final IntRange f21822b;

    public MatchGroup(@NotNull String value, @NotNull IntRange range) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(range, "range");
        this.f21821a = value;
        this.f21822b = range;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MatchGroup)) {
            return false;
        }
        MatchGroup matchGroup = (MatchGroup) obj;
        if (Intrinsics.a(this.f21821a, matchGroup.f21821a) && Intrinsics.a(this.f21822b, matchGroup.f21822b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f21822b.hashCode() + (this.f21821a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "MatchGroup(value=" + this.f21821a + ", range=" + this.f21822b + ')';
    }
}
