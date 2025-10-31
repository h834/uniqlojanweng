package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class qo implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19454a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19455b;

    public qo(t9 t9Var, dv dvVar) {
        this.f19454a = t9Var;
        this.f19455b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        sn.j jVar = (sn.j) obj;
        jVar.f34826f0 = this.f19455b.a();
        t9 t9Var = this.f19454a;
        jVar.g0 = t9Var.I.get();
        jVar.f34827h0 = t9Var.J.get();
        jVar.f34830k0 = t9.d(t9Var);
        jVar.f31189s0 = t9Var.S.get();
        jVar.f31190t0 = t9Var.K.get();
        jVar.f31191u0 = new an.r();
        t9Var.f19823u5.get();
        jVar.f31192v0 = t9Var.H.get();
    }
}
