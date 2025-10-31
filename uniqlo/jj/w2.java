package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class w2 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20059a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f20060b;

    public w2(t9 t9Var, s8 s8Var) {
        this.f20059a = t9Var;
        this.f20060b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        co.a aVar = (co.a) obj;
        t9 t9Var = this.f20059a;
        aVar.f7570w0 = t9.d(t9Var);
        aVar.f7571x0 = new fn.a(this.f20060b.f19570a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
    }
}
