package r3;

import a2.j;
import androidx.media3.common.ParserException;
import androidx.media3.common.i;
import androidx.media3.common.m;
import b3.c0;
import b3.f0;
import b3.m;
import b3.n;
import b3.o;
import b3.p;
import b3.v;
import b3.x;
import b3.z;
import d2.k;
import d2.q;
import d2.y;
import java.io.EOFException;
import m3.l;
import r3.e;

/* compiled from: Mp3Extractor.java */
/* loaded from: classes.dex */
public final class d implements n {
    public static final j u = new j(11);

    /* renamed from: a, reason: collision with root package name */
    public final int f28975a;

    /* renamed from: b, reason: collision with root package name */
    public final long f28976b;

    /* renamed from: c, reason: collision with root package name */
    public final q f28977c;

    /* renamed from: d, reason: collision with root package name */
    public final z.a f28978d;

    /* renamed from: e, reason: collision with root package name */
    public final v f28979e;

    /* renamed from: f, reason: collision with root package name */
    public final x f28980f;

    /* renamed from: g, reason: collision with root package name */
    public final m f28981g;
    public p h;

    /* renamed from: i, reason: collision with root package name */
    public f0 f28982i;

    /* renamed from: j, reason: collision with root package name */
    public f0 f28983j;

    /* renamed from: k, reason: collision with root package name */
    public int f28984k;

    /* renamed from: l, reason: collision with root package name */
    public androidx.media3.common.m f28985l;

    /* renamed from: m, reason: collision with root package name */
    public long f28986m;

    /* renamed from: n, reason: collision with root package name */
    public long f28987n;

    /* renamed from: o, reason: collision with root package name */
    public long f28988o;

    /* renamed from: p, reason: collision with root package name */
    public int f28989p;

    /* renamed from: q, reason: collision with root package name */
    public e f28990q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f28991r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f28992s;

    /* renamed from: t, reason: collision with root package name */
    public long f28993t;

    public d() {
        this(0);
    }

    public static long d(androidx.media3.common.m mVar) {
        if (mVar != null) {
            for (m.b bVar : mVar.f4174a) {
                if (bVar instanceof l) {
                    l lVar = (l) bVar;
                    if (lVar.f23089a.equals("TLEN")) {
                        return y.K(Long.parseLong(lVar.f23101c.get(0)));
                    }
                }
            }
            return -9223372036854775807L;
        }
        return -9223372036854775807L;
    }

    public final a b(o oVar, boolean z10) {
        q qVar = this.f28977c;
        oVar.l(qVar.f11343a, 0, 4);
        qVar.G(0);
        this.f28978d.a(qVar.f());
        return new a(oVar.getLength(), oVar.getPosition(), this.f28978d, z10);
    }

    @Override // b3.n
    public final void c(p pVar) {
        this.h = pVar;
        f0 t7 = pVar.t(0, 1);
        this.f28982i = t7;
        this.f28983j = t7;
        this.h.o();
    }

    public final boolean e(o oVar) {
        e eVar = this.f28990q;
        if (eVar != null) {
            long d5 = eVar.d();
            if (d5 != -1 && oVar.e() > d5 - 4) {
                return true;
            }
        }
        try {
            return !oVar.d(this.f28977c.f11343a, 0, 4, true);
        } catch (EOFException unused) {
            return true;
        }
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        this.f28984k = 0;
        this.f28986m = -9223372036854775807L;
        this.f28987n = 0L;
        this.f28989p = 0;
        this.f28993t = j11;
        e eVar = this.f28990q;
        if ((eVar instanceof b) && !((b) eVar).a(j11)) {
            this.f28992s = true;
            this.f28983j = this.f28981g;
        }
    }

    @Override // b3.n
    public final boolean g(o oVar) {
        return i(oVar, true);
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x030c, code lost:
    
        if ((r5 & 1) != 0) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0062, code lost:
    
        if (r14 != 1231971951) goto L24;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0314  */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0240  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0081 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x02ca  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x02d0  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0304  */
    @Override // b3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(o oVar, c0 c0Var) {
        d dVar;
        z.a aVar;
        int i10;
        int i11;
        o oVar2;
        q qVar;
        int i12;
        boolean z10;
        int i13;
        int i14;
        z.a aVar2;
        int f10;
        e eVar;
        q qVar2;
        boolean z11;
        int y10;
        e gVar;
        androidx.media3.common.m mVar;
        z.a aVar3;
        c cVar;
        boolean z12;
        int i15;
        boolean z13;
        long d5;
        e eVar2;
        androidx.media3.common.m mVar2;
        q qVar3;
        int i16;
        z.a aVar4;
        int v4;
        ac.g.j(this.f28982i);
        int i17 = y.f11361a;
        int i18 = this.f28984k;
        z.a aVar5 = this.f28978d;
        if (i18 == 0) {
            try {
                i(oVar, false);
            } catch (EOFException unused) {
                dVar = this;
                aVar = aVar5;
                i10 = -1;
                i11 = -1;
            }
        }
        e eVar3 = this.f28990q;
        q qVar4 = this.f28977c;
        if (eVar3 == null) {
            q qVar5 = new q(aVar5.f6565c);
            oVar.l(qVar5.f11343a, 0, aVar5.f6565c);
            if ((aVar5.f6563a & 1) != 0) {
                if (aVar5.f6567e != 1) {
                    i13 = 36;
                    if (qVar5.f11345c >= i13 + 4) {
                        qVar5.G(i13);
                        i14 = qVar5.f();
                        if (i14 != 1483304551) {
                        }
                        v vVar = this.f28979e;
                        long j10 = -1;
                        String str = ", ";
                        if (i14 == 1483304551 && i14 != 1231971951) {
                            if (i14 == 1447187017) {
                                long length = oVar.getLength();
                                long position = oVar.getPosition();
                                qVar5.H(10);
                                int f11 = qVar5.f();
                                if (f11 <= 0) {
                                    aVar4 = aVar5;
                                    qVar3 = qVar4;
                                } else {
                                    int i19 = aVar5.f6566d;
                                    long j11 = f11;
                                    if (i19 >= 32000) {
                                        i16 = 1152;
                                    } else {
                                        i16 = 576;
                                    }
                                    qVar3 = qVar4;
                                    long Q = y.Q(j11, i16 * 1000000, i19);
                                    int A = qVar5.A();
                                    int A2 = qVar5.A();
                                    int A3 = qVar5.A();
                                    qVar5.H(2);
                                    long j12 = position + aVar5.f6565c;
                                    long[] jArr = new long[A];
                                    long[] jArr2 = new long[A];
                                    long j13 = position;
                                    int i20 = 0;
                                    while (i20 < A) {
                                        aVar4 = aVar5;
                                        String str2 = str;
                                        long j14 = length;
                                        jArr[i20] = (i20 * Q) / A;
                                        jArr2[i20] = Math.max(j13, j12);
                                        if (A3 != 1) {
                                            if (A3 != 2) {
                                                if (A3 != 3) {
                                                    if (A3 == 4) {
                                                        v4 = qVar5.y();
                                                    }
                                                } else {
                                                    v4 = qVar5.x();
                                                }
                                            } else {
                                                v4 = qVar5.A();
                                            }
                                        } else {
                                            v4 = qVar5.v();
                                        }
                                        j13 += v4 * A2;
                                        i20++;
                                        aVar5 = aVar4;
                                        str = str2;
                                        A = A;
                                        length = j14;
                                    }
                                    aVar4 = aVar5;
                                    String str3 = str;
                                    long j15 = length;
                                    if (j15 != -1 && j15 != j13) {
                                        k.f("VbriSeeker", "VBRI data size mismatch: " + j15 + str3 + j13);
                                    }
                                    eVar = new f(jArr, jArr2, Q, j13);
                                    aVar2 = aVar4;
                                    oVar2 = oVar;
                                    oVar2.j(aVar2.f6565c);
                                }
                                eVar = null;
                                aVar2 = aVar4;
                                oVar2 = oVar;
                                oVar2.j(aVar2.f6565c);
                            } else {
                                oVar2 = oVar;
                                aVar2 = aVar5;
                                qVar3 = qVar4;
                                oVar.i();
                                eVar = null;
                            }
                            dVar = this;
                            qVar2 = qVar3;
                        } else {
                            oVar2 = oVar;
                            aVar2 = aVar5;
                            long length2 = oVar.getLength();
                            long position2 = oVar.getPosition();
                            int i21 = aVar2.f6569g;
                            int i22 = aVar2.f6566d;
                            f10 = qVar5.f();
                            if ((f10 & 1) != 1 && (y10 = qVar5.y()) != 0) {
                                long Q2 = y.Q(y10, i21 * 1000000, i22);
                                if ((f10 & 6) != 6) {
                                    gVar = new g(position2, aVar2.f6565c, Q2, -1L, null);
                                } else {
                                    long w10 = qVar5.w();
                                    long[] jArr3 = new long[100];
                                    for (int i23 = 0; i23 < 100; i23++) {
                                        jArr3[i23] = qVar5.v();
                                    }
                                    if (length2 != -1) {
                                        long j16 = position2 + w10;
                                        if (length2 != j16) {
                                            k.f("XingSeeker", "XING data size mismatch: " + length2 + ", " + j16);
                                        }
                                    }
                                    gVar = new g(position2, aVar2.f6565c, Q2, w10, jArr3);
                                }
                                eVar = gVar;
                            } else {
                                eVar = null;
                            }
                            if (eVar != null) {
                                if (vVar.f6542a != -1 && vVar.f6543b != -1) {
                                    z11 = true;
                                } else {
                                    z11 = false;
                                }
                                if (!z11) {
                                    oVar.i();
                                    oVar2.f(i13 + 141);
                                    qVar2 = qVar4;
                                    oVar2.l(qVar2.f11343a, 0, 3);
                                    qVar2.G(0);
                                    int x10 = qVar2.x();
                                    int i24 = x10 >> 12;
                                    int i25 = x10 & 4095;
                                    if (i24 > 0 || i25 > 0) {
                                        vVar.f6542a = i24;
                                        vVar.f6543b = i25;
                                    }
                                    oVar2.j(aVar2.f6565c);
                                    if (eVar == null && !eVar.e() && i14 == 1231971951) {
                                        dVar = this;
                                        eVar = dVar.b(oVar2, false);
                                    } else {
                                        dVar = this;
                                    }
                                }
                            }
                            qVar2 = qVar4;
                            oVar2.j(aVar2.f6565c);
                            if (eVar == null) {
                            }
                            dVar = this;
                        }
                        mVar = dVar.f28985l;
                        long position3 = oVar.getPosition();
                        if (mVar != null) {
                            for (m.b bVar : mVar.f4174a) {
                                if (bVar instanceof m3.j) {
                                    long d10 = d(mVar);
                                    int length3 = ((m3.j) bVar).f23096e.length;
                                    int i26 = length3 + 1;
                                    long[] jArr4 = new long[i26];
                                    long[] jArr5 = new long[i26];
                                    jArr4[0] = position3;
                                    jArr5[0] = 0;
                                    long j17 = position3;
                                    int i27 = 1;
                                    long j18 = 0;
                                    while (i27 <= length3) {
                                        int i28 = i27 - 1;
                                        j17 += r11.f23094c + r11.f23096e[i28];
                                        j18 += r11.f23095d + r11.f23097f[i28];
                                        jArr4[i27] = j17;
                                        jArr5[i27] = j18;
                                        i27++;
                                        length3 = length3;
                                        aVar2 = aVar2;
                                        qVar2 = qVar2;
                                    }
                                    aVar3 = aVar2;
                                    qVar = qVar2;
                                    cVar = new c(jArr4, jArr5, d10);
                                    z12 = dVar.f28991r;
                                    i15 = dVar.f28975a;
                                    if (z12) {
                                        eVar2 = new e.a();
                                    } else {
                                        e eVar4 = cVar;
                                        if ((i15 & 4) != 0) {
                                            if (cVar != null) {
                                                d5 = cVar.f28974c;
                                            } else if (eVar != null) {
                                                d5 = eVar.j();
                                                j10 = eVar.d();
                                            } else {
                                                d5 = d(dVar.f28985l);
                                            }
                                            eVar = new b(d5, oVar.getPosition(), j10);
                                        } else {
                                            if (cVar == null) {
                                                if (eVar == null) {
                                                    eVar4 = null;
                                                }
                                            }
                                            if (eVar4 != null) {
                                                boolean e10 = eVar4.e();
                                                eVar2 = eVar4;
                                                if (!e10) {
                                                    eVar2 = eVar4;
                                                }
                                            }
                                            if ((i15 & 2) == 0) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            eVar2 = dVar.b(oVar2, z13);
                                        }
                                        eVar4 = eVar;
                                        if (eVar4 != null) {
                                        }
                                        if ((i15 & 2) == 0) {
                                        }
                                        eVar2 = dVar.b(oVar2, z13);
                                    }
                                    dVar.f28990q = eVar2;
                                    dVar.h.l(eVar2);
                                    f0 f0Var = dVar.f28983j;
                                    i.a aVar6 = new i.a();
                                    aVar = aVar3;
                                    aVar6.f3988k = aVar.f6564b;
                                    aVar6.f3989l = 4096;
                                    aVar6.f4000x = aVar.f6567e;
                                    aVar6.f4001y = aVar.f6566d;
                                    aVar6.A = vVar.f6542a;
                                    aVar6.B = vVar.f6543b;
                                    if ((i15 & 8) != 0) {
                                        mVar2 = null;
                                    } else {
                                        mVar2 = dVar.f28985l;
                                    }
                                    aVar6.f3986i = mVar2;
                                    f0Var.c(new i(aVar6));
                                    dVar.f28988o = oVar.getPosition();
                                }
                            }
                        }
                        aVar3 = aVar2;
                        qVar = qVar2;
                        cVar = null;
                        z12 = dVar.f28991r;
                        i15 = dVar.f28975a;
                        if (z12) {
                        }
                        dVar.f28990q = eVar2;
                        dVar.h.l(eVar2);
                        f0 f0Var2 = dVar.f28983j;
                        i.a aVar62 = new i.a();
                        aVar = aVar3;
                        aVar62.f3988k = aVar.f6564b;
                        aVar62.f3989l = 4096;
                        aVar62.f4000x = aVar.f6567e;
                        aVar62.f4001y = aVar.f6566d;
                        aVar62.A = vVar.f6542a;
                        aVar62.B = vVar.f6543b;
                        if ((i15 & 8) != 0) {
                        }
                        aVar62.f3986i = mVar2;
                        f0Var2.c(new i(aVar62));
                        dVar.f28988o = oVar.getPosition();
                    }
                    if (qVar5.f11345c >= 40) {
                        qVar5.G(36);
                        if (qVar5.f() == 1447187017) {
                            i14 = 1447187017;
                            v vVar2 = this.f28979e;
                            long j102 = -1;
                            String str4 = ", ";
                            if (i14 == 1483304551) {
                            }
                            oVar2 = oVar;
                            aVar2 = aVar5;
                            long length22 = oVar.getLength();
                            long position22 = oVar.getPosition();
                            int i212 = aVar2.f6569g;
                            int i222 = aVar2.f6566d;
                            f10 = qVar5.f();
                            if ((f10 & 1) != 1) {
                            }
                            eVar = null;
                            if (eVar != null) {
                            }
                            qVar2 = qVar4;
                            oVar2.j(aVar2.f6565c);
                            if (eVar == null) {
                            }
                            dVar = this;
                            mVar = dVar.f28985l;
                            long position32 = oVar.getPosition();
                            if (mVar != null) {
                            }
                            aVar3 = aVar2;
                            qVar = qVar2;
                            cVar = null;
                            z12 = dVar.f28991r;
                            i15 = dVar.f28975a;
                            if (z12) {
                            }
                            dVar.f28990q = eVar2;
                            dVar.h.l(eVar2);
                            f0 f0Var22 = dVar.f28983j;
                            i.a aVar622 = new i.a();
                            aVar = aVar3;
                            aVar622.f3988k = aVar.f6564b;
                            aVar622.f3989l = 4096;
                            aVar622.f4000x = aVar.f6567e;
                            aVar622.f4001y = aVar.f6566d;
                            aVar622.A = vVar2.f6542a;
                            aVar622.B = vVar2.f6543b;
                            if ((i15 & 8) != 0) {
                            }
                            aVar622.f3986i = mVar2;
                            f0Var22.c(new i(aVar622));
                            dVar.f28988o = oVar.getPosition();
                        }
                    }
                    i14 = 0;
                    v vVar22 = this.f28979e;
                    long j1022 = -1;
                    String str42 = ", ";
                    if (i14 == 1483304551) {
                    }
                    oVar2 = oVar;
                    aVar2 = aVar5;
                    long length222 = oVar.getLength();
                    long position222 = oVar.getPosition();
                    int i2122 = aVar2.f6569g;
                    int i2222 = aVar2.f6566d;
                    f10 = qVar5.f();
                    if ((f10 & 1) != 1) {
                    }
                    eVar = null;
                    if (eVar != null) {
                    }
                    qVar2 = qVar4;
                    oVar2.j(aVar2.f6565c);
                    if (eVar == null) {
                    }
                    dVar = this;
                    mVar = dVar.f28985l;
                    long position322 = oVar.getPosition();
                    if (mVar != null) {
                    }
                    aVar3 = aVar2;
                    qVar = qVar2;
                    cVar = null;
                    z12 = dVar.f28991r;
                    i15 = dVar.f28975a;
                    if (z12) {
                    }
                    dVar.f28990q = eVar2;
                    dVar.h.l(eVar2);
                    f0 f0Var222 = dVar.f28983j;
                    i.a aVar6222 = new i.a();
                    aVar = aVar3;
                    aVar6222.f3988k = aVar.f6564b;
                    aVar6222.f3989l = 4096;
                    aVar6222.f4000x = aVar.f6567e;
                    aVar6222.f4001y = aVar.f6566d;
                    aVar6222.A = vVar22.f6542a;
                    aVar6222.B = vVar22.f6543b;
                    if ((i15 & 8) != 0) {
                    }
                    aVar6222.f3986i = mVar2;
                    f0Var222.c(new i(aVar6222));
                    dVar.f28988o = oVar.getPosition();
                }
                i13 = 21;
                if (qVar5.f11345c >= i13 + 4) {
                }
                if (qVar5.f11345c >= 40) {
                }
                i14 = 0;
                v vVar222 = this.f28979e;
                long j10222 = -1;
                String str422 = ", ";
                if (i14 == 1483304551) {
                }
                oVar2 = oVar;
                aVar2 = aVar5;
                long length2222 = oVar.getLength();
                long position2222 = oVar.getPosition();
                int i21222 = aVar2.f6569g;
                int i22222 = aVar2.f6566d;
                f10 = qVar5.f();
                if ((f10 & 1) != 1) {
                }
                eVar = null;
                if (eVar != null) {
                }
                qVar2 = qVar4;
                oVar2.j(aVar2.f6565c);
                if (eVar == null) {
                }
                dVar = this;
                mVar = dVar.f28985l;
                long position3222 = oVar.getPosition();
                if (mVar != null) {
                }
                aVar3 = aVar2;
                qVar = qVar2;
                cVar = null;
                z12 = dVar.f28991r;
                i15 = dVar.f28975a;
                if (z12) {
                }
                dVar.f28990q = eVar2;
                dVar.h.l(eVar2);
                f0 f0Var2222 = dVar.f28983j;
                i.a aVar62222 = new i.a();
                aVar = aVar3;
                aVar62222.f3988k = aVar.f6564b;
                aVar62222.f3989l = 4096;
                aVar62222.f4000x = aVar.f6567e;
                aVar62222.f4001y = aVar.f6566d;
                aVar62222.A = vVar222.f6542a;
                aVar62222.B = vVar222.f6543b;
                if ((i15 & 8) != 0) {
                }
                aVar62222.f3986i = mVar2;
                f0Var2222.c(new i(aVar62222));
                dVar.f28988o = oVar.getPosition();
            } else {
                if (aVar5.f6567e == 1) {
                    i13 = 13;
                    if (qVar5.f11345c >= i13 + 4) {
                    }
                    if (qVar5.f11345c >= 40) {
                    }
                    i14 = 0;
                    v vVar2222 = this.f28979e;
                    long j102222 = -1;
                    String str4222 = ", ";
                    if (i14 == 1483304551) {
                    }
                    oVar2 = oVar;
                    aVar2 = aVar5;
                    long length22222 = oVar.getLength();
                    long position22222 = oVar.getPosition();
                    int i212222 = aVar2.f6569g;
                    int i222222 = aVar2.f6566d;
                    f10 = qVar5.f();
                    if ((f10 & 1) != 1) {
                    }
                    eVar = null;
                    if (eVar != null) {
                    }
                    qVar2 = qVar4;
                    oVar2.j(aVar2.f6565c);
                    if (eVar == null) {
                    }
                    dVar = this;
                    mVar = dVar.f28985l;
                    long position32222 = oVar.getPosition();
                    if (mVar != null) {
                    }
                    aVar3 = aVar2;
                    qVar = qVar2;
                    cVar = null;
                    z12 = dVar.f28991r;
                    i15 = dVar.f28975a;
                    if (z12) {
                    }
                    dVar.f28990q = eVar2;
                    dVar.h.l(eVar2);
                    f0 f0Var22222 = dVar.f28983j;
                    i.a aVar622222 = new i.a();
                    aVar = aVar3;
                    aVar622222.f3988k = aVar.f6564b;
                    aVar622222.f3989l = 4096;
                    aVar622222.f4000x = aVar.f6567e;
                    aVar622222.f4001y = aVar.f6566d;
                    aVar622222.A = vVar2222.f6542a;
                    aVar622222.B = vVar2222.f6543b;
                    if ((i15 & 8) != 0) {
                    }
                    aVar622222.f3986i = mVar2;
                    f0Var22222.c(new i(aVar622222));
                    dVar.f28988o = oVar.getPosition();
                }
                i13 = 21;
                if (qVar5.f11345c >= i13 + 4) {
                }
                if (qVar5.f11345c >= 40) {
                }
                i14 = 0;
                v vVar22222 = this.f28979e;
                long j1022222 = -1;
                String str42222 = ", ";
                if (i14 == 1483304551) {
                }
                oVar2 = oVar;
                aVar2 = aVar5;
                long length222222 = oVar.getLength();
                long position222222 = oVar.getPosition();
                int i2122222 = aVar2.f6569g;
                int i2222222 = aVar2.f6566d;
                f10 = qVar5.f();
                if ((f10 & 1) != 1) {
                }
                eVar = null;
                if (eVar != null) {
                }
                qVar2 = qVar4;
                oVar2.j(aVar2.f6565c);
                if (eVar == null) {
                }
                dVar = this;
                mVar = dVar.f28985l;
                long position322222 = oVar.getPosition();
                if (mVar != null) {
                }
                aVar3 = aVar2;
                qVar = qVar2;
                cVar = null;
                z12 = dVar.f28991r;
                i15 = dVar.f28975a;
                if (z12) {
                }
                dVar.f28990q = eVar2;
                dVar.h.l(eVar2);
                f0 f0Var222222 = dVar.f28983j;
                i.a aVar6222222 = new i.a();
                aVar = aVar3;
                aVar6222222.f3988k = aVar.f6564b;
                aVar6222222.f3989l = 4096;
                aVar6222222.f4000x = aVar.f6567e;
                aVar6222222.f4001y = aVar.f6566d;
                aVar6222222.A = vVar22222.f6542a;
                aVar6222222.B = vVar22222.f6543b;
                if ((i15 & 8) != 0) {
                }
                aVar6222222.f3986i = mVar2;
                f0Var222222.c(new i(aVar6222222));
                dVar.f28988o = oVar.getPosition();
            }
        } else {
            dVar = this;
            oVar2 = oVar;
            aVar = aVar5;
            qVar = qVar4;
            if (dVar.f28988o != 0) {
                long position4 = oVar.getPosition();
                long j19 = dVar.f28988o;
                if (position4 < j19) {
                    oVar2.j((int) (j19 - position4));
                }
            }
        }
        if (dVar.f28989p == 0) {
            oVar.i();
            if (!e(oVar)) {
                q qVar6 = qVar;
                qVar6.G(0);
                int f12 = qVar6.f();
                if (((-128000) & f12) == (dVar.f28984k & (-128000))) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10 && z.a(f12) != -1) {
                    aVar.a(f12);
                    if (dVar.f28986m == -9223372036854775807L) {
                        dVar.f28986m = dVar.f28990q.b(oVar.getPosition());
                        long j20 = dVar.f28976b;
                        if (j20 != -9223372036854775807L) {
                            dVar.f28986m = (j20 - dVar.f28990q.b(0L)) + dVar.f28986m;
                        }
                    }
                    dVar.f28989p = aVar.f6565c;
                    e eVar5 = dVar.f28990q;
                    if (eVar5 instanceof b) {
                        b bVar2 = (b) eVar5;
                        long j21 = (((dVar.f28987n + aVar.f6569g) * 1000000) / aVar.f6566d) + dVar.f28986m;
                        long position5 = oVar.getPosition() + aVar.f6565c;
                        if (!bVar2.a(j21)) {
                            bVar2.f28969b.a(j21);
                            bVar2.f28970c.a(position5);
                        }
                        if (dVar.f28992s && bVar2.a(dVar.f28993t)) {
                            dVar.f28992s = false;
                            dVar.f28983j = dVar.f28982i;
                        }
                    }
                } else {
                    oVar2.j(1);
                    dVar.f28984k = 0;
                    i12 = 0;
                    i11 = i12;
                    i10 = -1;
                    if (i11 == i10) {
                        e eVar6 = dVar.f28990q;
                        if (eVar6 instanceof b) {
                            long j22 = ((dVar.f28987n * 1000000) / aVar.f6566d) + dVar.f28986m;
                            if (eVar6.j() != j22) {
                                e eVar7 = dVar.f28990q;
                                ((b) eVar7).f28971d = j22;
                                dVar.h.l(eVar7);
                            }
                        }
                    }
                    return i11;
                }
            }
            i12 = -1;
            i11 = i12;
            i10 = -1;
            if (i11 == i10) {
            }
            return i11;
        }
        int e11 = dVar.f28983j.e(oVar2, dVar.f28989p, true);
        if (e11 != -1) {
            int i29 = dVar.f28989p - e11;
            dVar.f28989p = i29;
            if (i29 <= 0) {
                dVar.f28983j.b(dVar.f28986m + ((dVar.f28987n * 1000000) / aVar.f6566d), 1, aVar.f6565c, 0, null);
                dVar.f28987n += aVar.f6569g;
                dVar.f28989p = 0;
                i12 = 0;
                i11 = i12;
                i10 = -1;
                if (i11 == i10) {
                }
                return i11;
            }
            i12 = 0;
            i11 = i12;
            i10 = -1;
            if (i11 == i10) {
            }
            return i11;
        }
        i12 = -1;
        i11 = i12;
        i10 = -1;
        if (i11 == i10) {
        }
        return i11;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00ab, code lost:
    
        if (r19 == false) goto L55;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00ad, code lost:
    
        r18.j(r3 + r9);
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00b5, code lost:
    
        r17.f28984k = r7;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00b7, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x00b2, code lost:
    
        r18.i();
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0081 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean i(o oVar, boolean z10) {
        int i10;
        int i11;
        boolean z11;
        boolean z12;
        j jVar;
        if (z10) {
            i10 = 32768;
        } else {
            i10 = 131072;
        }
        oVar.i();
        if (oVar.getPosition() == 0) {
            if ((this.f28975a & 8) == 0) {
                z12 = true;
            } else {
                z12 = false;
            }
            if (z12) {
                jVar = null;
            } else {
                jVar = u;
            }
            androidx.media3.common.m a10 = this.f28980f.a(oVar, jVar);
            this.f28985l = a10;
            if (a10 != null) {
                this.f28979e.b(a10);
            }
            i11 = (int) oVar.e();
            if (!z10) {
                oVar.j(i11);
            }
        } else {
            i11 = 0;
        }
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        while (true) {
            if (e(oVar)) {
                if (i13 <= 0) {
                    throw new EOFException();
                }
            } else {
                q qVar = this.f28977c;
                qVar.G(0);
                int f10 = qVar.f();
                if (i12 != 0) {
                    if (((-128000) & f10) == (i12 & (-128000))) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        int i15 = i14 + 1;
                        if (i14 != i10) {
                            if (z10) {
                                return false;
                            }
                            throw ParserException.a("Searched too many bytes.", null);
                        }
                        if (z10) {
                            oVar.i();
                            oVar.f(i11 + i15);
                        } else {
                            oVar.j(1);
                        }
                        i13 = 0;
                        i14 = i15;
                        i12 = 0;
                    }
                }
                int a11 = z.a(f10);
                if (a11 == -1) {
                    int i152 = i14 + 1;
                    if (i14 != i10) {
                    }
                } else {
                    i13++;
                    if (i13 == 1) {
                        this.f28978d.a(f10);
                        i12 = f10;
                    } else if (i13 == 4) {
                        break;
                    }
                    oVar.f(a11 - 4);
                }
            }
        }
    }

    public d(int i10) {
        this(-9223372036854775807L);
    }

    public d(long j10) {
        this.f28975a = 0;
        this.f28976b = j10;
        this.f28977c = new q(10);
        this.f28978d = new z.a();
        this.f28979e = new v();
        this.f28986m = -9223372036854775807L;
        this.f28980f = new x();
        b3.m mVar = new b3.m();
        this.f28981g = mVar;
        this.f28983j = mVar;
    }

    @Override // b3.n
    public final void a() {
    }
}
