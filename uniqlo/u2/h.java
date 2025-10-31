package u2;

import android.net.Uri;
import androidx.media3.decoder.DecoderInputBuffer;
import androidx.media3.exoplayer.dash.d;
import androidx.media3.exoplayer.drm.DrmSession;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.source.j;
import androidx.media3.exoplayer.source.p;
import androidx.media3.exoplayer.source.q;
import androidx.media3.exoplayer.upstream.Loader;
import androidx.media3.exoplayer.upstream.b;
import d2.y;
import h2.j0;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import u2.i;

/* compiled from: ChunkSampleStream.java */
/* loaded from: classes.dex */
public final class h<T extends i> implements t2.o, q, Loader.a<e>, Loader.e {
    public long A;
    public long B;
    public int C;
    public u2.a D;
    public boolean E;

    /* renamed from: a, reason: collision with root package name */
    public final int f32001a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f32002b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.media3.common.i[] f32003c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean[] f32004d;

    /* renamed from: e, reason: collision with root package name */
    public final T f32005e;

    /* renamed from: f, reason: collision with root package name */
    public final q.a<h<T>> f32006f;

    /* renamed from: i, reason: collision with root package name */
    public final j.a f32007i;

    /* renamed from: p, reason: collision with root package name */
    public final androidx.media3.exoplayer.upstream.b f32008p;

    /* renamed from: q, reason: collision with root package name */
    public final Loader f32009q;

    /* renamed from: r, reason: collision with root package name */
    public final g f32010r;

    /* renamed from: s, reason: collision with root package name */
    public final ArrayList<u2.a> f32011s;

    /* renamed from: t, reason: collision with root package name */
    public final List<u2.a> f32012t;
    public final p u;

    /* renamed from: v, reason: collision with root package name */
    public final p[] f32013v;

    /* renamed from: w, reason: collision with root package name */
    public final c f32014w;

    /* renamed from: x, reason: collision with root package name */
    public e f32015x;

    /* renamed from: y, reason: collision with root package name */
    public androidx.media3.common.i f32016y;

    /* renamed from: z, reason: collision with root package name */
    public b<T> f32017z;

    /* compiled from: ChunkSampleStream.java */
    /* loaded from: classes.dex */
    public interface b<T extends i> {
    }

    public h(int i10, int[] iArr, androidx.media3.common.i[] iVarArr, T t7, q.a<h<T>> aVar, x2.b bVar, long j10, androidx.media3.exoplayer.drm.c cVar, b.a aVar2, androidx.media3.exoplayer.upstream.b bVar2, j.a aVar3) {
        this.f32001a = i10;
        int i11 = 0;
        iArr = iArr == null ? new int[0] : iArr;
        this.f32002b = iArr;
        this.f32003c = iVarArr == null ? new androidx.media3.common.i[0] : iVarArr;
        this.f32005e = t7;
        this.f32006f = aVar;
        this.f32007i = aVar3;
        this.f32008p = bVar2;
        this.f32009q = new Loader("ChunkSampleStream");
        this.f32010r = new g();
        ArrayList<u2.a> arrayList = new ArrayList<>();
        this.f32011s = arrayList;
        this.f32012t = Collections.unmodifiableList(arrayList);
        int length = iArr.length;
        this.f32013v = new p[length];
        this.f32004d = new boolean[length];
        int i12 = length + 1;
        int[] iArr2 = new int[i12];
        p[] pVarArr = new p[i12];
        cVar.getClass();
        aVar2.getClass();
        p pVar = new p(bVar, cVar, aVar2);
        this.u = pVar;
        iArr2[0] = i10;
        pVarArr[0] = pVar;
        while (i11 < length) {
            p pVar2 = new p(bVar, null, null);
            this.f32013v[i11] = pVar2;
            int i13 = i11 + 1;
            pVarArr[i13] = pVar2;
            iArr2[i13] = this.f32002b[i11];
            i11 = i13;
        }
        this.f32014w = new c(iArr2, pVarArr);
        this.A = j10;
        this.B = j10;
    }

    public final int A(int i10, int i11) {
        ArrayList<u2.a> arrayList;
        do {
            i11++;
            arrayList = this.f32011s;
            if (i11 >= arrayList.size()) {
                return arrayList.size() - 1;
            }
        } while (arrayList.get(i11).e(0) <= i10);
        return i11 - 1;
    }

    public final void B(b<T> bVar) {
        this.f32017z = bVar;
        p pVar = this.u;
        pVar.i();
        DrmSession drmSession = pVar.h;
        if (drmSession != null) {
            drmSession.d(pVar.f5148e);
            pVar.h = null;
            pVar.f5150g = null;
        }
        for (p pVar2 : this.f32013v) {
            pVar2.i();
            DrmSession drmSession2 = pVar2.h;
            if (drmSession2 != null) {
                drmSession2.d(pVar2.f5148e);
                pVar2.h = null;
                pVar2.f5150g = null;
            }
        }
        this.f32009q.e(this);
    }

    public final void C(long j10) {
        u2.a aVar;
        boolean z10;
        boolean x10;
        this.B = j10;
        if (y()) {
            this.A = j10;
            return;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < this.f32011s.size(); i11++) {
            aVar = this.f32011s.get(i11);
            long j11 = aVar.f31997g;
            if (j11 == j10 && aVar.f31966k == -9223372036854775807L) {
                break;
            } else {
                if (j11 > j10) {
                    break;
                }
            }
        }
        aVar = null;
        if (aVar != null) {
            p pVar = this.u;
            int e10 = aVar.e(0);
            synchronized (pVar) {
                synchronized (pVar) {
                    pVar.f5161s = 0;
                    androidx.media3.exoplayer.source.o oVar = pVar.f5144a;
                    oVar.f5137e = oVar.f5136d;
                }
            }
            int i12 = pVar.f5159q;
            if (e10 >= i12 && e10 <= pVar.f5158p + i12) {
                pVar.f5162t = Long.MIN_VALUE;
                pVar.f5161s = e10 - i12;
                x10 = true;
            }
            x10 = false;
        } else {
            p pVar2 = this.u;
            if (j10 < a()) {
                z10 = true;
            } else {
                z10 = false;
            }
            x10 = pVar2.x(j10, z10);
        }
        if (x10) {
            p pVar3 = this.u;
            this.C = A(pVar3.f5159q + pVar3.f5161s, 0);
            p[] pVarArr = this.f32013v;
            int length = pVarArr.length;
            while (i10 < length) {
                pVarArr[i10].x(j10, true);
                i10++;
            }
            return;
        }
        this.A = j10;
        this.E = false;
        this.f32011s.clear();
        this.C = 0;
        if (this.f32009q.d()) {
            this.u.i();
            p[] pVarArr2 = this.f32013v;
            int length2 = pVarArr2.length;
            while (i10 < length2) {
                pVarArr2[i10].i();
                i10++;
            }
            this.f32009q.a();
            return;
        }
        this.f32009q.f5207c = null;
        this.u.w(false);
        for (p pVar4 : this.f32013v) {
            pVar4.w(false);
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public final long a() {
        if (y()) {
            return this.A;
        }
        if (this.E) {
            return Long.MIN_VALUE;
        }
        return w().h;
    }

    @Override // t2.o
    public final boolean b() {
        if (!y() && this.u.r(this.E)) {
            return true;
        }
        return false;
    }

    @Override // t2.o
    public final void c() {
        Loader loader = this.f32009q;
        loader.c();
        this.u.t();
        if (!loader.d()) {
            this.f32005e.c();
        }
    }

    @Override // androidx.media3.exoplayer.source.q
    public final boolean e(long j10) {
        long j11;
        List<u2.a> list;
        if (!this.E) {
            Loader loader = this.f32009q;
            if (!loader.d() && !loader.b()) {
                boolean y10 = y();
                if (y10) {
                    list = Collections.emptyList();
                    j11 = this.A;
                } else {
                    j11 = w().h;
                    list = this.f32012t;
                }
                this.f32005e.e(j10, j11, list, this.f32010r);
                g gVar = this.f32010r;
                boolean z10 = gVar.f32000b;
                e eVar = gVar.f31999a;
                gVar.f31999a = null;
                gVar.f32000b = false;
                if (z10) {
                    this.A = -9223372036854775807L;
                    this.E = true;
                    return true;
                }
                if (eVar == null) {
                    return false;
                }
                this.f32015x = eVar;
                boolean z11 = eVar instanceof u2.a;
                c cVar = this.f32014w;
                if (z11) {
                    u2.a aVar = (u2.a) eVar;
                    if (y10) {
                        long j12 = this.A;
                        if (aVar.f31997g != j12) {
                            this.u.f5162t = j12;
                            for (p pVar : this.f32013v) {
                                pVar.f5162t = this.A;
                            }
                        }
                        this.A = -9223372036854775807L;
                    }
                    aVar.f31968m = cVar;
                    p[] pVarArr = cVar.f31974b;
                    int[] iArr = new int[pVarArr.length];
                    for (int i10 = 0; i10 < pVarArr.length; i10++) {
                        p pVar2 = pVarArr[i10];
                        iArr[i10] = pVar2.f5159q + pVar2.f5158p;
                    }
                    aVar.f31969n = iArr;
                    this.f32011s.add(aVar);
                } else if (eVar instanceof l) {
                    ((l) eVar).f32032k = cVar;
                }
                this.f32007i.n(new t2.j(eVar.f31991a, eVar.f31992b, loader.f(eVar, this, this.f32008p.b(eVar.f31993c))), eVar.f31993c, this.f32001a, eVar.f31994d, eVar.f31995e, eVar.f31996f, eVar.f31997g, eVar.h);
                return true;
            }
        }
        return false;
    }

    @Override // androidx.media3.exoplayer.source.q
    public final boolean f() {
        return this.f32009q.d();
    }

    @Override // androidx.media3.exoplayer.source.q
    public final long g() {
        long j10;
        if (this.E) {
            return Long.MIN_VALUE;
        }
        if (y()) {
            return this.A;
        }
        long j11 = this.B;
        u2.a w10 = w();
        if (!w10.d()) {
            ArrayList<u2.a> arrayList = this.f32011s;
            if (arrayList.size() > 1) {
                w10 = arrayList.get(arrayList.size() - 2);
            } else {
                w10 = null;
            }
        }
        if (w10 != null) {
            j11 = Math.max(j11, w10.h);
        }
        p pVar = this.u;
        synchronized (pVar) {
            j10 = pVar.f5163v;
        }
        return Math.max(j11, j10);
    }

    @Override // androidx.media3.exoplayer.source.q
    public final void h(long j10) {
        Loader loader = this.f32009q;
        if (!loader.b() && !y()) {
            boolean d5 = loader.d();
            ArrayList<u2.a> arrayList = this.f32011s;
            List<u2.a> list = this.f32012t;
            T t7 = this.f32005e;
            if (d5) {
                e eVar = this.f32015x;
                eVar.getClass();
                boolean z10 = eVar instanceof u2.a;
                if ((!z10 || !x(arrayList.size() - 1)) && t7.i(j10, eVar, list)) {
                    loader.a();
                    if (z10) {
                        this.D = (u2.a) eVar;
                        return;
                    }
                    return;
                }
                return;
            }
            int j11 = t7.j(j10, list);
            if (j11 < arrayList.size()) {
                ac.g.i(!loader.d());
                int size = arrayList.size();
                while (true) {
                    if (j11 < size) {
                        if (!x(j11)) {
                            break;
                        } else {
                            j11++;
                        }
                    } else {
                        j11 = -1;
                        break;
                    }
                }
                if (j11 != -1) {
                    long j12 = w().h;
                    u2.a t10 = t(j11);
                    if (arrayList.isEmpty()) {
                        this.A = this.B;
                    }
                    this.E = false;
                    int i10 = this.f32001a;
                    j.a aVar = this.f32007i;
                    aVar.p(new t2.k(1, i10, null, 3, null, aVar.a(t10.f31997g), aVar.a(j12)));
                }
            }
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.e
    public final void i() {
        p pVar = this.u;
        pVar.w(true);
        DrmSession drmSession = pVar.h;
        if (drmSession != null) {
            drmSession.d(pVar.f5148e);
            pVar.h = null;
            pVar.f5150g = null;
        }
        for (p pVar2 : this.f32013v) {
            pVar2.w(true);
            DrmSession drmSession2 = pVar2.h;
            if (drmSession2 != null) {
                drmSession2.d(pVar2.f5148e);
                pVar2.h = null;
                pVar2.f5150g = null;
            }
        }
        this.f32005e.a();
        b<T> bVar = this.f32017z;
        if (bVar != null) {
            androidx.media3.exoplayer.dash.b bVar2 = (androidx.media3.exoplayer.dash.b) bVar;
            synchronized (bVar2) {
                d.c remove = bVar2.f4539v.remove(this);
                if (remove != null) {
                    p pVar3 = remove.f4582a;
                    pVar3.w(true);
                    DrmSession drmSession3 = pVar3.h;
                    if (drmSession3 != null) {
                        drmSession3.d(pVar3.f5148e);
                        pVar3.h = null;
                        pVar3.f5150g = null;
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b3  */
    @Override // androidx.media3.exoplayer.upstream.Loader.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Loader.b k(e eVar, long j10, long j11, IOException iOException, int i10) {
        boolean z10;
        Loader.b bVar;
        boolean a10;
        boolean z11;
        e eVar2 = eVar;
        long j12 = eVar2.f31998i.f12424b;
        boolean z12 = eVar2 instanceof u2.a;
        ArrayList<u2.a> arrayList = this.f32011s;
        int size = arrayList.size() - 1;
        if (j12 != 0 && z12 && x(size)) {
            z10 = false;
        } else {
            z10 = true;
        }
        e2.h hVar = eVar2.f31998i;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        y.U(eVar2.f31997g);
        y.U(eVar2.h);
        b.c cVar = new b.c(iOException, i10);
        T t7 = this.f32005e;
        androidx.media3.exoplayer.upstream.b bVar2 = this.f32008p;
        if (t7.k(eVar2, z10, cVar, bVar2)) {
            if (z10) {
                if (z12) {
                    if (t(size) == eVar2) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    ac.g.i(z11);
                    if (arrayList.isEmpty()) {
                        this.A = this.B;
                    }
                }
                bVar = Loader.f5203e;
                if (bVar == null) {
                    long a11 = bVar2.a(cVar);
                    if (a11 != -9223372036854775807L) {
                        bVar = new Loader.b(0, a11);
                    } else {
                        bVar = Loader.f5204f;
                    }
                }
                a10 = true ^ bVar.a();
                Loader.b bVar3 = bVar;
                this.f32007i.j(jVar, eVar2.f31993c, this.f32001a, eVar2.f31994d, eVar2.f31995e, eVar2.f31996f, eVar2.f31997g, eVar2.h, iOException, a10);
                if (a10) {
                    this.f32015x = null;
                    bVar2.getClass();
                    this.f32006f.c(this);
                }
                return bVar3;
            }
            d2.k.f("ChunkSampleStream", "Ignoring attempt to cancel non-cancelable load.");
        }
        bVar = null;
        if (bVar == null) {
        }
        a10 = true ^ bVar.a();
        Loader.b bVar32 = bVar;
        this.f32007i.j(jVar, eVar2.f31993c, this.f32001a, eVar2.f31994d, eVar2.f31995e, eVar2.f31996f, eVar2.f31997g, eVar2.h, iOException, a10);
        if (a10) {
        }
        return bVar32;
    }

    @Override // t2.o
    public final int l(j0 j0Var, DecoderInputBuffer decoderInputBuffer, int i10) {
        if (y()) {
            return -3;
        }
        u2.a aVar = this.D;
        p pVar = this.u;
        if (aVar != null && aVar.e(0) <= pVar.f5159q + pVar.f5161s) {
            return -3;
        }
        z();
        return pVar.v(j0Var, decoderInputBuffer, i10, this.E);
    }

    @Override // t2.o
    public final int o(long j10) {
        if (y()) {
            return 0;
        }
        p pVar = this.u;
        int p10 = pVar.p(j10, this.E);
        u2.a aVar = this.D;
        if (aVar != null) {
            p10 = Math.min(p10, aVar.e(0) - (pVar.f5159q + pVar.f5161s));
        }
        pVar.y(p10);
        z();
        return p10;
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.a
    public final void s(e eVar, long j10, long j11) {
        e eVar2 = eVar;
        this.f32015x = null;
        this.f32005e.f(eVar2);
        long j12 = eVar2.f31991a;
        e2.h hVar = eVar2.f31998i;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        this.f32008p.getClass();
        this.f32007i.h(jVar, eVar2.f31993c, this.f32001a, eVar2.f31994d, eVar2.f31995e, eVar2.f31996f, eVar2.f31997g, eVar2.h);
        this.f32006f.c(this);
    }

    public final u2.a t(int i10) {
        ArrayList<u2.a> arrayList = this.f32011s;
        u2.a aVar = arrayList.get(i10);
        y.P(i10, arrayList.size(), arrayList);
        this.C = Math.max(this.C, arrayList.size());
        int i11 = 0;
        this.u.k(aVar.e(0));
        while (true) {
            p[] pVarArr = this.f32013v;
            if (i11 < pVarArr.length) {
                p pVar = pVarArr[i11];
                i11++;
                pVar.k(aVar.e(i11));
            } else {
                return aVar;
            }
        }
    }

    public final void u(long j10, boolean z10) {
        long j11;
        if (y()) {
            return;
        }
        p pVar = this.u;
        int i10 = pVar.f5159q;
        pVar.h(j10, z10, true);
        p pVar2 = this.u;
        int i11 = pVar2.f5159q;
        if (i11 > i10) {
            synchronized (pVar2) {
                if (pVar2.f5158p == 0) {
                    j11 = Long.MIN_VALUE;
                } else {
                    j11 = pVar2.f5156n[pVar2.f5160r];
                }
            }
            int i12 = 0;
            while (true) {
                p[] pVarArr = this.f32013v;
                if (i12 >= pVarArr.length) {
                    break;
                }
                pVarArr[i12].h(j11, z10, this.f32004d[i12]);
                i12++;
            }
        }
        int min = Math.min(A(i11, 0), this.C);
        if (min > 0) {
            y.P(0, min, this.f32011s);
            this.C -= min;
        }
    }

    @Override // androidx.media3.exoplayer.upstream.Loader.a
    public final void v(e eVar, long j10, long j11, boolean z10) {
        e eVar2 = eVar;
        this.f32015x = null;
        this.D = null;
        long j12 = eVar2.f31991a;
        e2.h hVar = eVar2.f31998i;
        Uri uri = hVar.f12425c;
        t2.j jVar = new t2.j(hVar.f12426d);
        this.f32008p.getClass();
        this.f32007i.e(jVar, eVar2.f31993c, this.f32001a, eVar2.f31994d, eVar2.f31995e, eVar2.f31996f, eVar2.f31997g, eVar2.h);
        if (!z10) {
            if (y()) {
                this.u.w(false);
                for (p pVar : this.f32013v) {
                    pVar.w(false);
                }
            } else if (eVar2 instanceof u2.a) {
                ArrayList<u2.a> arrayList = this.f32011s;
                t(arrayList.size() - 1);
                if (arrayList.isEmpty()) {
                    this.A = this.B;
                }
            }
            this.f32006f.c(this);
        }
    }

    public final u2.a w() {
        return this.f32011s.get(r0.size() - 1);
    }

    public final boolean x(int i10) {
        p pVar;
        u2.a aVar = this.f32011s.get(i10);
        p pVar2 = this.u;
        if (pVar2.f5159q + pVar2.f5161s > aVar.e(0)) {
            return true;
        }
        int i11 = 0;
        do {
            p[] pVarArr = this.f32013v;
            if (i11 >= pVarArr.length) {
                return false;
            }
            pVar = pVarArr[i11];
            i11++;
        } while (pVar.f5159q + pVar.f5161s <= aVar.e(i11));
        return true;
    }

    public final boolean y() {
        if (this.A != -9223372036854775807L) {
            return true;
        }
        return false;
    }

    public final void z() {
        p pVar = this.u;
        int A = A(pVar.f5159q + pVar.f5161s, this.C - 1);
        while (true) {
            int i10 = this.C;
            if (i10 <= A) {
                this.C = i10 + 1;
                u2.a aVar = this.f32011s.get(i10);
                androidx.media3.common.i iVar = aVar.f31994d;
                if (!iVar.equals(this.f32016y)) {
                    this.f32007i.b(this.f32001a, iVar, aVar.f31995e, aVar.f31996f, aVar.f31997g);
                }
                this.f32016y = iVar;
            } else {
                return;
            }
        }
    }

    /* compiled from: ChunkSampleStream.java */
    /* loaded from: classes.dex */
    public final class a implements t2.o {

        /* renamed from: a, reason: collision with root package name */
        public final h<T> f32018a;

        /* renamed from: b, reason: collision with root package name */
        public final p f32019b;

        /* renamed from: c, reason: collision with root package name */
        public final int f32020c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f32021d;

        public a(h<T> hVar, p pVar, int i10) {
            this.f32018a = hVar;
            this.f32019b = pVar;
            this.f32020c = i10;
        }

        public final void a() {
            if (!this.f32021d) {
                h hVar = h.this;
                j.a aVar = hVar.f32007i;
                int[] iArr = hVar.f32002b;
                int i10 = this.f32020c;
                aVar.b(iArr[i10], hVar.f32003c[i10], 0, null, hVar.B);
                this.f32021d = true;
            }
        }

        @Override // t2.o
        public final boolean b() {
            h hVar = h.this;
            if (!hVar.y() && this.f32019b.r(hVar.E)) {
                return true;
            }
            return false;
        }

        @Override // t2.o
        public final int l(j0 j0Var, DecoderInputBuffer decoderInputBuffer, int i10) {
            h hVar = h.this;
            if (hVar.y()) {
                return -3;
            }
            u2.a aVar = hVar.D;
            p pVar = this.f32019b;
            if (aVar != null && aVar.e(this.f32020c + 1) <= pVar.f5159q + pVar.f5161s) {
                return -3;
            }
            a();
            return pVar.v(j0Var, decoderInputBuffer, i10, hVar.E);
        }

        @Override // t2.o
        public final int o(long j10) {
            h hVar = h.this;
            if (hVar.y()) {
                return 0;
            }
            boolean z10 = hVar.E;
            p pVar = this.f32019b;
            int p10 = pVar.p(j10, z10);
            u2.a aVar = hVar.D;
            if (aVar != null) {
                p10 = Math.min(p10, aVar.e(this.f32020c + 1) - (pVar.f5159q + pVar.f5161s));
            }
            pVar.y(p10);
            if (p10 > 0) {
                a();
            }
            return p10;
        }

        @Override // t2.o
        public final void c() {
        }
    }
}
