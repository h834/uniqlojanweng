package k2;

import b3.g;
import d2.y;
import l2.i;

/* compiled from: DashWrappingSegmentIndex.java */
/* loaded from: classes.dex */
public final class e implements c {

    /* renamed from: a, reason: collision with root package name */
    public final g f20567a;

    /* renamed from: b, reason: collision with root package name */
    public final long f20568b;

    public e(g gVar, long j10) {
        this.f20567a = gVar;
        this.f20568b = j10;
    }

    @Override // k2.c
    public final long b(long j10) {
        return this.f20567a.f6477e[(int) j10] - this.f20568b;
    }

    @Override // k2.c
    public final long c(long j10, long j11) {
        return this.f20567a.f6476d[(int) j10];
    }

    @Override // k2.c
    public final long e(long j10, long j11) {
        return 0L;
    }

    @Override // k2.c
    public final long f(long j10, long j11) {
        return -9223372036854775807L;
    }

    @Override // k2.c
    public final i g(long j10) {
        return new i(this.f20567a.f6475c[(int) j10], r0.f6474b[r8], null);
    }

    @Override // k2.c
    public final long h(long j10, long j11) {
        return y.f(this.f20567a.f6477e, j10 + this.f20568b, true);
    }

    @Override // k2.c
    public final boolean i() {
        return true;
    }

    @Override // k2.c
    public final long j() {
        return 0L;
    }

    @Override // k2.c
    public final long k(long j10) {
        return this.f20567a.f6473a;
    }

    @Override // k2.c
    public final long l(long j10, long j11) {
        return this.f20567a.f6473a;
    }
}
