package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class lr implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19019a;

    /* renamed from: b, reason: collision with root package name */
    public final dv f19020b;

    public lr(t9 t9Var, dv dvVar) {
        this.f19019a = t9Var;
        this.f19020b = dvVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        bp.m mVar = (bp.m) obj;
        mVar.f34826f0 = this.f19020b.a();
        t9 t9Var = this.f19019a;
        mVar.g0 = t9Var.I.get();
        mVar.f34827h0 = t9Var.J.get();
        mVar.f34830k0 = t9.d(t9Var);
    }
}
