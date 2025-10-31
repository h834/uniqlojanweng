package np;

import np.m1;
import np.y1;
import wd.h;

/* compiled from: ForwardingConnectionClientTransport.java */
/* loaded from: classes2.dex */
public abstract class p0 implements x {
    public abstract x a();

    @Override // np.y1
    public void d(mp.l0 l0Var) {
        a().d(l0Var);
    }

    @Override // np.u
    public final void e(m1.c.a aVar, ce.c cVar) {
        a().e(aVar, cVar);
    }

    @Override // np.y1
    public final Runnable f(y1.a aVar) {
        return a().f(aVar);
    }

    @Override // mp.x
    public final mp.y g() {
        return a().g();
    }

    @Override // np.x
    public final io.grpc.a getAttributes() {
        return a().getAttributes();
    }

    @Override // np.y1
    public void h(mp.l0 l0Var) {
        a().h(l0Var);
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.b(a(), "delegate");
        return c10.toString();
    }
}
