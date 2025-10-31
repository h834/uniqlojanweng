package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class yb0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20217a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f20218b;

    public yb0(t9 t9Var, qd0 qd0Var) {
        this.f20217a = t9Var;
        this.f20218b = qd0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ap.g gVar = (ap.g) obj;
        gVar.f6165f0 = this.f20218b.a();
        t9 t9Var = this.f20217a;
        gVar.g0 = t9.d(t9Var);
        t9Var.I.get();
        t9Var.J.get();
        t9Var.H.get();
        gVar.f6166h0 = t9Var.K.get();
        gVar.f6167i0 = new an.r();
    }
}
