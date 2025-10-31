package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class re implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19512a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19513b;

    public re(t9 t9Var, mm mmVar) {
        this.f19512a = t9Var;
        this.f19513b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        xn.c cVar = (xn.c) obj;
        cVar.f34826f0 = this.f19513b.a();
        t9 t9Var = this.f19512a;
        cVar.g0 = t9Var.I.get();
        cVar.f34827h0 = t9Var.J.get();
        cVar.f34830k0 = t9.d(t9Var);
        cVar.f36274s0 = t9Var.S.get();
        cVar.f36275t0 = t9Var.K.get();
        cVar.f36276u0 = new an.r();
        cVar.f36277v0 = t9Var.H.get();
    }
}
