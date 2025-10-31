package d3;

import b3.d0;
import b3.e0;
import b3.f0;
import d2.y;

/* compiled from: ChunkReader.java */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final f0 f11400a;

    /* renamed from: b, reason: collision with root package name */
    public final int f11401b;

    /* renamed from: c, reason: collision with root package name */
    public final int f11402c;

    /* renamed from: d, reason: collision with root package name */
    public final long f11403d;

    /* renamed from: e, reason: collision with root package name */
    public final int f11404e;

    /* renamed from: f, reason: collision with root package name */
    public int f11405f;

    /* renamed from: g, reason: collision with root package name */
    public int f11406g;
    public int h;

    /* renamed from: i, reason: collision with root package name */
    public int f11407i;

    /* renamed from: j, reason: collision with root package name */
    public int f11408j;

    /* renamed from: k, reason: collision with root package name */
    public long[] f11409k;

    /* renamed from: l, reason: collision with root package name */
    public int[] f11410l;

    public e(int i10, int i11, long j10, int i12, f0 f0Var) {
        int i13;
        int i14;
        boolean z10 = true;
        if (i11 != 1 && i11 != 2) {
            z10 = false;
        }
        ac.g.c(z10);
        this.f11403d = j10;
        this.f11404e = i12;
        this.f11400a = f0Var;
        if (i11 == 2) {
            i13 = 1667497984;
        } else {
            i13 = 1651965952;
        }
        int i15 = (((i10 % 10) + 48) << 8) | ((i10 / 10) + 48);
        this.f11401b = i13 | i15;
        if (i11 == 2) {
            i14 = i15 | 1650720768;
        } else {
            i14 = -1;
        }
        this.f11402c = i14;
        this.f11409k = new long[512];
        this.f11410l = new int[512];
    }

    public final e0 a(int i10) {
        return new e0(((this.f11403d * 1) / this.f11404e) * this.f11410l[i10], this.f11409k[i10]);
    }

    public final d0.a b(long j10) {
        int i10 = (int) (j10 / ((this.f11403d * 1) / this.f11404e));
        int e10 = y.e(this.f11410l, i10, true, true);
        if (this.f11410l[e10] == i10) {
            e0 a10 = a(e10);
            return new d0.a(a10, a10);
        }
        e0 a11 = a(e10);
        int i11 = e10 + 1;
        if (i11 < this.f11409k.length) {
            return new d0.a(a11, a(i11));
        }
        return new d0.a(a11, a11);
    }
}
