package jj;

/* compiled from: DaggerAppComponent.java */
/* renamed from: jj.do, reason: invalid class name */
/* loaded from: classes2.dex */
public final class Cdo implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18389a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f18390b;

    public Cdo(t9 t9Var, dv dvVar) {
        this.f18389a = t9Var;
        this.f18390b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ln.a aVar = (ln.a) obj;
        aVar.f34826f0 = this.f18390b.a();
        t9 t9Var = this.f18389a;
        aVar.g0 = t9Var.I.get();
        aVar.f34827h0 = t9Var.J.get();
        aVar.f34830k0 = t9.d(t9Var);
        t9Var.K.get();
    }
}
