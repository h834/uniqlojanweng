package b3;

import java.io.EOFException;

/* compiled from: Id3Peeker.java */
/* loaded from: classes.dex */
public final class x {

    /* renamed from: a, reason: collision with root package name */
    public final d2.q f6551a = new d2.q(10);

    public final androidx.media3.common.m a(o oVar, a2.j jVar) {
        d2.q qVar = this.f6551a;
        androidx.media3.common.m mVar = null;
        int i10 = 0;
        while (true) {
            try {
                oVar.l(qVar.f11343a, 0, 10);
                qVar.G(0);
                if (qVar.x() != 4801587) {
                    break;
                }
                qVar.H(3);
                int u = qVar.u();
                int i11 = u + 10;
                if (mVar == null) {
                    byte[] bArr = new byte[i11];
                    System.arraycopy(qVar.f11343a, 0, bArr, 0, 10);
                    oVar.l(bArr, 10, u);
                    mVar = new m3.g(jVar).g(bArr, i11);
                } else {
                    oVar.f(u);
                }
                i10 += i11;
            } catch (EOFException unused) {
            }
        }
        oVar.i();
        oVar.f(i10);
        return mVar;
    }
}
