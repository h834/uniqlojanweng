package np;

import io.grpc.h;
import wd.h;

/* compiled from: ManagedChannelImpl.java */
/* loaded from: classes2.dex */
public final class r1 extends h.j {

    /* renamed from: a, reason: collision with root package name */
    public final h.f f25252a;

    public r1(Throwable th2) {
        mp.l0 g4 = mp.l0.f23507m.h("Panic! This is a bug!").g(th2);
        h.f fVar = h.f.f17227e;
        aj.t.n("drop status shouldn't be OK", !g4.f());
        this.f25252a = new h.f(null, null, g4, true);
    }

    @Override // io.grpc.h.j
    public final h.f a(h.g gVar) {
        return this.f25252a;
    }

    public final String toString() {
        h.a aVar = new h.a(r1.class.getSimpleName());
        aVar.b(this.f25252a, "panicPickResult");
        return aVar.toString();
    }
}
