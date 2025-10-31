package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class vg implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f20020a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f20021b;

    public vg(t9 t9Var, mm mmVar) {
        this.f20020a = t9Var;
        this.f20021b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.f0 f0Var = (ko.f0) obj;
        f0Var.f34826f0 = this.f20021b.a();
        t9 t9Var = this.f20020a;
        f0Var.g0 = t9Var.I.get();
        f0Var.f34827h0 = t9Var.J.get();
        f0Var.f34830k0 = t9.d(t9Var);
        f0Var.f21558s0 = t9Var.K.get();
    }
}
