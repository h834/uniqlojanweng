package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class v1 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19978a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19979b;

    public v1(t9 t9Var, s8 s8Var) {
        this.f19978a = t9Var;
        this.f19979b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ln.j jVar = (ln.j) obj;
        t9 t9Var = this.f19978a;
        jVar.g0 = t9.d(t9Var);
        jVar.f22669h0 = new fn.a(this.f19979b.f19570a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        jVar.f22670i0 = t9Var.H.get();
        jVar.f22671j0 = t9Var.S.get();
        jVar.f22672k0 = t9Var.J.get();
    }
}
