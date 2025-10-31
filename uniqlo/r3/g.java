package r3;

import b3.d0;
import b3.e0;
import d2.y;

/* compiled from: XingSeeker.java */
/* loaded from: classes.dex */
public final class g implements e {

    /* renamed from: a, reason: collision with root package name */
    public final long f28998a;

    /* renamed from: b, reason: collision with root package name */
    public final int f28999b;

    /* renamed from: c, reason: collision with root package name */
    public final long f29000c;

    /* renamed from: d, reason: collision with root package name */
    public final long f29001d;

    /* renamed from: e, reason: collision with root package name */
    public final long f29002e;

    /* renamed from: f, reason: collision with root package name */
    public final long[] f29003f;

    public g(long j10, int i10, long j11, long j12, long[] jArr) {
        this.f28998a = j10;
        this.f28999b = i10;
        this.f29000c = j11;
        this.f29003f = jArr;
        this.f29001d = j12;
        this.f29002e = j12 != -1 ? j10 + j12 : -1L;
    }

    @Override // r3.e
    public final long b(long j10) {
        long j11;
        double d5;
        long j12 = j10 - this.f28998a;
        if (e() && j12 > this.f28999b) {
            long[] jArr = this.f29003f;
            ac.g.j(jArr);
            double d10 = (j12 * 256.0d) / this.f29001d;
            int f10 = y.f(jArr, (long) d10, true);
            long j13 = this.f29000c;
            long j14 = (f10 * j13) / 100;
            long j15 = jArr[f10];
            int i10 = f10 + 1;
            long j16 = (j13 * i10) / 100;
            if (f10 == 99) {
                j11 = 256;
            } else {
                j11 = jArr[i10];
            }
            if (j15 == j11) {
                d5 = 0.0d;
            } else {
                d5 = (d10 - j15) / (j11 - j15);
            }
            return Math.round(d5 * (j16 - j14)) + j14;
        }
        return 0L;
    }

    @Override // r3.e
    public final long d() {
        return this.f29002e;
    }

    @Override // b3.d0
    public final boolean e() {
        if (this.f29003f != null) {
            return true;
        }
        return false;
    }

    @Override // b3.d0
    public final d0.a i(long j10) {
        double d5;
        double d10;
        boolean e10 = e();
        int i10 = this.f28999b;
        long j11 = this.f28998a;
        if (!e10) {
            e0 e0Var = new e0(0L, j11 + i10);
            return new d0.a(e0Var, e0Var);
        }
        long i11 = y.i(j10, 0L, this.f29000c);
        double d11 = (i11 * 100.0d) / this.f29000c;
        double d12 = 0.0d;
        if (d11 > 0.0d) {
            if (d11 >= 100.0d) {
                d5 = 256.0d;
                d12 = 256.0d;
                double d13 = d12 / d5;
                long j12 = this.f29001d;
                e0 e0Var2 = new e0(i11, j11 + y.i(Math.round(d13 * j12), i10, j12 - 1));
                return new d0.a(e0Var2, e0Var2);
            }
            int i12 = (int) d11;
            long[] jArr = this.f29003f;
            ac.g.j(jArr);
            double d14 = jArr[i12];
            if (i12 == 99) {
                d10 = 256.0d;
            } else {
                d10 = jArr[i12 + 1];
            }
            d12 = ((d10 - d14) * (d11 - i12)) + d14;
        }
        d5 = 256.0d;
        double d132 = d12 / d5;
        long j122 = this.f29001d;
        e0 e0Var22 = new e0(i11, j11 + y.i(Math.round(d132 * j122), i10, j122 - 1));
        return new d0.a(e0Var22, e0Var22);
    }

    @Override // b3.d0
    public final long j() {
        return this.f29000c;
    }
}
