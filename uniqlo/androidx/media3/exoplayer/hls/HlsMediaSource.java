package androidx.media3.exoplayer.hls;

import a2.d;
import a2.l;
import a2.o;
import ac.g;
import android.os.Looper;
import androidx.media3.common.k;
import androidx.media3.datasource.a;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.drm.c;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.hls.playlist.c;
import androidx.media3.exoplayer.source.a;
import androidx.media3.exoplayer.source.i;
import androidx.media3.exoplayer.source.j;
import d2.y;
import e2.i;
import i2.i0;
import java.util.List;
import n2.h;
import n2.n;
import rg.b;
import t2.q;
import xd.t;

/* loaded from: classes.dex */
public final class HlsMediaSource extends a implements HlsPlaylistTracker.b {
    public final k A;
    public k.e B;
    public i C;

    /* renamed from: p, reason: collision with root package name */
    public final n2.i f4673p;

    /* renamed from: q, reason: collision with root package name */
    public final k.g f4674q;

    /* renamed from: r, reason: collision with root package name */
    public final h f4675r;

    /* renamed from: s, reason: collision with root package name */
    public final b f4676s;

    /* renamed from: t, reason: collision with root package name */
    public final c f4677t;
    public final androidx.media3.exoplayer.upstream.b u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f4678v;

    /* renamed from: w, reason: collision with root package name */
    public final int f4679w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f4680x;

    /* renamed from: y, reason: collision with root package name */
    public final HlsPlaylistTracker f4681y;

    /* renamed from: z, reason: collision with root package name */
    public final long f4682z;

    /* loaded from: classes.dex */
    public static final class Factory implements i.a {

        /* renamed from: a, reason: collision with root package name */
        public final h f4683a;

        /* renamed from: f, reason: collision with root package name */
        public m2.c f4688f = new androidx.media3.exoplayer.drm.a();

        /* renamed from: c, reason: collision with root package name */
        public final o2.a f4685c = new o2.a();

        /* renamed from: d, reason: collision with root package name */
        public final d f4686d = androidx.media3.exoplayer.hls.playlist.a.f4721w;

        /* renamed from: b, reason: collision with root package name */
        public final n2.d f4684b = n2.i.f23881a;

        /* renamed from: g, reason: collision with root package name */
        public androidx.media3.exoplayer.upstream.b f4689g = new androidx.media3.exoplayer.upstream.a();

        /* renamed from: e, reason: collision with root package name */
        public final b f4687e = new b();

        /* renamed from: i, reason: collision with root package name */
        public final int f4690i = 1;

        /* renamed from: j, reason: collision with root package name */
        public final long f4691j = -9223372036854775807L;
        public final boolean h = true;

        public Factory(a.InterfaceC0040a interfaceC0040a) {
            this.f4683a = new n2.c(interfaceC0040a);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r3v2, types: [o2.b] */
        @Override // androidx.media3.exoplayer.source.i.a
        public final androidx.media3.exoplayer.source.i a(k kVar) {
            k.g gVar = kVar.f4015b;
            gVar.getClass();
            List<o> list = gVar.f4082d;
            boolean isEmpty = list.isEmpty();
            o2.a aVar = this.f4685c;
            if (!isEmpty) {
                aVar = new o2.b(aVar, list);
            }
            h hVar = this.f4683a;
            n2.d dVar = this.f4684b;
            b bVar = this.f4687e;
            c a10 = this.f4688f.a(kVar);
            androidx.media3.exoplayer.upstream.b bVar2 = this.f4689g;
            this.f4686d.getClass();
            return new HlsMediaSource(kVar, hVar, dVar, bVar, a10, bVar2, new androidx.media3.exoplayer.hls.playlist.a(this.f4683a, bVar2, aVar), this.f4691j, this.h, this.f4690i);
        }

        @Override // androidx.media3.exoplayer.source.i.a
        public final i.a b(m2.c cVar) {
            if (cVar != null) {
                this.f4688f = cVar;
                return this;
            }
            throw new NullPointerException("MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        }

        @Override // androidx.media3.exoplayer.source.i.a
        public final i.a c(androidx.media3.exoplayer.upstream.b bVar) {
            if (bVar != null) {
                this.f4689g = bVar;
                return this;
            }
            throw new NullPointerException("MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        }
    }

    static {
        l.a("media3.exoplayer.hls");
    }

    public HlsMediaSource(k kVar, h hVar, n2.d dVar, b bVar, c cVar, androidx.media3.exoplayer.upstream.b bVar2, androidx.media3.exoplayer.hls.playlist.a aVar, long j10, boolean z10, int i10) {
        k.g gVar = kVar.f4015b;
        gVar.getClass();
        this.f4674q = gVar;
        this.A = kVar;
        this.B = kVar.f4016c;
        this.f4675r = hVar;
        this.f4673p = dVar;
        this.f4676s = bVar;
        this.f4677t = cVar;
        this.u = bVar2;
        this.f4681y = aVar;
        this.f4682z = j10;
        this.f4678v = z10;
        this.f4679w = i10;
        this.f4680x = false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static c.a x(long j10, t tVar) {
        c.a aVar = null;
        for (int i10 = 0; i10 < tVar.size(); i10++) {
            c.a aVar2 = (c.a) tVar.get(i10);
            long j11 = aVar2.f4773e;
            if (j11 <= j10 && aVar2.f4764t) {
                aVar = aVar2;
            } else if (j11 > j10) {
                break;
            }
        }
        return aVar;
    }

    @Override // androidx.media3.exoplayer.source.i
    public final androidx.media3.exoplayer.source.h c(i.b bVar, x2.b bVar2, long j10) {
        j.a p10 = p(bVar);
        b.a aVar = new b.a(this.f4997d.f4655c, 0, bVar);
        n2.i iVar = this.f4673p;
        HlsPlaylistTracker hlsPlaylistTracker = this.f4681y;
        h hVar = this.f4675r;
        e2.i iVar2 = this.C;
        androidx.media3.exoplayer.drm.c cVar = this.f4677t;
        androidx.media3.exoplayer.upstream.b bVar3 = this.u;
        rg.b bVar4 = this.f4676s;
        boolean z10 = this.f4678v;
        int i10 = this.f4679w;
        boolean z11 = this.f4680x;
        i0 i0Var = this.f5000i;
        g.j(i0Var);
        return new n2.l(iVar, hlsPlaylistTracker, hVar, iVar2, cVar, aVar, bVar3, p10, bVar2, bVar4, z10, i10, z11, i0Var);
    }

    @Override // androidx.media3.exoplayer.source.i
    public final k g() {
        return this.A;
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void h() {
        this.f4681y.j();
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void n(androidx.media3.exoplayer.source.h hVar) {
        n2.l lVar = (n2.l) hVar;
        lVar.f23898b.d(lVar);
        for (n nVar : lVar.C) {
            if (nVar.L) {
                for (n.c cVar : nVar.D) {
                    cVar.i();
                    DrmSession drmSession = cVar.h;
                    if (drmSession != null) {
                        drmSession.d(cVar.f5148e);
                        cVar.h = null;
                        cVar.f5150g = null;
                    }
                }
            }
            nVar.f23932r.e(nVar);
            nVar.f23939z.removeCallbacksAndMessages(null);
            nVar.P = true;
            nVar.A.clear();
        }
        lVar.f23913z = null;
    }

    @Override // androidx.media3.exoplayer.source.a
    public final void t(e2.i iVar) {
        this.C = iVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        i0 i0Var = this.f5000i;
        g.j(i0Var);
        androidx.media3.exoplayer.drm.c cVar = this.f4677t;
        cVar.b(myLooper, i0Var);
        cVar.e();
        j.a p10 = p(null);
        this.f4681y.a(this.f4674q.f4079a, p10, this);
    }

    @Override // androidx.media3.exoplayer.source.a
    public final void w() {
        this.f4681y.stop();
        this.f4677t.a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x00a8, code lost:
    
        if (r51.f4756n != (-9223372036854775807L)) goto L32;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void y(androidx.media3.exoplayer.hls.playlist.c cVar) {
        long j10;
        long j11;
        long j12;
        q qVar;
        long j13;
        nd.d dVar;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        boolean z10;
        float f10;
        float f11;
        long j19;
        boolean z11;
        boolean z12 = cVar.f4758p;
        long j20 = cVar.h;
        if (z12) {
            j10 = y.U(j20);
        } else {
            j10 = -9223372036854775807L;
        }
        int i10 = cVar.f4747d;
        if (i10 != 2 && i10 != 1) {
            j11 = -9223372036854775807L;
        } else {
            j11 = j10;
        }
        HlsPlaylistTracker hlsPlaylistTracker = this.f4681y;
        androidx.media3.exoplayer.hls.playlist.d h = hlsPlaylistTracker.h();
        h.getClass();
        nd.d dVar2 = new nd.d(h);
        boolean g4 = hlsPlaylistTracker.g();
        long j21 = cVar.u;
        boolean z13 = cVar.f4750g;
        t tVar = cVar.f4760r;
        long j22 = j10;
        long j23 = cVar.f4748e;
        if (g4) {
            long f12 = j20 - hlsPlaylistTracker.f();
            boolean z14 = cVar.f4757o;
            if (z14) {
                j13 = f12 + j21;
            } else {
                j13 = -9223372036854775807L;
            }
            if (cVar.f4758p) {
                dVar = dVar2;
                j14 = y.K(y.u(this.f4682z)) - (j20 + j21);
            } else {
                dVar = dVar2;
                j14 = 0;
            }
            long j24 = this.B.f4069a;
            c.e eVar = cVar.f4763v;
            if (j24 != -9223372036854775807L) {
                j18 = y.K(j24);
                j15 = j11;
            } else {
                if (j23 != -9223372036854775807L) {
                    j17 = j21 - j23;
                    j15 = j11;
                } else {
                    j15 = j11;
                    long j25 = eVar.f4783d;
                    if (j25 != -9223372036854775807L) {
                        j17 = j25;
                    }
                    long j26 = eVar.f4782c;
                    if (j26 != -9223372036854775807L) {
                        j16 = j26;
                    } else {
                        j16 = 3 * cVar.f4755m;
                    }
                    j18 = j16 + j14;
                }
                j16 = j17;
                j18 = j16 + j14;
            }
            long j27 = j21 + j14;
            long i11 = y.i(j18, j14, j27);
            k.e eVar2 = this.A.f4016c;
            if (eVar2.f4072d == -3.4028235E38f && eVar2.f4073e == -3.4028235E38f && eVar.f4782c == -9223372036854775807L && eVar.f4783d == -9223372036854775807L) {
                z10 = true;
            } else {
                z10 = false;
            }
            long U = y.U(i11);
            if (z10) {
                f10 = 1.0f;
            } else {
                f10 = this.B.f4072d;
            }
            if (z10) {
                f11 = 1.0f;
            } else {
                f11 = this.B.f4073e;
            }
            this.B = new k.e(U, -9223372036854775807L, -9223372036854775807L, f10, f11);
            if (j23 == -9223372036854775807L) {
                j23 = j27 - y.K(U);
            }
            if (z13) {
                j19 = j23;
            } else {
                c.a x10 = x(j23, cVar.f4761s);
                if (x10 != null) {
                    j19 = x10.f4773e;
                } else if (tVar.isEmpty()) {
                    j19 = 0;
                } else {
                    c.C0046c c0046c = (c.C0046c) tVar.get(y.d(tVar, Long.valueOf(j23), true));
                    c.a x11 = x(j23, c0046c.u);
                    if (x11 != null) {
                        j19 = x11.f4773e;
                    } else {
                        j19 = c0046c.f4773e;
                    }
                }
            }
            if (i10 == 2 && cVar.f4749f) {
                z11 = true;
            } else {
                z11 = false;
            }
            qVar = new q(j15, j22, j13, cVar.u, f12, j19, true, !z14, z11, dVar, this.A, this.B);
        } else {
            long j28 = j11;
            if (j23 != -9223372036854775807L && !tVar.isEmpty()) {
                if (!z13 && j23 != j21) {
                    j12 = ((c.C0046c) tVar.get(y.d(tVar, Long.valueOf(j23), true))).f4773e;
                } else {
                    j12 = j23;
                }
            } else {
                j12 = 0;
            }
            long j29 = cVar.u;
            qVar = new q(j28, j22, j29, j29, 0L, j12, true, false, true, dVar2, this.A, null);
        }
        u(qVar);
    }
}
