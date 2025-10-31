package d4;

import android.util.SparseArray;
import androidx.media3.common.i;
import b3.a0;
import b3.f0;
import d4.d0;
import java.util.ArrayList;
import java.util.Arrays;

/* compiled from: H264Reader.java */
/* loaded from: classes.dex */
public final class m implements j {

    /* renamed from: a, reason: collision with root package name */
    public final z f11586a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f11587b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f11588c;

    /* renamed from: g, reason: collision with root package name */
    public long f11592g;

    /* renamed from: i, reason: collision with root package name */
    public String f11593i;

    /* renamed from: j, reason: collision with root package name */
    public f0 f11594j;

    /* renamed from: k, reason: collision with root package name */
    public a f11595k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f11596l;

    /* renamed from: n, reason: collision with root package name */
    public boolean f11598n;
    public final boolean[] h = new boolean[3];

    /* renamed from: d, reason: collision with root package name */
    public final r f11589d = new r(7);

    /* renamed from: e, reason: collision with root package name */
    public final r f11590e = new r(8);

    /* renamed from: f, reason: collision with root package name */
    public final r f11591f = new r(6);

    /* renamed from: m, reason: collision with root package name */
    public long f11597m = -9223372036854775807L;

    /* renamed from: o, reason: collision with root package name */
    public final d2.q f11599o = new d2.q();

    /* compiled from: H264Reader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final f0 f11600a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f11601b;

        /* renamed from: c, reason: collision with root package name */
        public final boolean f11602c;

        /* renamed from: f, reason: collision with root package name */
        public final b3.b0 f11605f;

        /* renamed from: g, reason: collision with root package name */
        public byte[] f11606g;
        public int h;

        /* renamed from: i, reason: collision with root package name */
        public int f11607i;

        /* renamed from: j, reason: collision with root package name */
        public long f11608j;

        /* renamed from: l, reason: collision with root package name */
        public long f11610l;

        /* renamed from: p, reason: collision with root package name */
        public long f11614p;

        /* renamed from: q, reason: collision with root package name */
        public long f11615q;

        /* renamed from: r, reason: collision with root package name */
        public boolean f11616r;

        /* renamed from: d, reason: collision with root package name */
        public final SparseArray<a0.c> f11603d = new SparseArray<>();

        /* renamed from: e, reason: collision with root package name */
        public final SparseArray<a0.b> f11604e = new SparseArray<>();

        /* renamed from: m, reason: collision with root package name */
        public C0157a f11611m = new C0157a();

        /* renamed from: n, reason: collision with root package name */
        public C0157a f11612n = new C0157a();

        /* renamed from: k, reason: collision with root package name */
        public boolean f11609k = false;

        /* renamed from: o, reason: collision with root package name */
        public boolean f11613o = false;

        /* compiled from: H264Reader.java */
        /* renamed from: d4.m$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class C0157a {

            /* renamed from: a, reason: collision with root package name */
            public boolean f11617a;

            /* renamed from: b, reason: collision with root package name */
            public boolean f11618b;

            /* renamed from: c, reason: collision with root package name */
            public a0.c f11619c;

            /* renamed from: d, reason: collision with root package name */
            public int f11620d;

            /* renamed from: e, reason: collision with root package name */
            public int f11621e;

            /* renamed from: f, reason: collision with root package name */
            public int f11622f;

            /* renamed from: g, reason: collision with root package name */
            public int f11623g;
            public boolean h;

            /* renamed from: i, reason: collision with root package name */
            public boolean f11624i;

            /* renamed from: j, reason: collision with root package name */
            public boolean f11625j;

            /* renamed from: k, reason: collision with root package name */
            public boolean f11626k;

            /* renamed from: l, reason: collision with root package name */
            public int f11627l;

            /* renamed from: m, reason: collision with root package name */
            public int f11628m;

            /* renamed from: n, reason: collision with root package name */
            public int f11629n;

            /* renamed from: o, reason: collision with root package name */
            public int f11630o;

            /* renamed from: p, reason: collision with root package name */
            public int f11631p;
        }

        public a(f0 f0Var, boolean z10, boolean z11) {
            this.f11600a = f0Var;
            this.f11601b = z10;
            this.f11602c = z11;
            byte[] bArr = new byte[128];
            this.f11606g = bArr;
            this.f11605f = new b3.b0(bArr, 0, 0);
            C0157a c0157a = this.f11612n;
            c0157a.f11618b = false;
            c0157a.f11617a = false;
        }
    }

    public m(z zVar, boolean z10, boolean z11) {
        this.f11586a = zVar;
        this.f11587b = z10;
        this.f11588c = z11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x01e0, code lost:
    
        if (r6.f11629n != r7.f11629n) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x01f1, code lost:
    
        if (r6.f11631p != r7.f11631p) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01ff, code lost:
    
        if (r6.f11627l != r7.f11627l) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0205, code lost:
    
        if (r6 == false) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0298, code lost:
    
        if (r5 != 1) goto L126;
     */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:101:0x029b  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x025f A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x026d  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0297  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02a0  */
    @Override // d4.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(d2.q qVar) {
        int i10;
        int i11;
        int i12;
        byte[] bArr;
        int i13;
        int i14;
        r rVar;
        a aVar;
        boolean z10;
        long j10;
        int i15;
        boolean z11;
        boolean z12;
        int i16;
        a aVar2;
        int i17;
        int i18;
        boolean z13;
        int i19;
        int i20;
        ac.g.j(this.f11594j);
        int i21 = d2.y.f11361a;
        int i22 = qVar.f11344b;
        int i23 = qVar.f11345c;
        byte[] bArr2 = qVar.f11343a;
        int i24 = i23 - i22;
        this.f11592g += i24;
        this.f11594j.a(i24, qVar);
        while (true) {
            int b9 = b3.a0.b(bArr2, i22, i23, this.h);
            if (b9 == i23) {
                b(bArr2, i22, i23);
                return;
            }
            int i25 = b9 + 3;
            int i26 = bArr2[i25] & 31;
            int i27 = b9 - i22;
            if (i27 > 0) {
                b(bArr2, i22, b9);
            }
            int i28 = i23 - b9;
            long j11 = this.f11592g - i28;
            if (i27 < 0) {
                i10 = -i27;
            } else {
                i10 = 0;
            }
            long j12 = this.f11597m;
            boolean z14 = this.f11596l;
            r rVar2 = this.f11590e;
            r rVar3 = this.f11589d;
            if (!z14 || this.f11595k.f11602c) {
                rVar3.b(i10);
                rVar2.b(i10);
                if (!this.f11596l) {
                    if (rVar3.f11695c && rVar2.f11695c) {
                        ArrayList arrayList = new ArrayList();
                        arrayList.add(Arrays.copyOf(rVar3.f11696d, rVar3.f11697e));
                        arrayList.add(Arrays.copyOf(rVar2.f11696d, rVar2.f11697e));
                        i12 = i23;
                        a0.c d5 = b3.a0.d(rVar3.f11696d, 3, rVar3.f11697e);
                        bArr = bArr2;
                        i13 = i25;
                        b3.b0 b0Var = new b3.b0(rVar2.f11696d, 4, rVar2.f11697e);
                        int h = b0Var.h();
                        int h10 = b0Var.h();
                        b0Var.k();
                        a0.b bVar = new a0.b(h, h10, b0Var.f());
                        i14 = i26;
                        String i29 = aj.t.i(d5.f6407a, d5.f6408b, d5.f6409c);
                        f0 f0Var = this.f11594j;
                        i.a aVar3 = new i.a();
                        i11 = i28;
                        aVar3.f3979a = this.f11593i;
                        aVar3.f3988k = "video/avc";
                        aVar3.h = i29;
                        aVar3.f3993p = d5.f6411e;
                        aVar3.f3994q = d5.f6412f;
                        aVar3.f3997t = d5.f6413g;
                        aVar3.f3990m = arrayList;
                        f0Var.c(new androidx.media3.common.i(aVar3));
                        this.f11596l = true;
                        this.f11595k.f11603d.append(d5.f6410d, d5);
                        this.f11595k.f11604e.append(h, bVar);
                        rVar3.c();
                        rVar2.c();
                    }
                } else {
                    i11 = i28;
                    i12 = i23;
                    bArr = bArr2;
                    i13 = i25;
                    i14 = i26;
                    if (rVar3.f11695c) {
                        a0.c d10 = b3.a0.d(rVar3.f11696d, 3, rVar3.f11697e);
                        this.f11595k.f11603d.append(d10.f6410d, d10);
                        rVar3.c();
                    } else if (rVar2.f11695c) {
                        b3.b0 b0Var2 = new b3.b0(rVar2.f11696d, 4, rVar2.f11697e);
                        int h11 = b0Var2.h();
                        int h12 = b0Var2.h();
                        b0Var2.k();
                        this.f11595k.f11604e.append(h11, new a0.b(h11, h12, b0Var2.f()));
                        rVar2.c();
                    }
                }
                rVar = this.f11591f;
                if (rVar.b(i10)) {
                    int e10 = b3.a0.e(rVar.f11696d, rVar.f11697e);
                    byte[] bArr3 = rVar.f11696d;
                    d2.q qVar2 = this.f11599o;
                    qVar2.E(bArr3, e10);
                    qVar2.G(4);
                    b3.f.a(j12, qVar2, this.f11586a.f11745b);
                }
                aVar = this.f11595k;
                z10 = this.f11596l;
                boolean z15 = this.f11598n;
                if (aVar.f11607i != 9) {
                    if (aVar.f11602c) {
                        a.C0157a c0157a = aVar.f11612n;
                        a.C0157a c0157a2 = aVar.f11611m;
                        if (c0157a.f11617a) {
                            if (c0157a2.f11617a) {
                                a0.c cVar = c0157a.f11619c;
                                ac.g.j(cVar);
                                a0.c cVar2 = c0157a2.f11619c;
                                ac.g.j(cVar2);
                                if (c0157a.f11622f == c0157a2.f11622f && c0157a.f11623g == c0157a2.f11623g && c0157a.h == c0157a2.h && ((!c0157a.f11624i || !c0157a2.f11624i || c0157a.f11625j == c0157a2.f11625j) && ((i19 = c0157a.f11620d) == (i20 = c0157a2.f11620d) || (i19 != 0 && i20 != 0)))) {
                                    int i30 = cVar2.f6416k;
                                    int i31 = cVar.f6416k;
                                    if (i31 == 0) {
                                        if (i30 == 0) {
                                            if (c0157a.f11628m == c0157a2.f11628m) {
                                            }
                                        }
                                    }
                                    if (i31 == 1) {
                                        if (i30 == 1) {
                                            if (c0157a.f11630o == c0157a2.f11630o) {
                                            }
                                        }
                                    }
                                    boolean z16 = c0157a.f11626k;
                                    if (z16 == c0157a2.f11626k) {
                                        if (z16) {
                                        }
                                    }
                                }
                            }
                            z13 = true;
                        }
                        z13 = false;
                    }
                    if (aVar.f11601b) {
                        a.C0157a c0157a3 = aVar.f11612n;
                        if (c0157a3.f11618b && ((i18 = c0157a3.f11621e) == 7 || i18 == 2)) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                    }
                    boolean z17 = aVar.f11616r;
                    i15 = aVar.f11607i;
                    if (i15 == 5 && (!z15 || i15 != 1)) {
                        z11 = false;
                    } else {
                        z11 = true;
                    }
                    z12 = z17 | z11;
                    aVar.f11616r = z12;
                    if (z12) {
                        this.f11598n = false;
                    }
                    long j13 = this.f11597m;
                    if (!this.f11596l && !this.f11595k.f11602c) {
                        i16 = i14;
                    } else {
                        i16 = i14;
                        rVar3.d(i16);
                        rVar2.d(i16);
                    }
                    rVar.d(i16);
                    aVar2 = this.f11595k;
                    aVar2.f11607i = i16;
                    aVar2.f11610l = j13;
                    aVar2.f11608j = j11;
                    if (aVar2.f11601b) {
                        i17 = 1;
                    } else {
                        i17 = 1;
                    }
                    if (aVar2.f11602c) {
                        if (i16 != 5 && i16 != i17 && i16 != 2) {
                        }
                        a.C0157a c0157a4 = aVar2.f11611m;
                        aVar2.f11611m = aVar2.f11612n;
                        aVar2.f11612n = c0157a4;
                        c0157a4.f11618b = false;
                        c0157a4.f11617a = false;
                        aVar2.h = 0;
                        aVar2.f11609k = true;
                    }
                    i23 = i12;
                    bArr2 = bArr;
                    i22 = i13;
                }
                if (z10 && aVar.f11613o) {
                    long j14 = aVar.f11608j;
                    int i32 = i11 + ((int) (j11 - j14));
                    j10 = aVar.f11615q;
                    if (j10 != -9223372036854775807L) {
                        aVar.f11600a.b(j10, aVar.f11616r ? 1 : 0, (int) (j14 - aVar.f11614p), i32, null);
                    }
                }
                aVar.f11614p = aVar.f11608j;
                aVar.f11615q = aVar.f11610l;
                aVar.f11616r = false;
                aVar.f11613o = true;
                if (aVar.f11601b) {
                }
                boolean z172 = aVar.f11616r;
                i15 = aVar.f11607i;
                if (i15 == 5) {
                }
                z11 = true;
                z12 = z172 | z11;
                aVar.f11616r = z12;
                if (z12) {
                }
                long j132 = this.f11597m;
                if (!this.f11596l) {
                }
                i16 = i14;
                rVar3.d(i16);
                rVar2.d(i16);
                rVar.d(i16);
                aVar2 = this.f11595k;
                aVar2.f11607i = i16;
                aVar2.f11610l = j132;
                aVar2.f11608j = j11;
                if (aVar2.f11601b) {
                }
                if (aVar2.f11602c) {
                }
                i23 = i12;
                bArr2 = bArr;
                i22 = i13;
            }
            i11 = i28;
            i12 = i23;
            bArr = bArr2;
            i13 = i25;
            i14 = i26;
            rVar = this.f11591f;
            if (rVar.b(i10)) {
            }
            aVar = this.f11595k;
            z10 = this.f11596l;
            boolean z152 = this.f11598n;
            if (aVar.f11607i != 9) {
            }
            if (z10) {
                long j142 = aVar.f11608j;
                int i322 = i11 + ((int) (j11 - j142));
                j10 = aVar.f11615q;
                if (j10 != -9223372036854775807L) {
                }
            }
            aVar.f11614p = aVar.f11608j;
            aVar.f11615q = aVar.f11610l;
            aVar.f11616r = false;
            aVar.f11613o = true;
            if (aVar.f11601b) {
            }
            boolean z1722 = aVar.f11616r;
            i15 = aVar.f11607i;
            if (i15 == 5) {
            }
            z11 = true;
            z12 = z1722 | z11;
            aVar.f11616r = z12;
            if (z12) {
            }
            long j1322 = this.f11597m;
            if (!this.f11596l) {
            }
            i16 = i14;
            rVar3.d(i16);
            rVar2.d(i16);
            rVar.d(i16);
            aVar2 = this.f11595k;
            aVar2.f11607i = i16;
            aVar2.f11610l = j1322;
            aVar2.f11608j = j11;
            if (aVar2.f11601b) {
            }
            if (aVar2.f11602c) {
            }
            i23 = i12;
            bArr2 = bArr;
            i22 = i13;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(byte[] bArr, int i10, int i11) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        if (!this.f11596l || this.f11595k.f11602c) {
            this.f11589d.a(bArr, i10, i11);
            this.f11590e.a(bArr, i10, i11);
        }
        this.f11591f.a(bArr, i10, i11);
        a aVar = this.f11595k;
        if (aVar.f11609k) {
            int i20 = i11 - i10;
            byte[] bArr2 = aVar.f11606g;
            int length = bArr2.length;
            int i21 = aVar.h + i20;
            if (length < i21) {
                aVar.f11606g = Arrays.copyOf(bArr2, i21 * 2);
            }
            System.arraycopy(bArr, i10, aVar.f11606g, aVar.h, i20);
            int i22 = aVar.h + i20;
            aVar.h = i22;
            byte[] bArr3 = aVar.f11606g;
            b3.b0 b0Var = aVar.f11605f;
            b0Var.f6428d = bArr3;
            b0Var.f6426b = 0;
            b0Var.f6425a = i22;
            b0Var.f6427c = 0;
            b0Var.a();
            if (b0Var.b(8)) {
                b0Var.k();
                int g4 = b0Var.g(2);
                b0Var.l(5);
                if (b0Var.c()) {
                    b0Var.h();
                    if (b0Var.c()) {
                        int h = b0Var.h();
                        if (!aVar.f11602c) {
                            aVar.f11609k = false;
                            a.C0157a c0157a = aVar.f11612n;
                            c0157a.f11621e = h;
                            c0157a.f11618b = true;
                            return;
                        }
                        if (b0Var.c()) {
                            int h10 = b0Var.h();
                            SparseArray<a0.b> sparseArray = aVar.f11604e;
                            if (sparseArray.indexOfKey(h10) < 0) {
                                aVar.f11609k = false;
                                return;
                            }
                            a0.b bVar = sparseArray.get(h10);
                            a0.c cVar = aVar.f11603d.get(bVar.f6405a);
                            if (cVar.h) {
                                if (b0Var.b(2)) {
                                    b0Var.l(2);
                                } else {
                                    return;
                                }
                            }
                            int i23 = cVar.f6415j;
                            if (b0Var.b(i23)) {
                                int g10 = b0Var.g(i23);
                                if (!cVar.f6414i) {
                                    if (b0Var.b(1)) {
                                        z10 = b0Var.f();
                                        if (z10) {
                                            if (b0Var.b(1)) {
                                                z11 = b0Var.f();
                                                z12 = true;
                                                if (aVar.f11607i != 5) {
                                                    z13 = true;
                                                } else {
                                                    z13 = false;
                                                }
                                                if (!z13) {
                                                    if (b0Var.c()) {
                                                        i12 = b0Var.h();
                                                    } else {
                                                        return;
                                                    }
                                                } else {
                                                    i12 = 0;
                                                }
                                                boolean z14 = bVar.f6406b;
                                                i13 = cVar.f6416k;
                                                if (i13 != 0) {
                                                    int i24 = cVar.f6417l;
                                                    if (b0Var.b(i24)) {
                                                        i16 = b0Var.g(i24);
                                                        if (z14 && !z10) {
                                                            if (b0Var.c()) {
                                                                i19 = b0Var.i();
                                                            } else {
                                                                return;
                                                            }
                                                        } else {
                                                            i19 = 0;
                                                        }
                                                        i18 = i19;
                                                        i15 = 0;
                                                        i17 = 0;
                                                    } else {
                                                        return;
                                                    }
                                                } else {
                                                    if (i13 == 1 && !cVar.f6418m) {
                                                        if (b0Var.c()) {
                                                            i14 = b0Var.i();
                                                            if (z14 && !z10) {
                                                                if (b0Var.c()) {
                                                                    i17 = b0Var.i();
                                                                    i18 = 0;
                                                                    i15 = i14;
                                                                    i16 = 0;
                                                                } else {
                                                                    return;
                                                                }
                                                            }
                                                        } else {
                                                            return;
                                                        }
                                                    } else {
                                                        i14 = 0;
                                                    }
                                                    i15 = i14;
                                                    i16 = 0;
                                                    i17 = 0;
                                                    i18 = 0;
                                                }
                                                a.C0157a c0157a2 = aVar.f11612n;
                                                c0157a2.f11619c = cVar;
                                                c0157a2.f11620d = g4;
                                                c0157a2.f11621e = h;
                                                c0157a2.f11622f = g10;
                                                c0157a2.f11623g = h10;
                                                c0157a2.h = z10;
                                                c0157a2.f11624i = z12;
                                                c0157a2.f11625j = z11;
                                                c0157a2.f11626k = z13;
                                                c0157a2.f11627l = i12;
                                                c0157a2.f11628m = i16;
                                                c0157a2.f11629n = i18;
                                                c0157a2.f11630o = i15;
                                                c0157a2.f11631p = i17;
                                                c0157a2.f11617a = true;
                                                c0157a2.f11618b = true;
                                                aVar.f11609k = false;
                                            }
                                            return;
                                        }
                                    } else {
                                        return;
                                    }
                                } else {
                                    z10 = false;
                                }
                                z11 = false;
                                z12 = false;
                                if (aVar.f11607i != 5) {
                                }
                                if (!z13) {
                                }
                                boolean z142 = bVar.f6406b;
                                i13 = cVar.f6416k;
                                if (i13 != 0) {
                                }
                                a.C0157a c0157a22 = aVar.f11612n;
                                c0157a22.f11619c = cVar;
                                c0157a22.f11620d = g4;
                                c0157a22.f11621e = h;
                                c0157a22.f11622f = g10;
                                c0157a22.f11623g = h10;
                                c0157a22.h = z10;
                                c0157a22.f11624i = z12;
                                c0157a22.f11625j = z11;
                                c0157a22.f11626k = z13;
                                c0157a22.f11627l = i12;
                                c0157a22.f11628m = i16;
                                c0157a22.f11629n = i18;
                                c0157a22.f11630o = i15;
                                c0157a22.f11631p = i17;
                                c0157a22.f11617a = true;
                                c0157a22.f11618b = true;
                                aVar.f11609k = false;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // d4.j
    public final void c() {
        this.f11592g = 0L;
        this.f11598n = false;
        this.f11597m = -9223372036854775807L;
        b3.a0.a(this.h);
        this.f11589d.c();
        this.f11590e.c();
        this.f11591f.c();
        a aVar = this.f11595k;
        if (aVar != null) {
            aVar.f11609k = false;
            aVar.f11613o = false;
            a.C0157a c0157a = aVar.f11612n;
            c0157a.f11618b = false;
            c0157a.f11617a = false;
        }
    }

    @Override // d4.j
    public final void e(b3.p pVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.f11593i = dVar.f11489e;
        dVar.b();
        f0 t7 = pVar.t(dVar.f11488d, 2);
        this.f11594j = t7;
        this.f11595k = new a(t7, this.f11587b, this.f11588c);
        this.f11586a.a(pVar, dVar);
    }

    @Override // d4.j
    public final void f(int i10, long j10) {
        boolean z10;
        if (j10 != -9223372036854775807L) {
            this.f11597m = j10;
        }
        boolean z11 = this.f11598n;
        if ((i10 & 2) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        this.f11598n = z10 | z11;
    }

    @Override // d4.j
    public final void d() {
    }
}
