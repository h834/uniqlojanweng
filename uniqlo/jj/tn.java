package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class tn implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19883a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19884b;

    public tn(t9 t9Var, dv dvVar) {
        this.f19883a = t9Var;
        this.f19884b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        kn.a aVar = (kn.a) obj;
        t9 t9Var = this.f19883a;
        aVar.f21471v0 = t9.d(t9Var);
        aVar.f21472w0 = this.f19884b.a();
        aVar.f21473x0 = t9Var.I.get();
        aVar.f21474y0 = new an.r();
    }
}
