package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class dr implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18394a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18395b;

    public dr(t9 t9Var, dv dvVar) {
        this.f18394a = t9Var;
        this.f18395b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        xo.c cVar = (xo.c) obj;
        cVar.g0 = this.f18395b.a();
        t9 t9Var = this.f18394a;
        cVar.f36326h0 = t9.d(t9Var);
        cVar.f36327i0 = t9Var.H.get();
        cVar.f36328j0 = t9Var.K.get();
        cVar.f36329k0 = new an.r();
    }
}
