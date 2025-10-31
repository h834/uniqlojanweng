package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class wo implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20102a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f20103b;

    public wo(t9 t9Var, dv dvVar) {
        this.f20102a = t9Var;
        this.f20103b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        xn.b bVar = (xn.b) obj;
        bVar.f36259f0 = this.f20103b.a();
        t9 t9Var = this.f20102a;
        bVar.g0 = t9Var.I.get();
        bVar.f36260h0 = t9.d(t9Var);
        bVar.f36261i0 = t9Var.S.get();
        t9Var.K.get();
        bVar.f36262j0 = new an.r();
        bVar.f36263k0 = t9Var.H.get();
    }
}
