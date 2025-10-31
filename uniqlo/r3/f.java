package r3;

import b3.d0;
import b3.e0;
import d2.y;

/* compiled from: VbriSeeker.java */
/* loaded from: classes.dex */
public final class f implements e {

    /* renamed from: a, reason: collision with root package name */
    public final long[] f28994a;

    /* renamed from: b, reason: collision with root package name */
    public final long[] f28995b;

    /* renamed from: c, reason: collision with root package name */
    public final long f28996c;

    /* renamed from: d, reason: collision with root package name */
    public final long f28997d;

    public f(long[] jArr, long[] jArr2, long j10, long j11) {
        this.f28994a = jArr;
        this.f28995b = jArr2;
        this.f28996c = j10;
        this.f28997d = j11;
    }

    @Override // r3.e
    public final long b(long j10) {
        return this.f28994a[y.f(this.f28995b, j10, true)];
    }

    @Override // r3.e
    public final long d() {
        return this.f28997d;
    }

    @Override // b3.d0
    public final boolean e() {
        return true;
    }

    @Override // b3.d0
    public final d0.a i(long j10) {
        long[] jArr = this.f28994a;
        int f10 = y.f(jArr, j10, true);
        long j11 = jArr[f10];
        long[] jArr2 = this.f28995b;
        e0 e0Var = new e0(j11, jArr2[f10]);
        if (j11 < j10 && f10 != jArr.length - 1) {
            int i10 = f10 + 1;
            return new d0.a(e0Var, new e0(jArr[i10], jArr2[i10]));
        }
        return new d0.a(e0Var, e0Var);
    }

    @Override // b3.d0
    public final long j() {
        return this.f28996c;
    }
}
