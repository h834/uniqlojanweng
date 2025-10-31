package androidx.media3.exoplayer.source;

import androidx.media3.common.i;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.source.ClippingMediaSource;
import androidx.media3.exoplayer.source.h;
import d2.y;
import h2.i1;
import h2.j0;

/* compiled from: ClippingMediaPeriod.java */
/* loaded from: classes.dex */
public final class b implements h, h.a {

    /* renamed from: a, reason: collision with root package name */
    public final h f5002a;

    /* renamed from: b, reason: collision with root package name */
    public h.a f5003b;

    /* renamed from: c, reason: collision with root package name */
    public a[] f5004c = new a[0];

    /* renamed from: d, reason: collision with root package name */
    public long f5005d;

    /* renamed from: e, reason: collision with root package name */
    public long f5006e;

    /* renamed from: f, reason: collision with root package name */
    public long f5007f;

    /* renamed from: i, reason: collision with root package name */
    public ClippingMediaSource.IllegalClippingException f5008i;

    /* compiled from: ClippingMediaPeriod.java */
    /* loaded from: classes.dex */
    public final class a implements t2.o {

        /* renamed from: a, reason: collision with root package name */
        public final t2.o f5009a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f5010b;

        public a(t2.o oVar) {
            this.f5009a = oVar;
        }

        @Override // t2.o
        public final boolean b() {
            if (!b.this.i() && this.f5009a.b()) {
                return true;
            }
            return false;
        }

        @Override // t2.o
        public final void c() {
            this.f5009a.c();
        }

        @Override // t2.o
        public final int l(j0 j0Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            b bVar = b.this;
            if (bVar.i()) {
                return -3;
            }
            if (this.f5010b) {
                decoderInputBuffer.f14546a = 4;
                return -4;
            }
            int l10 = this.f5009a.l(j0Var, decoderInputBuffer, i10);
            if (l10 == -5) {
                androidx.media3.common.i iVar = (androidx.media3.common.i) j0Var.f15337c;
                iVar.getClass();
                int i11 = iVar.J;
                int i12 = iVar.K;
                if (i11 != 0 || i12 != 0) {
                    if (bVar.f5006e != 0) {
                        i11 = 0;
                    }
                    if (bVar.f5007f != Long.MIN_VALUE) {
                        i12 = 0;
                    }
                    i.a a10 = iVar.a();
                    a10.A = i11;
                    a10.B = i12;
                    j0Var.f15337c = a10.a();
                }
                return -5;
            }
            long j10 = bVar.f5007f;
            if (j10 != Long.MIN_VALUE && ((l10 == -4 && decoderInputBuffer.f4392e >= j10) || (l10 == -3 && bVar.g() == Long.MIN_VALUE && !decoderInputBuffer.f4391d))) {
                decoderInputBuffer.n();
                decoderInputBuffer.f14546a = 4;
                this.f5010b = true;
                return -4;
            }
            return l10;
        }

        @Override // t2.o
        public final int o(long j10) {
            if (b.this.i()) {
                return -3;
            }
            return this.f5009a.o(j10);
        }
    }

    public b(h hVar, boolean z10, long j10, long j11) {
        long j12;
        this.f5002a = hVar;
        if (z10) {
            j12 = j10;
        } else {
            j12 = -9223372036854775807L;
        }
        this.f5005d = j12;
        this.f5006e = j10;
        this.f5007f = j11;
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final long a() {
        long a10 = this.f5002a.a();
        if (a10 != Long.MIN_VALUE) {
            long j10 = this.f5007f;
            if (j10 == Long.MIN_VALUE || a10 < j10) {
                return a10;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.h.a
    public final void b(h hVar) {
        if (this.f5008i != null) {
            return;
        }
        h.a aVar = this.f5003b;
        aVar.getClass();
        aVar.b(this);
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public final void c(h hVar) {
        h.a aVar = this.f5003b;
        aVar.getClass();
        aVar.c(this);
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long d(long j10, i1 i1Var) {
        long j11;
        long j12 = this.f5006e;
        if (j10 == j12) {
            return j12;
        }
        long i10 = y.i(i1Var.f15327a, 0L, j10 - j12);
        long j13 = i1Var.f15328b;
        long j14 = this.f5007f;
        if (j14 == Long.MIN_VALUE) {
            j11 = Long.MAX_VALUE;
        } else {
            j11 = j14 - j10;
        }
        long i11 = y.i(j13, 0L, j11);
        if (i10 != i1Var.f15327a || i11 != i1Var.f15328b) {
            i1Var = new i1(i10, i11);
        }
        return this.f5002a.d(j10, i1Var);
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final boolean e(long j10) {
        return this.f5002a.e(j10);
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final boolean f() {
        return this.f5002a.f();
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final long g() {
        long g4 = this.f5002a.g();
        if (g4 != Long.MIN_VALUE) {
            long j10 = this.f5007f;
            if (j10 == Long.MIN_VALUE || g4 < j10) {
                return g4;
            }
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final void h(long j10) {
        this.f5002a.h(j10);
    }

    public final boolean i() {
        if (this.f5005d != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x0081, code lost:
    
        if (r1 > r5) goto L36;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008b  */
    @Override // androidx.media3.exoplayer.source.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long j(w2.i[] iVarArr, boolean[] zArr, t2.o[] oVarArr, boolean[] zArr2, long j10) {
        long j11;
        boolean z10;
        this.f5004c = new a[oVarArr.length];
        t2.o[] oVarArr2 = new t2.o[oVarArr.length];
        int i10 = 0;
        while (true) {
            t2.o oVar = null;
            if (i10 >= oVarArr.length) {
                break;
            }
            a[] aVarArr = this.f5004c;
            a aVar = (a) oVarArr[i10];
            aVarArr[i10] = aVar;
            if (aVar != null) {
                oVar = aVar.f5009a;
            }
            oVarArr2[i10] = oVar;
            i10++;
        }
        long j12 = this.f5002a.j(iVarArr, zArr, oVarArr2, zArr2, j10);
        boolean z11 = true;
        if (i()) {
            long j13 = this.f5006e;
            if (j10 == j13) {
                if (j13 != 0) {
                    for (w2.i iVar : iVarArr) {
                        if (iVar != null) {
                            androidx.media3.common.i o10 = iVar.o();
                            if (!a2.n.a(o10.f3973t, o10.f3970q)) {
                                z10 = true;
                                break;
                            }
                        }
                    }
                }
                z10 = false;
                if (z10) {
                    j11 = j12;
                    this.f5005d = j11;
                    if (j12 != j10) {
                        if (j12 >= this.f5006e) {
                            long j14 = this.f5007f;
                            if (j14 != Long.MIN_VALUE) {
                            }
                        }
                        z11 = false;
                    }
                    ac.g.i(z11);
                    for (int i11 = 0; i11 < oVarArr.length; i11++) {
                        t2.o oVar2 = oVarArr2[i11];
                        if (oVar2 == null) {
                            this.f5004c[i11] = null;
                        } else {
                            a[] aVarArr2 = this.f5004c;
                            a aVar2 = aVarArr2[i11];
                            if (aVar2 == null || aVar2.f5009a != oVar2) {
                                aVarArr2[i11] = new a(oVar2);
                            }
                        }
                        oVarArr[i11] = this.f5004c[i11];
                    }
                    return j12;
                }
            }
        }
        j11 = -9223372036854775807L;
        this.f5005d = j11;
        if (j12 != j10) {
        }
        ac.g.i(z11);
        while (i11 < oVarArr.length) {
        }
        return j12;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void m() {
        ClippingMediaSource.IllegalClippingException illegalClippingException = this.f5008i;
        if (illegalClippingException == null) {
            this.f5002a.m();
            return;
        }
        throw illegalClippingException;
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0031, code lost:
    
        if (r0 > r6) goto L17;
     */
    @Override // androidx.media3.exoplayer.source.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long n(long j10) {
        this.f5005d = -9223372036854775807L;
        boolean z10 = false;
        for (a aVar : this.f5004c) {
            if (aVar != null) {
                aVar.f5010b = false;
            }
        }
        long n10 = this.f5002a.n(j10);
        if (n10 != j10) {
            if (n10 >= this.f5006e) {
                long j11 = this.f5007f;
                if (j11 != Long.MIN_VALUE) {
                }
            }
            ac.g.i(z10);
            return n10;
        }
        z10 = true;
        ac.g.i(z10);
        return n10;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long p() {
        boolean z10;
        if (i()) {
            long j10 = this.f5005d;
            this.f5005d = -9223372036854775807L;
            long p10 = p();
            if (p10 != -9223372036854775807L) {
                return p10;
            }
            return j10;
        }
        long p11 = this.f5002a.p();
        if (p11 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        boolean z11 = true;
        if (p11 >= this.f5006e) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        long j11 = this.f5007f;
        if (j11 != Long.MIN_VALUE && p11 > j11) {
            z11 = false;
        }
        ac.g.i(z11);
        return p11;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void q(h.a aVar, long j10) {
        this.f5003b = aVar;
        this.f5002a.q(this, j10);
    }

    @Override // androidx.media3.exoplayer.source.h
    public final t2.s r() {
        return this.f5002a.r();
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void u(long j10, boolean z10) {
        this.f5002a.u(j10, z10);
    }
}
