package u2;

import mp.t;
import u2.f;

/* compiled from: InitializationChunk.java */
/* loaded from: classes.dex */
public final class l extends e {

    /* renamed from: j, reason: collision with root package name */
    public final f f32031j;

    /* renamed from: k, reason: collision with root package name */
    public f.a f32032k;

    /* renamed from: l, reason: collision with root package name */
    public long f32033l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f32034m;

    public l(androidx.media3.datasource.a aVar, e2.d dVar, androidx.media3.common.i iVar, int i10, Object obj, f fVar) {
        super(aVar, dVar, 2, iVar, i10, obj, -9223372036854775807L, -9223372036854775807L);
        this.f32031j = fVar;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.d
    public final void a() {
        boolean z10;
        if (this.f32033l == 0) {
            ((d) this.f32031j).a(this.f32032k, -9223372036854775807L, -9223372036854775807L);
        }
        try {
            e2.d a10 = this.f31992b.a(this.f32033l);
            e2.h hVar = this.f31998i;
            b3.i iVar = new b3.i(hVar, a10.f12417f, hVar.a(a10));
            while (!this.f32034m) {
                try {
                    int h = ((d) this.f32031j).f31976a.h(iVar, d.f31975r);
                    boolean z11 = false;
                    if (h != 1) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    ac.g.i(z10);
                    if (h == 0) {
                        z11 = true;
                    }
                    if (!z11) {
                        break;
                    }
                } finally {
                    this.f32033l = iVar.f6500d - this.f31992b.f12417f;
                }
            }
        } finally {
            t.i(this.f31998i);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.d
    public final void b() {
        this.f32034m = true;
    }
}
