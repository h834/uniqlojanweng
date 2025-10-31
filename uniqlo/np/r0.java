package np;

import wd.h;

/* compiled from: ForwardingManagedChannel.java */
/* loaded from: classes2.dex */
public abstract class r0 extends mp.d0 {

    /* renamed from: a, reason: collision with root package name */
    public final mp.d0 f25251a;

    public r0(p1 p1Var) {
        this.f25251a = p1Var;
    }

    @Override // mp.b
    public final String a() {
        return this.f25251a.a();
    }

    @Override // mp.b
    public final <RequestT, ResponseT> mp.d<RequestT, ResponseT> b(mp.g0<RequestT, ResponseT> g0Var, io.grpc.b bVar) {
        return this.f25251a.b(g0Var, bVar);
    }

    public final String toString() {
        h.a c10 = wd.h.c(this);
        c10.b(this.f25251a, "delegate");
        return c10.toString();
    }
}
