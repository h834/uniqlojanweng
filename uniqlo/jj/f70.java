package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class f70 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18540a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f18541b;

    public f70(t9 t9Var, da0 da0Var) {
        this.f18540a = t9Var;
        this.f18541b = da0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ln.j jVar = (ln.j) obj;
        t9 t9Var = this.f18540a;
        jVar.g0 = t9.d(t9Var);
        jVar.f22669h0 = this.f18541b.a();
        jVar.f22670i0 = t9Var.H.get();
        jVar.f22671j0 = t9Var.S.get();
        jVar.f22672k0 = t9Var.J.get();
    }
}
