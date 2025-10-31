package np;

import np.t;

/* compiled from: FailingClientTransport.java */
/* loaded from: classes2.dex */
public final class m0 implements u {

    /* renamed from: a, reason: collision with root package name */
    public final mp.l0 f24999a;

    /* renamed from: b, reason: collision with root package name */
    public final t.a f25000b;

    public m0(mp.l0 l0Var, t.a aVar) {
        aj.t.n("error must not be OK", !l0Var.f());
        this.f24999a = l0Var;
        this.f25000b = aVar;
    }

    @Override // np.u
    public final s c(mp.g0<?, ?> g0Var, mp.f0 f0Var, io.grpc.b bVar, io.grpc.c[] cVarArr) {
        return new l0(this.f24999a, this.f25000b, cVarArr);
    }

    @Override // mp.x
    public final mp.y g() {
        throw new UnsupportedOperationException("Not a real transport");
    }
}
