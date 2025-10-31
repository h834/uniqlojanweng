package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class sb0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19618a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f19619b;

    public sb0(t9 t9Var, qd0 qd0Var) {
        this.f19618a = t9Var;
        this.f19619b = qd0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        xo.c cVar = (xo.c) obj;
        cVar.g0 = this.f19619b.a();
        t9 t9Var = this.f19618a;
        cVar.f36326h0 = t9.d(t9Var);
        cVar.f36327i0 = t9Var.H.get();
        cVar.f36328j0 = t9Var.K.get();
        cVar.f36329k0 = new an.r();
    }
}
