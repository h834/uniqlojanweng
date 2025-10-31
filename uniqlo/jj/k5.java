package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class k5 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18914a;

    /* renamed from: b, reason: collision with root package name */
    public final s8 f18915b;

    public k5(t9 t9Var, s8 s8Var) {
        this.f18914a = t9Var;
        this.f18915b = s8Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        lo.b bVar = (lo.b) obj;
        t9 t9Var = this.f18914a;
        bVar.f22703v0 = t9Var.f19823u5.get();
        bVar.f22704w0 = t9.d(t9Var);
        bVar.f22705x0 = t9Var.H.get();
        bVar.f22706y0 = t9.b(t9Var);
        bVar.f22707z0 = new fn.a(this.f18915b.f19570a, t9.c(t9Var), t9Var.I.get(), t9Var.D.get(), t9Var.H.get(), t9Var.Q0.get());
        new an.r();
        bVar.A0 = t9Var.S.get();
    }
}
