package jj;

/* compiled from: DaggerAppComponent.java */
/* loaded from: classes2.dex */
public final class tg implements dagger.android.a {

    /* renamed from: a, reason: collision with root package name */
    public final t9 f19873a;

    /* renamed from: b, reason: collision with root package name */
    public final mm f19874b;

    public tg(t9 t9Var, mm mmVar) {
        this.f19873a = t9Var;
        this.f19874b = mmVar;
    }

    @Override // dagger.android.a
    public final void f(Object obj) {
        ko.p0 p0Var = (ko.p0) obj;
        p0Var.f34826f0 = this.f19874b.a();
        t9 t9Var = this.f19873a;
        p0Var.g0 = t9Var.I.get();
        p0Var.f34827h0 = t9Var.J.get();
        p0Var.f34830k0 = t9.d(t9Var);
    }
}
