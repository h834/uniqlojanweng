package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class dn implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18387a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18388b;

    public dn(t9 t9Var, dv dvVar) {
        this.f18387a = t9Var;
        this.f18388b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        in.a aVar = (in.a) obj;
        t9 t9Var = this.f18387a;
        aVar.f17097f0 = t9Var.H.get();
        t9Var.N.get();
        aVar.g0 = t9.d(t9Var);
        aVar.f17098h0 = this.f18388b.a();
    }
}
