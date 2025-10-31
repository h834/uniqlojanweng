package nt;

import kotlin.jvm.internal.Intrinsics;
import mt.a0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SegmentedByteString.kt */
/* loaded from: classes2.dex */
public final class c {
    public static final int a(@NotNull a0 a0Var, int i10) {
        int i11;
        Intrinsics.checkNotNullParameter(a0Var, "<this>");
        int[] iArr = a0Var.f23722f;
        int i12 = i10 + 1;
        int length = a0Var.f23721e.length;
        Intrinsics.checkNotNullParameter(iArr, "<this>");
        int i13 = length - 1;
        int i14 = 0;
        while (true) {
            if (i14 <= i13) {
                i11 = (i14 + i13) >>> 1;
                int i15 = iArr[i11];
                if (i15 < i12) {
                    i14 = i11 + 1;
                } else {
                    if (i15 <= i12) {
                        break;
                    }
                    i13 = i11 - 1;
                }
            } else {
                i11 = (-i14) - 1;
                break;
            }
        }
        if (i11 < 0) {
            return ~i11;
        }
        return i11;
    }
}
