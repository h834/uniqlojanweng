package s3;

import android.util.Pair;
import android.util.SparseArray;
import androidx.media3.common.ParserException;
import androidx.media3.common.g;
import androidx.media3.common.i;
import b3.a0;
import b3.c0;
import b3.d0;
import b3.f0;
import b3.n;
import b3.p;
import com.google.android.gms.common.api.a;
import d2.q;
import d2.v;
import d2.y;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import l2.o;
import mp.t;
import s3.a;
import s3.h;

/* compiled from: FragmentedMp4Extractor.java */
/* loaded from: classes.dex */
public final class e implements n {
    public static final byte[] I = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public static final androidx.media3.common.i J;
    public int A;
    public int B;
    public int C;
    public boolean D;
    public p E;
    public f0[] F;
    public f0[] G;
    public boolean H;

    /* renamed from: a, reason: collision with root package name */
    public final int f30320a;

    /* renamed from: b, reason: collision with root package name */
    public final j f30321b;

    /* renamed from: c, reason: collision with root package name */
    public final List<androidx.media3.common.i> f30322c;

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray<b> f30323d;

    /* renamed from: e, reason: collision with root package name */
    public final q f30324e;

    /* renamed from: f, reason: collision with root package name */
    public final q f30325f;

    /* renamed from: g, reason: collision with root package name */
    public final q f30326g;
    public final byte[] h;

    /* renamed from: i, reason: collision with root package name */
    public final q f30327i;

    /* renamed from: j, reason: collision with root package name */
    public final v f30328j;

    /* renamed from: k, reason: collision with root package name */
    public final o f30329k;

    /* renamed from: l, reason: collision with root package name */
    public final q f30330l;

    /* renamed from: m, reason: collision with root package name */
    public final ArrayDeque<a.C0422a> f30331m;

    /* renamed from: n, reason: collision with root package name */
    public final ArrayDeque<a> f30332n;

    /* renamed from: o, reason: collision with root package name */
    public final f0 f30333o;

    /* renamed from: p, reason: collision with root package name */
    public int f30334p;

    /* renamed from: q, reason: collision with root package name */
    public int f30335q;

    /* renamed from: r, reason: collision with root package name */
    public long f30336r;

    /* renamed from: s, reason: collision with root package name */
    public int f30337s;

    /* renamed from: t, reason: collision with root package name */
    public q f30338t;
    public long u;

    /* renamed from: v, reason: collision with root package name */
    public int f30339v;

    /* renamed from: w, reason: collision with root package name */
    public long f30340w;

    /* renamed from: x, reason: collision with root package name */
    public long f30341x;

    /* renamed from: y, reason: collision with root package name */
    public long f30342y;

    /* renamed from: z, reason: collision with root package name */
    public b f30343z;

    /* compiled from: FragmentedMp4Extractor.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final long f30344a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f30345b;

        /* renamed from: c, reason: collision with root package name */
        public final int f30346c;

        public a(int i10, long j10, boolean z10) {
            this.f30344a = j10;
            this.f30345b = z10;
            this.f30346c = i10;
        }
    }

    /* compiled from: FragmentedMp4Extractor.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final f0 f30347a;

        /* renamed from: d, reason: collision with root package name */
        public m f30350d;

        /* renamed from: e, reason: collision with root package name */
        public c f30351e;

        /* renamed from: f, reason: collision with root package name */
        public int f30352f;

        /* renamed from: g, reason: collision with root package name */
        public int f30353g;
        public int h;

        /* renamed from: i, reason: collision with root package name */
        public int f30354i;

        /* renamed from: l, reason: collision with root package name */
        public boolean f30357l;

        /* renamed from: b, reason: collision with root package name */
        public final l f30348b = new l();

        /* renamed from: c, reason: collision with root package name */
        public final q f30349c = new q();

        /* renamed from: j, reason: collision with root package name */
        public final q f30355j = new q(1);

        /* renamed from: k, reason: collision with root package name */
        public final q f30356k = new q();

        public b(f0 f0Var, m mVar, c cVar) {
            this.f30347a = f0Var;
            this.f30350d = mVar;
            this.f30351e = cVar;
            this.f30350d = mVar;
            this.f30351e = cVar;
            f0Var.c(mVar.f30427a.f30401f);
            d();
        }

        public final k a() {
            if (!this.f30357l) {
                return null;
            }
            l lVar = this.f30348b;
            c cVar = lVar.f30411a;
            int i10 = y.f11361a;
            int i11 = cVar.f30315a;
            k kVar = lVar.f30422m;
            if (kVar == null) {
                k[] kVarArr = this.f30350d.f30427a.f30405k;
                if (kVarArr == null) {
                    kVar = null;
                } else {
                    kVar = kVarArr[i11];
                }
            }
            if (kVar == null || !kVar.f30406a) {
                return null;
            }
            return kVar;
        }

        public final boolean b() {
            this.f30352f++;
            if (!this.f30357l) {
                return false;
            }
            int i10 = this.f30353g + 1;
            this.f30353g = i10;
            int[] iArr = this.f30348b.f30417g;
            int i11 = this.h;
            if (i10 != iArr[i11]) {
                return true;
            }
            this.h = i11 + 1;
            this.f30353g = 0;
            return false;
        }

        public final int c(int i10, int i11) {
            q qVar;
            boolean z10;
            boolean z11;
            int i12;
            k a10 = a();
            if (a10 == null) {
                return 0;
            }
            l lVar = this.f30348b;
            int i13 = a10.f30409d;
            if (i13 != 0) {
                qVar = lVar.f30423n;
            } else {
                int i14 = y.f11361a;
                byte[] bArr = a10.f30410e;
                int length = bArr.length;
                q qVar2 = this.f30356k;
                qVar2.E(bArr, length);
                i13 = bArr.length;
                qVar = qVar2;
            }
            int i15 = this.f30352f;
            if (lVar.f30420k && lVar.f30421l[i15]) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10 && i11 == 0) {
                z11 = false;
            } else {
                z11 = true;
            }
            q qVar3 = this.f30355j;
            byte[] bArr2 = qVar3.f11343a;
            if (z11) {
                i12 = 128;
            } else {
                i12 = 0;
            }
            bArr2[0] = (byte) (i12 | i13);
            qVar3.G(0);
            f0 f0Var = this.f30347a;
            f0Var.d(1, qVar3);
            f0Var.d(i13, qVar);
            if (!z11) {
                return i13 + 1;
            }
            q qVar4 = this.f30349c;
            if (!z10) {
                qVar4.D(8);
                byte[] bArr3 = qVar4.f11343a;
                bArr3[0] = 0;
                bArr3[1] = 1;
                bArr3[2] = (byte) ((i11 >> 8) & 255);
                bArr3[3] = (byte) (i11 & 255);
                bArr3[4] = (byte) ((i10 >> 24) & 255);
                bArr3[5] = (byte) ((i10 >> 16) & 255);
                bArr3[6] = (byte) ((i10 >> 8) & 255);
                bArr3[7] = (byte) (i10 & 255);
                f0Var.d(8, qVar4);
                return i13 + 1 + 8;
            }
            q qVar5 = lVar.f30423n;
            int A = qVar5.A();
            qVar5.H(-2);
            int i16 = (A * 6) + 2;
            if (i11 != 0) {
                qVar4.D(i16);
                byte[] bArr4 = qVar4.f11343a;
                qVar5.d(bArr4, 0, i16);
                int i17 = (((bArr4[2] & 255) << 8) | (bArr4[3] & 255)) + i11;
                bArr4[2] = (byte) ((i17 >> 8) & 255);
                bArr4[3] = (byte) (i17 & 255);
            } else {
                qVar4 = qVar5;
            }
            f0Var.d(i16, qVar4);
            return i13 + 1 + i16;
        }

        public final void d() {
            l lVar = this.f30348b;
            lVar.f30414d = 0;
            lVar.f30425p = 0L;
            lVar.f30426q = false;
            lVar.f30420k = false;
            lVar.f30424o = false;
            lVar.f30422m = null;
            this.f30352f = 0;
            this.h = 0;
            this.f30353g = 0;
            this.f30354i = 0;
            this.f30357l = false;
        }
    }

    static {
        i.a aVar = new i.a();
        aVar.f3988k = "application/x-emsg";
        J = aVar.a();
    }

    public e() {
        this(0, null, null, Collections.emptyList());
    }

    public static androidx.media3.common.g b(ArrayList arrayList) {
        UUID uuid;
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i10 = 0; i10 < size; i10++) {
            a.b bVar = (a.b) arrayList.get(i10);
            if (bVar.f30285a == 1886614376) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = bVar.f30289b.f11343a;
                h.a b9 = h.b(bArr);
                if (b9 == null) {
                    uuid = null;
                } else {
                    uuid = b9.f30386a;
                }
                if (uuid == null) {
                    d2.k.f("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new g.b(uuid, null, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new androidx.media3.common.g(null, false, (g.b[]) arrayList2.toArray(new g.b[0]));
    }

    public static void d(q qVar, int i10, l lVar) {
        boolean z10;
        qVar.G(i10 + 8);
        int f10 = qVar.f() & 16777215;
        if ((f10 & 1) == 0) {
            if ((f10 & 2) != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            int y10 = qVar.y();
            if (y10 == 0) {
                Arrays.fill(lVar.f30421l, 0, lVar.f30415e, false);
                return;
            }
            if (y10 == lVar.f30415e) {
                Arrays.fill(lVar.f30421l, 0, y10, z10);
                int i11 = qVar.f11345c - qVar.f11344b;
                q qVar2 = lVar.f30423n;
                qVar2.D(i11);
                lVar.f30420k = true;
                lVar.f30424o = true;
                qVar.d(qVar2.f11343a, 0, qVar2.f11345c);
                qVar2.G(0);
                lVar.f30424o = false;
                return;
            }
            StringBuilder l10 = a2.p.l("Senc sample count ", y10, " is different from fragment sample count");
            l10.append(lVar.f30415e);
            throw ParserException.a(l10.toString(), null);
        }
        throw ParserException.c("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    @Override // b3.n
    public final void c(p pVar) {
        int i10;
        this.E = pVar;
        this.f30334p = 0;
        this.f30337s = 0;
        f0[] f0VarArr = new f0[2];
        this.F = f0VarArr;
        f0 f0Var = this.f30333o;
        if (f0Var != null) {
            f0VarArr[0] = f0Var;
            i10 = 1;
        } else {
            i10 = 0;
        }
        int i11 = 100;
        if ((this.f30320a & 4) != 0) {
            f0VarArr[i10] = pVar.t(100, 5);
            i11 = 101;
            i10++;
        }
        f0[] f0VarArr2 = (f0[]) y.M(i10, this.F);
        this.F = f0VarArr2;
        for (f0 f0Var2 : f0VarArr2) {
            f0Var2.c(J);
        }
        List<androidx.media3.common.i> list = this.f30322c;
        this.G = new f0[list.size()];
        int i12 = 0;
        while (i12 < this.G.length) {
            f0 t7 = this.E.t(i11, 3);
            t7.c(list.get(i12));
            this.G[i12] = t7;
            i12++;
            i11++;
        }
        j jVar = this.f30321b;
        if (jVar != null) {
            this.f30323d.put(0, new b(pVar.t(0, jVar.f30397b), new m(this.f30321b, new long[0], new int[0], 0, new long[0], new int[0], 0L), new c(0, 0, 0, 0)));
            this.E.o();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:152:0x03a5, code lost:
    
        if (r14 >= r13.f30400e) goto L160;
     */
    /* JADX WARN: Code restructure failed: missing block: B:414:0x07d0, code lost:
    
        r1.f30334p = 0;
        r1.f30337s = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:415:0x07d7, code lost:
    
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03d8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void e(long j10) {
        boolean z10;
        boolean z11;
        boolean z12;
        c cVar;
        c cVar2;
        ArrayList arrayList;
        boolean z13;
        k kVar;
        String str;
        e eVar;
        boolean z14;
        ArrayList arrayList2;
        int i10;
        ArrayList arrayList3;
        int i11;
        SparseArray<b> sparseArray;
        b bVar;
        boolean z15;
        ArrayList arrayList4;
        int i12;
        int i13;
        int i14;
        int i15;
        k kVar2;
        String str2;
        boolean z16;
        byte[] bArr;
        long z17;
        boolean z18;
        int i16;
        boolean z19;
        boolean z20;
        int i17;
        ArrayList arrayList5;
        int i18;
        ArrayList arrayList6;
        int i19;
        a.C0422a c0422a;
        b bVar2;
        SparseArray<b> sparseArray2;
        ArrayList arrayList7;
        boolean z21;
        boolean z22;
        boolean z23;
        boolean z24;
        boolean z25;
        b bVar3;
        boolean z26;
        boolean z27;
        boolean z28;
        boolean z29;
        int i20;
        int i21;
        int i22;
        int i23;
        boolean z30;
        int i24;
        int i25;
        int i26;
        long j11;
        b bVar4;
        boolean z31;
        boolean z32;
        long w10;
        final e eVar2 = this;
        e eVar3 = eVar2;
        while (true) {
            ArrayDeque<a.C0422a> arrayDeque = eVar2.f30331m;
            if (arrayDeque.isEmpty() || arrayDeque.peek().f30286b != j10) {
                break;
            }
            a.C0422a pop = arrayDeque.pop();
            int i27 = pop.f30285a;
            SparseArray<b> sparseArray3 = eVar2.f30323d;
            ArrayList arrayList8 = pop.f30287c;
            int i28 = 12;
            j jVar = eVar2.f30321b;
            if (i27 == 1836019574) {
                if (jVar == null) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    androidx.media3.common.g b9 = b(arrayList8);
                    a.C0422a b10 = pop.b(1836475768);
                    b10.getClass();
                    SparseArray sparseArray4 = new SparseArray();
                    ArrayList arrayList9 = b10.f30287c;
                    int size = arrayList9.size();
                    long j12 = -9223372036854775807L;
                    int i29 = 0;
                    while (i29 < size) {
                        a.b bVar5 = (a.b) arrayList9.get(i29);
                        int i30 = bVar5.f30285a;
                        q qVar = bVar5.f30289b;
                        if (i30 == 1953654136) {
                            qVar.G(i28);
                            arrayList = arrayList9;
                            Pair create = Pair.create(Integer.valueOf(qVar.f()), new c(qVar.f() - 1, qVar.f(), qVar.f(), qVar.f()));
                            sparseArray4.put(((Integer) create.first).intValue(), (c) create.second);
                        } else {
                            arrayList = arrayList9;
                            if (i30 == 1835362404) {
                                qVar.G(8);
                                if (((qVar.f() >> 24) & 255) == 0) {
                                    j12 = qVar.w();
                                } else {
                                    j12 = qVar.z();
                                }
                            }
                        }
                        i29++;
                        i28 = 12;
                        arrayList9 = arrayList;
                    }
                    b3.v vVar = new b3.v();
                    if ((eVar2.f30320a & 16) != 0) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    ArrayList e10 = s3.b.e(pop, vVar, j12, b9, z11, false, new wd.f() { // from class: s3.d
                        @Override // wd.f
                        public final Object apply(Object obj) {
                            j jVar2 = (j) obj;
                            e.this.getClass();
                            return jVar2;
                        }
                    });
                    int size2 = e10.size();
                    if (sparseArray3.size() == 0) {
                        for (int i31 = 0; i31 < size2; i31++) {
                            m mVar = (m) e10.get(i31);
                            j jVar2 = mVar.f30427a;
                            f0 t7 = eVar2.E.t(i31, jVar2.f30397b);
                            int size3 = sparseArray4.size();
                            int i32 = jVar2.f30396a;
                            if (size3 == 1) {
                                cVar2 = (c) sparseArray4.valueAt(0);
                            } else {
                                cVar2 = (c) sparseArray4.get(i32);
                                cVar2.getClass();
                            }
                            sparseArray3.put(i32, new b(t7, mVar, cVar2));
                            eVar2.f30341x = Math.max(eVar2.f30341x, jVar2.f30400e);
                        }
                        eVar2.E.o();
                    } else {
                        if (sparseArray3.size() == size2) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        ac.g.i(z12);
                        for (int i33 = 0; i33 < size2; i33++) {
                            m mVar2 = (m) e10.get(i33);
                            j jVar3 = mVar2.f30427a;
                            b bVar6 = sparseArray3.get(jVar3.f30396a);
                            if (sparseArray4.size() == 1) {
                                cVar = (c) sparseArray4.valueAt(0);
                            } else {
                                cVar = (c) sparseArray4.get(jVar3.f30396a);
                                cVar.getClass();
                            }
                            bVar6.f30350d = mVar2;
                            bVar6.f30351e = cVar;
                            bVar6.f30347a.c(mVar2.f30427a.f30401f);
                            bVar6.d();
                        }
                    }
                } else {
                    throw new IllegalStateException("Unexpected moov box.");
                }
            } else if (i27 == 1836019558) {
                if (jVar != null) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                ArrayList arrayList10 = pop.f30288d;
                int size4 = arrayList10.size();
                int i34 = 0;
                e eVar4 = eVar3;
                e eVar5 = eVar2;
                while (i34 < size4) {
                    a.C0422a c0422a2 = (a.C0422a) arrayList10.get(i34);
                    if (c0422a2.f30285a == 1953653094) {
                        a.b c10 = c0422a2.c(1952868452);
                        c10.getClass();
                        q qVar2 = c10.f30289b;
                        qVar2.G(8);
                        int f10 = qVar2.f() & 16777215;
                        int f11 = qVar2.f();
                        if (z13) {
                            bVar = sparseArray3.valueAt(0);
                        } else {
                            bVar = sparseArray3.get(f11);
                        }
                        b bVar7 = bVar;
                        if (bVar7 == null) {
                            bVar7 = null;
                            eVar = eVar2;
                            z15 = z13;
                            arrayList4 = arrayList10;
                            i10 = size4;
                        } else {
                            int i35 = f10 & 1;
                            l lVar = bVar7.f30348b;
                            if (i35 != 0) {
                                z15 = z13;
                                arrayList4 = arrayList10;
                                long z33 = qVar2.z();
                                lVar.f30412b = z33;
                                lVar.f30413c = z33;
                            } else {
                                z15 = z13;
                                arrayList4 = arrayList10;
                            }
                            c cVar3 = bVar7.f30351e;
                            int f12 = (f10 & 2) != 0 ? qVar2.f() - 1 : cVar3.f30315a;
                            if ((f10 & 8) != 0) {
                                eVar = eVar2;
                                i12 = qVar2.f();
                            } else {
                                eVar = eVar2;
                                i12 = cVar3.f30316b;
                            }
                            if ((f10 & 16) != 0) {
                                i10 = size4;
                                i13 = qVar2.f();
                            } else {
                                i10 = size4;
                                i13 = cVar3.f30317c;
                            }
                            if ((f10 & 32) != 0) {
                                i14 = qVar2.f();
                            } else {
                                i14 = cVar3.f30318d;
                            }
                            lVar.f30411a = new c(f12, i12, i13, i14);
                        }
                        if (bVar7 == null) {
                            arrayList3 = arrayList8;
                            i11 = i34;
                            sparseArray = sparseArray3;
                            z14 = z15;
                            arrayList2 = arrayList4;
                        } else {
                            l lVar2 = bVar7.f30348b;
                            long j13 = lVar2.f30425p;
                            boolean z34 = lVar2.f30426q;
                            bVar7.d();
                            bVar7.f30357l = true;
                            a.b c11 = c0422a2.c(1952867444);
                            int i36 = eVar5.f30320a;
                            if (c11 != null && (i36 & 2) == 0) {
                                q qVar3 = c11.f30289b;
                                qVar3.G(8);
                                if (((qVar3.f() >> 24) & 255) == 1) {
                                    w10 = qVar3.z();
                                } else {
                                    w10 = qVar3.w();
                                }
                                lVar2.f30425p = w10;
                                lVar2.f30426q = true;
                            } else {
                                lVar2.f30425p = j13;
                                lVar2.f30426q = z34;
                            }
                            ArrayList arrayList11 = c0422a2.f30287c;
                            int size5 = arrayList11.size();
                            int i37 = 0;
                            int i38 = 0;
                            int i39 = 0;
                            while (true) {
                                i15 = 1953658222;
                                if (i37 >= size5) {
                                    break;
                                }
                                a.b bVar8 = (a.b) arrayList11.get(i37);
                                boolean z35 = z15;
                                if (bVar8.f30285a == 1953658222) {
                                    q qVar4 = bVar8.f30289b;
                                    qVar4.G(12);
                                    int y10 = qVar4.y();
                                    if (y10 > 0) {
                                        i39 += y10;
                                        i38++;
                                    }
                                }
                                i37++;
                                z15 = z35;
                            }
                            z14 = z15;
                            bVar7.h = 0;
                            bVar7.f30353g = 0;
                            bVar7.f30352f = 0;
                            lVar2.f30414d = i38;
                            lVar2.f30415e = i39;
                            if (lVar2.f30417g.length < i38) {
                                lVar2.f30416f = new long[i38];
                                lVar2.f30417g = new int[i38];
                            }
                            if (lVar2.h.length < i39) {
                                int i40 = (i39 * 125) / 100;
                                lVar2.h = new int[i40];
                                lVar2.f30418i = new long[i40];
                                lVar2.f30419j = new boolean[i40];
                                lVar2.f30421l = new boolean[i40];
                            }
                            int i41 = 0;
                            int i42 = 0;
                            int i43 = 0;
                            b bVar9 = bVar7;
                            while (true) {
                                long j14 = 0;
                                if (i41 < size5) {
                                    a.b bVar10 = (a.b) arrayList11.get(i41);
                                    int i44 = size5;
                                    if (bVar10.f30285a == i15) {
                                        int i45 = i42 + 1;
                                        q qVar5 = bVar10.f30289b;
                                        qVar5.G(8);
                                        int f13 = qVar5.f() & 16777215;
                                        j jVar4 = bVar9.f30350d.f30427a;
                                        c cVar4 = lVar2.f30411a;
                                        int i46 = y.f11361a;
                                        arrayList7 = arrayList4;
                                        lVar2.f30417g[i42] = qVar5.y();
                                        long[] jArr = lVar2.f30416f;
                                        i19 = i34;
                                        c0422a = c0422a2;
                                        long j15 = lVar2.f30412b;
                                        jArr[i42] = j15;
                                        if ((f13 & 1) != 0) {
                                            sparseArray2 = sparseArray3;
                                            i18 = i41;
                                            arrayList6 = arrayList8;
                                            jArr[i42] = j15 + qVar5.f();
                                        } else {
                                            i18 = i41;
                                            arrayList6 = arrayList8;
                                            sparseArray2 = sparseArray3;
                                        }
                                        if ((f13 & 4) != 0) {
                                            z21 = true;
                                        } else {
                                            z21 = false;
                                        }
                                        int i47 = cVar4.f30318d;
                                        if (z21) {
                                            i47 = qVar5.f();
                                        }
                                        if ((f13 & 256) != 0) {
                                            z22 = true;
                                        } else {
                                            z22 = false;
                                        }
                                        if ((f13 & 512) != 0) {
                                            z23 = true;
                                        } else {
                                            z23 = false;
                                        }
                                        if ((f13 & 1024) != 0) {
                                            z24 = true;
                                        } else {
                                            z24 = false;
                                        }
                                        if ((f13 & 2048) != 0) {
                                            z25 = true;
                                        } else {
                                            z25 = false;
                                        }
                                        long[] jArr2 = jVar4.h;
                                        int i48 = i47;
                                        long[] jArr3 = jVar4.f30403i;
                                        if (jArr2 != null) {
                                            arrayList5 = arrayList11;
                                            bVar3 = bVar7;
                                            if (jArr2.length == 1 && jArr3 != null) {
                                                long j16 = jArr2[0];
                                                if (j16 == 0) {
                                                    z26 = z24;
                                                    z27 = z25;
                                                } else {
                                                    z27 = z25;
                                                    long Q = y.Q(j16 + jArr3[0], 1000000L, jVar4.f30399d);
                                                    z26 = z24;
                                                }
                                                z28 = true;
                                                if (z28) {
                                                    j14 = jArr3[0];
                                                }
                                                int[] iArr = lVar2.h;
                                                long[] jArr4 = lVar2.f30418i;
                                                boolean[] zArr = lVar2.f30419j;
                                                if (jVar4.f30397b != 2 && (i36 & 1) != 0) {
                                                    z29 = true;
                                                } else {
                                                    z29 = false;
                                                }
                                                i20 = lVar2.f30417g[i42] + i43;
                                                long j17 = jVar4.f30398c;
                                                boolean z36 = z29;
                                                long j18 = lVar2.f30425p;
                                                while (i43 < i20) {
                                                    if (z22) {
                                                        i21 = i36;
                                                        i23 = i20;
                                                        i22 = qVar5.f();
                                                    } else {
                                                        i21 = i36;
                                                        i22 = cVar4.f30316b;
                                                        i23 = i20;
                                                    }
                                                    if (i22 >= 0) {
                                                        if (z23) {
                                                            z30 = z22;
                                                            i24 = qVar5.f();
                                                        } else {
                                                            z30 = z22;
                                                            i24 = cVar4.f30317c;
                                                        }
                                                        if (i24 >= 0) {
                                                            if (z26) {
                                                                i25 = qVar5.f();
                                                            } else if (i43 == 0 && z21) {
                                                                i25 = i48;
                                                            } else {
                                                                i25 = cVar4.f30318d;
                                                            }
                                                            if (z27) {
                                                                i26 = qVar5.f();
                                                            } else {
                                                                i26 = 0;
                                                            }
                                                            boolean z37 = z27;
                                                            c cVar5 = cVar4;
                                                            long Q2 = y.Q((i26 + j18) - j14, 1000000L, j17);
                                                            jArr4[i43] = Q2;
                                                            boolean z38 = z21;
                                                            if (!lVar2.f30426q) {
                                                                bVar4 = bVar3;
                                                                z31 = z23;
                                                                j11 = j17;
                                                                jArr4[i43] = Q2 + bVar4.f30350d.h;
                                                            } else {
                                                                j11 = j17;
                                                                bVar4 = bVar3;
                                                                z31 = z23;
                                                            }
                                                            iArr[i43] = i24;
                                                            if (((i25 >> 16) & 1) == 0 && (!z36 || i43 == 0)) {
                                                                z32 = true;
                                                            } else {
                                                                z32 = false;
                                                            }
                                                            zArr[i43] = z32;
                                                            j18 += i22;
                                                            i43++;
                                                            z23 = z31;
                                                            j17 = j11;
                                                            i36 = i21;
                                                            i20 = i23;
                                                            z22 = z30;
                                                            z27 = z37;
                                                            cVar4 = cVar5;
                                                            bVar3 = bVar4;
                                                            z21 = z38;
                                                        } else {
                                                            throw ParserException.a("Unexpected negative value: " + i24, null);
                                                        }
                                                    } else {
                                                        throw ParserException.a("Unexpected negative value: " + i22, null);
                                                    }
                                                }
                                                i17 = i36;
                                                int i49 = i20;
                                                bVar2 = bVar3;
                                                lVar2.f30425p = j18;
                                                bVar9 = bVar2;
                                                i42 = i45;
                                                i43 = i49;
                                            }
                                        } else {
                                            arrayList5 = arrayList11;
                                            bVar3 = bVar7;
                                        }
                                        z26 = z24;
                                        z27 = z25;
                                        z28 = false;
                                        if (z28) {
                                        }
                                        int[] iArr2 = lVar2.h;
                                        long[] jArr42 = lVar2.f30418i;
                                        boolean[] zArr2 = lVar2.f30419j;
                                        if (jVar4.f30397b != 2) {
                                        }
                                        z29 = false;
                                        i20 = lVar2.f30417g[i42] + i43;
                                        long j172 = jVar4.f30398c;
                                        boolean z362 = z29;
                                        long j182 = lVar2.f30425p;
                                        while (i43 < i20) {
                                        }
                                        i17 = i36;
                                        int i492 = i20;
                                        bVar2 = bVar3;
                                        lVar2.f30425p = j182;
                                        bVar9 = bVar2;
                                        i42 = i45;
                                        i43 = i492;
                                    } else {
                                        i17 = i36;
                                        arrayList5 = arrayList11;
                                        i18 = i41;
                                        arrayList6 = arrayList8;
                                        i19 = i34;
                                        c0422a = c0422a2;
                                        bVar2 = bVar7;
                                        sparseArray2 = sparseArray3;
                                        arrayList7 = arrayList4;
                                    }
                                    i15 = 1953658222;
                                    bVar7 = bVar2;
                                    size5 = i44;
                                    arrayList4 = arrayList7;
                                    i34 = i19;
                                    c0422a2 = c0422a;
                                    sparseArray3 = sparseArray2;
                                    arrayList8 = arrayList6;
                                    arrayList11 = arrayList5;
                                    i41 = i18 + 1;
                                    i36 = i17;
                                } else {
                                    ArrayList arrayList12 = arrayList11;
                                    arrayList3 = arrayList8;
                                    i11 = i34;
                                    a.C0422a c0422a3 = c0422a2;
                                    sparseArray = sparseArray3;
                                    arrayList2 = arrayList4;
                                    j jVar5 = bVar7.f30350d.f30427a;
                                    c cVar6 = lVar2.f30411a;
                                    cVar6.getClass();
                                    k[] kVarArr = jVar5.f30405k;
                                    if (kVarArr == null) {
                                        kVar2 = null;
                                    } else {
                                        kVar2 = kVarArr[cVar6.f30315a];
                                    }
                                    a.b c12 = c0422a3.c(1935763834);
                                    if (c12 != null) {
                                        kVar2.getClass();
                                        q qVar6 = c12.f30289b;
                                        qVar6.G(8);
                                        if ((qVar6.f() & 16777215 & 1) == 1) {
                                            qVar6.H(8);
                                        }
                                        int v4 = qVar6.v();
                                        int y11 = qVar6.y();
                                        if (y11 <= lVar2.f30415e) {
                                            int i50 = kVar2.f30409d;
                                            if (v4 == 0) {
                                                boolean[] zArr3 = lVar2.f30421l;
                                                i16 = 0;
                                                for (int i51 = 0; i51 < y11; i51++) {
                                                    int v10 = qVar6.v();
                                                    i16 += v10;
                                                    if (v10 > i50) {
                                                        z20 = true;
                                                    } else {
                                                        z20 = false;
                                                    }
                                                    zArr3[i51] = z20;
                                                }
                                                z19 = false;
                                            } else {
                                                if (v4 > i50) {
                                                    z18 = true;
                                                } else {
                                                    z18 = false;
                                                }
                                                i16 = (v4 * y11) + 0;
                                                Arrays.fill(lVar2.f30421l, 0, y11, z18);
                                                z19 = false;
                                            }
                                            Arrays.fill(lVar2.f30421l, y11, lVar2.f30415e, z19);
                                            if (i16 > 0) {
                                                lVar2.f30423n.D(i16);
                                                lVar2.f30420k = true;
                                                lVar2.f30424o = true;
                                            }
                                        } else {
                                            StringBuilder l10 = a2.p.l("Saiz sample count ", y11, " is greater than fragment sample count");
                                            l10.append(lVar2.f30415e);
                                            throw ParserException.a(l10.toString(), null);
                                        }
                                    }
                                    a.b c13 = c0422a3.c(1935763823);
                                    if (c13 != null) {
                                        q qVar7 = c13.f30289b;
                                        qVar7.G(8);
                                        int f14 = qVar7.f();
                                        if ((16777215 & f14 & 1) == 1) {
                                            qVar7.H(8);
                                        }
                                        int y12 = qVar7.y();
                                        if (y12 == 1) {
                                            int i52 = (f14 >> 24) & 255;
                                            long j19 = lVar2.f30413c;
                                            if (i52 == 0) {
                                                z17 = qVar7.w();
                                            } else {
                                                z17 = qVar7.z();
                                            }
                                            lVar2.f30413c = j19 + z17;
                                        } else {
                                            throw ParserException.a("Unexpected saio entry count: " + y12, null);
                                        }
                                    }
                                    a.b c14 = c0422a3.c(1936027235);
                                    if (c14 != null) {
                                        d(c14.f30289b, 0, lVar2);
                                    }
                                    if (kVar2 != null) {
                                        str2 = kVar2.f30407b;
                                    } else {
                                        str2 = null;
                                    }
                                    int i53 = 0;
                                    q qVar8 = null;
                                    q qVar9 = null;
                                    while (i53 < arrayList12.size()) {
                                        ArrayList arrayList13 = arrayList12;
                                        a.b bVar11 = (a.b) arrayList13.get(i53);
                                        q qVar10 = bVar11.f30289b;
                                        int i54 = bVar11.f30285a;
                                        if (i54 == 1935828848) {
                                            qVar10.G(12);
                                            if (qVar10.f() == 1936025959) {
                                                qVar8 = qVar10;
                                            }
                                        } else if (i54 == 1936158820) {
                                            qVar10.G(12);
                                            if (qVar10.f() == 1936025959) {
                                                qVar9 = qVar10;
                                            }
                                        }
                                        i53++;
                                        arrayList12 = arrayList13;
                                    }
                                    ArrayList arrayList14 = arrayList12;
                                    if (qVar8 != null && qVar9 != null) {
                                        qVar8.G(8);
                                        int f15 = (qVar8.f() >> 24) & 255;
                                        qVar8.H(4);
                                        if (f15 == 1) {
                                            qVar8.H(4);
                                        }
                                        if (qVar8.f() == 1) {
                                            qVar9.G(8);
                                            int f16 = (qVar9.f() >> 24) & 255;
                                            qVar9.H(4);
                                            if (f16 == 1) {
                                                if (qVar9.w() == 0) {
                                                    throw ParserException.c("Variable length description in sgpd found (unsupported)");
                                                }
                                            } else if (f16 >= 2) {
                                                qVar9.H(4);
                                            }
                                            if (qVar9.w() == 1) {
                                                qVar9.H(1);
                                                int v11 = qVar9.v();
                                                int i55 = (v11 & 240) >> 4;
                                                int i56 = v11 & 15;
                                                if (qVar9.v() == 1) {
                                                    z16 = true;
                                                } else {
                                                    z16 = false;
                                                }
                                                if (z16) {
                                                    int v12 = qVar9.v();
                                                    byte[] bArr2 = new byte[16];
                                                    qVar9.d(bArr2, 0, 16);
                                                    if (v12 == 0) {
                                                        int v13 = qVar9.v();
                                                        byte[] bArr3 = new byte[v13];
                                                        qVar9.d(bArr3, 0, v13);
                                                        bArr = bArr3;
                                                    } else {
                                                        bArr = null;
                                                    }
                                                    lVar2.f30420k = true;
                                                    lVar2.f30422m = new k(z16, str2, v12, bArr2, i55, i56, bArr);
                                                }
                                            } else {
                                                throw ParserException.c("Entry count in sgpd != 1 (unsupported).");
                                            }
                                        } else {
                                            throw ParserException.c("Entry count in sbgp != 1 (unsupported).");
                                        }
                                    }
                                    int size6 = arrayList14.size();
                                    for (int i57 = 0; i57 < size6; i57++) {
                                        a.b bVar12 = (a.b) arrayList14.get(i57);
                                        if (bVar12.f30285a == 1970628964) {
                                            q qVar11 = bVar12.f30289b;
                                            qVar11.G(8);
                                            byte[] bArr4 = this.h;
                                            qVar11.d(bArr4, 0, 16);
                                            if (Arrays.equals(bArr4, I)) {
                                                d(qVar11, 16, lVar2);
                                            }
                                        }
                                    }
                                    eVar2 = this;
                                    eVar5 = eVar2;
                                    eVar4 = eVar5;
                                }
                            }
                        }
                    } else {
                        eVar = eVar2;
                        z14 = z13;
                        arrayList2 = arrayList10;
                        i10 = size4;
                        arrayList3 = arrayList8;
                        i11 = i34;
                        sparseArray = sparseArray3;
                    }
                    eVar2 = eVar;
                    i34 = i11 + 1;
                    size4 = i10;
                    z13 = z14;
                    arrayList10 = arrayList2;
                    sparseArray3 = sparseArray;
                    arrayList8 = arrayList3;
                }
                e eVar6 = eVar2;
                SparseArray<b> sparseArray5 = sparseArray3;
                androidx.media3.common.g b11 = b(arrayList8);
                if (b11 != null) {
                    int size7 = sparseArray5.size();
                    int i58 = 0;
                    while (i58 < size7) {
                        SparseArray<b> sparseArray6 = sparseArray5;
                        b valueAt = sparseArray6.valueAt(i58);
                        j jVar6 = valueAt.f30350d.f30427a;
                        c cVar7 = valueAt.f30348b.f30411a;
                        int i59 = y.f11361a;
                        int i60 = cVar7.f30315a;
                        k[] kVarArr2 = jVar6.f30405k;
                        if (kVarArr2 == null) {
                            kVar = null;
                        } else {
                            kVar = kVarArr2[i60];
                        }
                        if (kVar != null) {
                            str = kVar.f30407b;
                        } else {
                            str = null;
                        }
                        androidx.media3.common.g a10 = b11.a(str);
                        androidx.media3.common.i iVar = valueAt.f30350d.f30427a.f30401f;
                        iVar.getClass();
                        i.a aVar = new i.a(iVar);
                        aVar.f3991n = a10;
                        valueAt.f30347a.c(new androidx.media3.common.i(aVar));
                        i58++;
                        sparseArray5 = sparseArray6;
                    }
                }
                SparseArray<b> sparseArray7 = sparseArray5;
                if (eVar5.f30340w != -9223372036854775807L) {
                    int size8 = sparseArray7.size();
                    for (int i61 = 0; i61 < size8; i61++) {
                        b valueAt2 = sparseArray7.valueAt(i61);
                        long j20 = eVar5.f30340w;
                        int i62 = valueAt2.f30352f;
                        while (true) {
                            l lVar3 = valueAt2.f30348b;
                            if (i62 < lVar3.f30415e && lVar3.f30418i[i62] <= j20) {
                                if (lVar3.f30419j[i62]) {
                                    valueAt2.f30354i = i62;
                                }
                                i62++;
                            }
                        }
                    }
                    eVar5.f30340w = -9223372036854775807L;
                }
                eVar3 = eVar4;
                eVar2 = eVar6;
            } else if (!arrayDeque.isEmpty()) {
                arrayDeque.peek().f30288d.add(pop);
            }
        }
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        SparseArray<b> sparseArray = this.f30323d;
        int size = sparseArray.size();
        for (int i10 = 0; i10 < size; i10++) {
            sparseArray.valueAt(i10).d();
        }
        this.f30332n.clear();
        this.f30339v = 0;
        this.f30340w = j11;
        this.f30331m.clear();
        this.f30334p = 0;
        this.f30337s = 0;
    }

    @Override // b3.n
    public final boolean g(b3.o oVar) {
        return t.J(oVar, true, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:190:0x01dc, code lost:
    
        if ((r12 & 31) != 6) goto L100;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:123:0x030f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0004 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:193:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x0791 A[SYNTHETIC] */
    @Override // b3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(b3.o oVar, c0 c0Var) {
        e eVar;
        b3.o oVar2;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        long j10;
        v vVar;
        int i10;
        f0.a aVar;
        j jVar;
        q qVar;
        int i11;
        int e10;
        boolean z14;
        boolean z15;
        boolean z16;
        int i12;
        int i13;
        boolean z17;
        long j11;
        long j12;
        long j13;
        String str;
        String str2;
        long Q;
        long w10;
        long j14;
        long j15;
        long z18;
        long z19;
        e eVar2 = this;
        b3.o oVar3 = oVar;
        while (true) {
            int i14 = eVar2.f30334p;
            ArrayDeque<a.C0422a> arrayDeque = eVar2.f30331m;
            SparseArray<b> sparseArray = eVar2.f30323d;
            if (i14 != 0) {
                ArrayDeque<a> arrayDeque2 = eVar2.f30332n;
                v vVar2 = eVar2.f30328j;
                if (i14 != 1) {
                    long j16 = Long.MAX_VALUE;
                    if (i14 != 2) {
                        b bVar = eVar2.f30343z;
                        if (bVar == null) {
                            int size = sparseArray.size();
                            b bVar2 = null;
                            for (int i15 = 0; i15 < size; i15++) {
                                b valueAt = sparseArray.valueAt(i15);
                                boolean z20 = valueAt.f30357l;
                                if (z20 || valueAt.f30352f != valueAt.f30350d.f30428b) {
                                    l lVar = valueAt.f30348b;
                                    if (!z20 || valueAt.h != lVar.f30414d) {
                                        if (!z20) {
                                            j12 = valueAt.f30350d.f30429c[valueAt.f30352f];
                                        } else {
                                            j12 = lVar.f30416f[valueAt.h];
                                        }
                                        if (j12 < j16) {
                                            bVar2 = valueAt;
                                            j16 = j12;
                                        }
                                    }
                                }
                            }
                            if (bVar2 == null) {
                                int position = (int) (eVar2.u - oVar.getPosition());
                                if (position >= 0) {
                                    oVar3.j(position);
                                    eVar2.f30334p = 0;
                                    eVar2.f30337s = 0;
                                    z16 = false;
                                    if (z16) {
                                        return 0;
                                    }
                                } else {
                                    throw ParserException.a("Offset to end of mdat was negative.", null);
                                }
                            } else {
                                if (!bVar2.f30357l) {
                                    j11 = bVar2.f30350d.f30429c[bVar2.f30352f];
                                } else {
                                    j11 = bVar2.f30348b.f30416f[bVar2.h];
                                }
                                int position2 = (int) (j11 - oVar.getPosition());
                                if (position2 < 0) {
                                    d2.k.f("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                    position2 = 0;
                                }
                                oVar3.j(position2);
                                eVar2.f30343z = bVar2;
                                bVar = bVar2;
                            }
                        }
                        if (eVar2.f30334p == 3) {
                            boolean z21 = bVar.f30357l;
                            l lVar2 = bVar.f30348b;
                            if (!z21) {
                                i12 = bVar.f30350d.f30430d[bVar.f30352f];
                            } else {
                                i12 = lVar2.h[bVar.f30352f];
                            }
                            eVar2.A = i12;
                            if (bVar.f30352f < bVar.f30354i) {
                                oVar3.j(i12);
                                k a10 = bVar.a();
                                if (a10 != null) {
                                    q qVar2 = lVar2.f30423n;
                                    int i16 = a10.f30409d;
                                    if (i16 != 0) {
                                        qVar2.H(i16);
                                    }
                                    int i17 = bVar.f30352f;
                                    if (lVar2.f30420k && lVar2.f30421l[i17]) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                    if (z17) {
                                        qVar2.H(qVar2.A() * 6);
                                    }
                                }
                                if (!bVar.b()) {
                                    eVar2.f30343z = null;
                                }
                                eVar2.f30334p = 3;
                                z16 = true;
                                if (z16) {
                                }
                            } else {
                                if (bVar.f30350d.f30427a.f30402g == 1) {
                                    eVar2.A = i12 - 8;
                                    oVar3.j(8);
                                }
                                if ("audio/ac4".equals(bVar.f30350d.f30427a.f30401f.f3973t)) {
                                    eVar2.B = bVar.c(eVar2.A, 7);
                                    int i18 = eVar2.A;
                                    q qVar3 = eVar2.f30327i;
                                    b3.c.a(i18, qVar3);
                                    bVar.f30347a.a(7, qVar3);
                                    eVar2.B += 7;
                                    i13 = 0;
                                } else {
                                    i13 = 0;
                                    eVar2.B = bVar.c(eVar2.A, 0);
                                }
                                eVar2.A += eVar2.B;
                                eVar2.f30334p = 4;
                                eVar2.C = i13;
                            }
                        }
                        m mVar = bVar.f30350d;
                        j jVar2 = mVar.f30427a;
                        f0 f0Var = bVar.f30347a;
                        boolean z22 = bVar.f30357l;
                        l lVar3 = bVar.f30348b;
                        if (!z22) {
                            j10 = mVar.f30432f[bVar.f30352f];
                        } else {
                            j10 = lVar3.f30418i[bVar.f30352f];
                        }
                        if (vVar2 != null) {
                            j10 = vVar2.a(j10);
                        }
                        int i19 = jVar2.f30404j;
                        if (i19 != 0) {
                            q qVar4 = eVar2.f30325f;
                            byte[] bArr = qVar4.f11343a;
                            bArr[0] = 0;
                            bArr[1] = 0;
                            bArr[2] = 0;
                            int i20 = i19 + 1;
                            int i21 = 4 - i19;
                            while (eVar2.B < eVar2.A) {
                                int i22 = eVar2.C;
                                v vVar3 = vVar2;
                                androidx.media3.common.i iVar = jVar2.f30401f;
                                if (i22 == 0) {
                                    oVar3.readFully(bArr, i21, i20);
                                    qVar4.G(0);
                                    int f10 = qVar4.f();
                                    jVar = jVar2;
                                    if (f10 >= 1) {
                                        eVar2.C = f10 - 1;
                                        q qVar5 = eVar2.f30324e;
                                        qVar5.G(0);
                                        f0Var.a(4, qVar5);
                                        f0Var.a(1, qVar4);
                                        if (eVar2.G.length > 0) {
                                            String str3 = iVar.f3973t;
                                            byte b9 = bArr[4];
                                            byte[] bArr2 = a0.f6390a;
                                            if ("video/avc".equals(str3)) {
                                                qVar = qVar4;
                                            } else {
                                                qVar = qVar4;
                                            }
                                            if (!"video/hevc".equals(str3) || ((b9 & 126) >> 1) != 39) {
                                                z15 = false;
                                                if (z15) {
                                                    z14 = true;
                                                    eVar2.D = z14;
                                                    eVar2.B += 5;
                                                    eVar2.A += i21;
                                                    i11 = i21;
                                                }
                                            }
                                            z15 = true;
                                            if (z15) {
                                            }
                                        } else {
                                            qVar = qVar4;
                                        }
                                        z14 = false;
                                        eVar2.D = z14;
                                        eVar2.B += 5;
                                        eVar2.A += i21;
                                        i11 = i21;
                                    } else {
                                        throw ParserException.a("Invalid NAL length", null);
                                    }
                                } else {
                                    jVar = jVar2;
                                    qVar = qVar4;
                                    if (eVar2.D) {
                                        q qVar6 = eVar2.f30326g;
                                        qVar6.D(i22);
                                        i11 = i21;
                                        oVar3.readFully(qVar6.f11343a, 0, eVar2.C);
                                        f0Var.a(eVar2.C, qVar6);
                                        e10 = eVar2.C;
                                        int e11 = a0.e(qVar6.f11343a, qVar6.f11345c);
                                        qVar6.G("video/hevc".equals(iVar.f3973t) ? 1 : 0);
                                        qVar6.F(e11);
                                        b3.f.a(j10, qVar6, eVar2.G);
                                    } else {
                                        i11 = i21;
                                        e10 = f0Var.e(oVar3, i22, false);
                                    }
                                    eVar2.B += e10;
                                    eVar2.C -= e10;
                                }
                                i21 = i11;
                                vVar2 = vVar3;
                                jVar2 = jVar;
                                qVar4 = qVar;
                            }
                            vVar = vVar2;
                        } else {
                            vVar = vVar2;
                            while (true) {
                                int i23 = eVar2.B;
                                int i24 = eVar2.A;
                                if (i23 >= i24) {
                                    break;
                                }
                                eVar2.B += f0Var.e(oVar3, i24 - i23, false);
                            }
                        }
                        if (!bVar.f30357l) {
                            i10 = bVar.f30350d.f30433g[bVar.f30352f];
                        } else if (lVar3.f30419j[bVar.f30352f]) {
                            i10 = 1;
                        } else {
                            i10 = 0;
                        }
                        if (bVar.a() != null) {
                            i10 |= 1073741824;
                        }
                        int i25 = i10;
                        k a11 = bVar.a();
                        if (a11 != null) {
                            aVar = a11.f30408c;
                        } else {
                            aVar = null;
                        }
                        f0Var.b(j10, i25, eVar2.A, 0, aVar);
                        while (!arrayDeque2.isEmpty()) {
                            a removeFirst = arrayDeque2.removeFirst();
                            eVar2.f30339v -= removeFirst.f30346c;
                            boolean z23 = removeFirst.f30345b;
                            long j17 = removeFirst.f30344a;
                            if (z23) {
                                j17 += j10;
                            }
                            v vVar4 = vVar;
                            if (vVar != null) {
                                j17 = vVar4.a(j17);
                            }
                            for (f0 f0Var2 : eVar2.F) {
                                f0Var2.b(j17, 1, removeFirst.f30346c, eVar2.f30339v, null);
                            }
                            vVar = vVar4;
                        }
                        if (!bVar.b()) {
                            eVar2.f30343z = null;
                        }
                        eVar2.f30334p = 3;
                        z16 = true;
                        if (z16) {
                        }
                    } else {
                        int size2 = sparseArray.size();
                        b bVar3 = null;
                        for (int i26 = 0; i26 < size2; i26++) {
                            l lVar4 = sparseArray.valueAt(i26).f30348b;
                            if (lVar4.f30424o) {
                                long j18 = lVar4.f30413c;
                                if (j18 < j16) {
                                    bVar3 = sparseArray.valueAt(i26);
                                    j16 = j18;
                                }
                            }
                        }
                        if (bVar3 == null) {
                            eVar2.f30334p = 3;
                        } else {
                            int position3 = (int) (j16 - oVar.getPosition());
                            if (position3 >= 0) {
                                oVar3.j(position3);
                                l lVar5 = bVar3.f30348b;
                                q qVar7 = lVar5.f30423n;
                                oVar3.readFully(qVar7.f11343a, 0, qVar7.f11345c);
                                qVar7.G(0);
                                lVar5.f30424o = false;
                            } else {
                                throw ParserException.a("Offset to encryption data was negative.", null);
                            }
                        }
                    }
                } else {
                    int i27 = ((int) eVar2.f30336r) - eVar2.f30337s;
                    q qVar8 = eVar2.f30338t;
                    if (qVar8 != null) {
                        oVar3.readFully(qVar8.f11343a, 8, i27);
                        int i28 = eVar2.f30335q;
                        a.b bVar4 = new a.b(i28, qVar8);
                        long position4 = oVar.getPosition();
                        if (!arrayDeque.isEmpty()) {
                            arrayDeque.peek().f30287c.add(bVar4);
                            eVar = eVar2;
                            oVar2 = oVar3;
                        } else {
                            if (i28 == 1936286840) {
                                qVar8.G(8);
                                int f11 = (qVar8.f() >> 24) & 255;
                                qVar8.H(4);
                                long w11 = qVar8.w();
                                if (f11 == 0) {
                                    z18 = qVar8.w();
                                    z19 = qVar8.w();
                                } else {
                                    z18 = qVar8.z();
                                    z19 = qVar8.z();
                                }
                                long j19 = z18;
                                long j20 = position4 + z19;
                                long Q2 = y.Q(j19, 1000000L, w11);
                                qVar8.H(2);
                                int A = qVar8.A();
                                int[] iArr = new int[A];
                                long[] jArr = new long[A];
                                long[] jArr2 = new long[A];
                                long[] jArr3 = new long[A];
                                long j21 = Q2;
                                int i29 = 0;
                                long j22 = j19;
                                while (i29 < A) {
                                    int f12 = qVar8.f();
                                    if ((f12 & Integer.MIN_VALUE) == 0) {
                                        long w12 = qVar8.w();
                                        iArr[i29] = f12 & a.e.API_PRIORITY_OTHER;
                                        jArr[i29] = j20;
                                        jArr3[i29] = j21;
                                        long j23 = j22 + w12;
                                        int i30 = A;
                                        long[] jArr4 = jArr3;
                                        long[] jArr5 = jArr2;
                                        long Q3 = y.Q(j23, 1000000L, w11);
                                        jArr5[i29] = Q3 - jArr4[i29];
                                        qVar8.H(4);
                                        j20 += iArr[i29];
                                        i29++;
                                        jArr2 = jArr5;
                                        jArr = jArr;
                                        jArr3 = jArr4;
                                        A = i30;
                                        j22 = j23;
                                        j21 = Q3;
                                    } else {
                                        throw ParserException.a("Unhandled indirect reference", null);
                                    }
                                }
                                Pair create = Pair.create(Long.valueOf(Q2), new b3.g(iArr, jArr, jArr2, jArr3));
                                eVar = this;
                                eVar.f30342y = ((Long) create.first).longValue();
                                eVar.E.l((d0) create.second);
                                eVar.H = true;
                            } else {
                                eVar = eVar2;
                                if (i28 == 1701671783 && eVar.F.length != 0) {
                                    qVar8.G(8);
                                    int f13 = (qVar8.f() >> 24) & 255;
                                    long j24 = -9223372036854775807L;
                                    if (f13 != 0) {
                                        if (f13 != 1) {
                                            androidx.activity.b.n("Skipping unsupported emsg version: ", f13, "FragmentedMp4Extractor");
                                        } else {
                                            long w13 = qVar8.w();
                                            j15 = y.Q(qVar8.z(), 1000000L, w13);
                                            long Q4 = y.Q(qVar8.w(), 1000L, w13);
                                            long w14 = qVar8.w();
                                            String p10 = qVar8.p();
                                            p10.getClass();
                                            String p11 = qVar8.p();
                                            p11.getClass();
                                            str = p10;
                                            str2 = p11;
                                            Q = Q4;
                                            w10 = w14;
                                            j14 = -9223372036854775807L;
                                        }
                                    } else {
                                        String p12 = qVar8.p();
                                        p12.getClass();
                                        String p13 = qVar8.p();
                                        p13.getClass();
                                        long w15 = qVar8.w();
                                        long Q5 = y.Q(qVar8.w(), 1000000L, w15);
                                        long j25 = eVar.f30342y;
                                        if (j25 != -9223372036854775807L) {
                                            j13 = j25 + Q5;
                                        } else {
                                            j13 = -9223372036854775807L;
                                        }
                                        str = p12;
                                        str2 = p13;
                                        Q = y.Q(qVar8.w(), 1000L, w15);
                                        w10 = qVar8.w();
                                        j14 = Q5;
                                        j15 = j13;
                                    }
                                    int i31 = qVar8.f11345c - qVar8.f11344b;
                                    byte[] bArr3 = new byte[i31];
                                    qVar8.d(bArr3, 0, i31);
                                    q qVar9 = new q(eVar.f30329k.b(new j3.a(str, str2, Q, w10, bArr3)));
                                    int i32 = qVar9.f11345c - qVar9.f11344b;
                                    f0[] f0VarArr = eVar.F;
                                    int length = f0VarArr.length;
                                    int i33 = 0;
                                    while (i33 < length) {
                                        f0 f0Var3 = f0VarArr[i33];
                                        qVar9.G(0);
                                        f0Var3.a(i32, qVar9);
                                        i33++;
                                        j24 = -9223372036854775807L;
                                    }
                                    if (j15 == j24) {
                                        arrayDeque2.addLast(new a(i32, j14, true));
                                        eVar.f30339v += i32;
                                    } else if (!arrayDeque2.isEmpty()) {
                                        arrayDeque2.addLast(new a(i32, j15, false));
                                        eVar.f30339v += i32;
                                    } else {
                                        if (vVar2 != null) {
                                            j15 = vVar2.a(j15);
                                        }
                                        for (f0 f0Var4 : eVar.F) {
                                            f0Var4.b(j15, 1, i32, 0, null);
                                        }
                                    }
                                }
                            }
                            oVar2 = oVar;
                        }
                    } else {
                        eVar = eVar2;
                        oVar2 = oVar3;
                        oVar2.j(i27);
                    }
                    eVar.e(oVar.getPosition());
                }
            } else {
                eVar = eVar2;
                oVar2 = oVar3;
                int i34 = eVar.f30337s;
                q qVar10 = eVar.f30330l;
                if (i34 == 0) {
                    z13 = false;
                    if (oVar2.c(qVar10.f11343a, 0, 8, true)) {
                        eVar.f30337s = 8;
                        qVar10.G(0);
                        eVar.f30336r = qVar10.w();
                        eVar.f30335q = qVar10.f();
                    }
                    if (!z13) {
                        return -1;
                    }
                }
                long j26 = eVar.f30336r;
                if (j26 == 1) {
                    oVar2.readFully(qVar10.f11343a, 8, 8);
                    eVar.f30337s += 8;
                    eVar.f30336r = qVar10.z();
                } else if (j26 == 0) {
                    long length2 = oVar.getLength();
                    if (length2 == -1 && !arrayDeque.isEmpty()) {
                        length2 = arrayDeque.peek().f30286b;
                    }
                    if (length2 != -1) {
                        eVar.f30336r = (length2 - oVar.getPosition()) + eVar.f30337s;
                    }
                }
                if (eVar.f30336r >= eVar.f30337s) {
                    long position5 = oVar.getPosition() - eVar.f30337s;
                    int i35 = eVar.f30335q;
                    if ((i35 == 1836019558 || i35 == 1835295092) && !eVar.H) {
                        eVar.E.l(new d0.b(eVar.f30341x, position5));
                        eVar.H = true;
                    }
                    if (eVar.f30335q == 1836019558) {
                        int size3 = sparseArray.size();
                        for (int i36 = 0; i36 < size3; i36++) {
                            l lVar6 = sparseArray.valueAt(i36).f30348b;
                            lVar6.getClass();
                            lVar6.f30413c = position5;
                            lVar6.f30412b = position5;
                        }
                    }
                    int i37 = eVar.f30335q;
                    if (i37 == 1835295092) {
                        eVar.f30343z = null;
                        eVar.u = position5 + eVar.f30336r;
                        eVar.f30334p = 2;
                        z13 = true;
                    } else {
                        if (i37 != 1836019574 && i37 != 1953653099 && i37 != 1835297121 && i37 != 1835626086 && i37 != 1937007212 && i37 != 1836019558 && i37 != 1953653094 && i37 != 1836475768 && i37 != 1701082227) {
                            z10 = false;
                        } else {
                            z10 = true;
                        }
                        if (z10) {
                            long position6 = (oVar.getPosition() + eVar.f30336r) - 8;
                            arrayDeque.push(new a.C0422a(eVar.f30335q, position6));
                            if (eVar.f30336r == eVar.f30337s) {
                                eVar.e(position6);
                            } else {
                                eVar.f30334p = 0;
                                eVar.f30337s = 0;
                            }
                            z12 = true;
                        } else {
                            if (i37 != 1751411826 && i37 != 1835296868 && i37 != 1836476516 && i37 != 1936286840 && i37 != 1937011556 && i37 != 1937011827 && i37 != 1668576371 && i37 != 1937011555 && i37 != 1937011578 && i37 != 1937013298 && i37 != 1937007471 && i37 != 1668232756 && i37 != 1937011571 && i37 != 1952867444 && i37 != 1952868452 && i37 != 1953196132 && i37 != 1953654136 && i37 != 1953658222 && i37 != 1886614376 && i37 != 1935763834 && i37 != 1935763823 && i37 != 1936027235 && i37 != 1970628964 && i37 != 1935828848 && i37 != 1936158820 && i37 != 1701606260 && i37 != 1835362404 && i37 != 1701671783) {
                                z11 = false;
                            } else {
                                z11 = true;
                            }
                            if (z11) {
                                if (eVar.f30337s == 8) {
                                    if (eVar.f30336r <= 2147483647L) {
                                        q qVar11 = new q((int) eVar.f30336r);
                                        System.arraycopy(qVar10.f11343a, 0, qVar11.f11343a, 0, 8);
                                        eVar.f30338t = qVar11;
                                        z12 = true;
                                        eVar.f30334p = 1;
                                    } else {
                                        throw ParserException.c("Leaf atom with length > 2147483647 (unsupported).");
                                    }
                                } else {
                                    throw ParserException.c("Leaf atom defines extended atom size (unsupported).");
                                }
                            } else if (eVar.f30336r <= 2147483647L) {
                                eVar.f30338t = null;
                                z12 = true;
                                eVar.f30334p = 1;
                            } else {
                                throw ParserException.c("Skipping atom with length > 2147483647 (unsupported).");
                            }
                        }
                        z13 = z12;
                    }
                    if (!z13) {
                    }
                } else {
                    throw ParserException.c("Atom size less than header length (unsupported).");
                }
            }
            oVar3 = oVar2;
            eVar2 = eVar;
        }
    }

    public e(int i10, v vVar, j jVar, List<androidx.media3.common.i> list) {
        this(i10, vVar, jVar, list, null);
    }

    public e(int i10, v vVar, j jVar, List<androidx.media3.common.i> list, f0 f0Var) {
        this.f30320a = i10;
        this.f30328j = vVar;
        this.f30321b = jVar;
        this.f30322c = Collections.unmodifiableList(list);
        this.f30333o = f0Var;
        this.f30329k = new o(1);
        this.f30330l = new q(16);
        this.f30324e = new q(a0.f6390a);
        this.f30325f = new q(5);
        this.f30326g = new q();
        byte[] bArr = new byte[16];
        this.h = bArr;
        this.f30327i = new q(bArr);
        this.f30331m = new ArrayDeque<>();
        this.f30332n = new ArrayDeque<>();
        this.f30323d = new SparseArray<>();
        this.f30341x = -9223372036854775807L;
        this.f30340w = -9223372036854775807L;
        this.f30342y = -9223372036854775807L;
        this.E = p.f6524j;
        this.F = new f0[0];
        this.G = new f0[0];
    }

    @Override // b3.n
    public final void a() {
    }
}
