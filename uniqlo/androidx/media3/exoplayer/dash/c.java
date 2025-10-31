package androidx.media3.exoplayer.dash;

import android.os.SystemClock;
import androidx.media3.datasource.HttpDataSource;
import androidx.media3.datasource.a;
import androidx.media3.exoplayer.dash.a;
import androidx.media3.exoplayer.dash.d;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.media3.exoplayer.upstream.b;
import b3.d0;
import b3.n;
import d2.y;
import h2.i1;
import i2.i0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import l2.j;
import s3.e;
import u2.f;
import u2.g;
import u2.l;
import u2.m;
import u2.n;
import u2.o;
import w2.i;
import x2.h;
import xd.t;

/* compiled from: DefaultDashChunkSource.java */
/* loaded from: classes.dex */
public final class c implements androidx.media3.exoplayer.dash.a {

    /* renamed from: a, reason: collision with root package name */
    public final h f4551a;

    /* renamed from: b, reason: collision with root package name */
    public final k2.b f4552b;

    /* renamed from: c, reason: collision with root package name */
    public final int[] f4553c;

    /* renamed from: d, reason: collision with root package name */
    public final int f4554d;

    /* renamed from: e, reason: collision with root package name */
    public final androidx.media3.datasource.a f4555e;

    /* renamed from: f, reason: collision with root package name */
    public final long f4556f;

    /* renamed from: g, reason: collision with root package name */
    public final d.c f4557g;
    public final b[] h;

    /* renamed from: i, reason: collision with root package name */
    public i f4558i;

    /* renamed from: j, reason: collision with root package name */
    public l2.c f4559j;

    /* renamed from: k, reason: collision with root package name */
    public int f4560k;

    /* renamed from: l, reason: collision with root package name */
    public BehindLiveWindowException f4561l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4562m;

    /* compiled from: DefaultDashChunkSource.java */
    /* loaded from: classes.dex */
    public static final class a implements a.InterfaceC0042a {

        /* renamed from: a, reason: collision with root package name */
        public final a.InterfaceC0040a f4563a;

        public a(a.InterfaceC0040a interfaceC0040a) {
            this.f4563a = interfaceC0040a;
        }

        @Override // androidx.media3.exoplayer.dash.a.InterfaceC0042a
        public final c a(h hVar, l2.c cVar, k2.b bVar, int i10, int[] iArr, i iVar, int i11, long j10, boolean z10, ArrayList arrayList, d.c cVar2, e2.i iVar2, i0 i0Var) {
            androidx.media3.datasource.a a10 = this.f4563a.a();
            if (iVar2 != null) {
                a10.m(iVar2);
            }
            return new c(hVar, cVar, bVar, i10, iArr, iVar, i11, a10, j10, z10, arrayList, cVar2);
        }
    }

    /* compiled from: DefaultDashChunkSource.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final f f4564a;

        /* renamed from: b, reason: collision with root package name */
        public final j f4565b;

        /* renamed from: c, reason: collision with root package name */
        public final l2.b f4566c;

        /* renamed from: d, reason: collision with root package name */
        public final k2.c f4567d;

        /* renamed from: e, reason: collision with root package name */
        public final long f4568e;

        /* renamed from: f, reason: collision with root package name */
        public final long f4569f;

        public b(long j10, j jVar, l2.b bVar, f fVar, long j11, k2.c cVar) {
            this.f4568e = j10;
            this.f4565b = jVar;
            this.f4566c = bVar;
            this.f4569f = j11;
            this.f4564a = fVar;
            this.f4567d = cVar;
        }

        public final b a(long j10, j jVar) {
            long h;
            long h10;
            k2.c d5 = this.f4565b.d();
            k2.c d10 = jVar.d();
            if (d5 == null) {
                return new b(j10, jVar, this.f4566c, this.f4564a, this.f4569f, d5);
            }
            if (!d5.i()) {
                return new b(j10, jVar, this.f4566c, this.f4564a, this.f4569f, d10);
            }
            long k10 = d5.k(j10);
            if (k10 == 0) {
                return new b(j10, jVar, this.f4566c, this.f4564a, this.f4569f, d10);
            }
            long j11 = d5.j();
            long b9 = d5.b(j11);
            long j12 = (k10 + j11) - 1;
            long c10 = d5.c(j12, j10) + d5.b(j12);
            long j13 = d10.j();
            long b10 = d10.b(j13);
            long j14 = this.f4569f;
            if (c10 == b10) {
                h = j12 + 1;
            } else if (c10 >= b10) {
                if (b10 < b9) {
                    h10 = j14 - (d10.h(b9, j10) - j11);
                    return new b(j10, jVar, this.f4566c, this.f4564a, h10, d10);
                }
                h = d5.h(b10, j10);
            } else {
                throw new BehindLiveWindowException();
            }
            h10 = (h - j13) + j14;
            return new b(j10, jVar, this.f4566c, this.f4564a, h10, d10);
        }

        public final long b(long j10) {
            k2.c cVar = this.f4567d;
            long j11 = this.f4568e;
            return (cVar.l(j11, j10) + (cVar.e(j11, j10) + this.f4569f)) - 1;
        }

        public final long c(long j10) {
            return this.f4567d.c(j10 - this.f4569f, this.f4568e) + d(j10);
        }

        public final long d(long j10) {
            return this.f4567d.b(j10 - this.f4569f);
        }

        public final boolean e(long j10, long j11) {
            if (this.f4567d.i() || j11 == -9223372036854775807L || c(j10) <= j11) {
                return true;
            }
            return false;
        }
    }

    /* compiled from: DefaultDashChunkSource.java */
    /* renamed from: androidx.media3.exoplayer.dash.c$c, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0043c extends u2.b {

        /* renamed from: e, reason: collision with root package name */
        public final b f4570e;

        public C0043c(b bVar, long j10, long j11) {
            super(j10, j11);
            this.f4570e = bVar;
        }

        @Override // u2.n
        public final long a() {
            c();
            return this.f4570e.d(this.f31972d);
        }

        @Override // u2.n
        public final long b() {
            c();
            return this.f4570e.c(this.f31972d);
        }
    }

    public c(h hVar, l2.c cVar, k2.b bVar, int i10, int[] iArr, i iVar, int i11, androidx.media3.datasource.a aVar, long j10, boolean z10, ArrayList arrayList, d.c cVar2) {
        int i12;
        int i13;
        n eVar;
        androidx.media3.common.i iVar2;
        u2.d dVar;
        this.f4551a = hVar;
        this.f4559j = cVar;
        this.f4552b = bVar;
        this.f4553c = iArr;
        this.f4558i = iVar;
        this.f4554d = i11;
        this.f4555e = aVar;
        this.f4560k = i10;
        this.f4556f = j10;
        this.f4557g = cVar2;
        long e10 = cVar.e(i10);
        ArrayList<j> m4 = m();
        this.h = new b[iVar.length()];
        int i14 = 0;
        int i15 = 0;
        while (i15 < this.h.length) {
            j jVar = m4.get(iVar.k(i15));
            l2.b d5 = bVar.d(jVar.f22104b);
            b[] bVarArr = this.h;
            l2.b bVar2 = d5 == null ? jVar.f22104b.get(i14) : d5;
            androidx.media3.common.i iVar3 = jVar.f22103a;
            String str = iVar3.f3972s;
            if (a2.n.l(str)) {
                dVar = null;
            } else {
                if (str == null || (!str.startsWith("video/webm") && !str.startsWith("audio/webm") && !str.startsWith("application/webm") && !str.startsWith("video/x-matroska") && !str.startsWith("audio/x-matroska") && !str.startsWith("application/x-matroska"))) {
                    i12 = i14;
                } else {
                    i12 = 1;
                }
                if (i12 != 0) {
                    eVar = new q3.d(1);
                    iVar2 = iVar3;
                } else {
                    if (z10) {
                        i13 = 4;
                    } else {
                        i13 = i14;
                    }
                    iVar2 = iVar3;
                    eVar = new e(i13, null, null, arrayList, cVar2);
                }
                dVar = new u2.d(eVar, i11, iVar2);
            }
            int i16 = i15;
            bVarArr[i16] = new b(e10, jVar, bVar2, dVar, 0L, jVar.d());
            i15 = i16 + 1;
            i14 = 0;
        }
    }

    @Override // u2.i
    public final void a() {
        for (b bVar : this.h) {
            f fVar = bVar.f4564a;
            if (fVar != null) {
                ((u2.d) fVar).f31976a.a();
            }
        }
    }

    @Override // androidx.media3.exoplayer.dash.a
    public final void b(i iVar) {
        this.f4558i = iVar;
    }

    @Override // u2.i
    public final void c() {
        BehindLiveWindowException behindLiveWindowException = this.f4561l;
        if (behindLiveWindowException == null) {
            this.f4551a.c();
            return;
        }
        throw behindLiveWindowException;
    }

    @Override // u2.i
    public final long d(long j10, i1 i1Var) {
        long j11;
        for (b bVar : this.h) {
            k2.c cVar = bVar.f4567d;
            if (cVar != null) {
                long j12 = bVar.f4568e;
                long k10 = cVar.k(j12);
                if (k10 != 0) {
                    k2.c cVar2 = bVar.f4567d;
                    long h = cVar2.h(j10, j12);
                    long j13 = bVar.f4569f;
                    long j14 = h + j13;
                    long d5 = bVar.d(j14);
                    if (d5 < j10 && (k10 == -1 || j14 < ((cVar2.j() + j13) + k10) - 1)) {
                        j11 = bVar.d(j14 + 1);
                    } else {
                        j11 = d5;
                    }
                    return i1Var.a(j10, d5, j11);
                }
            }
        }
        return j10;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x0202  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0210  */
    @Override // u2.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(long j10, long j11, List<? extends m> list, g gVar) {
        m mVar;
        b[] bVarArr;
        u2.n[] nVarArr;
        long j12;
        k2.c cVar;
        f fVar;
        long j13;
        boolean z10;
        l2.b bVar;
        f fVar2;
        long j14;
        long i10;
        long j15;
        androidx.media3.datasource.a aVar;
        long j16;
        int i11;
        g gVar2;
        u2.e jVar;
        l2.b bVar2;
        int i12;
        l2.i iVar;
        long j17;
        long j18;
        long i13;
        boolean z11;
        if (this.f4561l != null) {
            return;
        }
        long j19 = j11 - j10;
        long K = y.K(this.f4559j.b(this.f4560k).f22091b) + y.K(this.f4559j.f22058a) + j11;
        d.c cVar2 = this.f4557g;
        if (cVar2 != null) {
            d dVar = d.this;
            l2.c cVar3 = dVar.f4576f;
            if (!cVar3.f22061d) {
                z11 = false;
            } else if (dVar.f4578p) {
                z11 = true;
            } else {
                Map.Entry<Long, Long> ceilingEntry = dVar.f4575e.ceilingEntry(Long.valueOf(cVar3.h));
                d.b bVar3 = dVar.f4572b;
                if (ceilingEntry != null && ceilingEntry.getValue().longValue() < K) {
                    long longValue = ceilingEntry.getKey().longValue();
                    DashMediaSource dashMediaSource = DashMediaSource.this;
                    long j20 = dashMediaSource.V;
                    if (j20 == -9223372036854775807L || j20 < longValue) {
                        dashMediaSource.V = longValue;
                    }
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (z11 && dVar.f4577i) {
                    dVar.f4578p = true;
                    dVar.f4577i = false;
                    DashMediaSource dashMediaSource2 = DashMediaSource.this;
                    dashMediaSource2.L.removeCallbacks(dashMediaSource2.E);
                    dashMediaSource2.B();
                }
            }
            if (z11) {
                return;
            }
        }
        long K2 = y.K(y.u(this.f4556f));
        long l10 = l(K2);
        l2.i iVar2 = null;
        if (list.isEmpty()) {
            mVar = null;
        } else {
            mVar = list.get(list.size() - 1);
        }
        int length = this.f4558i.length();
        u2.n[] nVarArr2 = new u2.n[length];
        int i14 = 0;
        while (true) {
            bVarArr = this.h;
            if (i14 >= length) {
                break;
            }
            b bVar4 = bVarArr[i14];
            k2.c cVar4 = bVar4.f4567d;
            n.a aVar2 = u2.n.f32036a;
            if (cVar4 == null) {
                nVarArr2[i14] = aVar2;
                j18 = j19;
                j17 = l10;
            } else {
                j17 = l10;
                long j21 = bVar4.f4568e;
                long e10 = cVar4.e(j21, K2);
                long j22 = bVar4.f4569f;
                long j23 = e10 + j22;
                long b9 = bVar4.b(K2);
                if (mVar != null) {
                    j18 = j19;
                    i13 = mVar.c();
                } else {
                    j18 = j19;
                    i13 = y.i(bVar4.f4567d.h(j11, j21) + j22, j23, b9);
                }
                if (i13 < j23) {
                    nVarArr2[i14] = aVar2;
                } else {
                    nVarArr2[i14] = new C0043c(n(i14), i13, b9);
                }
            }
            i14++;
            l10 = j17;
            j19 = j18;
        }
        long j24 = j19;
        long j25 = l10;
        if (this.f4559j.f22061d) {
            b bVar5 = bVarArr[0];
            nVarArr = nVarArr2;
            if (bVar5.f4567d.k(bVar5.f4568e) != 0) {
                j12 = Math.max(0L, Math.min(l(K2), bVarArr[0].c(bVarArr[0].b(K2))) - j10);
                this.f4558i.m(j10, j24, j12, list, nVarArr);
                b n10 = n(this.f4558i.d());
                cVar = n10.f4567d;
                l2.b bVar6 = n10.f4566c;
                fVar = n10.f4564a;
                j jVar2 = n10.f4565b;
                if (fVar != null) {
                    if (((u2.d) fVar).f31984q == null) {
                        iVar = jVar2.f22109i;
                    } else {
                        iVar = null;
                    }
                    if (cVar == null) {
                        iVar2 = jVar2.m();
                    }
                    l2.i iVar3 = iVar2;
                    if (iVar != null || iVar3 != null) {
                        androidx.media3.datasource.a aVar3 = this.f4555e;
                        androidx.media3.common.i o10 = this.f4558i.o();
                        int p10 = this.f4558i.p();
                        Object r10 = this.f4558i.r();
                        if (iVar != null) {
                            l2.i a10 = iVar.a(iVar3, bVar6.f22054a);
                            if (a10 != null) {
                                iVar = a10;
                            }
                        } else {
                            iVar = iVar3;
                        }
                        gVar.f31999a = new l(aVar3, k2.d.a(jVar2, bVar6.f22054a, iVar, 0), o10, p10, r10, n10.f4564a);
                        return;
                    }
                }
                j13 = n10.f4568e;
                if (j13 == -9223372036854775807L) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (cVar.k(j13) != 0) {
                    gVar.f32000b = z10;
                    return;
                }
                long e11 = cVar.e(j13, K2);
                boolean z12 = z10;
                long j26 = n10.f4569f;
                long j27 = e11 + j26;
                long b10 = n10.b(K2);
                if (mVar != null) {
                    long c10 = mVar.c();
                    bVar = bVar6;
                    fVar2 = fVar;
                    j14 = j13;
                    i10 = c10;
                } else {
                    bVar = bVar6;
                    fVar2 = fVar;
                    j14 = j13;
                    i10 = y.i(cVar.h(j11, j13) + j26, j27, b10);
                }
                if (i10 < j27) {
                    this.f4561l = new BehindLiveWindowException();
                    return;
                }
                if (i10 <= b10 && (!this.f4562m || i10 < b10)) {
                    if (z12 && n10.d(i10) >= j14) {
                        gVar.f32000b = true;
                        return;
                    }
                    int min = (int) Math.min(1, (b10 - i10) + 1);
                    if (j13 != -9223372036854775807L) {
                        while (min > 1 && n10.d((min + i10) - 1) >= j14) {
                            min--;
                        }
                    }
                    if (list.isEmpty()) {
                        j15 = j11;
                    } else {
                        j15 = -9223372036854775807L;
                    }
                    androidx.media3.datasource.a aVar4 = this.f4555e;
                    int i15 = this.f4554d;
                    androidx.media3.common.i o11 = this.f4558i.o();
                    int p11 = this.f4558i.p();
                    Object r11 = this.f4558i.r();
                    long d5 = n10.d(i10);
                    l2.i g4 = cVar.g(i10 - j26);
                    if (fVar2 == null) {
                        long c11 = n10.c(i10);
                        if (n10.e(i10, j25)) {
                            bVar2 = bVar;
                            i12 = 0;
                        } else {
                            bVar2 = bVar;
                            i12 = 8;
                        }
                        jVar = new o(aVar4, k2.d.a(jVar2, bVar2.f22054a, g4, i12), o11, p11, r11, d5, c11, i10, i15, o11);
                        gVar2 = gVar;
                    } else {
                        l2.b bVar7 = bVar;
                        l2.i iVar4 = g4;
                        int i16 = 1;
                        int i17 = 1;
                        while (true) {
                            if (i17 < min) {
                                int i18 = min;
                                aVar = aVar4;
                                l2.i a11 = iVar4.a(cVar.g((i17 + i10) - j26), bVar7.f22054a);
                                if (a11 == null) {
                                    break;
                                }
                                i16++;
                                i17++;
                                iVar4 = a11;
                                aVar4 = aVar;
                                min = i18;
                            } else {
                                aVar = aVar4;
                                break;
                            }
                        }
                        long j28 = (i16 + i10) - 1;
                        long c12 = n10.c(j28);
                        if (j13 != -9223372036854775807L && j14 <= c12) {
                            j16 = j14;
                        } else {
                            j16 = -9223372036854775807L;
                        }
                        if (n10.e(j28, j25)) {
                            i11 = 0;
                        } else {
                            i11 = 8;
                        }
                        int i19 = i16;
                        gVar2 = gVar;
                        jVar = new u2.j(aVar, k2.d.a(jVar2, bVar7.f22054a, iVar4, i11), o11, p11, r11, d5, c12, j15, j16, i10, i19, -jVar2.f22105c, n10.f4564a);
                    }
                    gVar2.f31999a = jVar;
                    return;
                }
                gVar.f32000b = z12;
                return;
            }
        } else {
            nVarArr = nVarArr2;
        }
        j12 = -9223372036854775807L;
        this.f4558i.m(j10, j24, j12, list, nVarArr);
        b n102 = n(this.f4558i.d());
        cVar = n102.f4567d;
        l2.b bVar62 = n102.f4566c;
        fVar = n102.f4564a;
        j jVar22 = n102.f4565b;
        if (fVar != null) {
        }
        j13 = n102.f4568e;
        if (j13 == -9223372036854775807L) {
        }
        if (cVar.k(j13) != 0) {
        }
    }

    @Override // u2.i
    public final void f(u2.e eVar) {
        b3.g gVar;
        if (eVar instanceof l) {
            int a10 = this.f4558i.a(((l) eVar).f31994d);
            b[] bVarArr = this.h;
            b bVar = bVarArr[a10];
            if (bVar.f4567d == null) {
                f fVar = bVar.f4564a;
                d0 d0Var = ((u2.d) fVar).f31983p;
                if (d0Var instanceof b3.g) {
                    gVar = (b3.g) d0Var;
                } else {
                    gVar = null;
                }
                if (gVar != null) {
                    j jVar = bVar.f4565b;
                    bVarArr[a10] = new b(bVar.f4568e, jVar, bVar.f4566c, fVar, bVar.f4569f, new k2.e(gVar, jVar.f22105c));
                }
            }
        }
        d.c cVar = this.f4557g;
        if (cVar != null) {
            long j10 = cVar.f4585d;
            if (j10 == -9223372036854775807L || eVar.h > j10) {
                cVar.f4585d = eVar.h;
            }
            d.this.f4577i = true;
        }
    }

    @Override // androidx.media3.exoplayer.dash.a
    public final void g(l2.c cVar, int i10) {
        b[] bVarArr = this.h;
        try {
            this.f4559j = cVar;
            this.f4560k = i10;
            long e10 = cVar.e(i10);
            ArrayList<j> m4 = m();
            for (int i11 = 0; i11 < bVarArr.length; i11++) {
                bVarArr[i11] = bVarArr[i11].a(e10, m4.get(this.f4558i.k(i11)));
            }
        } catch (BehindLiveWindowException e11) {
            this.f4561l = e11;
        }
    }

    @Override // u2.i
    public final boolean i(long j10, u2.e eVar, List<? extends m> list) {
        if (this.f4561l != null) {
            return false;
        }
        return this.f4558i.b(j10, eVar, list);
    }

    @Override // u2.i
    public final int j(long j10, List<? extends m> list) {
        if (this.f4561l == null && this.f4558i.length() >= 2) {
            return this.f4558i.l(j10, list);
        }
        return list.size();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004b A[RETURN] */
    @Override // u2.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean k(u2.e eVar, boolean z10, b.c cVar, androidx.media3.exoplayer.upstream.b bVar) {
        b.C0052b c10;
        boolean z11;
        boolean z12;
        if (!z10) {
            return false;
        }
        d.c cVar2 = this.f4557g;
        if (cVar2 != null) {
            long j10 = cVar2.f4585d;
            if (j10 != -9223372036854775807L && j10 < eVar.f31997g) {
                z11 = true;
            } else {
                z11 = false;
            }
            d dVar = d.this;
            if (dVar.f4576f.f22061d) {
                if (!dVar.f4578p) {
                    if (z11) {
                        if (dVar.f4577i) {
                            dVar.f4578p = true;
                            dVar.f4577i = false;
                            DashMediaSource dashMediaSource = DashMediaSource.this;
                            dashMediaSource.L.removeCallbacks(dashMediaSource.E);
                            dashMediaSource.B();
                        }
                    }
                }
                z12 = true;
                if (z12) {
                    return true;
                }
            }
            z12 = false;
            if (z12) {
            }
        }
        boolean z13 = this.f4559j.f22061d;
        b[] bVarArr = this.h;
        if (!z13 && (eVar instanceof m)) {
            IOException iOException = cVar.f5228a;
            if ((iOException instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) iOException).f4341d == 404) {
                b bVar2 = bVarArr[this.f4558i.a(eVar.f31994d)];
                long k10 = bVar2.f4567d.k(bVar2.f4568e);
                if (k10 != -1 && k10 != 0) {
                    if (((m) eVar).c() > ((bVar2.f4567d.j() + bVar2.f4569f) + k10) - 1) {
                        this.f4562m = true;
                        return true;
                    }
                }
            }
        }
        b bVar3 = bVarArr[this.f4558i.a(eVar.f31994d)];
        t<l2.b> tVar = bVar3.f4565b.f22104b;
        k2.b bVar4 = this.f4552b;
        l2.b d5 = bVar4.d(tVar);
        l2.b bVar5 = bVar3.f4566c;
        if (d5 != null && !bVar5.equals(d5)) {
            return true;
        }
        i iVar = this.f4558i;
        t<l2.b> tVar2 = bVar3.f4565b.f22104b;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        int length = iVar.length();
        int i10 = 0;
        for (int i11 = 0; i11 < length; i11++) {
            if (iVar.g(i11, elapsedRealtime)) {
                i10++;
            }
        }
        HashSet hashSet = new HashSet();
        for (int i12 = 0; i12 < tVar2.size(); i12++) {
            hashSet.add(Integer.valueOf(tVar2.get(i12).f22056c));
        }
        int size = hashSet.size();
        HashSet hashSet2 = new HashSet();
        ArrayList b9 = bVar4.b(tVar2);
        for (int i13 = 0; i13 < b9.size(); i13++) {
            hashSet2.add(Integer.valueOf(((l2.b) b9.get(i13)).f22056c));
        }
        b.a aVar = new b.a(size, size - hashSet2.size(), length, i10);
        if ((!aVar.a(2) && !aVar.a(1)) || (c10 = bVar.c(aVar, cVar)) == null) {
            return false;
        }
        int i14 = c10.f5226a;
        if (!aVar.a(i14)) {
            return false;
        }
        long j11 = c10.f5227b;
        if (i14 == 2) {
            i iVar2 = this.f4558i;
            return iVar2.e(iVar2.a(eVar.f31994d), j11);
        }
        if (i14 != 1) {
            return false;
        }
        long elapsedRealtime2 = SystemClock.elapsedRealtime() + j11;
        k2.b.a(bVar5.f22055b, elapsedRealtime2, bVar4.f20563a);
        int i15 = bVar5.f22056c;
        if (i15 != Integer.MIN_VALUE) {
            k2.b.a(Integer.valueOf(i15), elapsedRealtime2, bVar4.f20564b);
        }
        return true;
    }

    public final long l(long j10) {
        l2.c cVar = this.f4559j;
        long j11 = cVar.f22058a;
        if (j11 == -9223372036854775807L) {
            return -9223372036854775807L;
        }
        return j10 - y.K(j11 + cVar.b(this.f4560k).f22091b);
    }

    public final ArrayList<j> m() {
        List<l2.a> list = this.f4559j.b(this.f4560k).f22092c;
        ArrayList<j> arrayList = new ArrayList<>();
        for (int i10 : this.f4553c) {
            arrayList.addAll(list.get(i10).f22050c);
        }
        return arrayList;
    }

    public final b n(int i10) {
        b[] bVarArr = this.h;
        b bVar = bVarArr[i10];
        l2.b d5 = this.f4552b.d(bVar.f4565b.f22104b);
        if (d5 != null && !d5.equals(bVar.f4566c)) {
            b bVar2 = new b(bVar.f4568e, bVar.f4565b, d5, bVar.f4564a, bVar.f4569f, bVar.f4567d);
            bVarArr[i10] = bVar2;
            return bVar2;
        }
        return bVar;
    }
}
