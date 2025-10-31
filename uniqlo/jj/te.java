package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class te implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19869a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19870b;

    public te(t9 t9Var, mm mmVar) {
        this.f19869a = t9Var;
        this.f19870b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ln.j jVar = (ln.j) obj;
        t9 t9Var = this.f19869a;
        jVar.g0 = t9.d(t9Var);
        jVar.f22669h0 = this.f19870b.a();
        jVar.f22670i0 = t9Var.H.get();
        jVar.f22671j0 = t9Var.S.get();
        jVar.f22672k0 = t9Var.J.get();
    }
}
