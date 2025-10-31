package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class sa0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19615a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f19616b;

    public sa0(t9 t9Var, qd0 qd0Var) {
        this.f19615a = t9Var;
        this.f19616b = qd0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        jn.e eVar = (jn.e) obj;
        eVar.f34826f0 = this.f19616b.a();
        t9 t9Var = this.f19615a;
        eVar.g0 = t9Var.I.get();
        eVar.f34827h0 = t9Var.J.get();
        eVar.f34830k0 = t9.d(t9Var);
        eVar.f20465s0 = t9Var.K.get();
        eVar.f20466t0 = new an.r();
    }
}
