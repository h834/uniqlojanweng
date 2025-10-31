package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class wp implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20104a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f20105b;

    public wp(t9 t9Var, dv dvVar) {
        this.f20104a = t9Var;
        this.f20105b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        xn.g gVar = (xn.g) obj;
        t9 t9Var = this.f20104a;
        t9.d(t9Var);
        gVar.getClass();
        gVar.f36307v0 = new an.r();
        gVar.f36308w0 = t9Var.I.get();
        gVar.f36309x0 = t9Var.J.get();
        gVar.f36310y0 = this.f20105b.a();
    }
}
