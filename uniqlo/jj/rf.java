package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class rf implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19514a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19515b;

    public rf(t9 t9Var, mm mmVar) {
        this.f19514a = t9Var;
        this.f19515b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.w wVar = (ko.w) obj;
        wVar.f34826f0 = this.f19515b.a();
        t9 t9Var = this.f19514a;
        wVar.g0 = t9Var.I.get();
        wVar.f34827h0 = t9Var.J.get();
        wVar.f34830k0 = t9.d(t9Var);
        wVar.f21751s0 = t9Var.K.get();
        wVar.f21752t0 = t9Var.H.get();
        wVar.f21753u0 = t9Var.S.get();
        wVar.f21754v0 = t9Var.P2.get();
    }
}
