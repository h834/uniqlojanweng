package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class q0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19385a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f19386b;

    public q0(t9 t9Var, s8 s8Var) {
        this.f19385a = t9Var;
        this.f19386b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ln.c cVar = (ln.c) obj;
        t9 t9Var = this.f19385a;
        cVar.f22595f0 = t9.d(t9Var);
        cVar.g0 = new fn.a(this.f19386b.f19570a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        cVar.f22596h0 = t9Var.K.get();
        cVar.f22597i0 = t9Var.I.get();
        cVar.f22598j0 = t9Var.S.get();
        cVar.f22599k0 = t9Var.H.get();
    }
}
