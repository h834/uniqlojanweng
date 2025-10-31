package n2;

import android.net.Uri;
import android.text.TextUtils;
import androidx.media3.common.i;
import androidx.media3.common.m;
import d2.v;
import d2.y;
import d4.c0;
import i2.i0;
import java.io.EOFException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import n2.n;
import xd.n0;
import xd.t;

/* compiled from: HlsMediaChunk.java */
/* loaded from: classes.dex */
public final class j extends u2.m {
    public static final AtomicInteger L = new AtomicInteger();
    public final boolean A;
    public final boolean B;
    public k C;
    public n D;
    public int E;
    public boolean F;
    public volatile boolean G;
    public boolean H;
    public t<Integer> I;
    public boolean J;
    public boolean K;

    /* renamed from: k, reason: collision with root package name */
    public final int f23882k;

    /* renamed from: l, reason: collision with root package name */
    public final int f23883l;

    /* renamed from: m, reason: collision with root package name */
    public final Uri f23884m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f23885n;

    /* renamed from: o, reason: collision with root package name */
    public final int f23886o;

    /* renamed from: p, reason: collision with root package name */
    public final androidx.media3.datasource.a f23887p;

    /* renamed from: q, reason: collision with root package name */
    public final e2.d f23888q;

    /* renamed from: r, reason: collision with root package name */
    public final k f23889r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f23890s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f23891t;
    public final v u;

    /* renamed from: v, reason: collision with root package name */
    public final i f23892v;

    /* renamed from: w, reason: collision with root package name */
    public final List<androidx.media3.common.i> f23893w;

    /* renamed from: x, reason: collision with root package name */
    public final androidx.media3.common.g f23894x;

    /* renamed from: y, reason: collision with root package name */
    public final m3.g f23895y;

    /* renamed from: z, reason: collision with root package name */
    public final d2.q f23896z;

    public j(i iVar, androidx.media3.datasource.a aVar, e2.d dVar, androidx.media3.common.i iVar2, boolean z10, androidx.media3.datasource.a aVar2, e2.d dVar2, boolean z11, Uri uri, List<androidx.media3.common.i> list, int i10, Object obj, long j10, long j11, long j12, int i11, boolean z12, int i12, boolean z13, boolean z14, v vVar, androidx.media3.common.g gVar, k kVar, m3.g gVar2, d2.q qVar, boolean z15, i0 i0Var) {
        super(aVar, dVar, iVar2, i10, obj, j10, j11, j12);
        boolean z16;
        this.A = z10;
        this.f23886o = i11;
        this.K = z12;
        this.f23883l = i12;
        this.f23888q = dVar2;
        this.f23887p = aVar2;
        if (dVar2 != null) {
            z16 = true;
        } else {
            z16 = false;
        }
        this.F = z16;
        this.B = z11;
        this.f23884m = uri;
        this.f23890s = z14;
        this.u = vVar;
        this.f23891t = z13;
        this.f23892v = iVar;
        this.f23893w = list;
        this.f23894x = gVar;
        this.f23889r = kVar;
        this.f23895y = gVar2;
        this.f23896z = qVar;
        this.f23885n = z15;
        t.b bVar = t.f35504b;
        this.I = n0.f35468e;
        this.f23882k = L.getAndIncrement();
    }

    public static byte[] f(String str) {
        int i10;
        if (fe.b.p(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        if (byteArray.length > 16) {
            i10 = byteArray.length - 16;
        } else {
            i10 = 0;
        }
        System.arraycopy(byteArray, i10, bArr, (16 - byteArray.length) + i10, byteArray.length - i10);
        return bArr;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.d
    public final void a() {
        k kVar;
        boolean z10;
        this.D.getClass();
        if (this.C == null && (kVar = this.f23889r) != null) {
            b3.n nVar = ((b) kVar).f23845a;
            if (!(nVar instanceof c0) && !(nVar instanceof s3.e)) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                this.C = kVar;
                this.F = false;
            }
        }
        if (this.F) {
            androidx.media3.datasource.a aVar = this.f23887p;
            aVar.getClass();
            e2.d dVar = this.f23888q;
            dVar.getClass();
            e(aVar, dVar, this.B, false);
            this.E = 0;
            this.F = false;
        }
        if (!this.G) {
            if (!this.f23891t) {
                e(this.f31998i, this.f31992b, this.A, true);
            }
            this.H = !this.G;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.d
    public final void b() {
        this.G = true;
    }

    @Override // u2.m
    public final boolean d() {
        throw null;
    }

    public final void e(androidx.media3.datasource.a aVar, e2.d dVar, boolean z10, boolean z11) {
        e2.d a10;
        boolean z12;
        long j10;
        long j11;
        boolean z13;
        boolean z14;
        if (z10) {
            if (this.E != 0) {
                z14 = true;
            } else {
                z14 = false;
            }
            z12 = z14;
            a10 = dVar;
        } else {
            a10 = dVar.a(this.E);
            z12 = false;
        }
        try {
            b3.i h = h(aVar, a10, z11);
            if (z12) {
                h.j(this.E);
            }
            while (!this.G) {
                try {
                    try {
                        if (((b) this.C).f23845a.h(h, b.f23844d) == 0) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                        if (!z13) {
                            break;
                        }
                    } catch (EOFException e10) {
                        if ((this.f31994d.f3966e & 16384) != 0) {
                            ((b) this.C).f23845a.f(0L, 0L);
                            j10 = h.f6500d;
                            j11 = dVar.f12417f;
                        } else {
                            throw e10;
                        }
                    }
                } catch (Throwable th2) {
                    this.E = (int) (h.f6500d - dVar.f12417f);
                    throw th2;
                }
            }
            j10 = h.f6500d;
            j11 = dVar.f12417f;
            this.E = (int) (j10 - j11);
        } finally {
            mp.t.i(aVar);
        }
    }

    public final int g(int i10) {
        ac.g.i(!this.f23885n);
        if (i10 >= this.I.size()) {
            return 0;
        }
        return this.I.get(i10).intValue();
    }

    public final b3.i h(androidx.media3.datasource.a aVar, e2.d dVar, boolean z10) {
        boolean z11;
        int i10;
        long j10;
        long j11;
        b bVar;
        b bVar2;
        ArrayList arrayList;
        b3.n aVar2;
        boolean z12;
        boolean z13;
        int i11;
        List<androidx.media3.common.i> emptyList;
        List<androidx.media3.common.i> singletonList;
        int i12;
        boolean z14;
        boolean z15;
        int i13;
        long j12;
        boolean z16;
        b3.n dVar2;
        long a10 = aVar.a(dVar);
        int i14 = 1;
        if (z10) {
            try {
                v vVar = this.u;
                boolean z17 = this.f23890s;
                long j13 = this.f31997g;
                synchronized (vVar) {
                    if (vVar.f11356a == 9223372036854775806L) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    ac.g.i(z11);
                    if (vVar.f11357b == -9223372036854775807L) {
                        if (z17) {
                            vVar.f11359d.set(Long.valueOf(j13));
                        } else {
                            while (vVar.f11357b == -9223372036854775807L) {
                                vVar.wait();
                            }
                        }
                    }
                }
            } catch (InterruptedException unused) {
                throw new InterruptedIOException();
            }
        }
        b3.i iVar = new b3.i(aVar, dVar.f12417f, a10);
        if (this.C == null) {
            d2.q qVar = this.f23896z;
            iVar.f6502f = 0;
            try {
                qVar.D(10);
                iVar.d(qVar.f11343a, 0, 10, false);
                if (qVar.x() == 4801587) {
                    qVar.H(3);
                    int u = qVar.u();
                    int i15 = u + 10;
                    byte[] bArr = qVar.f11343a;
                    if (i15 > bArr.length) {
                        qVar.D(i15);
                        System.arraycopy(bArr, 0, qVar.f11343a, 0, 10);
                    }
                    iVar.d(qVar.f11343a, 10, u, false);
                    androidx.media3.common.m g4 = this.f23895y.g(qVar.f11343a, u);
                    if (g4 != null) {
                        for (m.b bVar3 : g4.f4174a) {
                            if (bVar3 instanceof m3.k) {
                                m3.k kVar = (m3.k) bVar3;
                                if ("com.apple.streaming.transportStreamTimestamp".equals(kVar.f23098b)) {
                                    System.arraycopy(kVar.f23099c, 0, qVar.f11343a, 0, 8);
                                    qVar.G(0);
                                    qVar.F(8);
                                    j10 = qVar.o() & 8589934591L;
                                    break;
                                }
                            }
                        }
                    }
                }
            } catch (EOFException unused2) {
            }
            j10 = -9223372036854775807L;
            iVar.f6502f = 0;
            k kVar2 = this.f23889r;
            if (kVar2 != null) {
                b bVar4 = (b) kVar2;
                b3.n nVar = bVar4.f23845a;
                if (!(nVar instanceof c0) && !(nVar instanceof s3.e)) {
                    z16 = false;
                } else {
                    z16 = true;
                }
                ac.g.i(!z16);
                b3.n nVar2 = bVar4.f23845a;
                boolean z18 = nVar2 instanceof q;
                v vVar2 = bVar4.f23847c;
                androidx.media3.common.i iVar2 = bVar4.f23846b;
                if (z18) {
                    dVar2 = new q(iVar2.f3964c, vVar2);
                } else if (nVar2 instanceof d4.e) {
                    dVar2 = new d4.e(0);
                } else if (nVar2 instanceof d4.a) {
                    dVar2 = new d4.a();
                } else if (nVar2 instanceof d4.c) {
                    dVar2 = new d4.c();
                } else if (nVar2 instanceof r3.d) {
                    dVar2 = new r3.d();
                } else {
                    throw new IllegalStateException("Unexpected extractor type for recreation: ".concat(nVar2.getClass().getSimpleName()));
                }
                bVar2 = new b(dVar2, iVar2, vVar2);
                j11 = j10;
                i10 = 0;
            } else {
                i iVar3 = this.f23892v;
                Uri uri = dVar.f12412a;
                androidx.media3.common.i iVar4 = this.f31994d;
                List<androidx.media3.common.i> list = this.f23893w;
                v vVar3 = this.u;
                Map<String, List<String>> b9 = aVar.b();
                ((d) iVar3).getClass();
                int P = aj.t.P(iVar4.f3973t);
                int Q = aj.t.Q(b9);
                int R = aj.t.R(uri);
                ArrayList arrayList2 = new ArrayList(7);
                d.a(P, arrayList2);
                d.a(Q, arrayList2);
                d.a(R, arrayList2);
                int[] iArr = d.f23849b;
                int i16 = 0;
                for (int i17 = 7; i16 < i17; i17 = 7) {
                    d.a(iArr[i16], arrayList2);
                    i16++;
                }
                iVar.f6502f = 0;
                int i18 = 0;
                b3.n nVar3 = null;
                while (true) {
                    if (i18 < arrayList2.size()) {
                        int intValue = ((Integer) arrayList2.get(i18)).intValue();
                        if (intValue != 0) {
                            if (intValue != i14) {
                                if (intValue != 2) {
                                    if (intValue != 7) {
                                        if (intValue != 8) {
                                            if (intValue != 11) {
                                                if (intValue != 13) {
                                                    j11 = j10;
                                                    arrayList = arrayList2;
                                                    aVar2 = null;
                                                } else {
                                                    aVar2 = new q(iVar4.f3964c, vVar3);
                                                    j11 = j10;
                                                    arrayList = arrayList2;
                                                }
                                            } else {
                                                if (list != null) {
                                                    i12 = 48;
                                                    arrayList = arrayList2;
                                                    singletonList = list;
                                                } else {
                                                    i.a aVar3 = new i.a();
                                                    aVar3.f3988k = "application/cea-608";
                                                    arrayList = arrayList2;
                                                    singletonList = Collections.singletonList(new androidx.media3.common.i(aVar3));
                                                    i12 = 16;
                                                }
                                                String str = iVar4.f3970q;
                                                if (!TextUtils.isEmpty(str)) {
                                                    j11 = j10;
                                                    if (a2.n.c(str, "audio/mp4a-latm") != null) {
                                                        z14 = true;
                                                    } else {
                                                        z14 = false;
                                                    }
                                                    if (!z14) {
                                                        i12 |= 2;
                                                    }
                                                    if (a2.n.c(str, "video/avc") != null) {
                                                        z15 = true;
                                                    } else {
                                                        z15 = false;
                                                    }
                                                    if (!z15) {
                                                        i12 |= 4;
                                                    }
                                                } else {
                                                    j11 = j10;
                                                }
                                                aVar2 = new c0(2, vVar3, new d4.g(i12, singletonList));
                                            }
                                        } else {
                                            j11 = j10;
                                            arrayList = arrayList2;
                                            androidx.media3.common.m mVar = iVar4.f3971r;
                                            if (mVar != null) {
                                                int i19 = 0;
                                                while (true) {
                                                    m.b[] bVarArr = mVar.f4174a;
                                                    if (i19 >= bVarArr.length) {
                                                        break;
                                                    }
                                                    m.b bVar5 = bVarArr[i19];
                                                    if (bVar5 instanceof o) {
                                                        z13 = !((o) bVar5).f23949c.isEmpty();
                                                        break;
                                                    }
                                                    i19++;
                                                }
                                            }
                                            z13 = false;
                                            if (z13) {
                                                i11 = 4;
                                            } else {
                                                i11 = 0;
                                            }
                                            if (list != null) {
                                                emptyList = list;
                                            } else {
                                                emptyList = Collections.emptyList();
                                            }
                                            aVar2 = new s3.e(i11, vVar3, null, emptyList);
                                        }
                                    } else {
                                        j11 = j10;
                                        arrayList = arrayList2;
                                        aVar2 = new r3.d(0L);
                                    }
                                } else {
                                    j11 = j10;
                                    arrayList = arrayList2;
                                    aVar2 = new d4.e(0);
                                }
                            } else {
                                j11 = j10;
                                arrayList = arrayList2;
                                aVar2 = new d4.c();
                            }
                        } else {
                            j11 = j10;
                            arrayList = arrayList2;
                            aVar2 = new d4.a();
                        }
                        aVar2.getClass();
                        b3.n nVar4 = aVar2;
                        try {
                            z12 = nVar4.g(iVar);
                            i10 = 0;
                            iVar.f6502f = 0;
                        } catch (EOFException unused3) {
                            i10 = 0;
                            iVar.f6502f = 0;
                            z12 = false;
                        } catch (Throwable th2) {
                            iVar.f6502f = 0;
                            throw th2;
                        }
                        if (z12) {
                            bVar = new b(nVar4, iVar4, vVar3);
                            break;
                        }
                        if (nVar3 == null && (intValue == P || intValue == Q || intValue == R || intValue == 11)) {
                            nVar3 = nVar4;
                        }
                        i18++;
                        arrayList2 = arrayList;
                        j10 = j11;
                        i14 = 1;
                    } else {
                        j11 = j10;
                        i10 = 0;
                        nVar3.getClass();
                        bVar = new b(nVar3, iVar4, vVar3);
                        break;
                    }
                }
                bVar2 = bVar;
            }
            this.C = bVar2;
            b3.n nVar5 = bVar2.f23845a;
            if (!(nVar5 instanceof d4.e) && !(nVar5 instanceof d4.a) && !(nVar5 instanceof d4.c) && !(nVar5 instanceof r3.d)) {
                i13 = i10;
            } else {
                i13 = 1;
            }
            if (i13 != 0) {
                n nVar6 = this.D;
                if (j11 != -9223372036854775807L) {
                    j12 = this.u.b(j11);
                } else {
                    j12 = this.f31997g;
                }
                if (nVar6.f23925d0 != j12) {
                    nVar6.f23925d0 = j12;
                    n.c[] cVarArr = nVar6.D;
                    int length = cVarArr.length;
                    for (int i20 = i10; i20 < length; i20++) {
                        n.c cVar = cVarArr[i20];
                        if (cVar.F != j12) {
                            cVar.F = j12;
                            cVar.f5167z = true;
                        }
                    }
                }
            } else {
                n nVar7 = this.D;
                if (nVar7.f23925d0 != 0) {
                    nVar7.f23925d0 = 0L;
                    n.c[] cVarArr2 = nVar7.D;
                    int length2 = cVarArr2.length;
                    for (int i21 = i10; i21 < length2; i21++) {
                        n.c cVar2 = cVarArr2[i21];
                        if (cVar2.F != 0) {
                            cVar2.F = 0L;
                            cVar2.f5167z = true;
                        }
                    }
                }
            }
            this.D.F.clear();
            ((b) this.C).f23845a.c(this.D);
        } else {
            i10 = 0;
        }
        n nVar8 = this.D;
        androidx.media3.common.g gVar = this.f23894x;
        if (!y.a(nVar8.e0, gVar)) {
            nVar8.e0 = gVar;
            int i22 = i10;
            while (true) {
                n.c[] cVarArr3 = nVar8.D;
                if (i22 >= cVarArr3.length) {
                    break;
                }
                if (nVar8.W[i22]) {
                    n.c cVar3 = cVarArr3[i22];
                    cVar3.I = gVar;
                    cVar3.f5167z = true;
                }
                i22++;
            }
        }
        return iVar;
    }
}
