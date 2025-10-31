package vm;

import an.i1;
import kj.c3;
import kj.d3;
import r8.c1;
import r8.u2;
import xl.a1;
import xl.b1;
import xl.z0;

/* compiled from: StylingListUseCaseImpl_Factory.java */
/* loaded from: classes2.dex */
public final class t implements lp.b<m> {

    /* renamed from: a, reason: collision with root package name */
    public final wr.a<wq.o> f33555a;

    /* renamed from: b, reason: collision with root package name */
    public final wr.a<wq.o> f33556b;

    /* renamed from: c, reason: collision with root package name */
    public final wr.a<i1> f33557c;

    /* renamed from: d, reason: collision with root package name */
    public final wr.a<c1<z0, a1, xl.o>> f33558d;

    /* renamed from: e, reason: collision with root package name */
    public final wr.a<u2<b1>> f33559e;

    public t(lp.d dVar, lp.d dVar2, lp.d dVar3) {
        d3 d3Var = d3.a.f20943a;
        c3 c3Var = c3.a.f20919a;
        this.f33555a = d3Var;
        this.f33556b = c3Var;
        this.f33557c = dVar;
        this.f33558d = dVar2;
        this.f33559e = dVar3;
    }

    @Override // wr.a
    public final Object get() {
        return new m(this.f33555a.get(), this.f33556b.get(), this.f33557c.get(), this.f33558d.get(), this.f33559e.get());
    }
}
