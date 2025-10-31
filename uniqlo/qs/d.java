package qs;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import qs.c;

/* compiled from: Random.kt */
/* loaded from: classes2.dex */
public final class d {
    public static final int a(@NotNull c.a aVar, @NotNull IntRange range) {
        Intrinsics.checkNotNullParameter(aVar, "<this>");
        Intrinsics.checkNotNullParameter(range, "range");
        if (!range.isEmpty()) {
            int i10 = range.f21807a;
            int i11 = range.f21808b;
            if (i11 < Integer.MAX_VALUE) {
                return aVar.c(i10, i11 + 1);
            }
            if (i10 > Integer.MIN_VALUE) {
                return aVar.c(i10 - 1, i11) + 1;
            }
            return aVar.b();
        }
        throw new IllegalArgumentException("Cannot get random in empty range: " + range);
    }
}
