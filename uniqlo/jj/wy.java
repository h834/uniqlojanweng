package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class wy implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20115a;

    /* renamed from: b, reason: collision with root package name */
    public final d60 f20116b;

    public wy(t9 t9Var, d60 d60Var) {
        this.f20115a = t9Var;
        this.f20116b = d60Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        fo.v2 v2Var = (fo.v2) obj;
        t9 t9Var = this.f20115a;
        v2Var.f14374v0 = t9Var.J.get();
        v2Var.f14375w0 = new fn.a(this.f20116b.f18306a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        v2Var.f14376x0 = t9Var.H.get();
        v2Var.f14377y0 = t9Var.S.get();
    }
}
