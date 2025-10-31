package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class wb0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20083a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f20084b;

    public wb0(t9 t9Var, qd0 qd0Var) {
        this.f20083a = t9Var;
        this.f20084b = qd0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        co.n nVar = (co.n) obj;
        nVar.f7600f0 = this.f20084b.a();
        t9 t9Var = this.f20083a;
        t9Var.I.get();
        nVar.g0 = t9Var.J.get();
        nVar.f7601h0 = t9.d(t9Var);
        nVar.f7602i0 = t9Var.K.get();
        nVar.f7603j0 = new an.r();
        nVar.f7604k0 = t9Var.Q0.get();
        nVar.f7605l0 = t9Var.H.get();
    }
}
