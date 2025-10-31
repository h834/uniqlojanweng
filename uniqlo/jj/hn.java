package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class hn implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18743a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18744b;

    public hn(t9 t9Var, dv dvVar) {
        this.f18743a = t9Var;
        this.f18744b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        jn.a aVar = (jn.a) obj;
        aVar.f20451f0 = this.f18744b.a();
        t9 t9Var = this.f18743a;
        aVar.g0 = t9.d(t9Var);
        aVar.f20452h0 = t9Var.I.get();
        aVar.f20453i0 = t9Var.K.get();
    }
}
