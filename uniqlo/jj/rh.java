package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class rh implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19518a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19519b;

    public rh(t9 t9Var, mm mmVar) {
        this.f19518a = t9Var;
        this.f19519b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        bp.m mVar = (bp.m) obj;
        mVar.f34826f0 = this.f19519b.a();
        t9 t9Var = this.f19518a;
        mVar.g0 = t9Var.I.get();
        mVar.f34827h0 = t9Var.J.get();
        mVar.f34830k0 = t9.d(t9Var);
    }
}
