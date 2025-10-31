package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class gb0 implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18645a;

    /* renamed from: b, reason: collision with root package name */
    public final qd0 f18646b;

    public gb0(t9 t9Var, qd0 qd0Var) {
        this.f18645a = t9Var;
        this.f18646b = qd0Var;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        bo.a aVar = (bo.a) obj;
        aVar.f6859v0 = this.f18646b.a();
        t9 t9Var = this.f18645a;
        aVar.f6860w0 = t9.d(t9Var);
        aVar.f6861x0 = new an.r();
        aVar.f6862y0 = t9Var.J.get();
    }
}
