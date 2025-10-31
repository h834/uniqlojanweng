package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class kz implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18964a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18965b;

    public kz(t9 t9Var, d60 d60Var) {
        this.f18964a = t9Var;
        this.f18965b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        co.a aVar = (co.a) obj;
        t9 t9Var = this.f18964a;
        aVar.f7570w0 = t9.d(t9Var);
        aVar.f7571x0 = new fn.a(this.f18965b.f18306a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
    }
}
