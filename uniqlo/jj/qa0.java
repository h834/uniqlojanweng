package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class qa0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19414a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f19415b;

    public qa0(t9 t9Var, qd0 qd0Var) {
        this.f19414a = t9Var;
        this.f19415b = qd0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        jn.a aVar = (jn.a) obj;
        aVar.f20451f0 = this.f19415b.a();
        t9 t9Var = this.f19414a;
        aVar.g0 = t9.d(t9Var);
        aVar.f20452h0 = t9Var.I.get();
        aVar.f20453i0 = t9Var.K.get();
    }
}
