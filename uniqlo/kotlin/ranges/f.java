package kotlin.ranges;

import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.c;
import org.jetbrains.annotations.NotNull;

/* compiled from: _Ranges.kt */
/* loaded from: classes2.dex */
public class f extends ss.d {
    public static final int a(int i10, int i11, int i12) {
        if (i11 <= i12) {
            if (i10 < i11) {
                return i11;
            }
            if (i10 > i12) {
                return i12;
            }
            return i10;
        }
        throw new IllegalArgumentException("Cannot coerce value to an empty range: maximum " + i12 + " is less than minimum " + i11 + '.');
    }

    @NotNull
    public static final c b(@NotNull IntRange intRange, int i10) {
        boolean z10;
        Intrinsics.checkNotNullParameter(intRange, "<this>");
        if (i10 > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Integer step = Integer.valueOf(i10);
        Intrinsics.checkNotNullParameter(step, "step");
        if (z10) {
            c.a aVar = c.f21806d;
            int i11 = intRange.f21807a;
            if (intRange.f21809c <= 0) {
                i10 = -i10;
            }
            aVar.getClass();
            return new c(i11, intRange.f21808b, i10);
        }
        throw new IllegalArgumentException("Step must be positive, was: " + step + '.');
    }

    @NotNull
    public static final IntRange c(int i10, int i11) {
        if (i11 <= Integer.MIN_VALUE) {
            IntRange.f21799e.getClass();
            return IntRange.f21800f;
        }
        return new IntRange(i10, i11 - 1);
    }
}
