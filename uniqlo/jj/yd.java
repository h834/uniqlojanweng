package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class yd implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20221a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f20222b;

    public yd(t9 t9Var, mm mmVar) {
        this.f20221a = t9Var;
        this.f20222b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        on.a aVar = (on.a) obj;
        aVar.f34826f0 = this.f20222b.a();
        t9 t9Var = this.f20221a;
        aVar.g0 = t9Var.I.get();
        aVar.f34827h0 = t9Var.J.get();
        aVar.f34830k0 = t9.d(t9Var);
    }
}
