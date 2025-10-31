package qs;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Random.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final a f28882a = new a(null);

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public static final c f28883b = gs.b.f14987a.b();

    /* compiled from: Random.kt */
    @Metadata
    /* loaded from: classes2.dex */
    public static final class a extends c implements Serializable {
        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }

        @Override // qs.c
        public final int a(int i10) {
            return c.f28883b.a(i10);
        }

        @Override // qs.c
        public final int b() {
            return c.f28883b.b();
        }

        @Override // qs.c
        public final int c(int i10, int i11) {
            return c.f28883b.c(i10, i11);
        }

        @Override // qs.c
        public final int d() {
            return c.f28883b.d();
        }
    }

    public abstract int a(int i10);

    public int b() {
        return a(32);
    }

    public int c(int i10, int i11) {
        boolean z10;
        int b9;
        int i12;
        int i13;
        int b10;
        boolean z11;
        if (i11 > i10) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            int i14 = i11 - i10;
            if (i14 > 0 || i14 == Integer.MIN_VALUE) {
                if (((-i14) & i14) == i14) {
                    i13 = a(31 - Integer.numberOfLeadingZeros(i14));
                    return i10 + i13;
                }
                do {
                    b9 = b() >>> 1;
                    i12 = b9 % i14;
                } while ((i14 - 1) + (b9 - i12) < 0);
                i13 = i12;
                return i10 + i13;
            }
            do {
                b10 = b();
                if (i10 <= b10 && b10 < i11) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            } while (!z11);
            return b10;
        }
        Integer from = Integer.valueOf(i10);
        Integer until = Integer.valueOf(i11);
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(until, "until");
        throw new IllegalArgumentException(("Random range is empty: [" + from + ", " + until + ").").toString());
    }

    public int d() {
        return c(0, 2147418112);
    }
}
