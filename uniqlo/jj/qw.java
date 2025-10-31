package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class qw implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19465a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f19466b;

    public qw(t9 t9Var, d60 d60Var) {
        this.f19465a = t9Var;
        this.f19466b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ho.c cVar = (ho.c) obj;
        t9 t9Var = this.f19465a;
        cVar.f16085v0 = t9.d(t9Var);
        cVar.f16086w0 = new an.r();
        cVar.f16087x0 = new fn.a(this.f19466b.f18306a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        cVar.f16088y0 = t9Var.J.get();
    }
}
