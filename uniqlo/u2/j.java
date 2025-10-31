package u2;

import androidx.media3.exoplayer.source.p;
import mp.t;

/* compiled from: ContainerMediaChunk.java */
/* loaded from: classes.dex */
public final class j extends a {

    /* renamed from: o, reason: collision with root package name */
    public final int f32023o;

    /* renamed from: p, reason: collision with root package name */
    public final long f32024p;

    /* renamed from: q, reason: collision with root package name */
    public final f f32025q;

    /* renamed from: r, reason: collision with root package name */
    public long f32026r;

    /* renamed from: s, reason: collision with root package name */
    public volatile boolean f32027s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f32028t;

    public j(androidx.media3.datasource.a aVar, e2.d dVar, androidx.media3.common.i iVar, int i10, Object obj, long j10, long j11, long j12, long j13, long j14, int i11, long j15, f fVar) {
        super(aVar, dVar, iVar, i10, obj, j10, j11, j12, j13, j14);
        this.f32023o = i11;
        this.f32024p = j15;
        this.f32025q = fVar;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.d
    public final void a() {
        boolean z10;
        boolean z11;
        long j10;
        if (this.f32026r == 0) {
            c cVar = this.f31968m;
            ac.g.j(cVar);
            long j11 = this.f32024p;
            for (p pVar : cVar.f31974b) {
                if (pVar.F != j11) {
                    pVar.F = j11;
                    pVar.f5167z = true;
                }
            }
            f fVar = this.f32025q;
            long j12 = this.f31966k;
            long j13 = -9223372036854775807L;
            if (j12 == -9223372036854775807L) {
                j10 = -9223372036854775807L;
            } else {
                j10 = j12 - this.f32024p;
            }
            long j14 = this.f31967l;
            if (j14 != -9223372036854775807L) {
                j13 = j14 - this.f32024p;
            }
            ((d) fVar).a(cVar, j10, j13);
        }
        try {
            e2.d a10 = this.f31992b.a(this.f32026r);
            e2.h hVar = this.f31998i;
            b3.i iVar = new b3.i(hVar, a10.f12417f, hVar.a(a10));
            while (!this.f32027s) {
                try {
                    int h = ((d) this.f32025q).f31976a.h(iVar, d.f31975r);
                    if (h != 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    ac.g.i(z10);
                    if (h == 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        break;
                    }
                } finally {
                    this.f32026r = iVar.f6500d - this.f31992b.f12417f;
                }
            }
            t.i(this.f31998i);
            this.f32028t = !this.f32027s;
        } catch (Throwable th2) {
            t.i(this.f31998i);
            throw th2;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.d
    public final void b() {
        this.f32027s = true;
    }

    @Override // u2.m
    public final long c() {
        return this.f32035j + this.f32023o;
    }

    @Override // u2.m
    public final boolean d() {
        return this.f32028t;
    }
}
