package b3;

import b3.d0;

/* compiled from: IndexSeekMap.java */
/* loaded from: classes.dex */
public final class y implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f6552a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f6553b;

    /* renamed from: c, reason: collision with root package name */
    public final long f6554c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f6555d;

    public y(long[] jArr, long[] jArr2, long j10) {
        boolean z10;
        boolean z11;
        if (jArr.length == jArr2.length) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.c(z10);
        int length = jArr2.length;
        if (length > 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        this.f6555d = z11;
        if (z11 && jArr2[0] > 0) {
            int i10 = length + 1;
            long[] jArr3 = new long[i10];
            this.f6552a = jArr3;
            long[] jArr4 = new long[i10];
            this.f6553b = jArr4;
            System.arraycopy(jArr, 0, jArr3, 1, length);
            System.arraycopy(jArr2, 0, jArr4, 1, length);
        } else {
            this.f6552a = jArr;
            this.f6553b = jArr2;
        }
        this.f6554c = j10;
    }

    @Override // b3.d0
    public final boolean e() {
        return this.f6555d;
    }

    @Override // b3.d0
    public final d0.a i(long j10) {
        if (!this.f6555d) {
            e0 e0Var = e0.f6466c;
            return new d0.a(e0Var, e0Var);
        }
        long[] jArr = this.f6553b;
        int f10 = d2.y.f(jArr, j10, true);
        long j11 = jArr[f10];
        long[] jArr2 = this.f6552a;
        e0 e0Var2 = new e0(j11, jArr2[f10]);
        if (j11 != j10 && f10 != jArr.length - 1) {
            int i10 = f10 + 1;
            return new d0.a(e0Var2, new e0(jArr[i10], jArr2[i10]));
        }
        return new d0.a(e0Var2, e0Var2);
    }

    @Override // b3.d0
    public final long j() {
        return this.f6554c;
    }
}
