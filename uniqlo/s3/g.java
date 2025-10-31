package s3;

import ag.x;
import android.util.Pair;
import androidx.media3.common.ParserException;
import androidx.media3.common.i;
import androidx.media3.common.m;
import b3.a0;
import b3.c0;
import b3.d0;
import b3.e0;
import b3.f0;
import b3.g0;
import b3.n;
import b3.o;
import b3.p;
import b3.v;
import d2.q;
import d2.y;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import mp.t;
import n3.c;
import s3.a;
import s3.i;

/* compiled from: Mp4Extractor.java */
/* loaded from: classes.dex */
public final class g implements n, d0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f30359a;

    /* renamed from: b, reason: collision with root package name */
    public final q f30360b;

    /* renamed from: c, reason: collision with root package name */
    public final q f30361c;

    /* renamed from: d, reason: collision with root package name */
    public final q f30362d;

    /* renamed from: e, reason: collision with root package name */
    public final q f30363e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayDeque<a.C0422a> f30364f;

    /* renamed from: g, reason: collision with root package name */
    public final i f30365g;
    public final ArrayList h;

    /* renamed from: i, reason: collision with root package name */
    public int f30366i;

    /* renamed from: j, reason: collision with root package name */
    public int f30367j;

    /* renamed from: k, reason: collision with root package name */
    public long f30368k;

    /* renamed from: l, reason: collision with root package name */
    public int f30369l;

    /* renamed from: m, reason: collision with root package name */
    public q f30370m;

    /* renamed from: n, reason: collision with root package name */
    public int f30371n;

    /* renamed from: o, reason: collision with root package name */
    public int f30372o;

    /* renamed from: p, reason: collision with root package name */
    public int f30373p;

    /* renamed from: q, reason: collision with root package name */
    public int f30374q;

    /* renamed from: r, reason: collision with root package name */
    public p f30375r;

    /* renamed from: s, reason: collision with root package name */
    public a[] f30376s;

    /* renamed from: t, reason: collision with root package name */
    public long[][] f30377t;
    public int u;

    /* renamed from: v, reason: collision with root package name */
    public long f30378v;

    /* renamed from: w, reason: collision with root package name */
    public int f30379w;

    /* renamed from: x, reason: collision with root package name */
    public n3.b f30380x;

    /* compiled from: Mp4Extractor.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final j f30381a;

        /* renamed from: b, reason: collision with root package name */
        public final m f30382b;

        /* renamed from: c, reason: collision with root package name */
        public final f0 f30383c;

        /* renamed from: d, reason: collision with root package name */
        public final g0 f30384d;

        /* renamed from: e, reason: collision with root package name */
        public int f30385e;

        public a(j jVar, m mVar, f0 f0Var) {
            g0 g0Var;
            this.f30381a = jVar;
            this.f30382b = mVar;
            this.f30383c = f0Var;
            if ("audio/true-hd".equals(jVar.f30401f.f3973t)) {
                g0Var = new g0();
            } else {
                g0Var = null;
            }
            this.f30384d = g0Var;
        }
    }

    public g() {
        this(0);
    }

    @Override // b3.n
    public final void c(p pVar) {
        this.f30375r = pVar;
    }

    @Override // b3.d0
    public final boolean e() {
        return true;
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        this.f30364f.clear();
        this.f30369l = 0;
        this.f30371n = -1;
        this.f30372o = 0;
        this.f30373p = 0;
        this.f30374q = 0;
        if (j10 == 0) {
            if (this.f30366i != 3) {
                this.f30366i = 0;
                this.f30369l = 0;
                return;
            } else {
                i iVar = this.f30365g;
                iVar.f30391a.clear();
                iVar.f30392b = 0;
                this.h.clear();
                return;
            }
        }
        for (a aVar : this.f30376s) {
            m mVar = aVar.f30382b;
            int f10 = y.f(mVar.f30432f, j11, false);
            while (true) {
                if (f10 >= 0) {
                    if ((mVar.f30433g[f10] & 1) != 0) {
                        break;
                    } else {
                        f10--;
                    }
                } else {
                    f10 = -1;
                    break;
                }
            }
            if (f10 == -1) {
                f10 = mVar.a(j11);
            }
            aVar.f30385e = f10;
            g0 g0Var = aVar.f30384d;
            if (g0Var != null) {
                g0Var.f6480b = false;
                g0Var.f6481c = 0;
            }
        }
    }

    @Override // b3.n
    public final boolean g(o oVar) {
        boolean z10;
        if ((this.f30359a & 2) != 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        return t.J(oVar, false, z10);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to find 'out' block for switch in B:191:0x0073. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:163:0x0479 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0006 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0679 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0006 A[SYNTHETIC] */
    @Override // b3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(o oVar, c0 c0Var) {
        int i10;
        int i11;
        boolean z10;
        long j10;
        int i12;
        char c10;
        boolean z11;
        boolean z12;
        int i13;
        a.C0422a peek;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        boolean z18;
        androidx.media3.common.m mVar;
        while (true) {
            int i14 = this.f30366i;
            ArrayDeque<a.C0422a> arrayDeque = this.f30364f;
            int i15 = 4;
            q qVar = this.f30362d;
            if (i14 != 0) {
                if (i14 != 1) {
                    if (i14 != 2) {
                        if (i14 == 3) {
                            ArrayList arrayList = this.h;
                            i iVar = this.f30365g;
                            int i16 = iVar.f30392b;
                            if (i16 != 0) {
                                if (i16 != 1) {
                                    ArrayList arrayList2 = iVar.f30391a;
                                    short s10 = 2816;
                                    if (i16 != 2) {
                                        if (i16 == 3) {
                                            long position = oVar.getPosition();
                                            int length = (int) ((oVar.getLength() - oVar.getPosition()) - iVar.f30393c);
                                            q qVar2 = new q(length);
                                            oVar.readFully(qVar2.f11343a, 0, length);
                                            int i17 = 0;
                                            while (i17 < arrayList2.size()) {
                                                i.a aVar = (i.a) arrayList2.get(i17);
                                                qVar2.G((int) (aVar.f30394a - position));
                                                qVar2.H(i15);
                                                int i18 = qVar2.i();
                                                String s11 = qVar2.s(i18);
                                                switch (s11.hashCode()) {
                                                    case -1711564334:
                                                        if (s11.equals("SlowMotion_Data")) {
                                                            i12 = 0;
                                                            break;
                                                        }
                                                        i12 = -1;
                                                        break;
                                                    case -1332107749:
                                                        if (s11.equals("Super_SlowMotion_Edit_Data")) {
                                                            i12 = 1;
                                                            break;
                                                        }
                                                        i12 = -1;
                                                        break;
                                                    case -1251387154:
                                                        if (s11.equals("Super_SlowMotion_Data")) {
                                                            i12 = 2;
                                                            break;
                                                        }
                                                        i12 = -1;
                                                        break;
                                                    case -830665521:
                                                        if (s11.equals("Super_SlowMotion_Deflickering_On")) {
                                                            i12 = 3;
                                                            break;
                                                        }
                                                        i12 = -1;
                                                        break;
                                                    case 1760745220:
                                                        if (s11.equals("Super_SlowMotion_BGM")) {
                                                            i12 = i15;
                                                            break;
                                                        }
                                                        i12 = -1;
                                                        break;
                                                    default:
                                                        i12 = -1;
                                                        break;
                                                }
                                                if (i12 != 0) {
                                                    if (i12 != 1) {
                                                        if (i12 != 2) {
                                                            if (i12 != 3) {
                                                                if (i12 == i15) {
                                                                    c10 = 2817;
                                                                } else {
                                                                    throw ParserException.a("Invalid SEF name", null);
                                                                }
                                                            } else {
                                                                c10 = 2820;
                                                            }
                                                        } else {
                                                            c10 = 2816;
                                                        }
                                                    } else {
                                                        c10 = 2819;
                                                    }
                                                } else {
                                                    c10 = 2192;
                                                }
                                                int i19 = aVar.f30395b - (i18 + 8);
                                                if (c10 != 2192) {
                                                    if (c10 != 2816 && c10 != 2817 && c10 != 2819 && c10 != 2820) {
                                                        throw new IllegalStateException();
                                                    }
                                                } else {
                                                    ArrayList arrayList3 = new ArrayList();
                                                    List<String> b9 = i.f30390e.b(qVar2.s(i19));
                                                    for (int i20 = 0; i20 < b9.size(); i20++) {
                                                        List<String> b10 = i.f30389d.b(b9.get(i20));
                                                        if (b10.size() == 3) {
                                                            try {
                                                                arrayList3.add(new c.b(Long.parseLong(b10.get(0)), 1 << (Integer.parseInt(b10.get(2)) - 1), Long.parseLong(b10.get(1))));
                                                            } catch (NumberFormatException e10) {
                                                                throw ParserException.a(null, e10);
                                                            }
                                                        } else {
                                                            throw ParserException.a(null, null);
                                                        }
                                                    }
                                                    arrayList.add(new n3.c(arrayList3));
                                                }
                                                i17++;
                                                i15 = 4;
                                            }
                                            c0Var.f6433a = 0L;
                                        } else {
                                            throw new IllegalStateException();
                                        }
                                    } else {
                                        long length2 = oVar.getLength();
                                        int i21 = (iVar.f30393c - 12) - 8;
                                        q qVar3 = new q(i21);
                                        oVar.readFully(qVar3.f11343a, 0, i21);
                                        int i22 = 0;
                                        while (i22 < i21 / 12) {
                                            qVar3.H(2);
                                            short k10 = qVar3.k();
                                            if (k10 != 2192 && k10 != s10) {
                                                if (k10 != 2817 && k10 != 2819) {
                                                    if (k10 != 2820) {
                                                        qVar3.H(8);
                                                        i22++;
                                                        s10 = 2816;
                                                    }
                                                }
                                            }
                                            arrayList2.add(new i.a((length2 - iVar.f30393c) - qVar3.i(), qVar3.i()));
                                            i22++;
                                            s10 = 2816;
                                        }
                                        if (arrayList2.isEmpty()) {
                                            c0Var.f6433a = 0L;
                                        } else {
                                            iVar.f30392b = 3;
                                            c0Var.f6433a = ((i.a) arrayList2.get(0)).f30394a;
                                        }
                                    }
                                } else {
                                    q qVar4 = new q(8);
                                    oVar.readFully(qVar4.f11343a, 0, 8);
                                    iVar.f30393c = qVar4.i() + 8;
                                    if (qVar4.f() != 1397048916) {
                                        c0Var.f6433a = 0L;
                                    } else {
                                        c0Var.f6433a = oVar.getPosition() - (iVar.f30393c - 12);
                                        iVar.f30392b = 2;
                                    }
                                }
                            } else {
                                long length3 = oVar.getLength();
                                if (length3 != -1 && length3 >= 8) {
                                    j10 = length3 - 8;
                                } else {
                                    j10 = 0;
                                }
                                c0Var.f6433a = j10;
                                iVar.f30392b = 1;
                            }
                            if (c0Var.f6433a == 0) {
                                this.f30366i = 0;
                                this.f30369l = 0;
                                return 1;
                            }
                            return 1;
                        }
                        throw new IllegalStateException();
                    }
                    long position2 = oVar.getPosition();
                    if (this.f30371n == -1) {
                        int i23 = -1;
                        int i24 = -1;
                        int i25 = 0;
                        boolean z19 = true;
                        boolean z20 = true;
                        long j11 = Long.MAX_VALUE;
                        long j12 = Long.MAX_VALUE;
                        long j13 = Long.MAX_VALUE;
                        while (true) {
                            a[] aVarArr = this.f30376s;
                            if (i25 >= aVarArr.length) {
                                break;
                            }
                            a aVar2 = aVarArr[i25];
                            int i26 = aVar2.f30385e;
                            m mVar2 = aVar2.f30382b;
                            if (i26 != mVar2.f30428b) {
                                long j14 = mVar2.f30429c[i26];
                                long[][] jArr = this.f30377t;
                                int i27 = y.f11361a;
                                long j15 = jArr[i25][i26];
                                long j16 = j14 - position2;
                                if (j16 >= 0 && j16 < 262144) {
                                    i11 = i23;
                                    z10 = false;
                                } else {
                                    i11 = i23;
                                    z10 = true;
                                }
                                if ((!z10 && z20) || (z10 == z20 && j16 < j13)) {
                                    j13 = j16;
                                    z20 = z10;
                                    j12 = j15;
                                    i24 = i25;
                                }
                                if (j15 < j11) {
                                    z19 = z10;
                                    j11 = j15;
                                    i23 = i25;
                                } else {
                                    i23 = i11;
                                }
                            }
                            i25++;
                        }
                        int i28 = i23;
                        if (j11 != Long.MAX_VALUE && z19 && j12 >= j11 + 10485760) {
                            i10 = i28;
                        } else {
                            i10 = i24;
                        }
                        this.f30371n = i10;
                        if (i10 == -1) {
                            return -1;
                        }
                    }
                    a aVar3 = this.f30376s[this.f30371n];
                    f0 f0Var = aVar3.f30383c;
                    int i29 = aVar3.f30385e;
                    m mVar3 = aVar3.f30382b;
                    long j17 = mVar3.f30429c[i29];
                    int i30 = mVar3.f30430d[i29];
                    long j18 = (j17 - position2) + this.f30372o;
                    if (j18 >= 0 && j18 < 262144) {
                        j jVar = aVar3.f30381a;
                        if (jVar.f30402g == 1) {
                            j18 += 8;
                            i30 -= 8;
                        }
                        oVar.j((int) j18);
                        int i31 = jVar.f30404j;
                        g0 g0Var = aVar3.f30384d;
                        if (i31 != 0) {
                            q qVar5 = this.f30361c;
                            byte[] bArr = qVar5.f11343a;
                            bArr[0] = 0;
                            bArr[1] = 0;
                            bArr[2] = 0;
                            int i32 = 4 - i31;
                            while (this.f30373p < i30) {
                                int i33 = this.f30374q;
                                if (i33 == 0) {
                                    oVar.readFully(bArr, i32, i31);
                                    this.f30372o += i31;
                                    qVar5.G(0);
                                    int f10 = qVar5.f();
                                    if (f10 >= 0) {
                                        this.f30374q = f10;
                                        q qVar6 = this.f30360b;
                                        qVar6.G(0);
                                        f0Var.a(4, qVar6);
                                        this.f30373p += 4;
                                        i30 += i32;
                                    } else {
                                        throw ParserException.a("Invalid NAL length", null);
                                    }
                                } else {
                                    int e11 = f0Var.e(oVar, i33, false);
                                    this.f30372o += e11;
                                    this.f30373p += e11;
                                    this.f30374q -= e11;
                                }
                            }
                        } else {
                            if ("audio/ac4".equals(jVar.f30401f.f3973t)) {
                                if (this.f30373p == 0) {
                                    b3.c.a(i30, qVar);
                                    f0Var.a(7, qVar);
                                    this.f30373p += 7;
                                }
                                i30 += 7;
                            } else if (g0Var != null) {
                                g0Var.c(oVar);
                            }
                            while (true) {
                                int i34 = this.f30373p;
                                if (i34 >= i30) {
                                    break;
                                }
                                int e12 = f0Var.e(oVar, i30 - i34, false);
                                this.f30372o += e12;
                                this.f30373p += e12;
                                this.f30374q -= e12;
                            }
                        }
                        long j19 = mVar3.f30432f[i29];
                        int i35 = mVar3.f30433g[i29];
                        if (g0Var != null) {
                            g0Var.b(f0Var, j19, i35, i30, 0, null);
                            if (i29 + 1 == mVar3.f30428b) {
                                g0Var.a(f0Var, null);
                            }
                        } else {
                            f0Var.b(j19, i35, i30, 0, null);
                        }
                        aVar3.f30385e++;
                        this.f30371n = -1;
                        this.f30372o = 0;
                        this.f30373p = 0;
                        this.f30374q = 0;
                        return 0;
                    }
                    c0Var.f6433a = j17;
                    return 1;
                }
                long j20 = this.f30368k - this.f30369l;
                long position3 = oVar.getPosition() + j20;
                q qVar7 = this.f30370m;
                if (qVar7 != null) {
                    oVar.readFully(qVar7.f11343a, this.f30369l, (int) j20);
                    if (this.f30367j == 1718909296) {
                        qVar7.G(8);
                        int f11 = qVar7.f();
                        if (f11 != 1751476579) {
                            if (f11 != 1903435808) {
                                i13 = 0;
                            } else {
                                i13 = 1;
                            }
                        } else {
                            i13 = 2;
                        }
                        if (i13 == 0) {
                            qVar7.H(4);
                            while (true) {
                                if (qVar7.f11345c - qVar7.f11344b > 0) {
                                    int f12 = qVar7.f();
                                    if (f12 != 1751476579) {
                                        if (f12 != 1903435808) {
                                            i13 = 0;
                                        } else {
                                            i13 = 1;
                                        }
                                    } else {
                                        i13 = 2;
                                    }
                                    if (i13 != 0) {
                                        break;
                                    }
                                } else {
                                    i13 = 0;
                                    break;
                                }
                            }
                        }
                        this.f30379w = i13;
                    } else if (!arrayDeque.isEmpty()) {
                        arrayDeque.peek().f30287c.add(new a.b(this.f30367j, qVar7));
                    }
                } else if (j20 < 262144) {
                    oVar.j((int) j20);
                } else {
                    c0Var.f6433a = oVar.getPosition() + j20;
                    z11 = true;
                    k(position3);
                    if (!z11 && this.f30366i != 2) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (!z12) {
                        return 1;
                    }
                }
                z11 = false;
                k(position3);
                if (!z11) {
                }
                z12 = false;
                if (!z12) {
                }
            } else {
                int i36 = this.f30369l;
                q qVar8 = this.f30363e;
                if (i36 == 0) {
                    if (!oVar.c(qVar8.f11343a, 0, 8, true)) {
                        if (this.f30379w == 2 && (this.f30359a & 2) != 0) {
                            f0 t7 = this.f30375r.t(0, 4);
                            n3.b bVar = this.f30380x;
                            if (bVar == null) {
                                mVar = null;
                            } else {
                                mVar = new androidx.media3.common.m(bVar);
                            }
                            i.a aVar4 = new i.a();
                            aVar4.f3986i = mVar;
                            t7.c(new androidx.media3.common.i(aVar4));
                            this.f30375r.o();
                            this.f30375r.l(new d0.b(-9223372036854775807L));
                        }
                        z18 = false;
                        if (z18) {
                            return -1;
                        }
                    } else {
                        this.f30369l = 8;
                        qVar8.G(0);
                        this.f30368k = qVar8.w();
                        this.f30367j = qVar8.f();
                    }
                }
                long j21 = this.f30368k;
                if (j21 == 1) {
                    oVar.readFully(qVar8.f11343a, 8, 8);
                    this.f30369l += 8;
                    this.f30368k = qVar8.z();
                } else if (j21 == 0) {
                    long length4 = oVar.getLength();
                    if (length4 == -1 && (peek = arrayDeque.peek()) != null) {
                        length4 = peek.f30286b;
                    }
                    if (length4 != -1) {
                        this.f30368k = (length4 - oVar.getPosition()) + this.f30369l;
                    }
                }
                long j22 = this.f30368k;
                int i37 = this.f30369l;
                if (j22 >= i37) {
                    int i38 = this.f30367j;
                    if (i38 != 1836019574 && i38 != 1953653099 && i38 != 1835297121 && i38 != 1835626086 && i38 != 1937007212 && i38 != 1701082227 && i38 != 1835365473) {
                        z13 = false;
                    } else {
                        z13 = true;
                    }
                    if (z13) {
                        long position4 = oVar.getPosition();
                        long j23 = this.f30368k;
                        long j24 = this.f30369l;
                        long j25 = (position4 + j23) - j24;
                        if (j23 != j24 && this.f30367j == 1835365473) {
                            qVar.D(8);
                            oVar.l(qVar.f11343a, 0, 8);
                            byte[] bArr2 = b.f30290a;
                            int i39 = qVar.f11344b;
                            qVar.H(4);
                            if (qVar.f() != 1751411826) {
                                i39 += 4;
                            }
                            qVar.G(i39);
                            oVar.j(qVar.f11344b);
                            oVar.i();
                        }
                        arrayDeque.push(new a.C0422a(this.f30367j, j25));
                        if (this.f30368k == this.f30369l) {
                            k(j25);
                        } else {
                            this.f30366i = 0;
                            this.f30369l = 0;
                        }
                        z15 = true;
                    } else {
                        if (i38 != 1835296868 && i38 != 1836476516 && i38 != 1751411826 && i38 != 1937011556 && i38 != 1937011827 && i38 != 1937011571 && i38 != 1668576371 && i38 != 1701606260 && i38 != 1937011555 && i38 != 1937011578 && i38 != 1937013298 && i38 != 1937007471 && i38 != 1668232756 && i38 != 1953196132 && i38 != 1718909296 && i38 != 1969517665 && i38 != 1801812339 && i38 != 1768715124) {
                            z14 = false;
                        } else {
                            z14 = true;
                        }
                        if (z14) {
                            if (i37 == 8) {
                                z16 = true;
                            } else {
                                z16 = false;
                            }
                            ac.g.i(z16);
                            if (this.f30368k <= 2147483647L) {
                                z17 = true;
                            } else {
                                z17 = false;
                            }
                            ac.g.i(z17);
                            q qVar9 = new q((int) this.f30368k);
                            System.arraycopy(qVar8.f11343a, 0, qVar9.f11343a, 0, 8);
                            this.f30370m = qVar9;
                            z15 = true;
                            this.f30366i = 1;
                        } else {
                            long position5 = oVar.getPosition();
                            long j26 = this.f30369l;
                            long j27 = position5 - j26;
                            if (this.f30367j == 1836086884) {
                                this.f30380x = new n3.b(0L, j27, -9223372036854775807L, j27 + j26, this.f30368k - j26);
                            }
                            this.f30370m = null;
                            z15 = true;
                            this.f30366i = 1;
                        }
                    }
                    z18 = z15;
                    if (z18) {
                    }
                } else {
                    throw ParserException.c("Atom size less than header length (unsupported).");
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00d8 A[EDGE_INSN: B:64:0x00d8->B:65:0x00d8 BREAK  A[LOOP:1: B:28:0x006e->B:56:0x00d3], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ec  */
    @Override // b3.d0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final d0.a i(long j10) {
        long j11;
        long j12;
        long j13;
        long j14;
        int i10;
        a[] aVarArr;
        d0.a aVar;
        int a10;
        long j15 = j10;
        a[] aVarArr2 = this.f30376s;
        int length = aVarArr2.length;
        e0 e0Var = e0.f6466c;
        if (length == 0) {
            return new d0.a(e0Var, e0Var);
        }
        int i11 = this.u;
        boolean z10 = false;
        int i12 = -1;
        if (i11 != -1) {
            m mVar = aVarArr2[i11].f30382b;
            int f10 = y.f(mVar.f30432f, j15, false);
            while (true) {
                if (f10 >= 0) {
                    if ((mVar.f30433g[f10] & 1) != 0) {
                        break;
                    }
                    f10--;
                } else {
                    f10 = -1;
                    break;
                }
            }
            if (f10 == -1) {
                f10 = mVar.a(j15);
            }
            if (f10 == -1) {
                return new d0.a(e0Var, e0Var);
            }
            long[] jArr = mVar.f30432f;
            j13 = jArr[f10];
            long[] jArr2 = mVar.f30429c;
            j11 = jArr2[f10];
            if (j13 < j15 && f10 < mVar.f30428b - 1 && (a10 = mVar.a(j15)) != -1 && a10 != f10) {
                j14 = jArr[a10];
                j12 = jArr2[a10];
                i10 = 0;
                while (true) {
                    aVarArr = this.f30376s;
                    if (i10 < aVarArr.length) {
                        break;
                    }
                    if (i10 != this.u) {
                        m mVar2 = aVarArr[i10].f30382b;
                        int f11 = y.f(mVar2.f30432f, j13, z10);
                        while (true) {
                            if (f11 >= 0) {
                                if ((mVar2.f30433g[f11] & 1) != 0) {
                                    break;
                                }
                                f11--;
                            } else {
                                f11 = i12;
                                break;
                            }
                        }
                        if (f11 == i12) {
                            f11 = mVar2.a(j13);
                        }
                        if (f11 != i12) {
                            j11 = Math.min(mVar2.f30429c[f11], j11);
                        }
                        if (j14 != -9223372036854775807L) {
                            int f12 = y.f(mVar2.f30432f, j14, false);
                            while (true) {
                                if (f12 >= 0) {
                                    if ((mVar2.f30433g[f12] & 1) != 0) {
                                        break;
                                    }
                                    f12--;
                                } else {
                                    f12 = -1;
                                    break;
                                }
                            }
                            if (f12 == -1) {
                                f12 = mVar2.a(j14);
                            }
                            if (f12 != -1) {
                                j12 = Math.min(mVar2.f30429c[f12], j12);
                            }
                        }
                    }
                    i10++;
                    z10 = false;
                    i12 = -1;
                }
                e0 e0Var2 = new e0(j13, j11);
                if (j14 != -9223372036854775807L) {
                    aVar = new d0.a(e0Var2, e0Var2);
                } else {
                    aVar = new d0.a(e0Var2, new e0(j14, j12));
                }
                return aVar;
            }
            j15 = j13;
        } else {
            j11 = Long.MAX_VALUE;
        }
        j12 = -1;
        j13 = j15;
        j14 = -9223372036854775807L;
        i10 = 0;
        while (true) {
            aVarArr = this.f30376s;
            if (i10 < aVarArr.length) {
            }
            i10++;
            z10 = false;
            i12 = -1;
        }
        e0 e0Var22 = new e0(j13, j11);
        if (j14 != -9223372036854775807L) {
        }
        return aVar;
    }

    @Override // b3.d0
    public final long j() {
        return this.f30378v;
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x01b5, code lost:
    
        r7 = -1;
        r6 = -1;
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ba, code lost:
    
        r8 = r4.f11344b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01bc, code lost:
    
        if (r8 >= r10) goto L358;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x01be, code lost:
    
        r12 = r4.f();
        r8 = r4.f();
        r20 = r9;
        r4.H(4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x01d1, code lost:
    
        if (r8 != 1835360622) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x01d3, code lost:
    
        r0 = r4.q(r12 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x01f3, code lost:
    
        r9 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01dd, code lost:
    
        if (r8 != 1851878757) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01df, code lost:
    
        r2 = r4.q(r12 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x01e9, code lost:
    
        if (r8 != 1684108385) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x01eb, code lost:
    
        r7 = r12;
        r6 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x01ee, code lost:
    
        r4.H(r12 - 12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x01f6, code lost:
    
        r20 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x01f8, code lost:
    
        if (r0 == null) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x01fa, code lost:
    
        if (r2 == null) goto L154;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x01fd, code lost:
    
        if (r6 != (-1)) goto L115;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x0201, code lost:
    
        r4.G(r6);
        r4.H(16);
        r2 = new m3.i(r0, r2, r4.q(r7 - 16));
     */
    /* JADX WARN: Code restructure failed: missing block: B:125:0x02ad, code lost:
    
        r2 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:126:0x0217, code lost:
    
        r20 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:127:0x029a, code lost:
    
        d2.k.b("MetadataUtil", "Skipped unknown metadata entry: " + s3.a.a(r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x00c8, code lost:
    
        r6 = s3.f.f(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x00cc, code lost:
    
        if (r6 <= 0) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:132:0x00d0, code lost:
    
        if (r6 > 192) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x00d2, code lost:
    
        r6 = s3.f.f30358a[r6 - 1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:134:0x00da, code lost:
    
        if (r6 == null) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x00dc, code lost:
    
        r2 = new m3.l("TCON", null, xd.t.w(r6));
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x00e7, code lost:
    
        d2.k.f("MetadataUtil", "Failed to parse standard genre code");
        r20 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x00d9, code lost:
    
        r6 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x022c, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x02ce, code lost:
    
        r4.G(r10);
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x02d1, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x021b, code lost:
    
        r20 = r9;
        r7 = 16777215 & r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x0224, code lost:
    
        if (r7 != 6516084) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x0226, code lost:
    
        r2 = s3.f.a(r6, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x0232, code lost:
    
        if (r7 == 7233901) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x0237, code lost:
    
        if (r7 != 7631467) goto L127;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x023e, code lost:
    
        if (r7 == 6516589) goto L155;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x0243, code lost:
    
        if (r7 != 7828084) goto L132;
     */
    /* JADX WARN: Code restructure failed: missing block: B:158:0x024a, code lost:
    
        if (r7 != 6578553) goto L135;
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x024c, code lost:
    
        r2 = s3.f.d(r6, r4, "TDRC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x0257, code lost:
    
        if (r7 != 4280916) goto L138;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x0259, code lost:
    
        r2 = s3.f.d(r6, r4, "TPE1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x0263, code lost:
    
        if (r7 != 7630703) goto L141;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x0265, code lost:
    
        r2 = s3.f.d(r6, r4, "TSSE");
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x026f, code lost:
    
        if (r7 != 6384738) goto L144;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x0271, code lost:
    
        r2 = s3.f.d(r6, r4, "TALB");
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x027b, code lost:
    
        if (r7 != 7108978) goto L147;
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x027d, code lost:
    
        r2 = s3.f.d(r6, r4, "USLT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x0287, code lost:
    
        if (r7 != 6776174) goto L150;
     */
    /* JADX WARN: Code restructure failed: missing block: B:174:0x0289, code lost:
    
        r2 = s3.f.d(r6, r4, "TCON");
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0291, code lost:
    
        if (r7 != 6779504) goto L153;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x0293, code lost:
    
        r2 = s3.f.d(r6, r4, "TIT1");
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x02af, code lost:
    
        r2 = s3.f.d(r6, r4, "TCOM");
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x02b6, code lost:
    
        r2 = s3.f.d(r6, r4, "TIT2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x02d2, code lost:
    
        r17 = r0;
        r18 = r2;
        r20 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x02dc, code lost:
    
        if (r5.isEmpty() == false) goto L166;
     */
    /* JADX WARN: Code restructure failed: missing block: B:183:0x02df, code lost:
    
        r0 = new androidx.media3.common.m(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0090, code lost:
    
        r4.G(r7);
        r7 = r7 + r8;
        r4.H(r10);
        r5 = new java.util.ArrayList();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009c, code lost:
    
        r6 = r4.f11344b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x009e, code lost:
    
        if (r6 >= r7) goto L355;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00a0, code lost:
    
        r10 = r4.f() + r6;
        r6 = r4.f();
        r12 = (r6 >> 24) & 255;
        r16 = r7;
        r17 = r0;
        r18 = r2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00bb, code lost:
    
        if (r12 == 169) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00bf, code lost:
    
        if (r12 != 253) goto L36;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c6, code lost:
    
        if (r6 != 1735291493) goto L47;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00f0, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00f4, code lost:
    
        if (r6 != 1684632427) goto L51;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00f6, code lost:
    
        r2 = s3.f.c(r6, r4, "TPOS");
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00fc, code lost:
    
        r20 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x02bf, code lost:
    
        if (r2 == null) goto L357;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x02c1, code lost:
    
        r5.add(r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x02c4, code lost:
    
        r7 = r16;
        r0 = r17;
        r2 = r18;
        r9 = r20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0103, code lost:
    
        if (r6 != 1953655662) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0105, code lost:
    
        r2 = s3.f.c(r6, r4, "TRCK");
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x010f, code lost:
    
        if (r6 != 1953329263) goto L57;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0111, code lost:
    
        r2 = s3.f.e(r6, "TBPM", r4, true, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x011d, code lost:
    
        if (r6 != 1668311404) goto L60;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x011f, code lost:
    
        r2 = s3.f.e(r6, "TCMP", r4, true, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x012a, code lost:
    
        if (r6 != 1668249202) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x012c, code lost:
    
        r2 = s3.f.b(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0134, code lost:
    
        if (r6 != 1631670868) goto L66;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0136, code lost:
    
        r2 = s3.f.d(r6, r4, "TPE2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x0140, code lost:
    
        if (r6 != 1936682605) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x0142, code lost:
    
        r2 = s3.f.d(r6, r4, "TSOT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x014c, code lost:
    
        if (r6 != 1936679276) goto L72;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x014e, code lost:
    
        r2 = s3.f.d(r6, r4, "TSO2");
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x0158, code lost:
    
        if (r6 != 1936679282) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x015a, code lost:
    
        r2 = s3.f.d(r6, r4, "TSOA");
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0164, code lost:
    
        if (r6 != 1936679265) goto L78;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0166, code lost:
    
        r2 = s3.f.d(r6, r4, "TSOP");
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0170, code lost:
    
        if (r6 != 1936679791) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0172, code lost:
    
        r2 = s3.f.d(r6, r4, "TSOC");
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x017c, code lost:
    
        if (r6 != 1920233063) goto L84;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x017e, code lost:
    
        r2 = s3.f.e(r6, "ITUNESADVISORY", r4, false, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x018a, code lost:
    
        if (r6 != 1885823344) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x018c, code lost:
    
        r2 = s3.f.e(r6, "ITUNESGAPLESS", r4, false, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0199, code lost:
    
        if (r6 != 1936683886) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x019b, code lost:
    
        r2 = s3.f.d(r6, r4, "TVSHOWSORT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x01a6, code lost:
    
        if (r6 != 1953919848) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x01a8, code lost:
    
        r2 = s3.f.d(r6, r4, "TVSHOW");
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01b3, code lost:
    
        if (r6 != 757935405) goto L116;
     */
    /* JADX WARN: Removed duplicated region for block: B:260:0x047a  */
    /* JADX WARN: Removed duplicated region for block: B:263:0x049a  */
    /* JADX WARN: Removed duplicated region for block: B:344:0x0608 A[LOOP:12: B:342:0x0605->B:344:0x0608, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:374:0x047c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void k(long j10) {
        boolean z10;
        ArrayDeque<a.C0422a> arrayDeque;
        ArrayList arrayList;
        boolean z11;
        androidx.media3.common.m mVar;
        androidx.media3.common.m mVar2;
        androidx.media3.common.m mVar3;
        boolean z12;
        int size;
        int i10;
        a[] aVarArr;
        int i11;
        int i12;
        ArrayList arrayList2;
        int i13;
        int i14;
        androidx.media3.common.m mVar4;
        int i15;
        m.b[] bVarArr;
        androidx.media3.common.m mVar5;
        androidx.media3.common.m mVar6;
        int i16;
        ArrayList arrayList3;
        androidx.media3.common.m mVar7;
        androidx.media3.common.m mVar8;
        androidx.media3.common.m[] mVarArr;
        boolean z13;
        int i17;
        int i18;
        n3.a aVar;
        ArrayDeque<a.C0422a> arrayDeque2;
        ArrayList arrayList4;
        boolean z14;
        float f10;
        while (true) {
            ArrayDeque<a.C0422a> arrayDeque3 = this.f30364f;
            if (arrayDeque3.isEmpty() || arrayDeque3.peek().f30286b != j10) {
                break;
            }
            a.C0422a pop = arrayDeque3.pop();
            if (pop.f30285a == 1836019574) {
                ArrayList arrayList5 = new ArrayList();
                if (this.f30379w == 1) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                v vVar = new v();
                a.b c10 = pop.c(1969517665);
                int i19 = 1768715124;
                int i20 = 1751411826;
                int i21 = 1835365473;
                int i22 = 4;
                int i23 = 8;
                if (c10 != null) {
                    byte[] bArr = b.f30290a;
                    q qVar = c10.f30289b;
                    qVar.G(8);
                    androidx.media3.common.m mVar9 = null;
                    androidx.media3.common.m mVar10 = null;
                    while (true) {
                        int i24 = qVar.f11345c;
                        int i25 = qVar.f11344b;
                        if (i24 - i25 < i23) {
                            break;
                        }
                        int f11 = qVar.f();
                        int i26 = i19;
                        int f12 = qVar.f();
                        if (f12 == i21) {
                            qVar.G(i25);
                            int i27 = i25 + f11;
                            qVar.H(i23);
                            int i28 = qVar.f11344b;
                            qVar.H(i22);
                            if (qVar.f() != i20) {
                                i28 += 4;
                            }
                            qVar.G(i28);
                            int i29 = i26;
                            while (true) {
                                int i30 = qVar.f11344b;
                                if (i30 < i27) {
                                    int f13 = qVar.f();
                                    if (qVar.f() == i29) {
                                        break;
                                    }
                                    qVar.G(i30 + f13);
                                    i29 = 1768715124;
                                    i23 = 8;
                                } else {
                                    arrayDeque2 = arrayDeque3;
                                    arrayList4 = arrayList5;
                                    z14 = z10;
                                    break;
                                }
                            }
                            androidx.media3.common.m mVar11 = null;
                            mVar9 = mVar11;
                        } else {
                            arrayDeque2 = arrayDeque3;
                            arrayList4 = arrayList5;
                            z14 = z10;
                            if (f12 == 1936553057) {
                                qVar.G(i25);
                                int i31 = i25 + f11;
                                qVar.H(12);
                                while (true) {
                                    int i32 = qVar.f11344b;
                                    if (i32 >= i31) {
                                        break;
                                    }
                                    int f14 = qVar.f();
                                    if (qVar.f() == 1935766900) {
                                        if (f14 >= 14) {
                                            qVar.H(5);
                                            int v4 = qVar.v();
                                            if (v4 == 12 || v4 == 13) {
                                                if (v4 == 12) {
                                                    f10 = 240.0f;
                                                } else {
                                                    f10 = 120.0f;
                                                }
                                                qVar.H(1);
                                                mVar10 = new androidx.media3.common.m(new n3.d(qVar.v(), f10));
                                            }
                                        }
                                    } else {
                                        qVar.G(i32 + f14);
                                    }
                                }
                                mVar10 = null;
                            }
                        }
                        qVar.G(i25 + f11);
                        i22 = 4;
                        i19 = 1768715124;
                        i20 = 1751411826;
                        i21 = 1835365473;
                        i23 = 8;
                        arrayDeque3 = arrayDeque2;
                        arrayList5 = arrayList4;
                        z10 = z14;
                    }
                    arrayDeque = arrayDeque3;
                    arrayList = arrayList5;
                    z11 = z10;
                    Pair create = Pair.create(mVar9, mVar10);
                    mVar2 = (androidx.media3.common.m) create.first;
                    mVar = (androidx.media3.common.m) create.second;
                    if (mVar2 != null) {
                        vVar.b(mVar2);
                    }
                    i21 = 1835365473;
                } else {
                    arrayDeque = arrayDeque3;
                    arrayList = arrayList5;
                    z11 = z10;
                    mVar = null;
                    mVar2 = null;
                }
                a.C0422a b9 = pop.b(i21);
                if (b9 != null) {
                    byte[] bArr2 = b.f30290a;
                    a.b c11 = b9.c(1751411826);
                    a.b c12 = b9.c(1801812339);
                    a.b c13 = b9.c(1768715124);
                    if (c11 != null && c12 != null && c13 != null) {
                        q qVar2 = c11.f30289b;
                        qVar2.G(16);
                        if (qVar2.f() == 1835299937) {
                            q qVar3 = c12.f30289b;
                            qVar3.G(12);
                            int f15 = qVar3.f();
                            String[] strArr = new String[f15];
                            for (int i33 = 0; i33 < f15; i33++) {
                                int f16 = qVar3.f();
                                qVar3.H(4);
                                strArr[i33] = qVar3.s(f16 - 8);
                            }
                            int i34 = 8;
                            q qVar4 = c13.f30289b;
                            qVar4.G(8);
                            ArrayList arrayList6 = new ArrayList();
                            while (true) {
                                int i35 = qVar4.f11345c;
                                int i36 = qVar4.f11344b;
                                if (i35 - i36 <= i34) {
                                    break;
                                }
                                int f17 = qVar4.f();
                                int f18 = qVar4.f() - 1;
                                if (f18 >= 0 && f18 < f15) {
                                    String str = strArr[f18];
                                    int i37 = i36 + f17;
                                    while (true) {
                                        int i38 = qVar4.f11344b;
                                        if (i38 < i37) {
                                            int f19 = qVar4.f();
                                            i18 = f15;
                                            if (qVar4.f() == 1684108385) {
                                                int f20 = qVar4.f();
                                                int f21 = qVar4.f();
                                                int i39 = f19 - 16;
                                                byte[] bArr3 = new byte[i39];
                                                qVar4.d(bArr3, 0, i39);
                                                aVar = new n3.a(str, bArr3, f21, f20);
                                                break;
                                            }
                                            qVar4.G(i38 + f19);
                                            f15 = i18;
                                        } else {
                                            i18 = f15;
                                            aVar = null;
                                            break;
                                        }
                                    }
                                    if (aVar != null) {
                                        arrayList6.add(aVar);
                                    }
                                } else {
                                    i18 = f15;
                                    androidx.activity.b.n("Skipped metadata with unknown key index: ", f18, "AtomParsers");
                                }
                                qVar4.G(i36 + f17);
                                i34 = 8;
                                f15 = i18;
                            }
                            if (!arrayList6.isEmpty()) {
                                mVar3 = new androidx.media3.common.m(arrayList6);
                                androidx.media3.common.m mVar12 = mVar3;
                                if ((this.f30359a & 1) == 0) {
                                    z12 = true;
                                } else {
                                    z12 = false;
                                }
                                long j11 = -9223372036854775807L;
                                int i40 = -1;
                                ArrayList e10 = b.e(pop, vVar, -9223372036854775807L, null, z12, z11, new x());
                                size = e10.size();
                                i10 = 0;
                                int i41 = -1;
                                while (i10 < size) {
                                    m mVar13 = (m) e10.get(i10);
                                    if (mVar13.f30428b == 0) {
                                        mVar5 = mVar;
                                        mVar6 = mVar2;
                                        arrayList2 = e10;
                                        i13 = size;
                                        arrayList3 = arrayList;
                                    } else {
                                        j jVar = mVar13.f30427a;
                                        long j12 = jVar.f30400e;
                                        if (j12 == -9223372036854775807L) {
                                            j12 = mVar13.h;
                                        }
                                        long max = Math.max(j11, j12);
                                        arrayList2 = e10;
                                        p pVar = this.f30375r;
                                        i13 = size;
                                        int i42 = jVar.f30397b;
                                        a aVar2 = new a(jVar, mVar13, pVar.t(i10, i42));
                                        androidx.media3.common.i iVar = jVar.f30401f;
                                        boolean equals = "audio/true-hd".equals(iVar.f3973t);
                                        int i43 = mVar13.f30431e;
                                        if (equals) {
                                            i14 = i43 * 16;
                                        } else {
                                            i14 = i43 + 30;
                                        }
                                        i.a aVar3 = new i.a(iVar);
                                        aVar3.f3989l = i14;
                                        if (i42 == 2 && j12 > 0 && (i17 = mVar13.f30428b) > 1) {
                                            aVar3.f3995r = i17 / (((float) j12) / 1000000.0f);
                                        }
                                        if (i42 == 1) {
                                            int i44 = vVar.f6542a;
                                            if (i44 != -1 && vVar.f6543b != -1) {
                                                z13 = true;
                                            } else {
                                                z13 = false;
                                            }
                                            if (z13) {
                                                aVar3.A = i44;
                                                aVar3.B = vVar.f6543b;
                                            }
                                        }
                                        androidx.media3.common.m[] mVarArr2 = new androidx.media3.common.m[2];
                                        mVarArr2[0] = mVar;
                                        ArrayList arrayList7 = this.h;
                                        if (arrayList7.isEmpty()) {
                                            i15 = 1;
                                            mVar4 = null;
                                        } else {
                                            mVar4 = new androidx.media3.common.m(arrayList7);
                                            i15 = 1;
                                        }
                                        mVarArr2[i15] = mVar4;
                                        androidx.media3.common.m mVar14 = new androidx.media3.common.m(new m.b[0]);
                                        if (i42 == i15) {
                                            if (mVar2 != null) {
                                                mVar14 = mVar2;
                                            }
                                        } else if (i42 == 2 && mVar12 != null) {
                                            int i45 = 0;
                                            while (true) {
                                                m.b[] bVarArr2 = mVar12.f4174a;
                                                if (i45 >= bVarArr2.length) {
                                                    break;
                                                }
                                                m.b bVar = bVarArr2[i45];
                                                if (bVar instanceof n3.a) {
                                                    n3.a aVar4 = (n3.a) bVar;
                                                    if ("com.android.capture.fps".equals(aVar4.f23964a)) {
                                                        mVar14 = new androidx.media3.common.m(aVar4);
                                                        break;
                                                    }
                                                }
                                                i45++;
                                            }
                                        }
                                        int i46 = 0;
                                        while (true) {
                                            bVarArr = mVar14.f4174a;
                                            if (i46 >= 2) {
                                                break;
                                            }
                                            androidx.media3.common.m mVar15 = mVarArr2[i46];
                                            if (mVar15 != null) {
                                                m.b[] bVarArr3 = mVar15.f4174a;
                                                if (bVarArr3.length != 0) {
                                                    int i47 = y.f11361a;
                                                    mVar7 = mVar;
                                                    mVar8 = mVar2;
                                                    Object[] copyOf = Arrays.copyOf(bVarArr, bVarArr.length + bVarArr3.length);
                                                    mVarArr = mVarArr2;
                                                    System.arraycopy(bVarArr3, 0, copyOf, bVarArr.length, bVarArr3.length);
                                                    mVar14 = new androidx.media3.common.m(mVar14.f4175b, (m.b[]) copyOf);
                                                    i46++;
                                                    mVar = mVar7;
                                                    mVar2 = mVar8;
                                                    mVarArr2 = mVarArr;
                                                }
                                            }
                                            mVar7 = mVar;
                                            mVar8 = mVar2;
                                            mVarArr = mVarArr2;
                                            i46++;
                                            mVar = mVar7;
                                            mVar2 = mVar8;
                                            mVarArr2 = mVarArr;
                                        }
                                        mVar5 = mVar;
                                        mVar6 = mVar2;
                                        if (bVarArr.length > 0) {
                                            aVar3.f3986i = mVar14;
                                        }
                                        aVar2.f30383c.c(new androidx.media3.common.i(aVar3));
                                        if (i42 == 2) {
                                            i16 = -1;
                                            if (i41 == -1) {
                                                i41 = arrayList.size();
                                            }
                                        } else {
                                            i16 = -1;
                                        }
                                        arrayList3 = arrayList;
                                        arrayList3.add(aVar2);
                                        i40 = i16;
                                        j11 = max;
                                    }
                                    i10++;
                                    arrayList = arrayList3;
                                    e10 = arrayList2;
                                    size = i13;
                                    mVar = mVar5;
                                    mVar2 = mVar6;
                                }
                                long j13 = 0;
                                this.u = i41;
                                this.f30378v = j11;
                                aVarArr = (a[]) arrayList.toArray(new a[0]);
                                this.f30376s = aVarArr;
                                long[][] jArr = new long[aVarArr.length];
                                int[] iArr = new int[aVarArr.length];
                                long[] jArr2 = new long[aVarArr.length];
                                boolean[] zArr = new boolean[aVarArr.length];
                                for (i11 = 0; i11 < aVarArr.length; i11++) {
                                    jArr[i11] = new long[aVarArr[i11].f30382b.f30428b];
                                    jArr2[i11] = aVarArr[i11].f30382b.f30432f[0];
                                }
                                i12 = 0;
                                while (i12 < aVarArr.length) {
                                    long j14 = Long.MAX_VALUE;
                                    int i48 = i40;
                                    for (int i49 = 0; i49 < aVarArr.length; i49++) {
                                        if (!zArr[i49]) {
                                            long j15 = jArr2[i49];
                                            if (j15 <= j14) {
                                                i48 = i49;
                                                j14 = j15;
                                            }
                                        }
                                    }
                                    int i50 = iArr[i48];
                                    long[] jArr3 = jArr[i48];
                                    jArr3[i50] = j13;
                                    m mVar16 = aVarArr[i48].f30382b;
                                    j13 += mVar16.f30430d[i50];
                                    int i51 = i50 + 1;
                                    iArr[i48] = i51;
                                    if (i51 < jArr3.length) {
                                        jArr2[i48] = mVar16.f30432f[i51];
                                    } else {
                                        zArr[i48] = true;
                                        i12++;
                                    }
                                }
                                this.f30377t = jArr;
                                this.f30375r.o();
                                this.f30375r.l(this);
                                arrayDeque.clear();
                                this.f30366i = 2;
                            }
                        }
                    }
                }
                mVar3 = null;
                androidx.media3.common.m mVar122 = mVar3;
                if ((this.f30359a & 1) == 0) {
                }
                long j112 = -9223372036854775807L;
                int i402 = -1;
                ArrayList e102 = b.e(pop, vVar, -9223372036854775807L, null, z12, z11, new x());
                size = e102.size();
                i10 = 0;
                int i412 = -1;
                while (i10 < size) {
                }
                long j132 = 0;
                this.u = i412;
                this.f30378v = j112;
                aVarArr = (a[]) arrayList.toArray(new a[0]);
                this.f30376s = aVarArr;
                long[][] jArr4 = new long[aVarArr.length];
                int[] iArr2 = new int[aVarArr.length];
                long[] jArr22 = new long[aVarArr.length];
                boolean[] zArr2 = new boolean[aVarArr.length];
                while (i11 < aVarArr.length) {
                }
                i12 = 0;
                while (i12 < aVarArr.length) {
                }
                this.f30377t = jArr4;
                this.f30375r.o();
                this.f30375r.l(this);
                arrayDeque.clear();
                this.f30366i = 2;
            } else if (!arrayDeque3.isEmpty()) {
                arrayDeque3.peek().f30288d.add(pop);
            }
        }
        if (this.f30366i != 2) {
            this.f30366i = 0;
            this.f30369l = 0;
        }
    }

    public g(int i10) {
        this.f30359a = 0;
        this.f30366i = 0;
        this.f30365g = new i();
        this.h = new ArrayList();
        this.f30363e = new q(16);
        this.f30364f = new ArrayDeque<>();
        this.f30360b = new q(a0.f6390a);
        this.f30361c = new q(4);
        this.f30362d = new q();
        this.f30371n = -1;
        this.f30375r = p.f6524j;
        this.f30376s = new a[0];
    }

    @Override // b3.n
    public final void a() {
    }
}
