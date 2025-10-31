package ss;

import java.util.NoSuchElementException;
import zr.h0;

/* compiled from: ProgressionIterators.kt */
/* loaded from: classes2.dex */
public final class c extends h0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f31351a;

    /* renamed from: b, reason: collision with root package name */
    public final long f31352b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f31353c;

    /* renamed from: d, reason: collision with root package name */
    public long f31354d;

    public c(long j10, long j11, long j12) {
        this.f31351a = j12;
        this.f31352b = j11;
        boolean z10 = true;
        if (j12 <= 0 ? j10 < j11 : j10 > j11) {
            z10 = false;
        }
        this.f31353c = z10;
        this.f31354d = z10 ? j10 : j11;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f31353c;
    }

    @Override // zr.h0
    public final long nextLong() {
        long j10 = this.f31354d;
        if (j10 == this.f31352b) {
            if (this.f31353c) {
                this.f31353c = false;
            } else {
                throw new NoSuchElementException();
            }
        } else {
            this.f31354d = this.f31351a + j10;
        }
        return j10;
    }
}
