package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ax implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18143a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18144b;

    public ax(t9 t9Var, d60 d60Var) {
        this.f18143a = t9Var;
        this.f18144b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ln.c cVar = (ln.c) obj;
        t9 t9Var = this.f18143a;
        cVar.f22595f0 = t9.d(t9Var);
        cVar.g0 = new fn.a(this.f18144b.f18306a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        cVar.f22596h0 = t9Var.K.get();
        cVar.f22597i0 = t9Var.I.get();
        cVar.f22598j0 = t9Var.S.get();
        cVar.f22599k0 = t9Var.H.get();
    }
}
