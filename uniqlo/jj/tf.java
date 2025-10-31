package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class tf implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19871a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19872b;

    public tf(t9 t9Var, mm mmVar) {
        this.f19871a = t9Var;
        this.f19872b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        xn.g gVar = (xn.g) obj;
        t9 t9Var = this.f19871a;
        t9.d(t9Var);
        gVar.getClass();
        gVar.f36307v0 = new an.r();
        gVar.f36308w0 = t9Var.I.get();
        gVar.f36309x0 = t9Var.J.get();
        gVar.f36310y0 = this.f19872b.a();
    }
}
