package d4;

import b3.d0;
import d4.d0;
import java.io.EOFException;

/* compiled from: AdtsExtractor.java */
/* loaded from: classes.dex */
public final class e implements b3.n {

    /* renamed from: d, reason: collision with root package name */
    public final d2.q f11493d;

    /* renamed from: e, reason: collision with root package name */
    public final d2.p f11494e;

    /* renamed from: f, reason: collision with root package name */
    public b3.p f11495f;

    /* renamed from: g, reason: collision with root package name */
    public long f11496g;

    /* renamed from: j, reason: collision with root package name */
    public boolean f11498j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f11499k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f11500l;

    /* renamed from: a, reason: collision with root package name */
    public final int f11490a = 0;

    /* renamed from: b, reason: collision with root package name */
    public final f f11491b = new f(null, true);

    /* renamed from: c, reason: collision with root package name */
    public final d2.q f11492c = new d2.q(2048);

    /* renamed from: i, reason: collision with root package name */
    public int f11497i = -1;
    public long h = -1;

    public e(int i10) {
        d2.q qVar = new d2.q(10);
        this.f11493d = qVar;
        byte[] bArr = qVar.f11343a;
        this.f11494e = new d2.p(bArr, bArr.length);
    }

    public final int b(b3.o oVar) {
        int i10 = 0;
        while (true) {
            d2.q qVar = this.f11493d;
            oVar.l(qVar.f11343a, 0, 10);
            qVar.G(0);
            if (qVar.x() != 4801587) {
                break;
            }
            qVar.H(3);
            int u = qVar.u();
            i10 += u + 10;
            oVar.f(u);
        }
        oVar.i();
        oVar.f(i10);
        if (this.h == -1) {
            this.h = i10;
        }
        return i10;
    }

    @Override // b3.n
    public final void c(b3.p pVar) {
        this.f11495f = pVar;
        this.f11491b.e(pVar, new d0.d(0, 1));
        pVar.o();
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        this.f11499k = false;
        this.f11491b.c();
        this.f11496g = j11;
    }

    @Override // b3.n
    public final boolean g(b3.o oVar) {
        boolean z10;
        int b9 = b(oVar);
        int i10 = b9;
        int i11 = 0;
        int i12 = 0;
        do {
            d2.q qVar = this.f11493d;
            b3.i iVar = (b3.i) oVar;
            iVar.d(qVar.f11343a, 0, 2, false);
            qVar.G(0);
            if ((qVar.A() & 65526) == 65520) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (!z10) {
                i10++;
                iVar.f6502f = 0;
                iVar.k(i10, false);
            } else {
                i11++;
                if (i11 >= 4 && i12 > 188) {
                    return true;
                }
                iVar.d(qVar.f11343a, 0, 4, false);
                d2.p pVar = this.f11494e;
                pVar.k(14);
                int g4 = pVar.g(13);
                if (g4 <= 6) {
                    i10++;
                    iVar.f6502f = 0;
                    iVar.k(i10, false);
                } else {
                    iVar.k(g4 - 6, false);
                    i12 += g4;
                }
            }
            i11 = 0;
            i12 = 0;
        } while (i10 - b9 < 8192);
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:78:0x0090, code lost:
    
        r19.f11498j = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0099, code lost:
    
        throw androidx.media3.common.ParserException.a("Malformed ADTS stream", null);
     */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0117 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bc  */
    @Override // b3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(b3.o oVar, b3.c0 c0Var) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        long j10;
        int i10;
        boolean z15;
        ac.g.j(this.f11495f);
        long length = oVar.getLength();
        int i11 = this.f11490a;
        int i12 = i11 & 2;
        if (i12 == 0 && ((i11 & 1) == 0 || length == -1)) {
            z10 = false;
        } else {
            z10 = true;
        }
        int i13 = 4;
        if (z10) {
            d2.p pVar = this.f11494e;
            d2.q qVar = this.f11493d;
            if (!this.f11498j) {
                this.f11497i = -1;
                oVar.i();
                j10 = 0;
                if (oVar.getPosition() == 0) {
                    b(oVar);
                }
                i10 = 0;
                while (true) {
                    try {
                        if (!oVar.d(qVar.f11343a, 0, 2, true)) {
                            break;
                        }
                        qVar.G(0);
                        if ((qVar.A() & 65526) == 65520) {
                            z15 = true;
                        } else {
                            z15 = false;
                        }
                        if (!z15) {
                            i10 = 0;
                            break;
                        }
                        if (!oVar.d(qVar.f11343a, 0, i13, true)) {
                            break;
                        }
                        pVar.k(14);
                        int g4 = pVar.g(13);
                        if (g4 <= 6) {
                            break;
                        }
                        j10 += g4;
                        i10++;
                        if (i10 != 1000 && oVar.k(g4 - 6, true)) {
                            i13 = 4;
                        }
                    } catch (EOFException unused) {
                    }
                }
            }
        }
        int i14 = -1;
        d2.q qVar2 = this.f11492c;
        int read = oVar.read(qVar2.f11343a, 0, 2048);
        if (read != i14) {
            z11 = true;
        } else {
            z11 = false;
        }
        boolean z16 = this.f11500l;
        f fVar = this.f11491b;
        if (!z16) {
            if ((i11 & 1) != 0 && this.f11497i > 0) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (!z13 || fVar.f11519q != -9223372036854775807L || z11) {
                if (z13) {
                    long j11 = fVar.f11519q;
                    if (j11 != -9223372036854775807L) {
                        b3.p pVar2 = this.f11495f;
                        if (i12 != 0) {
                            z14 = true;
                        } else {
                            z14 = false;
                        }
                        int i15 = this.f11497i;
                        pVar2.l(new b3.h(length, (int) (((i15 * 8) * 1000000) / j11), i15, this.h, z14));
                        z12 = true;
                        this.f11500l = true;
                        if (!z11) {
                            return -1;
                        }
                        qVar2.G(0);
                        qVar2.F(read);
                        if (!this.f11499k) {
                            fVar.f(4, this.f11496g);
                            this.f11499k = z12;
                        }
                        fVar.a(qVar2);
                        return 0;
                    }
                }
                this.f11495f.l(new d0.b(-9223372036854775807L));
                z12 = true;
                this.f11500l = true;
                if (!z11) {
                }
            }
        }
        z12 = true;
        if (!z11) {
        }
        oVar.i();
        if (i10 > 0) {
            this.f11497i = (int) (j10 / i10);
            i14 = -1;
        } else {
            i14 = -1;
            this.f11497i = -1;
        }
        this.f11498j = true;
        d2.q qVar22 = this.f11492c;
        int read2 = oVar.read(qVar22.f11343a, 0, 2048);
        if (read2 != i14) {
        }
        boolean z162 = this.f11500l;
        f fVar2 = this.f11491b;
        if (!z162) {
        }
        z12 = true;
        if (!z11) {
        }
    }

    @Override // b3.n
    public final void a() {
    }
}
