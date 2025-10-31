package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class id implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18800a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18801b;

    public id(t9 t9Var, mm mmVar) {
        this.f18800a = t9Var;
        this.f18801b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        kn.a aVar = (kn.a) obj;
        t9 t9Var = this.f18800a;
        aVar.f21471v0 = t9.d(t9Var);
        aVar.f21472w0 = this.f18801b.a();
        aVar.f21473x0 = t9Var.I.get();
        aVar.f21474y0 = new an.r();
    }
}
