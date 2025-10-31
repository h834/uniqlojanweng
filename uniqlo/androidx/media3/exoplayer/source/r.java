package androidx.media3.exoplayer.source;

import android.net.Uri;
import androidx.media3.common.u;
import androidx.media3.datasource.a;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.source.h;
import androidx.media3.exoplayer.source.j;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.b;
import d2.y;
import h2.i1;
import h2.j0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: SingleSampleMediaPeriod.java */
/* loaded from: classes.dex */
public final class r implements h, Loader.a<b> {

    /* renamed from: a, reason: collision with root package name */
    public final e2.d f5173a;

    /* renamed from: b, reason: collision with root package name */
    public final a.InterfaceC0040a f5174b;

    /* renamed from: c, reason: collision with root package name */
    public final e2.i f5175c;

    /* renamed from: d, reason: collision with root package name */
    public final androidx.media3.exoplayer.upstream.b f5176d;

    /* renamed from: e, reason: collision with root package name */
    public final j.a f5177e;

    /* renamed from: f, reason: collision with root package name */
    public final t2.s f5178f;

    /* renamed from: p, reason: collision with root package name */
    public final long f5180p;

    /* renamed from: r, reason: collision with root package name */
    public final androidx.media3.common.i f5182r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f5183s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5184t;
    public byte[] u;

    /* renamed from: v, reason: collision with root package name */
    public int f5185v;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList<a> f5179i = new ArrayList<>();

    /* renamed from: q, reason: collision with root package name */
    public final Loader f5181q = new Loader("SingleSampleMediaPeriod");

    /* compiled from: SingleSampleMediaPeriod.java */
    /* loaded from: classes.dex */
    public final class a implements t2.o {

        /* renamed from: a, reason: collision with root package name */
        public int f5186a;

        /* renamed from: b, reason: collision with root package name */
        public boolean f5187b;

        public a() {
        }

        public final void a() {
            if (!this.f5187b) {
                r rVar = r.this;
                rVar.f5177e.b(a2.n.i(rVar.f5182r.f3973t), rVar.f5182r, 0, null, 0L);
                this.f5187b = true;
            }
        }

        @Override // t2.o
        public final boolean b() {
            return r.this.f5184t;
        }

        @Override // t2.o
        public final void c() {
            r rVar = r.this;
            if (!rVar.f5183s) {
                rVar.f5181q.c();
            }
        }

        @Override // t2.o
        public final int l(j0 j0Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            a();
            r rVar = r.this;
            boolean z10 = rVar.f5184t;
            if (z10 && rVar.u == null) {
                this.f5186a = 2;
            }
            int i11 = this.f5186a;
            if (i11 == 2) {
                decoderInputBuffer.j(4);
                return -4;
            }
            if ((i10 & 2) == 0 && i11 != 0) {
                if (!z10) {
                    return -3;
                }
                rVar.u.getClass();
                decoderInputBuffer.j(1);
                decoderInputBuffer.f4392e = 0L;
                if ((i10 & 4) == 0) {
                    decoderInputBuffer.p(rVar.f5185v);
                    decoderInputBuffer.f4390c.put(rVar.u, 0, rVar.f5185v);
                }
                if ((i10 & 1) == 0) {
                    this.f5186a = 2;
                }
                return -4;
            }
            j0Var.f15337c = rVar.f5182r;
            this.f5186a = 1;
            return -5;
        }

        @Override // t2.o
        public final int o(long j10) {
            a();
            if (j10 > 0 && this.f5186a != 2) {
                this.f5186a = 2;
                return 1;
            }
            return 0;
        }
    }

    public r(e2.d dVar, a.InterfaceC0040a interfaceC0040a, e2.i iVar, androidx.media3.common.i iVar2, long j10, androidx.media3.exoplayer.upstream.b bVar, j.a aVar, boolean z10) {
        this.f5173a = dVar;
        this.f5174b = interfaceC0040a;
        this.f5175c = iVar;
        this.f5182r = iVar2;
        this.f5180p = j10;
        this.f5176d = bVar;
        this.f5177e = aVar;
        this.f5183s = z10;
        this.f5178f = new t2.s(new u("", iVar2));
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final long a() {
        if (!this.f5184t && !this.f5181q.d()) {
            return 0L;
        }
        return Long.MIN_VALUE;
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final boolean e(long j10) {
        if (!this.f5184t) {
            Loader loader = this.f5181q;
            if (!loader.d() && !loader.b()) {
                androidx.media3.datasource.a a10 = this.f5174b.a();
                e2.i iVar = this.f5175c;
                if (iVar != null) {
                    a10.m(iVar);
                }
                b bVar = new b(a10, this.f5173a);
                this.f5177e.n(new t2.j(bVar.f5189a, this.f5173a, loader.f(bVar, this, this.f5176d.b(1))), 1, -1, this.f5182r, 0, null, 0L, this.f5180p);
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final boolean f() {
        return this.f5181q.d();
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final long g() {
        if (this.f5184t) {
            return Long.MIN_VALUE;
        }
        return 0L;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long j(w2.i[] iVarArr, boolean[] zArr, t2.o[] oVarArr, boolean[] zArr2, long j10) {
        for (int i10 = 0; i10 < iVarArr.length; i10++) {
            t2.o oVar = oVarArr[i10];
            ArrayList<a> arrayList = this.f5179i;
            if (oVar != null && (iVarArr[i10] == null || !zArr[i10])) {
                arrayList.remove(oVar);
                oVarArr[i10] = null;
            }
            if (oVarArr[i10] == null && iVarArr[i10] != null) {
                a aVar = new a();
                arrayList.add(aVar);
                oVarArr[i10] = aVar;
                zArr2[i10] = true;
            }
        }
        return j10;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.a
    public final Loader.b k(b bVar, long j10, long j11, IOException iOException, int i10) {
        boolean z10;
        Loader.b bVar2;
        e2.h hVar = bVar.f5191c;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        y.U(this.f5180p);
        b.c cVar = new b.c(iOException, i10);
        androidx.media3.exoplayer.upstream.b bVar3 = this.f5176d;
        long a10 = bVar3.a(cVar);
        if (a10 != -9223372036854775807L && i10 < bVar3.b(1)) {
            z10 = false;
        } else {
            z10 = true;
        }
        if (this.f5183s && z10) {
            d2.k.g("SingleSampleMediaPeriod", "Loading failed, treating as end-of-stream.", iOException);
            this.f5184t = true;
            bVar2 = Loader.f5203e;
        } else if (a10 != -9223372036854775807L) {
            bVar2 = new Loader.b(0, a10);
        } else {
            bVar2 = Loader.f5204f;
        }
        Loader.b bVar4 = bVar2;
        this.f5177e.j(jVar, 1, -1, this.f5182r, 0, null, 0L, this.f5180p, iOException, !bVar4.a());
        return bVar4;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long n(long j10) {
        int i10 = 0;
        while (true) {
            ArrayList<a> arrayList = this.f5179i;
            if (i10 < arrayList.size()) {
                a aVar = arrayList.get(i10);
                if (aVar.f5186a == 2) {
                    aVar.f5186a = 1;
                }
                i10++;
            } else {
                return j10;
            }
        }
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long p() {
        return -9223372036854775807L;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void q(h.a aVar, long j10) {
        aVar.b(this);
    }

    @Override // androidx.media3.exoplayer.source.h
    public final t2.s r() {
        return this.f5178f;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.a
    public final void s(b bVar, long j10, long j11) {
        b bVar2 = bVar;
        this.f5185v = (int) bVar2.f5191c.f12424b;
        byte[] bArr = bVar2.f5192d;
        bArr.getClass();
        this.u = bArr;
        this.f5184t = true;
        e2.h hVar = bVar2.f5191c;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        this.f5176d.getClass();
        this.f5177e.h(jVar, 1, -1, this.f5182r, 0, null, 0L, this.f5180p);
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.a
    public final void v(b bVar, long j10, long j11, boolean z10) {
        e2.h hVar = bVar.f5191c;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        this.f5176d.getClass();
        this.f5177e.e(jVar, 1, -1, null, 0, null, 0L, this.f5180p);
    }

    /* compiled from: SingleSampleMediaPeriod.java */
    /* loaded from: classes.dex */
    public static final class b implements Loader.d {

        /* renamed from: a, reason: collision with root package name */
        public final long f5189a = t2.j.f31419b.getAndIncrement();

        /* renamed from: b, reason: collision with root package name */
        public final e2.d f5190b;

        /* renamed from: c, reason: collision with root package name */
        public final e2.h f5191c;

        /* renamed from: d, reason: collision with root package name */
        public byte[] f5192d;

        public b(androidx.media3.datasource.a aVar, e2.d dVar) {
            this.f5190b = dVar;
            this.f5191c = new e2.h(aVar);
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.d
        public final void a() {
            e2.h hVar = this.f5191c;
            hVar.f12424b = 0L;
            try {
                hVar.a(this.f5190b);
                int i10 = 0;
                while (i10 != -1) {
                    int i11 = (int) hVar.f12424b;
                    byte[] bArr = this.f5192d;
                    if (bArr == null) {
                        this.f5192d = new byte[1024];
                    } else if (i11 == bArr.length) {
                        this.f5192d = Arrays.copyOf(bArr, bArr.length * 2);
                    }
                    byte[] bArr2 = this.f5192d;
                    i10 = hVar.read(bArr2, i11, bArr2.length - i11);
                }
            } finally {
                mp.t.i(hVar);
            }
        }

        @Override // androidx.media3.exoplayer.upstream.Loader.d
        public final void b() {
        }
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void m() {
    }

    @Override // androidx.media3.exoplayer.source.h, androidx.media3.exoplayer.source.q
    public final void h(long j10) {
    }

    @Override // androidx.media3.exoplayer.source.h
    public final long d(long j10, i1 i1Var) {
        return j10;
    }

    @Override // androidx.media3.exoplayer.source.h
    public final void u(long j10, boolean z10) {
    }
}
