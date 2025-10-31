package h2;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.common.k;
import androidx.media3.common.m;
import androidx.media3.common.t;
import androidx.media3.datasource.DataSourceException;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.media3.exoplayer.source.h;
import androidx.media3.exoplayer.source.i;
import com.facebook.stetho.websocket.CloseCodes;
import h2.a1;
import h2.c1;
import h2.j;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import w2.n;
import xd.t;

/* compiled from: ExoPlayerImplInternal.java */
/* loaded from: classes.dex */
public final class i0 implements Handler.Callback, h.a, n.a, a1.d, j.a, c1.a {
    public final q0 A;
    public final a1 B;
    public final k0 C;
    public final long D;
    public i1 E;
    public b1 F;
    public d G;
    public boolean H;
    public boolean I;
    public boolean J;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public int R;
    public g S;
    public long T;
    public int U;
    public boolean V;
    public ExoPlaybackException W;
    public long X = -9223372036854775807L;

    /* renamed from: a, reason: collision with root package name */
    public final e1[] f15289a;

    /* renamed from: b, reason: collision with root package name */
    public final Set<e1> f15290b;

    /* renamed from: c, reason: collision with root package name */
    public final f1[] f15291c;

    /* renamed from: d, reason: collision with root package name */
    public final w2.n f15292d;

    /* renamed from: e, reason: collision with root package name */
    public final w2.o f15293e;

    /* renamed from: f, reason: collision with root package name */
    public final l0 f15294f;

    /* renamed from: i, reason: collision with root package name */
    public final x2.d f15295i;

    /* renamed from: p, reason: collision with root package name */
    public final d2.g f15296p;

    /* renamed from: q, reason: collision with root package name */
    public final HandlerThread f15297q;

    /* renamed from: r, reason: collision with root package name */
    public final Looper f15298r;

    /* renamed from: s, reason: collision with root package name */
    public final t.c f15299s;

    /* renamed from: t, reason: collision with root package name */
    public final t.b f15300t;
    public final long u;

    /* renamed from: v, reason: collision with root package name */
    public final boolean f15301v;

    /* renamed from: w, reason: collision with root package name */
    public final j f15302w;

    /* renamed from: x, reason: collision with root package name */
    public final ArrayList<c> f15303x;

    /* renamed from: y, reason: collision with root package name */
    public final d2.b f15304y;

    /* renamed from: z, reason: collision with root package name */
    public final e f15305z;

    /* compiled from: ExoPlayerImplInternal.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final List<a1.c> f15306a;

        /* renamed from: b, reason: collision with root package name */
        public final t2.p f15307b;

        /* renamed from: c, reason: collision with root package name */
        public final int f15308c;

        /* renamed from: d, reason: collision with root package name */
        public final long f15309d;

        public a(ArrayList arrayList, t2.p pVar, int i10, long j10) {
            this.f15306a = arrayList;
            this.f15307b = pVar;
            this.f15308c = i10;
            this.f15309d = j10;
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* loaded from: classes.dex */
    public static class b {
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* loaded from: classes.dex */
    public static final class c implements Comparable<c> {
        public c() {
            throw null;
        }

        @Override // java.lang.Comparable
        public final int compareTo(c cVar) {
            cVar.getClass();
            return 0;
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public boolean f15310a;

        /* renamed from: b, reason: collision with root package name */
        public b1 f15311b;

        /* renamed from: c, reason: collision with root package name */
        public int f15312c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f15313d;

        /* renamed from: e, reason: collision with root package name */
        public int f15314e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f15315f;

        /* renamed from: g, reason: collision with root package name */
        public int f15316g;

        public d(b1 b1Var) {
            this.f15311b = b1Var;
        }

        public final void a(int i10) {
            boolean z10;
            boolean z11 = this.f15310a;
            if (i10 > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f15310a = z11 | z10;
            this.f15312c += i10;
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* loaded from: classes.dex */
    public interface e {
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* loaded from: classes.dex */
    public static final class f {

        /* renamed from: a, reason: collision with root package name */
        public final i.b f15317a;

        /* renamed from: b, reason: collision with root package name */
        public final long f15318b;

        /* renamed from: c, reason: collision with root package name */
        public final long f15319c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f15320d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f15321e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f15322f;

        public f(i.b bVar, long j10, long j11, boolean z10, boolean z11, boolean z12) {
            this.f15317a = bVar;
            this.f15318b = j10;
            this.f15319c = j11;
            this.f15320d = z10;
            this.f15321e = z11;
            this.f15322f = z12;
        }
    }

    /* compiled from: ExoPlayerImplInternal.java */
    /* loaded from: classes.dex */
    public static final class g {

        /* renamed from: a, reason: collision with root package name */
        public final androidx.media3.common.t f15323a;

        /* renamed from: b, reason: collision with root package name */
        public final int f15324b;

        /* renamed from: c, reason: collision with root package name */
        public final long f15325c;

        public g(androidx.media3.common.t tVar, int i10, long j10) {
            this.f15323a = tVar;
            this.f15324b = i10;
            this.f15325c = j10;
        }
    }

    public i0(e1[] e1VarArr, w2.n nVar, w2.o oVar, l0 l0Var, x2.d dVar, int i10, boolean z10, i2.a aVar, i1 i1Var, h hVar, long j10, boolean z11, Looper looper, d2.b bVar, t tVar, i2.i0 i0Var) {
        this.f15305z = tVar;
        this.f15289a = e1VarArr;
        this.f15292d = nVar;
        this.f15293e = oVar;
        this.f15294f = l0Var;
        this.f15295i = dVar;
        this.M = i10;
        this.N = z10;
        this.E = i1Var;
        this.C = hVar;
        this.D = j10;
        this.I = z11;
        this.f15304y = bVar;
        this.u = l0Var.b();
        this.f15301v = l0Var.a();
        b1 h = b1.h(oVar);
        this.F = h;
        this.G = new d(h);
        this.f15291c = new f1[e1VarArr.length];
        for (int i11 = 0; i11 < e1VarArr.length; i11++) {
            e1VarArr[i11].n(i11, i0Var);
            this.f15291c[i11] = e1VarArr[i11].j();
        }
        this.f15302w = new j(this, bVar);
        this.f15303x = new ArrayList<>();
        this.f15290b = Collections.newSetFromMap(new IdentityHashMap());
        this.f15299s = new t.c();
        this.f15300t = new t.b();
        nVar.f33843a = this;
        nVar.f33844b = dVar;
        this.V = true;
        d2.t b9 = bVar.b(looper, null);
        this.A = new q0(aVar, b9);
        this.B = new a1(this, aVar, b9, i0Var);
        HandlerThread handlerThread = new HandlerThread("ExoPlayer:Playback", -16);
        this.f15297q = handlerThread;
        handlerThread.start();
        Looper looper2 = handlerThread.getLooper();
        this.f15298r = looper2;
        this.f15296p = bVar.b(looper2, this);
    }

    public static Pair<Object, Long> F(androidx.media3.common.t tVar, g gVar, boolean z10, int i10, boolean z11, t.c cVar, t.b bVar) {
        androidx.media3.common.t tVar2;
        Pair<Object, Long> i11;
        Object G;
        androidx.media3.common.t tVar3 = gVar.f15323a;
        if (tVar.p()) {
            return null;
        }
        if (tVar3.p()) {
            tVar2 = tVar;
        } else {
            tVar2 = tVar3;
        }
        try {
            i11 = tVar2.i(cVar, bVar, gVar.f15324b, gVar.f15325c);
        } catch (IndexOutOfBoundsException unused) {
        }
        if (tVar.equals(tVar2)) {
            return i11;
        }
        if (tVar.b(i11.first) != -1) {
            if (tVar2.g(i11.first, bVar).f4218f && tVar2.m(bVar.f4215c, cVar).f4234w == tVar2.b(i11.first)) {
                return tVar.i(cVar, bVar, tVar.g(i11.first, bVar).f4215c, gVar.f15325c);
            }
            return i11;
        }
        if (z10 && (G = G(cVar, bVar, i10, z11, i11.first, tVar2, tVar)) != null) {
            return tVar.i(cVar, bVar, tVar.g(G, bVar).f4215c, -9223372036854775807L);
        }
        return null;
    }

    public static Object G(t.c cVar, t.b bVar, int i10, boolean z10, Object obj, androidx.media3.common.t tVar, androidx.media3.common.t tVar2) {
        int b9 = tVar.b(obj);
        int h = tVar.h();
        int i11 = b9;
        int i12 = -1;
        for (int i13 = 0; i13 < h && i12 == -1; i13++) {
            i11 = tVar.d(i11, bVar, cVar, i10, z10);
            if (i11 == -1) {
                break;
            }
            i12 = tVar2.b(tVar.l(i11));
        }
        if (i12 == -1) {
            return null;
        }
        return tVar2.l(i12);
    }

    public static void M(e1 e1Var, long j10) {
        e1Var.i();
        if (e1Var instanceof v2.d) {
            v2.d dVar = (v2.d) e1Var;
            ac.g.i(dVar.f15240s);
            dVar.I = j10;
        }
    }

    public static boolean r(e1 e1Var) {
        if (e1Var.getState() != 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0046 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void A() {
        boolean z10;
        boolean z11;
        float f10 = this.f15302w.d().f4180a;
        q0 q0Var = this.A;
        n0 n0Var = q0Var.h;
        n0 n0Var2 = q0Var.f15397i;
        boolean z12 = true;
        for (n0 n0Var3 = n0Var; n0Var3 != null && n0Var3.f15362d; n0Var3 = n0Var3.f15369l) {
            w2.o g4 = n0Var3.g(f10, this.F.f15144a);
            w2.o oVar = n0Var3.f15371n;
            if (oVar != null) {
                int length = oVar.f33847c.length;
                w2.i[] iVarArr = g4.f33847c;
                if (length == iVarArr.length) {
                    for (int i10 = 0; i10 < iVarArr.length; i10++) {
                        if (g4.a(oVar, i10)) {
                        }
                    }
                    z10 = true;
                    if (z10) {
                        if (z12) {
                            q0 q0Var2 = this.A;
                            n0 n0Var4 = q0Var2.h;
                            boolean k10 = q0Var2.k(n0Var4);
                            boolean[] zArr = new boolean[this.f15289a.length];
                            long a10 = n0Var4.a(g4, this.F.f15160r, k10, zArr);
                            b1 b1Var = this.F;
                            if (b1Var.f15148e != 4 && a10 != b1Var.f15160r) {
                                z11 = true;
                            } else {
                                z11 = false;
                            }
                            b1 b1Var2 = this.F;
                            this.F = p(b1Var2.f15145b, a10, b1Var2.f15146c, b1Var2.f15147d, z11, 5);
                            if (z11) {
                                D(a10);
                            }
                            boolean[] zArr2 = new boolean[this.f15289a.length];
                            int i11 = 0;
                            while (true) {
                                e1[] e1VarArr = this.f15289a;
                                if (i11 >= e1VarArr.length) {
                                    break;
                                }
                                e1 e1Var = e1VarArr[i11];
                                boolean r10 = r(e1Var);
                                zArr2[i11] = r10;
                                t2.o oVar2 = n0Var4.f15361c[i11];
                                if (r10) {
                                    if (oVar2 != e1Var.s()) {
                                        d(e1Var);
                                    } else if (zArr[i11]) {
                                        e1Var.v(this.T);
                                    }
                                }
                                i11++;
                            }
                            f(zArr2);
                        } else {
                            this.A.k(n0Var3);
                            if (n0Var3.f15362d) {
                                n0Var3.a(g4, Math.max(n0Var3.f15364f.f15376b, this.T - n0Var3.f15372o), false, new boolean[n0Var3.f15366i.length]);
                            }
                        }
                        l(true);
                        if (this.F.f15148e != 4) {
                            t();
                            d0();
                            this.f15296p.g(2);
                            return;
                        }
                        return;
                    }
                    if (n0Var3 == n0Var2) {
                        z12 = false;
                    }
                }
            }
            z10 = false;
            if (z10) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c1, code lost:
    
        if (r4.equals(r34.F.f15145b) == false) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:74:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void B(boolean z10, boolean z11, boolean z12, boolean z13) {
        long j10;
        t2.s sVar;
        w2.o oVar;
        List list;
        boolean z14;
        this.f15296p.i(2);
        ExoPlaybackException exoPlaybackException = null;
        this.W = null;
        this.K = false;
        j jVar = this.f15302w;
        jVar.f15334f = false;
        j1 j1Var = jVar.f15329a;
        if (j1Var.f15339b) {
            j1Var.b(j1Var.l());
            j1Var.f15339b = false;
        }
        this.T = 1000000000000L;
        for (e1 e1Var : this.f15289a) {
            try {
                d(e1Var);
            } catch (ExoPlaybackException | RuntimeException e10) {
                d2.k.d("ExoPlayerImplInternal", "Disable failed.", e10);
            }
        }
        if (z10) {
            for (e1 e1Var2 : this.f15289a) {
                if (this.f15290b.remove(e1Var2)) {
                    try {
                        e1Var2.reset();
                    } catch (RuntimeException e11) {
                        d2.k.d("ExoPlayerImplInternal", "Reset failed.", e11);
                    }
                }
            }
        }
        this.R = 0;
        b1 b1Var = this.F;
        i.b bVar = b1Var.f15145b;
        long j11 = b1Var.f15160r;
        boolean z15 = true;
        if (!this.F.f15145b.a()) {
            b1 b1Var2 = this.F;
            t.b bVar2 = this.f15300t;
            i.b bVar3 = b1Var2.f15145b;
            androidx.media3.common.t tVar = b1Var2.f15144a;
            if (!tVar.p() && !tVar.g(bVar3.f156a, bVar2).f4218f) {
                z14 = false;
            } else {
                z14 = true;
            }
            if (!z14) {
                j10 = this.F.f15160r;
                if (z11) {
                    this.S = null;
                    Pair<i.b, Long> i10 = i(this.F.f15144a);
                    bVar = (i.b) i10.first;
                    j11 = ((Long) i10.second).longValue();
                    j10 = -9223372036854775807L;
                }
                z15 = false;
                i.b bVar4 = bVar;
                long j12 = j11;
                long j13 = j10;
                this.A.b();
                this.L = false;
                b1 b1Var3 = this.F;
                androidx.media3.common.t tVar2 = b1Var3.f15144a;
                int i11 = b1Var3.f15148e;
                if (!z13) {
                    exoPlaybackException = b1Var3.f15149f;
                }
                ExoPlaybackException exoPlaybackException2 = exoPlaybackException;
                if (!z15) {
                    sVar = t2.s.f31462d;
                } else {
                    sVar = b1Var3.h;
                }
                t2.s sVar2 = sVar;
                if (!z15) {
                    oVar = this.f15293e;
                } else {
                    oVar = b1Var3.f15151i;
                }
                w2.o oVar2 = oVar;
                if (!z15) {
                    t.b bVar5 = xd.t.f35504b;
                    list = xd.n0.f35468e;
                } else {
                    list = b1Var3.f15152j;
                }
                this.F = new b1(tVar2, bVar4, j13, j12, i11, exoPlaybackException2, false, sVar2, oVar2, list, bVar4, b1Var3.f15154l, b1Var3.f15155m, b1Var3.f15156n, j12, 0L, j12, false);
                if (!z12) {
                    a1 a1Var = this.B;
                    HashMap<a1.c, a1.b> hashMap = a1Var.f15119f;
                    for (a1.b bVar6 : hashMap.values()) {
                        try {
                            bVar6.f15127a.e(bVar6.f15128b);
                        } catch (RuntimeException e12) {
                            d2.k.d("MediaSourceList", "Failed to release child source.", e12);
                        }
                        androidx.media3.exoplayer.source.i iVar = bVar6.f15127a;
                        a1.a aVar = bVar6.f15129c;
                        iVar.d(aVar);
                        bVar6.f15127a.m(aVar);
                    }
                    hashMap.clear();
                    a1Var.f15120g.clear();
                    a1Var.f15123k = false;
                    return;
                }
                return;
            }
        }
        j10 = this.F.f15146c;
        if (z11) {
        }
        z15 = false;
        i.b bVar42 = bVar;
        long j122 = j11;
        long j132 = j10;
        this.A.b();
        this.L = false;
        b1 b1Var32 = this.F;
        androidx.media3.common.t tVar22 = b1Var32.f15144a;
        int i112 = b1Var32.f15148e;
        if (!z13) {
        }
        ExoPlaybackException exoPlaybackException22 = exoPlaybackException;
        if (!z15) {
        }
        t2.s sVar22 = sVar;
        if (!z15) {
        }
        w2.o oVar22 = oVar;
        if (!z15) {
        }
        this.F = new b1(tVar22, bVar42, j132, j122, i112, exoPlaybackException22, false, sVar22, oVar22, list, bVar42, b1Var32.f15154l, b1Var32.f15155m, b1Var32.f15156n, j122, 0L, j122, false);
        if (!z12) {
        }
    }

    public final void C() {
        boolean z10;
        n0 n0Var = this.A.h;
        if (n0Var != null && n0Var.f15364f.h && this.I) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.J = z10;
    }

    public final void D(long j10) {
        long j11;
        n0 n0Var = this.A.h;
        if (n0Var == null) {
            j11 = 1000000000000L;
        } else {
            j11 = n0Var.f15372o;
        }
        long j12 = j10 + j11;
        this.T = j12;
        this.f15302w.f15329a.b(j12);
        for (e1 e1Var : this.f15289a) {
            if (r(e1Var)) {
                e1Var.v(this.T);
            }
        }
        for (n0 n0Var2 = r0.h; n0Var2 != null; n0Var2 = n0Var2.f15369l) {
            for (w2.i iVar : n0Var2.f15371n.f33847c) {
                if (iVar != null) {
                    iVar.s();
                }
            }
        }
    }

    public final void E(androidx.media3.common.t tVar, androidx.media3.common.t tVar2) {
        if (tVar.p() && tVar2.p()) {
            return;
        }
        ArrayList<c> arrayList = this.f15303x;
        int size = arrayList.size() - 1;
        if (size < 0) {
            Collections.sort(arrayList);
        } else {
            arrayList.get(size).getClass();
            throw null;
        }
    }

    public final void H(boolean z10) {
        i.b bVar = this.A.h.f15364f.f15375a;
        long J = J(bVar, this.F.f15160r, true, false);
        if (J != this.F.f15160r) {
            b1 b1Var = this.F;
            this.F = p(bVar, J, b1Var.f15146c, b1Var.f15147d, z10, 5);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x00a7 A[Catch: all -> 0x0143, TryCatch #0 {all -> 0x0143, blocks: (B:6:0x009d, B:8:0x00a7, B:15:0x00ad, B:17:0x00b3, B:18:0x00b6, B:19:0x00bb, B:21:0x00c5, B:23:0x00cb, B:27:0x00d3, B:28:0x00dd, B:30:0x00ed, B:34:0x00f7, B:36:0x010b, B:39:0x0114, B:42:0x011f), top: B:5:0x009d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void I(g gVar) {
        long longValue;
        long j10;
        boolean z10;
        boolean z11;
        i.b bVar;
        long j11;
        long j12;
        boolean z12;
        long j13;
        long j14;
        boolean z13;
        boolean z14;
        long J;
        long j15;
        long j16;
        b1 b1Var;
        int i10;
        boolean z15 = true;
        this.G.a(1);
        Pair<Object, Long> F = F(this.F.f15144a, gVar, true, this.M, this.N, this.f15299s, this.f15300t);
        long j17 = -9223372036854775807L;
        try {
            if (F == null) {
                Pair<i.b, Long> i11 = i(this.F.f15144a);
                bVar = (i.b) i11.first;
                longValue = ((Long) i11.second).longValue();
                z11 = !this.F.f15144a.p();
            } else {
                Object obj = F.first;
                longValue = ((Long) F.second).longValue();
                if (gVar.f15325c == -9223372036854775807L) {
                    j10 = -9223372036854775807L;
                } else {
                    j10 = longValue;
                }
                i.b m4 = this.A.m(this.F.f15144a, obj, longValue);
                if (m4.a()) {
                    this.F.f15144a.g(m4.f156a, this.f15300t);
                    if (this.f15300t.f(m4.f157b) == m4.f158c) {
                        j11 = this.f15300t.f4219i.f3880c;
                    } else {
                        j11 = 0;
                    }
                    longValue = j11;
                    j12 = j10;
                    bVar = m4;
                    z12 = true;
                    if (!this.F.f15144a.p()) {
                        this.S = gVar;
                    } else if (F == null) {
                        if (this.F.f15148e != 1) {
                            W(4);
                        }
                        B(false, true, false, true);
                    } else {
                        try {
                            if (bVar.equals(this.F.f15145b)) {
                                n0 n0Var = this.A.h;
                                if (n0Var != null && n0Var.f15362d && longValue != 0) {
                                    j16 = n0Var.f15359a.d(longValue, this.E);
                                } else {
                                    j16 = longValue;
                                }
                                if (d2.y.U(j16) == d2.y.U(this.F.f15160r) && ((i10 = (b1Var = this.F).f15148e) == 2 || i10 == 3)) {
                                    j15 = b1Var.f15160r;
                                    this.F = p(bVar, j15, j12, j15, z12, 2);
                                    return;
                                }
                                j14 = j16;
                            } else {
                                j14 = longValue;
                            }
                            b1 b1Var2 = this.F;
                            androidx.media3.common.t tVar = b1Var2.f15144a;
                            e0(tVar, bVar, tVar, b1Var2.f15145b, j12, true);
                            j15 = J;
                            this.F = p(bVar, j15, j12, j15, z12, 2);
                            return;
                        } catch (Throwable th2) {
                            th = th2;
                            j13 = J;
                            this.F = p(bVar, j13, j12, j13, z12, 2);
                            throw th;
                        }
                        if (this.F.f15148e == 4) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        q0 q0Var = this.A;
                        if (q0Var.h != q0Var.f15397i) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        J = J(bVar, j14, z14, z13);
                        if (longValue == J) {
                            z15 = false;
                        }
                        z12 |= z15;
                    }
                    j15 = longValue;
                    this.F = p(bVar, j15, j12, j15, z12, 2);
                    return;
                }
                if (gVar.f15325c == -9223372036854775807L) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                z11 = z10;
                j17 = j10;
                bVar = m4;
            }
            if (!this.F.f15144a.p()) {
            }
            j15 = longValue;
            this.F = p(bVar, j15, j12, j15, z12, 2);
            return;
        } catch (Throwable th3) {
            th = th3;
            j13 = longValue;
        }
        j12 = j17;
        z12 = z11;
    }

    public final long J(i.b bVar, long j10, boolean z10, boolean z11) {
        b0();
        this.K = false;
        if (z11 || this.F.f15148e == 3) {
            W(2);
        }
        q0 q0Var = this.A;
        n0 n0Var = q0Var.h;
        n0 n0Var2 = n0Var;
        while (n0Var2 != null && !bVar.equals(n0Var2.f15364f.f15375a)) {
            n0Var2 = n0Var2.f15369l;
        }
        if (z10 || n0Var != n0Var2 || (n0Var2 != null && n0Var2.f15372o + j10 < 0)) {
            e1[] e1VarArr = this.f15289a;
            for (e1 e1Var : e1VarArr) {
                d(e1Var);
            }
            if (n0Var2 != null) {
                while (q0Var.h != n0Var2) {
                    q0Var.a();
                }
                q0Var.k(n0Var2);
                n0Var2.f15372o = 1000000000000L;
                f(new boolean[e1VarArr.length]);
            }
        }
        if (n0Var2 != null) {
            q0Var.k(n0Var2);
            if (!n0Var2.f15362d) {
                n0Var2.f15364f = n0Var2.f15364f.b(j10);
            } else if (n0Var2.f15363e) {
                androidx.media3.exoplayer.source.h hVar = n0Var2.f15359a;
                j10 = hVar.n(j10);
                hVar.u(j10 - this.u, this.f15301v);
            }
            D(j10);
            t();
        } else {
            q0Var.b();
            D(j10);
        }
        l(false);
        this.f15296p.g(2);
        return j10;
    }

    public final void K(c1 c1Var) {
        Looper looper = c1Var.f15171f;
        Looper looper2 = this.f15298r;
        d2.g gVar = this.f15296p;
        if (looper == looper2) {
            synchronized (c1Var) {
            }
            try {
                c1Var.f15166a.r(c1Var.f15169d, c1Var.f15170e);
                c1Var.b(true);
                int i10 = this.F.f15148e;
                if (i10 == 3 || i10 == 2) {
                    gVar.g(2);
                    return;
                }
                return;
            } catch (Throwable th2) {
                c1Var.b(true);
                throw th2;
            }
        }
        gVar.j(15, c1Var).a();
    }

    public final void L(c1 c1Var) {
        Looper looper = c1Var.f15171f;
        if (!looper.getThread().isAlive()) {
            d2.k.f("TAG", "Trying to send message on a dead thread.");
            c1Var.b(false);
        } else {
            this.f15304y.b(looper, null).c(new s1.a(2, this, c1Var));
        }
    }

    public final void N(boolean z10, AtomicBoolean atomicBoolean) {
        if (this.O != z10) {
            this.O = z10;
            if (!z10) {
                for (e1 e1Var : this.f15289a) {
                    if (!r(e1Var) && this.f15290b.remove(e1Var)) {
                        e1Var.reset();
                    }
                }
            }
        }
        if (atomicBoolean != null) {
            synchronized (this) {
                atomicBoolean.set(true);
                notifyAll();
            }
        }
    }

    public final void O(a aVar) {
        this.G.a(1);
        int i10 = aVar.f15308c;
        t2.p pVar = aVar.f15307b;
        List<a1.c> list = aVar.f15306a;
        if (i10 != -1) {
            this.S = new g(new d1(list, pVar), aVar.f15308c, aVar.f15309d);
        }
        a1 a1Var = this.B;
        ArrayList arrayList = a1Var.f15115b;
        a1Var.g(0, arrayList.size());
        m(a1Var.a(arrayList.size(), list, pVar), false);
    }

    public final void P(boolean z10) {
        if (z10 == this.Q) {
            return;
        }
        this.Q = z10;
        if (!z10 && this.F.f15157o) {
            this.f15296p.g(2);
        }
    }

    public final void Q(boolean z10) {
        this.I = z10;
        C();
        if (this.J) {
            q0 q0Var = this.A;
            if (q0Var.f15397i != q0Var.h) {
                H(true);
                l(false);
            }
        }
    }

    public final void R(int i10, int i11, boolean z10, boolean z11) {
        int i12;
        d dVar = this.G;
        if (z11) {
            i12 = 1;
        } else {
            i12 = 0;
        }
        dVar.a(i12);
        d dVar2 = this.G;
        dVar2.f15310a = true;
        dVar2.f15315f = true;
        dVar2.f15316g = i11;
        this.F = this.F.c(i10, z10);
        this.K = false;
        for (n0 n0Var = this.A.h; n0Var != null; n0Var = n0Var.f15369l) {
            for (w2.i iVar : n0Var.f15371n.f33847c) {
                if (iVar != null) {
                    iVar.h(z10);
                }
            }
        }
        if (!X()) {
            b0();
            d0();
            return;
        }
        int i13 = this.F.f15148e;
        d2.g gVar = this.f15296p;
        if (i13 == 3) {
            Z();
            gVar.g(2);
        } else if (i13 == 2) {
            gVar.g(2);
        }
    }

    public final void S(androidx.media3.common.o oVar) {
        this.f15296p.i(16);
        j jVar = this.f15302w;
        jVar.a(oVar);
        androidx.media3.common.o d5 = jVar.d();
        o(d5, d5.f4180a, true, true);
    }

    public final void T(int i10) {
        this.M = i10;
        androidx.media3.common.t tVar = this.F.f15144a;
        q0 q0Var = this.A;
        q0Var.f15395f = i10;
        if (!q0Var.n(tVar)) {
            H(true);
        }
        l(false);
    }

    public final void U(boolean z10) {
        this.N = z10;
        androidx.media3.common.t tVar = this.F.f15144a;
        q0 q0Var = this.A;
        q0Var.f15396g = z10;
        if (!q0Var.n(tVar)) {
            H(true);
        }
        l(false);
    }

    public final void V(t2.p pVar) {
        this.G.a(1);
        a1 a1Var = this.B;
        int size = a1Var.f15115b.size();
        if (pVar.getLength() != size) {
            pVar = pVar.g().e(size);
        }
        a1Var.f15122j = pVar;
        m(a1Var.b(), false);
    }

    public final void W(int i10) {
        b1 b1Var = this.F;
        if (b1Var.f15148e != i10) {
            if (i10 != 2) {
                this.X = -9223372036854775807L;
            }
            this.F = b1Var.f(i10);
        }
    }

    public final boolean X() {
        b1 b1Var = this.F;
        if (b1Var.f15154l && b1Var.f15155m == 0) {
            return true;
        }
        return false;
    }

    public final boolean Y(androidx.media3.common.t tVar, i.b bVar) {
        if (bVar.a() || tVar.p()) {
            return false;
        }
        int i10 = tVar.g(bVar.f156a, this.f15300t).f4215c;
        t.c cVar = this.f15299s;
        tVar.m(i10, cVar);
        if (!cVar.a() || !cVar.f4229q || cVar.f4226f == -9223372036854775807L) {
            return false;
        }
        return true;
    }

    public final void Z() {
        this.K = false;
        j jVar = this.f15302w;
        jVar.f15334f = true;
        j1 j1Var = jVar.f15329a;
        if (!j1Var.f15339b) {
            j1Var.f15341d = j1Var.f15338a.d();
            j1Var.f15339b = true;
        }
        for (e1 e1Var : this.f15289a) {
            if (r(e1Var)) {
                e1Var.start();
            }
        }
    }

    public final void a(a aVar, int i10) {
        this.G.a(1);
        a1 a1Var = this.B;
        if (i10 == -1) {
            i10 = a1Var.f15115b.size();
        }
        m(a1Var.a(i10, aVar.f15306a, aVar.f15307b), false);
    }

    public final void a0(boolean z10, boolean z11) {
        boolean z12;
        if (!z10 && this.O) {
            z12 = false;
        } else {
            z12 = true;
        }
        B(z12, false, true, false);
        this.G.a(z11 ? 1 : 0);
        this.f15294f.h();
        W(1);
    }

    @Override // androidx.media3.exoplayer.source.h.a
    public final void b(androidx.media3.exoplayer.source.h hVar) {
        this.f15296p.j(8, hVar).a();
    }

    public final void b0() {
        j jVar = this.f15302w;
        jVar.f15334f = false;
        j1 j1Var = jVar.f15329a;
        if (j1Var.f15339b) {
            j1Var.b(j1Var.l());
            j1Var.f15339b = false;
        }
        for (e1 e1Var : this.f15289a) {
            if (r(e1Var) && e1Var.getState() == 2) {
                e1Var.stop();
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public final void c(androidx.media3.exoplayer.source.h hVar) {
        this.f15296p.j(9, hVar).a();
    }

    public final void c0() {
        boolean z10;
        n0 n0Var = this.A.f15398j;
        if (!this.L && (n0Var == null || !n0Var.f15359a.f())) {
            z10 = false;
        } else {
            z10 = true;
        }
        boolean z11 = z10;
        b1 b1Var = this.F;
        if (z11 != b1Var.f15150g) {
            this.F = new b1(b1Var.f15144a, b1Var.f15145b, b1Var.f15146c, b1Var.f15147d, b1Var.f15148e, b1Var.f15149f, z11, b1Var.h, b1Var.f15151i, b1Var.f15152j, b1Var.f15153k, b1Var.f15154l, b1Var.f15155m, b1Var.f15156n, b1Var.f15158p, b1Var.f15159q, b1Var.f15160r, b1Var.f15157o);
        }
    }

    public final void d(e1 e1Var) {
        boolean z10;
        if (e1Var.getState() != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return;
        }
        j jVar = this.f15302w;
        if (e1Var == jVar.f15331c) {
            jVar.f15332d = null;
            jVar.f15331c = null;
            jVar.f15333e = true;
        }
        if (e1Var.getState() == 2) {
            e1Var.stop();
        }
        e1Var.f();
        this.R--;
    }

    public final void d0() {
        long j10;
        boolean z10;
        boolean z11;
        i0 i0Var;
        long j11;
        i0 i0Var2;
        i0 i0Var3;
        c cVar;
        long max;
        float f10;
        n0 n0Var = this.A.h;
        if (n0Var == null) {
            return;
        }
        if (n0Var.f15362d) {
            j10 = n0Var.f15359a.p();
        } else {
            j10 = -9223372036854775807L;
        }
        if (j10 != -9223372036854775807L) {
            D(j10);
            if (j10 != this.F.f15160r) {
                b1 b1Var = this.F;
                this.F = p(b1Var.f15145b, j10, b1Var.f15146c, j10, true, 5);
            }
            i0Var = this;
            j11 = -9223372036854775807L;
            i0Var2 = i0Var;
        } else {
            j jVar = this.f15302w;
            if (n0Var != this.A.f15397i) {
                z10 = true;
            } else {
                z10 = false;
            }
            e1 e1Var = jVar.f15331c;
            if (e1Var != null && !e1Var.c() && (jVar.f15331c.b() || (!z10 && !jVar.f15331c.h()))) {
                z11 = false;
            } else {
                z11 = true;
            }
            j1 j1Var = jVar.f15329a;
            if (z11) {
                jVar.f15333e = true;
                if (jVar.f15334f && !j1Var.f15339b) {
                    j1Var.f15341d = j1Var.f15338a.d();
                    j1Var.f15339b = true;
                }
            } else {
                m0 m0Var = jVar.f15332d;
                m0Var.getClass();
                long l10 = m0Var.l();
                if (jVar.f15333e) {
                    if (l10 < j1Var.l()) {
                        if (j1Var.f15339b) {
                            j1Var.b(j1Var.l());
                            j1Var.f15339b = false;
                        }
                    } else {
                        jVar.f15333e = false;
                        if (jVar.f15334f && !j1Var.f15339b) {
                            j1Var.f15341d = j1Var.f15338a.d();
                            j1Var.f15339b = true;
                        }
                    }
                }
                j1Var.b(l10);
                androidx.media3.common.o d5 = m0Var.d();
                if (!d5.equals(j1Var.f15342e)) {
                    j1Var.a(d5);
                    ((i0) jVar.f15330b).f15296p.j(16, d5).a();
                }
            }
            long l11 = jVar.l();
            this.T = l11;
            long j12 = l11 - n0Var.f15372o;
            long j13 = this.F.f15160r;
            if (!this.f15303x.isEmpty() && !this.F.f15145b.a()) {
                if (this.V) {
                    j13--;
                    this.V = false;
                }
                b1 b1Var2 = this.F;
                int b9 = b1Var2.f15144a.b(b1Var2.f15145b.f156a);
                int min = Math.min(this.U, this.f15303x.size());
                c cVar2 = null;
                if (min > 0) {
                    cVar = this.f15303x.get(min - 1);
                    i0Var3 = this;
                    i0Var = i0Var3;
                    j11 = -9223372036854775807L;
                    i0Var2 = i0Var;
                } else {
                    j11 = -9223372036854775807L;
                    i0Var2 = this;
                    i0Var = this;
                    i0Var3 = this;
                    cVar = null;
                }
                while (cVar != null) {
                    cVar.getClass();
                    if (b9 >= 0) {
                        if (b9 != 0) {
                            break;
                        }
                        cVar.getClass();
                        if (0 <= j13) {
                            break;
                        }
                    }
                    min--;
                    if (min <= 0) {
                        j11 = j11;
                        i0Var2 = i0Var2;
                        i0Var = i0Var;
                        i0Var3 = i0Var3;
                        cVar = null;
                    } else {
                        cVar = i0Var3.f15303x.get(min - 1);
                    }
                }
                if (min < i0Var3.f15303x.size()) {
                    cVar2 = i0Var3.f15303x.get(min);
                }
                if (cVar2 != null) {
                    cVar2.getClass();
                }
                if (cVar2 != null) {
                    cVar2.getClass();
                }
                i0Var3.U = min;
            } else {
                i0Var = this;
                j11 = -9223372036854775807L;
                i0Var2 = i0Var;
            }
            i0Var.F.f15160r = j12;
        }
        i0Var.F.f15158p = i0Var.A.f15398j.d();
        b1 b1Var3 = i0Var.F;
        long j14 = i0Var2.F.f15158p;
        n0 n0Var2 = i0Var2.A.f15398j;
        long j15 = 0;
        if (n0Var2 == null) {
            max = 0;
        } else {
            max = Math.max(0L, j14 - (i0Var2.T - n0Var2.f15372o));
        }
        b1Var3.f15159q = max;
        b1 b1Var4 = i0Var.F;
        if (b1Var4.f15154l && b1Var4.f15148e == 3 && i0Var.Y(b1Var4.f15144a, b1Var4.f15145b)) {
            b1 b1Var5 = i0Var.F;
            if (b1Var5.f15156n.f4180a == 1.0f) {
                k0 k0Var = i0Var.C;
                long g4 = i0Var.g(b1Var5.f15144a, b1Var5.f15145b.f156a, b1Var5.f15160r);
                long j16 = i0Var2.F.f15158p;
                n0 n0Var3 = i0Var2.A.f15398j;
                if (n0Var3 != null) {
                    j15 = Math.max(0L, j16 - (i0Var2.T - n0Var3.f15372o));
                }
                h hVar = (h) k0Var;
                if (hVar.f15267d == j11) {
                    f10 = 1.0f;
                } else {
                    long j17 = g4 - j15;
                    if (hVar.f15276n == j11) {
                        hVar.f15276n = j17;
                        hVar.f15277o = 0L;
                    } else {
                        float f11 = 1.0f - hVar.f15266c;
                        hVar.f15276n = Math.max(j17, (((float) j17) * f11) + (((float) r6) * r0));
                        hVar.f15277o = (f11 * ((float) Math.abs(j17 - r14))) + (((float) hVar.f15277o) * r0);
                    }
                    if (hVar.f15275m != j11 && SystemClock.elapsedRealtime() - hVar.f15275m < 1000) {
                        f10 = hVar.f15274l;
                    } else {
                        hVar.f15275m = SystemClock.elapsedRealtime();
                        long j18 = (hVar.f15277o * 3) + hVar.f15276n;
                        if (hVar.f15271i > j18) {
                            float K = (float) d2.y.K(1000L);
                            long[] jArr = {j18, hVar.f15269f, hVar.f15271i - (((hVar.f15274l - 1.0f) * K) + ((hVar.f15272j - 1.0f) * K))};
                            long j19 = j18;
                            for (int i10 = 1; i10 < 3; i10++) {
                                long j20 = jArr[i10];
                                if (j20 > j19) {
                                    j19 = j20;
                                }
                            }
                            hVar.f15271i = j19;
                        } else {
                            long i11 = d2.y.i(g4 - (Math.max(0.0f, hVar.f15274l - 1.0f) / 1.0E-7f), hVar.f15271i, j18);
                            hVar.f15271i = i11;
                            long j21 = hVar.h;
                            if (j21 != j11 && i11 > j21) {
                                hVar.f15271i = j21;
                            }
                        }
                        long j22 = g4 - hVar.f15271i;
                        if (Math.abs(j22) < hVar.f15264a) {
                            hVar.f15274l = 1.0f;
                        } else {
                            hVar.f15274l = d2.y.g((1.0E-7f * ((float) j22)) + 1.0f, hVar.f15273k, hVar.f15272j);
                        }
                        f10 = hVar.f15274l;
                    }
                }
                if (i0Var.f15302w.d().f4180a != f10) {
                    androidx.media3.common.o oVar = new androidx.media3.common.o(f10, i0Var.F.f15156n.f4181b);
                    i0Var.f15296p.i(16);
                    i0Var.f15302w.a(oVar);
                    i0Var.o(i0Var.F.f15156n, i0Var.f15302w.d().f4180a, false, false);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0077, code lost:
    
        if (r0.f15399k < 100) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:440:0x0532, code lost:
    
        if (r5.f(r28, r60.f15302w.d().f4180a, r60.K, r32) != false) goto L346;
     */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x031a  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x039d A[EDGE_INSN: B:236:0x039d->B:237:0x039d BREAK  A[LOOP:6: B:207:0x0311->B:233:0x0373], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:328:0x05f7  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:341:0x0644  */
    /* JADX WARN: Removed duplicated region for block: B:359:0x05ff  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e() {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        int i10;
        long j10;
        boolean z16;
        boolean z17;
        boolean z18;
        long max;
        boolean z19;
        boolean z20;
        boolean z21;
        b1 b1Var;
        int i11;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        n0 n0Var;
        n0 n0Var2;
        boolean z27;
        boolean z28;
        boolean X;
        boolean z29;
        boolean z30;
        n0 n0Var3;
        n0 n0Var4;
        e1[] e1VarArr;
        boolean z31;
        int i12;
        long j11;
        boolean z32;
        boolean z33;
        boolean z34;
        boolean z35;
        o0 c10;
        long j12;
        boolean z36;
        boolean z37;
        long a10 = this.f15304y.a();
        this.f15296p.i(2);
        if (!this.F.f15144a.p() && this.B.f15123k) {
            q0 q0Var = this.A;
            long j13 = this.T;
            n0 n0Var5 = q0Var.f15398j;
            if (n0Var5 != null) {
                if (n0Var5.f15369l == null) {
                    z37 = true;
                } else {
                    z37 = false;
                }
                ac.g.i(z37);
                if (n0Var5.f15362d) {
                    n0Var5.f15359a.h(j13 - n0Var5.f15372o);
                }
            }
            q0 q0Var2 = this.A;
            n0 n0Var6 = q0Var2.f15398j;
            if (n0Var6 != null) {
                if (!n0Var6.f15364f.f15382i) {
                    if (n0Var6.f15362d && (!n0Var6.f15363e || n0Var6.f15359a.g() == Long.MIN_VALUE)) {
                        z36 = true;
                    } else {
                        z36 = false;
                    }
                    if (z36) {
                        if (q0Var2.f15398j.f15364f.f15379e != -9223372036854775807L) {
                        }
                    }
                }
                z25 = false;
                if (z25) {
                    q0 q0Var3 = this.A;
                    long j14 = this.T;
                    b1 b1Var2 = this.F;
                    n0 n0Var7 = q0Var3.f15398j;
                    if (n0Var7 == null) {
                        c10 = q0Var3.d(b1Var2.f15144a, b1Var2.f15145b, b1Var2.f15146c, b1Var2.f15160r);
                    } else {
                        c10 = q0Var3.c(b1Var2.f15144a, n0Var7, j14);
                    }
                    if (c10 != null) {
                        q0 q0Var4 = this.A;
                        f1[] f1VarArr = this.f15291c;
                        w2.n nVar = this.f15292d;
                        x2.e g4 = this.f15294f.g();
                        a1 a1Var = this.B;
                        w2.o oVar = this.f15293e;
                        n0 n0Var8 = q0Var4.f15398j;
                        if (n0Var8 == null) {
                            j12 = 1000000000000L;
                        } else {
                            j12 = (n0Var8.f15372o + n0Var8.f15364f.f15379e) - c10.f15376b;
                        }
                        n0 n0Var9 = new n0(f1VarArr, j12, nVar, g4, a1Var, c10, oVar);
                        n0 n0Var10 = q0Var4.f15398j;
                        if (n0Var10 != null) {
                            if (n0Var9 != n0Var10.f15369l) {
                                n0Var10.b();
                                n0Var10.f15369l = n0Var9;
                                n0Var10.c();
                            }
                        } else {
                            q0Var4.h = n0Var9;
                            q0Var4.f15397i = n0Var9;
                        }
                        q0Var4.f15400l = null;
                        q0Var4.f15398j = n0Var9;
                        z26 = true;
                        q0Var4.f15399k++;
                        q0Var4.j();
                        n0Var9.f15359a.q(this, c10.f15376b);
                        if (this.A.h == n0Var9) {
                            D(c10.f15376b);
                        }
                        l(false);
                        if (this.L) {
                            this.L = q();
                            c0();
                        } else {
                            t();
                        }
                        q0 q0Var5 = this.A;
                        n0Var = q0Var5.f15397i;
                        if (n0Var != null) {
                            n0 n0Var11 = n0Var.f15369l;
                            e1[] e1VarArr2 = this.f15289a;
                            if (n0Var11 != null && !this.J) {
                                if (n0Var.f15362d) {
                                    for (int i13 = 0; i13 < e1VarArr2.length; i13++) {
                                        e1 e1Var = e1VarArr2[i13];
                                        t2.o oVar2 = n0Var.f15361c[i13];
                                        if (e1Var.s() == oVar2) {
                                            if (oVar2 != null && !e1Var.h()) {
                                                n0 n0Var12 = n0Var.f15369l;
                                                if (n0Var.f15364f.f15380f && n0Var12.f15362d && ((e1Var instanceof v2.d) || (e1Var instanceof q2.c) || e1Var.u() >= n0Var12.e())) {
                                                    z35 = z26;
                                                } else {
                                                    z35 = false;
                                                }
                                                if (!z35) {
                                                }
                                            }
                                        }
                                    }
                                    z32 = z26;
                                    if (z32) {
                                        n0 n0Var13 = n0Var.f15369l;
                                        if (n0Var13.f15362d || this.T >= n0Var13.e()) {
                                            w2.o oVar3 = n0Var.f15371n;
                                            n0 n0Var14 = q0Var5.f15397i;
                                            if (n0Var14 != null && n0Var14.f15369l != null) {
                                                z33 = z26;
                                            } else {
                                                z33 = false;
                                            }
                                            ac.g.i(z33);
                                            q0Var5.f15397i = q0Var5.f15397i.f15369l;
                                            q0Var5.j();
                                            n0 n0Var15 = q0Var5.f15397i;
                                            w2.o oVar4 = n0Var15.f15371n;
                                            androidx.media3.common.t tVar = this.F.f15144a;
                                            e0(tVar, n0Var15.f15364f.f15375a, tVar, n0Var.f15364f.f15375a, -9223372036854775807L, false);
                                            if (n0Var15.f15362d && n0Var15.f15359a.p() != -9223372036854775807L) {
                                                long e10 = n0Var15.e();
                                                for (e1 e1Var2 : e1VarArr2) {
                                                    if (e1Var2.s() != null) {
                                                        M(e1Var2, e10);
                                                    }
                                                }
                                            } else {
                                                for (int i14 = 0; i14 < e1VarArr2.length; i14++) {
                                                    boolean b9 = oVar3.b(i14);
                                                    boolean b10 = oVar4.b(i14);
                                                    if (b9 && !e1VarArr2[i14].w()) {
                                                        if (((h2.e) this.f15291c[i14]).f15230a == -2) {
                                                            z34 = true;
                                                        } else {
                                                            z34 = false;
                                                        }
                                                        g1 g1Var = oVar3.f33846b[i14];
                                                        g1 g1Var2 = oVar4.f33846b[i14];
                                                        if (!b10 || !g1Var2.equals(g1Var) || z34) {
                                                            M(e1VarArr2[i14], n0Var15.e());
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                                z32 = false;
                                if (z32) {
                                }
                            } else if (n0Var.f15364f.f15382i || this.J) {
                                for (int i15 = 0; i15 < e1VarArr2.length; i15++) {
                                    e1 e1Var3 = e1VarArr2[i15];
                                    t2.o oVar5 = n0Var.f15361c[i15];
                                    if (oVar5 != null && e1Var3.s() == oVar5 && e1Var3.h()) {
                                        long j15 = n0Var.f15364f.f15379e;
                                        if (j15 != -9223372036854775807L && j15 != Long.MIN_VALUE) {
                                            j11 = j15 + n0Var.f15372o;
                                        } else {
                                            j11 = -9223372036854775807L;
                                        }
                                        M(e1Var3, j11);
                                    }
                                }
                            }
                        }
                        q0 q0Var6 = this.A;
                        n0Var2 = q0Var6.f15397i;
                        if (n0Var2 == null && q0Var6.h != n0Var2 && !n0Var2.f15365g) {
                            w2.o oVar6 = n0Var2.f15371n;
                            boolean z38 = false;
                            int i16 = 0;
                            while (true) {
                                e1VarArr = this.f15289a;
                                if (i16 >= e1VarArr.length) {
                                    break;
                                }
                                e1 e1Var4 = e1VarArr[i16];
                                if (r(e1Var4)) {
                                    t2.o s10 = e1Var4.s();
                                    t2.o[] oVarArr = n0Var2.f15361c;
                                    if (s10 != oVarArr[i16]) {
                                        z31 = true;
                                    } else {
                                        z31 = false;
                                    }
                                    if (!oVar6.b(i16) || z31) {
                                        if (!e1Var4.w()) {
                                            w2.i iVar = oVar6.f33847c[i16];
                                            if (iVar != null) {
                                                i12 = iVar.length();
                                            } else {
                                                i12 = 0;
                                            }
                                            androidx.media3.common.i[] iVarArr = new androidx.media3.common.i[i12];
                                            for (int i17 = 0; i17 < i12; i17++) {
                                                iVarArr[i17] = iVar.i(i17);
                                            }
                                            e1Var4.g(iVarArr, oVarArr[i16], n0Var2.e(), n0Var2.f15372o);
                                        } else if (e1Var4.c()) {
                                            d(e1Var4);
                                        } else {
                                            z38 = true;
                                        }
                                    }
                                }
                                i16++;
                            }
                            z27 = true;
                            if (!z38) {
                                f(new boolean[e1VarArr.length]);
                            }
                        } else {
                            z27 = true;
                        }
                        z28 = false;
                        while (true) {
                            X = X();
                            q0 q0Var7 = this.A;
                            if (X && !this.J && (n0Var3 = q0Var7.h) != null && (n0Var4 = n0Var3.f15369l) != null && this.T >= n0Var4.e() && n0Var4.f15365g) {
                                z29 = z27;
                            } else {
                                z29 = false;
                            }
                            if (z29) {
                                break;
                            }
                            if (z28) {
                                u();
                            }
                            n0 a11 = q0Var7.a();
                            a11.getClass();
                            if (this.F.f15145b.f156a.equals(a11.f15364f.f15375a.f156a)) {
                                i.b bVar = this.F.f15145b;
                                if (bVar.f157b == -1) {
                                    i.b bVar2 = a11.f15364f.f15375a;
                                    if (bVar2.f157b == -1 && bVar.f160e != bVar2.f160e) {
                                        z30 = z27;
                                        o0 o0Var = a11.f15364f;
                                        i.b bVar3 = o0Var.f15375a;
                                        long j16 = o0Var.f15376b;
                                        this.F = p(bVar3, j16, o0Var.f15377c, j16, !z30, 0);
                                        C();
                                        d0();
                                        z28 = z27;
                                        z27 = z28;
                                    }
                                }
                            }
                            z30 = false;
                            o0 o0Var2 = a11.f15364f;
                            i.b bVar32 = o0Var2.f15375a;
                            long j162 = o0Var2.f15376b;
                            this.F = p(bVar32, j162, o0Var2.f15377c, j162, !z30, 0);
                            C();
                            d0();
                            z28 = z27;
                            z27 = z28;
                        }
                        z10 = z27;
                    }
                }
                z26 = true;
                if (this.L) {
                }
                q0 q0Var52 = this.A;
                n0Var = q0Var52.f15397i;
                if (n0Var != null) {
                }
                q0 q0Var62 = this.A;
                n0Var2 = q0Var62.f15397i;
                if (n0Var2 == null) {
                }
                z27 = true;
                z28 = false;
                while (true) {
                    X = X();
                    q0 q0Var72 = this.A;
                    if (X) {
                        z29 = z27;
                        if (z29) {
                        }
                    }
                    z29 = false;
                    if (z29) {
                    }
                    o0 o0Var22 = a11.f15364f;
                    i.b bVar322 = o0Var22.f15375a;
                    long j1622 = o0Var22.f15376b;
                    this.F = p(bVar322, j1622, o0Var22.f15377c, j1622, !z30, 0);
                    C();
                    d0();
                    z28 = z27;
                    z27 = z28;
                }
                z10 = z27;
            }
            z25 = true;
            if (z25) {
            }
            z26 = true;
            if (this.L) {
            }
            q0 q0Var522 = this.A;
            n0Var = q0Var522.f15397i;
            if (n0Var != null) {
            }
            q0 q0Var622 = this.A;
            n0Var2 = q0Var622.f15397i;
            if (n0Var2 == null) {
            }
            z27 = true;
            z28 = false;
            while (true) {
                X = X();
                q0 q0Var722 = this.A;
                if (X) {
                }
                z29 = false;
                if (z29) {
                }
                o0 o0Var222 = a11.f15364f;
                i.b bVar3222 = o0Var222.f15375a;
                long j16222 = o0Var222.f15376b;
                this.F = p(bVar3222, j16222, o0Var222.f15377c, j16222, !z30, 0);
                C();
                d0();
                z28 = z27;
                z27 = z28;
            }
            z10 = z27;
        } else {
            z10 = true;
        }
        int i18 = this.F.f15148e;
        if (i18 != z10 && i18 != 4) {
            n0 n0Var16 = this.A.h;
            if (n0Var16 == null) {
                this.f15296p.f(a10 + 10);
                return;
            }
            mp.t.c("doSomeWork");
            d0();
            if (n0Var16.f15362d) {
                long elapsedRealtime = SystemClock.elapsedRealtime() * 1000;
                n0Var16.f15359a.u(this.F.f15160r - this.u, this.f15301v);
                z11 = z10;
                z12 = z11;
                int i19 = 0;
                while (true) {
                    e1[] e1VarArr3 = this.f15289a;
                    if (i19 >= e1VarArr3.length) {
                        break;
                    }
                    e1 e1Var5 = e1VarArr3[i19];
                    if (r(e1Var5)) {
                        e1Var5.q(this.T, elapsedRealtime);
                        if (z12 && e1Var5.c()) {
                            z12 = z10;
                        } else {
                            z12 = false;
                        }
                        if (n0Var16.f15361c[i19] != e1Var5.s()) {
                            z22 = z10;
                        } else {
                            z22 = false;
                        }
                        if (!z22 && e1Var5.h()) {
                            z23 = z10;
                        } else {
                            z23 = false;
                        }
                        if (!z22 && !z23 && !e1Var5.b() && !e1Var5.c()) {
                            z24 = false;
                        } else {
                            z24 = z10;
                        }
                        if (z11 && z24) {
                            z11 = z10;
                        } else {
                            z11 = false;
                        }
                        if (!z24) {
                            e1Var5.t();
                        }
                    }
                    i19++;
                }
            } else {
                n0Var16.f15359a.m();
                z11 = z10;
                z12 = z11;
            }
            long j17 = n0Var16.f15364f.f15379e;
            if (z12 && n0Var16.f15362d && (j17 == -9223372036854775807L || j17 <= this.F.f15160r)) {
                z13 = z10;
            } else {
                z13 = false;
            }
            if (z13 && this.J) {
                z14 = false;
                this.J = false;
                R(this.F.f15155m, 5, false, false);
            } else {
                z14 = false;
            }
            if (z13 && n0Var16.f15364f.f15382i) {
                W(4);
                b0();
            } else {
                b1 b1Var3 = this.F;
                if (b1Var3.f15148e == 2) {
                    if (this.R == 0) {
                        z19 = s();
                        z15 = z11;
                    } else {
                        if (!z11) {
                            z15 = z11;
                        } else {
                            if (b1Var3.f15150g) {
                                androidx.media3.common.t tVar2 = b1Var3.f15144a;
                                q0 q0Var8 = this.A;
                                if (Y(tVar2, q0Var8.h.f15364f.f15375a)) {
                                    j10 = ((h) this.C).f15271i;
                                } else {
                                    j10 = -9223372036854775807L;
                                }
                                n0 n0Var17 = q0Var8.f15398j;
                                if (n0Var17.f15362d && (!n0Var17.f15363e || n0Var17.f15359a.g() == Long.MIN_VALUE)) {
                                    z16 = z10;
                                } else {
                                    z16 = z14;
                                }
                                if (z16 && n0Var17.f15364f.f15382i) {
                                    z17 = z10;
                                } else {
                                    z17 = z14;
                                }
                                if (n0Var17.f15364f.f15375a.a() && !n0Var17.f15362d) {
                                    z18 = z10;
                                } else {
                                    z18 = z14;
                                }
                                if (!z17 && !z18) {
                                    l0 l0Var = this.f15294f;
                                    long j18 = this.F.f15158p;
                                    n0 n0Var18 = this.A.f15398j;
                                    if (n0Var18 == null) {
                                        z15 = z11;
                                        max = 0;
                                    } else {
                                        z15 = z11;
                                        max = Math.max(0L, j18 - (this.T - n0Var18.f15372o));
                                    }
                                }
                            }
                            z15 = z11;
                            z19 = z10;
                        }
                        z19 = false;
                    }
                    i10 = 3;
                    if (z19) {
                        W(3);
                        this.W = null;
                        if (X()) {
                            Z();
                        }
                    }
                } else {
                    z15 = z11;
                    i10 = 3;
                }
                if (this.F.f15148e == i10 && (this.R != 0 ? !z15 : !s())) {
                    this.K = X();
                    W(2);
                    if (this.K) {
                        for (n0 n0Var19 = this.A.h; n0Var19 != null; n0Var19 = n0Var19.f15369l) {
                            for (w2.i iVar2 : n0Var19.f15371n.f33847c) {
                                if (iVar2 != null) {
                                    iVar2.t();
                                }
                            }
                        }
                        h hVar = (h) this.C;
                        long j19 = hVar.f15271i;
                        if (j19 != -9223372036854775807L) {
                            long j20 = j19 + hVar.f15265b;
                            hVar.f15271i = j20;
                            long j21 = hVar.h;
                            if (j21 != -9223372036854775807L && j20 > j21) {
                                hVar.f15271i = j21;
                            }
                            hVar.f15275m = -9223372036854775807L;
                        }
                    }
                    b0();
                }
            }
            if (this.F.f15148e == 2) {
                int i20 = 0;
                while (true) {
                    e1[] e1VarArr4 = this.f15289a;
                    if (i20 >= e1VarArr4.length) {
                        break;
                    }
                    if (r(e1VarArr4[i20]) && this.f15289a[i20].s() == n0Var16.f15361c[i20]) {
                        this.f15289a[i20].t();
                    }
                    i20++;
                }
                b1 b1Var4 = this.F;
                if (!b1Var4.f15150g && b1Var4.f15159q < 500000 && q()) {
                    z20 = z10;
                    if (z20) {
                        this.X = -9223372036854775807L;
                    } else if (this.X == -9223372036854775807L) {
                        this.X = this.f15304y.d();
                    } else if (this.f15304y.d() - this.X >= 4000) {
                        throw new IllegalStateException("Playback stuck buffering and not loading");
                    }
                    if (!X() && this.F.f15148e == 3) {
                        z21 = z10;
                    } else {
                        z21 = false;
                    }
                    if (this.Q || !this.P || !z21) {
                        z10 = false;
                    }
                    b1Var = this.F;
                    if (b1Var.f15157o != z10) {
                        this.F = new b1(b1Var.f15144a, b1Var.f15145b, b1Var.f15146c, b1Var.f15147d, b1Var.f15148e, b1Var.f15149f, b1Var.f15150g, b1Var.h, b1Var.f15151i, b1Var.f15152j, b1Var.f15153k, b1Var.f15154l, b1Var.f15155m, b1Var.f15156n, b1Var.f15158p, b1Var.f15159q, b1Var.f15160r, z10);
                    }
                    this.P = false;
                    if (!z10 && (i11 = this.F.f15148e) != 4) {
                        if (z21 && i11 != 2) {
                            if (i11 == 3 && this.R != 0) {
                                this.f15296p.f(a10 + 1000);
                            }
                        } else {
                            this.f15296p.f(a10 + 10);
                        }
                    }
                    mp.t.o();
                }
            }
            z20 = false;
            if (z20) {
            }
            if (!X()) {
            }
            z21 = false;
            if (this.Q) {
            }
            z10 = false;
            b1Var = this.F;
            if (b1Var.f15157o != z10) {
            }
            this.P = false;
            if (!z10) {
                if (z21) {
                }
                this.f15296p.f(a10 + 10);
            }
            mp.t.o();
        }
    }

    public final void e0(androidx.media3.common.t tVar, i.b bVar, androidx.media3.common.t tVar2, i.b bVar2, long j10, boolean z10) {
        Object obj;
        androidx.media3.common.o oVar;
        if (!Y(tVar, bVar)) {
            if (bVar.a()) {
                oVar = androidx.media3.common.o.f4179d;
            } else {
                oVar = this.F.f15156n;
            }
            j jVar = this.f15302w;
            if (!jVar.d().equals(oVar)) {
                this.f15296p.i(16);
                jVar.a(oVar);
                o(this.F.f15156n, oVar.f4180a, false, false);
                return;
            }
            return;
        }
        Object obj2 = bVar.f156a;
        t.b bVar3 = this.f15300t;
        int i10 = tVar.g(obj2, bVar3).f4215c;
        t.c cVar = this.f15299s;
        tVar.m(i10, cVar);
        k.e eVar = cVar.f4231s;
        h hVar = (h) this.C;
        hVar.getClass();
        hVar.f15267d = d2.y.K(eVar.f4069a);
        hVar.f15270g = d2.y.K(eVar.f4070b);
        hVar.h = d2.y.K(eVar.f4071c);
        float f10 = eVar.f4072d;
        if (f10 == -3.4028235E38f) {
            f10 = 0.97f;
        }
        hVar.f15273k = f10;
        float f11 = eVar.f4073e;
        if (f11 == -3.4028235E38f) {
            f11 = 1.03f;
        }
        hVar.f15272j = f11;
        if (f10 == 1.0f && f11 == 1.0f) {
            hVar.f15267d = -9223372036854775807L;
        }
        hVar.a();
        if (j10 != -9223372036854775807L) {
            hVar.f15268e = g(tVar, obj2, j10);
            hVar.a();
            return;
        }
        Object obj3 = cVar.f4221a;
        if (!tVar2.p()) {
            obj = tVar2.m(tVar2.g(bVar2.f156a, bVar3).f4215c, cVar).f4221a;
        } else {
            obj = null;
        }
        if (!d2.y.a(obj, obj3) || z10) {
            hVar.f15268e = -9223372036854775807L;
            hVar.a();
        }
    }

    public final void f(boolean[] zArr) {
        e1[] e1VarArr;
        Set<e1> set;
        e1[] e1VarArr2;
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        m0 m0Var;
        q0 q0Var = this.A;
        n0 n0Var = q0Var.f15397i;
        w2.o oVar = n0Var.f15371n;
        int i11 = 0;
        while (true) {
            e1VarArr = this.f15289a;
            int length = e1VarArr.length;
            set = this.f15290b;
            if (i11 >= length) {
                break;
            }
            if (!oVar.b(i11) && set.remove(e1VarArr[i11])) {
                e1VarArr[i11].reset();
            }
            i11++;
        }
        int i12 = 0;
        while (i12 < e1VarArr.length) {
            if (oVar.b(i12)) {
                boolean z13 = zArr[i12];
                e1 e1Var = e1VarArr[i12];
                if (!r(e1Var)) {
                    n0 n0Var2 = q0Var.f15397i;
                    if (n0Var2 == q0Var.h) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    w2.o oVar2 = n0Var2.f15371n;
                    g1 g1Var = oVar2.f33846b[i12];
                    w2.i iVar = oVar2.f33847c[i12];
                    if (iVar != null) {
                        i10 = iVar.length();
                    } else {
                        i10 = 0;
                    }
                    androidx.media3.common.i[] iVarArr = new androidx.media3.common.i[i10];
                    for (int i13 = 0; i13 < i10; i13++) {
                        iVarArr[i13] = iVar.i(i13);
                    }
                    if (X() && this.F.f15148e == 3) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z13 && z11) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    this.R++;
                    set.add(e1Var);
                    e1VarArr2 = e1VarArr;
                    e1Var.o(g1Var, iVarArr, n0Var2.f15361c[i12], this.T, z12, z10, n0Var2.e(), n0Var2.f15372o);
                    e1Var.r(11, new h0(this));
                    j jVar = this.f15302w;
                    jVar.getClass();
                    m0 x10 = e1Var.x();
                    if (x10 != null && x10 != (m0Var = jVar.f15332d)) {
                        if (m0Var == null) {
                            jVar.f15332d = x10;
                            jVar.f15331c = e1Var;
                            x10.a(jVar.f15329a.f15342e);
                        } else {
                            throw new ExoPlaybackException(2, CloseCodes.NORMAL_CLOSURE, new IllegalStateException("Multiple renderer media clocks enabled."));
                        }
                    }
                    if (z11) {
                        e1Var.start();
                    }
                    i12++;
                    e1VarArr = e1VarArr2;
                }
            }
            e1VarArr2 = e1VarArr;
            i12++;
            e1VarArr = e1VarArr2;
        }
        n0Var.f15365g = true;
    }

    public final synchronized void f0(q qVar, long j10) {
        long d5 = this.f15304y.d() + j10;
        boolean z10 = false;
        while (!((Boolean) qVar.get()).booleanValue() && j10 > 0) {
            try {
                this.f15304y.c();
                wait(j10);
            } catch (InterruptedException unused) {
                z10 = true;
            }
            j10 = d5 - this.f15304y.d();
        }
        if (z10) {
            Thread.currentThread().interrupt();
        }
    }

    public final long g(androidx.media3.common.t tVar, Object obj, long j10) {
        t.b bVar = this.f15300t;
        int i10 = tVar.g(obj, bVar).f4215c;
        t.c cVar = this.f15299s;
        tVar.m(i10, cVar);
        if (cVar.f4226f == -9223372036854775807L || !cVar.a() || !cVar.f4229q) {
            return -9223372036854775807L;
        }
        return d2.y.K(d2.y.u(cVar.f4227i) - cVar.f4226f) - (j10 + bVar.f4217e);
    }

    public final long h() {
        n0 n0Var = this.A.f15397i;
        if (n0Var == null) {
            return 0L;
        }
        long j10 = n0Var.f15372o;
        if (!n0Var.f15362d) {
            return j10;
        }
        int i10 = 0;
        while (true) {
            e1[] e1VarArr = this.f15289a;
            if (i10 < e1VarArr.length) {
                if (r(e1VarArr[i10]) && e1VarArr[i10].s() == n0Var.f15361c[i10]) {
                    long u = e1VarArr[i10].u();
                    if (u == Long.MIN_VALUE) {
                        return Long.MIN_VALUE;
                    }
                    j10 = Math.max(u, j10);
                }
                i10++;
            } else {
                return j10;
            }
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        n0 n0Var;
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int i11 = CloseCodes.NORMAL_CLOSURE;
        try {
            switch (message.what) {
                case 0:
                    x();
                    break;
                case 1:
                    if (message.arg1 != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    R(message.arg2, 1, z10, true);
                    break;
                case 2:
                    e();
                    break;
                case 3:
                    I((g) message.obj);
                    break;
                case 4:
                    S((androidx.media3.common.o) message.obj);
                    break;
                case 5:
                    this.E = (i1) message.obj;
                    break;
                case 6:
                    a0(false, true);
                    break;
                case 7:
                    y();
                    return true;
                case 8:
                    n((androidx.media3.exoplayer.source.h) message.obj);
                    break;
                case 9:
                    j((androidx.media3.exoplayer.source.h) message.obj);
                    break;
                case 10:
                    A();
                    break;
                case 11:
                    T(message.arg1);
                    break;
                case 12:
                    if (message.arg1 != 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    U(z11);
                    break;
                case 13:
                    if (message.arg1 != 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    N(z12, (AtomicBoolean) message.obj);
                    break;
                case 14:
                    c1 c1Var = (c1) message.obj;
                    c1Var.getClass();
                    K(c1Var);
                    break;
                case 15:
                    L((c1) message.obj);
                    break;
                case 16:
                    androidx.media3.common.o oVar = (androidx.media3.common.o) message.obj;
                    o(oVar, oVar.f4180a, true, false);
                    break;
                case 17:
                    O((a) message.obj);
                    break;
                case 18:
                    a((a) message.obj, message.arg1);
                    break;
                case 19:
                    w((b) message.obj);
                    break;
                case 20:
                    z(message.arg1, message.arg2, (t2.p) message.obj);
                    break;
                case 21:
                    V((t2.p) message.obj);
                    break;
                case 22:
                    v();
                    break;
                case 23:
                    if (message.arg1 != 0) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                    Q(z13);
                    break;
                case 24:
                    if (message.arg1 == 1) {
                        z14 = true;
                    } else {
                        z14 = false;
                    }
                    P(z14);
                    break;
                case 25:
                    H(true);
                    break;
                default:
                    return false;
            }
        } catch (ParserException e10) {
            boolean z15 = e10.f3868a;
            int i12 = e10.f3869b;
            if (i12 == 1) {
                if (z15) {
                    i10 = 3001;
                } else {
                    i10 = 3003;
                }
            } else {
                if (i12 == 4) {
                    if (z15) {
                        i10 = 3002;
                    } else {
                        i10 = 3004;
                    }
                }
                k(e10, i11);
            }
            i11 = i10;
            k(e10, i11);
        } catch (DataSourceException e11) {
            k(e11, e11.f4336a);
        } catch (ExoPlaybackException e12) {
            e = e12;
            if (e.f4396c == 1 && (n0Var = this.A.f15397i) != null) {
                e = e.a(n0Var.f15364f.f15375a);
            }
            if (e.f4402q && this.W == null) {
                d2.k.g("ExoPlayerImplInternal", "Recoverable renderer error", e);
                this.W = e;
                d2.g gVar = this.f15296p;
                gVar.h(gVar.j(25, e));
            } else {
                ExoPlaybackException exoPlaybackException = this.W;
                if (exoPlaybackException != null) {
                    exoPlaybackException.addSuppressed(e);
                    e = this.W;
                }
                d2.k.d("ExoPlayerImplInternal", "Playback error", e);
                a0(true, false);
                this.F = this.F.d(e);
            }
        } catch (DrmSession.DrmSessionException e13) {
            k(e13, e13.f4648a);
        } catch (BehindLiveWindowException e14) {
            k(e14, CloseCodes.PROTOCOL_ERROR);
        } catch (IOException e15) {
            k(e15, 2000);
        } catch (RuntimeException e16) {
            if ((e16 instanceof IllegalStateException) || (e16 instanceof IllegalArgumentException)) {
                i11 = 1004;
            }
            ExoPlaybackException exoPlaybackException2 = new ExoPlaybackException(2, i11, e16);
            d2.k.d("ExoPlayerImplInternal", "Playback error", exoPlaybackException2);
            a0(true, false);
            this.F = this.F.d(exoPlaybackException2);
        }
        u();
        return true;
    }

    public final Pair<i.b, Long> i(androidx.media3.common.t tVar) {
        long j10 = 0;
        if (tVar.p()) {
            return Pair.create(b1.f15143s, 0L);
        }
        Pair<Object, Long> i10 = tVar.i(this.f15299s, this.f15300t, tVar.a(this.N), -9223372036854775807L);
        i.b m4 = this.A.m(tVar, i10.first, 0L);
        long longValue = ((Long) i10.second).longValue();
        if (m4.a()) {
            Object obj = m4.f156a;
            t.b bVar = this.f15300t;
            tVar.g(obj, bVar);
            if (m4.f158c == bVar.f(m4.f157b)) {
                j10 = bVar.f4219i.f3880c;
            }
            longValue = j10;
        }
        return Pair.create(m4, Long.valueOf(longValue));
    }

    public final void j(androidx.media3.exoplayer.source.h hVar) {
        boolean z10;
        n0 n0Var = this.A.f15398j;
        boolean z11 = true;
        if (n0Var != null && n0Var.f15359a == hVar) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return;
        }
        long j10 = this.T;
        if (n0Var != null) {
            if (n0Var.f15369l != null) {
                z11 = false;
            }
            ac.g.i(z11);
            if (n0Var.f15362d) {
                n0Var.f15359a.h(j10 - n0Var.f15372o);
            }
        }
        t();
    }

    public final void k(IOException iOException, int i10) {
        ExoPlaybackException exoPlaybackException = new ExoPlaybackException(0, i10, iOException);
        n0 n0Var = this.A.h;
        if (n0Var != null) {
            exoPlaybackException = exoPlaybackException.a(n0Var.f15364f.f15375a);
        }
        d2.k.d("ExoPlayerImplInternal", "Playback error", exoPlaybackException);
        a0(false, false);
        this.F = this.F.d(exoPlaybackException);
    }

    public final void l(boolean z10) {
        i.b bVar;
        long d5;
        n0 n0Var = this.A.f15398j;
        if (n0Var == null) {
            bVar = this.F.f15145b;
        } else {
            bVar = n0Var.f15364f.f15375a;
        }
        boolean z11 = !this.F.f15153k.equals(bVar);
        if (z11) {
            this.F = this.F.a(bVar);
        }
        b1 b1Var = this.F;
        if (n0Var == null) {
            d5 = b1Var.f15160r;
        } else {
            d5 = n0Var.d();
        }
        b1Var.f15158p = d5;
        b1 b1Var2 = this.F;
        long j10 = b1Var2.f15158p;
        n0 n0Var2 = this.A.f15398j;
        long j11 = 0;
        if (n0Var2 != null) {
            j11 = Math.max(0L, j10 - (this.T - n0Var2.f15372o));
        }
        b1Var2.f15159q = j11;
        if ((z11 || z10) && n0Var != null && n0Var.f15362d) {
            this.f15294f.i(this.f15289a, n0Var.f15371n.f33847c);
        }
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v50 ??, still in use, count: 1, list:
          (r0v50 ?? I:??[OBJECT, ARRAY]) from 0x0034: MOVE (r7v26 ?? I:??[OBJECT, ARRAY]) = (r0v50 ?? I:??[OBJECT, ARRAY]) (LINE:53)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        	at jadx.core.dex.visitors.ConstructorVisitor.visit(ConstructorVisitor.java:34)
        */
    public final void m(
    /*  JADX ERROR: JadxRuntimeException in pass: ConstructorVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v50 ??, still in use, count: 1, list:
          (r0v50 ?? I:??[OBJECT, ARRAY]) from 0x0034: MOVE (r7v26 ?? I:??[OBJECT, ARRAY]) = (r0v50 ?? I:??[OBJECT, ARRAY]) (LINE:53)
        	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:151)
        	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:116)
        	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:88)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:87)
        	at jadx.core.utils.InsnRemover.perform(InsnRemover.java:72)
        	at jadx.core.dex.visitors.ConstructorVisitor.replaceInvoke(ConstructorVisitor.java:54)
        */
    /*  JADX ERROR: Method generation error
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r38v0 ??
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:237)
        	at jadx.core.codegen.MethodGen.addMethodArguments(MethodGen.java:223)
        	at jadx.core.codegen.MethodGen.addDefinition(MethodGen.java:168)
        	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:401)
        	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
        	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
        	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
        	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
        	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
        	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
        */

    public final void n(androidx.media3.exoplayer.source.h hVar) {
        boolean z10;
        q0 q0Var = this.A;
        n0 n0Var = q0Var.f15398j;
        if (n0Var != null && n0Var.f15359a == hVar) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            return;
        }
        float f10 = this.f15302w.d().f4180a;
        androidx.media3.common.t tVar = this.F.f15144a;
        n0Var.f15362d = true;
        n0Var.f15370m = n0Var.f15359a.r();
        w2.o g4 = n0Var.g(f10, tVar);
        o0 o0Var = n0Var.f15364f;
        long j10 = o0Var.f15376b;
        long j11 = o0Var.f15379e;
        if (j11 != -9223372036854775807L && j10 >= j11) {
            j10 = Math.max(0L, j11 - 1);
        }
        long a10 = n0Var.a(g4, j10, false, new boolean[n0Var.f15366i.length]);
        long j12 = n0Var.f15372o;
        o0 o0Var2 = n0Var.f15364f;
        n0Var.f15372o = (o0Var2.f15376b - a10) + j12;
        n0Var.f15364f = o0Var2.b(a10);
        w2.i[] iVarArr = n0Var.f15371n.f33847c;
        l0 l0Var = this.f15294f;
        e1[] e1VarArr = this.f15289a;
        l0Var.i(e1VarArr, iVarArr);
        if (n0Var == q0Var.h) {
            D(n0Var.f15364f.f15376b);
            f(new boolean[e1VarArr.length]);
            b1 b1Var = this.F;
            i.b bVar = b1Var.f15145b;
            long j13 = n0Var.f15364f.f15376b;
            this.F = p(bVar, j13, b1Var.f15146c, j13, false, 5);
        }
        t();
    }

    public final void o(androidx.media3.common.o oVar, float f10, boolean z10, boolean z11) {
        int i10;
        if (z10) {
            if (z11) {
                this.G.a(1);
            }
            this.F = this.F.e(oVar);
        }
        float f11 = oVar.f4180a;
        n0 n0Var = this.A.h;
        while (true) {
            i10 = 0;
            if (n0Var == null) {
                break;
            }
            w2.i[] iVarArr = n0Var.f15371n.f33847c;
            int length = iVarArr.length;
            while (i10 < length) {
                w2.i iVar = iVarArr[i10];
                if (iVar != null) {
                    iVar.q(f11);
                }
                i10++;
            }
            n0Var = n0Var.f15369l;
        }
        e1[] e1VarArr = this.f15289a;
        int length2 = e1VarArr.length;
        while (i10 < length2) {
            e1 e1Var = e1VarArr[i10];
            if (e1Var != null) {
                e1Var.m(f10, oVar.f4180a);
            }
            i10++;
        }
    }

    public final b1 p(i.b bVar, long j10, long j11, long j12, boolean z10, int i10) {
        boolean z11;
        t2.s sVar;
        w2.o oVar;
        List<androidx.media3.common.m> list;
        long max;
        boolean z12;
        t2.s sVar2;
        w2.o oVar2;
        xd.n0 n0Var;
        if (!this.V && j10 == this.F.f15160r && bVar.equals(this.F.f15145b)) {
            z11 = false;
        } else {
            z11 = true;
        }
        this.V = z11;
        C();
        b1 b1Var = this.F;
        t2.s sVar3 = b1Var.h;
        w2.o oVar3 = b1Var.f15151i;
        List<androidx.media3.common.m> list2 = b1Var.f15152j;
        if (this.B.f15123k) {
            n0 n0Var2 = this.A.h;
            if (n0Var2 == null) {
                sVar2 = t2.s.f31462d;
            } else {
                sVar2 = n0Var2.f15370m;
            }
            if (n0Var2 == null) {
                oVar2 = this.f15293e;
            } else {
                oVar2 = n0Var2.f15371n;
            }
            w2.i[] iVarArr = oVar2.f33847c;
            t.a aVar = new t.a();
            boolean z13 = false;
            for (w2.i iVar : iVarArr) {
                if (iVar != null) {
                    androidx.media3.common.m mVar = iVar.i(0).f3971r;
                    if (mVar == null) {
                        aVar.b(new androidx.media3.common.m(new m.b[0]));
                    } else {
                        aVar.b(mVar);
                        z13 = true;
                    }
                }
            }
            if (z13) {
                n0Var = aVar.e();
            } else {
                t.b bVar2 = xd.t.f35504b;
                n0Var = xd.n0.f35468e;
            }
            if (n0Var2 != null) {
                o0 o0Var = n0Var2.f15364f;
                if (o0Var.f15377c != j11) {
                    n0Var2.f15364f = o0Var.a(j11);
                }
            }
            list = n0Var;
            sVar = sVar2;
            oVar = oVar2;
        } else if (!bVar.equals(b1Var.f15145b)) {
            sVar = t2.s.f31462d;
            oVar = this.f15293e;
            list = xd.n0.f35468e;
        } else {
            sVar = sVar3;
            oVar = oVar3;
            list = list2;
        }
        if (z10) {
            d dVar = this.G;
            if (dVar.f15313d && dVar.f15314e != 5) {
                if (i10 == 5) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                ac.g.c(z12);
            } else {
                dVar.f15310a = true;
                dVar.f15313d = true;
                dVar.f15314e = i10;
            }
        }
        b1 b1Var2 = this.F;
        long j13 = b1Var2.f15158p;
        n0 n0Var3 = this.A.f15398j;
        if (n0Var3 == null) {
            max = 0;
        } else {
            max = Math.max(0L, j13 - (this.T - n0Var3.f15372o));
        }
        return b1Var2.b(bVar, j10, j11, j12, max, sVar, oVar, list);
    }

    public final boolean q() {
        long a10;
        n0 n0Var = this.A.f15398j;
        if (n0Var == null) {
            return false;
        }
        if (!n0Var.f15362d) {
            a10 = 0;
        } else {
            a10 = n0Var.f15359a.a();
        }
        if (a10 == Long.MIN_VALUE) {
            return false;
        }
        return true;
    }

    public final boolean s() {
        n0 n0Var = this.A.h;
        long j10 = n0Var.f15364f.f15379e;
        if (n0Var.f15362d && (j10 == -9223372036854775807L || this.F.f15160r < j10 || !X())) {
            return true;
        }
        return false;
    }

    public final void t() {
        long a10;
        long max;
        boolean d5;
        boolean z10 = false;
        if (!q()) {
            d5 = false;
        } else {
            n0 n0Var = this.A.f15398j;
            if (!n0Var.f15362d) {
                a10 = 0;
            } else {
                a10 = n0Var.f15359a.a();
            }
            n0 n0Var2 = this.A.f15398j;
            if (n0Var2 == null) {
                max = 0;
            } else {
                max = Math.max(0L, a10 - (this.T - n0Var2.f15372o));
            }
            if (n0Var != this.A.h) {
                long j10 = n0Var.f15364f.f15376b;
            }
            d5 = this.f15294f.d(max, this.f15302w.d().f4180a);
            if (!d5 && max < 500000 && (this.u > 0 || this.f15301v)) {
                this.A.h.f15359a.u(this.F.f15160r, false);
                d5 = this.f15294f.d(max, this.f15302w.d().f4180a);
            }
        }
        this.L = d5;
        if (d5) {
            n0 n0Var3 = this.A.f15398j;
            long j11 = this.T;
            if (n0Var3.f15369l == null) {
                z10 = true;
            }
            ac.g.i(z10);
            n0Var3.f15359a.e(j11 - n0Var3.f15372o);
        }
        c0();
    }

    public final void u() {
        boolean z10;
        d dVar = this.G;
        b1 b1Var = this.F;
        boolean z11 = dVar.f15310a;
        int i10 = 1;
        if (dVar.f15311b != b1Var) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        dVar.f15310a = z12;
        dVar.f15311b = b1Var;
        if (z12) {
            d0 d0Var = ((t) this.f15305z).f15423a;
            d0Var.getClass();
            d0Var.f15196i.c(new s1.b(i10, d0Var, dVar));
            this.G = new d(this.F);
        }
    }

    public final void v() {
        m(this.B.b(), true);
    }

    public final void w(b bVar) {
        boolean z10 = true;
        this.G.a(1);
        bVar.getClass();
        a1 a1Var = this.B;
        a1Var.getClass();
        if (a1Var.f15115b.size() < 0) {
            z10 = false;
        }
        ac.g.c(z10);
        a1Var.f15122j = null;
        m(a1Var.b(), false);
    }

    public final void x() {
        int i10;
        this.G.a(1);
        int i11 = 0;
        B(false, false, false, true);
        this.f15294f.c();
        if (this.F.f15144a.p()) {
            i10 = 4;
        } else {
            i10 = 2;
        }
        W(i10);
        x2.g f10 = this.f15295i.f();
        a1 a1Var = this.B;
        ac.g.i(!a1Var.f15123k);
        a1Var.f15124l = f10;
        while (true) {
            ArrayList arrayList = a1Var.f15115b;
            if (i11 < arrayList.size()) {
                a1.c cVar = (a1.c) arrayList.get(i11);
                a1Var.e(cVar);
                a1Var.f15120g.add(cVar);
                i11++;
            } else {
                a1Var.f15123k = true;
                this.f15296p.g(2);
                return;
            }
        }
    }

    public final void y() {
        B(true, false, true, false);
        this.f15294f.e();
        W(1);
        HandlerThread handlerThread = this.f15297q;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        synchronized (this) {
            this.H = true;
            notifyAll();
        }
    }

    public final void z(int i10, int i11, t2.p pVar) {
        boolean z10 = true;
        this.G.a(1);
        a1 a1Var = this.B;
        a1Var.getClass();
        if (i10 < 0 || i10 > i11 || i11 > a1Var.f15115b.size()) {
            z10 = false;
        }
        ac.g.c(z10);
        a1Var.f15122j = pVar;
        a1Var.g(i10, i11);
        m(a1Var.b(), false);
    }
}
