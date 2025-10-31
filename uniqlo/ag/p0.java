package ag;

/* compiled from: R8$$SyntheticClass */
/* loaded from: classes2.dex */
public final /* synthetic */ class p0 implements fq.c, fq.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q0 f939a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ eg.n f940b;

    public /* synthetic */ p0(q0 q0Var, eg.n nVar) {
        this.f939a = q0Var;
        this.f940b = nVar;
    }

    @Override // fq.c, ba.g
    public final Object apply(Object obj) {
        o0 o0Var = (o0) obj;
        q0 q0Var = this.f939a;
        q0Var.getClass();
        eg.n nVar = this.f940b;
        n0 I = o0Var.I(nVar.b(), q0Var.b());
        if (I != null) {
            return new nq.h(new nq.k(new nq.n(new nq.e(new nq.j(I), new p0(q0Var, nVar)), new nq.j(q0Var.b())), new i2.e(6, o0Var, nVar)), new a1.g(q0Var, 10));
        }
        throw new NullPointerException("The item is null");
    }

    @Override // fq.d
    public final boolean test(Object obj) {
        boolean z10;
        if (this.f939a.f944b.a() - ((n0) obj).K() > this.f940b.c()) {
            z10 = true;
        } else {
            z10 = false;
        }
        return !z10;
    }
}
