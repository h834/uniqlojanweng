package tp;

import io.grpc.h;
import java.util.concurrent.ScheduledExecutorService;
import mp.o0;
import wd.h;

/* compiled from: ForwardingLoadBalancerHelper.java */
/* loaded from: classes2.dex */
public abstract class c extends h.e {
    @Override // io.grpc.h.e
    public h.i a(h.b bVar) {
        return g().a(bVar);
    }

    @Override // io.grpc.h.e
    public final mp.c b() {
        return g().b();
    }

    @Override // io.grpc.h.e
    public final ScheduledExecutorService c() {
        return g().c();
    }

    @Override // io.grpc.h.e
    public final o0 d() {
        return g().d();
    }

    @Override // io.grpc.h.e
    public final void e() {
        g().e();
    }

    @Override // io.grpc.h.e
    public void f(mp.l lVar, h.j jVar) {
        g().f(lVar, jVar);
    }

    public abstract h.e g();

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.b(g(), "delegate");
        return c10.toString();
    }
}
