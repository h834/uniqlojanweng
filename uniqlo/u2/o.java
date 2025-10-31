package u2;

import androidx.media3.exoplayer.source.p;
import b3.f0;
import com.google.android.gms.common.api.a;
import mp.t;

/* compiled from: SingleSampleMediaChunk.java */
/* loaded from: classes.dex */
public final class o extends a {

    /* renamed from: o, reason: collision with root package name */
    public final int f32037o;

    /* renamed from: p, reason: collision with root package name */
    public final androidx.media3.common.i f32038p;

    /* renamed from: q, reason: collision with root package name */
    public long f32039q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f32040r;

    public o(androidx.media3.datasource.a aVar, e2.d dVar, androidx.media3.common.i iVar, int i10, Object obj, long j10, long j11, long j12, int i11, androidx.media3.common.i iVar2) {
        super(aVar, dVar, iVar, i10, obj, j10, j11, -9223372036854775807L, -9223372036854775807L, j12);
        this.f32037o = i11;
        this.f32038p = iVar2;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.d
    public final void a() {
        e2.h hVar = this.f31998i;
        c cVar = this.f31968m;
        ac.g.j(cVar);
        for (p pVar : cVar.f31974b) {
            if (pVar.F != 0) {
                pVar.F = 0L;
                pVar.f5167z = true;
            }
        }
        f0 a10 = cVar.a(this.f32037o);
        a10.c(this.f32038p);
        try {
            long a11 = hVar.a(this.f31992b.a(this.f32039q));
            if (a11 != -1) {
                a11 += this.f32039q;
            }
            b3.i iVar = new b3.i(this.f31998i, this.f32039q, a11);
            for (int i10 = 0; i10 != -1; i10 = a10.e(iVar, a.e.API_PRIORITY_OTHER, true)) {
                this.f32039q += i10;
            }
            a10.b(this.f31997g, 1, (int) this.f32039q, 0, null);
            t.i(hVar);
            this.f32040r = true;
        } catch (Throwable th2) {
            t.i(hVar);
            throw th2;
        }
    }

    @Override // u2.m
    public final boolean d() {
        return this.f32040r;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.d
    public final void b() {
    }
}
