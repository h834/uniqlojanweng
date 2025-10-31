package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class iy implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18827a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18828b;

    public iy(t9 t9Var, d60 d60Var) {
        this.f18827a = t9Var;
        this.f18828b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ln.j jVar = (ln.j) obj;
        t9 t9Var = this.f18827a;
        jVar.g0 = t9.d(t9Var);
        jVar.f22669h0 = new fn.a(this.f18828b.f18306a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        jVar.f22670i0 = t9Var.H.get();
        jVar.f22671j0 = t9Var.S.get();
        jVar.f22672k0 = t9Var.J.get();
    }
}
