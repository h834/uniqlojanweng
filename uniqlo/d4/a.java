package d4;

import b3.d0;
import d4.d0;

/* compiled from: Ac3Extractor.java */
/* loaded from: classes.dex */
public final class a implements b3.n {

    /* renamed from: a, reason: collision with root package name */
    public final b f11415a = new b(null);

    /* renamed from: b, reason: collision with root package name */
    public final d2.q f11416b = new d2.q(2786);

    /* renamed from: c, reason: collision with root package name */
    public boolean f11417c;

    @Override // b3.n
    public final void c(b3.p pVar) {
        this.f11415a.e(pVar, new d0.d(0, 1));
        pVar.o();
        pVar.l(new d0.b(-9223372036854775807L));
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        this.f11417c = false;
        this.f11415a.c();
    }

    @Override // b3.n
    public final boolean g(b3.o oVar) {
        b3.i iVar;
        boolean z10;
        int a10;
        d2.q qVar = new d2.q(10);
        int i10 = 0;
        while (true) {
            iVar = (b3.i) oVar;
            iVar.d(qVar.f11343a, 0, 10, false);
            qVar.G(0);
            if (qVar.x() != 4801587) {
                break;
            }
            qVar.H(3);
            int u = qVar.u();
            i10 += u + 10;
            iVar.k(u, false);
        }
        iVar.f6502f = 0;
        iVar.k(i10, false);
        int i11 = 0;
        int i12 = i10;
        while (true) {
            iVar.d(qVar.f11343a, 0, 6, false);
            qVar.G(0);
            if (qVar.A() != 2935) {
                iVar.f6502f = 0;
                i12++;
                if (i12 - i10 >= 8192) {
                    return false;
                }
                iVar.k(i12, false);
                i11 = 0;
            } else {
                i11++;
                if (i11 >= 4) {
                    return true;
                }
                byte[] bArr = qVar.f11343a;
                if (bArr.length < 6) {
                    a10 = -1;
                } else {
                    if (((bArr[5] & 248) >> 3) > 10) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        a10 = ((((bArr[2] & 7) << 8) | (bArr[3] & 255)) + 1) * 2;
                    } else {
                        byte b9 = bArr[4];
                        a10 = b3.b.a((b9 & 192) >> 6, b9 & 63);
                    }
                }
                if (a10 == -1) {
                    return false;
                }
                iVar.k(a10 - 6, false);
            }
        }
    }

    @Override // b3.n
    public final int h(b3.o oVar, b3.c0 c0Var) {
        d2.q qVar = this.f11416b;
        int read = oVar.read(qVar.f11343a, 0, 2786);
        if (read == -1) {
            return -1;
        }
        qVar.G(0);
        qVar.F(read);
        boolean z10 = this.f11417c;
        b bVar = this.f11415a;
        if (!z10) {
            bVar.f(4, 0L);
            this.f11417c = true;
        }
        bVar.a(qVar);
        return 0;
    }

    @Override // b3.n
    public final void a() {
    }
}
