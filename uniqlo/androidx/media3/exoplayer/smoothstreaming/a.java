package androidx.media3.exoplayer.smoothstreaming;

import android.net.Uri;
import androidx.media3.datasource.a;
import androidx.media3.exoplayer.smoothstreaming.b;
import androidx.media3.exoplayer.smoothstreaming.manifest.a;
import androidx.media3.exoplayer.source.BehindLiveWindowException;
import androidx.media3.exoplayer.upstream.b;
import d2.w;
import d2.y;
import h2.i1;
import java.util.Collections;
import java.util.List;
import s3.e;
import s3.j;
import s3.k;
import u2.d;
import u2.f;
import u2.g;
import u2.m;
import u2.n;
import w2.i;
import x2.h;

/* compiled from: DefaultSsChunkSource.java */
/* loaded from: classes.dex */
public final class a implements androidx.media3.exoplayer.smoothstreaming.b {

    /* renamed from: a, reason: collision with root package name */
    public final h f4900a;

    /* renamed from: b, reason: collision with root package name */
    public final int f4901b;

    /* renamed from: c, reason: collision with root package name */
    public final f[] f4902c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.media3.datasource.a f4903d;

    /* renamed from: e, reason: collision with root package name */
    public i f4904e;

    /* renamed from: f, reason: collision with root package name */
    public androidx.media3.exoplayer.smoothstreaming.manifest.a f4905f;

    /* renamed from: g, reason: collision with root package name */
    public int f4906g;
    public BehindLiveWindowException h;

    /* compiled from: DefaultSsChunkSource.java */
    /* renamed from: androidx.media3.exoplayer.smoothstreaming.a$a, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0049a implements b.a {

        /* renamed from: a, reason: collision with root package name */
        public final a.InterfaceC0040a f4907a;

        public C0049a(a.InterfaceC0040a interfaceC0040a) {
            this.f4907a = interfaceC0040a;
        }

        @Override // androidx.media3.exoplayer.smoothstreaming.b.a
        public final a a(h hVar, androidx.media3.exoplayer.smoothstreaming.manifest.a aVar, int i10, i iVar, e2.i iVar2) {
            androidx.media3.datasource.a a10 = this.f4907a.a();
            if (iVar2 != null) {
                a10.m(iVar2);
            }
            return new a(hVar, aVar, i10, iVar, a10);
        }
    }

    /* compiled from: DefaultSsChunkSource.java */
    /* loaded from: classes.dex */
    public static final class b extends u2.b {

        /* renamed from: e, reason: collision with root package name */
        public final a.b f4908e;

        public b(a.b bVar, int i10) {
            super(i10, bVar.f4971k - 1);
            this.f4908e = bVar;
        }

        @Override // u2.n
        public final long a() {
            c();
            return this.f4908e.f4975o[(int) this.f31972d];
        }

        @Override // u2.n
        public final long b() {
            return this.f4908e.b((int) this.f31972d) + a();
        }
    }

    public a(h hVar, androidx.media3.exoplayer.smoothstreaming.manifest.a aVar, int i10, i iVar, androidx.media3.datasource.a aVar2) {
        k[] kVarArr;
        int i11;
        this.f4900a = hVar;
        this.f4905f = aVar;
        this.f4901b = i10;
        this.f4904e = iVar;
        this.f4903d = aVar2;
        a.b bVar = aVar.f4957f[i10];
        this.f4902c = new f[iVar.length()];
        int i12 = 0;
        while (i12 < this.f4902c.length) {
            int k10 = iVar.k(i12);
            androidx.media3.common.i iVar2 = bVar.f4970j[k10];
            if (iVar2.f3975w != null) {
                a.C0050a c0050a = aVar.f4956e;
                c0050a.getClass();
                kVarArr = c0050a.f4961c;
            } else {
                kVarArr = null;
            }
            int i13 = bVar.f4962a;
            if (i13 == 2) {
                i11 = 4;
            } else {
                i11 = 0;
            }
            int i14 = i12;
            this.f4902c[i14] = new d(new e(3, null, new j(k10, i13, bVar.f4964c, -9223372036854775807L, aVar.f4958g, iVar2, 0, kVarArr, i11, null, null), Collections.emptyList()), bVar.f4962a, iVar2);
            i12 = i14 + 1;
        }
    }

    @Override // u2.i
    public final void a() {
        for (f fVar : this.f4902c) {
            ((d) fVar).f31976a.a();
        }
    }

    @Override // androidx.media3.exoplayer.smoothstreaming.b
    public final void b(i iVar) {
        this.f4904e = iVar;
    }

    @Override // u2.i
    public final void c() {
        BehindLiveWindowException behindLiveWindowException = this.h;
        if (behindLiveWindowException == null) {
            this.f4900a.c();
            return;
        }
        throw behindLiveWindowException;
    }

    @Override // u2.i
    public final long d(long j10, i1 i1Var) {
        long j11;
        a.b bVar = this.f4905f.f4957f[this.f4901b];
        int f10 = y.f(bVar.f4975o, j10, true);
        long[] jArr = bVar.f4975o;
        long j12 = jArr[f10];
        if (j12 < j10 && f10 < bVar.f4971k - 1) {
            j11 = jArr[f10 + 1];
        } else {
            j11 = j12;
        }
        return i1Var.a(j10, j12, j11);
    }

    @Override // u2.i
    public final void e(long j10, long j11, List<? extends m> list, g gVar) {
        int c10;
        long b9;
        long j12;
        boolean z10;
        boolean z11;
        boolean z12;
        if (this.h != null) {
            return;
        }
        a.b[] bVarArr = this.f4905f.f4957f;
        int i10 = this.f4901b;
        a.b bVar = bVarArr[i10];
        if (bVar.f4971k == 0) {
            gVar.f32000b = !r1.f4955d;
            return;
        }
        boolean isEmpty = list.isEmpty();
        long[] jArr = bVar.f4975o;
        if (isEmpty) {
            c10 = y.f(jArr, j11, true);
        } else {
            c10 = (int) (list.get(list.size() - 1).c() - this.f4906g);
            if (c10 < 0) {
                this.h = new BehindLiveWindowException();
                return;
            }
        }
        int i11 = c10;
        if (i11 >= bVar.f4971k) {
            gVar.f32000b = !this.f4905f.f4955d;
            return;
        }
        long j13 = j11 - j10;
        androidx.media3.exoplayer.smoothstreaming.manifest.a aVar = this.f4905f;
        if (!aVar.f4955d) {
            b9 = -9223372036854775807L;
        } else {
            a.b bVar2 = aVar.f4957f[i10];
            int i12 = bVar2.f4971k - 1;
            b9 = (bVar2.b(i12) + bVar2.f4975o[i12]) - j10;
        }
        int length = this.f4904e.length();
        n[] nVarArr = new n[length];
        for (int i13 = 0; i13 < length; i13++) {
            this.f4904e.k(i13);
            nVarArr[i13] = new b(bVar, i11);
        }
        this.f4904e.m(j10, j13, b9, list, nVarArr);
        long j14 = jArr[i11];
        long b10 = bVar.b(i11) + j14;
        if (list.isEmpty()) {
            j12 = j11;
        } else {
            j12 = -9223372036854775807L;
        }
        int i14 = i11 + this.f4906g;
        int d5 = this.f4904e.d();
        f fVar = this.f4902c[d5];
        int k10 = this.f4904e.k(d5);
        androidx.media3.common.i[] iVarArr = bVar.f4970j;
        if (iVarArr != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        List<Long> list2 = bVar.f4974n;
        if (list2 != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        ac.g.i(z11);
        if (i11 < list2.size()) {
            z12 = true;
        } else {
            z12 = false;
        }
        ac.g.i(z12);
        String num = Integer.toString(iVarArr[k10].f3969p);
        String l10 = list2.get(i11).toString();
        Uri d10 = w.d(bVar.f4972l, bVar.f4973m.replace("{bitrate}", num).replace("{Bitrate}", num).replace("{start time}", l10).replace("{start_time}", l10));
        gVar.f31999a = new u2.j(this.f4903d, new e2.d(d10), this.f4904e.o(), this.f4904e.p(), this.f4904e.r(), j14, b10, j12, -9223372036854775807L, i14, 1, j14, fVar);
    }

    @Override // androidx.media3.exoplayer.smoothstreaming.b
    public final void h(androidx.media3.exoplayer.smoothstreaming.manifest.a aVar) {
        a.b[] bVarArr = this.f4905f.f4957f;
        int i10 = this.f4901b;
        a.b bVar = bVarArr[i10];
        int i11 = bVar.f4971k;
        a.b bVar2 = aVar.f4957f[i10];
        if (i11 != 0 && bVar2.f4971k != 0) {
            int i12 = i11 - 1;
            long[] jArr = bVar.f4975o;
            long b9 = bVar.b(i12) + jArr[i12];
            long j10 = bVar2.f4975o[0];
            if (b9 <= j10) {
                this.f4906g += i11;
            } else {
                this.f4906g = y.f(jArr, j10, true) + this.f4906g;
            }
        } else {
            this.f4906g += i11;
        }
        this.f4905f = aVar;
    }

    @Override // u2.i
    public final boolean i(long j10, u2.e eVar, List<? extends m> list) {
        if (this.h != null) {
            return false;
        }
        return this.f4904e.b(j10, eVar, list);
    }

    @Override // u2.i
    public final int j(long j10, List<? extends m> list) {
        if (this.h == null && this.f4904e.length() >= 2) {
            return this.f4904e.l(j10, list);
        }
        return list.size();
    }

    @Override // u2.i
    public final boolean k(u2.e eVar, boolean z10, b.c cVar, androidx.media3.exoplayer.upstream.b bVar) {
        b.C0052b c10 = bVar.c(w2.m.a(this.f4904e), cVar);
        if (z10 && c10 != null && c10.f5226a == 2) {
            i iVar = this.f4904e;
            if (iVar.e(iVar.a(eVar.f31994d), c10.f5227b)) {
                return true;
            }
        }
        return false;
    }

    @Override // u2.i
    public final void f(u2.e eVar) {
    }
}
