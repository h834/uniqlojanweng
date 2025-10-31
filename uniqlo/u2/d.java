package u2;

import android.util.SparseArray;
import b3.c0;
import b3.d0;
import b3.f0;
import b3.p;
import d2.q;
import d2.y;
import u2.f;

/* compiled from: BundledChunkExtractor.java */
/* loaded from: classes.dex */
public final class d implements p, f {

    /* renamed from: r, reason: collision with root package name */
    public static final c0 f31975r;

    /* renamed from: a, reason: collision with root package name */
    public final b3.n f31976a;

    /* renamed from: b, reason: collision with root package name */
    public final int f31977b;

    /* renamed from: c, reason: collision with root package name */
    public final androidx.media3.common.i f31978c;

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray<a> f31979d = new SparseArray<>();

    /* renamed from: e, reason: collision with root package name */
    public boolean f31980e;

    /* renamed from: f, reason: collision with root package name */
    public f.a f31981f;

    /* renamed from: i, reason: collision with root package name */
    public long f31982i;

    /* renamed from: p, reason: collision with root package name */
    public d0 f31983p;

    /* renamed from: q, reason: collision with root package name */
    public androidx.media3.common.i[] f31984q;

    /* compiled from: BundledChunkExtractor.java */
    /* loaded from: classes.dex */
    public static final class a implements f0 {

        /* renamed from: a, reason: collision with root package name */
        public final int f31985a;

        /* renamed from: b, reason: collision with root package name */
        public final androidx.media3.common.i f31986b;

        /* renamed from: c, reason: collision with root package name */
        public final b3.m f31987c = new b3.m();

        /* renamed from: d, reason: collision with root package name */
        public androidx.media3.common.i f31988d;

        /* renamed from: e, reason: collision with root package name */
        public f0 f31989e;

        /* renamed from: f, reason: collision with root package name */
        public long f31990f;

        public a(int i10, int i11, androidx.media3.common.i iVar) {
            this.f31985a = i11;
            this.f31986b = iVar;
        }

        @Override // b3.f0
        public final void b(long j10, int i10, int i11, int i12, f0.a aVar) {
            long j11 = this.f31990f;
            if (j11 != -9223372036854775807L && j10 >= j11) {
                this.f31989e = this.f31987c;
            }
            f0 f0Var = this.f31989e;
            int i13 = y.f11361a;
            f0Var.b(j10, i10, i11, i12, aVar);
        }

        @Override // b3.f0
        public final void c(androidx.media3.common.i iVar) {
            androidx.media3.common.i iVar2 = this.f31986b;
            if (iVar2 != null) {
                iVar = iVar.e(iVar2);
            }
            this.f31988d = iVar;
            f0 f0Var = this.f31989e;
            int i10 = y.f11361a;
            f0Var.c(iVar);
        }

        @Override // b3.f0
        public final void d(int i10, q qVar) {
            f0 f0Var = this.f31989e;
            int i11 = y.f11361a;
            f0Var.a(i10, qVar);
        }

        @Override // b3.f0
        public final int f(a2.h hVar, int i10, boolean z10) {
            f0 f0Var = this.f31989e;
            int i11 = y.f11361a;
            return f0Var.e(hVar, i10, z10);
        }

        public final void g(f.a aVar, long j10) {
            if (aVar == null) {
                this.f31989e = this.f31987c;
                return;
            }
            this.f31990f = j10;
            f0 a10 = ((c) aVar).a(this.f31985a);
            this.f31989e = a10;
            androidx.media3.common.i iVar = this.f31988d;
            if (iVar != null) {
                a10.c(iVar);
            }
        }
    }

    static {
        new a2.k(7);
        f31975r = new c0();
    }

    public d(b3.n nVar, int i10, androidx.media3.common.i iVar) {
        this.f31976a = nVar;
        this.f31977b = i10;
        this.f31978c = iVar;
    }

    public final void a(f.a aVar, long j10, long j11) {
        this.f31981f = aVar;
        this.f31982i = j11;
        boolean z10 = this.f31980e;
        b3.n nVar = this.f31976a;
        if (!z10) {
            nVar.c(this);
            if (j10 != -9223372036854775807L) {
                nVar.f(0L, j10);
            }
            this.f31980e = true;
            return;
        }
        if (j10 == -9223372036854775807L) {
            j10 = 0;
        }
        nVar.f(0L, j10);
        int i10 = 0;
        while (true) {
            SparseArray<a> sparseArray = this.f31979d;
            if (i10 < sparseArray.size()) {
                sparseArray.valueAt(i10).g(aVar, j11);
                i10++;
            } else {
                return;
            }
        }
    }

    @Override // b3.p
    public final void l(d0 d0Var) {
        this.f31983p = d0Var;
    }

    @Override // b3.p
    public final void o() {
        SparseArray<a> sparseArray = this.f31979d;
        androidx.media3.common.i[] iVarArr = new androidx.media3.common.i[sparseArray.size()];
        for (int i10 = 0; i10 < sparseArray.size(); i10++) {
            androidx.media3.common.i iVar = sparseArray.valueAt(i10).f31988d;
            ac.g.j(iVar);
            iVarArr[i10] = iVar;
        }
        this.f31984q = iVarArr;
    }

    @Override // b3.p
    public final f0 t(int i10, int i11) {
        boolean z10;
        androidx.media3.common.i iVar;
        SparseArray<a> sparseArray = this.f31979d;
        a aVar = sparseArray.get(i10);
        if (aVar == null) {
            if (this.f31984q == null) {
                z10 = true;
            } else {
                z10 = false;
            }
            ac.g.i(z10);
            if (i11 == this.f31977b) {
                iVar = this.f31978c;
            } else {
                iVar = null;
            }
            aVar = new a(i10, i11, iVar);
            aVar.g(this.f31981f, this.f31982i);
            sparseArray.put(i10, aVar);
        }
        return aVar;
    }
}
