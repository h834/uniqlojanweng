package w2;

import android.os.SystemClock;
import androidx.media3.common.u;
import d2.y;
import java.util.Arrays;
import java.util.List;

/* compiled from: BaseTrackSelection.java */
/* loaded from: classes.dex */
public abstract class c implements i {

    /* renamed from: a, reason: collision with root package name */
    public final u f33745a;

    /* renamed from: b, reason: collision with root package name */
    public final int f33746b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f33747c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.media3.common.i[] f33748d;

    /* renamed from: e, reason: collision with root package name */
    public final long[] f33749e;

    /* renamed from: f, reason: collision with root package name */
    public int f33750f;

    public c(u uVar, int[] iArr) {
        boolean z10;
        int i10 = 0;
        if (iArr.length > 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        uVar.getClass();
        this.f33745a = uVar;
        int length = iArr.length;
        this.f33746b = length;
        this.f33748d = new androidx.media3.common.i[length];
        for (int i11 = 0; i11 < iArr.length; i11++) {
            this.f33748d[i11] = uVar.f4243d[iArr[i11]];
        }
        Arrays.sort(this.f33748d, new b(0));
        this.f33747c = new int[this.f33746b];
        while (true) {
            int i12 = this.f33746b;
            if (i10 < i12) {
                this.f33747c[i10] = uVar.a(this.f33748d[i10]);
                i10++;
            } else {
                this.f33749e = new long[i12];
                return;
            }
        }
    }

    @Override // w2.l
    public final int a(androidx.media3.common.i iVar) {
        for (int i10 = 0; i10 < this.f33746b; i10++) {
            if (this.f33748d[i10] == iVar) {
                return i10;
            }
        }
        return -1;
    }

    @Override // w2.l
    public final u c() {
        return this.f33745a;
    }

    @Override // w2.i
    public final boolean e(int i10, long j10) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        boolean g4 = g(i10, elapsedRealtime);
        for (int i11 = 0; i11 < this.f33746b && !g4; i11++) {
            if (i11 != i10 && !g(i11, elapsedRealtime)) {
                g4 = true;
            } else {
                g4 = false;
            }
        }
        if (!g4) {
            return false;
        }
        long[] jArr = this.f33749e;
        long j11 = jArr[i10];
        int i12 = y.f11361a;
        long j12 = elapsedRealtime + j10;
        if (((j10 ^ j12) & (elapsedRealtime ^ j12)) < 0) {
            j12 = Long.MAX_VALUE;
        }
        jArr[i10] = Math.max(j11, j12);
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f33745a == cVar.f33745a && Arrays.equals(this.f33747c, cVar.f33747c)) {
            return true;
        }
        return false;
    }

    @Override // w2.i
    public final boolean g(int i10, long j10) {
        if (this.f33749e[i10] > j10) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        if (this.f33750f == 0) {
            this.f33750f = Arrays.hashCode(this.f33747c) + (System.identityHashCode(this.f33745a) * 31);
        }
        return this.f33750f;
    }

    @Override // w2.l
    public final androidx.media3.common.i i(int i10) {
        return this.f33748d[i10];
    }

    @Override // w2.l
    public final int k(int i10) {
        return this.f33747c[i10];
    }

    @Override // w2.i
    public int l(long j10, List<? extends u2.m> list) {
        return list.size();
    }

    @Override // w2.l
    public final int length() {
        return this.f33747c.length;
    }

    @Override // w2.i
    public final int n() {
        return this.f33747c[d()];
    }

    @Override // w2.i
    public final androidx.media3.common.i o() {
        return this.f33748d[d()];
    }

    @Override // w2.l
    public final int u(int i10) {
        for (int i11 = 0; i11 < this.f33746b; i11++) {
            if (this.f33747c[i11] == i10) {
                return i11;
            }
        }
        return -1;
    }

    @Override // w2.i
    public void f() {
    }

    @Override // w2.i
    public void j() {
    }

    @Override // w2.i
    public void q(float f10) {
    }
}
