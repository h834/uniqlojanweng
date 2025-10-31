package np;

import java.io.InputStream;
import np.c1;
import wd.h;

/* compiled from: ForwardingClientStream.java */
/* loaded from: classes2.dex */
public abstract class n0 implements s {
    @Override // np.b3
    public final void a(int i10) {
        ((c1.b.a) this).f24703a.a(i10);
    }

    @Override // np.b3
    public final boolean b() {
        return ((c1.b.a) this).f24703a.b();
    }

    @Override // np.b3
    public final void c(mp.j jVar) {
        ((c1.b.a) this).f24703a.c(jVar);
    }

    @Override // np.b3
    public final void flush() {
        ((c1.b.a) this).f24703a.flush();
    }

    @Override // np.s
    public final void h(int i10) {
        ((c1.b.a) this).f24703a.h(i10);
    }

    @Override // np.s
    public final void i(int i10) {
        ((c1.b.a) this).f24703a.i(i10);
    }

    @Override // np.s
    public final void j(mp.o oVar) {
        ((c1.b.a) this).f24703a.j(oVar);
    }

    @Override // np.s
    public final void m(String str) {
        ((c1.b.a) this).f24703a.m(str);
    }

    @Override // np.s
    public final void n() {
        ((c1.b.a) this).f24703a.n();
    }

    @Override // np.s
    public final void p(mp.q qVar) {
        ((c1.b.a) this).f24703a.p(qVar);
    }

    @Override // np.s
    public final void q(mp.l0 l0Var) {
        ((c1.b.a) this).f24703a.q(l0Var);
    }

    @Override // np.b3
    public final void s(InputStream inputStream) {
        ((c1.b.a) this).f24703a.s(inputStream);
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.b(((c1.b.a) this).f24703a, "delegate");
        return c10.toString();
    }

    @Override // np.s
    public final void u(yb.x1 x1Var) {
        ((c1.b.a) this).f24703a.u(x1Var);
    }

    @Override // np.b3
    public final void x() {
        ((c1.b.a) this).f24703a.x();
    }

    @Override // np.s
    public final void z(boolean z10) {
        ((c1.b.a) this).f24703a.z(z10);
    }
}
