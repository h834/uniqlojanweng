package h2;

import android.util.Pair;
import androidx.media3.exoplayer.source.i;
import h2.a1;

/* compiled from: MediaPeriodHolder.java */
/* loaded from: classes.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public final androidx.media3.exoplayer.source.h f15359a;

    /* renamed from: b, reason: collision with root package name */
    public final Object f15360b;

    /* renamed from: c, reason: collision with root package name */
    public final t2.o[] f15361c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f15362d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f15363e;

    /* renamed from: f, reason: collision with root package name */
    public o0 f15364f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f15365g;
    public final boolean[] h;

    /* renamed from: i, reason: collision with root package name */
    public final f1[] f15366i;

    /* renamed from: j, reason: collision with root package name */
    public final w2.n f15367j;

    /* renamed from: k, reason: collision with root package name */
    public final a1 f15368k;

    /* renamed from: l, reason: collision with root package name */
    public n0 f15369l;

    /* renamed from: m, reason: collision with root package name */
    public t2.s f15370m;

    /* renamed from: n, reason: collision with root package name */
    public w2.o f15371n;

    /* renamed from: o, reason: collision with root package name */
    public long f15372o;

    public n0(f1[] f1VarArr, long j10, w2.n nVar, x2.b bVar, a1 a1Var, o0 o0Var, w2.o oVar) {
        this.f15366i = f1VarArr;
        this.f15372o = j10;
        this.f15367j = nVar;
        this.f15368k = a1Var;
        i.b bVar2 = o0Var.f15375a;
        this.f15360b = bVar2.f156a;
        this.f15364f = o0Var;
        this.f15370m = t2.s.f31462d;
        this.f15371n = oVar;
        this.f15361c = new t2.o[f1VarArr.length];
        this.h = new boolean[f1VarArr.length];
        long j11 = o0Var.f15378d;
        a1Var.getClass();
        int i10 = a.f15108e;
        Pair pair = (Pair) bVar2.f156a;
        Object obj = pair.first;
        i.b b9 = bVar2.b(pair.second);
        a1.c cVar = (a1.c) a1Var.f15117d.get(obj);
        cVar.getClass();
        a1Var.f15120g.add(cVar);
        a1.b bVar3 = a1Var.f15119f.get(cVar);
        if (bVar3 != null) {
            bVar3.f15127a.b(bVar3.f15128b);
        }
        cVar.f15132c.add(b9);
        androidx.media3.exoplayer.source.h c10 = cVar.f15130a.c(b9, bVar, o0Var.f15376b);
        a1Var.f15116c.put(c10, cVar);
        a1Var.c();
        this.f15359a = j11 != -9223372036854775807L ? new androidx.media3.exoplayer.source.b(c10, true, 0L, j11) : c10;
    }

    public final long a(w2.o oVar, long j10, boolean z10, boolean[] zArr) {
        f1[] f1VarArr;
        t2.o[] oVarArr;
        boolean z11;
        int i10 = 0;
        while (true) {
            boolean z12 = true;
            if (i10 >= oVar.f33845a) {
                break;
            }
            if (z10 || !oVar.a(this.f15371n, i10)) {
                z12 = false;
            }
            this.h[i10] = z12;
            i10++;
        }
        int i11 = 0;
        while (true) {
            f1VarArr = this.f15366i;
            int length = f1VarArr.length;
            oVarArr = this.f15361c;
            if (i11 >= length) {
                break;
            }
            if (((e) f1VarArr[i11]).f15230a == -2) {
                oVarArr[i11] = null;
            }
            i11++;
        }
        b();
        this.f15371n = oVar;
        c();
        long j11 = this.f15359a.j(oVar.f33847c, this.h, this.f15361c, zArr, j10);
        for (int i12 = 0; i12 < f1VarArr.length; i12++) {
            if (((e) f1VarArr[i12]).f15230a == -2 && this.f15371n.b(i12)) {
                oVarArr[i12] = new t2.h();
            }
        }
        this.f15363e = false;
        for (int i13 = 0; i13 < oVarArr.length; i13++) {
            if (oVarArr[i13] != null) {
                ac.g.i(oVar.b(i13));
                if (((e) f1VarArr[i13]).f15230a != -2) {
                    this.f15363e = true;
                }
            } else {
                if (oVar.f33847c[i13] == null) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                ac.g.i(z11);
            }
        }
        return j11;
    }

    public final void b() {
        boolean z10;
        int i10 = 0;
        if (this.f15369l == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return;
        }
        while (true) {
            w2.o oVar = this.f15371n;
            if (i10 < oVar.f33845a) {
                boolean b9 = oVar.b(i10);
                w2.i iVar = this.f15371n.f33847c[i10];
                if (b9 && iVar != null) {
                    iVar.f();
                }
                i10++;
            } else {
                return;
            }
        }
    }

    public final void c() {
        boolean z10;
        int i10 = 0;
        if (this.f15369l == null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return;
        }
        while (true) {
            w2.o oVar = this.f15371n;
            if (i10 < oVar.f33845a) {
                boolean b9 = oVar.b(i10);
                w2.i iVar = this.f15371n.f33847c[i10];
                if (b9 && iVar != null) {
                    iVar.j();
                }
                i10++;
            } else {
                return;
            }
        }
    }

    public final long d() {
        long j10;
        if (!this.f15362d) {
            return this.f15364f.f15376b;
        }
        if (this.f15363e) {
            j10 = this.f15359a.g();
        } else {
            j10 = Long.MIN_VALUE;
        }
        if (j10 == Long.MIN_VALUE) {
            return this.f15364f.f15379e;
        }
        return j10;
    }

    public final long e() {
        return this.f15364f.f15376b + this.f15372o;
    }

    public final void f() {
        b();
        androidx.media3.exoplayer.source.h hVar = this.f15359a;
        try {
            boolean z10 = hVar instanceof androidx.media3.exoplayer.source.b;
            a1 a1Var = this.f15368k;
            if (z10) {
                a1Var.f(((androidx.media3.exoplayer.source.b) hVar).f5002a);
            } else {
                a1Var.f(hVar);
            }
        } catch (RuntimeException e10) {
            d2.k.d("MediaPeriodHolder", "Period release failed.", e10);
        }
    }

    public final w2.o g(float f10, androidx.media3.common.t tVar) {
        t2.s sVar = this.f15370m;
        i.b bVar = this.f15364f.f15375a;
        w2.o d5 = this.f15367j.d(this.f15366i, sVar);
        for (w2.i iVar : d5.f33847c) {
            if (iVar != null) {
                iVar.q(f10);
            }
        }
        return d5;
    }

    public final void h() {
        androidx.media3.exoplayer.source.h hVar = this.f15359a;
        if (hVar instanceof androidx.media3.exoplayer.source.b) {
            long j10 = this.f15364f.f15378d;
            if (j10 == -9223372036854775807L) {
                j10 = Long.MIN_VALUE;
            }
            androidx.media3.exoplayer.source.b bVar = (androidx.media3.exoplayer.source.b) hVar;
            bVar.f5006e = 0L;
            bVar.f5007f = j10;
        }
    }
}
