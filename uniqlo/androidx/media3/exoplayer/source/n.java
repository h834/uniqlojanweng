package androidx.media3.exoplayer.source;

import android.net.Uri;
import android.os.Looper;
import androidx.media3.common.k;
import androidx.media3.common.t;
import androidx.media3.datasource.a;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.source.i;
import androidx.media3.exoplayer.source.l;
import androidx.media3.exoplayer.source.m;
import i2.i0;

/* compiled from: ProgressiveMediaSource.java */
/* loaded from: classes.dex */
public final class n extends androidx.media3.exoplayer.source.a implements m.b {
    public e2.i A;

    /* renamed from: p, reason: collision with root package name */
    public final androidx.media3.common.k f5118p;

    /* renamed from: q, reason: collision with root package name */
    public final k.g f5119q;

    /* renamed from: r, reason: collision with root package name */
    public final a.InterfaceC0040a f5120r;

    /* renamed from: s, reason: collision with root package name */
    public final l.a f5121s;

    /* renamed from: t, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.c f5122t;
    public final androidx.media3.exoplayer.upstream.b u;

    /* renamed from: v, reason: collision with root package name */
    public final int f5123v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f5124w;

    /* renamed from: x, reason: collision with root package name */
    public long f5125x;

    /* renamed from: y, reason: collision with root package name */
    public boolean f5126y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f5127z;

    /* compiled from: ProgressiveMediaSource.java */
    /* loaded from: classes.dex */
    public class a extends t2.i {
        public a(t2.q qVar) {
            super(qVar);
        }

        @Override // t2.i, androidx.media3.common.t
        public final t.b f(int i10, t.b bVar, boolean z10) {
            super.f(i10, bVar, z10);
            bVar.f4218f = true;
            return bVar;
        }

        @Override // t2.i, androidx.media3.common.t
        public final t.c n(int i10, t.c cVar, long j10) {
            super.n(i10, cVar, j10);
            cVar.f4232t = true;
            return cVar;
        }
    }

    /* compiled from: ProgressiveMediaSource.java */
    /* loaded from: classes.dex */
    public static final class b implements i.a {

        /* renamed from: a, reason: collision with root package name */
        public final a.InterfaceC0040a f5128a;

        /* renamed from: b, reason: collision with root package name */
        public final l.a f5129b;

        /* renamed from: c, reason: collision with root package name */
        public m2.c f5130c;

        /* renamed from: d, reason: collision with root package name */
        public androidx.media3.exoplayer.upstream.b f5131d;

        /* renamed from: e, reason: collision with root package name */
        public final int f5132e;

        public b(a.InterfaceC0040a interfaceC0040a, b3.q qVar) {
            a1.d dVar = new a1.d(qVar, 4);
            androidx.media3.exoplayer.drm.a aVar = new androidx.media3.exoplayer.drm.a();
            androidx.media3.exoplayer.upstream.a aVar2 = new androidx.media3.exoplayer.upstream.a();
            this.f5128a = interfaceC0040a;
            this.f5129b = dVar;
            this.f5130c = aVar;
            this.f5131d = aVar2;
            this.f5132e = 1048576;
        }

        @Override // androidx.media3.exoplayer.source.i.a
        public final i a(androidx.media3.common.k kVar) {
            kVar.f4015b.getClass();
            return new n(kVar, this.f5128a, this.f5129b, this.f5130c.a(kVar), this.f5131d, this.f5132e);
        }

        @Override // androidx.media3.exoplayer.source.i.a
        public final i.a b(m2.c cVar) {
            if (cVar != null) {
                this.f5130c = cVar;
                return this;
            }
            throw new NullPointerException("MediaSource.Factory#setDrmSessionManagerProvider no longer handles null by instantiating a new DefaultDrmSessionManagerProvider. Explicitly construct and pass an instance in order to retain the old behavior.");
        }

        @Override // androidx.media3.exoplayer.source.i.a
        public final i.a c(androidx.media3.exoplayer.upstream.b bVar) {
            if (bVar != null) {
                this.f5131d = bVar;
                return this;
            }
            throw new NullPointerException("MediaSource.Factory#setLoadErrorHandlingPolicy no longer handles null by instantiating a new DefaultLoadErrorHandlingPolicy. Explicitly construct and pass an instance in order to retain the old behavior.");
        }
    }

    public n(androidx.media3.common.k kVar, a.InterfaceC0040a interfaceC0040a, l.a aVar, androidx.media3.exoplayer.drm.c cVar, androidx.media3.exoplayer.upstream.b bVar, int i10) {
        k.g gVar = kVar.f4015b;
        gVar.getClass();
        this.f5119q = gVar;
        this.f5118p = kVar;
        this.f5120r = interfaceC0040a;
        this.f5121s = aVar;
        this.f5122t = cVar;
        this.u = bVar;
        this.f5123v = i10;
        this.f5124w = true;
        this.f5125x = -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.i
    public final h c(i.b bVar, x2.b bVar2, long j10) {
        androidx.media3.datasource.a a10 = this.f5120r.a();
        e2.i iVar = this.A;
        if (iVar != null) {
            a10.m(iVar);
        }
        k.g gVar = this.f5119q;
        Uri uri = gVar.f4079a;
        ac.g.j(this.f5000i);
        return new m(uri, a10, new t2.a((b3.q) ((a1.d) this.f5121s).f127b), this.f5122t, new b.a(this.f4997d.f4655c, 0, bVar), this.u, p(bVar), this, bVar2, gVar.f4083e, this.f5123v);
    }

    @Override // androidx.media3.exoplayer.source.i
    public final androidx.media3.common.k g() {
        return this.f5118p;
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void n(h hVar) {
        m mVar = (m) hVar;
        if (mVar.D) {
            for (p pVar : mVar.A) {
                pVar.i();
                DrmSession drmSession = pVar.h;
                if (drmSession != null) {
                    drmSession.d(pVar.f5148e);
                    pVar.h = null;
                    pVar.f5150g = null;
                }
            }
        }
        mVar.f5090s.e(mVar);
        mVar.f5094x.removeCallbacksAndMessages(null);
        mVar.f5095y = null;
        mVar.T = true;
    }

    @Override // androidx.media3.exoplayer.source.a
    public final void t(e2.i iVar) {
        this.A = iVar;
        Looper myLooper = Looper.myLooper();
        myLooper.getClass();
        i0 i0Var = this.f5000i;
        ac.g.j(i0Var);
        androidx.media3.exoplayer.drm.c cVar = this.f5122t;
        cVar.b(myLooper, i0Var);
        cVar.e();
        x();
    }

    @Override // androidx.media3.exoplayer.source.a
    public final void w() {
        this.f5122t.a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.media3.exoplayer.source.n$a] */
    /* JADX WARN: Type inference failed for: r7v0, types: [androidx.media3.exoplayer.source.a, androidx.media3.exoplayer.source.n] */
    public final void x() {
        t2.q qVar = new t2.q(this.f5125x, this.f5126y, this.f5127z, this.f5118p);
        if (this.f5124w) {
            qVar = new a(qVar);
        }
        u(qVar);
    }

    public final void y(long j10, boolean z10, boolean z11) {
        if (j10 == -9223372036854775807L) {
            j10 = this.f5125x;
        }
        if (!this.f5124w && this.f5125x == j10 && this.f5126y == z10 && this.f5127z == z11) {
            return;
        }
        this.f5125x = j10;
        this.f5126y = z10;
        this.f5127z = z11;
        this.f5124w = false;
        x();
    }

    @Override // androidx.media3.exoplayer.source.i
    public final void h() {
    }
}
