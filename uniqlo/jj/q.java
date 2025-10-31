package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class q implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19383a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19384b;

    public q(t9 t9Var, s8 s8Var) {
        this.f19383a = t9Var;
        this.f19384b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        in.a aVar = (in.a) obj;
        t9 t9Var = this.f19383a;
        aVar.f17097f0 = t9Var.H.get();
        t9Var.N.get();
        aVar.g0 = t9.d(t9Var);
        aVar.f17098h0 = new fn.a(this.f19384b.f19570a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
    }
}
