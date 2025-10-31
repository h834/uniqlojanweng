package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class w0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20051a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f20052b;

    public w0(t9 t9Var, s8 s8Var) {
        this.f20051a = t9Var;
        this.f20052b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        nn.f fVar = (nn.f) obj;
        t9 t9Var = this.f20051a;
        fVar.f24551f0 = t9Var.K.get();
        fVar.g0 = new an.r();
        fVar.f24552h0 = t9.d(t9Var);
        fVar.f24553i0 = new fn.a(this.f20052b.f19570a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
    }
}
