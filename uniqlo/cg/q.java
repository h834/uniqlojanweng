package cg;

import java.util.Arrays;
import mp.f0;
import rh.f;
import sp.c;

/* compiled from: GrpcClientModule_ProvidesInAppMessagingSdkServingStubFactory.java */
/* loaded from: classes2.dex */
public final class q implements rf.b<f.a> {

    /* renamed from: a, reason: collision with root package name */
    public final p f7420a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<mp.b> f7421b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<f0> f7422c;

    public q(p pVar, bg.k kVar, f fVar) {
        this.f7420a = pVar;
        this.f7421b = kVar;
        this.f7422c = fVar;
    }

    @Override // wr.a
    public final Object get() {
        mp.b bVar = this.f7421b.get();
        f0 f0Var = this.f7422c.get();
        this.f7420a.getClass();
        mp.e[] eVarArr = {new sp.d(f0Var)};
        int i10 = mp.f.f23473a;
        return new f.a(mp.f.a(bVar, Arrays.asList(eVarArr)), io.grpc.b.f17179k.c(sp.c.f31314c, c.EnumC0437c.BLOCKING), 0);
    }
}
