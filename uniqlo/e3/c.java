package e3;

import a2.j;
import androidx.media3.common.ParserException;
import androidx.media3.common.m;
import b3.c0;
import b3.d0;
import b3.f0;
import b3.i;
import b3.i0;
import b3.n;
import b3.o;
import b3.p;
import b3.r;
import b3.s;
import b3.t;
import b3.u;
import b3.x;
import d2.q;
import d2.y;
import java.util.Arrays;
import m3.g;

/* compiled from: FlacExtractor.java */
/* loaded from: classes.dex */
public final class c implements n {

    /* renamed from: e, reason: collision with root package name */
    public p f12434e;

    /* renamed from: f, reason: collision with root package name */
    public f0 f12435f;
    public m h;

    /* renamed from: i, reason: collision with root package name */
    public u f12437i;

    /* renamed from: j, reason: collision with root package name */
    public int f12438j;

    /* renamed from: k, reason: collision with root package name */
    public int f12439k;

    /* renamed from: l, reason: collision with root package name */
    public a f12440l;

    /* renamed from: m, reason: collision with root package name */
    public int f12441m;

    /* renamed from: n, reason: collision with root package name */
    public long f12442n;

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f12430a = new byte[42];

    /* renamed from: b, reason: collision with root package name */
    public final q f12431b = new q(new byte[32768], 0);

    /* renamed from: c, reason: collision with root package name */
    public final boolean f12432c = false;

    /* renamed from: d, reason: collision with root package name */
    public final r.a f12433d = new r.a();

    /* renamed from: g, reason: collision with root package name */
    public int f12436g = 0;

    @Override // b3.n
    public final void c(p pVar) {
        this.f12434e = pVar;
        this.f12435f = pVar.t(0, 1);
        pVar.o();
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        long j12 = 0;
        if (j10 == 0) {
            this.f12436g = 0;
        } else {
            a aVar = this.f12440l;
            if (aVar != null) {
                aVar.c(j11);
            }
        }
        if (j11 != 0) {
            j12 = -1;
        }
        this.f12442n = j12;
        this.f12441m = 0;
        this.f12431b.D(0);
    }

    @Override // b3.n
    public final boolean g(o oVar) {
        m a10 = new x().a(oVar, g.f23084b);
        if (a10 != null) {
            int length = a10.f4174a.length;
        }
        q qVar = new q(4);
        ((i) oVar).d(qVar.f11343a, 0, 4, false);
        if (qVar.w() != 1716281667) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v4, types: [boolean, int] */
    @Override // b3.n
    public final int h(o oVar, c0 c0Var) {
        j jVar;
        m mVar;
        u uVar;
        m mVar2;
        d0 bVar;
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        int i10 = this.f12436g;
        m mVar3 = null;
        boolean z13 = true;
        ?? r52 = 0;
        if (i10 != 0) {
            byte[] bArr = this.f12430a;
            if (i10 != 1) {
                int i11 = 3;
                int i12 = 4;
                if (i10 != 2) {
                    int i13 = 7;
                    int i14 = 6;
                    if (i10 != 3) {
                        long j11 = 0;
                        if (i10 != 4) {
                            if (i10 == 5) {
                                this.f12435f.getClass();
                                this.f12437i.getClass();
                                a aVar = this.f12440l;
                                if (aVar != null) {
                                    if (aVar.f6446c != null) {
                                        z12 = true;
                                    } else {
                                        z12 = false;
                                    }
                                    if (z12) {
                                        return aVar.a(oVar, c0Var);
                                    }
                                }
                                if (this.f12442n == -1) {
                                    u uVar2 = this.f12437i;
                                    oVar.i();
                                    oVar.f(1);
                                    byte[] bArr2 = new byte[1];
                                    oVar.l(bArr2, 0, 1);
                                    if ((bArr2[0] & 1) == 1) {
                                        z11 = true;
                                    } else {
                                        z11 = false;
                                    }
                                    oVar.f(2);
                                    if (!z11) {
                                        i13 = 6;
                                    }
                                    q qVar = new q(i13);
                                    byte[] bArr3 = qVar.f11343a;
                                    int i15 = 0;
                                    while (i15 < i13) {
                                        int h = oVar.h(bArr3, 0 + i15, i13 - i15);
                                        if (h == -1) {
                                            break;
                                        }
                                        i15 += h;
                                    }
                                    qVar.F(i15);
                                    oVar.i();
                                    try {
                                        j11 = qVar.B();
                                        if (!z11) {
                                            j11 *= uVar2.f6529b;
                                        }
                                    } catch (NumberFormatException unused) {
                                        z13 = false;
                                    }
                                    if (z13) {
                                        this.f12442n = j11;
                                        return 0;
                                    }
                                    throw ParserException.a(null, null);
                                }
                                q qVar2 = this.f12431b;
                                int i16 = qVar2.f11345c;
                                if (i16 < 32768) {
                                    int read = oVar.read(qVar2.f11343a, i16, 32768 - i16);
                                    if (read != -1) {
                                        z13 = false;
                                    }
                                    if (!z13) {
                                        qVar2.F(i16 + read);
                                    } else if (qVar2.f11345c - qVar2.f11344b == 0) {
                                        long j12 = this.f12442n * 1000000;
                                        u uVar3 = this.f12437i;
                                        int i17 = y.f11361a;
                                        this.f12435f.b(j12 / uVar3.f6532e, 1, this.f12441m, 0, null);
                                        return -1;
                                    }
                                } else {
                                    z13 = false;
                                }
                                int i18 = qVar2.f11344b;
                                int i19 = this.f12441m;
                                int i20 = this.f12438j;
                                if (i19 < i20) {
                                    qVar2.H(Math.min(i20 - i19, qVar2.f11345c - i18));
                                }
                                this.f12437i.getClass();
                                int i21 = qVar2.f11344b;
                                while (true) {
                                    int i22 = qVar2.f11345c - 16;
                                    r.a aVar2 = this.f12433d;
                                    if (i21 <= i22) {
                                        qVar2.G(i21);
                                        if (r.a(qVar2, this.f12437i, this.f12439k, aVar2)) {
                                            qVar2.G(i21);
                                            j10 = aVar2.f6525a;
                                            break;
                                        }
                                        i21++;
                                    } else {
                                        if (z13) {
                                            while (true) {
                                                int i23 = qVar2.f11345c;
                                                if (i21 <= i23 - this.f12438j) {
                                                    qVar2.G(i21);
                                                    try {
                                                        z10 = r.a(qVar2, this.f12437i, this.f12439k, aVar2);
                                                    } catch (IndexOutOfBoundsException unused2) {
                                                        z10 = false;
                                                    }
                                                    if (qVar2.f11344b > qVar2.f11345c) {
                                                        z10 = false;
                                                    }
                                                    if (z10) {
                                                        qVar2.G(i21);
                                                        j10 = aVar2.f6525a;
                                                        break;
                                                    }
                                                    i21++;
                                                } else {
                                                    qVar2.G(i23);
                                                    break;
                                                }
                                            }
                                        } else {
                                            qVar2.G(i21);
                                        }
                                        j10 = -1;
                                    }
                                }
                                int i24 = qVar2.f11344b - i18;
                                qVar2.G(i18);
                                this.f12435f.a(i24, qVar2);
                                int i25 = this.f12441m + i24;
                                this.f12441m = i25;
                                if (j10 != -1) {
                                    long j13 = this.f12442n * 1000000;
                                    u uVar4 = this.f12437i;
                                    int i26 = y.f11361a;
                                    this.f12435f.b(j13 / uVar4.f6532e, 1, i25, 0, null);
                                    this.f12441m = 0;
                                    this.f12442n = j10;
                                }
                                int i27 = qVar2.f11345c;
                                int i28 = qVar2.f11344b;
                                int i29 = i27 - i28;
                                if (i29 >= 16) {
                                    return 0;
                                }
                                byte[] bArr4 = qVar2.f11343a;
                                System.arraycopy(bArr4, i28, bArr4, 0, i29);
                                qVar2.G(0);
                                qVar2.F(i29);
                                return 0;
                            }
                            throw new IllegalStateException();
                        }
                        oVar.i();
                        q qVar3 = new q(2);
                        oVar.l(qVar3.f11343a, 0, 2);
                        int A = qVar3.A();
                        if ((A >> 2) == 16382) {
                            oVar.i();
                            this.f12439k = A;
                            p pVar = this.f12434e;
                            int i30 = y.f11361a;
                            long position = oVar.getPosition();
                            long length = oVar.getLength();
                            this.f12437i.getClass();
                            u uVar5 = this.f12437i;
                            if (uVar5.f6537k != null) {
                                bVar = new t(uVar5, position);
                            } else if (length != -1 && uVar5.f6536j > 0) {
                                a aVar3 = new a(uVar5, this.f12439k, position, length);
                                this.f12440l = aVar3;
                                bVar = aVar3.f6444a;
                            } else {
                                bVar = new d0.b(uVar5.b());
                            }
                            pVar.l(bVar);
                            this.f12436g = 5;
                            return 0;
                        }
                        oVar.i();
                        throw ParserException.a("First frame does not start with sync code.", null);
                    }
                    u uVar6 = this.f12437i;
                    boolean z14 = false;
                    while (!z14) {
                        oVar.i();
                        d2.p pVar2 = new d2.p(new byte[i12], i12);
                        oVar.l(pVar2.f11336a, r52, i12);
                        boolean f10 = pVar2.f();
                        int g4 = pVar2.g(i13);
                        int g10 = pVar2.g(24) + i12;
                        if (g4 == 0) {
                            byte[] bArr5 = new byte[38];
                            oVar.readFully(bArr5, r52, 38);
                            uVar6 = new u(bArr5, i12);
                        } else if (uVar6 != null) {
                            if (g4 == i11) {
                                q qVar4 = new q(g10);
                                oVar.readFully(qVar4.f11343a, r52, g10);
                                uVar = new u(uVar6.f6528a, uVar6.f6529b, uVar6.f6530c, uVar6.f6531d, uVar6.f6532e, uVar6.f6534g, uVar6.h, uVar6.f6536j, s.a(qVar4), uVar6.f6538l);
                            } else {
                                m mVar4 = uVar6.f6538l;
                                if (g4 == 4) {
                                    q qVar5 = new q(g10);
                                    oVar.readFully(qVar5.f11343a, r52, g10);
                                    qVar5.H(4);
                                    m a10 = i0.a(Arrays.asList(i0.b(qVar5, r52, r52).f6504a));
                                    if (mVar4 == null) {
                                        mVar2 = a10;
                                    } else {
                                        if (a10 != null) {
                                            m.b[] bVarArr = a10.f4174a;
                                            if (bVarArr.length != 0) {
                                                int i31 = y.f11361a;
                                                m.b[] bVarArr2 = mVar4.f4174a;
                                                Object[] copyOf = Arrays.copyOf(bVarArr2, bVarArr2.length + bVarArr.length);
                                                System.arraycopy(bVarArr, r52, copyOf, bVarArr2.length, bVarArr.length);
                                                mVar4 = new m(mVar4.f4175b, (m.b[]) copyOf);
                                            }
                                        }
                                        mVar2 = mVar4;
                                    }
                                    uVar = new u(uVar6.f6528a, uVar6.f6529b, uVar6.f6530c, uVar6.f6531d, uVar6.f6532e, uVar6.f6534g, uVar6.h, uVar6.f6536j, uVar6.f6537k, mVar2);
                                } else if (g4 == i14) {
                                    q qVar6 = new q(g10);
                                    oVar.readFully(qVar6.f11343a, 0, g10);
                                    qVar6.H(4);
                                    m mVar5 = new m(xd.t.w(k3.a.a(qVar6)));
                                    if (mVar4 == null) {
                                        mVar = mVar5;
                                    } else {
                                        m.b[] bVarArr3 = mVar5.f4174a;
                                        if (bVarArr3.length != 0) {
                                            int i32 = y.f11361a;
                                            m.b[] bVarArr4 = mVar4.f4174a;
                                            Object[] copyOf2 = Arrays.copyOf(bVarArr4, bVarArr4.length + bVarArr3.length);
                                            System.arraycopy(bVarArr3, 0, copyOf2, bVarArr4.length, bVarArr3.length);
                                            mVar4 = new m(mVar4.f4175b, (m.b[]) copyOf2);
                                        }
                                        mVar = mVar4;
                                    }
                                    uVar = new u(uVar6.f6528a, uVar6.f6529b, uVar6.f6530c, uVar6.f6531d, uVar6.f6532e, uVar6.f6534g, uVar6.h, uVar6.f6536j, uVar6.f6537k, mVar);
                                } else {
                                    oVar.j(g10);
                                }
                            }
                            uVar6 = uVar;
                        } else {
                            throw new IllegalArgumentException();
                        }
                        int i33 = y.f11361a;
                        this.f12437i = uVar6;
                        z14 = f10;
                        r52 = 0;
                        i11 = 3;
                        i12 = 4;
                        i13 = 7;
                        i14 = 6;
                    }
                    this.f12437i.getClass();
                    this.f12438j = Math.max(this.f12437i.f6530c, 6);
                    f0 f0Var = this.f12435f;
                    int i34 = y.f11361a;
                    f0Var.c(this.f12437i.c(bArr, this.h));
                    this.f12436g = 4;
                    return 0;
                }
                q qVar7 = new q(4);
                oVar.readFully(qVar7.f11343a, 0, 4);
                if (qVar7.w() == 1716281667) {
                    this.f12436g = 3;
                    return 0;
                }
                throw ParserException.a("Failed to read FLAC stream marker.", null);
            }
            oVar.l(bArr, 0, bArr.length);
            oVar.i();
            this.f12436g = 2;
            return 0;
        }
        boolean z15 = !this.f12432c;
        oVar.i();
        long e10 = oVar.e();
        if (z15) {
            jVar = null;
        } else {
            jVar = g.f23084b;
        }
        m a11 = new x().a(oVar, jVar);
        if (a11 != null && a11.f4174a.length != 0) {
            mVar3 = a11;
        }
        oVar.j((int) (oVar.e() - e10));
        this.h = mVar3;
        this.f12436g = 1;
        return 0;
    }

    @Override // b3.n
    public final void a() {
    }
}
