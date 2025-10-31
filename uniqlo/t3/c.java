package t3;

import androidx.media3.common.ParserException;
import b3.c0;
import b3.d0;
import b3.f0;
import b3.i0;
import b3.n;
import b3.o;
import b3.p;
import d2.q;
import d2.y;
import java.util.Arrays;
import t3.b;
import t3.h;

/* compiled from: OggExtractor.java */
/* loaded from: classes.dex */
public final class c implements n {

    /* renamed from: a, reason: collision with root package name */
    public p f31486a;

    /* renamed from: b, reason: collision with root package name */
    public h f31487b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f31488c;

    public final boolean b(o oVar) {
        boolean z10;
        boolean z11;
        e eVar = new e();
        if (eVar.a(oVar, true) && (eVar.f31494a & 2) == 2) {
            int min = Math.min(eVar.f31498e, 8);
            q qVar = new q(min);
            oVar.l(qVar.f11343a, 0, min);
            qVar.G(0);
            if (qVar.f11345c - qVar.f11344b >= 5 && qVar.v() == 127 && qVar.w() == 1179402563) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                this.f31487b = new b();
            } else {
                qVar.G(0);
                try {
                    z11 = i0.c(1, qVar, true);
                } catch (ParserException unused) {
                    z11 = false;
                }
                if (z11) {
                    this.f31487b = new i();
                } else {
                    qVar.G(0);
                    if (g.e(qVar, g.f31501o)) {
                        this.f31487b = new g();
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // b3.n
    public final void c(p pVar) {
        this.f31486a = pVar;
    }

    @Override // b3.n
    public final void f(long j10, long j11) {
        h hVar = this.f31487b;
        if (hVar != null) {
            d dVar = hVar.f31504a;
            e eVar = dVar.f31489a;
            eVar.f31494a = 0;
            eVar.f31495b = 0L;
            eVar.f31496c = 0;
            eVar.f31497d = 0;
            eVar.f31498e = 0;
            dVar.f31490b.D(0);
            dVar.f31491c = -1;
            dVar.f31493e = false;
            if (j10 == 0) {
                hVar.d(!hVar.f31514l);
                return;
            }
            if (hVar.h != 0) {
                long j12 = (hVar.f31511i * j11) / 1000000;
                hVar.f31508e = j12;
                f fVar = hVar.f31507d;
                int i10 = y.f11361a;
                fVar.c(j12);
                hVar.h = 2;
            }
        }
    }

    @Override // b3.n
    public final boolean g(o oVar) {
        try {
            return b(oVar);
        } catch (ParserException unused) {
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x017a  */
    @Override // b3.n
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int h(o oVar, c0 c0Var) {
        q qVar;
        boolean z10;
        boolean z11;
        q qVar2;
        int i10;
        byte[] bArr;
        ac.g.j(this.f31486a);
        if (this.f31487b == null) {
            if (b(oVar)) {
                oVar.i();
            } else {
                throw ParserException.a("Failed to determine bitstream type", null);
            }
        }
        if (!this.f31488c) {
            f0 t7 = this.f31486a.t(0, 1);
            this.f31486a.o();
            h hVar = this.f31487b;
            hVar.f31506c = this.f31486a;
            hVar.f31505b = t7;
            hVar.d(true);
            this.f31488c = true;
        }
        h hVar2 = this.f31487b;
        ac.g.j(hVar2.f31505b);
        int i11 = y.f11361a;
        int i12 = hVar2.h;
        int i13 = 3;
        d dVar = hVar2.f31504a;
        if (i12 != 0) {
            if (i12 != 1) {
                if (i12 != 2) {
                    if (i12 != 3) {
                        throw new IllegalStateException();
                    }
                } else {
                    long b9 = hVar2.f31507d.b(oVar);
                    if (b9 >= 0) {
                        c0Var.f6433a = b9;
                        return 1;
                    }
                    if (b9 < -1) {
                        hVar2.a(-(b9 + 2));
                    }
                    if (!hVar2.f31514l) {
                        d0 a10 = hVar2.f31507d.a();
                        ac.g.j(a10);
                        hVar2.f31506c.l(a10);
                        hVar2.f31514l = true;
                    }
                    if (hVar2.f31513k <= 0 && !dVar.a(oVar)) {
                        hVar2.h = 3;
                    } else {
                        hVar2.f31513k = 0L;
                        q qVar3 = dVar.f31490b;
                        long b10 = hVar2.b(qVar3);
                        if (b10 >= 0) {
                            long j10 = hVar2.f31510g;
                            if (j10 + b10 >= hVar2.f31508e) {
                                hVar2.f31505b.a(qVar3.f11345c, qVar3);
                                hVar2.f31505b.b((j10 * 1000000) / hVar2.f31511i, 1, qVar3.f11345c, 0, null);
                                hVar2.f31508e = -1L;
                            }
                        }
                        hVar2.f31510g += b10;
                    }
                }
                return -1;
            }
            oVar.j((int) hVar2.f31509f);
            hVar2.h = 2;
            return 0;
        }
        while (true) {
            boolean a11 = dVar.a(oVar);
            qVar = dVar.f31490b;
            if (!a11) {
                hVar2.h = i13;
                z10 = false;
                break;
            }
            long position = oVar.getPosition();
            long j11 = hVar2.f31509f;
            hVar2.f31513k = position - j11;
            if (hVar2.c(qVar, j11, hVar2.f31512j)) {
                hVar2.f31509f = oVar.getPosition();
                i13 = 3;
            } else {
                z10 = true;
                break;
            }
        }
        if (z10) {
            androidx.media3.common.i iVar = hVar2.f31512j.f31516a;
            hVar2.f31511i = iVar.H;
            if (!hVar2.f31515m) {
                hVar2.f31505b.c(iVar);
                hVar2.f31515m = true;
            }
            b.a aVar = hVar2.f31512j.f31517b;
            if (aVar != null) {
                hVar2.f31507d = aVar;
            } else if (oVar.getLength() == -1) {
                hVar2.f31507d = new h.b();
            } else {
                e eVar = dVar.f31489a;
                if ((eVar.f31494a & 4) != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                long j12 = hVar2.f31509f;
                long length = oVar.getLength();
                long j13 = eVar.f31497d + eVar.f31498e;
                long j14 = eVar.f31495b;
                qVar2 = qVar;
                i10 = 2;
                hVar2.f31507d = new a(hVar2, j12, length, j13, j14, z11);
                hVar2.h = i10;
                bArr = qVar2.f11343a;
                if (bArr.length != 65025) {
                    qVar2.E(Arrays.copyOf(bArr, Math.max(65025, qVar2.f11345c)), qVar2.f11345c);
                }
                return 0;
            }
            qVar2 = qVar;
            i10 = 2;
            hVar2.h = i10;
            bArr = qVar2.f11343a;
            if (bArr.length != 65025) {
            }
            return 0;
        }
        return -1;
    }

    @Override // b3.n
    public final void a() {
    }
}
