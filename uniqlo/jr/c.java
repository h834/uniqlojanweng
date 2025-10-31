package jr;

import br.e;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: SpscLinkedArrayQueue.java */
/* loaded from: classes2.dex */
public final class c<T> implements e<T> {

    /* renamed from: q, reason: collision with root package name */
    public static final int f20524q = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();

    /* renamed from: r, reason: collision with root package name */
    public static final Object f20525r = new Object();

    /* renamed from: a, reason: collision with root package name */
    public final AtomicLong f20526a;

    /* renamed from: b, reason: collision with root package name */
    public int f20527b;

    /* renamed from: c, reason: collision with root package name */
    public long f20528c;

    /* renamed from: d, reason: collision with root package name */
    public final int f20529d;

    /* renamed from: e, reason: collision with root package name */
    public AtomicReferenceArray<Object> f20530e;

    /* renamed from: f, reason: collision with root package name */
    public final int f20531f;

    /* renamed from: i, reason: collision with root package name */
    public AtomicReferenceArray<Object> f20532i;

    /* renamed from: p, reason: collision with root package name */
    public final AtomicLong f20533p;

    public c(int i10) {
        AtomicLong atomicLong = new AtomicLong();
        this.f20526a = atomicLong;
        this.f20533p = new AtomicLong();
        int numberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i10) - 1));
        int i11 = numberOfLeadingZeros - 1;
        AtomicReferenceArray<Object> atomicReferenceArray = new AtomicReferenceArray<>(numberOfLeadingZeros + 1);
        this.f20530e = atomicReferenceArray;
        this.f20529d = i11;
        this.f20527b = Math.min(numberOfLeadingZeros / 4, f20524q);
        this.f20532i = atomicReferenceArray;
        this.f20531f = i11;
        this.f20528c = i11 - 1;
        atomicLong.lazySet(0L);
    }

    @Override // br.f
    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    @Override // br.f
    public final boolean isEmpty() {
        if (this.f20526a.get() == this.f20533p.get()) {
            return true;
        }
        return false;
    }

    @Override // br.f
    public final boolean offer(T t7) {
        if (t7 != null) {
            AtomicReferenceArray<Object> atomicReferenceArray = this.f20530e;
            AtomicLong atomicLong = this.f20526a;
            long j10 = atomicLong.get();
            int i10 = this.f20529d;
            int i11 = ((int) j10) & i10;
            if (j10 < this.f20528c) {
                atomicReferenceArray.lazySet(i11, t7);
                atomicLong.lazySet(j10 + 1);
                return true;
            }
            long j11 = this.f20527b + j10;
            if (atomicReferenceArray.get(((int) j11) & i10) == null) {
                this.f20528c = j11 - 1;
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
            this.f20530e = atomicReferenceArray2;
            this.f20528c = (i10 + j10) - 1;
            atomicReferenceArray2.lazySet(i11, t7);
            atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
            atomicReferenceArray.lazySet(i11, f20525r);
            atomicLong.lazySet(j12);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    @Override // br.e, br.f
    public final T poll() {
        boolean z10;
        AtomicReferenceArray<Object> atomicReferenceArray = this.f20532i;
        AtomicLong atomicLong = this.f20533p;
        long j10 = atomicLong.get();
        int i10 = this.f20531f;
        int i11 = ((int) j10) & i10;
        T t7 = (T) atomicReferenceArray.get(i11);
        if (t7 == f20525r) {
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
        this.f20532i = atomicReferenceArray2;
        T t10 = (T) atomicReferenceArray2.get(i11);
        if (t10 != null) {
            atomicReferenceArray2.lazySet(i11, null);
            atomicLong.lazySet(j10 + 1);
        }
        return t10;
    }
}
