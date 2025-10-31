package n2;

import ag.x;
import aj.t;
import android.net.Uri;
import android.os.Handler;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import androidx.appcompat.widget.d1;
import androidx.media3.common.i;
import androidx.media3.common.m;
import androidx.media3.common.u;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.hls.playlist.c;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.media3.exoplayer.source.j;
import androidx.media3.exoplayer.source.p;
import androidx.media3.exoplayer.source.q;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.b;
import b3.d0;
import b3.f0;
import d2.v;
import d2.w;
import d2.y;
import i2.i0;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import n2.g;
import n2.l;
import t2.s;
import xd.n0;
import xd.t;

/* compiled from: HlsSampleStreamWrapper.java */
/* loaded from: classes.dex */
public final class n implements Loader.a<u2.e>, Loader.e, androidx.media3.exoplayer.source.q, b3.p, p.c {
    public static final Set<Integer> g0 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));
    public final ArrayList<m> A;
    public final Map<String, androidx.media3.common.g> B;
    public u2.e C;
    public c[] D;
    public final HashSet F;
    public final SparseIntArray G;
    public b H;
    public int I;
    public int J;
    public boolean K;
    public boolean L;
    public int M;
    public androidx.media3.common.i N;
    public androidx.media3.common.i O;
    public boolean P;
    public s Q;
    public Set<u> R;
    public int[] S;
    public int T;
    public boolean U;
    public boolean[] V;
    public boolean[] W;
    public long X;
    public long Y;
    public boolean Z;

    /* renamed from: a, reason: collision with root package name */
    public final String f23918a;

    /* renamed from: a0, reason: collision with root package name */
    public boolean f23919a0;

    /* renamed from: b, reason: collision with root package name */
    public final int f23920b;

    /* renamed from: b0, reason: collision with root package name */
    public boolean f23921b0;

    /* renamed from: c, reason: collision with root package name */
    public final a f23922c;

    /* renamed from: c0, reason: collision with root package name */
    public boolean f23923c0;

    /* renamed from: d, reason: collision with root package name */
    public final g f23924d;

    /* renamed from: d0, reason: collision with root package name */
    public long f23925d0;

    /* renamed from: e, reason: collision with root package name */
    public final x2.b f23926e;
    public androidx.media3.common.g e0;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.media3.common.i f23927f;

    /* renamed from: f0, reason: collision with root package name */
    public j f23928f0;

    /* renamed from: i, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.c f23929i;

    /* renamed from: p, reason: collision with root package name */
    public final b.a f23930p;

    /* renamed from: q, reason: collision with root package name */
    public final androidx.media3.exoplayer.upstream.b f23931q;

    /* renamed from: s, reason: collision with root package name */
    public final j.a f23933s;

    /* renamed from: t, reason: collision with root package name */
    public final int f23934t;

    /* renamed from: v, reason: collision with root package name */
    public final ArrayList<j> f23935v;

    /* renamed from: w, reason: collision with root package name */
    public final List<j> f23936w;

    /* renamed from: x, reason: collision with root package name */
    public final androidx.activity.l f23937x;

    /* renamed from: y, reason: collision with root package name */
    public final androidx.activity.e f23938y;

    /* renamed from: z, reason: collision with root package name */
    public final Handler f23939z;

    /* renamed from: r, reason: collision with root package name */
    public final Loader f23932r = new Loader("Loader:HlsSampleStreamWrapper");
    public final g.b u = new g.b();
    public int[] E = new int[0];

    /* compiled from: HlsSampleStreamWrapper.java */
    /* loaded from: classes.dex */
    public interface a extends q.a<n> {
    }

    /* compiled from: HlsSampleStreamWrapper.java */
    /* loaded from: classes.dex */
    public static class b implements f0 {

        /* renamed from: g, reason: collision with root package name */
        public static final androidx.media3.common.i f23940g;
        public static final androidx.media3.common.i h;

        /* renamed from: a, reason: collision with root package name */
        public final j3.b f23941a = new j3.b();

        /* renamed from: b, reason: collision with root package name */
        public final f0 f23942b;

        /* renamed from: c, reason: collision with root package name */
        public final androidx.media3.common.i f23943c;

        /* renamed from: d, reason: collision with root package name */
        public androidx.media3.common.i f23944d;

        /* renamed from: e, reason: collision with root package name */
        public byte[] f23945e;

        /* renamed from: f, reason: collision with root package name */
        public int f23946f;

        static {
            i.a aVar = new i.a();
            aVar.f3988k = "application/id3";
            f23940g = aVar.a();
            i.a aVar2 = new i.a();
            aVar2.f3988k = "application/x-emsg";
            h = aVar2.a();
        }

        public b(f0 f0Var, int i10) {
            this.f23942b = f0Var;
            if (i10 != 1) {
                if (i10 == 3) {
                    this.f23943c = h;
                } else {
                    throw new IllegalArgumentException(x.f("Unknown metadataType: ", i10));
                }
            } else {
                this.f23943c = f23940g;
            }
            this.f23945e = new byte[0];
            this.f23946f = 0;
        }

        @Override // b3.f0
        public final void b(long j10, int i10, int i11, int i12, f0.a aVar) {
            boolean z10;
            this.f23944d.getClass();
            int i13 = this.f23946f - i12;
            d2.q qVar = new d2.q(Arrays.copyOfRange(this.f23945e, i13 - i11, i13));
            byte[] bArr = this.f23945e;
            System.arraycopy(bArr, i13, bArr, 0, i12);
            this.f23946f = i12;
            String str = this.f23944d.f3973t;
            androidx.media3.common.i iVar = this.f23943c;
            if (!y.a(str, iVar.f3973t)) {
                if ("application/x-emsg".equals(this.f23944d.f3973t)) {
                    this.f23941a.getClass();
                    j3.a g4 = j3.b.g(qVar);
                    androidx.media3.common.i r10 = g4.r();
                    String str2 = iVar.f3973t;
                    if (r10 != null && y.a(str2, r10.f3973t)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10) {
                        d2.k.f("HlsSampleStreamWrapper", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", str2, g4.r()));
                        return;
                    } else {
                        byte[] V = g4.V();
                        V.getClass();
                        qVar = new d2.q(V);
                    }
                } else {
                    d2.k.f("HlsSampleStreamWrapper", "Ignoring sample for unsupported format: " + this.f23944d.f3973t);
                    return;
                }
            }
            int i14 = qVar.f11345c - qVar.f11344b;
            this.f23942b.a(i14, qVar);
            this.f23942b.b(j10, i10, i14, i12, aVar);
        }

        @Override // b3.f0
        public final void c(androidx.media3.common.i iVar) {
            this.f23944d = iVar;
            this.f23942b.c(this.f23943c);
        }

        @Override // b3.f0
        public final void d(int i10, d2.q qVar) {
            int i11 = this.f23946f + i10;
            byte[] bArr = this.f23945e;
            if (bArr.length < i11) {
                this.f23945e = Arrays.copyOf(bArr, (i11 / 2) + i11);
            }
            qVar.d(this.f23945e, this.f23946f, i10);
            this.f23946f += i10;
        }

        @Override // b3.f0
        public final int f(a2.h hVar, int i10, boolean z10) {
            int i11 = this.f23946f + i10;
            byte[] bArr = this.f23945e;
            if (bArr.length < i11) {
                this.f23945e = Arrays.copyOf(bArr, (i11 / 2) + i11);
            }
            int read = hVar.read(this.f23945e, this.f23946f, i10);
            if (read == -1) {
                if (z10) {
                    return -1;
                }
                throw new EOFException();
            }
            this.f23946f += read;
            return read;
        }
    }

    /* compiled from: HlsSampleStreamWrapper.java */
    /* loaded from: classes.dex */
    public static final class c extends androidx.media3.exoplayer.source.p {
        public final Map<String, androidx.media3.common.g> H;
        public androidx.media3.common.g I;

        public c() {
            throw null;
        }

        public c(x2.b bVar, androidx.media3.exoplayer.drm.c cVar, b.a aVar, Map map) {
            super(bVar, cVar, aVar);
            this.H = map;
        }

        @Override // androidx.media3.exoplayer.source.p, b3.f0
        public final void b(long j10, int i10, int i11, int i12, f0.a aVar) {
            super.b(j10, i10, i11, i12, aVar);
        }

        @Override // androidx.media3.exoplayer.source.p
        public final androidx.media3.common.i m(androidx.media3.common.i iVar) {
            androidx.media3.common.g gVar;
            androidx.media3.common.g gVar2 = this.I;
            if (gVar2 == null) {
                gVar2 = iVar.f3975w;
            }
            if (gVar2 != null && (gVar = this.H.get(gVar2.f3930c)) != null) {
                gVar2 = gVar;
            }
            androidx.media3.common.m mVar = iVar.f3971r;
            androidx.media3.common.m mVar2 = null;
            if (mVar != null) {
                m.b[] bVarArr = mVar.f4174a;
                int length = bVarArr.length;
                int i10 = 0;
                while (true) {
                    if (i10 < length) {
                        m.b bVar = bVarArr[i10];
                        if ((bVar instanceof m3.k) && "com.apple.streaming.transportStreamTimestamp".equals(((m3.k) bVar).f23098b)) {
                            break;
                        }
                        i10++;
                    } else {
                        i10 = -1;
                        break;
                    }
                }
                if (i10 != -1) {
                    if (length != 1) {
                        m.b[] bVarArr2 = new m.b[length - 1];
                        for (int i11 = 0; i11 < length; i11++) {
                            if (i11 != i10) {
                                bVarArr2[i11 < i10 ? i11 : i11 - 1] = bVarArr[i11];
                            }
                        }
                        mVar2 = new androidx.media3.common.m(bVarArr2);
                    }
                }
                if (gVar2 == iVar.f3975w || mVar != iVar.f3971r) {
                    i.a a10 = iVar.a();
                    a10.f3991n = gVar2;
                    a10.f3986i = mVar;
                    iVar = a10.a();
                }
                return super.m(iVar);
            }
            mVar = mVar2;
            if (gVar2 == iVar.f3975w) {
            }
            i.a a102 = iVar.a();
            a102.f3991n = gVar2;
            a102.f3986i = mVar;
            iVar = a102.a();
            return super.m(iVar);
        }
    }

    public n(String str, int i10, l.a aVar, g gVar, Map map, x2.b bVar, long j10, androidx.media3.common.i iVar, androidx.media3.exoplayer.drm.c cVar, b.a aVar2, androidx.media3.exoplayer.upstream.b bVar2, j.a aVar3, int i11) {
        this.f23918a = str;
        this.f23920b = i10;
        this.f23922c = aVar;
        this.f23924d = gVar;
        this.B = map;
        this.f23926e = bVar;
        this.f23927f = iVar;
        this.f23929i = cVar;
        this.f23930p = aVar2;
        this.f23931q = bVar2;
        this.f23933s = aVar3;
        this.f23934t = i11;
        Set<Integer> set = g0;
        this.F = new HashSet(set.size());
        this.G = new SparseIntArray(set.size());
        this.D = new c[0];
        this.W = new boolean[0];
        this.V = new boolean[0];
        ArrayList<j> arrayList = new ArrayList<>();
        this.f23935v = arrayList;
        this.f23936w = Collections.unmodifiableList(arrayList);
        this.A = new ArrayList<>();
        this.f23937x = new androidx.activity.l(this, 4);
        this.f23938y = new androidx.activity.e(this, 5);
        this.f23939z = y.k(null);
        this.X = j10;
        this.Y = j10;
    }

    public static int B(int i10) {
        if (i10 == 1) {
            return 2;
        }
        if (i10 == 2) {
            return 3;
        }
        if (i10 == 3) {
            return 1;
        }
        return 0;
    }

    public static b3.m w(int i10, int i11) {
        d2.k.f("HlsSampleStreamWrapper", "Unmapped track with id " + i10 + " of type " + i11);
        return new b3.m();
    }

    public static androidx.media3.common.i y(androidx.media3.common.i iVar, androidx.media3.common.i iVar2, boolean z10) {
        String str;
        String str2;
        int i10;
        int i11;
        if (iVar == null) {
            return iVar2;
        }
        String str3 = iVar2.f3973t;
        int i12 = a2.n.i(str3);
        String str4 = iVar.f3970q;
        if (y.o(i12, str4) == 1) {
            str2 = y.p(i12, str4);
            str = a2.n.e(str2);
        } else {
            String c10 = a2.n.c(str4, str3);
            str = str3;
            str2 = c10;
        }
        i.a aVar = new i.a(iVar2);
        aVar.f3979a = iVar.f3962a;
        aVar.f3980b = iVar.f3963b;
        aVar.f3981c = iVar.f3964c;
        aVar.f3982d = iVar.f3965d;
        aVar.f3983e = iVar.f3966e;
        if (z10) {
            i10 = iVar.f3967f;
        } else {
            i10 = -1;
        }
        aVar.f3984f = i10;
        if (z10) {
            i11 = iVar.f3968i;
        } else {
            i11 = -1;
        }
        aVar.f3985g = i11;
        aVar.h = str2;
        if (i12 == 2) {
            aVar.f3993p = iVar.f3977y;
            aVar.f3994q = iVar.f3978z;
            aVar.f3995r = iVar.A;
        }
        if (str != null) {
            aVar.f3988k = str;
        }
        int i13 = iVar.G;
        if (i13 != -1 && i12 == 1) {
            aVar.f4000x = i13;
        }
        androidx.media3.common.m mVar = iVar.f3971r;
        if (mVar != null) {
            androidx.media3.common.m mVar2 = iVar2.f3971r;
            if (mVar2 != null) {
                m.b[] bVarArr = mVar.f4174a;
                if (bVarArr.length == 0) {
                    mVar = mVar2;
                } else {
                    m.b[] bVarArr2 = mVar2.f4174a;
                    Object[] copyOf = Arrays.copyOf(bVarArr2, bVarArr2.length + bVarArr.length);
                    System.arraycopy(bVarArr, 0, copyOf, bVarArr2.length, bVarArr.length);
                    mVar = new androidx.media3.common.m(mVar2.f4175b, (m.b[]) copyOf);
                }
            }
            aVar.f3986i = mVar;
        }
        return new androidx.media3.common.i(aVar);
    }

    public final j A() {
        return this.f23935v.get(r0.size() - 1);
    }

    public final boolean C() {
        if (this.Y != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void D() {
        int i10;
        androidx.media3.common.i y10;
        boolean z10;
        if (!this.P && this.S == null && this.K) {
            int i11 = 0;
            for (c cVar : this.D) {
                if (cVar.q() == null) {
                    return;
                }
            }
            s sVar = this.Q;
            if (sVar != null) {
                int i12 = sVar.f31465a;
                int[] iArr = new int[i12];
                this.S = iArr;
                Arrays.fill(iArr, -1);
                for (int i13 = 0; i13 < i12; i13++) {
                    int i14 = 0;
                    while (true) {
                        c[] cVarArr = this.D;
                        if (i14 < cVarArr.length) {
                            androidx.media3.common.i q10 = cVarArr[i14].q();
                            ac.g.j(q10);
                            androidx.media3.common.i iVar = this.Q.a(i13).f4243d[0];
                            String str = iVar.f3973t;
                            String str2 = q10.f3973t;
                            int i15 = a2.n.i(str2);
                            if (i15 == 3 ? y.a(str2, str) && ((!"application/cea-608".equals(str2) && !"application/cea-708".equals(str2)) || q10.L == iVar.L) : i15 == a2.n.i(str)) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (z10) {
                                this.S[i13] = i14;
                                break;
                            }
                            i14++;
                        }
                    }
                }
                Iterator<m> it = this.A.iterator();
                while (it.hasNext()) {
                    it.next().a();
                }
                return;
            }
            int length = this.D.length;
            int i16 = -1;
            int i17 = 0;
            int i18 = -2;
            while (true) {
                int i19 = 2;
                if (i17 >= length) {
                    break;
                }
                androidx.media3.common.i q11 = this.D[i17].q();
                ac.g.j(q11);
                String str3 = q11.f3973t;
                if (!a2.n.m(str3)) {
                    if (a2.n.k(str3)) {
                        i19 = 1;
                    } else if (a2.n.l(str3)) {
                        i19 = 3;
                    } else {
                        i19 = -2;
                    }
                }
                if (B(i19) > B(i18)) {
                    i16 = i17;
                    i18 = i19;
                } else if (i19 == i18 && i16 != -1) {
                    i16 = -1;
                }
                i17++;
            }
            u uVar = this.f23924d.h;
            int i20 = uVar.f4240a;
            this.T = -1;
            this.S = new int[length];
            for (int i21 = 0; i21 < length; i21++) {
                this.S[i21] = i21;
            }
            u[] uVarArr = new u[length];
            int i22 = 0;
            while (i11 < length) {
                androidx.media3.common.i q12 = this.D[i11].q();
                ac.g.j(q12);
                androidx.media3.common.i iVar2 = this.f23927f;
                String str4 = this.f23918a;
                if (i11 == i16) {
                    androidx.media3.common.i[] iVarArr = new androidx.media3.common.i[i20];
                    for (int i23 = i22; i23 < i20; i23++) {
                        androidx.media3.common.i iVar3 = uVar.f4243d[i23];
                        if (i18 == 1 && iVar2 != null) {
                            iVar3 = iVar3.e(iVar2);
                        }
                        if (i20 == 1) {
                            y10 = q12.e(iVar3);
                        } else {
                            y10 = y(iVar3, q12, true);
                        }
                        iVarArr[i23] = y10;
                    }
                    uVarArr[i11] = new u(str4, iVarArr);
                    this.T = i11;
                    i10 = 0;
                } else {
                    if (i18 != 2 || !a2.n.k(q12.f3973t)) {
                        iVar2 = null;
                    }
                    StringBuilder m4 = a2.p.m(str4, ":muxed:");
                    m4.append(i11 < i16 ? i11 : i11 - 1);
                    uVarArr[i11] = new u(m4.toString(), y(iVar2, q12, false));
                    i10 = 0;
                }
                i11++;
                i22 = i10;
            }
            this.Q = x(uVarArr);
            boolean z11 = i22;
            if (this.R == null) {
                z11 = 1;
            }
            ac.g.i(z11);
            this.R = Collections.emptySet();
            this.L = true;
            ((l.a) this.f23922c).a();
        }
    }

    public final void E() {
        this.f23932r.c();
        g gVar = this.f23924d;
        BehindLiveWindowException behindLiveWindowException = gVar.f23864n;
        if (behindLiveWindowException == null) {
            Uri uri = gVar.f23865o;
            if (uri != null && gVar.f23869s) {
                gVar.f23858g.c(uri);
                return;
            }
            return;
        }
        throw behindLiveWindowException;
    }

    public final void F(u[] uVarArr, int... iArr) {
        this.Q = x(uVarArr);
        this.R = new HashSet();
        for (int i10 : iArr) {
            this.R.add(this.Q.a(i10));
        }
        this.T = 0;
        Handler handler = this.f23939z;
        a aVar = this.f23922c;
        Objects.requireNonNull(aVar);
        handler.post(new d1(aVar, 3));
        this.L = true;
    }

    public final void G() {
        for (c cVar : this.D) {
            cVar.w(this.Z);
        }
        this.Z = false;
    }

    public final boolean H(long j10, boolean z10) {
        boolean z11;
        this.X = j10;
        if (C()) {
            this.Y = j10;
            return true;
        }
        if (this.K && !z10) {
            int length = this.D.length;
            for (int i10 = 0; i10 < length; i10++) {
                if (!this.D[i10].x(j10, false) && (this.W[i10] || !this.U)) {
                    z11 = false;
                    break;
                }
            }
            z11 = true;
            if (z11) {
                return false;
            }
        }
        this.Y = j10;
        this.f23921b0 = false;
        this.f23935v.clear();
        Loader loader = this.f23932r;
        if (loader.d()) {
            if (this.K) {
                for (c cVar : this.D) {
                    cVar.i();
                }
            }
            loader.a();
        } else {
            loader.f5207c = null;
            G();
        }
        return true;
    }

    @Override // androidx.media3.exoplayer.source.q
    public final long a() {
        if (C()) {
            return this.Y;
        }
        if (this.f23921b0) {
            return Long.MIN_VALUE;
        }
        return A().h;
    }

    @Override // androidx.media3.exoplayer.source.p.c
    public final void b() {
        this.f23939z.post(this.f23937x);
    }

    public final void c() {
        ac.g.i(this.L);
        this.Q.getClass();
        this.R.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0274  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0462  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0431  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03cd  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x036d  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:186:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0262  */
    /* JADX WARN: Removed duplicated region for block: B:228:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x04a7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0220  */
    @Override // androidx.media3.exoplayer.source.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean e(long j10) {
        long max;
        long j11;
        List<j> list;
        boolean z10;
        j jVar;
        int a10;
        boolean z11;
        long j12;
        g.b bVar;
        long j13;
        int n10;
        boolean z12;
        Uri uri;
        HlsPlaylistTracker hlsPlaylistTracker;
        long f10;
        j jVar2;
        g.e eVar;
        g.e eVar2;
        j jVar3;
        g.b bVar2;
        c.C0046c c0046c;
        Uri uri2;
        g.a d5;
        Uri uri3;
        j jVar4;
        Uri uri4;
        boolean z13;
        boolean z14;
        boolean z15;
        byte[] bArr;
        byte[] bArr2;
        j jVar5;
        boolean z16;
        int i10;
        boolean z17;
        byte[] bArr3;
        androidx.media3.datasource.a aVar;
        c.C0046c c0046c2;
        g gVar;
        boolean z18;
        e2.d dVar;
        androidx.media3.datasource.a aVar2;
        boolean z19;
        Uri uri5;
        m3.g gVar2;
        k kVar;
        d2.q qVar;
        v vVar;
        g.b bVar3;
        boolean z20;
        boolean z21;
        k kVar2;
        boolean z22;
        byte[] bArr4;
        androidx.media3.datasource.a aVar3;
        String str;
        String str2;
        boolean z23;
        if (!this.f23921b0) {
            Loader loader = this.f23932r;
            if (!loader.d() && !loader.b()) {
                if (C()) {
                    list = Collections.emptyList();
                    j11 = this.Y;
                    for (c cVar : this.D) {
                        cVar.f5162t = this.Y;
                    }
                } else {
                    j A = A();
                    if (A.H) {
                        max = A.h;
                    } else {
                        max = Math.max(this.X, A.f31997g);
                    }
                    j11 = max;
                    list = this.f23936w;
                }
                List<j> list2 = list;
                long j14 = j11;
                g.b bVar4 = this.u;
                bVar4.f23871a = null;
                bVar4.f23872b = false;
                bVar4.f23873c = null;
                if (!this.L && list2.isEmpty()) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                g gVar3 = this.f23924d;
                gVar3.getClass();
                if (list2.isEmpty()) {
                    jVar = null;
                } else {
                    jVar = (j) t.N(list2);
                }
                if (jVar == null) {
                    a10 = -1;
                } else {
                    a10 = gVar3.h.a(jVar.f31994d);
                }
                long j15 = j14 - j10;
                int i11 = a10;
                long j16 = gVar3.f23868r;
                if (j16 != -9223372036854775807L) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11) {
                    j12 = j16 - j10;
                } else {
                    j12 = -9223372036854775807L;
                }
                if (jVar != null && !gVar3.f23866p) {
                    bVar = bVar4;
                    long j17 = jVar.h - jVar.f31997g;
                    j15 = Math.max(0L, j15 - j17);
                    if (j12 != -9223372036854775807L) {
                        j13 = Math.max(0L, j12 - j17);
                        j jVar6 = jVar;
                        gVar3.f23867q.m(j10, j15, j13, list2, gVar3.a(jVar, j14));
                        n10 = gVar3.f23867q.n();
                        if (i11 == n10) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        Uri[] uriArr = gVar3.f23856e;
                        uri = uriArr[n10];
                        hlsPlaylistTracker = gVar3.f23858g;
                        if (hlsPlaylistTracker.b(uri)) {
                            g.b bVar5 = bVar;
                            bVar5.f23873c = uri;
                            gVar3.f23869s &= uri.equals(gVar3.f23865o);
                            gVar3.f23865o = uri;
                            bVar3 = bVar5;
                        } else {
                            g.b bVar6 = bVar;
                            androidx.media3.exoplayer.hls.playlist.c m4 = hlsPlaylistTracker.m(true, uri);
                            m4.getClass();
                            gVar3.f23866p = m4.f25545c;
                            boolean z24 = m4.f4757o;
                            long j18 = m4.h;
                            if (z24) {
                                f10 = -9223372036854775807L;
                            } else {
                                f10 = (m4.u + j18) - hlsPlaylistTracker.f();
                            }
                            gVar3.f23868r = f10;
                            long f11 = j18 - hlsPlaylistTracker.f();
                            g.b bVar7 = bVar6;
                            Pair<Long, Integer> c10 = gVar3.c(jVar6, z12, m4, f11, j14);
                            long longValue = ((Long) c10.first).longValue();
                            int intValue = ((Integer) c10.second).intValue();
                            if (longValue < m4.f4753k) {
                                jVar2 = jVar6;
                                if (jVar2 != null && z12) {
                                    uri = uriArr[i11];
                                    m4 = hlsPlaylistTracker.m(true, uri);
                                    m4.getClass();
                                    f11 = m4.h - hlsPlaylistTracker.f();
                                    Pair<Long, Integer> c11 = gVar3.c(jVar2, false, m4, f11, j14);
                                    longValue = ((Long) c11.first).longValue();
                                    intValue = ((Integer) c11.second).intValue();
                                    n10 = i11;
                                }
                            } else {
                                jVar2 = jVar6;
                            }
                            long j19 = m4.f4753k;
                            if (longValue < j19) {
                                gVar3.f23864n = new BehindLiveWindowException();
                            } else {
                                int i12 = (int) (longValue - j19);
                                xd.t tVar = m4.f4760r;
                                int size = tVar.size();
                                xd.t tVar2 = m4.f4761s;
                                if (i12 == size) {
                                    if (intValue == -1) {
                                        intValue = 0;
                                    }
                                    if (intValue < tVar2.size()) {
                                        eVar = new g.e((c.d) tVar2.get(intValue), longValue, intValue);
                                        if (eVar != null) {
                                            if (!m4.f4757o) {
                                                bVar7.f23873c = uri;
                                                gVar3.f23869s &= uri.equals(gVar3.f23865o);
                                                gVar3.f23865o = uri;
                                            } else {
                                                bVar2 = bVar7;
                                                if (!z10 && !tVar.isEmpty()) {
                                                    jVar3 = jVar2;
                                                    eVar = new g.e((c.d) t.N(tVar), (m4.f4753k + tVar.size()) - 1, -1);
                                                } else {
                                                    bVar2.f23872b = true;
                                                    bVar7 = bVar2;
                                                }
                                            }
                                        } else {
                                            jVar3 = jVar2;
                                            bVar2 = bVar7;
                                        }
                                        gVar3.f23869s = false;
                                        gVar3.f23865o = null;
                                        c0046c = eVar.f23877a.f4770b;
                                        String str3 = m4.f25543a;
                                        if (c0046c == null && (str2 = c0046c.f4775i) != null) {
                                            uri2 = w.d(str3, str2);
                                        } else {
                                            uri2 = null;
                                        }
                                        d5 = gVar3.d(n10, uri2);
                                        bVar2.f23871a = d5;
                                        if (d5 == null) {
                                            c.d dVar2 = eVar.f23877a;
                                            if (dVar2 != null && (str = dVar2.f4775i) != null) {
                                                uri3 = w.d(str3, str);
                                            } else {
                                                uri3 = null;
                                            }
                                            g.a d10 = gVar3.d(n10, uri3);
                                            bVar2.f23871a = d10;
                                            if (d10 == null) {
                                                if (jVar3 == null) {
                                                    AtomicInteger atomicInteger = j.L;
                                                    jVar4 = jVar3;
                                                } else {
                                                    jVar4 = jVar3;
                                                    if (!uri.equals(jVar4.f23884m) || !jVar4.H) {
                                                        long j20 = dVar2.f4773e + f11;
                                                        boolean z25 = dVar2 instanceof c.a;
                                                        bVar7 = bVar2;
                                                        boolean z26 = m4.f25545c;
                                                        if (z25) {
                                                            if (!((c.a) dVar2).f4764t && (eVar.f23879c != 0 || !z26)) {
                                                                z26 = false;
                                                            } else {
                                                                z26 = true;
                                                            }
                                                        }
                                                        uri4 = uri;
                                                        if (z26 && j20 >= jVar4.h) {
                                                            z13 = false;
                                                        } else {
                                                            z13 = true;
                                                        }
                                                        z14 = z13;
                                                        z15 = eVar.f23880d;
                                                        if (z14 || !z15) {
                                                            i iVar = gVar3.f23852a;
                                                            androidx.media3.common.i iVar2 = gVar3.f23857f[n10];
                                                            List<androidx.media3.common.i> list3 = gVar3.f23859i;
                                                            int p10 = gVar3.f23867q.p();
                                                            Object r10 = gVar3.f23867q.r();
                                                            boolean z27 = gVar3.f23862l;
                                                            f fVar = gVar3.f23860j;
                                                            if (uri3 != null) {
                                                                fVar.getClass();
                                                                bArr = null;
                                                            } else {
                                                                bArr = fVar.f23851a.get(uri3);
                                                            }
                                                            if (uri2 != null) {
                                                                bArr2 = null;
                                                            } else {
                                                                bArr2 = fVar.f23851a.get(uri2);
                                                            }
                                                            i0 i0Var = gVar3.f23861k;
                                                            AtomicInteger atomicInteger2 = j.L;
                                                            Map emptyMap = Collections.emptyMap();
                                                            Uri d11 = w.d(str3, dVar2.f4769a);
                                                            long j21 = dVar2.f4777q;
                                                            g.e eVar3 = eVar;
                                                            jVar5 = jVar4;
                                                            long j22 = dVar2.f4778r;
                                                            if (!z15) {
                                                                i10 = 8;
                                                                z16 = z27;
                                                            } else {
                                                                z16 = z27;
                                                                i10 = 0;
                                                            }
                                                            ac.g.k(d11, "The uri must be set.");
                                                            e2.d dVar3 = new e2.d(d11, 0L, 1, null, emptyMap, j21, j22, null, i10, null);
                                                            if (bArr == null) {
                                                                z17 = true;
                                                            } else {
                                                                z17 = false;
                                                            }
                                                            if (!z17) {
                                                                String str4 = dVar2.f4776p;
                                                                str4.getClass();
                                                                bArr3 = j.f(str4);
                                                            } else {
                                                                bArr3 = null;
                                                            }
                                                            androidx.media3.datasource.a aVar4 = gVar3.f23853b;
                                                            if (bArr == null) {
                                                                bArr3.getClass();
                                                                aVar = new n2.a(aVar4, bArr, bArr3);
                                                            } else {
                                                                aVar = aVar4;
                                                            }
                                                            c0046c2 = dVar2.f4770b;
                                                            if (c0046c2 == null) {
                                                                if (bArr2 != null) {
                                                                    z22 = true;
                                                                } else {
                                                                    z22 = false;
                                                                }
                                                                if (z22) {
                                                                    String str5 = c0046c2.f4776p;
                                                                    str5.getClass();
                                                                    bArr4 = j.f(str5);
                                                                } else {
                                                                    bArr4 = null;
                                                                }
                                                                gVar = gVar3;
                                                                z18 = z15;
                                                                dVar = new e2.d(w.d(str3, c0046c2.f4769a), c0046c2.f4777q, c0046c2.f4778r);
                                                                if (bArr2 != null) {
                                                                    bArr4.getClass();
                                                                    aVar3 = new n2.a(aVar4, bArr2, bArr4);
                                                                } else {
                                                                    aVar3 = aVar4;
                                                                }
                                                                z19 = z22;
                                                                aVar2 = aVar3;
                                                            } else {
                                                                gVar = gVar3;
                                                                z18 = z15;
                                                                dVar = null;
                                                                aVar2 = null;
                                                                z19 = false;
                                                            }
                                                            long j23 = f11 + dVar2.f4773e;
                                                            long j24 = j23 + dVar2.f4771c;
                                                            int i13 = m4.f4752j + dVar2.f4772d;
                                                            if (jVar5 == null) {
                                                                e2.d dVar4 = jVar5.f23888q;
                                                                if (dVar != dVar4 && (dVar == null || dVar4 == null || !dVar.f12412a.equals(dVar4.f12412a) || dVar.f12417f != dVar4.f12417f)) {
                                                                    z20 = false;
                                                                } else {
                                                                    z20 = true;
                                                                }
                                                                uri5 = uri4;
                                                                if (uri5.equals(jVar5.f23884m) && jVar5.H) {
                                                                    z21 = true;
                                                                } else {
                                                                    z21 = false;
                                                                }
                                                                if (z20 && z21 && !jVar5.J && jVar5.f23883l == i13) {
                                                                    kVar2 = jVar5.C;
                                                                } else {
                                                                    kVar2 = null;
                                                                }
                                                                m3.g gVar4 = jVar5.f23895y;
                                                                qVar = jVar5.f23896z;
                                                                gVar2 = gVar4;
                                                                kVar = kVar2;
                                                            } else {
                                                                uri5 = uri4;
                                                                gVar2 = new m3.g(null);
                                                                kVar = null;
                                                                qVar = new d2.q(10);
                                                            }
                                                            long j25 = eVar3.f23878b;
                                                            int i14 = eVar3.f23879c;
                                                            boolean z28 = !z18;
                                                            boolean z29 = dVar2.f4779s;
                                                            SparseArray sparseArray = (SparseArray) gVar.f23855d.f23956a;
                                                            vVar = (v) sparseArray.get(i13);
                                                            if (vVar == null) {
                                                                vVar = new v(9223372036854775806L);
                                                                sparseArray.put(i13, vVar);
                                                            }
                                                            j jVar7 = new j(iVar, aVar, dVar3, iVar2, z17, aVar2, dVar, z19, uri5, list3, p10, r10, j23, j24, j25, i14, z28, i13, z29, z16, vVar, dVar2.f4774f, kVar, gVar2, qVar, z14, i0Var);
                                                            bVar3 = bVar7;
                                                            bVar3.f23871a = jVar7;
                                                        }
                                                    }
                                                }
                                                bVar7 = bVar2;
                                                uri4 = uri;
                                                z14 = false;
                                                z15 = eVar.f23880d;
                                                if (z14) {
                                                }
                                                i iVar3 = gVar3.f23852a;
                                                androidx.media3.common.i iVar22 = gVar3.f23857f[n10];
                                                List<androidx.media3.common.i> list32 = gVar3.f23859i;
                                                int p102 = gVar3.f23867q.p();
                                                Object r102 = gVar3.f23867q.r();
                                                boolean z272 = gVar3.f23862l;
                                                f fVar2 = gVar3.f23860j;
                                                if (uri3 != null) {
                                                }
                                                if (uri2 != null) {
                                                }
                                                i0 i0Var2 = gVar3.f23861k;
                                                AtomicInteger atomicInteger22 = j.L;
                                                Map emptyMap2 = Collections.emptyMap();
                                                Uri d112 = w.d(str3, dVar2.f4769a);
                                                long j212 = dVar2.f4777q;
                                                g.e eVar32 = eVar;
                                                jVar5 = jVar4;
                                                long j222 = dVar2.f4778r;
                                                if (!z15) {
                                                }
                                                ac.g.k(d112, "The uri must be set.");
                                                e2.d dVar32 = new e2.d(d112, 0L, 1, null, emptyMap2, j212, j222, null, i10, null);
                                                if (bArr == null) {
                                                }
                                                if (!z17) {
                                                }
                                                androidx.media3.datasource.a aVar42 = gVar3.f23853b;
                                                if (bArr == null) {
                                                }
                                                c0046c2 = dVar2.f4770b;
                                                if (c0046c2 == null) {
                                                }
                                                long j232 = f11 + dVar2.f4773e;
                                                long j242 = j232 + dVar2.f4771c;
                                                int i132 = m4.f4752j + dVar2.f4772d;
                                                if (jVar5 == null) {
                                                }
                                                long j252 = eVar32.f23878b;
                                                int i142 = eVar32.f23879c;
                                                boolean z282 = !z18;
                                                boolean z292 = dVar2.f4779s;
                                                SparseArray sparseArray2 = (SparseArray) gVar.f23855d.f23956a;
                                                vVar = (v) sparseArray2.get(i132);
                                                if (vVar == null) {
                                                }
                                                j jVar72 = new j(iVar3, aVar, dVar32, iVar22, z17, aVar2, dVar, z19, uri5, list32, p102, r102, j232, j242, j252, i142, z282, i132, z292, z16, vVar, dVar2.f4774f, kVar, gVar2, qVar, z14, i0Var2);
                                                bVar3 = bVar7;
                                                bVar3.f23871a = jVar72;
                                            }
                                        }
                                        bVar7 = bVar2;
                                    }
                                    eVar = null;
                                    if (eVar != null) {
                                    }
                                    gVar3.f23869s = false;
                                    gVar3.f23865o = null;
                                    c0046c = eVar.f23877a.f4770b;
                                    String str32 = m4.f25543a;
                                    if (c0046c == null) {
                                    }
                                    uri2 = null;
                                    d5 = gVar3.d(n10, uri2);
                                    bVar2.f23871a = d5;
                                    if (d5 == null) {
                                    }
                                    bVar7 = bVar2;
                                } else {
                                    c.C0046c c0046c3 = (c.C0046c) tVar.get(i12);
                                    if (intValue == -1) {
                                        eVar2 = new g.e(c0046c3, longValue, -1);
                                    } else if (intValue < c0046c3.u.size()) {
                                        eVar2 = new g.e((c.d) c0046c3.u.get(intValue), longValue, intValue);
                                    } else {
                                        int i15 = i12 + 1;
                                        if (i15 < tVar.size()) {
                                            eVar = new g.e((c.d) tVar.get(i15), longValue + 1, -1);
                                        } else {
                                            if (!tVar2.isEmpty()) {
                                                eVar = new g.e((c.d) tVar2.get(0), longValue + 1, 0);
                                            }
                                            eVar = null;
                                        }
                                        if (eVar != null) {
                                        }
                                        gVar3.f23869s = false;
                                        gVar3.f23865o = null;
                                        c0046c = eVar.f23877a.f4770b;
                                        String str322 = m4.f25543a;
                                        if (c0046c == null) {
                                        }
                                        uri2 = null;
                                        d5 = gVar3.d(n10, uri2);
                                        bVar2.f23871a = d5;
                                        if (d5 == null) {
                                        }
                                        bVar7 = bVar2;
                                    }
                                    eVar = eVar2;
                                    if (eVar != null) {
                                    }
                                    gVar3.f23869s = false;
                                    gVar3.f23865o = null;
                                    c0046c = eVar.f23877a.f4770b;
                                    String str3222 = m4.f25543a;
                                    if (c0046c == null) {
                                    }
                                    uri2 = null;
                                    d5 = gVar3.d(n10, uri2);
                                    bVar2.f23871a = d5;
                                    if (d5 == null) {
                                    }
                                    bVar7 = bVar2;
                                }
                            }
                            bVar3 = bVar7;
                        }
                        z23 = bVar3.f23872b;
                        u2.e eVar4 = bVar3.f23871a;
                        Uri uri6 = bVar3.f23873c;
                        if (!z23) {
                            this.Y = -9223372036854775807L;
                            this.f23921b0 = true;
                            return true;
                        }
                        if (eVar4 == null) {
                            if (uri6 != null) {
                                l.this.f23898b.l(uri6);
                                return false;
                            }
                            return false;
                        }
                        if (eVar4 instanceof j) {
                            j jVar8 = (j) eVar4;
                            this.f23928f0 = jVar8;
                            this.N = jVar8.f31994d;
                            this.Y = -9223372036854775807L;
                            this.f23935v.add(jVar8);
                            t.b bVar8 = xd.t.f35504b;
                            t.a aVar5 = new t.a();
                            for (c cVar2 : this.D) {
                                aVar5.b(Integer.valueOf(cVar2.f5159q + cVar2.f5158p));
                            }
                            n0 e10 = aVar5.e();
                            jVar8.D = this;
                            jVar8.I = e10;
                            for (c cVar3 : this.D) {
                                cVar3.getClass();
                                cVar3.C = jVar8.f23882k;
                                if (jVar8.f23885n) {
                                    cVar3.G = true;
                                }
                            }
                        }
                        this.C = eVar4;
                        this.f23933s.n(new t2.j(eVar4.f31991a, eVar4.f31992b, loader.f(eVar4, this, this.f23931q.b(eVar4.f31993c))), eVar4.f31993c, this.f23920b, eVar4.f31994d, eVar4.f31995e, eVar4.f31996f, eVar4.f31997g, eVar4.h);
                        return true;
                    }
                } else {
                    bVar = bVar4;
                }
                j13 = j12;
                j jVar62 = jVar;
                gVar3.f23867q.m(j10, j15, j13, list2, gVar3.a(jVar, j14));
                n10 = gVar3.f23867q.n();
                if (i11 == n10) {
                }
                Uri[] uriArr2 = gVar3.f23856e;
                uri = uriArr2[n10];
                hlsPlaylistTracker = gVar3.f23858g;
                if (hlsPlaylistTracker.b(uri)) {
                }
                z23 = bVar3.f23872b;
                u2.e eVar42 = bVar3.f23871a;
                Uri uri62 = bVar3.f23873c;
                if (!z23) {
                }
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.q
    public final boolean f() {
        return this.f23932r.d();
    }

    @Override // androidx.media3.exoplayer.source.q
    public final long g() {
        long j10;
        if (this.f23921b0) {
            return Long.MIN_VALUE;
        }
        if (C()) {
            return this.Y;
        }
        long j11 = this.X;
        j A = A();
        if (!A.H) {
            ArrayList<j> arrayList = this.f23935v;
            if (arrayList.size() > 1) {
                A = arrayList.get(arrayList.size() - 2);
            } else {
                A = null;
            }
        }
        if (A != null) {
            j11 = Math.max(j11, A.h);
        }
        if (this.K) {
            for (c cVar : this.D) {
                synchronized (cVar) {
                    j10 = cVar.f5163v;
                }
                j11 = Math.max(j11, j10);
            }
        }
        return j11;
    }

    @Override // androidx.media3.exoplayer.source.q
    public final void h(long j10) {
        int size;
        boolean b9;
        Loader loader = this.f23932r;
        if (!loader.b() && !C()) {
            boolean d5 = loader.d();
            g gVar = this.f23924d;
            List<j> list = this.f23936w;
            if (d5) {
                this.C.getClass();
                u2.e eVar = this.C;
                if (gVar.f23864n != null) {
                    b9 = false;
                } else {
                    b9 = gVar.f23867q.b(j10, eVar, list);
                }
                if (b9) {
                    loader.a();
                    return;
                }
                return;
            }
            int size2 = list.size();
            while (size2 > 0) {
                int i10 = size2 - 1;
                if (gVar.b(list.get(i10)) != 2) {
                    break;
                } else {
                    size2 = i10;
                }
            }
            if (size2 < list.size()) {
                z(size2);
            }
            if (gVar.f23864n == null && gVar.f23867q.length() >= 2) {
                size = gVar.f23867q.l(j10, list);
            } else {
                size = list.size();
            }
            if (size < this.f23935v.size()) {
                z(size);
            }
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public final void i() {
        for (c cVar : this.D) {
            cVar.w(true);
            DrmSession drmSession = cVar.h;
            if (drmSession != null) {
                drmSession.d(cVar.f5148e);
                cVar.h = null;
                cVar.f5150g = null;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00eb  */
    @Override // androidx.media3.exoplayer.upstream.Loader.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Loader.b k(u2.e eVar, long j10, long j11, IOException iOException, int i10) {
        boolean z10;
        Loader.b bVar;
        Loader.b bVar2;
        boolean z11;
        int i11;
        u2.e eVar2 = eVar;
        boolean z12 = eVar2 instanceof j;
        if (z12 && !((j) eVar2).K && (iOException instanceof HttpDataSource.InvalidResponseCodeException) && ((i11 = ((HttpDataSource.InvalidResponseCodeException) iOException).f4341d) == 410 || i11 == 404)) {
            return Loader.f5202d;
        }
        long j12 = eVar2.f31998i.f12424b;
        e2.h hVar = eVar2.f31998i;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        y.U(eVar2.f31997g);
        y.U(eVar2.h);
        b.c cVar = new b.c(iOException, i10);
        g gVar = this.f23924d;
        b.a a10 = w2.m.a(gVar.f23867q);
        androidx.media3.exoplayer.upstream.b bVar3 = this.f23931q;
        b.C0052b c10 = bVar3.c(a10, cVar);
        boolean z13 = false;
        if (c10 != null && c10.f5226a == 2) {
            w2.i iVar = gVar.f23867q;
            z10 = iVar.e(iVar.u(gVar.h.a(eVar2.f31994d)), c10.f5227b);
        } else {
            z10 = false;
        }
        if (z10) {
            if (z12 && j12 == 0) {
                ArrayList<j> arrayList = this.f23935v;
                if (arrayList.remove(arrayList.size() - 1) == eVar2) {
                    z13 = true;
                }
                ac.g.i(z13);
                if (arrayList.isEmpty()) {
                    this.Y = this.X;
                } else {
                    ((j) aj.t.N(arrayList)).J = true;
                }
            }
            bVar = Loader.f5203e;
        } else {
            long a11 = bVar3.a(cVar);
            if (a11 != -9223372036854775807L) {
                bVar2 = new Loader.b(0, a11);
                z11 = !bVar2.a();
                this.f23933s.j(jVar, eVar2.f31993c, this.f23920b, eVar2.f31994d, eVar2.f31995e, eVar2.f31996f, eVar2.f31997g, eVar2.h, iOException, z11);
                if (z11) {
                    this.C = null;
                }
                if (z10) {
                    if (!this.L) {
                        e(this.X);
                    } else {
                        ((l.a) this.f23922c).c(this);
                    }
                }
                return bVar2;
            }
            bVar = Loader.f5204f;
        }
        bVar2 = bVar;
        z11 = !bVar2.a();
        this.f23933s.j(jVar, eVar2.f31993c, this.f23920b, eVar2.f31994d, eVar2.f31995e, eVar2.f31996f, eVar2.f31997g, eVar2.h, iOException, z11);
        if (z11) {
        }
        if (z10) {
        }
        return bVar2;
    }

    @Override // b3.p
    public final void o() {
        this.f23923c0 = true;
        this.f23939z.post(this.f23938y);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.a
    public final void s(u2.e eVar, long j10, long j11) {
        u2.e eVar2 = eVar;
        this.C = null;
        g gVar = this.f23924d;
        gVar.getClass();
        if (eVar2 instanceof g.a) {
            g.a aVar = (g.a) eVar2;
            gVar.f23863m = aVar.f32029j;
            Uri uri = aVar.f31992b.f12412a;
            byte[] bArr = aVar.f23870l;
            bArr.getClass();
            f fVar = gVar.f23860j;
            fVar.getClass();
            uri.getClass();
            fVar.f23851a.put(uri, bArr);
        }
        long j12 = eVar2.f31991a;
        e2.h hVar = eVar2.f31998i;
        Uri uri2 = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        this.f23931q.getClass();
        this.f23933s.h(jVar, eVar2.f31993c, this.f23920b, eVar2.f31994d, eVar2.f31995e, eVar2.f31996f, eVar2.f31997g, eVar2.h);
        if (!this.L) {
            e(this.X);
        } else {
            ((l.a) this.f23922c).c(this);
        }
    }

    @Override // b3.p
    public final f0 t(int i10, int i11) {
        f0 f0Var;
        Integer valueOf = Integer.valueOf(i11);
        Set<Integer> set = g0;
        boolean contains = set.contains(valueOf);
        HashSet hashSet = this.F;
        SparseIntArray sparseIntArray = this.G;
        boolean z10 = false;
        if (contains) {
            ac.g.c(set.contains(Integer.valueOf(i11)));
            int i12 = sparseIntArray.get(i11, -1);
            if (i12 != -1) {
                if (hashSet.add(Integer.valueOf(i11))) {
                    this.E[i12] = i10;
                }
                if (this.E[i12] == i10) {
                    f0Var = this.D[i12];
                } else {
                    f0Var = w(i10, i11);
                }
            }
            f0Var = null;
        } else {
            int i13 = 0;
            while (true) {
                f0[] f0VarArr = this.D;
                if (i13 >= f0VarArr.length) {
                    break;
                }
                if (this.E[i13] == i10) {
                    f0Var = f0VarArr[i13];
                    break;
                }
                i13++;
            }
        }
        if (f0Var == null) {
            if (this.f23923c0) {
                return w(i10, i11);
            }
            int length = this.D.length;
            if (i11 == 1 || i11 == 2) {
                z10 = true;
            }
            c cVar = new c(this.f23926e, this.f23929i, this.f23930p, this.B);
            cVar.f5162t = this.X;
            if (z10) {
                cVar.I = this.e0;
                cVar.f5167z = true;
            }
            long j10 = this.f23925d0;
            if (cVar.F != j10) {
                cVar.F = j10;
                cVar.f5167z = true;
            }
            j jVar = this.f23928f0;
            if (jVar != null) {
                cVar.C = jVar.f23882k;
            }
            cVar.f5149f = this;
            int i14 = length + 1;
            int[] copyOf = Arrays.copyOf(this.E, i14);
            this.E = copyOf;
            copyOf[length] = i10;
            c[] cVarArr = this.D;
            int i15 = y.f11361a;
            Object[] copyOf2 = Arrays.copyOf(cVarArr, cVarArr.length + 1);
            copyOf2[cVarArr.length] = cVar;
            this.D = (c[]) copyOf2;
            boolean[] copyOf3 = Arrays.copyOf(this.W, i14);
            this.W = copyOf3;
            copyOf3[length] = z10;
            this.U |= z10;
            hashSet.add(Integer.valueOf(i11));
            sparseIntArray.append(i11, length);
            if (B(i11) > B(this.I)) {
                this.J = length;
                this.I = i11;
            }
            this.V = Arrays.copyOf(this.V, i14);
            f0Var = cVar;
        }
        if (i11 == 5) {
            if (this.H == null) {
                this.H = new b(f0Var, this.f23934t);
            }
            return this.H;
        }
        return f0Var;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.a
    public final void v(u2.e eVar, long j10, long j11, boolean z10) {
        u2.e eVar2 = eVar;
        this.C = null;
        long j12 = eVar2.f31991a;
        e2.h hVar = eVar2.f31998i;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        this.f23931q.getClass();
        this.f23933s.e(jVar, eVar2.f31993c, this.f23920b, eVar2.f31994d, eVar2.f31995e, eVar2.f31996f, eVar2.f31997g, eVar2.h);
        if (!z10) {
            if (C() || this.M == 0) {
                G();
            }
            if (this.M > 0) {
                ((l.a) this.f23922c).c(this);
            }
        }
    }

    public final s x(u[] uVarArr) {
        for (int i10 = 0; i10 < uVarArr.length; i10++) {
            u uVar = uVarArr[i10];
            androidx.media3.common.i[] iVarArr = new androidx.media3.common.i[uVar.f4240a];
            for (int i11 = 0; i11 < uVar.f4240a; i11++) {
                androidx.media3.common.i iVar = uVar.f4243d[i11];
                iVarArr[i11] = iVar.b(this.f23929i.d(iVar));
            }
            uVarArr[i10] = new u(uVar.f4241b, iVarArr);
        }
        return new s(uVarArr);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0049, code lost:
    
        r4 = false;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void z(int i10) {
        ArrayList<j> arrayList;
        boolean z10;
        ac.g.i(!this.f23932r.d());
        int i11 = i10;
        while (true) {
            arrayList = this.f23935v;
            if (i11 < arrayList.size()) {
                int i12 = i11;
                while (true) {
                    if (i12 < arrayList.size()) {
                        if (arrayList.get(i12).f23885n) {
                            break;
                        } else {
                            i12++;
                        }
                    } else {
                        j jVar = arrayList.get(i11);
                        for (int i13 = 0; i13 < this.D.length; i13++) {
                            int g4 = jVar.g(i13);
                            c cVar = this.D[i13];
                            if (cVar.f5159q + cVar.f5161s <= g4) {
                            }
                        }
                        z10 = true;
                    }
                }
                if (z10) {
                    break;
                } else {
                    i11++;
                }
            } else {
                i11 = -1;
                break;
            }
        }
        if (i11 == -1) {
            return;
        }
        long j10 = A().h;
        j jVar2 = arrayList.get(i11);
        y.P(i11, arrayList.size(), arrayList);
        for (int i14 = 0; i14 < this.D.length; i14++) {
            this.D[i14].k(jVar2.g(i14));
        }
        if (arrayList.isEmpty()) {
            this.Y = this.X;
        } else {
            ((j) aj.t.N(arrayList)).J = true;
        }
        this.f23921b0 = false;
        int i15 = this.I;
        long j11 = jVar2.f31997g;
        j.a aVar = this.f23933s;
        aVar.p(new t2.k(1, i15, null, 3, null, aVar.a(j11), aVar.a(j10)));
    }

    @Override // b3.p
    public final void l(d0 d0Var) {
    }
}
