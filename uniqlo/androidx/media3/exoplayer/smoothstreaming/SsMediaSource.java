package androidx.media3.exoplayer.smoothstreaming;

import a2.l;
import a2.o;
import ac.g;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import androidx.activity.e;
import androidx.media3.common.k;
import androidx.media3.datasource.a;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.smoothstreaming.a;
import androidx.media3.exoplayer.smoothstreaming.b;
import androidx.media3.exoplayer.smoothstreaming.manifest.SsManifestParser;
import androidx.media3.exoplayer.smoothstreaming.manifest.a;
import androidx.media3.exoplayer.source.i;
import androidx.media3.exoplayer.source.j;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.b;
import androidx.media3.exoplayer.upstream.c;
import d2.y;
import e2.i;
import i2.i0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import t2.q;
import x2.h;

/* loaded from: classes.dex */
public final class SsMediaSource extends androidx.media3.exoplayer.source.a implements Loader.a<androidx.media3.exoplayer.upstream.c<androidx.media3.exoplayer.smoothstreaming.manifest.a>> {
    public static final /* synthetic */ int I = 0;
    public final ArrayList<c> A;
    public androidx.media3.datasource.a B;
    public Loader C;
    public h D;
    public i E;
    public long F;
    public androidx.media3.exoplayer.smoothstreaming.manifest.a G;
    public Handler H;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f4884p;

    /* renamed from: q, reason: collision with root package name */
    public final Uri f4885q;

    /* renamed from: r, reason: collision with root package name */
    public final k f4886r;

    /* renamed from: s, reason: collision with root package name */
    public final a.InterfaceC0040a f4887s;

    /* renamed from: t, reason: collision with root package name */
    public final b.a f4888t;
    public final rg.b u;

    /* renamed from: v, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.c f4889v;

    /* renamed from: w, reason: collision with root package name */
    public final androidx.media3.exoplayer.upstream.b f4890w;

    /* renamed from: x, reason: collision with root package name */
    public final long f4891x;

    /* renamed from: y, reason: collision with root package name */
    public final j.a f4892y;

    /* renamed from: z, reason: collision with root package name */
    public final c.a<? extends androidx.media3.exoplayer.smoothstreaming.manifest.a> f4893z;

    /* loaded from: classes.dex */
    public static final class Factory implements i.a {

        /* renamed from: a, reason: collision with root package name */
        public final b.a f4894a;

        /* renamed from: b, reason: collision with root package name */
        public final a.InterfaceC0040a f4895b;

        /* renamed from: d, reason: collision with root package name */
        public m2.c f4897d = new androidx.media3.exoplayer.drm.a();

        /* renamed from: e, reason: collision with root package name */
        public androidx.media3.exoplayer.upstream.b f4898e = new androidx.media3.exoplayer.upstream.a();

        /* renamed from: f, reason: collision with root package name */
        public final long f4899f = 30000;

        /* renamed from: c, reason: collision with root package name */
        public final rg.b f4896c = new rg.b();

        public Factory(a.InterfaceC0040a interfaceC0040a) {
            this.f4894a = new a.C0049a(interfaceC0040a);
            this.f4895b = interfaceC0040a;
        }

        @Override // androidx.media3.exoplayer.source.i.a
        public final androidx.media3.exoplayer.source.i a(k kVar) {
            c.a aVar;
            k.g gVar = kVar.f4015b;
            gVar.getClass();
            c.a ssManifestParser = new SsManifestParser();
            List<o> list = gVar.f4082d;
            if (!list.isEmpty()) {
                aVar = new r2.c(ssManifestParser, list);
            } else {
                aVar = ssManifestParser;
            }
            return new SsMediaSource(kVar, this.f4895b, aVar, this.f4894a, this.f4896c, this.f4897d.a(kVar), this.f4898e, this.f4899f);
        }

        @Override // androidx.media3.exoplayer.source.i.a
        public final i.a b(m2.c cVar) {
            if (cVar != null) {
                this.f4897d = cVar;
                return this;
            }
            throw new NullPointerException("MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        }

        @Override // androidx.media3.exoplayer.source.i.a
        public final i.a c(androidx.media3.exoplayer.upstream.b bVar) {
            if (bVar != null) {
                this.f4898e = bVar;
                return this;
            }
            throw new NullPointerException("MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        }
    }

    static {
        l.a("media3.exoplayer.smoothstreaming");
    }

    public SsMediaSource(k kVar, a.InterfaceC0040a interfaceC0040a, c.a aVar, b.a aVar2, rg.b bVar, androidx.media3.exoplayer.drm.c cVar, androidx.media3.exoplayer.upstream.b bVar2, long j10) {
        this.f4886r = kVar;
        k.g gVar = kVar.f4015b;
        gVar.getClass();
        this.G = null;
        Uri uri = Uri.EMPTY;
        Uri uri2 = gVar.f4079a;
        if (uri2.equals(uri)) {
            uri2 = null;
        } else {
            int i10 = y.f11361a;
            String path = uri2.getPath();
            if (path != null) {
                Matcher matcher = y.f11368i.matcher(path);
                if (matcher.matches() && matcher.group(1) == null) {
                    uri2 = Uri.withAppendedPath(uri2, "Manifest");
                }
            }
        }
        this.f4885q = uri2;
        this.f4887s = interfaceC0040a;
        this.f4893z = aVar;
        this.f4888t = aVar2;
        this.u = bVar;
        this.f4889v = cVar;
        this.f4890w = bVar2;
        this.f4891x = j10;
        this.f4892y = p(null);
        this.f4884p = false;
        this.A = new ArrayList<>();
    }

    @Override // androidx.media3.exoplayer.source.i
    public final androidx.media3.exoplayer.source.h c(i.b bVar, x2.b bVar2, long j10) {
        j.a p10 = p(bVar);
        c cVar = new c(this.G, this.f4888t, this.E, this.u, this.f4889v, new b.a(this.f4997d.f4655c, 0, bVar), this.f4890w, p10, this.D, bVar2);
        this.A.add(cVar);
        return cVar;
    }

    @Override // androidx.media3.exoplayer.source.i
    public final k g() {
        return this.f4886r;
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void h() {
        this.D.c();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.a
    public final Loader.b k(androidx.media3.exoplayer.upstream.c<androidx.media3.exoplayer.smoothstreaming.manifest.a> cVar, long j10, long j11, IOException iOException, int i10) {
        Loader.b bVar;
        androidx.media3.exoplayer.upstream.c<androidx.media3.exoplayer.smoothstreaming.manifest.a> cVar2 = cVar;
        long j12 = cVar2.f5230a;
        e2.h hVar = cVar2.f5233d;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        long a10 = this.f4890w.a(new b.c(iOException, i10));
        if (a10 == -9223372036854775807L) {
            bVar = Loader.f5204f;
        } else {
            bVar = new Loader.b(0, a10);
        }
        this.f4892y.k(jVar, cVar2.f5232c, iOException, !bVar.a());
        return bVar;
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void n(androidx.media3.exoplayer.source.h hVar) {
        c cVar = (c) hVar;
        for (u2.h<b> hVar2 : cVar.u) {
            hVar2.B(null);
        }
        cVar.f4919s = null;
        this.A.remove(hVar);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.a
    public final void s(androidx.media3.exoplayer.upstream.c<androidx.media3.exoplayer.smoothstreaming.manifest.a> cVar, long j10, long j11) {
        androidx.media3.exoplayer.upstream.c<androidx.media3.exoplayer.smoothstreaming.manifest.a> cVar2 = cVar;
        long j12 = cVar2.f5230a;
        e2.h hVar = cVar2.f5233d;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        this.f4890w.getClass();
        this.f4892y.g(jVar, cVar2.f5232c);
        this.G = cVar2.f5235f;
        this.F = j10 - j11;
        x();
        if (this.G.f4955d) {
            this.H.postDelayed(new e(this, 7), Math.max(0L, (this.F + 5000) - SystemClock.elapsedRealtime()));
        }
    }

    @Override // androidx.media3.exoplayer.source.a
    public final void t(e2.i iVar) {
        this.E = iVar;
        Looper myLooper = Looper.myLooper();
        i0 i0Var = this.f5000i;
        g.j(i0Var);
        androidx.media3.exoplayer.drm.c cVar = this.f4889v;
        cVar.b(myLooper, i0Var);
        cVar.e();
        if (this.f4884p) {
            this.D = new h.a();
            x();
            return;
        }
        this.B = this.f4887s.a();
        Loader loader = new Loader("SsMediaSource");
        this.C = loader;
        this.D = loader;
        this.H = y.k(null);
        y();
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.a
    public final void v(androidx.media3.exoplayer.upstream.c<androidx.media3.exoplayer.smoothstreaming.manifest.a> cVar, long j10, long j11, boolean z10) {
        androidx.media3.exoplayer.upstream.c<androidx.media3.exoplayer.smoothstreaming.manifest.a> cVar2 = cVar;
        long j12 = cVar2.f5230a;
        e2.h hVar = cVar2.f5233d;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        this.f4890w.getClass();
        this.f4892y.d(jVar, cVar2.f5232c);
    }

    @Override // androidx.media3.exoplayer.source.a
    public final void w() {
        androidx.media3.exoplayer.smoothstreaming.manifest.a aVar;
        if (this.f4884p) {
            aVar = this.G;
        } else {
            aVar = null;
        }
        this.G = aVar;
        this.B = null;
        this.F = 0L;
        Loader loader = this.C;
        if (loader != null) {
            loader.e(null);
            this.C = null;
        }
        Handler handler = this.H;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.H = null;
        }
        this.f4889v.a();
    }

    public final void x() {
        long j10;
        q qVar;
        long j11;
        int i10 = 0;
        while (true) {
            ArrayList<c> arrayList = this.A;
            if (i10 >= arrayList.size()) {
                break;
            }
            c cVar = arrayList.get(i10);
            androidx.media3.exoplayer.smoothstreaming.manifest.a aVar = this.G;
            cVar.f4920t = aVar;
            for (u2.h<b> hVar : cVar.u) {
                hVar.f32005e.h(aVar);
            }
            cVar.f4919s.c(cVar);
            i10++;
        }
        long j12 = Long.MIN_VALUE;
        long j13 = Long.MAX_VALUE;
        for (a.b bVar : this.G.f4957f) {
            if (bVar.f4971k > 0) {
                long[] jArr = bVar.f4975o;
                j13 = Math.min(j13, jArr[0]);
                int i11 = bVar.f4971k - 1;
                j12 = Math.max(j12, bVar.b(i11) + jArr[i11]);
            }
        }
        if (j13 == Long.MAX_VALUE) {
            if (this.G.f4955d) {
                j11 = -9223372036854775807L;
            } else {
                j11 = 0;
            }
            androidx.media3.exoplayer.smoothstreaming.manifest.a aVar2 = this.G;
            boolean z10 = aVar2.f4955d;
            qVar = new q(j11, 0L, 0L, 0L, true, z10, z10, aVar2, this.f4886r);
        } else {
            androidx.media3.exoplayer.smoothstreaming.manifest.a aVar3 = this.G;
            if (aVar3.f4955d) {
                long j14 = aVar3.h;
                if (j14 != -9223372036854775807L && j14 > 0) {
                    j13 = Math.max(j13, j12 - j14);
                }
                long j15 = j13;
                long j16 = j12 - j15;
                long K = j16 - y.K(this.f4891x);
                if (K < 5000000) {
                    K = Math.min(5000000L, j16 / 2);
                }
                qVar = new q(-9223372036854775807L, j16, j15, K, true, true, true, this.G, this.f4886r);
            } else {
                long j17 = aVar3.f4958g;
                if (j17 != -9223372036854775807L) {
                    j10 = j17;
                } else {
                    j10 = j12 - j13;
                }
                qVar = new q(j13 + j10, j10, j13, 0L, true, false, false, this.G, this.f4886r);
            }
        }
        u(qVar);
    }

    public final void y() {
        if (this.C.b()) {
            return;
        }
        androidx.media3.exoplayer.upstream.c cVar = new androidx.media3.exoplayer.upstream.c(this.B, this.f4885q, 4, this.f4893z);
        Loader loader = this.C;
        androidx.media3.exoplayer.upstream.b bVar = this.f4890w;
        int i10 = cVar.f5232c;
        this.f4892y.m(new t2.j(cVar.f5230a, cVar.f5231b, loader.f(cVar, this, bVar.b(i10))), i10);
    }
}
