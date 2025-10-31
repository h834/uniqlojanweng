package mt;

import kotlin.jvm.internal.Intrinsics;
import mt.g;
import org.jetbrains.annotations.NotNull;

/* compiled from: Util.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final int f23723a;

    static {
        new g.a();
        f23723a = -1234567890;
    }

    public static final boolean a(@NotNull byte[] a10, int i10, @NotNull byte[] b9, int i11, int i12) {
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b9, "b");
        for (int i13 = 0; i13 < i12; i13++) {
            if (a10[i13 + i10] != b9[i13 + i11]) {
                return false;
            }
        }
        return true;
    }

    public static final void b(long j10, long j11, long j12) {
        if ((j11 | j12) >= 0 && j11 <= j10 && j10 - j11 >= j12) {
            return;
        }
        throw new ArrayIndexOutOfBoundsException("size=" + j10 + " offset=" + j11 + " byteCount=" + j12);
    }

    @NotNull
    public static final String c(byte b9) {
        char[] cArr = nt.b.f25521a;
        char[] cArr2 = {cArr[(b9 >> 4) & 15], cArr[b9 & 15]};
        Intrinsics.checkNotNullParameter(cArr2, "<this>");
        return new String(cArr2);
    }
}
