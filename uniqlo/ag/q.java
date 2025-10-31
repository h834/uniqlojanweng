package ag;

import rh.f;

/* compiled from: GrpcClient_Factory.java */
/* loaded from: classes2.dex */
public final class q implements rf.b<p> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<f.a> f941a;

    public q(wr.a<f.a> aVar) {
        this.f941a = aVar;
    }

    @Override // wr.a
    public final Object get() {
        return new p(this.f941a.get());
    }
}
