package androidx.media3.exoplayer.source;

import androidx.media3.common.t;
import androidx.media3.exoplayer.source.i;
import d2.y;
import java.io.IOException;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ClippingMediaSource extends t {
    public a A;
    public IllegalClippingException B;
    public long C;
    public long D;

    /* renamed from: t, reason: collision with root package name */
    public final long f4977t;
    public final long u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f4978v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f4979w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f4980x;

    /* renamed from: y, reason: collision with root package name */
    public final ArrayList<b> f4981y;

    /* renamed from: z, reason: collision with root package name */
    public final t.c f4982z;

    /* loaded from: classes.dex */
    public static final class IllegalClippingException extends IOException {
        /* JADX WARN: Illegal instructions before constructor call */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public IllegalClippingException(int i10) {
            super("Illegal clipping: ".concat(r2));
            String str;
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        str = "unknown";
                    } else {
                        str = "start exceeds end";
                    }
                } else {
                    str = "not seekable to start";
                }
            } else {
                str = "invalid period count";
            }
        }
    }

    /* loaded from: classes.dex */
    public static final class a extends t2.i {

        /* renamed from: c, reason: collision with root package name */
        public final long f4983c;

        /* renamed from: d, reason: collision with root package name */
        public final long f4984d;

        /* renamed from: e, reason: collision with root package name */
        public final long f4985e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f4986f;

        public a(androidx.media3.common.t tVar, long j10, long j11) {
            super(tVar);
            long max;
            long j12;
            boolean z10 = false;
            if (tVar.h() == 1) {
                t.c m4 = tVar.m(0, new t.c());
                long max2 = Math.max(0L, j10);
                if (!m4.f4232t && max2 != 0 && !m4.f4228p) {
                    throw new IllegalClippingException(1);
                }
                if (j11 == Long.MIN_VALUE) {
                    max = m4.f4233v;
                } else {
                    max = Math.max(0L, j11);
                }
                long j13 = m4.f4233v;
                if (j13 != -9223372036854775807L) {
                    max = max > j13 ? j13 : max;
                    if (max2 > max) {
                        throw new IllegalClippingException(2);
                    }
                }
                this.f4983c = max2;
                this.f4984d = max;
                if (max == -9223372036854775807L) {
                    j12 = -9223372036854775807L;
                } else {
                    j12 = max - max2;
                }
                this.f4985e = j12;
                if (m4.f4229q && (max == -9223372036854775807L || (j13 != -9223372036854775807L && max == j13))) {
                    z10 = true;
                }
                this.f4986f = z10;
                return;
            }
            throw new IllegalClippingException(0);
        }

        @Override // t2.i, androidx.media3.common.t
        public final t.b f(int i10, t.b bVar, boolean z10) {
            long j10;
            this.f31418b.f(0, bVar, z10);
            long j11 = bVar.f4217e - this.f4983c;
            long j12 = this.f4985e;
            if (j12 == -9223372036854775807L) {
                j10 = -9223372036854775807L;
            } else {
                j10 = j12 - j11;
            }
            bVar.h(bVar.f4213a, bVar.f4214b, 0, j10, j11, androidx.media3.common.a.f3872i, false);
            return bVar;
        }

        @Override // t2.i, androidx.media3.common.t
        public final t.c n(int i10, t.c cVar, long j10) {
            this.f31418b.n(0, cVar, 0L);
            long j11 = cVar.f4236y;
            long j12 = this.f4983c;
            cVar.f4236y = j11 + j12;
            cVar.f4233v = this.f4985e;
            cVar.f4229q = this.f4986f;
            long j13 = cVar.u;
            if (j13 != -9223372036854775807L) {
                long max = Math.max(j13, j12);
                cVar.u = max;
                long j14 = this.f4984d;
                if (j14 != -9223372036854775807L) {
                    max = Math.min(max, j14);
                }
                cVar.u = max - j12;
            }
            long U = y.U(j12);
            long j15 = cVar.f4225e;
            if (j15 != -9223372036854775807L) {
                cVar.f4225e = j15 + U;
            }
            long j16 = cVar.f4226f;
            if (j16 != -9223372036854775807L) {
                cVar.f4226f = j16 + U;
            }
            return cVar;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ClippingMediaSource(i iVar, long j10, long j11, boolean z10, boolean z11, boolean z12) {
        super(iVar);
        boolean z13;
        iVar.getClass();
        if (j10 >= 0) {
            z13 = true;
        } else {
            z13 = false;
        }
        ac.g.c(z13);
        this.f4977t = j10;
        this.u = j11;
        this.f4978v = z10;
        this.f4979w = z11;
        this.f4980x = z12;
        this.f4981y = new ArrayList<>();
        this.f4982z = new t.c();
    }

    @Override // androidx.media3.exoplayer.source.t
    public final void D(androidx.media3.common.t tVar) {
        if (this.B != null) {
            return;
        }
        F(tVar);
    }

    public final void F(androidx.media3.common.t tVar) {
        long j10;
        long j11;
        long j12;
        t.c cVar = this.f4982z;
        tVar.m(0, cVar);
        long j13 = cVar.f4236y;
        a aVar = this.A;
        long j14 = this.u;
        long j15 = Long.MIN_VALUE;
        ArrayList<b> arrayList = this.f4981y;
        if (aVar != null && !arrayList.isEmpty() && !this.f4979w) {
            long j16 = this.C - j13;
            if (j14 != Long.MIN_VALUE) {
                j15 = this.D - j13;
            }
            j12 = j15;
            j11 = j16;
        } else {
            boolean z10 = this.f4980x;
            long j17 = this.f4977t;
            if (z10) {
                long j18 = cVar.u;
                j17 += j18;
                j10 = j18 + j14;
            } else {
                j10 = j14;
            }
            this.C = j13 + j17;
            if (j14 != Long.MIN_VALUE) {
                j15 = j13 + j10;
            }
            this.D = j15;
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                b bVar = arrayList.get(i10);
                long j19 = this.C;
                long j20 = this.D;
                bVar.f5006e = j19;
                bVar.f5007f = j20;
            }
            j11 = j17;
            j12 = j10;
        }
        try {
            a aVar2 = new a(tVar, j11, j12);
            this.A = aVar2;
            u(aVar2);
        } catch (IllegalClippingException e10) {
            this.B = e10;
            for (int i11 = 0; i11 < arrayList.size(); i11++) {
                arrayList.get(i11).f5008i = this.B;
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.i
    public final h c(i.b bVar, x2.b bVar2, long j10) {
        b bVar3 = new b(this.f5201s.c(bVar, bVar2, j10), this.f4978v, this.C, this.D);
        this.f4981y.add(bVar3);
        return bVar3;
    }

    @Override // androidx.media3.exoplayer.source.c, androidx.media3.exoplayer.source.i
    public final void h() {
        IllegalClippingException illegalClippingException = this.B;
        if (illegalClippingException == null) {
            super.h();
            return;
        }
        throw illegalClippingException;
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void n(h hVar) {
        ArrayList<b> arrayList = this.f4981y;
        ac.g.i(arrayList.remove(hVar));
        this.f5201s.n(((b) hVar).f5002a);
        if (arrayList.isEmpty() && !this.f4979w) {
            a aVar = this.A;
            aVar.getClass();
            F(aVar.f31418b);
        }
    }

    @Override // androidx.media3.exoplayer.source.c, androidx.media3.exoplayer.source.a
    public final void w() {
        super.w();
        this.B = null;
        this.A = null;
    }
}
