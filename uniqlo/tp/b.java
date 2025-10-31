package tp;

import io.grpc.h;
import mp.l0;
import wd.h;

/* compiled from: ForwardingLoadBalancer.java */
/* loaded from: classes2.dex */
public abstract class b extends io.grpc.h {
    @Override // io.grpc.h
    public final boolean b() {
        return g().b();
    }

    @Override // io.grpc.h
    public final void c(l0 l0Var) {
        g().c(l0Var);
    }

    @Override // io.grpc.h
    public final void d(h.C0244h c0244h) {
        g().d(c0244h);
    }

    @Override // io.grpc.h
    public final void e() {
        g().e();
    }

    public abstract io.grpc.h g();

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.b(g(), "delegate");
        return c10.toString();
    }
}
