package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class pe implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19352a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19353b;

    public pe(t9 t9Var, mm mmVar) {
        this.f19352a = t9Var;
        this.f19353b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        xn.b bVar = (xn.b) obj;
        bVar.f36259f0 = this.f19353b.a();
        t9 t9Var = this.f19352a;
        bVar.g0 = t9Var.I.get();
        bVar.f36260h0 = t9.d(t9Var);
        bVar.f36261i0 = t9Var.S.get();
        t9Var.K.get();
        bVar.f36262j0 = new an.r();
        bVar.f36263k0 = t9Var.H.get();
    }
}
