package n2;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import androidx.media3.common.u;
import androidx.media3.exoplayer.hls.playlist.HlsPlaylistTracker;
import androidx.media3.exoplayer.hls.playlist.c;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import d2.w;
import d2.y;
import i2.i0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import xd.n0;
import xd.t;

/* compiled from: HlsChunkSource.java */
/* loaded from: classes.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public final i f23852a;

    /* renamed from: b, reason: collision with root package name */
    public final androidx.media3.datasource.a f23853b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.media3.datasource.a f23854c;

    /* renamed from: d, reason: collision with root package name */
    public final p f23855d;

    /* renamed from: e, reason: collision with root package name */
    public final Uri[] f23856e;

    /* renamed from: f, reason: collision with root package name */
    public final androidx.media3.common.i[] f23857f;

    /* renamed from: g, reason: collision with root package name */
    public final HlsPlaylistTracker f23858g;
    public final u h;

    /* renamed from: i, reason: collision with root package name */
    public final List<androidx.media3.common.i> f23859i;

    /* renamed from: k, reason: collision with root package name */
    public final i0 f23861k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f23862l;

    /* renamed from: n, reason: collision with root package name */
    public BehindLiveWindowException f23864n;

    /* renamed from: o, reason: collision with root package name */
    public Uri f23865o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f23866p;

    /* renamed from: q, reason: collision with root package name */
    public w2.i f23867q;

    /* renamed from: s, reason: collision with root package name */
    public boolean f23869s;

    /* renamed from: j, reason: collision with root package name */
    public final f f23860j = new f();

    /* renamed from: m, reason: collision with root package name */
    public byte[] f23863m = y.f11366f;

    /* renamed from: r, reason: collision with root package name */
    public long f23868r = -9223372036854775807L;

    /* compiled from: HlsChunkSource.java */
    /* loaded from: classes.dex */
    public static final class a extends u2.k {

        /* renamed from: l, reason: collision with root package name */
        public byte[] f23870l;

        public a(androidx.media3.datasource.a aVar, e2.d dVar, androidx.media3.common.i iVar, int i10, Object obj, byte[] bArr) {
            super(aVar, dVar, iVar, i10, obj, bArr);
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public u2.e f23871a = null;

        /* renamed from: b, reason: collision with root package name */
        public boolean f23872b = false;

        /* renamed from: c, reason: collision with root package name */
        public Uri f23873c = null;
    }

    /* compiled from: HlsChunkSource.java */
    /* loaded from: classes.dex */
    public static final class c extends u2.b {

        /* renamed from: e, reason: collision with root package name */
        public final List<c.d> f23874e;

        /* renamed from: f, reason: collision with root package name */
        public final long f23875f;

        public c(long j10, List list) {
            super(0L, list.size() - 1);
            this.f23875f = j10;
            this.f23874e = list;
        }

        @Override // u2.n
        public final long a() {
            c();
            return this.f23875f + this.f23874e.get((int) this.f31972d).f4773e;
        }

        @Override // u2.n
        public final long b() {
            c();
            c.d dVar = this.f23874e.get((int) this.f31972d);
            return this.f23875f + dVar.f4773e + dVar.f4771c;
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* loaded from: classes.dex */
    public static final class d extends w2.c {

        /* renamed from: g, reason: collision with root package name */
        public int f23876g;

        public d(u uVar, int[] iArr) {
            super(uVar, iArr);
            this.f23876g = a(uVar.f4243d[iArr[0]]);
        }

        @Override // w2.i
        public final int d() {
            return this.f23876g;
        }

        @Override // w2.i
        public final void m(long j10, long j11, long j12, List<? extends u2.m> list, u2.n[] nVarArr) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (!g(this.f23876g, elapsedRealtime)) {
                return;
            }
            int i10 = this.f33746b;
            do {
                i10--;
                if (i10 < 0) {
                    throw new IllegalStateException();
                }
            } while (g(i10, elapsedRealtime));
            this.f23876g = i10;
        }

        @Override // w2.i
        public final int p() {
            return 0;
        }

        @Override // w2.i
        public final Object r() {
            return null;
        }
    }

    /* compiled from: HlsChunkSource.java */
    /* loaded from: classes.dex */
    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        public final c.d f23877a;

        /* renamed from: b, reason: collision with root package name */
        public final long f23878b;

        /* renamed from: c, reason: collision with root package name */
        public final int f23879c;

        /* renamed from: d, reason: collision with root package name */
        public final boolean f23880d;

        public e(c.d dVar, long j10, int i10) {
            boolean z10;
            this.f23877a = dVar;
            this.f23878b = j10;
            this.f23879c = i10;
            if ((dVar instanceof c.a) && ((c.a) dVar).u) {
                z10 = true;
            } else {
                z10 = false;
            }
            this.f23880d = z10;
        }
    }

    public g(i iVar, HlsPlaylistTracker hlsPlaylistTracker, Uri[] uriArr, androidx.media3.common.i[] iVarArr, h hVar, e2.i iVar2, p pVar, List<androidx.media3.common.i> list, i0 i0Var) {
        this.f23852a = iVar;
        this.f23858g = hlsPlaylistTracker;
        this.f23856e = uriArr;
        this.f23857f = iVarArr;
        this.f23855d = pVar;
        this.f23859i = list;
        this.f23861k = i0Var;
        androidx.media3.datasource.a a10 = hVar.a();
        this.f23853b = a10;
        if (iVar2 != null) {
            a10.m(iVar2);
        }
        this.f23854c = hVar.a();
        this.h = new u("", iVarArr);
        ArrayList arrayList = new ArrayList();
        for (int i10 = 0; i10 < uriArr.length; i10++) {
            if ((iVarArr[i10].f3966e & 16384) == 0) {
                arrayList.add(Integer.valueOf(i10));
            }
        }
        this.f23867q = new d(this.h, ae.a.d(arrayList));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final u2.n[] a(j jVar, long j10) {
        int a10;
        boolean z10;
        List list;
        if (jVar == null) {
            a10 = -1;
        } else {
            a10 = this.h.a(jVar.f31994d);
        }
        int length = this.f23867q.length();
        u2.n[] nVarArr = new u2.n[length];
        boolean z11 = false;
        int i10 = 0;
        while (i10 < length) {
            int k10 = this.f23867q.k(i10);
            Uri uri = this.f23856e[k10];
            HlsPlaylistTracker hlsPlaylistTracker = this.f23858g;
            if (!hlsPlaylistTracker.b(uri)) {
                nVarArr[i10] = u2.n.f32036a;
            } else {
                androidx.media3.exoplayer.hls.playlist.c m4 = hlsPlaylistTracker.m(z11, uri);
                m4.getClass();
                long f10 = m4.h - hlsPlaylistTracker.f();
                if (k10 != a10) {
                    z10 = true;
                } else {
                    z10 = z11;
                }
                Pair<Long, Integer> c10 = c(jVar, z10, m4, f10, j10);
                long longValue = ((Long) c10.first).longValue();
                int intValue = ((Integer) c10.second).intValue();
                int i11 = (int) (longValue - m4.f4753k);
                if (i11 >= 0) {
                    t tVar = m4.f4760r;
                    if (tVar.size() >= i11) {
                        ArrayList arrayList = new ArrayList();
                        if (i11 < tVar.size()) {
                            if (intValue != -1) {
                                c.C0046c c0046c = (c.C0046c) tVar.get(i11);
                                if (intValue == 0) {
                                    arrayList.add(c0046c);
                                } else if (intValue < c0046c.u.size()) {
                                    t tVar2 = c0046c.u;
                                    arrayList.addAll(tVar2.subList(intValue, tVar2.size()));
                                }
                                i11++;
                            }
                            arrayList.addAll(tVar.subList(i11, tVar.size()));
                            intValue = 0;
                        }
                        if (m4.f4756n != -9223372036854775807L) {
                            if (intValue == -1) {
                                intValue = 0;
                            }
                            t tVar3 = m4.f4761s;
                            if (intValue < tVar3.size()) {
                                arrayList.addAll(tVar3.subList(intValue, tVar3.size()));
                            }
                        }
                        list = Collections.unmodifiableList(arrayList);
                        nVarArr[i10] = new c(f10, list);
                    }
                }
                t.b bVar = t.f35504b;
                list = n0.f35468e;
                nVarArr[i10] = new c(f10, list);
            }
            i10++;
            z11 = false;
        }
        return nVarArr;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int b(j jVar) {
        t tVar;
        if (jVar.f23886o == -1) {
            return 1;
        }
        androidx.media3.exoplayer.hls.playlist.c m4 = this.f23858g.m(false, this.f23856e[this.h.a(jVar.f31994d)]);
        m4.getClass();
        int i10 = (int) (jVar.f32035j - m4.f4753k);
        if (i10 < 0) {
            return 1;
        }
        t tVar2 = m4.f4760r;
        if (i10 < tVar2.size()) {
            tVar = ((c.C0046c) tVar2.get(i10)).u;
        } else {
            tVar = m4.f4761s;
        }
        int size = tVar.size();
        int i11 = jVar.f23886o;
        if (i11 >= size) {
            return 2;
        }
        c.a aVar = (c.a) tVar.get(i11);
        if (aVar.u) {
            return 0;
        }
        if (y.a(Uri.parse(w.c(m4.f25543a, aVar.f4769a)), jVar.f31992b.f12412a)) {
            return 1;
        }
        return 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pair<Long, Integer> c(j jVar, boolean z10, androidx.media3.exoplayer.hls.playlist.c cVar, long j10, long j11) {
        t tVar;
        long j12;
        boolean z11 = true;
        int i10 = -1;
        if (jVar != null && !z10) {
            boolean z12 = jVar.H;
            long j13 = jVar.f32035j;
            int i11 = jVar.f23886o;
            if (z12) {
                if (i11 == -1) {
                    j13 = jVar.c();
                }
                Long valueOf = Long.valueOf(j13);
                if (i11 != -1) {
                    i10 = i11 + 1;
                }
                return new Pair<>(valueOf, Integer.valueOf(i10));
            }
            return new Pair<>(Long.valueOf(j13), Integer.valueOf(i11));
        }
        long j14 = cVar.u + j10;
        if (jVar != null && !this.f23866p) {
            j11 = jVar.f31997g;
        }
        boolean z13 = cVar.f4757o;
        long j15 = cVar.f4753k;
        t tVar2 = cVar.f4760r;
        if (!z13 && j11 >= j14) {
            return new Pair<>(Long.valueOf(j15 + tVar2.size()), -1);
        }
        long j16 = j11 - j10;
        Long valueOf2 = Long.valueOf(j16);
        int i12 = 0;
        if (this.f23858g.g() && jVar != null) {
            z11 = false;
        }
        int d5 = y.d(tVar2, valueOf2, z11);
        long j17 = d5 + j15;
        if (d5 >= 0) {
            c.C0046c c0046c = (c.C0046c) tVar2.get(d5);
            long j18 = c0046c.f4773e + c0046c.f4771c;
            t tVar3 = cVar.f4761s;
            if (j16 < j18) {
                tVar = c0046c.u;
            } else {
                tVar = tVar3;
            }
            while (true) {
                if (i12 >= tVar.size()) {
                    break;
                }
                c.a aVar = (c.a) tVar.get(i12);
                if (j16 < aVar.f4773e + aVar.f4771c) {
                    if (aVar.f4764t) {
                        if (tVar == tVar3) {
                            j12 = 1;
                        } else {
                            j12 = 0;
                        }
                        j17 += j12;
                        i10 = i12;
                    }
                } else {
                    i12++;
                }
            }
        }
        return new Pair<>(Long.valueOf(j17), Integer.valueOf(i10));
    }

    public final a d(int i10, Uri uri) {
        if (uri == null) {
            return null;
        }
        f fVar = this.f23860j;
        byte[] remove = fVar.f23851a.remove(uri);
        if (remove != null) {
            fVar.f23851a.put(uri, remove);
            return null;
        }
        return new a(this.f23854c, new e2.d(uri, 0L, 1, null, Collections.emptyMap(), 0L, -1L, null, 1, null), this.f23857f[i10], this.f23867q.p(), this.f23867q.r(), this.f23863m);
    }
}
