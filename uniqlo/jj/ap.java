package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class ap implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18131a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18132b;

    public ap(t9 t9Var, dv dvVar) {
        this.f18131a = t9Var;
        this.f18132b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ln.j jVar = (ln.j) obj;
        t9 t9Var = this.f18131a;
        jVar.g0 = t9.d(t9Var);
        jVar.f22669h0 = this.f18132b.a();
        jVar.f22670i0 = t9Var.H.get();
        jVar.f22671j0 = t9Var.S.get();
        jVar.f22672k0 = t9Var.J.get();
    }
}
