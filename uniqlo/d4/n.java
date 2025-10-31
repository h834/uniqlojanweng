package d4;

import androidx.media3.common.i;
import b3.a0;
import b3.f0;
import d4.d0;
import java.util.Collections;

/* compiled from: H265Reader.java */
/* loaded from: classes.dex */
public final class n implements j {

    /* renamed from: a, reason: collision with root package name */
    public final z f11632a;

    /* renamed from: b, reason: collision with root package name */
    public String f11633b;

    /* renamed from: c, reason: collision with root package name */
    public f0 f11634c;

    /* renamed from: d, reason: collision with root package name */
    public a f11635d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f11636e;

    /* renamed from: l, reason: collision with root package name */
    public long f11642l;

    /* renamed from: f, reason: collision with root package name */
    public final boolean[] f11637f = new boolean[3];

    /* renamed from: g, reason: collision with root package name */
    public final r f11638g = new r(32);
    public final r h = new r(33);

    /* renamed from: i, reason: collision with root package name */
    public final r f11639i = new r(34);

    /* renamed from: j, reason: collision with root package name */
    public final r f11640j = new r(39);

    /* renamed from: k, reason: collision with root package name */
    public final r f11641k = new r(40);

    /* renamed from: m, reason: collision with root package name */
    public long f11643m = -9223372036854775807L;

    /* renamed from: n, reason: collision with root package name */
    public final d2.q f11644n = new d2.q();

    /* compiled from: H265Reader.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final f0 f11645a;

        /* renamed from: b, reason: collision with root package name */
        public long f11646b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f11647c;

        /* renamed from: d, reason: collision with root package name */
        public int f11648d;

        /* renamed from: e, reason: collision with root package name */
        public long f11649e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f11650f;

        /* renamed from: g, reason: collision with root package name */
        public boolean f11651g;
        public boolean h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f11652i;

        /* renamed from: j, reason: collision with root package name */
        public boolean f11653j;

        /* renamed from: k, reason: collision with root package name */
        public long f11654k;

        /* renamed from: l, reason: collision with root package name */
        public long f11655l;

        /* renamed from: m, reason: collision with root package name */
        public boolean f11656m;

        public a(f0 f0Var) {
            this.f11645a = f0Var;
        }
    }

    public n(z zVar) {
        this.f11632a = zVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0229  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0238 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x020a  */
    @Override // d4.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(d2.q qVar) {
        int i10;
        int i11;
        byte[] bArr;
        int i12;
        int i13;
        boolean z10;
        r rVar;
        r rVar2;
        r rVar3;
        int i14;
        int i15;
        boolean b9;
        r rVar4;
        int i16;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        d2.q qVar2 = qVar;
        ac.g.j(this.f11634c);
        int i17 = d2.y.f11361a;
        while (true) {
            int i18 = qVar2.f11345c;
            int i19 = qVar2.f11344b;
            int i20 = i18 - i19;
            if (i20 > 0) {
                byte[] bArr2 = qVar2.f11343a;
                this.f11642l += i20;
                this.f11634c.a(i20, qVar2);
                while (i19 < i18) {
                    int b10 = b3.a0.b(bArr2, i19, i18, this.f11637f);
                    if (b10 == i18) {
                        b(bArr2, i19, i18);
                        return;
                    }
                    int i21 = b10 + 3;
                    int i22 = (bArr2[i21] & 126) >> 1;
                    int i23 = b10 - i19;
                    if (i23 > 0) {
                        b(bArr2, i19, b10);
                    }
                    int i24 = i18 - b10;
                    long j10 = this.f11642l - i24;
                    if (i23 < 0) {
                        i10 = -i23;
                    } else {
                        i10 = 0;
                    }
                    long j11 = this.f11643m;
                    a aVar = this.f11635d;
                    boolean z17 = this.f11636e;
                    if (aVar.f11653j && aVar.f11651g) {
                        aVar.f11656m = aVar.f11647c;
                        aVar.f11653j = false;
                    } else if (aVar.h || aVar.f11651g) {
                        if (z17 && aVar.f11652i) {
                            i13 = i24;
                            long j12 = aVar.f11646b;
                            i11 = i18;
                            int i25 = ((int) (j10 - j12)) + i13;
                            long j13 = aVar.f11655l;
                            if (j13 == -9223372036854775807L) {
                                bArr = bArr2;
                                i12 = i21;
                            } else {
                                bArr = bArr2;
                                i12 = i21;
                                aVar.f11645a.b(j13, aVar.f11656m ? 1 : 0, (int) (j12 - aVar.f11654k), i25, null);
                            }
                        } else {
                            i11 = i18;
                            bArr = bArr2;
                            i12 = i21;
                            i13 = i24;
                        }
                        aVar.f11654k = aVar.f11646b;
                        aVar.f11655l = aVar.f11649e;
                        aVar.f11656m = aVar.f11647c;
                        aVar.f11652i = true;
                        z10 = this.f11636e;
                        r rVar5 = this.f11639i;
                        r rVar6 = this.h;
                        r rVar7 = this.f11638g;
                        if (!z10) {
                            rVar7.b(i10);
                            rVar6.b(i10);
                            rVar5.b(i10);
                            if (rVar7.f11695c && rVar6.f11695c && rVar5.f11695c) {
                                f0 f0Var = this.f11634c;
                                String str = this.f11633b;
                                int i26 = rVar7.f11697e;
                                byte[] bArr3 = new byte[rVar6.f11697e + i26 + rVar5.f11697e];
                                i15 = i13;
                                System.arraycopy(rVar7.f11696d, 0, bArr3, 0, i26);
                                i14 = i22;
                                System.arraycopy(rVar6.f11696d, 0, bArr3, rVar7.f11697e, rVar6.f11697e);
                                System.arraycopy(rVar5.f11696d, 0, bArr3, rVar7.f11697e + rVar6.f11697e, rVar5.f11697e);
                                a0.a c10 = b3.a0.c(rVar6.f11696d, 3, rVar6.f11697e);
                                rVar = rVar5;
                                rVar2 = rVar6;
                                rVar3 = rVar7;
                                String j14 = aj.t.j(c10.f6394a, c10.f6395b, c10.f6396c, c10.f6397d, c10.f6398e, c10.f6399f);
                                i.a aVar2 = new i.a();
                                aVar2.f3979a = str;
                                aVar2.f3988k = "video/hevc";
                                aVar2.h = j14;
                                aVar2.f3993p = c10.f6400g;
                                aVar2.f3994q = c10.h;
                                aVar2.f3997t = c10.f6401i;
                                aVar2.f3990m = Collections.singletonList(bArr3);
                                f0Var.c(new androidx.media3.common.i(aVar2));
                                this.f11636e = true;
                                r rVar8 = this.f11640j;
                                b9 = rVar8.b(i10);
                                z zVar = this.f11632a;
                                d2.q qVar3 = this.f11644n;
                                if (b9) {
                                    qVar3.E(rVar8.f11696d, b3.a0.e(rVar8.f11696d, rVar8.f11697e));
                                    qVar3.H(5);
                                    b3.f.a(j11, qVar3, zVar.f11745b);
                                }
                                rVar4 = this.f11641k;
                                if (rVar4.b(i10)) {
                                    qVar3.E(rVar4.f11696d, b3.a0.e(rVar4.f11696d, rVar4.f11697e));
                                    qVar3.H(5);
                                    b3.f.a(j11, qVar3, zVar.f11745b);
                                }
                                long j15 = this.f11643m;
                                a aVar3 = this.f11635d;
                                boolean z18 = this.f11636e;
                                aVar3.f11651g = false;
                                aVar3.h = false;
                                aVar3.f11649e = j15;
                                aVar3.f11648d = 0;
                                aVar3.f11646b = j10;
                                i16 = i14;
                                if (i16 < 32 && i16 != 40) {
                                    z11 = false;
                                } else {
                                    z11 = true;
                                }
                                if (!z11) {
                                    if (aVar3.f11652i && !aVar3.f11653j) {
                                        if (z18) {
                                            long j16 = aVar3.f11655l;
                                            if (j16 != -9223372036854775807L) {
                                                boolean z19 = aVar3.f11656m;
                                                int i27 = (int) (j10 - aVar3.f11654k);
                                                z12 = false;
                                                aVar3.f11645a.b(j16, z19 ? 1 : 0, i27, i15, null);
                                                aVar3.f11652i = z12;
                                            }
                                        }
                                        z12 = false;
                                        aVar3.f11652i = z12;
                                    } else {
                                        z12 = false;
                                    }
                                    if ((32 <= i16 && i16 <= 35) || i16 == 39) {
                                        z16 = true;
                                    } else {
                                        z16 = z12;
                                    }
                                    if (z16) {
                                        z13 = true;
                                        aVar3.h = !aVar3.f11653j;
                                        aVar3.f11653j = true;
                                        if (i16 < 16 && i16 <= 21) {
                                            z14 = z13;
                                        } else {
                                            z14 = z12;
                                        }
                                        aVar3.f11647c = z14;
                                        if (z14 && i16 > 9) {
                                            z15 = z12;
                                        } else {
                                            z15 = z13;
                                        }
                                        aVar3.f11650f = z15;
                                        if (this.f11636e) {
                                            rVar3.d(i16);
                                            rVar2.d(i16);
                                            rVar.d(i16);
                                        }
                                        rVar8.d(i16);
                                        rVar4.d(i16);
                                        i18 = i11;
                                        bArr2 = bArr;
                                        i19 = i12;
                                    }
                                } else {
                                    z12 = false;
                                }
                                z13 = true;
                                if (i16 < 16) {
                                }
                                z14 = z12;
                                aVar3.f11647c = z14;
                                if (z14) {
                                }
                                z15 = z13;
                                aVar3.f11650f = z15;
                                if (this.f11636e) {
                                }
                                rVar8.d(i16);
                                rVar4.d(i16);
                                i18 = i11;
                                bArr2 = bArr;
                                i19 = i12;
                            }
                        }
                        rVar = rVar5;
                        rVar2 = rVar6;
                        rVar3 = rVar7;
                        i14 = i22;
                        i15 = i13;
                        r rVar82 = this.f11640j;
                        b9 = rVar82.b(i10);
                        z zVar2 = this.f11632a;
                        d2.q qVar32 = this.f11644n;
                        if (b9) {
                        }
                        rVar4 = this.f11641k;
                        if (rVar4.b(i10)) {
                        }
                        long j152 = this.f11643m;
                        a aVar32 = this.f11635d;
                        boolean z182 = this.f11636e;
                        aVar32.f11651g = false;
                        aVar32.h = false;
                        aVar32.f11649e = j152;
                        aVar32.f11648d = 0;
                        aVar32.f11646b = j10;
                        i16 = i14;
                        if (i16 < 32) {
                        }
                        z11 = true;
                        if (!z11) {
                        }
                        z13 = true;
                        if (i16 < 16) {
                        }
                        z14 = z12;
                        aVar32.f11647c = z14;
                        if (z14) {
                        }
                        z15 = z13;
                        aVar32.f11650f = z15;
                        if (this.f11636e) {
                        }
                        rVar82.d(i16);
                        rVar4.d(i16);
                        i18 = i11;
                        bArr2 = bArr;
                        i19 = i12;
                    }
                    i11 = i18;
                    bArr = bArr2;
                    i12 = i21;
                    i13 = i24;
                    z10 = this.f11636e;
                    r rVar52 = this.f11639i;
                    r rVar62 = this.h;
                    r rVar72 = this.f11638g;
                    if (!z10) {
                    }
                    rVar = rVar52;
                    rVar2 = rVar62;
                    rVar3 = rVar72;
                    i14 = i22;
                    i15 = i13;
                    r rVar822 = this.f11640j;
                    b9 = rVar822.b(i10);
                    z zVar22 = this.f11632a;
                    d2.q qVar322 = this.f11644n;
                    if (b9) {
                    }
                    rVar4 = this.f11641k;
                    if (rVar4.b(i10)) {
                    }
                    long j1522 = this.f11643m;
                    a aVar322 = this.f11635d;
                    boolean z1822 = this.f11636e;
                    aVar322.f11651g = false;
                    aVar322.h = false;
                    aVar322.f11649e = j1522;
                    aVar322.f11648d = 0;
                    aVar322.f11646b = j10;
                    i16 = i14;
                    if (i16 < 32) {
                    }
                    z11 = true;
                    if (!z11) {
                    }
                    z13 = true;
                    if (i16 < 16) {
                    }
                    z14 = z12;
                    aVar322.f11647c = z14;
                    if (z14) {
                    }
                    z15 = z13;
                    aVar322.f11650f = z15;
                    if (this.f11636e) {
                    }
                    rVar822.d(i16);
                    rVar4.d(i16);
                    i18 = i11;
                    bArr2 = bArr;
                    i19 = i12;
                }
                qVar2 = qVar;
            } else {
                return;
            }
        }
    }

    public final void b(byte[] bArr, int i10, int i11) {
        boolean z10;
        a aVar = this.f11635d;
        if (aVar.f11650f) {
            int i12 = aVar.f11648d;
            int i13 = (i10 + 2) - i12;
            if (i13 < i11) {
                if ((bArr[i13] & 128) != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                aVar.f11651g = z10;
                aVar.f11650f = false;
            } else {
                aVar.f11648d = (i11 - i10) + i12;
            }
        }
        if (!this.f11636e) {
            this.f11638g.a(bArr, i10, i11);
            this.h.a(bArr, i10, i11);
            this.f11639i.a(bArr, i10, i11);
        }
        this.f11640j.a(bArr, i10, i11);
        this.f11641k.a(bArr, i10, i11);
    }

    @Override // d4.j
    public final void c() {
        this.f11642l = 0L;
        this.f11643m = -9223372036854775807L;
        b3.a0.a(this.f11637f);
        this.f11638g.c();
        this.h.c();
        this.f11639i.c();
        this.f11640j.c();
        this.f11641k.c();
        a aVar = this.f11635d;
        if (aVar != null) {
            aVar.f11650f = false;
            aVar.f11651g = false;
            aVar.h = false;
            aVar.f11652i = false;
            aVar.f11653j = false;
        }
    }

    @Override // d4.j
    public final void e(b3.p pVar, d0.d dVar) {
        dVar.a();
        dVar.b();
        this.f11633b = dVar.f11489e;
        dVar.b();
        f0 t7 = pVar.t(dVar.f11488d, 2);
        this.f11634c = t7;
        this.f11635d = new a(t7);
        this.f11632a.a(pVar, dVar);
    }

    @Override // d4.j
    public final void f(int i10, long j10) {
        if (j10 != -9223372036854775807L) {
            this.f11643m = j10;
        }
    }

    @Override // d4.j
    public final void d() {
    }
}
