package pq;

import iq.i;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: SpscArrayQueue.java */
/* loaded from: classes2.dex */
public final class a<E> extends AtomicReferenceArray<E> implements i<E> {

    /* renamed from: f, reason: collision with root package name */
    public static final Integer f27949f = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* renamed from: a, reason: collision with root package name */
    public final int f27950a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicLong f27951b;

    /* renamed from: c, reason: collision with root package name */
    public long f27952c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicLong f27953d;

    /* renamed from: e, reason: collision with root package name */
    public final int f27954e;

    public a(int i10) {
        super(1 << (32 - Integer.numberOfLeadingZeros(i10 - 1)));
        this.f27950a = length() - 1;
        this.f27951b = new AtomicLong();
        this.f27953d = new AtomicLong();
        this.f27954e = Math.min(i10 / 4, f27949f.intValue());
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
        if (this.f27951b.get() == this.f27953d.get()) {
            return true;
        }
        return false;
    }

    @Override // iq.j
    public final boolean offer(E e10) {
        if (e10 != null) {
            AtomicLong atomicLong = this.f27951b;
            long j10 = atomicLong.get();
            int i10 = this.f27950a;
            int i11 = ((int) j10) & i10;
            if (j10 >= this.f27952c) {
                long j11 = this.f27954e + j10;
                if (get(i10 & ((int) j11)) == null) {
                    this.f27952c = j11;
                } else if (get(i11) != null) {
                    return false;
                }
            }
            lazySet(i11, e10);
            atomicLong.lazySet(j10 + 1);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    @Override // iq.i, iq.j
    public final E poll() {
        AtomicLong atomicLong = this.f27953d;
        long j10 = atomicLong.get();
        int i10 = ((int) j10) & this.f27950a;
        E e10 = get(i10);
        if (e10 == null) {
            return null;
        }
        atomicLong.lazySet(j10 + 1);
        lazySet(i10, null);
        return e10;
    }
}
