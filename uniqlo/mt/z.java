package mt;

import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SegmentPool.kt */
/* loaded from: classes2.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public static final y f23783a = new y(new byte[0], 0, 0, false, false);

    /* renamed from: b, reason: collision with root package name */
    public static final int f23784b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public static final AtomicReference<y>[] f23785c;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        f23784b = highestOneBit;
        AtomicReference<y>[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i10 = 0; i10 < highestOneBit; i10++) {
            atomicReferenceArr[i10] = new AtomicReference<>();
        }
        f23785c = atomicReferenceArr;
    }

    public static final void a(@NotNull y segment) {
        boolean z10;
        int i10;
        Intrinsics.checkNotNullParameter(segment, "segment");
        if (segment.f23781f == null && segment.f23782g == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (segment.f23779d) {
                return;
            }
            AtomicReference<y> atomicReference = f23785c[(int) (Thread.currentThread().getId() & (f23784b - 1))];
            y yVar = f23783a;
            y andSet = atomicReference.getAndSet(yVar);
            if (andSet == yVar) {
                return;
            }
            if (andSet != null) {
                i10 = andSet.f23778c;
            } else {
                i10 = 0;
            }
            if (i10 >= 65536) {
                atomicReference.set(andSet);
                return;
            }
            segment.f23781f = andSet;
            segment.f23777b = 0;
            segment.f23778c = i10 + 8192;
            atomicReference.set(segment);
            return;
        }
        throw new IllegalArgumentException("Failed requirement.".toString());
    }

    @NotNull
    public static final y b() {
        AtomicReference<y> atomicReference = f23785c[(int) (Thread.currentThread().getId() & (f23784b - 1))];
        y yVar = f23783a;
        y andSet = atomicReference.getAndSet(yVar);
        if (andSet == yVar) {
            return new y();
        }
        if (andSet == null) {
            atomicReference.set(null);
            return new y();
        }
        atomicReference.set(andSet.f23781f);
        andSet.f23781f = null;
        andSet.f23778c = 0;
        return andSet;
    }
}
