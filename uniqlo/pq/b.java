package pq;

import iq.i;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: SpscLinkedArrayQueue.java */
/* loaded from: classes2.dex */
public final class b<T> implements i<T> {

    /* renamed from: q, reason: collision with root package name */
    public static final int f27955q = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: r, reason: collision with root package name */
    public static final Object f27956r = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicLong f27957a;

    /* renamed from: b, reason: collision with root package name */
    public int f27958b;

    /* renamed from: c, reason: collision with root package name */
    public long f27959c;

    /* renamed from: d, reason: collision with root package name */
    public final int f27960d;

    /* renamed from: e, reason: collision with root package name */
    public AtomicReferenceArray<Object> f27961e;

    /* renamed from: f, reason: collision with root package name */
    public final int f27962f;

    /* renamed from: i, reason: collision with root package name */
    public AtomicReferenceArray<Object> f27963i;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicLong f27964p;

    public b(int i10) {
        AtomicLong atomicLong = new AtomicLong();
        this.f27957a = atomicLong;
        this.f27964p = new AtomicLong();
        int numberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i10) - 1));
        int i11 = numberOfLeadingZeros - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(numberOfLeadingZeros + 1);
        this.f27961e = atomicReferenceArray;
        this.f27960d = i11;
        this.f27958b = Math.min(numberOfLeadingZeros / 4, f27955q);
        this.f27963i = atomicReferenceArray;
        this.f27962f = i11;
        this.f27959c = i11 - 1;
        atomicLong.lazySet(0L);
    }

    @Override // iq.j
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // iq.j
    public final boolean isEmpty() {
        if (this.f27957a.get() == this.f27964p.get()) {
            return true;
        }
        return false;
    }

    @Override // iq.j
    public final boolean offer(T t7) {
        if (t7 != null) {
            AtomicReferenceArray<Object> atomicReferenceArray = this.f27961e;
            AtomicLong atomicLong = this.f27957a;
            long j10 = atomicLong.get();
            int i10 = this.f27960d;
            int i11 = ((int) j10) & i10;
            if (j10 < this.f27959c) {
                atomicReferenceArray.lazySet(i11, t7);
                atomicLong.lazySet(j10 + 1);
                return true;
            }
            long j11 = this.f27958b + j10;
            if (atomicReferenceArray.get(((int) j11) & i10) == null) {
                this.f27959c = j11 - 1;
                atomicReferenceArray.lazySet(i11, t7);
                atomicLong.lazySet(j10 + 1);
                return true;
            }
            long j12 = j10 + 1;
            if (atomicReferenceArray.get(((int) j12) & i10) == null) {
                atomicReferenceArray.lazySet(i11, t7);
                atomicLong.lazySet(j12);
                return true;
            }
            AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(atomicReferenceArray.length());
            this.f27961e = atomicReferenceArray2;
            this.f27959c = (i10 + j10) - 1;
            atomicReferenceArray2.lazySet(i11, t7);
            atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
            atomicReferenceArray.lazySet(i11, f27956r);
            atomicLong.lazySet(j12);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    @Override // iq.i, iq.j
    public final T poll() {
        boolean z10;
        AtomicReferenceArray<Object> atomicReferenceArray = this.f27963i;
        AtomicLong atomicLong = this.f27964p;
        long j10 = atomicLong.get();
        int i10 = this.f27962f;
        int i11 = ((int) j10) & i10;
        T t7 = (T) atomicReferenceArray.get(i11);
        if (t7 == f27956r) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (t7 != null && !z10) {
            atomicReferenceArray.lazySet(i11, null);
            atomicLong.lazySet(j10 + 1);
            return t7;
        }
        if (!z10) {
            return null;
        }
        int i12 = i10 + 1;
        AtomicReferenceArray<Object> atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i12);
        atomicReferenceArray.lazySet(i12, null);
        this.f27963i = atomicReferenceArray2;
        T t10 = (T) atomicReferenceArray2.get(i11);
        if (t10 != null) {
            atomicReferenceArray2.lazySet(i11, null);
            atomicLong.lazySet(j10 + 1);
        }
        return t10;
    }
}
