package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class gp implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18671a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18672b;

    public gp(t9 t9Var, dv dvVar) {
        this.f18671a = t9Var;
        this.f18672b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ao.m mVar = (ao.m) obj;
        mVar.f6136j0 = new an.r();
        mVar.f6137k0 = this.f18672b.a();
        t9 t9Var = this.f18671a;
        mVar.f6138l0 = t9.d(t9Var);
        mVar.f6139m0 = t9Var.H.get();
        t9Var.J.get();
    }
}
