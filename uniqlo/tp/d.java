package tp;

import io.grpc.h;
import java.util.List;
import wd.h;

/* compiled from: ForwardingSubchannel.java */
/* loaded from: classes2.dex */
public abstract class d extends h.i {
    @Override // io.grpc.h.i
    public final List<io.grpc.d> b() {
        return j().b();
    }

    @Override // io.grpc.h.i
    public final mp.c d() {
        return j().d();
    }

    @Override // io.grpc.h.i
    public final Object e() {
        return j().e();
    }

    @Override // io.grpc.h.i
    public final void f() {
        j().f();
    }

    @Override // io.grpc.h.i
    public void g() {
        j().g();
    }

    @Override // io.grpc.h.i
    public void i(List<io.grpc.d> list) {
        j().i(list);
    }

    public abstract h.i j();

    public String toString() {
        h.a c10 = wd.h.c(this);
        c10.b(j(), "delegate");
        return c10.toString();
    }
}
