package b3;

import b3.d0;
import java.util.Arrays;

/* compiled from: ChunkIndex.java */
/* loaded from: classes.dex */
public final class g implements d0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f6473a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f6474b;

    /* renamed from: c, reason: collision with root package name */
    public final long[] f6475c;

    /* renamed from: d, reason: collision with root package name */
    public final long[] f6476d;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f6477e;

    /* renamed from: f, reason: collision with root package name */
    public final long f6478f;

    public g(int[] iArr, long[] jArr, long[] jArr2, long[] jArr3) {
        this.f6474b = iArr;
        this.f6475c = jArr;
        this.f6476d = jArr2;
        this.f6477e = jArr3;
        int length = iArr.length;
        this.f6473a = length;
        if (length > 0) {
            this.f6478f = jArr2[length - 1] + jArr3[length - 1];
        } else {
            this.f6478f = 0L;
        }
    }

    @Override // b3.d0
    public final boolean e() {
        return true;
    }

    @Override // b3.d0
    public final d0.a i(long j10) {
        long[] jArr = this.f6477e;
        int f10 = d2.y.f(jArr, j10, true);
        long j11 = jArr[f10];
        long[] jArr2 = this.f6475c;
        e0 e0Var = new e0(j11, jArr2[f10]);
        if (j11 < j10 && f10 != this.f6473a - 1) {
            int i10 = f10 + 1;
            return new d0.a(e0Var, new e0(jArr[i10], jArr2[i10]));
        }
        return new d0.a(e0Var, e0Var);
    }

    @Override // b3.d0
    public final long j() {
        return this.f6478f;
    }

    public final String toString() {
        return "ChunkIndex(length=" + this.f6473a + ", sizes=" + Arrays.toString(this.f6474b) + ", offsets=" + Arrays.toString(this.f6475c) + ", timeUs=" + Arrays.toString(this.f6477e) + ", durationsUs=" + Arrays.toString(this.f6476d) + ")";
    }
}
