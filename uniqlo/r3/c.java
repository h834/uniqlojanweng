package r3;

import android.util.Pair;
import b3.d0;
import b3.e0;
import d2.y;

/* compiled from: MlltSeeker.java */
/* loaded from: classes.dex */
public final class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f28972a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f28973b;

    /* renamed from: c, reason: collision with root package name */
    public final long f28974c;

    public c(long[] jArr, long[] jArr2, long j10) {
        this.f28972a = jArr;
        this.f28973b = jArr2;
        this.f28974c = j10 == -9223372036854775807L ? y.K(jArr2[jArr2.length - 1]) : j10;
    }

    public static Pair a(long[] jArr, long[] jArr2, long j10) {
        double d5;
        int f10 = y.f(jArr, j10, true);
        long j11 = jArr[f10];
        long j12 = jArr2[f10];
        int i10 = f10 + 1;
        if (i10 == jArr.length) {
            return Pair.create(Long.valueOf(j11), Long.valueOf(j12));
        }
        long j13 = jArr[i10];
        long j14 = jArr2[i10];
        if (j13 == j11) {
            d5 = 0.0d;
        } else {
            d5 = (j10 - j11) / (j13 - j11);
        }
        return Pair.create(Long.valueOf(j10), Long.valueOf(((long) (d5 * (j14 - j12))) + j12));
    }

    @Override // r3.e
    public final long b(long j10) {
        return y.K(((Long) a(this.f28972a, this.f28973b, j10).second).longValue());
    }

    @Override // r3.e
    public final long d() {
        return -1L;
    }

    @Override // b3.d0
    public final boolean e() {
        return true;
    }

    @Override // b3.d0
    public final d0.a i(long j10) {
        Pair a10 = a(this.f28973b, this.f28972a, y.U(y.i(j10, 0L, this.f28974c)));
        e0 e0Var = new e0(y.K(((Long) a10.first).longValue()), ((Long) a10.second).longValue());
        return new d0.a(e0Var, e0Var);
    }

    @Override // b3.d0
    public final long j() {
        return this.f28974c;
    }
}
