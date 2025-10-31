package w2;

import androidx.media3.common.u;
import d2.s;
import d2.y;
import java.util.ArrayList;
import java.util.List;
import w2.i;
import xd.t;

/* compiled from: AdaptiveTrackSelection.java */
/* loaded from: classes.dex */
public final class a extends c {

    /* renamed from: g, reason: collision with root package name */
    public final x2.d f33729g;
    public final long h;

    /* renamed from: i, reason: collision with root package name */
    public final long f33730i;

    /* renamed from: j, reason: collision with root package name */
    public final long f33731j;

    /* renamed from: k, reason: collision with root package name */
    public final int f33732k;

    /* renamed from: l, reason: collision with root package name */
    public final int f33733l;

    /* renamed from: m, reason: collision with root package name */
    public final float f33734m;

    /* renamed from: n, reason: collision with root package name */
    public final float f33735n;

    /* renamed from: o, reason: collision with root package name */
    public final t<C0490a> f33736o;

    /* renamed from: p, reason: collision with root package name */
    public final d2.b f33737p;

    /* renamed from: q, reason: collision with root package name */
    public float f33738q;

    /* renamed from: r, reason: collision with root package name */
    public int f33739r;

    /* renamed from: s, reason: collision with root package name */
    public int f33740s;

    /* renamed from: t, reason: collision with root package name */
    public long f33741t;
    public u2.m u;

    /* compiled from: AdaptiveTrackSelection.java */
    /* renamed from: w2.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0490a {

        /* renamed from: a, reason: collision with root package name */
        public final long f33742a;

        /* renamed from: b, reason: collision with root package name */
        public final long f33743b;

        public C0490a(long j10, long j11) {
            this.f33742a = j10;
            this.f33743b = j11;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0490a)) {
                return false;
            }
            C0490a c0490a = (C0490a) obj;
            if (this.f33742a == c0490a.f33742a && this.f33743b == c0490a.f33743b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return (((int) this.f33742a) * 31) + ((int) this.f33743b);
        }
    }

    /* compiled from: AdaptiveTrackSelection.java */
    /* loaded from: classes.dex */
    public static class b implements i.b {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(u uVar, int[] iArr, int i10, x2.d dVar, long j10, long j11, long j12, t tVar) {
        super(uVar, iArr);
        s sVar = d2.b.f11299a;
        if (j12 < j10) {
            d2.k.f("AdaptiveTrackSelection", "Adjusting minDurationToRetainAfterDiscardMs to be at least minDurationForQualityIncreaseMs");
            j12 = j10;
        }
        this.f33729g = dVar;
        this.h = j10 * 1000;
        this.f33730i = j11 * 1000;
        this.f33731j = j12 * 1000;
        this.f33732k = 1279;
        this.f33733l = 719;
        this.f33734m = 0.7f;
        this.f33735n = 0.75f;
        this.f33736o = t.q(tVar);
        this.f33737p = sVar;
        this.f33738q = 1.0f;
        this.f33740s = 0;
        this.f33741t = -9223372036854775807L;
    }

    public static void v(ArrayList arrayList, long[] jArr) {
        long j10 = 0;
        for (long j11 : jArr) {
            j10 += j11;
        }
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            t.a aVar = (t.a) arrayList.get(i10);
            if (aVar != null) {
                aVar.b(new C0490a(j10, jArr[i10]));
            }
        }
    }

    public static long x(List list) {
        if (list.isEmpty()) {
            return -9223372036854775807L;
        }
        u2.m mVar = (u2.m) aj.t.N(list);
        long j10 = mVar.f31997g;
        if (j10 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        long j11 = mVar.h;
        if (j11 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j11 - j10;
    }

    @Override // w2.i
    public final int d() {
        return this.f33739r;
    }

    @Override // w2.c, w2.i
    public final void f() {
        this.u = null;
    }

    @Override // w2.c, w2.i
    public final void j() {
        this.f33741t = -9223372036854775807L;
        this.u = null;
    }

    @Override // w2.c, w2.i
    public final int l(long j10, List<? extends u2.m> list) {
        boolean z10;
        u2.m mVar;
        int i10;
        int i11;
        long d5 = this.f33737p.d();
        long j11 = this.f33741t;
        if (j11 != -9223372036854775807L && d5 - j11 < 1000 && (list.isEmpty() || ((u2.m) aj.t.N(list)).equals(this.u))) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (!z10) {
            return list.size();
        }
        this.f33741t = d5;
        if (list.isEmpty()) {
            mVar = null;
        } else {
            mVar = (u2.m) aj.t.N(list);
        }
        this.u = mVar;
        if (list.isEmpty()) {
            return 0;
        }
        int size = list.size();
        long x10 = y.x(list.get(size - 1).f31997g - j10, this.f33738q);
        long j12 = this.f33731j;
        if (x10 < j12) {
            return size;
        }
        androidx.media3.common.i iVar = this.f33748d[w(d5, x(list))];
        for (int i12 = 0; i12 < size; i12++) {
            u2.m mVar2 = list.get(i12);
            androidx.media3.common.i iVar2 = mVar2.f31994d;
            if (y.x(mVar2.f31997g - j10, this.f33738q) >= j12 && iVar2.f3969p < iVar.f3969p && (i10 = iVar2.f3978z) != -1 && i10 <= this.f33733l && (i11 = iVar2.f3977y) != -1 && i11 <= this.f33732k && i10 < iVar.f3978z) {
                return i12;
            }
        }
        return size;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0044  */
    @Override // w2.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void m(long j10, long j11, long j12, List<? extends u2.m> list, u2.n[] nVarArr) {
        long x10;
        long b9;
        long a10;
        int i10;
        int a11;
        long j13;
        long d5 = this.f33737p.d();
        int i11 = this.f33739r;
        if (i11 < nVarArr.length && nVarArr[i11].next()) {
            u2.n nVar = nVarArr[this.f33739r];
            b9 = nVar.b();
            a10 = nVar.a();
        } else {
            for (u2.n nVar2 : nVarArr) {
                if (nVar2.next()) {
                    b9 = nVar2.b();
                    a10 = nVar2.a();
                }
            }
            x10 = x(list);
            i10 = this.f33740s;
            if (i10 != 0) {
                this.f33740s = 1;
                this.f33739r = w(d5, x10);
                return;
            }
            int i12 = this.f33739r;
            if (list.isEmpty()) {
                a11 = -1;
            } else {
                a11 = a(((u2.m) aj.t.N(list)).f31994d);
            }
            if (a11 != -1) {
                i10 = ((u2.m) aj.t.N(list)).f31995e;
                i12 = a11;
            }
            int w10 = w(d5, x10);
            if (!g(i12, d5)) {
                androidx.media3.common.i[] iVarArr = this.f33748d;
                androidx.media3.common.i iVar = iVarArr[i12];
                androidx.media3.common.i iVar2 = iVarArr[w10];
                long j14 = this.h;
                if (j12 != -9223372036854775807L) {
                    if (x10 != -9223372036854775807L) {
                        j13 = j12 - x10;
                    } else {
                        j13 = j12;
                    }
                    j14 = Math.min(((float) j13) * this.f33735n, j14);
                }
                int i13 = iVar2.f3969p;
                int i14 = iVar.f3969p;
                if ((i13 > i14 && j11 < j14) || (i13 < i14 && j11 >= this.f33730i)) {
                    w10 = i12;
                }
            }
            if (w10 != i12) {
                i10 = 3;
            }
            this.f33740s = i10;
            this.f33739r = w10;
            return;
        }
        x10 = b9 - a10;
        i10 = this.f33740s;
        if (i10 != 0) {
        }
    }

    @Override // w2.i
    public final int p() {
        return this.f33740s;
    }

    @Override // w2.c, w2.i
    public final void q(float f10) {
        this.f33738q = f10;
    }

    @Override // w2.i
    public final Object r() {
        return null;
    }

    public final int w(long j10, long j11) {
        boolean z10;
        long g4 = (((float) this.f33729g.g()) * this.f33734m) / this.f33738q;
        t<C0490a> tVar = this.f33736o;
        if (!tVar.isEmpty()) {
            int i10 = 1;
            while (i10 < tVar.size() - 1 && tVar.get(i10).f33742a < g4) {
                i10++;
            }
            C0490a c0490a = tVar.get(i10 - 1);
            C0490a c0490a2 = tVar.get(i10);
            long j12 = c0490a.f33742a;
            float f10 = ((float) (g4 - j12)) / ((float) (c0490a2.f33742a - j12));
            long j13 = c0490a2.f33743b;
            g4 = (f10 * ((float) (j13 - r3))) + c0490a.f33743b;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < this.f33746b; i12++) {
            if (j10 == Long.MIN_VALUE || !g(i12, j10)) {
                if (this.f33748d[i12].f3969p <= g4) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    return i12;
                }
                i11 = i12;
            }
        }
        return i11;
    }
}
