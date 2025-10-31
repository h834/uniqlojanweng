package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class p70 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19331a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f19332b;

    public p70(t9 t9Var, da0 da0Var) {
        this.f19331a = t9Var;
        this.f19332b = da0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.w wVar = (ko.w) obj;
        wVar.f34826f0 = this.f19332b.a();
        t9 t9Var = this.f19331a;
        wVar.g0 = t9Var.I.get();
        wVar.f34827h0 = t9Var.J.get();
        wVar.f34830k0 = t9.d(t9Var);
        wVar.f21751s0 = t9Var.K.get();
        wVar.f21752t0 = t9Var.H.get();
        wVar.f21753u0 = t9Var.S.get();
        wVar.f21754v0 = t9Var.P2.get();
    }
}
