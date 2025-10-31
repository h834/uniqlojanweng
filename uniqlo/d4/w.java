package d4;

import android.util.SparseArray;
import b3.d0;
import d4.d0;

/* compiled from: PsExtractor.java */
/* loaded from: classes.dex */
public final class w implements b3.n {

    /* renamed from: e, reason: collision with root package name */
    public boolean f11725e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f11726f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f11727g;
    public long h;

    /* renamed from: i, reason: collision with root package name */
    public u f11728i;

    /* renamed from: j, reason: collision with root package name */
    public b3.p f11729j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f11730k;

    /* renamed from: a, reason: collision with root package name */
    public final d2.v f11721a = new d2.v(0);

    /* renamed from: c, reason: collision with root package name */
    public final d2.q f11723c = new d2.q(4096);

    /* renamed from: b, reason: collision with root package name */
    public final SparseArray<a> f11722b = new SparseArray<>();

    /* renamed from: d, reason: collision with root package name */
    public final v f11724d = new v();

    /* compiled from: PsExtractor.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final j f11731a;

        /* renamed from: b, reason: collision with root package name */
        public final d2.v f11732b;

        /* renamed from: c, reason: collision with root package name */
        public final d2.p f11733c = new d2.p(new byte[64], 64);

        /* renamed from: d, reason: collision with root package name */
        public boolean f11734d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f11735e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f11736f;

        /* renamed from: g, reason: collision with root package name */
        public long f11737g;

        public a(j jVar, d2.v vVar) {
            this.f11731a = jVar;
            this.f11732b = vVar;
        }
    }

    @Override // b3.n
    public final void c(b3.p pVar) {
        this.f11729j = pVar;
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        long j12;
        boolean z10;
        d2.v vVar = this.f11721a;
        synchronized (vVar) {
            j12 = vVar.f11357b;
        }
        boolean z11 = true;
        if (j12 == -9223372036854775807L) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            long c10 = vVar.c();
            if (c10 == -9223372036854775807L || c10 == 0 || c10 == j11) {
                z11 = false;
            }
            z10 = z11;
        }
        if (z10) {
            vVar.d(j11);
        }
        u uVar = this.f11728i;
        if (uVar != null) {
            uVar.c(j11);
        }
        int i10 = 0;
        while (true) {
            SparseArray<a> sparseArray = this.f11722b;
            if (i10 < sparseArray.size()) {
                a valueAt = sparseArray.valueAt(i10);
                valueAt.f11736f = false;
                valueAt.f11731a.c();
                i10++;
            } else {
                return;
            }
        }
    }

    @Override // b3.n
    public final boolean g(b3.o oVar) {
        byte[] bArr = new byte[14];
        b3.i iVar = (b3.i) oVar;
        iVar.d(bArr, 0, 14, false);
        if (442 != (((bArr[0] & 255) << 24) | ((bArr[1] & 255) << 16) | ((bArr[2] & 255) << 8) | (bArr[3] & 255)) || (bArr[4] & 196) != 68 || (bArr[6] & 4) != 4 || (bArr[8] & 4) != 4 || (bArr[9] & 1) != 1 || (bArr[12] & 3) != 3) {
            return false;
        }
        iVar.k(bArr[13] & 7, false);
        iVar.d(bArr, 0, 3, false);
        if (1 != (((bArr[0] & 255) << 16) | ((bArr[1] & 255) << 8) | (bArr[2] & 255))) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:109:0x0213  */
    @Override // b3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(b3.o oVar, b3.c0 c0Var) {
        boolean z10;
        int i10;
        long j10;
        long j11;
        long j12;
        j kVar;
        boolean z11;
        ac.g.j(this.f11729j);
        long length = oVar.getLength();
        int i11 = 1;
        if (length != -1) {
            z10 = true;
        } else {
            z10 = false;
        }
        long j13 = -9223372036854775807L;
        v vVar = this.f11724d;
        if (z10 && !vVar.f11716c) {
            boolean z12 = vVar.f11718e;
            d2.q qVar = vVar.f11715b;
            if (!z12) {
                long length2 = oVar.getLength();
                int min = (int) Math.min(20000L, length2);
                long j14 = length2 - min;
                if (oVar.getPosition() != j14) {
                    c0Var.f6433a = j14;
                } else {
                    qVar.D(min);
                    oVar.i();
                    oVar.l(qVar.f11343a, 0, min);
                    int i12 = qVar.f11344b;
                    int i13 = qVar.f11345c - 4;
                    while (true) {
                        if (i13 < i12) {
                            break;
                        }
                        if (v.b(qVar.f11343a, i13) == 442) {
                            qVar.G(i13 + 4);
                            long c10 = v.c(qVar);
                            if (c10 != -9223372036854775807L) {
                                j13 = c10;
                                break;
                            }
                        }
                        i13--;
                    }
                    vVar.f11720g = j13;
                    vVar.f11718e = true;
                    i11 = 0;
                }
            } else {
                if (vVar.f11720g == -9223372036854775807L) {
                    vVar.a(oVar);
                    return 0;
                }
                if (!vVar.f11717d) {
                    int min2 = (int) Math.min(20000L, oVar.getLength());
                    long j15 = 0;
                    if (oVar.getPosition() != j15) {
                        c0Var.f6433a = j15;
                    } else {
                        qVar.D(min2);
                        oVar.i();
                        oVar.l(qVar.f11343a, 0, min2);
                        int i14 = qVar.f11344b;
                        int i15 = qVar.f11345c;
                        while (true) {
                            if (i14 >= i15 - 3) {
                                break;
                            }
                            if (v.b(qVar.f11343a, i14) == 442) {
                                qVar.G(i14 + 4);
                                long c11 = v.c(qVar);
                                if (c11 != -9223372036854775807L) {
                                    j13 = c11;
                                    break;
                                }
                            }
                            i14++;
                        }
                        vVar.f11719f = j13;
                        vVar.f11717d = true;
                        i11 = 0;
                    }
                } else {
                    long j16 = vVar.f11719f;
                    if (j16 == -9223372036854775807L) {
                        vVar.a(oVar);
                        return 0;
                    }
                    d2.v vVar2 = vVar.f11714a;
                    long b9 = vVar2.b(vVar.f11720g) - vVar2.b(j16);
                    vVar.h = b9;
                    if (b9 < 0) {
                        d2.k.f("PsDurationReader", "Invalid duration: " + vVar.h + ". Using TIME_UNSET instead.");
                        vVar.h = -9223372036854775807L;
                    }
                    vVar.a(oVar);
                    return 0;
                }
            }
            return i11;
        }
        if (!this.f11730k) {
            this.f11730k = true;
            long j17 = vVar.h;
            if (j17 != -9223372036854775807L) {
                i10 = 442;
                u uVar = new u(vVar.f11714a, j17, length);
                this.f11728i = uVar;
                this.f11729j.l(uVar.f6444a);
            } else {
                i10 = 442;
                this.f11729j.l(new d0.b(j17));
            }
        } else {
            i10 = 442;
        }
        u uVar2 = this.f11728i;
        if (uVar2 != null) {
            if (uVar2.f6446c != null) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (z11) {
                return uVar2.a(oVar, c0Var);
            }
        }
        oVar.i();
        if (length != -1) {
            j11 = length - oVar.e();
            j10 = -1;
        } else {
            j10 = -1;
            j11 = -1;
        }
        if (j11 != j10 && j11 < 4) {
            return -1;
        }
        d2.q qVar2 = this.f11723c;
        if (!oVar.d(qVar2.f11343a, 0, 4, true)) {
            return -1;
        }
        qVar2.G(0);
        int f10 = qVar2.f();
        if (f10 == 441) {
            return -1;
        }
        if (f10 == i10) {
            oVar.l(qVar2.f11343a, 0, 10);
            qVar2.G(9);
            oVar.j((qVar2.v() & 7) + 14);
            return 0;
        }
        if (f10 == 443) {
            oVar.l(qVar2.f11343a, 0, 2);
            qVar2.G(0);
            oVar.j(qVar2.A() + 6);
            return 0;
        }
        if (((f10 & (-256)) >> 8) != 1) {
            oVar.j(1);
            return 0;
        }
        int i16 = f10 & 255;
        SparseArray<a> sparseArray = this.f11722b;
        a aVar = sparseArray.get(i16);
        if (!this.f11725e) {
            if (aVar == null) {
                j jVar = null;
                if (i16 == 189) {
                    kVar = new b(null);
                    this.f11726f = true;
                    this.h = oVar.getPosition();
                } else if ((i16 & 224) == 192) {
                    kVar = new q(null);
                    this.f11726f = true;
                    this.h = oVar.getPosition();
                } else {
                    if ((i16 & 240) == 224) {
                        kVar = new k(null);
                        this.f11727g = true;
                        this.h = oVar.getPosition();
                    }
                    if (jVar != null) {
                        jVar.e(this.f11729j, new d0.d(i16, 256));
                        aVar = new a(jVar, this.f11721a);
                        sparseArray.put(i16, aVar);
                    }
                }
                jVar = kVar;
                if (jVar != null) {
                }
            }
            if (this.f11726f && this.f11727g) {
                j12 = this.h + 8192;
            } else {
                j12 = 1048576;
            }
            if (oVar.getPosition() > j12) {
                this.f11725e = true;
                this.f11729j.o();
            }
        }
        oVar.l(qVar2.f11343a, 0, 2);
        qVar2.G(0);
        int A = qVar2.A() + 6;
        if (aVar == null) {
            oVar.j(A);
        } else {
            qVar2.D(A);
            oVar.readFully(qVar2.f11343a, 0, A);
            qVar2.G(6);
            d2.p pVar = aVar.f11733c;
            qVar2.d(pVar.f11336a, 0, 3);
            pVar.k(0);
            pVar.m(8);
            aVar.f11734d = pVar.f();
            aVar.f11735e = pVar.f();
            pVar.m(6);
            qVar2.d(pVar.f11336a, 0, pVar.g(8));
            pVar.k(0);
            aVar.f11737g = 0L;
            if (aVar.f11734d) {
                pVar.m(4);
                pVar.m(1);
                pVar.m(1);
                long g4 = (pVar.g(3) << 30) | (pVar.g(15) << 15) | pVar.g(15);
                pVar.m(1);
                boolean z13 = aVar.f11736f;
                d2.v vVar3 = aVar.f11732b;
                if (!z13 && aVar.f11735e) {
                    pVar.m(4);
                    pVar.m(1);
                    pVar.m(1);
                    pVar.m(1);
                    vVar3.b((pVar.g(3) << 30) | (pVar.g(15) << 15) | pVar.g(15));
                    aVar.f11736f = true;
                }
                aVar.f11737g = vVar3.b(g4);
            }
            long j18 = aVar.f11737g;
            j jVar2 = aVar.f11731a;
            jVar2.f(4, j18);
            jVar2.a(qVar2);
            jVar2.d();
            qVar2.F(qVar2.f11343a.length);
        }
        return 0;
    }

    @Override // b3.n
    public final void a() {
    }
}
