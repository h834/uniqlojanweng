package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class uw implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19966a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19967b;

    public uw(t9 t9Var, d60 d60Var) {
        this.f19966a = t9Var;
        this.f19967b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        kn.a aVar = (kn.a) obj;
        t9 t9Var = this.f19966a;
        aVar.f21471v0 = t9.d(t9Var);
        aVar.f21472w0 = new fn.a(this.f19967b.f18306a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        aVar.f21473x0 = t9Var.I.get();
        aVar.f21474y0 = new an.r();
    }
}
