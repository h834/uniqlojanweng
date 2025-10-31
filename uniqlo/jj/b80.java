package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class b80 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18173a;

    /* renamed from: b, reason: collision with root package name */
    public final da0 f18174b;

    public b80(t9 t9Var, da0 da0Var) {
        this.f18173a = t9Var;
        this.f18174b = da0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        po.p pVar = (po.p) obj;
        pVar.g0 = this.f18174b.a();
        t9 t9Var = this.f18173a;
        pVar.f27810h0 = t9.d(t9Var);
        pVar.f27811i0 = t9Var.I.get();
        pVar.f27812j0 = t9Var.J.get();
        pVar.f27813k0 = t9Var.K.get();
        pVar.f27814l0 = new an.r();
        pVar.f27815m0 = t9Var.F.get();
        pVar.f27817o0 = t9Var.H.get();
        pVar.f27818p0 = t9Var.S.get();
    }
}
