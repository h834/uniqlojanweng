package d4;

import b3.d0;
import d4.d0;

/* compiled from: Ac4Extractor.java */
/* loaded from: classes.dex */
public final class c implements b3.n {

    /* renamed from: a, reason: collision with root package name */
    public final d f11441a = new d(null);

    /* renamed from: b, reason: collision with root package name */
    public final d2.q f11442b = new d2.q(16384);

    /* renamed from: c, reason: collision with root package name */
    public boolean f11443c;

    @Override // b3.n
    public final void c(b3.p pVar) {
        this.f11441a.e(pVar, new d0.d(0, 1));
        pVar.o();
        pVar.l(new d0.b(-9223372036854775807L));
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        this.f11443c = false;
        this.f11441a.c();
    }

    @Override // b3.n
    public final boolean g(b3.o oVar) {
        b3.i iVar;
        int i10;
        d2.q qVar = new d2.q(10);
        int i11 = 0;
        while (true) {
            iVar = (b3.i) oVar;
            iVar.d(qVar.f11343a, 0, 10, false);
            qVar.G(0);
            if (qVar.x() != 4801587) {
                break;
            }
            qVar.H(3);
            int u = qVar.u();
            i11 += u + 10;
            iVar.k(u, false);
        }
        iVar.f6502f = 0;
        iVar.k(i11, false);
        int i12 = 0;
        int i13 = i11;
        while (true) {
            int i14 = 7;
            iVar.d(qVar.f11343a, 0, 7, false);
            qVar.G(0);
            int A = qVar.A();
            if (A != 44096 && A != 44097) {
                iVar.f6502f = 0;
                i13++;
                if (i13 - i11 >= 8192) {
                    return false;
                }
                iVar.k(i13, false);
                i12 = 0;
            } else {
                i12++;
                if (i12 >= 4) {
                    return true;
                }
                byte[] bArr = qVar.f11343a;
                if (bArr.length < 7) {
                    i10 = -1;
                } else {
                    int i15 = ((bArr[2] & 255) << 8) | (bArr[3] & 255);
                    if (i15 == 65535) {
                        i15 = ((bArr[4] & 255) << 16) | ((bArr[5] & 255) << 8) | (bArr[6] & 255);
                    } else {
                        i14 = 4;
                    }
                    if (A == 44097) {
                        i14 += 2;
                    }
                    i10 = i15 + i14;
                }
                if (i10 == -1) {
                    return false;
                }
                iVar.k(i10 - 7, false);
            }
        }
    }

    @Override // b3.n
    public final int h(b3.o oVar, b3.c0 c0Var) {
        d2.q qVar = this.f11442b;
        int read = oVar.read(qVar.f11343a, 0, 16384);
        if (read == -1) {
            return -1;
        }
        qVar.G(0);
        qVar.F(read);
        boolean z10 = this.f11443c;
        d dVar = this.f11441a;
        if (!z10) {
            dVar.f(4, 0L);
            this.f11443c = true;
        }
        dVar.a(qVar);
        return 0;
    }

    @Override // b3.n
    public final void a() {
    }
}
