package androidx.media3.exoplayer.source;

import androidx.media3.common.u;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.source.h;
import h2.i1;
import h2.j0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;

/* compiled from: MergingMediaPeriod.java */
/* loaded from: classes.dex */
public final class k implements h, h.a {

    /* renamed from: a, reason: collision with root package name */
    public final h[] f5064a;

    /* renamed from: b, reason: collision with root package name */
    public final IdentityHashMap<t2.o, Integer> f5065b;

    /* renamed from: c, reason: collision with root package name */
    public final rg.b f5066c;

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList<h> f5067d = new ArrayList<>();

    /* renamed from: e, reason: collision with root package name */
    public final HashMap<u, u> f5068e = new HashMap<>();

    /* renamed from: f, reason: collision with root package name */
    public h.a f5069f;

    /* renamed from: i, reason: collision with root package name */
    public t2.s f5070i;

    /* renamed from: p, reason: collision with root package name */
    public h[] f5071p;

    /* renamed from: q, reason: collision with root package name */
    public t2.c f5072q;

    /* compiled from: MergingMediaPeriod.java */
    /* loaded from: classes.dex */
    public static final class a implements w2.i {

        /* renamed from: a, reason: collision with root package name */
        public final w2.i f5073a;

        /* renamed from: b, reason: collision with root package name */
        public final u f5074b;

        public a(w2.i iVar, u uVar) {
            this.f5073a = iVar;
            this.f5074b = uVar;
        }

        @Override // w2.l
        public final int a(androidx.media3.common.i iVar) {
            return this.f5073a.a(iVar);
        }

        @Override // w2.i
        public final boolean b(long j10, u2.e eVar, List<? extends u2.m> list) {
            return this.f5073a.b(j10, eVar, list);
        }

        @Override // w2.l
        public final u c() {
            return this.f5074b;
        }

        @Override // w2.i
        public final int d() {
            return this.f5073a.d();
        }

        @Override // w2.i
        public final boolean e(int i10, long j10) {
            return this.f5073a.e(i10, j10);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (this.f5073a.equals(aVar.f5073a) && this.f5074b.equals(aVar.f5074b)) {
                return true;
            }
            return false;
        }

        @Override // w2.i
        public final void f() {
            this.f5073a.f();
        }

        @Override // w2.i
        public final boolean g(int i10, long j10) {
            return this.f5073a.g(i10, j10);
        }

        @Override // w2.i
        public final void h(boolean z10) {
            this.f5073a.h(z10);
        }

        public final int hashCode() {
            return this.f5073a.hashCode() + ((this.f5074b.hashCode() + 527) * 31);
        }

        @Override // w2.l
        public final androidx.media3.common.i i(int i10) {
            return this.f5073a.i(i10);
        }

        @Override // w2.i
        public final void j() {
            this.f5073a.j();
        }

        @Override // w2.l
        public final int k(int i10) {
            return this.f5073a.k(i10);
        }

        @Override // w2.i
        public final int l(long j10, List<? extends u2.m> list) {
            return this.f5073a.l(j10, list);
        }

        @Override // w2.l
        public final int length() {
            return this.f5073a.length();
        }

        @Override // w2.i
        public final void m(long j10, long j11, long j12, List<? extends u2.m> list, u2.n[] nVarArr) {
            this.f5073a.m(j10, j11, j12, list, nVarArr);
        }

        @Override // w2.i
        public final int n() {
            return this.f5073a.n();
        }

        @Override // w2.i
        public final androidx.media3.common.i o() {
            return this.f5073a.o();
        }

        @Override // w2.i
        public final int p() {
            return this.f5073a.p();
        }

        @Override // w2.i
        public final void q(float f10) {
            this.f5073a.q(f10);
        }

        @Override // w2.i
        public final Object r() {
            return this.f5073a.r();
        }

        @Override // w2.i
        public final void s() {
            this.f5073a.s();
        }

        @Override // w2.i
        public final void t() {
            this.f5073a.t();
        }

        @Override // w2.l
        public final int u(int i10) {
            return this.f5073a.u(i10);
        }
    }

    /* compiled from: MergingMediaPeriod.java */
    /* loaded from: classes.dex */
    public static final class b implements h, h.a {

        /* renamed from: a, reason: collision with root package name */
        public final h f5075a;

        /* renamed from: b, reason: collision with root package name */
        public final long f5076b;

        /* renamed from: c, reason: collision with root package name */
        public h.a f5077c;

        public b(h hVar, long j10) {
            this.f5075a = hVar;
            this.f5076b = j10;
        }

        @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
        public final long a() {
            long a10 = this.f5075a.a();
            if (a10 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return this.f5076b + a10;
        }

        @Override // androidx.media3.exoplayer.source.h.a
        public final void b(h hVar) {
            h.a aVar = this.f5077c;
            aVar.getClass();
            aVar.b(this);
        }

        @Override // androidx.media3.exoplayer.source.q.a
        public final void c(h hVar) {
            h.a aVar = this.f5077c;
            aVar.getClass();
            aVar.c(this);
        }

        @Override // androidx.media3.exoplayer.source.h
        public final long d(long j10, i1 i1Var) {
            long j11 = this.f5076b;
            return this.f5075a.d(j10 - j11, i1Var) + j11;
        }

        @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
        public final boolean e(long j10) {
            return this.f5075a.e(j10 - this.f5076b);
        }

        @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
        public final boolean f() {
            return this.f5075a.f();
        }

        @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
        public final long g() {
            long g4 = this.f5075a.g();
            if (g4 == Long.MIN_VALUE) {
                return Long.MIN_VALUE;
            }
            return this.f5076b + g4;
        }

        @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
        public final void h(long j10) {
            this.f5075a.h(j10 - this.f5076b);
        }

        @Override // androidx.media3.exoplayer.source.h
        public final long j(w2.i[] iVarArr, boolean[] zArr, t2.o[] oVarArr, boolean[] zArr2, long j10) {
            t2.o[] oVarArr2 = new t2.o[oVarArr.length];
            int i10 = 0;
            while (true) {
                t2.o oVar = null;
                if (i10 >= oVarArr.length) {
                    break;
                }
                c cVar = (c) oVarArr[i10];
                if (cVar != null) {
                    oVar = cVar.f5078a;
                }
                oVarArr2[i10] = oVar;
                i10++;
            }
            h hVar = this.f5075a;
            long j11 = this.f5076b;
            long j12 = hVar.j(iVarArr, zArr, oVarArr2, zArr2, j10 - j11);
            for (int i11 = 0; i11 < oVarArr.length; i11++) {
                t2.o oVar2 = oVarArr2[i11];
                if (oVar2 == null) {
                    oVarArr[i11] = null;
                } else {
                    t2.o oVar3 = oVarArr[i11];
                    if (oVar3 == null || ((c) oVar3).f5078a != oVar2) {
                        oVarArr[i11] = new c(oVar2, j11);
                    }
                }
            }
            return j12 + j11;
        }

        @Override // androidx.media3.exoplayer.source.h
        public final void m() {
            this.f5075a.m();
        }

        @Override // androidx.media3.exoplayer.source.h
        public final long n(long j10) {
            long j11 = this.f5076b;
            return this.f5075a.n(j10 - j11) + j11;
        }

        @Override // androidx.media3.exoplayer.source.h
        public final long p() {
            long p10 = this.f5075a.p();
            if (p10 == -9223372036854775807L) {
                return -9223372036854775807L;
            }
            return this.f5076b + p10;
        }

        @Override // androidx.media3.exoplayer.source.h
        public final void q(h.a aVar, long j10) {
            this.f5077c = aVar;
            this.f5075a.q(this, j10 - this.f5076b);
        }

        @Override // androidx.media3.exoplayer.source.h
        public final t2.s r() {
            return this.f5075a.r();
        }

        @Override // androidx.media3.exoplayer.source.h
        public final void u(long j10, boolean z10) {
            this.f5075a.u(j10 - this.f5076b, z10);
        }
    }

    /* compiled from: MergingMediaPeriod.java */
    /* loaded from: classes.dex */
    public static final class c implements t2.o {

        /* renamed from: a, reason: collision with root package name */
        public final t2.o f5078a;

        /* renamed from: b, reason: collision with root package name */
        public final long f5079b;

        public c(t2.o oVar, long j10) {
            this.f5078a = oVar;
            this.f5079b = j10;
        }

        @Override // t2.o
        public final boolean b() {
            return this.f5078a.b();
        }

        @Override // t2.o
        public final void c() {
            this.f5078a.c();
        }

        @Override // t2.o
        public final int l(j0 j0Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            int l10 = this.f5078a.l(j0Var, decoderInputBuffer, i10);
            if (l10 == -4) {
                decoderInputBuffer.f4392e = Math.max(0L, decoderInputBuffer.f4392e + this.f5079b);
            }
            return l10;
        }

        @Override // t2.o
        public final int o(long j10) {
            return this.f5078a.o(j10 - this.f5079b);
        }
    }

    public k(rg.b bVar, long[] jArr, h... hVarArr) {
        this.f5066c = bVar;
        this.f5064a = hVarArr;
        bVar.getClass();
        this.f5072q = new t2.c(new q[0]);
        this.f5065b = new IdentityHashMap<>();
        this.f5071p = new h[0];
        for (int i10 = 0; i10 < hVarArr.length; i10++) {
            long j10 = jArr[i10];
            if (j10 != 0) {
                this.f5064a[i10] = new b(hVarArr[i10], j10);
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final long a() {
        return this.f5072q.a();
    }

    @Override // androidx.media3.exoplayer.source.h.a
    public final void b(h hVar) {
        ArrayList<h> arrayList = this.f5067d;
        arrayList.remove(hVar);
        if (!arrayList.isEmpty()) {
            return;
        }
        h[] hVarArr = this.f5064a;
        int i10 = 0;
        for (h hVar2 : hVarArr) {
            i10 += hVar2.r().f31465a;
        }
        u[] uVarArr = new u[i10];
        int i11 = 0;
        for (int i12 = 0; i12 < hVarArr.length; i12++) {
            t2.s r10 = hVarArr[i12].r();
            int i13 = r10.f31465a;
            int i14 = 0;
            while (i14 < i13) {
                u a10 = r10.a(i14);
                u uVar = new u(i12 + ":" + a10.f4241b, a10.f4243d);
                this.f5068e.put(uVar, a10);
                uVarArr[i11] = uVar;
                i14++;
                i11++;
            }
        }
        this.f5070i = new t2.s(uVarArr);
        h.a aVar = this.f5069f;
        aVar.getClass();
        aVar.b(this);
    }

    @Override // androidx.media3.exoplayer.source.q.a
    public final void c(h hVar) {
        h.a aVar = this.f5069f;
        aVar.getClass();
        aVar.c(this);
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long d(long j10, i1 i1Var) {
        h hVar;
        h[] hVarArr = this.f5071p;
        if (hVarArr.length > 0) {
            hVar = hVarArr[0];
        } else {
            hVar = this.f5064a[0];
        }
        return hVar.d(j10, i1Var);
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final boolean e(long j10) {
        ArrayList<h> arrayList = this.f5067d;
        if (!arrayList.isEmpty()) {
            int size = arrayList.size();
            for (int i10 = 0; i10 < size; i10++) {
                arrayList.get(i10).e(j10);
            }
            return false;
        }
        return this.f5072q.e(j10);
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final boolean f() {
        return this.f5072q.f();
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final long g() {
        return this.f5072q.g();
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final void h(long j10) {
        this.f5072q.h(j10);
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long j(w2.i[] iVarArr, boolean[] zArr, t2.o[] oVarArr, boolean[] zArr2, long j10) {
        IdentityHashMap<t2.o, Integer> identityHashMap;
        t2.o oVar;
        ArrayList arrayList;
        Integer num;
        int intValue;
        int[] iArr = new int[iVarArr.length];
        int[] iArr2 = new int[iVarArr.length];
        int i10 = 0;
        int i11 = 0;
        while (true) {
            int length = iVarArr.length;
            identityHashMap = this.f5065b;
            if (i11 >= length) {
                break;
            }
            t2.o oVar2 = oVarArr[i11];
            if (oVar2 == null) {
                num = null;
            } else {
                num = identityHashMap.get(oVar2);
            }
            if (num == null) {
                intValue = -1;
            } else {
                intValue = num.intValue();
            }
            iArr[i11] = intValue;
            w2.i iVar = iVarArr[i11];
            if (iVar != null) {
                String str = iVar.c().f4241b;
                iArr2[i11] = Integer.parseInt(str.substring(0, str.indexOf(":")));
            } else {
                iArr2[i11] = -1;
            }
            i11++;
        }
        identityHashMap.clear();
        int length2 = iVarArr.length;
        t2.o[] oVarArr2 = new t2.o[length2];
        t2.o[] oVarArr3 = new t2.o[iVarArr.length];
        w2.i[] iVarArr2 = new w2.i[iVarArr.length];
        h[] hVarArr = this.f5064a;
        ArrayList arrayList2 = new ArrayList(hVarArr.length);
        long j11 = j10;
        int i12 = 0;
        while (i12 < hVarArr.length) {
            int i13 = i10;
            while (i13 < iVarArr.length) {
                if (iArr[i13] == i12) {
                    oVar = oVarArr[i13];
                } else {
                    oVar = null;
                }
                oVarArr3[i13] = oVar;
                if (iArr2[i13] == i12) {
                    w2.i iVar2 = iVarArr[i13];
                    iVar2.getClass();
                    arrayList = arrayList2;
                    u uVar = this.f5068e.get(iVar2.c());
                    uVar.getClass();
                    iVarArr2[i13] = new a(iVar2, uVar);
                } else {
                    arrayList = arrayList2;
                    iVarArr2[i13] = null;
                }
                i13++;
                arrayList2 = arrayList;
            }
            ArrayList arrayList3 = arrayList2;
            int i14 = i12;
            h[] hVarArr2 = hVarArr;
            w2.i[] iVarArr3 = iVarArr2;
            long j12 = hVarArr[i12].j(iVarArr2, zArr, oVarArr3, zArr2, j11);
            if (i14 == 0) {
                j11 = j12;
            } else if (j12 != j11) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z10 = false;
            for (int i15 = 0; i15 < iVarArr.length; i15++) {
                boolean z11 = true;
                if (iArr2[i15] == i14) {
                    t2.o oVar3 = oVarArr3[i15];
                    oVar3.getClass();
                    oVarArr2[i15] = oVarArr3[i15];
                    identityHashMap.put(oVar3, Integer.valueOf(i14));
                    z10 = true;
                } else if (iArr[i15] == i14) {
                    if (oVarArr3[i15] != null) {
                        z11 = false;
                    }
                    ac.g.i(z11);
                }
            }
            if (z10) {
                arrayList3.add(hVarArr2[i14]);
            }
            i12 = i14 + 1;
            arrayList2 = arrayList3;
            hVarArr = hVarArr2;
            iVarArr2 = iVarArr3;
            i10 = 0;
        }
        int i16 = i10;
        System.arraycopy(oVarArr2, i16, oVarArr, i16, length2);
        h[] hVarArr3 = (h[]) arrayList2.toArray(new h[i16]);
        this.f5071p = hVarArr3;
        this.f5066c.getClass();
        this.f5072q = new t2.c(hVarArr3);
        return j11;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void m() {
        for (h hVar : this.f5064a) {
            hVar.m();
        }
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long n(long j10) {
        long n10 = this.f5071p[0].n(j10);
        int i10 = 1;
        while (true) {
            h[] hVarArr = this.f5071p;
            if (i10 < hVarArr.length) {
                if (hVarArr[i10].n(n10) == n10) {
                    i10++;
                } else {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else {
                return n10;
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long p() {
        long j10 = -9223372036854775807L;
        for (h hVar : this.f5071p) {
            long p10 = hVar.p();
            if (p10 != -9223372036854775807L) {
                if (j10 == -9223372036854775807L) {
                    for (h hVar2 : this.f5071p) {
                        if (hVar2 == hVar) {
                            break;
                        }
                        if (hVar2.n(p10) != p10) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                    j10 = p10;
                } else if (p10 != j10) {
                    throw new IllegalStateException("Conflicting discontinuities.");
                }
            } else if (j10 != -9223372036854775807L && hVar.n(j10) != j10) {
                throw new IllegalStateException("Unexpected child seekToUs result.");
            }
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void q(h.a aVar, long j10) {
        this.f5069f = aVar;
        ArrayList<h> arrayList = this.f5067d;
        h[] hVarArr = this.f5064a;
        Collections.addAll(arrayList, hVarArr);
        for (h hVar : hVarArr) {
            hVar.q(this, j10);
        }
    }

    @Override // androidx.media3.exoplayer.source.h
    public final t2.s r() {
        t2.s sVar = this.f5070i;
        sVar.getClass();
        return sVar;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void u(long j10, boolean z10) {
        for (h hVar : this.f5071p) {
            hVar.u(j10, z10);
        }
    }
}
