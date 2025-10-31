package k2;

import androidx.media3.common.i;
import androidx.media3.decoder.DecoderInputBuffer;
import d2.y;
import h2.j0;
import t2.o;

/* compiled from: EventSampleStream.java */
/* loaded from: classes.dex */
public final class f implements o {

    /* renamed from: a, reason: collision with root package name */
    public final i f20569a;

    /* renamed from: c, reason: collision with root package name */
    public long[] f20571c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f20572d;

    /* renamed from: e, reason: collision with root package name */
    public l2.f f20573e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f20574f;

    /* renamed from: i, reason: collision with root package name */
    public int f20575i;

    /* renamed from: b, reason: collision with root package name */
    public final l2.o f20570b = new l2.o(1);

    /* renamed from: p, reason: collision with root package name */
    public long f20576p = -9223372036854775807L;

    public f(l2.f fVar, i iVar, boolean z10) {
        this.f20569a = iVar;
        this.f20573e = fVar;
        this.f20571c = fVar.f22087b;
        d(fVar, z10);
    }

    public final void a(long j10) {
        boolean z10 = true;
        int b9 = y.b(this.f20571c, j10, true);
        this.f20575i = b9;
        if (!this.f20572d || b9 != this.f20571c.length) {
            z10 = false;
        }
        if (!z10) {
            j10 = -9223372036854775807L;
        }
        this.f20576p = j10;
    }

    @Override // t2.o
    public final boolean b() {
        return true;
    }

    public final void d(l2.f fVar, boolean z10) {
        long j10;
        int i10 = this.f20575i;
        if (i10 == 0) {
            j10 = -9223372036854775807L;
        } else {
            j10 = this.f20571c[i10 - 1];
        }
        this.f20572d = z10;
        this.f20573e = fVar;
        long[] jArr = fVar.f22087b;
        this.f20571c = jArr;
        long j11 = this.f20576p;
        if (j11 != -9223372036854775807L) {
            a(j11);
        } else if (j10 != -9223372036854775807L) {
            this.f20575i = y.b(jArr, j10, false);
        }
    }

    @Override // t2.o
    public final int l(j0 j0Var, DecoderInputBuffer decoderInputBuffer, int i10) {
        boolean z10;
        int i11 = this.f20575i;
        if (i11 == this.f20571c.length) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10 && !this.f20572d) {
            decoderInputBuffer.f14546a = 4;
            return -4;
        }
        if ((i10 & 2) == 0 && this.f20574f) {
            if (z10) {
                return -3;
            }
            if ((i10 & 1) == 0) {
                this.f20575i = i11 + 1;
            }
            if ((i10 & 4) == 0) {
                byte[] b9 = this.f20570b.b(this.f20573e.f22086a[i11]);
                decoderInputBuffer.p(b9.length);
                decoderInputBuffer.f4390c.put(b9);
            }
            decoderInputBuffer.f4392e = this.f20571c[i11];
            decoderInputBuffer.f14546a = 1;
            return -4;
        }
        j0Var.f15337c = this.f20569a;
        this.f20574f = true;
        return -5;
    }

    @Override // t2.o
    public final int o(long j10) {
        int max = Math.max(this.f20575i, y.b(this.f20571c, j10, true));
        int i10 = max - this.f20575i;
        this.f20575i = max;
        return i10;
    }

    @Override // t2.o
    public final void c() {
    }
}
