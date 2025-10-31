package b3;

import b3.d0;
import b3.u;

/* compiled from: FlacSeekTableSeekMap.java */
/* loaded from: classes.dex */
public final class t implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final u f6526a;

    /* renamed from: b, reason: collision with root package name */
    public final long f6527b;

    public t(u uVar, long j10) {
        this.f6526a = uVar;
        this.f6527b = j10;
    }

    @Override // b3.d0
    public final boolean e() {
        return true;
    }

    @Override // b3.d0
    public final d0.a i(long j10) {
        long j11;
        u uVar = this.f6526a;
        ac.g.j(uVar.f6537k);
        u.a aVar = uVar.f6537k;
        long[] jArr = aVar.f6539a;
        int f10 = d2.y.f(jArr, d2.y.i((uVar.f6532e * j10) / 1000000, 0L, uVar.f6536j - 1), false);
        long j12 = 0;
        if (f10 == -1) {
            j11 = 0;
        } else {
            j11 = jArr[f10];
        }
        long[] jArr2 = aVar.f6540b;
        if (f10 != -1) {
            j12 = jArr2[f10];
        }
        int i10 = uVar.f6532e;
        long j13 = (j11 * 1000000) / i10;
        long j14 = this.f6527b;
        e0 e0Var = new e0(j13, j12 + j14);
        if (j13 != j10 && f10 != jArr.length - 1) {
            int i11 = f10 + 1;
            return new d0.a(e0Var, new e0((jArr[i11] * 1000000) / i10, j14 + jArr2[i11]));
        }
        return new d0.a(e0Var, e0Var);
    }

    @Override // b3.d0
    public final long j() {
        return this.f6526a.b();
    }
}
