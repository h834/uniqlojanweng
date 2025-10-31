package androidx.media3.exoplayer.source;

import android.net.Uri;
import android.os.Handler;
import androidx.appcompat.widget.d1;
import androidx.media3.common.ParserException;
import androidx.media3.common.i;
import androidx.media3.common.m;
import androidx.media3.common.u;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.source.e;
import androidx.media3.exoplayer.source.h;
import androidx.media3.exoplayer.source.j;
import androidx.media3.exoplayer.source.p;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.b;
import b3.c0;
import b3.d0;
import b3.f0;
import d2.y;
import h2.i1;
import h2.j0;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: ProgressiveMediaPeriod.java */
/* loaded from: classes.dex */
public final class m implements h, b3.p, Loader.a<a>, Loader.e, p.c {
    public static final Map<String, String> U;
    public static final androidx.media3.common.i V;
    public boolean C;
    public boolean D;
    public boolean E;
    public e F;
    public d0 G;
    public boolean I;
    public boolean K;
    public boolean L;
    public int M;
    public boolean N;
    public long O;
    public boolean Q;
    public int R;
    public boolean S;
    public boolean T;

    /* renamed from: a, reason: collision with root package name */
    public final Uri f5080a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.media3.datasource.a f5081b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.c f5082c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.media3.exoplayer.upstream.b f5083d;

    /* renamed from: e, reason: collision with root package name */
    public final j.a f5084e;

    /* renamed from: f, reason: collision with root package name */
    public final b.a f5085f;

    /* renamed from: i, reason: collision with root package name */
    public final b f5086i;

    /* renamed from: p, reason: collision with root package name */
    public final x2.b f5087p;

    /* renamed from: q, reason: collision with root package name */
    public final String f5088q;

    /* renamed from: r, reason: collision with root package name */
    public final long f5089r;

    /* renamed from: t, reason: collision with root package name */
    public final l f5091t;

    /* renamed from: y, reason: collision with root package name */
    public h.a f5095y;

    /* renamed from: z, reason: collision with root package name */
    public l3.b f5096z;

    /* renamed from: s, reason: collision with root package name */
    public final Loader f5090s = new Loader("ProgressiveMediaPeriod");
    public final d2.d u = new d2.d();

    /* renamed from: v, reason: collision with root package name */
    public final d1 f5092v = new d1(this, 4);

    /* renamed from: w, reason: collision with root package name */
    public final androidx.activity.l f5093w = new androidx.activity.l(this, 5);

    /* renamed from: x, reason: collision with root package name */
    public final Handler f5094x = y.k(null);
    public d[] B = new d[0];
    public p[] A = new p[0];
    public long P = -9223372036854775807L;
    public long H = -9223372036854775807L;
    public int J = 1;

    /* compiled from: ProgressiveMediaPeriod.java */
    /* loaded from: classes.dex */
    public final class a implements Loader.d, e.a {

        /* renamed from: b, reason: collision with root package name */
        public final Uri f5098b;

        /* renamed from: c, reason: collision with root package name */
        public final e2.h f5099c;

        /* renamed from: d, reason: collision with root package name */
        public final l f5100d;

        /* renamed from: e, reason: collision with root package name */
        public final b3.p f5101e;

        /* renamed from: f, reason: collision with root package name */
        public final d2.d f5102f;
        public volatile boolean h;

        /* renamed from: j, reason: collision with root package name */
        public long f5105j;

        /* renamed from: l, reason: collision with root package name */
        public p f5107l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f5108m;

        /* renamed from: g, reason: collision with root package name */
        public final c0 f5103g = new c0();

        /* renamed from: i, reason: collision with root package name */
        public boolean f5104i = true;

        /* renamed from: a, reason: collision with root package name */
        public final long f5097a = t2.j.f31419b.getAndIncrement();

        /* renamed from: k, reason: collision with root package name */
        public e2.d f5106k = c(0);

        public a(Uri uri, androidx.media3.datasource.a aVar, l lVar, b3.p pVar, d2.d dVar) {
            this.f5098b = uri;
            this.f5099c = new e2.h(aVar);
            this.f5100d = lVar;
            this.f5101e = pVar;
            this.f5102f = dVar;
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.d
        public final void a() {
            androidx.media3.datasource.a aVar;
            int i10;
            int i11 = 0;
            while (i11 == 0 && !this.h) {
                try {
                    long j10 = this.f5103g.f6433a;
                    e2.d c10 = c(j10);
                    this.f5106k = c10;
                    long a10 = this.f5099c.a(c10);
                    if (a10 != -1) {
                        a10 += j10;
                        m mVar = m.this;
                        mVar.f5094x.post(new androidx.activity.e(mVar, 8));
                    }
                    long j11 = a10;
                    m.this.f5096z = l3.b.a(this.f5099c.b());
                    e2.h hVar = this.f5099c;
                    l3.b bVar = m.this.f5096z;
                    if (bVar != null && (i10 = bVar.f22151f) != -1) {
                        aVar = new androidx.media3.exoplayer.source.e(hVar, i10, this);
                        m mVar2 = m.this;
                        mVar2.getClass();
                        p C = mVar2.C(new d(0, true));
                        this.f5107l = C;
                        C.c(m.V);
                    } else {
                        aVar = hVar;
                    }
                    long j12 = j10;
                    ((t2.a) this.f5100d).b(aVar, this.f5098b, this.f5099c.b(), j10, j11, this.f5101e);
                    if (m.this.f5096z != null) {
                        Object obj = ((t2.a) this.f5100d).f31405b;
                        if (((b3.n) obj) instanceof r3.d) {
                            ((r3.d) ((b3.n) obj)).f28991r = true;
                        }
                    }
                    if (this.f5104i) {
                        l lVar = this.f5100d;
                        long j13 = this.f5105j;
                        b3.n nVar = (b3.n) ((t2.a) lVar).f31405b;
                        nVar.getClass();
                        nVar.f(j12, j13);
                        this.f5104i = false;
                    }
                    while (true) {
                        long j14 = j12;
                        while (i11 == 0 && !this.h) {
                            try {
                                d2.d dVar = this.f5102f;
                                synchronized (dVar) {
                                    while (!dVar.f11304a) {
                                        dVar.wait();
                                    }
                                }
                                l lVar2 = this.f5100d;
                                c0 c0Var = this.f5103g;
                                t2.a aVar2 = (t2.a) lVar2;
                                b3.n nVar2 = (b3.n) aVar2.f31405b;
                                nVar2.getClass();
                                b3.o oVar = (b3.o) aVar2.f31406c;
                                oVar.getClass();
                                i11 = nVar2.h(oVar, c0Var);
                                j12 = ((t2.a) this.f5100d).a();
                                if (j12 > m.this.f5089r + j14) {
                                    d2.d dVar2 = this.f5102f;
                                    synchronized (dVar2) {
                                        dVar2.f11304a = false;
                                    }
                                    m mVar3 = m.this;
                                    mVar3.f5094x.post(mVar3.f5093w);
                                }
                            } catch (InterruptedException unused) {
                                throw new InterruptedIOException();
                            }
                        }
                    }
                    if (i11 == 1) {
                        i11 = 0;
                    } else if (((t2.a) this.f5100d).a() != -1) {
                        this.f5103g.f6433a = ((t2.a) this.f5100d).a();
                    }
                    mp.t.i(this.f5099c);
                } catch (Throwable th2) {
                    if (i11 != 1 && ((t2.a) this.f5100d).a() != -1) {
                        this.f5103g.f6433a = ((t2.a) this.f5100d).a();
                    }
                    mp.t.i(this.f5099c);
                    throw th2;
                }
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.d
        public final void b() {
            this.h = true;
        }

        public final e2.d c(long j10) {
            Collections.emptyMap();
            String str = m.this.f5088q;
            Map<String, String> map = m.U;
            Uri uri = this.f5098b;
            ac.g.k(uri, "The uri must be set.");
            return new e2.d(uri, 0L, 1, null, map, j10, -1L, str, 6, null);
        }
    }

    /* compiled from: ProgressiveMediaPeriod.java */
    /* loaded from: classes.dex */
    public interface b {
    }

    /* compiled from: ProgressiveMediaPeriod.java */
    /* loaded from: classes.dex */
    public final class c implements t2.o {

        /* renamed from: a, reason: collision with root package name */
        public final int f5110a;

        public c(int i10) {
            this.f5110a = i10;
        }

        @Override // t2.o
        public final boolean b() {
            m mVar = m.this;
            if (!mVar.E() && mVar.A[this.f5110a].r(mVar.S)) {
                return true;
            }
            return false;
        }

        @Override // t2.o
        public final void c() {
            m mVar = m.this;
            mVar.A[this.f5110a].t();
            int b9 = mVar.f5083d.b(mVar.J);
            Loader loader = mVar.f5090s;
            IOException iOException = loader.f5207c;
            if (iOException == null) {
                Loader.c<? extends Loader.d> cVar = loader.f5206b;
                if (cVar != null) {
                    if (b9 == Integer.MIN_VALUE) {
                        b9 = cVar.f5210a;
                    }
                    IOException iOException2 = cVar.f5214e;
                    if (iOException2 != null && cVar.f5215f > b9) {
                        throw iOException2;
                    }
                    return;
                }
                return;
            }
            throw iOException;
        }

        @Override // t2.o
        public final int l(j0 j0Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            m mVar = m.this;
            if (mVar.E()) {
                return -3;
            }
            int i11 = this.f5110a;
            mVar.A(i11);
            int v4 = mVar.A[i11].v(j0Var, decoderInputBuffer, i10, mVar.S);
            if (v4 == -3) {
                mVar.B(i11);
            }
            return v4;
        }

        @Override // t2.o
        public final int o(long j10) {
            m mVar = m.this;
            if (mVar.E()) {
                return 0;
            }
            int i10 = this.f5110a;
            mVar.A(i10);
            p pVar = mVar.A[i10];
            int p10 = pVar.p(j10, mVar.S);
            pVar.y(p10);
            if (p10 == 0) {
                mVar.B(i10);
                return p10;
            }
            return p10;
        }
    }

    /* compiled from: ProgressiveMediaPeriod.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final int f5112a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f5113b;

        public d(int i10, boolean z10) {
            this.f5112a = i10;
            this.f5113b = z10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || d.class != obj.getClass()) {
                return false;
            }
            d dVar = (d) obj;
            if (this.f5112a == dVar.f5112a && this.f5113b == dVar.f5113b) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return (this.f5112a * 31) + (this.f5113b ? 1 : 0);
        }
    }

    /* compiled from: ProgressiveMediaPeriod.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        public final t2.s f5114a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean[] f5115b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean[] f5116c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean[] f5117d;

        public e(t2.s sVar, boolean[] zArr) {
            this.f5114a = sVar;
            this.f5115b = zArr;
            int i10 = sVar.f31465a;
            this.f5116c = new boolean[i10];
            this.f5117d = new boolean[i10];
        }
    }

    static {
        HashMap hashMap = new HashMap();
        hashMap.put("Icy-MetaData", "1");
        U = Collections.unmodifiableMap(hashMap);
        i.a aVar = new i.a();
        aVar.f3979a = "icy";
        aVar.f3988k = "application/x-icy";
        V = aVar.a();
    }

    public m(Uri uri, androidx.media3.datasource.a aVar, t2.a aVar2, androidx.media3.exoplayer.drm.c cVar, b.a aVar3, androidx.media3.exoplayer.upstream.b bVar, j.a aVar4, b bVar2, x2.b bVar3, String str, int i10) {
        this.f5080a = uri;
        this.f5081b = aVar;
        this.f5082c = cVar;
        this.f5085f = aVar3;
        this.f5083d = bVar;
        this.f5084e = aVar4;
        this.f5086i = bVar2;
        this.f5087p = bVar3;
        this.f5088q = str;
        this.f5089r = i10;
        this.f5091t = aVar2;
    }

    public final void A(int i10) {
        c();
        e eVar = this.F;
        boolean[] zArr = eVar.f5117d;
        if (!zArr[i10]) {
            androidx.media3.common.i iVar = eVar.f5114a.a(i10).f4243d[0];
            this.f5084e.b(a2.n.i(iVar.f3973t), iVar, 0, null, this.O);
            zArr[i10] = true;
        }
    }

    public final void B(int i10) {
        c();
        boolean[] zArr = this.F.f5115b;
        if (this.Q && zArr[i10] && !this.A[i10].r(false)) {
            this.P = 0L;
            this.Q = false;
            this.L = true;
            this.O = 0L;
            this.R = 0;
            for (p pVar : this.A) {
                pVar.w(false);
            }
            h.a aVar = this.f5095y;
            aVar.getClass();
            aVar.c(this);
        }
    }

    public final p C(d dVar) {
        int length = this.A.length;
        for (int i10 = 0; i10 < length; i10++) {
            if (dVar.equals(this.B[i10])) {
                return this.A[i10];
            }
        }
        androidx.media3.exoplayer.drm.c cVar = this.f5082c;
        cVar.getClass();
        b.a aVar = this.f5085f;
        aVar.getClass();
        p pVar = new p(this.f5087p, cVar, aVar);
        pVar.f5149f = this;
        int i11 = length + 1;
        d[] dVarArr = (d[]) Arrays.copyOf(this.B, i11);
        dVarArr[length] = dVar;
        this.B = dVarArr;
        p[] pVarArr = (p[]) Arrays.copyOf(this.A, i11);
        pVarArr[length] = pVar;
        this.A = pVarArr;
        return pVar;
    }

    public final void D() {
        a aVar = new a(this.f5080a, this.f5081b, this.f5091t, this, this.u);
        if (this.D) {
            ac.g.i(y());
            long j10 = this.H;
            if (j10 != -9223372036854775807L && this.P > j10) {
                this.S = true;
                this.P = -9223372036854775807L;
                return;
            }
            d0 d0Var = this.G;
            d0Var.getClass();
            long j11 = d0Var.i(this.P).f6440a.f6468b;
            long j12 = this.P;
            aVar.f5103g.f6433a = j11;
            aVar.f5105j = j12;
            aVar.f5104i = true;
            aVar.f5108m = false;
            for (p pVar : this.A) {
                pVar.f5162t = this.P;
            }
            this.P = -9223372036854775807L;
        }
        this.R = w();
        this.f5084e.n(new t2.j(aVar.f5097a, aVar.f5106k, this.f5090s.f(aVar, this, this.f5083d.b(this.J))), 1, -1, null, 0, null, aVar.f5105j, this.H);
    }

    public final boolean E() {
        if (!this.L && !y()) {
            return false;
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final long a() {
        return g();
    }

    @Override // androidx.media3.exoplayer.source.p.c
    public final void b() {
        this.f5094x.post(this.f5092v);
    }

    public final void c() {
        ac.g.i(this.D);
        this.F.getClass();
        this.G.getClass();
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long d(long j10, i1 i1Var) {
        c();
        if (!this.G.e()) {
            return 0L;
        }
        d0.a i10 = this.G.i(j10);
        return i1Var.a(j10, i10.f6440a.f6467a, i10.f6441b.f6467a);
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final boolean e(long j10) {
        if (!this.S) {
            Loader loader = this.f5090s;
            if (!loader.b() && !this.Q) {
                if (!this.D || this.M != 0) {
                    boolean a10 = this.u.a();
                    if (!loader.d()) {
                        D();
                        return true;
                    }
                    return a10;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final boolean f() {
        boolean z10;
        if (this.f5090s.d()) {
            d2.d dVar = this.u;
            synchronized (dVar) {
                z10 = dVar.f11304a;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final long g() {
        long j10;
        boolean z10;
        long j11;
        c();
        if (this.S || this.M == 0) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.P;
        }
        if (this.E) {
            int length = this.A.length;
            j10 = Long.MAX_VALUE;
            for (int i10 = 0; i10 < length; i10++) {
                e eVar = this.F;
                if (eVar.f5115b[i10] && eVar.f5116c[i10]) {
                    p pVar = this.A[i10];
                    synchronized (pVar) {
                        z10 = pVar.f5164w;
                    }
                    if (z10) {
                        continue;
                    } else {
                        p pVar2 = this.A[i10];
                        synchronized (pVar2) {
                            j11 = pVar2.f5163v;
                        }
                        j10 = Math.min(j10, j11);
                    }
                }
            }
        } else {
            j10 = Long.MAX_VALUE;
        }
        if (j10 == Long.MAX_VALUE) {
            j10 = x(false);
        }
        if (j10 == Long.MIN_VALUE) {
            return this.O;
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public final void i() {
        for (p pVar : this.A) {
            pVar.w(true);
            DrmSession drmSession = pVar.h;
            if (drmSession != null) {
                drmSession.d(pVar.f5148e);
                pVar.h = null;
                pVar.f5150g = null;
            }
        }
        t2.a aVar = (t2.a) this.f5091t;
        b3.n nVar = (b3.n) aVar.f31405b;
        if (nVar != null) {
            nVar.a();
            aVar.f31405b = null;
        }
        aVar.f31406c = null;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long j(w2.i[] iVarArr, boolean[] zArr, t2.o[] oVarArr, boolean[] zArr2, long j10) {
        boolean[] zArr3;
        boolean z10;
        w2.i iVar;
        boolean z11;
        boolean z12;
        c();
        e eVar = this.F;
        t2.s sVar = eVar.f5114a;
        int i10 = this.M;
        int i11 = 0;
        int i12 = 0;
        while (true) {
            int length = iVarArr.length;
            zArr3 = eVar.f5116c;
            if (i12 >= length) {
                break;
            }
            t2.o oVar = oVarArr[i12];
            if (oVar != null && (iVarArr[i12] == null || !zArr[i12])) {
                int i13 = ((c) oVar).f5110a;
                ac.g.i(zArr3[i13]);
                this.M--;
                zArr3[i13] = false;
                oVarArr[i12] = null;
            }
            i12++;
        }
        if (!this.K ? j10 != 0 : i10 == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        for (int i14 = 0; i14 < iVarArr.length; i14++) {
            if (oVarArr[i14] == null && (iVar = iVarArr[i14]) != null) {
                if (iVar.length() == 1) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                ac.g.i(z11);
                if (iVar.k(0) == 0) {
                    z12 = true;
                } else {
                    z12 = false;
                }
                ac.g.i(z12);
                int b9 = sVar.b(iVar.c());
                ac.g.i(!zArr3[b9]);
                this.M++;
                zArr3[b9] = true;
                oVarArr[i14] = new c(b9);
                zArr2[i14] = true;
                if (!z10) {
                    p pVar = this.A[b9];
                    if (!pVar.x(j10, true) && pVar.f5159q + pVar.f5161s != 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
            }
        }
        if (this.M == 0) {
            this.Q = false;
            this.L = false;
            Loader loader = this.f5090s;
            if (loader.d()) {
                p[] pVarArr = this.A;
                int length2 = pVarArr.length;
                while (i11 < length2) {
                    pVarArr[i11].i();
                    i11++;
                }
                loader.a();
            } else {
                for (p pVar2 : this.A) {
                    pVar2.w(false);
                }
            }
        } else if (z10) {
            j10 = n(j10);
            while (i11 < oVarArr.length) {
                if (oVarArr[i11] != null) {
                    zArr2[i11] = true;
                }
                i11++;
            }
        }
        this.K = true;
        return j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    @Override // androidx.media3.exoplayer.upstream.Loader.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Loader.b k(a aVar, long j10, long j11, IOException iOException, int i10) {
        int i11;
        Loader.b bVar;
        d0 d0Var;
        a aVar2 = aVar;
        e2.h hVar = aVar2.f5099c;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        y.U(aVar2.f5105j);
        y.U(this.H);
        long a10 = this.f5083d.a(new b.c(iOException, i10));
        if (a10 == -9223372036854775807L) {
            bVar = Loader.f5204f;
        } else {
            int w10 = w();
            boolean z10 = false;
            if (w10 > this.R) {
                i11 = 1;
            } else {
                i11 = 0;
            }
            if (!this.N && ((d0Var = this.G) == null || d0Var.j() == -9223372036854775807L)) {
                if (this.D && !E()) {
                    this.Q = true;
                    if (!z10) {
                        bVar = new Loader.b(i11, a10);
                    } else {
                        bVar = Loader.f5203e;
                    }
                } else {
                    this.L = this.D;
                    this.O = 0L;
                    this.R = 0;
                    for (p pVar : this.A) {
                        pVar.w(false);
                    }
                    aVar2.f5103g.f6433a = 0L;
                    aVar2.f5105j = 0L;
                    aVar2.f5104i = true;
                    aVar2.f5108m = false;
                }
            } else {
                this.R = w10;
            }
            z10 = true;
            if (!z10) {
            }
        }
        this.f5084e.j(jVar, 1, -1, null, 0, null, aVar2.f5105j, this.H, iOException, !bVar.a());
        return bVar;
    }

    @Override // b3.p
    public final void l(d0 d0Var) {
        this.f5094x.post(new l0.g(3, this, d0Var));
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void m() {
        int b9 = this.f5083d.b(this.J);
        Loader loader = this.f5090s;
        IOException iOException = loader.f5207c;
        if (iOException == null) {
            Loader.c<? extends Loader.d> cVar = loader.f5206b;
            if (cVar != null) {
                if (b9 == Integer.MIN_VALUE) {
                    b9 = cVar.f5210a;
                }
                IOException iOException2 = cVar.f5214e;
                if (iOException2 != null && cVar.f5215f > b9) {
                    throw iOException2;
                }
            }
            if (this.S && !this.D) {
                throw ParserException.a("Loading finished before preparation is complete.", null);
            }
            return;
        }
        throw iOException;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long n(long j10) {
        boolean z10;
        c();
        boolean[] zArr = this.F.f5115b;
        if (!this.G.e()) {
            j10 = 0;
        }
        this.L = false;
        this.O = j10;
        if (y()) {
            this.P = j10;
            return j10;
        }
        if (this.J != 7) {
            int length = this.A.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (!this.A[i10].x(j10, false) && (zArr[i10] || !this.E)) {
                    z10 = false;
                    break;
                }
            }
            z10 = true;
            if (z10) {
                return j10;
            }
        }
        this.Q = false;
        this.P = j10;
        this.S = false;
        Loader loader = this.f5090s;
        if (loader.d()) {
            for (p pVar : this.A) {
                pVar.i();
            }
            loader.a();
        } else {
            loader.f5207c = null;
            for (p pVar2 : this.A) {
                pVar2.w(false);
            }
        }
        return j10;
    }

    @Override // b3.p
    public final void o() {
        this.C = true;
        this.f5094x.post(this.f5092v);
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long p() {
        if (this.L) {
            if (this.S || w() > this.R) {
                this.L = false;
                return this.O;
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void q(h.a aVar, long j10) {
        this.f5095y = aVar;
        this.u.a();
        D();
    }

    @Override // androidx.media3.exoplayer.source.h
    public final t2.s r() {
        c();
        return this.F.f5114a;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.a
    public final void s(a aVar, long j10, long j11) {
        d0 d0Var;
        long j12;
        a aVar2 = aVar;
        if (this.H == -9223372036854775807L && (d0Var = this.G) != null) {
            boolean e10 = d0Var.e();
            long x10 = x(true);
            if (x10 == Long.MIN_VALUE) {
                j12 = 0;
            } else {
                j12 = x10 + 10000;
            }
            this.H = j12;
            ((n) this.f5086i).y(j12, e10, this.I);
        }
        e2.h hVar = aVar2.f5099c;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        this.f5083d.getClass();
        this.f5084e.h(jVar, 1, -1, null, 0, null, aVar2.f5105j, this.H);
        this.S = true;
        h.a aVar3 = this.f5095y;
        aVar3.getClass();
        aVar3.c(this);
    }

    @Override // b3.p
    public final f0 t(int i10, int i11) {
        return C(new d(i10, false));
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void u(long j10, boolean z10) {
        c();
        if (y()) {
            return;
        }
        boolean[] zArr = this.F.f5116c;
        int length = this.A.length;
        for (int i10 = 0; i10 < length; i10++) {
            this.A[i10].h(j10, z10, zArr[i10]);
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.a
    public final void v(a aVar, long j10, long j11, boolean z10) {
        a aVar2 = aVar;
        e2.h hVar = aVar2.f5099c;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        this.f5083d.getClass();
        this.f5084e.e(jVar, 1, -1, null, 0, null, aVar2.f5105j, this.H);
        if (!z10) {
            for (p pVar : this.A) {
                pVar.w(false);
            }
            if (this.M > 0) {
                h.a aVar3 = this.f5095y;
                aVar3.getClass();
                aVar3.c(this);
            }
        }
    }

    public final int w() {
        int i10 = 0;
        for (p pVar : this.A) {
            i10 += pVar.f5159q + pVar.f5158p;
        }
        return i10;
    }

    public final long x(boolean z10) {
        long j10;
        long j11 = Long.MIN_VALUE;
        for (int i10 = 0; i10 < this.A.length; i10++) {
            if (!z10) {
                e eVar = this.F;
                eVar.getClass();
                if (!eVar.f5116c[i10]) {
                    continue;
                }
            }
            p pVar = this.A[i10];
            synchronized (pVar) {
                j10 = pVar.f5163v;
            }
            j11 = Math.max(j11, j10);
        }
        return j11;
    }

    public final boolean y() {
        if (this.P != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final void z() {
        boolean z10;
        androidx.media3.common.m mVar;
        int i10;
        if (!this.T && !this.D && this.C && this.G != null) {
            for (p pVar : this.A) {
                if (pVar.q() == null) {
                    return;
                }
            }
            d2.d dVar = this.u;
            synchronized (dVar) {
                dVar.f11304a = false;
            }
            int length = this.A.length;
            u[] uVarArr = new u[length];
            boolean[] zArr = new boolean[length];
            for (int i11 = 0; i11 < length; i11++) {
                androidx.media3.common.i q10 = this.A[i11].q();
                q10.getClass();
                String str = q10.f3973t;
                boolean k10 = a2.n.k(str);
                if (!k10 && !a2.n.m(str)) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                zArr[i11] = z10;
                this.E = z10 | this.E;
                l3.b bVar = this.f5096z;
                if (bVar != null) {
                    if (k10 || this.B[i11].f5113b) {
                        androidx.media3.common.m mVar2 = q10.f3971r;
                        if (mVar2 == null) {
                            mVar = new androidx.media3.common.m(bVar);
                        } else {
                            int i12 = y.f11361a;
                            m.b[] bVarArr = mVar2.f4174a;
                            Object[] copyOf = Arrays.copyOf(bVarArr, bVarArr.length + 1);
                            System.arraycopy(new m.b[]{bVar}, 0, copyOf, bVarArr.length, 1);
                            mVar = new androidx.media3.common.m(mVar2.f4175b, (m.b[]) copyOf);
                        }
                        i.a aVar = new i.a(q10);
                        aVar.f3986i = mVar;
                        q10 = new androidx.media3.common.i(aVar);
                    }
                    if (k10 && q10.f3967f == -1 && q10.f3968i == -1 && (i10 = bVar.f22146a) != -1) {
                        i.a aVar2 = new i.a(q10);
                        aVar2.f3984f = i10;
                        q10 = new androidx.media3.common.i(aVar2);
                    }
                }
                uVarArr[i11] = new u(Integer.toString(i11), q10.b(this.f5082c.d(q10)));
            }
            this.F = new e(new t2.s(uVarArr), zArr);
            this.D = true;
            h.a aVar3 = this.f5095y;
            aVar3.getClass();
            aVar3.b(this);
        }
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final void h(long j10) {
    }
}
