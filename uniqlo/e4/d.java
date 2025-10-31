package e4;

import b3.d0;
import b3.e0;
import d2.y;

/* compiled from: WavSeekMap.java */
/* loaded from: classes.dex */
public final class d implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final b f12477a;

    /* renamed from: b, reason: collision with root package name */
    public final int f12478b;

    /* renamed from: c, reason: collision with root package name */
    public final long f12479c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12480d;

    /* renamed from: e, reason: collision with root package name */
    public final long f12481e;

    public d(b bVar, int i10, long j10, long j11) {
        this.f12477a = bVar;
        this.f12478b = i10;
        this.f12479c = j10;
        long j12 = (j11 - j10) / bVar.f12472c;
        this.f12480d = j12;
        this.f12481e = a(j12);
    }

    public final long a(long j10) {
        return y.Q(j10 * this.f12478b, 1000000L, this.f12477a.f12471b);
    }

    @Override // b3.d0
    public final boolean e() {
        return true;
    }

    @Override // b3.d0
    public final d0.a i(long j10) {
        b bVar = this.f12477a;
        long j11 = this.f12480d;
        long i10 = y.i((bVar.f12471b * j10) / (this.f12478b * 1000000), 0L, j11 - 1);
        long j12 = this.f12479c;
        long a10 = a(i10);
        e0 e0Var = new e0(a10, (bVar.f12472c * i10) + j12);
        if (a10 < j10 && i10 != j11 - 1) {
            long j13 = i10 + 1;
            return new d0.a(e0Var, new e0(a(j13), (bVar.f12472c * j13) + j12));
        }
        return new d0.a(e0Var, e0Var);
    }

    @Override // b3.d0
    public final long j() {
        return this.f12481e;
    }
}
