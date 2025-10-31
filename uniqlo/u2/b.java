package u2;

import java.util.NoSuchElementException;

/* compiled from: BaseMediaChunkIterator.java */
/* loaded from: classes.dex */
public abstract class b implements n {

    /* renamed from: b, reason: collision with root package name */
    public final long f31970b;

    /* renamed from: c, reason: collision with root package name */
    public final long f31971c;

    /* renamed from: d, reason: collision with root package name */
    public long f31972d;

    public b(long j10, long j11) {
        this.f31970b = j10;
        this.f31971c = j11;
        this.f31972d = j10 - 1;
    }

    public final void c() {
        long j10 = this.f31972d;
        if (j10 >= this.f31970b && j10 <= this.f31971c) {
        } else {
            throw new NoSuchElementException();
        }
    }

    @Override // u2.n
    public final boolean next() {
        boolean z10;
        long j10 = this.f31972d + 1;
        this.f31972d = j10;
        if (j10 > this.f31971c) {
            z10 = true;
        } else {
            z10 = false;
        }
        return !z10;
    }
}
