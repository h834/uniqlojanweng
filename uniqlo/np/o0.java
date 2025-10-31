package np;

import np.c1;
import np.c3;
import wd.h;

/* compiled from: ForwardingClientStreamListener.java */
/* loaded from: classes2.dex */
public abstract class o0 implements t {
    @Override // np.c3
    public final void a(c3.a aVar) {
        ((c1.b.a.C0334a) this).f24705a.a(aVar);
    }

    @Override // np.t
    public final void b(mp.f0 f0Var) {
        ((c1.b.a.C0334a) this).f24705a.b(f0Var);
    }

    @Override // np.c3
    public final void d() {
        ((c1.b.a.C0334a) this).f24705a.d();
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.b(((c1.b.a.C0334a) this).f24705a, "delegate");
        return c10.toString();
    }
}
