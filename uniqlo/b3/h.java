package b3;

import b3.d0;

/* compiled from: ConstantBitrateSeekMap.java */
/* loaded from: classes.dex */
public class h implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f6486a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6487b;

    /* renamed from: c, reason: collision with root package name */
    public final int f6488c;

    /* renamed from: d, reason: collision with root package name */
    public final long f6489d;

    /* renamed from: e, reason: collision with root package name */
    public final int f6490e;

    /* renamed from: f, reason: collision with root package name */
    public final long f6491f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f6492g;

    public h(long j10, int i10, int i11, long j11, boolean z10) {
        this.f6486a = j10;
        this.f6487b = j11;
        this.f6488c = i11 == -1 ? 1 : i11;
        this.f6490e = i10;
        this.f6492g = z10;
        if (j10 == -1) {
            this.f6489d = -1L;
            this.f6491f = -9223372036854775807L;
        } else {
            long j12 = j10 - j11;
            this.f6489d = j12;
            this.f6491f = ((Math.max(0L, j12) * 8) * 1000000) / i10;
        }
    }

    @Override // b3.d0
    public final boolean e() {
        if (this.f6489d == -1 && !this.f6492g) {
            return false;
        }
        return true;
    }

    @Override // b3.d0
    public final d0.a i(long j10) {
        long j11 = this.f6489d;
        long j12 = this.f6487b;
        if (j11 == -1 && !this.f6492g) {
            e0 e0Var = new e0(0L, j12);
            return new d0.a(e0Var, e0Var);
        }
        int i10 = this.f6490e;
        long j13 = this.f6488c;
        long j14 = (((i10 * j10) / 8000000) / j13) * j13;
        if (j11 != -1) {
            j14 = Math.min(j14, j11 - j13);
        }
        long max = Math.max(j14, 0L) + j12;
        long max2 = ((Math.max(0L, max - j12) * 8) * 1000000) / i10;
        e0 e0Var2 = new e0(max2, max);
        if (j11 != -1 && max2 < j10) {
            long j15 = j13 + max;
            if (j15 < this.f6486a) {
                return new d0.a(e0Var2, new e0(((Math.max(0L, j15 - j12) * 8) * 1000000) / i10, j15));
            }
        }
        return new d0.a(e0Var2, e0Var2);
    }

    @Override // b3.d0
    public final long j() {
        return this.f6491f;
    }
}
