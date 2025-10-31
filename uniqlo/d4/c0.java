package d4;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.media3.common.ParserException;
import b3.d0;
import d4.d0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: TsExtractor.java */
/* loaded from: classes.dex */
public final class c0 implements b3.n {

    /* renamed from: a, reason: collision with root package name */
    public final int f11444a;

    /* renamed from: b, reason: collision with root package name */
    public final List<d2.v> f11445b;

    /* renamed from: c, reason: collision with root package name */
    public final d2.q f11446c;

    /* renamed from: d, reason: collision with root package name */
    public final SparseIntArray f11447d;

    /* renamed from: e, reason: collision with root package name */
    public final d0.c f11448e;

    /* renamed from: f, reason: collision with root package name */
    public final SparseArray<d0> f11449f;

    /* renamed from: g, reason: collision with root package name */
    public final SparseBooleanArray f11450g;
    public final SparseBooleanArray h;

    /* renamed from: i, reason: collision with root package name */
    public final b0 f11451i;

    /* renamed from: j, reason: collision with root package name */
    public a0 f11452j;

    /* renamed from: k, reason: collision with root package name */
    public b3.p f11453k;

    /* renamed from: l, reason: collision with root package name */
    public int f11454l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11455m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f11456n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f11457o;

    /* renamed from: p, reason: collision with root package name */
    public d0 f11458p;

    /* renamed from: q, reason: collision with root package name */
    public int f11459q;

    /* renamed from: r, reason: collision with root package name */
    public int f11460r;

    public c0(int i10, d2.v vVar, g gVar) {
        this.f11448e = gVar;
        this.f11444a = i10;
        if (i10 != 1 && i10 != 2) {
            ArrayList arrayList = new ArrayList();
            this.f11445b = arrayList;
            arrayList.add(vVar);
        } else {
            this.f11445b = Collections.singletonList(vVar);
        }
        this.f11446c = new d2.q(new byte[9400], 0);
        SparseBooleanArray sparseBooleanArray = new SparseBooleanArray();
        this.f11450g = sparseBooleanArray;
        this.h = new SparseBooleanArray();
        SparseArray<d0> sparseArray = new SparseArray<>();
        this.f11449f = sparseArray;
        this.f11447d = new SparseIntArray();
        this.f11451i = new b0();
        this.f11453k = b3.p.f6524j;
        this.f11460r = -1;
        sparseBooleanArray.clear();
        sparseArray.clear();
        SparseArray sparseArray2 = new SparseArray();
        int size = sparseArray2.size();
        for (int i11 = 0; i11 < size; i11++) {
            sparseArray.put(sparseArray2.keyAt(i11), (d0) sparseArray2.valueAt(i11));
        }
        sparseArray.put(0, new y(new a()));
        this.f11458p = null;
    }

    @Override // b3.n
    public final void c(b3.p pVar) {
        this.f11453k = pVar;
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        boolean z10;
        a0 a0Var;
        long j12;
        boolean z11;
        if (this.f11444a != 2) {
            z10 = true;
        } else {
            z10 = false;
        }
        ac.g.i(z10);
        List<d2.v> list = this.f11445b;
        int size = list.size();
        for (int i10 = 0; i10 < size; i10++) {
            d2.v vVar = list.get(i10);
            synchronized (vVar) {
                j12 = vVar.f11357b;
            }
            if (j12 == -9223372036854775807L) {
                z11 = true;
            } else {
                z11 = false;
            }
            if (!z11) {
                long c10 = vVar.c();
                if (c10 != -9223372036854775807L && c10 != 0 && c10 != j11) {
                    z11 = true;
                } else {
                    z11 = false;
                }
            }
            if (z11) {
                vVar.d(j11);
            }
        }
        if (j11 != 0 && (a0Var = this.f11452j) != null) {
            a0Var.c(j11);
        }
        this.f11446c.D(0);
        this.f11447d.clear();
        int i11 = 0;
        while (true) {
            SparseArray<d0> sparseArray = this.f11449f;
            if (i11 < sparseArray.size()) {
                sparseArray.valueAt(i11).c();
                i11++;
            } else {
                this.f11459q = 0;
                return;
            }
        }
    }

    @Override // b3.n
    public final boolean g(b3.o oVar) {
        boolean z10;
        byte[] bArr = this.f11446c.f11343a;
        b3.i iVar = (b3.i) oVar;
        iVar.d(bArr, 0, 940, false);
        for (int i10 = 0; i10 < 188; i10++) {
            int i11 = 0;
            while (true) {
                if (i11 < 5) {
                    if (bArr[(i11 * 188) + i10] != 71) {
                        z10 = false;
                        break;
                    }
                    i11++;
                } else {
                    z10 = true;
                    break;
                }
            }
            if (z10) {
                iVar.j(i10);
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v5 */
    /* JADX WARN: Type inference failed for: r15v6 */
    @Override // b3.n
    public final int h(b3.o oVar, b3.c0 c0Var) {
        boolean z10;
        int i10;
        boolean z11;
        int i11;
        int i12;
        boolean z12;
        boolean z13;
        boolean z14;
        int i13;
        Object[] objArr;
        boolean z15;
        long j10;
        int i14;
        long j11;
        Object[] objArr2;
        long length = oVar.getLength();
        boolean z16 = this.f11455m;
        int i15 = this.f11444a;
        if (z16) {
            if (length != -1 && i15 != 2) {
                objArr = true;
            } else {
                objArr = false;
            }
            b0 b0Var = this.f11451i;
            if (objArr != false && !b0Var.f11436d) {
                int i16 = this.f11460r;
                if (i16 <= 0) {
                    b0Var.a(oVar);
                    return 0;
                }
                boolean z17 = b0Var.f11438f;
                d2.q qVar = b0Var.f11435c;
                int i17 = b0Var.f11433a;
                if (!z17) {
                    long length2 = oVar.getLength();
                    int min = (int) Math.min(i17, length2);
                    long j12 = length2 - min;
                    if (oVar.getPosition() != j12) {
                        c0Var.f6433a = j12;
                        i14 = 1;
                    } else {
                        qVar.D(min);
                        oVar.i();
                        oVar.l(qVar.f11343a, 0, min);
                        int i18 = qVar.f11344b;
                        int i19 = qVar.f11345c;
                        int i20 = i19 - 188;
                        while (true) {
                            if (i20 >= i18) {
                                byte[] bArr = qVar.f11343a;
                                int i21 = -4;
                                int i22 = 0;
                                while (true) {
                                    if (i21 <= 4) {
                                        int i23 = (i21 * 188) + i20;
                                        if (i23 >= i18 && i23 < i19 && bArr[i23] == 71) {
                                            i22++;
                                            if (i22 == 5) {
                                                objArr2 = true;
                                                break;
                                            }
                                        } else {
                                            i22 = 0;
                                        }
                                        i21++;
                                    } else {
                                        objArr2 = false;
                                        break;
                                    }
                                }
                                if (objArr2 != false) {
                                    long y10 = ac.g.y(i20, i16, qVar);
                                    if (y10 != -9223372036854775807L) {
                                        j11 = y10;
                                        break;
                                    }
                                }
                                i20--;
                            } else {
                                j11 = -9223372036854775807L;
                                break;
                            }
                        }
                        b0Var.h = j11;
                        b0Var.f11438f = true;
                        i14 = 0;
                    }
                } else {
                    if (b0Var.h == -9223372036854775807L) {
                        b0Var.a(oVar);
                        return 0;
                    }
                    if (!b0Var.f11437e) {
                        int min2 = (int) Math.min(i17, oVar.getLength());
                        long j13 = 0;
                        if (oVar.getPosition() != j13) {
                            c0Var.f6433a = j13;
                            i14 = 1;
                        } else {
                            qVar.D(min2);
                            oVar.i();
                            oVar.l(qVar.f11343a, 0, min2);
                            int i24 = qVar.f11344b;
                            int i25 = qVar.f11345c;
                            while (true) {
                                if (i24 < i25) {
                                    if (qVar.f11343a[i24] == 71) {
                                        long y11 = ac.g.y(i24, i16, qVar);
                                        if (y11 != -9223372036854775807L) {
                                            j10 = y11;
                                            break;
                                        }
                                    }
                                    i24++;
                                } else {
                                    j10 = -9223372036854775807L;
                                    break;
                                }
                            }
                            b0Var.f11439g = j10;
                            b0Var.f11437e = true;
                            i14 = 0;
                        }
                    } else {
                        long j14 = b0Var.f11439g;
                        if (j14 == -9223372036854775807L) {
                            b0Var.a(oVar);
                            return 0;
                        }
                        d2.v vVar = b0Var.f11434b;
                        long b9 = vVar.b(b0Var.h) - vVar.b(j14);
                        b0Var.f11440i = b9;
                        if (b9 < 0) {
                            d2.k.f("TsDurationReader", "Invalid duration: " + b0Var.f11440i + ". Using TIME_UNSET instead.");
                            b0Var.f11440i = -9223372036854775807L;
                        }
                        b0Var.a(oVar);
                        return 0;
                    }
                }
                return i14;
            }
            if (!this.f11456n) {
                this.f11456n = true;
                long j15 = b0Var.f11440i;
                if (j15 != -9223372036854775807L) {
                    z10 = 0;
                    i10 = i15;
                    a0 a0Var = new a0(b0Var.f11434b, j15, length, this.f11460r, 112800);
                    this.f11452j = a0Var;
                    this.f11453k.l(a0Var.f6444a);
                } else {
                    z10 = 0;
                    i10 = i15;
                    this.f11453k.l(new d0.b(j15));
                }
            } else {
                z10 = 0;
                i10 = i15;
            }
            if (this.f11457o) {
                this.f11457o = z10;
                f(0L, 0L);
                if (oVar.getPosition() != 0) {
                    c0Var.f6433a = 0L;
                    return 1;
                }
            }
            a0 a0Var2 = this.f11452j;
            if (a0Var2 != null) {
                if (a0Var2.f6446c != null) {
                    z15 = true;
                } else {
                    z15 = z10 == true ? 1 : 0;
                }
                if (z15) {
                    return a0Var2.a(oVar, c0Var);
                }
            }
        } else {
            z10 = 0;
            i10 = i15;
        }
        d2.q qVar2 = this.f11446c;
        byte[] bArr2 = qVar2.f11343a;
        int i26 = qVar2.f11344b;
        if (9400 - i26 < 188) {
            int i27 = qVar2.f11345c - i26;
            if (i27 > 0) {
                System.arraycopy(bArr2, i26, bArr2, z10, i27);
            }
            qVar2.E(bArr2, i27);
        }
        while (true) {
            int i28 = qVar2.f11345c;
            if (i28 - qVar2.f11344b < 188) {
                int read = oVar.read(bArr2, i28, 9400 - i28);
                if (read == -1) {
                    z11 = z10;
                    break;
                }
                qVar2.F(i28 + read);
            } else {
                z11 = true;
                break;
            }
        }
        if (!z11) {
            return -1;
        }
        int i29 = qVar2.f11344b;
        int i30 = qVar2.f11345c;
        byte[] bArr3 = qVar2.f11343a;
        int i31 = i29;
        while (i31 < i30 && bArr3[i31] != 71) {
            i31++;
        }
        qVar2.G(i31);
        int i32 = i31 + 188;
        d0 d0Var = null;
        if (i32 > i30) {
            int i33 = (i31 - i29) + this.f11459q;
            this.f11459q = i33;
            i11 = i10;
            if (i11 == 2 && i33 > 376) {
                throw ParserException.a("Cannot find sync byte. Most likely not a Transport Stream.", null);
            }
        } else {
            i11 = i10;
            this.f11459q = z10;
        }
        int i34 = qVar2.f11345c;
        if (i32 > i34) {
            return z10;
        }
        int f10 = qVar2.f();
        if ((8388608 & f10) != 0) {
            qVar2.G(i32);
            return z10;
        }
        if ((4194304 & f10) != 0) {
            i12 = 1;
        } else {
            i12 = z10;
        }
        int i35 = i12 | z10;
        int i36 = (2096896 & f10) >> 8;
        if ((f10 & 32) != 0) {
            z12 = true;
        } else {
            z12 = z10;
        }
        if ((f10 & 16) != 0) {
            z13 = true;
        } else {
            z13 = z10;
        }
        if (z13) {
            d0Var = this.f11449f.get(i36);
        }
        if (d0Var == null) {
            qVar2.G(i32);
            return z10;
        }
        if (i11 != 2) {
            int i37 = f10 & 15;
            SparseIntArray sparseIntArray = this.f11447d;
            int i38 = sparseIntArray.get(i36, i37 - 1);
            sparseIntArray.put(i36, i37);
            if (i38 == i37) {
                qVar2.G(i32);
                return z10;
            }
            if (i37 != ((i38 + 1) & 15)) {
                d0Var.c();
            }
        }
        if (z12) {
            int v4 = qVar2.v();
            if ((qVar2.v() & 64) != 0) {
                i13 = 2;
            } else {
                i13 = z10;
            }
            i35 |= i13;
            qVar2.H(v4 - 1);
        }
        boolean z18 = this.f11455m;
        if (i11 != 2 && !z18 && this.h.get(i36, z10)) {
            z14 = z10;
        } else {
            z14 = true;
        }
        if (z14) {
            qVar2.F(i32);
            d0Var.a(i35, qVar2);
            qVar2.F(i34);
        }
        if (i11 != 2 && !z18 && this.f11455m && length != -1) {
            this.f11457o = true;
        }
        qVar2.G(i32);
        return z10;
    }

    @Override // b3.n
    public final void a() {
    }

    /* compiled from: TsExtractor.java */
    /* loaded from: classes.dex */
    public class a implements x {

        /* renamed from: a, reason: collision with root package name */
        public final d2.p f11461a = new d2.p(new byte[4], 4);

        public a() {
        }

        @Override // d4.x
        public final void a(d2.q qVar) {
            c0 c0Var;
            if (qVar.v() != 0 || (qVar.v() & 128) == 0) {
                return;
            }
            qVar.H(6);
            int i10 = (qVar.f11345c - qVar.f11344b) / 4;
            int i11 = 0;
            while (true) {
                c0Var = c0.this;
                if (i11 >= i10) {
                    break;
                }
                d2.p pVar = this.f11461a;
                qVar.d(pVar.f11336a, 0, 4);
                pVar.k(0);
                int g4 = pVar.g(16);
                pVar.m(3);
                if (g4 == 0) {
                    pVar.m(13);
                } else {
                    int g10 = pVar.g(13);
                    if (c0Var.f11449f.get(g10) == null) {
                        c0Var.f11449f.put(g10, new y(new b(g10)));
                        c0Var.f11454l++;
                    }
                }
                i11++;
            }
            if (c0Var.f11444a != 2) {
                c0Var.f11449f.remove(0);
            }
        }

        @Override // d4.x
        public final void b(d2.v vVar, b3.p pVar, d0.d dVar) {
        }
    }

    /* compiled from: TsExtractor.java */
    /* loaded from: classes.dex */
    public class b implements x {

        /* renamed from: a, reason: collision with root package name */
        public final d2.p f11463a = new d2.p(new byte[5], 5);

        /* renamed from: b, reason: collision with root package name */
        public final SparseArray<d0> f11464b = new SparseArray<>();

        /* renamed from: c, reason: collision with root package name */
        public final SparseIntArray f11465c = new SparseIntArray();

        /* renamed from: d, reason: collision with root package name */
        public final int f11466d;

        public b(int i10) {
            this.f11466d = i10;
        }

        /* JADX WARN: Code restructure failed: missing block: B:55:0x0138, code lost:
        
            if (r27.v() == 21) goto L57;
         */
        /* JADX WARN: Removed duplicated region for block: B:93:0x01e7  */
        /* JADX WARN: Removed duplicated region for block: B:99:0x01f7  */
        @Override // d4.x
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void a(d2.q qVar) {
            d2.v vVar;
            SparseBooleanArray sparseBooleanArray;
            SparseArray<d0> sparseArray;
            int i10;
            d2.v vVar2;
            int i11;
            SparseArray<d0> sparseArray2;
            int i12;
            int i13;
            char c10;
            d0 a10;
            SparseIntArray sparseIntArray;
            int i14;
            SparseArray<d0> sparseArray3;
            SparseIntArray sparseIntArray2;
            int i15;
            if (qVar.v() != 2) {
                return;
            }
            c0 c0Var = c0.this;
            int i16 = c0Var.f11444a;
            int i17 = 0;
            List<d2.v> list = c0Var.f11445b;
            if (i16 != 1 && i16 != 2 && c0Var.f11454l != 1) {
                vVar = new d2.v(list.get(0).c());
                list.add(vVar);
            } else {
                vVar = list.get(0);
            }
            if ((qVar.v() & 128) == 0) {
                return;
            }
            qVar.H(1);
            int A = qVar.A();
            int i18 = 3;
            qVar.H(3);
            d2.p pVar = this.f11463a;
            qVar.d(pVar.f11336a, 0, 2);
            pVar.k(0);
            pVar.m(3);
            c0Var.f11460r = pVar.g(13);
            qVar.d(pVar.f11336a, 0, 2);
            pVar.k(0);
            pVar.m(4);
            qVar.H(pVar.g(12));
            d0.c cVar = c0Var.f11448e;
            int i19 = c0Var.f11444a;
            if (i19 == 2 && c0Var.f11458p == null) {
                d0 a11 = cVar.a(21, new d0.b(21, null, null, d2.y.f11366f));
                c0Var.f11458p = a11;
                if (a11 != null) {
                    a11.b(vVar, c0Var.f11453k, new d0.d(A, 21, 8192));
                }
            }
            SparseArray<d0> sparseArray4 = this.f11464b;
            sparseArray4.clear();
            SparseIntArray sparseIntArray3 = this.f11465c;
            sparseIntArray3.clear();
            int i20 = qVar.f11345c - qVar.f11344b;
            while (true) {
                sparseBooleanArray = c0Var.f11450g;
                if (i20 <= 0) {
                    break;
                }
                qVar.d(pVar.f11336a, i17, 5);
                pVar.k(i17);
                int g4 = pVar.g(8);
                pVar.m(i18);
                int g10 = pVar.g(13);
                pVar.m(4);
                int g11 = pVar.g(12);
                int i21 = qVar.f11344b;
                int i22 = g11 + i21;
                d2.v vVar3 = vVar;
                int i23 = A;
                d2.p pVar2 = pVar;
                String str = null;
                ArrayList arrayList = null;
                int i24 = -1;
                while (true) {
                    if (qVar.f11344b < i22) {
                        int v4 = qVar.v();
                        sparseArray2 = sparseArray4;
                        int v10 = qVar.f11344b + qVar.v();
                        i12 = g10;
                        if (v10 > i22) {
                            break;
                        }
                        if (v4 == 5) {
                            long w10 = qVar.w();
                            if (w10 != 1094921523) {
                                if (w10 != 1161904947) {
                                    if (w10 != 1094921524) {
                                        if (w10 == 1212503619) {
                                            i15 = 36;
                                            i24 = i15;
                                        }
                                        sparseIntArray2 = sparseIntArray3;
                                    }
                                    i15 = 172;
                                    i24 = i15;
                                    sparseIntArray2 = sparseIntArray3;
                                }
                                i15 = 135;
                                i24 = i15;
                                sparseIntArray2 = sparseIntArray3;
                            }
                            i15 = 129;
                            i24 = i15;
                            sparseIntArray2 = sparseIntArray3;
                        } else {
                            if (v4 != 106) {
                                if (v4 != 122) {
                                    if (v4 != 127) {
                                        if (v4 == 123) {
                                            i15 = 138;
                                            i24 = i15;
                                        } else if (v4 == 10) {
                                            str = qVar.s(3).trim();
                                        } else if (v4 == 89) {
                                            arrayList = new ArrayList();
                                            while (qVar.f11344b < v10) {
                                                String trim = qVar.s(3).trim();
                                                qVar.v();
                                                byte[] bArr = new byte[4];
                                                qVar.d(bArr, 0, 4);
                                                arrayList.add(new d0.a(trim, bArr));
                                                sparseIntArray3 = sparseIntArray3;
                                            }
                                            sparseIntArray2 = sparseIntArray3;
                                            i24 = 89;
                                        } else {
                                            sparseIntArray2 = sparseIntArray3;
                                            if (v4 == 111) {
                                                i24 = 257;
                                            }
                                            qVar.H(v10 - qVar.f11344b);
                                            sparseIntArray3 = sparseIntArray2;
                                            sparseArray4 = sparseArray2;
                                            g10 = i12;
                                        }
                                    }
                                    sparseIntArray2 = sparseIntArray3;
                                }
                                i15 = 135;
                                i24 = i15;
                                sparseIntArray2 = sparseIntArray3;
                            }
                            i15 = 129;
                            i24 = i15;
                            sparseIntArray2 = sparseIntArray3;
                        }
                        qVar.H(v10 - qVar.f11344b);
                        sparseIntArray3 = sparseIntArray2;
                        sparseArray4 = sparseArray2;
                        g10 = i12;
                    } else {
                        sparseArray2 = sparseArray4;
                        i12 = g10;
                        break;
                    }
                }
                SparseIntArray sparseIntArray4 = sparseIntArray3;
                qVar.G(i22);
                d0.b bVar = new d0.b(i24, str, arrayList, Arrays.copyOfRange(qVar.f11343a, i21, i22));
                if (g4 == 6 || g4 == 5) {
                    g4 = i24;
                }
                i20 -= g11 + 5;
                if (i19 == 2) {
                    i13 = g4;
                } else {
                    i13 = i12;
                }
                if (sparseBooleanArray.get(i13)) {
                    sparseIntArray = sparseIntArray4;
                    sparseArray3 = sparseArray2;
                    c10 = 21;
                } else {
                    if (i19 == 2) {
                        c10 = 21;
                        if (g4 == 21) {
                            a10 = c0Var.f11458p;
                            if (i19 != 2) {
                                sparseIntArray = sparseIntArray4;
                                i14 = i12;
                                if (i14 >= sparseIntArray.get(i13, 8192)) {
                                    sparseArray3 = sparseArray2;
                                }
                            } else {
                                sparseIntArray = sparseIntArray4;
                                i14 = i12;
                            }
                            sparseIntArray.put(i13, i14);
                            sparseArray3 = sparseArray2;
                            sparseArray3.put(i13, a10);
                        }
                    } else {
                        c10 = 21;
                    }
                    a10 = cVar.a(g4, bVar);
                    if (i19 != 2) {
                    }
                    sparseIntArray.put(i13, i14);
                    sparseArray3 = sparseArray2;
                    sparseArray3.put(i13, a10);
                }
                sparseArray4 = sparseArray3;
                i18 = 3;
                pVar = pVar2;
                vVar = vVar3;
                A = i23;
                i17 = 0;
                sparseIntArray3 = sparseIntArray;
            }
            d2.v vVar4 = vVar;
            int i25 = A;
            SparseIntArray sparseIntArray5 = sparseIntArray3;
            SparseArray<d0> sparseArray5 = sparseArray4;
            int size = sparseIntArray5.size();
            int i26 = 0;
            while (true) {
                sparseArray = c0Var.f11449f;
                if (i26 >= size) {
                    break;
                }
                int keyAt = sparseIntArray5.keyAt(i26);
                int valueAt = sparseIntArray5.valueAt(i26);
                sparseBooleanArray.put(keyAt, true);
                c0Var.h.put(valueAt, true);
                d0 valueAt2 = sparseArray5.valueAt(i26);
                if (valueAt2 != null) {
                    if (valueAt2 != c0Var.f11458p) {
                        b3.p pVar3 = c0Var.f11453k;
                        i11 = i25;
                        d0.d dVar = new d0.d(i11, keyAt, 8192);
                        vVar2 = vVar4;
                        valueAt2.b(vVar2, pVar3, dVar);
                    } else {
                        vVar2 = vVar4;
                        i11 = i25;
                    }
                    sparseArray.put(valueAt, valueAt2);
                } else {
                    vVar2 = vVar4;
                    i11 = i25;
                }
                i26++;
                vVar4 = vVar2;
                i25 = i11;
            }
            if (i19 == 2) {
                if (!c0Var.f11455m) {
                    c0Var.f11453k.o();
                    c0Var.f11454l = 0;
                    c0Var.f11455m = true;
                }
                return;
            }
            sparseArray.remove(this.f11466d);
            if (i19 == 1) {
                i10 = 0;
            } else {
                i10 = c0Var.f11454l - 1;
            }
            c0Var.f11454l = i10;
            if (i10 == 0) {
                c0Var.f11453k.o();
                c0Var.f11455m = true;
            }
        }

        @Override // d4.x
        public final void b(d2.v vVar, b3.p pVar, d0.d dVar) {
        }
    }
}
