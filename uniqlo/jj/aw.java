package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class aw implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18141a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18142b;

    public aw(t9 t9Var, d60 d60Var) {
        this.f18141a = t9Var;
        this.f18142b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        in.a aVar = (in.a) obj;
        t9 t9Var = this.f18141a;
        aVar.f17097f0 = t9Var.H.get();
        t9Var.N.get();
        aVar.g0 = t9.d(t9Var);
        aVar.f17098h0 = new fn.a(this.f18142b.f18306a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
    }
}
