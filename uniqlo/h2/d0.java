package h2;

import a3.j;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.MediaFormat;
import android.media.metrics.LogSessionId;
import android.media.metrics.MediaMetricsManager;
import android.media.metrics.PlaybackSession;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import android.util.SparseBooleanArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import androidx.media3.common.h;
import androidx.media3.common.l;
import androidx.media3.common.m;
import androidx.media3.common.p;
import androidx.media3.common.t;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.ExoTimeoutException;
import androidx.media3.exoplayer.source.g;
import androidx.media3.exoplayer.source.i;
import d2.j;
import h2.b;
import h2.c1;
import h2.d;
import h2.i0;
import h2.k1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.TimeoutException;
import t2.p;
import xd.t;

/* compiled from: ExoPlayerImpl.java */
/* loaded from: classes.dex */
public final class d0 extends androidx.media3.common.c {

    /* renamed from: l0, reason: collision with root package name */
    public static final /* synthetic */ int f15183l0 = 0;
    public final h2.d A;
    public final k1 B;
    public final l1 C;
    public final m1 D;
    public final long E;
    public int F;
    public boolean G;
    public int H;
    public int I;
    public boolean J;
    public int K;
    public final i1 L;
    public t2.p M;
    public p.a N;
    public androidx.media3.common.l O;
    public AudioTrack P;
    public Object Q;
    public Surface R;
    public SurfaceHolder S;
    public a3.j T;
    public boolean U;
    public TextureView V;
    public final int W;
    public d2.r X;
    public final int Y;
    public final androidx.media3.common.b Z;

    /* renamed from: a0, reason: collision with root package name */
    public float f15184a0;

    /* renamed from: b, reason: collision with root package name */
    public final w2.o f15185b;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f15186b0;

    /* renamed from: c, reason: collision with root package name */
    public final p.a f15187c;

    /* renamed from: c0, reason: collision with root package name */
    public c2.b f15188c0;

    /* renamed from: d, reason: collision with root package name */
    public final d2.d f15189d = new d2.d();

    /* renamed from: d0, reason: collision with root package name */
    public final boolean f15190d0;

    /* renamed from: e, reason: collision with root package name */
    public final Context f15191e;
    public boolean e0;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.media3.common.p f15192f;

    /* renamed from: f0, reason: collision with root package name */
    public androidx.media3.common.f f15193f0;

    /* renamed from: g, reason: collision with root package name */
    public final e1[] f15194g;
    public androidx.media3.common.y g0;
    public final w2.n h;

    /* renamed from: h0, reason: collision with root package name */
    public androidx.media3.common.l f15195h0;

    /* renamed from: i, reason: collision with root package name */
    public final d2.g f15196i;

    /* renamed from: i0, reason: collision with root package name */
    public b1 f15197i0;

    /* renamed from: j, reason: collision with root package name */
    public final t f15198j;

    /* renamed from: j0, reason: collision with root package name */
    public int f15199j0;

    /* renamed from: k, reason: collision with root package name */
    public final i0 f15200k;

    /* renamed from: k0, reason: collision with root package name */
    public long f15201k0;

    /* renamed from: l, reason: collision with root package name */
    public final d2.j<p.c> f15202l;

    /* renamed from: m, reason: collision with root package name */
    public final CopyOnWriteArraySet<l> f15203m;

    /* renamed from: n, reason: collision with root package name */
    public final t.b f15204n;

    /* renamed from: o, reason: collision with root package name */
    public final ArrayList f15205o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f15206p;

    /* renamed from: q, reason: collision with root package name */
    public final i.a f15207q;

    /* renamed from: r, reason: collision with root package name */
    public final i2.a f15208r;

    /* renamed from: s, reason: collision with root package name */
    public final Looper f15209s;

    /* renamed from: t, reason: collision with root package name */
    public final x2.d f15210t;
    public final long u;

    /* renamed from: v, reason: collision with root package name */
    public final long f15211v;

    /* renamed from: w, reason: collision with root package name */
    public final d2.s f15212w;

    /* renamed from: x, reason: collision with root package name */
    public final b f15213x;

    /* renamed from: y, reason: collision with root package name */
    public final c f15214y;

    /* renamed from: z, reason: collision with root package name */
    public final h2.b f15215z;

    /* compiled from: ExoPlayerImpl.java */
    /* loaded from: classes.dex */
    public static final class a {
        public static i2.i0 a(Context context, d0 d0Var, boolean z10) {
            PlaybackSession createPlaybackSession;
            i2.g0 g0Var;
            LogSessionId sessionId;
            LogSessionId logSessionId;
            MediaMetricsManager mediaMetricsManager = (MediaMetricsManager) context.getSystemService("media_metrics");
            if (mediaMetricsManager != null) {
                createPlaybackSession = mediaMetricsManager.createPlaybackSession();
                g0Var = new i2.g0(context, createPlaybackSession);
            } else {
                g0Var = null;
            }
            if (g0Var == null) {
                d2.k.f("ExoPlayerImpl", "MediaMetricsService unavailable.");
                logSessionId = LogSessionId.LOG_SESSION_ID_NONE;
                return new i2.i0(logSessionId);
            }
            if (z10) {
                d0Var.getClass();
                d0Var.f15208r.e0(g0Var);
            }
            sessionId = g0Var.f16819c.getSessionId();
            return new i2.i0(sessionId);
        }
    }

    /* compiled from: ExoPlayerImpl.java */
    /* loaded from: classes.dex */
    public static final class c implements z2.f, a3.a, c1.b {

        /* renamed from: a, reason: collision with root package name */
        public z2.f f15217a;

        /* renamed from: b, reason: collision with root package name */
        public a3.a f15218b;

        /* renamed from: c, reason: collision with root package name */
        public z2.f f15219c;

        /* renamed from: d, reason: collision with root package name */
        public a3.a f15220d;

        @Override // a3.a
        public final void a(long j10, float[] fArr) {
            a3.a aVar = this.f15220d;
            if (aVar != null) {
                aVar.a(j10, fArr);
            }
            a3.a aVar2 = this.f15218b;
            if (aVar2 != null) {
                aVar2.a(j10, fArr);
            }
        }

        @Override // a3.a
        public final void d() {
            a3.a aVar = this.f15220d;
            if (aVar != null) {
                aVar.d();
            }
            a3.a aVar2 = this.f15218b;
            if (aVar2 != null) {
                aVar2.d();
            }
        }

        @Override // z2.f
        public final void e(long j10, long j11, androidx.media3.common.i iVar, MediaFormat mediaFormat) {
            z2.f fVar = this.f15219c;
            if (fVar != null) {
                fVar.e(j10, j11, iVar, mediaFormat);
            }
            z2.f fVar2 = this.f15217a;
            if (fVar2 != null) {
                fVar2.e(j10, j11, iVar, mediaFormat);
            }
        }

        @Override // h2.c1.b
        public final void r(int i10, Object obj) {
            if (i10 != 7) {
                if (i10 != 8) {
                    if (i10 == 10000) {
                        a3.j jVar = (a3.j) obj;
                        if (jVar == null) {
                            this.f15219c = null;
                            this.f15220d = null;
                            return;
                        } else {
                            this.f15219c = jVar.getVideoFrameMetadataListener();
                            this.f15220d = jVar.getCameraMotionListener();
                            return;
                        }
                    }
                    return;
                }
                this.f15218b = (a3.a) obj;
                return;
            }
            this.f15217a = (z2.f) obj;
        }
    }

    /* compiled from: ExoPlayerImpl.java */
    /* loaded from: classes.dex */
    public static final class d implements r0 {

        /* renamed from: a, reason: collision with root package name */
        public final Object f15221a;

        /* renamed from: b, reason: collision with root package name */
        public androidx.media3.common.t f15222b;

        public d(g.a aVar, Object obj) {
            this.f15221a = obj;
            this.f15222b = aVar;
        }

        @Override // h2.r0
        public final Object a() {
            return this.f15221a;
        }

        @Override // h2.r0
        public final androidx.media3.common.t b() {
            return this.f15222b;
        }
    }

    static {
        a2.l.a("media3.exoplayer");
    }

    public d0(s sVar) {
        boolean z10;
        i2.i0 a10;
        try {
            d2.k.e("ExoPlayerImpl", "Init " + Integer.toHexString(System.identityHashCode(this)) + " [AndroidXMedia3/1.0.2] [" + d2.y.f11365e + "]");
            Context context = sVar.f15403a;
            Looper looper = sVar.f15410i;
            this.f15191e = context.getApplicationContext();
            wd.f<d2.b, i2.a> fVar = sVar.h;
            d2.s sVar2 = sVar.f15404b;
            this.f15208r = fVar.apply(sVar2);
            this.Z = sVar.f15411j;
            this.W = sVar.f15412k;
            this.f15186b0 = false;
            this.E = sVar.f15419r;
            b bVar = new b();
            this.f15213x = bVar;
            this.f15214y = new c();
            Handler handler = new Handler(looper);
            e1[] a11 = sVar.f15405c.get().a(handler, bVar, bVar, bVar, bVar);
            this.f15194g = a11;
            int i10 = 1;
            if (a11.length > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            ac.g.i(z10);
            this.h = sVar.f15407e.get();
            this.f15207q = sVar.f15406d.get();
            this.f15210t = sVar.f15409g.get();
            this.f15206p = sVar.f15413l;
            this.L = sVar.f15414m;
            this.u = sVar.f15415n;
            this.f15211v = sVar.f15416o;
            this.f15209s = looper;
            this.f15212w = sVar2;
            this.f15192f = this;
            this.f15202l = new d2.j<>(looper, sVar2, new a1.d(this, i10));
            this.f15203m = new CopyOnWriteArraySet<>();
            this.f15205o = new ArrayList();
            this.M = new p.a();
            this.f15185b = new w2.o(new g1[a11.length], new w2.i[a11.length], androidx.media3.common.x.f4310b, null);
            this.f15204n = new t.b();
            SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
            int[] iArr = {1, 2, 3, 13, 14, 15, 16, 17, 18, 19, 31, 20, 30, 21, 22, 23, 24, 25, 26, 27, 28};
            for (int i11 = 0; i11 < 21; i11++) {
                int i12 = iArr[i11];
                ac.g.i(!false);
                sparseBooleanArray.append(i12, true);
            }
            w2.n nVar = this.h;
            nVar.getClass();
            if (nVar instanceof w2.h) {
                ac.g.i(!false);
                sparseBooleanArray.append(29, true);
            }
            ac.g.i(true);
            androidx.media3.common.h hVar = new androidx.media3.common.h(sparseBooleanArray);
            this.f15187c = new p.a(hVar);
            SparseBooleanArray sparseBooleanArray2 = new SparseBooleanArray();
            for (int i13 = 0; i13 < hVar.b(); i13++) {
                int a12 = hVar.a(i13);
                ac.g.i(!false);
                sparseBooleanArray2.append(a12, true);
            }
            ac.g.i(true);
            sparseBooleanArray2.append(4, true);
            ac.g.i(true);
            sparseBooleanArray2.append(10, true);
            ac.g.i(!false);
            this.N = new p.a(new androidx.media3.common.h(sparseBooleanArray2));
            this.f15196i = this.f15212w.b(this.f15209s, null);
            t tVar = new t(this);
            this.f15198j = tVar;
            this.f15197i0 = b1.h(this.f15185b);
            this.f15208r.i0(this.f15192f, this.f15209s);
            int i14 = d2.y.f11361a;
            if (i14 < 31) {
                a10 = new i2.i0();
            } else {
                a10 = a.a(this.f15191e, this, sVar.f15420s);
            }
            this.f15200k = new i0(this.f15194g, this.h, this.f15185b, sVar.f15408f.get(), this.f15210t, this.F, this.G, this.f15208r, this.L, sVar.f15417p, sVar.f15418q, false, this.f15209s, this.f15212w, tVar, a10);
            this.f15184a0 = 1.0f;
            this.F = 0;
            androidx.media3.common.l lVar = androidx.media3.common.l.Q;
            this.O = lVar;
            this.f15195h0 = lVar;
            int i15 = -1;
            this.f15199j0 = -1;
            if (i14 < 21) {
                AudioTrack audioTrack = this.P;
                if (audioTrack != null && audioTrack.getAudioSessionId() != 0) {
                    this.P.release();
                    this.P = null;
                }
                if (this.P == null) {
                    this.P = new AudioTrack(3, 4000, 4, 2, 2, 0, 0);
                }
                this.Y = this.P.getAudioSessionId();
            } else {
                AudioManager audioManager = (AudioManager) this.f15191e.getSystemService("audio");
                if (audioManager != null) {
                    i15 = audioManager.generateAudioSessionId();
                }
                this.Y = i15;
            }
            this.f15188c0 = c2.b.f7059b;
            this.f15190d0 = true;
            M(this.f15208r);
            this.f15210t.d(new Handler(this.f15209s), this.f15208r);
            this.f15203m.add(this.f15213x);
            h2.b bVar2 = new h2.b(context, handler, this.f15213x);
            this.f15215z = bVar2;
            bVar2.a();
            h2.d dVar = new h2.d(context, handler, this.f15213x);
            this.A = dVar;
            dVar.c();
            k1 k1Var = new k1(context, handler, this.f15213x);
            this.B = k1Var;
            k1Var.b(d2.y.y(this.Z.f3909c));
            this.C = new l1(context);
            this.D = new m1(context);
            this.f15193f0 = i0(k1Var);
            this.g0 = androidx.media3.common.y.f4321e;
            this.X = d2.r.f11346c;
            this.h.e(this.Z);
            t0(Integer.valueOf(this.Y), 1, 10);
            t0(Integer.valueOf(this.Y), 2, 10);
            t0(this.Z, 1, 3);
            t0(Integer.valueOf(this.W), 2, 4);
            t0(0, 2, 5);
            t0(Boolean.valueOf(this.f15186b0), 1, 9);
            t0(this.f15214y, 2, 7);
            t0(this.f15214y, 6, 8);
        } finally {
            this.f15189d.a();
        }
    }

    public static androidx.media3.common.f i0(k1 k1Var) {
        int i10;
        k1Var.getClass();
        if (d2.y.f11361a >= 28) {
            i10 = k1Var.f15349d.getStreamMinVolume(k1Var.f15351f);
        } else {
            i10 = 0;
        }
        return new androidx.media3.common.f(0, i10, k1Var.f15349d.getStreamMaxVolume(k1Var.f15351f));
    }

    public static long n0(b1 b1Var) {
        t.c cVar = new t.c();
        t.b bVar = new t.b();
        b1Var.f15144a.g(b1Var.f15145b.f156a, bVar);
        long j10 = b1Var.f15146c;
        if (j10 == -9223372036854775807L) {
            return b1Var.f15144a.m(bVar.f4215c, cVar).u;
        }
        return bVar.f4217e + j10;
    }

    public static boolean o0(b1 b1Var) {
        if (b1Var.f15148e == 3 && b1Var.f15154l && b1Var.f15155m == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.common.p
    public final androidx.media3.common.x A() {
        B0();
        return this.f15197i0.f15151i.f33848d;
    }

    public final void A0() {
        int z10 = z();
        m1 m1Var = this.D;
        l1 l1Var = this.C;
        if (z10 != 1) {
            if (z10 != 2 && z10 != 3) {
                if (z10 != 4) {
                    throw new IllegalStateException();
                }
            } else {
                B0();
                boolean z11 = this.f15197i0.f15157o;
                j();
                l1Var.getClass();
                j();
                m1Var.getClass();
                return;
            }
        }
        l1Var.getClass();
        m1Var.getClass();
    }

    public final void B0() {
        IllegalStateException illegalStateException;
        d2.d dVar = this.f15189d;
        synchronized (dVar) {
            boolean z10 = false;
            while (!dVar.f11304a) {
                try {
                    dVar.wait();
                } catch (InterruptedException unused) {
                    z10 = true;
                }
            }
            if (z10) {
                Thread.currentThread().interrupt();
            }
        }
        if (Thread.currentThread() != this.f15209s.getThread()) {
            String l10 = d2.y.l("Player is accessed on the wrong thread.\nCurrent thread: '%s'\nExpected thread: '%s'\nSee https://developer.android.com/guide/topics/media/issues/player-accessed-on-wrong-thread", Thread.currentThread().getName(), this.f15209s.getThread().getName());
            if (!this.f15190d0) {
                if (this.e0) {
                    illegalStateException = null;
                } else {
                    illegalStateException = new IllegalStateException();
                }
                d2.k.g("ExoPlayerImpl", l10, illegalStateException);
                this.e0 = true;
                return;
            }
            throw new IllegalStateException(l10);
        }
    }

    @Override // androidx.media3.common.p
    public final c2.b D() {
        B0();
        return this.f15188c0;
    }

    @Override // androidx.media3.common.p
    public final void E(p.c cVar) {
        B0();
        cVar.getClass();
        d2.j<p.c> jVar = this.f15202l;
        jVar.f();
        CopyOnWriteArraySet<j.c<p.c>> copyOnWriteArraySet = jVar.f11317d;
        Iterator<j.c<p.c>> it = copyOnWriteArraySet.iterator();
        while (it.hasNext()) {
            j.c<p.c> next = it.next();
            if (next.f11322a.equals(cVar)) {
                next.f11325d = true;
                if (next.f11324c) {
                    next.f11324c = false;
                    androidx.media3.common.h b9 = next.f11323b.b();
                    jVar.f11316c.i(next.f11322a, b9);
                }
                copyOnWriteArraySet.remove(next);
            }
        }
    }

    @Override // androidx.media3.common.p
    public final int F() {
        B0();
        if (g()) {
            return this.f15197i0.f15145b.f157b;
        }
        return -1;
    }

    @Override // androidx.media3.common.p
    public final int G() {
        B0();
        int l02 = l0();
        if (l02 == -1) {
            return 0;
        }
        return l02;
    }

    @Override // androidx.media3.common.p
    public final void I(int i10) {
        B0();
        if (this.F != i10) {
            this.F = i10;
            this.f15200k.f15296p.b(11, i10, 0).a();
            a2.c cVar = new a2.c(i10);
            d2.j<p.c> jVar = this.f15202l;
            jVar.c(8, cVar);
            x0();
            jVar.b();
        }
    }

    @Override // androidx.media3.common.p
    public final void J(androidx.media3.common.w wVar) {
        B0();
        w2.n nVar = this.h;
        nVar.getClass();
        if ((nVar instanceof w2.h) && !wVar.equals(nVar.a())) {
            nVar.f(wVar);
            this.f15202l.e(19, new a1.g(wVar, 1));
        }
    }

    @Override // androidx.media3.common.p
    public final void K(SurfaceView surfaceView) {
        SurfaceHolder holder;
        B0();
        if (surfaceView == null) {
            holder = null;
        } else {
            holder = surfaceView.getHolder();
        }
        B0();
        if (holder != null && holder == this.S) {
            h0();
        }
    }

    @Override // androidx.media3.common.p
    public final void M(p.c cVar) {
        cVar.getClass();
        this.f15202l.a(cVar);
    }

    @Override // androidx.media3.common.p
    public final int N() {
        B0();
        return this.f15197i0.f15155m;
    }

    @Override // androidx.media3.common.p
    public final int O() {
        B0();
        return this.F;
    }

    @Override // androidx.media3.common.p
    public final androidx.media3.common.t P() {
        B0();
        return this.f15197i0.f15144a;
    }

    @Override // androidx.media3.common.p
    public final Looper Q() {
        return this.f15209s;
    }

    @Override // androidx.media3.common.p
    public final boolean R() {
        B0();
        return this.G;
    }

    @Override // androidx.media3.common.p
    public final androidx.media3.common.w S() {
        B0();
        return this.h.a();
    }

    @Override // androidx.media3.common.p
    public final long T() {
        B0();
        if (this.f15197i0.f15144a.p()) {
            return this.f15201k0;
        }
        b1 b1Var = this.f15197i0;
        if (b1Var.f15153k.f159d != b1Var.f15145b.f159d) {
            return d2.y.U(b1Var.f15144a.m(G(), this.f3914a).f4233v);
        }
        long j10 = b1Var.f15158p;
        if (this.f15197i0.f15153k.a()) {
            b1 b1Var2 = this.f15197i0;
            t.b g4 = b1Var2.f15144a.g(b1Var2.f15153k.f156a, this.f15204n);
            long d5 = g4.d(this.f15197i0.f15153k.f157b);
            if (d5 == Long.MIN_VALUE) {
                j10 = g4.f4216d;
            } else {
                j10 = d5;
            }
        }
        b1 b1Var3 = this.f15197i0;
        androidx.media3.common.t tVar = b1Var3.f15144a;
        Object obj = b1Var3.f15153k.f156a;
        t.b bVar = this.f15204n;
        tVar.g(obj, bVar);
        return d2.y.U(j10 + bVar.f4217e);
    }

    @Override // androidx.media3.common.p
    public final void W(TextureView textureView) {
        SurfaceTexture surfaceTexture;
        B0();
        if (textureView == null) {
            h0();
            return;
        }
        s0();
        this.V = textureView;
        if (textureView.getSurfaceTextureListener() != null) {
            d2.k.f("ExoPlayerImpl", "Replacing existing SurfaceTextureListener.");
        }
        textureView.setSurfaceTextureListener(this.f15213x);
        if (textureView.isAvailable()) {
            surfaceTexture = textureView.getSurfaceTexture();
        } else {
            surfaceTexture = null;
        }
        if (surfaceTexture == null) {
            w0(null);
            r0(0, 0);
        } else {
            Surface surface = new Surface(surfaceTexture);
            w0(surface);
            this.R = surface;
            r0(textureView.getWidth(), textureView.getHeight());
        }
    }

    @Override // androidx.media3.common.p
    public final androidx.media3.common.l Y() {
        B0();
        return this.O;
    }

    @Override // androidx.media3.common.p
    public final long Z() {
        B0();
        return d2.y.U(k0(this.f15197i0));
    }

    @Override // androidx.media3.common.p
    public final void a(androidx.media3.common.o oVar) {
        B0();
        if (this.f15197i0.f15156n.equals(oVar)) {
            return;
        }
        b1 e10 = this.f15197i0.e(oVar);
        this.H++;
        this.f15200k.f15296p.j(4, oVar).a();
        z0(e10, 0, 1, false, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // androidx.media3.common.p
    public final long a0() {
        B0();
        return this.u;
    }

    @Override // androidx.media3.common.p
    public final androidx.media3.common.o d() {
        B0();
        return this.f15197i0.f15156n;
    }

    @Override // androidx.media3.common.c
    public final void d0(int i10, long j10, boolean z10) {
        boolean z11;
        B0();
        int i11 = 1;
        if (i10 >= 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        ac.g.c(z11);
        this.f15208r.H();
        androidx.media3.common.t tVar = this.f15197i0.f15144a;
        if (!tVar.p() && i10 >= tVar.o()) {
            return;
        }
        this.H++;
        if (g()) {
            d2.k.f("ExoPlayerImpl", "seekTo ignored because an ad is playing");
            i0.d dVar = new i0.d(this.f15197i0);
            dVar.a(1);
            d0 d0Var = this.f15198j.f15423a;
            d0Var.getClass();
            d0Var.f15196i.c(new s1.b(i11, d0Var, dVar));
            return;
        }
        if (z() != 1) {
            i11 = 2;
        }
        int G = G();
        b1 p02 = p0(this.f15197i0.f(i11), tVar, q0(tVar, i10, j10));
        long K = d2.y.K(j10);
        i0 i0Var = this.f15200k;
        i0Var.getClass();
        i0Var.f15296p.j(3, new i0.g(tVar, i10, K)).a();
        z0(p02, 0, 1, true, true, 1, k0(p02), G, z10);
    }

    @Override // androidx.media3.common.p
    public final void e() {
        int i10;
        B0();
        boolean j10 = j();
        int i11 = 2;
        int e10 = this.A.e(2, j10);
        if (j10 && e10 != 1) {
            i10 = 2;
        } else {
            i10 = 1;
        }
        y0(e10, i10, j10);
        b1 b1Var = this.f15197i0;
        if (b1Var.f15148e != 1) {
            return;
        }
        b1 d5 = b1Var.d(null);
        if (d5.f15144a.p()) {
            i11 = 4;
        }
        b1 f10 = d5.f(i11);
        this.H++;
        this.f15200k.f15296p.d(0).a();
        z0(f10, 1, 1, false, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // androidx.media3.common.p
    public final boolean g() {
        B0();
        return this.f15197i0.f15145b.a();
    }

    public final androidx.media3.common.l g0() {
        androidx.media3.common.t P = P();
        if (P.p()) {
            return this.f15195h0;
        }
        androidx.media3.common.k kVar = P.m(G(), this.f3914a).f4223c;
        androidx.media3.common.l lVar = this.f15195h0;
        lVar.getClass();
        l.a aVar = new l.a(lVar);
        androidx.media3.common.l lVar2 = kVar.f4017d;
        if (lVar2 != null) {
            CharSequence charSequence = lVar2.f4133a;
            if (charSequence != null) {
                aVar.f4150a = charSequence;
            }
            CharSequence charSequence2 = lVar2.f4134b;
            if (charSequence2 != null) {
                aVar.f4151b = charSequence2;
            }
            CharSequence charSequence3 = lVar2.f4135c;
            if (charSequence3 != null) {
                aVar.f4152c = charSequence3;
            }
            CharSequence charSequence4 = lVar2.f4136d;
            if (charSequence4 != null) {
                aVar.f4153d = charSequence4;
            }
            CharSequence charSequence5 = lVar2.f4137e;
            if (charSequence5 != null) {
                aVar.f4154e = charSequence5;
            }
            CharSequence charSequence6 = lVar2.f4138f;
            if (charSequence6 != null) {
                aVar.f4155f = charSequence6;
            }
            CharSequence charSequence7 = lVar2.f4139i;
            if (charSequence7 != null) {
                aVar.f4156g = charSequence7;
            }
            androidx.media3.common.q qVar = lVar2.f4140p;
            if (qVar != null) {
                aVar.h = qVar;
            }
            androidx.media3.common.q qVar2 = lVar2.f4141q;
            if (qVar2 != null) {
                aVar.f4157i = qVar2;
            }
            byte[] bArr = lVar2.f4142r;
            if (bArr != null) {
                aVar.f4158j = (byte[]) bArr.clone();
                aVar.f4159k = lVar2.f4143s;
            }
            Uri uri = lVar2.f4144t;
            if (uri != null) {
                aVar.f4160l = uri;
            }
            Integer num = lVar2.u;
            if (num != null) {
                aVar.f4161m = num;
            }
            Integer num2 = lVar2.f4145v;
            if (num2 != null) {
                aVar.f4162n = num2;
            }
            Integer num3 = lVar2.f4146w;
            if (num3 != null) {
                aVar.f4163o = num3;
            }
            Boolean bool = lVar2.f4147x;
            if (bool != null) {
                aVar.f4164p = bool;
            }
            Boolean bool2 = lVar2.f4148y;
            if (bool2 != null) {
                aVar.f4165q = bool2;
            }
            Integer num4 = lVar2.f4149z;
            if (num4 != null) {
                aVar.f4166r = num4;
            }
            Integer num5 = lVar2.A;
            if (num5 != null) {
                aVar.f4166r = num5;
            }
            Integer num6 = lVar2.B;
            if (num6 != null) {
                aVar.f4167s = num6;
            }
            Integer num7 = lVar2.C;
            if (num7 != null) {
                aVar.f4168t = num7;
            }
            Integer num8 = lVar2.D;
            if (num8 != null) {
                aVar.u = num8;
            }
            Integer num9 = lVar2.E;
            if (num9 != null) {
                aVar.f4169v = num9;
            }
            Integer num10 = lVar2.F;
            if (num10 != null) {
                aVar.f4170w = num10;
            }
            CharSequence charSequence8 = lVar2.G;
            if (charSequence8 != null) {
                aVar.f4171x = charSequence8;
            }
            CharSequence charSequence9 = lVar2.H;
            if (charSequence9 != null) {
                aVar.f4172y = charSequence9;
            }
            CharSequence charSequence10 = lVar2.I;
            if (charSequence10 != null) {
                aVar.f4173z = charSequence10;
            }
            Integer num11 = lVar2.J;
            if (num11 != null) {
                aVar.A = num11;
            }
            Integer num12 = lVar2.K;
            if (num12 != null) {
                aVar.B = num12;
            }
            CharSequence charSequence11 = lVar2.L;
            if (charSequence11 != null) {
                aVar.C = charSequence11;
            }
            CharSequence charSequence12 = lVar2.M;
            if (charSequence12 != null) {
                aVar.D = charSequence12;
            }
            CharSequence charSequence13 = lVar2.N;
            if (charSequence13 != null) {
                aVar.E = charSequence13;
            }
            Integer num13 = lVar2.O;
            if (num13 != null) {
                aVar.F = num13;
            }
            Bundle bundle = lVar2.P;
            if (bundle != null) {
                aVar.G = bundle;
            }
        }
        return new androidx.media3.common.l(aVar);
    }

    @Override // androidx.media3.common.p
    public final long h() {
        B0();
        return d2.y.U(this.f15197i0.f15159q);
    }

    public final void h0() {
        B0();
        s0();
        w0(null);
        r0(0, 0);
    }

    @Override // androidx.media3.common.p
    public final boolean j() {
        B0();
        return this.f15197i0.f15154l;
    }

    public final c1 j0(c1.b bVar) {
        int l02 = l0();
        androidx.media3.common.t tVar = this.f15197i0.f15144a;
        if (l02 == -1) {
            l02 = 0;
        }
        d2.s sVar = this.f15212w;
        i0 i0Var = this.f15200k;
        return new c1(i0Var, bVar, tVar, l02, sVar, i0Var.f15298r);
    }

    @Override // androidx.media3.common.p
    public final void k(final boolean z10) {
        B0();
        if (this.G != z10) {
            this.G = z10;
            this.f15200k.f15296p.b(12, z10 ? 1 : 0, 0).a();
            j.a<p.c> aVar = new j.a() { // from class: h2.v
                @Override // d2.j.a
                public final void invoke(Object obj) {
                    ((p.c) obj).I(z10);
                }
            };
            d2.j<p.c> jVar = this.f15202l;
            jVar.c(9, aVar);
            x0();
            jVar.b();
        }
    }

    public final long k0(b1 b1Var) {
        if (b1Var.f15144a.p()) {
            return d2.y.K(this.f15201k0);
        }
        if (b1Var.f15145b.a()) {
            return b1Var.f15160r;
        }
        androidx.media3.common.t tVar = b1Var.f15144a;
        i.b bVar = b1Var.f15145b;
        long j10 = b1Var.f15160r;
        Object obj = bVar.f156a;
        t.b bVar2 = this.f15204n;
        tVar.g(obj, bVar2);
        return j10 + bVar2.f4217e;
    }

    public final int l0() {
        if (this.f15197i0.f15144a.p()) {
            return this.f15199j0;
        }
        b1 b1Var = this.f15197i0;
        return b1Var.f15144a.g(b1Var.f15145b.f156a, this.f15204n).f4215c;
    }

    @Override // androidx.media3.common.p
    public final int m() {
        B0();
        if (this.f15197i0.f15144a.p()) {
            return 0;
        }
        b1 b1Var = this.f15197i0;
        return b1Var.f15144a.b(b1Var.f15145b.f156a);
    }

    @Override // androidx.media3.common.p
    /* renamed from: m0, reason: merged with bridge method [inline-methods] */
    public final ExoPlaybackException v() {
        B0();
        return this.f15197i0.f15149f;
    }

    @Override // androidx.media3.common.p
    public final void n(TextureView textureView) {
        B0();
        if (textureView != null && textureView == this.V) {
            h0();
        }
    }

    @Override // androidx.media3.common.p
    public final androidx.media3.common.y o() {
        B0();
        return this.g0;
    }

    public final b1 p0(b1 b1Var, androidx.media3.common.t tVar, Pair<Object, Long> pair) {
        boolean z10;
        i.b bVar;
        t2.s sVar;
        i.b bVar2;
        w2.o oVar;
        List<androidx.media3.common.m> list;
        long j10;
        if (!tVar.p() && pair == null) {
            z10 = false;
        } else {
            z10 = true;
        }
        ac.g.c(z10);
        androidx.media3.common.t tVar2 = b1Var.f15144a;
        b1 g4 = b1Var.g(tVar);
        if (tVar.p()) {
            i.b bVar3 = b1.f15143s;
            long K = d2.y.K(this.f15201k0);
            b1 a10 = g4.b(bVar3, K, K, K, 0L, t2.s.f31462d, this.f15185b, xd.n0.f35468e).a(bVar3);
            a10.f15158p = a10.f15160r;
            return a10;
        }
        Object obj = g4.f15145b.f156a;
        boolean z11 = !obj.equals(pair.first);
        if (z11) {
            bVar = new i.b(pair.first);
        } else {
            bVar = g4.f15145b;
        }
        i.b bVar4 = bVar;
        long longValue = ((Long) pair.second).longValue();
        long K2 = d2.y.K(x());
        if (!tVar2.p()) {
            K2 -= tVar2.g(obj, this.f15204n).f4217e;
        }
        if (!z11 && longValue >= K2) {
            if (longValue == K2) {
                int b9 = tVar.b(g4.f15153k.f156a);
                if (b9 == -1 || tVar.f(b9, this.f15204n, false).f4215c != tVar.g(bVar4.f156a, this.f15204n).f4215c) {
                    tVar.g(bVar4.f156a, this.f15204n);
                    if (bVar4.a()) {
                        j10 = this.f15204n.a(bVar4.f157b, bVar4.f158c);
                    } else {
                        j10 = this.f15204n.f4216d;
                    }
                    g4 = g4.b(bVar4, g4.f15160r, g4.f15160r, g4.f15147d, j10 - g4.f15160r, g4.h, g4.f15151i, g4.f15152j).a(bVar4);
                    g4.f15158p = j10;
                }
            } else {
                ac.g.i(!bVar4.a());
                long max = Math.max(0L, g4.f15159q - (longValue - K2));
                long j11 = g4.f15158p;
                if (g4.f15153k.equals(g4.f15145b)) {
                    j11 = longValue + max;
                }
                g4 = g4.b(bVar4, longValue, longValue, longValue, max, g4.h, g4.f15151i, g4.f15152j);
                g4.f15158p = j11;
            }
            return g4;
        }
        ac.g.i(!bVar4.a());
        if (z11) {
            sVar = t2.s.f31462d;
        } else {
            sVar = g4.h;
        }
        t2.s sVar2 = sVar;
        if (z11) {
            bVar2 = bVar4;
            oVar = this.f15185b;
        } else {
            bVar2 = bVar4;
            oVar = g4.f15151i;
        }
        w2.o oVar2 = oVar;
        if (z11) {
            t.b bVar5 = xd.t.f35504b;
            list = xd.n0.f35468e;
        } else {
            list = g4.f15152j;
        }
        b1 a11 = g4.b(bVar2, longValue, longValue, longValue, 0L, sVar2, oVar2, list).a(bVar2);
        a11.f15158p = longValue;
        return a11;
    }

    public final Pair<Object, Long> q0(androidx.media3.common.t tVar, int i10, long j10) {
        if (tVar.p()) {
            this.f15199j0 = i10;
            if (j10 == -9223372036854775807L) {
                j10 = 0;
            }
            this.f15201k0 = j10;
            return null;
        }
        if (i10 == -1 || i10 >= tVar.o()) {
            i10 = tVar.a(this.G);
            j10 = d2.y.U(tVar.m(i10, this.f3914a).u);
        }
        return tVar.i(this.f3914a, this.f15204n, i10, d2.y.K(j10));
    }

    @Override // androidx.media3.common.p
    public final int r() {
        B0();
        if (g()) {
            return this.f15197i0.f15145b.f158c;
        }
        return -1;
    }

    public final void r0(final int i10, final int i11) {
        d2.r rVar = this.X;
        if (i10 != rVar.f11347a || i11 != rVar.f11348b) {
            this.X = new d2.r(i10, i11);
            this.f15202l.e(24, new j.a() { // from class: h2.w
                @Override // d2.j.a
                public final void invoke(Object obj) {
                    ((p.c) obj).k0(i10, i11);
                }
            });
        }
    }

    @Override // androidx.media3.common.p
    public final void s(SurfaceView surfaceView) {
        SurfaceHolder holder;
        B0();
        if (surfaceView instanceof z2.e) {
            s0();
            w0(surfaceView);
            u0(surfaceView.getHolder());
            return;
        }
        boolean z10 = surfaceView instanceof a3.j;
        b bVar = this.f15213x;
        if (z10) {
            s0();
            this.T = (a3.j) surfaceView;
            c1 j02 = j0(this.f15214y);
            ac.g.i(!j02.f15172g);
            j02.f15169d = 10000;
            a3.j jVar = this.T;
            ac.g.i(true ^ j02.f15172g);
            j02.f15170e = jVar;
            j02.c();
            this.T.f220a.add(bVar);
            w0(this.T.getVideoSurface());
            u0(surfaceView.getHolder());
            return;
        }
        if (surfaceView == null) {
            holder = null;
        } else {
            holder = surfaceView.getHolder();
        }
        B0();
        if (holder == null) {
            h0();
            return;
        }
        s0();
        this.U = true;
        this.S = holder;
        holder.addCallback(bVar);
        Surface surface = holder.getSurface();
        if (surface != null && surface.isValid()) {
            w0(surface);
            Rect surfaceFrame = holder.getSurfaceFrame();
            r0(surfaceFrame.width(), surfaceFrame.height());
        } else {
            w0(null);
            r0(0, 0);
        }
    }

    public final void s0() {
        a3.j jVar = this.T;
        b bVar = this.f15213x;
        if (jVar != null) {
            c1 j02 = j0(this.f15214y);
            ac.g.i(!j02.f15172g);
            j02.f15169d = 10000;
            ac.g.i(!j02.f15172g);
            j02.f15170e = null;
            j02.c();
            this.T.f220a.remove(bVar);
            this.T = null;
        }
        TextureView textureView = this.V;
        if (textureView != null) {
            if (textureView.getSurfaceTextureListener() != bVar) {
                d2.k.f("ExoPlayerImpl", "SurfaceTextureListener already unset or replaced.");
            } else {
                this.V.setSurfaceTextureListener(null);
            }
            this.V = null;
        }
        SurfaceHolder surfaceHolder = this.S;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(bVar);
            this.S = null;
        }
    }

    public final void t0(Object obj, int i10, int i11) {
        for (e1 e1Var : this.f15194g) {
            if (e1Var.y() == i10) {
                c1 j02 = j0(e1Var);
                ac.g.i(!j02.f15172g);
                j02.f15169d = i11;
                ac.g.i(!j02.f15172g);
                j02.f15170e = obj;
                j02.c();
            }
        }
    }

    public final void u0(SurfaceHolder surfaceHolder) {
        this.U = false;
        this.S = surfaceHolder;
        surfaceHolder.addCallback(this.f15213x);
        Surface surface = this.S.getSurface();
        if (surface != null && surface.isValid()) {
            Rect surfaceFrame = this.S.getSurfaceFrame();
            r0(surfaceFrame.width(), surfaceFrame.height());
        } else {
            r0(0, 0);
        }
    }

    public final void v0(boolean z10) {
        B0();
        int e10 = this.A.e(z(), z10);
        int i10 = 1;
        if (z10 && e10 != 1) {
            i10 = 2;
        }
        y0(e10, i10, z10);
    }

    @Override // androidx.media3.common.p
    public final long w() {
        B0();
        return this.f15211v;
    }

    public final void w0(Object obj) {
        boolean z10;
        boolean z11;
        ArrayList arrayList = new ArrayList();
        for (e1 e1Var : this.f15194g) {
            if (e1Var.y() == 2) {
                c1 j02 = j0(e1Var);
                ac.g.i(!j02.f15172g);
                j02.f15169d = 1;
                ac.g.i(true ^ j02.f15172g);
                j02.f15170e = obj;
                j02.c();
                arrayList.add(j02);
            }
        }
        Object obj2 = this.Q;
        if (obj2 != null && obj2 != obj) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((c1) it.next()).a(this.E);
                }
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            } catch (TimeoutException unused2) {
                z10 = true;
            }
            z10 = false;
            Object obj3 = this.Q;
            Surface surface = this.R;
            if (obj3 == surface) {
                surface.release();
                this.R = null;
            }
        } else {
            z10 = false;
        }
        this.Q = obj;
        if (z10) {
            ExoPlaybackException exoPlaybackException = new ExoPlaybackException(2, 1003, new ExoTimeoutException(3));
            b1 b1Var = this.f15197i0;
            b1 a10 = b1Var.a(b1Var.f15145b);
            a10.f15158p = a10.f15160r;
            a10.f15159q = 0L;
            b1 d5 = a10.f(1).d(exoPlaybackException);
            this.H++;
            this.f15200k.f15296p.d(6).a();
            if (d5.f15144a.p() && !this.f15197i0.f15144a.p()) {
                z11 = true;
            } else {
                z11 = false;
            }
            z0(d5, 0, 1, false, z11, 4, k0(d5), -1, false);
        }
    }

    @Override // androidx.media3.common.p
    public final long x() {
        B0();
        if (g()) {
            b1 b1Var = this.f15197i0;
            androidx.media3.common.t tVar = b1Var.f15144a;
            Object obj = b1Var.f15145b.f156a;
            t.b bVar = this.f15204n;
            tVar.g(obj, bVar);
            b1 b1Var2 = this.f15197i0;
            if (b1Var2.f15146c == -9223372036854775807L) {
                return d2.y.U(b1Var2.f15144a.m(G(), this.f3914a).u);
            }
            return d2.y.U(bVar.f4217e) + d2.y.U(this.f15197i0.f15146c);
        }
        return Z();
    }

    public final void x0() {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        p.a aVar = this.N;
        int i10 = d2.y.f11361a;
        androidx.media3.common.p pVar = this.f15192f;
        boolean g4 = pVar.g();
        boolean y10 = pVar.y();
        boolean q10 = pVar.q();
        boolean B = pVar.B();
        boolean b02 = pVar.b0();
        boolean L = pVar.L();
        boolean p10 = pVar.P().p();
        p.a.C0038a c0038a = new p.a.C0038a();
        androidx.media3.common.h hVar = this.f15187c.f4183a;
        h.a aVar2 = c0038a.f4184a;
        aVar2.getClass();
        boolean z16 = false;
        for (int i11 = 0; i11 < hVar.b(); i11++) {
            aVar2.a(hVar.a(i11));
        }
        boolean z17 = !g4;
        c0038a.a(4, z17);
        if (y10 && !g4) {
            z10 = true;
        } else {
            z10 = false;
        }
        c0038a.a(5, z10);
        if (q10 && !g4) {
            z11 = true;
        } else {
            z11 = false;
        }
        c0038a.a(6, z11);
        if (!p10 && ((q10 || !b02 || y10) && !g4)) {
            z12 = true;
        } else {
            z12 = false;
        }
        c0038a.a(7, z12);
        if (B && !g4) {
            z13 = true;
        } else {
            z13 = false;
        }
        c0038a.a(8, z13);
        if (!p10 && ((B || (b02 && L)) && !g4)) {
            z14 = true;
        } else {
            z14 = false;
        }
        c0038a.a(9, z14);
        c0038a.a(10, z17);
        if (y10 && !g4) {
            z15 = true;
        } else {
            z15 = false;
        }
        c0038a.a(11, z15);
        if (y10 && !g4) {
            z16 = true;
        }
        c0038a.a(12, z16);
        p.a aVar3 = new p.a(aVar2.b());
        this.N = aVar3;
        if (!aVar3.equals(aVar)) {
            this.f15202l.c(13, new t(this));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v4 */
    public final void y0(int i10, int i11, boolean z10) {
        ?? r32;
        int i12 = 0;
        if (z10 && i10 != -1) {
            r32 = 1;
        } else {
            r32 = 0;
        }
        if (r32 != 0 && i10 != 1) {
            i12 = 1;
        }
        b1 b1Var = this.f15197i0;
        if (b1Var.f15154l == r32 && b1Var.f15155m == i12) {
            return;
        }
        this.H++;
        b1 c10 = b1Var.c(i12, r32);
        i0 i0Var = this.f15200k;
        i0Var.getClass();
        i0Var.f15296p.b(1, r32, i12).a();
        z0(c10, 0, i11, false, false, 5, -9223372036854775807L, -1, false);
    }

    @Override // androidx.media3.common.p
    public final int z() {
        B0();
        return this.f15197i0.f15148e;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0260  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z0(final b1 b1Var, int i10, int i11, boolean z10, boolean z11, int i12, long j10, int i13, boolean z12) {
        Pair pair;
        int i14;
        androidx.media3.common.k kVar;
        boolean z13;
        boolean z14;
        boolean z15;
        final int i15;
        final int i16;
        final int i17;
        int i18;
        Object obj;
        androidx.media3.common.k kVar2;
        Object obj2;
        int i19;
        long j11;
        long n02;
        Object obj3;
        androidx.media3.common.k kVar3;
        Object obj4;
        int i20;
        long j12;
        b1 b1Var2 = this.f15197i0;
        this.f15197i0 = b1Var;
        boolean z16 = !b1Var2.f15144a.equals(b1Var.f15144a);
        androidx.media3.common.t tVar = b1Var2.f15144a;
        androidx.media3.common.t tVar2 = b1Var.f15144a;
        int i21 = 0;
        if (tVar2.p() && tVar.p()) {
            pair = new Pair(Boolean.FALSE, -1);
        } else if (tVar2.p() != tVar.p()) {
            pair = new Pair(Boolean.TRUE, 3);
        } else {
            i.b bVar = b1Var2.f15145b;
            Object obj5 = bVar.f156a;
            t.b bVar2 = this.f15204n;
            int i22 = tVar.g(obj5, bVar2).f4215c;
            t.c cVar = this.f3914a;
            Object obj6 = tVar.m(i22, cVar).f4221a;
            i.b bVar3 = b1Var.f15145b;
            if (!obj6.equals(tVar2.m(tVar2.g(bVar3.f156a, bVar2).f4215c, cVar).f4221a)) {
                if (z11 && i12 == 0) {
                    i14 = 1;
                } else if (z11 && i12 == 1) {
                    i14 = 2;
                } else if (z16) {
                    i14 = 3;
                } else {
                    throw new IllegalStateException();
                }
                pair = new Pair(Boolean.TRUE, Integer.valueOf(i14));
            } else if (z11 && i12 == 0 && bVar.f159d < bVar3.f159d) {
                pair = new Pair(Boolean.TRUE, 0);
            } else if (z11 && i12 == 1 && z12) {
                pair = new Pair(Boolean.TRUE, 2);
            } else {
                pair = new Pair(Boolean.FALSE, -1);
            }
        }
        boolean booleanValue = ((Boolean) pair.first).booleanValue();
        int intValue = ((Integer) pair.second).intValue();
        androidx.media3.common.l lVar = this.O;
        if (booleanValue) {
            if (!b1Var.f15144a.p()) {
                kVar = b1Var.f15144a.m(b1Var.f15144a.g(b1Var.f15145b.f156a, this.f15204n).f4215c, this.f3914a).f4223c;
            } else {
                kVar = null;
            }
            this.f15195h0 = androidx.media3.common.l.Q;
        } else {
            kVar = null;
        }
        if (booleanValue || !b1Var2.f15152j.equals(b1Var.f15152j)) {
            androidx.media3.common.l lVar2 = this.f15195h0;
            lVar2.getClass();
            l.a aVar = new l.a(lVar2);
            List<androidx.media3.common.m> list = b1Var.f15152j;
            int i23 = 0;
            while (i23 < list.size()) {
                androidx.media3.common.m mVar = list.get(i23);
                int i24 = i21;
                while (true) {
                    m.b[] bVarArr = mVar.f4174a;
                    if (i24 < bVarArr.length) {
                        bVarArr[i24].w(aVar);
                        i24++;
                    }
                }
                i23++;
                i21 = 0;
            }
            this.f15195h0 = new androidx.media3.common.l(aVar);
            lVar = g0();
        }
        boolean z17 = !lVar.equals(this.O);
        this.O = lVar;
        if (b1Var2.f15154l != b1Var.f15154l) {
            z13 = true;
        } else {
            z13 = false;
        }
        if (b1Var2.f15148e != b1Var.f15148e) {
            z14 = true;
        } else {
            z14 = false;
        }
        if (z14 || z13) {
            A0();
        }
        if (b1Var2.f15150g != b1Var.f15150g) {
            z15 = true;
        } else {
            z15 = false;
        }
        if (z16) {
            this.f15202l.c(0, new x(b1Var, i10, 0));
        }
        if (z11) {
            t.b bVar4 = new t.b();
            if (!b1Var2.f15144a.p()) {
                Object obj7 = b1Var2.f15145b.f156a;
                b1Var2.f15144a.g(obj7, bVar4);
                int i25 = bVar4.f4215c;
                int b9 = b1Var2.f15144a.b(obj7);
                obj2 = obj7;
                obj = b1Var2.f15144a.m(i25, this.f3914a).f4221a;
                kVar2 = this.f3914a.f4223c;
                i18 = i25;
                i19 = b9;
            } else {
                i18 = i13;
                obj = null;
                kVar2 = null;
                obj2 = null;
                i19 = -1;
            }
            if (i12 == 0) {
                if (b1Var2.f15145b.a()) {
                    i.b bVar5 = b1Var2.f15145b;
                    j11 = bVar4.a(bVar5.f157b, bVar5.f158c);
                    n02 = n0(b1Var2);
                    long U = d2.y.U(j11);
                    long U2 = d2.y.U(n02);
                    i.b bVar6 = b1Var2.f15145b;
                    p.d dVar = new p.d(obj, i18, kVar2, obj2, i19, U, U2, bVar6.f157b, bVar6.f158c);
                    int G = G();
                    if (this.f15197i0.f15144a.p()) {
                        b1 b1Var3 = this.f15197i0;
                        Object obj8 = b1Var3.f15145b.f156a;
                        b1Var3.f15144a.g(obj8, this.f15204n);
                        int b10 = this.f15197i0.f15144a.b(obj8);
                        androidx.media3.common.t tVar3 = this.f15197i0.f15144a;
                        t.c cVar2 = this.f3914a;
                        Object obj9 = tVar3.m(G, cVar2).f4221a;
                        i20 = b10;
                        kVar3 = cVar2.f4223c;
                        obj4 = obj8;
                        obj3 = obj9;
                    } else {
                        obj3 = null;
                        kVar3 = null;
                        obj4 = null;
                        i20 = -1;
                    }
                    long U3 = d2.y.U(j10);
                    if (!this.f15197i0.f15145b.a()) {
                        j12 = d2.y.U(n0(this.f15197i0));
                    } else {
                        j12 = U3;
                    }
                    i.b bVar7 = this.f15197i0.f15145b;
                    this.f15202l.c(11, new c0(i12, dVar, new p.d(obj3, G, kVar3, obj4, i20, U3, j12, bVar7.f157b, bVar7.f158c)));
                } else {
                    if (b1Var2.f15145b.f160e != -1) {
                        j11 = n0(this.f15197i0);
                    } else {
                        j11 = bVar4.f4217e + bVar4.f4216d;
                    }
                    n02 = j11;
                    long U4 = d2.y.U(j11);
                    long U22 = d2.y.U(n02);
                    i.b bVar62 = b1Var2.f15145b;
                    p.d dVar2 = new p.d(obj, i18, kVar2, obj2, i19, U4, U22, bVar62.f157b, bVar62.f158c);
                    int G2 = G();
                    if (this.f15197i0.f15144a.p()) {
                    }
                    long U32 = d2.y.U(j10);
                    if (!this.f15197i0.f15145b.a()) {
                    }
                    i.b bVar72 = this.f15197i0.f15145b;
                    this.f15202l.c(11, new c0(i12, dVar2, new p.d(obj3, G2, kVar3, obj4, i20, U32, j12, bVar72.f157b, bVar72.f158c)));
                }
            } else if (b1Var2.f15145b.a()) {
                j11 = b1Var2.f15160r;
                n02 = n0(b1Var2);
                long U42 = d2.y.U(j11);
                long U222 = d2.y.U(n02);
                i.b bVar622 = b1Var2.f15145b;
                p.d dVar22 = new p.d(obj, i18, kVar2, obj2, i19, U42, U222, bVar622.f157b, bVar622.f158c);
                int G22 = G();
                if (this.f15197i0.f15144a.p()) {
                }
                long U322 = d2.y.U(j10);
                if (!this.f15197i0.f15145b.a()) {
                }
                i.b bVar722 = this.f15197i0.f15145b;
                this.f15202l.c(11, new c0(i12, dVar22, new p.d(obj3, G22, kVar3, obj4, i20, U322, j12, bVar722.f157b, bVar722.f158c)));
            } else {
                j11 = bVar4.f4217e + b1Var2.f15160r;
                n02 = j11;
                long U422 = d2.y.U(j11);
                long U2222 = d2.y.U(n02);
                i.b bVar6222 = b1Var2.f15145b;
                p.d dVar222 = new p.d(obj, i18, kVar2, obj2, i19, U422, U2222, bVar6222.f157b, bVar6222.f158c);
                int G222 = G();
                if (this.f15197i0.f15144a.p()) {
                }
                long U3222 = d2.y.U(j10);
                if (!this.f15197i0.f15145b.a()) {
                }
                i.b bVar7222 = this.f15197i0.f15145b;
                this.f15202l.c(11, new c0(i12, dVar222, new p.d(obj3, G222, kVar3, obj4, i20, U3222, j12, bVar7222.f157b, bVar7222.f158c)));
            }
        }
        if (booleanValue) {
            i15 = 1;
            this.f15202l.c(1, new i2.v(kVar, intValue, 2));
        } else {
            i15 = 1;
        }
        if (b1Var2.f15149f != b1Var.f15149f) {
            this.f15202l.c(10, new j.a() { // from class: h2.a0
                @Override // d2.j.a
                public final void invoke(Object obj10) {
                    int i26 = i15;
                    b1 b1Var4 = b1Var;
                    switch (i26) {
                        case 0:
                            ((p.c) obj10).p0(d0.o0(b1Var4));
                            return;
                        case 1:
                            ((p.c) obj10).C(b1Var4.f15149f);
                            return;
                        default:
                            ((p.c) obj10).c0(b1Var4.f15148e, b1Var4.f15154l);
                            return;
                    }
                }
            });
            if (b1Var.f15149f != null) {
                this.f15202l.c(10, new j.a() { // from class: h2.b0
                    @Override // d2.j.a
                    public final void invoke(Object obj10) {
                        int i26 = i15;
                        b1 b1Var4 = b1Var;
                        switch (i26) {
                            case 0:
                                ((p.c) obj10).J(b1Var4.f15156n);
                                return;
                            case 1:
                                ((p.c) obj10).L(b1Var4.f15149f);
                                return;
                            default:
                                ((p.c) obj10).F(b1Var4.f15148e);
                                return;
                        }
                    }
                });
            }
        }
        w2.o oVar = b1Var2.f15151i;
        w2.o oVar2 = b1Var.f15151i;
        if (oVar != oVar2) {
            this.h.b(oVar2.f33849e);
            this.f15202l.c(2, new a1.d(b1Var, 2));
        }
        if (z17) {
            this.f15202l.c(14, new gl.i(this.O, 0));
        }
        if (z15) {
            final int i26 = 1;
            this.f15202l.c(3, new j.a() { // from class: h2.z
                @Override // d2.j.a
                public final void invoke(Object obj10) {
                    int i27 = i26;
                    b1 b1Var4 = b1Var;
                    switch (i27) {
                        case 0:
                            ((p.c) obj10).x(b1Var4.f15155m);
                            return;
                        default:
                            p.c cVar3 = (p.c) obj10;
                            boolean z18 = b1Var4.f15150g;
                            cVar3.R();
                            cVar3.A(b1Var4.f15150g);
                            return;
                    }
                }
            });
        }
        if (!z14 && !z13) {
            i16 = 2;
        } else {
            i16 = 2;
            this.f15202l.c(-1, new j.a() { // from class: h2.a0
                @Override // d2.j.a
                public final void invoke(Object obj10) {
                    int i262 = i16;
                    b1 b1Var4 = b1Var;
                    switch (i262) {
                        case 0:
                            ((p.c) obj10).p0(d0.o0(b1Var4));
                            return;
                        case 1:
                            ((p.c) obj10).C(b1Var4.f15149f);
                            return;
                        default:
                            ((p.c) obj10).c0(b1Var4.f15148e, b1Var4.f15154l);
                            return;
                    }
                }
            });
        }
        if (z14) {
            this.f15202l.c(4, new j.a() { // from class: h2.b0
                @Override // d2.j.a
                public final void invoke(Object obj10) {
                    int i262 = i16;
                    b1 b1Var4 = b1Var;
                    switch (i262) {
                        case 0:
                            ((p.c) obj10).J(b1Var4.f15156n);
                            return;
                        case 1:
                            ((p.c) obj10).L(b1Var4.f15149f);
                            return;
                        default:
                            ((p.c) obj10).F(b1Var4.f15148e);
                            return;
                    }
                }
            });
        }
        if (z13) {
            i17 = 0;
            this.f15202l.c(5, new y(b1Var, i11, i17));
        } else {
            i17 = 0;
        }
        if (b1Var2.f15155m != b1Var.f15155m) {
            this.f15202l.c(6, new j.a() { // from class: h2.z
                @Override // d2.j.a
                public final void invoke(Object obj10) {
                    int i27 = i17;
                    b1 b1Var4 = b1Var;
                    switch (i27) {
                        case 0:
                            ((p.c) obj10).x(b1Var4.f15155m);
                            return;
                        default:
                            p.c cVar3 = (p.c) obj10;
                            boolean z18 = b1Var4.f15150g;
                            cVar3.R();
                            cVar3.A(b1Var4.f15150g);
                            return;
                    }
                }
            });
        }
        int i27 = 7;
        if (o0(b1Var2) != o0(b1Var)) {
            this.f15202l.c(7, new j.a() { // from class: h2.a0
                @Override // d2.j.a
                public final void invoke(Object obj10) {
                    int i262 = i17;
                    b1 b1Var4 = b1Var;
                    switch (i262) {
                        case 0:
                            ((p.c) obj10).p0(d0.o0(b1Var4));
                            return;
                        case 1:
                            ((p.c) obj10).C(b1Var4.f15149f);
                            return;
                        default:
                            ((p.c) obj10).c0(b1Var4.f15148e, b1Var4.f15154l);
                            return;
                    }
                }
            });
        }
        if (!b1Var2.f15156n.equals(b1Var.f15156n)) {
            this.f15202l.c(12, new j.a() { // from class: h2.b0
                @Override // d2.j.a
                public final void invoke(Object obj10) {
                    int i262 = i17;
                    b1 b1Var4 = b1Var;
                    switch (i262) {
                        case 0:
                            ((p.c) obj10).J(b1Var4.f15156n);
                            return;
                        case 1:
                            ((p.c) obj10).L(b1Var4.f15149f);
                            return;
                        default:
                            ((p.c) obj10).F(b1Var4.f15148e);
                            return;
                    }
                }
            });
        }
        if (z10) {
            this.f15202l.c(-1, new a2.d(i27));
        }
        x0();
        this.f15202l.b();
        if (b1Var2.f15157o != b1Var.f15157o) {
            Iterator<l> it = this.f15203m.iterator();
            while (it.hasNext()) {
                it.next().z();
            }
        }
    }

    /* compiled from: ExoPlayerImpl.java */
    /* loaded from: classes.dex */
    public final class b implements z2.l, androidx.media3.exoplayer.audio.a, v2.c, q2.b, SurfaceHolder.Callback, TextureView.SurfaceTextureListener, j.b, d.b, b.InterfaceC0207b, k1.a, l {
        public b() {
        }

        @Override // v2.c
        public final void a(xd.t tVar) {
            d0.this.f15202l.e(27, new e0(tVar));
        }

        @Override // z2.l
        public final void b(androidx.media3.common.y yVar) {
            d0 d0Var = d0.this;
            d0Var.g0 = yVar;
            d0Var.f15202l.e(25, new a1.b(yVar, 2));
        }

        @Override // z2.l
        public final void c(f fVar) {
            d0.this.f15208r.c(fVar);
        }

        @Override // z2.l
        public final void d(String str) {
            d0.this.f15208r.d(str);
        }

        @Override // z2.l
        public final void e(int i10, long j10) {
            d0.this.f15208r.e(i10, j10);
        }

        @Override // androidx.media3.exoplayer.audio.a
        public final void f(androidx.media3.common.i iVar, g gVar) {
            d0 d0Var = d0.this;
            d0Var.getClass();
            d0Var.f15208r.f(iVar, gVar);
        }

        @Override // z2.l
        public final void g(androidx.media3.common.i iVar, g gVar) {
            d0 d0Var = d0.this;
            d0Var.getClass();
            d0Var.f15208r.g(iVar, gVar);
        }

        @Override // androidx.media3.exoplayer.audio.a
        public final void h(String str) {
            d0.this.f15208r.h(str);
        }

        @Override // androidx.media3.exoplayer.audio.a
        public final void i(long j10, int i10, long j11) {
            d0.this.f15208r.i(j10, i10, j11);
        }

        @Override // z2.l
        public final void j(int i10, long j10) {
            d0.this.f15208r.j(i10, j10);
        }

        @Override // q2.b
        public final void k(androidx.media3.common.m mVar) {
            d0 d0Var = d0.this;
            androidx.media3.common.l lVar = d0Var.f15195h0;
            lVar.getClass();
            l.a aVar = new l.a(lVar);
            int i10 = 0;
            while (true) {
                m.b[] bVarArr = mVar.f4174a;
                if (i10 >= bVarArr.length) {
                    break;
                }
                bVarArr[i10].w(aVar);
                i10++;
            }
            d0Var.f15195h0 = new androidx.media3.common.l(aVar);
            androidx.media3.common.l g0 = d0Var.g0();
            boolean equals = g0.equals(d0Var.O);
            d2.j<p.c> jVar = d0Var.f15202l;
            if (!equals) {
                d0Var.O = g0;
                jVar.c(14, new a1.c(this, 3));
            }
            jVar.c(28, new a1.b(mVar, 1));
            jVar.b();
        }

        @Override // androidx.media3.exoplayer.audio.a
        public final void l(final boolean z10) {
            d0 d0Var = d0.this;
            if (d0Var.f15186b0 == z10) {
                return;
            }
            d0Var.f15186b0 = z10;
            d0Var.f15202l.e(23, new j.a() { // from class: h2.g0
                @Override // d2.j.a
                public final void invoke(Object obj) {
                    ((p.c) obj).l(z10);
                }
            });
        }

        @Override // androidx.media3.exoplayer.audio.a
        public final void m(f fVar) {
            d0.this.f15208r.m(fVar);
        }

        @Override // androidx.media3.exoplayer.audio.a
        public final void n(Exception exc) {
            d0.this.f15208r.n(exc);
        }

        @Override // androidx.media3.exoplayer.audio.a
        public final void o(long j10) {
            d0.this.f15208r.o(j10);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i10, int i11) {
            d0 d0Var = d0.this;
            d0Var.getClass();
            Surface surface = new Surface(surfaceTexture);
            d0Var.w0(surface);
            d0Var.R = surface;
            d0Var.r0(i10, i11);
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
            d0 d0Var = d0.this;
            d0Var.w0(null);
            d0Var.r0(0, 0);
            return true;
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureSizeChanged(SurfaceTexture surfaceTexture, int i10, int i11) {
            d0.this.r0(i10, i11);
        }

        @Override // androidx.media3.exoplayer.audio.a
        public final void p(Exception exc) {
            d0.this.f15208r.p(exc);
        }

        @Override // z2.l
        public final void q(Exception exc) {
            d0.this.f15208r.q(exc);
        }

        @Override // z2.l
        public final void r(long j10, Object obj) {
            d0 d0Var = d0.this;
            d0Var.f15208r.r(j10, obj);
            if (d0Var.Q == obj) {
                d0Var.f15202l.e(26, new a2.k(5));
            }
        }

        @Override // z2.l
        public final void s(f fVar) {
            d0 d0Var = d0.this;
            d0Var.getClass();
            d0Var.f15208r.s(fVar);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
            d0.this.r0(i11, i12);
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceCreated(SurfaceHolder surfaceHolder) {
            d0 d0Var = d0.this;
            if (d0Var.U) {
                d0Var.w0(surfaceHolder.getSurface());
            }
        }

        @Override // android.view.SurfaceHolder.Callback
        public final void surfaceDestroyed(SurfaceHolder surfaceHolder) {
            d0 d0Var = d0.this;
            if (d0Var.U) {
                d0Var.w0(null);
            }
            d0Var.r0(0, 0);
        }

        @Override // androidx.media3.exoplayer.audio.a
        public final void t(f fVar) {
            d0 d0Var = d0.this;
            d0Var.getClass();
            d0Var.f15208r.t(fVar);
        }

        @Override // v2.c
        public final void u(c2.b bVar) {
            d0 d0Var = d0.this;
            d0Var.f15188c0 = bVar;
            d0Var.f15202l.e(27, new a1.d(bVar, 3));
        }

        @Override // z2.l
        public final void v(long j10, long j11, String str) {
            d0.this.f15208r.v(j10, j11, str);
        }

        @Override // androidx.media3.exoplayer.audio.a
        public final void w(long j10, long j11, String str) {
            d0.this.f15208r.w(j10, j11, str);
        }

        @Override // a3.j.b
        public final void x() {
            d0.this.w0(null);
        }

        @Override // a3.j.b
        public final void y(Surface surface) {
            d0.this.w0(surface);
        }

        @Override // h2.l
        public final void z() {
            d0.this.A0();
        }

        @Override // android.view.TextureView.SurfaceTextureListener
        public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
        }
    }
}
