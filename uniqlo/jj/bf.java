package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class bf implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f18190a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f18191b;

    public bf(t9 t9Var, mm mmVar) {
        this.f18190a = t9Var;
        this.f18191b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ao.m mVar = (ao.m) obj;
        mVar.f6136j0 = new an.r();
        mVar.f6137k0 = this.f18191b.a();
        t9 t9Var = this.f18190a;
        mVar.f6138l0 = t9.d(t9Var);
        mVar.f6139m0 = t9Var.H.get();
        t9Var.J.get();
    }
}
