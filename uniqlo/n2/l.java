package n2;

import ag.x;
import aj.t;
import android.net.Uri;
import android.text.TextUtils;
import android.util.SparseArray;
import androidx.media3.common.ParserException;
import androidx.media3.common.g;
import androidx.media3.common.i;
import androidx.media3.common.u;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.hls.playlist.c;
import androidx.media3.exoplayer.hls.playlist.d;
import androidx.media3.exoplayer.source.h;
import androidx.media3.exoplayer.source.j;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.b;
import d2.y;
import h2.i1;
import i2.i0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import n2.n;
import t2.s;

/* compiled from: HlsMediaPeriod.java */
/* loaded from: classes.dex */
public final class l implements androidx.media3.exoplayer.source.h, HlsPlaylistTracker.a {
    public int A;
    public s B;
    public n[] C;
    public n[] D;
    public int E;
    public t2.c F;

    /* renamed from: a, reason: collision with root package name */
    public final i f23897a;

    /* renamed from: b, reason: collision with root package name */
    public final HlsPlaylistTracker f23898b;

    /* renamed from: c, reason: collision with root package name */
    public final h f23899c;

    /* renamed from: d, reason: collision with root package name */
    public final e2.i f23900d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.media3.exoplayer.drm.c f23901e;

    /* renamed from: f, reason: collision with root package name */
    public final b.a f23902f;

    /* renamed from: i, reason: collision with root package name */
    public final androidx.media3.exoplayer.upstream.b f23903i;

    /* renamed from: p, reason: collision with root package name */
    public final j.a f23904p;

    /* renamed from: q, reason: collision with root package name */
    public final x2.b f23905q;

    /* renamed from: r, reason: collision with root package name */
    public final IdentityHashMap<t2.o, Integer> f23906r;

    /* renamed from: s, reason: collision with root package name */
    public final p f23907s;

    /* renamed from: t, reason: collision with root package name */
    public final rg.b f23908t;
    public final boolean u;

    /* renamed from: v, reason: collision with root package name */
    public final int f23909v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f23910w;

    /* renamed from: x, reason: collision with root package name */
    public final i0 f23911x;

    /* renamed from: y, reason: collision with root package name */
    public final a f23912y = new a();

    /* renamed from: z, reason: collision with root package name */
    public h.a f23913z;

    /* compiled from: HlsMediaPeriod.java */
    /* loaded from: classes.dex */
    public class a implements n.a {
        public a() {
        }

        public final void a() {
            l lVar = l.this;
            int i10 = lVar.A - 1;
            lVar.A = i10;
            if (i10 > 0) {
                return;
            }
            int i11 = 0;
            for (n nVar : lVar.C) {
                nVar.c();
                i11 += nVar.Q.f31465a;
            }
            u[] uVarArr = new u[i11];
            int i12 = 0;
            for (n nVar2 : lVar.C) {
                nVar2.c();
                int i13 = nVar2.Q.f31465a;
                int i14 = 0;
                while (i14 < i13) {
                    nVar2.c();
                    uVarArr[i12] = nVar2.Q.a(i14);
                    i14++;
                    i12++;
                }
            }
            lVar.B = new s(uVarArr);
            lVar.f23913z.b(lVar);
        }

        @Override // androidx.media3.exoplayer.source.q.a
        public final void c(n nVar) {
            l lVar = l.this;
            lVar.f23913z.c(lVar);
        }
    }

    public l(i iVar, HlsPlaylistTracker hlsPlaylistTracker, h hVar, e2.i iVar2, androidx.media3.exoplayer.drm.c cVar, b.a aVar, androidx.media3.exoplayer.upstream.b bVar, j.a aVar2, x2.b bVar2, rg.b bVar3, boolean z10, int i10, boolean z11, i0 i0Var) {
        this.f23897a = iVar;
        this.f23898b = hlsPlaylistTracker;
        this.f23899c = hVar;
        this.f23900d = iVar2;
        this.f23901e = cVar;
        this.f23902f = aVar;
        this.f23903i = bVar;
        this.f23904p = aVar2;
        this.f23905q = bVar2;
        this.f23908t = bVar3;
        this.u = z10;
        this.f23909v = i10;
        this.f23910w = z11;
        this.f23911x = i0Var;
        bVar3.getClass();
        this.F = new t2.c(new androidx.media3.exoplayer.source.q[0]);
        this.f23906r = new IdentityHashMap<>();
        this.f23907s = new p(0);
        this.C = new n[0];
        this.D = new n[0];
    }

    public static androidx.media3.common.i k(androidx.media3.common.i iVar, androidx.media3.common.i iVar2, boolean z10) {
        String p10;
        androidx.media3.common.m mVar;
        int i10;
        String str;
        int i11;
        int i12;
        String str2;
        int i13;
        int i14 = -1;
        if (iVar2 != null) {
            p10 = iVar2.f3970q;
            mVar = iVar2.f3971r;
            i11 = iVar2.G;
            i10 = iVar2.f3965d;
            i12 = iVar2.f3966e;
            str = iVar2.f3964c;
            str2 = iVar2.f3963b;
        } else {
            p10 = y.p(1, iVar.f3970q);
            mVar = iVar.f3971r;
            if (z10) {
                i11 = iVar.G;
                i10 = iVar.f3965d;
                i12 = iVar.f3966e;
                str = iVar.f3964c;
                str2 = iVar.f3963b;
            } else {
                i10 = 0;
                str = null;
                i11 = -1;
                i12 = 0;
                str2 = null;
            }
        }
        String e10 = a2.n.e(p10);
        if (z10) {
            i13 = iVar.f3967f;
        } else {
            i13 = -1;
        }
        if (z10) {
            i14 = iVar.f3968i;
        }
        i.a aVar = new i.a();
        aVar.f3979a = iVar.f3962a;
        aVar.f3980b = str2;
        aVar.f3987j = iVar.f3972s;
        aVar.f3988k = e10;
        aVar.h = p10;
        aVar.f3986i = mVar;
        aVar.f3984f = i13;
        aVar.f3985g = i14;
        aVar.f4000x = i11;
        aVar.f3982d = i10;
        aVar.f3983e = i12;
        aVar.f3981c = str;
        return aVar.a();
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final long a() {
        return this.F.a();
    }

    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.a
    public final void b() {
        for (n nVar : this.C) {
            ArrayList<j> arrayList = nVar.f23935v;
            if (!arrayList.isEmpty()) {
                j jVar = (j) t.N(arrayList);
                int b9 = nVar.f23924d.b(jVar);
                if (b9 == 1) {
                    jVar.K = true;
                } else if (b9 == 2 && !nVar.f23921b0) {
                    Loader loader = nVar.f23932r;
                    if (loader.d()) {
                        loader.a();
                    }
                }
            }
        }
        this.f23913z.c(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0050 A[SYNTHETIC] */
    @Override // androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean c(Uri uri, b.c cVar, boolean z10) {
        long j10;
        int i10;
        Uri[] uriArr;
        boolean z11;
        boolean z12;
        int u;
        boolean z13 = true;
        for (n nVar : this.C) {
            g gVar = nVar.f23924d;
            if (y.j(uri, gVar.f23856e)) {
                if (!z10) {
                    b.C0052b c10 = nVar.f23931q.c(w2.m.a(gVar.f23867q), cVar);
                    if (c10 != null && c10.f5226a == 2) {
                        j10 = c10.f5227b;
                        i10 = 0;
                        while (true) {
                            uriArr = gVar.f23856e;
                            if (i10 >= uriArr.length) {
                                if (uriArr[i10].equals(uri)) {
                                    break;
                                }
                                i10++;
                            } else {
                                i10 = -1;
                                break;
                            }
                        }
                        if (i10 != -1 && (u = gVar.f23867q.u(i10)) != -1) {
                            gVar.f23869s |= uri.equals(gVar.f23865o);
                            if (j10 != -9223372036854775807L && (!gVar.f23867q.e(u, j10) || !gVar.f23858g.i(uri, j10))) {
                                z11 = false;
                                if (z11 || j10 == -9223372036854775807L) {
                                    z12 = false;
                                    z13 &= z12;
                                }
                            }
                        }
                        z11 = true;
                        if (z11) {
                        }
                        z12 = false;
                        z13 &= z12;
                    }
                }
                j10 = -9223372036854775807L;
                i10 = 0;
                while (true) {
                    uriArr = gVar.f23856e;
                    if (i10 >= uriArr.length) {
                    }
                    i10++;
                }
                if (i10 != -1) {
                    gVar.f23869s |= uri.equals(gVar.f23865o);
                    if (j10 != -9223372036854775807L) {
                        z11 = false;
                        if (z11) {
                        }
                        z12 = false;
                        z13 &= z12;
                    }
                }
                z11 = true;
                if (z11) {
                }
                z12 = false;
                z13 &= z12;
            }
            z12 = true;
            z13 &= z12;
        }
        this.f23913z.c(this);
        return z13;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.media3.exoplayer.source.h
    public final long d(long j10, i1 i1Var) {
        boolean z10;
        androidx.media3.exoplayer.hls.playlist.c cVar;
        long j11;
        n[] nVarArr = this.D;
        int length = nVarArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                break;
            }
            n nVar = nVarArr[i10];
            if (nVar.I == 2) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                g gVar = nVar.f23924d;
                int d5 = gVar.f23867q.d();
                Uri[] uriArr = gVar.f23856e;
                int length2 = uriArr.length;
                HlsPlaylistTracker hlsPlaylistTracker = gVar.f23858g;
                if (d5 < length2 && d5 != -1) {
                    cVar = hlsPlaylistTracker.m(true, uriArr[gVar.f23867q.n()]);
                } else {
                    cVar = null;
                }
                if (cVar != null) {
                    xd.t tVar = cVar.f4760r;
                    if (!tVar.isEmpty() && cVar.f25545c) {
                        long f10 = cVar.h - hlsPlaylistTracker.f();
                        long j12 = j10 - f10;
                        int d10 = y.d(tVar, Long.valueOf(j12), true);
                        long j13 = ((c.C0046c) tVar.get(d10)).f4773e;
                        if (d10 != tVar.size() - 1) {
                            j11 = ((c.C0046c) tVar.get(d10 + 1)).f4773e;
                        } else {
                            j11 = j13;
                        }
                        return i1Var.a(j12, j13, j11) + f10;
                    }
                }
            } else {
                i10++;
            }
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final boolean e(long j10) {
        if (this.B == null) {
            for (n nVar : this.C) {
                if (!nVar.L) {
                    nVar.e(nVar.X);
                }
            }
            return false;
        }
        return this.F.e(j10);
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final boolean f() {
        return this.F.f();
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final long g() {
        return this.F.g();
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final void h(long j10) {
        this.F.h(j10);
    }

    public final n i(String str, int i10, Uri[] uriArr, androidx.media3.common.i[] iVarArr, androidx.media3.common.i iVar, List<androidx.media3.common.i> list, Map<String, androidx.media3.common.g> map, long j10) {
        return new n(str, i10, this.f23912y, new g(this.f23897a, this.f23898b, uriArr, iVarArr, this.f23899c, this.f23900d, this.f23907s, list, this.f23911x), map, this.f23905q, j10, iVar, this.f23901e, this.f23902f, this.f23903i, this.f23904p, this.f23909v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x025a  */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r24v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v23 */
    /* JADX WARN: Type inference failed for: r4v7 */
    @Override // androidx.media3.exoplayer.source.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long j(w2.i[] iVarArr, boolean[] zArr, t2.o[] oVarArr, boolean[] zArr2, long j10) {
        IdentityHashMap<t2.o, Integer> identityHashMap;
        int i10;
        boolean z10;
        m[] mVarArr;
        int i11;
        n nVar;
        boolean z11;
        int i12;
        t2.o[] oVarArr2;
        IdentityHashMap<t2.o, Integer> identityHashMap2;
        n[] nVarArr;
        w2.i[] iVarArr2;
        int[] iArr;
        int i13;
        int[] iArr2;
        g gVar;
        boolean z12;
        boolean z13;
        boolean z14;
        l lVar;
        t2.o[] oVarArr3;
        n[] nVarArr2;
        boolean z15;
        IdentityHashMap<t2.o, Integer> identityHashMap3;
        boolean z16;
        w2.i[] iVarArr3;
        boolean z17;
        IdentityHashMap<t2.o, Integer> identityHashMap4;
        n[] nVarArr3;
        t2.o oVar;
        w2.i iVar;
        int intValue;
        l lVar2 = this;
        w2.i[] iVarArr4 = iVarArr;
        t2.o[] oVarArr4 = oVarArr;
        int[] iArr3 = new int[iVarArr4.length];
        int[] iArr4 = new int[iVarArr4.length];
        int i14 = 0;
        while (true) {
            int length = iVarArr4.length;
            identityHashMap = lVar2.f23906r;
            if (i14 >= length) {
                break;
            }
            t2.o oVar2 = oVarArr4[i14];
            if (oVar2 == null) {
                intValue = -1;
            } else {
                intValue = identityHashMap.get(oVar2).intValue();
            }
            iArr3[i14] = intValue;
            iArr4[i14] = -1;
            w2.i iVar2 = iVarArr4[i14];
            if (iVar2 != null) {
                u c10 = iVar2.c();
                int i15 = 0;
                while (true) {
                    n[] nVarArr4 = lVar2.C;
                    if (i15 < nVarArr4.length) {
                        n nVar2 = nVarArr4[i15];
                        nVar2.c();
                        if (nVar2.Q.b(c10) != -1) {
                            iArr4[i14] = i15;
                            break;
                        }
                        i15++;
                    }
                }
            }
            i14++;
        }
        identityHashMap.clear();
        int length2 = iVarArr4.length;
        t2.o[] oVarArr5 = new t2.o[length2];
        int length3 = iVarArr4.length;
        int length4 = iVarArr4.length;
        w2.i[] iVarArr5 = new w2.i[length4];
        n[] nVarArr5 = new n[lVar2.C.length];
        int i16 = length2;
        int i17 = 0;
        int i18 = 0;
        boolean z18 = false;
        ?? r42 = new t2.o[length3];
        while (i17 < lVar2.C.length) {
            t2.o[] oVarArr6 = oVarArr5;
            int i19 = 0;
            while (true) {
                i10 = length3;
                if (i19 >= iVarArr4.length) {
                    break;
                }
                if (iArr3[i19] == i17) {
                    oVar = oVarArr4[i19];
                } else {
                    oVar = null;
                }
                r42[i19] = oVar;
                if (iArr4[i19] == i17) {
                    iVar = iVarArr4[i19];
                } else {
                    iVar = null;
                }
                iVarArr5[i19] = iVar;
                i19++;
                length3 = i10;
            }
            n nVar3 = lVar2.C[i17];
            nVar3.c();
            int i20 = nVar3.M;
            int i21 = 0;
            while (i21 < length4) {
                int i22 = i17;
                m mVar = (m) r42[i21];
                if (mVar != null && (iVarArr5[i21] == null || !zArr[i21])) {
                    identityHashMap4 = identityHashMap;
                    nVarArr3 = nVarArr5;
                    nVar3.M--;
                    if (mVar.f23917c != -1) {
                        n nVar4 = mVar.f23916b;
                        nVar4.c();
                        nVar4.S.getClass();
                        int i23 = nVar4.S[mVar.f23915a];
                        ac.g.i(nVar4.V[i23]);
                        nVar4.V[i23] = false;
                        mVar.f23917c = -1;
                    }
                    r42[i21] = 0;
                } else {
                    identityHashMap4 = identityHashMap;
                    nVarArr3 = nVarArr5;
                }
                i21++;
                identityHashMap = identityHashMap4;
                i17 = i22;
                nVarArr5 = nVarArr3;
            }
            int i24 = i17;
            IdentityHashMap<t2.o, Integer> identityHashMap5 = identityHashMap;
            n[] nVarArr6 = nVarArr5;
            if (!z18 && (!nVar3.f23919a0 ? j10 == nVar3.X : i20 != 0)) {
                z10 = false;
            } else {
                z10 = true;
            }
            g gVar2 = nVar3.f23924d;
            w2.i iVar3 = gVar2.f23867q;
            boolean z19 = z10;
            w2.i iVar4 = iVar3;
            int i25 = 0;
            while (i25 < length4) {
                w2.i iVar5 = iVarArr5[i25];
                if (iVar5 == null) {
                    iVarArr3 = iVarArr5;
                } else {
                    iVarArr3 = iVarArr5;
                    int b9 = nVar3.Q.b(iVar5.c());
                    if (b9 == nVar3.T) {
                        gVar2.f23867q = iVar5;
                        iVar4 = iVar5;
                    }
                    if (r42[i25] == 0) {
                        nVar3.M++;
                        m mVar2 = new m(nVar3, b9);
                        r42[i25] = mVar2;
                        zArr2[i25] = true;
                        if (nVar3.S != null) {
                            mVar2.a();
                            if (!z19) {
                                n.c cVar = nVar3.D[nVar3.S[b9]];
                                if (!cVar.x(j10, true) && cVar.f5159q + cVar.f5161s != 0) {
                                    z17 = true;
                                } else {
                                    z17 = false;
                                }
                                z19 = z17;
                            }
                        }
                    }
                }
                i25++;
                iVarArr5 = iVarArr3;
            }
            w2.i[] iVarArr6 = iVarArr5;
            int i26 = nVar3.M;
            ArrayList<j> arrayList = nVar3.f23935v;
            if (i26 == 0) {
                gVar2.f23864n = null;
                nVar3.O = null;
                nVar3.Z = true;
                arrayList.clear();
                Loader loader = nVar3.f23932r;
                if (loader.d()) {
                    if (nVar3.K) {
                        for (n.c cVar2 : nVar3.D) {
                            cVar2.i();
                        }
                    }
                    loader.a();
                } else {
                    nVar3.G();
                }
                mVarArr = r42;
                i11 = length4;
                nVar = nVar3;
                z11 = true;
                i12 = i16;
                oVarArr2 = oVarArr6;
                identityHashMap2 = identityHashMap5;
                nVarArr = nVarArr6;
                iVarArr2 = iVarArr6;
                iArr = iArr3;
                i13 = i10;
                iArr2 = iArr4;
                gVar = gVar2;
            } else {
                if (!arrayList.isEmpty() && !y.a(iVar4, iVar3)) {
                    if (!nVar3.f23919a0) {
                        long j11 = 0;
                        if (j10 < 0) {
                            j11 = -j10;
                        }
                        j A = nVar3.A();
                        iVarArr2 = iVarArr6;
                        mVarArr = r42;
                        i11 = length4;
                        iArr = iArr3;
                        i13 = i10;
                        iArr2 = iArr4;
                        i12 = i16;
                        oVarArr2 = oVarArr6;
                        nVar = nVar3;
                        gVar = gVar2;
                        identityHashMap2 = identityHashMap5;
                        nVarArr = nVarArr6;
                        iVar4.m(j10, j11, -9223372036854775807L, nVar3.f23936w, gVar2.a(A, j10));
                        if (iVar4.n() == gVar.h.a(A.f31994d)) {
                            z14 = false;
                            z11 = true;
                            if (z14) {
                                nVar.Z = true;
                                z13 = true;
                                z12 = true;
                                if (z12) {
                                    nVar.H(j10, z13);
                                    for (int i27 = 0; i27 < i13; i27++) {
                                        if (mVarArr[i27] != null) {
                                            zArr2[i27] = z11;
                                        }
                                    }
                                }
                                z19 = z12;
                            }
                        }
                    } else {
                        mVarArr = r42;
                        i11 = length4;
                        nVar = nVar3;
                        i12 = i16;
                        oVarArr2 = oVarArr6;
                        identityHashMap2 = identityHashMap5;
                        nVarArr = nVarArr6;
                        iVarArr2 = iVarArr6;
                        iArr = iArr3;
                        i13 = i10;
                        iArr2 = iArr4;
                        gVar = gVar2;
                    }
                    z14 = true;
                    z11 = true;
                    if (z14) {
                    }
                } else {
                    mVarArr = r42;
                    i11 = length4;
                    nVar = nVar3;
                    z11 = true;
                    i12 = i16;
                    oVarArr2 = oVarArr6;
                    identityHashMap2 = identityHashMap5;
                    nVarArr = nVarArr6;
                    iVarArr2 = iVarArr6;
                    iArr = iArr3;
                    i13 = i10;
                    iArr2 = iArr4;
                    gVar = gVar2;
                }
                z12 = z19;
                z13 = z18;
                if (z12) {
                }
                z19 = z12;
            }
            ArrayList<m> arrayList2 = nVar.A;
            arrayList2.clear();
            for (int i28 = 0; i28 < i13; i28++) {
                m mVar3 = mVarArr[i28];
                if (mVar3 != null) {
                    arrayList2.add(mVar3);
                }
            }
            nVar.f23919a0 = z11;
            boolean z20 = false;
            int i29 = 0;
            while (i29 < iVarArr.length) {
                m mVar4 = mVarArr[i29];
                int i30 = i24;
                if (iArr2[i29] == i30) {
                    mVar4.getClass();
                    oVarArr2[i29] = mVar4;
                    identityHashMap3 = identityHashMap2;
                    identityHashMap3.put(mVar4, Integer.valueOf(i30));
                    z20 = z11;
                } else {
                    identityHashMap3 = identityHashMap2;
                    if (iArr[i29] == i30) {
                        if (mVar4 == null) {
                            z16 = z11;
                        } else {
                            z16 = false;
                        }
                        ac.g.i(z16);
                    }
                }
                i29++;
                identityHashMap2 = identityHashMap3;
                i24 = i30;
            }
            int i31 = i24;
            IdentityHashMap<t2.o, Integer> identityHashMap6 = identityHashMap2;
            if (z20) {
                int i32 = i18;
                nVarArr2 = nVarArr;
                nVarArr2[i32] = nVar;
                i18 = i32 + 1;
                if (i32 == 0) {
                    gVar.f23862l = z11;
                    if (!z19) {
                        lVar = this;
                        oVarArr3 = oVarArr2;
                        n[] nVarArr7 = lVar.D;
                        if (nVarArr7.length != 0 && nVar == nVarArr7[0]) {
                        }
                    } else {
                        lVar = this;
                        oVarArr3 = oVarArr2;
                    }
                    ((SparseArray) lVar.f23907s.f23956a).clear();
                    z18 = z11;
                } else {
                    lVar = this;
                    oVarArr3 = oVarArr2;
                    if (i31 < lVar.E) {
                        z15 = z11;
                    } else {
                        z15 = false;
                    }
                    gVar.f23862l = z15;
                }
            } else {
                lVar = this;
                oVarArr3 = oVarArr2;
                nVarArr2 = nVarArr;
            }
            i17 = i31 + 1;
            nVarArr5 = nVarArr2;
            iVarArr4 = iVarArr;
            identityHashMap = identityHashMap6;
            lVar2 = lVar;
            oVarArr5 = oVarArr3;
            length3 = i13;
            iArr3 = iArr;
            iArr4 = iArr2;
            iVarArr5 = iVarArr2;
            r42 = mVarArr;
            length4 = i11;
            i16 = i12;
            oVarArr4 = oVarArr;
        }
        l lVar3 = lVar2;
        System.arraycopy(oVarArr5, 0, oVarArr4, 0, i16);
        n[] nVarArr8 = (n[]) y.M(i18, nVarArr5);
        lVar3.D = nVarArr8;
        lVar3.f23908t.getClass();
        lVar3.F = new t2.c(nVarArr8);
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void m() {
        for (n nVar : this.C) {
            nVar.E();
            if (nVar.f23921b0 && !nVar.L) {
                throw ParserException.a("Loading finished before preparation is complete.", null);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long n(long j10) {
        n[] nVarArr = this.D;
        if (nVarArr.length > 0) {
            boolean H = nVarArr[0].H(j10, false);
            int i10 = 1;
            while (true) {
                n[] nVarArr2 = this.D;
                if (i10 >= nVarArr2.length) {
                    break;
                }
                nVarArr2[i10].H(j10, H);
                i10++;
            }
            if (H) {
                ((SparseArray) this.f23907s.f23956a).clear();
            }
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long p() {
        return -9223372036854775807L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0192  */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v34, types: [java.util.HashMap] */
    @Override // androidx.media3.exoplayer.source.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void q(h.a aVar, long j10) {
        ?? emptyMap;
        List<d.a> list;
        Map<String, androidx.media3.common.g> map;
        List<d.a> list2;
        int i10;
        ArrayList arrayList;
        HashSet hashSet;
        boolean z10;
        boolean z11;
        boolean z12;
        int i11;
        int o10;
        int o11;
        boolean z13;
        int i12;
        n i13;
        int i14;
        boolean z14;
        this.f23913z = aVar;
        HlsPlaylistTracker hlsPlaylistTracker = this.f23898b;
        hlsPlaylistTracker.e(this);
        androidx.media3.exoplayer.hls.playlist.d h = hlsPlaylistTracker.h();
        h.getClass();
        if (this.f23910w) {
            List<androidx.media3.common.g> list3 = h.f4794m;
            ArrayList arrayList2 = new ArrayList(list3);
            emptyMap = new HashMap();
            int i15 = 0;
            while (i15 < arrayList2.size()) {
                androidx.media3.common.g gVar = list3.get(i15);
                String str = gVar.f3930c;
                i15++;
                int i16 = i15;
                while (i16 < arrayList2.size()) {
                    androidx.media3.common.g gVar2 = (androidx.media3.common.g) arrayList2.get(i16);
                    if (TextUtils.equals(gVar2.f3930c, str)) {
                        String str2 = gVar.f3930c;
                        String str3 = gVar2.f3930c;
                        if (str2 != null && str3 != null && !TextUtils.equals(str2, str3)) {
                            z14 = false;
                        } else {
                            z14 = true;
                        }
                        ac.g.i(z14);
                        if (str2 == null) {
                            str2 = str3;
                        }
                        int i17 = y.f11361a;
                        g.b[] bVarArr = gVar.f3928a;
                        int length = bVarArr.length;
                        g.b[] bVarArr2 = gVar2.f3928a;
                        Object[] copyOf = Arrays.copyOf(bVarArr, length + bVarArr2.length);
                        System.arraycopy(bVarArr2, 0, copyOf, bVarArr.length, bVarArr2.length);
                        gVar = new androidx.media3.common.g(str2, true, (g.b[]) copyOf);
                        arrayList2.remove(i16);
                    } else {
                        i16++;
                    }
                }
                emptyMap.put(str, gVar);
            }
        } else {
            emptyMap = Collections.emptyMap();
        }
        Map<String, androidx.media3.common.g> map2 = emptyMap;
        List<d.b> list4 = h.f4787e;
        boolean isEmpty = true ^ list4.isEmpty();
        this.A = 0;
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        boolean z15 = this.u;
        List<d.a> list5 = h.f4789g;
        if (isEmpty) {
            int size = list4.size();
            int[] iArr = new int[size];
            int i18 = 0;
            int i19 = 0;
            for (int i20 = 0; i20 < list4.size(); i20++) {
                androidx.media3.common.i iVar = list4.get(i20).f4799b;
                if (iVar.f3978z <= 0) {
                    String str4 = iVar.f3970q;
                    if (y.p(2, str4) == null) {
                        if (y.p(1, str4) != null) {
                            iArr[i20] = 1;
                            i19++;
                        } else {
                            iArr[i20] = -1;
                        }
                    }
                }
                iArr[i20] = 2;
                i18++;
            }
            if (i18 > 0) {
                z11 = true;
                size = i18;
            } else if (i19 < size) {
                size -= i19;
                z11 = false;
                z12 = true;
                int i21 = size;
                Uri[] uriArr = new Uri[i21];
                androidx.media3.common.i[] iVarArr = new androidx.media3.common.i[i21];
                int[] iArr2 = new int[i21];
                int i22 = 0;
                for (i11 = 0; i11 < list4.size(); i11++) {
                    if ((!z11 || iArr[i11] == 2) && (!z12 || iArr[i11] != 1)) {
                        d.b bVar = list4.get(i11);
                        uriArr[i22] = bVar.f4798a;
                        iVarArr[i22] = bVar.f4799b;
                        iArr2[i22] = i11;
                        i22++;
                    }
                }
                String str5 = iVarArr[0].f3970q;
                o10 = y.o(2, str5);
                o11 = y.o(1, str5);
                if ((o11 != 1 || (o11 == 0 && list5.isEmpty())) && o10 <= 1 && o11 + o10 > 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                boolean z16 = z13;
                if (z11 && o11 > 0) {
                    i12 = 1;
                } else {
                    i12 = 0;
                }
                list = list5;
                map = map2;
                i13 = i("main", i12, uriArr, iVarArr, h.f4791j, h.f4792k, map2, j10);
                arrayList3.add(i13);
                arrayList4.add(iArr2);
                if (z15 && z16) {
                    ArrayList arrayList5 = new ArrayList();
                    androidx.media3.common.i iVar2 = h.f4791j;
                    if (o10 <= 0) {
                        androidx.media3.common.i[] iVarArr2 = new androidx.media3.common.i[i21];
                        for (int i23 = 0; i23 < i21; i23++) {
                            androidx.media3.common.i iVar3 = iVarArr[i23];
                            String p10 = y.p(2, iVar3.f3970q);
                            String e10 = a2.n.e(p10);
                            i.a aVar2 = new i.a();
                            aVar2.f3979a = iVar3.f3962a;
                            aVar2.f3980b = iVar3.f3963b;
                            aVar2.f3987j = iVar3.f3972s;
                            aVar2.f3988k = e10;
                            aVar2.h = p10;
                            aVar2.f3986i = iVar3.f3971r;
                            aVar2.f3984f = iVar3.f3967f;
                            aVar2.f3985g = iVar3.f3968i;
                            aVar2.f3993p = iVar3.f3977y;
                            aVar2.f3994q = iVar3.f3978z;
                            aVar2.f3995r = iVar3.A;
                            aVar2.f3982d = iVar3.f3965d;
                            aVar2.f3983e = iVar3.f3966e;
                            iVarArr2[i23] = new androidx.media3.common.i(aVar2);
                        }
                        arrayList5.add(new u("main", iVarArr2));
                        if (o11 > 0 && (iVar2 != null || list.isEmpty())) {
                            arrayList5.add(new u("main:audio", k(iVarArr[0], iVar2, false)));
                        }
                        List<androidx.media3.common.i> list6 = h.f4792k;
                        if (list6 != null) {
                            for (int i24 = 0; i24 < list6.size(); i24++) {
                                arrayList5.add(new u(x.f("main:cc:", i24), list6.get(i24)));
                            }
                        }
                        i14 = 1;
                    } else {
                        androidx.media3.common.i[] iVarArr3 = new androidx.media3.common.i[i21];
                        for (int i25 = 0; i25 < i21; i25++) {
                            iVarArr3[i25] = k(iVarArr[i25], iVar2, true);
                        }
                        i14 = 1;
                        arrayList5.add(new u("main", iVarArr3));
                    }
                    androidx.media3.common.i[] iVarArr4 = new androidx.media3.common.i[i14];
                    i.a aVar3 = new i.a();
                    aVar3.f3979a = "ID3";
                    aVar3.f3988k = "application/id3";
                    iVarArr4[0] = new androidx.media3.common.i(aVar3);
                    u uVar = new u("main:id3", iVarArr4);
                    arrayList5.add(uVar);
                    i13.F((u[]) arrayList5.toArray(new u[0]), arrayList5.indexOf(uVar));
                }
            } else {
                z11 = false;
            }
            z12 = false;
            int i212 = size;
            Uri[] uriArr2 = new Uri[i212];
            androidx.media3.common.i[] iVarArr5 = new androidx.media3.common.i[i212];
            int[] iArr22 = new int[i212];
            int i222 = 0;
            while (i11 < list4.size()) {
            }
            String str52 = iVarArr5[0].f3970q;
            o10 = y.o(2, str52);
            o11 = y.o(1, str52);
            if (o11 != 1) {
            }
            z13 = true;
            boolean z162 = z13;
            if (z11) {
            }
            i12 = 0;
            list = list5;
            map = map2;
            i13 = i("main", i12, uriArr2, iVarArr5, h.f4791j, h.f4792k, map2, j10);
            arrayList3.add(i13);
            arrayList4.add(iArr22);
            if (z15) {
                ArrayList arrayList52 = new ArrayList();
                androidx.media3.common.i iVar22 = h.f4791j;
                if (o10 <= 0) {
                }
                androidx.media3.common.i[] iVarArr42 = new androidx.media3.common.i[i14];
                i.a aVar32 = new i.a();
                aVar32.f3979a = "ID3";
                aVar32.f3988k = "application/id3";
                iVarArr42[0] = new androidx.media3.common.i(aVar32);
                u uVar2 = new u("main:id3", iVarArr42);
                arrayList52.add(uVar2);
                i13.F((u[]) arrayList52.toArray(new u[0]), arrayList52.indexOf(uVar2));
            }
        } else {
            list = list5;
            map = map2;
        }
        ArrayList arrayList6 = new ArrayList(list.size());
        ArrayList arrayList7 = new ArrayList(list.size());
        ArrayList arrayList8 = new ArrayList(list.size());
        HashSet hashSet2 = new HashSet();
        int i26 = 0;
        while (i26 < list.size()) {
            List<d.a> list7 = list;
            String str6 = list7.get(i26).f4797c;
            if (!hashSet2.add(str6)) {
                list2 = list7;
                i10 = i26;
                arrayList = arrayList8;
                hashSet = hashSet2;
            } else {
                arrayList6.clear();
                arrayList7.clear();
                arrayList8.clear();
                boolean z17 = true;
                for (int i27 = 0; i27 < list7.size(); i27++) {
                    if (y.a(str6, list7.get(i27).f4797c)) {
                        d.a aVar4 = list7.get(i27);
                        arrayList8.add(Integer.valueOf(i27));
                        arrayList6.add(aVar4.f4795a);
                        androidx.media3.common.i iVar4 = aVar4.f4796b;
                        arrayList7.add(iVar4);
                        if (y.o(1, iVar4.f3970q) == 1) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        z17 &= z10;
                    }
                }
                String k10 = a0.a.k("audio:", str6);
                int i28 = y.f11361a;
                list2 = list7;
                i10 = i26;
                arrayList = arrayList8;
                hashSet = hashSet2;
                n i29 = i(k10, 1, (Uri[]) arrayList6.toArray(new Uri[0]), (androidx.media3.common.i[]) arrayList7.toArray(new androidx.media3.common.i[0]), null, Collections.emptyList(), map, j10);
                arrayList4.add(ae.a.d(arrayList));
                arrayList3.add(i29);
                if (z15 && z17) {
                    i29.F(new u[]{new u(k10, (androidx.media3.common.i[]) arrayList7.toArray(new androidx.media3.common.i[0]))}, new int[0]);
                }
            }
            i26 = i10 + 1;
            arrayList8 = arrayList;
            hashSet2 = hashSet;
            list = list2;
        }
        this.E = arrayList3.size();
        int i30 = 0;
        while (true) {
            List<d.a> list8 = h.h;
            if (i30 >= list8.size()) {
                break;
            }
            d.a aVar5 = list8.get(i30);
            StringBuilder l10 = a2.p.l("subtitle:", i30, ":");
            l10.append(aVar5.f4797c);
            String sb2 = l10.toString();
            Uri[] uriArr3 = {aVar5.f4795a};
            androidx.media3.common.i iVar5 = aVar5.f4796b;
            n i31 = i(sb2, 3, uriArr3, new androidx.media3.common.i[]{iVar5}, null, Collections.emptyList(), map, j10);
            arrayList4.add(new int[]{i30});
            arrayList3.add(i31);
            i31.F(new u[]{new u(sb2, iVar5)}, new int[0]);
            i30++;
        }
        this.C = (n[]) arrayList3.toArray(new n[0]);
        this.A = this.C.length;
        for (int i32 = 0; i32 < this.E; i32++) {
            this.C[i32].f23924d.f23862l = true;
        }
        for (n nVar : this.C) {
            if (!nVar.L) {
                nVar.e(nVar.X);
            }
        }
        this.D = this.C;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final s r() {
        s sVar = this.B;
        sVar.getClass();
        return sVar;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void u(long j10, boolean z10) {
        for (n nVar : this.D) {
            if (nVar.K && !nVar.C()) {
                int length = nVar.D.length;
                for (int i10 = 0; i10 < length; i10++) {
                    nVar.D[i10].h(j10, z10, nVar.V[i10]);
                }
            }
        }
    }
}
