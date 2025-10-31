package jr;

import br.e;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: SpscArrayQueue.java */
/* loaded from: classes2.dex */
public final class b<E> extends AtomicReferenceArray<E> implements e<E> {

    /* renamed from: f, reason: collision with root package name */
    public static final Integer f20518f = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096);

    /* renamed from: a, reason: collision with root package name */
    public final int f20519a;

    /* renamed from: b, reason: collision with root package name */
    public final AtomicLong f20520b;

    /* renamed from: c, reason: collision with root package name */
    public long f20521c;

    /* renamed from: d, reason: collision with root package name */
    public final AtomicLong f20522d;

    /* renamed from: e, reason: collision with root package name */
    public final int f20523e;

    public b(int i10) {
        super(1 << (32 - Integer.numberOfLeadingZeros(i10 - 1)));
        this.f20519a = length() - 1;
        this.f20520b = new AtomicLong();
        this.f20522d = new AtomicLong();
        this.f20523e = Math.min(i10 / 4, f20518f.intValue());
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
        if (this.f20520b.get() == this.f20522d.get()) {
            return true;
        }
        return false;
    }

    @Override // br.f
    public final boolean offer(E e10) {
        if (e10 != null) {
            AtomicLong atomicLong = this.f20520b;
            long j10 = atomicLong.get();
            int i10 = this.f20519a;
            int i11 = ((int) j10) & i10;
            if (j10 >= this.f20521c) {
                long j11 = this.f20523e + j10;
                if (get(i10 & ((int) j11)) == null) {
                    this.f20521c = j11;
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

    @Override // br.e, br.f
    public final E poll() {
        AtomicLong atomicLong = this.f20522d;
        long j10 = atomicLong.get();
        int i10 = ((int) j10) & this.f20519a;
        E e10 = get(i10);
        if (e10 == null) {
            return null;
        }
        atomicLong.lazySet(j10 + 1);
        lazySet(i10, null);
        return e10;
    }
}
