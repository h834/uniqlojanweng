package d3;

import androidx.media3.common.ParserException;
import androidx.media3.common.i;
import b3.c0;
import b3.d0;
import b3.f0;
import b3.n;
import b3.o;
import b3.p;
import d2.k;
import d2.q;
import d2.y;
import java.util.ArrayList;
import java.util.Arrays;
import xd.t;

/* compiled from: AviExtractor.java */
/* loaded from: classes.dex */
public final class b implements n {

    /* renamed from: c, reason: collision with root package name */
    public int f11376c;

    /* renamed from: e, reason: collision with root package name */
    public c f11378e;
    public long h;

    /* renamed from: i, reason: collision with root package name */
    public e f11381i;

    /* renamed from: m, reason: collision with root package name */
    public int f11385m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f11386n;

    /* renamed from: a, reason: collision with root package name */
    public final q f11374a = new q(12);

    /* renamed from: b, reason: collision with root package name */
    public final C0156b f11375b = new C0156b();

    /* renamed from: d, reason: collision with root package name */
    public p f11377d = new a7.g();

    /* renamed from: g, reason: collision with root package name */
    public e[] f11380g = new e[0];

    /* renamed from: k, reason: collision with root package name */
    public long f11383k = -1;

    /* renamed from: l, reason: collision with root package name */
    public long f11384l = -1;

    /* renamed from: j, reason: collision with root package name */
    public int f11382j = -1;

    /* renamed from: f, reason: collision with root package name */
    public long f11379f = -9223372036854775807L;

    /* compiled from: AviExtractor.java */
    /* loaded from: classes.dex */
    public class a implements d0 {

        /* renamed from: a, reason: collision with root package name */
        public final long f11387a;

        public a(long j10) {
            this.f11387a = j10;
        }

        @Override // b3.d0
        public final boolean e() {
            return true;
        }

        @Override // b3.d0
        public final d0.a i(long j10) {
            b bVar = b.this;
            d0.a b9 = bVar.f11380g[0].b(j10);
            int i10 = 1;
            while (true) {
                e[] eVarArr = bVar.f11380g;
                if (i10 < eVarArr.length) {
                    d0.a b10 = eVarArr[i10].b(j10);
                    if (b10.f6440a.f6468b < b9.f6440a.f6468b) {
                        b9 = b10;
                    }
                    i10++;
                } else {
                    return b9;
                }
            }
        }

        @Override // b3.d0
        public final long j() {
            return this.f11387a;
        }
    }

    /* compiled from: AviExtractor.java */
    /* renamed from: d3.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0156b {

        /* renamed from: a, reason: collision with root package name */
        public int f11389a;

        /* renamed from: b, reason: collision with root package name */
        public int f11390b;

        /* renamed from: c, reason: collision with root package name */
        public int f11391c;
    }

    public final e b(int i10) {
        boolean z10;
        for (e eVar : this.f11380g) {
            if (eVar.f11401b != i10 && eVar.f11402c != i10) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return eVar;
            }
        }
        return null;
    }

    @Override // b3.n
    public final void c(p pVar) {
        this.f11376c = 0;
        this.f11377d = pVar;
        this.h = -1L;
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        this.h = -1L;
        this.f11381i = null;
        for (e eVar : this.f11380g) {
            if (eVar.f11408j == 0) {
                eVar.h = 0;
            } else {
                eVar.h = eVar.f11410l[y.f(eVar.f11409k, j10, true)];
            }
        }
        if (j10 == 0) {
            if (this.f11380g.length == 0) {
                this.f11376c = 0;
                return;
            } else {
                this.f11376c = 3;
                return;
            }
        }
        this.f11376c = 6;
    }

    @Override // b3.n
    public final boolean g(o oVar) {
        q qVar = this.f11374a;
        oVar.l(qVar.f11343a, 0, 12);
        qVar.G(0);
        if (qVar.i() != 1179011410) {
            return false;
        }
        qVar.H(4);
        if (qVar.i() != 541677121) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0033  */
    @Override // b3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(o oVar, c0 c0Var) {
        boolean z10;
        e eVar;
        boolean z11;
        long j10;
        boolean z12;
        int i10;
        if (this.h != -1) {
            long position = oVar.getPosition();
            long j11 = this.h;
            if (j11 >= position && j11 <= 262144 + position) {
                oVar.j((int) (j11 - position));
            } else {
                c0Var.f6433a = j11;
                z10 = true;
                this.h = -1L;
                if (!z10) {
                    return 1;
                }
                int i11 = this.f11376c;
                int i12 = 8;
                C0156b c0156b = this.f11375b;
                q qVar = this.f11374a;
                switch (i11) {
                    case 0:
                        if (g(oVar)) {
                            oVar.j(12);
                            this.f11376c = 1;
                            return 0;
                        }
                        throw ParserException.a("AVI Header List not found", null);
                    case 1:
                        oVar.readFully(qVar.f11343a, 0, 12);
                        qVar.G(0);
                        c0156b.getClass();
                        c0156b.f11389a = qVar.i();
                        c0156b.f11390b = qVar.i();
                        c0156b.f11391c = 0;
                        if (c0156b.f11389a == 1414744396) {
                            int i13 = qVar.i();
                            c0156b.f11391c = i13;
                            if (i13 == 1819436136) {
                                this.f11382j = c0156b.f11390b;
                                this.f11376c = 2;
                                return 0;
                            }
                            throw ParserException.a("hdrl expected, found: " + c0156b.f11391c, null);
                        }
                        throw ParserException.a("LIST expected, found: " + c0156b.f11389a, null);
                    case 2:
                        int i14 = this.f11382j - 4;
                        q qVar2 = new q(i14);
                        oVar.readFully(qVar2.f11343a, 0, i14);
                        f c10 = f.c(1819436136, qVar2);
                        int i15 = c10.f11412b;
                        if (i15 == 1819436136) {
                            c cVar = (c) c10.b(c.class);
                            if (cVar != null) {
                                this.f11378e = cVar;
                                this.f11379f = cVar.f11394c * cVar.f11392a;
                                ArrayList arrayList = new ArrayList();
                                t.b listIterator = c10.f11411a.listIterator(0);
                                int i16 = 0;
                                while (listIterator.hasNext()) {
                                    d3.a aVar = (d3.a) listIterator.next();
                                    if (aVar.a() == 1819440243) {
                                        f fVar = (f) aVar;
                                        int i17 = i16 + 1;
                                        d dVar = (d) fVar.b(d.class);
                                        g gVar = (g) fVar.b(g.class);
                                        if (dVar == null) {
                                            k.f("AviExtractor", "Missing Stream Header");
                                        } else if (gVar == null) {
                                            k.f("AviExtractor", "Missing Stream Format");
                                        } else {
                                            long Q = y.Q(dVar.f11398d, dVar.f11396b * 1000000, dVar.f11397c);
                                            i iVar = gVar.f11413a;
                                            iVar.getClass();
                                            i.a aVar2 = new i.a(iVar);
                                            aVar2.b(i16);
                                            int i18 = dVar.f11399e;
                                            if (i18 != 0) {
                                                aVar2.f3989l = i18;
                                            }
                                            h hVar = (h) fVar.b(h.class);
                                            if (hVar != null) {
                                                aVar2.f3980b = hVar.f11414a;
                                            }
                                            int i19 = a2.n.i(iVar.f3973t);
                                            if (i19 == 1 || i19 == 2) {
                                                f0 t7 = this.f11377d.t(i16, i19);
                                                t7.c(new i(aVar2));
                                                eVar = new e(i16, i19, Q, dVar.f11398d, t7);
                                                this.f11379f = Q;
                                                if (eVar != null) {
                                                    arrayList.add(eVar);
                                                }
                                                i16 = i17;
                                            }
                                        }
                                        eVar = null;
                                        if (eVar != null) {
                                        }
                                        i16 = i17;
                                    }
                                }
                                this.f11380g = (e[]) arrayList.toArray(new e[0]);
                                this.f11377d.o();
                                this.f11376c = 3;
                                return 0;
                            }
                            throw ParserException.a("AviHeader not found", null);
                        }
                        throw ParserException.a("Unexpected header list type " + i15, null);
                    case 3:
                        if (this.f11383k != -1) {
                            long position2 = oVar.getPosition();
                            long j12 = this.f11383k;
                            if (position2 != j12) {
                                this.h = j12;
                                return 0;
                            }
                        }
                        oVar.l(qVar.f11343a, 0, 12);
                        oVar.i();
                        qVar.G(0);
                        c0156b.getClass();
                        c0156b.f11389a = qVar.i();
                        c0156b.f11390b = qVar.i();
                        c0156b.f11391c = 0;
                        int i20 = qVar.i();
                        int i21 = c0156b.f11389a;
                        if (i21 == 1179011410) {
                            oVar.j(12);
                            return 0;
                        }
                        if (i21 == 1414744396 && i20 == 1769369453) {
                            long position3 = oVar.getPosition();
                            this.f11383k = position3;
                            this.f11384l = position3 + c0156b.f11390b + 8;
                            if (!this.f11386n) {
                                c cVar2 = this.f11378e;
                                cVar2.getClass();
                                if ((cVar2.f11393b & 16) == 16) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (z11) {
                                    this.f11376c = 4;
                                    this.h = this.f11384l;
                                    return 0;
                                }
                                this.f11377d.l(new d0.b(this.f11379f));
                                this.f11386n = true;
                            }
                            this.h = oVar.getPosition() + 12;
                            this.f11376c = 6;
                            return 0;
                        }
                        this.h = oVar.getPosition() + c0156b.f11390b + 8;
                        return 0;
                    case 4:
                        oVar.readFully(qVar.f11343a, 0, 8);
                        qVar.G(0);
                        int i22 = qVar.i();
                        int i23 = qVar.i();
                        if (i22 == 829973609) {
                            this.f11376c = 5;
                            this.f11385m = i23;
                        } else {
                            this.h = oVar.getPosition() + i23;
                        }
                        return 0;
                    case 5:
                        q qVar3 = new q(this.f11385m);
                        oVar.readFully(qVar3.f11343a, 0, this.f11385m);
                        int i24 = qVar3.f11345c;
                        int i25 = qVar3.f11344b;
                        if (i24 - i25 < 16) {
                            j10 = 0;
                        } else {
                            qVar3.H(8);
                            long i26 = qVar3.i();
                            long j13 = this.f11383k;
                            if (i26 > j13) {
                                j10 = 0;
                            } else {
                                j10 = j13 + 8;
                            }
                            qVar3.G(i25);
                        }
                        while (qVar3.f11345c - qVar3.f11344b >= 16) {
                            int i27 = qVar3.i();
                            int i28 = qVar3.i();
                            long i29 = qVar3.i() + j10;
                            qVar3.i();
                            e b9 = b(i27);
                            if (b9 != null) {
                                if ((i28 & 16) == 16) {
                                    if (b9.f11408j == b9.f11410l.length) {
                                        long[] jArr = b9.f11409k;
                                        b9.f11409k = Arrays.copyOf(jArr, (jArr.length * 3) / 2);
                                        int[] iArr = b9.f11410l;
                                        b9.f11410l = Arrays.copyOf(iArr, (iArr.length * 3) / 2);
                                    }
                                    long[] jArr2 = b9.f11409k;
                                    int i30 = b9.f11408j;
                                    jArr2[i30] = i29;
                                    b9.f11410l[i30] = b9.f11407i;
                                    b9.f11408j = i30 + 1;
                                }
                                b9.f11407i++;
                            }
                        }
                        for (e eVar2 : this.f11380g) {
                            eVar2.f11409k = Arrays.copyOf(eVar2.f11409k, eVar2.f11408j);
                            eVar2.f11410l = Arrays.copyOf(eVar2.f11410l, eVar2.f11408j);
                        }
                        this.f11386n = true;
                        this.f11377d.l(new a(this.f11379f));
                        this.f11376c = 6;
                        this.h = this.f11383k;
                        return 0;
                    case 6:
                        if (oVar.getPosition() >= this.f11384l) {
                            return -1;
                        }
                        e eVar3 = this.f11381i;
                        if (eVar3 != null) {
                            int i31 = eVar3.f11406g;
                            int e10 = i31 - eVar3.f11400a.e(oVar, i31, false);
                            eVar3.f11406g = e10;
                            if (e10 == 0) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                            if (z12) {
                                if (eVar3.f11405f > 0) {
                                    f0 f0Var = eVar3.f11400a;
                                    int i32 = eVar3.h;
                                    long j14 = (eVar3.f11403d * i32) / eVar3.f11404e;
                                    if (Arrays.binarySearch(eVar3.f11410l, i32) >= 0) {
                                        i10 = 1;
                                    } else {
                                        i10 = 0;
                                    }
                                    f0Var.b(j14, i10, eVar3.f11405f, 0, null);
                                }
                                eVar3.h++;
                            }
                            if (!z12) {
                                return 0;
                            }
                            this.f11381i = null;
                            return 0;
                        }
                        if ((oVar.getPosition() & 1) == 1) {
                            oVar.j(1);
                        }
                        oVar.l(qVar.f11343a, 0, 12);
                        qVar.G(0);
                        int i33 = qVar.i();
                        if (i33 == 1414744396) {
                            qVar.G(8);
                            if (qVar.i() == 1769369453) {
                                i12 = 12;
                            }
                            oVar.j(i12);
                            oVar.i();
                            return 0;
                        }
                        int i34 = qVar.i();
                        if (i33 == 1263424842) {
                            this.h = oVar.getPosition() + i34 + 8;
                            return 0;
                        }
                        oVar.j(8);
                        oVar.i();
                        e b10 = b(i33);
                        if (b10 == null) {
                            this.h = oVar.getPosition() + i34;
                            return 0;
                        }
                        b10.f11405f = i34;
                        b10.f11406g = i34;
                        this.f11381i = b10;
                        return 0;
                    default:
                        throw new AssertionError();
                }
            }
        }
        z10 = false;
        this.h = -1L;
        if (!z10) {
        }
    }

    @Override // b3.n
    public final void a() {
    }
}
