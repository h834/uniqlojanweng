package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class j2 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18838a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18839b;

    public j2(t9 t9Var, s8 s8Var) {
        this.f18838a = t9Var;
        this.f18839b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        fo.v2 v2Var = (fo.v2) obj;
        t9 t9Var = this.f18838a;
        v2Var.f14374v0 = t9Var.J.get();
        v2Var.f14375w0 = new fn.a(this.f18839b.f19570a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        v2Var.f14376x0 = t9Var.H.get();
        v2Var.f14377y0 = t9Var.S.get();
    }
}
