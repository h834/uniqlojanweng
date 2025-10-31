package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class up implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19956a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19957b;

    public up(t9 t9Var, dv dvVar) {
        this.f19956a = t9Var;
        this.f19957b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.w wVar = (ko.w) obj;
        wVar.f34826f0 = this.f19957b.a();
        t9 t9Var = this.f19956a;
        wVar.g0 = t9Var.I.get();
        wVar.f34827h0 = t9Var.J.get();
        wVar.f34830k0 = t9.d(t9Var);
        wVar.f21751s0 = t9Var.K.get();
        wVar.f21752t0 = t9Var.H.get();
        wVar.f21753u0 = t9Var.S.get();
        wVar.f21754v0 = t9Var.P2.get();
    }
}
