package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ez implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18519a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18520b;

    public ez(t9 t9Var, d60 d60Var) {
        this.f18519a = t9Var;
        this.f18520b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        xn.g gVar = (xn.g) obj;
        t9 t9Var = this.f18519a;
        t9.d(t9Var);
        gVar.getClass();
        gVar.f36307v0 = new an.r();
        gVar.f36308w0 = t9Var.I.get();
        gVar.f36309x0 = t9Var.J.get();
        gVar.f36310y0 = new fn.a(this.f18520b.f18306a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
    }
}
