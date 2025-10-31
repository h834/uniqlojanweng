package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class gx implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18683a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f18684b;

    public gx(t9 t9Var, d60 d60Var) {
        this.f18683a = t9Var;
        this.f18684b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        nn.f fVar = (nn.f) obj;
        t9 t9Var = this.f18683a;
        fVar.f24551f0 = t9Var.K.get();
        fVar.g0 = new an.r();
        fVar.f24552h0 = t9.d(t9Var);
        fVar.f24553i0 = new fn.a(this.f18684b.f18306a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
    }
}
