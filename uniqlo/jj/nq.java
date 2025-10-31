package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class nq implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19215a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19216b;

    public nq(t9 t9Var, dv dvVar) {
        this.f19215a = t9Var;
        this.f19216b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.p0 p0Var = (ko.p0) obj;
        p0Var.f34826f0 = this.f19216b.a();
        t9 t9Var = this.f19215a;
        p0Var.g0 = t9Var.I.get();
        p0Var.f34827h0 = t9Var.J.get();
        p0Var.f34830k0 = t9.d(t9Var);
    }
}
